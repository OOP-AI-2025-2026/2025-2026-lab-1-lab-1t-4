import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Выберите метод:");
        System.out.println("1. icyHot");
        System.out.println("2. in1020");
        System.out.println("3. hasTeen");
        System.out.println("4. sleepIn");
        System.out.println("5. monkeyTrouble");
        System.out.println("6. posNeg");
        System.out.println("7. arrayCount9");
        System.out.println("8. arrayFront9");
        System.out.println("9. array123");
        System.out.println("10. helloName");
        System.out.println("11. lastTwo");
        System.out.println("12. middleTwo");
        System.out.println("0. Выход");

        Main main = new Main();
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Введите temp1: ");
                int t1 = sc.nextInt();
                System.out.print("Введите temp2: ");
                int t2 = sc.nextInt();
                System.out.println("icyHot: " + main.icyHot(t1, t2));
                break;
            case 2:
                System.out.print("Введите a: ");
                int a = sc.nextInt();
                System.out.print("Введите b: ");
                int b = sc.nextInt();
                System.out.println("in1020: " + main.in1020(a, b));
                break;
            case 3:
                System.out.print("Введите a: ");
                int h1 = sc.nextInt();
                System.out.print("Введите b: ");
                int h2 = sc.nextInt();
                System.out.print("Введите c: ");
                int h3 = sc.nextInt();
                System.out.println("hasTeen: " + main.hasTeen(h1, h2, h3));
                break;
            case 4:
                System.out.print("Будний день (true/false): ");
                boolean wd = sc.nextBoolean();
                System.out.print("Отпуск (true/false): ");
                boolean vac = sc.nextBoolean();
                System.out.println("sleepIn: " + main.sleepIn(wd, vac));
                break;
            case 5:
                System.out.print("aSmile (true/false): ");
                boolean aSmile = sc.nextBoolean();
                System.out.print("bSmile (true/false): ");
                boolean bSmile = sc.nextBoolean();
                System.out.println("monkeyTrouble: " + main.monkeyTrouble(aSmile, bSmile));
                break;
            case 6:
                System.out.print("Введите a: ");
                int p1 = sc.nextInt();
                System.out.print("Введите b: ");
                int p2 = sc.nextInt();
                System.out.print("negative (true/false): ");
                boolean neg = sc.nextBoolean();
                System.out.println("posNeg: " + main.posNeg(p1, p2, neg));
                break;
            case 7:
                System.out.print("Введите длину массива: ");
                int n = sc.nextInt();
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }
                System.out.println("arrayCount9: " + main.arrayCount9(arr));
                break;
            case 8:
                System.out.print("Введите длину массива: ");
                int n2 = sc.nextInt();
                int[] arr2 = new int[n2];
                for (int i = 0; i < n2; i++) {
                    arr2[i] = sc.nextInt();
                }
                System.out.println("arrayFront9: " + main.arrayFront9(arr2));
                break;
            case 9:
                System.out.print("Введите длину массива: ");
                int n3 = sc.nextInt();
                int[] arr3 = new int[n3];
                for (int i = 0; i < n3; i++) {
                    arr3[i] = sc.nextInt();
                }
                System.out.println("array123: " + main.array123(arr3));
                break;
            case 10:
                System.out.print("Введите имя: ");
                String name = sc.next();
                System.out.println("helloName: " + main.helloName(name));
                break;
            case 11:
                System.out.print("Введите строку: ");
                String s1 = sc.next();
                System.out.println("lastTwo: " + main.lastTwo(s1));
                break;
            case 12:
                System.out.print("Введите строку: ");
                String s2 = sc.next();
                System.out.println("middleTwo: " + main.middleTwo(s2));
                break;
            case 0:
                System.out.println("Выход");
                break;
            default:
                System.out.println("Неверный выбор");
        }

        sc.close();
    }

    // ======== Logical operations ========
    public boolean icyHot(int temp1, int temp2) {
        return (temp1 < 0 && temp2 > 100) || (temp2 < 0 && temp1 > 100);
    }

    public boolean in1020(int a, int b) {
        return (a >= 10 && a <= 20) || (b >= 10 && b <= 20);
    }

    public boolean hasTeen(int a, int b, int c) {
        return isTeen(a) || isTeen(b) || isTeen(c);
    }

    private boolean isTeen(int x) {
        return x >= 13 && x <= 19;
    }

    // ======== Boolean expressions ========
    public boolean sleepIn(boolean weekday, boolean vacation) {
        return !weekday || vacation;
    }

    public boolean monkeyTrouble(boolean aSmile, boolean bSmile) {
        return aSmile == bSmile;
    }

    public boolean posNeg(int a, int b, boolean negative) {
        if (negative) {
            return a < 0 && b < 0;
        }
        return (a < 0 && b > 0) || (a > 0 && b < 0);
    }

    // ======== Loops and Arrays ========
    public int arrayCount9(int[] nums) {
        int count = 0;
        for (int n : nums) {
            if (n == 9) count++;
        }
        return count;
    }

    public boolean arrayFront9(int[] nums) {
        int len = Math.min(nums.length, 4);
        for (int i = 0; i < len; i++) {
            if (nums[i] == 9) return true;
        }
        return false;
    }

    public boolean array123(int[] nums) {
        for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i] == 1 && nums[i + 1] == 2 && nums[i + 2] == 3) return true;
        }
        return false;
    }

    // ======== Strings ========
    public String helloName(String name) {
        return "Hello " + name + "!";
    }

    public String lastTwo(String str) {
        if (str.length() < 2) return str;
        return str.substring(0, str.length() - 2)
                + str.charAt(str.length() - 1)
                + str.charAt(str.length() - 2);
    }

    public String middleTwo(String str) {
        int mid = str.length() / 2;
        return str.substring(mid - 1, mid + 1);
    }
}
