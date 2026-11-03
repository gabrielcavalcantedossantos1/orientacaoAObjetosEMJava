public class Main {
    // instanciar a classe
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.marca = "Ford";
        carro.modelo = "Ka";
        carro.ano = 2009;
        carro.aumentarVelocidade(40);
        carro.ligarMotor();
        carro.aumentarVelocidade(50);
    }

}