package com.transsion.shorttv.subtitle.manager;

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
import qs.n;
import ts.a;
import ts.b;

/* compiled from: source */
public final class ShortTvVideoSubtitleManagerImp$resDownloadListener$1 implements n {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ShortTvVideoSubtitleManagerImp f65296a;

    ShortTvVideoSubtitleManagerImp$resDownloadListener$1(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp) {
        this.f65296a = shortTvVideoSubtitleManagerImp;
    }

    private final void e(a aVar, boolean z10) {
        t1 unused = k.d(o0.a(y0.a()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(this.f65296a, aVar, z10, this, (Continuation<? super ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final boolean f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.b() && bVar.a().getStatus() == 6) {
                return true;
            }
        }
        return false;
    }

    public void a(String str) {
        Intrinsics.h(str, "subtitleResId");
        t1 unused = k.d(o0.a(y0.a()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1(str, (Continuation<? super ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1>) null), 3, (Object) null);
    }

    public void b(a aVar, boolean z10) {
        Intrinsics.h(aVar, "bean");
        a.C0299a aVar2 = lg.a.f27369a;
        String k11 = this.f65296a.f65292c;
        String h11 = aVar.h();
        int a11 = aVar.a();
        int c11 = aVar.c();
        aVar2.c("short_tv_subtitle", k11 + " 开始下载，检测字幕 firstDownload:" + z10 + "，titleName:" + h11 + ", ep:" + a11 + " se:" + c11, true);
        if (z10) {
            ShortTvVideoSubtitleManagerImp.n(this.f65296a, aVar, (Function1) null, 2, (Object) null);
        } else {
            e(aVar, false);
        }
    }

    public void c(ts.a aVar) {
        Intrinsics.h(aVar, "bean");
        e(aVar, true);
    }
}
