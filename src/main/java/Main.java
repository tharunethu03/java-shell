import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("$ ");
            String command = scanner.nextLine();
            String pathEnv = System.getenv("PATH");
            String[] paths = pathEnv.split(File.pathSeparator);

            if (command.startsWith("type ")) {
                String cmd = command.substring(5);
                if (cmd.equals("echo") || cmd.equals("exit") || cmd.equals("type")) {
                    System.out.println(cmd + " is a shell builtin");
                    continue;
                } 

                boolean found = false;
                for(String dir : paths) {
                    File file = new File(dir, cmd);

                    if(file.exists()) {
                        if (file.canExecute()) {
                            System.out.println(cmd + " is " + file.getAbsolutePath());
                            found = true;
                            break;
                        }
                    }
                }

                if (!found) {
                    System.out.println(cmd + " : not found");
                    
                }

                continue;
            }

            if (command.equals("exit")) {
                break;   
            }

            if (command.startsWith("echo ")) {
                System.out.println(command.substring(5));
            } else{
                System.out.println(command + ": command not found");
            }

            
            
        }
    }
}
