import java.io.*;
import java.util.*;

public class Anisha {
    public static void main(String[] args) throws IOException
    {

        Scanner bob = new Scanner(new File("anisha.dat"));

        int n = Integer.parseInt(bob.nextLine().trim());
        
        for (int i = 0; i < n; i++) {
            int x =  bob.nextInt();
            int m = bob.nextInt();

            if (x>m){
                x=m;
            }

            if (x < 15) {
            System.out.println("On my way to Dehydration Station.");
            } else {
            System.out.println("Way to go, H2O.");
            }    
        }
        bob.close();
    }
}
