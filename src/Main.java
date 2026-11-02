public class Main {
    // instanciar a classe
    static Carro[] carro = new Carro[3];

    public static void main(String[] args) {
        // instanciar cada objeto do array
        carro[0] = new Carro();
        carro[1] = new Carro();
        carro[2] = new Carro();

        carro[0].marca = "Ford";
        carro[0].modelo = "Ka";
        carro[0].ano = 2009;

        carro[1].marca = "Chevrolet";
        carro[1].modelo = "Captiva";
        carro[1].ano = 2010;

        carro[2].marca = "Ford";
        carro[2].modelo = "focus";
        carro[2].ano = 2009;

        exibirInfo();
    }

    public static void exibirInfo() {
        for (int i = 0; i < carro.length; i++) {
            carro[i].exibirInfo();
        }
    }
}