package com.transsion.athena.taaneh;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.provider.Settings;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.cloud.tmc.kernel.utils.ProcessUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.utils.c;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    private static String f52105a;

    /* renamed from: b  reason: collision with root package name */
    private static WeakReference<Activity> f52106b;

    /* compiled from: source */
    public static final class aethna {

        /* renamed from: a  reason: collision with root package name */
        private final String f52107a;

        aethna(String str, boolean z10) {
            this.f52107a = str;
        }

        public String a() {
            return this.f52107a;
        }
    }

    public static aethna a(Context context) throws Exception {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            anehat anehat2 = new anehat();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, anehat2, 1)) {
                try {
                    IBinder a11 = anehat2.a();
                    if (a11 != null) {
                        enatha enatha2 = new enatha(a11);
                        aethna aethna2 = new aethna(enatha2.a(), enatha2.a(true));
                        context.unbindService(anehat2);
                        return aethna2;
                    }
                    context.unbindService(anehat2);
                } catch (Exception e11) {
                    throw e11;
                } catch (Throwable th2) {
                    context.unbindService(anehat2);
                    throw th2;
                }
            }
            throw new IOException("Google Play connection failed");
        }
        throw new IllegalStateException("Cannot be called from the main thread");
    }

    public static String b() {
        char c11;
        try {
            int rawOffset = TimeZone.getDefault().getRawOffset() / 60000;
            if (rawOffset < 0) {
                rawOffset = -rawOffset;
                c11 = '-';
            } else {
                c11 = '+';
            }
            StringBuilder sb2 = new StringBuilder(9);
            sb2.append("GMT");
            sb2.append(c11);
            a(sb2, rawOffset / 60);
            sb2.append(':');
            a(sb2, rawOffset % 60);
            return sb2.toString();
        } catch (Throwable th2) {
            aethna.b(Log.getStackTraceString(th2));
            return "";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"MissingPermission", "PrivateApi", "HardwareIds"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c() {
        /*
            r0 = 0
            r1 = 1
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            java.lang.String r4 = ""
            if (r2 < r3) goto L_0x0011
            java.lang.String r2 = android.os.Build.getSerial()     // Catch:{ Exception -> 0x000f }
            goto L_0x0013
        L_0x000f:
            r2 = r4
            goto L_0x0013
        L_0x0011:
            java.lang.String r2 = android.os.Build.SERIAL
        L_0x0013:
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0022 }
            if (r3 != 0) goto L_0x0024
            java.lang.String r3 = "unknown"
            boolean r3 = r3.equals(r2)     // Catch:{ Exception -> 0x0022 }
            if (r3 == 0) goto L_0x004b
            goto L_0x0024
        L_0x0022:
            r0 = move-exception
            goto L_0x0044
        L_0x0024:
            java.lang.String r3 = "android.os.SystemProperties"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r5 = "get"
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x0022 }
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r6[r0] = r7     // Catch:{ Exception -> 0x0022 }
            java.lang.reflect.Method r5 = r3.getMethod(r5, r6)     // Catch:{ Exception -> 0x0022 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0022 }
            java.lang.String r6 = "ro.serialno"
            r1[r0] = r6     // Catch:{ Exception -> 0x0022 }
            java.lang.Object r0 = r5.invoke(r3, r1)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0022 }
            r2 = r0
            goto L_0x004b
        L_0x0044:
            java.lang.String r0 = r0.getMessage()
            com.transsion.athena.taaneh.aethna.b(r0)
        L_0x004b:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L_0x0052
            goto L_0x0056
        L_0x0052:
            java.lang.String r4 = com.transsion.core.utils.c.a(r2)
        L_0x0056:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.taaneh.athena.c():java.lang.String");
    }

    public static Activity d() {
        WeakReference<Activity> weakReference = f52106b;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return f52106b.get();
    }

    public static String e(Context context) {
        try {
            return context.getPackageManager().getInstallerPackageName(h(context));
        } catch (Exception e11) {
            aethna.b(e11.getMessage());
            return "";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0026 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String f(android.content.Context r3) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "phone"
            java.lang.Object r3 = r3.getSystemService(r1)     // Catch:{ Exception -> 0x0012 }
            android.telephony.TelephonyManager r3 = (android.telephony.TelephonyManager) r3     // Catch:{ Exception -> 0x0012 }
            if (r3 != 0) goto L_0x000d
            goto L_0x0012
        L_0x000d:
            java.lang.String r3 = r3.getSimOperator()     // Catch:{ Exception -> 0x0012 }
            goto L_0x0013
        L_0x0012:
            r3 = r0
        L_0x0013:
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L_0x0026
            int r1 = r3.length()
            r2 = 3
            if (r1 < r2) goto L_0x0026
            r0 = 0
            java.lang.String r3 = r3.substring(r0, r2)
            return r3
        L_0x0026:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.taaneh.athena.f(android.content.Context):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0025 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String g(android.content.Context r3) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "phone"
            java.lang.Object r3 = r3.getSystemService(r1)     // Catch:{ Exception -> 0x0012 }
            android.telephony.TelephonyManager r3 = (android.telephony.TelephonyManager) r3     // Catch:{ Exception -> 0x0012 }
            if (r3 != 0) goto L_0x000d
            goto L_0x0012
        L_0x000d:
            java.lang.String r3 = r3.getSimOperator()     // Catch:{ Exception -> 0x0012 }
            goto L_0x0013
        L_0x0012:
            r3 = r0
        L_0x0013:
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L_0x0025
            int r1 = r3.length()
            r2 = 3
            if (r1 < r2) goto L_0x0025
            java.lang.String r3 = r3.substring(r2)
            return r3
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.taaneh.athena.g(android.content.Context):java.lang.String");
    }

    public static String h(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = aethna.f52099a;
            aethna.b(Log.getStackTraceString(e11));
            return "";
        }
    }

    public static int i(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo(h(context), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e11) {
            aethna.b(Log.getStackTraceString(e11));
            return 0;
        }
    }

    public static String j(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo(h(context), 0).versionName;
        } catch (PackageManager.NameNotFoundException e11) {
            ObjectLogUtils objectLogUtils = aethna.f52099a;
            aethna.b(Log.getStackTraceString(e11));
            return "";
        }
    }

    public static String d(Context context) {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String a11 = Application.getProcessName();
                if (!TextUtils.isEmpty(a11)) {
                    return a11;
                }
            }
            try {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == Process.myPid()) {
                            str = next.processName;
                            break;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            str = null;
            if (TextUtils.isEmpty(str)) {
                try {
                    Method declaredMethod = Class.forName(ProcessUtils.ACTIVITY_THREAD, false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", (Class[]) null);
                    declaredMethod.setAccessible(true);
                    Object invoke = declaredMethod.invoke((Object) null, (Object[]) null);
                    if (!(invoke instanceof String)) {
                        return null;
                    }
                    str = (String) invoke;
                } catch (Throwable unused2) {
                    return null;
                }
            }
            return str;
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = aethna.f52099a;
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static List<com.transsion.athena.aatnhe.athena> c(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        String networkOperator = telephonyManager.getNetworkOperator();
        if (!TextUtils.isEmpty(networkOperator)) {
            str = networkOperator.substring(0, 3);
            str2 = networkOperator.substring(3);
        } else {
            str = "";
            str2 = str;
        }
        List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
        ArrayList arrayList = new ArrayList();
        if (allCellInfo != null) {
            com.transsion.athena.aatnhe.athena athena = null;
            for (CellInfo next : allCellInfo) {
                if (next instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) next;
                    CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
                    int asuLevel = cellInfoGsm.getCellSignalStrength().getAsuLevel();
                    if (cellIdentity.getCid() > 0 && cellIdentity.getLac() > 0 && asuLevel != 99) {
                        if (cellIdentity.getMcc() == Integer.MAX_VALUE || cellIdentity.getMnc() == Integer.MAX_VALUE) {
                            athena = new com.transsion.athena.aatnhe.athena(str, str2, cellIdentity.getCid(), cellIdentity.getLac(), asuLevel, next.isRegistered());
                        } else {
                            athena = new com.transsion.athena.aatnhe.athena(anehat.a(cellIdentity.getMcc()), anehat.a(cellIdentity.getMnc()), cellIdentity.getCid(), cellIdentity.getLac(), asuLevel, next.isRegistered());
                        }
                    }
                } else if (next instanceof CellInfoWcdma) {
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) next;
                    CellIdentityWcdma cellIdentity2 = cellInfoWcdma.getCellIdentity();
                    int asuLevel2 = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
                    if (cellIdentity2.getCid() > 0 && cellIdentity2.getLac() > 0 && asuLevel2 != 99) {
                        if (cellIdentity2.getMcc() == Integer.MAX_VALUE || cellIdentity2.getMnc() == Integer.MAX_VALUE) {
                            athena = new com.transsion.athena.aatnhe.athena(str, str2, cellIdentity2.getCid(), cellIdentity2.getLac(), asuLevel2, next.isRegistered());
                        } else {
                            athena = new com.transsion.athena.aatnhe.athena(anehat.a(cellIdentity2.getMcc()), anehat.a(cellIdentity2.getMnc()), cellIdentity2.getCid(), cellIdentity2.getLac(), asuLevel2, next.isRegistered());
                        }
                    }
                } else if (next instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) next;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    int asuLevel3 = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    if (cellIdentity3.getCi() > 0 && cellIdentity3.getTac() > 0 && asuLevel3 != 99) {
                        if (cellIdentity3.getMcc() == Integer.MAX_VALUE || cellIdentity3.getMnc() == Integer.MAX_VALUE) {
                            athena = new com.transsion.athena.aatnhe.athena(str, str2, cellIdentity3.getCi(), cellIdentity3.getTac(), asuLevel3, next.isRegistered());
                        } else {
                            athena = new com.transsion.athena.aatnhe.athena(anehat.a(cellIdentity3.getMcc()), anehat.a(cellIdentity3.getMnc()), cellIdentity3.getCi(), cellIdentity3.getTac(), asuLevel3, next.isRegistered());
                        }
                    }
                }
                if (athena != null && !arrayList.contains(athena)) {
                    arrayList.add(athena);
                }
                if (arrayList.size() == 10) {
                    break;
                }
            }
        }
        Collections.sort(arrayList, new enatha());
        return arrayList;
    }

    /* compiled from: source */
    private static final class enatha implements IInterface {

        /* renamed from: a  reason: collision with root package name */
        private IBinder f52110a;

        enatha(IBinder iBinder) {
            this.f52110a = iBinder;
        }

        public String a() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f52110a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public IBinder asBinder() {
            return this.f52110a;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(z10 ? 1 : 0);
                boolean z11 = false;
                this.f52110a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() != 0) {
                    z11 = true;
                }
                return z11;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public static void b(Activity activity) {
        f52106b = new WeakReference<>(activity);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v12, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v13, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v14, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: java.nio.channels.FileLock} */
    /* JADX WARNING: type inference failed for: r7v1, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARNING: type inference failed for: r7v2 */
    /* JADX WARNING: type inference failed for: r7v3, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARNING: type inference failed for: r7v5 */
    /* JADX WARNING: type inference failed for: r7v7 */
    /* JADX WARNING: type inference failed for: r7v10 */
    /* JADX WARNING: Can't wrap try/catch for region: R(12:7|8|9|10|11|12|(2:14|15)|16|17|18|19|20) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0080 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0083 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a2 A[SYNTHETIC, Splitter:B:35:0x00a2] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a7 A[SYNTHETIC, Splitter:B:39:0x00a7] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ac A[SYNTHETIC, Splitter:B:43:0x00ac] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00b4 A[SYNTHETIC, Splitter:B:50:0x00b4] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00b9 A[SYNTHETIC, Splitter:B:54:0x00b9] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00be A[SYNTHETIC, Splitter:B:58:0x00be] */
    /* JADX WARNING: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(android.content.Context r6, java.io.File r7) {
        /*
            if (r7 != 0) goto L_0x0004
            r6 = 1
            return r6
        L_0x0004:
            java.lang.String r0 = r7.getParent()
            java.io.File r6 = r6.getFilesDir()
            java.lang.String r6 = r6.getPath()
            boolean r6 = r0.contains(r6)
            if (r6 == 0) goto L_0x003f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = r7.getParent()
            r6.append(r0)
            java.lang.String r0 = java.io.File.separator
            r6.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            r7.renameTo(r0)
            boolean r6 = r0.delete()
            return r6
        L_0x003f:
            r6 = 0
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile     // Catch:{ Exception -> 0x00b0, all -> 0x009c }
            java.lang.String r1 = r7.getPath()     // Catch:{ Exception -> 0x00b0, all -> 0x009c }
            java.lang.String r2 = "rw"
            r0.<init>(r1, r2)     // Catch:{ Exception -> 0x00b0, all -> 0x009c }
            java.nio.channels.FileChannel r1 = r0.getChannel()     // Catch:{ Exception -> 0x0097, all -> 0x0090 }
            java.nio.channels.FileLock r6 = r1.lock()     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            r2.<init>()     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            java.lang.String r3 = r7.getParent()     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            r2.append(r3)     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            java.lang.String r3 = java.io.File.separator     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            r2.append(r3)     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            r2.append(r3)     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            r3.<init>(r2)     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            r7.renameTo(r3)     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            boolean r7 = r3.delete()     // Catch:{ Exception -> 0x008d, all -> 0x0087 }
            if (r6 == 0) goto L_0x0080
            r6.release()     // Catch:{ IOException -> 0x0080 }
        L_0x0080:
            r1.close()     // Catch:{ IOException -> 0x0083 }
        L_0x0083:
            r0.close()     // Catch:{ IOException -> 0x0086 }
        L_0x0086:
            return r7
        L_0x0087:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r1
            r1 = r5
            goto L_0x0093
        L_0x008d:
            r7 = r6
            r6 = r1
            goto L_0x0098
        L_0x0090:
            r7 = move-exception
            r1 = r7
            r7 = r6
        L_0x0093:
            r5 = r7
            r7 = r6
            r6 = r5
            goto L_0x00a0
        L_0x0097:
            r7 = r6
        L_0x0098:
            r5 = r7
            r7 = r6
            r6 = r5
            goto L_0x00b2
        L_0x009c:
            r7 = move-exception
            r1 = r7
            r7 = r6
            r0 = r7
        L_0x00a0:
            if (r6 == 0) goto L_0x00a5
            r6.release()     // Catch:{ IOException -> 0x00a5 }
        L_0x00a5:
            if (r7 == 0) goto L_0x00aa
            r7.close()     // Catch:{ IOException -> 0x00aa }
        L_0x00aa:
            if (r0 == 0) goto L_0x00af
            r0.close()     // Catch:{ IOException -> 0x00af }
        L_0x00af:
            throw r1
        L_0x00b0:
            r7 = r6
            r0 = r7
        L_0x00b2:
            if (r6 == 0) goto L_0x00b7
            r6.release()     // Catch:{ IOException -> 0x00b7 }
        L_0x00b7:
            if (r7 == 0) goto L_0x00bc
            r7.close()     // Catch:{ IOException -> 0x00bc }
        L_0x00bc:
            if (r0 == 0) goto L_0x00c1
            r0.close()     // Catch:{ IOException -> 0x00c1 }
        L_0x00c1:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.taaneh.athena.b(android.content.Context, java.io.File):boolean");
    }

    private static void a(StringBuilder sb2, int i11) {
        String num = Integer.toString(i11);
        for (int i12 = 0; i12 < 2 - num.length(); i12++) {
            sb2.append('0');
        }
        sb2.append(num);
    }

    /* compiled from: source */
    private static final class anehat implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        boolean f52108a;

        /* renamed from: b  reason: collision with root package name */
        private final LinkedBlockingQueue<IBinder> f52109b;

        private anehat() {
            this.f52108a = false;
            this.f52109b = new LinkedBlockingQueue<>(1);
        }

        public IBinder a() throws InterruptedException {
            if (!this.f52108a) {
                this.f52108a = true;
                return this.f52109b.poll(10, TimeUnit.SECONDS);
            }
            throw new IllegalStateException();
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (this.f52109b.isEmpty()) {
                    this.f52109b.put(iBinder);
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
                Thread.currentThread().interrupt();
            }
        }

        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static void a() {
        WeakReference<Activity> weakReference = f52106b;
        if (weakReference != null) {
            weakReference.clear();
            f52106b = null;
        }
    }

    public static void a(Context context, String str) {
        File file = new File(str);
        a(context, file);
        if (!file.isDirectory()) {
            return;
        }
        if (file.listFiles() == null || file.listFiles().length == 0) {
            file.delete();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0055, code lost:
        if (android.text.TextUtils.isEmpty(r1) == false) goto L_0x0059;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a(android.app.Activity r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L_0x00bb
            android.content.Intent r1 = r7.getIntent()
            if (r1 != 0) goto L_0x000b
            goto L_0x00bb
        L_0x000b:
            java.lang.String r2 = "Athena_push_call"
            boolean r1 = r1.getBooleanExtra(r2, r0)
            if (r1 == 0) goto L_0x0015
            r7 = 3
            return r7
        L_0x0015:
            java.lang.String r1 = r7.getCallingPackage()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r3 = 0
            java.lang.String r4 = ""
            if (r2 != 0) goto L_0x0023
            goto L_0x0059
        L_0x0023:
            android.content.Intent r1 = r7.getIntent()
            if (r1 != 0) goto L_0x002b
            r2 = r3
            goto L_0x004b
        L_0x002b:
            java.lang.String r2 = "android.intent.extra.REFERRER"
            android.os.Parcelable r2 = r1.getParcelableExtra(r2)
            android.net.Uri r2 = (android.net.Uri) r2
            if (r2 == 0) goto L_0x0036
            goto L_0x004b
        L_0x0036:
            java.lang.String r2 = "android.intent.extra.REFERRER_NAME"
            java.lang.String r1 = r1.getStringExtra(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x0047
            android.net.Uri r2 = android.net.Uri.parse(r1)
            goto L_0x004b
        L_0x0047:
            android.net.Uri r2 = r7.getReferrer()
        L_0x004b:
            if (r2 == 0) goto L_0x0058
            java.lang.String r1 = r2.getHost()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r1 = r4
        L_0x0059:
            java.lang.String r2 = r7.getPackageName()
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            r6 = 1
            if (r5 != 0) goto L_0x00ba
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00ba
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r5 = "android.intent.action.MAIN"
            r2.<init>(r5)
            java.lang.String r5 = "android.intent.category.HOME"
            r2.addCategory(r5)
            android.content.pm.PackageManager r5 = r7.getPackageManager()
            if (r5 != 0) goto L_0x007d
            goto L_0x00a4
        L_0x007d:
            android.content.pm.ResolveInfo r3 = r5.resolveActivity(r2, r0)     // Catch:{ Exception -> 0x0082 }
            goto L_0x008a
        L_0x0082:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.transsion.athena.taaneh.aethna.b(r0)
        L_0x008a:
            if (r3 != 0) goto L_0x008d
            goto L_0x00a4
        L_0x008d:
            android.content.pm.ActivityInfo r0 = r3.activityInfo
            if (r0 != 0) goto L_0x0092
            goto L_0x00a4
        L_0x0092:
            java.lang.String r0 = r0.packageName
            java.lang.String r2 = "android"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x009d
            goto L_0x00a4
        L_0x009d:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L_0x00a4
            r4 = r0
        L_0x00a4:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r2 = 2
            if (r0 != 0) goto L_0x00b3
            boolean r7 = r1.equals(r4)
            if (r7 != 0) goto L_0x00b2
            return r2
        L_0x00b2:
            return r6
        L_0x00b3:
            boolean r7 = b((android.content.Context) r7, (java.lang.String) r1)
            if (r7 != 0) goto L_0x00ba
            return r2
        L_0x00ba:
            return r6
        L_0x00bb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.taaneh.athena.a(android.app.Activity):int");
    }

    @SuppressLint({"HardwareIds"})
    public static String b(Context context) {
        String str;
        if (!TextUtils.isEmpty(f52105a)) {
            return f52105a;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (!TextUtils.isEmpty(string)) {
                String trim = string.trim();
                if (TextUtils.isEmpty(trim)) {
                    str = "";
                } else {
                    str = c.a(trim);
                }
                f52105a = str;
                return str;
            }
        } catch (Exception e11) {
            aethna.b(e11.getMessage());
        }
        return "";
    }

    private static boolean b(Context context, String str) {
        PackageManager packageManager;
        List<ResolveInfo> list;
        if (TextUtils.isEmpty(str) || (packageManager = context.getPackageManager()) == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        try {
            list = packageManager.queryIntentActivities(intent, 65536);
        } catch (Exception e11) {
            aethna.b(e11.getMessage());
            list = null;
        }
        if (list == null) {
            return false;
        }
        for (ResolveInfo resolveInfo : list) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (activityInfo != null && str.equals(activityInfo.packageName)) {
                return true;
            }
        }
        return false;
    }

    public static String b(Context context, int i11) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
            Class<?> cls = telephonyManager.getClass();
            String str = (String) cls.getMethod("getSubscriberId", new Class[]{Integer.TYPE}).invoke(telephonyManager, new Object[]{Integer.valueOf(i11)});
            if (!TextUtils.isEmpty(str)) {
                return c.a(str);
            }
            return "";
        } catch (Exception e11) {
            aethna.b(e11.getMessage());
            return "";
        }
    }

    private static void a(Context context, File file) {
        if (file.exists() && file.isDirectory() && file.listFiles() != null) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    b(context, file2);
                } else if (file2.isDirectory()) {
                    a(context, file2);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(android.content.Context r6, int r7) {
        /*
            r0 = 0
            r1 = 1
            android.content.Context r6 = r6.getApplicationContext()     // Catch:{ Exception -> 0x005a }
            java.lang.String r2 = "phone"
            java.lang.Object r6 = r6.getSystemService(r2)     // Catch:{ Exception -> 0x005a }
            android.telephony.TelephonyManager r6 = (android.telephony.TelephonyManager) r6     // Catch:{ Exception -> 0x005a }
            java.lang.Class r2 = r6.getClass()     // Catch:{ Exception -> 0x005a }
            java.lang.String r3 = "getImei"
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x005a }
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x005a }
            r5[r0] = r4     // Catch:{ Exception -> 0x005a }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r5)     // Catch:{ Exception -> 0x005a }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x005a }
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x005a }
            r5[r0] = r3     // Catch:{ Exception -> 0x005a }
            java.lang.Object r2 = r2.invoke(r6, r5)     // Catch:{ Exception -> 0x005a }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x005a }
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x005a }
            if (r3 == 0) goto L_0x004f
            java.lang.Class r2 = r6.getClass()     // Catch:{ Exception -> 0x005a }
            java.lang.String r3 = "getDeviceId"
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x005a }
            r5[r0] = r4     // Catch:{ Exception -> 0x005a }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r5)     // Catch:{ Exception -> 0x005a }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x005a }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x005a }
            r1[r0] = r7     // Catch:{ Exception -> 0x005a }
            java.lang.Object r6 = r2.invoke(r6, r1)     // Catch:{ Exception -> 0x005a }
            r2 = r6
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x005a }
        L_0x004f:
            boolean r6 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x005a }
            if (r6 != 0) goto L_0x005a
            java.lang.String r6 = com.transsion.core.utils.c.a(r2)     // Catch:{ Exception -> 0x005a }
            return r6
        L_0x005a:
            java.lang.String r6 = ""
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.taaneh.athena.a(android.content.Context, int):java.lang.String");
    }

    public static List<File> a(String str) {
        List<File> a11 = a(str, new ArrayList(), (String) null);
        if (a11 != null && a11.size() > 0) {
            try {
                Collections.sort(a11, new anateh());
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return a11;
    }

    public static List<File> a(String str, long j11) {
        List<File> a11 = a(str, new ArrayList(), String.valueOf(j11));
        if (a11 != null && a11.size() > 0) {
            Collections.sort(a11, new ehanat());
        }
        return a11;
    }

    static List<File> a(String str, List<File> list, String str2) {
        File[] listFiles;
        if (str == null) {
            return list;
        }
        File file = new File(str);
        if (!file.isDirectory() || (listFiles = file.listFiles()) == null) {
            return list;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                a(file2.getAbsolutePath(), list, str2);
            } else if (str2 == null) {
                list.add(file2);
            } else if (file2.getName().contains(str2)) {
                list.add(file2);
            }
        }
        return list;
    }
}
