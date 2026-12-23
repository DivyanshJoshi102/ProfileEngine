import org.json.JSONObject;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StoreProfile {

    private static final Logger logger = LogManager.getLogger(StoreProfile.class);

    void profileStore(String geminiResponseOfPrompt){
        JSONObject profileJson = new JSONObject(geminiResponseOfPrompt);
        JSONObject superhero = profileJson.getJSONObject("superhero");
        String superheroName = superhero.getString("name");
        LocalDateTime time = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("dd-MM-yy_H-m_");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE;
        String dateTime = time.format(dateTimeFormatter1);
        File storeProfile = new File("data/UserProfile/" + dateTime + superheroName+".txt");
        try {
            storeProfile.createNewFile();
        }
        catch (Exception e){
            logger.error("[StoreProfile] Error creating user's profile", e);
        }

        try{
            FileWriter fileWriter = new FileWriter("data/UserProfile/" +dateTime+ superheroName+".txt");
            fileWriter.write(geminiResponseOfPrompt);
            fileWriter.close();
        }
        catch (Exception e){
            logger.error("[StoreProfile] error writing in user's profile",e);
        }

    }
}