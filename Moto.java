public class Moto extends Veiculo {
    private int cilindrada;

    public Moto(String marca, String modelo, int ano, String placa, int cilindrada) {
        super(marca, modelo, ano, placa);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public int setCilindrada(int cilindrada) {
        return this.cilindrada = cilindrada;
    }

    @Override
    public void acelerar() {
        System.out.println(getMarca() + " " + getModelo()  + " carro está acelerando e empinando a roda dianteira!");

    }

    
    
}
