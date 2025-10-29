package Observer;

import java.util.Observable;

public class MaquinaSorvete extends Observable {

    private String saborAtual;
    private String nomeMaquina;

    public MaquinaSorvete(String nomeMaquina) {
        this.nomeMaquina = nomeMaquina;
        this.saborAtual = "Nenhum";
    }

    public void produzirSabor(String novoSabor) {
        this.saborAtual = novoSabor;
        setChanged(); // Marca que o estado mudou
        notifyObservers(novoSabor); // Notifica os observadores, passando o novo sabor
    }

    public String getSaborAtual() {
        return saborAtual;
    }

    @Override
    public String toString() {
        return "MaquinaSorvete{" +
                "nome='" + nomeMaquina + '\'' +
                ", saborAtual='" + saborAtual + '\'' +
                '}';
    }
}