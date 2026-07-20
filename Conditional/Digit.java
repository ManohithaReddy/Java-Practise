public class Digit{
public static void main(String[] args){
  char ch='7';
   if((ch>='A' && ch<='Z')||(ch>='a' && ch<='z')){
     System.out.println(ch+"is a character");
    if(ch>='0' && ch<='9'){
      System.out.println(ch+ "is a digit");
     }
  }
     else{
       System.out.println(ch+ "is a special character");
   }
 }
}