package test;

import entities.*;
import java.util.Scanner;

public class TestBibliotheque {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Capacité de la bibliothèque : ");
        int n = sc.nextInt();
        sc.nextLine(); // vider le buffer

        Bibliotheque biblio = new Bibliotheque(n);

        // Initialisation avec deux documents
        biblio.ajouter(new Livre("Java pour débutants", "Dupont", 350));
        biblio.ajouter(new Revue("Science et Vie", 8, 2023));

        int choix;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Afficher tous les documents");
            System.out.println("2. Ajouter un document");
            System.out.println("3. Supprimer un document");
            System.out.println("4. Rechercher un document par numEnreg");
            System.out.println("5. Afficher tous les auteurs");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    biblio.afficherDocuments();
                    break;
                case 2:
                    System.out.print("Type (1: Livre, 2: Revue) : ");
                    int type = sc.nextInt(); sc.nextLine();
                    if (type == 1) {
                        System.out.print("Titre : "); String titre = sc.nextLine();
                        System.out.print("Auteur : "); String auteur = sc.nextLine();
                        System.out.print("Nb pages : "); int nb = sc.nextInt(); sc.nextLine();
                        biblio.ajouter(new Livre(titre, auteur, nb));
                    } else {
                        System.out.print("Titre : "); String titre = sc.nextLine();
                        System.out.print("Mois : "); int mois = sc.nextInt();
                        System.out.print("Année : "); int annee = sc.nextInt(); sc.nextLine();
                        biblio.ajouter(new Revue(titre, mois, annee));
                    }
                    break;
                case 3:
                    System.out.print("Numéro d'enregistrement à supprimer : ");
                    int num = sc.nextInt(); sc.nextLine();
                    Document doc = biblio.document(num);
                    if (doc != null && biblio.supprimer(doc)) {
                        System.out.println("Document supprimé.");
                    } else {
                        System.out.println("Document introuvable.");
                    }
                    break;
                case 4:
                    System.out.print("Numéro d'enregistrement : ");
                    int numRecherche = sc.nextInt(); sc.nextLine();
                    Document d = biblio.document(numRecherche);
                    System.out.println((d != null) ? d : "Aucun document trouvé.");
                    break;
                case 5:
                    biblio.afficherAuteurs();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 0);

        sc.close();
    }
}
