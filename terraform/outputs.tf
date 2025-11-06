output "resource_group_name" {
  description = "The name of the Azure Resource Group."
  value       = azurerm_resource_group.rg.name
}

output "aks_cluster_name" {
  description = "The name of the AKS cluster."
  value       = azurerm_kubernetes_cluster.aks.name
}

output "aks_kube_config" {
  description = "The KubeConfig for the AKS cluster."
  value       = azurerm_kubernetes_cluster.aks.kube_config_raw
  sensitive   = true
}

output "acr_login_server" {
  description = "The login server of the Azure Container Registry."
  value       = azurerm_container_registry.acr.login_server
}

output "acr_admin_username" {
  description = "The admin username for the Azure Container Registry."
  value       = azurerm_container_registry.acr.admin_username
  sensitive   = true
}

output "acr_admin_password" {
  description = "The admin password for the Azure Container Registry."
  value       = azurerm_container_registry.acr.admin_password
  sensitive   = true
}

output "auth_db_hostname" {
  description = "Hostname for the Auth PostgreSQL Flexible Server."
  value       = azurerm_postgresql_flexible_server.auth_db.fqdn
}

output "user_db_hostname" {
  description = "Hostname for the User PostgreSQL Flexible Server."
  value       = azurerm_postgresql_flexible_server.user_db.fqdn
}

output "scheduling_db_hostname" {
  description = "Hostname for the Scheduling PostgreSQL Flexible Server."
  value       = azurerm_postgresql_flexible_server.scheduling_db.fqdn
}
