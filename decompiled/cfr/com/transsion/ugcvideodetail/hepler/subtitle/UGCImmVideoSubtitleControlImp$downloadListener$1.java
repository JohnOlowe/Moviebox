/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import android.app.Activity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1;
import com.transsion.ugcvideodetail.hepler.subtitle.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import uh.b;
import uh.b$a;

public final class UGCImmVideoSubtitleControlImp$downloadListener$1
implements a {
    final /* synthetic */ UGCImmVideoSubtitleControlImp a;

    UGCImmVideoSubtitleControlImp$downloadListener$1(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        this.a = uGCImmVideoSubtitleControlImp;
    }

    public static /* synthetic */ void a(SubtitleDownloadTable subtitleDownloadTable, UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        UGCImmVideoSubtitleControlImp$downloadListener$1.b(subtitleDownloadTable, uGCImmVideoSubtitleControlImp);
    }

    private static final void b(SubtitleDownloadTable object, UGCImmVideoSubtitleControlImp object2) {
        boolean bl;
        boolean bl2 = ((SubtitleDownloadTable)object).isSetImmediately();
        if (bl2 && (bl = Intrinsics.c(object2 = ((UGCImmVideoSubtitleControlImp)object2).u(), object = ((SubtitleDownloadTable)object).getResourceId()))) {
            object = b.a;
            int n8 = R$string.subtitle_download_failed;
            ((b$a)object).d(n8);
        }
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(UGCImmVideoSubtitleControlImp.i(this.a));
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.a;
        UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1 uGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1 = new UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1(uGCImmVideoSubtitleControlImp, subtitleDownloadTable, null);
        i.d(lifecycleCoroutineScope, null, null, uGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1, 3, null);
    }

    public void onDownloading(int n8, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception object, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(object, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        object = UGCImmVideoSubtitleControlImp.i(this.a);
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.a;
        d d9 = new d(subtitleDownloadTable, uGCImmVideoSubtitleControlImp);
        ((Activity)object).runOnUiThread(d9);
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "bean");
        Object object = subtitleDownloadTable.getResourceId();
        Object object2 = this.a.u();
        boolean bl = Intrinsics.c(object, object2);
        if (!bl) {
            object2 = lg.a.a;
            String string2 = UGCImmVideoSubtitleControlImp.q(this.a);
            a$a.f((a$a)object2, string2, " -------- onSaveDownload\uff0c\u4e0d\u662f\u5f53\u524d\u89c6\u9891\uff0c\u4e0d\u505a\u5904\u7406", false, 4, null);
            return;
        }
        object2 = v.a(UGCImmVideoSubtitleControlImp.i(this.a));
        object = this.a;
        UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1 uGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1 = new UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1((UGCImmVideoSubtitleControlImp)object, subtitleDownloadTable, null);
        i.d((n0)object2, null, null, uGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1, 3, null);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        com.transsion.subtitle_download.a$a.b(this, subtitleDownloadTable);
    }
}

