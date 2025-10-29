package Observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MaquinaSorveteTest {

    @Test
    void deveNotificarUmDisplay() {
        MaquinaSorvete maquina1 = new MaquinaSorvete("Máquina Principal");
        DisplayCliente displayEntrada = new DisplayCliente("Display da Entrada");

        displayEntrada.observarMaquina(maquina1);
        maquina1.produzirSabor("Chocolate");

        assertEquals("Display da Entrada: Máquina 'MaquinaSorvete{nome='Máquina Principal', saborAtual='Chocolate'}' agora produzindo sabor -> Chocolate", displayEntrada.getUltimaNotificacao());
    }

    @Test
    void deveNotificarMultiplosDisplays() {
        MaquinaSorvete maquina1 = new MaquinaSorvete("Máquina Principal");
        DisplayCliente displayEntrada = new DisplayCliente("Display da Entrada");
        DisplayCliente displayBalcao = new DisplayCliente("Display do Balcão");

        displayEntrada.observarMaquina(maquina1);
        displayBalcao.observarMaquina(maquina1);

        maquina1.produzirSabor("Morango");

        assertEquals("Display da Entrada: Máquina 'MaquinaSorvete{nome='Máquina Principal', saborAtual='Morango'}' agora produzindo sabor -> Morango", displayEntrada.getUltimaNotificacao());
        assertEquals("Display do Balcão: Máquina 'MaquinaSorvete{nome='Máquina Principal', saborAtual='Morango'}' agora produzindo sabor -> Morango", displayBalcao.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarDisplayNaoRegistrado() {
        MaquinaSorvete maquina1 = new MaquinaSorvete("Máquina Principal");
        DisplayCliente displayEntrada = new DisplayCliente("Display da Entrada");
        // displayEntrada NÃO foi registrado como observador

        maquina1.produzirSabor("Baunilha");

        assertNull(displayEntrada.getUltimaNotificacao());
    }

    @Test
    void deveNotificarApenasDisplaysDaMaquinaCorreta() {
        MaquinaSorvete maquina1 = new MaquinaSorvete("Máquina Principal");
        MaquinaSorvete maquina2 = new MaquinaSorvete("Máquina Secundária");

        DisplayCliente display1 = new DisplayCliente("Display 1");
        DisplayCliente display2 = new DisplayCliente("Display 2");

        display1.observarMaquina(maquina1); // Display 1 observa Máquina 1
        display2.observarMaquina(maquina2); // Display 2 observa Máquina 2

        maquina1.produzirSabor("Creme"); // Apenas Display 1 deve ser notificado

        assertEquals("Display 1: Máquina 'MaquinaSorvete{nome='Máquina Principal', saborAtual='Creme'}' agora produzindo sabor -> Creme", display1.getUltimaNotificacao());
        assertNull(display2.getUltimaNotificacao()); // Display 2 não deve ter sido notificado
    }
}