import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        File currentDir = new File(System.getProperty("user.dir"));


        while(true){
            System.out.print("$ ");
            String command = scanner.nextLine();
            String pathEnv = System.getenv("PATH");
            String[] paths = pathEnv.split(File.pathSeparator);

            if (command.startsWith("cd ")) {
                String path = command.substring(3).trim();
                System.err.println("DEBUG cd called, path=" + path);

                if (path.equals("~") || path.isEmpty()) {
                    path = System.getProperty("user.home");
                }

                File newDir = new File(path);

                if (!newDir.isAbsolute()) {
                    newDir = new File(currentDir, path);
                }

                currentDir = newDir.getAbsoluteFile(); 
                System.err.println("DEBUG currentDir after cd=" + currentDir);
                continue;
            }

            if (command.startsWith("type ")) {
                String cmd = command.substring(5);
                if (cmd.equals("echo") || cmd.equals("exit") || cmd.equals("type") || cmd.equals("pwd") || cmd.equals("cd")) {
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
                    System.out.println(cmd + ": not found");
                }

                continue;
            }

            String[] parts = command.split(" ");
            String argcmd = parts[0];

            File executable = null;

            for(String dir : paths) {
                 File file = new File(dir, argcmd);

                if (file.exists() && file.canExecute()) {
                    executable = file;
                    break;
                }
            }

            if (executable != null) {
                try {
                    ProcessBuilder pb = new ProcessBuilder(parts);
                    pb.inheritIO();
                    Process process = pb.start();
                    process.waitFor();
                    continue;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } 


            

            if (command.equals("pwd")) {
                System.out.println(currentDir.getAbsolutePath());
                continue;
            }

            ProcessBuilder pb = new ProcessBuilder(parts);
            pb.directory(currentDir);
            pb.inheritIO();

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
