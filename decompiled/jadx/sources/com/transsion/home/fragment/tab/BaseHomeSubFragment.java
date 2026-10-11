package com.transsion.home.fragment.tab;

import ak.g;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.web.api.WebConstants;
import g4.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import zm.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 G*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004:\u00010B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0006J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H&¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0007¢\u0006\u0004\b+\u0010\u0006J#\u0010.\u001a\u00020\u00072\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 \u0018\u00010,¢\u0006\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00108\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010\"\"\u0004\b6\u00107R\"\u0010>\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u0016\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lg4/a;", "T", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lzm/e;", "<init>", "()V", "", "m0", "initAd", "o0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "h0", "()I", "", "isWhite", "b0", "(Z)V", "k0", "()Z", "onMemberStateChange", "c0", "p0", "", "g0", "()Ljava/lang/String;", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "n0", "", "selectedItems", "q0", "(Ljava/util/Map;)V", "a", "Z", "mIsWhite", "b", "Ljava/lang/String;", "d0", "setMTabCode", "(Ljava/lang/String;)V", "mTabCode", "c", "I", "e0", "setMTabId", "(I)V", "mTabId", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "d", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "i0", "()Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "setV3ListManager", "(Lcom/transsion/ad/bidding/nativead/BiddingListManager;)V", "v3ListManager", "e", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseHomeSubFragment<T extends g4.a> extends BaseFragment<T> implements e {

    /* renamed from: e  reason: collision with root package name */
    public static final a f54387e = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f54388f = 8;

    /* renamed from: a  reason: collision with root package name */
    private boolean f54389a;

    /* renamed from: b  reason: collision with root package name */
    private String f54390b;

    /* renamed from: c  reason: collision with root package name */
    private int f54391c;

    /* renamed from: d  reason: collision with root package name */
    private BiddingListManager f54392d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void initAd() {
        if (!TextUtils.isEmpty(g0()) && f0() != null) {
            BiddingListManager biddingListManager = new BiddingListManager();
            this.f54392d = biddingListManager;
            biddingListManager.F(f0());
            BiddingListManager biddingListManager2 = this.f54392d;
            if (biddingListManager2 != null) {
                biddingListManager2.A(v.a(this));
            }
            BiddingListManager biddingListManager3 = this.f54392d;
            if (biddingListManager3 != null) {
                biddingListManager3.G(g0());
            }
            BiddingListManager biddingListManager4 = this.f54392d;
            if (biddingListManager4 != null) {
                biddingListManager4.H(String.valueOf(this.f54391c));
            }
            BiddingListManager biddingListManager5 = this.f54392d;
            if (biddingListManager5 != null) {
                biddingListManager5.z(new a(this));
            }
            q0((Map) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit j0(BaseHomeSubFragment baseHomeSubFragment, int i11, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "current");
        baseHomeSubFragment.l0(i11, biddingNativeManager);
        return Unit.f74408a;
    }

    private final void m0() {
        HomeFragment homeFragment;
        String str;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof HomeFragment) {
            homeFragment = (HomeFragment) parentFragment;
        } else {
            homeFragment = null;
        }
        if ((homeFragment == null || (str = homeFragment.J0()) == null) && (str = this.f54390b) == null) {
            str = "";
        }
        if (homeFragment != null) {
            homeFragment.b1(str, true);
        }
    }

    public final void b0(boolean z10) {
        HomeFragment homeFragment;
        this.f54389a = z10;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof HomeFragment) {
            homeFragment = (HomeFragment) parentFragment;
        } else {
            homeFragment = null;
        }
        if (homeFragment != null) {
            homeFragment.D0(z10);
        }
    }

    public void c0() {
        m0();
        n0();
    }

    public final String d0() {
        return this.f54390b;
    }

    public final int e0() {
        return this.f54391c;
    }

    public abstract RecyclerView f0();

    public String g0() {
        return "HomeFragmentListLinearTemplateAd";
    }

    public final int h0() {
        return a0.a(78.0f) + d.c();
    }

    public final BiddingListManager i0() {
        return this.f54392d;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!g.f50097a.b()) {
            initAd();
        }
    }

    /* access modifiers changed from: protected */
    public final boolean k0() {
        return this.f54389a;
    }

    public abstract void l0(int i11, BiddingNativeManager biddingNativeManager);

    public final void n0() {
        BiddingListManager biddingListManager = this.f54392d;
        if (biddingListManager != null) {
            biddingListManager.y();
        }
    }

    public final void o0() {
        b0(this.f54389a);
    }

    public void onCreate(Bundle bundle) {
        String str;
        int i11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString(WebConstants.TAB_CODE);
        } else {
            str = null;
        }
        this.f54390b = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i11 = arguments2.getInt("tab_id");
        } else {
            i11 = 0;
        }
        this.f54391c = i11;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.E(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        n0();
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.t(this);
        }
    }

    public void onMemberStateChange() {
        if (!isFirst()) {
            c0();
        }
    }

    public final void q0(Map map) {
        Integer num;
        Map a11 = com.transsion.ad.strategy.d.f51589a.a("");
        Bundle arguments = getArguments();
        if (arguments != null) {
            num = Integer.valueOf(arguments.getInt("tab_id"));
        } else {
            num = null;
        }
        a11.put(TmcStartParams.KEY_CHANNEL_ID, String.valueOf(num));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                a11.put(entry.getKey(), entry.getValue());
            }
        }
        BiddingListManager biddingListManager = this.f54392d;
        if (biddingListManager != null) {
            biddingListManager.B(a11);
        }
    }

    public void p0() {
    }
}
