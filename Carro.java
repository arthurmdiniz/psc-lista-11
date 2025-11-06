public class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, int ano, String placa, int numeroPortas) {
        super(marca, modelo, ano, placa);
        this.numeroPortas = numeroPortas;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    public int setNumeroPortas(int numeroPortas) {
        return this.numeroPortas = numeroPortas;
    }

    @Override
    public void acelerar() {
        System.out.println(getMarca() + " " + getModelo() + " carro está acelerando de 0 a100 km/h em X segundos.");

    }

    
    
}
