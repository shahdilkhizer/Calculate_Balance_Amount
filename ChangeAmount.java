import java.lang.Cloneable;
import java.lang.CloneNotSupportedException;

public class ChangeAmount implements Cloneable{
    private double amountGiven;
    private double amountCharged;
    private String changeAmountDetail;
    
    public ChangeAmount(){
        this(0,0);
    }
    
    public ChangeAmount(double amountGiven, double amountCharged){
        
       if(!(validateInputAmount(amountGiven)   &&
            validateInputAmount(amountCharged) &&
            amountGiven > amountCharged)
         )
            throw new IllegalArgumentException("Amount can't be zero");
        
        this.amountGiven = amountGiven;
        this.amountCharged = amountCharged;
    }
    
    public ChangeAmount(ChangeAmount other){
        this(other.amountGiven, other.amountCharged);
    }
    
    public void setAmounts(double amountGiven, double amountCharged){
        if(
            !(
                validateInputAmount(amountGiven)   
                &&
                validateInputAmount(amountCharged)
             )
          )
            throw new IllegalArgumentException("Amount can't be zero");
            
        else if(amountGiven < amountCharged)
            throw new IllegalArgumentException("Given Amount must be >= Charged Amount");
            
        this.amountGiven = amountGiven;
        this.amountCharged = amountCharged;
    } 
    
    
    public String getChangeAmountDetail(){
        return this.changeAmountDetail;
    }
    
    public double getAmountGiven(){
        return this.amountGiven;
    }
    
    public double getAmountCharged(){
        return this.amountCharged;
    }
    
    public double getAmountChange(){
        return this.amountGiven - this.amountCharged;
    }
    
    private boolean validateInputAmount(double amount){
        return amount > 0;
    }
    
    public void calculateChangeAmount(){
        
        if(amountGiven < amountCharged)
            throw new IllegalArgumentException("Given Amount must be >= Charged Amount");
        
        int[] rupees = new int[]{1, 2, 5, 10, 20, 50, 100, 500, 1000, 5000};
        double change = amountGiven - amountCharged;
        String billnCoin = "";
        int len = rupees.length - 1;
    
        for(int i = 0; i < len; i++){
            if(change >= rupees[i] && change <= rupees[i + 1]){
    
                if(change == rupees[i]){
                    billnCoin += rupees[i];
                    break;
                }
                else if(change == rupees[i + 1]){
                    billnCoin += rupees[i + 1];  
                    break;
                }
                else{
                    billnCoin += rupees[i];
                    len = i + 1;
                    change -= rupees[i];
                    i =  -1;
                }
                billnCoin += " ";
                
            }
            
            else if(i + 1 == rupees.length - 1){
                    billnCoin += rupees[i + 1];
                    len = i + 1;
                    change -= rupees[i + 1];
                    i = -1;
                    billnCoin += " ";
                }
        }
        this.changeAmountDetail = formattedChangeAmount(billnCoin);
        
        
    }
    
    private String formattedChangeAmount(String str){
        String[] changeRupeeArr = str.split(" ");
        
        String rupee = changeRupeeArr[0];
        String  formattedString = "";
        int count = 0;
        for(int i = 0; i < changeRupeeArr.length; i++){
            String a = changeRupeeArr[i];
            if(changeRupeeArr[i].equals(rupee)){
                count += 1;
            }
          else{
                formattedString += count +" Rs: "+ rupee +"\n";
                rupee = changeRupeeArr[i];
                i-= 1;
                count = 0;
                
            }
            if(i + 1 == changeRupeeArr.length){
                formattedString += count +" Rs: "+ rupee +"\n";
            }
            
        }
        return formattedString;
    }
    
    @Override
    public String toString(){
        
        if(this.changeAmountDetail == null)
               return "Call calculateChangeAmount() \n";
        
        String format = "Amount Given = " + amountGiven; 
              format += "\nAmount Charged = " + amountCharged; 
              format += "\nAmount Change = " + getAmountChange() + '\n';
              format += this.changeAmountDetail;
        return format;
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}








