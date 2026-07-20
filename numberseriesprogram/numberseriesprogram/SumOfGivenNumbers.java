package numberseriesprogram;

public class SumOfGivenNumbers {

	public static void main(String[] args) {
		int m=11,n=15;
		isSumOfRange(m,n);

	}

	private static void isSumOfRange(int m, int n) {
		int sum=0;
		while (m<=n) {
			sum=sum+m;
			m++;
			
		}
		System.out.println(sum);
		
	}

}
