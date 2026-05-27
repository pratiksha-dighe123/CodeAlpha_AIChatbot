import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public static void saveChat(String userMessage, String botReply) {

        try {

            FileWriter writer =
                    new FileWriter("chat_history.txt", true);

            writer.write("User : " + userMessage + "\n");
            writer.write("Bot : " + botReply + "\n");
            writer.write("--------------------------------\n");

            writer.close();

        } catch (IOException e) {

            System.out.println("Error Saving Chat");
        }
    }
}