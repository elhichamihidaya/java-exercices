package tp3;
class Point {
	
		private double x;
		private double y;
		
		public Point() {
			x=0;
			y=0;
		}
		
		public Point(double x, double y) {
			this.x = x;
			this.y = y;
		}
		
		public void afficher() {
			System.out.println("Point(" + x + "," +y + ")");
		}
		 
		public void deplacer(double dx, double dy) {
			x += dx;
			y += dy;
		}
		public double distanceOrigine() {
			return Math.sqrt(x*x + y*y);
		}
		
		public double distancedeuxpoints(Point p) {
			double dx= p.x - this.x;
			double dy= p.x - this.y;
			return Math.sqrt(dx*dx + dy*dy);
		}
		
}
public class Ex1 {
    public static void main(String[] args) {

        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);
        
        p1.afficher();
        p2.afficher();
        
        p2.deplacer(1, 1);
        p2.afficher();
        
        System.out.println("Distance d'origine: " + p2.distanceOrigine());
        
        double d = p1.distancedeuxpoints(p2);

        System.out.println("Distance entre les deux points = " + d);
        
    }
}