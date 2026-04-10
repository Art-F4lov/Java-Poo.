import java.lang.ref.SoftReference;

abstract class Veiculo {
    private String Marca;
    private String Modelo;
    private int Ano;
    private String Placa;
    private double precoBase;

    public Veiculo(String Marca, String Modelo, int Ano, String Placa, double precoBase){
        this.Marca = Marca;
        this.Modelo = Modelo;
        this.Ano = Ano;
        this.Placa = Placa;
        this.precoBase = precoBase;

    }
    public abstract double calcularDiaria();
    public String getMarca () {
        return Marca;
    }
    public String getModelo () {
        return Modelo;
    }
    public int getAno () {
        return Ano;
    }
    public double getPrecoBase () {
        return precoBase;
    }
    public void setPrecoBase(double precoBase){
        if(precoBase<0){
            System.out.println("Erro: preço não pode ser negativo!");
            return;
        }
        this.precoBase = precoBase;
    }
    public String toString() {
        return Marca + " " + Modelo + " (" + Ano + ")";
    }
    abstract class Carro extends Veiculo{
        private int quantidadePortas;

        public Carro (String marca, String modelo, int ano, String placa, double precoBase, int quantidadePortas){
            super(marca, modelo, ano, placa, precoBase);
            this.quantidadePortas = quantidadePortas;

        }
    }
    }

