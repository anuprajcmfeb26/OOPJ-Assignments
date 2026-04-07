// Question: Error Log Filter System
// Read system.log file using BufferedReader
// Write only lines containing "ERROR" into error.log
// Count total errors

import java.io.*;

public class ErrorLogFilter {

    public static void main(String[] args) {

        int errorCount = 0;

        try (
            BufferedReader br = new BufferedReader(new FileReader("system.log"));
            BufferedWriter bw = new BufferedWriter(new FileWriter("error.log"))
        ) {

            String line;

            while((line = br.readLine()) != null) {

                if(line.contains("ERROR")) {

                    bw.write(line);
                    bw.newLine();
                    errorCount++;
                }
            }

            System.out.println("Total Errors Found: " + errorCount);

        } catch(IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }

    }
}