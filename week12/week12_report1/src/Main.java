import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        final int IDX_ID = 0;
        final int IDX_NAME = 1;

        final int SUB_KOR = 0;
        final int SUB_ENG = 1;
        final int SUB_MATH = 2;

        final int RES_SUM = 0;
        final int RES_CLASS_RANK = 1;
        final int RES_GRADE_RANK = 2;

        final int MAX_PER_CLASS = 10;

        String[] subjects = {"국어", "영어", "수학"};

        String[][] ban1 = {
                {"3456", "오준우"},
                {"1334", "경복대"},
                {"2342", "이대한"},
                {"1234", "홍길동"},
                {"3456", "한민국"},
                {"4563", "이재명"}
        };
        String[][] ban2 = {
                {"3342", "이순신"},
                {"3476", "정도령"},
                {"4863", "이순재"},
                {"3414", "오대한"}
        };

        String[][][] classes = {ban1, ban2};

        int[][][] scores = new int[classes.length][MAX_PER_CLASS][subjects.length];
        int[][][] stats = new int[classes.length][MAX_PER_CLASS][3];
        float[][] averages = new float[classes.length][MAX_PER_CLASS];

        // 1. 성적 입력
        for (int c = 0; c < classes.length; c++) {
            for (int s = 0; s < classes[c].length; s++) {
                int subIdx = 0;
                while (subIdx < subjects.length) {
                    System.out.printf("[%d반] %s 학생의 %s 성적 : ",
                            c + 1, classes[c][s][IDX_NAME], subjects[subIdx]);
                    int val = sc.nextInt();
                    if (val >= 0 && val <= 100) {
                        scores[c][s][subIdx] = val;
                        subIdx++;
                    } else {
                        System.err.println("ERROR : 점수는 0 ~ 100");
                        System.in.read();
                    }
                }
                System.out.println();
            }
        }

        // 2. 총점 및 평균 계산
        for (int c = 0; c < classes.length; c++) {
            for (int s = 0; s < classes[c].length; s++) {
                int total = 0;
                for (int subIdx = 0; subIdx < subjects.length; subIdx++) {
                    total += scores[c][s][subIdx];
                }
                stats[c][s][RES_SUM] = total;
                averages[c][s] = (float) total / subjects.length;
            }
        }

        // 3. 반 등수 및 학년 등수 계산
        for (int c = 0; c < classes.length; c++) {
            for (int s = 0; s < classes[c].length; s++) {
                int cRank = 1;
                int gRank = 1;

                for (int oc = 0; oc < classes.length; oc++) {
                    for (int os = 0; os < classes[oc].length; os++) {
                        if (stats[oc][os][RES_SUM] > stats[c][s][RES_SUM]) {
                            gRank++;
                            if (oc == c) {
                                cRank++;
                            }
                        }
                    }
                }

                stats[c][s][RES_CLASS_RANK] = cRank;
                stats[c][s][RES_GRADE_RANK] = gRank;
            }
        }

        // 4. 반별 총점 내림차순 정렬
        for (int c = 0; c < classes.length; c++) {
            int len = classes[c].length;
            for (int a = 0; a < len - 1; a++) {
                for (int b = a + 1; b < len; b++) {
                    if (stats[c][a][RES_SUM] < stats[c][b][RES_SUM]) {
                        String[] tmpStudent = classes[c][a];
                        classes[c][a] = classes[c][b];
                        classes[c][b] = tmpStudent;

                        int[] tmpScores = scores[c][a];
                        scores[c][a] = scores[c][b];
                        scores[c][b] = tmpScores;

                        int[] tmpStats = stats[c][a];
                        stats[c][a] = stats[c][b];
                        stats[c][b] = tmpStats;

                        float tmpAvg = averages[c][a];
                        averages[c][a] = averages[c][b];
                        averages[c][b] = tmpAvg;
                    }
                }
            }
        }

        // 5. 결과 출력
        for (int c = 0; c < classes.length; c++) {
            float classSumAvg = 0f;
            System.out.printf("%d반\n", c + 1);
            System.out.println("************************");
            System.out.println(" 학번  이름  국어  영어  수학  총점  평균 반석차 학년석차");
            System.out.println("************************");

            for (int s = 0; s < classes[c].length; s++) {
                System.out.printf(" %4s %3s %4d %4d %4d %5d %6.2f %4d %6d\n",
                        classes[c][s][IDX_ID],
                        classes[c][s][IDX_NAME],
                        scores[c][s][SUB_KOR],
                        scores[c][s][SUB_ENG],
                        scores[c][s][SUB_MATH],
                        stats[c][s][RES_SUM],
                        averages[c][s],
                        stats[c][s][RES_CLASS_RANK],
                        stats[c][s][RES_GRADE_RANK]);
                classSumAvg += averages[c][s];
            }

            float banAvg = classSumAvg / classes[c].length;
            System.out.println("********************");
            System.out.println("\t\t학급 평균 : " + banAvg);
        }
    }
}
