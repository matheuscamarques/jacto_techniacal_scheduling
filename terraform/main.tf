terraform {
  required_providers {
    azurerm = {
      source = "hashicorp/azurerm"
      version = "~> 3.0"
    }
    kubernetes = {
      source = "hashicorp/kubernetes"
      version = "~> 2.0"
    }
    helm = {
      source = "hashicorp/helm"
      version = "~> 2.0"
    }
  }
}

provider "azurerm" {
  features {}
}

resource "azurerm_resource_group" "rg" {
  name     = var.resource_group_name
  location = var.location
}

resource "azurerm_virtual_network" "vnet" {
  name                = "${var.project_name}-vnet"
  location            = azurerm_resource_group.rg.location
  resource_group_name = azurerm_resource_group.rg.name
  address_space       = ["10.0.0.0/16"]
}

resource "azurerm_subnet" "aks_subnet" {
  name                 = "aks-subnet"
  resource_group_name  = azurerm_resource_group.rg.name
  virtual_network_name = azurerm_virtual_network.vnet.name
  address_prefixes     = ["10.0.1.0/24"]
}

resource "azurerm_subnet" "postgresql_subnet" {
  name                 = "postgresql-subnet"
  resource_group_name  = azurerm_resource_group.rg.name
  virtual_network_name = azurerm_virtual_network.vnet.name
  address_prefixes     = ["10.0.2.0/24"]
  delegations {
    name = "postgresql-delegation"
    service_delegation {
      name = "Microsoft.DBforPostgreSQL/flexibleServers"
      actions = ["Microsoft.Network/virtualNetworks/subnets/join/action"]
    }
  }
}

resource "azurerm_kubernetes_cluster" "aks" {
  name                = "${var.project_name}-aks"
  location            = azurerm_resource_group.rg.location
  resource_group_name = azurerm_resource_group.rg.name
  dns_prefix          = "${var.project_name}-aks"

  default_node_pool {
    name       = "default"
    node_count = var.aks_node_count
    vm_size    = var.aks_vm_size
    vnet_subnet_id = azurerm_subnet.aks_subnet.id
  }

  identity {
    type = "SystemAssigned"
  }

  network_profile {
    network_plugin     = "azure"
    dns_service_ip     = "10.0.0.10"
    docker_bridge_cidr = "172.17.0.1/16"
    service_cidr       = "10.0.0.0/16"
  }

  tags = {
    Environment = var.environment
  }
}

resource "azurerm_container_registry" "acr" {
  name                = "${var.project_name}acr"
  resource_group_name = azurerm_resource_group.rg.name
  location            = azurerm_resource_group.rg.location
  sku                 = "Basic"
  admin_enabled       = true

  tags = {
    Environment = var.environment
  }
}

# Azure Database for PostgreSQL - Flexible Server for Auth Service
resource "azurerm_postgresql_flexible_server" "auth_db" {
  name                = "${var.project_name}-auth-db"
  resource_group_name = azurerm_resource_group.rg.name
  location            = azurerm_resource_group.rg.location
  version             = "13"
  delegated_subnet_id = azurerm_subnet.postgresql_subnet.id
  private_dns_zone_id = azurerm_private_dns_zone.postgresql_private_dns_zone.id
  administrator_login = var.postgresql_admin_login
  administrator_password = var.postgresql_admin_password
  zone                = "1" # Or choose another zone
  storage_mb          = 20480 # 20GB
  sku_name            = "Standard_D2ds_v4" # Or choose another SKU
  backup_retention_days = 7
  geo_redundant_backup_enabled = false
  point_in_time_restore_enabled = false

  tags = {
    Environment = var.environment
    Service     = "Auth"
  }
}

resource "azurerm_postgresql_flexible_server_database" "auth_db_database" {
  name      = "auth_db"
  server_id = azurerm_postgresql_flexible_server.auth_db.id
  charset   = "UTF8"
  collation = "en_US.UTF8"
}

# Azure Database for PostgreSQL - Flexible Server for User Service
resource "azurerm_postgresql_flexible_server" "user_db" {
  name                = "${var.project_name}-user-db"
  resource_group_name = azurerm_resource_group.rg.name
  location            = azurerm_resource_group.rg.location
  version             = "13"
  delegated_subnet_id = azurerm_subnet.postgresql_subnet.id
  private_dns_zone_id = azurerm_private_dns_zone.postgresql_private_dns_zone.id
  administrator_login = var.postgresql_admin_login
  administrator_password = var.postgresql_admin_password
  zone                = "1" # Or choose another zone
  storage_mb          = 20480 # 20GB
  sku_name            = "Standard_D2ds_v4" # Or choose another SKU
  backup_retention_days = 7
  geo_redundant_backup_enabled = false
  point_in_time_restore_enabled = false

  tags = {
    Environment = var.environment
    Service     = "User"
  }
}

resource "azurerm_postgresql_flexible_server_database" "user_db_database" {
  name      = "user_db"
  server_id = azurerm_postgresql_flexible_server.user_db.id
  charset   = "UTF8"
  collation = "en_US.UTF8"
}

# Azure Database for PostgreSQL - Flexible Server for Scheduling Service
resource "azurerm_postgresql_flexible_server" "scheduling_db" {
  name                = "${var.project_name}-scheduling-db"
  resource_group_name = azurerm_resource_group.rg.name
  location            = azurerm_resource_group.rg.location
  version             = "13"
  delegated_subnet_id = azurerm_subnet.postgresql_subnet.id
  private_dns_zone_id = azurerm_private_dns_zone.postgresql_private_dns_zone.id
  administrator_login = var.postgresql_admin_login
  administrator_password = var.postgresql_admin_password
  zone                = "1" # Or choose another zone
  storage_mb          = 20480 # 20GB
  sku_name            = "Standard_D2ds_v4" # Or choose another SKU
  backup_retention_days = 7
  geo_redundant_backup_enabled = false
  point_in_time_restore_enabled = false

  tags = {
    Environment = var.environment
    Service     = "Scheduling"
  }
}

resource "azurerm_postgresql_flexible_server_database" "scheduling_db_database" {
  name      = "scheduling_db"
  server_id = azurerm_postgresql_flexible_server.scheduling_db.id
  charset   = "UTF8"
  collation = "en_US.UTF8"
}

resource "azurerm_private_dns_zone" "postgresql_private_dns_zone" {
  name                = "privatelink.postgres.database.azure.com"
  resource_group_name = azurerm_resource_group.rg.name
}

resource "azurerm_private_dns_zone_virtual_network_link" "postgresql_dns_link" {
  name                  = "${var.project_name}-postgresql-dns-link"
  resource_group_name   = azurerm_resource_group.rg.name
  private_dns_zone_name = azurerm_private_dns_zone.postgresql_private_dns_zone.name
  virtual_network_id    = azurerm_virtual_network.vnet.id
}

# Kubernetes Provider Configuration
data "azurerm_kubernetes_cluster" "aks" {
  name                = azurerm_kubernetes_cluster.aks.name
  resource_group_name = azurerm_resource_group.rg.name
}

provider "kubernetes" {
  host                   = data.azurerm_kubernetes_cluster.aks.kube_config_raw
  client_certificate     = base64decode(data.azurerm_kubernetes_cluster.aks.kube_config.0.client_certificate)
  client_key             = base64decode(data.azurerm_kubernetes_cluster.aks.kube_config.0.client_key)
  cluster_ca_certificate = base64decode(data.azurerm_kubernetes_cluster.aks.kube_config.0.cluster_ca_certificate)
}

provider "helm" {
  kubernetes {
    host                   = data.azurerm_kubernetes_cluster.aks.kube_config_raw
    client_certificate     = base64decode(data.azurerm_kubernetes_cluster.aks.kube_config.0.client_certificate)
    client_key             = base64decode(data.azurerm_kubernetes_cluster.aks.kube_config.0.client_key)
    cluster_ca_certificate = base64decode(data.azurerm_kubernetes_cluster.aks.kube_config.0.cluster_ca_certificate)
  }
}
