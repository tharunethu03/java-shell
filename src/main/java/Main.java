import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("$ ");
            String command = scanner.nextLine();

            if (command.equals("exit")) {
                break;   
            }

            if (command.startsWith("type ")) {
                if (command.endsWith(" echo")) {
                    System.out.println(command.substring(5, 0 ) + "is a shell builtin");
                } else if (command.endsWith(" exit")) {
                    System.out.println(command.substring(5, 0 ) + "is a shell builtin");
                } else {
                    System.out.println(command.substring(5, 0 ) + ": not found");
                }
            } else if (command.startsWith("echo ")) {
                System.out.println(command.substring(5));
            } else{
                System.out.println(command + ": command not found");
            }

        }
    }
}
