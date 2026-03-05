package exxpedido;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;

public class PedidoPrincipal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		//DADOS DO CLIENTE
		System.out.print("Enter cliente data: " + "\n"+"Name:");
		String name = sc.nextLine();
		System.out.print("Email:");
		String email = sc.nextLine();
		System.out.print("Birth date (DD/MM/YYYY): ");
		String dataString = sc.nextLine();
		LocalDate contractDate = LocalDate.parse(dataString, fmt);
		Date date = Date.from(contractDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
		System.out.print("Enter order data:");
		Cliente cliente = new Cliente(name, email, date);
		//DADOS DO PEDIDO COM SISTEMA DE  REPETIÇÃO PRA RECEBER TODOS OS PEDIDOS SOLICITADOS
		
		System.out.println("Enter order data:");
		System.out.println("Status");
		String status = sc.next();//depois associar ao contrutor final;
		
		Date momento = new Date();
		OrderStatus Status = OrderStatus.valueOf(status);
		Order order = new Order(momento ,Status );
		
		System.out.println("How many items to this order?");
		int n = sc.nextInt();
		
		for(int i = 0; i <n ; i ++) {
			
			System.out.println("Enter "+ (i + 1) +" item data:");
			System.out.print("Product name:");
			String nameproduto = sc.nextLine();
			System.out.print("Product price:");
			Double preco = sc.nextDouble();
			System.out.println("Quantity: ");
			int quanti = sc.nextInt();
			
			Product p1 = new Product(nameproduto, preco);
			OrderItem ordem = new OrderItem(quanti, p1);
			
			
			order.additem(ordem);
		}
		
		System.out.println("ORDER SUMMARY:");
		System.out.println("Order moment: " + order.getMomento());
		System.out.println("Order status: " + order.getStatus());
		System.out.println("Client: " + cliente.getNome() + " " + cliente.getDataaniversario() + " " + cliente.getEmail());
		
		System.out.println("Order items:");
		
		for(int i = 0; i < order.item.size(); i++) {
			
			OrderItem itens = order.item.get(i);
			
			System.out.println(itens.getProduto().getNome() + ", $" + itens.getPreco() + ", Quantity: "+ itens.getQuantidade()  + ", Subtotal: $" + itens.Subtotal());
			
			
		}
		
		System.out.println("Total price: " + order.Total() );
		
		
		sc.close();

	}

}
