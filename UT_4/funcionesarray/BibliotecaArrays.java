package UT_4.funcionesarray;

public class BibliotecaArrays {

    public static int[] generaArrayInt(int min, int max) {

        int[] a = new int[10];

        for (int i = 0; i < a.length; i++) {
            a[i] = (int) (Math.random() * (max - min) + min);
        }
        return a;
    }

    public static int minimoArrayInt(int[] a) {
        int resultado = a[0];
        for (int i = 0; i < a.length; i++) {
            if (resultado > a[i]) {
                resultado = a[i];
            }
        }
        return resultado;
    }

    public static int maximoArrayInt(int[] a) {
        int resultado = a[0];
        for (int i = 0; i < a.length; i++) {
            if (resultado < a[i]) {
                resultado = a[i];
            }
        }
        return resultado;
    }

    public static int mediaArrayInt(int[] a) {
        int resultado = 0;
        for (int i = 0; i < a.length; i++) {
            resultado += a[i];
        }
        return (resultado / a.length);
    }

    public static String estaEnArrayInt(int[] a, int b) {
        int contador = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == b) {
                contador++;
            }
        }
        if (contador > 0) {
            return "Está dentro " + contador + " veces.";
        } else
            return "No está dentro del Array.";
    }

    public static int posicionEnArray(int[] a, int b) {
        int i = 0;
        while (i < a.length && a[i] != b) {
            i++;
        }
        return i;
    }

    public static int[] volteaArrayInt(int[] a) {
        int[] aux = new int[a.length];
        int contador = 0;
        for (int i = a.length; i <= 0; i--) {
            aux[i] = a[contador];
            contador++;
        }
        return aux;
    }

    public static int[] rotaIzquierdaArrayInt(int[] a, int n) {
        for (int j = 0; j < n; j++) {
            int primero = a[0];
            for (int i = 0; i < a.length - 1; i++) {
                a[i] = a[i + 1];
            }
            a[a.length - 1] = primero;
        }
        return a;
    }

    public static int [] rotaDerechaArrayInt(int [] a,int n){
        for (int j = 0; j < n; j++) {
            int ultimo = a[a.length - 1];          
            for (int i = a.length - 1; i > 0; i--) {
                a[i] = a[i - 1];                   
            }
            a[0] = ultimo;    
        }
        return a;
    }
        
}