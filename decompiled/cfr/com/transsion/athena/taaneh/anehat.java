/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.athena;
import com.transsion.athena.taaneh.athena$aethna;
import com.transsion.sdk.oneid.OneID;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import k4.a;
import k4.b;

public class anehat {
    private static volatile String a;
    private static final Map b;
    private static boolean c;
    private static long d;
    public static final /* synthetic */ int e;

    static {
        ConcurrentHashMap concurrentHashMap;
        b = concurrentHashMap = new ConcurrentHashMap();
        c = true;
        d = 0L;
    }

    public static int a(long l8) {
        long l9 = 999L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        int n8 = 0;
        if (l10 > 0) {
            String string2 = String.valueOf(l8);
            int n9 = 4;
            string2 = string2.substring(0, n9);
            n8 = Integer.parseInt(string2);
        }
        return n8;
    }

    public static String a() {
        String string2 = a;
        string2 = string2 == null ? "" : a;
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String a(int n8) {
        String string2;
        StringBuilder stringBuilder;
        int n9 = 10;
        if (n8 > n9) {
            stringBuilder = new StringBuilder();
            string2 = "";
        } else {
            stringBuilder = new StringBuilder();
            string2 = "0";
        }
        stringBuilder.append(string2);
        stringBuilder.append(n8);
        return stringBuilder.toString();
    }

    public static String a(Context object) {
        String string2 = "athena_id";
        Object object2 = a;
        boolean bl = TextUtils.isEmpty((CharSequence)object2);
        if (bl) {
            block13: {
                object2 = athena.a((Context)object);
                object2 = ((athena$aethna)object2).a();
                object2 = a = object2;
                bl = TextUtils.isEmpty((CharSequence)object2);
                if (bl) break block13;
                object2 = k4.a.a((Context)object);
                String string3 = ((a)object2).i(string2);
                String string4 = a;
                boolean bl2 = TextUtils.equals(string4, string3);
                if (bl2) break block13;
                string3 = a;
                try {
                    ((a)object2).g(string2, string3);
                }
                catch (Exception exception) {
                    object2 = exception.getMessage();
                    aethna.b((String)object2);
                }
            }
            if (bl = TextUtils.isEmpty((CharSequence)(object2 = a))) {
                a = object = k4.a.a((Context)object).i(string2);
            }
        }
        return a;
    }

    public static void a(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            return;
        }
        String string3 = "Athena";
        String string4 = "------------------------------------------------------------";
        Log.e(string3, string4);
        String string5 = "";
        Log.e(string3, string5);
        Log.e(string3, string2);
        Log.e(string3, string5);
        Log.e(string3, string4);
    }

    public static boolean a(Context context, String string2) {
        boolean bl;
        block15: {
            Object object = "android.permission.ACCESS_FINE_LOCATION";
            boolean n8 = ((String)object).equals(string2);
            bl = true;
            if (n8) {
                Exception exception22;
                object = context.getPackageManager();
                String[] stringArray = context.getPackageName();
                int n9 = 4096;
                object = ((PackageManager)object).getPackageInfo((String)stringArray, n9);
                stringArray = ((PackageInfo)object).requestedPermissions;
                object = ((PackageInfo)object).applicationInfo;
                if (object == null) break block15;
                int n10 = ((ApplicationInfo)object).uid;
                n9 = 1000;
                if (n10 != n9 || stringArray == null) break block15;
                int n11 = stringArray.length;
                for (n9 = 0; n9 < n11; ++n9) {
                    String string3;
                    try {
                        string3 = stringArray[n9];
                    }
                    catch (Exception exception22) {
                    }
                    boolean bl2 = TextUtils.equals(string3, string2);
                    if (!bl2) continue;
                    return bl;
                }
                return false;
                String string4 = exception22.getMessage();
                aethna.b(string4);
            }
        }
        try {
            int n12 = context.checkCallingOrSelfPermission(string2);
            if (n12 != 0) {
                bl = false;
            }
            return bl;
        }
        catch (Exception exception) {
            aethna.b(exception.getMessage());
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String b(Context object, String string2) {
        Exception exception2;
        block6: {
            long l8;
            long l9;
            long l10;
            Map map2;
            block5: {
                map2 = b;
                boolean bl = map2.containsKey(string2);
                if (bl) {
                    return (String)map2.get(string2);
                }
                try {
                    bl = OneID.f();
                    if (!bl) return "";
                    l10 = SystemClock.elapsedRealtime();
                    long l11 = d;
                    l9 = 0L;
                    long l12 = l11 - l9;
                    long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                    if (l13 == false) break block5;
                    long l14 = 600000L;
                    long l15 = (l11 = l10 - l11) - l14;
                    l8 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
                    if (l8 < 0) return "";
                }
                catch (Exception exception2) {
                    break block6;
                }
            }
            object = k4.b.b((Context)object);
            l8 = (long)TextUtils.isEmpty((CharSequence)(object = ((b)object).a(string2)));
            if (l8 == false) {
                map2.put(string2, object);
                d = l9;
                return object;
            }
            d = l10;
            return "";
        }
        String string3 = exception2.getMessage();
        aethna.b(string3);
        return "";
    }

    public static void b(String string2) {
        a = string2;
    }

    public static boolean b() {
        boolean bl = ehanat.q();
        bl = bl || (bl = ehanat.v());
        return bl;
    }

    public static boolean b(long l8) {
        long l9;
        int n8;
        long l10 = 999L;
        long l11 = l8 - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        n8 = l12 > 0 && (n8 = (l9 = l8 - (l10 = 9999L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) <= 0 ? 1 : 0;
        return n8 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Context object) {
        Exception exception2;
        block3: {
            Object object2;
            try {
                boolean bl = c;
                if (!bl) return c;
                object2 = k4.a.a((Context)object);
                String string2 = "first_launch";
                object2 = ((a)object2).i(string2);
                bl = TextUtils.isEmpty((CharSequence)object2);
                string2 = null;
                if (!bl) {
                    c = false;
                    return c;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            CharSequence charSequence = new StringBuilder();
            object = ((Context)object).getFilesDir();
            charSequence.append(object);
            object = File.separator;
            charSequence.append((String)object);
            object = ehanat.j;
            charSequence.append((String)object);
            object = charSequence.toString();
            charSequence = "global.cfg";
            object2 = new File((String)object, (String)charSequence);
            boolean bl = ((File)object2).exists();
            if (!bl) return c;
            c = false;
            return c;
        }
        String string3 = Log.getStackTraceString(exception2);
        aethna.b(string3);
        return c;
    }

    public static boolean c(Context providerInfoArray) {
        block9: {
            providerInfoArray = providerInfoArray.getPackageManager();
            String string2 = "com.hoffnung";
            int n8 = 8;
            providerInfoArray = providerInfoArray.getPackageInfo(string2, n8);
            providerInfoArray = providerInfoArray.providers;
            if (providerInfoArray == null) break block9;
            int n9 = providerInfoArray.length;
            for (n8 = 0; n8 < n9; ++n8) {
                Object object = providerInfoArray[n8];
                String string3 = "com.transsion.dataservice.provider";
                object = ((ProviderInfo)object).authority;
                try {
                    boolean bl = string3.equals(object);
                    if (!bl) continue;
                    return true;
                }
                catch (Exception exception) {
                    providerInfoArray = Log.getStackTraceString(exception);
                    aethna.b((String)providerInfoArray);
                    break;
                }
            }
        }
        return false;
    }
}

