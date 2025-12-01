//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        recursion

        int f5 = factorial_n(-5);

        System.out.println(f5);
    }

    public static int factorial_n(int number) {
        if (number < 0) {
            return 0;
        }
        if (number == 0) {
//            Base Condition
            return 1;
        }

        return number * factorial_n(number - 1);
    }
}