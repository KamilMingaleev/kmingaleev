public class Main{
	public static void main(String[] args) {
		ItemStorage<Integer> p1 = new ItemStorage<>(100);
		p1.compareWith(100);
		
		ItemStorage<Integer> p2 = new ItemStorage<>(200);
		p2.compareWith(200);
		
		Fraction fraction1 = new Fraction(1,2);
		ItemStorage<Fraction> p3 = new ItemStorage<>(fraction1);
		Fraction fraction2 = new Fraction(1,2);
		p3.compareWith(fraction2);
	}
}