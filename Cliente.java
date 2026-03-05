package exxpedido;

import java.util.Date;

public class Cliente {

	private String nome;
	private String email;
	private Date dataaniversario;
	
	public Cliente(String nome, String email, Date dataaniversario) {
		
		this.nome = nome;
		this.email = email;
		this.dataaniversario = dataaniversario;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getDataaniversario() {
		return dataaniversario;
	}

	public void setDataaniversario(Date dataaniversario) {
		this.dataaniversario = dataaniversario;
	}
	
	
	
}
