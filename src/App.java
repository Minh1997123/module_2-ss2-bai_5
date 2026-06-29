import java.util.Scanner;

public class App {
    public static String numberToString(int number) {
        String words = "";
        switch (number) {
            case 1:
                words = "mot ";
                break;
            case 2:
                words = "hai ";
                break;
            case 3:
                words = "ba ";
                break;
            case 4:
                words = "bon ";
                break;
            case 5:
                words = "nam ";
                break;
            case 6:
                words = "sau ";
                break;
            case 7:
                words = "bay ";
                break;
            case 8:
                words = "tam ";
                break;
            case 9:
                words = "chin ";
                break;
            default:
                break;
        }
        return words;
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("moi nhap so : ");
        int number = Integer.parseInt(scanner.nextLine());

        if (number < 100 || number > 999) {
            System.out.println("so nhap vao khong hop le");
            return;
        }
        int hundred = number / 100;
        int tens = (number % 100) / 10;
        int units = number % 10;

        String words = numberToString(hundred) + "tram ";

        if (tens == 0 && units == 0) {
            System.out.println(words);
            return;
        }

        if (tens == 0) {
            words = words + "le ";
        } else if (tens == 1) {
            words = words + "mười ";
        } else {
            words = words + numberToString(tens) + "muoi ";
        }

        if (units != 0) {
            words = words + (units == 5 && tens != 0 ? "lam" : numberToString(units));
        }

        System.out.println(words);
        scanner.close();
    }
}
