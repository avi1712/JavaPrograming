package jsonObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.mail.Address;

public class PayloadBuilder {
	
	
	public void productData() {
		Payload data = new Payload();
		data.setRating(4);
		
		Product product=new Product();
		Customer customer = new Customer();
		customer.setId("23");
		customer.setName("aviansh");
		
		product.setCustomer(customer);
		Items item = new Items();
		item.setPrice(500);
		item.setProductId(55);
		item.setQuantity(3);
		Items ar[]= {item};
	//	product.setItems(Arrays.asList(ar));
		product.setItems(List.of(item));
		ArrayList itemlist = new ArrayList();
		itemlist.add(item);
		product.setItems(itemlist);
		
		product.setOrderId("890");
		Shipping sh = new Shipping();
		Shipping.Address address = new Shipping.Address();
		address.setCity("patan");
		address.setZip("843302");
		sh.setAddress(address);
		product.setShipping(sh);
		
		data.setProduct(product);
	}
	
	
	

}
