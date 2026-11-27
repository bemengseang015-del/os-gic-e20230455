
import java.io.*;
import java.net.*;
import java.nio.file.*;

public class ScoreServerSync {

    private static final int PORT = 9012;
    private static final String SCORE_FILE = "shared_score.txt";

    // Synchronization protects the complete score update
    public static synchronized int updateScore(String studentName) {
        int score = 0;

        try {
            // Read current score
            if (Files.exists(Paths.get(SCORE_FILE))) {
                score = Integer.parseInt(
                    Files.readString(Paths.get(SCORE_FILE)).trim()
                );
            }

            // Simulate processing time
            Thread.sleep(200);

            // Update score
            score++;

            Files.writeString(Paths.get(SCORE_FILE),
                              String.valueOf(score));

            System.out.println(studentName +
                               " updated score to " + score);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return score;
    }

    public static void handleClient(Socket clientSocket) {
        try (
            BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
            );
            PrintWriter out = new PrintWriter(
                clientSocket.getOutputStream(), true
            )
        ) {
            String studentName = in.readLine();

            if (studentName != null) {
                int score = updateScore(studentName);
                out.println("Score is now " + score);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println(
                "Java synchronized server running on port " + PORT
            );

            while (true) {
                Socket clientSocket = serverSocket.accept();

                new Thread(() -> handleClient(clientSocket)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
