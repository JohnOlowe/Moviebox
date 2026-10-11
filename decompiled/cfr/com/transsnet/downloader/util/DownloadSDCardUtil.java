/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.miniutils.util.g;
import com.cloud.tmc.miniutils.util.i;
import com.cloud.tmc.miniutils.util.k;
import com.transsion.commercialization.pslink.c;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.util.DownloadSDCardUtil$sdcardBroadcastReceiver$1;
import com.transsnet.downloader.util.j;
import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lj.b$a;
import my.b;
import my.f;

public final class DownloadSDCardUtil {
    public static final DownloadSDCardUtil a;
    private static final String b;
    private static boolean c;
    private static boolean d;
    private static final DownloadSDCardUtil$sdcardBroadcastReceiver$1 e;

    static {
        Object object = new DownloadSDCardUtil();
        a = object;
        object = Utils.a();
        int n8 = R$string.sdcard_name;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        b = object;
        e = object = new DownloadSDCardUtil$sdcardBroadcastReceiver$1();
    }

    private DownloadSDCardUtil() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List a() {
        String string2 = " ";
        ArrayList<Object> arrayList = new ArrayList<Object>();
        try {
            Object object;
            boolean bl;
            Object object2 = this.b();
            int n8 = object2.size();
            int n9 = 2;
            if (n8 < n9) {
                return arrayList;
            }
            String string3 = "";
            Iterator iterator = object2.iterator();
            while (bl = iterator.hasNext()) {
                object = iterator.next();
                boolean bl2 = ((f)(object = (f)object)).c();
                if (bl2) continue;
                string3 = ((f)object).b();
                break;
            }
            if ((n8 = string3.length()) == 0) {
                return arrayList;
            }
            n8 = object2.size();
            int n10 = 0;
            iterator = null;
            if (n8 > n9) {
                n8 = 1;
            } else {
                n8 = 0;
                string3 = null;
            }
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                Object object3 = object2.next();
                bl = ((f)(object3 = (f)object3)).c();
                if (!bl) continue;
                ++n10;
                object = ((f)object3).b();
                CharSequence charSequence = File.separator;
                Object object4 = lj.b.a;
                String string4 = ((b$a)object4).f();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object);
                stringBuilder.append((String)charSequence);
                stringBuilder.append(string4);
                String string5 = stringBuilder.toString();
                object = ((b$a)object4).f();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append((String)charSequence);
                ((StringBuilder)object4).append((String)object);
                String string6 = ((StringBuilder)object4).toString();
                if (n8 != 0) {
                    object = b;
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object);
                    ((StringBuilder)charSequence).append(string2);
                    ((StringBuilder)charSequence).append(n10);
                    ((StringBuilder)charSequence).append(string2);
                    object = ((StringBuilder)charSequence).toString();
                } else {
                    object = b;
                }
                Object object5 = object;
                long l8 = ((f)object3).a();
                int n11 = 3;
                int n12 = 2;
                object = new b(string5, string6, (String)object5, n12, l8, n11);
                arrayList.add(object);
            }
            return arrayList;
        }
        catch (Throwable throwable) {}
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List b() {
        block15: {
            block14: {
                var1_1 = 0;
                var2_2 = null;
                var3_3 = 1;
                var4_4 = "null cannot be cast to non-null type kotlin.Boolean";
                var5_8 = StorageManager.class;
                var6_9 = Utils.a().getSystemService("storage");
                Intrinsics.f(var6_9, "null cannot be cast to non-null type android.os.storage.StorageManager");
                var6_9 = (StorageManager)var6_9;
                var7_10 = new ArrayList<Object>();
                var8_11 = Build.VERSION.SDK_INT;
                var9_12 = 24 != 0;
                var10_13 = "getPath";
                var11_14 = "null cannot be cast to non-null type kotlin.String";
                var12_15 /* !! */  = null;
                if (var8_11 < var9_12) break block15;
                var4_4 = g.a((StorageManager)var6_9);
                var5_8 = "getStorageVolumes(...)";
                Intrinsics.g(var4_4, (String)var5_8);
                try {
                    var5_8 = var4_4.iterator();
lbl21:
                    // 4 sources

                    while (true) {
                        var13_16 = var5_8.hasNext();
                        if (var13_16 == false) return var7_10;
                        var4_4 = var5_8.next();
                        var4_4 = i.a(var4_4);
                        var14_17 = com.cloud.tmc.miniutils.util.j.a((StorageVolume)var4_4);
                        var8_11 = j.a((StorageVolume)var4_4);
                        var15_18 = k.a((StorageVolume)var4_4);
                        if (!var14_17) break;
                        DownloadSDCardUtil.d = var3_3;
                        break;
                    }
                }
                catch (Throwable var4_5) {
                    break block14;
                }
                var16_20 = var4_4.getClass();
                var16_20 = var16_20.getName();
                var16_20 = Class.forName((String)var16_20);
                {
                    catch (Throwable var4_6) {
                        ** GOTO lbl-1000
                    }
                    try {
                        var17_22 = new Class[var3_3];
                        var17_22[0] = null;
                        var17_22 = var16_20.getDeclaredMethod((String)var10_13, (Class<?>)var17_22);
                        var17_22.setAccessible((boolean)var3_3);
                        var17_22 = var17_22.invoke(var4_4, null);
                        Intrinsics.f(var17_22, var11_14);
                        var17_22 = (String)var17_22;
                        Intrinsics.e(var15_18);
                        var18_24 = new f((String)var17_22, var15_18, var14_17, var8_11);
                        var7_10.add(var18_24);
                        ** GOTO lbl21
                    }
                    catch (Throwable v0) {}
                    var17_22 = "mPath";
                    var16_20 = var16_20.getDeclaredField((String)var17_22);
                    var16_20.setAccessible((boolean)var3_3);
                    var4_4 = var16_20.get(var4_4);
                    if (var4_4 != null) {
                        var4_4 = var4_4.toString();
                        Intrinsics.e(var15_18);
                        var16_20 = new f((String)var4_4, var15_18, var14_17, var8_11);
                        var7_10.add(var16_20);
                    }
                    var4_4 = Unit.a;
                }
                ** GOTO lbl21
lbl-1000:
                // 1 sources

                {
                    var4_6.printStackTrace();
                    var4_4 = Unit.a;
                    ** continue;
                }
            }
            var4_5.printStackTrace();
            return var7_10;
        }
        var19_26 = "android.os.storage.StorageVolume";
        try {
            var19_26 = Class.forName((String)var19_26);
            var15_19 = var19_26.getMethod((String)var10_13, null);
            var10_13 = "isRemovable";
            var10_13 = var19_26.getMethod((String)var10_13, null);
            var16_21 = "isEmulated";
            var19_26 = var19_26.getMethod((String)var16_21, null);
            var16_21 = "getVolumeState";
            var17_23 /* !! */  = new Class[var3_3];
            var17_23 /* !! */ [0] = var18_25 = String.class;
            var16_21 = var5_8.getMethod((String)var16_21, var17_23 /* !! */ );
            var17_23 /* !! */  = "getVolumeList";
            var5_8 = var5_8.getMethod((String)var17_23 /* !! */ , null);
            var5_8 = var5_8.invoke(var6_9, null);
            var20_27 = Array.getLength(var5_8);
            var21_28 = 0;
            var18_25 = null;
            while (var21_28 < var20_27) {
                var22_29 = Array.get(var5_8, var21_28);
                var23_30 = var15_19.invoke(var22_29, null);
                Intrinsics.f(var23_30, var11_14);
                var23_30 = (String)var23_30;
                var2_2 = var10_13.invoke(var22_29, null);
                Intrinsics.f(var2_2, (String)var4_4);
                var2_2 = (Boolean)var2_2;
                var1_1 = var2_2.booleanValue();
                var22_29 = var19_26.invoke(var22_29, null);
                Intrinsics.f(var22_29, (String)var4_4);
                var22_29 = (Boolean)var22_29;
                var24_31 = var22_29.booleanValue();
                var12_15 /* !! */  = new Object[var3_3];
                var12_15 /* !! */ [0] = var23_30;
                var12_15 /* !! */  = var16_21.invoke(var6_9, var12_15 /* !! */ );
                Intrinsics.f(var12_15 /* !! */ , var11_14);
                var12_15 /* !! */  = (String)var12_15 /* !! */ ;
                var25_32 = new f((String)var23_30, (String)var12_15 /* !! */ , (boolean)var1_1, var24_31);
                var7_10.add(var25_32);
                var1_1 = 1;
                var21_28 += var1_1;
                var3_3 = var1_1;
                var1_1 = 0;
                var2_2 = null;
                var12_15 /* !! */  = null;
            }
            return var7_10;
        }
        catch (Throwable var4_7) {
            var4_7.printStackTrace();
        }
        return var7_10;
    }

    public final void c() {
        boolean bl = c;
        if (bl) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        Object object = "file";
        intentFilter.addDataScheme((String)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        if (n8 >= n9) {
            object = Utils.a();
            DownloadSDCardUtil$sdcardBroadcastReceiver$1 downloadSDCardUtil$sdcardBroadcastReceiver$1 = e;
            int n10 = 2;
            com.transsion.commercialization.pslink.c.a((Application)object, downloadSDCardUtil$sdcardBroadcastReceiver$1, intentFilter, n10);
        } else {
            object = Utils.a();
            DownloadSDCardUtil$sdcardBroadcastReceiver$1 downloadSDCardUtil$sdcardBroadcastReceiver$1 = e;
            ((Context)object).registerReceiver(downloadSDCardUtil$sdcardBroadcastReceiver$1, intentFilter);
        }
        c = true;
    }

    public final void d(boolean bl) {
        d = bl;
    }

    public final void e() {
        block5: {
            boolean bl = c;
            if (!bl) break block5;
            bl = false;
            Application application = null;
            c = false;
            application = Utils.a();
            DownloadSDCardUtil$sdcardBroadcastReceiver$1 downloadSDCardUtil$sdcardBroadcastReceiver$1 = e;
            try {
                ((Context)application).unregisterReceiver(downloadSDCardUtil$sdcardBroadcastReceiver$1);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }
}

