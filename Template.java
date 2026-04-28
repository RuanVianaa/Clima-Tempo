abstract class RelatorioTemplate {

    public final void gerar() {
        abrirConexao();
        extrairDados();
        formatarDados();
        fecharConexao();
    }

    public void abrirConexao() {
        System.out.println("Abrindo conexão...");
    }

    public abstract void extrairDados();

    public abstract void formatarDados();

    public void fecharConexao() {
        System.out.println("Fechando conexão...");
    }
}

class RelatorioPDF extends RelatorioTemplate {

    public void extrairDados() {
        System.out.println("Extraindo dados PDF...");
    }

    public void formatarDados() {
        System.out.println("Formatando em PDF...");
    }
}

class RelatorioCSV extends RelatorioTemplate {

    public void extrairDados() {
        System.out.println("Extraindo dados CSV...");
    }

    public void formatarDados() {
        System.out.println("Formatando em CSV...");
    }
}