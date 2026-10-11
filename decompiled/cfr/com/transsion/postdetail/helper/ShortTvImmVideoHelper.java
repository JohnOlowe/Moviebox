/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import androidx.appcompat.widget.x;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater$d;
import androidx.core.view.d2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper$a;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper$loadCache$1;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper$saveCache$1;
import com.transsion.postdetail.helper.g;
import com.transsion.postdetail.helper.h;
import com.transsion.postdetail.helper.i;
import com.transsion.postdetail.helper.j;
import com.transsion.postdetail.helper.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class ShortTvImmVideoHelper {
    public static final ShortTvImmVideoHelper$a k;
    private static final Lazy l;
    private final List a;
    private int b;
    private final Map c;
    private final Lazy d;
    private boolean e;
    private boolean f;
    private List g;
    private List h;
    private List i;
    private boolean j;

    static {
        Object object = new ShortTvImmVideoHelper$a(null);
        k = object;
        object = new h();
        l = LazyKt.b((Function0)object);
    }

    public ShortTvImmVideoHelper() {
        boolean bl;
        boolean bl2;
        Object object = new ArrayList();
        this.a = object;
        this.c = object;
        object = new g();
        this.d = object = LazyKt.b((Function0)object);
        this.e = bl2 = true;
        this.f = bl2;
        Object object2 = new ArrayList();
        this.g = object2;
        object2 = new ArrayList();
        this.h = object2;
        object2 = com.transsion.baselib.report.launch.b.a;
        this.e = bl = ((b)object2).b().getBoolean("k_imm_video_guide", bl2);
        this.f = bl2 = ((b)object2).b().getBoolean("k_short_tv_guide", bl2);
    }

    private static final b0 B() {
        b0 b02 = new b0();
        return b02;
    }

    public static /* synthetic */ ShortTvImmVideoHelper a() {
        return ShortTvImmVideoHelper.r();
    }

    public static /* synthetic */ void b(ShortTvImmVideoHelper shortTvImmVideoHelper, View view, int n8, ViewGroup viewGroup) {
        ShortTvImmVideoHelper.w(shortTvImmVideoHelper, view, n8, viewGroup);
    }

    public static /* synthetic */ b0 c() {
        return ShortTvImmVideoHelper.B();
    }

    public static /* synthetic */ void d(ShortTvImmVideoHelper shortTvImmVideoHelper, View view, int n8, ViewGroup viewGroup) {
        ShortTvImmVideoHelper.x(shortTvImmVideoHelper, view, n8, viewGroup);
    }

    public static /* synthetic */ void e(FragmentActivity fragmentActivity, ShortTvImmVideoHelper shortTvImmVideoHelper) {
        ShortTvImmVideoHelper.q(fragmentActivity, shortTvImmVideoHelper);
    }

    public static final /* synthetic */ List f(ShortTvImmVideoHelper shortTvImmVideoHelper) {
        return shortTvImmVideoHelper.i;
    }

    public static final /* synthetic */ Lazy g() {
        return l;
    }

    public static final /* synthetic */ void h(ShortTvImmVideoHelper shortTvImmVideoHelper, Video video) {
        shortTvImmVideoHelper.u(video);
    }

    public static final /* synthetic */ void i(ShortTvImmVideoHelper shortTvImmVideoHelper, List list2) {
        shortTvImmVideoHelper.i = list2;
    }

    private static final void q(FragmentActivity object, ShortTvImmVideoHelper object2) {
        float f9;
        int n8;
        int n9;
        int n10;
        boolean n102 = ((Activity)object).isFinishing();
        if (n102) {
            return;
        }
        if ((object = ((Activity)object).getWindow()) != null && (object = ((Window)object).getDecorView()) != null && (object = ((View)object).getRootWindowInsets()) != null) {
            object = d2.a((WindowInsets)object);
        } else {
            n10 = 0;
            object = null;
        }
        if (object != null && (n9 = x.a((Insets)object)) <= (n8 = a0.a(f9 = 40.0f))) {
            ((ShortTvImmVideoHelper)object2).b = n10 = x.a((Insets)object);
            a$a a$a = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("on get navigation gesture height = ");
            ((StringBuilder)object2).append(n10);
            String string2 = ((StringBuilder)object2).toString();
            a$a.f(a$a, "ImmVideoHelper", string2, false, 4, null);
            return;
        }
        a$a.f(lg.a.a, "ImmVideoHelper", "is open navigation bar 2", false, 4, null);
    }

    private static final ShortTvImmVideoHelper r() {
        ShortTvImmVideoHelper shortTvImmVideoHelper = new ShortTvImmVideoHelper();
        return shortTvImmVideoHelper;
    }

    private final void u(Video object) {
        if (object != null && (object = ((Video)object).getUrl()) != null) {
            ORPlayerPreloadManager oRPlayerPreloadManager = ORPlayerPreloadManager.i.a();
            long l8 = 3000L;
            oRPlayerPreloadManager.j((String)object, l8);
        }
    }

    private static final void w(ShortTvImmVideoHelper object, View view, int n8, ViewGroup object2) {
        Intrinsics.h(view, "view");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        object2 = "for you preloadItemViews completion, ";
        stringBuilder.append((String)object2);
        stringBuilder.append(view);
        String string2 = stringBuilder.toString();
        int n9 = 4;
        String string3 = "ShortTvImmVideoPlayer";
        a$a.f(a$a, string3, string2, false, n9, null);
        n8 = ((ShortTvImmVideoHelper)object).j ? 1 : 0;
        if (n8 == 0) {
            object = ((ShortTvImmVideoHelper)object).g;
            object.add(view);
        }
    }

    private static final void x(ShortTvImmVideoHelper object, View view, int n8, ViewGroup object2) {
        Intrinsics.h(view, "view");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        object2 = "detail preloadItemViews completion, ";
        stringBuilder.append((String)object2);
        stringBuilder.append(view);
        String string2 = stringBuilder.toString();
        int n9 = 4;
        String string3 = "ShortTvImmVideoPlayer";
        a$a.f(a$a, string3, string2, false, n9, null);
        n8 = ((ShortTvImmVideoHelper)object).j ? 1 : 0;
        if (n8 == 0) {
            object = ((ShortTvImmVideoHelper)object).h;
            object.add(view);
        }
    }

    public final void A() {
        a$a.v(lg.a.a, "ImmVideoPlayer", "-- setVideoGuideShown", false, 4, null);
        this.e = false;
        com.transsion.baselib.report.launch.b.a.b().putBoolean("k_imm_video_guide", false);
    }

    public final void j() {
        this.a.clear();
    }

    public final List k() {
        return this.a;
    }

    public final List l() {
        return this.g;
    }

    public final int m() {
        return this.b;
    }

    public final b0 n() {
        return (b0)this.d.getValue();
    }

    public final Map o() {
        return this.c;
    }

    public final void p(FragmentActivity fragmentActivity) {
        Object object = "activity";
        Intrinsics.h(fragmentActivity, (String)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 < n9) {
            this.b = 0;
            return;
        }
        n8 = com.blankj.utilcode.util.d.a();
        if (n8 > (n9 = 50)) {
            a$a.f(lg.a.a, "ImmVideoHelper", "is open navigation bar", false, 4, null);
            this.b = 0;
            return;
        }
        object = fragmentActivity.getWindow();
        if (object != null) {
            object = ((Window)object).getDecorView();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            i i8 = new i(fragmentActivity, this);
            ((View)object).post(i8);
        }
    }

    public final boolean s() {
        return this.e;
    }

    public final void t() {
        int n8;
        List list2 = (List)this.n().f();
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            list2 = null;
        }
        if (n8 > 0) {
            return;
        }
        n0 n02 = o0.a(y0.b());
        ShortTvImmVideoHelper$loadCache$1 shortTvImmVideoHelper$loadCache$1 = new ShortTvImmVideoHelper$loadCache$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTvImmVideoHelper$loadCache$1, 3, null);
    }

    public final void v(Context context) {
        AsyncLayoutInflater$d asyncLayoutInflater$d;
        int n8;
        int n9;
        Intrinsics.h(context, "context");
        int n10 = 0;
        this.j = false;
        AsyncLayoutInflater asyncLayoutInflater = null;
        for (int i8 = 0; i8 < (n9 = 2); ++i8) {
            AsyncLayoutInflater asyncLayoutInflater2 = new AsyncLayoutInflater(context);
            n8 = R$layout.item_short_tv_immersion_video;
            asyncLayoutInflater$d = new j(this);
            asyncLayoutInflater2.a(n8, null, asyncLayoutInflater$d);
        }
        while (n10 < n9) {
            asyncLayoutInflater = new AsyncLayoutInflater(context);
            n8 = com.transsion.shorttv.R$layout.short_tv_item_video;
            asyncLayoutInflater$d = new k(this);
            asyncLayoutInflater.a(n8, null, asyncLayoutInflater$d);
            ++n10;
        }
    }

    public final void y() {
        this.j = true;
        this.g.clear();
        this.h.clear();
    }

    public final void z(List list2) {
        boolean bl;
        Object object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            object = this.n().f();
            bl = Intrinsics.c(list2, object);
            if (bl) {
                return;
            }
            n0 n02 = o0.a(y0.b());
            bl = false;
            object = null;
            ShortTvImmVideoHelper$saveCache$1 shortTvImmVideoHelper$saveCache$1 = new ShortTvImmVideoHelper$saveCache$1(list2, this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, shortTvImmVideoHelper$saveCache$1, n8, null);
        }
    }
}

