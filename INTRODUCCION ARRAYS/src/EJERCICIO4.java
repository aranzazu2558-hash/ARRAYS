public class EJERCICIO4 {
    public static void main( String[] args){
        int[] data = new int[5];
        data[0] = 2;
        data[1] = 54;
        data[2] = 5*6;

        System.out.println("data[0]" + data[0]);
        System.out.println("data[1]" + data[1]);
        System.out.println("data[2]" + data[2]);
        System.out.println("data[3]" + data[3]);
        System.out.println("data[4]" + data[4]);
    }
}
//  El código crea un arreglo de cinco enteros y asigna valores solo a los tres primeros elementos. En Java, los elementos no inicializados de un arreglo numérico se llenan automáticamente con cero, por lo que las posiciones restantes mantienen ese valor. Finalmente, el programa imprime el contenido de cada posición del arreglo, mostrando los valores asignados (2, 54 y 30) y ceros en las posiciones que no fueron modificadas.