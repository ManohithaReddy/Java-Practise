class Summation 
{
	public static void main(String[] args) 
	{
		int n=1,evenSum=0,oddSum=0;
		for(;n<=10; ){
			if(n%2==0){
				evenSum=evenSum+n;
			}
				else{
					oddSum=oddSum+n;
				}
				n++;
		}
		System.out.println(evenSum);
		System.out.println(oddSum);
		
	}
}
