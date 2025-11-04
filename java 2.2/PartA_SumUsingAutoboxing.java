import java.util.ArrayList;
import java.util.Scanner;

public class PartA_SumUsingAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter number of integers: ");
        int n = Integer.parseInt(sc.nextLine());

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            Integer num = Integer.parseInt(sc.nextLine()); // Autoboxing
            list.add(num);
        }

        int sum = 0;
        for (Integer num : list) {
            sum += num; // Unboxing
        }

        System.out.println("Sum = " + sum);
        sc.close();
    }
}
