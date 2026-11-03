public class Carro {
    // atributos ou propriedades
    String marca;
    String modelo;
    int ano;

    double velocidadeAtual = 0;
    boolean motorLigado = false;

    // métodos
    void acelerar() {
        System.out.printf("Estamos acelerando o %s %s!%n", marca, modelo);
    }

    void exibirInfo() {
        System.out.printf("Marca: %s, modelo: %s, ano: %d%n", marca, modelo, ano);
    }

    void ligarMotor() {
        if (!motorLigado) {
            motorLigado = true;
            System.out.println("Ligando o motor...");
        } else {
            System.out.println("O motor já está ligado!");
        }
    }

    void aumentarVelocidade(double velocidade) {
        if (motorLigado) {

            velocidadeAtual += velocidade;
            System.out.printf("Acelerando o %s %s para %.1f km/h!%n", marca, modelo, velocidadeAtual);

        } else {
            System.out.println("O motor precisa estar ligado para acelerar!");
        }
    }
}
