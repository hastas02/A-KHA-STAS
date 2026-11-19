import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        final int[] w = {2, 3, 4, 5, 6, 7, 8, 9, 2, 3, 4, 5};
        final int[] centuryArr = {1800, 1900, 1900, 2000, 2000, 1900, 1900, 2000, 2000, 1800};
        final String[] genderArr = {"여성", "남성", "여성", "남성", "여성", "남성", "여성", "남성", "여성", "남성"};

        String input;
        int[] num = new int[13];
        boolean ok;
        String msg = "";
        String loc = "";
        int yy = 0, mm = 0, dd = 0, endDay = 0;
        int hap = 0, v = 0, locCode;
        boolean leap;

        System.out.print("주민등록 번호 입력 (예 : 660510-1321611) : ");
        input = keyboard.nextLine();

        ok = (input.length() == 14 && input.charAt(6) == '-');
        if (ok == true) {
            for (int i = 0; i < num.length; i++) {
                char ch = (i < 6) ? input.charAt(i) : input.charAt(i + 1);
                if (ch >= '0' && ch <= '9') {
                    num[i] = ch - '0';
                } else {
                    ok = false;
                }
            }
        }

        if (ok == false) {
            msg = "[형식 오류] ";
        } else {
            yy = centuryArr[num[6]] + num[0] * 10 + num[1];
            mm = num[2] * 10 + num[3];
            dd = num[4] * 10 + num[5];
            leap = (yy % 4 == 0 && yy % 100 != 0) || yy % 400 == 0;

            switch (mm) {
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                    endDay = 31;
                    break;
                case 4: case 6: case 9: case 11:
                    endDay = 30;
                    break;
                case 2:
                    endDay = leap ? 29 : 28;
                    break;
                default:
                    endDay = 0;
                    break;
            }

            if (dd < 1 || dd > endDay) {
                ok = false;
                msg += "[생년월일 오류] ";
            }

            if (ok) {
                for (int i = 0; i < w.length; i++) {
                    hap += num[i] * w[i];
                }
                v = 11 - hap % 11;
                if (v >= 10) {
                    v -= 10;
                }
                if (v != num[12]) {
                    ok = false;
                    msg += "[검증 코드 오류] ";
                }
            }

            locCode = num[7] * 10 + num[8];
            if (locCode <= 8) {
                loc = "서울특별시";
            } else if (locCode <= 12) {
                loc = "부산광역시";
            } else if (locCode <= 15) {
                loc = "인천광역시";
            } else if (locCode <= 25) {
                loc = "경기도";
            } else if (locCode <= 34) {
                loc = "강원도";
            } else if (locCode <= 39) {
                loc = "충청북도";
            } else if (locCode == 40) {
                loc = "대전광역시";
            } else if (locCode == 44) {
                loc = "충청남도(세종특별자치시)";
            } else if (locCode <= 47) {
                loc = "충청남도";
            } else if (locCode <= 54) {
                loc = "전라북도";
            } else if (locCode <= 64) {
                loc = "전라남도";
            } else if (locCode <= 66) {
                loc = "광주광역시";
            } else if (locCode <= 70) {
                loc = "대구광역시";
            } else if (locCode <= 80) {
                loc = "경상북도";
            } else if (locCode <= 84) {
                loc = "경상남도";
            } else if (locCode == 85) {
                loc = "울산광역시";
            } else if (locCode <= 90) {
                loc = "경상남도";
            } else if (locCode <= 95) {
                loc = "제주특별자치도";
            } else if (locCode == 96) {
                loc = "세종특별자치시";
            } else {
                loc = "알 수 없음";
            }
        }

        System.out.println();
        if (ok == true) {
            System.out.println("올바른 주민등록 번호입니다.");
            System.out.printf("생년월일 : %d년 %d월 %d일\n", yy, mm, dd);
            System.out.printf("성별 : %s (%s)\n", genderArr[num[6]], (num[6] >= 5 && num[6] <= 8) ? "외국인" : "내국인");
            System.out.printf("출생 지역 : %s\n", loc);
            System.out.printf("검증 코드 : %d\n", v);
        } else {
            System.out.println("올바르지 않은 주민등록 번호입니다. " + msg);
        }

        keyboard.close();
    }
}