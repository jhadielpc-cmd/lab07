import java.util.List;

interface Figura {
    double calcularArea();
}

class Cuadrado implements Figura {
    private final double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}

class Rectangulo implements Figura {
    private final double base;
    private final double altura;

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
}

// Nueva figura agregada sin modificar las clases anteriores (OCP)
class Triangulo implements Figura {
    private final double base;
    private final double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }
}

class CalculadoraAreas {
    public double sumarAreas(List<Figura> figuras) {
        double total = 0;
        for (Figura figura : figuras) {
            total += figura.calcularArea();
        }
        return total;
    }
}

class ReporteAreas {
    public void mostrarDetalle(List<Figura> figuras) {
        for (Figura figura : figuras) {
            System.out.printf("%s -> Area: %.2f%n",
                    figura.getClass().getSimpleName(),
                    figura.calcularArea());
        }
    }
}

public class FigurasSolid {
    public static void main(String[] args) {
        List<Figura> figuras = List.of(
                new Cuadrado(4),
                new Rectangulo(5, 3),
                new Triangulo(6, 4)
        );

        CalculadoraAreas calculadora = new CalculadoraAreas();
        ReporteAreas reporte = new ReporteAreas();

        reporte.mostrarDetalle(figuras);
        System.out.printf("Area total: %.2f%n", calculadora.sumarAreas(figuras));
    }
}