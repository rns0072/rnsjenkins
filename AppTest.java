public class AppTest {
    public static void main(String[] args) {
       int a=40;
       int b=20;
       int sum=a+b;
         System.out.println("testing java application");
         System.out.println("value of a: "+a);
         System.out.println("value of b: "+b);
         System.out.println("calculatedsum: "+sum);

         if(sum==30){
                System.out.println("Test case passed");
         }else{
            throw new RuntimeException("Test case failed");
         }
    }

}
