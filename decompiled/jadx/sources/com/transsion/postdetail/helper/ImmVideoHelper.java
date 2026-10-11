package com.transsion.postdetail.helper;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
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
public final class ImmVideoHelper {

    /* renamed from: h  reason: collision with root package name */
    public static final a f57729h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Lazy f57730i = LazyKt.b(new c());

    /* renamed from: a  reason: collision with root package name */
    private final List f57731a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private int f57732b;

    /* renamed from: c  reason: collision with root package name */
    private final Map f57733c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f57734d = LazyKt.b(new b());

    /* renamed from: e  reason: collision with root package name */
    private boolean f57735e = true;

    /* renamed from: f  reason: collision with root package name */
    private boolean f57736f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f57737g = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ImmVideoHelper a() {
            return (ImmVideoHelper) ImmVideoHelper.f57730i.getValue();
        }

        private a() {
        }
    }

    public ImmVideoHelper() {
        b bVar = b.f1681a;
        this.f57735e = bVar.b().getBoolean("k_imm_video_guide", true);
        this.f57737g = bVar.b().getBoolean("k_short_tv_guide", true);
        this.f57736f = bVar.b().getBoolean("k_imm_video_guide_from_trending", true);
    }

    /* access modifiers changed from: private */
    public static final void l(FragmentActivity fragmentActivity, ImmVideoHelper immVideoHelper) {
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
            immVideoHelper.f57732b = a11;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "ImmVideoHelper", "on get navigation gesture height = " + a11, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final ImmVideoHelper m() {
        return new ImmVideoHelper();
    }

    /* access modifiers changed from: private */
    public final void q(List list) {
        String url;
        if (list != null && (!list.isEmpty()) && (url = ((Video) list.get(0)).getUrl()) != null) {
            ORPlayerPreloadManager.f57298i.a().j(url, 3000);
        }
    }

    /* access modifiers changed from: private */
    public static final b0 v() {
        return new b0();
    }

    public final void f() {
        this.f57731a.clear();
    }

    public final List g() {
        return this.f57731a;
    }

    public final int h() {
        return this.f57732b;
    }

    public final b0 i() {
        return (b0) this.f57734d.getValue();
    }

    public final Map j() {
        return this.f57733c;
    }

    public final void k(FragmentActivity fragmentActivity) {
        View view;
        Intrinsics.h(fragmentActivity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            this.f57732b = 0;
        } else if (d.a() > 50) {
            a.C0299a.f(lg.a.f27369a, "ImmVideoHelper", "is open navigation bar", false, 4, (Object) null);
            this.f57732b = 0;
        } else {
            Window window = fragmentActivity.getWindow();
            if (window != null) {
                view = window.getDecorView();
            } else {
                view = null;
            }
            if (view != null) {
                view.post(new d(fragmentActivity, this));
            }
        }
    }

    public final boolean n() {
        return this.f57735e;
    }

    public final boolean o() {
        return this.f57736f;
    }

    public final void p() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ImmVideoHelper$loadCache$1(this, (Continuation<? super ImmVideoHelper$loadCache$1>) null), 3, (Object) null);
    }

    public final void r(List list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ImmVideoHelper$saveCache$1(list, this, (Continuation<? super ImmVideoHelper$saveCache$1>) null), 3, (Object) null);
        }
    }

    public final void s(PostSubjectItem postSubjectItem) {
        List<Video> video;
        Intrinsics.h(postSubjectItem, "data");
        Media media = postSubjectItem.getMedia();
        if (media != null && (video = media.getVideo()) != null && (!video.isEmpty())) {
            f();
            this.f57731a.add(PostSubjectItem.Companion.a(postSubjectItem));
        }
    }

    public final void t() {
        a.C0299a.v(lg.a.f27369a, "ImmVideoPlayer", "-- setVideoGuideShown", false, 4, (Object) null);
        this.f57735e = false;
        b.f1681a.b().putBoolean("k_imm_video_guide", false);
    }

    public final void u() {
        a.C0299a.v(lg.a.f27369a, "ImmVideoPlayer", "-- setVideoGuideShownFromTrending", false, 4, (Object) null);
        this.f57736f = false;
        b.f1681a.b().putBoolean("k_imm_video_guide_from_trending", false);
    }
}
