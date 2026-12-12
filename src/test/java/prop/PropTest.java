package prop;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;

public class PropTest{

    @Test
    public void testGetPropPath(){
        Path path = PropService.getPropPath();
        assertNotNull(path);
    }
}