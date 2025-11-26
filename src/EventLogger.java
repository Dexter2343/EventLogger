import java.io.*;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class EventLogger {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> events = new ArrayList<>();

        System.out.print("Write event: ");
        String event = input.nextLine();

        DateTimeFormatter date = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String dft = date.format(LocalDateTime.now());


        try(BufferedWriter writer = new BufferedWriter(new FileWriter("events.txt", true))) {writer.write(event + " " + dft + "\n");
            System.out.println("Event: " + event +  " " + dft);
        } catch (IOException e){
            System.out.println("Error writing to file" + e.getMessage());
        }

        try(BufferedReader br = new BufferedReader(new FileReader("events.txt"))){
            String line;
            while ((line = br.readLine()) != null){
                events.add(line);
            }
        } catch (IOException e){
            System.out.println("Error reading file" + e.getMessage());
        }

    }
}