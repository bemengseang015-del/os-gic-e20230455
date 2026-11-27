
import java.io.*;
import java.net.*;

public class ScoreClient {

    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println(
                "Usage: java ScoreClient <server_ip> <student_name>"
            );
            return;
        }

        String serverIP = args[0];
        String studentName = args[1];

        try (
            Socket socket = new Socket(serverIP, 9011);

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true
            );

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            )
        ) {

            out.println(studentName);

            String response = in.readLine();

            System.out.println(response);

        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }
}
