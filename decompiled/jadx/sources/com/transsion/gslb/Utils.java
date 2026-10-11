package com.transsion.gslb;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.transsion.core.deviceinfo.DeviceInfo;
import com.transsion.core.log.ObjectLogUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: source */
public class Utils {
    public static ObjectLogUtils LOG = new ObjectLogUtils.a().p("GSLB_SDK_LOG").q(true).n(false).m();
    public static final String SEPARATOR = "#";
    public static SSLSocketFactory sslSocketFactory = null;

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0038 A[SYNTHETIC, Splitter:B:24:0x0038] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x003e A[SYNTHETIC, Splitter:B:29:0x003e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String bufferRead(java.io.File r3) {
        /*
            java.lang.String r0 = ""
            if (r3 != 0) goto L_0x0005
            return r0
        L_0x0005:
            r1 = 0
            boolean r2 = r3.exists()     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x000d
            return r0
        L_0x000d:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ Exception -> 0x002c }
            r2.<init>(r3)     // Catch:{ Exception -> 0x002c }
            int r3 = r2.available()     // Catch:{ Exception -> 0x0027, all -> 0x0024 }
            byte[] r3 = new byte[r3]     // Catch:{ Exception -> 0x0027, all -> 0x0024 }
            r2.read(r3)     // Catch:{ Exception -> 0x0027, all -> 0x0024 }
            java.lang.String r1 = new java.lang.String     // Catch:{ Exception -> 0x0027, all -> 0x0024 }
            r1.<init>(r3)     // Catch:{ Exception -> 0x0027, all -> 0x0024 }
            r2.close()     // Catch:{ IOException -> 0x0023 }
        L_0x0023:
            return r1
        L_0x0024:
            r3 = move-exception
            r1 = r2
            goto L_0x003c
        L_0x0027:
            r3 = move-exception
            r1 = r2
            goto L_0x002d
        L_0x002a:
            r3 = move-exception
            goto L_0x003c
        L_0x002c:
            r3 = move-exception
        L_0x002d:
            com.transsion.core.log.ObjectLogUtils r2 = LOG     // Catch:{ all -> 0x002a }
            java.lang.String r3 = android.util.Log.getStackTraceString(r3)     // Catch:{ all -> 0x002a }
            r2.i(r3)     // Catch:{ all -> 0x002a }
            if (r1 == 0) goto L_0x003b
            r1.close()     // Catch:{ IOException -> 0x003b }
        L_0x003b:
            return r0
        L_0x003c:
            if (r1 == 0) goto L_0x0041
            r1.close()     // Catch:{ IOException -> 0x0041 }
        L_0x0041:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.gslb.Utils.bufferRead(java.io.File):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0025 A[SYNTHETIC, Splitter:B:16:0x0025] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x002b A[SYNTHETIC, Splitter:B:20:0x002b] */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void bufferSave(java.lang.String r2, java.lang.String r3) {
        /*
            r0 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0019 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0019 }
            byte[] r2 = r3.getBytes()     // Catch:{ Exception -> 0x0014, all -> 0x0011 }
            r1.write(r2)     // Catch:{ Exception -> 0x0014, all -> 0x0011 }
            r1.close()     // Catch:{ IOException -> 0x0028 }
            goto L_0x0028
        L_0x0011:
            r2 = move-exception
            r0 = r1
            goto L_0x0029
        L_0x0014:
            r2 = move-exception
            r0 = r1
            goto L_0x001a
        L_0x0017:
            r2 = move-exception
            goto L_0x0029
        L_0x0019:
            r2 = move-exception
        L_0x001a:
            com.transsion.core.log.ObjectLogUtils r3 = LOG     // Catch:{ all -> 0x0017 }
            java.lang.String r2 = android.util.Log.getStackTraceString(r2)     // Catch:{ all -> 0x0017 }
            r3.i(r2)     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x0028
            r0.close()     // Catch:{ IOException -> 0x0028 }
        L_0x0028:
            return
        L_0x0029:
            if (r0 == 0) goto L_0x002e
            r0.close()     // Catch:{ IOException -> 0x002e }
        L_0x002e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.gslb.Utils.bufferSave(java.lang.String, java.lang.String):void");
    }

    public static NetResponse<String> doPost(String str, String str2) {
        String str3;
        String str4;
        HttpURLConnection httpURLConnection;
        NetResponse<String> netResponse;
        if (GslbSdk.isTestMode()) {
            str3 = "https://test-gslb.shalltry.com/gslb/domain/convert";
        } else {
            str3 = "https://gslb.shalltry.com/gslb/domain/convert";
        }
        ObjectLogUtils objectLogUtils = LOG;
        objectLogUtils.g("begin net connect: " + str);
        HttpURLConnection httpURLConnection2 = null;
        NetResponse<String> netResponse2 = new NetResponse<>(-1, null);
        if (str != null) {
            str4 = str;
        } else {
            str4 = "";
        }
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str3).openConnection()));
            try {
                httpURLConnection.setRequestProperty("accept", "*/*");
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, String.valueOf(str4.length()));
                httpURLConnection.setRequestProperty("X-Gslb-Sign", str2);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setReadTimeout(20000);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                PrintWriter printWriter = new PrintWriter(httpURLConnection.getOutputStream());
                printWriter.write(str4);
                printWriter.flush();
                printWriter.close();
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                ObjectLogUtils objectLogUtils2 = LOG;
                objectLogUtils2.n("url:" + str3 + " code:" + responseCode + " Post Data:" + str + " " + responseMessage);
                if (responseCode == 200) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8")));
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb2.append(readLine);
                    }
                    String sb3 = sb2.toString();
                    if (TextUtils.equals("{}", sb3)) {
                        netResponse = new NetResponse<>(1, null);
                    } else if (TextUtils.isEmpty(sb3)) {
                        netResponse = new NetResponse<>(-1, null);
                    } else {
                        netResponse2 = new NetResponse<>(0, sb3);
                        bufferedReader.close();
                        inputStream.close();
                    }
                    netResponse2 = netResponse;
                    try {
                        bufferedReader.close();
                        inputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection2 = httpURLConnection;
                httpURLConnection = httpURLConnection2;
                try {
                    LOG.i(Log.getStackTraceString(th));
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = httpURLConnection2;
            LOG.i(Log.getStackTraceString(th));
        }
        return netResponse2;
    }

    public static String getCurProcessName(Context context) {
        String str = null;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                str = Application.getProcessName();
            } else {
                int myPid = Process.myPid();
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    for (ActivityManager.RunningAppProcessInfo next : runningAppProcesses) {
                        if (next.pid == myPid) {
                            str = next.processName;
                        }
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (TextUtils.isEmpty(str)) {
            return context.getPackageName();
        }
        return str;
    }

    public static String getDomain(String str) {
        String str2;
        if (str == null || !str.startsWith("http")) {
            str2 = str;
        } else {
            try {
                str2 = new URL(str).getHost();
            } catch (MalformedURLException e11) {
                e11.printStackTrace();
                str2 = "";
            }
        }
        if (TextUtils.isEmpty(str2)) {
            ObjectLogUtils objectLogUtils = LOG;
            objectLogUtils.i("the url is illegal->" + str);
        }
        return str2;
    }

    public static String getMcc() {
        String f11 = DeviceInfo.f();
        if (TextUtils.isEmpty(f11) || f11.length() < 3) {
            return "";
        }
        return f11.substring(0, 3);
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (!(activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null)) {
                if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(4) || networkCapabilities.hasTransport(3)) {
                    return true;
                }
                return false;
            }
        } catch (Exception e11) {
            LOG.i(Log.getStackTraceString(e11));
        }
        return false;
    }

    public static String mapToString(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry next : map.entrySet()) {
            sb2.append((String) next.getKey());
            sb2.append(SEPARATOR);
            sb2.append((String) next.getValue());
            sb2.append(",");
        }
        return sb2.toString();
    }

    public static Map<String, String> stringToMap(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(8);
        if (!(str == null || str.length() == 0)) {
            for (String split : str.split(",")) {
                String[] split2 = split.split(SEPARATOR);
                if (split2.length == 2) {
                    concurrentHashMap.put(split2[0], split2[1]);
                }
            }
        }
        return concurrentHashMap;
    }
}
