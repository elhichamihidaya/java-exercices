package tp3;
class CompteBancaire {
	private String numero;
	private double solde;
	
	public CompteBancaire(String numero, double solde) {
		this.numero=numero;
		this.solde=solde;
	}
	public void deposer(double montant) {
		if(montant>0)
			solde+= montant;
	}
	
	public void retirer(double montant) {
		if (montant > 0 && montant <= solde) {
            solde -= montant;
        } else {
            System.out.println("Solde insuffisant !");
        }
	}
	
	public void transferer(CompteBancaire c, double montant) {
		if(montant>0 && montant <= solde) {
			this.solde -= montant;
			c.solde+= montant;
		}else {
			System.out.println("Transfert impossible !");
		}
	}
	
	public void afficherSolde() {
        System.out.println("Compte " + numero + " | Solde = " + solde);
    }
}
public class Ex5 {
    public static void main(String[] args) {
		CompteBancaire c1 = new CompteBancaire("C1", 5000);
		CompteBancaire c2 = new CompteBancaire("C2", 1000);
        
        c1.afficherSolde();
        c2.afficherSolde();
        
        c1.deposer(5000);
        c1.afficherSolde();
        
        c1.retirer(3000);
        c1.afficherSolde();
        
        c1.transferer(c2, 4000);

        c1.afficherSolde();
        c2.afficherSolde();
	}
}
