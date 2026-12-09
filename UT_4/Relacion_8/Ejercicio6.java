import UT_4.funcionesarray.BibliotecaArrays;

public class Ejercicio6 {
    public static void main(String[] args) {

        int [] a = UT_4.funcionesarray.BibliotecaArrays.generaArrayInt(0, 190);

        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }

        System.out.println(UT_4.funcionesarray.BibliotecaArrays.maximoArrayInt(a));

       a=UT_4.funcionesarray.BibliotecaArrays.rotaDerechaArrayInt(a, 1);

        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
    }
}
