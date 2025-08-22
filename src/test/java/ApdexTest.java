import org.example.Apdex;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApdexTest {

    @Test
    public void validaApdex(){
        Apdex apdex = new Apdex();
        float result = apdex.calc(90,10,100);
        assertEquals(0.95, result, 0.01);
    }




}
 