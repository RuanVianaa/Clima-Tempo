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