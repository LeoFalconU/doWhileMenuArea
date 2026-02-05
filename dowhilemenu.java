import java.util.Scanner;

public class dowhilemenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char respuesta = 'n';
        double area = 0;
        double base = 0;
        double altura = 0;
        double lado = 0;
        final double PI = 3.14;
        double radio = 0;


        do { 
            int menu;
            System.out.println(" ");
            System.out.println("Bienvenido, elige una opcion");
            System.out.println("1 - Calcular el area de un cuadrado");
            System.out.println("2 - Calcular el area de un triangulo");
            System.out.println("3 - Calcular el area de un circulo");
            System.out.println(" ");
            
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("Ingresa el lado del cuadrado");
                    lado = sc.nextDouble();
                    area = lado * lado;
                    System.out.println("El area del cuadrado es: " + area);
                    System.out.println(" ");
                    break;
                case 2:
                    System.out.println("Ingresa la base del triangulo");
                    base = sc.nextDouble();
                    System.out.println("Ingresa la altura del triangulo");
                    altura = sc.nextDouble();
                    System.out.println("El area del triangulo es: " + area);
                    System.out.println(" ");
                    area = (base*altura) / 2;
                    break;
                case 3:
                    System.out.println("Ingresa el radio del circulo");
                    radio = sc.nextDouble();
                    area = PI* (radio*radio);
                    System.out.println("El area del circulo es: " + area);
                    System.out.println(" ");
                    break;
                    default:
                        System.out.println("Opcion no valida, intenta otra opcion :(" );
                        System.out.println(" ");
                    break;
            }

System.out.println("Para finalizar con el programa, escribe la letra s ");
respuesta = sc.next().charAt(0);
        } while (respuesta != 's');



    }
    
}
