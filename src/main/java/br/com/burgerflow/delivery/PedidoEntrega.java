package br.com.burgerflow.delivery;

public class PedidoEntrega {
    private String endereco; private String bairro; private double distanciaKm;
    public PedidoEntrega(){ this("Balcao", "Centro", 1.0); }
    public PedidoEntrega(String endereco, String bairro, double distanciaKm){ this.endereco=endereco; this.bairro=bairro; this.distanciaKm=distanciaKm; }
    public String getEndereco(){ return endereco; }
    public String getBairro(){ return bairro; }
    public double getDistanciaKm(){ return distanciaKm; }
}
