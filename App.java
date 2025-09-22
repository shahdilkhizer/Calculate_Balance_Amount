public class App{
    public void run() throws CloneNotSupportedException{
        
        
        ChangeAmount ca = new ChangeAmount(1050, 25);
    ca.calculateChangeAmount();
    System.out.println(ca); // 1025
    
    System.out.println("------------------------");
    
    
    ca.setAmounts(100, 36);
    ca.calculateChangeAmount();
    
    System.out.println(ca); // 64
    System.out.println("------------------------");
    
    
    ca.setAmounts(9, 7);
    ca.calculateChangeAmount();
    
    System.out.println(ca); // 2
    System.out.println("------------------------");
    
    
    ChangeAmount ca2 = new ChangeAmount(ca);
    ca2.calculateChangeAmount();
    System.out.println("Copy obj: " + ca); // 2 
    
    System.out.println("------------------------");
    
    
    ca.setAmounts(8, 100);
    ca.calculateChangeAmount();
    
    System.out.println(ca); // Error
    System.out.println("------------------------");
    
    
        
    }
}