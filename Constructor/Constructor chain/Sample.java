class Main{
    public static void main(String args[])
    {
        Cast movie=new Cast("Odyssey");
        
    }
}
class Team{
    Team(){
        System.out.println("Director: Christopher Nolan");
        System.out.println("Production: Universal Pictures");   
    }
    {
        System.out.println("Streaming partner: Prime video");
    }
}

class Cast extends Team{
    Cast(String name)
    {
        super();
        System.out.println("Hero: Matt Damon");
        System.out.println("Heroine: Anne Hathaway");
        System.out.println("Movie: "+name);
        
        
    }
}

