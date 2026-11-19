import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);
        final int JUDGE = 7;
        final float MIN = 60.0f;
        final float MAX = 100.0f;
        String player = "홍길동";
        float[] score = new float[JUDGE];
        float total = 0.0f;
        float high, low;
        float result;
        int i = 0;

        while (i < score.length) {
            System.out.printf("%d번 채점관 점수 입력 (%.1f ~ %.1f) : ", i + 1, MIN, MAX);
            float inputScore = keyboard.nextFloat();
            if (inputScore >= MIN && inputScore <= MAX) {
                score[i] = inputScore;
                i++;
            } else {
                System.err.println("ERROR : 점수는 60.0 ~ 100.0");
                System.in.read();
            }
        }

        high = score[0];
        low = score[0];
        for (i = 0; i < score.length; i++) {
            total += score[i];
            if (score[i] > high) {
                high = score[i];
            }
            if (score[i] < low) {
                low = score[i];
            }
        }
        result = (total - high - low) / (JUDGE - 2);

        System.out.println();
        for (i = 0; i < score.length; i++) {
            System.out.printf("%d번 채점관 : %.1f\n", i + 1, score[i]);
        }
        System.out.printf("최고 점수 : %.1f, 최소 점수 : %.1f (제외)\n", high, low);
        System.out.printf("%s 선수의 최종 점수 : %.2f\n", player, result);

        keyboard.close();
    }
}