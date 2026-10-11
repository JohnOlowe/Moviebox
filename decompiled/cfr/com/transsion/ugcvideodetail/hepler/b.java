/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import ch.a;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.tn.lib.pager.PagerLayoutManager;
import com.transsion.baselib.report.l;
import com.transsion.baselib.report.l$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.hepler.b$a;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import r6.f;

public final class b
extends a
implements l$a {
    public static final b$a k;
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

    static {
        b$a b$a;
        k = b$a = new b$a(null);
    }

    public b(Fragment fragment, BaseProviderMultiAdapter baseProviderMultiAdapter, g g9, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(fragment, "fragment");
        this.a = fragment;
        this.b = baseProviderMultiAdapter;
        this.c = g9;
        this.d = oRPlayerView;
        this.e = pagerLayoutManager;
        l.a.g(this);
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
            String string2 = "UGCImmVideoControl";
            String string3 = "current is fail, try load more";
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = this.b.h0();
            ((f)object).w();
        }
    }

    private final void h(int n8, View view) {
        this.i = view;
        Object object = lg.a.a;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("on page select position = ");
        ((StringBuilder)object2).append(n8);
        String string2 = ((StringBuilder)object2).toString();
        int n9 = 4;
        object2 = "UGCImmVideoControl";
        a$a.f((a$a)object, (String)object2, string2, false, n9, null);
        if (n8 < 0) {
            return;
        }
        object = this.b;
        object = object != null ? (UGCImmVideo)((BaseQuickAdapter)object).f0(n8) : null;
        this.f = n8;
        if (object != null) {
            n8 = view instanceof UGCImmVideoItemView;
            if (n8 != 0) {
                view = (UGCImmVideoItemView)view;
                g g9 = this.c;
                object2 = this.d;
                ((UGCImmVideoItemView)view).onPageSelected(g9, (ORPlayerView)object2, (UGCImmVideo)object);
            }
        } else {
            g g10 = this.c;
            if (g10 != null) {
                g10.pause();
            }
        }
    }

    public void a(int n8, boolean bl, View view) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onEachPageSelected, position = ");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        String[] stringArray = new String[]{string2};
        a$a.r(a$a, "UGCImmVideoControl", stringArray, false, 4, null);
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
            String string2 = "UGCImmVideoControl";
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
            this.h(n8, view);
        }
    }

    public void c(boolean bl, int n8, View view) {
        Object object = lg.a.a;
        int n9 = this.f;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onPageRelease, position = ");
        charSequence.append(n8);
        charSequence.append(", ----- currentPosition = ");
        charSequence.append(n9);
        String string2 = charSequence.toString();
        int n10 = 4;
        charSequence = "UGCImmVideoControl";
        Object object2 = object;
        a$a.v((a$a)object, (String)charSequence, string2, false, n10, null);
        n9 = this.f;
        if (n8 == n9) {
            int n11;
            object2 = this.b;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getRecyclerView()) != null && (n9 = ((RecyclerView)object2).getScrollState()) == (n11 = 1)) {
                n10 = 4;
                charSequence = "UGCImmVideoControl";
                string2 = "onPageRelease, \u8fde\u7eed\u6ed1\u52a8\uff0c\u6682\u505c";
                object2 = object;
                a$a.v((a$a)object, (String)charSequence, string2, false, n10, null);
                object = this.c;
                if (object != null) {
                    object.pause();
                }
            }
            if (bl = view instanceof UGCImmVideoItemView) {
                view = (UGCImmVideoItemView)view;
                ((UGCImmVideoItemView)view).onPageRelease(n8);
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
        charSequence = "UGCImmVideoControl";
        a$a.f(a$a, (String)charSequence, string2, false, n10, null);
        n9 = this.f;
        if (n9 == n8 && !(bl = this.h)) {
            return;
        }
        this.h = false;
        this.g = n9;
        this.f = n8;
        this.h(n8, view);
    }

    public final UGCImmVideoItemView f() {
        View view = this.i;
        boolean bl = view instanceof UGCImmVideoItemView;
        view = bl ? (UGCImmVideoItemView)view : null;
        return view;
    }

    public final void g() {
        View view = this.i;
        boolean bl = view instanceof UGCImmVideoItemView;
        view = bl ? (UGCImmVideoItemView)view : null;
        if (view != null) {
            ((UGCImmVideoItemView)view).onPageDestroy();
        }
        l.a.u(this);
    }

    public void onBackgroundStatusChange(boolean bl) {
        if (!bl) {
            return;
        }
        View view = this.i;
        boolean bl2 = view instanceof UGCImmVideoItemView;
        if (bl2) {
            view = (UGCImmVideoItemView)view;
        } else {
            bl = false;
            view = null;
        }
        if (view != null) {
            ((UGCImmVideoItemView)view).app2Background();
        }
    }
}

