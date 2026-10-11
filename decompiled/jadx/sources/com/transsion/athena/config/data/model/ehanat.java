package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import be.g;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import javax.crypto.KeyGenerator;
import k4.a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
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
    private static JSONObject L = new JSONObject();
    private static JSONObject M = new JSONObject();
    private static JSONObject N = new JSONObject();
    private static JSONObject O = new JSONObject();
    private static JSONObject P = new JSONObject();
    private static final ArrayMap<Integer, String> Q = new ArrayMap<>();
    public static boolean R = true;

    /* renamed from: a  reason: collision with root package name */
    private static String f51910a = null;

    /* renamed from: b  reason: collision with root package name */
    private static String f51911b = null;

    /* renamed from: c  reason: collision with root package name */
    private static String f51912c = null;

    /* renamed from: d  reason: collision with root package name */
    private static String f51913d = null;

    /* renamed from: e  reason: collision with root package name */
    private static String f51914e = null;

    /* renamed from: f  reason: collision with root package name */
    private static String f51915f = null;

    /* renamed from: g  reason: collision with root package name */
    private static String f51916g = null;

    /* renamed from: h  reason: collision with root package name */
    public static String f51917h = null;

    /* renamed from: i  reason: collision with root package name */
    public static String f51918i = null;

    /* renamed from: j  reason: collision with root package name */
    public static String f51919j = null;

    /* renamed from: k  reason: collision with root package name */
    public static String f51920k = null;

    /* renamed from: l  reason: collision with root package name */
    public static String f51921l = null;

    /* renamed from: m  reason: collision with root package name */
    public static byte[] f51922m = null;

    /* renamed from: n  reason: collision with root package name */
    public static byte[] f51923n = null;

    /* renamed from: o  reason: collision with root package name */
    public static byte[] f51924o = null;

    /* renamed from: p  reason: collision with root package name */
    private static boolean f51925p = false;

    /* renamed from: q  reason: collision with root package name */
    private static String f51926q = "online";

    /* renamed from: r  reason: collision with root package name */
    private static long f51927r = 30000;

    /* renamed from: s  reason: collision with root package name */
    private static String f51928s = "";

    /* renamed from: t  reason: collision with root package name */
    private static String f51929t = "";

    /* renamed from: u  reason: collision with root package name */
    private static boolean f51930u = true;

    /* renamed from: v  reason: collision with root package name */
    private static boolean f51931v = true;

    /* renamed from: w  reason: collision with root package name */
    private static boolean f51932w = false;

    /* renamed from: x  reason: collision with root package name */
    private static int f51933x = 10485760;

    /* renamed from: y  reason: collision with root package name */
    private static int f51934y;

    /* renamed from: z  reason: collision with root package name */
    private static short f51935z;

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005d A[Catch:{ Exception -> 0x0063 }] */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(boolean r5) {
        /*
            java.lang.String r0 = f51926q
            int r1 = r0.hashCode()
            r2 = -1012222381(0xffffffffc3aab653, float:-341.4244)
            r3 = 0
            r4 = 1
            if (r1 == r2) goto L_0x002c
            r2 = 99349(0x18415, float:1.39218E-40)
            if (r1 == r2) goto L_0x0022
            r2 = 3556498(0x364492, float:4.983715E-39)
            if (r1 == r2) goto L_0x0018
            goto L_0x0036
        L_0x0018:
            java.lang.String r1 = "test"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r0 = r4
            goto L_0x0037
        L_0x0022:
            java.lang.String r1 = "dev"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r0 = r3
            goto L_0x0037
        L_0x002c:
            java.lang.String r1 = "online"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r0 = 2
            goto L_0x0037
        L_0x0036:
            r0 = -1
        L_0x0037:
            if (r0 == 0) goto L_0x004b
            if (r0 == r4) goto L_0x0043
            if (r5 == 0) goto L_0x0040
            java.lang.String r0 = f51913d
            goto L_0x004d
        L_0x0040:
            java.lang.String r0 = f51914e
            goto L_0x004d
        L_0x0043:
            if (r5 == 0) goto L_0x0048
            java.lang.String r0 = f51911b
            goto L_0x004d
        L_0x0048:
            java.lang.String r0 = f51912c
            goto L_0x004d
        L_0x004b:
            java.lang.String r0 = f51910a
        L_0x004d:
            android.content.Context r1 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x0063 }
            java.lang.String r2 = "debug.athena.test_mode"
            java.lang.Boolean r1 = com.transsion.athena.config.data.model.anehat.a((android.content.Context) r1, (java.lang.String) r2, (boolean) r3)     // Catch:{ Exception -> 0x0063 }
            boolean r1 = r1.booleanValue()     // Catch:{ Exception -> 0x0063 }
            if (r1 == 0) goto L_0x006b
            if (r5 == 0) goto L_0x0065
            java.lang.String r5 = f51911b     // Catch:{ Exception -> 0x0063 }
        L_0x0061:
            r0 = r5
            goto L_0x006b
        L_0x0063:
            r5 = move-exception
            goto L_0x0068
        L_0x0065:
            java.lang.String r5 = f51912c     // Catch:{ Exception -> 0x0063 }
            goto L_0x0061
        L_0x0068:
            r5.printStackTrace()
        L_0x006b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r1 = "https://"
            r5.append(r1)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.config.data.model.ehanat.a(boolean):java.lang.String");
    }

    public static String b(String str) {
        return str + f51918i;
    }

    public static void c(String str) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            f51910a = jSONObject.getString("d");
            f51911b = jSONObject.getString("tu");
            f51912c = jSONObject.getString("tc");
            f51913d = jSONObject.getString("ou");
            f51914e = jSONObject.getString("oc");
            f51915f = jSONObject.getString("c").replace("v6", "v7");
            f51916g = jSONObject.getString(g.f36037b) + "v2";
            String string = jSONObject.getString(TmcStartParams.KEY_URL_SHORT);
            f51917h = string;
            f51918i = string.replace("v2", "v3");
            f51919j = jSONObject.getString("fc");
            f51920k = jSONObject.getString("fd");
            f51921l = jSONObject.getString("fe");
            f51923n = jSONObject.getString("w").getBytes();
            f51924o = jSONObject.getString("iv").getBytes();
            a a11 = a.a(AthenaAnalytics.J());
            try {
                if (a11.e("athena_def") == 0) {
                    String h11 = a11.h("athena_ea");
                    if (TextUtils.isEmpty(h11)) {
                        KeyGenerator instance = KeyGenerator.getInstance("AES");
                        instance.init(128);
                        h11 = anehat.c(instance.generateKey().getEncoded());
                        a11.c("athena_ea", h11);
                    }
                    f51922m = anehat.a(h11);
                    return;
                }
                f51922m = f51923n;
            } catch (Exception unused) {
                a11.b("athena_def", 1);
                f51922m = f51923n;
            }
        }
    }

    public static void d(boolean z10) {
        aethna.c("setEnable isEnable = " + z10);
        f51930u = z10;
    }

    public static void e(boolean z10) {
        B = z10;
    }

    public static void f(boolean z10) {
        f51926q = z10 ? OfflineConstantsKt.OFFLINE_DOWNLOAD_MODE_TEST : "online";
    }

    public static String g() {
        return f51928s;
    }

    public static synchronized JSONObject h() {
        JSONObject jSONObject;
        synchronized (ehanat.class) {
            jSONObject = L;
        }
        return jSONObject;
    }

    public static String i() {
        return a(false) + f51916g;
    }

    public static int j() {
        return f51934y;
    }

    public static int k() {
        return f51933x;
    }

    public static JSONObject l() {
        return N;
    }

    public static String m() {
        return f51929t;
    }

    public static long n() {
        return f51927r;
    }

    public static String o() {
        return a(true) + f51918i;
    }

    public static boolean p() {
        return f51931v;
    }

    public static boolean q() {
        return f51925p;
    }

    public static boolean r() {
        return f51930u;
    }

    public static boolean s() {
        return B;
    }

    public static boolean t() {
        return TextUtils.equals(f51926q, "online");
    }

    public static boolean u() {
        return f51932w;
    }

    public static boolean v() {
        return TextUtils.equals(f51926q, OfflineConstantsKt.OFFLINE_DOWNLOAD_MODE_TEST);
    }

    public static void b(int i11) {
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 > 200) {
            i11 = 200;
        }
        f51934y = i11;
    }

    public static void e(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (a(obj)) {
                    N.put(str, obj);
                }
            } catch (JSONException e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
    }

    public static JSONObject f() {
        return O;
    }

    public static void b(boolean z10) {
        f51931v = z10;
    }

    public static void d(String str) {
        f51929t = str;
    }

    public static String b() {
        return A;
    }

    public static synchronized void d(String str, Object obj) {
        synchronized (ehanat.class) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (a(obj)) {
                        L.put(str, obj);
                    }
                } catch (JSONException e11) {
                    aethna.b(Log.getStackTraceString(e11));
                }
            }
        }
    }

    public static void b(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (a(obj)) {
                    P.put(str, obj);
                }
            } catch (JSONException e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
    }

    public static JSONObject e() {
        return P;
    }

    public static JSONObject d() {
        return M;
    }

    public static void a(long j11) {
        if (j11 < 30000) {
            j11 = 30000;
        }
        f51927r = j11;
    }

    public static void a(String str, boolean z10) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(f51928s) || z10) {
                f51928s = str;
            }
        }
    }

    public static String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str + f51915f;
        }
        return a(false) + f51915f;
    }

    public static void a() {
        f51932w = true;
    }

    public static void a(short s11, String str) {
        f51935z = s11;
        A = str;
    }

    public static void a(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (a(obj)) {
                    M.put(str, obj);
                }
            } catch (JSONException e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
    }

    public static void a(int i11, String str) {
        Q.put(Integer.valueOf(i11), str);
    }

    public static String a(int i11) {
        ArrayMap<Integer, String> arrayMap = Q;
        return arrayMap.containsKey(Integer.valueOf(i11)) ? arrayMap.get(Integer.valueOf(i11)) : "";
    }

    private static boolean a(Object obj) {
        int length = obj.toString().getBytes(StandardCharsets.UTF_8).length;
        if (length <= 2000) {
            return true;
        }
        aethna.b(String.format(Locale.getDefault(), "custom param is too long,limit is 2000 bytes(now is %d bytes)", new Object[]{Integer.valueOf(length)}));
        return false;
    }

    public static void c(boolean z10) {
        f51925p = z10;
    }

    public static void c(int i11) {
        if (i11 < 2097152) {
            f51933x = 2097152;
        }
        f51933x = i11;
    }

    public static short c() {
        return f51935z;
    }

    public static void c(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (a(obj)) {
                    O.put(str, obj);
                }
            } catch (JSONException e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
    }
}
