public class Main {
    public static void main(String[] args) {
        ej1();
    }

    public static void ej1() {
        //imprime del 1 al 100, pero:

        //múltipos de 3 = "Fizz"
        //múltipos de 5 = "Buzz"
        //ambos = "FizzBuzz"

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            }
            else if (i % 3 == 0) {
                System.out.println("Fizz");
            }
            else if (i % 5 == 0) {
                System.out.println("Buzz");
            }
            else {
                System.out.println(i);
            }
        }
    }

    public static void ej2() {
        String s = "hola";
        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i));
        }
        for (char c : s.toCharArray()) {
            System.out.println(c);
        }

        String a ="";
        int contador = 0;
        String vocalesValidas = "aeiouAEIOUáéíóúÁÉÍÓÚ";
        for (char c : s.toCharArray()) {

        }
    }

    public static void ej3() {
        String s = "Buenas tardes cómo está usted";
        //invertir cadena
        //Resultado: detsu átse omóc  sedrat saneuB

        String resultado = ""; //

        for (int i = s.length() - 1; i >= 0; i--) {
            // Cogemos la letra de la posición 'i' y la pegamos al resultado
            char letra = s.charAt(i);
            resultado = resultado + letra;
        }

        System.out.println(resultado);
    }
}