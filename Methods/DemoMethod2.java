class DemoMethod2 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		System.out.println(add(10,5));
		System.out.println(test());
		System.out.println(sub());
	}
	public static int add(int a, int b){
		int c=a+b;
		return 100;
	}
	public static double test(){
		return 'A';
	}
	public static String sub(){
		System.out.println("printing the string");
		return "100";
	}
}
