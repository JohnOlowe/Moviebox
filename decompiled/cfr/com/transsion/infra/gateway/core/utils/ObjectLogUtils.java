/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.utils;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.transsion.infra.gateway.core.utils.ObjectLogUtils$1;
import com.transsion.infra.gateway.core.utils.ObjectLogUtils$a;
import com.transsion.infra.gateway.core.utils.a;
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
    private static final char[] o;
    private static final String p;
    private static final String q;
    private final int a;
    private final int b;
    private final int c;
    private ExecutorService d;
    private final String e;
    private final String f;
    private final String g;
    private final int h;
    private final Format i;
    private final String j;
    private final String k;
    private final String l;
    ObjectLogUtils$a m;
    private int n;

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
        o = cArray;
        p = System.getProperty("file.separator");
        q = System.getProperty("line.separator");
    }

    private ObjectLogUtils(ObjectLogUtils$a objectLogUtils$a) {
        this.a = 16;
        this.b = 32;
        this.c = 48;
        Object object = "|---------------------------------------------------------------------------------------------------";
        this.e = object;
        this.f = "| ";
        this.g = object;
        this.h = 4000;
        Locale locale = Locale.getDefault();
        this.i = object = new SimpleDateFormat("MM-dd HH:mm:ss.SSS ", locale);
        this.j = "Log with null object.";
        this.k = "null";
        this.l = "args";
        new ObjectLogUtils$a();
        this.n = 0;
        this.m = objectLogUtils$a;
    }

    /* synthetic */ ObjectLogUtils(ObjectLogUtils$a a9, ObjectLogUtils$1 var2_2) {
        this(a9);
    }

    static /* synthetic */ boolean a(String string2) {
        return ObjectLogUtils.q(string2);
    }

    static /* synthetic */ String b() {
        return q;
    }

    static /* synthetic */ char[] c() {
        return o;
    }

    private String d(String stringArray) {
        Object object = this.m;
        boolean bl = ObjectLogUtils$a.d((ObjectLogUtils$a)object);
        if (!bl) {
            return stringArray;
        }
        object = new StringBuilder();
        String string2 = q;
        for (String string3 : stringArray.split(string2)) {
            String string4 = "| ";
            ((StringBuilder)object).append(string4);
            ((StringBuilder)object).append(string3);
            string3 = q;
            ((StringBuilder)object).append(string3);
        }
        return ((StringBuilder)object).toString();
    }

    private static boolean e(File file) {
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

    private static boolean f(String object) {
        File file = new File((String)object);
        boolean bl = file.exists();
        if (bl) {
            return file.isFile();
        }
        object = file.getParentFile();
        bl = ObjectLogUtils.e((File)object);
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
    private static String k(String string2) {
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

    private String l(String string2) {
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
        object3 = q;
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
    public static File n(Context context) {
        boolean bl = true;
        Object object = Environment.class;
        Object object2 = "sUserRequired";
        try {
            object = ((Class)object).getDeclaredField((String)object2);
            ((AccessibleObject)object).setAccessible(bl);
            object2 = new Environment();
            bl = ((Field)object).getBoolean(object2);
        }
        catch (Exception exception) {}
        object = null;
        if (bl) return object;
        try {
            return context.getExternalCacheDir();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return object;
    }

    private static boolean q(String string2) {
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

    private void s(int n8, String object, Object ... object2) {
        Object object3;
        int n9 = object.length();
        StringBuilder stringBuilder = null;
        int n10 = 23;
        Object object4 = n9 > n10 ? object.substring(0, n10) : object;
        n10 = 3;
        n9 = Log.isLoggable((String)object4, n10) ? 1 : 0;
        if (n9 == 0 && ((n9 = (int)(ObjectLogUtils$a.i((ObjectLogUtils$a)(object4 = this.m)) ? 1 : 0)) == 0 || (n9 = (int)(ObjectLogUtils$a.j((ObjectLogUtils$a)(object4 = this.m)) ? 1 : 0)) == 0 && (n9 = (int)(ObjectLogUtils$a.k((ObjectLogUtils$a)(object4 = this.m)) ? 1 : 0)) == 0)) {
            return;
        }
        n9 = n8 & 0xF;
        n8 &= 0xF0;
        Object object5 = this.m;
        n10 = ObjectLogUtils$a.l((ObjectLogUtils$a)object5);
        if (n9 < n10 && n9 < (n10 = ObjectLogUtils$a.a((ObjectLogUtils$a)(object5 = this.m)))) {
            return;
        }
        object = this.x((String)object);
        object2 = this.w(n8, object2);
        object5 = this.m;
        n10 = ObjectLogUtils$a.j((ObjectLogUtils$a)object5) ? 1 : 0;
        if (n10 != 0 && n9 >= (n10 = ObjectLogUtils$a.l((ObjectLogUtils$a)(object5 = this.m)))) {
            object5 = object[0];
            int n11 = 1;
            String string2 = object[n11];
            this.u(n9, (String)object5, string2, (String)object2);
        }
        if (((n10 = (int)(ObjectLogUtils$a.k((ObjectLogUtils$a)(object5 = this.m)) ? 1 : 0)) != 0 || n8 == (n10 = 16)) && n9 >= (n8 = ObjectLogUtils$a.a((ObjectLogUtils$a)(object3 = this.m)))) {
            object3 = object[0];
            stringBuilder = new StringBuilder();
            n10 = 2;
            object = object[n10];
            stringBuilder.append((String)object);
            stringBuilder.append((String)object2);
            object = stringBuilder.toString();
            this.v(n9, (String)object3, (String)object);
        }
    }

    private static void t(int n8, String string2, String string3) {
        Log.println(n8, string2, string3);
    }

    private void u(int n8, String string2, String object, String object2) {
        int n9;
        Object object3 = this.m;
        boolean bl = ObjectLogUtils$a.c((ObjectLogUtils$a)object3);
        if (bl) {
            object3 = new StringBuilder();
            String string3 = "\n";
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append((String)object);
            object = ((StringBuilder)object3).toString();
            ObjectLogUtils.t(n8, string2, (String)object);
        } else {
            object = " \n";
            ObjectLogUtils.t(n8, string2, (String)object);
        }
        object = this.m;
        int n10 = ObjectLogUtils$a.d((ObjectLogUtils$a)object);
        object3 = "|---------------------------------------------------------------------------------------------------";
        if (n10 != 0) {
            ObjectLogUtils.t(n8, string2, (String)object3);
            object2 = this.d((String)object2);
        }
        if ((n9 = (n10 = ((String)object2).length()) / 4000) > 0) {
            String string4;
            int n11 = 4000;
            String string5 = ((String)object2).substring(0, n11);
            ObjectLogUtils.t(n8, string2, string5);
            int n12 = 1;
            while (true) {
                string4 = "| ";
                if (n12 >= n9) break;
                int n13 = n11 + 4000;
                String string6 = ((String)object2).substring(n11, n13);
                Object object4 = this.m;
                boolean bl2 = ObjectLogUtils$a.d((ObjectLogUtils$a)object4);
                if (bl2) {
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append(string4);
                    ((StringBuilder)object4).append(string6);
                    string6 = ((StringBuilder)object4).toString();
                }
                ObjectLogUtils.t(n8, string2, string6);
                ++n12;
                n11 = n13;
            }
            object = ((String)object2).substring(n11, n10);
            object2 = this.m;
            boolean bl3 = ObjectLogUtils$a.d((ObjectLogUtils$a)object2);
            if (bl3) {
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(string4);
                ((StringBuilder)object2).append((String)object);
                object = ((StringBuilder)object2).toString();
            }
            ObjectLogUtils.t(n8, string2, (String)object);
        } else {
            ObjectLogUtils.t(n8, string2, (String)object2);
        }
        object = this.m;
        n10 = ObjectLogUtils$a.d((ObjectLogUtils$a)object) ? 1 : 0;
        if (n10 != 0) {
            ObjectLogUtils.t(n8, string2, (String)object3);
        }
    }

    private void v(int c9, String string2, String object) {
        String string3;
        long l8 = System.currentTimeMillis();
        Object object2 = new Date(l8);
        object2 = this.i.format(object2);
        String string4 = ((String)object2).substring(0, 5);
        int n8 = 6;
        object2 = ((String)object2).substring(n8);
        Object object3 = ObjectLogUtils$a.e(this.m);
        if (object3 == null) {
            object3 = "mounted";
            string3 = Environment.getExternalStorageState();
            n8 = ((String)object3).equals(string3) ? 1 : 0;
            string3 = "log";
            if (n8 != 0 && (object3 = ObjectLogUtils.n(com.transsion.infra.gateway.core.utils.a.a())) != null) {
                object3 = this.m;
                StringBuilder stringBuilder = new StringBuilder();
                Object object4 = ObjectLogUtils.n(com.transsion.infra.gateway.core.utils.a.a());
                stringBuilder.append(object4);
                object4 = p;
                stringBuilder.append((String)object4);
                stringBuilder.append(string3);
                stringBuilder.append((String)object4);
                string3 = stringBuilder.toString();
                ObjectLogUtils$a.f((ObjectLogUtils$a)object3, string3);
            } else {
                object3 = this.m;
                StringBuilder stringBuilder = new StringBuilder();
                Object object5 = com.transsion.infra.gateway.core.utils.a.a().getCacheDir();
                stringBuilder.append(object5);
                object5 = p;
                stringBuilder.append((String)object5);
                stringBuilder.append(string3);
                stringBuilder.append((String)object5);
                string3 = stringBuilder.toString();
                ObjectLogUtils$a.f((ObjectLogUtils$a)object3, string3);
            }
        }
        object3 = new StringBuilder();
        string3 = ObjectLogUtils$a.g(this.m);
        string3 = string3 == null ? ObjectLogUtils$a.e(this.m) : ObjectLogUtils$a.g(this.m);
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(string4);
        ((StringBuilder)object3).append(".txt");
        string4 = ((StringBuilder)object3).toString();
        n8 = ObjectLogUtils.f(string4) ? 1 : 0;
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
        object2 = o;
        c9 += -2;
        c9 = (char)object2[c9];
        ((StringBuilder)object3).append(c9);
        ((StringBuilder)object3).append("/");
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object);
        String string5 = q;
        ((StringBuilder)object3).append(string5);
        string5 = ((StringBuilder)object3).toString();
        object = this.d;
        if (object == null) {
            this.d = object = Executors.newSingleThreadExecutor();
        }
        object = this.d;
        object2 = new ObjectLogUtils$1(this, string4, string5, string2);
        object.execute((Runnable)object2);
    }

    private String w(int n8, Object ... object) {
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
                    string2 = ObjectLogUtils.k(string2);
                } else {
                    n11 = 48;
                    if (n8 == n11) {
                        string2 = this.l(string2);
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
                    object2 = q;
                    stringBuilder.append((String)object2);
                }
                string2 = stringBuilder.toString();
            }
        } else {
            string2 = "Log with null object.";
        }
        return string2;
    }

    private String[] x(String string2) {
        String string3 = null;
        int n8 = 1;
        Object object = this.m;
        boolean bl = ObjectLogUtils$a.b((ObjectLogUtils$a)object);
        if (!bl && !(bl = ObjectLogUtils$a.c((ObjectLogUtils$a)(object = this.m)))) {
            string2 = ObjectLogUtils$a.h(this.m);
        } else {
            boolean bl2;
            object = Thread.currentThread().getStackTrace();
            int n9 = this.n + 5;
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
            if ((bl2 = ObjectLogUtils$a.b((ObjectLogUtils$a)(object2 = this.m))) && (bl2 = ObjectLogUtils.q(string2))) {
                string2 = string4;
            }
            if (bl2 = ObjectLogUtils$a.c((ObjectLogUtils$a)(object2 = this.m))) {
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
                object = q;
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

    public void A(String string2, Object ... objectArray) {
        this.s(5, string2, objectArray);
    }

    public void g(Object object) {
        String string2 = ObjectLogUtils$a.h(this.m);
        Object[] objectArray = new Object[]{object};
        this.s(3, string2, objectArray);
    }

    public void h(String string2, Object ... objectArray) {
        this.s(3, string2, objectArray);
    }

    public void i(Object object) {
        String string2 = ObjectLogUtils$a.h(this.m);
        Object[] objectArray = new Object[]{object};
        this.s(6, string2, objectArray);
    }

    public void j(String string2, Object ... objectArray) {
        this.s(6, string2, objectArray);
    }

    public ObjectLogUtils$a m() {
        return this.m;
    }

    public void o(Object object) {
        String string2 = ObjectLogUtils$a.h(this.m);
        Object[] objectArray = new Object[]{object};
        this.s(4, string2, objectArray);
    }

    public void p(String string2, Object ... objectArray) {
        this.s(4, string2, objectArray);
    }

    public void r(String string2, String string3) {
        Object[] objectArray = new Object[]{string3};
        this.s(35, string2, objectArray);
    }

    public void y(int n8) {
        this.n = n8;
    }

    public void z(String string2, Object ... objectArray) {
        this.s(2, string2, objectArray);
    }
}

