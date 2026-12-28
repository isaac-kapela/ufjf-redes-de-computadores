#!/bin/bash
echo "==> Construindo a imagem do laboratório com rede host..."
sudo docker compose build --no-cache

echo ""
echo "==> Subindo os 3 contêineres..."
sudo docker compose up -d

echo ""
echo "==> Status dos contêineres:"
sudo docker compose ps

echo ""
echo "=========================================================="
echo "Comandos para abrir os 3 terminais:"
echo "Terminal 1 (Host):     sudo docker exec -it machine1_host bash"
echo "Terminal 2 (Atacante): sudo docker exec -it machine2_atacante bash"
echo "Terminal 3 (Vítima):   sudo docker exec -it machine3_vitima bash"
echo "=========================================================="
