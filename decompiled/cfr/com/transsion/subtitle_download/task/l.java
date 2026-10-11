/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import android.content.Context;
import android.net.Uri;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.b;
import com.transsion.subtitle_download.task.j;
import com.transsion.subtitle_download.task.k;
import com.transsion.subtitle_download.utils.a;
import com.transsion.subtitle_download.utils.e;
import java.io.File;
import java.util.Collection;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.Response;

public final class l
extends b {
    public static /* synthetic */ Unit m(SubtitleDownloadTable subtitleDownloadTable, String string2, l l8) {
        return l.p(subtitleDownloadTable, string2, l8);
    }

    public static /* synthetic */ Unit n(SubtitleDownloadTable subtitleDownloadTable, int n8) {
        return l.o(subtitleDownloadTable, n8);
    }

    private static final Unit o(SubtitleDownloadTable subtitleDownloadTable, int n8) {
        SubtitleDownloadManager.a.p(n8, subtitleDownloadTable);
        return Unit.a;
    }

    private static final Unit p(SubtitleDownloadTable object, String string2, l object2) {
        ((SubtitleDownloadTable)object).setZipPath(string2);
        Object object3 = SubtitleDownloadDatabase.p;
        Object object4 = Utils.a();
        Intrinsics.g(object4, "getApp(...)");
        ((SubtitleDownloadDatabase$d)object3).b((Context)object4).l0().f((SubtitleDownloadTable)object);
        object3 = com.transsion.subtitle_download.utils.b.a;
        object2 = ((b)object2).l();
        object = ((SubtitleDownloadTable)object).getSubtitleInfo();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object2);
        ((StringBuilder)object4).append(" --> disposeOnResponse() --> \u538b\u7f29\u6587\u4ef6\u4fdd\u5b58\u5728 = ");
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(" -- getSubtitleInfo = ");
        ((StringBuilder)object4).append((String)object);
        object = ((StringBuilder)object4).toString();
        ((com.transsion.subtitle_download.utils.b)object3).a((String)object);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean q(SubtitleDownloadTable subtitleDownloadTable) {
        Object object;
        Object object2;
        block5: {
            Throwable throwable2;
            block4: {
                int n8;
                block3: {
                    object2 = e.a;
                    n8 = ((e)object2).j(subtitleDownloadTable);
                    if (n8 != 0) {
                        object2 = com.transsion.subtitle_download.utils.b.a;
                        Object object3 = this.l();
                        CharSequence charSequence = new StringBuilder();
                        charSequence.append((String)object3);
                        charSequence.append(" --> parseFileCharsetName() --> \u5b57\u5e55\u538b\u7f29\u5305\u4e0b\u8f7d\u6210\u529f --> \u5f00\u59cb\u89e3\u6790\u5b57\u5e55\u6587\u4ef6\u7684\u7f16\u7801\u683c\u5f0f --> \u6210\u529f --> \u4fdd\u5b58\u72b6\u6001\u5230\u6570\u636e\u5e93");
                        object3 = charSequence.toString();
                        ((com.transsion.subtitle_download.utils.b)object2).a((String)object3);
                        n8 = 5;
                        subtitleDownloadTable.setStatus(n8);
                        object2 = SubtitleDownloadDatabase.p;
                        object3 = Utils.a();
                        charSequence = "getApp(...)";
                        Intrinsics.g(object3, (String)charSequence);
                        ((SubtitleDownloadDatabase$d)object2).b((Context)object3).l0().f(subtitleDownloadTable);
                        object2 = SubtitleDownloadManager.a;
                        ((SubtitleDownloadManager)object2).n(subtitleDownloadTable);
                        return true;
                    }
                    try {
                        object2 = Result.Companion;
                        object = subtitleDownloadTable.getPath();
                        if (object != null) break block3;
                        object = "";
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object2 = new File((String)object);
                n8 = ((File)object2).delete();
                object2 = n8 != 0;
                Result.constructor-impl(object2);
                break block5;
            }
            object = Result.Companion;
            object2 = ResultKt.a(throwable2);
            Result.constructor-impl(object2);
        }
        object = this.l();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> parseFileCharsetName() --> \u89e3\u6790\u5b57\u5e55\u6587\u4ef6\u7684\u7f16\u7801\u683c\u5f0f\u5931\u8d25 --> \u5220\u9664\u5b57\u5e55\u6587\u4ef6");
        object = stringBuilder.toString();
        object2 = new RuntimeException((String)object);
        this.h(subtitleDownloadTable, (Exception)object2);
        return false;
    }

    private final boolean r(SubtitleDownloadTable subtitleDownloadTable) {
        boolean bl;
        StringBuilder stringBuilder;
        String string2;
        SubtitleDownloadManager.a.r(subtitleDownloadTable);
        Object object = subtitleDownloadTable.getZipPath();
        Object object2 = com.transsion.subtitle_download.utils.b.a;
        Object object3 = this.l();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(" --> unGzZip() --> \u5b57\u5e55\u538b\u7f29\u5305\u4e0b\u8f7d\u6210\u529f --> \u5f00\u59cb\u89e3\u538b\u7f29 .... zipPath = ");
        ((StringBuilder)object4).append((String)object);
        object3 = ((StringBuilder)object4).toString();
        ((com.transsion.subtitle_download.utils.b)object2).a((String)object3);
        int n8 = subtitleDownloadTable.getEp();
        if (n8 > 0) {
            object3 = b.a.c();
            char bl2 = File.separatorChar;
            string2 = subtitleDownloadTable.getSubjectFileName();
            int n9 = subtitleDownloadTable.getSe();
            int n10 = subtitleDownloadTable.getEp();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append((String)object3);
            stringBuilder2.append(bl2);
            stringBuilder2.append(string2);
            stringBuilder2.append("_S");
            stringBuilder2.append(n9);
            stringBuilder2.append("_E");
            stringBuilder2.append(n10);
            object3 = stringBuilder2.toString();
        } else {
            object3 = b.a.c();
            char c9 = File.separatorChar;
            string2 = subtitleDownloadTable.getSubjectFileName();
            stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(c9);
            stringBuilder.append(string2);
            object3 = stringBuilder.toString();
        }
        e.a.a((String)object3);
        char c10 = File.separatorChar;
        string2 = subtitleDownloadTable.getName();
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(c10);
        stringBuilder.append(string2);
        object3 = stringBuilder.toString();
        object4 = com.transsion.subtitle_download.utils.a.a;
        string2 = subtitleDownloadTable.getZipPath();
        boolean bl2 = ((a)object4).a(string2, (String)object3);
        if (bl2) {
            string2 = this.l();
            stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> unGzZip() --> \u5b57\u5e55\u538b\u7f29\u5305\u4e0b\u8f7d\u6210\u529f --> \u5f00\u59cb\u89e3\u538b\u7f29 --> \u89e3\u538b\u7f29\u6210\u529f");
            string2 = stringBuilder.toString();
            ((com.transsion.subtitle_download.utils.b)object2).a(string2);
            subtitleDownloadTable.setPath((String)object3);
            bl = true;
        } else {
            string2 = this.l();
            stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> unGzZip() --> \u5b57\u5e55\u538b\u7f29\u6587\u4ef6\u89e3\u538b\u5931\u8d25");
            string2 = stringBuilder.toString();
            object3 = new RuntimeException(string2);
            this.h(subtitleDownloadTable, (Exception)object3);
            bl = false;
            subtitleDownloadTable = null;
        }
        object3 = Result.Companion;
        object3 = new File((String)object);
        ((File)object3).delete();
        object = this.l();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        object = " --> unGzZip() --> result = ";
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(bl2);
        object = " -- \u65e0\u8bba\u6210\u529f\u5931\u8d25\uff0c\u90fd\u5220\u9664\u538b\u7f29\u5305 -- \u8fd9\u91cc\u4fee\u6539\u6210\u5220\u9664\u538b\u7f29\u7f13\u5b58\u6587\u4ef6\u5939\u91cc\u9762\u7684\u6240\u6709\u6587\u4ef6";
        ((StringBuilder)object3).append((String)object);
        object = ((StringBuilder)object3).toString();
        ((com.transsion.subtitle_download.utils.b)object2).a((String)object);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object5 = ResultKt.a(throwable);
            Result.constructor-impl(object5);
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void i(Response var1_1, SubtitleDownloadTable var2_2) {
        Intrinsics.h(var1_1, "response");
        var3_3 = "dbBean";
        Intrinsics.h(var2_2, (String)var3_3);
        var4_4 = var1_1.code();
        var5_5 = 200;
        if (var5_5 <= var4_4 && var4_4 < (var5_5 = 300)) {
            var3_3 = var1_1.headers();
            var7_8 = var3_3.get((String)(var6_6 = "Content-Disposition"));
            if (var7_8 != null) {
                var8_10 = new String[]{"filename="};
                var9_11 = 6;
                var10_12 = null;
                var3_3 = StringsKt.S0((CharSequence)var7_8, (String[])var8_10, false, 0, var9_11, null);
            } else {
                var4_4 = 0;
                var3_3 = null;
            }
            var6_6 = com.transsion.subtitle_download.utils.b.a;
            var7_8 = this.l();
            var11_13 = var1_1.code();
            var10_12 = new StringBuilder();
            var10_12.append((String)var7_8);
            var10_12.append(" --> disposeOnResponse() --> \u8bf7\u6c42\u6210\u529f --> response.code = ");
            var10_12.append((int)var11_13);
            var10_12.append(" -- list = ");
            var10_12.append(var3_3);
            var7_8 = var10_12.toString();
            var6_6.a((String)var7_8);
            if (var3_3 != null) {
                var7_8 = var3_3;
                var7_8 = (Collection)var3_3;
                var12_14 = (char)var7_8.isEmpty();
                var11_13 = '\u0001';
                if ((var12_14 ^= var11_13) == var11_13 && (var12_14 = var3_3.size()) > var11_13) {
                    var3_3 = Uri.decode((String)var3_3.get(var11_13)).toString();
                    var7_8 = new Regex("[\\\\/:*?\"<>|]");
                    var8_10 = "";
                    var3_3 = var7_8.replace((CharSequence)var3_3, (String)var8_10);
                    var7_8 = b.a.d();
                    var11_13 = File.separatorChar;
                    var10_12 = new StringBuilder();
                    var10_12.append((String)var7_8);
                    var10_12.append(var11_13);
                    var10_12.append((String)var3_3);
                    var3_3 = var10_12.toString();
lbl53:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
            }
            var3_3 = b.a.d();
            var12_14 = File.separatorChar;
            var8_10 = Uri.decode(var2_2.getName());
            var11_13 = var8_10.hashCode();
            var10_12 = new StringBuilder();
            var10_12.append((String)var3_3);
            var10_12.append(var12_14);
            var10_12.append((int)var11_13);
            var3_3 = var10_12.toString();
            ** continue;
            var10_12 = var3_3;
            var3_3 = var1_1.body();
            var13_15 = var3_3 != null ? var3_3.contentLength() : 0L;
            var15_16 = new j(var2_2);
            var16_17 = new k(var2_2, (String)var10_12, this);
            var7_8 = this;
            var8_10 = var1_1;
            var17_18 = this.j((Response)var1_1, (String)var10_12, var13_15, var2_2, var15_16, var16_17);
            if (!var17_18) {
                return;
            }
            var17_18 = this.r(var2_2);
            if (!var17_18) {
                return;
            }
            var17_18 = this.q(var2_2);
            if (!var17_18) {
                return;
            }
            var1_1 = "--------------------------------------------------------------------";
            var6_6.b((String)var1_1);
        } else {
            var6_7 = this.l();
            var17_19 = var1_1.code();
            var7_9 = new StringBuilder();
            var7_9.append(var6_7);
            var6_7 = " --> disposeOnResponse() --> \u641c\u7d22\u5b57\u5e55\u63a5\u53e3\u8bf7\u6c42\u5931\u8d25 --> response.code = ";
            var7_9.append(var6_7);
            var7_9.append(var17_19);
            var1_1 = var7_9.toString();
            var3_3 = new RuntimeException((String)var1_1);
            this.h(var2_2, (Exception)var3_3);
        }
    }
}

