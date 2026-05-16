package api.payload;

public class Order {

	/*
	 "id": 0,
  "petId": 0,
  "quantity": 0,
  "shipDate": "2026-05-15T04:05:26.531Z",
  "status": "placed",
  "complete": true
	 */
	
	int id;
	int petId;
	int quantity;
	String shipDate;
	String status;
	boolean complete;
	
	public void setId(int id) {
		this.id=id;
	}
	
	public int getId() {
		return this.id;
	}
	
	public void setPetId(int petId) {
		this.petId = petId;
	}
	
	public int getPetId() {
		return petId;
	}
	
	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getShipDate() {
		return shipDate;
	}

	public void setShipDate(String shipDate) {
		this.shipDate = shipDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean getisComplete() {
		return complete;
	}

	public void setComplete(boolean complete) {
		this.complete = complete;
	}

	
	
	
}
