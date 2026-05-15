package partie6;
import java.util.*;
public class Bibliotheque {

	    public static void main(String[] args) {

	        ArrayList<Livre> livres = new ArrayList<>();
	        HashSet<String> categories = new HashSet<>();
	        HashMap<String, Livre> emprunts = new HashMap<>();

	        // Ajouter Livres
	        Livre l1 = new Livre("1", "Java", "Auteur1", 2020);
	        Livre l2 = new Livre("2", "Python", "Auteur2", 2019);

	        livres.add(l1);
	        livres.add(l2);

	        // Categories
	        categories.add("Informatique");
	        categories.add("Science");

	        // Emprunts
	        emprunts.put("Mohammed", l1);

	        // Recherche
	        for (Livre l : livres) {
	            if (l.titre.equals("Java")) {
	                System.out.println("Livre trouvé : " + l);
	            }
	        }

	        // Supprimer
	        livres.removeIf(l -> l.isbn.equals("2"));

	        // Afficher
	        System.out.println("Livres disponibles :");
	        for (Livre l : livres) {
	            System.out.println(l);
	        }

	        // Rapport final
	        System.out.println("Rapport final :");
	        System.out.println("Total Livres : " + livres.size());
	        System.out.println("Total catégories : " + categories.size());
	        System.out.println("Total emprunts : " + emprunts.size());
	    }
	
}
