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
import com.transsion.subtitle_download.task.d;
import com.transsion.subtitle_download.task.e;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Response;
import okhttp3.ResponseBody;

public final class f
extends b {
    public static /* synthetic */ Unit m(SubtitleDownloadTable subtitleDownloadTable, String string2, f f9) {
        return f.p(subtitleDownloadTable, string2, f9);
    }

    public static /* synthetic */ Unit n(SubtitleDownloadTable subtitleDownloadTable, int n8) {
        return f.o(subtitleDownloadTable, n8);
    }

    private static final Unit o(SubtitleDownloadTable subtitleDownloadTable, int n8) {
        SubtitleDownloadManager.a.p(n8, subtitleDownloadTable);
        return Unit.a;
    }

    private static final Unit p(SubtitleDownloadTable subtitleDownloadTable, String string2, f object) {
        subtitleDownloadTable.setPath(string2);
        com.transsion.subtitle_download.utils.e.a.j(subtitleDownloadTable);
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

    /*
     * Enabled aggressive block sorting
     */
    public void i(Response response, SubtitleDownloadTable subtitleDownloadTable) {
        Object object;
        Object object2;
        StringBuilder stringBuilder;
        int n8;
        int n9;
        Object object3;
        Object object4;
        String string2;
        Intrinsics.h(response, "response");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        Object object5 = response.body();
        long l8 = object5 != null ? ((ResponseBody)object5).contentLength() : 0L;
        long l9 = l8;
        object5 = response.body();
        if (object5 == null) {
            object5 = com.transsion.subtitle_download.utils.b.a;
            string2 = this.l();
            object4 = response.headers();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(" --> disposeOnResponse() --> null == response.body --> headers = ");
            ((StringBuilder)object3).append(object4);
            string2 = ((StringBuilder)object3).toString();
            ((com.transsion.subtitle_download.utils.b)object5).b(string2);
        }
        object5 = subtitleDownloadTable.getUrl();
        string2 = ".";
        int n10 = 0;
        object4 = null;
        if (object5 != null && (object5 = StringsKt.h1((String)object5, (String)(object3 = "?"), null, n9 = 2, null)) != null) {
            object4 = StringsKt.f1((String)object5, string2, null, n9, null);
        }
        object5 = String.valueOf(object4);
        n10 = subtitleDownloadTable.getEp();
        object3 = "_";
        String string3 = "_E";
        Object object6 = "_S";
        if (n10 > 0) {
            object4 = subtitleDownloadTable.getSubjectFileName();
            int n11 = subtitleDownloadTable.getSe();
            n8 = subtitleDownloadTable.getEp();
            String string4 = subtitleDownloadTable.getLanName();
            stringBuilder = new StringBuilder();
            stringBuilder.append((String)object4);
            stringBuilder.append((String)object6);
            stringBuilder.append(n11);
            stringBuilder.append(string3);
            stringBuilder.append(n8);
            stringBuilder.append((String)object3);
            stringBuilder.append(string4);
            stringBuilder.append(string2);
            stringBuilder.append((String)object5);
            object5 = stringBuilder.toString();
        } else {
            object4 = subtitleDownloadTable.getSubjectFileName();
            object2 = subtitleDownloadTable.getLanName();
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object4);
            ((StringBuilder)object).append((String)object3);
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append((String)object5);
            object5 = ((StringBuilder)object).toString();
        }
        n10 = subtitleDownloadTable.getEp();
        if (n10 > 0) {
            object4 = b.a.c();
            char c9 = File.separatorChar;
            object2 = subtitleDownloadTable.getSubjectFileName();
            n8 = subtitleDownloadTable.getSe();
            int n12 = subtitleDownloadTable.getEp();
            stringBuilder = new StringBuilder();
            stringBuilder.append((String)object4);
            stringBuilder.append(c9);
            stringBuilder.append((String)object2);
            stringBuilder.append((String)object6);
            stringBuilder.append(n8);
            stringBuilder.append(string3);
            stringBuilder.append(n12);
            object4 = stringBuilder.toString();
        } else {
            object4 = b.a.c();
            char c10 = File.separatorChar;
            string3 = subtitleDownloadTable.getSubjectFileName();
            object6 = new StringBuilder();
            ((StringBuilder)object6).append((String)object4);
            ((StringBuilder)object6).append(c10);
            ((StringBuilder)object6).append(string3);
            object4 = ((StringBuilder)object6).toString();
        }
        object3 = com.transsion.subtitle_download.utils.e.a;
        ((com.transsion.subtitle_download.utils.e)object3).a((String)object4);
        string3 = ((com.transsion.subtitle_download.utils.e)object3).h((String)object4, (String)object5).getPath();
        object5 = com.transsion.subtitle_download.utils.b.a;
        object4 = this.l();
        object3 = subtitleDownloadTable.getName();
        object6 = subtitleDownloadTable.getResourceId();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object4);
        ((StringBuilder)object2).append(" --> disposeOnResponse() --> \u63a5\u53e3\u8bf7\u6c42\u6210\u529f \u5f00\u59cb\u4fdd\u5b58\u6570\u636e\u5230\u672c --> ");
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append((String)object6);
        ((StringBuilder)object2).append(",\u6587\u4ef6\u5927\u5c0f = ");
        ((StringBuilder)object2).append(l9);
        ((StringBuilder)object2).append(" --> destination = ");
        ((StringBuilder)object2).append(string3);
        string2 = ((StringBuilder)object2).toString();
        ((com.transsion.subtitle_download.utils.b)object5).a(string2);
        Intrinsics.e(string3);
        object2 = new d(subtitleDownloadTable);
        object = new e(subtitleDownloadTable, string3, this);
        object4 = this;
        object3 = response;
        object6 = subtitleDownloadTable;
        this.j(response, string3, l9, subtitleDownloadTable, (Function1)object2, (Function0)object);
    }
}

