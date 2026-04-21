package Stories;
import java.io.*;
import java.util.Scanner;
public class Bedtime {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("What story would you like to read?");
            System.out.println("goldilocks.txt");
            System.out.println("hansel_and_gretel.txt");
            System.out.println("mary_had_a_little_lamb.txt");
            String story = sc.nextLine();



            FileReader fileReader = new FileReader(story);
           // "hansel_and_gretel.txt" //
            // "mary_had_a_little_lamb"//

            BufferedReader bufReader = new BufferedReader(fileReader);

            String input;
            while ((input = bufReader.readLine()) != null) {
                System.out.println(input);
            }






            bufReader.close();


        }
        catch(IOException e) {
            e.printStackTrace();
        }

    }
}