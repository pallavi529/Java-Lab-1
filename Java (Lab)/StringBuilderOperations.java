import java.util.Scanner;

public class StringBuilderOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String s1 = sc.nextLine();

        System.out.println("Enter second string:");
        String s2 = sc.nextLine();

        StringBuilder sb = new StringBuilder();

        sb.append(s1);
        sb.append(s2);

        sb.insert(5, "JAVA");

        sb.reverse();

        System.out.println("Final String:");
        System.out.println(sb);
    }
}
