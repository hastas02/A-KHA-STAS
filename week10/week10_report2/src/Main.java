import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        final float MIN = 30.0f;
        final float MAX = 120.0f;
        String[] name = {"김민준", "이서연", "박지훈", "최수아", "정예준", "강지아", "조도현", "윤하은", "장시우", "임채원"};
        float[] weight = new float[name.length];
        float total = 0.0f;
        float avg;
        float rate;
        int count = 0;
        int i = 0;

        while (i < name.length) {
            System.out.printf("%s 학생 몸무게 입력 (%.1f ~ %.1f Kg) : ", name[i], MIN, MAX);
            float inputWeight = keyboard.nextFloat();
            boolean isOneDecimal = Math.abs(inputWeight * 10 - Math.round(inputWeight * 10)) < 1e-4f;

            if (inputWeight >= MIN && inputWeight <= MAX && isOneDecimal) {
                weight[i] = inputWeight;
                i++;
            } else {
                System.err.println("ERROR : 몸무게는 30.0 ~ 120.0 Kg (소수점 1자리까지만 입력)");
            }
        }

        for (i = 0; i < weight.length; i++) {
            total += weight[i];
        }
        avg = total / weight.length;

        for (i = 0; i < weight.length; i++) {
            if (weight[i] >= avg) {
                count++;
            }
        }
        rate = (float) count / weight.length * 100.0f;

        for (i = 0; i < weight.length - 1; i++) {
            for (int j = 0; j < weight.length - 1 - i; j++) {
                if (weight[j] < weight[j + 1]) {
                    String tempName = name[j];
                    name[j] = name[j + 1];
                    name[j + 1] = tempName;

                    float tempWeight = weight[j];
                    weight[j] = weight[j + 1];
                    weight[j + 1] = tempWeight;
                }
            }
        }

        System.out.println();
        System.out.printf("평균 몸무게 : %.1f Kg\n", avg);
        System.out.printf("평균 이상자 : %d명 (%.1f %%)\n", count, rate);

        System.out.println("[몸무게 상위 2명]");
        for (i = 0; i < 2; i++) {
            System.out.printf("%d위 %s %.1f Kg\n", i + 1, name[i], weight[i]);
        }

        System.out.println("[몸무게 하위 2명]");
        for (i = weight.length - 2; i < weight.length; i++) {
            System.out.printf("%d위 %s %.1f Kg\n", i + 1, name[i], weight[i]);
        }
    }
}