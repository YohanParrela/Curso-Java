package secao08.aula74a75a76.Exercicio_Fixacao.entities;

public class Carro {
    public String modelo;
    public Double consumo;
    public Double combustivel;

    public Double autonomia(){
        return combustivel * consumo;
    }

    public void abastecer(Double combustivel){
        this.combustivel += combustivel;
    }

    public String viagem(Double km){
        if (autonomia() < km){
            return "Combustivel insuficiente para a viagem!";
        } else if (autonomia() >= km) {
            combustivel -= km / consumo;
            return "Viagem realizada ";
        }

        return "";
    }

    public String toString() {
        return modelo
                + ", combustivel: "
                + String.format("%.2f", combustivel)
                + " L,"
                + " autonomia: "
                + String.format("%.2f", autonomia())
                + " km";
    }
}
