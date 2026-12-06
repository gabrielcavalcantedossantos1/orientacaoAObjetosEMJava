public class Main {
    // instanciar a classe
    public static void main(String[] args) {
        Pessoa Gabriel = new Pessoa();

        Gabriel.setNome("Gabriel");
        Gabriel.setIdade(18);
        System.out.println(Gabriel.getNome());
        System.out.println(Gabriel.getIdade());
    }

}