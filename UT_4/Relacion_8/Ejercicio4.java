public class Ejercicio4 {
    public static void main(String[] args) {

        int [] num = {6,7,8,9};

        System.out.println(convierteArrayString(num));
        
    }
    public static String convierteArrayString(int [] num){

        //Instanciamos un objeto de la clase StringBuilder

        StringBuilder sb = new StringBuilder();

        //Usando el metodo append() introducimos los valores secuencialmente en el objeto StringBuilder

        for(int i=0;i<num.length;i++){
            sb.append(String.valueOf(num[i]));
        }

        //Devolvemos el String 

        return sb.toString();
    }
}