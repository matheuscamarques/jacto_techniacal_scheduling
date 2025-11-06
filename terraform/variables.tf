variable "project_name" {
  description = "The name of the project, used as a prefix for resources."
  type        = string
  default     = "jacto"
}

variable "resource_group_name" {
  description = "The name of the resource group in Azure."
  type        = string
  default     = "jacto-solutions-rg"
}

variable "location" {
  description = "The Azure region where resources will be deployed."
  type        = string
  default     = "East US"
}

variable "environment" {
  description = "The environment (e.g., dev, staging, prod)."
  type        = string
  default     = "development"
}

variable "aks_node_count" {
  description = "The number of nodes in the AKS default node pool."
  type        = number
  default     = 2
}

variable "aks_vm_size" {
  description = "The size of the VMs in the AKS default node pool."
  type        = string
  default     = "Standard_DS2_v2"
}

variable "postgresql_admin_login" {
  description = "The administrator login name for the PostgreSQL Flexible Servers."
  type        = string
  default     = "jactoadmin"
}

variable "postgresql_admin_password" {
  description = "The administrator password for the PostgreSQL Flexible Servers."
  type        = string
  sensitive   = true
}
