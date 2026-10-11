/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.s0;

public final class UGCVideoSubtitleManagerImp$resDownloadListener$1
implements s0 {
    final /* synthetic */ UGCVideoSubtitleManagerImp a;

    UGCVideoSubtitleManagerImp$resDownloadListener$1(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp) {
        this.a = uGCVideoSubtitleManagerImp;
    }

    public static final /* synthetic */ boolean d(UGCVideoSubtitleManagerImp$resDownloadListener$1 uGCVideoSubtitleManagerImp$resDownloadListener$1, List list2) {
        return uGCVideoSubtitleManagerImp$resDownloadListener$1.f(list2);
    }

    private final void e(DownloadBean downloadBean, boolean bl) {
        n0 n02 = o0.a(y0.a());
        UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp = this.a;
        UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1 uGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1 = new UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(uGCVideoSubtitleManagerImp, downloadBean, bl, this, null);
        i.d(n02, null, null, uGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1, 3, null);
    }

    private final boolean f(List object) {
        int n8;
        object = ((Iterable)((Object)object)).iterator();
        while ((n8 = object.hasNext()) != 0) {
            Object object2 = (eu.a)object.next();
            int n9 = ((eu.a)object2).d();
            if (n9 == 0 || (n8 = ((SubtitleDownloadTable)(object2 = ((eu.a)object2).b())).getStatus()) != (n9 = 6)) continue;
            return true;
        }
        return false;
    }

    public void a(String string2) {
        Intrinsics.h(string2, "subtitleResId");
        n0 n02 = o0.a(y0.a());
        UGCVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1 uGCVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1 = new UGCVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1(string2, null);
        i.d(n02, null, null, uGCVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1, 3, null);
    }

    public void b(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        this.e(downloadBean, true);
    }

    public void c(DownloadBean downloadBean, boolean bl) {
        Intrinsics.h(downloadBean, "bean");
        a$a a$a = lg.a.a;
        String string2 = com.transsion.baselib.report.a.a.a();
        String string3 = UGCVideoSubtitleManagerImp.i(this.a);
        String string4 = downloadBean.getTitleName();
        int n8 = downloadBean.getEp();
        int n9 = downloadBean.getSe();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" \u5f00\u59cb\u4e0b\u8f7d\uff0c\u68c0\u6d4b\u5b57\u5e55 firstDownload:");
        stringBuilder.append(bl);
        stringBuilder.append("\uff0ctitleName:");
        stringBuilder.append(string4);
        stringBuilder.append(", ep:");
        stringBuilder.append(n8);
        stringBuilder.append(" se:");
        stringBuilder.append(n9);
        string3 = stringBuilder.toString();
        boolean bl2 = true;
        a$a.c(string2, string3, bl2);
        if (bl) {
            UGCVideoSubtitleManagerImp.l(this.a, downloadBean, null, 2, null);
            return;
        }
        this.e(downloadBean, false);
    }
}

