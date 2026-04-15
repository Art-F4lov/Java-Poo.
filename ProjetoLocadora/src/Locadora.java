import java.util.ArrayList;
import java.util.List;

public class Locadora {
    private List<Veiculo> frota;

    public Locadora() {
        this.frota = new ArrayList<>();
    }

    public void adicionarVeiculo(Veiculo veiculo){
        frota.add(veiculo);
    }

    public List<Veiculo> getFrota() {
        return frota;
    }

    public void listarVeiculo(){
        for (int i = 0; i < frota.size() ; i++) {
            Veiculo v = frota.get(i);

            System.out.printf("[%d] %s  %s Diária R$ %.2f\n", (i +1), v.getMarca(),v.getModelo(), v.calcularDiaria());

        }
        System.out.println("===================================");
    }
    public void aluguelVeiculo(int dias, int idVeiculo){
        //Montar Idveículo.
        Veiculo veiculo = frota.get(idVeiculo -1);

        double total = veiculo.calcularDiaria() * dias;

        System.out.println("======= Resumo do aluguel Veiculo =======");
        System.out.println("Veículo: " + veiculo.exibirDados());
        System.out.println("Qtd de dias: " + dias);
        System.out.printf("Valor diário: %.2f ", veiculo.calcularDiaria());
        System.out.printf("\nTotal do período de regência: %.2f", total);


    }
}
