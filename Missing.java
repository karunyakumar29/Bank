
import java.util.Scanner;


public class Missing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // Total numbers including missing one
        int sum = n * (n + 1) / 2;

        for (int i = 0; i < n - 1; i++)
            sum -= sc.nextInt();

        System.out.println("Missing number is: " + sum);
    }
}

    
}
