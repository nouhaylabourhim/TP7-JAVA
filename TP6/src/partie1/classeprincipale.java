package partie1;
import java.util.*;

public class classeprincipale {
	
public static void main(String[] args) {
		
		ArrayList<Etudiant> liste =new  ArrayList<>();
		//Ajouter 5 etudiants 
		liste.add(new Etudiant(1,"Nouhayla",19.00));
		liste.add(new Etudiant(2,"Mohammed",17.00));
		liste.add(new Etudiant(2,"Salam",15.00));
		liste.add(new Etudiant(2,"Farida",13.00));
		liste.add(new Etudiant(2,"Anass",12.00));
		//Afichage de tous les etudiants
		System.out.println("Liste des étudiants :");
		for (Etudiant e: liste) {
			System.out.println(e);
		}
		//Rechercher un etudiant par son nom
		  String nomRecherche = "Nouhayla";
	        for (Etudiant e : liste) {
	            if (e.nom.equals(nomRecherche)) {
	                System.out.println("Trouvé : " + e);
	            }
	        }
	    //Supprimer par id
	        liste.removeIf(e -> e.id == 3);
	        liste.removeIf(e -> e.id == 3);
	    //Trier par moyenne
	        liste.sort(Comparator.comparingDouble(e -> e.moyenne));
	    //Meilleure moyenne
	        Etudiant max = Collections.max(liste, Comparator.comparingDouble(e -> e.moyenne));
	        System.out.println("Meilleur étudiant : " + max);
	}

}
