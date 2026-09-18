import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Cliente Socket TCP
 * DCC / UFJF - Redes de Computadores
 *
 * Exemplo de uso:
 *   javac EchoClient.java
 *   java EchoClient <nome_usuario> <host> <porta>
 *   java EchoClient alex localhost 4444
 */
public class EchoClient {
    private static final String DEFAULT_HOST = "localhost";
    private static final int DEFAULT_PORT = 4444;

    public static void main(String[] args) {
        String screenName = (args.length > 0) ? args[0] : "Cliente";
        String host = (args.length > 1) ? args[1] : DEFAULT_HOST;
        int port = DEFAULT_PORT;

        if (args.length > 2) {
            try {
                port = Integer.parseInt(args[2]);
            } catch (NumberFormatException e) {
                System.err.println("Porta inválida especificada. Usando padrão: " + DEFAULT_PORT);
            }
        }

        System.out.println("Conectando ao servidor em " + host + ":" + port + " como [" + screenName + "]...");

        try (
            Socket socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Conexão estabelecida com sucesso!");

            // Lê mensagem de boas-vindas do servidor
            String initialMessage = in.readLine();
            if (initialMessage != null) {
                System.out.println("[Servidor]: " + initialMessage);
            }

            System.out.println("\n--- Instruções de Uso ---");
            System.out.println("  - Para enviar um eco: echo <sua_mensagem>");
            System.out.println("  - Para encerrar:      quit");
            System.out.println("-------------------------\n");

            while (true) {
                System.out.print("[" + screenName + "]> ");
                if (!scanner.hasNextLine()) {
                    break;
                }

                String line = scanner.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Envia comando para o servidor
                out.println(line);

                // Recebe a resposta do servidor
                String response = in.readLine();
                if (response == null) {
                    System.out.println("[Servidor encerrou a conexão]");
                    break;
                }

                System.out.println("[" + screenName + " Resposta]: " + response);

                // Se o comando enviado foi 'quit', encerra a execução do cliente
                if (line.trim().equalsIgnoreCase("quit")) {
                    break;
                }
            }

            System.out.println("Closing connection to " + host);
        } catch (IOException e) {
            System.err.println("Erro na comunicação com o servidor: " + e.getMessage());
        }
    }
}
