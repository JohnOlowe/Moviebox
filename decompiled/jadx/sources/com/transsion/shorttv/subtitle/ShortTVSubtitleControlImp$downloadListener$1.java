package com.transsion.shorttv.subtitle;

import androidx.lifecycle.v;
import com.transsion.shorttv.R$string;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import fs.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;

/* compiled from: source */
public final class ShortTVSubtitleControlImp$downloadListener$1 implements a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ShortTVSubtitleControlImp f65281a;

    ShortTVSubtitleControlImp$downloadListener$1(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        this.f65281a = shortTVSubtitleControlImp;
    }

    /* access modifiers changed from: private */
    public static final void b(SubtitleDownloadTable subtitleDownloadTable, ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        if (subtitleDownloadTable.isSetImmediately() && Intrinsics.c(shortTVSubtitleControlImp.f65269e.f(), subtitleDownloadTable.getResourceId())) {
            b.f73077a.d(R$string.short_tv_subtitle_download_failed);
        }
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        t1 unused = k.d(v.a(this.f65281a.f65266b), (CoroutineContext) null, (CoroutineStart) null, new ShortTVSubtitleControlImp$downloadListener$1$onComplete$1(this.f65281a, subtitleDownloadTable, (Continuation<? super ShortTVSubtitleControlImp$downloadListener$1$onComplete$1>) null), 3, (Object) null);
    }

    public void onDownloading(int i11, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception exc, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exc, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.f65281a.f65266b.runOnUiThread(new d(subtitleDownloadTable, this.f65281a));
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "bean");
        if (!Intrinsics.c(subtitleDownloadTable.getResourceId(), this.f65281a.f65269e.f())) {
            a.C0299a aVar = lg.a.f27369a;
            String r11 = this.f65281a.f65271g;
            a.C0299a.g(aVar, r11 + " --> -------- onSaveDownload，不是当前视频，不做处理", false, 2, (Object) null);
            return;
        }
        t1 unused = k.d(v.a(this.f65281a.f65266b), (CoroutineContext) null, (CoroutineStart) null, new ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1(this.f65281a, subtitleDownloadTable, (Continuation<? super ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1>) null), 3, (Object) null);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.b(this, subtitleDownloadTable);
    }
}
