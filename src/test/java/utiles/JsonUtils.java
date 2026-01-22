package utiles;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import org.slf4j.Logger;


public class JsonUtils {
    public static final Logger log = LoggerFactory.getLogger(JsonUtils.class);
    private static final ObjectMapper mapper = new ObjectMapper();


    public static <T> T getTestData(String path, Class<T> type){
        try(InputStream stream = new ResourceLeader().getResources(path)){

            return mapper.readValue(stream,type);

        }catch (Exception e){
            log.error("Unable to read test data {} ",path,e);
        }
        return null;
    }

}
