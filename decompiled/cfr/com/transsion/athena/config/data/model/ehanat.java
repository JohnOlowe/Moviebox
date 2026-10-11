/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.config.data.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import javax.crypto.KeyGenerator;
import k4.a;
import org.json.JSONException;
import org.json.JSONObject;

public class ehanat {
    private static String A = "";
    private static boolean B = false;
    public static boolean C = false;
    public static boolean D = false;
    public static boolean E = false;
    public static boolean F = false;
    public static boolean G = true;
    public static boolean H = true;
    public static boolean I = true;
    public static boolean J = true;
    public static boolean K = false;
    private static JSONObject L;
    private static JSONObject M;
    private static JSONObject N;
    private static JSONObject O;
    private static JSONObject P;
    private static final ArrayMap Q;
    public static boolean R = false;
    private static String a;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    public static String h;
    public static String i;
    public static String j;
    public static String k;
    public static String l;
    public static byte[] m;
    public static byte[] n;
    public static byte[] o;
    private static boolean p = false;
    private static String q = "online";
    private static long r = 30000L;
    private static String s = "";
    private static String t = "";
    private static boolean u = true;
    private static boolean v = true;
    private static boolean w = false;
    private static int x = 0xA00000;
    private static int y;
    private static short z;

    static {
        ArrayMap arrayMap = new ArrayMap();
        L = arrayMap;
        arrayMap = new ArrayMap();
        M = arrayMap;
        arrayMap = new ArrayMap();
        N = arrayMap;
        arrayMap = new ArrayMap();
        O = arrayMap;
        arrayMap = new ArrayMap();
        P = arrayMap;
        Q = arrayMap = new ArrayMap();
        R = true;
    }

    public static String a(int n8) {
        ArrayMap arrayMap = Q;
        Integer n9 = n8;
        boolean bl = arrayMap.containsKey(n9);
        if (bl) {
            Integer n10 = n8;
            return (String)arrayMap.get(n10);
        }
        return "";
    }

    public static String a(String charSequence) {
        boolean bl = TextUtils.isEmpty(charSequence);
        if (!bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)charSequence);
            charSequence = f;
            stringBuilder.append((String)charSequence);
            return stringBuilder.toString();
        }
        charSequence = new StringBuilder();
        String string2 = ehanat.a(false);
        ((StringBuilder)charSequence).append(string2);
        string2 = f;
        ((StringBuilder)charSequence).append(string2);
        return ((StringBuilder)charSequence).toString();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(boolean var0) {
        block7: {
            block5: {
                block6: {
                    var1_1 /* !! */  = ehanat.q;
                    var2_2 = var1_1 /* !! */ .hashCode();
                    var3_3 = -1012222381;
                    var4_4 = 1;
                    if (var2_2 == var3_3) break block5;
                    var3_3 = 99349;
                    if (var2_2 == var3_3) break block6;
                    var3_3 = 3556498;
                    if (var2_2 != var3_3 || (var6_6 = (int)var1_1 /* !! */ .equals(var5_5 = "test")) == 0) ** GOTO lbl-1000
                    var6_6 = var4_4;
                    break block7;
                }
                var5_5 = "dev";
                var6_6 = (int)var1_1 /* !! */ .equals(var5_5);
                if (var6_6 == 0) ** GOTO lbl-1000
                var6_6 = 0;
                var1_1 /* !! */  = null;
                break block7;
            }
            var5_5 = "online";
            var6_6 = var1_1 /* !! */ .equals(var5_5);
            if (var6_6 != 0) {
                var6_6 = 2;
            } else lbl-1000:
            // 3 sources

            {
                var6_6 = -1;
            }
        }
        var1_1 /* !! */  = var6_6 != 0 ? (var6_6 != var4_4 ? (var0 ? ehanat.d : ehanat.e) : (var0 ? ehanat.b : ehanat.c)) : ehanat.a;
        try {
            var5_5 = AthenaAnalytics.J();
            var7_7 = "debug.athena.test_mode";
            var5_5 = anehat.a((Context)var5_5, var7_7, false);
            var2_2 = (int)var5_5.booleanValue();
            if (var2_2 != 0) {
                var8_8 = var0 != false ? ehanat.b : ehanat.c;
                var1_1 /* !! */  = var8_8;
            }
        }
        catch (Exception var8_9) {}
        var8_9.printStackTrace();
        var8_8 = new StringBuilder();
        var8_8.append("https://");
        var8_8.append(var1_1 /* !! */ );
        return var8_8.toString();
    }

    public static void a() {
        w = true;
    }

    public static void a(int n8, String string2) {
        ArrayMap arrayMap = Q;
        Integer n9 = n8;
        arrayMap.put(n9, string2);
    }

    public static void a(long l8) {
        long l9 = 30000L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            l8 = l9;
        }
        r = l8;
    }

    public static void a(String string2, Object object) {
        block5: {
            boolean bl = TextUtils.isEmpty(string2);
            if (!bl) {
                bl = ehanat.a(object);
                if (!bl) break block5;
                JSONObject jSONObject = M;
                try {
                    jSONObject.put(string2, object);
                }
                catch (JSONException jSONException) {
                    string2 = Log.getStackTraceString(jSONException);
                    aethna.b(string2);
                }
            }
        }
    }

    public static void a(String string2, boolean bl) {
        boolean bl2 = TextUtils.isEmpty(string2);
        if (bl2) {
            return;
        }
        String string3 = s;
        bl2 = TextUtils.isEmpty(string3);
        if (bl2 || bl) {
            s = string2;
        }
    }

    public static void a(short s8, String string2) {
        z = s8;
        A = string2;
    }

    private static boolean a(Object object) {
        int n8;
        int n9 = 1;
        object = object.toString();
        Object object2 = StandardCharsets.UTF_8;
        int n10 = ((Object)(object = (Object)((String)object).getBytes((Charset)object2))).length;
        if (n10 > (n8 = 2000)) {
            object2 = Locale.getDefault();
            object = n10;
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            aethna.b(String.format((Locale)object2, "custom param is too long,limit is 2000 bytes(now is %d bytes)", objectArray));
            return false;
        }
        return n9 != 0;
    }

    public static String b() {
        return A;
    }

    public static String b(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = i;
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public static void b(int n8) {
        if (n8 < 0) {
            n8 = 0;
        } else {
            int n9 = 200;
            if (n8 > n9) {
                n8 = n9;
            }
        }
        y = n8;
    }

    public static void b(String string2, Object object) {
        block5: {
            boolean bl = TextUtils.isEmpty(string2);
            if (!bl) {
                bl = ehanat.a(object);
                if (!bl) break block5;
                JSONObject jSONObject = P;
                try {
                    jSONObject.put(string2, object);
                }
                catch (JSONException jSONException) {
                    string2 = Log.getStackTraceString(jSONException);
                    aethna.b(string2);
                }
            }
        }
    }

    public static void b(boolean bl) {
        v = bl;
    }

    public static short c() {
        return z;
    }

    public static void c(int n8) {
        int n9 = 0x200000;
        if (n8 < n9) {
            x = n9;
        }
        x = n8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(String object) {
        Object object2 = "athena_ea";
        String string2 = "athena_def";
        int n8 = TextUtils.isEmpty((CharSequence)object);
        if (n8 != 0) return;
        Object object3 = new JSONObject((String)object);
        a = ((JSONObject)object3).getString("d");
        b = ((JSONObject)object3).getString("tu");
        c = ((JSONObject)object3).getString("tc");
        d = ((JSONObject)object3).getString("ou");
        e = ((JSONObject)object3).getString("oc");
        f = ((JSONObject)object3).getString("c").replace("v6", "v7");
        object = new StringBuilder();
        String string3 = ((JSONObject)object3).getString("g");
        ((StringBuilder)object).append(string3);
        string3 = "v2";
        ((StringBuilder)object).append(string3);
        g = ((StringBuilder)object).toString();
        h = object = ((JSONObject)object3).getString("u");
        String string4 = "v3";
        i = ((String)object).replace(string3, string4);
        j = ((JSONObject)object3).getString("fc");
        k = ((JSONObject)object3).getString("fd");
        l = ((JSONObject)object3).getString("fe");
        n = ((JSONObject)object3).getString("w").getBytes();
        o = ((JSONObject)object3).getString("iv").getBytes();
        object = k4.a.a(AthenaAnalytics.J());
        try {
            n8 = ((a)object).e(string2);
            if (n8 != 0) {
                object2 = n;
                m = (byte[])object2;
                return;
            }
            object3 = ((a)object).h((String)object2);
            int n9 = TextUtils.isEmpty((CharSequence)object3);
            if (n9 != 0) {
                object3 = "AES";
                object3 = KeyGenerator.getInstance((String)object3);
                n9 = 128;
                ((KeyGenerator)object3).init(n9);
                object3 = ((KeyGenerator)object3).generateKey();
                object3 = object3.getEncoded();
                object3 = anehat.c((byte[])object3);
                ((a)object).c((String)object2, (String)object3);
            }
            object2 = anehat.a((String)object3);
            m = (byte[])object2;
            return;
        }
        catch (Exception exception) {
            int n10 = 1;
            ((a)object).b(string2, n10);
            object = n;
            m = (byte[])object;
        }
    }

    public static void c(String string2, Object object) {
        block5: {
            boolean bl = TextUtils.isEmpty(string2);
            if (!bl) {
                bl = ehanat.a(object);
                if (!bl) break block5;
                JSONObject jSONObject = O;
                try {
                    jSONObject.put(string2, object);
                }
                catch (JSONException jSONException) {
                    string2 = Log.getStackTraceString(jSONException);
                    aethna.b(string2);
                }
            }
        }
    }

    public static void c(boolean bl) {
        p = bl;
    }

    public static JSONObject d() {
        return M;
    }

    public static void d(String string2) {
        t = string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(String string2, Object object) {
        Class<ehanat> clazz = ehanat.class;
        synchronized (clazz) {
            Throwable throwable2;
            block7: {
                block6: {
                    try {
                        boolean bl = TextUtils.isEmpty(string2);
                        if (bl) break block6;
                        try {
                            bl = ehanat.a(object);
                            if (bl) {
                                JSONObject jSONObject = L;
                                jSONObject.put(string2, object);
                            }
                        }
                        catch (JSONException jSONException) {
                            String string3 = Log.getStackTraceString(jSONException);
                            aethna.b(string3);
                        }
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                }
                return;
            }
            throw throwable2;
        }
    }

    public static void d(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setEnable isEnable = ");
        stringBuilder.append(bl);
        aethna.c(stringBuilder.toString());
        u = bl;
    }

    public static JSONObject e() {
        return P;
    }

    public static void e(String string2, Object object) {
        block5: {
            boolean bl = TextUtils.isEmpty(string2);
            if (!bl) {
                bl = ehanat.a(object);
                if (!bl) break block5;
                JSONObject jSONObject = N;
                try {
                    jSONObject.put(string2, object);
                }
                catch (JSONException jSONException) {
                    string2 = Log.getStackTraceString(jSONException);
                    aethna.b(string2);
                }
            }
        }
    }

    public static void e(boolean bl) {
        B = bl;
    }

    public static JSONObject f() {
        return O;
    }

    public static void f(boolean bl) {
        String string2 = bl ? "test" : "online";
        q = string2;
    }

    public static String g() {
        return s;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject h() {
        Class<ehanat> clazz = ehanat.class;
        synchronized (clazz) {
            return L;
        }
    }

    public static String i() {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = ehanat.a(false);
        stringBuilder.append(string2);
        string2 = g;
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public static int j() {
        return y;
    }

    public static int k() {
        return x;
    }

    public static JSONObject l() {
        return N;
    }

    public static String m() {
        return t;
    }

    public static long n() {
        return r;
    }

    public static String o() {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = ehanat.a(true);
        stringBuilder.append(string2);
        string2 = i;
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public static boolean p() {
        return v;
    }

    public static boolean q() {
        return p;
    }

    public static boolean r() {
        return u;
    }

    public static boolean s() {
        return B;
    }

    public static boolean t() {
        return TextUtils.equals(q, "online");
    }

    public static boolean u() {
        return w;
    }

    public static boolean v() {
        return TextUtils.equals(q, "test");
    }
}

