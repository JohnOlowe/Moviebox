/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils$1;
import com.transsion.api.gateway.utils.ObjectLogUtils$Builder;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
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

public final class ObjectLogUtils {
    public static final int A = 7;
    public static final int D = 3;
    public static final int E = 6;
    private static final String FILE_SEP;
    public static final int I = 4;
    private static final String LINE_SEP;
    private static final char[] T;
    public static final int V = 2;
    public static final int W = 5;
    private final String ARGS;
    private final String BOTTOM_BORDER;
    private final int FILE;
    private final Format FORMAT;
    private final int JSON;
    private final String LEFT_BORDER;
    private final int MAX_LEN;
    private final String NULL;
    private final String NULL_TIPS;
    private final String TOP_BORDER;
    private final int XML;
    public ObjectLogUtils$Builder builder;
    private ExecutorService executor;
    private int invokeLayer;

    static {
        char[] cArray;
        char[] cArray2 = cArray = new char[6];
        char[] cArray3 = cArray;
        cArray2[0] = 86;
        cArray3[1] = 68;
        cArray2[2] = 73;
        cArray3[3] = 87;
        cArray2[4] = 69;
        cArray3[5] = 65;
        T = cArray;
        FILE_SEP = System.getProperty("file.separator");
        LINE_SEP = System.getProperty("line.separator");
    }

    private ObjectLogUtils(ObjectLogUtils$Builder objectLogUtils$Builder) {
        this.FILE = 16;
        this.JSON = 32;
        this.XML = 48;
        Object object = "|---------------------------------------------------------------------------------------------------";
        this.TOP_BORDER = object;
        this.LEFT_BORDER = "| ";
        this.BOTTOM_BORDER = object;
        this.MAX_LEN = 4000;
        Locale locale = Locale.getDefault();
        this.FORMAT = object = new SimpleDateFormat("MM-dd HH:mm:ss.SSS ", locale);
        this.NULL_TIPS = "Log with null object.";
        this.NULL = "null";
        this.ARGS = "args";
        new ObjectLogUtils$Builder();
        this.invokeLayer = 0;
        this.builder = objectLogUtils$Builder;
    }

    public /* synthetic */ ObjectLogUtils(ObjectLogUtils$Builder objectLogUtils$Builder, ObjectLogUtils$1 var2_2) {
        this(objectLogUtils$Builder);
    }

    public static /* synthetic */ boolean access$000(String string2) {
        return ObjectLogUtils.isSpace(string2);
    }

    public static /* synthetic */ String access$100() {
        return FILE_SEP;
    }

    public static /* synthetic */ String access$200() {
        return LINE_SEP;
    }

    public static /* synthetic */ char[] access$300() {
        return T;
    }

    private String addLeftBorder(String stringArray) {
        Object object = this.builder;
        boolean bl = ObjectLogUtils$Builder.access$1300((ObjectLogUtils$Builder)object);
        if (!bl) {
            return stringArray;
        }
        object = new StringBuilder();
        String string2 = LINE_SEP;
        for (String string3 : stringArray.split(string2)) {
            String string4 = "| ";
            ((StringBuilder)object).append(string4);
            ((StringBuilder)object).append(string3);
            string3 = LINE_SEP;
            ((StringBuilder)object).append(string3);
        }
        return ((StringBuilder)object).toString();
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
        bl = ObjectLogUtils.createOrExistsDir((File)object);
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

    private String formatXml(String string2) {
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static File getExternalCacheDir(Context object) {
        boolean bl = true;
        Object object2 = Environment.class;
        Object object3 = "sUserRequired";
        try {
            object2 = ((Class)object2).getDeclaredField((String)object3);
            ((AccessibleObject)object2).setAccessible(bl);
            object3 = new Environment();
            bl = ((Field)object2).getBoolean(object3);
        }
        catch (Exception exception) {}
        if (bl) return null;
        try {
            return ((Context)object).getExternalCacheDir();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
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

    private void log(int n8, String object, Object ... object2) {
        Object object3;
        int n9 = object.length();
        StringBuilder stringBuilder = null;
        int n10 = 23;
        Object object4 = n9 > n10 ? object.substring(0, n10) : object;
        n10 = 3;
        n9 = Log.isLoggable((String)object4, n10) ? '\u0001' : '\u0000';
        if (n9 == 0 && ((n9 = (int)(ObjectLogUtils$Builder.access$600((ObjectLogUtils$Builder)(object4 = this.builder)) ? '\u0001' : '\u0000')) == 0 || (n9 = (int)(ObjectLogUtils$Builder.access$700((ObjectLogUtils$Builder)(object4 = this.builder)) ? '\u0001' : '\u0000')) == 0 && (n9 = (int)(ObjectLogUtils$Builder.access$800((ObjectLogUtils$Builder)(object4 = this.builder)) ? '\u0001' : '\u0000')) == 0)) {
            return;
        }
        n9 = n8 & 0xF;
        n8 &= 0xF0;
        Object object5 = this.builder;
        n10 = ObjectLogUtils$Builder.access$900((ObjectLogUtils$Builder)object5);
        if (n9 < n10 && n9 < (n10 = ObjectLogUtils$Builder.access$1000((ObjectLogUtils$Builder)(object5 = this.builder)))) {
            return;
        }
        object = this.processTagAndHead((String)object);
        object2 = this.processBody(n8, object2);
        object5 = this.builder;
        n10 = ObjectLogUtils$Builder.access$700((ObjectLogUtils$Builder)object5) ? '\u0001' : '\u0000';
        if (n10 != 0 && n9 >= (n10 = ObjectLogUtils$Builder.access$900((ObjectLogUtils$Builder)(object5 = this.builder)))) {
            object5 = object[0];
            int n11 = 1;
            String string2 = object[n11];
            this.print2Console(n9, (String)object5, string2, (String)object2);
        }
        if (((n10 = (int)(ObjectLogUtils$Builder.access$800((ObjectLogUtils$Builder)(object5 = this.builder)) ? '\u0001' : '\u0000')) != 0 || n8 == (n10 = 16)) && n9 >= (n8 = ObjectLogUtils$Builder.access$1000((ObjectLogUtils$Builder)(object3 = this.builder)))) {
            object3 = object[0];
            stringBuilder = new StringBuilder();
            n10 = 2;
            object = object[n10];
            stringBuilder.append((String)object);
            stringBuilder.append((String)object2);
            object = stringBuilder.toString();
            this.print2File(n9, (String)object3, (String)object);
        }
    }

    private static void print(int n8, String string2, String string3) {
        Log.println(n8, string2, string3);
    }

    private void print2Console(int n8, String string2, String object, String object2) {
        int n9;
        Object object3 = this.builder;
        boolean bl = ObjectLogUtils$Builder.access$1200((ObjectLogUtils$Builder)object3);
        if (bl) {
            object3 = new StringBuilder();
            String string3 = "\n";
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append((String)object);
            object = ((StringBuilder)object3).toString();
            ObjectLogUtils.print(n8, string2, (String)object);
        } else {
            object = " \n";
            ObjectLogUtils.print(n8, string2, (String)object);
        }
        object = this.builder;
        int n10 = ObjectLogUtils$Builder.access$1300((ObjectLogUtils$Builder)object);
        object3 = "|---------------------------------------------------------------------------------------------------";
        if (n10 != 0) {
            ObjectLogUtils.print(n8, string2, (String)object3);
            object2 = this.addLeftBorder((String)object2);
        }
        if ((n9 = (n10 = ((String)object2).length()) / 4000) > 0) {
            String string4;
            int n11 = 4000;
            String string5 = ((String)object2).substring(0, n11);
            ObjectLogUtils.print(n8, string2, string5);
            int n12 = 1;
            while (true) {
                string4 = "| ";
                if (n12 >= n9) break;
                int n13 = n11 + 4000;
                String string6 = ((String)object2).substring(n11, n13);
                Object object4 = this.builder;
                boolean bl2 = ObjectLogUtils$Builder.access$1300((ObjectLogUtils$Builder)object4);
                if (bl2) {
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append(string4);
                    ((StringBuilder)object4).append(string6);
                    string6 = ((StringBuilder)object4).toString();
                }
                ObjectLogUtils.print(n8, string2, string6);
                ++n12;
                n11 = n13;
            }
            object = ((String)object2).substring(n11, n10);
            object2 = this.builder;
            boolean bl3 = ObjectLogUtils$Builder.access$1300((ObjectLogUtils$Builder)object2);
            if (bl3) {
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(string4);
                ((StringBuilder)object2).append((String)object);
                object = ((StringBuilder)object2).toString();
            }
            ObjectLogUtils.print(n8, string2, (String)object);
        } else {
            ObjectLogUtils.print(n8, string2, (String)object2);
        }
        object = this.builder;
        n10 = ObjectLogUtils$Builder.access$1300((ObjectLogUtils$Builder)object) ? '\u0001' : '\u0000';
        if (n10 != 0) {
            ObjectLogUtils.print(n8, string2, (String)object3);
        }
    }

    private void print2File(int c9, String string2, String object) {
        String string3;
        long l8 = System.currentTimeMillis();
        Object object2 = new Date(l8);
        object2 = this.FORMAT.format(object2);
        String string4 = ((String)object2).substring(0, 5);
        int n8 = 6;
        object2 = ((String)object2).substring(n8);
        Object object3 = ObjectLogUtils$Builder.access$1400(this.builder);
        if (object3 == null) {
            object3 = Environment.getExternalStorageState();
            n8 = "mounted".equals(object3) ? '\u0001' : '\u0000';
            string3 = "log";
            if (n8 != 0 && (object3 = ObjectLogUtils.getExternalCacheDir(ContextUtils.getContext())) != null) {
                object3 = this.builder;
                StringBuilder stringBuilder = new StringBuilder();
                Object object4 = ObjectLogUtils.getExternalCacheDir(ContextUtils.getContext());
                stringBuilder.append(object4);
                object4 = FILE_SEP;
                stringBuilder.append((String)object4);
                stringBuilder.append(string3);
                stringBuilder.append((String)object4);
                string3 = stringBuilder.toString();
                ObjectLogUtils$Builder.access$1402((ObjectLogUtils$Builder)object3, string3);
            } else {
                object3 = this.builder;
                StringBuilder stringBuilder = new StringBuilder();
                Object object5 = ContextUtils.getContext().getCacheDir();
                stringBuilder.append(object5);
                object5 = FILE_SEP;
                stringBuilder.append((String)object5);
                stringBuilder.append(string3);
                stringBuilder.append((String)object5);
                string3 = stringBuilder.toString();
                ObjectLogUtils$Builder.access$1402((ObjectLogUtils$Builder)object3, string3);
            }
        }
        object3 = new StringBuilder();
        string3 = ObjectLogUtils$Builder.access$1500(this.builder);
        string3 = string3 == null ? ObjectLogUtils$Builder.access$1400(this.builder) : ObjectLogUtils$Builder.access$1500(this.builder);
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(string4);
        ((StringBuilder)object3).append(".txt");
        string4 = ((StringBuilder)object3).toString();
        n8 = ObjectLogUtils.createOrExistsFile(string4) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            CharSequence charSequence = new StringBuilder();
            charSequence.append("log to ");
            charSequence.append(string4);
            charSequence.append(" failed!");
            charSequence = charSequence.toString();
            Log.e(string2, (String)charSequence);
            return;
        }
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        object2 = T;
        c9 += -2;
        c9 = (char)object2[c9];
        ((StringBuilder)object3).append(c9);
        ((StringBuilder)object3).append("/");
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object);
        String string5 = LINE_SEP;
        ((StringBuilder)object3).append(string5);
        string5 = ((StringBuilder)object3).toString();
        object = this.executor;
        if (object == null) {
            this.executor = object = Executors.newSingleThreadExecutor();
        }
        object = this.executor;
        object2 = new ObjectLogUtils$1(this, string4, string5, string2);
        object.execute((Runnable)object2);
    }

    private String processBody(int n8, Object ... object) {
        String string2;
        if (object != null) {
            int n9 = ((Object[])object).length;
            string2 = "null";
            int n10 = 1;
            if (n9 == n10) {
                if ((object = object[0]) != null) {
                    string2 = object.toString();
                }
                int n11 = 32;
                if (n8 == n11) {
                    string2 = ObjectLogUtils.formatJson(string2);
                } else {
                    n11 = 48;
                    if (n8 == n11) {
                        string2 = this.formatXml(string2);
                    }
                }
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                n9 = ((Object[])object).length;
                for (int i8 = 0; i8 < n9; ++i8) {
                    Object object2 = object[i8];
                    stringBuilder.append("args");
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
            string2 = "Log with null object.";
        }
        return string2;
    }

    private String[] processTagAndHead(String string2) {
        String string3 = null;
        int n8 = 1;
        Object object = this.builder;
        boolean bl = ObjectLogUtils$Builder.access$1100((ObjectLogUtils$Builder)object);
        if (!bl && !(bl = ObjectLogUtils$Builder.access$1200((ObjectLogUtils$Builder)(object = this.builder)))) {
            string2 = ObjectLogUtils$Builder.access$500(this.builder);
        } else {
            boolean bl2;
            object = Thread.currentThread().getStackTrace();
            int n9 = this.invokeLayer + 5;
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
            if ((bl2 = ObjectLogUtils$Builder.access$1100((ObjectLogUtils$Builder)(object2 = this.builder))) && (bl2 = ObjectLogUtils.isSpace(string2))) {
                string2 = string4;
            }
            if (bl2 = ObjectLogUtils$Builder.access$1200((ObjectLogUtils$Builder)(object2 = this.builder))) {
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

    public void a(Object object) {
        String string2 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{object};
        this.log(7, string2, objectArray);
    }

    public void a(String string2, Object ... objectArray) {
        this.log(7, string2, objectArray);
    }

    public void d(Object object) {
        String string2 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{object};
        this.log(3, string2, objectArray);
    }

    public void d(String string2, Object ... objectArray) {
        this.log(3, string2, objectArray);
    }

    public void e(Object object) {
        String string2 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{object};
        this.log(6, string2, objectArray);
    }

    public void e(String string2, Object ... objectArray) {
        this.log(6, string2, objectArray);
    }

    public void file(int n8, Object object) {
        String string2 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{object};
        this.log(n8 |= 0x10, string2, objectArray);
    }

    public void file(int n8, String string2, Object object) {
        Object[] objectArray = new Object[]{object};
        this.log(n8 |= 0x10, string2, objectArray);
    }

    public void file(Object object) {
        String string2 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{object};
        this.log(19, string2, objectArray);
    }

    public void file(String string2, Object object) {
        Object[] objectArray = new Object[]{object};
        this.log(19, string2, objectArray);
    }

    public ObjectLogUtils$Builder getBuilder() {
        return this.builder;
    }

    public void i(Object object) {
        String string2 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{object};
        this.log(4, string2, objectArray);
    }

    public void i(String string2, Object ... objectArray) {
        this.log(4, string2, objectArray);
    }

    public void json(int n8, String string2) {
        String string3 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{string2};
        this.log(n8 |= 0x20, string3, objectArray);
    }

    public void json(int n8, String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        this.log(n8 |= 0x20, string2, objectArray);
    }

    public void json(String string2) {
        String string3 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{string2};
        this.log(35, string3, objectArray);
    }

    public void json(String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        this.log(35, string2, objectArray);
    }

    public void setInvokeLayer(int n8) {
        this.invokeLayer = n8;
    }

    public void v(Object object) {
        String string2 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{object};
        this.log(2, string2, objectArray);
    }

    public void v(String string2, Object ... objectArray) {
        this.log(2, string2, objectArray);
    }

    public void w(Object object) {
        String string2 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{object};
        this.log(5, string2, objectArray);
    }

    public void w(String string2, Object ... objectArray) {
        this.log(5, string2, objectArray);
    }

    public void xml(int n8, String string2) {
        String string3 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{string2};
        this.log(n8 |= 0x30, string3, objectArray);
    }

    public void xml(int n8, String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        this.log(n8 |= 0x30, string2, objectArray);
    }

    public void xml(String string2) {
        String string3 = ObjectLogUtils$Builder.access$500(this.builder);
        Object[] objectArray = new Object[]{string2};
        this.log(51, string3, objectArray);
    }

    public void xml(String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        this.log(51, string2, objectArray);
    }
}

