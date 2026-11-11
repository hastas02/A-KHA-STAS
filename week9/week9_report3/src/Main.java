//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int depth = 300;
        int height = 0;
        int day = 0;

        while (height < depth) {
            day++;

            height += 55;

            if (height >= depth) {
                System.out.printf("%d일 차 낮에 우물을 탈출했습니다!\n", day);
                break;
            }

            height -= 13;

            System.out.printf("%d일 차 경과: 현재 높이 %d cm\n", day, height);

            if (day >= 7 && height < depth) {
                System.out.println("일주일(7일) 안에 우물을 탈출하지 못했습니다.");
                break;
            }
        }

        System.out.printf("총 소요 일수: %d일\n", day);
    }
}