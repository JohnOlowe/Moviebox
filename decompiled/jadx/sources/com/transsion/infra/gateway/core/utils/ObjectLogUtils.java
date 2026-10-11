package com.transsion.infra.gateway.core.utils;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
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
    public static final char[] f1847o = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: p  reason: collision with root package name */
    private static final String f1848p = System.getProperty("file.separator");
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static final String f1849q = System.getProperty("line.separator");

    /* renamed from: a  reason: collision with root package name */
    private final int f1850a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1851b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1852c;

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f1853d;

    /* renamed from: e  reason: collision with root package name */
    private final String f1854e;

    /* renamed from: f  reason: collision with root package name */
    private final String f1855f;

    /* renamed from: g  reason: collision with root package name */
    private final String f1856g;

    /* renamed from: h  reason: collision with root package name */
    private final int f1857h;

    /* renamed from: i  reason: collision with root package name */
    private final Format f1858i;

    /* renamed from: j  reason: collision with root package name */
    private final String f1859j;

    /* renamed from: k  reason: collision with root package name */
    private final String f1860k;

    /* renamed from: l  reason: collision with root package name */
    private final String f1861l;

    /* renamed from: m  reason: collision with root package name */
    a f1862m;

    /* renamed from: n  reason: collision with root package name */
    private int f1863n;

    /* compiled from: source */
    public static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public boolean f55044a = false;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f55045b = true;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f55046c = null;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public boolean f55047d = true;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f55048e = true;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public boolean f55049f = false;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public boolean f55050g = true;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public int f55051h = 2;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public int f55052i = 2;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public String f55053j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public String f55054k;

        public ObjectLogUtils m() {
            return new ObjectLogUtils(this);
        }

        public a n(boolean z10) {
            this.f55050g = z10;
            return this;
        }

        public a o(String str) {
            if (ObjectLogUtils.q(str)) {
                this.f55046c = "";
                this.f55047d = true;
            } else {
                this.f55046c = str;
                this.f55047d = false;
            }
            return this;
        }

        public a p(boolean z10) {
            this.f55048e = z10;
            return this;
        }

        public a q(boolean z10) {
            this.f55044a = z10;
            return this;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("switch: ");
            sb2.append(this.f55044a);
            sb2.append(ObjectLogUtils.f1849q);
            sb2.append("console: ");
            sb2.append(this.f55045b);
            sb2.append(ObjectLogUtils.f1849q);
            sb2.append("tag: ");
            if (this.f55047d) {
                str = "null";
            } else {
                str = this.f55046c;
            }
            sb2.append(str);
            sb2.append(ObjectLogUtils.f1849q);
            sb2.append("head: ");
            sb2.append(this.f55048e);
            sb2.append(ObjectLogUtils.f1849q);
            sb2.append("file: ");
            sb2.append(this.f55049f);
            sb2.append(ObjectLogUtils.f1849q);
            sb2.append("dir: ");
            String str2 = this.f55054k;
            if (str2 == null) {
                str2 = this.f55053j;
            }
            sb2.append(str2);
            sb2.append(ObjectLogUtils.f1849q);
            sb2.append("border: ");
            sb2.append(this.f55050g);
            sb2.append(ObjectLogUtils.f1849q);
            sb2.append("consoleFilter: ");
            sb2.append(ObjectLogUtils.f1847o[this.f55051h - 2]);
            sb2.append(ObjectLogUtils.f1849q);
            sb2.append("fileFilter: ");
            sb2.append(ObjectLogUtils.f1847o[this.f55052i - 2]);
            return sb2.toString();
        }
    }

    private String d(String str) {
        if (!this.f1862m.f55050g) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String append : str.split(f1849q)) {
            sb2.append("| ");
            sb2.append(append);
            sb2.append(f1849q);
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
            return obj.replaceFirst(">", ">" + f1849q);
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    public static File n(Context context) {
        boolean z10 = true;
        try {
            Field declaredField = Environment.class.getDeclaredField("sUserRequired");
            declaredField.setAccessible(true);
            z10 = declaredField.getBoolean(new Environment());
        } catch (Exception unused) {
        }
        if (z10) {
            return null;
        }
        try {
            return context.getExternalCacheDir();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static boolean q(String str) {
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

    private void s(int i11, String str, Object... objArr) {
        String str2;
        if (str.length() > 23) {
            str2 = str.substring(0, 23);
        } else {
            str2 = str;
        }
        if (!Log.isLoggable(str2, 3)) {
            if (!this.f1862m.f55044a) {
                return;
            }
            if (!this.f1862m.f55045b && !this.f1862m.f55049f) {
                return;
            }
        }
        int i12 = i11 & 15;
        int i13 = i11 & 240;
        if (i12 >= this.f1862m.f55051h || i12 >= this.f1862m.f55052i) {
            String[] x10 = x(str);
            String w11 = w(i13, objArr);
            if (this.f1862m.f55045b && i12 >= this.f1862m.f55051h) {
                u(i12, x10[0], x10[1], w11);
            }
            if ((this.f1862m.f55049f || i13 == 16) && i12 >= this.f1862m.f55052i) {
                String str3 = x10[0];
                v(i12, str3, x10[2] + w11);
            }
        }
    }

    private static void t(int i11, String str, String str2) {
        Log.println(i11, str, str2);
    }

    private void u(int i11, String str, String str2, String str3) {
        if (this.f1862m.f55048e) {
            t(i11, str, "\n" + str2);
        } else {
            t(i11, str, " \n");
        }
        if (this.f1862m.f55050g) {
            t(i11, str, "|---------------------------------------------------------------------------------------------------");
            str3 = d(str3);
        }
        int length = str3.length();
        int i12 = length / 4000;
        if (i12 > 0) {
            int i13 = 4000;
            t(i11, str, str3.substring(0, 4000));
            int i14 = 1;
            while (i14 < i12) {
                int i15 = i13 + 4000;
                String substring = str3.substring(i13, i15);
                if (this.f1862m.f55050g) {
                    substring = "| " + substring;
                }
                t(i11, str, substring);
                i14++;
                i13 = i15;
            }
            String substring2 = str3.substring(i13, length);
            if (this.f1862m.f55050g) {
                substring2 = "| " + substring2;
            }
            t(i11, str, substring2);
        } else {
            t(i11, str, str3);
        }
        if (this.f1862m.f55050g) {
            t(i11, str, "|---------------------------------------------------------------------------------------------------");
        }
    }

    private void v(int i11, final String str, String str2) {
        String str3;
        String format = this.f1858i.format(new Date(System.currentTimeMillis()));
        String substring = format.substring(0, 5);
        String substring2 = format.substring(6);
        if (this.f1862m.f55053j == null) {
            if (!"mounted".equals(Environment.getExternalStorageState()) || n(a.a()) == null) {
                a aVar = this.f1862m;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(a.a().getCacheDir());
                String str4 = f1848p;
                sb2.append(str4);
                sb2.append("log");
                sb2.append(str4);
                String unused = aVar.f55053j = sb2.toString();
            } else {
                a aVar2 = this.f1862m;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(n(a.a()));
                String str5 = f1848p;
                sb3.append(str5);
                sb3.append("log");
                sb3.append(str5);
                String unused2 = aVar2.f55053j = sb3.toString();
            }
        }
        StringBuilder sb4 = new StringBuilder();
        if (this.f1862m.f55054k == null) {
            str3 = this.f1862m.f55053j;
        } else {
            str3 = this.f1862m.f55054k;
        }
        sb4.append(str3);
        sb4.append(substring);
        sb4.append(".txt");
        final String sb5 = sb4.toString();
        if (!f(sb5)) {
            Log.e(str, "log to " + sb5 + " failed!");
            return;
        }
        final String str6 = substring2 + f1847o[i11 - 2] + "/" + str + str2 + f1849q;
        if (this.f1853d == null) {
            this.f1853d = Executors.newSingleThreadExecutor();
        }
        this.f1853d.execute(new Runnable() {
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
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.infra.gateway.core.utils.ObjectLogUtils.AnonymousClass1.run():void");
            }
        });
    }

    private String w(int i11, Object... objArr) {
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
            sb2.append(f1849q);
        }
        return sb2.toString();
    }

    private String[] x(String str) {
        if (this.f1862m.f55047d || this.f1862m.f55048e) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[this.f1863n + 5];
            String className = stackTraceElement.getClassName();
            String[] split = className.split("\\.");
            if (split.length > 0) {
                className = split[split.length - 1];
            }
            if (className.contains("$")) {
                className = className.split("\\$")[0];
            }
            if (this.f1862m.f55047d && q(str)) {
                str = className;
            }
            if (this.f1862m.f55048e) {
                String formatter = new Formatter().format("%s, %s(%s.java:%d)", new Object[]{Thread.currentThread().getName(), stackTraceElement.getMethodName(), className, Integer.valueOf(stackTraceElement.getLineNumber())}).toString();
                return new String[]{str, formatter + f1849q, " [" + formatter + "]: "};
            }
        } else {
            str = this.f1862m.f55046c;
        }
        return new String[]{str, "", ": "};
    }

    public void A(String str, Object... objArr) {
        s(5, str, objArr);
    }

    public void g(Object obj) {
        s(3, this.f1862m.f55046c, obj);
    }

    public void h(String str, Object... objArr) {
        s(3, str, objArr);
    }

    public void i(Object obj) {
        s(6, this.f1862m.f55046c, obj);
    }

    public void j(String str, Object... objArr) {
        s(6, str, objArr);
    }

    public a m() {
        return this.f1862m;
    }

    public void o(Object obj) {
        s(4, this.f1862m.f55046c, obj);
    }

    public void p(String str, Object... objArr) {
        s(4, str, objArr);
    }

    public void r(String str, String str2) {
        s(35, str, str2);
    }

    public void y(int i11) {
        this.f1863n = i11;
    }

    public void z(String str, Object... objArr) {
        s(2, str, objArr);
    }

    private ObjectLogUtils(a aVar) {
        this.f1850a = 16;
        this.f1851b = 32;
        this.f1852c = 48;
        this.f1854e = "|---------------------------------------------------------------------------------------------------";
        this.f1855f = "| ";
        this.f1856g = "|---------------------------------------------------------------------------------------------------";
        this.f1857h = 4000;
        this.f1858i = new SimpleDateFormat("MM-dd HH:mm:ss.SSS ", Locale.getDefault());
        this.f1859j = "Log with null object.";
        this.f1860k = "null";
        this.f1861l = NativeComponentConstants.KEY_COMPONENT_EVENT_ARGS;
        new a();
        this.f1863n = 0;
        this.f1862m = aVar;
    }
}
