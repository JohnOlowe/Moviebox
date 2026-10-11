package com.transsnet.downloader.ugc.fragment;

import ak.g;
import ak.m;
import ak.o;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment;
import com.transsnet.downloader.fragment.ad.TopCardAdFragment;
import com.transsnet.downloader.ugc.widget.UGCDownloadMainTabTitleView;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jv.e;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.y0;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import py.o0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u000bJ\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010E\u001a\b\u0018\u00010BR\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\f0L8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCDownloadManagerFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lpy/o0;", "<init>", "()V", "", "A0", "initViewModel", "", "hasDownloading", "B0", "(Z)V", "", "p0", "()Ljava/lang/String;", "u0", "n0", "l0", "initViewPager", "t0", "initAd", "k0", "Landroid/view/LayoutInflater;", "inflater", "r0", "(Landroid/view/LayoutInflater;)Lpy/o0;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initListener", "lazyLoadData", "onStart", "onResume", "hidden", "onHiddenChanged", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "Ljava/lang/String;", "TAG", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "b", "Lkotlin/Lazy;", "m0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "c", "q0", "()Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "transferViewModel", "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "d", "o0", "()Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "localFileViewModel", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "e", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "commonNavigator", "Lcom/transsnet/downloader/ugc/fragment/UGCDownloadManagerFragment$a;", "f", "Lcom/transsnet/downloader/ugc/fragment/UGCDownloadManagerFragment$a;", "commonNavigatorAdapter", "Landroidx/fragment/app/Fragment;", "g", "Landroidx/fragment/app/Fragment;", "topCardAdFragment", "h", "appDownloadAdFragment", "", "i", "Ljava/util/List;", "tabs", "", "j", "I", "savedTabIndex", "", "k", "J", "pageLoadStartTime", "l", "Z", "isFirstStart", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCDownloadManagerFragment extends BaseFragment<o0> {

    /* renamed from: a  reason: collision with root package name */
    private final String f71663a = "UGCDownloadManager";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f71664b = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$1(this), new UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f71665c = FragmentViewModelLazyKt.a(this, Reflection.b(TransferReceivedViewModel.class), new UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$3(this), new UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f71666d = FragmentViewModelLazyKt.a(this, Reflection.b(LocalFileViewModel.class), new UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$5(this), new UGCDownloadManagerFragment$special$$inlined$activityViewModels$default$6(this));

    /* renamed from: e  reason: collision with root package name */
    private ORCommonNavigator f71667e;

    /* renamed from: f  reason: collision with root package name */
    private a f71668f;

    /* renamed from: g  reason: collision with root package name */
    private Fragment f71669g;

    /* renamed from: h  reason: collision with root package name */
    private Fragment f71670h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final List f71671i = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f71672j;

    /* renamed from: k  reason: collision with root package name */
    private long f71673k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f71674l = true;

    /* compiled from: source */
    public final class a extends ik.a {

        /* renamed from: b  reason: collision with root package name */
        private final ViewPager2 f71675b;

        /* renamed from: c  reason: collision with root package name */
        private final List f71676c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ UGCDownloadManagerFragment f71677d;

        public a(UGCDownloadManagerFragment uGCDownloadManagerFragment, ViewPager2 viewPager2, List list) {
            Intrinsics.h(list, "tabList");
            this.f71677d = uGCDownloadManagerFragment;
            this.f71675b = viewPager2;
            this.f71676c = list;
        }

        /* access modifiers changed from: private */
        public static final void j(a aVar, int i11, View view) {
            ViewPager2 viewPager2 = aVar.f71675b;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(i11, true);
            }
        }

        public int a() {
            return this.f71676c.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            if (this.f71676c.size() == 1) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setColors(0);
                return linePagerIndicator;
            }
            LinePagerIndicator linePagerIndicator2 = new LinePagerIndicator(context);
            linePagerIndicator2.setMode(2);
            linePagerIndicator2.setLineHeight((float) dk.a.b(2));
            linePagerIndicator2.setLineWidth((float) dk.a.b(97));
            linePagerIndicator2.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator2.setEndInterpolator(new DecelerateInterpolator(2.0f));
            linePagerIndicator2.setColors(-1, -1, -1);
            return linePagerIndicator2;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            UGCDownloadMainTabTitleView uGCDownloadMainTabTitleView = new UGCDownloadMainTabTitleView(context);
            uGCDownloadMainTabTitleView.setText((CharSequence) this.f71676c.get(i11));
            uGCDownloadMainTabTitleView.setOnClickListener(new k(this, i11));
            return uGCDownloadMainTabTitleView;
        }

        public final void k(List list) {
            Intrinsics.h(list, "newTabs");
            this.f71676c.clear();
            this.f71676c.addAll(list);
            e();
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadManagerFragment f71678a;

        b(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
            this.f71678a = uGCDownloadManagerFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            o0 o0Var = (o0) this.f71678a.getMViewBinding();
            if (o0Var != null && (magicIndicator = o0Var.f76586f) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            o0 o0Var = (o0) this.f71678a.getMViewBinding();
            if (o0Var != null && (magicIndicator = o0Var.f76586f) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            o0 o0Var = (o0) this.f71678a.getMViewBinding();
            if (!(o0Var == null || (magicIndicator = o0Var.f76586f) == null)) {
                magicIndicator.onPageSelected(i11);
            }
            this.f71678a.f71672j = i11;
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71679a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71679a = function1;
        }

        public final Function a() {
            return this.f71679a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f71679a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class d extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadManagerFragment f71680a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f71681b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(UGCDownloadManagerFragment uGCDownloadManagerFragment, boolean z10) {
            super((Fragment) uGCDownloadManagerFragment);
            this.f71680a = uGCDownloadManagerFragment;
            this.f71681b = z10;
        }

        public Fragment createFragment(int i11) {
            if (this.f71681b && i11 == 0) {
                return UGCDownloadingListFragment.f71714o.a();
            }
            hj.b logViewConfig = this.f71680a.getLogViewConfig();
            if (logViewConfig == null || !logViewConfig.i()) {
                hj.b logViewConfig2 = this.f71680a.getLogViewConfig();
                if (logViewConfig2 != null) {
                    logViewConfig2.k(true);
                }
                this.f71680a.k0();
            }
            String h02 = this.f71680a.p0();
            if (o.f50104a.i()) {
                return UGCDownloadedAppFragment.f71682o.a(h02);
            }
            return UGCDownloadedTabFragment.f71708n.a(h02);
        }

        public int getItemCount() {
            return this.f71680a.f71671i.size();
        }
    }

    private final void A0() {
        int i11;
        String str;
        Object obj;
        UGCDownloadedTabFragment uGCDownloadedTabFragment;
        ViewPager2 viewPager2;
        o0 o0Var = (o0) getMViewBinding();
        if (o0Var == null || (viewPager2 = o0Var.f76588h) == null) {
            i11 = 0;
        } else {
            i11 = viewPager2.getCurrentItem();
        }
        boolean c11 = Intrinsics.c(CollectionsKt.l0(this.f71671i, i11), Utils.a().getString(R$string.str_downloading_title));
        if (!c11) {
            List y02 = getChildFragmentManager().y0();
            Intrinsics.g(y02, "getFragments(...)");
            Iterator it = y02.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Fragment) obj) instanceof UGCDownloadedTabFragment) {
                    break;
                }
            }
            if (obj instanceof UGCDownloadedTabFragment) {
                uGCDownloadedTabFragment = (UGCDownloadedTabFragment) obj;
            } else {
                uGCDownloadedTabFragment = null;
            }
            if (uGCDownloadedTabFragment != null) {
                str = uGCDownloadedTabFragment.D0();
                Navigator.x(TheRouter.c("/download/ugc_my_downloads").F("main_tab_index", c11 ^ true ? 1 : 0).K("sub_tab_title", str), requireContext(), (bg.c) null, 2, (Object) null);
            }
        }
        str = null;
        Navigator.x(TheRouter.c("/download/ugc_my_downloads").F("main_tab_index", c11 ^ true ? 1 : 0).K("sub_tab_title", str), requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final void B0(boolean z10) {
        int i11;
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        ViewPager2 viewPager23;
        LinearLayout linearLayout;
        ArrayList arrayList = new ArrayList();
        if (z10) {
            String string = Utils.a().getString(R$string.str_downloading_title);
            Intrinsics.g(string, "getString(...)");
            arrayList.add(string);
        }
        o0 o0Var = (o0) getMViewBinding();
        if (!(o0Var == null || (linearLayout = o0Var.f76585e) == null)) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z10) {
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.height = dk.a.b(36);
                } else {
                    marginLayoutParams.topMargin = dk.a.b(8);
                    marginLayoutParams.height = dk.a.b(20);
                }
                linearLayout.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        String string2 = Utils.a().getString(R$string.str_downloaded_title);
        Intrinsics.g(string2, "getString(...)");
        arrayList.add(string2);
        if (!Intrinsics.c(this.f71671i, arrayList)) {
            o0 o0Var2 = (o0) getMViewBinding();
            if (o0Var2 == null || (viewPager23 = o0Var2.f76588h) == null) {
                i11 = 0;
            } else {
                i11 = viewPager23.getCurrentItem();
            }
            this.f71672j = i11;
            this.f71671i.clear();
            this.f71671i.addAll(arrayList);
            a aVar = this.f71668f;
            if (aVar != null) {
                aVar.k(arrayList);
            }
            o0 o0Var3 = (o0) getMViewBinding();
            if (!(o0Var3 == null || (viewPager22 = o0Var3.f76588h) == null)) {
                viewPager22.setAdapter(new d(this, z10));
            }
            int m11 = RangesKt.m(this.f71672j, 0, this.f71671i.size() - 1);
            o0 o0Var4 = (o0) getMViewBinding();
            if (!(o0Var4 == null || (viewPager2 = o0Var4.f76588h) == null)) {
                viewPager2.setCurrentItem(m11, false);
            }
            o0 o0Var5 = (o0) getMViewBinding();
            if (o0Var5 != null && (magicIndicator = o0Var5.f76586f) != null) {
                magicIndicator.onPageSelected(m11);
            }
        }
    }

    private final void initAd() {
        if (!o.f50104a.g() && !g.f50097a.b()) {
            Fragment k02 = getChildFragmentManager().k0("TopCardAdFragment");
            this.f71669g = k02;
            if (k02 == null) {
                this.f71669g = new TopCardAdFragment();
            }
            Fragment fragment = this.f71669g;
            if (fragment != null) {
                m mVar = m.f50102a;
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
                m.b(mVar, childFragmentManager, R$id.flTopCardAd, fragment, false, (String) null, 24, (Object) null);
            }
            Fragment k03 = getChildFragmentManager().k0("AppDownloadAdFragment");
            this.f71670h = k03;
            if (k03 == null) {
                this.f71670h = new AppDownloadAdFragment();
            }
            Fragment fragment2 = this.f71670h;
            if (fragment2 != null) {
                m mVar2 = m.f50102a;
                FragmentManager childFragmentManager2 = getChildFragmentManager();
                Intrinsics.g(childFragmentManager2, "getChildFragmentManager(...)");
                m.b(mVar2, childFragmentManager2, R$id.flAppDownloadAd, fragment2, false, (String) null, 24, (Object) null);
            }
        }
    }

    private final void initViewModel() {
        m0().Q().j(this, new c(new e(this)));
    }

    private final void initViewPager() {
        ViewPager2 viewPager2;
        o0 o0Var = (o0) getMViewBinding();
        if (o0Var != null && (viewPager2 = o0Var.f76588h) != null) {
            viewPager2.registerOnPageChangeCallback(new b(this));
            viewPager2.setUserInputEnabled(true);
        }
    }

    /* access modifiers changed from: private */
    public final void k0() {
        HashMap g11;
        if (this.f71673k > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f71673k;
            hj.b logViewConfig = getLogViewConfig();
            if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
                String str = (String) g11.put("load_duration", String.valueOf(currentTimeMillis));
            }
        }
    }

    private final void l0() {
        int i11;
        ViewPager2 viewPager2;
        o0 o0Var = (o0) getMViewBinding();
        if (o0Var == null || (viewPager2 = o0Var.f76588h) == null) {
            i11 = 0;
        } else {
            i11 = viewPager2.getCurrentItem();
        }
        this.f71672j = i11;
        m0().H();
        TransferReceivedViewModel.i(q0(), false, 1, (Object) null);
        LocalFileViewModel.k(o0(), false, 1, (Object) null);
    }

    private final DownloadViewModel m0() {
        return (DownloadViewModel) this.f71664b.getValue();
    }

    private final void n0() {
        m0().P();
    }

    private final LocalFileViewModel o0() {
        return (LocalFileViewModel) this.f71666d.getValue();
    }

    /* access modifiers changed from: private */
    public final String p0() {
        Object obj;
        UGCDownloadedTabFragment uGCDownloadedTabFragment;
        if (this.f71672j <= 0 && (this.f71671i.size() != 1 || this.f71672j != 0)) {
            return null;
        }
        List y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        Iterator it = y02.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Fragment) obj) instanceof UGCDownloadedTabFragment) {
                break;
            }
        }
        if (obj instanceof UGCDownloadedTabFragment) {
            uGCDownloadedTabFragment = (UGCDownloadedTabFragment) obj;
        } else {
            uGCDownloadedTabFragment = null;
        }
        if (uGCDownloadedTabFragment != null) {
            return uGCDownloadedTabFragment.D0();
        }
        return null;
    }

    private final TransferReceivedViewModel q0() {
        return (TransferReceivedViewModel) this.f71665c.getValue();
    }

    /* access modifiers changed from: private */
    public static final void s0(UGCDownloadManagerFragment uGCDownloadManagerFragment, View view) {
        uGCDownloadManagerFragment.A0();
    }

    private final void t0() {
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        o0 o0Var = (o0) getMViewBinding();
        if (o0Var != null && (magicIndicator = o0Var.f76586f) != null) {
            ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(requireContext());
            oRCommonNavigator.setFollowTouch(true);
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f71663a;
            List list = this.f71671i;
            a.C0299a.f(aVar, str, "init tabs: " + list, false, 4, (Object) null);
            o0 o0Var2 = (o0) getMViewBinding();
            if (o0Var2 != null) {
                viewPager2 = o0Var2.f76588h;
            } else {
                viewPager2 = null;
            }
            a aVar2 = new a(this, viewPager2, this.f71671i);
            this.f71668f = aVar2;
            oRCommonNavigator.setAdapter(aVar2);
            this.f71667e = oRCommonNavigator;
            magicIndicator.setNavigator(oRCommonNavigator);
            magicIndicator.onPageSelected(0);
        }
    }

    private final void u0() {
        f fVar = new f(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = DownloadRefreshEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, fVar);
        g gVar = new g(this);
        String name2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, gVar);
        h hVar = new h(this);
        String name3 = e.class.getName();
        Intrinsics.g(name3, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name3, state2, y0.c().d(), false, hVar);
    }

    /* access modifiers changed from: private */
    public static final Unit v0(UGCDownloadManagerFragment uGCDownloadManagerFragment, DownloadRefreshEvent downloadRefreshEvent) {
        Intrinsics.h(downloadRefreshEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        String resourceId = downloadRefreshEvent.getResourceId();
        if (resourceId == null || resourceId.length() == 0) {
            uGCDownloadManagerFragment.m0().H();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w0(UGCDownloadManagerFragment uGCDownloadManagerFragment, AddToDownloadEvent addToDownloadEvent) {
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (uGCDownloadManagerFragment.f71671i.size() == 1 && uGCDownloadManagerFragment.isVisible() && addToDownloadEvent.getAdd()) {
            uGCDownloadManagerFragment.n0();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(UGCDownloadManagerFragment uGCDownloadManagerFragment, e eVar) {
        Intrinsics.h(eVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        lg.a.f27369a.c(TransferBottomToolsView.TAG, "TransferFinishEvent， 有传输完成，刷新页面", true);
        uGCDownloadManagerFragment.m0().r0(eVar.a(), new j(uGCDownloadManagerFragment));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y0(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        TransferReceivedViewModel.i(uGCDownloadManagerFragment.q0(), false, 1, (Object) null);
        uGCDownloadManagerFragment.m0().d0().q(Boolean.TRUE);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z0(UGCDownloadManagerFragment uGCDownloadManagerFragment, List list) {
        boolean z10;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        uGCDownloadManagerFragment.B0(!z10);
        return Unit.f74408a;
    }

    public void initListener() {
        AppCompatTextView appCompatTextView;
        o0 o0Var = (o0) getMViewBinding();
        if (o0Var != null && (appCompatTextView = o0Var.f76587g) != null) {
            appCompatTextView.setOnClickListener(new i(this));
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        initAd();
        initViewPager();
        t0();
        initViewModel();
        u0();
        l0();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/download/ugc_download", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f71673k = System.currentTimeMillis();
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [androidx.fragment.app.Fragment] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onHiddenChanged(boolean r4) {
        /*
            r3 = this;
            super.onHiddenChanged(r4)
            if (r4 != 0) goto L_0x0026
            androidx.fragment.app.Fragment r0 = r3.f71669g
            boolean r1 = r0 instanceof com.transsnet.downloader.fragment.ad.TopCardAdFragment
            r2 = 0
            if (r1 == 0) goto L_0x000f
            com.transsnet.downloader.fragment.ad.TopCardAdFragment r0 = (com.transsnet.downloader.fragment.ad.TopCardAdFragment) r0
            goto L_0x0010
        L_0x000f:
            r0 = r2
        L_0x0010:
            if (r0 == 0) goto L_0x0015
            r0.k0()
        L_0x0015:
            androidx.fragment.app.Fragment r0 = r3.f71670h
            boolean r1 = r0 instanceof com.transsnet.downloader.fragment.ad.AppDownloadAdFragment
            if (r1 == 0) goto L_0x001e
            r2 = r0
            com.transsnet.downloader.fragment.ad.AppDownloadAdFragment r2 = (com.transsnet.downloader.fragment.ad.AppDownloadAdFragment) r2
        L_0x001e:
            if (r2 == 0) goto L_0x0023
            r2.o0()
        L_0x0023:
            r3.l0()
        L_0x0026:
            boolean r0 = r3.isResumed()
            if (r0 == 0) goto L_0x0035
            if (r4 == 0) goto L_0x0032
            r3.logPause()
            goto L_0x0035
        L_0x0032:
            r3.logResume()
        L_0x0035:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment.onHiddenChanged(boolean):void");
    }

    public void onResume() {
        super.onResume();
        boolean isVisible = isVisible();
        k.p((String) null, this, "visible=" + isVisible, 1, (Object) null);
    }

    public void onStart() {
        super.onStart();
        if (isVisible()) {
            if (this.f71674l) {
                this.f71674l = false;
            } else {
                l0();
            }
        }
    }

    /* renamed from: r0 */
    public o0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        o0 c11 = o0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }
}
