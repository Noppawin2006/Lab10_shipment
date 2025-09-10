import ObserverPattern.*;

import java.util.List;

import DataModels.*;
import StrategyPattern.*;
import FactoryMethodPattern.*;
import DecoratorPattern.*;


public class TestRunner {
    public static void main(String[] args) {
        System.out.println("starting tests...");
        Product laptop = new Product("I001","Laptop", 35000.0);
        Product mouse = new Product("I002","Mouse", 800.0);
        Order myOrder = new Order("ORD-001",List.of(laptop,mouse),"customer@gmail.com");

        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory shipmentFactory = new ShipmentFactory();
        OrderProcessor orderProcessor = new OrderProcessor();

        InventoryService inventory = new InventoryService();
        EmailService email = new EmailService();
        orderProcessor.register(inventory);
        orderProcessor.register(email);

        System.out.println("\n--- testing Strategy Pattern(Discounts) ---");
        double originalPrice = myOrder.getTotalPrice();
        System.out.println("Original Price: "+originalPrice);

        DiscountStrategy TenPerOff = new PercentageDiscount(10);
        double priceArterDiscount = calculator.calculateFinalPrice(myOrder, TenPerOff);
        System.out.println("Price after 10% discount: " + priceArterDiscount);

        DiscountStrategy FiveHundredOff = new FixedDiscount(500);
        priceArterDiscount = calculator.calculateFinalPrice(myOrder, FiveHundredOff);
        System.out.println("Price after 500 THB discount: " + priceArterDiscount);

        System.out.println("\n--- testing Factory and Decorator Pattern(Shipment) ---");
        Shipment standardShipment = shipmentFactory.createShipment("STANDARD");
        System.out.println("Base Shipment : "+ standardShipment.getInfo() + ", Cost : " + standardShipment.getCost());

        Shipment insuredShipment = new InsuranceDecorator(standardShipment,myOrder);
        System.out.println("Insured Shipment : "+ insuredShipment.getInfo() + ", Cost : " + insuredShipment.getCost());

        Shipment GiftWrappedShipment = new GiftWrapDecorator(standardShipment);
        System.out.println("Gift Wrapped Shipment : "+ GiftWrappedShipment.getInfo() + ", Cost : " + GiftWrappedShipment.getCost());

        System.out.println("------ Final Summary ------"); 
        double finalPrice = priceArterDiscount;
        double totalCost = finalPrice + insuredShipment.getCost();
        System.out.println("Final Price after discount : "+ finalPrice);
        System.out.println("Total Shipment Cost : "+ totalCost);
        System.out.println("Total To Pay : " + totalCost);

        orderProcessor.processOrder(myOrder);
    }
}