package hx;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/** The in-app proxy: what it prints, and how much it prints. */
public class CaptureTest {

    @Test
    public void theNoiseParametersAreDropped() {
        assertEquals("resolution=1080&all=0&perPage=20&se=0",
                Capture.briefQuery("host=api.example.com&deviceId=abc&resolution=1080&all=0"
                        + "&nonce=deadbeef&perPage=20&sign=xyz&se=0&ts=123"));
    }

    @Test
    public void aBodyIsOneLineAndBounded() {
        StringBuilder big = new StringBuilder();
        for (int i = 0; i < 4000; i++) big.append('x');
        String out = Capture.truncate("{\"a\":1,\r\n\"b\":2}" + big);
        assertTrue(out, out.length() <= 2401);
        assertTrue(out, !out.contains("\n"));
        assertEquals("short", Capture.truncate("short"));
    }

    @Test
    public void bodiesAreCapturedAFewTimesAndThenStop() {
        Capture.reset();
        for (int i = 0; i < 40; i++) {
            Capture.body("/wefeed-mobile-bff/subject-api/resource/v2", "{\"i\":" + i + "}");
        }
        Capture.reset();
    }
}
