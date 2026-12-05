import java.util.Scanner;
    
class Main{
    static Demo ref= new Demo();
     static Scanner sc = new Scanner(System.in);

    public static void main(String args[])
    {
    
        System.out.println("Old password: "+ref.get());
        System.out.println("New password: ");
        int pass=sc.nextInt();
        ref.set(pass);
       
    }
    

    
}
class Demo{
   private static int password=10;
      Scanner sc =new Scanner(System.in);
    public int get(){
        return  password;
    }
    public void set(int pass)
    {

        System.out.println("Enter again: ");
        int check=sc.nextInt();
        
        if(pass==check)
        {
            password = pass;
            System.out.println("New password set complete.");
          
        }
            
    }
   
}
