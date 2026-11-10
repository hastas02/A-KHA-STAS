import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);
        final int START = 1;
        final int END = 100;
        int total = 0;
        int first, last;
        String result;
        char answer;

        for (int i = START; i <= END; i++) {
            total += i;
        }
        System.out.printf("%d + %d + .... + %d + %d = %,d\n",
                START, START + 1, END - 1, END, total);

        while (true) {
            total = 0;
            while (true) {
                System.out.print("어디부터 시작 할까요 ? ");
                first = keyboard.nextInt();
                System.out.print("어디까지 더할까요 ? ");
                last = keyboard.nextInt();

                if (first <= last) {
                    break;
                } else {
                    System.err.printf("ERROR : 시작 값(%d)이 종료값(%d) 보다 작거나 같아야 함\n", first, last);
                    System.in.read();
                }
            }

            for (int i = first; i <= last; i++) {
                total += i;
            }

            if (last - first >= 3) {
                result = String.format("%d + %d + .... + %d + %d = %,d\n",
                        first, first + 1, last - 1, last, total);
            } else {
                if (last == first) {
                    result = String.format("%d = %,d\n", first, total);
                } else if (last - first == 1) {
                    result = String.format("%d + %d = %,d\n", first, last, total);
                } else {
                    result = String.format("%d + %d + %d = %,d\n",
                            first, first + 1, last, total);
                }
            }

            System.out.print(result);

            while (true) {
                System.out.print("계속할까요 ? (Yes/No) ");
                keyboard.nextLine();

                String input = keyboard.nextLine();
                if (!input.isEmpty()) {
                    answer = input.charAt(0);
                    if (answer == 'Y' || answer == 'y' || answer == 'N' || answer == 'n')
                        break;
                }
                System.err.print("ERROR : 입력 오류\n");
            }

            if (answer == 'n' || answer == 'N')
                break;
        }
    }
}