package operatorsf;
import java.util.*;
public class AndOr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if ((a >= 10 && a <= 50) || (a % 7 == 0)) {
            System.out.println(a + " meets the condition.");
        } else {
            System.out.println(a + " does NOT meet the condition.");
        }
    }
}
