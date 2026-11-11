//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        for (int chicken = 0; chicken <= 37; chicken++) {
            int dog = 37 - chicken;

            if ((chicken * 2 + dog * 4) == 102) {
                System.out.printf("닭: %d마리\n", chicken);
                System.out.printf("개: %d마리\n", dog);
                break;
            }
        }
        int chicken = 0;
        while (chicken <= 37) {
            int dog = 37 - chicken;

            if ((chicken * 2 + dog * 4) == 102) {
                System.out.printf("닭: %d마리\n", chicken);
                System.out.printf("개: %d마리\n", dog);
                break;
            }
            chicken++;
        }
        do {
            int dog = 37 - chicken;

            if ((chicken * 2 + dog * 4) == 102) {
                System.out.printf("닭: %d마리\n", chicken);
                System.out.printf("개: %d마리\n", dog);
                break;
            }
            chicken++;
        } while (chicken <= 37);

    }
}