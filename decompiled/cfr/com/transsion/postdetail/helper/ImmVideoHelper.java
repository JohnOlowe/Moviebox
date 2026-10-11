/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.appcompat.widget.x;
import androidx.core.view.d2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.a0;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.postdetail.helper.ImmVideoHelper$a;
import com.transsion.postdetail.helper.ImmVideoHelper$loadCache$1;
import com.transsion.postdetail.helper.ImmVideoHelper$saveCache$1;
import com.transsion.postdetail.helper.b;
import com.transsion.postdetail.helper.c;
import com.transsion.postdetail.helper.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class ImmVideoHelper {
    public static final ImmVideoHelper$a h;
    private static final Lazy i;
    private final List a;
    private int b;
    private final Map c;
    private final Lazy d;
    private boolean e;
    private boolean f;
    private boolean g;

    static {
        Object object = new ImmVideoHelper$a(null);
        h = object;
        object = new c();
        i = LazyKt.b((Function0)object);
    }

    public ImmVideoHelper() {
        boolean bl;
        boolean bl2;
        Object object = new ArrayList();
        this.a = object;
        this.c = object;
        object = new b();
        this.d = object = LazyKt.b((Function0)object);
        this.e = bl2 = true;
        this.f = bl2;
        this.g = bl2;
        com.transsion.baselib.report.launch.b b9 = com.transsion.baselib.report.launch.b.a;
        this.e = bl = b9.b().getBoolean("k_imm_video_guide", bl2);
        this.g = bl = b9.b().getBoolean("k_short_tv_guide", bl2);
        this.f = bl2 = b9.b().getBoolean("k_imm_video_guide_from_trending", bl2);
    }

    public static /* synthetic */ void a(FragmentActivity fragmentActivity, ImmVideoHelper immVideoHelper) {
        ImmVideoHelper.l(fragmentActivity, immVideoHelper);
    }

    public static /* synthetic */ b0 b() {
        return ImmVideoHelper.v();
    }

    public static /* synthetic */ ImmVideoHelper c() {
        return ImmVideoHelper.m();
    }

    public static final /* synthetic */ Lazy d() {
        return i;
    }

    public static final /* synthetic */ void e(ImmVideoHelper immVideoHelper, List list2) {
        immVideoHelper.q(list2);
    }

    private static final void l(FragmentActivity object, ImmVideoHelper object2) {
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
            ((ImmVideoHelper)object2).b = n10 = x.a((Insets)object);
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

    private static final ImmVideoHelper m() {
        ImmVideoHelper immVideoHelper = new ImmVideoHelper();
        return immVideoHelper;
    }

    private final void q(List object) {
        if (object != null) {
            Object object2 = object;
            object2 = (Collection)object;
            boolean bl = object2.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                bl = false;
                object2 = null;
                if ((object = ((Video)object.get(0)).getUrl()) != null) {
                    object2 = ORPlayerPreloadManager.i.a();
                    long l8 = 3000L;
                    ((ORPlayerPreloadManager)object2).j((String)object, l8);
                }
            }
        }
    }

    private static final b0 v() {
        b0 b02 = new b0();
        return b02;
    }

    public final void f() {
        this.a.clear();
    }

    public final List g() {
        return this.a;
    }

    public final int h() {
        return this.b;
    }

    public final b0 i() {
        return (b0)this.d.getValue();
    }

    public final Map j() {
        return this.c;
    }

    public final void k(FragmentActivity fragmentActivity) {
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
            d d9 = new d(fragmentActivity, this);
            ((View)object).post(d9);
        }
    }

    public final boolean n() {
        return this.e;
    }

    public final boolean o() {
        return this.f;
    }

    public final void p() {
        n0 n02 = o0.a(y0.b());
        ImmVideoHelper$loadCache$1 immVideoHelper$loadCache$1 = new ImmVideoHelper$loadCache$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, immVideoHelper$loadCache$1, 3, null);
    }

    public final void r(List list2) {
        boolean bl;
        Collection collection = list2;
        collection = list2;
        if (collection != null && !(bl = collection.isEmpty())) {
            n0 n02 = o0.a(y0.b());
            bl = false;
            collection = null;
            ImmVideoHelper$saveCache$1 immVideoHelper$saveCache$1 = new ImmVideoHelper$saveCache$1(list2, this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, immVideoHelper$saveCache$1, n8, null);
        }
    }

    public final void s(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, "data");
        Object object = postSubjectItem.getMedia();
        if (object != null && (object = ((Media)object).getVideo()) != null) {
            object = (Collection)object;
            boolean bl = object.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                this.f();
                postSubjectItem = PostSubjectItem.Companion.a(postSubjectItem);
                object = this.a;
                object.add(postSubjectItem);
            }
        }
    }

    public final void t() {
        a$a.v(lg.a.a, "ImmVideoPlayer", "-- setVideoGuideShown", false, 4, null);
        this.e = false;
        com.transsion.baselib.report.launch.b.a.b().putBoolean("k_imm_video_guide", false);
    }

    public final void u() {
        a$a.v(lg.a.a, "ImmVideoPlayer", "-- setVideoGuideShownFromTrending", false, 4, null);
        this.f = false;
        com.transsion.baselib.report.launch.b.a.b().putBoolean("k_imm_video_guide_from_trending", false);
    }
}

