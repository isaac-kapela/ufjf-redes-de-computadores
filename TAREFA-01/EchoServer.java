import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Servidor Multi-threaded de Socket TCP
 * DCC / UFJF - Redes de Computadores
 *
 * Requisitos atendidos:
 * 1. Multi-threaded: Permite múltiplos clientes conectados simultaneamente.
 * 2. Protocolo de aplicação com dois comandos:
 *    - echo <mensagem> : devolve a mensagem enviada como parâmetro (eco).
 *    - quit            : encerra a conexão do cliente com o servidor.
 */
public class EchoServer {
    private static final int DEFAULT_PORT = 4444;

    public static void main(String[] args) {
        int port = DEFAULT_PORT;
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Porta inválida especificada. Usando a porta padrão: " + DEFAULT_PORT);
            }
        }

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("=================================================");
            System.out.println("  Servidor Echo Multi-Threaded iniciado!");
            System.out.println("  Porta de escuta: " + port);
            System.out.println("  Aguardando conexões de clientes...");
            System.out.println("=================================================");

            int clientCounter = 1;

            while (true) {
                // Aguarda nova requisição de conexão (operação blocante)
                Socket clientSocket = serverSocket.accept();
                
                int currentClientId = clientCounter++;
                System.out.println("[Servidor] Novo cliente conectado: " 
                        + clientSocket.getRemoteSocketAddress() + " | Atribuído ID #" + currentClientId);

                // 1ª Parte: Para cada cliente conectado, cria e inicia uma nova Thread dedicada
                ClientHandler clientHandler = new ClientHandler(clientSocket, currentClientId);
                Thread clientThread = new Thread(clientHandler);
                clientThread.start();
            }
        } catch (IOException e) {
            System.err.println("[Servidor] Erro no ServerSocket: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Classe interna responsável por gerenciar a comunicação com um cliente específico em uma Thread própria.
     */
    private static class ClientHandler implements Runnable {
        private final Socket socket;
        private final int clientId;

        public ClientHandler(Socket socket, int clientId) {
            this.socket = socket;
            this.clientId = clientId;
        }

        @Override
        public void run() {
            try (
                // Streams para comunicação com o cliente
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
            ) {
                // Mensagem inicial de conexão com orientações do protocolo
                out.println("Conectado ao EchoServer Multi-Threaded. Comandos: 'echo <msg>' ou 'quit'");

                String inputLine;
                // Lê as linhas enviadas pelo cliente até o encerramento do stream
                while ((inputLine = in.readLine()) != null) {
                    inputLine = inputLine.trim();
                    System.out.println("[Cliente #" + clientId + "]: " + inputLine);

                    // 2ª Parte: Protocolo de mensagens e comandos
                    if (inputLine.equalsIgnoreCase("quit")) {
                        out.println("BYE - Conexão encerrada.");
                        System.out.println("[Cliente #" + clientId + "] Comando 'quit' recebido. Encerrando atendimento.");
                        break;
                    } else if (inputLine.toLowerCase().startsWith("echo")) {
                        // Extrai a mensagem após a palavra 'echo'
                        String echoMessage = "";
                        if (inputLine.length() > 4) {
                            echoMessage = inputLine.substring(4).trim();
                        }
                        out.println(echoMessage);
                    } else {
                        out.println("ERRO: Comando desconhecido. Protocolo aceita apenas: 'echo <mensagem>' ou 'quit'");
                    }
                }
            } catch (IOException e) {
                System.err.println("[Cliente #" + clientId + "] Erro na conexão: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                    System.out.println("[Servidor] Socket do Cliente #" + clientId + " fechado com sucesso.");
                } catch (IOException e) {
                    System.err.println("[Servidor] Falha ao fechar socket do Cliente #" + clientId + ": " + e.getMessage());
                }
            }
        }
    }
}
