package com.ferragnez.party;

// Trasforma un array in una stringa
import java.util.Arrays;
// Permette di scrivere input dal terminale
import java.util.Scanner;

import javax.swing.text.MaskFormatter;

public class CheckGuest {
public static void main(String[] args) {
    // List of invitates
    String[] list = {"Maks", "Dua Lipa", "Paris Hilton", "Manuel Agnelli", "J-Ax", "Francesco Totti", "Ilary Blasi", "Bebe Vio", "Luis", "Pardis Zarei", "Martina Maccherone", "Rachel Zeilic"};
    System.out.println(
        String.format("Lista invitati: %s",
            Arrays.toString(list)
        )
    );

    Scanner input = new Scanner(System.in);
    System.out.println("Write the name that you need search");
    String name = input.nextLine();
    boolean isMember = false; 
    input.close();

    for(int i = 0; i < 12; i++) {
        String thisName = list[i];

        if(name.toLowerCase().trim().equals(thisName.toLowerCase().trim())) {
            isMember = true;
            break;
        }
    }

    if(isMember) {
        System.out.println("You're welcome in the party");
    } else {
        System.out.println("Entraaa? Non penso proprio");
    }


}
}
