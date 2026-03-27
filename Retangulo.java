public class Retangulo extends Forma {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public void calcularArea() {
        double area = base * altura;
        System.out.println("Área do Retângulo (" + base + "x" + altura + "): " + area);
    }

    
    @Override
    public void calcularArea(double b, double h) {
        System.out.println("Área de um retângulo novo: " + (b * h));
    }
}