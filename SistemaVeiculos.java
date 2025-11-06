public class SistemaVeiculos {
    public static void main(String[] args) {
        
        Carro carro = new Carro("Toyota", "Corolla", 2020, "OPL-4876", 4);
        Moto moto = new Moto("Honda", "CB600", 2019, "GTK-1251", 500);
        Caminhao caminhao = new Caminhao("Volvo", "FH 540", 2018, "QNT-1G46", 20000);
        
        System.out.println("Inicio Carro:");
        carro.exibirDetalhes();
        carro.acelerar();
        System.out.println("Fim Carro.\n");
        
        System.out.println("Inicio Moto:");
        moto.exibirDetalhes();
        moto.acelerar();
        System.out.println("Fim Moto.\n");
        
        System.out.println("Inicio Caminhão:");
        caminhao.exibirDetalhes();
        caminhao.acelerar();
        System.out.println("Fim Caminhão.");
    }
}
