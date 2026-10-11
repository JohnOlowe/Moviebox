package com.transsion.subtitle_download.task;

import android.app.Application;
import android.net.Uri;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.a;
import com.transsion.subtitle_download.utils.b;
import com.transsion.subtitle_download.utils.e;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: source */
public final class l extends b {
    /* access modifiers changed from: private */
    public static final Unit o(SubtitleDownloadTable subtitleDownloadTable, int i11) {
        SubtitleDownloadManager.f2118a.p(i11, subtitleDownloadTable);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p(SubtitleDownloadTable subtitleDownloadTable, String str, l lVar) {
        subtitleDownloadTable.setZipPath(str);
        SubtitleDownloadDatabase.d dVar = SubtitleDownloadDatabase.f67139p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        dVar.b(a11).l0().f(subtitleDownloadTable);
        b bVar = b.f67179a;
        String l11 = lVar.l();
        String subtitleInfo = subtitleDownloadTable.getSubtitleInfo();
        bVar.a(l11 + " --> disposeOnResponse() --> 压缩文件保存在 = " + str + " -- getSubtitleInfo = " + subtitleInfo);
        return Unit.f74408a;
    }

    private final boolean q(SubtitleDownloadTable subtitleDownloadTable) {
        if (e.f67182a.j(subtitleDownloadTable)) {
            b bVar = b.f67179a;
            String l11 = l();
            bVar.a(l11 + " --> parseFileCharsetName() --> 字幕压缩包下载成功 --> 开始解析字幕文件的编码格式 --> 成功 --> 保存状态到数据库");
            subtitleDownloadTable.setStatus(5);
            SubtitleDownloadDatabase.d dVar = SubtitleDownloadDatabase.f67139p;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            dVar.b(a11).l0().f(subtitleDownloadTable);
            SubtitleDownloadManager.f2118a.n(subtitleDownloadTable);
            return true;
        }
        try {
            Result.Companion companion = Result.Companion;
            String path = subtitleDownloadTable.getPath();
            if (path == null) {
                path = "";
            }
            Result.m1constructorimpl(Boolean.valueOf(new File(path).delete()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        String l12 = l();
        h(subtitleDownloadTable, new RuntimeException(l12 + " --> parseFileCharsetName() --> 解析字幕文件的编码格式失败 --> 删除字幕文件"));
        return false;
    }

    private final boolean r(SubtitleDownloadTable subtitleDownloadTable) {
        String str;
        boolean z10;
        SubtitleDownloadManager.f2118a.r(subtitleDownloadTable);
        String zipPath = subtitleDownloadTable.getZipPath();
        b bVar = b.f67179a;
        bVar.a(l() + " --> unGzZip() --> 字幕压缩包下载成功 --> 开始解压缩 .... zipPath = " + zipPath);
        if (subtitleDownloadTable.getEp() > 0) {
            str = b.f67152a.c() + File.separatorChar + subtitleDownloadTable.getSubjectFileName() + "_S" + subtitleDownloadTable.getSe() + "_E" + subtitleDownloadTable.getEp();
        } else {
            str = b.f67152a.c() + File.separatorChar + subtitleDownloadTable.getSubjectFileName();
        }
        e.f67182a.a(str);
        String str2 = str + File.separatorChar + subtitleDownloadTable.getName();
        boolean a11 = a.f67178a.a(subtitleDownloadTable.getZipPath(), str2);
        if (a11) {
            bVar.a(l() + " --> unGzZip() --> 字幕压缩包下载成功 --> 开始解压缩 --> 解压缩成功");
            subtitleDownloadTable.setPath(str2);
            z10 = true;
        } else {
            h(subtitleDownloadTable, new RuntimeException(l() + " --> unGzZip() --> 字幕压缩文件解压失败"));
            z10 = false;
        }
        try {
            Result.Companion companion = Result.Companion;
            new File(zipPath).delete();
            bVar.a(l() + " --> unGzZip() --> result = " + a11 + " -- 无论成功失败，都删除压缩包 -- 这里修改成删除压缩缓存文件夹里面的所有文件");
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        return z10;
    }

    public void i(Response response, SubtitleDownloadTable subtitleDownloadTable) {
        List list;
        String str;
        long j11;
        Intrinsics.h(response, "response");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        int code = response.code();
        if (200 > code || code >= 300) {
            h(subtitleDownloadTable, new RuntimeException(l() + " --> disposeOnResponse() --> 搜索字幕接口请求失败 --> response.code = " + response.code()));
            return;
        }
        String str2 = response.headers().get(HttpHeaders.CONTENT_DISPOSITION);
        if (str2 != null) {
            list = StringsKt.S0(str2, new String[]{"filename="}, false, 0, 6, (Object) null);
        } else {
            list = null;
        }
        b bVar = b.f67179a;
        bVar.a(l() + " --> disposeOnResponse() --> 请求成功 --> response.code = " + response.code() + " -- list = " + list);
        if (list == null || !(!list.isEmpty()) || list.size() <= 1) {
            str = b.f67152a.d() + File.separatorChar + Uri.decode(subtitleDownloadTable.getName()).hashCode();
        } else {
            String replace = new Regex("[\\\\/:*?\"<>|]").replace((CharSequence) Uri.decode((String) list.get(1)).toString(), "");
            str = b.f67152a.d() + File.separatorChar + replace;
        }
        String str3 = str;
        ResponseBody body = response.body();
        if (body != null) {
            j11 = body.contentLength();
        } else {
            j11 = 0;
        }
        if (j(response, str3, j11, subtitleDownloadTable, new j(subtitleDownloadTable), new k(subtitleDownloadTable, str3, this)) && r(subtitleDownloadTable) && q(subtitleDownloadTable)) {
            bVar.b("--------------------------------------------------------------------");
        }
    }
}
