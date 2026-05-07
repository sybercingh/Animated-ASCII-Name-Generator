import java.util.Scanner;

public class movingNamePattern {

    // ANSI COLORS
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";

    static String[] colors = {
            RED, GREEN, YELLOW, BLUE, PURPLE, CYAN
    };

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        System.out.println(CYAN + "ENTER YOUR NAME:" + RESET);

        String name = sc.nextLine();

        sc.close();

        int direction = 1;

        // BOUNCE ANIMATION
        while (true) {

            // CLEAR SCREEN
            for (int clear = 0; clear < 45; clear++) {
                System.out.println();
            }

            // COLOR CHANGE
            System.out.print(colors[(Lines.offset / 2) % colors.length]);

            // PRINT NAME
            for (char i : name.toCharArray()) {

                switch (i) {

                    case 'a', 'A' -> Char.a();
                    case 'b', 'B' -> Char.b();
                    case 'c', 'C' -> Char.c();
                    case 'd', 'D' -> Char.d();
                    case 'e', 'E' -> Char.e();
                    case 'f', 'F' -> Char.f();
                    case 'g', 'G' -> Char.g();
                    case 'h', 'H' -> Char.h();
                    case 'i', 'I' -> Char.i();
                    case 'j', 'J' -> Char.j();
                    case 'k', 'K' -> Char.k();
                    case 'l', 'L' -> Char.l();
                    case 'm', 'M' -> Char.m();
                    case 'n', 'N' -> Char.n();
                    case 'o', 'O' -> Char.o();
                    case 'p', 'P' -> Char.p();
                    case 'q', 'Q' -> Char.q();
                    case 'r', 'R' -> Char.r();
                    case 's', 'S' -> Char.s();
                    case 't', 'T' -> Char.t();
                    case 'u', 'U' -> Char.u();
                    case 'v', 'V' -> Char.v();
                    case 'w', 'W' -> Char.w();
                    case 'x', 'X' -> Char.x();
                    case 'y', 'Y' -> Char.y();
                    case 'z', 'Z' -> Char.z();

                    case ' ' -> {
                        System.out.println();
                    }

                    default -> System.out.println("Unsupported Character");
                }
            }

            System.out.print(RESET);

            // BOUNCE LOGIC
            Lines.offset += direction;

            if (Lines.offset >= 40) {
                direction = -1;
            }

            if (Lines.offset <= 0) {
                direction = 1;
            }

            Thread.sleep(90);
        }
    }
}

class Lines {

    static int offset = 0;

    static void space() {
        System.out.print(" ".repeat(offset));
    }

    static void longHorLine() {

        for (int i = 0; i < 6; i++) {

            space();
            System.out.println("***");
        }
    }

    static void longMidHorLine() {

        for (int i = 0; i < 6; i++) {

            space();
            System.out.println(" ".repeat(9) + "***");
        }
    }

    static void longVerLine() {

        space();

        System.out.print("*** ");

        for (int i = 0; i < 6; i++) {
            System.out.print("**");
        }

        System.out.println(" ***");

        space();

        System.out.print("*** ");

        for (int i = 0; i < 6; i++) {
            System.out.print("**");
        }

        System.out.println(" ***");
    }

    static void longMidVerLine() {

        space();

        for (int i = 0; i < 4; i++) {
            System.out.print("**");
        }

        System.out.print(" *** ");

        for (int i = 0; i < 4; i++) {
            System.out.print("**");
        }

        System.out.println();

        space();

        for (int i = 0; i < 4; i++) {
            System.out.print("**");
        }

        System.out.print(" *** ");

        for (int i = 0; i < 4; i++) {
            System.out.print("**");
        }

        System.out.println();
    }

    static void smallVerLine() {

        space();

        System.out.print("*** ");

        for (int i = 0; i < 8; i++) {
            System.out.print("**");
        }

        System.out.println();

        space();

        System.out.print("*** ");

        for (int i = 0; i < 8; i++) {
            System.out.print("**");
        }

        System.out.println();
    }

    static void smallRightVerLine() {

        space();

        for (int i = 0; i < 8; i++) {
            System.out.print("**");
        }

        System.out.println(" ***");

        space();

        for (int i = 0; i < 8; i++) {
            System.out.print("**");
        }

        System.out.println(" ***");
    }

    static void smallHorLine() {

        for (int i = 0; i < 3; i++) {

            space();
            System.out.println("***");
        }
    }

    static void smallRightIncline() {

        for (int i = 1; i < 6; i++) {

            space();

            System.out.print("***");
            System.out.print("  ".repeat(i));
            System.out.println("***");
        }
    }

    static void smallLeftIncline() {

        for (int i = 5; i > 0; i--) {

            space();

            System.out.print("***");
            System.out.print("  ".repeat(i));
            System.out.println("***");
        }
    }

    static void largeRightIncline() {

        for (int i = 1; i < 10; i++) {

            space();

            System.out.print("***");
            System.out.print("  ".repeat(i));
            System.out.println("***");
        }
    }

    static void largestRightIncline() {

        for (int i = 1; i < 9; i++) {

            space();

            System.out.print("  ".repeat(i));
            System.out.println("***");
        }
    }

    static void largestLeftIncline() {

        for (int i = 8; i > 0; i--) {

            space();

            System.out.print("  ".repeat(i));
            System.out.println("***");
        }
    }

    static void largeBox() {

        for (int i = 0; i < 6; i++) {

            space();

            System.out.print("***");
            System.out.print(" ".repeat(14));
            System.out.println("***");
        }
    }

    static void smallBox() {

        for (int i = 0; i < 3; i++) {

            space();

            System.out.print("***");
            System.out.print(" ".repeat(14));
            System.out.println("***");
        }
    }
}

class Char {

    static void a() {

        Lines.longVerLine();
        Lines.smallBox();
        Lines.longVerLine();
        Lines.largeBox();

        System.out.println();
    }

    static void b() {

        Lines.longVerLine();
        Lines.smallBox();
        Lines.longVerLine();
        Lines.smallBox();
        Lines.longVerLine();

        System.out.println();
    }

    static void c() {

        Lines.smallVerLine();
        Lines.longHorLine();
        Lines.smallVerLine();

        System.out.println();
    }

    static void d() {

        Lines.longVerLine();
        Lines.largeBox();
        Lines.longVerLine();

        System.out.println();
    }

    static void e() {

        Lines.smallVerLine();
        Lines.smallHorLine();
        Lines.smallVerLine();
        Lines.smallHorLine();
        Lines.smallVerLine();

        System.out.println();
    }

    static void f() {

        Lines.smallVerLine();
        Lines.smallHorLine();
        Lines.smallVerLine();
        Lines.longHorLine();

        System.out.println();
    }

    static void g() {

        Lines.smallVerLine();
        Lines.smallHorLine();
        Lines.smallBox();
        Lines.longVerLine();

        System.out.println();
    }

    static void h() {

        Lines.largeBox();
        Lines.longVerLine();
        Lines.smallBox();

        System.out.println();
    }

    static void i() {

        Lines.longMidVerLine();
        Lines.longMidHorLine();
        Lines.longMidVerLine();

        System.out.println();
    }

    static void j() {

        Lines.longMidVerLine();
        Lines.longMidHorLine();

        System.out.println();
    }

    static void k() {

        Lines.smallLeftIncline();
        Lines.smallRightIncline();

        System.out.println();
    }

    static void l() {

        Lines.longHorLine();
        Lines.smallVerLine();

        System.out.println();
    }

    static void m() {

        for (int i = 1; i < 6; i++) {

            Lines.space();

            System.out.print("***");
            System.out.print(" ".repeat(i));
            System.out.print("**");
            System.out.print(" ".repeat(11 - i * 2));
            System.out.print("**");
            System.out.print(" ".repeat(i));
            System.out.println("***");
        }

        System.out.println();
    }

    static void n() {

        for (int i = 1; i < 12; i++) {

            Lines.space();

            System.out.print("***");
            System.out.print(" ".repeat(i));
            System.out.print("***");
            System.out.print(" ".repeat(12 - i));
            System.out.println("***");
        }

        System.out.println();
    }

    static void o() {
        d();
    }

    static void p() {

        Lines.longVerLine();
        Lines.smallBox();
        Lines.longVerLine();
        Lines.longHorLine();

        System.out.println();
    }

    static void q() {

        d();

        for (int i = 1; i < 5; i++) {

            Lines.space();

            System.out.print(" ".repeat(i + 16));
            System.out.println("***");
        }

        System.out.println();
    }

    static void r() {

        Lines.longVerLine();
        Lines.smallBox();
        Lines.longVerLine();
        Lines.largeRightIncline();

        System.out.println();
    }

    static void s() {

        Lines.smallVerLine();
        Lines.largestRightIncline();
        Lines.smallRightVerLine();

        System.out.println();
    }

    static void t() {

        Lines.longMidVerLine();
        Lines.longMidHorLine();

        System.out.println();
    }

    static void u() {

        Lines.largeBox();
        Lines.longVerLine();

        System.out.println();
    }

    static void v() {

        for (int i = 1; i < 9; i++) {

            Lines.space();

            System.out.print(" ".repeat(i));
            System.out.print("**");
            System.out.print(" ".repeat(17 - i * 2));
            System.out.println("**");
        }

        System.out.println();
    }

    static void w() {

        for (int i = 1; i < 9; i++) {

            Lines.space();

            System.out.print(" ".repeat(i));
            System.out.print("**");
            System.out.print(" ".repeat(17 - i * 2));
            System.out.print("**");
            System.out.print(" ".repeat(i * 2));
            System.out.print("**");
            System.out.print(" ".repeat(17 - i * 2));
            System.out.println("**");
        }

        System.out.println();
    }

    static void x() {

        for (int i = 1; i < 6; i++) {

            Lines.space();

            System.out.print(" ".repeat(i));
            System.out.print("**");
            System.out.print(" ".repeat(12 - i * 2));
            System.out.println("**");
        }

        for (int i = 6; i > 1; i--) {

            Lines.space();

            System.out.print(" ".repeat(i));
            System.out.print("**");
            System.out.print(" ".repeat(12 - i * 2));
            System.out.println("**");
        }

        System.out.println();
    }

    static void y() {

        v();
        Lines.longMidHorLine();

        System.out.println();
    }

    static void z() {

        Lines.smallRightVerLine();
        Lines.largestLeftIncline();
        Lines.smallVerLine();

        System.out.println();
    }
}

