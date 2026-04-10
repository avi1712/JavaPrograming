package jsonObject;

public class Customer {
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
	private String id;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	private String name;
	

}
