package davidemancini.U5_W3_D3.es3;

public class Tenente extends Ufficiale{
    public Tenente(int stipendio, String grado) {
        super(stipendio, grado);
    }

    @Override
    public void gestiaciRichiesta(String richiesta) {
        if(richiesta.equals("richiestaPerTenente")){
            System.out.println("Sono il tenente e gestisco la richiesta");
        }else if (responsabile!=null){
            responsabile.gestiaciRichiesta(richiesta);
        }else{
            System.out.println("Ne io ne il mio superiore possiamo gestire questa richiesta");
        }
    }
}
