/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.log;

import android.util.Log;
import com.transsion.core.log.LogUtils$1;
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
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qk.a;

public abstract class LogUtils {
    private static final char[] a;
    private static ExecutorService b;
    private static String c;
    private static String d;
    private static boolean e;
    private static boolean f;
    private static String g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static boolean k;
    private static int l;
    private static int m;
    private static final String n;
    private static final String o;
    private static final Format p;

    static {
        int n8;
        boolean bl;
        Object object;
        char[] cArray = object = new char[6];
        char[] cArray2 = object;
        cArray[0] = 86;
        cArray2[1] = 68;
        cArray[2] = 73;
        cArray2[3] = 87;
        cArray[4] = 69;
        cArray2[5] = 65;
        a = object;
        e = false;
        f = bl = true;
        g = "TAG";
        h = bl;
        i = bl;
        j = false;
        k = bl;
        l = n8 = 2;
        m = n8;
        n = System.getProperty("file.separator");
        o = System.getProperty("line.separator");
        object = new SimpleDateFormat;
        Locale locale = Locale.getDefault();
        object("MM-dd HH:mm:ss.SSS ", locale);
        p = object;
    }

    private static String a(String stringArray) {
        boolean bl = k;
        if (!bl) {
            return stringArray;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = o;
        for (String string3 : stringArray.split(string2)) {
            String string4 = "| ";
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            string3 = o;
            stringBuilder.append(string3);
        }
        return stringBuilder.toString();
    }

    private static boolean b(File file) {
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

    private static boolean c(String object) {
        File file = new File((String)object);
        boolean bl = file.exists();
        if (bl) {
            return file.isFile();
        }
        object = file.getParentFile();
        bl = LogUtils.b((File)object);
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

    public static void d(String string2, Object ... objectArray) {
        LogUtils.j(3, string2, objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String e(String string2) {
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

    private static String f(String string2) {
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
        object3 = o;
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

    public static void g(Object object) {
        String string2 = g;
        Object[] objectArray = new Object[]{object};
        LogUtils.j(4, string2, objectArray);
    }

    public static void h(String string2, Object ... objectArray) {
        LogUtils.j(4, string2, objectArray);
    }

    private static boolean i(String string2) {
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

    private static void j(int n8, String object, Object ... object2) {
        int n9 = object.length();
        StringBuilder stringBuilder = null;
        int n10 = 23;
        Object object3 = n9 > n10 ? object.substring(0, n10) : object;
        n10 = qk.a.e() ? 1 : 0;
        if (n10 == 0 && (n9 = (int)(Log.isLoggable((String)object3, n10 = 3) ? 1 : 0)) == 0 && ((n9 = (int)(e ? 1 : 0)) == 0 || (n9 = (int)(f ? 1 : 0)) == 0 && (n9 = (int)(j ? 1 : 0)) == 0)) {
            return;
        }
        n9 = n8 & 0xF;
        n8 &= 0xF0;
        n10 = l;
        if (n9 < n10 && n9 < (n10 = m)) {
            return;
        }
        object = LogUtils.o((String)object);
        object2 = LogUtils.n(n8, object2);
        n10 = f ? 1 : 0;
        if (n10 != 0 && n9 >= (n10 = l)) {
            String string2 = object[0];
            int n11 = 1;
            String string3 = object[n11];
            LogUtils.l(n9, string2, string3, (String)object2);
        }
        if (((n10 = (int)(j ? 1 : 0)) != 0 || n8 == (n10 = 16)) && n9 >= (n8 = m)) {
            String string4 = object[0];
            stringBuilder = new StringBuilder();
            n10 = 2;
            object = object[n10];
            stringBuilder.append((String)object);
            stringBuilder.append((String)object2);
            object = stringBuilder.toString();
            LogUtils.m(n9, string4, (String)object);
        }
    }

    private static void k(int n8, String string2, String string3) {
        Log.println(n8, string2, string3);
    }

    private static void l(int n8, String string2, String string3, String charSequence) {
        int n9;
        CharSequence charSequence2;
        boolean bl = i;
        if (bl) {
            charSequence2 = new StringBuilder();
            String string4 = "\n";
            ((StringBuilder)charSequence2).append(string4);
            ((StringBuilder)charSequence2).append(string3);
            string3 = ((StringBuilder)charSequence2).toString();
            LogUtils.k(n8, string2, string3);
        } else {
            string3 = " \n";
            LogUtils.k(n8, string2, string3);
        }
        int n10 = k;
        charSequence2 = "|---------------------------------------------------------------------------------------------------";
        if (n10 != 0) {
            LogUtils.k(n8, string2, (String)charSequence2);
            charSequence = LogUtils.a((String)charSequence);
        }
        if ((n9 = (n10 = ((String)charSequence).length()) / 4000) > 0) {
            String string5;
            int n11 = 4000;
            String string6 = ((String)charSequence).substring(0, n11);
            LogUtils.k(n8, string2, string6);
            int n12 = 1;
            while (true) {
                string5 = "| ";
                if (n12 >= n9) break;
                int n13 = n11 + 4000;
                String string7 = ((String)charSequence).substring(n11, n13);
                boolean bl2 = k;
                if (bl2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string5);
                    stringBuilder.append(string7);
                    string7 = stringBuilder.toString();
                }
                LogUtils.k(n8, string2, string7);
                ++n12;
                n11 = n13;
            }
            string3 = ((String)charSequence).substring(n11, n10);
            boolean bl3 = k;
            if (bl3) {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(string5);
                ((StringBuilder)charSequence).append(string3);
                string3 = ((StringBuilder)charSequence).toString();
            }
            LogUtils.k(n8, string2, string3);
        } else {
            LogUtils.k(n8, string2, (String)charSequence);
        }
        n10 = k ? 1 : 0;
        if (n10 != 0) {
            LogUtils.k(n8, string2, (String)charSequence2);
        }
    }

    private static void m(int c9, String string2, String object) {
        long l8 = System.currentTimeMillis();
        Object object2 = new Date(l8);
        object2 = p.format(object2);
        String string3 = ((String)object2).substring(0, 5);
        int n8 = 6;
        object2 = ((String)object2).substring(n8);
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = d;
        if (string4 == null) {
            string4 = c;
        }
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        stringBuilder.append(".txt");
        string3 = stringBuilder.toString();
        n8 = LogUtils.c(string3) ? 1 : 0;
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
        object2 = a;
        c9 += -2;
        c9 = (char)object2[c9];
        stringBuilder.append(c9);
        stringBuilder.append("/");
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        String string5 = o;
        stringBuilder.append(string5);
        string5 = stringBuilder.toString();
        object = b;
        if (object == null) {
            b = object = Executors.newSingleThreadExecutor();
        }
        object = b;
        object2 = new LogUtils$1(string3, string5, string2);
        object.execute((Runnable)object2);
    }

    private static String n(int n8, Object ... object) {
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
                    string2 = LogUtils.e(string2);
                } else {
                    n11 = 48;
                    if (n8 == n11) {
                        string2 = LogUtils.f(string2);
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
                    object2 = o;
                    stringBuilder.append((String)object2);
                }
                string2 = stringBuilder.toString();
            }
        } else {
            string2 = "Log with null object.";
        }
        return string2;
    }

    private static String[] o(String string2) {
        String string3 = null;
        int n8 = 1;
        boolean bl = h;
        if (!bl && !(bl = i)) {
            string2 = g;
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
            if ((bl2 = h) && (bl2 = LogUtils.i(string2))) {
                string2 = string4;
            }
            if (bl2 = i) {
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
                object = o;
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
}

