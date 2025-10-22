package davidemancini.U5_W3_D3.entities;

import lombok.ToString;

import java.time.LocalDate;
import java.time.ZoneId;
@ToString
public class InfoAdapter implements DataSource{
    private Info info;

    public InfoAdapter(Info info) {
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        return info.getNome()+" " + info.getCognome();
    }

    @Override
    public int getEta() {
        return LocalDate.now().getYear()-info.getDataDiNascita().toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getYear();
    }
}
