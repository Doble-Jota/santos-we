import java.io.*;
import java.util.*;

public class Danielle 
{
    public static void main(String[] args) throws IOException
    {

        Scanner bob = new Scanner(new File("danielle.dat"));
        int n = Integer.parseInt(bob.nextLine().trim());

        for(int i = 0; i<n; i++) {
            
            String[] nums = bob.nextLine().trim().split(",");

            int n1 = Integer.parseInt(nums[0].trim());
            int n2 = Integer.parseInt(nums[1].trim());
            int n3 = Integer.parseInt(nums[2].trim());
            int n4 = Integer.parseInt(nums[3].trim());

            int algo = 1 + (n4 - 4) * 504 + (n3 - 3) * 72 + (n2 - 2) * 9 + (n1 -1);
            System.out.println(algo);
        }
        bob.close();
    }
}