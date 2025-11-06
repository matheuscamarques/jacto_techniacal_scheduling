#!/bin/bash

echo "Iniciando ambiente de desenvolvimento de microserviços..."

# Abre cada serviço em uma nova janela de terminal
# Este exemplo usa 'gnome-terminal', pode ser diferente no seu sistema
# (ex: 'konsole -e' no KDE, 'xterm -e' no X11, ou 'open -a Terminal.app' no macOS)

echo "Iniciando Discovery Service..."
gnome-terminal --title="Discovery Service" -- bash -c "mvn -pl discovery_service spring-boot:run; exec bash"

sleep 15 # Espera um pouco para o Eureka iniciar

echo "Iniciando Config Server..."
gnome-terminal --title="Config Server" -- bash -c "mvn -pl config_server spring-boot:run; exec bash"

sleep 10 # Espera um pouco para o Config Server iniciar

echo "Iniciando Auth Service..."
gnome-terminal --title="Auth Service" -- bash -c "mvn -pl auth_service spring-boot:run; exec bash"

echo "Iniciando API Gateway..."
gnome-terminal --title="API Gateway" -- bash -c "mvn -pl api_gateway spring-boot:run; exec bash"

sleep 120

echo "Iniciando User Service..."
gnome-terminal --title="User Service" -- bash -c "mvn -pl user_service spring-boot:run; exec bash"

echo "Iniciando Scheduling Service..."
gnome-terminal --title="Scheduling Service" -- bash -c "mvn -pl scheduling_service spring-boot:run; exec bash"


echo "Ambiente iniciado!"
