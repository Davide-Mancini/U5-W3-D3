package davidemancini.U5_W3_D3.runnerInfoAdapter;

import davidemancini.U5_W3_D3.entities.Info;
import davidemancini.U5_W3_D3.entities.InfoAdapter;
import davidemancini.U5_W3_D3.entities.UserData;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;

@Component
public class Runner implements CommandLineRunner {
    SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
    @Override
    public void run(String... args) throws Exception {
        UserData userData = new UserData();
        Info info = new Info();
        info.setNome("Davide");
        info.setCognome("Mancini");
        info.DataDiNascita(format.parse("07/03/1999"));
        InfoAdapter infoAdapter= new InfoAdapter(info);
        userData.getData(infoAdapter);
        System.out.println(userData);
    }
}
