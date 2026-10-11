package com.transsion.postdetail.shorttv.factory;

import android.os.Build;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.postdetail.util.ShortTVFloatManager;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.manager.a0;
import js.j;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ox.b;
import ox.c;
import ox.e;
import sx.a;

/* compiled from: source */
public final class g implements qs.g {

    /* compiled from: source */
    public static final class a implements sx.a {
        a() {
        }

        public boolean a(px.a aVar) {
            return ShortTVFloatManager.f59037b.r(aVar);
        }

        public void b(px.a aVar) {
            a.C0846a.a(this, aVar);
            ShortTVFloatManager.f59037b.p(aVar);
        }

        public void c(px.a aVar) {
            ShortTVFloatManager shortTVFloatManager = ShortTVFloatManager.f59037b;
            shortTVFloatManager.o();
            shortTVFloatManager.t(aVar);
        }
    }

    private final px.a j(j jVar) {
        px.a aVar = new px.a(jVar.g(), jVar.c(), (ViewGroup) null, FloatPlayType.SHORT_TV, jVar.i(), jVar.h(), jVar.a(), "", jVar.e());
        aVar.J(Integer.valueOf(SubjectType.SHORT_TV.getValue()));
        aVar.A(jVar.b());
        aVar.B(jVar.d());
        return aVar;
    }

    /* access modifiers changed from: private */
    public static final Unit k(FragmentActivity fragmentActivity, boolean z10) {
        if (z10) {
            fragmentActivity.finish();
        }
        return Unit.f74408a;
    }

    public void a(FragmentActivity fragmentActivity, boolean z10, boolean z11, ViewGroup viewGroup) {
        Intrinsics.h(fragmentActivity, "activity");
        e.a aVar = e.f76209a;
        if (aVar.b().c() && b.f1681a.b().getBoolean("k_pip_enable", true)) {
            aVar.b().a(fragmentActivity, true, z11, viewGroup);
        }
    }

    public void b(FragmentActivity fragmentActivity, String str, String str2, String str3) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "pageName");
        ox.b.f76203a.c().e(fragmentActivity, str, (String) null, str2, str3);
    }

    public void c() {
        b.C0836b.a(ox.b.f76203a.c(), false, 1, (Object) null);
    }

    public com.transsion.player.orplayer.g d(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return a0.f70040a.b(ShortTVFloatManager.f59037b.k(str));
    }

    public boolean e(com.transsion.player.orplayer.g gVar) {
        return a0.f70040a.c(gVar);
    }

    public boolean f(com.transsion.player.orplayer.g gVar) {
        return c.f76208a.c(gVar);
    }

    public void g(FragmentActivity fragmentActivity, j jVar) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(jVar, "bean");
        px.a j11 = j(jVar);
        if (!com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true)) {
            lg.a.f27369a.c("VideoFloat", "shottv 设置页pip开关被关闭了", true);
            return;
        }
        e.a aVar = e.f76209a;
        if (aVar.b().c()) {
            lg.a.f27369a.c("VideoFloat-pip", "shottv 当前可用画中画，使用画中画播放", true);
            aVar.b().k(fragmentActivity, j11, FloatActionType.HOME, false);
            return;
        }
        ShortTVFloatManager.f59037b.w(jVar.f());
        ox.b.f76203a.c().g(fragmentActivity, j11, false, false, new f(fragmentActivity), new a());
    }

    public void h(boolean z10, FragmentActivity fragmentActivity, j jVar) {
        Intrinsics.h(jVar, "bean");
        if (z10) {
            if (fragmentActivity != null && !fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
                px.a j11 = j(jVar);
                if (Build.VERSION.SDK_INT >= 31) {
                    e.f76209a.b().h(fragmentActivity, j11);
                }
            } else {
                return;
            }
        }
        e.f76209a.b().onPipModeChanged(z10);
    }
}
