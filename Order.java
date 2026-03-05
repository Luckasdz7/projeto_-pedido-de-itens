package exxpedido;
import java.util.List;
import java.util.ArrayList;

import java.util.Date;

public class Order {
	private Date momento;
	private OrderStatus Status;
	
	List<OrderItem> item = new ArrayList<>();

	public Order(Date momento, OrderStatus status) {
		this.momento = momento;
		this.Status = status;
	}

	public Date getMomento() {
		return momento;
	}

	public void setMomento(Date momento) {
		this.momento = momento;
	}

	public OrderStatus getStatus() {
		return Status;
	}

	public void setStatus(OrderStatus status) {
		Status = status;
	}

	public List<OrderItem> getitem() {
		return item;
	}

	public void additem(OrderItem items) {
		item.add(items);
	}
	public void removeitem(OrderItem items) {
		item.remove(items);
	}
	
	public Double Total(){
		Double soma = 0.0;
		for(OrderItem od : item) {
			soma += od.Subtotal();
		}
		return soma;
	}
	
	
	
}
