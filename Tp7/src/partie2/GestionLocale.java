package partie2;

public class GestionLocale {
	public static double lireMontant(String valeur) {

	    try {
	        double montant = Double.parseDouble(valeur);

	        if (montant < 0) {
	            throw new IllegalArgumentException("Montant négatif interdit");
	        }

	        return montant;
	    }

	    catch (NumberFormatException e) {
	        System.out.println("Erreur : valeur non numérique");
	        return 0; // valeur par défaut
	    }

	    catch (IllegalArgumentException e) {
	        System.out.println(e.getMessage());
	        return 0;
	    }
	}

}
