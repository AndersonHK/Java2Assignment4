package java2assignment4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.file.*;

public class ProcessHandler {

    /*folderName is the full or relative path to a folder
    if details is false, run the output of the "ls" command (on Mac/Linux) or "dir" on Windows"  using Runtime.getRuntime.exec (see Jprocxess.java) and display the results
    if details is true, run the output of the "ls -la" or "dir" on Windows command using Runtime.getRuntime.exec (see Jprocxess.java) and display the results
    you must handle the following cases:
    folderName is really a path to a file, not a folder. If this happens display the folderName parameter and says "not a folder"
    folderName does not exist
    */
    String[] getFolderListing(String folderName, boolean details) {
            String[] lines = {};
        if (Files.isRegularFile(Paths.get(folderName)))
        {
            System.out.println(folderName + " not a folder");
        }
        try {
            Process process;
            if (details)
            {
                //Process process = Runtime.getRuntime().exec("ls -la "+folderName);
                process = Runtime.getRuntime().exec(new String[] { "cmd.exe", "/c", "dir /a \"" + folderName + "\"" });
            }
            else
            {
                //Process process = Runtime.getRuntime().exec("ls "+folderName);
                process = Runtime.getRuntime().exec(new String[] { "cmd.exe", "/c", "dir \"" + folderName + "\"" });
            }
            // process.getInputStream(); returns data from the launched processes stdout
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                lines = java.util.Arrays.copyOf(lines, lines.length + 1);
                lines[lines.length - 1] = line; // This would be much better as a vector so I wouldn't have to copy the array each time
            }

            int exitCode = process.waitFor();
            System.out.println("Exited with code: " + exitCode); 
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lines;
    }

    /*
    Exec the command "java --version" 
    Return each line of output as a ling in an array of String
    Add unit test cases
     */
    @SuppressWarnings("deprecation")
    String[] getJavaVersion() {
        String[] lines = {};
        try {
            Process process = Runtime.getRuntime().exec("java --version");

            // process.getInputStream(); returns data from the launched processes stdout
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                lines = java.util.Arrays.copyOf(lines, lines.length + 1);
                lines[lines.length - 1] = line; // This would be much better as a vector so I wouldn't have to copy the array each time
            }

            int exitCode = process.waitFor();
            System.out.println("Exited with code: " + exitCode); 
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lines;
    }
    
}
