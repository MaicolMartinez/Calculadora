import java.util.Scanner;


public class App {
    public static void main(String[] args) {
        var input = new Scanner(System.in);



        mostrarMenu(input);


        input.close();
    }


    private static void mostrarMenu(Scanner sc){

         var salir = false;
        do {
        System.out.println("Bienvenidos a la calculadora modular :.");
        System.out.println("======================================");
        System.out.println("""                
                1. Suma
                2. Resta
                3. Multiplicación
                4. División
                5. Modulo
                6. Salir
                """);
        var opcion = leerEntero(sc, "Ingrese la opción deseada: ");

        switch (opcion) {
                case 1:
                suma(sc);
                break;
                case 2:
                resta(sc);
                break;
                 case 3:
                multiplicacion(sc);
                break;
                 case 4:
                division(sc);
                break;
                 case 5:
                modulo(sc);
                break;
                    case 0:
                System.out.println("¡Saliendo de la app!");
                salir = true;

                break;
            default:
                System.out.println("Opcion invalida");
                break;
        }
    } while (!salir);{}
        System.out.println("Hasta pronto");
    }

    private static int leerEntero(Scanner input, String mensaje){
        System.out.print(mensaje);
        var entrada = input.nextInt();
        input.nextLine();
       return entrada;
        
    }




    private static void suma(Scanner input){
        System.out.println(".: Suma :. \n");

            var num1 = leerEntero(input, "Ingrese el primer número: ");
            var num2 = leerEntero(input, "Ingrese el segundo número: ");
            
            
            var resultado = num1 + num2;        

            System.out.printf("El resultado de la suma es %,d%n", resultado);


            System.out.println("Presione enter para continuar...");
            input.nextLine();
    }


    private static void resta(Scanner input){
        System.out.println(".: Resta :. \n");
        var num1 = leerEntero(input, "Ingrese el primer número: ");
        var num2 = leerEntero(input, "Ingrese el segundo número: ");

        var resultado = num1 - num2;

        System.out.printf("El resultado de la resta es %,d%n", resultado);

        System.out.println("Presione enter para continuar...");
        input.nextLine();


    }

    private static void multiplicacion(Scanner input){
        System.out.println(".: Multiplicación :. \n");
            var num1 = leerEntero(input, "Ingrese el primer número: ");
            var num2 = leerEntero(input, "Ingrese el segundo número: ");
    
            var resultado = num1 * num2;
    
            System.out.printf("El resultado de la multiplicación es %,d%n", resultado);
    
            System.out.println("Presione enter para continuar...");
            input.nextLine();
    }

    private static void division(Scanner input){
        System.out.println(".: División :. \n");
            var num1 = leerEntero(input, "Ingrese el primer número: ");
            var num2 = leerEntero(input, "Ingrese el segundo número: ");
    
            if (num2 == 0) {
                System.out.println("Error: No se puede dividir por cero.");
            } else {
                var resultado = (double) num1 / num2;
                System.out.printf("El resultado de la división es %.2f%n", resultado);
            }
    
            System.out.println("Presione enter para continuar...");
            input.nextLine();

    }

    private static void modulo( Scanner input){
        System.out.println(".: Modulo :. \n");
            var num1 = leerEntero(input, "Ingrese el primer número: ");
            var num2 = leerEntero(input, "Ingrese el segundo número: ");
    
            if (num2 == 0) {
                System.out.println("Error: No se puede calcular el módulo con divisor cero.");
            } else {
                var resultado = num1 % num2;
                System.out.printf("El resultado del módulo es %,d%n", resultado);
            }
    
            System.out.println("Presione enter para continuar...");
            input.nextLine();

    }
}
