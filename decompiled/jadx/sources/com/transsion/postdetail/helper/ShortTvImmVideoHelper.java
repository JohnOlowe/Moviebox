package com.transsion.postdetail.helper;

import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.postdetail.R$layout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class ShortTvImmVideoHelper {

    /* renamed from: k  reason: collision with root package name */
    public static final a f57743k = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public static final Lazy f57744l = LazyKt.b(new h());

    /* renamed from: a  reason: collision with root package name */
    private final List f57745a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private int f57746b;

    /* renamed from: c  reason: collision with root package name */
    private final Map f57747c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f57748d = LazyKt.b(new g());

    /* renamed from: e  reason: collision with root package name */
    private boolean f57749e = true;

    /* renamed from: f  reason: collision with root package name */
    private boolean f57750f = true;

    /* renamed from: g  reason: collision with root package name */
    private List f57751g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private List f57752h = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public List f57753i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f57754j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShortTvImmVideoHelper a() {
            return (ShortTvImmVideoHelper) ShortTvImmVideoHelper.f57744l.getValue();
        }

        private a() {
        }
    }

    public ShortTvImmVideoHelper() {
        b bVar = b.f1681a;
        this.f57749e = bVar.b().getBoolean("k_imm_video_guide", true);
        this.f57750f = bVar.b().getBoolean("k_short_tv_guide", true);
    }

    /* access modifiers changed from: private */
    public static final b0 B() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final void q(FragmentActivity fragmentActivity, ShortTvImmVideoHelper shortTvImmVideoHelper) {
        Insets insets;
        View decorView;
        WindowInsets rootWindowInsets;
        if (!fragmentActivity.isFinishing()) {
            Window window = fragmentActivity.getWindow();
            if (window == null || (decorView = window.getDecorView()) == null || (rootWindowInsets = decorView.getRootWindowInsets()) == null) {
                insets = null;
            } else {
                insets = rootWindowInsets.getMandatorySystemGestureInsets();
            }
            if (insets == null || insets.bottom > a0.a(40.0f)) {
                a.C0299a.f(lg.a.f27369a, "ImmVideoHelper", "is open navigation bar 2", false, 4, (Object) null);
                return;
            }
            int a11 = insets.bottom;
            shortTvImmVideoHelper.f57746b = a11;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "ImmVideoHelper", "on get navigation gesture height = " + a11, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final ShortTvImmVideoHelper r() {
        return new ShortTvImmVideoHelper();
    }

    /* access modifiers changed from: private */
    public final void u(Video video) {
        String url;
        if (video != null && (url = video.getUrl()) != null) {
            ORPlayerPreloadManager.f57298i.a().j(url, 3000);
        }
    }

    /* access modifiers changed from: private */
    public static final void w(ShortTvImmVideoHelper shortTvImmVideoHelper, View view, int i11, ViewGroup viewGroup) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "ShortTvImmVideoPlayer", "for you preloadItemViews completion, " + view, false, 4, (Object) null);
        if (!shortTvImmVideoHelper.f57754j) {
            shortTvImmVideoHelper.f57751g.add(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void x(ShortTvImmVideoHelper shortTvImmVideoHelper, View view, int i11, ViewGroup viewGroup) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "ShortTvImmVideoPlayer", "detail preloadItemViews completion, " + view, false, 4, (Object) null);
        if (!shortTvImmVideoHelper.f57754j) {
            shortTvImmVideoHelper.f57752h.add(view);
        }
    }

    public final void A() {
        a.C0299a.v(lg.a.f27369a, "ImmVideoPlayer", "-- setVideoGuideShown", false, 4, (Object) null);
        this.f57749e = false;
        b.f1681a.b().putBoolean("k_imm_video_guide", false);
    }

    public final void j() {
        this.f57745a.clear();
    }

    public final List k() {
        return this.f57745a;
    }

    public final List l() {
        return this.f57751g;
    }

    public final int m() {
        return this.f57746b;
    }

    public final b0 n() {
        return (b0) this.f57748d.getValue();
    }

    public final Map o() {
        return this.f57747c;
    }

    public final void p(FragmentActivity fragmentActivity) {
        View view;
        Intrinsics.h(fragmentActivity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            this.f57746b = 0;
        } else if (d.a() > 50) {
            a.C0299a.f(lg.a.f27369a, "ImmVideoHelper", "is open navigation bar", false, 4, (Object) null);
            this.f57746b = 0;
        } else {
            Window window = fragmentActivity.getWindow();
            if (window != null) {
                view = window.getDecorView();
            } else {
                view = null;
            }
            if (view != null) {
                view.post(new i(fragmentActivity, this));
            }
        }
    }

    public final boolean s() {
        return this.f57749e;
    }

    public final void t() {
        int i11;
        List list = (List) n().f();
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        if (i11 <= 0) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvImmVideoHelper$loadCache$1(this, (Continuation<? super ShortTvImmVideoHelper$loadCache$1>) null), 3, (Object) null);
        }
    }

    public final void v(Context context) {
        Intrinsics.h(context, "context");
        this.f57754j = false;
        for (int i11 = 0; i11 < 2; i11++) {
            new AsyncLayoutInflater(context).a(R$layout.item_short_tv_immersion_video, (ViewGroup) null, new j(this));
        }
        for (int i12 = 0; i12 < 2; i12++) {
            new AsyncLayoutInflater(context).a(com.transsion.shorttv.R$layout.short_tv_item_video, (ViewGroup) null, new k(this));
        }
    }

    public final void y() {
        this.f57754j = true;
        this.f57751g.clear();
        this.f57752h.clear();
    }

    public final void z(List list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty() && !Intrinsics.c(list, n().f())) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvImmVideoHelper$saveCache$1(list, this, (Continuation<? super ShortTvImmVideoHelper$saveCache$1>) null), 3, (Object) null);
        }
    }
}
