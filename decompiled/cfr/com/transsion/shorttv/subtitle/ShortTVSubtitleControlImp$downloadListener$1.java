/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import android.app.Activity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$downloadListener$1$onComplete$1;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1;
import com.transsion.shorttv.subtitle.d;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import fs.b;
import fs.b$a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a$a;

public final class ShortTVSubtitleControlImp$downloadListener$1
implements a {
    final /* synthetic */ ShortTVSubtitleControlImp a;

    ShortTVSubtitleControlImp$downloadListener$1(ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        this.a = shortTVSubtitleControlImp;
    }

    public static /* synthetic */ void a(SubtitleDownloadTable subtitleDownloadTable, ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        ShortTVSubtitleControlImp$downloadListener$1.b(subtitleDownloadTable, shortTVSubtitleControlImp);
    }

    private static final void b(SubtitleDownloadTable object, ShortTVSubtitleControlImp object2) {
        boolean bl;
        boolean bl2 = ((SubtitleDownloadTable)object).isSetImmediately();
        if (bl2 && (bl = Intrinsics.c(object2 = ShortTVSubtitleControlImp.q((ShortTVSubtitleControlImp)object2).f(), object = ((SubtitleDownloadTable)object).getResourceId()))) {
            object = b.a;
            int n8 = R$string.short_tv_subtitle_download_failed;
            ((b$a)object).d(n8);
        }
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(ShortTVSubtitleControlImp.l(this.a));
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.a;
        ShortTVSubtitleControlImp$downloadListener$1$onComplete$1 shortTVSubtitleControlImp$downloadListener$1$onComplete$1 = new ShortTVSubtitleControlImp$downloadListener$1$onComplete$1(shortTVSubtitleControlImp, subtitleDownloadTable, null);
        i.d(lifecycleCoroutineScope, null, null, shortTVSubtitleControlImp$downloadListener$1$onComplete$1, 3, null);
    }

    public void onDownloading(int n8, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception object, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(object, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        object = ShortTVSubtitleControlImp.l(this.a);
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.a;
        d d9 = new d(subtitleDownloadTable, shortTVSubtitleControlImp);
        ((Activity)object).runOnUiThread(d9);
    }

    public void onSaveDownload(SubtitleDownloadTable object) {
        Intrinsics.h(object, "bean");
        Object object2 = ((SubtitleDownloadTable)object).getResourceId();
        String string2 = ShortTVSubtitleControlImp.q(this.a).f();
        boolean bl = Intrinsics.c(object2, string2);
        string2 = null;
        if (!bl) {
            object = lg.a.a;
            object2 = ShortTVSubtitleControlImp.r(this.a);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> -------- onSaveDownload\uff0c\u4e0d\u662f\u5f53\u524d\u89c6\u9891\uff0c\u4e0d\u505a\u5904\u7406");
            object2 = stringBuilder.toString();
            a$a.g((a$a)object, (String)object2, false, 2, null);
            return;
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(ShortTVSubtitleControlImp.l(this.a));
        object2 = this.a;
        ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1 shortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1 = new ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1((ShortTVSubtitleControlImp)object2, (SubtitleDownloadTable)object, null);
        i.d(lifecycleCoroutineScope, null, null, shortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1, 3, null);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        com.transsion.subtitle_download.a$a.b(this, subtitleDownloadTable);
    }
}

