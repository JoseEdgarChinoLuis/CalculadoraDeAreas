import java.util.Scanner;

public class CalculadoraAreas {
    public static double calcularAreaCirculo(double raio) {
        return 3.14 * raio * raio;
    }
    public static double calcularAreaTriangulo(double altura, double base) {
        return (base * altura) / 2;
    }
    public static double calcularAreaRectangulo(double base, double altura) {
        return (base * altura);
    }
    public static double calcularAreaCuadrado(double lado) {
        return lado * lado;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        System.out.println("   CALCULADORA DE ÁREAS  ");
        System.out.println("1. Área de un círculo");
        System.out.println("2. Área de un triángulo");
        System.out.println("3. Área de un rectángulo");
        System.out.println("4. Área de un cuadrado");
        System.out.print("Selecciona una opción: ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Ingrese el radio del circulo");
                double raio = sc.nextDouble();

                double area = calcularAreaCirculo(raio);
                System.out.println("El area es: " + area);

                break;
                case 2:

                    System.out.println("Ingrese la base del triangulo ");
                    double baseTri = sc.nextDouble();

                    System.out.println("Ingrese la altura del rectangulo ");
                    double alturaTri = sc.nextDouble();

                    double areaTri = calcularAreaTriangulo(baseTri, alturaTri);
                    System.out.println("El area es: " + areaTri);
                    break;

                    case 3:
                        System.out.println("Ingrese la base del rectangulo ");
                        double baseCua = sc.nextDouble();

                        System.out.println("Ingrese la altura del rectangulo ");
                        double alturaCua = sc.nextDouble();

                        double areaCua = calcularAreaRectangulo(baseCua, alturaCua);
                        System.out.println("El area es: " + areaCua);
                        break;

                        case 4:
                            System.out.println("Ingrese el lado del cuadrado ");
                            double ladoCua = sc.nextDouble();

                            double areaCuadrado = calcularAreaCuadrado(ladoCua);
                            System.out.println("El area es: " + areaCuadrado);
                            break;
                            default:
                                System.out.println("Opcion no valida");
        }
    }


}


