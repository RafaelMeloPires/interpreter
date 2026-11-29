public class ExpressaoDesligar implements Expressao {

    public void interpretar(Lampada lampada) {
        lampada.setLigada(false);
    }
}