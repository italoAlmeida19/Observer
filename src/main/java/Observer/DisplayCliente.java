package Observer;

import java.util.Observable;
import java.util.Observer;

public class DisplayCliente implements Observer {

    private String nomeDisplay;
    private String ultimaNotificacao;

    public DisplayCliente(String nomeDisplay) {
        this.nomeDisplay = nomeDisplay;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void observarMaquina(MaquinaSorvete maquina) {
        maquina.addObserver(this); // Registra este display como observador da máquina
    }

    @Override
    public void update(Observable maquinaObservada, Object argumento) {
        // O método update é chamado quando a máquina notifica uma mudança
        if (maquinaObservada instanceof MaquinaSorvete) {
            MaquinaSorvete maquina = (MaquinaSorvete) maquinaObservada;
            String novoSabor = (String) argumento; // O argumento passado por notifyObservers()

            this.ultimaNotificacao = this.nomeDisplay + ": Máquina '" + maquina.toString() +
                    "' agora produzindo sabor -> " + novoSabor;
            // System.out.println(this.ultimaNotificacao); // Opcional: imprimir no console
        }
    }
}