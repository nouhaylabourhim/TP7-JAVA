package partie4;
import java.util.*;
public class MainHashMap {
	
	 public static void main(String[] args) {
	        HashMap<String, Double> notes = new HashMap<>();

	        // Ajouter
	        notes.put("Nouhayla", 12.5);
	        notes.put("Mohammed", 15.0);
	        notes.put("Omar", 10.0);

	        // Afficher
	        System.out.println(notes);

	        // Rechercher
	        System.out.println("Note de  Nouhayla: " + notes.get("Nouhayla"));

	        // Modifier
	        notes.put("Mohammed", 14.0);

	        // Supprimer
	        notes.remove("Omar");

	        // Moyenne
	        double somme = 0;
	        for (double n : notes.values()) {
	            somme += n;
	        }
	        double moyenne = somme / notes.size();
	        System.out.println("Moyenne classe : " + moyenne);
	    }
}
