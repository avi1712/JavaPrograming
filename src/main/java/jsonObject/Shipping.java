package jsonObject;

public class Shipping {
	private boolean delivered ;
	private Address address;
	
	static class Address{
	private String city;
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getZip() {
		return zip;
	}
	public void setZip(String zip) {
		this.zip = zip;
	}
	private String zip;
		
	}

	public boolean isDelivered() {
		return delivered;
	}

	public void setDelivered(boolean delivered) {
		this.delivered = delivered;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	
	/*{"product":{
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
		} */

}
