//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Clinica c = new Clinica();

        Animal a1 = new Cachorro("Bob", 30);
        Animal a2 = new Gato("Tom", 5);

        a1.fazBarulho();
        a2.fazBarulho();

        c.fazOrcamento(a1, true);
        c.fazOrcamento(a2);

        Animal[] animais ={
            a1,
            a2,
            new Cachorro("Pitty", 8),
            new ViraLata("Pretinha", 10),
            new Gato("Branquinho", 5),
            new Cachorro("Gukesh", 15),
            new Gato("Nata", 6),
            new ViraLata(12)
        };


    }
}