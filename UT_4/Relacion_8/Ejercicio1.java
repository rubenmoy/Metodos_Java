import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un numero por teclado: ");

        int numero = sc.nextInt();

        System.out.println(convierteEnPalotes(numero));

        sc.close();
        
    }

    public static String convierteEnPalotes(int n) {
    String numero = String.valueOf(n);
    //"7200"
    String resultado = "";

    for (int i = 0; i < numero.length(); i++) {

        int digito = Character.getNumericValue(numero.charAt(i)); 
        //Metemos en digito el valor numerico del caracter 1

        for (int j = 0; j < digito; j++) {
            resultado = resultado.concat("|");           
        }
        //Cuando se llegue al final se pone -
        if (i < numero.length() - 1) {
            resultado = resultado.concat("-");                  
        }
    }
    return resultado;
}
}