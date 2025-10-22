package davidemancini.U5_W3_D3.entities;

import lombok.ToString;

@ToString
public class UserData {


        private String nomeCompleto;
        private int eta;
        public void getData(DataSource ds) {
            nomeCompleto = ds.getNomeCompleto();
            eta = ds.getEta();
        }
}
