package com.transsion.postdetail.util;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.videofloat.manager.b;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import os.a;
import zg.c;

/* compiled from: source */
public final class UGCShortTVFloatManager extends b {

    /* renamed from: b  reason: collision with root package name */
    public static final UGCShortTVFloatManager f59041b = new UGCShortTVFloatManager();

    /* renamed from: c  reason: collision with root package name */
    private static final a f59042c = ((a) c.f2522e.a().h(a.class));

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f59043d = LazyKt.b(new p());

    /* renamed from: e  reason: collision with root package name */
    private static final Lazy f59044e = LazyKt.b(new q());

    /* renamed from: f  reason: collision with root package name */
    private static final Lazy f59045f = LazyKt.b(new r());

    private UGCShortTVFloatManager() {
    }

    /* access modifiers changed from: private */
    public static final g g() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailPlayDao i() {
        return (UGCVideoDetailPlayDao) f59044e.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit l(px.a aVar) {
        UGCVideo v11;
        f59041b.j();
        if (!(aVar == null || (v11 = aVar.v()) == null)) {
            pv.b.b(v11, (Function1) null, 1, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void o(px.a aVar, Function0 function0) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new UGCShortTVFloatManager$saveHistoryInner$1(aVar, function0, (Continuation<? super UGCShortTVFloatManager$saveHistoryInner$1>) null), 3, (Object) null);
    }

    static /* synthetic */ void p(UGCShortTVFloatManager uGCShortTVFloatManager, px.a aVar, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function0 = null;
        }
        uGCShortTVFloatManager.o(aVar, function0);
    }

    /* access modifiers changed from: private */
    public static final ShortTVPlayDao r() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).x1();
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao s() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    public final String h(String str) {
        Intrinsics.h(str, "ugcVideoId");
        return "SHORT_TV" + str;
    }

    public void j() {
        a().clear();
    }

    public void k(px.a aVar) {
        o(aVar, new s(aVar));
    }

    public boolean m(px.a aVar) {
        Integer num;
        ShorttvModel.UGCVideo uGCVideo;
        Integer num2;
        Integer num3;
        Integer num4;
        Iterator it = a().iterator();
        int i11 = 0;
        while (true) {
            num = null;
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            ShorttvModel.UGCVideo uGCVideo2 = (ShorttvModel.UGCVideo) it.next();
            if (!(uGCVideo2 instanceof ShorttvModel.UGCVideo)) {
                uGCVideo2 = null;
            }
            if (uGCVideo2 != null) {
                num3 = Integer.valueOf(uGCVideo2.getEp());
            } else {
                num3 = null;
            }
            if (aVar != null) {
                num4 = Integer.valueOf(aVar.c());
            } else {
                num4 = null;
            }
            if (Intrinsics.c(num3, num4)) {
                break;
            }
            i11++;
        }
        int size = a().size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = 0;
                uGCVideo = null;
                break;
            }
            uGCVideo = (ShorttvModel.UGCVideo) a().get(i12);
            if (i12 > i11 && (uGCVideo instanceof ShorttvModel.UGCVideo)) {
                break;
            }
            i12++;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        int size2 = a().size();
        if (aVar != null) {
            num2 = Integer.valueOf(aVar.c());
        } else {
            num2 = null;
        }
        if (uGCVideo != null) {
            num = Integer.valueOf(uGCVideo.getEp());
        }
        aVar2.c("VideoFloat", "shorttv-----playNext, size:" + size2 + ", ep:" + num2 + " nextEp:" + num, true);
        if (uGCVideo == null) {
            return false;
        }
        int i13 = i12 + 5;
        if (a().size() > i13) {
            ShorttvModel.UGCVideo uGCVideo3 = (ShorttvModel.UGCVideo) a().get(i13);
            if (uGCVideo3 instanceof ShorttvModel.UGCVideo) {
                uGCVideo3.isDataNotComplete();
            }
        }
        if (aVar != null) {
            aVar.z(uGCVideo.getEp());
            aVar.F(0);
            com.transsion.player.orplayer.g f11 = aVar.f();
            String playUrl = uGCVideo.getPlayUrl();
            if (playUrl == null) {
                playUrl = "";
            }
            f11.seekTo(playUrl, 0);
            aVar.f().play();
        }
        return true;
    }

    public void n(px.a aVar) {
        p(this, aVar, (Function0) null, 2, (Object) null);
    }

    public void q(List list) {
        Intrinsics.h(list, "list");
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        a.C0299a.f(aVar, "VideoFloat", "shorttv-----setPlayList:" + size, false, 4, (Object) null);
        a().clear();
        a().addAll(list);
    }
}
