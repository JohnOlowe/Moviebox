package com.transsion.sdk.oneid;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.transsion.api.gateway.utils.EncoderUtil;
import com.transsion.core.log.ObjectLogUtils;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* compiled from: source */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private static ObjectLogUtils f2034a;

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0021, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0024, code lost:
        m(android.util.Log.getStackTraceString(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002d, code lost:
        return "";
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a() {
        /*
            java.io.File r0 = android.os.Environment.getExternalStorageDirectory()     // Catch:{ Exception -> 0x0021, all -> 0x001f }
            java.lang.String r0 = r0.getPath()     // Catch:{ Exception -> 0x0021, all -> 0x001f }
            android.system.StructStatVfs r0 = android.system.Os.statvfs(r0)     // Catch:{ Exception -> 0x0021, all -> 0x001f }
            long r0 = r0.f_fsid     // Catch:{ Exception -> 0x0021, all -> 0x001f }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0021, all -> 0x001f }
            byte[] r0 = r0.getBytes()     // Catch:{ Exception -> 0x0021, all -> 0x001f }
            java.util.UUID r0 = java.util.UUID.nameUUIDFromBytes(r0)     // Catch:{ Exception -> 0x0021, all -> 0x001f }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0021, all -> 0x001f }
            return r0
        L_0x001f:
            r0 = move-exception
            goto L_0x0023
        L_0x0021:
            r0 = move-exception
            goto L_0x0024
        L_0x0023:
            throw r0
        L_0x0024:
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            m(r0)
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.sdk.oneid.b.a():java.lang.String");
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:15:0x0034=Splitter:B:15:0x0034, B:25:0x0055=Splitter:B:25:0x0055} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b(long r6) {
        /*
            r0 = 0
            r1 = 1
            r2 = 1073741824(0x40000000, double:5.304989477E-315)
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x001d
            java.util.Locale r4 = java.util.Locale.ENGLISH     // Catch:{ all -> 0x0073 }
            java.lang.String r5 = "%.1fGB"
            float r6 = (float) r6
            float r7 = (float) r2
            float r6 = r6 / r7
            java.lang.Float r6 = java.lang.Float.valueOf(r6)     // Catch:{ all -> 0x0073 }
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x0073 }
            r7[r0] = r6     // Catch:{ all -> 0x0073 }
            java.lang.String r6 = java.lang.String.format(r4, r5, r7)     // Catch:{ all -> 0x0073 }
            return r6
        L_0x001d:
            r2 = 1048576(0x100000, double:5.180654E-318)
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r5 = 1120403456(0x42c80000, float:100.0)
            if (r4 < 0) goto L_0x0041
            float r6 = (float) r6     // Catch:{ all -> 0x0073 }
            float r7 = (float) r2     // Catch:{ all -> 0x0073 }
            float r6 = r6 / r7
            java.util.Locale r7 = java.util.Locale.ENGLISH     // Catch:{ all -> 0x0073 }
            int r2 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x0032
            java.lang.String r2 = "%.0fMB"
            goto L_0x0034
        L_0x0032:
            java.lang.String r2 = "%.1fMB"
        L_0x0034:
            java.lang.Float r6 = java.lang.Float.valueOf(r6)     // Catch:{ all -> 0x0073 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x0073 }
            r1[r0] = r6     // Catch:{ all -> 0x0073 }
            java.lang.String r6 = java.lang.String.format(r7, r2, r1)     // Catch:{ all -> 0x0073 }
            return r6
        L_0x0041:
            r2 = 1024(0x400, double:5.06E-321)
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x0062
            float r6 = (float) r6     // Catch:{ all -> 0x0073 }
            float r7 = (float) r2     // Catch:{ all -> 0x0073 }
            float r6 = r6 / r7
            java.util.Locale r7 = java.util.Locale.ENGLISH     // Catch:{ all -> 0x0073 }
            int r2 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x0053
            java.lang.String r2 = "%.0fKB"
            goto L_0x0055
        L_0x0053:
            java.lang.String r2 = "%.1fKB"
        L_0x0055:
            java.lang.Float r6 = java.lang.Float.valueOf(r6)     // Catch:{ all -> 0x0073 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x0073 }
            r1[r0] = r6     // Catch:{ all -> 0x0073 }
            java.lang.String r6 = java.lang.String.format(r7, r2, r1)     // Catch:{ all -> 0x0073 }
            return r6
        L_0x0062:
            java.util.Locale r2 = java.util.Locale.ENGLISH     // Catch:{ all -> 0x0073 }
            java.lang.String r3 = "%dB"
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x0073 }
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x0073 }
            r7[r0] = r6     // Catch:{ all -> 0x0073 }
            java.lang.String r6 = java.lang.String.format(r2, r3, r7)     // Catch:{ all -> 0x0073 }
            return r6
        L_0x0073:
            java.lang.String r6 = "0"
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.sdk.oneid.b.b(long):java.lang.String");
    }

    public static String c(Context context) {
        double d11;
        try {
            d11 = ((Double) Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", (Class[]) null).invoke(Class.forName("com.android.internal.os.PowerProfile").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context}), (Object[]) null)).doubleValue();
        } catch (Throwable unused) {
            d11 = 0.0d;
        }
        return String.valueOf(d11);
    }

    public static String d(Context context, Handler.Callback callback) {
        Cursor cursor = null;
        if (callback == null) {
            try {
                cursor = context.getContentResolver().query(Uri.parse("content://com.transsion.dataservice.provider/property"), (String[]) null, "prop_key = ?", new String[]{"oneid"}, (String) null);
                if (cursor != null && cursor.moveToNext()) {
                    String string = cursor.getString(0);
                    cursor.close();
                    return string;
                }
            } catch (Exception e11) {
                throw e11;
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th2;
            }
        } else {
            new d(context, callback).b();
        }
        if (cursor == null) {
            return "";
        }
        cursor.close();
        return "";
    }

    public static String e(Context context, String str) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            return (String) loadClass.getMethod("get", new Class[]{String.class}).invoke(loadClass, new Object[]{new String(str)});
        } catch (IllegalArgumentException e11) {
            throw e11;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String f(File file) {
        String str;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            int read = fileInputStream.read(bArr);
            if (read > 0) {
                str = new String(bArr, 0, read);
            } else {
                str = null;
            }
            fileInputStream.close();
            return str;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public static String g(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(EncoderUtil.ALGORITHM_SHA_256);
            instance.update(str.getBytes());
            byte[] digest = instance.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : digest) {
                String hexString = Integer.toHexString(b11 & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(str.hashCode());
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x009c */
    /* JADX WARNING: Missing exception handler attribute for start block: B:50:0x00aa */
    /* JADX WARNING: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0061 A[Catch:{ all -> 0x015f, all -> 0x0164, Exception -> 0x015d, Exception -> 0x0041 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0071 A[Catch:{ all -> 0x015f, all -> 0x0164, Exception -> 0x015d, Exception -> 0x0041 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00a2 A[SYNTHETIC, Splitter:B:48:0x00a2] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b6 A[Catch:{ all -> 0x015f, all -> 0x0164, Exception -> 0x015d, Exception -> 0x0041 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void h(android.content.Context r14, java.util.List r15) {
        /*
            java.util.Iterator r15 = r15.iterator()     // Catch:{ Exception -> 0x0041 }
            r0 = 0
            r1 = r0
            r2 = r1
            r3 = r2
            r4 = r3
        L_0x0009:
            boolean r5 = r15.hasNext()     // Catch:{ Exception -> 0x0041 }
            java.lang.String r6 = "oaid"
            java.lang.String r7 = "opid"
            if (r5 == 0) goto L_0x0074
            java.lang.Object r5 = r15.next()     // Catch:{ Exception -> 0x0041 }
            com.transsion.sdk.oneid.data.IdChangeInfo r5 = (com.transsion.sdk.oneid.data.IdChangeInfo) r5     // Catch:{ Exception -> 0x0041 }
            java.lang.String r8 = r5.id_type     // Catch:{ Exception -> 0x0041 }
            int r9 = r8.hashCode()     // Catch:{ Exception -> 0x0041 }
            r10 = 3403373(0x33ee6d, float:4.769141E-39)
            r11 = 1
            r12 = 3
            r13 = 2
            if (r9 == r10) goto L_0x0056
            r6 = 3417788(0x3426bc, float:4.789341E-39)
            if (r9 == r6) goto L_0x004e
            r6 = 3569626(0x3677da, float:5.002111E-39)
            if (r9 == r6) goto L_0x0044
            r6 = 3611910(0x371d06, float:5.061364E-39)
            if (r9 == r6) goto L_0x0037
            goto L_0x005e
        L_0x0037:
            java.lang.String r6 = "vaid"
            boolean r6 = r8.equals(r6)     // Catch:{ Exception -> 0x0041 }
            if (r6 == 0) goto L_0x005e
            r6 = r13
            goto L_0x005f
        L_0x0041:
            r14 = move-exception
            goto L_0x016a
        L_0x0044:
            java.lang.String r6 = "tsid"
            boolean r6 = r8.equals(r6)     // Catch:{ Exception -> 0x0041 }
            if (r6 == 0) goto L_0x005e
            r6 = 0
            goto L_0x005f
        L_0x004e:
            boolean r6 = r8.equals(r7)     // Catch:{ Exception -> 0x0041 }
            if (r6 == 0) goto L_0x005e
            r6 = r12
            goto L_0x005f
        L_0x0056:
            boolean r6 = r8.equals(r6)     // Catch:{ Exception -> 0x0041 }
            if (r6 == 0) goto L_0x005e
            r6 = r11
            goto L_0x005f
        L_0x005e:
            r6 = -1
        L_0x005f:
            if (r6 == 0) goto L_0x0071
            if (r6 == r11) goto L_0x006e
            if (r6 == r13) goto L_0x006b
            if (r6 == r12) goto L_0x0068
            goto L_0x0009
        L_0x0068:
            java.lang.String r4 = r5.new_id     // Catch:{ Exception -> 0x0041 }
            goto L_0x0009
        L_0x006b:
            java.lang.String r3 = r5.new_id     // Catch:{ Exception -> 0x0041 }
            goto L_0x0009
        L_0x006e:
            java.lang.String r2 = r5.new_id     // Catch:{ Exception -> 0x0041 }
            goto L_0x0009
        L_0x0071:
            java.lang.String r1 = r5.new_id     // Catch:{ Exception -> 0x0041 }
            goto L_0x0009
        L_0x0074:
            n00.b r15 = n00.b.b(r14)     // Catch:{ Exception -> 0x0041 }
            boolean r5 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0041 }
            if (r5 != 0) goto L_0x009c
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0041 }
            r10 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 / r10
            java.lang.Long r5 = java.lang.Long.valueOf(r8)     // Catch:{ Exception -> 0x0041 }
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x0041 }
            java.lang.String r8 = "oneid"
            r15.d(r8, r1)     // Catch:{ Exception -> 0x009c }
            java.lang.String r1 = "oneid_time"
            r15.c(r1, r5)     // Catch:{ Exception -> 0x009c }
            java.lang.String r1 = "sync tsid success"
            i(r1)     // Catch:{ Exception -> 0x009c }
        L_0x009c:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0041 }
            if (r1 != 0) goto L_0x00aa
            r15.g(r6, r2)     // Catch:{ Exception -> 0x00aa }
            java.lang.String r15 = "sync oaid success"
            i(r15)     // Catch:{ Exception -> 0x00aa }
        L_0x00aa:
            boolean r15 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0041 }
            if (r15 == 0) goto L_0x00b6
            boolean r15 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0041 }
            if (r15 != 0) goto L_0x0171
        L_0x00b6:
            java.io.File r15 = new java.io.File     // Catch:{ Exception -> 0x0041 }
            java.lang.String r1 = com.transsion.sdk.oneid.a.a()     // Catch:{ Exception -> 0x0041 }
            r15.<init>(r1)     // Catch:{ Exception -> 0x0041 }
            java.lang.String r1 = "android.permission.READ_EXTERNAL_STORAGE"
            int r1 = r14.checkCallingOrSelfPermission(r1)     // Catch:{ Exception -> 0x0041 }
            if (r1 != 0) goto L_0x0171
            java.lang.String r1 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r1 = r14.checkCallingOrSelfPermission(r1)     // Catch:{ Exception -> 0x0041 }
            if (r1 != 0) goto L_0x0171
            boolean r1 = r15.exists()     // Catch:{ Exception -> 0x0041 }
            if (r1 == 0) goto L_0x00e7
            java.lang.String r1 = f(r15)     // Catch:{ Exception -> 0x0041 }
            if (r1 == 0) goto L_0x0109
            int r2 = r1.length()     // Catch:{ Exception -> 0x0041 }
            if (r2 <= 0) goto L_0x0109
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0041 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0041 }
            goto L_0x0109
        L_0x00e7:
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x0041 }
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()     // Catch:{ Exception -> 0x0041 }
            java.lang.String r5 = android.os.Environment.DIRECTORY_DOCUMENTS     // Catch:{ Exception -> 0x0041 }
            r1.<init>(r2, r5)     // Catch:{ Exception -> 0x0041 }
            boolean r2 = r1.exists()     // Catch:{ Exception -> 0x0041 }
            if (r2 != 0) goto L_0x00fe
            boolean r1 = r1.mkdirs()     // Catch:{ Exception -> 0x0041 }
            if (r1 == 0) goto L_0x0109
        L_0x00fe:
            boolean r1 = r15.createNewFile()     // Catch:{ Exception -> 0x0041 }
            if (r1 == 0) goto L_0x0109
            java.lang.String r1 = "createNewFile success"
            i(r1)     // Catch:{ Exception -> 0x0041 }
        L_0x0109:
            if (r0 != 0) goto L_0x0110
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0041 }
            r0.<init>()     // Catch:{ Exception -> 0x0041 }
        L_0x0110:
            java.lang.String r1 = ""
            java.lang.String r1 = r0.optString(r7, r1)     // Catch:{ Exception -> 0x0041 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0041 }
            if (r2 == 0) goto L_0x0125
            r0.put(r7, r4)     // Catch:{ Exception -> 0x0041 }
            java.lang.String r1 = "sync opid success"
            i(r1)     // Catch:{ Exception -> 0x0041 }
            goto L_0x0137
        L_0x0125:
            boolean r2 = android.text.TextUtils.equals(r1, r4)     // Catch:{ Exception -> 0x0041 }
            if (r2 != 0) goto L_0x0137
            n00.b r2 = n00.b.b(r14)     // Catch:{ Exception -> 0x0041 }
            r2.d(r7, r1)     // Catch:{ Exception -> 0x0041 }
            java.lang.String r1 = "cover opid success"
            i(r1)     // Catch:{ Exception -> 0x0041 }
        L_0x0137:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0041 }
            if (r1 != 0) goto L_0x0149
            java.lang.String r14 = r14.getPackageName()     // Catch:{ Exception -> 0x0041 }
            r0.put(r14, r3)     // Catch:{ Exception -> 0x0041 }
            java.lang.String r14 = "sync vaid success"
            i(r14)     // Catch:{ Exception -> 0x0041 }
        L_0x0149:
            java.lang.String r14 = r0.toString()     // Catch:{ Exception -> 0x0041 }
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x015d }
            r0.<init>(r15)     // Catch:{ Exception -> 0x015d }
            byte[] r14 = r14.getBytes()     // Catch:{ all -> 0x015f }
            r0.write(r14)     // Catch:{ all -> 0x015f }
            r0.close()     // Catch:{ Exception -> 0x015d }
            goto L_0x0171
        L_0x015d:
            r14 = move-exception
            goto L_0x0169
        L_0x015f:
            r14 = move-exception
            r0.close()     // Catch:{ all -> 0x0164 }
            goto L_0x0168
        L_0x0164:
            r15 = move-exception
            r14.addSuppressed(r15)     // Catch:{ Exception -> 0x015d }
        L_0x0168:
            throw r14     // Catch:{ Exception -> 0x015d }
        L_0x0169:
            throw r14     // Catch:{ Exception -> 0x0041 }
        L_0x016a:
            java.lang.String r14 = r14.getMessage()
            m(r14)
        L_0x0171:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.sdk.oneid.b.h(android.content.Context, java.util.List):void");
    }

    public static void i(Object obj) {
        ObjectLogUtils objectLogUtils = f2034a;
        if (objectLogUtils != null) {
            objectLogUtils.g(obj);
        }
    }

    public static String j() {
        try {
            long totalSpace = Environment.getDataDirectory().getTotalSpace() + Environment.getRootDirectory().getTotalSpace();
            long j11 = 1;
            long j12 = 1;
            while (true) {
                long j13 = j11 * j12;
                if (j13 >= totalSpace) {
                    return b(j13);
                }
                j11 <<= 1;
                if (j11 > 512) {
                    j12 *= 1000;
                    j11 = 1;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return "0";
        }
    }

    public static String k(Context context) {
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

    public static String l(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            MessageDigest instance = MessageDigest.getInstance(str);
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null || signatureArr.length <= 0) {
                return "";
            }
            byte[] digest = instance.digest(signatureArr[0].toByteArray());
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : digest) {
                sb2.append(Integer.toHexString((b11 & 255) | 256).substring(1, 3));
            }
            return sb2.toString().toLowerCase();
        } catch (Exception unused) {
            return "";
        }
    }

    public static void m(Object obj) {
        ObjectLogUtils objectLogUtils = f2034a;
        if (objectLogUtils != null) {
            objectLogUtils.i(obj);
        }
    }

    public static String n(Context context) {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            return b(memoryInfo.totalMem);
        } catch (Throwable unused) {
            return "0";
        }
    }

    public static void o() {
        f2034a = new ObjectLogUtils.a().p("OneID").q(true).n(false).m();
    }

    public static boolean p(Context context) {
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
            e11.printStackTrace();
        }
        return false;
    }

    public static boolean q(Context context) {
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager == null || !powerManager.isScreenOn()) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean r(Context context) {
        Bundle bundle;
        String string;
        try {
            ProviderInfo providerInfo = context.getPackageManager().getProviderInfo(new ComponentName("com.hoffnung", "com.transsion.dataservice.provider.DCSProvider"), 128);
            if (providerInfo == null || (bundle = providerInfo.metaData) == null || (string = bundle.getString("tran_dcs_version")) == null || string.compareTo("1.0.2.1") < 0) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
