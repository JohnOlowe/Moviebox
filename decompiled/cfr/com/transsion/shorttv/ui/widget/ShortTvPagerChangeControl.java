/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdManager;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl$a;
import com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl$b;
import com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl$startCountdown$1;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.ui.widget.a1;
import com.transsion.shorttv.ui.widget.d;
import cs.a;
import js.e;
import js.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import lg.a$a;
import nh.m;
import r6.f;

public final class ShortTvPagerChangeControl
extends a
implements r,
a1 {
    public static final ShortTvPagerChangeControl$a o;
    private final Fragment a;
    private final BaseProviderMultiAdapter b;
    private final g c;
    private final ORPlayerView d;
    private PagerLayoutManager e;
    private boolean f;
    private int g;
    private Integer h;
    private boolean i;
    private boolean j;
    private View k;
    private boolean l;
    private final Handler m;
    private Runnable n;

    static {
        ShortTvPagerChangeControl$a shortTvPagerChangeControl$a;
        o = shortTvPagerChangeControl$a = new ShortTvPagerChangeControl$a(null);
    }

    public ShortTvPagerChangeControl(Fragment fragment, BaseProviderMultiAdapter object, g object2, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        boolean bl;
        Intrinsics.h(fragment, "fragment");
        this.a = fragment;
        this.b = object;
        this.c = object2;
        this.d = oRPlayerView;
        this.e = pagerLayoutManager;
        this.f = bl = true;
        this.i = bl;
        object2 = Looper.getMainLooper();
        this.m = object = new Handler((Looper)object2);
        fragment.getLifecycle().a(this);
    }

    public static final /* synthetic */ Handler g(ShortTvPagerChangeControl shortTvPagerChangeControl) {
        return shortTvPagerChangeControl.m;
    }

    public static final /* synthetic */ View h(ShortTvPagerChangeControl shortTvPagerChangeControl) {
        return shortTvPagerChangeControl.k;
    }

    private final void i() {
        boolean bl;
        Object object = this.b;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            object = ((f)object).i();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = LoadMoreStatus.Fail;
        if (object == object2 && (bl = ((m)(object = nh.m.a)).e())) {
            object2 = lg.a.a;
            int n8 = 4;
            String string2 = "ShortTvControl";
            String string3 = "current is fail, try load more";
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = this.b.h0();
            ((f)object).w();
        }
    }

    private final void q(int n8, View object) {
        Object object2;
        this.k = object;
        boolean bl = object instanceof ShortTvVideoItemView;
        View view = null;
        if (bl) {
            object2 = object;
            object2 = (ShortTvVideoItemView)object;
        } else {
            object2 = null;
        }
        if (object2 != null) {
            ((ShortTvVideoItemView)object2).setCountdownController(this);
        }
        a$a a$a = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("on page select position = ");
        ((StringBuilder)object2).append(n8);
        String string2 = ((StringBuilder)object2).toString();
        int n9 = 4;
        String string3 = "ShortTvControl";
        a$a.f(a$a, string3, string2, false, n9, null);
        if (n8 < 0) {
            return;
        }
        object2 = this.b;
        object2 = object2 != null ? (k)((BaseQuickAdapter)object2).f0(n8) : null;
        this.g = n8;
        n8 = object2 instanceof e;
        if (n8 != 0) {
            n8 = object instanceof d;
            if (n8 != 0) {
                if (bl) {
                    view = object;
                    view = (ShortTvVideoItemView)object;
                }
                if (view != null) {
                    n8 = this.f ? 1 : 0;
                    ((ShortTvVideoItemView)view).setFirstPlayInSession(n8 != 0);
                }
                n8 = 0;
                this.f = false;
                object = (d)object;
                g g9 = this.c;
                ORPlayerView oRPlayerView = this.d;
                object2 = (e)object2;
                object.onPageSelected(g9, oRPlayerView, (e)object2);
            }
        } else {
            g g10 = this.c;
            if (g10 != null) {
                g10.pause();
            }
        }
    }

    public void a(int n8) {
        Object object;
        this.b();
        Object object2 = new Ref$IntRef();
        ((Ref$IntRef)object2).element = n8;
        View view = this.k;
        boolean bl = view instanceof ShortTvVideoItemView;
        view = bl ? (ShortTvVideoItemView)view : null;
        if (view != null) {
            object = n8;
            ((ShortTvVideoItemView)view).updateUnlockCountdownText$shortTvLib_release((Integer)object);
        }
        this.n = object = new ShortTvPagerChangeControl$startCountdown$1((Ref$IntRef)object2, this);
        object2 = this.m;
        Intrinsics.e(object);
        ((Handler)object2).postDelayed((Runnable)object, 1000L);
    }

    public void b() {
        Object object = this.k;
        boolean bl = object instanceof ShortTvVideoItemView;
        object = bl ? (ShortTvVideoItemView)object : null;
        if (object != null) {
            ((ShortTvVideoItemView)object).updateUnlockCountdownText$shortTvLib_release(null);
        }
        if ((object = this.n) != null) {
            Handler handler = this.m;
            handler.removeCallbacks((Runnable)object);
        }
        this.n = null;
    }

    public void c(int n8, boolean bl, View view) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onEachPageSelected, position = ");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        String[] stringArray = new String[]{string2};
        a$a.r(a$a, "ShortTvControl", stringArray, false, 4, null);
    }

    public void d(View view) {
        int n8 = this.l;
        if (n8 != 0) {
            this.l = false;
            return;
        }
        PagerLayoutManager pagerLayoutManager = this.e;
        if (pagerLayoutManager != null) {
            n8 = pagerLayoutManager.findFirstVisibleItemPosition();
            a$a a$a = lg.a.a;
            int n9 = this.g;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("onInitComplete, position = ");
            charSequence.append(n8);
            charSequence.append(", ----- currentPosition = ");
            charSequence.append(n9);
            charSequence = charSequence.toString();
            int n10 = 4;
            String string2 = "ShortTvControl";
            a$a.v(a$a, string2, (String)charSequence, false, n10, null);
            int n11 = this.g;
            if (n11 == n8) {
                return;
            }
            n11 = -1;
            if (n8 != n11) {
                this.g = n8;
            }
            n8 = this.g;
            this.q(n8, view);
        }
    }

    public void e(boolean bl, int n8, View object) {
        Object object2 = lg.a.a;
        int n9 = this.g;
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
        n9 = this.g;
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
            if (bl = object instanceof d) {
                object = (d)object;
                object.onPageRelease(n8);
            }
        }
    }

    public void f(int n8, boolean n9, View view) {
        this.i();
        Object object = lg.a.a;
        n9 = this.g;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("onPageSelected, position = ");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append(", ----- currentPosition = ");
        ((StringBuilder)object2).append(n9);
        String string2 = ((StringBuilder)object2).toString();
        int n10 = 4;
        object2 = "ShortTvControl";
        a$a.f((a$a)object, (String)object2, string2, false, n10, null);
        n9 = this.g;
        if (n9 == n8 && (n9 = (int)(this.j ? 1 : 0)) == 0) {
            return;
        }
        this.b();
        this.j = false;
        n9 = this.g;
        Object object3 = n9;
        this.h = object3;
        int n11 = ((Number)object3).intValue();
        object2 = null;
        if (n11 < 0) {
            n9 = 0;
            object3 = null;
        }
        if (object3 != null) {
            n9 = ((Number)object3).intValue();
            object = this.b;
            if (object != null) {
                object3 = (k)((BaseQuickAdapter)object).getItem(n9);
            } else {
                n9 = 0;
                object3 = null;
            }
            if (object3 != null) {
                n11 = object3 instanceof e;
                if (n11 != 0) {
                    object2 = object3;
                    object2 = (e)object3;
                }
                if (object2 != null) {
                    object3 = ShortTvPlayerOverlayAdManager.a;
                    object = ((e)object2).a();
                    ((ShortTvPlayerOverlayAdManager)object3).e((String)object);
                }
            }
        }
        this.g = n8;
        this.q(n8, view);
    }

    public final View j() {
        return this.k;
    }

    public final int k() {
        return this.g;
    }

    public final long l() {
        Object object = this.k;
        boolean bl = object instanceof d;
        object = bl ? (d)object : null;
        long l8 = object != null ? object.getProgress() : 0L;
        return l8;
    }

    public final void m() {
        Object object = this.k;
        boolean bl = object instanceof d;
        object = bl ? (d)object : null;
        if (object != null) {
            object.onAudioTrackChange();
        }
    }

    public final void n() {
        Object object = this.k;
        boolean bl = object instanceof d;
        object = bl ? (d)object : null;
        if (object != null) {
            object.onGetDubsInfo();
        }
    }

    public final void o() {
        boolean bl = this.i;
        if (!bl) {
            return;
        }
        this.i = false;
    }

    public void onStateChanged(u object, Lifecycle$Event lifecycle$Event) {
        String string2 = "source";
        Intrinsics.h(object, string2);
        Intrinsics.h((Object)lifecycle$Event, "event");
        object = ShortTvPagerChangeControl$b.a;
        int n8 = lifecycle$Event.ordinal();
        Object object2 = object[n8];
        n8 = 3;
        if (object2 == n8) {
            this.b();
            object2 = false;
            this.k = null;
            object = this.a.getLifecycle();
            ((Lifecycle)object).d(this);
        }
    }

    public final void p() {
        View view = this.k;
        boolean bl = view instanceof ShortTvVideoItemView;
        view = bl ? (ShortTvVideoItemView)view : null;
        if (view != null) {
            ((ShortTvVideoItemView)view).onNetConnect();
        }
    }

    public final void r(boolean bl) {
        this.l = bl;
    }

    public final void s(int n8) {
        this.g = n8;
    }

    public final void t(ShortTvVideoItemView shortTvVideoItemView, int n8, e e9) {
        Intrinsics.h(shortTvVideoItemView, "view");
        Intrinsics.h(e9, "item");
        g g9 = this.c;
        ORPlayerView oRPlayerView = this.d;
        shortTvVideoItemView.updateShortTvInfo(g9, oRPlayerView, e9);
    }
}

