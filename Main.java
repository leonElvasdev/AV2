class Carro {
    String marca;
    String modelo;
    int ano;

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Ano: " + ano);
    }
}


public class Main {
    public static void main(String[] args) {
        
        Carro[] carros = new Carro[5];
        carros[0] = new Carro("Toyota", "Corolla", 2020);
        carros[1] = new Carro("Honda", "Civic", 2019);
        carros[2] = new Carro("Ford", "Focus", 2018);
        carros[3] = new Carro("Chevrolet", "Cruze", 2021);
        carros[4] = new Carro("Volkswagen", "Golf", 2022);

        for (int i = 0; i < carros.length; i++) {
            carros[i].exibirInformacoes();
        }


         System.out.println("Carros fabricados após 2015:");
        for (Carro carro : carros) {
            if (carro.ano > 2015) {
                System.out.println("Modelo: " + carro.modelo + ", Ano: " + carro.ano);
            }
        }
    }
}
