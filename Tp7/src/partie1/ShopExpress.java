package partie1;

public class ShopExpress {
	
	

	    public static double effectuerPaiement(double montant, double solde) {

	        if (montant <= 0) {
	            throw new IllegalArgumentException("Montant invalide : doit être > 0");
	        }

	        if (montant > solde) {
	            throw new IllegalStateException("Solde insuffisant");
	        }

	        solde = solde - montant;
	        return solde;
	    }
	    public static void main(String[] args) {

	        double solde = 500;

	        try {
	            solde = effectuerPaiement(600, solde);
	            System.out.println("Paiement effectué. Nouveau solde : " + solde);
	        }

	        catch (IllegalArgumentException e) {
	            System.out.println("Erreur de saisie : " + e.getMessage());
	        }

	        catch (IllegalStateException e) {
	            System.out.println("Erreur métier : " + e.getMessage());
	        }

	        finally {
	            System.out.println("Fin de la transaction");
	        }
	    }
	
}
