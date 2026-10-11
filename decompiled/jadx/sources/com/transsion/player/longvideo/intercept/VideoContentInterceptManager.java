package com.transsion.player.longvideo.intercept;

import android.app.Application;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.util.b0;
import go.a;
import go.b;
import ho.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import ti.n;

/* compiled from: source */
public final class VideoContentInterceptManager {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f56976a = LazyKt.b(new i0());

    /* access modifiers changed from: private */
    public final String h() {
        String simpleName = VideoContentInterceptManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final PlaybackRecordDao i() {
        return (PlaybackRecordDao) this.f56976a.getValue();
    }

    /* access modifiers changed from: private */
    public final void j(a aVar, PlaybackRecordTable playbackRecordTable, j jVar, com.transsion.player.ui.longvideo.a aVar2, PlaybackInterceptionManager playbackInterceptionManager, d dVar) {
        Subject subject;
        Subject subject2;
        VipInfo vipInfo;
        Subject m11;
        b bVar;
        String str;
        int i11;
        Subject m12;
        Subject m13;
        Subject m14;
        a aVar3 = aVar;
        j jVar2 = jVar;
        com.transsion.player.ui.longvideo.a aVar4 = aVar2;
        d dVar2 = dVar;
        h0 h0Var = h0.f57028a;
        VipInfo vipInfo2 = null;
        if (aVar3 != null) {
            subject = aVar.m();
        } else {
            subject = null;
        }
        boolean f11 = h0Var.f(subject);
        if (aVar3 != null) {
            subject2 = aVar.m();
        } else {
            subject2 = null;
        }
        int a11 = h0Var.a(subject2);
        a.C0299a aVar5 = lg.a.f27369a;
        String h11 = h();
        if (aVar3 == null || (m14 = aVar.m()) == null) {
            vipInfo = null;
        } else {
            vipInfo = m14.getVipInfo();
        }
        a.C0299a.f(aVar5, "premium_p", h11 + " --> intercept() --> 资源内容拦截 --> isVipResource = " + f11 + " --> vipInfo = " + vipInfo, false, 4, (Object) null);
        int i12 = 0;
        if (f11) {
            if (playbackRecordTable != null) {
                i12 = playbackRecordTable.getEp();
            }
            String h12 = h();
            if (!(aVar3 == null || (m13 = aVar.m()) == null)) {
                vipInfo2 = m13.getVipInfo();
            }
            a.C0299a.f(aVar5, "premium_p", h12 + " --> intercept() --> 资源内容拦截 --> vipInfo = " + vipInfo2 + " --> ep = " + i12 + " --> freeEpisodeCount = " + a11, false, 4, (Object) null);
            if (i12 > a11 || i12 <= 0) {
                jVar2.f61791n.onShowPremium(playbackInterceptionManager, aVar3);
                jVar2.f61792o.setVisibility(8);
                PlaybackInterceptionManager.X(playbackInterceptionManager, true, "vip_intercept_auto", n.f63665a.b(), false, 8, (Object) null);
                return;
            }
            jVar2.f61791n.postDelayed(new j0(this, a11, playbackRecordTable, jVar, dVar, aVar2), 200);
            return;
        }
        PlaybackInterceptionManager playbackInterceptionManager2 = playbackInterceptionManager;
        if (e.f57012a.c()) {
            a.C0299a.f(aVar5, "premium_p", h() + " --> intercept() --> 使用每日免费次数", false, 4, (Object) null);
            if (dVar2 != null) {
                bVar = dVar.c();
            } else {
                bVar = null;
            }
            b0 b0Var = b0.f71893a;
            if (bVar != null) {
                str = bVar.d();
            } else {
                str = null;
            }
            int a12 = b0Var.a(str);
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                i11 = iPremiumApi.t();
            } else {
                i11 = 720;
            }
            if (a12 >= i11) {
                VideoContentInterceptView videoContentInterceptView = jVar2.f61791n;
                if (!(aVar3 == null || (m12 = aVar.m()) == null)) {
                    vipInfo2 = m12.getGenre();
                }
                videoContentInterceptView.onShowResolutionRatio(playbackRecordTable, vipInfo2, playbackInterceptionManager, aVar, dVar);
                jVar2.f61792o.setVisibility(8);
                return;
            }
            jVar2.f61791n.postDelayed(new k0(jVar2, dVar2, aVar4), 200);
        } else if (playbackRecordTable == null || !playbackRecordTable.getRewardUnlock()) {
            VideoContentInterceptView videoContentInterceptView2 = jVar2.f61791n;
            if (!(aVar3 == null || (m11 = aVar.m()) == null)) {
                vipInfo2 = m11.getGenre();
            }
            videoContentInterceptView2.onShowResolutionRatio(playbackRecordTable, vipInfo2, playbackInterceptionManager, aVar, dVar);
            jVar2.f61792o.setVisibility(8);
        } else {
            a.C0299a.f(aVar5, "premium_p", h() + " --> intercept() --> 已解锁", false, 4, (Object) null);
            jVar2.f61791n.postDelayed(new l0(jVar2, dVar2, aVar4), 200);
        }
    }

    /* access modifiers changed from: private */
    public static final void k(VideoContentInterceptManager videoContentInterceptManager, int i11, PlaybackRecordTable playbackRecordTable, j jVar, d dVar, com.transsion.player.ui.longvideo.a aVar) {
        Integer num;
        a.C0299a aVar2 = lg.a.f27369a;
        String h11 = videoContentInterceptManager.h();
        if (playbackRecordTable != null) {
            num = Integer.valueOf(playbackRecordTable.getEp());
        } else {
            num = null;
        }
        a.C0299a.f(aVar2, "premium_p", h11 + " --> intercept() --> freeEpisodeCount = " + i11 + " --> ep = " + num + " --> 当前可以免费播放", false, 4, (Object) null);
        jVar.f61791n.setVisibility(8);
        if (dVar != null) {
            dVar.d();
        }
        if (aVar != null) {
            aVar.play();
        }
    }

    /* access modifiers changed from: private */
    public static final void l(j jVar, d dVar, com.transsion.player.ui.longvideo.a aVar) {
        jVar.f61791n.setVisibility(8);
        if (dVar != null) {
            dVar.d();
        }
        if (aVar != null) {
            aVar.play();
        }
        if (dVar != null) {
            dVar.e();
        }
        e.f57012a.a();
    }

    /* access modifiers changed from: private */
    public static final void m(j jVar, d dVar, com.transsion.player.ui.longvideo.a aVar) {
        jVar.f61791n.setVisibility(8);
        if (dVar != null) {
            dVar.d();
        }
        if (aVar != null) {
            aVar.play();
        }
    }

    /* access modifiers changed from: private */
    public static final PlaybackRecordDao o() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).v1();
    }

    public final void n(go.a aVar, j jVar, com.transsion.player.ui.longvideo.a aVar2, PlaybackInterceptionManager playbackInterceptionManager, d dVar) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        j jVar2 = jVar;
        Intrinsics.h(jVar, "viewBinding");
        PlaybackInterceptionManager playbackInterceptionManager2 = playbackInterceptionManager;
        Intrinsics.h(playbackInterceptionManager, "interceptionManager");
        if (aVar != null) {
            Context context = jVar.getRoot().getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new VideoContentInterceptManager$intercept$1$1(this, aVar, aVar, jVar, aVar2, playbackInterceptionManager, dVar, (Continuation<? super VideoContentInterceptManager$intercept$1$1>) null), 3, (Object) null);
            }
        }
    }
}
