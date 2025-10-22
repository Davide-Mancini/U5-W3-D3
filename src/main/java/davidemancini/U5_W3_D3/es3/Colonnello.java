package davidemancini.U5_W3_D3.es3;

public class Colonnello extends Ufficiale{
    public Colonnello(int stipendio, String grado) {
        super(stipendio, grado);
    }

    @Override
    public void gestiaciRichiesta(String richiesta) {
        if(richiesta.equals("richiestaPerColonnello")){
            System.out.println("Sono il colonnello e gestisco la richiesta");
        }else if (responsabile!=null){
            responsabile.gestiaciRichiesta(richiesta);
        }else{
            System.out.println("Ne io ne il mio superiore possiamo gestire questa richiesta");
        }
    }
    }

