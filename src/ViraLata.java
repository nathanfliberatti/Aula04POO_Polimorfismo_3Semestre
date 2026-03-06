public class ViraLata extends Cachorro{


    public ViraLata(String nome, int peso) {
        super(nome, peso);
    }

    public ViraLata(int peso) {
        super("Sem nome", peso);
    }

    public int getValorDoExame() {
        return 0;
    }
}
