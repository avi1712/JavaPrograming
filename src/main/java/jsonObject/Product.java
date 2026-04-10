package jsonObject;

import java.util.List;

public class Product {
	
 public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public List<Items> getItems() {
		return items;
	}
	public void setItems(List<Items> items) {
		this.items = items;
	}
	public Shipping getShipping() {
		return shipping;
	}
	public void setShipping(Shipping shipping) {
		this.shipping = shipping;
	}
private String orderId;
 private Customer customer;
 private List< Items >items;
 private Shipping shipping;
 
 /*
	
 {"product":{
	  "orderId": "ORD999",
	  "customer": {
	    "id": 12,
	    "name": "Michael"
	  },
	  "items": [
	    {
	      "productId": 1,
	      "quantity": 2,
	      "price": 100
	    }
	  ],
	  "shipping": {
	    "address": {
	      "city": "Boston",
	      "zip": "02101"
	    },
	    "delivered": false
	  }
	},
	"rating":5
	}
*/
 
 
 

 
 
}
