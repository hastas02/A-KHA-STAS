//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        final int line = 5;
        final int star = 25;

        System.out.println("*************************");
        System.out.println("*************************");
        System.out.println("*************************");
        System.out.println("*************************");
        System.out.println("*************************");
        System.out.println();

        for (int i = 1; i <= line; i++)
            System.out.println("*************************");
        System.out.println();

        for (int i = 1; i <= line; i++) {
            for (int j = 1; j <= star; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        int i = 1;
        while (i <= line) {
            int j = 1;
            while (j <= star) {
                System.out.print("*");
                j++;
            }
            System.out.println();
            i++;
        }
        System.out.println();

        i = 1;
        do {
            int j = 1;
            do {
                System.out.print("*");
                j++;
            } while (j <= star);
            System.out.println();
            i++;
        } while (i <= line);


        }
    }
