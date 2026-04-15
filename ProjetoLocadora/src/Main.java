import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//
        Carro carro1 = new Carro("Porsche", "Cayenne", 2027, "SPS-0909", 2350, 2);
//        System.out.println(carro1.exibirDados());
      Motoca motoca1 = new Motoca("Yamaha", "FZ 15",2020, "oio-5454", 250, 1000);
//        System.out.println(motoca1.exibirDados());

        Locadora locadora = new Locadora();

        locadora.adicionarVeiculo(carro1);
        locadora.adicionarVeiculo(motoca1);

        locadora.listarVeiculo();

        int tamanho = locadora.getFrota().size();

        Scanner sc = new Scanner(System.in);
        System.out.printf("Escolha o veículo (1 a " + tamanho + "): ");
        int veiculoSelecionado = sc.nextInt();

        System.out.println("Quantos dias você deseja ficar com o veículo ?");
        int dias = sc.nextInt();

        locadora.aluguelVeiculo(dias, veiculoSelecionado);


    }
}