import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Пример Первый.\nВведите x:");
        int x = scan.nextInt();
        Primery p = new Primery(x, 3, 5);
        p.Sum();

        System.out.println("Пример Второй.\nВведите a:");
        double a = scan.nextDouble();
        System.out.println("Введите b:");
        double b = scan.nextDouble();
        Primery r = new Primery(a, b);
        r.Divisn();


        System.out.println("Пример Третий с факториалом.\nВведите a:");
        int A = scan.nextInt();
        System.out.println("Введите b:");
        int B = scan.nextInt();
        System.out.println("Введите x:");
        int X = scan.nextInt();
        Primery i = new Primery(X, A, B);
        i.Factorial();
    }
}

class Primery {
    double x;
    double a;
    double b;

    Primery(double x, double a, double b) {
        this.x = x;
        this.a = a;
        this.b = b;
    }

    Primery(double a, double b) {
        this.a = a;
        this.b = b;
    }

    void Sum() {
        System.out.println("Результат первого выражения:");
        System.out.println(this.a * this.x + this.b);
    }

    void Divisn() {
        if (this.a == this.b) {
            System.out.println("Ошибка деление на ноль");
        } else {
            System.out.println("Результат второго выражения:");
            double result = (this.a + this.b) / (this.a - this.b);
            System.out.println(result);
        }
    }

    void Factorial() {
        double perem = this.a * this.x / this.b;

        int result = 1;
        for (int i = 2; i <= perem; i++) {
            result *= i;
        }
        System.out.println("Результат третьего выражения с факториалом:");
        System.out.println(result);

    }
}