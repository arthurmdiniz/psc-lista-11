public class Caminhao extends Veiculo {
    private int maxcarga;

    public Caminhao(String marca, String modelo, int ano, String placa, int maxcarga) {
        super(marca, modelo, ano, placa);
        this.maxcarga = maxcarga;
    }

    public int getMaxCarga() {
        return maxcarga;
    }

    public int setMaxCarga(int maxcarga) {
        return this.maxcarga = maxcarga;
    }

    @Override
    public void acelerar() {
        System.out.println(getMarca() + " " + getModelo() + " carro está engrenando a proxima marcha e acelerando lentamente.");

    }

    
    
}
