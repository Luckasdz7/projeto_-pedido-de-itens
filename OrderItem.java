package exxpedido;

public class OrderItem {

	private int Quantidade;
	private Double preco;
	 private Product produto;
	 
	 public OrderItem(int quantidade, Product produto) {
		
		Quantidade = quantidade;
		this.preco = produto.getPreco();
		this.produto = produto;
	 } 
	 public Double Subtotal() {
		 return preco * Quantidade;
	 }
	 public int getQuantidade() {
		 return Quantidade;
	 }
	 public void setQuantidade(int quantidade) {
		 Quantidade = quantidade;
	 }
	 public Double getPreco() {
		 return preco;
	 }
	 public void setPreco(Double preco) {
		 this.preco = preco;
	 }
	 public Product getProduto() {
		 return produto;
	 }
	 public void setProduto(Product produto) {
		 this.produto = produto;
	 }
	 
	 
	 
	
	
}
