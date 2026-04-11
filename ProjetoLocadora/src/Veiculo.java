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
    public String getPlaca (){
        return Placa;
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
    public String exibirDados() {
        return Marca + " " + Modelo + " (" + Ano + ")" + " " + Placa +  " " + precoBase;
    }
    }

