public class Motoca extends Veiculo {
    private int cilindrada;

    public Motoca(String Marca, String Modelo, int Ano, String Placa, double precoBase, int cilindrada) {
        super(Marca, Modelo, Ano, Placa, precoBase);
        this.cilindrada = cilindrada;
    }
    public int getCilindrada()
    {
        return cilindrada;
    }
    @Override
    public double calcularDiaria(){
        if (cilindrada > 300) {
            return getCilindrada() * 1.15;
        }
        return getCilindrada();
    }
    @Override
    public String exibirDados(){
        return super.exibirDados() + " " + cilindrada + "cc";
    }
}
