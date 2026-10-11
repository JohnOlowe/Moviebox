package com.transsion.home.fragment.tab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.os.d;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.R$id;
import com.transsion.postdetail.shorttv.factory.i;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import gl.x;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import lr.c;

@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001/\b\u0007\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u001f\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010$R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/transsion/home/fragment/tab/SubShortTvFragment;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lgl/x;", "<init>", "()V", "", "y0", "", "alpha", "E0", "(F)V", "z0", "()F", "Landroid/view/LayoutInflater;", "inflater", "A0", "(Landroid/view/LayoutInflater;)Lgl/x;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "p0", "", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "", "g", "Z", "mHasTranslateWindow", "h", "I", "mHeaderBgHeight", "i", "mIsFirstRender", "Lcom/transsion/shorttv/ui/fragment/ShortTVDiscoverFragment;", "j", "Lcom/transsion/shorttv/ui/fragment/ShortTVDiscoverFragment;", "shorTvFragment", "com/transsion/home/fragment/tab/SubShortTvFragment$b", "k", "Lcom/transsion/home/fragment/tab/SubShortTvFragment$b;", "mRecycleScrollListener", "l", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubShortTvFragment extends BaseHomeSubFragment<x> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f54427l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    public static final int f54428m = 8;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f54429g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f54430h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f54431i = true;

    /* renamed from: j  reason: collision with root package name */
    private ShortTVDiscoverFragment f54432j;

    /* renamed from: k  reason: collision with root package name */
    private final b f54433k = new b(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubShortTvFragment a(int i11) {
            SubShortTvFragment subShortTvFragment = new SubShortTvFragment();
            subShortTvFragment.setArguments(d.b(TuplesKt.a("tab_id", Integer.valueOf(i11))));
            return subShortTvFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubShortTvFragment f54434a;

        b(SubShortTvFragment subShortTvFragment) {
            this.f54434a = subShortTvFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (this.f54434a.f54429g) {
                int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                SubShortTvFragment subShortTvFragment = this.f54434a;
                subShortTvFragment.E0(RangesKt.h((((float) computeVerticalScrollOffset) * 1.0f) / ((float) subShortTvFragment.f54430h), 1.0f));
                if (!this.f54434a.k0() && this.f54434a.z0() < 0.7f) {
                    this.f54434a.b0(true);
                } else if (this.f54434a.k0() && this.f54434a.z0() >= 0.7f) {
                    this.f54434a.b0(false);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final rs.a B0() {
        return new i();
    }

    /* access modifiers changed from: private */
    public static final tt.a C0() {
        return new com.transsion.postdetail.shorttv.factory.a();
    }

    /* access modifiers changed from: private */
    public static final Unit D0(SubShortTvFragment subShortTvFragment, boolean z10) {
        subShortTvFragment.f54429g = z10;
        if (subShortTvFragment.f54431i) {
            subShortTvFragment.y0();
            subShortTvFragment.f54431i = false;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void E0(float f11) {
        View view;
        x xVar = (x) getMViewBinding();
        if (xVar != null && (view = xVar.f61562c) != null) {
            view.setAlpha(f11);
        }
    }

    private final void y0() {
        ViewGroup.LayoutParams layoutParams;
        int i11;
        View view;
        FrameLayout frameLayout;
        x xVar = (x) getMViewBinding();
        if (xVar == null || (frameLayout = xVar.f61561b) == null) {
            layoutParams = null;
        } else {
            layoutParams = frameLayout.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (this.f54429g) {
            layoutParams2.topMargin = 0;
            E0(0.0f);
            b0(true);
            return;
        }
        x xVar2 = (x) getMViewBinding();
        if (xVar2 == null || (view = xVar2.f61562c) == null) {
            i11 = 0;
        } else {
            i11 = view.getHeight();
        }
        layoutParams2.topMargin = i11;
        E0(1.0f);
        b0(false);
    }

    /* access modifiers changed from: private */
    public final float z0() {
        View view;
        x xVar = (x) getMViewBinding();
        if (xVar == null || (view = xVar.f61562c) == null) {
            return 0.0f;
        }
        return view.getAlpha();
    }

    /* renamed from: A0 */
    public x getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        x c11 = x.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public RecyclerView f0() {
        return null;
    }

    public void initView(View view, Bundle bundle) {
        View view2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        c.f75639a.a(new v());
        ys.a.f77538a.a(new w());
        this.f54432j = ShortTVDiscoverFragment.I.a(true, getArguments());
        this.f54430h = h0();
        x xVar = (x) getMViewBinding();
        if (!(xVar == null || (view2 = xVar.f61562c) == null || (layoutParams = view2.getLayoutParams()) == null)) {
            layoutParams.height = this.f54430h;
        }
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.f54432j;
        if (shortTVDiscoverFragment != null) {
            shortTVDiscoverFragment.B1(this.f54433k, new x(this));
        }
    }

    public void l0(int i11, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
    }

    public void lazyLoadData() {
        y0();
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.f54432j;
        if (shortTVDiscoverFragment != null) {
            getChildFragmentManager().p().s(R$id.sub_shor_tv_container, shortTVDiscoverFragment).i();
        }
    }

    public void p0() {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.f54432j;
        if (shortTVDiscoverFragment != null) {
            shortTVDiscoverFragment.u1();
        }
    }
}
