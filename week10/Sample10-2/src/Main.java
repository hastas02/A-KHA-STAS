//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] score = {90, 85, 70, 75, 100};
        int total = 0;
        float avg;

        for (int i = 0; i < score.length; i++)
            total += score[i];
        avg = (float) total/score.length;

        System.out.println();
        for (int i = 0; i < score.length; i++)
            System.out.printf("%d\n", score[i]);

        System.out.printf("합계 : %d\n", total);
        System.out.printf("평균 : %.2f\n", avg);
    }
}