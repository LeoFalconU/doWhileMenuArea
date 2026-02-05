import java.util.Scanner;

public class dowhilemenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char respuesta = 's';
        double area;
        double base;
        double altura;
        double lado;
        final double PI = 3.14;
        double radio;


        do { 
            int menu;
            System.out.println("Bienvenido, elige una opcion");
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("Ingresa el lado del cuadrado");
                    lado = sc.nextInt();
                    area = lado * lado;
                    System.out.println("El area del cuadrado es: " + area);
                    break;
                case 2:
                    System.out.println("Ingresa la base del triangulo");
                    base = sc.nextDouble();
                    System.out.println("Ingresa la altura del triangulo");
                    altura = sc.nextDouble();
                    System.out.println("El area del triangulo es: " + area);
                    area = (base*altura) / 2;
                    break;
                case 3:
                    System.out.println("Ingresa el radio del circulo");
                    radio = sc.nextDouble();
                    area = PI* (radio*radio);

                    default:
                    break;
            }


respuesta = sc.next().charAt(0);
        } while (respuesta != 's');



    }
    
}
