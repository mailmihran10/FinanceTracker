public class Transaction {
    private String category;
    private double amount;

    public Transaction(String category, double amount){
        this.category = category;
        this.amount = amount;
    }

    public String getCategory(){
        return this.category;
    }
    public  double getAmount(){
        return this.amount;
    }
}
