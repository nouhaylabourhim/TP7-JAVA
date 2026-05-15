package partie3;

public class PropagationExceptions {
	
	public class Main {

	    public static double lireMontant(String valeur) throws NumberFormatException {

	        double montant = Double.parseDouble(valeur);

	        if (montant < 0) {
	            throw new IllegalArgumentException("Montant négatif interdit");
	        }

	        return montant;
	    }

	    public static void main(String[] args) {

	        try {
	            double montant = lireMontant("abc");
	            System.out.println("Montant : " + montant);
	        }

	        catch (NumberFormatException e) {
	            System.out.println("Erreur de format : " + e.getMessage());
	        }

	        catch (IllegalArgumentException e) {
	            System.out.println("Erreur métier : " + e.getMessage());
	        }
	    }
	}

}
