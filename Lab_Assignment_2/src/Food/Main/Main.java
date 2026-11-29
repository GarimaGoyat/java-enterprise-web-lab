package food.main;

import food.model.*;
import food.utility.OrderUtility;

public class Main{
    public static void main(String[] args){

        FoodOrder.setRestaurantName("Food Hub");

        FoodOrder[] orders=new FoodOrder[6];

        orders[0]=new RegularOrder(101,"Garima",500);
        orders[1]=new PremiumOrder(102,"Simren",800);
        orders[2]=new RegularOrder(103,"Ananya",650);
        orders[3]=new PremiumOrder(104,"Harshita",1000);
        orders[4]=new RegularOrder(105,"Riya",450);
        orders[5]=new PremiumOrder(106,"Mehak",750);

        System.out.println("==================================");
        System.out.println("       "+FoodOrder.getRestaurantName());
        System.out.println("==================================");

        for(FoodOrder o:orders){
            if(OrderUtility.validateAmount(o.getAmount())&&
               OrderUtility.validateCustomerName(o.getCustomerName())){
                OrderUtility.generateOrderSummary(o);
            }
        }

        FoodOrder.displayTotalOrders();
    }
}