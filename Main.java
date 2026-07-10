import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void showMenu() {
        System.out.println("\n==============================");
        System.out.println("      AI CHATBOT");
        System.out.println("==============================");
        System.out.println("Type your message.");
        System.out.println("Type 'bye' to Exit.");
        System.out.println("==============================");
    }

    public static void chatbot(String message) {

        message = message.toLowerCase();

        if(message.equals("hi") || message.equals("hello")) {
            System.out.println("Bot : Hello! How can I help you?");
        }

        else if(message.equals("how are you")) {
            System.out.println("Bot : I am fine. Thank you!");
        }

        else if(message.equals("what is your name")) {
            System.out.println("Bot : My name is CodeAlpha AI ChatBot.");
        }

        else if(message.equals("what is java")) {
            System.out.println("Bot : Java is an Object Oriented Programming Language.");
        }

        else if(message.equals("what is python")) {
            System.out.println("Bot : Python is easy and popular for AI and Data Science.");
        }

        else if(message.equals("what is oops")) {
            System.out.println("Bot : OOPS stands for Object Oriented Programming System.");
        }

        else if(message.equals("date")) {
            System.out.println("Bot : Today's Date is " + LocalDate.now());
        }

        else if(message.equals("time")) {
            System.out.println("Bot : Current Time is " + LocalTime.now().withNano(0));
        }

        else if(message.equals("who created you")) {
            System.out.println("Bot : I am created using Java.");
        }

        else if(message.equals("thank you")) {
            System.out.println("Bot : You're Welcome.");
        }

        else if(message.equals("bye")) {
            System.out.println("Bot : Goodbye! Have a Nice Day.");
            System.exit(0);
        }
        else if(message.equals("good morning")) {
            System.out.println("Bot : Good Morning! Have a Great Day.");
        }

        else if(message.equals("good night")) {
            System.out.println("Bot : Good Night! Sweet Dreams.");
        }

        else if(message.equals("help")) {
            System.out.println("Bot : I can answer these questions:");
            System.out.println("- hi");
            System.out.println("- hello");
            System.out.println("- how are you");
            System.out.println("- what is your name");
            System.out.println("- what is java");
            System.out.println("- what is python");
            System.out.println("- what is oops");
            System.out.println("- date");
            System.out.println("- time");
            System.out.println("- who created you");
            System.out.println("- thank you");
            System.out.println("- good morning");
            System.out.println("- good night");
            System.out.println("- bye");
        }

        else {
            System.out.println("Bot : Sorry! I don't understand your question.");
        }

    }

    public static void main(String[] args) {

        showMenu();

        while (true) {

            System.out.print("\nYou : ");

            String message = sc.nextLine();

            chatbot(message);

        }

    }

}