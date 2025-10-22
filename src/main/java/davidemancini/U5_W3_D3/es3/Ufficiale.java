package davidemancini.U5_W3_D3.es3;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public abstract class Ufficiale {
    protected int stipendio;
    protected String grado;
    protected Ufficiale responsabile;

    public Ufficiale(int stipendio, String grado) {
        this.stipendio = stipendio;
        this.grado = grado;
    }
    public abstract void gestiaciRichiesta(String richiesta);
}
