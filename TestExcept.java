import java.util.Scanner;

public class TestExcept{
    static Scanner sc = new Scanner(System.in);
      public static void main(String[] args) {
        int a = leerEntero("Digite el numerador");
        int b =  leerEntero("Digite el denominador");
        System.out.println("El resultado es: " + a/b);
      }
        // ====== Utilidades (ya implementadas, no es necesario modificarlas) ======
    static int leerEntero(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                //e.printStackTrace();
                System.out.println("Por favor digite un numero entero");
            }
        }
    }

    static double leerDecimal(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
            } catch (Exception e) {
                System.out.println("Ingrese un número válido (ej: 1500.50).");
            }
        }
    }

    static String leerTexto(String msg) {
        String valor;
        do {
            System.out.print(msg);
            valor = sc.nextLine().trim();
            if (valor.isEmpty()) System.out.println("Este campo no puede quedar vacío.");
        } while (valor.isEmpty());
        return valor;
    }
}