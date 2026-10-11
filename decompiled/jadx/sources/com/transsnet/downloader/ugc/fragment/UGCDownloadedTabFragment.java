package com.transsnet.downloader.ugc.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.ugc.activity.UGCMyDownloadsActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.q0;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001d\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00052\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016¢\u0006\u0004\b'\u0010\u000bJ!\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00103¨\u00069"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCDownloadedTabFragment;", "Lcom/transsnet/downloader/fragment/DownloadTabBaseFragment;", "Lpy/q0;", "<init>", "()V", "", "F0", "", "", "tabList", "n0", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "E0", "(Landroid/view/LayoutInflater;)Lpy/q0;", "lazyLoadData", "Landroidx/viewpager2/widget/ViewPager2;", "z0", "()Landroidx/viewpager2/widget/ViewPager2;", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "r0", "()Lnet/lucode/hackware/magicindicator/MagicIndicator;", "", "position", "t0", "(I)V", "state", "s0", "Landroidx/fragment/app/Fragment;", "d0", "(I)Landroidx/fragment/app/Fragment;", "f0", "()Ljava/util/List;", "list", "u0", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "o0", "D0", "()Ljava/lang/String;", "k", "Ljava/util/List;", "mainTabList", "l", "Ljava/lang/String;", "subTabTitleArg", "m", "modeArg", "n", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCDownloadedTabFragment extends DownloadTabBaseFragment<q0> {

    /* renamed from: n  reason: collision with root package name */
    public static final a f71708n = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final List f71709k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private String f71710l;

    /* renamed from: m  reason: collision with root package name */
    private String f71711m = "ugc_home";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCDownloadedTabFragment a(String str) {
            UGCDownloadedTabFragment uGCDownloadedTabFragment = new UGCDownloadedTabFragment();
            uGCDownloadedTabFragment.setArguments(d.b(TuplesKt.a("arg_sub_tab_title", str)));
            return uGCDownloadedTabFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadedTabFragment f71712a;

        b(UGCDownloadedTabFragment uGCDownloadedTabFragment) {
            this.f71712a = uGCDownloadedTabFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            this.f71712a.s0(i11);
            MagicIndicator r02 = this.f71712a.r0();
            if (r02 != null) {
                r02.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            MagicIndicator r02 = this.f71712a.r0();
            if (r02 != null) {
                r02.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            MagicIndicator r02 = this.f71712a.r0();
            if (r02 != null) {
                r02.onPageSelected(i11);
            }
            this.f71712a.y0(i11);
            this.f71712a.t0(i11);
        }
    }

    /* compiled from: source */
    public static final class c extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadedTabFragment f71713a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(UGCDownloadedTabFragment uGCDownloadedTabFragment) {
            super((Fragment) uGCDownloadedTabFragment);
            this.f71713a = uGCDownloadedTabFragment;
        }

        public Fragment createFragment(int i11) {
            return this.f71713a.d0(i11);
        }

        public int getItemCount() {
            return this.f71713a.f71709k.size();
        }
    }

    private final void F0() {
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        int m02 = m0();
        List list = this.f71709k;
        a.C0299a.f(aVar, tag, "updateTabs - selectTabIndex:" + m02 + ", mainTabList: " + list, false, 4, (Object) null);
        u0(this.f71709k);
        c cVar = new c(this);
        ViewPager2 z02 = z0();
        if (z02 != null) {
            z02.setAdapter(cVar);
            int m11 = RangesKt.m(m0(), 0, this.f71709k.size() - 1);
            if (m11 != m0()) {
                y0(m11);
            }
            z02.registerOnPageChangeCallback(new b(this));
            z02.setCurrentItem(m0(), false);
        }
        MagicIndicator r02 = r0();
        if (r02 != null) {
            r02.post(new z(this));
        }
        n0(this.f71709k);
    }

    /* access modifiers changed from: private */
    public static final void G0(UGCDownloadedTabFragment uGCDownloadedTabFragment) {
        MagicIndicator r02 = uGCDownloadedTabFragment.r0();
        if (r02 != null) {
            r02.onPageSelected(uGCDownloadedTabFragment.m0());
        }
    }

    private final void n0(List list) {
        ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(requireContext());
        oRCommonNavigator.setFollowTouch(true);
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        a.C0299a.f(aVar, tag, "init tabList：" + list, false, 4, (Object) null);
        w0(new DownloadTabBaseFragment.a(this, z0(), list));
        oRCommonNavigator.setAdapter(h0());
        v0(oRCommonNavigator);
        MagicIndicator r02 = r0();
        if (r02 != null) {
            r02.setNavigator(g0());
        }
    }

    public final String D0() {
        return (String) CollectionsKt.l0(this.f71709k, m0());
    }

    /* renamed from: E0 */
    public q0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        q0 c11 = q0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public Fragment d0(int i11) {
        if (i11 == 1) {
            return UGCLocalFileListFragment.f71720q.a();
        }
        if (i11 != 2) {
            return UGCDownloadedAppFragment.f71682o.a(this.f71710l);
        }
        return UGCTransferReceivedFragment.f71757n.a();
    }

    public List f0() {
        return (List) j0().K().f();
    }

    public void initView(View view, Bundle bundle) {
        MagicIndicator magicIndicator;
        int i11;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        q0 q0Var = (q0) getMViewBinding();
        if (q0Var != null && (magicIndicator = q0Var.f76605b) != null) {
            if (Intrinsics.c(this.f71711m, "ugc_sub")) {
                i11 = dk.a.b(12);
            } else {
                i11 = dk.a.b(8);
            }
            ViewGroup.LayoutParams layoutParams = magicIndicator.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = i11;
            }
        }
    }

    public void o0() {
        this.f71709k.clear();
        List list = this.f71709k;
        String c11 = com.blankj.utilcode.util.c.c();
        Intrinsics.g(c11, "getAppName(...)");
        list.add(c11);
        List list2 = this.f71709k;
        String string = Utils.a().getString(R$string.downloading_Local_files);
        Intrinsics.g(string, "getString(...)");
        list2.add(string);
        List list3 = this.f71709k;
        String string2 = Utils.a().getString(R$string.download_transfer_tab_received);
        Intrinsics.g(string2, "getString(...)");
        list3.add(string2);
        F0();
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71710l = arguments.getString("arg_sub_tab_title");
        }
        if (getActivity() instanceof UGCMyDownloadsActivity) {
            str = "ugc_sub";
        } else {
            str = "ugc_home";
        }
        this.f71711m = str;
    }

    public MagicIndicator r0() {
        q0 q0Var = (q0) getMViewBinding();
        if (q0Var != null) {
            return q0Var.f76605b;
        }
        return null;
    }

    public void t0(int i11) {
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        a.C0299a.f(aVar, tag, "onViewPageSelected: " + i11, false, 4, (Object) null);
    }

    public void u0(List list) {
        j0().K().q(list);
    }

    public ViewPager2 z0() {
        q0 q0Var = (q0) getMViewBinding();
        if (q0Var != null) {
            return q0Var.f76606c;
        }
        return null;
    }

    public void lazyLoadData() {
    }

    public void s0(int i11) {
    }
}
