public class Quadrado extends Forma {
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public void calcularArea() {
        double area = lado * lado;
        System.out.println("Área do Quadrado (lado " + lado + "): " + area);
    }

  
    @Override
    public void calcularArea(double l1, double l2) {
        System.out.println("Área de um quadrado hipotético: " + (l1 * l2));
    }
}