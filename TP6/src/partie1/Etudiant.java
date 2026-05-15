package partie1;
public class Etudiant {
	protected int Id;
	protected String nom;
	protected double moyenne;
	protected int id;
	
	public Etudiant(int Id,String nom,double moyenne) {
		this.Id=Id;
		this.nom=nom;
		this.moyenne=moyenne;
	}
	public void afficher() {
		System.out.println(Id+" ,"+nom+" ,"+moyenne+"\n");
	}
	
	
	
	}

