package com.transsion.shorttv_pugc.base.pager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001?\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u0010'\"\u0004\b7\u00108R\u0016\u0010:\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00102R\u0016\u0010<\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00102R\u0016\u0010>\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00102R\u0014\u0010B\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/transsion/shorttv_pugc/base/pager/PagerLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/recyclerview/widget/RecyclerView$t;", "recycler", "onDetachedFromWindow", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$t;)V", "Landroid/view/View;", "T", "()Landroid/view/View;", "dy", "Landroidx/recyclerview/widget/RecyclerView$y;", "state", "scrollVerticallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$t;Landroidx/recyclerview/widget/RecyclerView$y;)I", "dx", "scrollHorizontallyBy", "Lgt/a;", "listener", "X", "(Lgt/a;)V", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$t;Landroidx/recyclerview/widget/RecyclerView$y;)V", "", "canScrollVertically", "()Z", "Landroidx/recyclerview/widget/n;", "a", "Lkotlin/Lazy;", "U", "()Landroidx/recyclerview/widget/n;", "pagerSnapHelper", "b", "Lgt/a;", "onViewPagerListener", "c", "I", "direction", "d", "Z", "getCanScrollVertically", "W", "(Z)V", "e", "oldState", "f", "oldPosition", "g", "oldPositionIdle", "com/transsion/shorttv_pugc/base/pager/PagerLayoutManager$b", "h", "Lcom/transsion/shorttv_pugc/base/pager/PagerLayoutManager$b;", "rvScrollListener", "Landroidx/recyclerview/widget/RecyclerView$o;", "i", "Landroidx/recyclerview/widget/RecyclerView$o;", "childAttachStateChangeListener", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f66007a = LazyKt.b(new gt.b());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public gt.a f66008b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f66009c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f66010d = true;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f66011e = -1;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f66012f = -1;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f66013g = -1;

    /* renamed from: h  reason: collision with root package name */
    private final b f66014h = new b(this);

    /* renamed from: i  reason: collision with root package name */
    private final RecyclerView.o f66015i = new a(this);

    /* compiled from: source */
    public static final class a implements RecyclerView.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PagerLayoutManager f66016a;

        a(PagerLayoutManager pagerLayoutManager) {
            this.f66016a = pagerLayoutManager;
        }

        public void onChildViewAttachedToWindow(View view) {
            gt.a O;
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            int position = this.f66016a.getPosition(view);
            if (this.f66016a.getChildCount() == 1 && position == 0 && (O = this.f66016a.f66008b) != null) {
                O.b(view);
            }
        }

        public void onChildViewDetachedFromWindow(View view) {
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            if (this.f66016a.f66009c >= 0) {
                gt.a O = this.f66016a.f66008b;
                if (O != null) {
                    O.c(true, this.f66016a.getPosition(view), view);
                    return;
                }
                return;
            }
            gt.a O2 = this.f66016a.f66008b;
            if (O2 != null) {
                O2.c(false, this.f66016a.getPosition(view), view);
            }
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PagerLayoutManager f66017a;

        b(PagerLayoutManager pagerLayoutManager) {
            this.f66017a = pagerLayoutManager;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            boolean z10;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            View findSnapView = this.f66017a.U().findSnapView(this.f66017a);
            if (findSnapView != null) {
                int position = this.f66017a.getPosition(findSnapView);
                boolean z11 = false;
                if (!(this.f66017a.f66011e == i11 || this.f66017a.f66012f == position)) {
                    this.f66017a.f66011e = i11;
                    this.f66017a.f66012f = position;
                    gt.a O = this.f66017a.f66008b;
                    if (O != null) {
                        if (position == this.f66017a.getItemCount() - 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        O.a(position, z10, findSnapView);
                    }
                }
                if (i11 == 0) {
                    this.f66017a.f66013g = position;
                    gt.a O2 = this.f66017a.f66008b;
                    if (O2 != null) {
                        if (position == this.f66017a.getItemCount() - 1) {
                            z11 = true;
                        }
                        O2.d(position, z11, findSnapView);
                    }
                }
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PagerLayoutManager(Context context) {
        super(context);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public final n U() {
        return (n) this.f66007a.getValue();
    }

    /* access modifiers changed from: private */
    public static final n V() {
        return new n();
    }

    public final View T() {
        return U().findSnapView(this);
    }

    public final void W(boolean z10) {
        this.f66010d = z10;
    }

    public final void X(gt.a aVar) {
        this.f66008b = aVar;
    }

    public boolean canScrollVertically() {
        return this.f66010d & super.canScrollVertically();
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        RecyclerView.p pVar;
        super.onAttachedToWindow(recyclerView);
        if (recyclerView != null) {
            pVar = recyclerView.getOnFlingListener();
        } else {
            pVar = null;
        }
        if (pVar == null) {
            U().attachToRecyclerView(recyclerView);
        }
        if (recyclerView != null) {
            recyclerView.addOnChildAttachStateChangeListener(this.f66015i);
        }
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(this.f66014h);
        }
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.t tVar) {
        super.onDetachedFromWindow(recyclerView, tVar);
        if (recyclerView != null) {
            recyclerView.removeOnChildAttachStateChangeListener(this.f66015i);
        }
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(this.f66014h);
        }
    }

    public void onLayoutChildren(RecyclerView.t tVar, RecyclerView.y yVar) {
        try {
            super.onLayoutChildren(tVar, yVar);
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public int scrollHorizontallyBy(int i11, RecyclerView.t tVar, RecyclerView.y yVar) {
        this.f66009c = i11;
        return super.scrollHorizontallyBy(i11, tVar, yVar);
    }

    public int scrollVerticallyBy(int i11, RecyclerView.t tVar, RecyclerView.y yVar) {
        this.f66009c = i11;
        return super.scrollVerticallyBy(i11, tVar, yVar);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PagerLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.h(context, "context");
    }
}
