import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorDeArquivo {

    public void salvarJson(Endereco endereco) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(endereco);

        FileWriter file = new FileWriter("endereco" + endereco.cep() + ".json");
        file.write(json);
        file.close();
    }
}
