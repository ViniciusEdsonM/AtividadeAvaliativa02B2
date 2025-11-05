package carro;

public class CadastrarCarro {
private String nome;
private int vaga;
private String cor;
public CadastrarCarro(String nome, int vaga, String cor) {
	setNome(nome);
	setVaga(vaga);
	setCor(cor);
}

public CadastrarCarro() {
	
}

public void setVaga(int vaga) {
this.vaga = vaga;
}

public void setNome(String nome) {
	  if (nome != null && !nome.isBlank()) {
          this.nome = nome;
      } else {
          System.out.println("Nome inválido!");
      }
  }

public void setCor(String cor) {
	  if (cor != null && !cor.isBlank()) {
        this.cor = cor;
    } else {
        System.out.println("Cor inválida!");
    }
}

public int getVaga() {
	return vaga;
}



public String getNome() {
	return nome;
}

public String getCor() {
	return cor;
}

}