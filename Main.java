public class Main {
    public static void main(String[] args) {

        System.out.println("===== OBSERVER =====");
        EstacaoClimatica estacao = new EstacaoClimatica();

        estacao.adicionarDisplay(new DisplayTemperatura());
        estacao.adicionarDisplay(new DisplayUmidade());
        estacao.adicionarDisplay(new DisplayPressao());

        estacao.setDados(28, 65, 1012);


        System.out.println("\n===== TEMPLATE METHOD =====");
        RelatorioTemplate pdf = new RelatorioPDF();
        pdf.gerar();

        System.out.println();

        RelatorioTemplate csv = new RelatorioCSV();
        csv.gerar();


        System.out.println("\n===== ADAPTER =====");
        AreaCalculavel area = new RetanguloAdapter(5, 4);
        System.out.println("Área do retângulo: " + area.calcularArea());


        System.out.println("\n===== DECORATOR =====");
        Sanduiche s = new SanduicheSimples();
        s = new Queijo(s);
        s = new Tomate(s);
        s = new Bacon(s);

        System.out.println("Descrição: " + s.getDescricao());
        System.out.println("Preço: R$ " + s.getPreco());
    }
}