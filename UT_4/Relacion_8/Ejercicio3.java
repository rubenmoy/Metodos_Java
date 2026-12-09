import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        char a;

        int b;

        System.out.println("Introduce un caracter por teclado");

        a = sc.nextLine().charAt(0);

        System.out.println("Introduce un numero por teclado");

        b = sc.nextInt();

        linea(a, b);

        sc.close();
    }
    public static void linea(char caracter,int filas){

        for(int i=0;i < filas;i++){
            for(int j=i;j < filas;j++){
                System.out.print(caracter);
            }
            System.out.println();
        }
    }
}
