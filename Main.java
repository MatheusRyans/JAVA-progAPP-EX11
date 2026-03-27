public class Main {
    public static void main(String[] args) {
        Quadrado q = new Quadrado(5);
        Retangulo r = new Retangulo(10, 2);

        System.out.println("--- Teste Quadrado ---");
        q.calcularArea();          
        q.calcularArea(4, 4);    

        System.out.println("\n--- Teste Retângulo ---");
        r.calcularArea();          
        r.calcularArea(5, 3);       
    }
}