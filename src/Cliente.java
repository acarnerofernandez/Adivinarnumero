import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 9876);
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("> ");
            if (!sc.hasNextLine()) {
                break;
            }
            String linea = sc.nextLine();
            salida.println(linea);

            String respuesta = entrada.readLine();
            if (respuesta == null) {
                break;
            }
            System.out.println(respuesta);

            if (linea.trim().equals("ADIOS")) {
                break;
            }
        }

        sc.close();
        socket.close();
    }
}