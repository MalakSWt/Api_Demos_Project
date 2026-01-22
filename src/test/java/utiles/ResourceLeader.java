package utiles;

import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.logging.Logger;

public class ResourceLeader {
    public static final Logger log = LoggerFactory.getLogger(ResourceLeader.class);
    public static InputStream getResources(String path) throws IOException {
        log.info("Reading Resources from location: {}",path);
        InputStream stream = ResourceLeader.class.getClassLoader().getResourceAsStream(path);
        if(Objects.nonNull(stream)){
            return stream;
        }
        return Files.newInputStream(Path.of(path));
    }
}
