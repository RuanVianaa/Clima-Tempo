import java.util.ArrayList;
import java.util.List;

interface Display {
    void atualizar(float temp, float umidade, float pressao);
}

class EstacaoClimatica {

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
        System.out.println("Temperatura: " + t + "°C");
    }
}

class DisplayUmidade implements Display {
    public void atualizar(float t, float u, float p) {
        System.out.println("Umidade: " + u + "%");
    }
}

class DisplayPressao implements Display {
    public void atualizar(float t, float u, float p) {
        System.out.println("Pressão: " + p + " hPa");
    }
}
