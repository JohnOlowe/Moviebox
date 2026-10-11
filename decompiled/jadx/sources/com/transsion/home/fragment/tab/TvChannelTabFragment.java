package com.transsion.home.fragment.tab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.d;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.R$id;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import com.transsion.web.api.WebConstants;
import gl.b0;
import hj.b;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/transsion/home/fragment/tab/TvChannelTabFragment;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lgl/b0;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "r0", "(Landroid/view/LayoutInflater;)Lgl/b0;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "Lcom/transsion/home/tv/fragment/TVChannelHomeFragment;", "g", "Lcom/transsion/home/tv/fragment/TVChannelHomeFragment;", "tvChannelHomeFragment", "h", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvChannelTabFragment extends BaseHomeSubFragment<b0> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f54487h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f54488i = 8;

    /* renamed from: g  reason: collision with root package name */
    private TVChannelHomeFragment f54489g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TvChannelTabFragment a(int i11, String str) {
            TvChannelTabFragment tvChannelTabFragment = new TvChannelTabFragment();
            tvChannelTabFragment.setArguments(d.b(TuplesKt.a("tab_id", Integer.valueOf(i11)), TuplesKt.a(WebConstants.TAB_CODE, str)));
            return tvChannelTabFragment;
        }

        private a() {
        }
    }

    public RecyclerView f0() {
        return null;
    }

    public void initView(View view, Bundle bundle) {
        View view2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.l(false);
            logViewConfig.m(false);
        }
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var != null && (view2 = b0Var.f61344c) != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.height = h0();
        }
    }

    public void l0(int i11, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
    }

    public void lazyLoadData() {
        TVChannelHomeFragment tVChannelHomeFragment = this.f54489g;
        if (tVChannelHomeFragment != null) {
            getChildFragmentManager().p().s(R$id.fl_container, tVChannelHomeFragment).i();
        }
    }

    public void onCreate(Bundle bundle) {
        int i11;
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("tab_id");
        } else {
            i11 = 0;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str = arguments2.getString(WebConstants.TAB_CODE)) == null) {
            str = "";
        }
        this.f54489g = TVChannelHomeFragment.f54692k.c(i11, str);
    }

    /* renamed from: r0 */
    public b0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        b0 c11 = b0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
