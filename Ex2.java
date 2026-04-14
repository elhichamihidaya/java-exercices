package tp3;

class Rectangle {
	private double largeur;
	private double hauteur;
	
	public Rectangle(double largeur, double hauteur) {
		this.largeur = largeur;
        this.hauteur = hauteur;
	}
	
	public double surface() {
		return largeur * hauteur;
	}
	
	public double perimetre() {
		return 2*(largeur + hauteur);
	}
}

public class Ex2 {
    public static void main(String[] args) {
    	Rectangle r= new Rectangle(3,6);
    	 System.out.println("Surface="+ r.surface());
    	 System.out.println("Hauteur="+ r.perimetre());
    }
}    

