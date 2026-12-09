import javax.swing.JOptionPane;

public class Ejercicio2 {
    public static void main(String[] args) {
        int numero=Integer.parseInt(JOptionPane.showInputDialog("Introduce un numero"));
        System.out.println(convierteEnPalabras(numero));
    }
    public static String convierteEnPalabras(int n) {

    String [] numeros = {"cero","uno","dos","tres","cuatro","cinco","seis","siete","ocho","nueve"};
    String numero = String.valueOf(n);
    String resultado = "";

    //Recorremos la cadena de números
    for (int i = 0; i < numero.length(); i++) {

        //Metemos en digito el valor numerico del caracter i
        int digito = Character.getNumericValue(numero.charAt(i)); 
    
        //En resultado , en orden , se introduce el digito correspondiente en la cadena resultado
        resultado = resultado.concat(numeros[digito]);

        //Cuando se llegue al final se pone ,
        if (i < numero.length() - 1) {
            resultado = resultado.concat(",");                  
        }
    }
    return resultado;
    }
}