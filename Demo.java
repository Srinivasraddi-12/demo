package Collection_practice;
import java.util.ArrayList;

public class Demo {

	public static void main(String[] args) {
		ArrayList<Laptop> al= new ArrayList<Laptop>();
		Laptop s1=new Laptop(234,"asus",70000.00);
		Laptop s2=new Laptop(235,"xyz",60000.00);
		Laptop s3=new Laptop(23,"hp",80000.00);
		
		al.add(s1);
		al.add(s2);
		al.add(s3);
		for(Laptop la:al) {
			la.display();
		}
		

	}

}
