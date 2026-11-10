//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        final int START = 1;
        final int TARGET = 1000000000;
        int total = 0;


        int day = 1;
        for (int i = START; true ; i *=2) {
            total += i;
            System.out.printf("오늘 저축 금액 = %,11d원, %3d일 = %,11d 원\n", i, day, total);

            if (total >= TARGET)
                break;
            day++;

        }

        System.out.printf("%d일에 %,d 원이 됩니다.\n", day, total);
    }

    }

