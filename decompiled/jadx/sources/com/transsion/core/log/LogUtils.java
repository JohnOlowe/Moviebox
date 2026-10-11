package com.transsion.core.log;

import android.util.Log;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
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
import qk.a;

/* compiled from: source */
public abstract class LogUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f1705a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: b  reason: collision with root package name */
    private static ExecutorService f1706b;

    /* renamed from: c  reason: collision with root package name */
    private static String f1707c;

    /* renamed from: d  reason: collision with root package name */
    private static String f1708d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f1709e = false;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f1710f = true;

    /* renamed from: g  reason: collision with root package name */
    private static String f1711g = "TAG";

    /* renamed from: h  reason: collision with root package name */
    private static boolean f1712h = true;

    /* renamed from: i  reason: collision with root package name */
    private static boolean f1713i = true;

    /* renamed from: j  reason: collision with root package name */
    private static boolean f1714j = false;

    /* renamed from: k  reason: collision with root package name */
    private static boolean f1715k = true;

    /* renamed from: l  reason: collision with root package name */
    private static int f1716l = 2;

    /* renamed from: m  reason: collision with root package name */
    private static int f1717m = 2;

    /* renamed from: n  reason: collision with root package name */
    private static final String f1718n = System.getProperty("file.separator");

    /* renamed from: o  reason: collision with root package name */
    private static final String f1719o = System.getProperty("line.separator");

    /* renamed from: p  reason: collision with root package name */
    private static final Format f1720p = new SimpleDateFormat("MM-dd HH:mm:ss.SSS ", Locale.getDefault());

    private static String a(String str) {
        if (!f1715k) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String append : str.split(f1719o)) {
            sb2.append("| ");
            sb2.append(append);
            sb2.append(f1719o);
        }
        return sb2.toString();
    }

    private static boolean b(File file) {
        if (file == null || (!file.exists() ? !file.mkdirs() : !file.isDirectory())) {
            return false;
        }
        return true;
    }

    private static boolean c(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!b(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public static void d(String str, Object... objArr) {
        j(3, str, objArr);
    }

    private static String e(String str) {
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

    private static String f(String str) {
        try {
            StreamSource streamSource = new StreamSource(new StringReader(str));
            StreamResult streamResult = new StreamResult(new StringWriter());
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            newTransformer.setOutputProperty("indent", "yes");
            newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            newTransformer.transform(streamSource, streamResult);
            String obj = streamResult.getWriter().toString();
            return obj.replaceFirst(">", ">" + f1719o);
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    public static void g(Object obj) {
        j(4, f1711g, obj);
    }

    public static void h(String str, Object... objArr) {
        j(4, str, objArr);
    }

    private static boolean i(String str) {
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

    private static void j(int i11, String str, Object... objArr) {
        String str2;
        if (str.length() > 23) {
            str2 = str.substring(0, 23);
        } else {
            str2 = str;
        }
        if (!a.e() && !Log.isLoggable(str2, 3)) {
            if (!f1709e) {
                return;
            }
            if (!f1710f && !f1714j) {
                return;
            }
        }
        int i12 = i11 & 15;
        int i13 = i11 & 240;
        if (i12 >= f1716l || i12 >= f1717m) {
            String[] o11 = o(str);
            String n11 = n(i13, objArr);
            if (f1710f && i12 >= f1716l) {
                l(i12, o11[0], o11[1], n11);
            }
            if ((f1714j || i13 == 16) && i12 >= f1717m) {
                String str3 = o11[0];
                m(i12, str3, o11[2] + n11);
            }
        }
    }

    private static void k(int i11, String str, String str2) {
        Log.println(i11, str, str2);
    }

    private static void l(int i11, String str, String str2, String str3) {
        if (f1713i) {
            k(i11, str, "\n" + str2);
        } else {
            k(i11, str, " \n");
        }
        if (f1715k) {
            k(i11, str, "|---------------------------------------------------------------------------------------------------");
            str3 = a(str3);
        }
        int length = str3.length();
        int i12 = length / 4000;
        if (i12 > 0) {
            int i13 = 4000;
            k(i11, str, str3.substring(0, 4000));
            int i14 = 1;
            while (i14 < i12) {
                int i15 = i13 + 4000;
                String substring = str3.substring(i13, i15);
                if (f1715k) {
                    substring = "| " + substring;
                }
                k(i11, str, substring);
                i14++;
                i13 = i15;
            }
            String substring2 = str3.substring(i13, length);
            if (f1715k) {
                substring2 = "| " + substring2;
            }
            k(i11, str, substring2);
        } else {
            k(i11, str, str3);
        }
        if (f1715k) {
            k(i11, str, "|---------------------------------------------------------------------------------------------------");
        }
    }

    private static void m(int i11, final String str, String str2) {
        String format = f1720p.format(new Date(System.currentTimeMillis()));
        String substring = format.substring(0, 5);
        String substring2 = format.substring(6);
        StringBuilder sb2 = new StringBuilder();
        String str3 = f1708d;
        if (str3 == null) {
            str3 = f1707c;
        }
        sb2.append(str3);
        sb2.append(substring);
        sb2.append(".txt");
        final String sb3 = sb2.toString();
        if (!c(sb3)) {
            Log.e(str, "log to " + sb3 + " failed!");
            return;
        }
        final String str4 = substring2 + f1705a[i11 - 2] + "/" + str + str2 + f1719o;
        if (f1706b == null) {
            f1706b = Executors.newSingleThreadExecutor();
        }
        f1706b.execute(new Runnable() {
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
                    java.lang.String r1 = r4     // Catch:{ IOException -> 0x0033 }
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
                    java.lang.String r1 = r5     // Catch:{ all -> 0x0030 }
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
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.core.log.LogUtils.AnonymousClass1.run():void");
            }
        });
    }

    private static String n(int i11, Object... objArr) {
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
                return e(str2);
            }
            if (i11 == 48) {
                return f(str2);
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
            sb2.append(f1719o);
        }
        return sb2.toString();
    }

    private static String[] o(String str) {
        if (f1712h || f1713i) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[5];
            String className = stackTraceElement.getClassName();
            String[] split = className.split("\\.");
            if (split.length > 0) {
                className = split[split.length - 1];
            }
            if (className.contains("$")) {
                className = className.split("\\$")[0];
            }
            if (f1712h && i(str)) {
                str = className;
            }
            if (f1713i) {
                String formatter = new Formatter().format("%s, %s(%s.java:%d)", new Object[]{Thread.currentThread().getName(), stackTraceElement.getMethodName(), className, Integer.valueOf(stackTraceElement.getLineNumber())}).toString();
                return new String[]{str, formatter + f1719o, " [" + formatter + "]: "};
            }
        } else {
            str = f1711g;
        }
        return new String[]{str, "", ": "};
    }
}
