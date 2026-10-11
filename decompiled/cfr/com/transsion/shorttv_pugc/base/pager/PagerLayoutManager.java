/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.pager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$o;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.RecyclerView$t;
import androidx.recyclerview.widget.RecyclerView$y;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.r;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager$a;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager$b;
import gt.a;
import gt.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class PagerLayoutManager
extends LinearLayoutManager {
    private final Lazy a;
    private a b;
    private int c;
    private boolean d;
    private int e;
    private int f;
    private int g;
    private final PagerLayoutManager$b h;
    private final RecyclerView$o i;

    public PagerLayoutManager(Context object) {
        int n8;
        Intrinsics.h(object, "context");
        super((Context)object);
        object = new b();
        this.a = object = LazyKt.b((Function0)object);
        this.d = true;
        this.e = n8 = -1;
        this.f = n8;
        this.g = n8;
        this.h = object = new PagerLayoutManager$b(this);
        this.i = object = new PagerLayoutManager$a(this);
    }

    public PagerLayoutManager(Context object, AttributeSet attributeSet, int n8, int n9) {
        int n10;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8, n9);
        object = new b();
        this.a = object = LazyKt.b((Function0)object);
        this.d = true;
        this.e = n10 = -1;
        this.f = n10;
        this.g = n10;
        this.h = object = new PagerLayoutManager$b(this);
        this.i = object = new PagerLayoutManager$a(this);
    }

    public static /* synthetic */ n K() {
        return PagerLayoutManager.V();
    }

    public static final /* synthetic */ int L(PagerLayoutManager pagerLayoutManager) {
        return pagerLayoutManager.c;
    }

    public static final /* synthetic */ int M(PagerLayoutManager pagerLayoutManager) {
        return pagerLayoutManager.f;
    }

    public static final /* synthetic */ int N(PagerLayoutManager pagerLayoutManager) {
        return pagerLayoutManager.e;
    }

    public static final /* synthetic */ a O(PagerLayoutManager pagerLayoutManager) {
        return pagerLayoutManager.b;
    }

    public static final /* synthetic */ n P(PagerLayoutManager pagerLayoutManager) {
        return pagerLayoutManager.U();
    }

    public static final /* synthetic */ void Q(PagerLayoutManager pagerLayoutManager, int n8) {
        pagerLayoutManager.f = n8;
    }

    public static final /* synthetic */ void R(PagerLayoutManager pagerLayoutManager, int n8) {
        pagerLayoutManager.g = n8;
    }

    public static final /* synthetic */ void S(PagerLayoutManager pagerLayoutManager, int n8) {
        pagerLayoutManager.e = n8;
    }

    private final n U() {
        return (n)this.a.getValue();
    }

    private static final n V() {
        n n8 = new n();
        return n8;
    }

    public final View T() {
        return this.U().findSnapView(this);
    }

    public final void W(boolean bl) {
        this.d = bl;
    }

    public final void X(a a9) {
        this.b = a9;
    }

    public boolean canScrollVertically() {
        boolean bl = this.d;
        boolean bl2 = super.canScrollVertically();
        return bl & bl2;
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        Object object = recyclerView != null ? recyclerView.getOnFlingListener() : null;
        if (object == null) {
            object = this.U();
            ((r)object).attachToRecyclerView(recyclerView);
        }
        if (recyclerView != null) {
            object = this.i;
            recyclerView.addOnChildAttachStateChangeListener((RecyclerView$o)object);
        }
        if (recyclerView != null) {
            object = this.h;
            recyclerView.addOnScrollListener((RecyclerView$r)object);
        }
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView$t object) {
        super.onDetachedFromWindow(recyclerView, (RecyclerView$t)object);
        if (recyclerView != null) {
            object = this.i;
            recyclerView.removeOnChildAttachStateChangeListener((RecyclerView$o)object);
        }
        if (recyclerView != null) {
            object = this.h;
            recyclerView.removeOnScrollListener((RecyclerView$r)object);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void onLayoutChildren(RecyclerView$t recyclerView$t, RecyclerView$y recyclerView$y) {
        try {
            super.onLayoutChildren(recyclerView$t, recyclerView$y);
            return;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            return;
        }
    }

    public int scrollHorizontallyBy(int n8, RecyclerView$t recyclerView$t, RecyclerView$y recyclerView$y) {
        this.c = n8;
        return super.scrollHorizontallyBy(n8, recyclerView$t, recyclerView$y);
    }

    public int scrollVerticallyBy(int n8, RecyclerView$t recyclerView$t, RecyclerView$y recyclerView$y) {
        this.c = n8;
        return super.scrollVerticallyBy(n8, recyclerView$t, recyclerView$y);
    }
}

