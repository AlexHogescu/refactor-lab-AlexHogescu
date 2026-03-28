package figuras;

public class Paralelogramo {
    public static final String TIPO = "Rectángulo";
    private final double base;
    private final double altura;

    public Paralelogramo(double a, double b) {
        base = a;
        altura = b;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    public void mostrar() {
        System.out.println("Tipo: " + TIPO);
        System.out.println("Ancho: " + base);
        System.out.println("Alto: " + altura);

        double per = calcularPerimetro();
        System.out.println("Perímetro: " + per);

        double area = getArea();
        System.out.println("Área: " + area);
    }

    private double getArea() {
        double area = base * altura;
        return area;
    }

    private double calcularPerimetro() {
        return (base * 2) + (altura * 2);
    }

    public boolean compararTamanyo(boolean exactitud, Paralelogramo paral) {
        if (exactitud) {
            return this.base == paral.base && this.altura == paral.altura;
        } else {
            return Math.abs(this.base - paral.base) < 1 && Math.abs(this.altura - paral.altura) < 1;
        }
    }
}
