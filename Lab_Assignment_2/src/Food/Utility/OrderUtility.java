package food.utility;

import food.model.FoodOrder;
import food.service.Discountable;

public class OrderUtility{

    public static boolean validateAmount(double amount){
        return amount>0;
    }

    public static boolean validateCustomerName(String name){
        return name!=null&&!name.trim().isEmpty();
    }

    public static void generateOrderSummary(FoodOrder o){
        Discountable d=(Discountable)o;

        double dis=d.applyDiscount();
        double del=o.calculateDeliveryCharge();
        double finalAmount=o.getAmount()-dis+del;

        System.out.println("----------------------------------");
        System.out.println("Order ID: "+o.getOrderId());
        System.out.println("Customer: "+o.getCustomerName());
        System.out.println("Amount: Rs. "+o.getAmount());
        System.out.println("Discount: Rs. "+dis);
        System.out.println("Delivery Charge: Rs. "+del);
        System.out.println("Final Payable: Rs. "+finalAmount);
        System.out.println("----------------------------------");
    }
}