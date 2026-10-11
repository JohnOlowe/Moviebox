/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import com.transsion.baseui.R$string;
import com.transsnet.downloader.util.DocumentsUtils;
import com.transsnet.downloader.v;
import com.transsnet.downloader.w;
import com.transsnet.downloader.x;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import k1.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import lj.b;
import lj.b$a;

public final class y {
    public static final y a;

    static {
        y y8;
        a = y8 = new y();
    }

    private y() {
    }

    public static /* synthetic */ void a(String string2, Uri uri) {
        y.l(string2, uri);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final String b(String string2) {
        String string3;
        CharSequence charSequence;
        Object object;
        Object object2;
        boolean bl;
        String string4;
        block3: {
            string4 = "resource_save";
            bl = true;
            try {
                object2 = new File(string2);
                boolean bl2 = ((File)object2).exists();
                if (!bl2) {
                    object2 = lg.a.a;
                    String string5 = "\u662f\u5426\u6709\u76f8\u540c\u6587\u4ef6\uff0cexists = false";
                    ((a$a)object2).c(string4, string5, bl);
                    return string2;
                }
                object2 = lg.a.a;
                object = "\u662f\u5426\u6709\u76f8\u540c\u6587\u4ef6\uff0cexists = true";
                ((a$a)object2).c(string4, (String)object, bl);
                break block3;
            }
            catch (Throwable throwable) {}
            object = lg.a.a;
            charSequence = new StringBuilder();
            string3 = "\u662f\u5426\u6709\u76f8\u540c\u6587\u4ef6\uff0c\u62a5\u9519\uff0c = ";
            charSequence.append(string3);
            charSequence.append(throwable);
            charSequence = charSequence.toString();
            ((a$a)object).c(string4, (String)charSequence, bl);
            throwable.printStackTrace();
        }
        int n8 = 2;
        object2 = StringsKt.h1(string2, "?", null, n8, null);
        string3 = ".";
        object2 = StringsKt.f1((String)object2, string3, null, n8, null);
        object = new StringBuilder();
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append((String)object2);
        String string6 = ((StringBuilder)object).toString();
        object2 = new SimpleDateFormat("yyMMddHHmmss");
        long l8 = System.currentTimeMillis();
        object = l8;
        object2 = ((Format)object2).format(object);
        object = new StringBuilder();
        ((StringBuilder)object).append("_");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(string6);
        String string7 = ((StringBuilder)object).toString();
        object2 = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("\u6709\u76f8\u540c\u6587\u4ef6\uff0c\u52a0\u4e2a\u540e\u7f00\u4e0b\u8f7d, fileSuffix = ");
        ((StringBuilder)object).append(string6);
        charSequence = ", newFileSuffix = ";
        ((StringBuilder)object).append((String)charSequence);
        ((StringBuilder)object).append(string7);
        object = ((StringBuilder)object).toString();
        ((a$a)object2).c(string4, (String)object, bl);
        int n9 = 4;
        return StringsKt.Q(string2, string6, string7, false, n9, null);
    }

    private final void c(Context object, ContentResolver object2, File file, Uri uri, Function2 function2) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            object = ((Context)object).getApplicationInfo();
            int n10 = ((ApplicationInfo)object).targetSdkVersion;
            if (n10 >= n9) {
                int n11;
                Intrinsics.e(uri);
                object = ((ContentResolver)object2).openOutputStream(uri);
                object2 = new FileInputStream(file);
                long l8 = file.length();
                n8 = 65536;
                byte[] byArray = new byte[n8];
                long l9 = 0L;
                while ((n11 = ((FileInputStream)object2).read(byArray)) > 0) {
                    Long l10;
                    if (object != null) {
                        l10 = null;
                        ((OutputStream)object).write(byArray, 0, n11);
                    }
                    long l11 = n11;
                    Long l12 = l9 += l11;
                    l10 = l8;
                    function2.invoke(l12, l10);
                }
                ((FileInputStream)object2).close();
                if (object != null) {
                    ((OutputStream)object).close();
                }
            }
        }
    }

    private final List f(Context arrayList) {
        String string2;
        boolean bl;
        Object object = new ArrayList();
        arrayList = v.a((Context)((Object)arrayList));
        Object object2 = "getExternalVolumeNames(...)";
        Intrinsics.g(arrayList, (String)object2);
        arrayList = arrayList.iterator();
        while (bl = arrayList.hasNext()) {
            object2 = (String)arrayList.next();
            boolean bl2 = Intrinsics.c(object2, string2 = "external_primary");
            if (bl2) continue;
            Intrinsics.e(object2);
            bl2 = false;
            string2 = null;
            object.add(0, object2);
        }
        arrayList = new ArrayList<Object>();
        object = object.iterator();
        while (bl = object.hasNext()) {
            object2 = w.a((String)object.next());
            string2 = "getContentUri(...)";
            Intrinsics.g(object2, string2);
            arrayList.add(object2);
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean j(Context context, String string2, String string3, Function2 function2, Function1 function1) {
        String string4;
        Object object;
        Object object2;
        boolean bl;
        boolean bl2;
        String string5;
        block4: {
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            Object object8;
            block5: {
                object8 = function1;
                string5 = "resource_save";
                bl2 = false;
                bl = true;
                try {
                    object2 = context.getContentResolver();
                    object = b.a;
                    object7 = ((b$a)object).a();
                    int n8 = 4;
                    object6 = null;
                    object5 = string2;
                    object4 = string3;
                    object = StringsKt.Q(string2, string3, (String)object7, false, n8, null);
                }
                catch (Throwable throwable) {
                    // empty catch block
                    break block4;
                }
                try {
                    object3 = this.b((String)object);
                    object5 = lg.a.a;
                    object4 = new StringBuilder();
                    object7 = "saveVideoToAlbumAfterQ targetPath = ";
                    ((StringBuilder)object4).append((String)object7);
                    ((StringBuilder)object4).append((String)object);
                    object = ", beforeRootPath = ";
                    ((StringBuilder)object4).append((String)object);
                    object = string3;
                    ((StringBuilder)object4).append(string3);
                    object = ((StringBuilder)object4).toString();
                    ((a$a)object5).c(string5, (String)object, bl);
                    object = "/";
                    int n9 = 2;
                    object6 = StringsKt.f1((String)object3, (String)object, null, n9, null);
                    if (function1 == null) break block5;
                    function1.invoke(object3);
                }
                catch (Throwable throwable) {
                    break block4;
                }
            }
            object = string2;
            object8 = new File(string2);
            long l8 = System.currentTimeMillis();
            object5 = this;
            object4 = context;
            object7 = object8;
            object6 = this.h(context, (File)object8, (String)object6, l8);
            object = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Uri uri = ((ContentResolver)object2).insert((Uri)object, (ContentValues)object6);
            Intrinsics.e(object2);
            object = this;
            object3 = context;
            object5 = object8;
            object4 = uri;
            object7 = function2;
            this.c(context, (ContentResolver)object2, (File)object8, uri, function2);
            ((ContentValues)object6).clear();
            object8 = "is_pending";
            object = 0;
            ((ContentValues)object6).put((String)object8, (Integer)object);
            object8 = context.getContentResolver();
            Intrinsics.e(uri);
            ((ContentResolver)object8).update(uri, (ContentValues)object6, null, null);
            object = "android.intent.action.MEDIA_SCANNER_SCAN_FILE";
            object8 = new Intent((String)object, uri);
            object = context;
            context.sendBroadcast((Intent)object8);
            return bl;
        }
        ((Throwable)((Object)string4)).printStackTrace();
        object = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        object2 = "saveVideoToAlbumAfterQ error = ";
        stringBuilder.append((String)object2);
        stringBuilder.append((Object)string4);
        string4 = stringBuilder.toString();
        ((a$a)object).i(string5, string4, bl);
        return bl2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean k(Context var1_1, String var2_2, Function2 var3_3, Function1 var4_4) {
        block37: {
            block36: {
                block42: {
                    block35: {
                        block33: {
                            block34: {
                                block32: {
                                    var5_5 = var1_1;
                                    var6_6 = var2_2;
                                    var7_7 /* !! */  = var4_4;
                                    var8_21 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
                                    var9_22 = new File(var2_2);
                                    var10_23 = "content";
                                    var11_24 = false;
                                    var12_25 = 2;
                                    var13_26 = null;
                                    var14_27 = StringsKt.W(var2_2, (String)var10_23, false, var12_25, null);
                                    if (var14_27) {
                                        var15_28 = "%2F";
                                        var16_29 = StringsKt.f1(var2_2, (String)var15_28, null, var12_25, null);
                                    } else {
                                        var16_29 = var9_22.getName();
                                    }
                                    var8_21 = var8_21.getAbsolutePath();
                                    var15_28 = File.separator;
                                    var17_30 = var1_1.getResources();
                                    var18_31 = R$string.base_app_name;
                                    var17_30 = var17_30.getString((int)var18_31);
                                    var19_32 /* !! */  = new StringBuilder();
                                    var19_32 /* !! */ .append((String)var8_21);
                                    var19_32 /* !! */ .append((String)var15_28);
                                    var19_32 /* !! */ .append((String)var17_30);
                                    var19_32 /* !! */ .append((String)var15_28);
                                    var19_32 /* !! */ .append((String)var16_29);
                                    var8_21 = var19_32 /* !! */ .toString();
                                    var16_29 = this;
                                    var8_21 = this.b((String)var8_21);
                                    if (var7_7 /* !! */  != null) {
                                        var7_7 /* !! */ .invoke(var8_21);
                                    }
                                    var15_28 = new File((String)var8_21);
                                    var7_7 /* !! */  = lg.a.a;
                                    var17_30 = new StringBuilder();
                                    var17_30.append("saveVideoToAlbumBeforeQ, isUri = ");
                                    var17_30.append(var14_27);
                                    var19_32 /* !! */  = ",newPath = ";
                                    var17_30.append((String)var19_32 /* !! */ );
                                    var17_30.append((String)var8_21);
                                    var8_21 = var17_30.toString();
                                    var17_30 = "resource_save";
                                    var18_31 = true;
                                    var7_7 /* !! */ .c((String)var17_30, (String)var8_21, var18_31);
                                    try {
                                        var7_7 /* !! */  = var15_28.getParentFile();
                                        if (var7_7 /* !! */  == null || (var20_33 = var7_7 /* !! */ .exists()) != var18_31) break block32;
                                        break block33;
                                    }
                                    catch (Throwable var7_8) {
                                        break block34;
                                    }
                                }
                                var7_7 /* !! */  = var15_28.getParentFile();
                                if (var7_7 /* !! */  != null) {
                                    var7_7 /* !! */ .mkdirs();
                                }
                                break block33;
                            }
                            var8_21 = lg.a.a;
                            var21_34 /* !! */  = new StringBuilder();
                            var22_35 = "saveVideoToAlbumBeforeQ, mkdirs fail, e = ";
                            var21_34 /* !! */ .append(var22_35);
                            var21_34 /* !! */ .append(var7_8);
                            var21_34 /* !! */  = var21_34 /* !! */ .toString();
                            var8_21.x((String)var17_30, (String)var21_34 /* !! */ , var18_31);
                            var7_8.printStackTrace();
                        }
                        var23_36 = 0L;
                        if (!var14_27) break block42;
                        try {
                            var7_7 /* !! */  = Uri.parse(var2_2);
                            var7_7 /* !! */  = k1.a.g((Context)var5_5, (Uri)var7_7 /* !! */ );
                            if (var7_7 /* !! */  == null) break block35;
                            var25_37 = var7_7 /* !! */ .k();
                            break block36;
                        }
                        catch (Throwable var7_9) {
                            var5_5 = var7_9;
                            var8_21 = null;
                            ** GOTO lbl143
                        }
                        catch (Exception var7_10) {
                            var8_21 = null;
                            break block37;
                        }
                    }
                    var25_37 = var23_36;
                    break block36;
                }
                var25_37 = var9_22.length();
            }
            if (var14_27) {
                var7_7 /* !! */  = var1_1.getContentResolver();
                var6_6 = Uri.parse(var2_2);
                var7_7 /* !! */  = var7_7 /* !! */ .openInputStream((Uri)var6_6);
            } else {
                var7_7 /* !! */  = new FileInputStream((File)var9_22);
            }
            var6_6 = var7_7 /* !! */ ;
            if (var7_7 /* !! */  == null) {
                return false;
            }
            var7_7 /* !! */  = new FileOutputStream((File)var15_28);
            var8_21 = new BufferedOutputStream((OutputStream)var7_7 /* !! */ );
            var20_33 = 65536;
        }
lbl114:
        // 2 sources

        while (true) {
            block39: {
                block40: {
                    block38: {
                        try {
                            var7_14.printStackTrace();
                            var5_5 = lg.a.a;
                            var6_6 = new StringBuilder();
                            var9_22 = "saveVideoToAlbumBeforeQ, save fail, e = ";
                            var6_6.append((String)var9_22);
                            var6_6.append((Object)var7_14);
                            var7_14 = var6_6.toString();
                            var5_5.i((String)var17_30, var7_14, var18_31);
                            if (var13_26 == null) break block38;
                        }
                        catch (Throwable var7_19) {
                            var5_5 = var7_19;
                            break block39;
                        }
                        try {
                            var13_26.close();
                        }
                        catch (Throwable var7_18) {
                            break block40;
                        }
                    }
                    if (var8_21 == null) return var11_24;
                    var8_21.close();
                    return var11_24;
                }
                var7_18.printStackTrace();
                return var11_24;
            }
lbl144:
            // 2 sources

            while (true) {
                block41: {
                    if (var13_26 != null) {
                        try {
                            var13_26.close();
                        }
                        catch (Throwable var7_20) {
                            break block41;
                        }
                    }
                    if (var8_21 == null) throw var5_5;
                    var8_21.close();
                    throw var5_5;
                }
                var7_20.printStackTrace();
                throw var5_5;
            }
            break;
        }
        try {
            var7_7 /* !! */  = (String[])new byte[var20_33];
            while ((var27_38 = var6_6.read((byte[])var7_7 /* !! */ )) > 0) {
                var8_21.write((byte[])var7_7 /* !! */ , 0, var27_38);
                var28_39 = var27_38;
                var9_22 = var23_36 += var28_39;
                var10_23 = var25_37;
                var13_26 = var3_3;
                var3_3.invoke(var9_22, var10_23);
            }
        }
        catch (Throwable var7_11) {
            var5_5 = var7_11;
lbl171:
            // 2 sources

            while (true) {
                var13_26 = var6_6;
                ** continue;
                break;
            }
        }
        catch (Exception var7_13) lbl-1000:
        // 2 sources

        {
            while (true) {
                var13_26 = var6_6;
                ** continue;
                break;
            }
        }
        catch (Throwable var7_16) {
            var5_5 = var7_16;
            var8_21 = null;
            ** continue;
        }
        catch (Exception var7_17) {
            var8_21 = null;
            ** continue;
        }
        var7_7 /* !! */  = var15_28.getAbsolutePath();
        var7_7 /* !! */  = new String[]{var7_7 /* !! */ };
        var9_22 = "video/*";
        var9_22 = new String[]{var9_22};
        var10_23 = new x();
        MediaScannerConnection.scanFile((Context)var5_5, var7_7 /* !! */ , var9_22, (MediaScannerConnection.OnScanCompletedListener)var10_23);
        try {
            var6_6.close();
            var8_21.close();
            return var18_31;
        }
        catch (Throwable var7_15) {
            var7_15.printStackTrace();
        }
        return var18_31;
    }

    private static final void l(String string2, Uri uri) {
        Intrinsics.h(string2, "path");
        Intrinsics.h(uri, "uri");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("saveVideoToAlbum: ");
        stringBuilder.append(string2);
        stringBuilder.append(" ");
        stringBuilder.append(uri);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean n(Context context, String string2, String string3, String string4, Function2 function2, Function1 function1) {
        void var7_10;
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        boolean bl2;
        block5: {
            String string5;
            Object object4;
            Object object5;
            Object object6;
            Uri uri;
            Object object7;
            block6: {
                int n8;
                object7 = function1;
                bl2 = false;
                bl = true;
                try {
                    object3 = context.getContentResolver();
                    n8 = 4;
                    uri = null;
                    object6 = string2;
                    object5 = string3;
                    object4 = string4;
                    object2 = StringsKt.Q(string2, string3, string4, false, n8, null);
                    object6 = lg.a.a;
                    object5 = "resource_save";
                    object = new StringBuilder();
                    object4 = "saveVideoToSDCardAfterQ targetPath = ";
                    ((StringBuilder)object).append((String)object4);
                    ((StringBuilder)object).append((String)object2);
                    object4 = ", beforeRootPath = ";
                    ((StringBuilder)object).append((String)object4);
                    object4 = string3;
                    ((StringBuilder)object).append(string3);
                    object4 = ", targetRootPath = ";
                    ((StringBuilder)object).append((String)object4);
                    object4 = string4;
                    ((StringBuilder)object).append(string4);
                    object4 = ((StringBuilder)object).toString();
                    n8 = 4;
                    uri = null;
                    a$a.f((a$a)object6, (String)object5, (String)object4, false, n8, null);
                }
                catch (Throwable throwable) {
                    // empty catch block
                    break block5;
                }
                try {
                    object2 = this.b((String)object2);
                    object = "/";
                    int n9 = 2;
                    n8 = 0;
                    string5 = StringsKt.f1((String)object2, (String)object, null, n9, null);
                    if (function1 == null) break block6;
                    function1.invoke(object2);
                }
                catch (Throwable throwable) {
                    break block5;
                }
            }
            object7 = string2;
            object6 = new File(string2);
            long l8 = System.currentTimeMillis();
            object7 = this.g(context, (File)object6, string5, l8);
            object2 = this.f(context);
            if (object2 == null) return bl2;
            object = object2;
            object = (Collection)object2;
            boolean bl3 = object.isEmpty() ^ bl;
            if (bl3 != bl) return bl2;
            object2 = object2.get(0);
            object2 = (Uri)object2;
            uri = ((ContentResolver)object3).insert((Uri)object2, (ContentValues)object7);
            Intrinsics.e(object3);
            object2 = this;
            object = context;
            object5 = uri;
            object4 = function2;
            this.c(context, (ContentResolver)object3, (File)object6, uri, function2);
            ((ContentValues)object7).clear();
            object2 = "is_pending";
            object = 0;
            ((ContentValues)object7).put((String)object2, (Integer)object);
            object2 = context.getContentResolver();
            Intrinsics.e(uri);
            ((ContentResolver)object2).update(uri, (ContentValues)object7, null, null);
            object2 = "android.intent.action.MEDIA_SCANNER_SCAN_FILE";
            object7 = new Intent((String)object2, uri);
            object2 = context;
            context.sendBroadcast((Intent)object7);
            return bl;
        }
        object2 = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("saveVideoToSDCardAfterQ error = ");
        ((StringBuilder)object).append(var7_10);
        object = ((StringBuilder)object).toString();
        object3 = "resource_save";
        ((a$a)object2).i((String)object3, (String)object, bl);
        var7_10.printStackTrace();
        return bl2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean o(Context var1_1, String var2_2, String var3_3, Function2 var4_4, Function1 var5_5) {
        block36: {
            block35: {
                block34: {
                    block30: {
                        var6_6 = var1_1;
                        var7_7 = var2_2;
                        var8_8 = var3_3;
                        var9_20 = new StringBuilder();
                        var10_21 = "videoFile:";
                        var9_20.append((String)var10_21);
                        var9_20.append(var2_2);
                        var9_20 = var9_20.toString();
                        var11_22 = "resource_save";
                        Log.e(var11_22, (String)var9_20);
                        var9_20 = new File(var2_2);
                        var12_23 = 1;
                        var13_24 = null;
                        try {
                            var14_25 = var9_20.getName();
                            Intrinsics.e(var14_25);
                            var15_26 = "%2F";
                            var16_27 = 2;
                            var17_28 = StringsKt.c0(var14_25, (CharSequence)var15_26, false, var16_27, null);
                            if (var17_28 == 0) ** GOTO lbl38
                            var18_29 = "%2F";
                            var19_31 = 6;
                            var20_32 = null;
                            var21_33 = null;
                            var15_26 = var14_25;
                            var16_27 = 0;
                            var17_28 = StringsKt.v0(var14_25, (String)var18_29, 0, false, var19_31, null) + 3;
                            var14_25 = var14_25.substring(var17_28);
                            var15_26 = "substring(...)";
                            Intrinsics.g(var14_25, (String)var15_26);
                            ** GOTO lbl38
                        }
                        catch (Throwable var8_9) {
                            block37: {
                                var18_30 = this;
                                break block37;
lbl38:
                                // 2 sources

                                var15_26 = File.separator;
                                var18_29 = new StringBuilder();
                                var18_29.append((String)var8_8);
                                var18_29.append((String)var15_26);
                                var18_29.append(var14_25);
                                var15_26 = var18_29.toString();
                                var18_29 = this;
                            }
lbl50:
                            // 2 sources

                            while (true) {
                                var7_7 = null;
                                break block30;
                                break;
                            }
                        }
                        var15_26 = this.b((String)var15_26);
                        var20_32 = lg.a.a;
                        var21_33 = new StringBuilder();
                        var22_34 = "targetRootPath = ";
                        var21_33.append(var22_34);
                        var21_33.append((String)var8_8);
                        var8_8 = ", targetPath = ";
                        var21_33.append((String)var8_8);
                        var21_33.append(var14_25);
                        var8_8 = " newPath:";
                        var21_33.append((String)var8_8);
                        var21_33.append((String)var15_26);
                        var8_8 = var21_33.toString();
                        var20_32.c(var11_22, (String)var8_8, (boolean)var12_23);
                        var20_32 = new File((String)var15_26);
                    }
lbl77:
                    // 3 sources

                    while (true) {
                        block33: {
                            block31: {
                                try {
                                    var8_10.printStackTrace();
                                    var6_6 = lg.a.a;
                                    var9_20 = new StringBuilder();
                                    var10_21 = "saveVideoToSDCardBeforeQ, save fail, e = ";
                                    var9_20.append((String)var10_21);
                                    var9_20.append((Object)var8_10);
                                    var8_10 = var9_20.toString();
                                    var6_6.x(var11_22, var8_10, (boolean)var12_23);
                                    if (var13_24 == null) break block31;
                                }
                                catch (Throwable var8_18) {
                                    block32: {
                                        var6_6 = var8_18;
                                        if (var13_24 != null) {
                                            try {
                                                var13_24.close();
                                            }
                                            catch (Throwable var8_19) {
                                                break block32;
                                            }
                                        }
                                        if (var7_7 == null) throw var6_6;
                                        var7_7.close();
                                        throw var6_6;
                                    }
                                    var8_19.printStackTrace();
                                    throw var6_6;
                                }
                                try {
                                    var13_24.close();
                                }
                                catch (Throwable var8_17) {
                                    break block33;
                                }
                            }
                            if (var7_7 == null) return (boolean)0;
                            var7_7.close();
                            return (boolean)0;
                        }
                        var8_17.printStackTrace();
                        return (boolean)0;
                    }
                    try {
                        var8_8 = var20_32.getParentFile();
                        if (var8_8 == null || (var23_35 = var8_8.exists()) != var12_23) break block34;
                        ** GOTO lbl132
                    }
                    catch (Throwable var8_11) {
                        break block35;
                    }
                }
                var8_8 = var20_32.getParentFile();
                if (var8_8 != null) {
                    var8_8.mkdirs();
                }
                ** GOTO lbl132
            }
            var8_11.printStackTrace();
lbl132:
            // 3 sources

            var8_8 = "content://";
            var17_28 = 2;
            var23_35 = StringsKt.W((String)var7_7, (String)var8_8, false, var17_28, null);
            var24_36 = 0L;
            if (var23_35 == 0) ** GOTO lbl-1000
            var8_8 = var1_1.getContentResolver();
            var9_20 = Uri.parse(var2_2);
            if ((var9_20 = var8_8.openInputStream((Uri)var9_20)) == null) break block36;
            try {
                var23_35 = var9_20.available();
            }
            catch (Throwable var8_12) {
                var7_7 = null;
lbl144:
                // 2 sources

                while (true) {
                    var13_24 = var9_20;
                    ** GOTO lbl77
                    break;
                }
            }
            var26_37 = var23_35;
            ** GOTO lbl-1000
            catch (Throwable var8_13) {
                ** continue;
            }
        }
        var26_37 = var24_36;
        ** GOTO lbl-1000
lbl-1000:
        // 1 sources

        {
            var8_8 = DocumentsUtils.a;
            var15_26 = var8_8.h((Context)var6_6, (File)var9_20);
        }
        try {
            var26_37 = var9_20.length();
            var9_20 = var15_26;
        }
        catch (Throwable var8_16) {
            var7_7 = null;
            var13_24 = var15_26;
            ** continue;
        }
lbl-1000:
        // 3 sources

        {
            var8_8 = new StringBuilder();
            var8_8.append((String)var10_21);
            var8_8.append((String)var7_7);
            var7_7 = "  fileSize:";
            var8_8.append((String)var7_7);
            var8_8.append(var26_37);
            var8_8 = var8_8.toString();
            Log.e(var11_22, (String)var8_8);
            var8_8 = DocumentsUtils.a;
            var10_21 = var5_5;
            var8_8 = var8_8.i((Context)var6_6, (File)var20_32, var5_5);
            var7_7 = new BufferedOutputStream((OutputStream)var8_8);
            var23_35 = 65536;
        }
        try {
            var8_8 = new byte[var23_35];
            while (true) {
                Intrinsics.e(var9_20);
                var28_38 = var9_20.read((byte[])var8_8);
                if (var28_38 > 0) {
                    var7_7.write((byte[])var8_8, 0, var28_38);
                    var29_39 = var28_38;
                    var6_6 = var24_36 += var29_39;
                    var10_21 = var26_37;
                    var13_24 = var4_4;
                    var4_4.invoke(var6_6, var10_21);
                    continue;
                }
                break;
            }
        }
        catch (Throwable var8_14) {
            ** continue;
        }
        try {
            var9_20.close();
            var7_7.close();
            return (boolean)var12_23;
        }
        catch (Throwable var8_15) {
            var8_15.printStackTrace();
            return (boolean)var12_23;
        }
    }

    public final boolean d(Context object, String object2) {
        Intrinsics.h(object, "context");
        CharSequence charSequence = "oldPath";
        Intrinsics.h(object2, (String)charSequence);
        object = ((Context)object).getContentResolver();
        charSequence = "_data=?";
        a$a a$a = lg.a.a;
        String string2 = "resource_save";
        Object object3 = new StringBuilder();
        String string3 = "deleteAlbumAfterQ oldPath = ";
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append((String)object2);
        string3 = "\uff0c where = ";
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append((String)charSequence);
        string3 = ((StringBuilder)object3).toString();
        int n8 = 4;
        object3 = a$a;
        a$a.f(a$a, string2, string3, false, n8, null);
        object3 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        object2 = new String[]{object2};
        int n9 = ((ContentResolver)object).delete((Uri)object3, (String)charSequence, (String[])object2);
        object2 = "resource_save";
        charSequence = new StringBuilder();
        object3 = "deleteAlbumAfterQ row = ";
        ((StringBuilder)charSequence).append((String)object3);
        ((StringBuilder)charSequence).append(n9);
        object = ((StringBuilder)charSequence).toString();
        boolean bl = true;
        try {
            a$a.c((String)object2, (String)object, bl);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            bl = false;
            charSequence = null;
        }
        return bl;
    }

    public final boolean e(Context object, String object2) {
        block19: {
            Intrinsics.h(object, "context");
            Intrinsics.h(object2, "oldPath");
            a$a a$a = lg.a.a;
            String string2 = "resource_save";
            Object object3 = new StringBuilder();
            Object object4 = "deleteSDCardAfterQ oldPath = ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append((String)object2);
            object4 = ((StringBuilder)object3).toString();
            int n8 = 4;
            boolean bl = false;
            object3 = a$a;
            a$a.f(a$a, string2, (String)object4, false, n8, null);
            object3 = ((Context)object).getContentResolver();
            string2 = "_data=?";
            object = this.f((Context)object);
            if (object == null) break block19;
            object4 = object;
            object4 = (Collection)object;
            boolean bl2 = object4.isEmpty();
            bl = true;
            if ((bl2 ^= bl) != bl) break block19;
            object = object.get(0);
            object = (Uri)object;
            object2 = new String[]{object2};
            int n9 = ((ContentResolver)object3).delete((Uri)object, string2, (String[])object2);
            object2 = "resource_save";
            object3 = new StringBuilder();
            string2 = "deleteSDCardAfterQ row = ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(n9);
            object = ((StringBuilder)object3).toString();
            try {
                a$a.c((String)object2, (String)object, bl);
                return bl;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return false;
    }

    public final ContentValues g(Context object, File comparable, String object2, long l8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        Intrinsics.h(comparable, "paramFile");
        Intrinsics.h(object2, "newName");
        object = new ContentValues();
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            string2 = b.a.f();
            String string3 = "relative_path";
            ((ContentValues)object).put(string3, string2);
        }
        if ((n8 = object2.length()) == 0) {
            object2 = comparable.getName();
        }
        ((ContentValues)object).put("title", (String)object2);
        ((ContentValues)object).put("_display_name", (String)object2);
        ((ContentValues)object).put("mime_type", "video/mp4");
        object2 = l8;
        ((ContentValues)object).put("datetaken", (Long)object2);
        object2 = l8;
        ((ContentValues)object).put("date_modified", (Long)object2);
        object2 = l8;
        ((ContentValues)object).put("date_added", (Long)object2);
        comparable = comparable.length();
        ((ContentValues)object).put("_size", (Long)comparable);
        return object;
    }

    public final ContentValues h(Context object, File file, String string2, long l8) {
        int n8;
        Intrinsics.h(object, "context");
        Intrinsics.h(file, "paramFile");
        Intrinsics.h(string2, "newName");
        ContentValues contentValues = new ContentValues();
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 29;
        if (n9 >= n10) {
            String string3 = Environment.DIRECTORY_DCIM;
            String string4 = File.separator;
            object = ((Context)object).getResources();
            int n11 = R$string.base_app_name;
            object = ((Resources)object).getString(n11);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(string4);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            string3 = "relative_path";
            contentValues.put(string3, (String)object);
        }
        if ((n8 = string2.length()) == 0) {
            string2 = file.getName();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("getVideoContentValues title = ");
        ((StringBuilder)object).append(string2);
        contentValues.put("title", string2);
        contentValues.put("_display_name", string2);
        contentValues.put("mime_type", "video/mp4");
        object = l8;
        contentValues.put("datetaken", (Long)object);
        object = l8;
        contentValues.put("date_modified", (Long)object);
        object = l8;
        contentValues.put("date_added", (Long)object);
        object = file.length();
        contentValues.put("_size", (Long)object);
        return contentValues;
    }

    public final boolean i(Context context, String string2, String string3, Function2 function2, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "videoFile");
        Intrinsics.h(string3, "beforeRootPath");
        Intrinsics.h(function2, "callback");
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("saveVideoToAlbum() videoFile = [");
        charSequence.append(string2);
        String string4 = "]";
        charSequence.append(string4);
        charSequence = charSequence.toString();
        boolean bl = true;
        String string5 = "resource_save";
        a$a.c(string5, (String)charSequence, bl);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        boolean bl2 = n8 < n9 ? this.k(context, string2, function2, function1) : this.j(context, string2, string3, function2, function1);
        return bl2;
    }

    public final boolean m(Context context, String string2, String string3, String string4, Function2 function2, Function1 function1) {
        boolean bl;
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "videoFile");
        Intrinsics.h(string3, "beforeRootPath");
        Intrinsics.h(string4, "targetRootPath");
        Intrinsics.h(function2, "callback");
        Object object = lg.a.a;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("saveVideoToSDCard() videoFile = [");
        ((StringBuilder)object2).append(string2);
        String string5 = "]";
        ((StringBuilder)object2).append(string5);
        object2 = ((StringBuilder)object2).toString();
        boolean bl2 = true;
        String string6 = "resource_save";
        ((a$a)object).c(string6, (String)object2, bl2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 < n9) {
            object = this;
            object2 = context;
            string5 = string2;
            string6 = string4;
            bl = this.o(context, string2, string4, function2, function1);
        } else {
            bl = this.n(context, string2, string3, string4, function2, function1);
        }
        return bl;
    }
}

