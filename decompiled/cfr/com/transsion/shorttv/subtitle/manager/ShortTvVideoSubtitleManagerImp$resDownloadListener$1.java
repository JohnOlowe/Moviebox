/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle.manager;

import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp;
import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1;
import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import qs.n;
import ts.a;
import ts.b;

public final class ShortTvVideoSubtitleManagerImp$resDownloadListener$1
implements n {
    final /* synthetic */ ShortTvVideoSubtitleManagerImp a;

    ShortTvVideoSubtitleManagerImp$resDownloadListener$1(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp) {
        this.a = shortTvVideoSubtitleManagerImp;
    }

    public static final /* synthetic */ boolean d(ShortTvVideoSubtitleManagerImp$resDownloadListener$1 shortTvVideoSubtitleManagerImp$resDownloadListener$1, List list2) {
        return shortTvVideoSubtitleManagerImp$resDownloadListener$1.f(list2);
    }

    private final void e(a a9, boolean bl) {
        n0 n02 = o0.a(y0.a());
        ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp = this.a;
        ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1 shortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1 = new ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(shortTvVideoSubtitleManagerImp, a9, bl, this, null);
        i.d(n02, null, null, shortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1, 3, null);
    }

    private final boolean f(List object) {
        int n8;
        object = ((Iterable)((Object)object)).iterator();
        while ((n8 = object.hasNext()) != 0) {
            Object object2 = (b)object.next();
            int n9 = ((b)object2).b();
            if (n9 == 0 || (n8 = ((SubtitleDownloadTable)(object2 = ((b)object2).a())).getStatus()) != (n9 = 6)) continue;
            return true;
        }
        return false;
    }

    public void a(String string2) {
        Intrinsics.h(string2, "subtitleResId");
        n0 n02 = o0.a(y0.a());
        ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1 shortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1 = new ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1(string2, null);
        i.d(n02, null, null, shortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1, 3, null);
    }

    public void b(a a9, boolean bl) {
        Intrinsics.h(a9, "bean");
        a$a a$a = lg.a.a;
        String string2 = ShortTvVideoSubtitleManagerImp.k(this.a);
        String string3 = a9.h();
        int n8 = a9.a();
        int n9 = a9.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" \u5f00\u59cb\u4e0b\u8f7d\uff0c\u68c0\u6d4b\u5b57\u5e55 firstDownload:");
        stringBuilder.append(bl);
        stringBuilder.append("\uff0ctitleName:");
        stringBuilder.append(string3);
        stringBuilder.append(", ep:");
        stringBuilder.append(n8);
        stringBuilder.append(" se:");
        stringBuilder.append(n9);
        string2 = stringBuilder.toString();
        boolean bl2 = true;
        String string4 = "short_tv_subtitle";
        a$a.c(string4, string2, bl2);
        if (bl) {
            ShortTvVideoSubtitleManagerImp.n(this.a, a9, null, 2, null);
            return;
        }
        this.e(a9, false);
    }

    public void c(a a9) {
        Intrinsics.h(a9, "bean");
        this.e(a9, true);
    }
}

