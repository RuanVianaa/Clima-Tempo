import java.util.*;

interface Display {
    void atualizar(float t, float u, float p);
}

public class EstacaoClimatica {
    private List<Display> displays = new ArrayList<>();

    public void adicionarDisplay(Display d) {
        displays.add(d);
    }

    public void setDados(float t, float u, float p) {
        for (Display d : displays) {
            d.atualizar(t, u, p);
        }
    }
}

class DisplayTemperatura implements Display {
    public void atualizar(float t, float u, float p) {
        System.out.println("Temperatura: " + t);
    }
}

class DisplayUmidade implements Display {
    public void atualizar(float t, float u, float p) {
        System.out.println("Umidade: " + u);
    }
}