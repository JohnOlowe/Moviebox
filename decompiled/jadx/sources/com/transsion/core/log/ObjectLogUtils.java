package com.transsion.core.log;

import android.os.Environment;
import android.util.Log;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.core.utils.b;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public final class ObjectLogUtils {
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public static final char[] f1721o = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: p  reason: collision with root package name */
    private static final String f1722p = System.getProperty("file.separator");
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static final String f1723q = System.getProperty("line.separator");

    /* renamed from: a  reason: collision with root package name */
    private final int f1724a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1725b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1726c;

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f1727d;

    /* renamed from: e  reason: collision with root package name */
    private final String f1728e;

    /* renamed from: f  reason: collision with root package name */
    private final String f1729f;

    /* renamed from: g  reason: collision with root package name */
    private final String f1730g;

    /* renamed from: h  reason: collision with root package name */
    private final int f1731h;

    /* renamed from: i  reason: collision with root package name */
    private final Format f1732i;

    /* renamed from: j  reason: collision with root package name */
    private final String f1733j;

    /* renamed from: k  reason: collision with root package name */
    private final String f1734k;

    /* renamed from: l  reason: collision with root package name */
    private final String f1735l;

    /* renamed from: m  reason: collision with root package name */
    a f1736m;

    /* renamed from: n  reason: collision with root package name */
    private int f1737n;

    /* compiled from: source */
    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public boolean f53208a = false;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f53209b = true;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f53210c = null;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public boolean f53211d = true;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f53212e = true;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public boolean f53213f = false;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public boolean f53214g = true;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public int f53215h = 2;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public int f53216i = 2;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public String f53217j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public String f53218k;

        public ObjectLogUtils m() {
            return new ObjectLogUtils(this);
        }

        public a n(boolean z10) {
            this.f53214g = z10;
            return this;
        }

        public a o(boolean z10) {
            this.f53209b = z10;
            return this;
        }

        public a p(String str) {
            if (ObjectLogUtils.p(str)) {
                this.f53210c = "";
                this.f53211d = true;
            } else {
                this.f53210c = str;
                this.f53211d = false;
            }
            return this;
        }

        public a q(boolean z10) {
            this.f53212e = z10;
            return this;
        }

        public a r(boolean z10) {
            this.f53208a = z10;
            return this;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("switch: ");
            sb2.append(this.f53208a);
            sb2.append(ObjectLogUtils.f1723q);
            sb2.append("console: ");
            sb2.append(this.f53209b);
            sb2.append(ObjectLogUtils.f1723q);
            sb2.append("tag: ");
            if (this.f53211d) {
                str = "null";
            } else {
                str = this.f53210c;
            }
            sb2.append(str);
            sb2.append(ObjectLogUtils.f1723q);
            sb2.append("head: ");
            sb2.append(this.f53212e);
            sb2.append(ObjectLogUtils.f1723q);
            sb2.append("file: ");
            sb2.append(this.f53213f);
            sb2.append(ObjectLogUtils.f1723q);
            sb2.append("dir: ");
            String str2 = this.f53218k;
            if (str2 == null) {
                str2 = this.f53217j;
            }
            sb2.append(str2);
            sb2.append(ObjectLogUtils.f1723q);
            sb2.append("border: ");
            sb2.append(this.f53214g);
            sb2.append(ObjectLogUtils.f1723q);
            sb2.append("consoleFilter: ");
            sb2.append(ObjectLogUtils.f1721o[this.f53215h - 2]);
            sb2.append(ObjectLogUtils.f1723q);
            sb2.append("fileFilter: ");
            sb2.append(ObjectLogUtils.f1721o[this.f53216i - 2]);
            return sb2.toString();
        }
    }

    private String d(String str) {
        if (!this.f1736m.f53214g) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String append : str.split(f1723q)) {
            sb2.append("| ");
            sb2.append(append);
            sb2.append(f1723q);
        }
        return sb2.toString();
    }

    private static boolean e(File file) {
        if (file == null || (!file.exists() ? !file.mkdirs() : !file.isDirectory())) {
            return false;
        }
        return true;
    }

    private static boolean f(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!e(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private static String k(String str) {
        try {
            if (str.startsWith("{")) {
                return new JSONObject(str).toString(4);
            }
            if (str.startsWith("[")) {
                return new JSONArray(str).toString(4);
            }
            return str;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return str;
        }
    }

    private String l(String str) {
        try {
            StreamSource streamSource = new StreamSource(new StringReader(str));
            StreamResult streamResult = new StreamResult(new StringWriter());
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            newTransformer.setOutputProperty("indent", "yes");
            newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            newTransformer.transform(streamSource, streamResult);
            String obj = streamResult.getWriter().toString();
            return obj.replaceFirst(">", ">" + f1723q);
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    /* access modifiers changed from: private */
    public static boolean p(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!Character.isWhitespace(str.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    private void r(int i11, String str, Object... objArr) {
        String str2;
        try {
            if (str.length() > 23) {
                str2 = str.substring(0, 23);
            } else {
                str2 = str;
            }
            if (!Log.isLoggable(str2, 3)) {
                if (!this.f1736m.f53208a) {
                    return;
                }
                if (!this.f1736m.f53209b && !this.f1736m.f53213f) {
                    return;
                }
            }
            int i12 = i11 & 15;
            int i13 = i11 & 240;
            if (i12 >= this.f1736m.f53215h || i12 >= this.f1736m.f53216i) {
                String[] w11 = w(str);
                String v11 = v(i13, objArr);
                if (this.f1736m.f53209b && i12 >= this.f1736m.f53215h) {
                    t(i12, w11[0], w11[1], v11);
                }
                if ((this.f1736m.f53213f || i13 == 16) && i12 >= this.f1736m.f53216i) {
                    String str3 = w11[0];
                    u(i12, str3, w11[2] + v11);
                }
            }
        } catch (Exception unused) {
        }
    }

    private static void s(int i11, String str, String str2) {
        Log.println(i11, str, str2);
    }

    private void t(int i11, String str, String str2, String str3) {
        if (this.f1736m.f53212e) {
            s(i11, str, "\n" + str2);
        } else {
            s(i11, str, " \n");
        }
        if (this.f1736m.f53214g) {
            s(i11, str, "|---------------------------------------------------------------------------------------------------");
            str3 = d(str3);
        }
        int length = str3.length();
        int i12 = length / 4000;
        if (i12 > 0) {
            int i13 = 4000;
            s(i11, str, str3.substring(0, 4000));
            int i14 = 1;
            while (i14 < i12) {
                int i15 = i13 + 4000;
                String substring = str3.substring(i13, i15);
                if (this.f1736m.f53214g) {
                    substring = "| " + substring;
                }
                s(i11, str, substring);
                i14++;
                i13 = i15;
            }
            String substring2 = str3.substring(i13, length);
            if (this.f1736m.f53214g) {
                substring2 = "| " + substring2;
            }
            s(i11, str, substring2);
        } else {
            s(i11, str, str3);
        }
        if (this.f1736m.f53214g) {
            s(i11, str, "|---------------------------------------------------------------------------------------------------");
        }
    }

    private void u(int i11, final String str, String str2) {
        String str3;
        String format = this.f1732i.format(new Date(System.currentTimeMillis()));
        String substring = format.substring(0, 5);
        String substring2 = format.substring(6);
        if (this.f1736m.f53217j == null) {
            if (!"mounted".equals(Environment.getExternalStorageState()) || b.a(qk.a.a()) == null) {
                a aVar = this.f1736m;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(qk.a.a().getCacheDir());
                String str4 = f1722p;
                sb2.append(str4);
                sb2.append("log");
                sb2.append(str4);
                String unused = aVar.f53217j = sb2.toString();
            } else {
                a aVar2 = this.f1736m;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(b.a(qk.a.a()));
                String str5 = f1722p;
                sb3.append(str5);
                sb3.append("log");
                sb3.append(str5);
                String unused2 = aVar2.f53217j = sb3.toString();
            }
        }
        StringBuilder sb4 = new StringBuilder();
        if (this.f1736m.f53218k == null) {
            str3 = this.f1736m.f53217j;
        } else {
            str3 = this.f1736m.f53218k;
        }
        sb4.append(str3);
        sb4.append(substring);
        sb4.append(".txt");
        final String sb5 = sb4.toString();
        if (!f(sb5)) {
            Log.e(str, "log to " + sb5 + " failed!");
            return;
        }
        final String str6 = substring2 + f1721o[i11 - 2] + "/" + str + str2 + f1723q;
        if (this.f1727d == null) {
            this.f1727d = Executors.newSingleThreadExecutor();
        }
        this.f1727d.execute(new Runnable() {
            /* JADX WARNING: Removed duplicated region for block: B:18:0x005b A[SYNTHETIC, Splitter:B:18:0x005b] */
            /* JADX WARNING: Removed duplicated region for block: B:21:0x0061 A[SYNTHETIC, Splitter:B:21:0x0061] */
            /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                    r7 = this;
                    java.lang.String r0 = "log to "
                    r1 = 0
                    java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch:{ IOException -> 0x0037, all -> 0x0035 }
                    java.io.FileWriter r3 = new java.io.FileWriter     // Catch:{ IOException -> 0x0037, all -> 0x0035 }
                    java.lang.String r4 = r1     // Catch:{ IOException -> 0x0037, all -> 0x0035 }
                    r5 = 1
                    r3.<init>(r4, r5)     // Catch:{ IOException -> 0x0037, all -> 0x0035 }
                    r2.<init>(r3)     // Catch:{ IOException -> 0x0037, all -> 0x0035 }
                    java.lang.String r1 = r7     // Catch:{ IOException -> 0x0033 }
                    r2.write(r1)     // Catch:{ IOException -> 0x0033 }
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0033 }
                    r1.<init>()     // Catch:{ IOException -> 0x0033 }
                    r1.append(r0)     // Catch:{ IOException -> 0x0033 }
                    java.lang.String r3 = r1     // Catch:{ IOException -> 0x0033 }
                    r1.append(r3)     // Catch:{ IOException -> 0x0033 }
                    java.lang.String r3 = " success!"
                    r1.append(r3)     // Catch:{ IOException -> 0x0033 }
                    r2.close()     // Catch:{ IOException -> 0x002b }
                    goto L_0x005e
                L_0x002b:
                    r0 = move-exception
                    r0.printStackTrace()
                    goto L_0x005e
                L_0x0030:
                    r0 = move-exception
                    r1 = r2
                    goto L_0x005f
                L_0x0033:
                    r1 = move-exception
                    goto L_0x003b
                L_0x0035:
                    r0 = move-exception
                    goto L_0x005f
                L_0x0037:
                    r2 = move-exception
                    r6 = r2
                    r2 = r1
                    r1 = r6
                L_0x003b:
                    r1.printStackTrace()     // Catch:{ all -> 0x0030 }
                    java.lang.String r1 = r8     // Catch:{ all -> 0x0030 }
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
                    r3.<init>()     // Catch:{ all -> 0x0030 }
                    r3.append(r0)     // Catch:{ all -> 0x0030 }
                    java.lang.String r0 = r1     // Catch:{ all -> 0x0030 }
                    r3.append(r0)     // Catch:{ all -> 0x0030 }
                    java.lang.String r0 = " failed!"
                    r3.append(r0)     // Catch:{ all -> 0x0030 }
                    java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x0030 }
                    android.util.Log.e(r1, r0)     // Catch:{ all -> 0x0030 }
                    if (r2 == 0) goto L_0x005e
                    r2.close()     // Catch:{ IOException -> 0x002b }
                L_0x005e:
                    return
                L_0x005f:
                    if (r1 == 0) goto L_0x0069
                    r1.close()     // Catch:{ IOException -> 0x0065 }
                    goto L_0x0069
                L_0x0065:
                    r1 = move-exception
                    r1.printStackTrace()
                L_0x0069:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.core.log.ObjectLogUtils.AnonymousClass1.run():void");
            }
        });
    }

    private String v(int i11, Object... objArr) {
        String str;
        if (objArr == null) {
            return "Log with null object.";
        }
        String str2 = "null";
        if (objArr.length == 1) {
            Object obj = objArr[0];
            if (obj != null) {
                str2 = obj.toString();
            }
            if (i11 == 32) {
                return k(str2);
            }
            if (i11 == 48) {
                return l(str2);
            }
            return str2;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = objArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            Object obj2 = objArr[i12];
            sb2.append(NativeComponentConstants.KEY_COMPONENT_EVENT_ARGS);
            sb2.append("[");
            sb2.append(i12);
            sb2.append("]");
            sb2.append(" = ");
            if (obj2 == null) {
                str = str2;
            } else {
                str = obj2.toString();
            }
            sb2.append(str);
            sb2.append(f1723q);
        }
        return sb2.toString();
    }

    private String[] w(String str) {
        if (this.f1736m.f53211d || this.f1736m.f53212e) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[this.f1737n + 5];
            String className = stackTraceElement.getClassName();
            String[] split = className.split("\\.");
            if (split.length > 0) {
                className = split[split.length - 1];
            }
            if (className.contains("$")) {
                className = className.split("\\$")[0];
            }
            if (this.f1736m.f53211d && p(str)) {
                str = className;
            }
            if (this.f1736m.f53212e) {
                String formatter = new Formatter().format("%s, %s(%s.java:%d)", new Object[]{Thread.currentThread().getName(), stackTraceElement.getMethodName(), className, Integer.valueOf(stackTraceElement.getLineNumber())}).toString();
                return new String[]{str, formatter + f1723q, " [" + formatter + "]: "};
            }
        } else {
            str = this.f1736m.f53210c;
        }
        return new String[]{str, "", ": "};
    }

    public void A(String str, Object... objArr) {
        r(5, str, objArr);
    }

    public void g(Object obj) {
        r(3, this.f1736m.f53210c, obj);
    }

    public void h(String str, Object... objArr) {
        r(3, str, objArr);
    }

    public void i(Object obj) {
        r(6, this.f1736m.f53210c, obj);
    }

    public void j(String str, Object... objArr) {
        r(6, str, objArr);
    }

    public a m() {
        return this.f1736m;
    }

    public void n(Object obj) {
        r(4, this.f1736m.f53210c, obj);
    }

    public void o(String str, Object... objArr) {
        r(4, str, objArr);
    }

    public void q(String str, String str2) {
        r(35, str, str2);
    }

    public void x(int i11) {
        this.f1737n = i11;
    }

    public void y(String str, Object... objArr) {
        r(2, str, objArr);
    }

    public void z(Object obj) {
        r(5, this.f1736m.f53210c, obj);
    }

    private ObjectLogUtils(a aVar) {
        this.f1724a = 16;
        this.f1725b = 32;
        this.f1726c = 48;
        this.f1728e = "|---------------------------------------------------------------------------------------------------";
        this.f1729f = "| ";
        this.f1730g = "|---------------------------------------------------------------------------------------------------";
        this.f1731h = 4000;
        this.f1732i = new SimpleDateFormat("MM-dd HH:mm:ss.SSS ", Locale.getDefault());
        this.f1733j = "Log with null object.";
        this.f1734k = "null";
        this.f1735l = NativeComponentConstants.KEY_COMPONENT_EVENT_ARGS;
        new a();
        this.f1737n = 0;
        this.f1736m = aVar;
    }
}
