package tp3;

class Produit {
	private int id;
    private String nom;
    private String description;
    private double prix;
    private int quantite;
    
    public Produit(int id, String nom, String description, double prix, int quantite) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.quantite = quantite;
    }
    public void ajouterProd(int qteAjoutee) {
    	if (qteAjoutee > 0) {
            this.quantite += qteAjoutee;
            System.out.println( "nouvelle quantite de " + nom + " : " + quantite);
    	}    
    }
    public void modifierProd(String nouveauNom, double nouveauPrix) {
        this.nom = nouveauNom;
        this.prix = nouveauPrix;
        System.out.println("Le produit a Ete modifie : " + nom + " coute " + prix + " DH");
    }
    public void supprimerProd() {
        this.quantite = 0;
        System.out.println("le stock du produit " + nom + " a ete vide");
    }
    public int getProduitByID() {
        return this.id;
    }
    public void getAllProduit() {
        System.out.println("Fiche Produit ");
        System.out.println("ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Description : " + description);
        System.out.println("Prix: " + prix + " DH");
        System.out.println("Qte : " + quantite);
    }
}
public class Ex7 {
    public static void main(String[] args) {
        
        Produit p1 = new Produit(101, "PC Portable", "HP EliteBook", 6000.0, 10);

        p1.getAllProduit();
        p1.ajouterProd(5);
        p1.modifierProd("PC Portable Pro", 5800.0);
        System.out.println("ID recupere : " + p1.getProduitByID());
        p1.supprimerProd();
        p1.getAllProduit();
    }
}


