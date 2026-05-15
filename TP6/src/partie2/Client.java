package partie2;
import java.util.*;
public class Client {
	protected int numero;
	protected String nom;
	
	public Client(int numero, String nom) {
	        this.numero = numero;
	        this.nom = nom;
	    }
	public String toString() {
		return numero +" - "+nom;
	}
	

public static void main(String[] args) {
    LinkedList<Client> file = new LinkedList<>();

    // Ajouter
    file.add(new Client(1, "salman"));
    file.add(new Client(2, "rajae"));

    // Afficher
    System.out.println(file);

    //SErvir premier
    file.poll();

    // Ajouter fin
    file.add(new Client(3, "Omar"));

    // Tête
    System.out.println("Premier Client : " + file.peek());
}
}