
package modell;

import java.nio.file.Files;


public class SzoModell {
    private String szo;
    private boolean titkositvaVanE;

    public SzoModell(String szo, boolean titkositvaVanE) {
        this.szo = szo;
        this.titkositvaVanE = titkositvaVanE;
    }

    public SzoModell() {    //SIMA filebeolvasas
        Files.readAllLines(Path.of("szoveg.txt"))
    }

    public String getSzo() {
        return szo;
    }

    public boolean isTitkositvaVanE() {
        return titkositvaVanE;
    }

    @Override
    public String toString() {
        return "A most következő szavunk: " + szo + "titkositvaVanE = " +titkositvaVanE;
    }
    
    
    
    
    
}
