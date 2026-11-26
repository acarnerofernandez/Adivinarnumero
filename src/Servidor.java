import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Random;

public class Servidor {
    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(9876);
        System.out.println("Servidor escuchando en el puerto 9876...");
        Random random = new Random();

        while (true) {
            Socket cliente = serverSocket.accept();
            int secreto = random.nextInt(100) + 1;
            int intentos = 0;

            try (
                    BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                    PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)
            ) {
                String linea;
                while ((linea = entrada.readLine()) != null) {
                    linea = linea.trim();

                    if (linea.equals("ADIOS")) {
                        salida.println("OK Hasta luego");
                        break;
                    }

                    try {
                        int numero = Integer.parseInt(linea);
                        intentos++;

                        if (numero < secreto) {
                            salida.println("MAYOR");
                        } else if (numero > secreto) {
                            salida.println("MENOR");
                        } else {
                            salida.println("ACIERTO en " + intentos + " intentos");
                        }
                    } catch (NumberFormatException e) {
                        salida.println("ERR Comando no válido");
                    }
                }
            } catch (SocketException e) {

            } finally {
                cliente.close();
            }
        }
    }
}