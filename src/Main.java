public class Main {

    public static void main(String[] args) {

        System.out.println("--- Criando carros na garagem ---");

        Carro carro1 = new Carro("Fiat", "Mobi", 2022);
        Carro carro2 = new Carro("Chevrolet", "Onix", 2020);

        System.out.println("Carros originais:");
        carro1.mostrarInfo();
        carro2.mostrarInfo();

        System.out.println("--- Modificando o primeiro carro (vendeu e comprou outro) ---");

        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2025;

        System.out.println("Valores modificados do Carro 1:");
        carro1.mostrarInfo();

        System.out.println("--- Usando os métodos dos carros ---");

        carro1.ligar();
        carro2.ligar();
    }
}