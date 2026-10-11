package com.transsion.subtitle_download.task;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.b;
import com.transsion.subtitle_download.utils.e;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: source */
public final class f extends b {
    /* access modifiers changed from: private */
    public static final Unit o(SubtitleDownloadTable subtitleDownloadTable, int i11) {
        SubtitleDownloadManager.f2118a.p(i11, subtitleDownloadTable);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p(SubtitleDownloadTable subtitleDownloadTable, String str, f fVar) {
        subtitleDownloadTable.setPath(str);
        e.f67182a.j(subtitleDownloadTable);
        subtitleDownloadTable.setStatus(5);
        SubtitleDownloadDatabase.d dVar = SubtitleDownloadDatabase.f67139p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        dVar.b(a11).l0().f(subtitleDownloadTable);
        b bVar = b.f67179a;
        String l11 = fVar.l();
        String resourceId = subtitleDownloadTable.getResourceId();
        String subtitleInfo = subtitleDownloadTable.getSubtitleInfo();
        bVar.a(l11 + " --> disposeOnResponse() --> 文件保存在 = " + str + " -- resourceId = " + resourceId + " --> getSubtitleInfo = " + subtitleInfo);
        SubtitleDownloadManager.f2118a.n(subtitleDownloadTable);
        return Unit.f74408a;
    }

    public void i(Response response, SubtitleDownloadTable subtitleDownloadTable) {
        long j11;
        String str;
        String str2;
        String h12;
        Intrinsics.h(response, "response");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        ResponseBody body = response.body();
        if (body != null) {
            j11 = body.contentLength();
        } else {
            j11 = 0;
        }
        long j12 = j11;
        if (response.body() == null) {
            b.f67179a.b(l() + " --> disposeOnResponse() --> null == response.body --> headers = " + response.headers());
        }
        String url = subtitleDownloadTable.getUrl();
        String str3 = null;
        if (!(url == null || (h12 = StringsKt.h1(url, UrlUtils.QUESTION_MARK, (String) null, 2, (Object) null)) == null)) {
            str3 = StringsKt.f1(h12, ".", (String) null, 2, (Object) null);
        }
        String valueOf = String.valueOf(str3);
        if (subtitleDownloadTable.getEp() > 0) {
            str = subtitleDownloadTable.getSubjectFileName() + "_S" + subtitleDownloadTable.getSe() + "_E" + subtitleDownloadTable.getEp() + "_" + subtitleDownloadTable.getLanName() + "." + valueOf;
        } else {
            str = subtitleDownloadTable.getSubjectFileName() + "_" + subtitleDownloadTable.getLanName() + "." + valueOf;
        }
        if (subtitleDownloadTable.getEp() > 0) {
            str2 = b.f67152a.c() + File.separatorChar + subtitleDownloadTable.getSubjectFileName() + "_S" + subtitleDownloadTable.getSe() + "_E" + subtitleDownloadTable.getEp();
        } else {
            str2 = b.f67152a.c() + File.separatorChar + subtitleDownloadTable.getSubjectFileName();
        }
        e eVar = e.f67182a;
        eVar.a(str2);
        String path = eVar.h(str2, str).getPath();
        b.f67179a.a(l() + " --> disposeOnResponse() --> 接口请求成功 开始保存数据到本 --> " + subtitleDownloadTable.getName() + "." + subtitleDownloadTable.getResourceId() + ",文件大小 = " + j12 + " --> destination = " + path);
        Intrinsics.e(path);
        j(response, path, j12, subtitleDownloadTable, new d(subtitleDownloadTable), new e(subtitleDownloadTable, path, this));
    }
}
