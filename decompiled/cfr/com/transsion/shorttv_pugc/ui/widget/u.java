/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv_pugc.ui.widget.a;
import com.transsion.shorttv_pugc.ui.widget.u$a;
import com.transsion.shorttv_pugc.ui.widget.u$b;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import r6.f;

public final class u
extends gt.a
implements r {
    public static final u$a l;
    private final Fragment a;
    private final BaseProviderMultiAdapter b;
    private final g c;
    private final ORPlayerView d;
    private PagerLayoutManager e;
    private int f;
    private int g;
    private boolean h;
    private View i;
    private boolean j;
    private boolean k;

    static {
        u$a u$a;
        l = u$a = new u$a(null);
    }

    public u(Fragment fragment, BaseProviderMultiAdapter baseProviderMultiAdapter, g g9, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(fragment, "fragment");
        this.a = fragment;
        this.b = baseProviderMultiAdapter;
        this.c = g9;
        this.d = oRPlayerView;
        this.e = pagerLayoutManager;
        this.h = true;
        fragment.getLifecycle().a(this);
    }

    private final void e() {
        boolean bl;
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            object = ((f)object).i();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = LoadMoreStatus.Fail;
        if (object == object2 && (bl = ((m)(object = m.a)).e())) {
            object2 = lg.a.a;
            int n8 = 4;
            String string2 = "ShortTvControl";
            String string3 = "current is fail, try load more";
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = this.b.h0();
            ((f)object).w();
        }
    }

    private final void j(int n8, View object) {
        this.i = object;
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("ep = ");
        ((StringBuilder)object3).append(n8);
        String string2 = ((StringBuilder)object3).toString();
        int n9 = 4;
        object3 = "ShortTvControl";
        int n10 = 0;
        Object object4 = null;
        a$a.f((a$a)object2, (String)object3, string2, false, n9, null);
        if (n8 < 0) {
            return;
        }
        object2 = this.b;
        object3 = null;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                string2 = object2.next();
                object4 = string2;
                object4 = (ShorttvModel$UGCVideo)((Object)string2);
                n10 = ((ShorttvModel$UGCVideo)object4).getEp();
                if (n10 != (n9 = ShortTvExtKt.l(n8))) continue;
                object3 = string2;
                break;
            }
            object3 = (ShorttvModel$UGCVideo)object3;
        }
        this.f = n8;
        n8 = object instanceof a;
        if (n8 != 0) {
            object = (a)object;
            g g9 = this.c;
            object2 = this.d;
            object.onPageSelected(g9, (ORPlayerView)object2, (ShorttvModel$UGCVideo)object3);
        }
    }

    public void a(int n8, boolean bl, View view) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onEachPageSelected, position = ");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        String[] stringArray = new String[]{string2};
        a$a.r(a$a, "ShortTvControl", stringArray, false, 4, null);
    }

    public void b(View view) {
        int n8 = this.j;
        if (n8 != 0) {
            this.j = false;
            return;
        }
        PagerLayoutManager pagerLayoutManager = this.e;
        if (pagerLayoutManager != null) {
            n8 = pagerLayoutManager.findFirstVisibleItemPosition();
            a$a a$a = lg.a.a;
            int n9 = this.f;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("onInitComplete, position = ");
            charSequence.append(n8);
            charSequence.append(", ----- currentPosition = ");
            charSequence.append(n9);
            charSequence = charSequence.toString();
            int n10 = 4;
            String string2 = "ShortTvControl";
            a$a.v(a$a, string2, (String)charSequence, false, n10, null);
            int n11 = this.f;
            if (n11 == n8) {
                return;
            }
            n11 = -1;
            if (n8 != n11) {
                this.f = n8;
            }
            n8 = this.f;
            this.j(n8, view);
        }
    }

    public void c(boolean bl, int n8, View object) {
        Object object2 = lg.a.a;
        int n9 = this.f;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onPageRelease, position = ");
        charSequence.append(n8);
        charSequence.append(", ----- currentPosition = ");
        charSequence.append(n9);
        String string2 = charSequence.toString();
        int n10 = 4;
        charSequence = "ShortTvControl";
        Object object3 = object2;
        a$a.v((a$a)object2, (String)charSequence, string2, false, n10, null);
        n9 = this.f;
        if (n8 == n9) {
            int n11;
            object3 = this.b;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getRecyclerView()) != null && (n9 = ((RecyclerView)object3).getScrollState()) == (n11 = 1)) {
                n10 = 4;
                charSequence = "ShortTvControl";
                string2 = "onPageRelease, \u8fde\u7eed\u6ed1\u52a8\uff0c\u6682\u505c";
                object3 = object2;
                a$a.v((a$a)object2, (String)charSequence, string2, false, n10, null);
                object2 = this.c;
                if (object2 != null) {
                    object2.pause();
                }
            }
            if (bl = object instanceof a) {
                object = (a)object;
                object.onPageRelease(n8);
            }
        }
    }

    public void d(int n8, boolean n9, View view) {
        boolean bl;
        this.e();
        a$a a$a = lg.a.a;
        n9 = this.f;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onPageSelected, position = ");
        charSequence.append(n8);
        charSequence.append(", ----- currentPosition = ");
        charSequence.append(n9);
        String string2 = charSequence.toString();
        int n10 = 4;
        charSequence = "ShortTvControl";
        a$a.f(a$a, (String)charSequence, string2, false, n10, null);
        n9 = this.f;
        if (n9 == n8 && (bl = this.k)) {
            return;
        }
        this.k = true;
        this.g = n9;
        this.f = n8;
        this.j(n8, view);
    }

    public final View f() {
        return this.i;
    }

    public final int g() {
        return this.f;
    }

    public final long h() {
        Object object = this.i;
        boolean bl = object instanceof a;
        object = bl ? (a)object : null;
        long l8 = object != null ? object.getProgress() : 0L;
        return l8;
    }

    public final void i() {
        View view = this.i;
        boolean bl = view instanceof ShortTvVideoItemView;
        view = bl ? (ShortTvVideoItemView)view : null;
        if (view != null) {
            ((ShortTvVideoItemView)view).onNetConnect();
        }
    }

    public final void k(boolean bl) {
        this.j = bl;
    }

    public void onStateChanged(androidx.lifecycle.u object, Lifecycle$Event lifecycle$Event) {
        String string2 = "source";
        Intrinsics.h(object, string2);
        Intrinsics.h((Object)lifecycle$Event, "event");
        object = u$b.a;
        int n8 = lifecycle$Event.ordinal();
        Object object2 = object[n8];
        n8 = 3;
        if (object2 == n8) {
            object2 = false;
            this.i = null;
            object = this.a.getLifecycle();
            ((Lifecycle)object).d(this);
        }
    }
}

