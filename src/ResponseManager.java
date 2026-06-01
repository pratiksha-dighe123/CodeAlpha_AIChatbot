public class ResponseManager {

    public static String getResponse(String message) {

        message = message.toLowerCase();

        if (message.contains("hello") || message.contains("hi")) {

            return "Hello! Nice to meet you.";

        } else if (message.contains("how are you?")) {

            return "I am doing great!";

        } else if (message.contains("java")) {

            return "Java is a powerful programming language.";

        } else if (message.contains("college")) {

            return "College life is full of learning.";

        } else if (message.contains("project")) {

            return "Projects improve coding skills.";

        } else if (message.contains("bye")) {

            return "Goodbye! Have a great day.";

        } else {

            return "Sorry, I don't understand.";
        }
    }
}