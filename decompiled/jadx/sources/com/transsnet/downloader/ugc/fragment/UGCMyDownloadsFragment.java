package com.transsnet.downloader.ugc.fragment;

import ak.o;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import com.transsnet.downloader.widget.UGCMyDownloadsTabTitleView;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import lg.a;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import py.r0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002XD¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00106\u001a\b\u0018\u000103R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001f\u0010?\u001a\r\u0012\t\u0012\u00070\u001b¢\u0006\u0002\b<0;8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u00109R\u0018\u0010C\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010\u001d¨\u0006E"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCMyDownloadsFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lpy/r0;", "<init>", "()V", "", "f0", "initViewPager", "k0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "j0", "(Landroid/view/LayoutInflater;)Lpy/r0;", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "initListener", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "a", "Ljava/lang/String;", "TAG", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "b", "Lkotlin/Lazy;", "g0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "c", "i0", "()Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "transferViewModel", "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "d", "h0", "()Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "localFileViewModel", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "e", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "commonNavigator", "Lcom/transsnet/downloader/ugc/fragment/UGCMyDownloadsFragment$b;", "f", "Lcom/transsnet/downloader/ugc/fragment/UGCMyDownloadsFragment$b;", "commonNavigatorAdapter", "", "g", "I", "selectTabIndex", "", "Lkotlin/jvm/internal/EnhancedNullability;", "h", "Ljava/util/List;", "tabList", "i", "mainTabIndexArg", "j", "subTabTitleArg", "k", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCMyDownloadsFragment extends BaseFragment<r0> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f71727k = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f71728a = "MyDownloadsFragment";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f71729b = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$1(this), new UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f71730c = FragmentViewModelLazyKt.a(this, Reflection.b(TransferReceivedViewModel.class), new UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$3(this), new UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f71731d = FragmentViewModelLazyKt.a(this, Reflection.b(LocalFileViewModel.class), new UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$5(this), new UGCMyDownloadsFragment$special$$inlined$activityViewModels$default$6(this));

    /* renamed from: e  reason: collision with root package name */
    private ORCommonNavigator f71732e;

    /* renamed from: f  reason: collision with root package name */
    private b f71733f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f71734g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final List f71735h = CollectionsKt.q(Utils.a().getString(R$string.str_downloading_title), Utils.a().getString(R$string.str_downloaded_title));

    /* renamed from: i  reason: collision with root package name */
    private int f71736i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f71737j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCMyDownloadsFragment a(int i11, String str) {
            UGCMyDownloadsFragment uGCMyDownloadsFragment = new UGCMyDownloadsFragment();
            uGCMyDownloadsFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("arg_main_tab_index", Integer.valueOf(i11)), TuplesKt.a("arg_sub_tab_title", str)));
            return uGCMyDownloadsFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public final class b extends ik.a {

        /* renamed from: b  reason: collision with root package name */
        private final ViewPager2 f71738b;

        /* renamed from: c  reason: collision with root package name */
        private final List f71739c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ UGCMyDownloadsFragment f71740d;

        public b(UGCMyDownloadsFragment uGCMyDownloadsFragment, ViewPager2 viewPager2, List list) {
            Intrinsics.h(list, "tabList");
            this.f71740d = uGCMyDownloadsFragment;
            this.f71738b = viewPager2;
            this.f71739c = list;
        }

        /* access modifiers changed from: private */
        public static final void j(b bVar, int i11, View view) {
            ViewPager2 viewPager2 = bVar.f71738b;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(i11, true);
            }
        }

        public int a() {
            return this.f71739c.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(2);
            linePagerIndicator.setLineHeight((float) dk.a.b(2));
            linePagerIndicator.setLineWidth((float) dk.a.b(98));
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            linePagerIndicator.setColors(Integer.valueOf(androidx.core.content.b.getColor(context, R$color.text_01)), Integer.valueOf(androidx.core.content.b.getColor(context, R$color.text_01)), Integer.valueOf(androidx.core.content.b.getColor(context, R$color.text_01)));
            return linePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            UGCMyDownloadsTabTitleView uGCMyDownloadsTabTitleView = new UGCMyDownloadsTabTitleView(context);
            uGCMyDownloadsTabTitleView.setText((CharSequence) this.f71739c.get(i11));
            uGCMyDownloadsTabTitleView.setOnClickListener(new o0(this, i11));
            return uGCMyDownloadsTabTitleView;
        }
    }

    /* compiled from: source */
    public static final class c extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCMyDownloadsFragment f71741a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(UGCMyDownloadsFragment uGCMyDownloadsFragment) {
            super((Fragment) uGCMyDownloadsFragment);
            this.f71741a = uGCMyDownloadsFragment;
        }

        public Fragment createFragment(int i11) {
            if (i11 == 0) {
                return UGCDownloadingListFragment.f71714o.a();
            }
            if (i11 != 1) {
                return UGCDownloadingListFragment.f71714o.a();
            }
            if (o.f50104a.i()) {
                return UGCDownloadedAppFragment.f71682o.a(this.f71741a.f71737j);
            }
            return UGCDownloadedTabFragment.f71708n.a(this.f71741a.f71737j);
        }

        public int getItemCount() {
            return this.f71741a.f71735h.size();
        }
    }

    /* compiled from: source */
    public static final class d extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r0 f71742a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UGCMyDownloadsFragment f71743b;

        d(r0 r0Var, UGCMyDownloadsFragment uGCMyDownloadsFragment) {
            this.f71742a = r0Var;
            this.f71743b = uGCMyDownloadsFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            this.f71742a.f76619b.onPageScrollStateChanged(i11);
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            this.f71742a.f76619b.onPageScrolled(i11, f11, i12);
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            this.f71742a.f76619b.onPageSelected(i11);
            this.f71743b.f71734g = i11;
            a.C0299a aVar = lg.a.f27369a;
            String c02 = this.f71743b.f71728a;
            a.C0299a.f(aVar, c02, "onPageSelected: " + i11, false, 4, (Object) null);
        }
    }

    private final void f0() {
        g0().H();
        TransferReceivedViewModel.i(i0(), false, 1, (Object) null);
        LocalFileViewModel.k(h0(), false, 1, (Object) null);
    }

    private final DownloadViewModel g0() {
        return (DownloadViewModel) this.f71729b.getValue();
    }

    private final LocalFileViewModel h0() {
        return (LocalFileViewModel) this.f71731d.getValue();
    }

    private final TransferReceivedViewModel i0() {
        return (TransferReceivedViewModel) this.f71730c.getValue();
    }

    private final void initViewPager() {
        r0 r0Var = (r0) getMViewBinding();
        if (r0Var != null) {
            r0Var.f76621d.setAdapter(new c(this));
            r0Var.f76621d.registerOnPageChangeCallback(new d(r0Var, this));
            r0Var.f76621d.setUserInputEnabled(true);
            r0Var.f76621d.setCurrentItem(this.f71734g, false);
            r0Var.f76619b.post(new n0(r0Var, this));
        }
    }

    private final void k0() {
        r0 r0Var = (r0) getMViewBinding();
        if (r0Var != null) {
            ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(requireContext());
            oRCommonNavigator.setFollowTouch(true);
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f71728a;
            List list = this.f71735h;
            a.C0299a.f(aVar, str, "init tabList: " + list, false, 4, (Object) null);
            b bVar = new b(this, r0Var.f76621d, this.f71735h);
            this.f71733f = bVar;
            oRCommonNavigator.setAdapter(bVar);
            this.f71732e = oRCommonNavigator;
            r0Var.f76619b.setNavigator(oRCommonNavigator);
        }
    }

    /* access modifiers changed from: private */
    public static final void l0(r0 r0Var, UGCMyDownloadsFragment uGCMyDownloadsFragment) {
        r0Var.f76619b.onPageSelected(uGCMyDownloadsFragment.f71734g);
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        f0();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.f71734g = RangesKt.m(this.f71736i, 0, this.f71735h.size() - 1);
        initViewPager();
        k0();
    }

    /* renamed from: j0 */
    public r0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        r0 c11 = r0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/download/ugc_my_download", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71736i = arguments.getInt("arg_main_tab_index", 0);
            this.f71737j = arguments.getString("arg_sub_tab_title");
        }
    }

    public void initListener() {
    }

    public void lazyLoadData() {
    }
}
