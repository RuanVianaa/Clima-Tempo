interface Sanduiche {
    String getDescricao();
    double getPreco();
}

class SanduicheSimples implements Sanduiche {

    public String getDescricao() {
        return "Pão";
    }

    public double getPreco() {
        return 5.0;
    }
}

abstract class IngredienteDecorator implements Sanduiche {
    protected Sanduiche sanduiche;

    public IngredienteDecorator(Sanduiche s) {
        this.sanduiche = s;
    }
}

class Queijo extends IngredienteDecorator {

    public Queijo(Sanduiche s) {
        super(s);
    }

    public String getDescricao() {
        return sanduiche.getDescricao() + ", Queijo";
    }

    public double getPreco() {
        return sanduiche.getPreco() + 2.0;
    }
}

class Tomate extends IngredienteDecorator {

    public Tomate(Sanduiche s) {
        super(s);
    }

    public String getDescricao() {
        return sanduiche.getDescricao() + ", Tomate";
    }

    public double getPreco() {
        return sanduiche.getPreco() + 1.5;
    }
}

class Bacon extends IngredienteDecorator {

    public Bacon(Sanduiche s) {
        super(s);
    }

    public String getDescricao() {
        return sanduiche.getDescricao() + ", Bacon";
    }

    public double getPreco() {
        return sanduiche.getPreco() + 3.0;
    }
}