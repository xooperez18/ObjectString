/**
 * Clase principal del proyecto que muestra el uso del Object String
 * @version 1.0
 * @author Xochitl Pérez Antonel
 */
public class Main {

    /**
     * Método principal de la aplicación
     * @param args --- Argumentos de línea de comandos  (no se usa en es aplicación)
     */
    public static void main(String[] args) {

        // == Manejo de Object String en Java ==

        //String literal (Usa el string Pool)
        String x1 = "Hola";
        String x2 = "Hola";
        System.out.println("s1 == s2 ---- " + (x1 == x2)); //true -- ambos apuntan al mismo objeto en el string Pool

        //String creado con new (nuevo objeto en memoria heap)
        String x3 = new String("Hola");
        System.out.println("s1 == s3 -----" + (x1 == x3)); // false diferente referencia
        System.out.println("s.equals(s3) ---- "+ x1.equals(x3)); // true --- contenido igual

        //Inmutabilidad de String
        String texto = "Java";
        texto.concat("es genial"); //No modifica el original
        System.out.println("\nTexto original inmutable "+ texto); //sigue siendo "Java"
        texto = texto.concat("es genial"); //reasignación en memoria
        texto += "es genial +++"; //reasignación de valor en memoria
        texto += "en web";//reasignación de valor en memoria
        texto += " y en aplicación";//reasignación de valor en memoria
        texto += " de escritorio";//reasignación de valor en memoria
        texto = texto.replace("+++", "ffff");
        System.out.println("Texto reasignado: " + texto);

        //Problema de concatenación de bucles
        String concatMal = "";
        for(int i = 0; i < 5; i ++){
           concatMal += i + "";
        }
        System.out.println("\nConcatenación ineficiente: " + concatMal);

        //Comparación de rendimiento ejemplo básico
        long inicio1 = System.nanoTime();
        String test1 = "";
        for (int i = 0; i< 1000; i++){
            test1 += i; //mala práctica
        }
        long fin1 = System.nanoTime();
        long inicio2 = System.nanoTime();
        StringBuilder test2 = new StringBuilder();
        for (int i = 0; i < 1000; i++){
            test2.append(i);
        }

        long fin2 = System.nanoTime();
        System.out.println("\nTiempo concatenación con String(ns) = " + (fin1 - inicio1));
        System.out.println("Tiempo concatenación con StringBuilder (ns): " + (fin2 - inicio2));

        //StringBuffer  (similar a StringBuilder  pero sincronizado -- seguro en hilos)
        StringBuffer sbf = new StringBuffer("Tread-Safe");
        sbf.append("pero mas lento");
        System.out.println("\nUso de StringBuffer: "+sbf);

        // === Ejercicio String Pool y Heap

        //Declaración de Strings
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java") ;
        String s4 = new String("Java") ;;
        String s5 = new String("Java").intern();

        //Comparaciones con ==
        System.out.println("s1 == s2 ----" +(s1 == s2)); //Pool
        System.out.println("s1 == s3 ----" + (s1 == s3)); // Heap vs Pool
        System.out.println("s3 == s4 ----" + (s3 == s4)); //Heap distintos
        System.out.println("s1 == s5 ----" + (s1 == s5)); //Pool despues de inter()

        //Comparaciones con equals()
        System.out.println("\ns1.equals(s2) ----"+ s1.equals(s2));
        System.out.println("s1.equals(s3) ----" + s1.equals(s3));
        System.out.println("s3.equals(s4) ----" + s3.equals(s4));
        System.out.println("s1.equals(s5) ----" + s1.equals(s5));

        //Reasignación y concatenación

        s3 = s3 + "Programming "; //Crea un objeto
        System.out.println("\nDespues de concatenar s3: " + s3);
        System.out.println("s3 == s4 ----" + (s3 == s4)); // Ahora son distintos

        //Internación despues de concatenación
        String s6 = s3.intern();
        System.out.println("s6 (intern de s3): " + s6);
        System.out.println("s6 == s1 --- " + (s6 == s1)); //false por que el contenido es diferente




    }
}