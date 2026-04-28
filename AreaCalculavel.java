public interface AreaCalculavel {
    double calcularArea();
}

// classe antiga
class CalculadoraDeAreaRetangulo {

    public double calcular(double largura, double altura) {
        return largura * altura;
    }
}

// adaptador
class RetanguloAdapter implements AreaCalculavel {

    private CalculadoraDeAreaRetangulo calc;
    private double largura;
    private double altura;

    public RetanguloAdapter(double largura, double altura) {
        this.calc = new CalculadoraDeAreaRetangulo();
        this.largura = largura;
        this.altura = altura;
    }

    public double calcularArea() {
        return calc.calcular(largura, altura);
    }
}
