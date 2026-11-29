package food.model;

public abstract class FoodOrder{
    private int orderId;
    private String customerName;
    private double amount;

    private static String restaurantName="Food Hub";
    private static int count=0;

    public FoodOrder(int orderId,String customerName,double amount){
        this.orderId=orderId;
        this.customerName=customerName;
        this.amount=amount;
        count++;
    }

    public int getOrderId(){
        return orderId;
    }

    public void setOrderId(int orderId){
        this.orderId=orderId;
    }

    public String getCustomerName(){
        return customerName;
    }

    public void setCustomerName(String customerName){
        this.customerName=customerName;
    }

    public double getAmount(){
        return amount;
    }

    public void setAmount(double amount){
        this.amount=amount;
    }

    public static String getRestaurantName(){
        return restaurantName;
    }

    public static void setRestaurantName(String restaurantName){
        FoodOrder.restaurantName=restaurantName;
    }

    public static void displayTotalOrders(){
        System.out.println("Total Orders: "+count);
    }

    public abstract double calculateDeliveryCharge();
}