package davidemancini.U5_W3_D3.es3;

public class Capitano extends Ufficiale{
    public Capitano(int stipendio, String grado) {
        super(stipendio, grado);
    }

    @Override
    public void gestiaciRichiesta(String richiesta) {
        if(richiesta.equals("richiestaPerCapitano")){
            System.out.println("Sono il capitano e gestisco la richiesta");
        }else if (responsabile!=null){
            responsabile.gestiaciRichiesta(richiesta);
        }else{
            System.out.println("Ne io ne il mio superiore possiamo gestire questa richiesta");
        }
    }
    }

