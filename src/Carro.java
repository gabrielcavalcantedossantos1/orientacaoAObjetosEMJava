public class Carro {
    // atributos ou propriedades
    String marca;
    String modelo;
    int ano;

    // métodos
    void acelerar() {
        System.out.printf("Estamos acelerando o %s %s!%n", marca, modelo);
    }

    void exibirInfo() {
        System.out.printf("Marca: %s, modelo: %s, ano: %d%n", marca, modelo, ano);
    }
}
