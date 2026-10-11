/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.b;
import com.transsion.subtitle_download.task.b$a;
import com.transsion.subtitle_download.task.g;
import com.transsion.subtitle_download.task.h;
import com.transsion.subtitle_download.utils.e;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Response;
import okhttp3.ResponseBody;

public final class i
extends b {
    public static /* synthetic */ Unit m(SubtitleDownloadTable subtitleDownloadTable, String string2, i i8) {
        return i.p(subtitleDownloadTable, string2, i8);
    }

    public static /* synthetic */ Unit n(SubtitleDownloadTable subtitleDownloadTable, int n8) {
        return i.o(subtitleDownloadTable, n8);
    }

    private static final Unit o(SubtitleDownloadTable subtitleDownloadTable, int n8) {
        SubtitleDownloadManager.a.p(n8, subtitleDownloadTable);
        return Unit.a;
    }

    private static final Unit p(SubtitleDownloadTable subtitleDownloadTable, String string2, i object) {
        subtitleDownloadTable.setPath(string2);
        e.a.j(subtitleDownloadTable);
        subtitleDownloadTable.setStatus(5);
        Object object2 = SubtitleDownloadDatabase.p;
        Object object3 = Utils.a();
        Intrinsics.g(object3, "getApp(...)");
        ((SubtitleDownloadDatabase$d)object2).b((Context)object3).l0().f(subtitleDownloadTable);
        object2 = com.transsion.subtitle_download.utils.b.a;
        object = ((b)object).l();
        object3 = subtitleDownloadTable.getResourceId();
        String string3 = subtitleDownloadTable.getSubtitleInfo();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> disposeOnResponse() --> \u6587\u4ef6\u4fdd\u5b58\u5728 = ");
        stringBuilder.append(string2);
        stringBuilder.append(" -- resourceId = ");
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> getSubtitleInfo = ");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        ((com.transsion.subtitle_download.utils.b)object2).a(string2);
        SubtitleDownloadManager.a.n(subtitleDownloadTable);
        return Unit.a;
    }

    private final String q(Response object) {
        Pattern pattern;
        String string2 = "Content-Disposition";
        int n8 = 2;
        if ((object = Response.header$default((Response)object, string2, null, n8, null)) != null && (n8 = (int)(((Matcher)(object = (pattern = Pattern.compile("filename=\"?([^\";]*)\"?")).matcher((CharSequence)object))).find() ? 1 : 0)) != 0) {
            return ((Matcher)object).group(1);
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void i(Response response, SubtitleDownloadTable subtitleDownloadTable) {
        Object object;
        Object object2;
        String string2;
        int n8;
        int n9;
        Object object3;
        Object object4;
        String string3;
        Intrinsics.h(response, "response");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        Object object5 = response.body();
        long l8 = object5 != null ? ((ResponseBody)object5).contentLength() : 0L;
        long l9 = l8;
        object5 = response.body();
        if (object5 == null) {
            object5 = com.transsion.subtitle_download.utils.b.a;
            string3 = this.l();
            object4 = response.headers();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(" --> disposeOnResponse() --> null == response.body --> headers = ");
            ((StringBuilder)object3).append(object4);
            string3 = ((StringBuilder)object3).toString();
            ((com.transsion.subtitle_download.utils.b)object5).b(string3);
        }
        object5 = subtitleDownloadTable.getUrl();
        string3 = ".";
        object4 = null;
        if (object5 != null && (object5 = StringsKt.h1((String)object5, (String)(object3 = "?"), null, n9 = 2, null)) != null) {
            object4 = StringsKt.f1((String)object5, string3, null, n9, null);
        }
        object5 = String.valueOf(object4);
        object4 = this.q(response);
        if (object4 == null) {
            object4 = subtitleDownloadTable.getName();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append((String)object5);
            object4 = ((StringBuilder)object3).toString();
        }
        if ((n8 = subtitleDownloadTable.getEp()) > 0) {
            object5 = b.a.c();
            char c9 = File.separatorChar;
            string2 = subtitleDownloadTable.getSubjectFileName();
            int n10 = subtitleDownloadTable.getSe();
            int n11 = subtitleDownloadTable.getEp();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object5);
            ((StringBuilder)object2).append(c9);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append("_S");
            ((StringBuilder)object2).append(n10);
            ((StringBuilder)object2).append("_E");
            ((StringBuilder)object2).append(n11);
            object5 = ((StringBuilder)object2).toString();
        } else {
            object5 = b.a.c();
            char c10 = File.separatorChar;
            string2 = subtitleDownloadTable.getSubjectFileName();
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object5);
            ((StringBuilder)object).append(c10);
            ((StringBuilder)object).append(string2);
            object5 = ((StringBuilder)object).toString();
        }
        object3 = e.a;
        ((e)object3).a((String)object5);
        string2 = ((e)object3).h((String)object5, (String)object4).getPath();
        object5 = com.transsion.subtitle_download.utils.b.a;
        object4 = this.l();
        object3 = subtitleDownloadTable.getName();
        object = subtitleDownloadTable.getResourceId();
        Object object6 = new StringBuilder();
        ((StringBuilder)object6).append((String)object4);
        ((StringBuilder)object6).append(" --> disposeOnResponse() --> \u63a5\u53e3\u8bf7\u6c42\u6210\u529f \u5f00\u59cb\u4fdd\u5b58\u6570\u636e\u5230\u672c --> ");
        ((StringBuilder)object6).append((String)object3);
        ((StringBuilder)object6).append(string3);
        ((StringBuilder)object6).append((String)object);
        ((StringBuilder)object6).append(",\u6587\u4ef6\u5927\u5c0f = ");
        ((StringBuilder)object6).append(l9);
        ((StringBuilder)object6).append(" --> destination = ");
        ((StringBuilder)object6).append(string2);
        string3 = ((StringBuilder)object6).toString();
        ((com.transsion.subtitle_download.utils.b)object5).a(string3);
        Intrinsics.e(string2);
        object6 = new g(subtitleDownloadTable);
        object2 = new h(subtitleDownloadTable, string2, this);
        object4 = this;
        object3 = response;
        object = subtitleDownloadTable;
        this.j(response, string2, l9, subtitleDownloadTable, (Function1)object6, (Function0)object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean j(Response closeable, String object, long l8, SubtitleDownloadTable object2, Function1 function1, Function0 function0) {
        Intrinsics.h(closeable, "response");
        Intrinsics.h(object, "destination");
        Intrinsics.h(object2, "dbBean");
        Intrinsics.h(function1, "progressCallback");
        Intrinsics.h(function0, "completeCallback");
        e e9 = e.a;
        Object object3 = b.a;
        object2 = ((b$a)object3).c();
        e9.a((String)object2);
        object3 = ((b$a)object3).d();
        e9.a((String)object3);
        boolean bl = false;
        e9 = null;
        closeable = ((Response)closeable).body();
        if (closeable == null) return bl;
        if ((closeable = ((ResponseBody)closeable).byteStream()) == null) return bl;
        {
            Throwable throwable4222222;
            block15: {
                catch (Throwable throwable2) {
                    return bl;
                }
                object3 = new FileOutputStream((String)object);
                int n8 = 8192;
                {
                    Throwable throwable32222222;
                    block16: {
                        catch (Throwable throwable4222222) {
                            break block15;
                        }
                        try {
                            int n9;
                            int n10;
                            object = new byte[n8];
                            while ((n10 = ((InputStream)closeable).read((byte[])object)) != (n9 = -1)) {
                                ((FileOutputStream)object3).write((byte[])object, 0, n10);
                            }
                        }
                        catch (Throwable throwable32222222) {
                            break block16;
                        }
                        function0.invoke();
                        n8 = 0;
                        object = null;
                        {
                            CloseableKt.a((Closeable)object3, null);
                        }
                        {
                            CloseableKt.a(closeable, null);
                            return true;
                        }
                    }
                    try {
                        throw throwable32222222;
                    }
                    catch (Throwable throwable5) {}
                    {
                        CloseableKt.a((Closeable)object3, throwable32222222);
                        throw throwable5;
                    }
                }
            }
            try {
                throw throwable4222222;
            }
            catch (Throwable throwable6) {}
            {
                CloseableKt.a(closeable, throwable4222222);
                throw throwable6;
            }
        }
    }
}

