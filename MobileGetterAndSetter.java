package encapsulation;

class Mobile{
	private String brand;
	private String model;
	private double price;
	
	public void setData(String b,String m,double p) {
		this.brand=b;
		this.model=m;
		this.price=p;
	}
	public String getbrand() {
		return brand;
		
	}
	public String getmodel() {
		return model;
	}
	public double getprice() {
		return price;
	}

}
public class MobileGetterAndSetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile c=new Mobile();
		c.setData("VIVO","Y28",60000);
		System.out.println("Brand: "+c.getbrand());
		System.out.println("Model: "+c.getmodel());
		System.out.println("Price: "+c.getprice());

	}

}
