import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ChatBot bot = new ChatBot("CodeAlphaBot");

        System.out.println("=================================");
        System.out.println("     AI CHATBOT SYSTEM");
        System.out.println("=================================");

        System.out.println(bot.getBotName() +
                " : Hello! Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou : ");

            String userMessage = sc.nextLine();

            String response =
                    ResponseManager.getResponse(userMessage);

            System.out.println(
                    bot.getBotName() + " : " + response
            );

            FileManager.saveChat(userMessage, response);

            if (userMessage.equalsIgnoreCase("bye..")) {

                break;
            }
        }

        System.out.println("\nChat Ended.");
    }
}