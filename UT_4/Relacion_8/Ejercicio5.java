public class Ejercicio5 {
    public static void main(String[] args) {

        int [] a = {6,78,9};

        int [] b = {3,2,1,4};

        int [] resultado = concatena(a, b);

        for (int i=0;i < resultado.length;i++) {
            System.out.println(resultado[i]);
        }
        
    }
    public static int[] concatena(int[] a, int[] b){    

        int tamaño = a.length + b.length;

        int [] c = new int[tamaño];

        int contador = 0;

        for(int i=0;i<c.length;i++){
            if(i<a.length){
                c[i]=a[i];
            }else{ 
                c[i]=b[contador];
                contador++;
            }
        }
        return c;
    }
}