package android.util;

import org.kxml2.io.KXmlParser;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/** Host-only bridge to a real pull parser, matching Android's namespace-aware API. */
public final class Xml {
    public static XmlPullParser newPullParser() {
        KXmlParser parser = new KXmlParser();
        try { parser.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, true); }
        catch (XmlPullParserException e) { throw new IllegalStateException(e); }
        return parser;
    }
}
