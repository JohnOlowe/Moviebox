/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import android.content.Context;
import android.os.Environment;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.a;
import com.transsion.subtitle_download.task.b$a;
import com.transsion.subtitle_download.task.b$b;
import com.transsion.subtitle_download.utils.e;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.Response;

public abstract class b {
    public static final b$a a;
    private static final String b;
    private static final String c;
    private static final Lazy d;

    static {
        String string2 = null;
        Object object = new b$a(null);
        a = object;
        object = Utils.a();
        String string3 = Environment.DIRECTORY_DOWNLOADS;
        object = (object = ((Context)object).getExternalFilesDir(string3)) != null ? ((File)object).getAbsolutePath() : null;
        char c9 = File.separatorChar;
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append(c9);
        charSequence.append("subtitle");
        b = charSequence.toString();
        object = Utils.a();
        charSequence = Environment.DIRECTORY_DOWNLOADS;
        object = ((Context)object).getExternalFilesDir((String)charSequence);
        if (object != null) {
            string2 = ((File)object).getAbsolutePath();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(c9);
        ((StringBuilder)object).append("subtitle_zip");
        c = ((StringBuilder)object).toString();
        object = new a();
        d = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ OkHttpClient a() {
        return com.transsion.subtitle_download.task.b.f();
    }

    public static final /* synthetic */ void b(b b9, Response response, SubtitleDownloadTable subtitleDownloadTable, Function0 function0) {
        b9.g(response, subtitleDownloadTable, function0);
    }

    public static final /* synthetic */ Lazy c() {
        return d;
    }

    public static final /* synthetic */ String d() {
        return b;
    }

    public static final /* synthetic */ String e() {
        return c;
    }

    private static final OkHttpClient f() {
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long l8 = 30;
        return okHttpClient$Builder.connectTimeout(l8, timeUnit).writeTimeout(l8, timeUnit).readTimeout(l8, timeUnit).cache(null).build();
    }

    private final void g(Response object, SubtitleDownloadTable subtitleDownloadTable, Function0 function0) {
        object = ((Response)object).message();
        RuntimeException runtimeException = new RuntimeException((String)object);
        this.h(subtitleDownloadTable, runtimeException);
        function0.invoke();
    }

    public final void h(SubtitleDownloadTable subtitleDownloadTable, Exception exception) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        Intrinsics.h(exception, "e");
        int n8 = subtitleDownloadTable.getFailCount() + 1;
        subtitleDownloadTable.setFailCount(n8);
        Object object = com.transsion.subtitle_download.utils.b.a;
        Object object2 = this.l();
        String string2 = exception.getMessage();
        String string3 = subtitleDownloadTable.getSubtitleInfo();
        int n9 = subtitleDownloadTable.getFailCount();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> disposeOnFailure() --> e = ");
        stringBuilder.append(string2);
        stringBuilder.append(" -- getSubtitleInfo = ");
        stringBuilder.append(string3);
        stringBuilder.append(" --> dbBean.failCount = ");
        stringBuilder.append(n9);
        object2 = stringBuilder.toString();
        ((com.transsion.subtitle_download.utils.b)object).b((String)object2);
        subtitleDownloadTable.setStatus(6);
        int n10 = subtitleDownloadTable.getType();
        int n11 = 2;
        string3 = "getApp(...)";
        if (n10 != n11 && (n10 = subtitleDownloadTable.getType()) != (n11 = 4) && (n10 = subtitleDownloadTable.getType()) != (n11 = 5) && (n10 = subtitleDownloadTable.getFailCount()) <= n11) {
            object = SubtitleDownloadDatabase.p;
            object2 = Utils.a();
            Intrinsics.g(object2, string3);
            object = ((SubtitleDownloadDatabase$d)object).b((Context)object2).l0();
            object.f(subtitleDownloadTable);
        } else {
            object2 = this.l();
            string2 = subtitleDownloadTable.getSubtitleInfo();
            n9 = subtitleDownloadTable.getFailCount();
            stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> disposeOnFailure() --> delete(dbBean) --> \u5982\u679c\u662f\u641c\u7d22\u5b57\u5e55\uff0c\u4e0b\u8f7d\u5931\u8d25\u5c31\u4ece\u6570\u636e\u5e93\u79fb\u9664 --> getSubtitleInfo = ");
            stringBuilder.append(string2);
            stringBuilder.append(" --> failCount = ");
            stringBuilder.append(n9);
            object2 = stringBuilder.toString();
            ((com.transsion.subtitle_download.utils.b)object).b((String)object2);
            object = SubtitleDownloadDatabase.p;
            object2 = Utils.a();
            Intrinsics.g(object2, string3);
            object = ((SubtitleDownloadDatabase$d)object).b((Context)object2).l0();
            object.g(subtitleDownloadTable);
        }
        SubtitleDownloadManager.a.o(exception, subtitleDownloadTable);
    }

    public abstract void i(Response var1, SubtitleDownloadTable var2);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean j(Response var1_1, String var2_4, long var3_7, SubtitleDownloadTable var5_8, Function1 var6_9, Function0 var7_10) {
        block21: {
            Intrinsics.h(var1_1, "response");
            Intrinsics.h(var2_4, "destination");
            Intrinsics.h(var5_8, "dbBean");
            Intrinsics.h(var6_9, "progressCallback");
            var8_11 = "completeCallback";
            Intrinsics.h(var7_10, (String)var8_11);
            var9_12 = 0L;
            var11_13 = var3_7 == var9_12 ? 0 : (var3_7 < var9_12 ? -1 : 1);
            var12_14 = 0;
            if (var11_13 <= 0 && (var11_13 = (long)var5_8.isOpenSbNewApi()) == false) {
                var2_4 = this.l();
                var6_9 = new StringBuilder();
                var6_9.append((String)var2_4);
                var6_9.append(" --> disposeOutputStream --> length <= 0 --> length = ");
                var6_9.append(var3_7);
                var2_4 = var6_9.toString();
                var1_1 = new RuntimeException((String)var2_4);
                this.h(var5_8, (Exception)var1_1);
                return false;
            }
            var8_11 = e.a;
            var13_15 = com.transsion.subtitle_download.task.b.b;
            var8_11.a((String)var13_15);
            var13_15 = com.transsion.subtitle_download.task.b.c;
            var8_11.a((String)var13_15);
            var1_1 = var1_1.body();
            var11_13 = 0;
            var8_11 = null;
            var1_1 = var1_1 != null ? var1_1.byteStream() : null;
            {
                block22: {
                    catch (Exception var1_2) {
                        break block21;
                    }
                    var13_15 = new FileOutputStream((String)var2_4);
                    var14_19 = 102400;
                    {
                        block23: {
                            catch (Throwable var2_6) {
                                break block22;
                            }
                            try {
                                var2_4 = new byte[var14_19];
                                var15_20 = 2;
                                var5_8.setStatus(var15_20);
                                var15_20 = 0;
                                var16_21 = 0;
lbl47:
                                // 3 sources

                                while (true) {
                                    var17_22 = 1;
                                    var18_23 = 1.4E-45f;
                                    if (var1_1 != null) {
                                        var15_20 = var1_1.read((byte[])var2_4);
                                        var19_24 = -1;
                                    }
                                    ** GOTO lbl-1000
                                    break;
                                }
                            }
                            catch (Throwable var2_5) {
                                break block23;
                            }
                            var20_25 = 0.0f / 0.0f;
                            if (var15_20 == var19_24) {
                                var19_24 = var17_22;
                                var20_25 = var18_23;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var19_24 = 0;
                                var20_25 = 0.0f;
                            }
                            if (var19_24 != 0) ** GOTO lbl80
                            {
                                var13_15.write((byte[])var2_4, 0, var15_20);
                            }
                            var18_23 = (float)(var16_21 += var15_20) * 1.0f;
                            var20_25 = var3_7;
                            var18_23 /= var20_25;
                            var19_24 = 100;
                            var20_25 = 1.4E-43f;
                            var21_26 = var19_24;
                            var17_22 = (int)(var18_23 *= var21_26);
                            {
                                var22_27 = var17_22;
                                var6_9.invoke(var22_27);
                                if (var17_22 < var19_24) ** GOTO lbl47
                                var7_10.invoke();
                                ** continue;
lbl80:
                                // 1 sources

                                var2_4 = Unit.a;
                            }
                            {
                                CloseableKt.a((Closeable)var13_15, null);
                            }
                            {
                                CloseableKt.a((Closeable)var1_1, null);
                                return (boolean)var17_22;
                            }
                        }
                        try {
                            throw var2_5;
                        }
                        catch (Throwable var23_17) {}
                        {
                            CloseableKt.a((Closeable)var13_15, var2_5);
                            throw var23_17;
                        }
                    }
                }
                try {
                    throw var2_6;
                }
                catch (Throwable var23_16) {}
                {
                    CloseableKt.a((Closeable)var1_1, var2_6);
                    throw var23_16;
                }
            }
        }
        var23_18 = this.l();
        var1_3 = var1_2.getMessage();
        var24_28 = new StringBuilder();
        var24_28.append(var23_18);
        var23_18 = " --> disposeOutputStream --> \u5b57\u5e55\u4e0b\u8f7d\u51fa\u95ee\u9898\u4e86,e = ";
        var24_28.append(var23_18);
        var24_28.append(var1_3);
        var1_3 = var24_28.toString();
        var2_4 = new RuntimeException(var1_3);
        this.h(var5_8, (Exception)var2_4);
        return (boolean)var12_14;
    }

    public final void k(SubtitleDownloadTable subtitleDownloadTable, Function0 function0) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        Intrinsics.h(function0, "callback");
        Object object = com.transsion.subtitle_download.utils.b.a;
        Object object2 = this.l();
        CharSequence charSequence = subtitleDownloadTable.getSubtitleInfo();
        CharSequence charSequence2 = new StringBuilder();
        charSequence2.append((String)object2);
        charSequence2.append(" --> download() --> \u5b57\u5e55\u4e0b\u8f7d --> \u5f00\u59cb\u6267\u884c\u4e0b\u8f7d\u4efb\u52a1\u4e86 --> getSubtitleInfo = ");
        charSequence2.append((String)charSequence);
        object2 = charSequence2.toString();
        ((com.transsion.subtitle_download.utils.b)object).a((String)object2);
        object2 = subtitleDownloadTable.getUrl();
        charSequence = new StringBuilder();
        charSequence2 = "\u5f00\u59cb\u6267\u884c\u4e0b\u8f7d\u4efb\u52a1\u4e86 --> url = ";
        ((StringBuilder)charSequence).append((String)charSequence2);
        ((StringBuilder)charSequence).append((String)object2);
        object2 = ((StringBuilder)charSequence).toString();
        ((com.transsion.subtitle_download.utils.b)object).a((String)object2);
        object = new Request$Builder();
        object2 = subtitleDownloadTable.getUrl();
        if (object2 == null) {
            object2 = "";
        }
        object = ((Request$Builder)object).url((String)object2).build();
        object = b$a.a(a).newCall((Request)object);
        object2 = new b$b(this, subtitleDownloadTable, function0);
        object.enqueue((Callback)object2);
    }

    public final String l() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }
}

