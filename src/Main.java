import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);



        Double num1;
        Double num2;
        char operation;
        System.out.println("Введите первое число: ");
        num1 = scan.nextDouble();
        System.out.println("Введите знак: ");
        operation = scan.next().charAt(0);
        System.out.println("Введите второе число: ");
        num2 = scan.nextDouble();
        Book book = new Book("Marat", "Maratov", 17);
        book.displayInfo();
        switch (operation){
            case '-':
                System.out.println("Результат:" + subtract(num1, num2));
                break;
            case '+':
                System.out.println("Результат:" + add(num1, num2));
                break;
            case '*':
                System.out.println("Результат:" + umnojenie(num1, num2));
                break;
            case '/':
                if (num2 == 0){
                    System.out.println("На 0 делить нельзя!");
                    break;

                } else {

                    System.out.println("Результат:" + delenie(num1, num2));
                    break;

                }


        }





    }
    public static double add(double a, double b){
        return a + b;
    }
    public static double subtract(double a, double b){
        return a - b;
    }
    public static double delenie(double a, double b){
        return a / b;
    }
    public static double umnojenie(double a, double b){
        return a * b;
    }
}