package online_food_delivery;
class Order
{
	private String customerName;
	private String foodItem;
	private int quantity;
	private double pricePerItem;
	private double totalAmount;
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		if(customerName!=null && !customerName.isEmpty())
		{
		this.customerName = customerName;
		}else
		{
			System.out.println("Invalid Name! Please try again.");
		}
	}
	public String getFoodItem() {
		return foodItem;
	}
	public void setFoodItem(String foodItem) {
		if(foodItem!=null && !foodItem.isEmpty())
		{
			this.foodItem = foodItem;
		}	else
		{
			System.out.println("Invalid foodItem! Please try again.");
		}
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		if(quantity>=1)
		{
			this.quantity = quantity;
		}else
		{
			System.out.println("Invalid quantity! Please try again.");
		}
		
	}
	public double getPricePerItem() {
		return pricePerItem;
	}
	public void setPricePerItem(double pricePerItem) {
		if(pricePerItem>=50)
		{
		this.pricePerItem = pricePerItem;
		}else
		{
			System.out.println("Invalid price! Please try again.");
		}
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	Order()
	{
		customerName = "Guest";
		foodItem = "Not Selected";
		quantity = 0;
		pricePerItem = 0;
		totalAmount = 0;
	}
	Order(String customerName,String foodItem,int quantity,double pricePerItem)
	{
		setCustomerName(customerName);
	    setFoodItem(foodItem);
	    setQuantity(quantity);
	    setPricePerItem(pricePerItem);
	}
	void calculateBill()
	{
		this.totalAmount = quantity * pricePerItem;
		System.out.println("Total bill is :"+totalAmount);
		System.out.println();
	}
	void displayOrder()
	{
		System.out.println("***Order Summary***");
		System.out.println("Customer name is :"+customerName);
		System.out.println("Fooditem is :"+foodItem);
		System.out.println("Quantity is :"+quantity);
		System.out.println("Price of per Item is :"+pricePerItem);
	}
}
public class Food
{
	public static void main(String[] args) 
	{
		Order obj = new Order();
		obj.setCustomerName("");
		obj.setFoodItem("");
		obj.setQuantity(2);
		obj.setPricePerItem(50);
		
		obj.displayOrder();
		obj.calculateBill();
		
		Order obj1 = new Order("Pooja","Grill Sandwich",4,150);
		obj1.displayOrder();
		obj1.calculateBill();
	}
}
