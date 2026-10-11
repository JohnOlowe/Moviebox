/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.util.Log;
import com.transsion.api.gateway.utils.LogUtils$1;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class LogUtils {
    public static final int A = 7;
    private static final String ARGS = "args";
    private static final String BOTTOM_BORDER = "|---------------------------------------------------------------------------------------------------";
    public static final int D = 3;
    public static final int E = 6;
    private static final int FILE = 16;
    private static final String FILE_SEP;
    private static final Format FORMAT;
    public static final int I = 4;
    private static final int JSON = 32;
    private static final String LEFT_BORDER = "| ";
    private static final String LINE_SEP;
    private static final int MAX_LEN = 4000;
    private static final String NULL = "null";
    private static final String NULL_TIPS = "Log with null object.";
    private static final char[] T;
    private static final String TOP_BORDER = "|---------------------------------------------------------------------------------------------------";
    public static final int V = 2;
    public static final int W = 5;
    private static final int XML = 48;
    private static String defaultDir;
    private static String dir;
    private static ExecutorService executor;
    private static int sConsoleFilter = 2;
    private static int sFileFilter = 2;
    private static String sGlobalTag = "TAG";
    private static boolean sLog2ConsoleSwitch = true;
    private static boolean sLog2FileSwitch = false;
    private static boolean sLogBorderSwitch = true;
    private static boolean sLogHeadSwitch = true;
    private static boolean sLogSwitch = false;
    private static boolean sTagIsSpace = true;

    static {
        Object object;
        char[] cArray = object = new char[6];
        char[] cArray2 = object;
        cArray[0] = 86;
        cArray2[1] = 68;
        cArray[2] = 73;
        cArray2[3] = 87;
        cArray[4] = 69;
        cArray2[5] = 65;
        T = object;
        FILE_SEP = System.getProperty("file.separator");
        LINE_SEP = System.getProperty("line.separator");
        object = new SimpleDateFormat;
        Locale locale = Locale.getDefault();
        object("MM-dd HH:mm:ss.SSS ", locale);
        FORMAT = object;
    }

    private LogUtils() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("u can't instantiate me...");
        throw unsupportedOperationException;
    }

    public static void a(Object object) {
        String string2 = sGlobalTag;
        Object[] objectArray = new Object[]{object};
        LogUtils.log(7, string2, objectArray);
    }

    public static void a(String string2, Object ... objectArray) {
        LogUtils.log(7, string2, objectArray);
    }

    public static /* synthetic */ boolean access$000() {
        return sLogSwitch;
    }

    public static /* synthetic */ boolean access$002(boolean bl) {
        sLogSwitch = bl;
        return bl;
    }

    public static /* synthetic */ boolean access$100() {
        return sLog2ConsoleSwitch;
    }

    public static /* synthetic */ int access$1000() {
        return sConsoleFilter;
    }

    public static /* synthetic */ int access$1002(int n8) {
        sConsoleFilter = n8;
        return n8;
    }

    public static /* synthetic */ boolean access$102(boolean bl) {
        sLog2ConsoleSwitch = bl;
        return bl;
    }

    public static /* synthetic */ int access$1100() {
        return sFileFilter;
    }

    public static /* synthetic */ int access$1102(int n8) {
        sFileFilter = n8;
        return n8;
    }

    public static /* synthetic */ String access$1200() {
        return LINE_SEP;
    }

    public static /* synthetic */ String access$1300() {
        return defaultDir;
    }

    public static /* synthetic */ char[] access$1400() {
        return T;
    }

    public static /* synthetic */ boolean access$200(String string2) {
        return LogUtils.isSpace(string2);
    }

    public static /* synthetic */ String access$300() {
        return sGlobalTag;
    }

    public static /* synthetic */ String access$302(String string2) {
        sGlobalTag = string2;
        return string2;
    }

    public static /* synthetic */ boolean access$400() {
        return sTagIsSpace;
    }

    public static /* synthetic */ boolean access$402(boolean bl) {
        sTagIsSpace = bl;
        return bl;
    }

    public static /* synthetic */ boolean access$500() {
        return sLogHeadSwitch;
    }

    public static /* synthetic */ boolean access$502(boolean bl) {
        sLogHeadSwitch = bl;
        return bl;
    }

    public static /* synthetic */ boolean access$600() {
        return sLog2FileSwitch;
    }

    public static /* synthetic */ boolean access$602(boolean bl) {
        sLog2FileSwitch = bl;
        return bl;
    }

    public static /* synthetic */ String access$700() {
        return dir;
    }

    public static /* synthetic */ String access$702(String string2) {
        dir = string2;
        return string2;
    }

    public static /* synthetic */ String access$800() {
        return FILE_SEP;
    }

    public static /* synthetic */ boolean access$900() {
        return sLogBorderSwitch;
    }

    public static /* synthetic */ boolean access$902(boolean bl) {
        sLogBorderSwitch = bl;
        return bl;
    }

    private static String addLeftBorder(String stringArray) {
        boolean bl = sLogBorderSwitch;
        if (!bl) {
            return stringArray;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = LINE_SEP;
        for (String string3 : stringArray.split(string2)) {
            String string4 = LEFT_BORDER;
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            string3 = LINE_SEP;
            stringBuilder.append(string3);
        }
        return stringBuilder.toString();
    }

    public static byte[] compress(byte[] byArray) {
        Throwable throwable2;
        Deflater deflater;
        block8: {
            ByteArrayOutputStream byteArrayOutputStream;
            block7: {
                byteArrayOutputStream = new ByteArrayOutputStream();
                int n8 = 1;
                deflater = new Deflater(n8);
                deflater.setInput(byArray);
                deflater.finish();
                int n9 = 2048;
                try {
                    byArray = new byte[n9];
                }
                catch (Throwable throwable2) {}
                while (true) {
                    n8 = deflater.finished() ? '\u0001' : '\u0000';
                    if (n8 != 0) break block7;
                    break;
                }
                {
                    n8 = deflater.deflate(byArray);
                    byteArrayOutputStream.write(byArray, 0, n8);
                    continue;
                }
                break block8;
            }
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        }
        deflater.end();
        throw throwable2;
    }

    private static boolean createOrExistsDir(File file) {
        boolean bl;
        boolean bl2;
        if (file != null && ((bl2 = file.exists()) ? (bl = file.isDirectory()) : (bl = file.mkdirs()))) {
            bl = true;
        } else {
            bl = false;
            file = null;
        }
        return bl;
    }

    private static boolean createOrExistsFile(String object) {
        File file = new File((String)object);
        boolean bl = file.exists();
        if (bl) {
            return file.isFile();
        }
        object = file.getParentFile();
        bl = LogUtils.createOrExistsDir((File)object);
        if (!bl) {
            return false;
        }
        try {
            return file.createNewFile();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return false;
        }
    }

    public static void d(Object object) {
        String string2 = sGlobalTag;
        Object[] objectArray = new Object[]{object};
        LogUtils.log(3, string2, objectArray);
    }

    public static void d(String string2, Object ... objectArray) {
        LogUtils.log(3, string2, objectArray);
    }

    public static void e(Object object) {
        String string2 = sGlobalTag;
        Object[] objectArray = new Object[]{object};
        LogUtils.log(6, string2, objectArray);
    }

    public static void e(String string2, Object ... objectArray) {
        LogUtils.log(6, string2, objectArray);
    }

    public static void file(int n8, Object object) {
        String string2 = sGlobalTag;
        Object[] objectArray = new Object[]{object};
        LogUtils.log(n8 |= 0x10, string2, objectArray);
    }

    public static void file(int n8, String string2, Object object) {
        Object[] objectArray = new Object[]{object};
        LogUtils.log(n8 |= 0x10, string2, objectArray);
    }

    public static void file(Object object) {
        String string2 = sGlobalTag;
        Object[] objectArray = new Object[]{object};
        LogUtils.log(19, string2, objectArray);
    }

    public static void file(String string2, Object object) {
        Object[] objectArray = new Object[]{object};
        LogUtils.log(19, string2, objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String formatJson(String string2) {
        JSONException jSONException2;
        block3: {
            int n8;
            boolean bl;
            Object object = "{";
            try {
                bl = string2.startsWith((String)object);
                n8 = 4;
                if (bl) {
                    object = new JSONObject(string2);
                    return ((JSONObject)object).toString(n8);
                }
            }
            catch (JSONException jSONException2) {
                break block3;
            }
            object = "[";
            bl = string2.startsWith((String)object);
            if (!bl) return string2;
            object = new JSONArray(string2);
            return ((JSONArray)object).toString(n8);
        }
        jSONException2.printStackTrace();
        return string2;
    }

    private static String formatXml(String string2) {
        String string3 = ">";
        Object object = new StringReader(string2);
        Object object2 = new StreamSource((Reader)object);
        Object object3 = new StringWriter();
        object = new StreamResult((Writer)object3);
        object3 = TransformerFactory.newInstance();
        object3 = ((TransformerFactory)object3).newTransformer();
        String string4 = "indent";
        String string5 = "yes";
        ((Transformer)object3).setOutputProperty(string4, string5);
        string4 = "{http://xml.apache.org/xslt}indent-amount";
        string5 = "4";
        ((Transformer)object3).setOutputProperty(string4, string5);
        ((Transformer)object3).transform((Source)object2, (Result)object);
        object2 = ((StreamResult)object).getWriter();
        object2 = object2.toString();
        object = new StringBuilder();
        ((StringBuilder)object).append(string3);
        object3 = LINE_SEP;
        ((StringBuilder)object).append((String)object3);
        object = ((StringBuilder)object).toString();
        try {
            string2 = ((String)object2).replaceFirst(string3, (String)object);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return string2;
    }

    public static void i(Object object) {
        String string2 = sGlobalTag;
        Object[] objectArray = new Object[]{object};
        LogUtils.log(4, string2, objectArray);
    }

    public static void i(String string2, Object ... objectArray) {
        LogUtils.log(4, string2, objectArray);
    }

    private static boolean isSpace(String string2) {
        boolean bl = true;
        if (string2 == null) {
            return bl;
        }
        int n8 = string2.length();
        for (int i8 = 0; i8 < n8; ++i8) {
            boolean bl2 = Character.isWhitespace(string2.charAt(i8));
            if (bl2) continue;
            return false;
        }
        return bl;
    }

    public static void json(int n8, String string2) {
        String string3 = sGlobalTag;
        Object[] objectArray = new Object[]{string2};
        LogUtils.log(n8 |= 0x20, string3, objectArray);
    }

    public static void json(int n8, String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        LogUtils.log(n8 |= 0x20, string2, objectArray);
    }

    public static void json(String string2) {
        String string3 = sGlobalTag;
        Object[] objectArray = new Object[]{string2};
        LogUtils.log(35, string3, objectArray);
    }

    public static void json(String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        LogUtils.log(35, string2, objectArray);
    }

    private static void log(int n8, String object, Object ... object2) {
        int n9 = object.length();
        StringBuilder stringBuilder = null;
        int n10 = 23;
        Object object3 = n9 > n10 ? object.substring(0, n10) : object;
        n10 = 3;
        n9 = Log.isLoggable((String)object3, n10) ? '\u0001' : '\u0000';
        if (n9 == 0 && ((n9 = (int)(sLogSwitch ? '\u0001' : '\u0000')) == 0 || (n9 = (int)(sLog2ConsoleSwitch ? '\u0001' : '\u0000')) == 0 && (n9 = (int)(sLog2FileSwitch ? '\u0001' : '\u0000')) == 0)) {
            return;
        }
        n9 = n8 & 0xF;
        n8 &= 0xF0;
        n10 = sConsoleFilter;
        if (n9 < n10 && n9 < (n10 = sFileFilter)) {
            return;
        }
        object = LogUtils.processTagAndHead((String)object);
        object2 = LogUtils.processBody(n8, object2);
        n10 = sLog2ConsoleSwitch ? '\u0001' : '\u0000';
        if (n10 != 0 && n9 >= (n10 = sConsoleFilter)) {
            String string2 = object[0];
            int n11 = 1;
            String string3 = object[n11];
            LogUtils.print2Console(n9, string2, string3, (String)object2);
        }
        if (((n10 = (int)(sLog2FileSwitch ? '\u0001' : '\u0000')) != 0 || n8 == (n10 = 16)) && n9 >= (n8 = sFileFilter)) {
            String string4 = object[0];
            stringBuilder = new StringBuilder();
            n10 = 2;
            object = object[n10];
            stringBuilder.append((String)object);
            stringBuilder.append((String)object2);
            object = stringBuilder.toString();
            LogUtils.print2File(n9, string4, (String)object);
        }
    }

    private static void print(int n8, String string2, String string3) {
        Log.println(n8, string2, string3);
    }

    private static void print2Console(int n8, String string2, String string3, String charSequence) {
        int n9;
        CharSequence charSequence2;
        boolean bl = sLogHeadSwitch;
        if (bl) {
            charSequence2 = new StringBuilder();
            String string4 = "\n";
            ((StringBuilder)charSequence2).append(string4);
            ((StringBuilder)charSequence2).append(string3);
            string3 = ((StringBuilder)charSequence2).toString();
            LogUtils.print(n8, string2, string3);
        } else {
            string3 = " \n";
            LogUtils.print(n8, string2, string3);
        }
        int n10 = sLogBorderSwitch;
        charSequence2 = "|---------------------------------------------------------------------------------------------------";
        if (n10 != 0) {
            LogUtils.print(n8, string2, (String)charSequence2);
            charSequence = LogUtils.addLeftBorder((String)charSequence);
        }
        if ((n9 = (n10 = ((String)charSequence).length()) / 4000) > 0) {
            String string5;
            int n11 = 4000;
            String string6 = ((String)charSequence).substring(0, n11);
            LogUtils.print(n8, string2, string6);
            int n12 = 1;
            while (true) {
                string5 = LEFT_BORDER;
                if (n12 >= n9) break;
                int n13 = n11 + 4000;
                String string7 = ((String)charSequence).substring(n11, n13);
                boolean bl2 = sLogBorderSwitch;
                if (bl2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string5);
                    stringBuilder.append(string7);
                    string7 = stringBuilder.toString();
                }
                LogUtils.print(n8, string2, string7);
                ++n12;
                n11 = n13;
            }
            string3 = ((String)charSequence).substring(n11, n10);
            boolean bl3 = sLogBorderSwitch;
            if (bl3) {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(string5);
                ((StringBuilder)charSequence).append(string3);
                string3 = ((StringBuilder)charSequence).toString();
            }
            LogUtils.print(n8, string2, string3);
        } else {
            LogUtils.print(n8, string2, (String)charSequence);
        }
        n10 = sLogBorderSwitch ? '\u0001' : '\u0000';
        if (n10 != 0) {
            LogUtils.print(n8, string2, (String)charSequence2);
        }
    }

    private static void print2File(int c9, String string2, String object) {
        long l8 = System.currentTimeMillis();
        Object object2 = new Date(l8);
        object2 = FORMAT.format(object2);
        String string3 = ((String)object2).substring(0, 5);
        int n8 = 6;
        object2 = ((String)object2).substring(n8);
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = dir;
        if (string4 == null) {
            string4 = defaultDir;
        }
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        stringBuilder.append(".txt");
        string3 = stringBuilder.toString();
        n8 = LogUtils.createOrExistsFile(string3) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            CharSequence charSequence = new StringBuilder();
            charSequence.append("log to ");
            charSequence.append(string3);
            charSequence.append(" failed!");
            charSequence = charSequence.toString();
            Log.e(string2, (String)charSequence);
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        object2 = T;
        c9 += -2;
        c9 = (char)object2[c9];
        stringBuilder.append(c9);
        stringBuilder.append("/");
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        String string5 = LINE_SEP;
        stringBuilder.append(string5);
        string5 = stringBuilder.toString();
        object = executor;
        if (object == null) {
            executor = object = Executors.newSingleThreadExecutor();
        }
        object = executor;
        object2 = new LogUtils$1(string3, string5, string2);
        object.execute((Runnable)object2);
    }

    private static String processBody(int n8, Object ... object) {
        String string2;
        if (object != null) {
            int n9 = ((Object[])object).length;
            string2 = NULL;
            int n10 = 1;
            if (n9 == n10) {
                if ((object = object[0]) != null) {
                    string2 = object.toString();
                }
                int n11 = 32;
                if (n8 == n11) {
                    string2 = LogUtils.formatJson(string2);
                } else {
                    n11 = 48;
                    if (n8 == n11) {
                        string2 = LogUtils.formatXml(string2);
                    }
                }
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                n9 = ((Object[])object).length;
                for (int i8 = 0; i8 < n9; ++i8) {
                    Object object2 = object[i8];
                    stringBuilder.append(ARGS);
                    stringBuilder.append("[");
                    stringBuilder.append(i8);
                    stringBuilder.append("]");
                    String string3 = " = ";
                    stringBuilder.append(string3);
                    object2 = object2 == null ? string2 : object2.toString();
                    stringBuilder.append((String)object2);
                    object2 = LINE_SEP;
                    stringBuilder.append((String)object2);
                }
                string2 = stringBuilder.toString();
            }
        } else {
            string2 = NULL_TIPS;
        }
        return string2;
    }

    private static String[] processTagAndHead(String string2) {
        String string3 = null;
        int n8 = 1;
        boolean bl = sTagIsSpace;
        if (!bl && !(bl = sLogHeadSwitch)) {
            string2 = sGlobalTag;
        } else {
            boolean bl2;
            Object object = Thread.currentThread().getStackTrace();
            int n9 = 5;
            String string4 = ((StackTraceElement)(object = object[n9])).getClassName();
            Object object2 = string4.split("\\.");
            int n10 = ((String[])object2).length;
            if (n10 > 0) {
                n9 = ((String[])object2).length - n8;
                string4 = object2[n9];
            }
            if (bl2 = string4.contains((CharSequence)(object2 = "$"))) {
                object2 = "\\$";
                string4 = string4.split((String)object2)[0];
            }
            if ((bl2 = sTagIsSpace) && (bl2 = LogUtils.isSpace(string2))) {
                string2 = string4;
            }
            if (bl2 = sLogHeadSwitch) {
                object2 = new Formatter();
                String string5 = Thread.currentThread().getName();
                String string6 = ((StackTraceElement)object).getMethodName();
                object = ((StackTraceElement)object).getLineNumber();
                Object[] objectArray = new Object[4];
                objectArray[0] = string5;
                objectArray[n8] = string6;
                objectArray[2] = string4;
                objectArray[3] = object;
                string3 = ((Formatter)object2).format("%s, %s(%s.java:%d)", objectArray).toString();
                CharSequence charSequence = new StringBuilder();
                charSequence.append(string3);
                object = LINE_SEP;
                charSequence.append((String)object);
                charSequence = charSequence.toString();
                object = new StringBuilder();
                ((StringBuilder)object).append(" [");
                ((StringBuilder)object).append(string3);
                ((StringBuilder)object).append("]: ");
                string3 = ((StringBuilder)object).toString();
                return new String[]{string2, charSequence, string3};
            }
        }
        return new String[]{string2, "", ": "};
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static byte[] uncompress(byte[] byArray) {
        Inflater inflater;
        ByteArrayOutputStream byteArrayOutputStream;
        block6: {
            byteArrayOutputStream = new ByteArrayOutputStream();
            inflater = new Inflater();
            try {
                inflater.setInput(byArray);
                int n8 = 2048;
                byArray = new byte[n8];
                break block6;
            }
            catch (Throwable throwable) {}
            inflater.end();
            throw throwable;
        }
        while (true) {
            int n9;
            boolean bl;
            if (bl = inflater.finished()) {
                inflater.end();
                return byteArrayOutputStream.toByteArray();
            }
            bl = false;
            try {
                n9 = inflater.inflate(byArray);
            }
            catch (DataFormatException dataFormatException) {
                dataFormatException.printStackTrace();
                n9 = 0;
                Object var6_7 = null;
            }
            byteArrayOutputStream.write(byArray, 0, n9);
        }
    }

    public static void v(Object object) {
        String string2 = sGlobalTag;
        Object[] objectArray = new Object[]{object};
        LogUtils.log(2, string2, objectArray);
    }

    public static void v(String string2, Object ... objectArray) {
        LogUtils.log(2, string2, objectArray);
    }

    public static void w(Object object) {
        String string2 = sGlobalTag;
        Object[] objectArray = new Object[]{object};
        LogUtils.log(5, string2, objectArray);
    }

    public static void w(String string2, Object ... objectArray) {
        LogUtils.log(5, string2, objectArray);
    }

    public static void xml(int n8, String string2) {
        String string3 = sGlobalTag;
        Object[] objectArray = new Object[]{string2};
        LogUtils.log(n8 |= 0x30, string3, objectArray);
    }

    public static void xml(int n8, String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        LogUtils.log(n8 |= 0x30, string2, objectArray);
    }

    public static void xml(String string2) {
        String string3 = sGlobalTag;
        Object[] objectArray = new Object[]{string2};
        LogUtils.log(51, string3, objectArray);
    }

    public static void xml(String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        LogUtils.log(51, string2, objectArray);
    }
}

