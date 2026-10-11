package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import eu.a;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.s0;

/* compiled from: source */
public final class VideoSubtitleManagerImp$resDownloadListener$1 implements s0 {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ VideoSubtitleManagerImp f2109a;

    VideoSubtitleManagerImp$resDownloadListener$1(VideoSubtitleManagerImp videoSubtitleManagerImp) {
        this.f2109a = videoSubtitleManagerImp;
    }

    private final void e(DownloadBean downloadBean, boolean z10) {
        t1 unused = k.d(o0.a(y0.a()), (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(this.f2109a, downloadBean, z10, this, (Continuation<? super VideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final boolean f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.d() && aVar.b().getStatus() == 6) {
                return true;
            }
        }
        return false;
    }

    public void a(String str) {
        Intrinsics.h(str, "subtitleResId");
        t1 unused = k.d(o0.a(y0.a()), (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1(str, (Continuation<? super VideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1>) null), 3, (Object) null);
    }

    public void b(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        e(downloadBean, true);
    }

    public void c(DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(downloadBean, "bean");
        a.C0299a aVar = lg.a.f27369a;
        String a11 = com.transsion.baselib.report.a.f52567a.a();
        String p11 = this.f2109a.f2106d;
        String titleName = downloadBean.getTitleName();
        int ep2 = downloadBean.getEp();
        int se2 = downloadBean.getSe();
        aVar.c(a11, p11 + " 开始下载，检测字幕 firstDownload:" + z10 + "，titleName:" + titleName + ", ep:" + ep2 + " se:" + se2, true);
        if (z10) {
            VideoSubtitleManagerImp.t(this.f2109a, downloadBean, (Function1) null, 2, (Object) null);
        } else {
            e(downloadBean, false);
        }
    }
}
