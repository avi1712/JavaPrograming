package jsonObject;

public class Items {
	private int productId ;
	
	private int quantity ;
	private int price ;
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
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}

}
