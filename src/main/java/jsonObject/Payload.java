package jsonObject;

public class Payload {
	
	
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
	private Product product ;
	
	private int rating;
	
	
	
public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}

	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	



