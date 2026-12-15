package secao08.aula73.entities;

public class Triangle {

    public Double a;
    public Double b;
    public Double c;

    public double area(){
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - a) * (p - a));
    }
}
