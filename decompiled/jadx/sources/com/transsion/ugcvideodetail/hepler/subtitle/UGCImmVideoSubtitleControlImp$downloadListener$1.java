package com.transsion.ugcvideodetail.hepler.subtitle;

import androidx.lifecycle.v;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import uh.b;

/* compiled from: source */
public final class UGCImmVideoSubtitleControlImp$downloadListener$1 implements a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ UGCImmVideoSubtitleControlImp f68522a;

    UGCImmVideoSubtitleControlImp$downloadListener$1(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        this.f68522a = uGCImmVideoSubtitleControlImp;
    }

    /* access modifiers changed from: private */
    public static final void b(SubtitleDownloadTable subtitleDownloadTable, UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        if (subtitleDownloadTable.isSetImmediately() && Intrinsics.c(uGCImmVideoSubtitleControlImp.u(), subtitleDownloadTable.getResourceId())) {
            b.f35468a.d(R$string.subtitle_download_failed);
        }
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        t1 unused = k.d(v.a(this.f68522a.f68506a), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1(this.f68522a, subtitleDownloadTable, (Continuation<? super UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1>) null), 3, (Object) null);
    }

    public void onDownloading(int i11, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception exc, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exc, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.f68522a.f68506a.runOnUiThread(new d(subtitleDownloadTable, this.f68522a));
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "bean");
        if (!Intrinsics.c(subtitleDownloadTable.getResourceId(), this.f68522a.u())) {
            a.C0299a.f(lg.a.f27369a, this.f68522a.f68513h, " -------- onSaveDownload，不是当前视频，不做处理", false, 4, (Object) null);
        } else {
            t1 unused = k.d(v.a(this.f68522a.f68506a), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1(this.f68522a, subtitleDownloadTable, (Continuation<? super UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1>) null), 3, (Object) null);
        }
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.b(this, subtitleDownloadTable);
    }
}
