#!/bin/bash
echo "==> Apagando as VMs 'atacante' e 'vitima'..."
multipass delete atacante vitima --purge
echo "==> Espaco liberado!"
multipass list
