package partie3;
import java.util.*;
public class MainSet {
	public static void main(String[]args) {
		 HashSet<String> matieres = new HashSet<>();

	        // Ajouter
	        matieres.add("Math");
	        matieres.add("Physique");
	        matieres.add("Math"); // doublon ignoré

	        //  Vérification auto (HashSet supprime doublons)

	        // Afficher
	        System.out.println("matieres");

	        // 4. Copier dans TreeSet
	        TreeSet<String> trie = new TreeSet<>(matieres);

	        // 5. Afficher trié
	        System.out.println(trie);

}}
