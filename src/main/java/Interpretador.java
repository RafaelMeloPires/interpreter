public class Interpretador {

    public void interpretar(String comando, Lampada lampada) {

        Expressao expressao;

        if ("ligar".equals(comando)) {
            expressao = new ExpressaoLigar();
        } else if ("desligar".equals(comando)) {
            expressao = new ExpressaoDesligar();
        } else {
            throw new IllegalArgumentException("Comando inválido");
        }

        expressao.interpretar(lampada);
    }
}