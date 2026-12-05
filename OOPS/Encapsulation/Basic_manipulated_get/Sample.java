class Main{

    public static void main(String args[])
    {
     Demo ref= new Demo();
        System.out.println(ref.get_me());
    }
}
class Demo{
   private static int password=10;
    private int get(){
        return  password;
    }
    public int get_me()
    {
        return get();
    }
}
