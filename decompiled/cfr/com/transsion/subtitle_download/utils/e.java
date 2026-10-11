/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import androidx.appcompat.app.h;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.m;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.b;
import java.io.File;
import java.util.Locale;
import java.util.Random;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n0.d;
import sz.a;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    private final String d() {
        String string2 = e.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "directoryPath");
        File file = new File(string2);
        boolean bl = file.exists();
        if (!bl) {
            file.mkdirs();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(String object) {
        Object object2;
        Object object3;
        Object object4;
        block4: {
            Throwable throwable2;
            block3: {
                boolean bl;
                try {
                    object4 = Result.Companion;
                    object3 = object == null ? "" : object;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
                object4 = new File((String)object3);
                boolean bl2 = ((File)object4).exists();
                object4 = bl2 ? ((bl = ((File)object4).delete()) ? "\u6587\u4ef6\u5220\u9664\u6210\u529f" : "\u6587\u4ef6\u5220\u9664\u5931\u8d25") : "\u6587\u4ef6\u4e0d\u5b58\u5728";
                object3 = b.a;
                object2 = a;
                object2 = super.d();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object2);
                object2 = " --> deleteFile() --> ";
                stringBuilder.append((String)object2);
                stringBuilder.append((String)object4);
                object4 = " --> path = ";
                stringBuilder.append((String)object4);
                stringBuilder.append((String)object);
                object = stringBuilder.toString();
                ((b)object3).a((String)object);
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block4;
            }
            object4 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object4 = b.a;
        object3 = a.d();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object3);
        object3 = " --> deleteFile() --> \u5220\u9664\u6587\u4ef6\u53d1\u751f\u5f02\u5e38 --> it = ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(object);
        object = ((StringBuilder)object2).toString();
        ((b)object4).b((String)object);
    }

    public final String c(int n8) {
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i8 = 0; i8 < n8; ++i8) {
            char c9 = random.nextInt(62);
            String string2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
            c9 = string2.charAt(c9);
            stringBuilder.append(c9);
        }
        return stringBuilder.toString();
    }

    public final String e() {
        return "en";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String f() {
        Object object;
        Object object2;
        block8: {
            Throwable throwable2;
            block7: {
                Object object3;
                int n8;
                block6: {
                    block5: {
                        try {
                            object2 = Result.Companion;
                            object2 = SubtitleDownloadManager.a;
                            object2 = ((SubtitleDownloadManager)object2).g();
                            int n9 = Build.VERSION.SDK_INT;
                            n8 = 24;
                            if (n9 < n8) break block5;
                            object = Utils.a();
                            object = ((Context)object).getResources();
                            object = ((Resources)object).getConfiguration();
                            object = h.a((Configuration)object);
                            n8 = 0;
                            object3 = null;
                            object = d.a((LocaleList)object, 0);
                            break block6;
                        }
                        catch (Throwable throwable2) {
                            break block7;
                        }
                    }
                    object = Utils.a();
                    object = ((Context)object).getResources();
                    object = ((Resources)object).getConfiguration();
                    object = ((Configuration)object).locale;
                }
                object3 = ((Locale)object).getLanguage();
                n8 = Intrinsics.c(object3, object2) ? 1 : 0;
                if (n8 == 0 && object2 != null && (n8 = object2.length()) > 0) {
                    object = ((Locale)object).getCountry();
                    object3 = new Locale((String)object2, (String)object);
                    object2 = ((Locale)object3).getLanguage();
                } else {
                    object2 = ((Locale)object).getLanguage();
                }
                object2 = Result.constructor-impl(object2);
                break block8;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return (String)object2;
        }
        object2 = "";
        return (String)object2;
    }

    public final String g() {
        long l8 = System.currentTimeMillis();
        String string2 = this.c(10);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(l8);
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        return lh.a.a.a(string3);
    }

    public final File h(String string2, String string3) {
        boolean bl;
        int n8;
        Intrinsics.h(string2, "directory");
        Intrinsics.h(string3, "fileName");
        int n9 = 2;
        char c9 = '.';
        String string4 = StringsKt.k1(string3, c9, null, n9, null);
        CharSequence charSequence = "";
        Object object = StringsKt.c1(string3, c9, (String)charSequence);
        int n10 = object.length();
        if (n10 > 0) {
            charSequence = new StringBuilder();
            String string5 = ".";
            ((StringBuilder)charSequence).append(string5);
            ((StringBuilder)charSequence).append((String)object);
            charSequence = ((StringBuilder)charSequence).toString();
        }
        object = new File(string2, string3);
        n10 = n8 = 1;
        while (bl = ((File)object).exists()) {
            CharSequence charSequence2 = new StringBuilder();
            charSequence2.append(string4);
            String string6 = "_";
            charSequence2.append(string6);
            charSequence2.append(n10);
            charSequence2.append((String)charSequence);
            charSequence2 = charSequence2.toString();
            object = new File(string2, (String)charSequence2);
            n10 += n8;
        }
        return object;
    }

    public final boolean i(String string2) {
        boolean bl;
        if (string2 != null) {
            File file = new File(string2);
            bl = file.exists();
        } else {
            bl = false;
            string2 = null;
        }
        return bl;
    }

    public final boolean j(SubtitleDownloadTable subtitleDownloadTable) {
        int n8;
        block17: {
            Object object;
            boolean bl;
            n8 = 1;
            Intrinsics.h(subtitleDownloadTable, "subtitleBean");
            Object object2 = subtitleDownloadTable.getPath();
            if (object2 == null) {
                object2 = "";
            }
            if (!(bl = ((File)(object = new File((String)object2))).exists())) {
                return false;
            }
            object = subtitleDownloadTable.getPath();
            Intrinsics.e(object);
            object = m.b((String)object);
            object2 = new boolean[n8];
            object2[0] = n8;
            object = sz.a.b((byte[])object, (boolean[])object2);
            object2 = b.a;
            String string2 = this.d();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            string2 = " --> parseFileCharsetName() --> fileCharsetName = ";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            string2 = stringBuilder.toString();
            ((b)object2).a(string2);
            Intrinsics.e(object);
            int n9 = object.length();
            if (n9 <= 0) break block17;
            try {
                subtitleDownloadTable.setFileCharsetName((String)object);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                n8 = 0;
            }
        }
        return n8 != 0;
    }
}

