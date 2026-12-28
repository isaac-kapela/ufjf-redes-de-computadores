#!/bin/bash
set -e

echo "==> 1. Instalando Multipass (se ainda nao estiver instalado)..."
if ! command -v multipass &> /dev/null; then
    sudo snap install multipass
    sleep 5
fi

echo "==> 2. Criando VM 'atacante' (Ubuntu 22.04, 1GB RAM, 5GB disco)..."
multipass launch 22.04 --name atacante --cpus 1 --memory 1G --disk 5G

echo "==> 3. Criando VM 'vitima' (Ubuntu 22.04, 1GB RAM, 5GB disco)..."
multipass launch 22.04 --name vitima --cpus 1 --memory 1G --disk 5G

echo "==> 4. Instalando ferramentas na VM 'atacante'..."
multipass exec atacante -- sudo apt-get update
multipass exec atacante -- sudo DEBIAN_FRONTEND=noninteractive apt-get install -y netwox net-tools tcpdump

echo "==> 5. Instalando ferramentas e telnet na VM 'vitima'..."
multipass exec vitima -- sudo apt-get update
multipass exec vitima -- sudo DEBIAN_FRONTEND=noninteractive apt-get install -y net-tools tcpdump telnetd openbsd-inetd
multipass exec vitima -- sudo bash -c 'grep -q "in.telnetd" /etc/inetd.conf || echo "telnet stream tcp nowait root /usr/sbin/tcpd /usr/sbin/in.telnetd" >> /etc/inetd.conf'
multipass exec vitima -- sudo useradd -m -s /bin/bash aluno || true
multipass exec vitima -- sudo bash -c 'echo "aluno:aluno" | chpasswd'

echo ""
echo "=========================================================="
echo "VMs criadas e configuradas com sucesso!"
multipass list
echo "=========================================================="
echo "Para abrir os terminais:"
echo "  Terminal 1 (Host):     seu proprio terminal Linux (ja tem telnet)"
echo "  Terminal 2 (Atacante): multipass shell atacante"
echo "  Terminal 3 (Vitima):   multipass shell vitima"
echo "=========================================================="
