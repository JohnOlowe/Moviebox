package com.transsion.api.gateway.utils;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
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
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public final class LogUtils {
    public static final int A = 7;
    private static final String ARGS = "args";
    private static final String BOTTOM_BORDER = "|---------------------------------------------------------------------------------------------------";
    public static final int D = 3;
    public static final int E = 6;
    private static final int FILE = 16;
    /* access modifiers changed from: private */
    public static final String FILE_SEP = System.getProperty("file.separator");
    private static final Format FORMAT = new SimpleDateFormat("MM-dd HH:mm:ss.SSS ", Locale.getDefault());
    public static final int I = 4;
    private static final int JSON = 32;
    private static final String LEFT_BORDER = "| ";
    /* access modifiers changed from: private */
    public static final String LINE_SEP = System.getProperty("line.separator");
    private static final int MAX_LEN = 4000;
    private static final String NULL = "null";
    private static final String NULL_TIPS = "Log with null object.";
    /* access modifiers changed from: private */
    public static final char[] T = {'V', 'D', 'I', 'W', 'E', 'A'};
    private static final String TOP_BORDER = "|---------------------------------------------------------------------------------------------------";
    public static final int V = 2;
    public static final int W = 5;
    private static final int XML = 48;
    /* access modifiers changed from: private */
    public static String defaultDir = null;
    /* access modifiers changed from: private */
    public static String dir = null;
    private static ExecutorService executor = null;
    /* access modifiers changed from: private */
    public static int sConsoleFilter = 2;
    /* access modifiers changed from: private */
    public static int sFileFilter = 2;
    /* access modifiers changed from: private */
    public static String sGlobalTag = "TAG";
    /* access modifiers changed from: private */
    public static boolean sLog2ConsoleSwitch = true;
    /* access modifiers changed from: private */
    public static boolean sLog2FileSwitch = false;
    /* access modifiers changed from: private */
    public static boolean sLogBorderSwitch = true;
    /* access modifiers changed from: private */
    public static boolean sLogHeadSwitch = true;
    /* access modifiers changed from: private */
    public static boolean sLogSwitch = false;
    /* access modifiers changed from: private */
    public static boolean sTagIsSpace = true;

    @Retention(RetentionPolicy.SOURCE)
    /* compiled from: source */
    public @interface TYPE {
    }

    private LogUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void a(Object obj) {
        log(7, sGlobalTag, obj);
    }

    private static String addLeftBorder(String str) {
        if (!sLogBorderSwitch) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String append : str.split(LINE_SEP)) {
            sb2.append(LEFT_BORDER);
            sb2.append(append);
            sb2.append(LINE_SEP);
        }
        return sb2.toString();
    }

    /* JADX INFO: finally extract failed */
    public static byte[] compress(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Deflater deflater = new Deflater(1);
        try {
            deflater.setInput(bArr);
            deflater.finish();
            byte[] bArr2 = new byte[2048];
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
            }
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            deflater.end();
            throw th2;
        }
    }

    private static boolean createOrExistsDir(File file) {
        if (file == null || (!file.exists() ? !file.mkdirs() : !file.isDirectory())) {
            return false;
        }
        return true;
    }

    private static boolean createOrExistsFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public static void d(Object obj) {
        log(3, sGlobalTag, obj);
    }

    public static void e(Object obj) {
        log(6, sGlobalTag, obj);
    }

    public static void file(Object obj) {
        log(19, sGlobalTag, obj);
    }

    private static String formatJson(String str) {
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

    private static String formatXml(String str) {
        try {
            StreamSource streamSource = new StreamSource(new StringReader(str));
            StreamResult streamResult = new StreamResult(new StringWriter());
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            newTransformer.setOutputProperty("indent", "yes");
            newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            newTransformer.transform(streamSource, streamResult);
            String obj = streamResult.getWriter().toString();
            return obj.replaceFirst(">", ">" + LINE_SEP);
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    public static void i(Object obj) {
        log(4, sGlobalTag, obj);
    }

    /* access modifiers changed from: private */
    public static boolean isSpace(String str) {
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

    public static void json(String str) {
        log(35, sGlobalTag, str);
    }

    private static void log(int i11, String str, Object... objArr) {
        String str2;
        if (str.length() > 23) {
            str2 = str.substring(0, 23);
        } else {
            str2 = str;
        }
        if (!Log.isLoggable(str2, 3)) {
            if (!sLogSwitch) {
                return;
            }
            if (!sLog2ConsoleSwitch && !sLog2FileSwitch) {
                return;
            }
        }
        int i12 = i11 & 15;
        int i13 = i11 & 240;
        if (i12 >= sConsoleFilter || i12 >= sFileFilter) {
            String[] processTagAndHead = processTagAndHead(str);
            String processBody = processBody(i13, objArr);
            if (sLog2ConsoleSwitch && i12 >= sConsoleFilter) {
                print2Console(i12, processTagAndHead[0], processTagAndHead[1], processBody);
            }
            if ((sLog2FileSwitch || i13 == 16) && i12 >= sFileFilter) {
                String str3 = processTagAndHead[0];
                print2File(i12, str3, processTagAndHead[2] + processBody);
            }
        }
    }

    private static void print(int i11, String str, String str2) {
        Log.println(i11, str, str2);
    }

    private static void print2Console(int i11, String str, String str2, String str3) {
        if (sLogHeadSwitch) {
            print(i11, str, "\n" + str2);
        } else {
            print(i11, str, " \n");
        }
        if (sLogBorderSwitch) {
            print(i11, str, "|---------------------------------------------------------------------------------------------------");
            str3 = addLeftBorder(str3);
        }
        int length = str3.length();
        int i12 = length / 4000;
        if (i12 > 0) {
            int i13 = 4000;
            print(i11, str, str3.substring(0, 4000));
            int i14 = 1;
            while (i14 < i12) {
                int i15 = i13 + 4000;
                String substring = str3.substring(i13, i15);
                if (sLogBorderSwitch) {
                    substring = LEFT_BORDER + substring;
                }
                print(i11, str, substring);
                i14++;
                i13 = i15;
            }
            String substring2 = str3.substring(i13, length);
            if (sLogBorderSwitch) {
                substring2 = LEFT_BORDER + substring2;
            }
            print(i11, str, substring2);
        } else {
            print(i11, str, str3);
        }
        if (sLogBorderSwitch) {
            print(i11, str, "|---------------------------------------------------------------------------------------------------");
        }
    }

    private static void print2File(int i11, final String str, String str2) {
        String format = FORMAT.format(new Date(System.currentTimeMillis()));
        String substring = format.substring(0, 5);
        String substring2 = format.substring(6);
        StringBuilder sb2 = new StringBuilder();
        String str3 = dir;
        if (str3 == null) {
            str3 = defaultDir;
        }
        sb2.append(str3);
        sb2.append(substring);
        sb2.append(".txt");
        final String sb3 = sb2.toString();
        if (!createOrExistsFile(sb3)) {
            Log.e(str, "log to " + sb3 + " failed!");
            return;
        }
        final String str4 = substring2 + T[i11 - 2] + "/" + str + str2 + LINE_SEP;
        if (executor == null) {
            executor = Executors.newSingleThreadExecutor();
        }
        executor.execute(new Runnable() {
            /* JADX WARNING: Removed duplicated region for block: B:17:0x0058 A[SYNTHETIC, Splitter:B:17:0x0058] */
            /* JADX WARNING: Removed duplicated region for block: B:21:0x0062 A[SYNTHETIC, Splitter:B:21:0x0062] */
            /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                    r7 = this;
                    java.lang.String r0 = "log to "
                    r1 = 0
                    java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch:{ IOException -> 0x0034, all -> 0x0032 }
                    java.io.FileWriter r3 = new java.io.FileWriter     // Catch:{ IOException -> 0x0034, all -> 0x0032 }
                    java.lang.String r4 = r1     // Catch:{ IOException -> 0x0034, all -> 0x0032 }
                    r5 = 1
                    r3.<init>(r4, r5)     // Catch:{ IOException -> 0x0034, all -> 0x0032 }
                    r2.<init>(r3)     // Catch:{ IOException -> 0x0034, all -> 0x0032 }
                    java.lang.String r1 = r4     // Catch:{ IOException -> 0x0030 }
                    r2.write(r1)     // Catch:{ IOException -> 0x0030 }
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0030 }
                    r1.<init>()     // Catch:{ IOException -> 0x0030 }
                    r1.append(r0)     // Catch:{ IOException -> 0x0030 }
                    java.lang.String r3 = r1     // Catch:{ IOException -> 0x0030 }
                    r1.append(r3)     // Catch:{ IOException -> 0x0030 }
                    java.lang.String r3 = " success!"
                    r1.append(r3)     // Catch:{ IOException -> 0x0030 }
                    r2.close()     // Catch:{ IOException -> 0x002b }
                    goto L_0x005f
                L_0x002b:
                    r0 = move-exception
                    goto L_0x005c
                L_0x002d:
                    r0 = move-exception
                    r1 = r2
                    goto L_0x0060
                L_0x0030:
                    r1 = move-exception
                    goto L_0x0038
                L_0x0032:
                    r0 = move-exception
                    goto L_0x0060
                L_0x0034:
                    r2 = move-exception
                    r6 = r2
                    r2 = r1
                    r1 = r6
                L_0x0038:
                    r1.printStackTrace()     // Catch:{ all -> 0x002d }
                    java.lang.String r1 = r5     // Catch:{ all -> 0x002d }
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x002d }
                    r3.<init>()     // Catch:{ all -> 0x002d }
                    r3.append(r0)     // Catch:{ all -> 0x002d }
                    java.lang.String r0 = r1     // Catch:{ all -> 0x002d }
                    r3.append(r0)     // Catch:{ all -> 0x002d }
                    java.lang.String r0 = " failed!"
                    r3.append(r0)     // Catch:{ all -> 0x002d }
                    java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x002d }
                    android.util.Log.e(r1, r0)     // Catch:{ all -> 0x002d }
                    if (r2 == 0) goto L_0x005f
                    r2.close()     // Catch:{ IOException -> 0x002b }
                    goto L_0x005f
                L_0x005c:
                    r0.printStackTrace()
                L_0x005f:
                    return
                L_0x0060:
                    if (r1 == 0) goto L_0x006a
                    r1.close()     // Catch:{ IOException -> 0x0066 }
                    goto L_0x006a
                L_0x0066:
                    r1 = move-exception
                    r1.printStackTrace()
                L_0x006a:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.api.gateway.utils.LogUtils.AnonymousClass1.run():void");
            }
        });
    }

    private static String processBody(int i11, Object... objArr) {
        String str;
        if (objArr == null) {
            return NULL_TIPS;
        }
        int length = objArr.length;
        String str2 = NULL;
        if (length == 1) {
            Object obj = objArr[0];
            if (obj != null) {
                str2 = obj.toString();
            }
            if (i11 == 32) {
                return formatJson(str2);
            }
            if (i11 == 48) {
                return formatXml(str2);
            }
            return str2;
        }
        StringBuilder sb2 = new StringBuilder();
        int length2 = objArr.length;
        for (int i12 = 0; i12 < length2; i12++) {
            Object obj2 = objArr[i12];
            sb2.append("args");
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
            sb2.append(LINE_SEP);
        }
        return sb2.toString();
    }

    private static String[] processTagAndHead(String str) {
        if (sTagIsSpace || sLogHeadSwitch) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[5];
            String className = stackTraceElement.getClassName();
            String[] split = className.split("\\.");
            if (split.length > 0) {
                className = split[split.length - 1];
            }
            if (className.contains("$")) {
                className = className.split("\\$")[0];
            }
            if (sTagIsSpace && isSpace(str)) {
                str = className;
            }
            if (sLogHeadSwitch) {
                String formatter = new Formatter().format("%s, %s(%s.java:%d)", new Object[]{Thread.currentThread().getName(), stackTraceElement.getMethodName(), className, Integer.valueOf(stackTraceElement.getLineNumber())}).toString();
                return new String[]{str, formatter + LINE_SEP, " [" + formatter + "]: "};
            }
        } else {
            str = sGlobalTag;
        }
        return new String[]{str, "", ": "};
    }

    public static byte[] uncompress(byte[] bArr) {
        int i11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Inflater inflater = new Inflater();
        try {
            inflater.setInput(bArr);
            byte[] bArr2 = new byte[2048];
            while (!inflater.finished()) {
                i11 = inflater.inflate(bArr2);
                byteArrayOutputStream.write(bArr2, 0, i11);
            }
            inflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (DataFormatException e11) {
            e11.printStackTrace();
            i11 = 0;
        } catch (Throwable th2) {
            inflater.end();
            throw th2;
        }
    }

    public static void v(Object obj) {
        log(2, sGlobalTag, obj);
    }

    public static void w(Object obj) {
        log(5, sGlobalTag, obj);
    }

    public static void xml(String str) {
        log(51, sGlobalTag, str);
    }

    public static void a(String str, Object... objArr) {
        log(7, str, objArr);
    }

    public static void d(String str, Object... objArr) {
        log(3, str, objArr);
    }

    public static void e(String str, Object... objArr) {
        log(6, str, objArr);
    }

    public static void file(int i11, Object obj) {
        log(i11 | 16, sGlobalTag, obj);
    }

    public static void i(String str, Object... objArr) {
        log(4, str, objArr);
    }

    public static void json(int i11, String str) {
        log(i11 | 32, sGlobalTag, str);
    }

    public static void v(String str, Object... objArr) {
        log(2, str, objArr);
    }

    public static void w(String str, Object... objArr) {
        log(5, str, objArr);
    }

    public static void xml(int i11, String str) {
        log(i11 | 48, sGlobalTag, str);
    }

    /* compiled from: source */
    public static class Builder {
        public Builder setBorderSwitch(boolean z10) {
            boolean unused = LogUtils.sLogBorderSwitch = z10;
            return this;
        }

        public Builder setConsoleFilter(int i11) {
            int unused = LogUtils.sConsoleFilter = i11;
            return this;
        }

        public Builder setConsoleSwitch(boolean z10) {
            boolean unused = LogUtils.sLog2ConsoleSwitch = z10;
            return this;
        }

        public Builder setDir(String str) {
            if (LogUtils.isSpace(str)) {
                String unused = LogUtils.dir = null;
            } else {
                if (!str.endsWith(LogUtils.FILE_SEP)) {
                    str = str + LogUtils.FILE_SEP;
                }
                String unused2 = LogUtils.dir = str;
            }
            return this;
        }

        public Builder setFileFilter(int i11) {
            int unused = LogUtils.sFileFilter = i11;
            return this;
        }

        public Builder setGlobalTag(String str) {
            if (LogUtils.isSpace(str)) {
                String unused = LogUtils.sGlobalTag = "";
                boolean unused2 = LogUtils.sTagIsSpace = true;
            } else {
                String unused3 = LogUtils.sGlobalTag = str;
                boolean unused4 = LogUtils.sTagIsSpace = false;
            }
            return this;
        }

        public Builder setLog2FileSwitch(boolean z10) {
            boolean unused = LogUtils.sLog2FileSwitch = z10;
            return this;
        }

        public Builder setLogHeadSwitch(boolean z10) {
            boolean unused = LogUtils.sLogHeadSwitch = z10;
            return this;
        }

        public Builder setLogSwitch(boolean z10) {
            boolean unused = LogUtils.sLogSwitch = z10;
            return this;
        }

        public String toString() {
            String str;
            String str2;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("switch: ");
            sb2.append(LogUtils.sLogSwitch);
            sb2.append(LogUtils.LINE_SEP);
            sb2.append("console: ");
            sb2.append(LogUtils.sLog2ConsoleSwitch);
            sb2.append(LogUtils.LINE_SEP);
            sb2.append("tag: ");
            if (LogUtils.sTagIsSpace) {
                str = LogUtils.NULL;
            } else {
                str = LogUtils.sGlobalTag;
            }
            sb2.append(str);
            sb2.append(LogUtils.LINE_SEP);
            sb2.append("head: ");
            sb2.append(LogUtils.sLogHeadSwitch);
            sb2.append(LogUtils.LINE_SEP);
            sb2.append("file: ");
            sb2.append(LogUtils.sLog2FileSwitch);
            sb2.append(LogUtils.LINE_SEP);
            sb2.append("dir: ");
            if (LogUtils.dir == null) {
                str2 = LogUtils.defaultDir;
            } else {
                str2 = LogUtils.dir;
            }
            sb2.append(str2);
            sb2.append(LogUtils.LINE_SEP);
            sb2.append("border: ");
            sb2.append(LogUtils.sLogBorderSwitch);
            sb2.append(LogUtils.LINE_SEP);
            sb2.append("consoleFilter: ");
            sb2.append(LogUtils.T[LogUtils.sConsoleFilter - 2]);
            sb2.append(LogUtils.LINE_SEP);
            sb2.append("fileFilter: ");
            sb2.append(LogUtils.T[LogUtils.sFileFilter - 2]);
            return sb2.toString();
        }

        public Builder setDir(File file) {
            String str;
            if (file == null) {
                str = null;
            } else {
                str = file.getAbsolutePath() + LogUtils.FILE_SEP;
            }
            String unused = LogUtils.dir = str;
            return this;
        }
    }

    public static void file(String str, Object obj) {
        log(19, str, obj);
    }

    public static void json(String str, String str2) {
        log(35, str, str2);
    }

    public static void xml(String str, String str2) {
        log(51, str, str2);
    }

    public static void file(int i11, String str, Object obj) {
        log(i11 | 16, str, obj);
    }

    public static void json(int i11, String str, String str2) {
        log(i11 | 32, str, str2);
    }

    public static void xml(int i11, String str, String str2) {
        log(i11 | 48, str, str2);
    }
}
