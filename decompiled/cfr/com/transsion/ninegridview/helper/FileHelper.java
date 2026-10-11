/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.b;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.ninegridview.helper.FileHelper$a;
import com.transsion.ninegridview.helper.FileHelper$copyToAlbum$1;
import com.transsion.ninegridview.helper.FileHelper$copyToAlbumAsync$1$1;
import com.transsion.ninegridview.helper.FileHelper$saveBitmapToPicture$1$1;
import com.transsion.ninegridview.helper.FileHelper$saveToAlbum$1;
import com.transsion.ninegridview.helper.FileHelper$saveToAlbum$2$1$1;
import com.transsion.ninegridview.helper.a;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class FileHelper {
    public static final FileHelper a;
    private static final String b;
    private static final int c;
    private static t1 d;

    static {
        FileHelper fileHelper;
        a = fileHelper = new FileHelper();
        b = Environment.DIRECTORY_PICTURES;
        c = 100;
    }

    private FileHelper() {
    }

    public static /* synthetic */ Unit a(AppCompatActivity appCompatActivity, String string2, Bitmap bitmap2, Function2 function2) {
        return FileHelper.s(appCompatActivity, string2, bitmap2, function2);
    }

    public static final /* synthetic */ Object b(FileHelper fileHelper, File file, Context context, String string2, String string3, boolean bl, Continuation continuation) {
        return fileHelper.e(file, context, string2, string3, bl, continuation);
    }

    public static final /* synthetic */ Object c(FileHelper fileHelper, InputStream inputStream, Context context, String string2, String string3, boolean bl, Continuation continuation) {
        return fileHelper.u(inputStream, context, string2, string3, bl, continuation);
    }

    private final void d(AppCompatActivity appCompatActivity, Function0 function0) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            function0.invoke();
        } else {
            String string2 = "android.permission.WRITE_EXTERNAL_STORAGE";
            n8 = androidx.core.content.b.checkSelfPermission(appCompatActivity, string2);
            if (n8 == 0 && (n8 = androidx.core.content.b.checkSelfPermission(appCompatActivity, string2 = "android.permission.READ_EXTERNAL_STORAGE")) == 0) {
                function0.invoke();
            } else {
                this.q(appCompatActivity);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object e(File var1_1, Context var2_2, String var3_3, String var4_4, boolean var5_5, Continuation var6_6) {
        block18: {
            block17: {
                block16: {
                    var7_7 = var1_1;
                    var8_13 = var6_6;
                    var9_14 = var6_6 instanceof FileHelper$copyToAlbum$1;
                    if (!var9_14) ** GOTO lbl-1000
                    var10_15 = var6_6;
                    var10_15 = (FileHelper$copyToAlbum$1)var6_6;
                    var11_16 = var10_15.label;
                    var12_17 = -1 << -1;
                    var13_18 = var11_16 & var12_17;
                    if (var13_18 != 0) {
                        var10_15.label = var11_16 -= var12_17;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var10_15 = new FileHelper$copyToAlbum$1(this, (Continuation)var8_13);
                    }
                    var14_19 = var10_15;
                    var8_13 = var10_15.result;
                    var10_15 = IntrinsicsKt.f();
                    var12_17 = var14_19.label;
                    var13_18 = 1;
                    if (var12_17 != 0) {
                        if (var12_17 != var13_18) {
                            var7_7 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var7_7;
                        }
                        var10_15 = var7_7 = var14_19.L$0;
                        var10_15 = (Closeable)var7_7;
                        ResultKt.b(var8_13);
                        break block16;
                    }
                    ResultKt.b(var8_13);
                    var15_22 = var1_1.canRead();
                    if (!var15_22 || !(var15_22 = var1_1.exists())) break block17;
                    var8_13 = new FileInputStream((File)var1_1);
                    {
                        catch (Exception var7_10) {}
                    }
                    var16_20 = FileHelper.a;
                    var14_19.L$0 = var8_13;
                    var14_19.label = var13_18;
                    var17_23 = var8_13;
                    var7_7 = super.u((InputStream)var8_13, (Context)var2_2, (String)var3_3, var4_4, var5_5, var14_19);
                    if (var7_7 == var10_15) {
                        return var10_15;
                    }
                    var10_15 = var8_13;
                    var8_13 = var7_7;
                }
                try {
                    var8_13 = (Uri)var8_13;
                }
                catch (Throwable var7_8) {}
                ** GOTO lbl-1000
                CloseableKt.a((Closeable)var10_15, null);
                return var8_13;
                catch (Throwable var7_11) {
                    var10_15 = var8_13;
                }
lbl-1000:
                // 2 sources

                {
                    var8_13 = var7_9;
                }
                try {
                    throw var7_9;
                }
                catch (Throwable var7_12) {
                    var16_20 = var7_12;
                    CloseableKt.a((Closeable)var10_15, (Throwable)var8_13);
                    throw var7_12;
                }
                break block18;
            }
            var8_13 = lg.a.a;
            var10_15 = "FileHelper";
            var16_21 = new StringBuilder();
            var17_24 = "check: read file error: ";
            var16_21.append(var17_24);
            var16_21.append(var1_1);
            var7_7 = var16_21.toString();
            var12_17 = 4;
            var13_18 = 0;
            var17_24 = null;
            var1_1 = var8_13;
            var2_2 = var10_15;
            var3_3 = var7_7;
            var4_4 = null;
            var5_5 = var12_17;
            var6_6 = null;
            a$a.f((a$a)var8_13, (String)var10_15, (String)var7_7, false, var12_17, null);
            return null;
        }
        var7_10.printStackTrace();
        return null;
    }

    public static /* synthetic */ void g(FileHelper fileHelper, File file, Context context, String string2, String string3, boolean bl, int n8, Object object) {
        if ((n8 &= 0x10) != 0) {
            bl = true;
        }
        fileHelper.f(file, context, string2, string3, bl);
    }

    private final void h(Uri uri, Context object, ContentResolver object2, File object3) {
        ContentValues contentValues = new ContentValues();
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 < n9) {
            if (object3 != null) {
                long l8 = ((File)object3).length();
                object3 = l8;
                String string2 = "_size";
                contentValues.put(string2, (Long)object3);
            }
            ((ContentResolver)object2).update(uri, contentValues, null, null);
            object3 = "android.intent.action.MEDIA_SCANNER_SCAN_FILE";
            object2 = new Intent((String)object3, uri);
            ((Context)object).sendBroadcast((Intent)object2);
        } else {
            object = 0;
            object3 = "is_pending";
            contentValues.put((String)object3, (Integer)object);
            ((ContentResolver)object2).update(uri, contentValues, null, null);
        }
    }

    private final Bitmap.CompressFormat i(String object) {
        int n8;
        Object object2 = Locale.ROOT;
        object = object.toLowerCase((Locale)object2);
        Intrinsics.g(object, "toLowerCase(...)");
        object2 = ".png";
        int n9 = 2;
        int n10 = StringsKt.G(object, (String)object2, false, n9, null);
        object = n10 != 0 ? Bitmap.CompressFormat.PNG : ((n10 = StringsKt.G(object, (String)(object2 = ".jpg"), false, n9, null)) == 0 && (n10 = StringsKt.G(object, (String)(object2 = ".jpeg"), false, n9, null)) == 0 ? ((n8 = StringsKt.G(object, (String)(object2 = ".webp"), false, n9, null)) != 0 ? ((n8 = Build.VERSION.SDK_INT) >= (n10 = 30) ? com.cloud.tmc.integration.utils.compress.a.a() : Bitmap.CompressFormat.WEBP) : Bitmap.CompressFormat.PNG) : Bitmap.CompressFormat.JPEG);
        return object;
    }

    private final String k(String string2) {
        Object object = Locale.ROOT;
        string2 = string2.toLowerCase((Locale)object);
        Intrinsics.g(string2, "toLowerCase(...)");
        object = ".png";
        int n8 = 2;
        String string3 = null;
        boolean bl = StringsKt.G(string2, (String)object, false, n8, null);
        if (bl) {
            string3 = "image/png";
        } else {
            object = ".jpg";
            bl = StringsKt.G(string2, (String)object, false, n8, null);
            if (!bl && !(bl = StringsKt.G(string2, (String)(object = ".jpeg"), false, n8, null))) {
                object = ".webp";
                bl = StringsKt.G(string2, (String)object, false, n8, null);
                if (bl) {
                    string3 = "image/webp";
                } else {
                    object = ".gif";
                    boolean bl2 = StringsKt.G(string2, (String)object, false, n8, null);
                    if (bl2) {
                        string3 = "image/gif";
                    }
                }
            } else {
                string3 = "image/jpeg";
            }
        }
        return string3;
    }

    private final OutputStream o(Uri object, ContentResolver object2) {
        try {
            object = ((ContentResolver)object2).openOutputStream((Uri)object);
        }
        catch (FileNotFoundException fileNotFoundException) {
            a$a a$a = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("save: open stream error: ");
            ((StringBuilder)object2).append(fileNotFoundException);
            String string2 = ((StringBuilder)object2).toString();
            int n8 = 4;
            String string3 = "FileHelper";
            a$a.f(a$a, string3, string2, false, n8, null);
            object = null;
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Uri p(ContentResolver object, String object2) {
        Throwable throwable2;
        block8: {
            block7: {
                int n8 = Build.VERSION.SDK_INT;
                int n9 = 29;
                if (n8 >= n9) {
                    return null;
                }
                Comparable<File> comparable = new File((String)object2);
                n9 = comparable.canRead() ? 1 : 0;
                String string2 = "query: path: ";
                if (n9 != 0 && (n9 = (int)(comparable.exists() ? 1 : 0)) != 0) {
                    a$a a$a = lg.a.a;
                    object = new StringBuilder();
                    ((StringBuilder)object).append(string2);
                    ((StringBuilder)object).append((String)object2);
                    ((StringBuilder)object).append(" exists");
                    String string3 = ((StringBuilder)object).toString();
                    a$a.v(a$a, "FileHelper", string3, false, 4, null);
                    return Uri.fromFile(comparable);
                }
                comparable = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                CharSequence charSequence = "_data";
                String string4 = "_id";
                Object object3 = new String[]{string4, charSequence};
                String[] stringArray = new String[]{object2};
                String string5 = "_data == ?";
                Object object4 = object;
                Object object5 = comparable;
                if ((object = ((ContentResolver)object).query((Uri)comparable, (String[])object3, string5, stringArray, null)) == null) return null;
                try {
                    n9 = object.moveToNext() ? 1 : 0;
                    if (n9 == 0) break block7;
                    n9 = object.getColumnIndexOrThrow(string4);
                    long l8 = object.getLong(n9);
                    comparable = ContentUris.withAppendedId((Uri)comparable, l8);
                    charSequence = "withAppendedId(...)";
                    Intrinsics.g(comparable, (String)charSequence);
                    object4 = lg.a.a;
                    object5 = "FileHelper";
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append(string2);
                    ((StringBuilder)charSequence).append((String)object2);
                    object2 = " exists uri: ";
                    ((StringBuilder)charSequence).append((String)object2);
                    ((StringBuilder)charSequence).append(comparable);
                    object3 = ((StringBuilder)charSequence).toString();
                    int n10 = 4;
                    string5 = null;
                    a$a.v((a$a)object4, (String)object5, (String)object3, false, n10, null);
                }
                catch (Throwable throwable2) {}
                CloseableKt.a((Closeable)object, null);
                return comparable;
            }
            object2 = Unit.a;
            break block8;
            CloseableKt.a((Closeable)object, null);
            return null;
        }
        try {
            throw throwable2;
        }
        catch (Throwable throwable3) {
            CloseableKt.a((Closeable)object, throwable2);
            throw throwable3;
        }
    }

    private final void q(AppCompatActivity appCompatActivity) {
        String[] stringArray = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
        int n8 = c;
        ActivityCompat.g(appCompatActivity, stringArray, n8);
    }

    private static final Unit s(AppCompatActivity appCompatActivity, String string2, Bitmap bitmap2, Function2 function2) {
        Object object = d;
        if (object != null) {
            int n8 = 1;
            t1$a.b((t1)object, null, n8, null);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(appCompatActivity);
        i0 i02 = y0.b();
        object = new FileHelper$saveBitmapToPicture$1$1(string2, bitmap2, appCompatActivity, function2, null);
        d = i.d(lifecycleCoroutineScope, i02, null, (Function2)object, 2, null);
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object u(InputStream var1_1, Context var2_2, String var3_3, String var4_4, boolean var5_5, Continuation var6_6) {
        block18: {
            block20: {
                var7_7 = var1_1;
                var8_8 = var6_6;
                var9_15 = var6_6 instanceof FileHelper$saveToAlbum$1;
                if (!var9_15) ** GOTO lbl-1000
                var10_16 = var6_6;
                var10_16 = (FileHelper$saveToAlbum$1)var6_6;
                var11_17 = var10_16.label;
                var12_18 = -1 << -1;
                var13_19 = var11_17 & var12_18;
                if (var13_19 != 0) {
                    var10_16.label = var11_17 -= var12_18;
                } else lbl-1000:
                // 2 sources

                {
                    var10_16 = new FileHelper$saveToAlbum$1(this, (Continuation)var8_8);
                }
                var8_8 = var10_16.result;
                var14_20 = IntrinsicsKt.f();
                var12_18 = var10_16.label;
                var13_19 = 1;
                if (var12_18 == 0) break block20;
                if (var12_18 != var13_19) {
                    var8_8 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var8_8;
                }
                var7_7 = (Closeable)var10_16.L$2;
                var14_20 = (Closeable)var10_16.L$1;
                var10_16 = (Uri)var10_16.L$0;
                try {
                    ResultKt.b(var8_8);
                    ** GOTO lbl-1000
                }
                catch (Throwable var8_9) {
                    var10_16 = var8_9;
                    ** GOTO lbl81
                }
            }
            ResultKt.b(var8_8);
            var8_8 = var2_2.getContentResolver();
            var15_21 = new FileHelper$a(null, var13_19, null);
            Intrinsics.e(var8_8);
            var16_22 = var3_3;
            var17_23 = var4_4;
            var16_22 = this.n((ContentResolver)var8_8, var3_3, var4_4, (FileHelper$a)var15_21);
            if (var16_22 == null) {
                var1_1 = var8_8 = lg.a.a;
                var2_2 = "FileHelper";
                var3_3 = "insert: error: uri == null";
                var5_5 = 4;
                a$a.f((a$a)var8_8, (String)var2_2, var3_3, false, (int)var5_5, null);
                return null;
            }
            var17_23 = this.o((Uri)var16_22, (ContentResolver)var8_8);
            if (var17_23 == null) {
                return null;
            }
            var18_24 = 2;
            ByteStreamsKt.b((InputStream)var1_1, (OutputStream)var17_23, 0, var18_24, null);
            var19_25 = FileHelper.a;
            var15_21 = var15_21.a();
            var19_25.h((Uri)var16_22, (Context)var2_2, (ContentResolver)var8_8, (File)var15_21);
            var8_8 = y0.c();
            var18_24 = (int)var5_5;
            var15_21 = new FileHelper$saveToAlbum$2$1$1(var5_5, null);
            var10_16.L$0 = var16_22;
            var10_16.L$1 = var17_23;
            var10_16.L$2 = var7_7;
            var10_16.label = var13_19;
            var8_8 = i.g((CoroutineContext)var8_8, (Function2)var15_21, (Continuation)var10_16);
            if (var8_8 == var14_20) {
                return var14_20;
            }
            var10_16 = var16_22;
            var14_20 = var17_23;
            {
                catch (Throwable var8_11) {
                    var10_16 = var8_11;
                    var14_20 = var17_23;
                    break block19;
                }
            }
lbl-1000:
            // 2 sources

            {
                var8_8 = Unit.a;
            }
            ** try [egrp 3[TRYBLOCK] [14 : 410->414)] { 
lbl-1000:
            // 1 sources

            {
                catch (Throwable var8_10) {
                    var7_7 = var8_10;
                    break block18;
                }
            }
lbl-1000:
            // 1 sources

            {
                block19: {
                    CloseableKt.a((Closeable)var7_7, null);
                    CloseableKt.a((Closeable)var14_20, null);
                    return var10_16;
                }
                try {
                    throw var10_16;
                }
                catch (Throwable var8_12) {}
                var15_21 = var8_12;
                {
                    CloseableKt.a((Closeable)var7_7, (Throwable)var10_16);
                    throw var8_12;
                }
            }
        }
        try {
            throw var7_7;
        }
        catch (Throwable var8_13) {
            var10_16 = var8_13;
            CloseableKt.a((Closeable)var14_20, (Throwable)var7_7);
            throw var8_13;
        }
    }

    public static /* synthetic */ Uri v(FileHelper fileHelper, Bitmap bitmap2, Context context, String string2, String string3, int n8, int n9, Object object) {
        int n10 = n9 & 4;
        if (n10 != 0) {
            string3 = "MovieBox";
        }
        String string4 = string3;
        int n11 = n9 & 8;
        if (n11 != 0) {
            n8 = 75;
        }
        return fileHelper.t(bitmap2, context, string2, string4, n8);
    }

    public final void f(File object, Context object2, String string2, String string3, boolean bl) {
        Intrinsics.h(object, "file");
        Intrinsics.h(object2, "context");
        Object object3 = "fileName";
        Intrinsics.h(string2, (String)object3);
        object3 = Result.Companion;
        object3 = y0.b();
        n0 n02 = o0.a((CoroutineContext)object3);
        object3 = new FileHelper$copyToAlbumAsync$1$1(this, (File)object, (Context)object2, string2, string3, bl, null);
        int n8 = 3;
        object = i.d(n02, null, null, (Function2)object3, n8, null);
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object4 = ResultKt.a(throwable);
            Result.constructor-impl(object4);
        }
    }

    public final String j(String object) {
        String string2;
        int n8;
        CharSequence charSequence = ".jpg";
        if (object == null) {
            long l8 = System.currentTimeMillis();
            object = new StringBuilder();
            ((StringBuilder)object).append(l8);
            ((StringBuilder)object).append((String)charSequence);
            return ((StringBuilder)object).toString();
        }
        ApplicationInfo applicationInfo = ((Context)Utils.a()).getApplicationInfo();
        int n9 = applicationInfo.uid;
        Object object2 = new Regex("[?]");
        int n10 = 0;
        object = ((Regex)object2).split((CharSequence)object, 0);
        int n11 = object.isEmpty();
        int n12 = 1;
        if (n11 == 0) {
            n11 = object.size();
            object2 = object.listIterator(n11);
            while ((n8 = object2.hasPrevious()) != 0) {
                string2 = (String)object2.previous();
                n8 = string2.length();
                if (n8 == 0) continue;
                object = (Iterable)object;
                n11 = object2.nextIndex() + n12;
                object = CollectionsKt.K0((Iterable)object, n11);
                break;
            }
        } else {
            object = CollectionsKt.l();
        }
        object = (Collection)object;
        object2 = new String[]{};
        object = object.toArray((T[])object2);
        n11 = ((String[])object).length;
        if (n11 == 0) {
            n11 = n12;
        } else {
            n11 = 0;
            object2 = null;
        }
        if (n11 == 0) {
            object = object[0];
            string2 = "/";
            object2 = new Regex(string2);
            n11 = (object = ((Regex)object2).split((CharSequence)object, 0)).isEmpty() ? 1 : 0;
            if (n11 == 0) {
                n11 = object.size();
                object2 = object.listIterator(n11);
                while ((n8 = (int)(object2.hasPrevious() ? 1 : 0)) != 0) {
                    string2 = (String)object2.previous();
                    n8 = string2.length();
                    if (n8 == 0) continue;
                    object = (Iterable)object;
                    n11 = object2.nextIndex() + n12;
                    object = CollectionsKt.K0((Iterable)object, n11);
                    break;
                }
            } else {
                object = CollectionsKt.l();
            }
            object = (Collection)object;
            object2 = new String[]{};
            object = (String[])object.toArray((T[])object2);
            n11 = ((Object)object).length;
            if (n11 == 0) {
                n10 = n12;
            }
            if (n10 == 0) {
                int n13 = ((Object)object).length - n12;
                object = object[n13];
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(n9);
                ((StringBuilder)charSequence).append("_");
                ((StringBuilder)charSequence).append((String)object);
                return ((StringBuilder)charSequence).toString();
            }
        }
        long l9 = System.currentTimeMillis();
        object = new StringBuilder();
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append((String)charSequence);
        return ((StringBuilder)object).toString();
    }

    public final int l() {
        return c;
    }

    public final File m(String string2) {
        Intrinsics.h(string2, "fileName");
        File file = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        String string3 = File.separator;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MovieBox");
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        File file2 = new File(file, string2);
        return file2;
    }

    public final Uri n(ContentResolver contentResolver, String string2, String string3, FileHelper$a fileHelper$a) {
        Object object;
        FileHelper fileHelper = this;
        ContentResolver contentResolver2 = contentResolver;
        Object object2 = string2;
        Object object3 = string3;
        Object object4 = fileHelper$a;
        Intrinsics.h(contentResolver, "<this>");
        Intrinsics.h(string2, "fileName");
        ContentValues contentValues = new ContentValues();
        Object object5 = a.k(string2);
        if (object5 != null) {
            object = "mime_type";
            contentValues.put((String)object, (String)object5);
        }
        long l8 = System.currentTimeMillis();
        long l9 = 1000;
        Long l10 = l8 /= l9;
        contentValues.put("date_added", l10);
        object5 = l8;
        object = "date_modified";
        contentValues.put((String)object, (Long)object5);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        l10 = null;
        Object object6 = "_display_name";
        int n10 = 1;
        if (n8 >= n9) {
            if (object3 != null) {
                object4 = b;
                object5 = new StringBuilder();
                ((StringBuilder)object5).append((String)object4);
                object4 = "/";
                ((StringBuilder)object5).append((String)object4);
                ((StringBuilder)object5).append((String)object3);
                object3 = ((StringBuilder)object5).toString();
            } else {
                object3 = b;
            }
            contentValues.put((String)object6, (String)object2);
            contentValues.put("relative_path", (String)object3);
            object2 = n10;
            contentValues.put("is_pending", (Integer)object2);
            object2 = MediaStore.Images.Media.getContentUri("external_primary");
            object3 = "getContentUri(...)";
            Intrinsics.g(object2, (String)object3);
        } else {
            Object object7;
            int n11;
            object5 = Environment.getExternalStoragePublicDirectory(b);
            if (object3 != null) {
                object5 = object = new File((File)object5, (String)object3);
            }
            if ((n11 = ((File)object5).exists()) == 0 && (n11 = ((File)object5).mkdirs()) == 0) {
                a$a.f(lg.a.a, "FileHelper", "save: error: can't create Pictures directory", false, 4, null);
                return null;
            }
            object3 = new File((File)object5, (String)object2);
            object2 = FilesKt.x((File)object3);
            object = FilesKt.w((File)object3);
            Object object8 = ((File)object3).getAbsolutePath();
            String string4 = "getAbsolutePath(...)";
            Intrinsics.g(object8, string4);
            object8 = fileHelper.p(contentResolver2, (String)object8);
            while (object8 != null) {
                n11 = n10 + 1;
                object8 = new StringBuilder();
                ((StringBuilder)object8).append((String)object2);
                String string5 = "(";
                ((StringBuilder)object8).append(string5);
                ((StringBuilder)object8).append(n10);
                ((StringBuilder)object8).append(").");
                ((StringBuilder)object8).append((String)object);
                object7 = ((StringBuilder)object8).toString();
                object8 = new File((File)object5, (String)object7);
                object7 = ((File)object8).getAbsolutePath();
                Intrinsics.g(object7, string4);
                object7 = fileHelper.p(contentResolver2, (String)object7);
                n10 = n11;
                object3 = object8;
                object8 = object7;
            }
            object2 = ((File)object3).getName();
            contentValues.put((String)object6, (String)object2);
            object2 = ((File)object3).getAbsolutePath();
            object6 = lg.a.a;
            object5 = new StringBuilder();
            object = "save file: ";
            ((StringBuilder)object5).append((String)object);
            ((StringBuilder)object5).append((String)object2);
            object8 = ((StringBuilder)object5).toString();
            int n12 = 4;
            object7 = "FileHelper";
            string4 = null;
            a$a.v((a$a)object6, (String)object7, (String)object8, false, n12, null);
            object5 = "_data";
            contentValues.put((String)object5, (String)object2);
            if (object4 != null) {
                ((FileHelper$a)object4).b((File)object3);
            }
            object2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            object3 = "EXTERNAL_CONTENT_URI";
            Intrinsics.g(object2, (String)object3);
        }
        try {
            return contentResolver2.insert((Uri)object2, contentValues);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public final void r(AppCompatActivity appCompatActivity, Bitmap bitmap2, String string2, Function2 function2) {
        Intrinsics.h(appCompatActivity, "activity");
        Object object = "fileName";
        Intrinsics.h(string2, (String)object);
        if (bitmap2 == null) {
            return;
        }
        object = new a(appCompatActivity, string2, bitmap2, function2);
        this.d(appCompatActivity, (Function0)object);
    }

    public final Uri t(Bitmap object, Context context, String object2, String object3, int n8) {
        FileHelper fileHelper;
        Intrinsics.h(object, "<this>");
        Intrinsics.h(context, "context");
        Intrinsics.h(object2, "fileName");
        Intrinsics.h(object3, "relativePath");
        ContentResolver contentResolver = context.getContentResolver();
        int n9 = 1;
        FileHelper$a fileHelper$a = new FileHelper$a(null, n9, null);
        Intrinsics.e(contentResolver);
        object3 = this.n(contentResolver, (String)object2, (String)object3, fileHelper$a);
        if (object3 == null) {
            a$a.f(lg.a.a, "FileHelper", "insert: error: uri == null", false, 4, null);
            return null;
        }
        OutputStream outputStream = this.o((Uri)object3, contentResolver);
        if (outputStream == null) {
            return null;
        }
        try {
            fileHelper = a;
        }
        catch (Throwable throwable) {
            try {
                throw throwable;
            }
            catch (Throwable throwable2) {
                CloseableKt.a(outputStream, throwable);
                throw throwable2;
            }
        }
        object2 = fileHelper.i((String)object2);
        ((Bitmap)object).compress((Bitmap.CompressFormat)((Object)object2), n8, outputStream);
        object = fileHelper$a.a();
        fileHelper.h((Uri)object3, context, contentResolver, (File)object);
        object = Unit.a;
        CloseableKt.a(outputStream, null);
        return object3;
    }
}

