/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.telephony.CellIdentity;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.l.o;
import com.transsion.api.gateway.utils.a;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.anateh;
import com.transsion.athena.taaneh.anehat;
import com.transsion.athena.taaneh.athena$aethna;
import com.transsion.athena.taaneh.athena$anehat;
import com.transsion.athena.taaneh.athena$enatha;
import com.transsion.athena.taaneh.ehanat;
import com.transsion.core.utils.c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;

public class athena {
    private static String a;
    private static WeakReference b;

    public static int a(Activity activity) {
        Object object;
        boolean bl = false;
        Object object2 = null;
        if (activity != null && (object = activity.getIntent()) != null) {
            Object object3 = "Athena_push_call";
            boolean bl2 = ((Intent)object).getBooleanExtra((String)object3, false);
            if (bl2) {
                return 3;
            }
            object = activity.getCallingPackage();
            int n8 = TextUtils.isEmpty((CharSequence)object);
            ResolveInfo resolveInfo = null;
            Object object4 = "";
            if (n8 != 0) {
                object = activity.getIntent();
                if (object == null) {
                    n8 = 0;
                    object3 = null;
                } else {
                    object3 = (Uri)((Intent)object).getParcelableExtra("android.intent.extra.REFERRER");
                    if (object3 == null) {
                        object3 = "android.intent.extra.REFERRER_NAME";
                        n8 = TextUtils.isEmpty((CharSequence)(object = ((Intent)object).getStringExtra((String)object3)));
                        object3 = n8 == 0 ? Uri.parse((String)object) : activity.getReferrer();
                    }
                }
                if (object3 == null || (n8 = TextUtils.isEmpty((CharSequence)(object = ((Uri)object3).getHost()))) != 0) {
                    object = object4;
                }
            }
            object3 = ((Context)activity).getPackageName();
            boolean bl3 = TextUtils.isEmpty((CharSequence)object);
            int n9 = 1;
            if (!bl3 && (n8 = ((String)object).equals(object3)) == 0) {
                object3 = new Intent("android.intent.action.MAIN");
                ((Intent)object3).addCategory("android.intent.category.HOME");
                PackageManager packageManager = ((Context)activity).getPackageManager();
                if (packageManager != null) {
                    try {
                        resolveInfo = packageManager.resolveActivity((Intent)object3, 0);
                    }
                    catch (Exception exception) {
                        object2 = exception.getMessage();
                        aethna.b((String)object2);
                    }
                    if (resolveInfo != null && (object2 = resolveInfo.activityInfo) != null && (n8 = (int)(((String)(object3 = "android")).equals(object2 = ((ActivityInfo)object2).packageName) ? 1 : 0)) == 0 && (n8 = (int)(TextUtils.isEmpty((CharSequence)object2) ? 1 : 0)) == 0) {
                        object4 = object2;
                    }
                }
                bl = TextUtils.isEmpty((CharSequence)object4);
                n8 = 2;
                if (!bl) {
                    boolean bl4 = ((String)object).equals(object4);
                    if (!bl4) {
                        return n8;
                    }
                    return n9;
                }
                boolean bl5 = athena.b((Context)activity, (String)object);
                if (!bl5) {
                    return n8;
                }
            }
            return n9;
        }
        return 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static athena$aethna a(Context object) {
        block8: {
            Object object2;
            Object object3 = Looper.myLooper();
            if (object3 == (object2 = Looper.getMainLooper())) {
                object = new IllegalStateException("Cannot be called from the main thread");
                throw object;
            }
            ((Context)object).getPackageManager().getPackageInfo("com.android.vending", 0);
            object3 = new athena$anehat();
            object2 = new Intent("com.google.android.gms.ads.identifier.service.START");
            String string2 = "com.google.android.gms";
            ((Intent)object2).setPackage(string2);
            boolean bl = true;
            boolean bl2 = ((Context)object).bindService((Intent)object2, (ServiceConnection)object3, bl ? 1 : 0);
            if (bl2) {
                Throwable throwable2;
                block7: {
                    try {
                        object2 = ((athena$anehat)object3).a();
                        if (object2 != null) {
                            athena$enatha athena$enatha = new athena$enatha((IBinder)object2);
                            String string3 = athena$enatha.a();
                            bl = athena$enatha.a(bl);
                            object2 = new athena$aethna(string3, bl);
                            ((Context)object).unbindService((ServiceConnection)object3);
                            return object2;
                        }
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    ((Context)object).unbindService((ServiceConnection)object3);
                    break block8;
                }
                ((Context)object).unbindService((ServiceConnection)object3);
                throw throwable2;
            }
        }
        object = new IOException("Google Play connection failed");
        throw object;
    }

    public static String a(Context object, int n8) {
        block27: {
            Object object2;
            block26: {
                int n9 = 1;
                try {
                    object = ((Context)object).getApplicationContext();
                    object2 = "phone";
                }
                catch (Exception exception) {}
                object = ((Context)object).getSystemService((String)object2);
                object = (TelephonyManager)object;
                object2 = object.getClass();
                Object object3 = "getImei";
                Class<Integer> clazz = Integer.TYPE;
                Object[] objectArray = new Class[n9];
                objectArray[0] = clazz;
                object2 = ((Class)object2).getMethod((String)object3, (Class<?>[])objectArray);
                object3 = n8;
                objectArray = new Object[n9];
                objectArray[0] = object3;
                object2 = ((Method)object2).invoke(object, objectArray);
                object2 = (String)object2;
                boolean bl = TextUtils.isEmpty((CharSequence)object2);
                if (!bl) break block26;
                object2 = object.getClass();
                object3 = "getDeviceId";
                objectArray = new Class[n9];
                objectArray[0] = clazz;
                object2 = ((Class)object2).getMethod((String)object3, (Class<?>[])objectArray);
                Integer n10 = n8;
                Object[] objectArray2 = new Object[n9];
                objectArray2[0] = n10;
                object2 = object = ((Method)object2).invoke(object, objectArray2);
                object2 = (String)object;
            }
            boolean bl = TextUtils.isEmpty((CharSequence)object2);
            if (bl) break block27;
            return c.a(object2);
        }
        return "";
    }

    public static List a(String object) {
        int n8;
        Object object2 = new ArrayList();
        if ((object = athena.a((String)object, object2, null)) != null && (n8 = object.size()) > 0) {
            object2 = new anateh();
            try {
                Collections.sort(object, object2);
            }
            catch (Exception exception) {
                object2 = Log.getStackTraceString(exception);
                aethna.b((String)object2);
            }
        }
        return object;
    }

    public static List a(String object, long l8) {
        int n8;
        ArrayList arrayList = new ArrayList();
        Object object2 = String.valueOf(l8);
        if ((object = athena.a((String)object, arrayList, (String)object2)) != null && (n8 = object.size()) > 0) {
            object2 = new ehanat();
            Collections.sort(object, object2);
        }
        return object;
    }

    static List a(String fileArray, List list2, String string2) {
        if (fileArray == null) {
            return list2;
        }
        File file = new File((String)fileArray);
        boolean bl = file.isDirectory();
        if (bl) {
            fileArray = file.listFiles();
            if (fileArray == null) {
                return list2;
            }
            for (File file2 : fileArray) {
                boolean bl2 = file2.isDirectory();
                if (bl2) {
                    String string3 = file2.getAbsolutePath();
                    athena.a(string3, list2, string2);
                    continue;
                }
                if (string2 == null) {
                    list2.add(file2);
                    continue;
                }
                String string4 = file2.getName();
                bl2 = string4.contains(string2);
                if (!bl2) continue;
                list2.add(file2);
            }
        }
        return list2;
    }

    public static void a() {
        WeakReference weakReference = b;
        if (weakReference != null) {
            weakReference.clear();
            weakReference = null;
            b = null;
        }
    }

    private static void a(Context context, File fileArray) {
        File[] fileArray2;
        int n8 = fileArray.exists();
        if (n8 != 0 && (n8 = fileArray.isDirectory()) != 0 && (fileArray2 = fileArray.listFiles()) != null) {
            for (File file : fileArray.listFiles()) {
                boolean bl = file.isFile();
                if (bl) {
                    athena.b(context, file);
                    continue;
                }
                bl = file.isDirectory();
                if (!bl) continue;
                athena.a(context, file);
            }
        }
    }

    public static void a(Context fileArray, String string2) {
        File file = new File(string2);
        athena.a((Context)fileArray, file);
        int n8 = file.isDirectory();
        if (n8 != 0 && ((fileArray = file.listFiles()) == null || (n8 = (fileArray = file.listFiles()).length) == 0)) {
            file.delete();
        }
    }

    private static void a(StringBuilder stringBuilder, int n8) {
        String string2 = Integer.toString(n8);
        int n9 = 0;
        while (true) {
            int n10 = string2.length();
            if (n9 >= (n10 = 2 - n10)) break;
            n10 = 48;
            stringBuilder.append((char)n10);
            ++n9;
        }
        stringBuilder.append(string2);
    }

    public static String b() {
        char c9;
        int n8;
        block14: {
            block13: {
                TimeZone timeZone;
                try {
                    timeZone = TimeZone.getDefault();
                }
                catch (Throwable throwable) {
                    aethna.b(Log.getStackTraceString(throwable));
                    return "";
                }
                n8 = timeZone.getRawOffset();
                c9 = '\uea60';
                if ((n8 /= c9) >= 0) break block13;
                n8 = -n8;
                c9 = '-';
                break block14;
            }
            c9 = '+';
        }
        int n9 = 9;
        StringBuilder stringBuilder = new StringBuilder(n9);
        String string2 = "GMT";
        stringBuilder.append(string2);
        stringBuilder.append(c9);
        c9 = n8 / 60;
        athena.a(stringBuilder, (int)c9);
        c9 = ':';
        stringBuilder.append(c9);
        n8 %= 60;
        athena.a(stringBuilder, n8);
        return stringBuilder.toString();
    }

    public static String b(Context object) {
        String string2;
        block9: {
            block11: {
                block10: {
                    string2 = "";
                    String string3 = a;
                    boolean bl = TextUtils.isEmpty(string3);
                    if (!bl) {
                        return a;
                    }
                    object = ((Context)object).getContentResolver();
                    string3 = "android_id";
                    object = Settings.Secure.getString((ContentResolver)object, string3);
                    bl = TextUtils.isEmpty((CharSequence)object);
                    if (bl) break block9;
                    object = ((String)object).trim();
                    bl = TextUtils.isEmpty((CharSequence)object);
                    if (!bl) break block10;
                    object = string2;
                    break block11;
                }
                object = c.a((String)object);
            }
            try {
                a = object;
                return object;
            }
            catch (Exception exception) {
                object = exception.getMessage();
                aethna.b((String)object);
            }
        }
        return string2;
    }

    public static String b(Context object, int n8) {
        block16: {
            int n9 = 1;
            object = ((Context)object).getApplicationContext();
            Object object2 = "phone";
            object = ((Context)object).getSystemService((String)object2);
            object = (TelephonyManager)object;
            object2 = object.getClass();
            String string2 = "getSubscriberId";
            Class[] classArray = new Class[n9];
            Class<Integer> clazz = Integer.TYPE;
            classArray[0] = clazz;
            object2 = ((Class)object2).getMethod(string2, classArray);
            Integer n10 = n8;
            Object[] objectArray = new Object[n9];
            objectArray[0] = n10;
            object = ((Method)object2).invoke(object, objectArray);
            object = (String)object;
            n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
            if (n8 != 0) break block16;
            try {
                return c.a((String)object);
            }
            catch (Exception exception) {
                object = exception.getMessage();
                aethna.b((String)object);
            }
        }
        return "";
    }

    public static void b(Activity activity) {
        WeakReference<Activity> weakReference;
        b = weakReference = new WeakReference<Activity>(activity);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Context object, File object2) {
        Object object3;
        block35: {
            Object object4;
            block34: {
                boolean bl;
                block31: {
                    block37: {
                        block36: {
                            block33: {
                                block32: {
                                    if (object2 == null) {
                                        return true;
                                    }
                                    object3 = ((File)object2).getParent();
                                    boolean bl2 = ((String)object3).contains((CharSequence)(object = ((Context)object).getFilesDir().getPath()));
                                    if (bl2) {
                                        object = new StringBuilder();
                                        object3 = ((File)object2).getParent();
                                        ((StringBuilder)object).append((String)object3);
                                        object3 = File.separator;
                                        ((StringBuilder)object).append((String)object3);
                                        long l8 = System.currentTimeMillis();
                                        ((StringBuilder)object).append(l8);
                                        object = ((StringBuilder)object).toString();
                                        object3 = new File((String)object);
                                        ((File)object2).renameTo((File)object3);
                                        return ((File)object3).delete();
                                    }
                                    bl2 = false;
                                    object = null;
                                    object4 = ((File)object2).getPath();
                                    CharSequence charSequence = "rw";
                                    object3 = new RandomAccessFile((String)object4, (String)charSequence);
                                    object4 = ((RandomAccessFile)object3).getChannel();
                                    object = ((FileChannel)object4).lock();
                                    charSequence = new StringBuilder();
                                    Object object5 = ((File)object2).getParent();
                                    ((StringBuilder)charSequence).append((String)object5);
                                    object5 = File.separator;
                                    ((StringBuilder)charSequence).append((String)object5);
                                    long l9 = System.currentTimeMillis();
                                    ((StringBuilder)charSequence).append(l9);
                                    charSequence = ((StringBuilder)charSequence).toString();
                                    object5 = new File((String)charSequence);
                                    ((File)object2).renameTo((File)object5);
                                    bl = ((File)object5).delete();
                                    if (object == null) break block31;
                                    try {
                                        ((FileLock)object).release();
                                        break block31;
                                    }
                                    catch (IOException iOException) {}
                                    catch (Throwable throwable) {
                                        object2 = object;
                                        object = object4;
                                        object4 = throwable;
                                        break block32;
                                    }
                                    catch (Exception exception) {
                                        object2 = object;
                                        object = object4;
                                        break block33;
                                    }
                                    catch (Throwable throwable) {
                                        boolean bl3 = false;
                                        object2 = null;
                                    }
                                }
                                Object object6 = object2;
                                object2 = object;
                                object = object6;
                                break block36;
                                catch (Exception exception) {
                                    boolean bl4 = false;
                                    object2 = null;
                                }
                            }
                            Object object7 = object2;
                            object2 = object;
                            object = object7;
                            break block37;
                            catch (Throwable throwable) {
                                boolean bl5 = false;
                                object2 = null;
                                object3 = null;
                            }
                        }
                        if (object == null) break block34;
                        try {
                            ((FileLock)object).release();
                            break block34;
                        }
                        catch (IOException iOException) {}
                        catch (Exception exception) {
                            boolean bl6 = false;
                            object2 = null;
                            object3 = null;
                        }
                    }
                    if (object == null) break block35;
                    try {
                        ((FileLock)object).release();
                        break block35;
                    }
                    catch (IOException iOException) {}
                }
                try {
                    ((AbstractInterruptibleChannel)object4).close();
                }
                catch (IOException iOException) {}
                try {
                    ((RandomAccessFile)object3).close();
                    return bl;
                }
                catch (IOException iOException) {
                    return bl;
                }
            }
            if (object2 != null) {
                try {
                    ((AbstractInterruptibleChannel)object2).close();
                }
                catch (IOException iOException) {}
            }
            if (object3 == null) throw object4;
            try {
                ((RandomAccessFile)object3).close();
            }
            catch (IOException iOException) {
                throw object4;
            }
            throw object4;
        }
        if (object2 != null) {
            try {
                ((AbstractInterruptibleChannel)object2).close();
            }
            catch (IOException iOException) {}
        }
        if (object3 == null) return false;
        try {
            ((RandomAccessFile)object3).close();
            return false;
        }
        catch (IOException iOException) {
            return false;
        }
    }

    private static boolean b(Context object, String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        boolean bl2 = false;
        if (!bl && (object = ((Context)object).getPackageManager()) != null) {
            Object object2 = new Intent("android.intent.action.MAIN");
            String string3 = "android.intent.category.HOME";
            ((Intent)object2).addCategory(string3);
            int n8 = 65536;
            try {
                object = ((PackageManager)object).queryIntentActivities((Intent)object2, n8);
            }
            catch (Exception exception) {
                aethna.b(exception.getMessage());
                object = null;
            }
            if (object != null) {
                object = object.iterator();
                while (bl = object.hasNext()) {
                    object2 = ((ResolveInfo)object.next()).activityInfo;
                    if (object2 == null || !(bl = string2.equals(object2 = ((ActivityInfo)object2).packageName))) continue;
                    bl2 = true;
                    break;
                }
            }
        }
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String c() {
        Object object;
        String string2;
        boolean bl;
        block6: {
            Exception exception3;
            block7: {
                Class<String> clazz;
                Object object2;
                bl = false;
                Object object3 = null;
                int n8 = 1;
                int n9 = Build.VERSION.SDK_INT;
                int n10 = 26;
                string2 = "";
                if (n9 >= n10) {
                    try {
                        object = com.transsion.api.gateway.utils.a.a();
                    }
                    catch (Exception exception2) {
                        object = string2;
                    }
                } else {
                    object = Build.SERIAL;
                }
                try {
                    n10 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
                    if (n10 == 0 && (n10 = (int)(((String)(object2 = "unknown")).equals(object) ? 1 : 0)) == 0) break block6;
                }
                catch (Exception exception3) {
                    break block7;
                }
                object2 = "android.os.SystemProperties";
                object2 = Class.forName((String)object2);
                Object object4 = "get";
                Object object5 = new Class[n8];
                object5[0] = clazz = String.class;
                object4 = ((Class)object2).getMethod((String)object4, (Class<?>)object5);
                Object[] objectArray = new Object[n8];
                objectArray[0] = object5 = "ro.serialno";
                object3 = ((Method)object4).invoke(object2, objectArray);
                object = object3 = (String)object3;
                break block6;
            }
            String string3 = exception3.getMessage();
            aethna.b(string3);
        }
        if (!(bl = TextUtils.isEmpty((CharSequence)object))) return c.a((String)object);
        return string2;
    }

    public static List c(Context context) {
        String string2;
        int n8;
        Object object = (TelephonyManager)context.getApplicationContext().getSystemService("phone");
        String string3 = ((TelephonyManager)object).getNetworkOperator();
        boolean bl = TextUtils.isEmpty(string3);
        if (!bl) {
            bl = false;
            n8 = 3;
            string2 = string3.substring(0, n8);
            string3 = string3.substring(n8);
        } else {
            string3 = string2 = "";
        }
        object = ((TelephonyManager)object).getAllCellInfo();
        ArrayList<com.transsion.athena.aatnhe.athena> arrayList = new ArrayList<com.transsion.athena.aatnhe.athena>();
        if (object != null) {
            int n9;
            object = object.iterator();
            n8 = 0;
            com.transsion.athena.aatnhe.athena athena2 = null;
            while ((n9 = object.hasNext()) != 0) {
                int n10;
                boolean bl2;
                com.transsion.athena.aatnhe.athena athena3;
                boolean bl3;
                int n11;
                int n12;
                String string4;
                String string5;
                int n13;
                CellIdentity cellIdentity;
                Object object2;
                Object object3 = (CellInfo)object.next();
                int n14 = object3 instanceof CellInfoGsm;
                int n15 = 99;
                int n16 = -1 >>> 1;
                if (n14 != 0) {
                    object2 = object3;
                    object2 = (CellInfoGsm)object3;
                    cellIdentity = ((CellInfoGsm)object2).getCellIdentity();
                    object2 = ((CellInfoGsm)object2).getCellSignalStrength();
                    n13 = ((CellSignalStrengthGsm)object2).getAsuLevel();
                    n14 = ((CellIdentityGsm)cellIdentity).getCid();
                    if (n14 > 0 && (n14 = ((CellIdentityGsm)cellIdentity).getLac()) > 0 && n13 != n15) {
                        n8 = ((CellIdentityGsm)cellIdentity).getMcc();
                        if (n8 != n16 && (n8 = ((CellIdentityGsm)cellIdentity).getMnc()) != n16) {
                            string5 = anehat.a(((CellIdentityGsm)cellIdentity).getMcc());
                            n14 = ((CellIdentityGsm)cellIdentity).getMnc();
                            string4 = anehat.a(n14);
                            n12 = ((CellIdentityGsm)cellIdentity).getCid();
                            n11 = ((CellIdentityGsm)cellIdentity).getLac();
                            bl3 = ((CellInfo)object3).isRegistered();
                            athena3 = athena2;
                            athena2 = new com.transsion.athena.aatnhe.athena(string5, string4, n12, n11, n13, bl3);
                        } else {
                            n15 = ((CellIdentityGsm)cellIdentity).getCid();
                            n16 = ((CellIdentityGsm)cellIdentity).getLac();
                            bl2 = ((CellInfo)object3).isRegistered();
                            athena2 = athena3;
                            object3 = string2;
                            object2 = string3;
                            n10 = n13;
                            n13 = bl2 ? 1 : 0;
                            athena3 = new com.transsion.athena.aatnhe.athena(string2, string3, n15, n16, n10, bl2);
                        }
                    }
                } else {
                    n14 = object3 instanceof CellInfoWcdma;
                    if (n14 != 0) {
                        object2 = object3;
                        object2 = (CellInfoWcdma)object3;
                        cellIdentity = ((CellInfoWcdma)object2).getCellIdentity();
                        object2 = ((CellInfoWcdma)object2).getCellSignalStrength();
                        n13 = ((CellSignalStrengthWcdma)object2).getAsuLevel();
                        n14 = ((CellIdentityWcdma)cellIdentity).getCid();
                        if (n14 > 0 && (n14 = ((CellIdentityWcdma)cellIdentity).getLac()) > 0 && n13 != n15) {
                            n8 = ((CellIdentityWcdma)cellIdentity).getMcc();
                            if (n8 != n16 && (n8 = ((CellIdentityWcdma)cellIdentity).getMnc()) != n16) {
                                string5 = anehat.a(((CellIdentityWcdma)cellIdentity).getMcc());
                                n14 = ((CellIdentityWcdma)cellIdentity).getMnc();
                                string4 = anehat.a(n14);
                                n12 = ((CellIdentityWcdma)cellIdentity).getCid();
                                n11 = ((CellIdentityWcdma)cellIdentity).getLac();
                                bl3 = ((CellInfo)object3).isRegistered();
                                athena3 = athena2;
                                athena2 = new com.transsion.athena.aatnhe.athena(string5, string4, n12, n11, n13, bl3);
                            } else {
                                n15 = ((CellIdentityWcdma)cellIdentity).getCid();
                                n16 = ((CellIdentityWcdma)cellIdentity).getLac();
                                bl2 = ((CellInfo)object3).isRegistered();
                                athena2 = athena3;
                                object3 = string2;
                                object2 = string3;
                                n10 = n13;
                                n13 = bl2 ? 1 : 0;
                                athena3 = new com.transsion.athena.aatnhe.athena(string2, string3, n15, n16, n10, bl2);
                            }
                        }
                    } else {
                        n14 = object3 instanceof CellInfoLte;
                        if (n14 != 0) {
                            object2 = object3;
                            object2 = (CellInfoLte)object3;
                            cellIdentity = ((CellInfoLte)object2).getCellIdentity();
                            object2 = ((CellInfoLte)object2).getCellSignalStrength();
                            n13 = ((CellSignalStrengthLte)object2).getAsuLevel();
                            n14 = ((CellIdentityLte)cellIdentity).getCi();
                            if (n14 > 0 && (n14 = ((CellIdentityLte)cellIdentity).getTac()) > 0 && n13 != n15) {
                                n8 = ((CellIdentityLte)cellIdentity).getMcc();
                                if (n8 != n16 && (n8 = ((CellIdentityLte)cellIdentity).getMnc()) != n16) {
                                    string5 = anehat.a(((CellIdentityLte)cellIdentity).getMcc());
                                    n14 = ((CellIdentityLte)cellIdentity).getMnc();
                                    string4 = anehat.a(n14);
                                    n12 = ((CellIdentityLte)cellIdentity).getCi();
                                    n11 = ((CellIdentityLte)cellIdentity).getTac();
                                    bl3 = ((CellInfo)object3).isRegistered();
                                    athena3 = athena2;
                                    athena2 = new com.transsion.athena.aatnhe.athena(string5, string4, n12, n11, n13, bl3);
                                } else {
                                    n15 = ((CellIdentityLte)cellIdentity).getCi();
                                    n16 = ((CellIdentityLte)cellIdentity).getTac();
                                    bl2 = ((CellInfo)object3).isRegistered();
                                    athena2 = athena3;
                                    object3 = string2;
                                    object2 = string3;
                                    n10 = n13;
                                    n13 = bl2 ? 1 : 0;
                                    athena3 = new com.transsion.athena.aatnhe.athena(string2, string3, n15, n16, n10, bl2);
                                }
                            }
                        }
                    }
                }
                if (athena2 != null && (n9 = (int)(arrayList.contains(athena2) ? 1 : 0)) == 0) {
                    arrayList.add(athena2);
                }
                if ((n9 = arrayList.size()) != (n14 = 10)) continue;
            }
        }
        object = new Object();
        Collections.sort(arrayList, object);
        return arrayList;
    }

    public static Activity d() {
        WeakReference weakReference = b;
        if (weakReference != null && (weakReference = weakReference.get()) != null) {
            return (Activity)b.get();
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String d(Context object) {
        Exception exception3;
        Object object2;
        block12: {
            boolean bl;
            boolean bl2;
            List<ActivityManager.RunningAppProcessInfo> list2;
            block11: {
                block10: {
                    list2 = null;
                    bl2 = Build.VERSION.SDK_INT;
                    bl = 28 != 0;
                    if (bl2 >= bl && !(bl = (boolean)TextUtils.isEmpty((CharSequence)(object2 = o.a())))) {
                        return object2;
                    }
                    object2 = "activity";
                    try {
                        object = ((Context)object).getSystemService((String)object2);
                        object = (ActivityManager)object;
                        object = ((ActivityManager)object).getRunningAppProcesses();
                        if (object == null) break block10;
                        object = object.iterator();
                        while (bl2 = (boolean)object.hasNext()) {
                            object2 = object.next();
                            object2 = (ActivityManager.RunningAppProcessInfo)object2;
                            bl = ((ActivityManager.RunningAppProcessInfo)object2).pid;
                            int n8 = Process.myPid();
                            if (bl != n8) continue;
                            object = ((ActivityManager.RunningAppProcessInfo)object2).processName;
                            break block11;
                        }
                    }
                    catch (Exception exception2) {}
                }
                object = null;
            }
            try {
                bl2 = TextUtils.isEmpty((CharSequence)object);
                if (!bl2) return object;
                object = "android.app.ActivityThread";
                object2 = Application.class;
            }
            catch (Exception exception3) {}
            break block12;
            try {
                object2 = ((Class)object2).getClassLoader();
                bl = false;
                object = Class.forName(object, false, (ClassLoader)object2);
                object2 = "currentProcessName";
                object = ((Class)object).getDeclaredMethod((String)object2, null);
                bl2 = true;
                ((AccessibleObject)object).setAccessible(bl2);
                object = ((Method)object).invoke(null, null);
            }
            catch (Throwable throwable) {
                return list2;
            }
            bl2 = object instanceof String;
            if (!bl2) return list2;
            object = (String)object;
            return object;
        }
        object2 = aethna.a;
        aethna.b(Log.getStackTraceString(exception3));
        return null;
    }

    public static String e(Context object) {
        PackageManager packageManager;
        try {
            packageManager = ((Context)object).getPackageManager();
        }
        catch (Exception exception) {
            aethna.b(exception.getMessage());
            return "";
        }
        object = athena.h((Context)object);
        return packageManager.getInstallerPackageName((String)object);
    }

    public static String f(Context object) {
        int n8;
        String string2;
        block5: {
            string2 = "";
            String string3 = "phone";
            try {
                object = ((Context)object).getSystemService(string3);
            }
            catch (Exception exception) {}
            object = (TelephonyManager)object;
            if (object == null) break block5;
            object = ((TelephonyManager)object).getSimOperator();
        }
        object = string2;
        int n9 = TextUtils.isEmpty((CharSequence)object);
        if (n9 == 0 && (n9 = ((String)object).length()) >= (n8 = 3)) {
            return ((String)object).substring(0, n8);
        }
        return string2;
    }

    public static String g(Context object) {
        int n8;
        String string2;
        block5: {
            string2 = "";
            String string3 = "phone";
            try {
                object = ((Context)object).getSystemService(string3);
            }
            catch (Exception exception) {}
            object = (TelephonyManager)object;
            if (object == null) break block5;
            object = ((TelephonyManager)object).getSimOperator();
        }
        object = string2;
        int n9 = TextUtils.isEmpty((CharSequence)object);
        if (n9 == 0 && (n9 = ((String)object).length()) >= (n8 = 3)) {
            return ((String)object).substring(n8);
        }
        return string2;
    }

    public static String h(Context context) {
        try {
            return context.getPackageName();
        }
        catch (Exception exception) {
            aethna.b(Log.getStackTraceString(exception));
            return "";
        }
    }

    public static int i(Context object) {
        Object object2;
        try {
            object2 = ((Context)object).getApplicationContext();
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            aethna.b(Log.getStackTraceString(nameNotFoundException));
            return 0;
        }
        object2 = ((Context)object2).getPackageManager();
        object = athena.h((Context)object);
        object = ((PackageManager)object2).getPackageInfo((String)object, 0);
        return ((PackageInfo)object).versionCode;
    }

    public static String j(Context object) {
        Object object2;
        try {
            object2 = ((Context)object).getApplicationContext();
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            object2 = aethna.a;
            aethna.b(Log.getStackTraceString(nameNotFoundException));
            return "";
        }
        object2 = ((Context)object2).getPackageManager();
        object = athena.h((Context)object);
        object = ((PackageManager)object2).getPackageInfo((String)object, 0);
        return ((PackageInfo)object).versionName;
    }
}

