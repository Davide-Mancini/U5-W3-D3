package davidemancini.U5_W3_D3.es3;

public class Maggiore extends Ufficiale{
    public Maggiore(int stipendio, String grado) {
        super(stipendio, grado);
    }

    @Override
    public void gestiaciRichiesta(String richiesta) {
        if(richiesta.equals("richiestaPerMaggiore")){
            System.out.println("Sono il maggiore e gestisco la richiesta");
        }else if (responsabile!=null){
            responsabile.gestiaciRichiesta(richiesta);
        }else{
            System.out.println("Ne io ne il mio superiore possiamo gestire questa richiesta");
        }
    }
    }

