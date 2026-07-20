package numberseriesprogram;

public class XPowerN {

	public static void main(String[] args) {
		int x=4,n=0;
		xpowerN(x,n);
	}

	private static void xpowerN(int x, int n) {
		int pro=1;
		while(n!=0) {
			pro=pro*x;
			n--;
		}
		System.out.println(pro);
		
	}

}
