import java.util.Objects;


public class Fraction extends Number{
	private int numerator;
	private int denominator;
	public Fraction(int numerator, int denominator) throws IllegalArgumentException {
		if (denominator == 0) { 	
			throw new IllegalArgumentException("знаменатель не может быть нулем как бы");
		}
	    if (denominator < 0) {
			numerator = -numerator;
			denominator = -denominator;
        }
		this.numerator = numerator;
		this.denominator = denominator;
		reduce();
	}
	
	private static int gcd(int num, int den){
		num = Math.abs(num);
		den = Math.abs(den);
		while (den != 0){ 
			int now = den;
			den = num % den;
			num = now;
		}
		return num;
	}
	
	public void reduce(){
		int gcd = gcd(numerator, denominator);
		numerator /= gcd;
		denominator /= gcd;
	}
	
	
	public int getNumerator(){
		return numerator;
	}
	public int getDenominator(){
		return denominator;
	}
	
	@Override
	public int intValue(){
		return numerator / denominator;
	}
	@Override
	public long longValue(){
		long num = (long) numerator;
		long den = (long) denominator;
		return num / den;
	}
	@Override
	public float floatValue(){
		float num = (float) numerator;
		float den = (float) denominator;
		return num / den;
	}
	@Override
	public double doubleValue(){
		double num = (double) numerator;
		double den = (double) denominator;
		return num / den;
	}
	
	public Fraction add(Fraction another){
		int nNum = this.numerator * another.denominator + another.numerator * this.denominator;
		int nDen = this.denominator * another.denominator;
		return new Fraction(nNum, nDen);
	}
	public Fraction substract(Fraction another){
		int nNum = this.numerator * another.denominator - another.numerator * this.denominator;
		int nDen = this.denominator * another.denominator;
		return new Fraction(nNum, nDen);
	}
	public Fraction multiply(Fraction another){
		int nNum = this.numerator * another.numerator;
		int nDen = this.denominator * another.denominator;
		return new Fraction(nNum, nDen);
	}
	public Fraction divide(Fraction another) throws IllegalArgumentException{
		if (another.numerator == 0){
			throw new IllegalArgumentException("деление на ноль");
		}
		int nNum = this.numerator * another.denominator;
		int nDen = this.denominator * another.numerator;
		return new Fraction(nNum, nDen);
	}
	
	public Fraction negate() {
        return new Fraction(-numerator, denominator);
    }
	public boolean isProper() {
        return Math.abs(numerator) < Math.abs(denominator);
    }
	
	 @Override
    public String toString() {
        return numerator + "делица" + denominator;
    }
    public boolean equals(Fraction another) {
        if (this.numerator == another.numerator && this.denominator == another.denominator){
			return true;
		}
		else {
			return false;
		}
	}
	@Override
	public int hashCode(){
		return Objects.hash(numerator, denominator);
	}
}
	
	