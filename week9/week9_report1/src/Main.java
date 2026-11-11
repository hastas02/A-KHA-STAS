import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("초기 높이 X(m)를 입력하세요: ");
        double height = keyboard.nextDouble();

        double dis = 0;

        for (int i = 1; i <= 10; i++) {
            if (i == 1) {
                dis += height;
            } else {
                dis += height * 2;
            }

            System.out.printf("공의 %d번째 낙하 높이: %.4f m\n", i, height);

            height = height * 2.0 / 3.0;
        }

        System.out.printf("총 이동 거리: %.4f m\n", dis);

    }
}