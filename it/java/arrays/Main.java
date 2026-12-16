package it.java.arrays;

public class Main {
    public static void main(String[] args) {
        int[] myArrays = new int[5]; // dichiarazione di un array di interi con 5 elementi
        // la lunghezza dell'array è fissa e non può essere modificata dopo la creazione
        myArrays[2] = 3; // assegnazione del valore 3 al terzo elemento dell'array
        myArrays[3] = 4; // assegnazione del valore 4 al quarto elemento dell'array

        double[] myDoubleArrays = new double[3]; // dichiarazione di un array di double con 3 elementi
        myDoubleArrays[2] = 1.1; // assegnazione del valore 1.1 al terzo elemento dell'array
        System.out.println("myDoubleArrays[2] = " + myDoubleArrays[2]); // stampa del valore del terzo elemento dell'array

        // Non si può inserire un intero in un array di double, ma si può inserire un double in un array di interi (con perdita di precisione)
        myArrays[0] = (int) 1.1; // assegnazione del valore 1.1 al primo elemento dell'array di interi (con perdita di precisione)
        System.out.println("myArrays[0] = " + myArrays[0]); // stampa del valore del primo elemento dell'array di interi

        // shortcut per dichiarare e inizializzare un array
        int[] myArrays2 = new int[]{1, 2, 3, 4, 5}; // dichiarazione e inizializzazione di un array di interi con 5 elementi
        // per fare ancora più breve si può fare così:
        int[] myArrays3 = {1, 2, 3, 4, 5}; // dichiarazione e inizializzazione di un array di interi con 5 elementi
        System.out.println("La lunghezza dell'array myArrays3 è: " + myArrays3.length); // stampa della lunghezza dell'array

        System.out.println("L'ultimo elemento dell'array myArrays3 è: " + myArrays3[myArrays3.length - 1]); // stampa dell'ultimo elemento dell'array

        int[] newArray;
        newArray = new int[] {1, 2, 3, 4, 5}; // dichiarazione e inizializzazione di un array di interi con 5 elementi
        for (int i = 0; i < newArray.length; i++) {
            System.out.println("newArray[" + i + "] = " + newArray[i]); // stampa di tutti gli elementi dell'array
        }
    }
}
