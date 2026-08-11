package Collection_practice;

public class Laptop {
	int id;
	String brand;
	double price;
	
	public Laptop(int id,String brand,double price) {
		this.id=id;
		this.brand=brand;
		this.price=price;
	}
	public void display() {
		System.out.println("Id:"+id+"\tBrand:"+brand+"\t0Price:"+price);
	}

	}


