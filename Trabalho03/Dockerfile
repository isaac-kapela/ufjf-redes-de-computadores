FROM ubuntu:22.04

ENV DEBIAN_FRONTEND=noninteractive

RUN apt-get update && apt-get install -y \
    netwox \
    net-tools \
    iproute2 \
    iputils-ping \
    telnet \
    telnetd \
    openbsd-inetd \
    tcpdump \
    iptables \
    procps \
    nano \
    vim \
    curl \
    apache2 \
    && rm -rf /var/lib/apt/lists/*

# Configura o serviço telnet no inetd
RUN echo "telnet stream tcp nowait root /usr/sbin/tcpd /usr/sbin/in.telnetd" >> /etc/inetd.conf

# Cria um usuário padrão para testes de login telnet se necessário
RUN useradd -m -s /bin/bash aluno && echo "aluno:aluno" | chpasswd

WORKDIR /root

CMD ["/bin/bash"]
