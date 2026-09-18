# Tarefa 01 - Redes de Computadores (UFJF / DCC)
## Servidor Echo Multi-Threaded e Protocolo de Aplicação

Este projeto implementa uma aplicação cliente-servidor baseada em sockets TCP em Java, cumprindo os dois requisitos da Tarefa 01:

1. **Servidor Multi-Threaded:** O servidor aceita múltiplos clientes simultâneos. Cada conexão recebida em `serverSocket.accept()` é delegada para uma nova `Thread` (`ClientHandler`), evitando o bloqueio de novas conexões.
2. **Definição de Protocolo de Aplicação:**
   - `echo <mensagem>`: O servidor processa o parâmetro `<mensagem>` e retorna o texto correspondente ao cliente.
   - `quit`: O cliente solicita o encerramento da sessão e a conexão é finalizada de forma limpa pelo servidor e cliente.

---

### Estrutura dos Arquivos

- [EchoServer.java](file:///home/oia100739/Documentos/UFJF/REDES%20DE%20COMPUTADORES/TAREFA-01/EchoServer.java): Código-fonte do servidor multi-threaded.
- [EchoClient.java](file:///home/oia100739/Documentos/UFJF/REDES%20DE%20COMPUTADORES/TAREFA-01/EchoClient.java): Código-fonte do cliente TCP interativo.

---

### Como Compilar

No terminal, dentro da pasta do projeto:

```bash
javac EchoServer.java EchoClient.java
```

---

### Como Executar

#### 1. Iniciar o Servidor
Abra um terminal e execute:

```bash
# Executa na porta padrão (4444)
java EchoServer

# Ou informando uma porta específica
java EchoServer 4444
```

#### 2. Iniciar um ou mais Clientes
Abra **outros terminais** (um para cada cliente) e execute:

```bash
# Sintaxe: java EchoClient <nome_do_usuario> <host> <porta>
java EchoClient alex localhost 4444
```

Em outro terminal:
```bash
java EchoClient maria localhost 4444
```

---

### Exemplo de Uso Interativo

```text
[alex]> echo Olá, mundo!
[alex Resposta]: Olá, mundo!

[alex]> echo Teste de multiplas threads
[alex Resposta]: Teste de multiplas threads

[alex]> outro comando
[alex Resposta]: ERRO: Comando desconhecido. Protocolo aceita apenas: 'echo <mensagem>' ou 'quit'

[alex]> quit
[alex Resposta]: BYE - Conexão encerrada.
Closing connection to localhost
```
