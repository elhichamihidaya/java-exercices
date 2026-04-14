package tp3;

import java.util.Scanner;
import java.util.Random;

class Bonus {
    public static void main(String[] args) {
        Random rand = new Random();
        int nombreADeviner = rand.nextInt(10) + 1;
        Scanner sc = new Scanner(System.in);
        int tentative = 0;
        int choixUtilisateur;

        System.out.println("Jeu : Deviner le nombre:");
        System.out.println("J'ai choisi un nombre entre 1 et 10. Essayez de le deviner !");

        do {
            System.out.print("Entrez votre nombre : ");
            choixUtilisateur = sc.nextInt();

            if (choixUtilisateur < 1 || choixUtilisateur > 10) {
                System.out.println("Veuillez entrer un nombre entre 1 et 10.");
                continue;
            }

            tentative++;

            if (choixUtilisateur < nombreADeviner) {
                System.out.println("Plus grand !");
            } else if (choixUtilisateur > nombreADeviner) {
                System.out.println("Plus petit !");
            } else {
                System.out.println("Bravo ! C'est le nombre.");
            }

        } while (choixUtilisateur != nombreADeviner);

        int score = Math.max(0, 100 - (tentative - 1) * 10);
        System.out.println("Nombre de tentatives : " + tentative);
        System.out.println("Votre score : " + score + "/100");

        sc.close();
    }
}
