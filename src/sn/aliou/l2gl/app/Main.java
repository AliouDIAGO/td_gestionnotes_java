package sn.aliou.l2gl.app;

import sn.aliou.l2gl.model.*;
import sn.aliou.l2gl.model.Module;
//import sn.aliou.l2gl.model.Etudiant;
//import sn.aliou.l2gl.model.Note;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("2026-001", "Awa");
        Etudiant e2 = new Etudiant("2026-002");

        Module m1 = new Module("JAVA", "Programmation Java", 2.0);
        Module m2 = new Module("UML", "Modelisation");

        Note note1 = new Note(e1, m1, 17.5);

        System.out.println(e1);
        System.out.println(m1);
        System.out.println(note1);

        System.out.println("\nBILAN TD2:");
        System.out.println("Etudiants créés: " + Etudiant.getCompteur());
        System.out.println("Dernière note: " + note1.getValeur() + "/20");
        System.out.println("Points (coeff): " + note1.points());
    }
}