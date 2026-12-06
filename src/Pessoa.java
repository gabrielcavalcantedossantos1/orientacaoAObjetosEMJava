public class Pessoa {

    private String nome;
    private int idade;

    public void setNome(String nome) {
        // this se refere ao objeto e nao a variavel nome do metodo
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }
}
