package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.widget.FileManagerTabTitleView;
import g4.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001*B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u001d\u0010\u000e\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0015H&¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00062\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&¢\u0006\u0004\b!\u0010\fJ!\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J!\u0010)\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b)\u0010'R\u001a\u0010.\u001a\u00020\t8\u0004X\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8DX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058DX\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R&\u0010=\u001a\r\u0012\t\u0012\u00070\t¢\u0006\u0002\b:0\b8DX\u0002¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010\u001fR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010K\u001a\u0004\u0018\u00010D8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR.\u0010S\u001a\u000e\u0018\u00010LR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010Y\u001a\u00020\u00158\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010\u0018R$\u0010a\u001a\u0004\u0018\u00010Z8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadTabBaseFragment;", "Lg4/a;", "T", "Lcom/transsion/baseui/fragment/BaseFragment;", "<init>", "()V", "", "initViewModel", "", "", "tabList", "q0", "(Ljava/util/List;)V", "c0", "n0", "Landroidx/viewpager2/widget/ViewPager2;", "z0", "()Landroidx/viewpager2/widget/ViewPager2;", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "r0", "()Lnet/lucode/hackware/magicindicator/MagicIndicator;", "", "position", "t0", "(I)V", "state", "s0", "Landroidx/fragment/app/Fragment;", "d0", "(I)Landroidx/fragment/app/Fragment;", "f0", "()Ljava/util/List;", "list", "u0", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "o0", "initData", "a", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/transsnet/downloader/viewmodel/HistoricalPlayRecordViewModel;", "b", "Lkotlin/Lazy;", "k0", "()Lcom/transsnet/downloader/viewmodel/HistoricalPlayRecordViewModel;", "outDataViewModel", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "c", "j0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Lkotlin/jvm/internal/EnhancedNullability;", "d", "i0", "defTabList", "e", "Ljava/util/List;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "f", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "vpAdapter", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "g", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "g0", "()Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "v0", "(Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;)V", "commonNavigator", "Lcom/transsnet/downloader/fragment/DownloadTabBaseFragment$a;", "h", "Lcom/transsnet/downloader/fragment/DownloadTabBaseFragment$a;", "h0", "()Lcom/transsnet/downloader/fragment/DownloadTabBaseFragment$a;", "w0", "(Lcom/transsnet/downloader/fragment/DownloadTabBaseFragment$a;)V", "commonNavigatorAdapter", "i", "I", "m0", "()I", "y0", "selectTabIndex", "Lcom/transsnet/downloader/widget/FileManagerTabTitleView;", "j", "Lcom/transsnet/downloader/widget/FileManagerTabTitleView;", "l0", "()Lcom/transsnet/downloader/widget/FileManagerTabTitleView;", "x0", "(Lcom/transsnet/downloader/widget/FileManagerTabTitleView;)V", "receivedTabTitleView", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class DownloadTabBaseFragment<T extends g4.a> extends BaseFragment<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f71083a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f71084b = FragmentViewModelLazyKt.a(this, Reflection.b(HistoricalPlayRecordViewModel.class), new DownloadTabBaseFragment$special$$inlined$activityViewModels$default$1(this), new DownloadTabBaseFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f71085c = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new DownloadTabBaseFragment$special$$inlined$activityViewModels$default$3(this), new DownloadTabBaseFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f71086d = LazyKt.b(new z4(this));

    /* renamed from: e  reason: collision with root package name */
    private final List f71087e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private FragmentStateAdapter f71088f;

    /* renamed from: g  reason: collision with root package name */
    private ORCommonNavigator f71089g;

    /* renamed from: h  reason: collision with root package name */
    private a f71090h;

    /* renamed from: i  reason: collision with root package name */
    private int f71091i;

    /* renamed from: j  reason: collision with root package name */
    private FileManagerTabTitleView f71092j;

    /* compiled from: source */
    public final class a extends ik.a {

        /* renamed from: b  reason: collision with root package name */
        private final ViewPager2 f71093b;

        /* renamed from: c  reason: collision with root package name */
        private final List f71094c;

        /* renamed from: d  reason: collision with root package name */
        private final List f71095d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ DownloadTabBaseFragment f71096e;

        public a(DownloadTabBaseFragment downloadTabBaseFragment, ViewPager2 viewPager2, List list) {
            Intrinsics.h(list, "defList");
            this.f71096e = downloadTabBaseFragment;
            this.f71093b = viewPager2;
            this.f71094c = list;
            ArrayList arrayList = new ArrayList();
            this.f71095d = arrayList;
            arrayList.addAll(list);
        }

        private final LinearLayout.LayoutParams j(int i11, List list) {
            int i12;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            int b11 = dk.a.b(4);
            int i13 = 0;
            if (i11 == 0) {
                i13 = b11 * 2;
                i12 = 0;
            } else if (i11 == list.size() - 1) {
                i12 = b11 * 2;
            } else {
                i12 = 0;
            }
            layoutParams.setMarginStart(i13 + b11);
            layoutParams.setMarginEnd(b11 + i12);
            return layoutParams;
        }

        /* access modifiers changed from: private */
        public static final void l(int i11, DownloadTabBaseFragment downloadTabBaseFragment, a aVar, View view) {
            FileManagerTabTitleView l02;
            if (i11 == 2 && (l02 = downloadTabBaseFragment.l0()) != null) {
                l02.setDotVisibility(false);
            }
            ViewPager2 viewPager2 = aVar.f71093b;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(i11, true);
            }
        }

        public int a() {
            return this.f71095d.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(0, 0, 0);
            return linePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            FileManagerTabTitleView fileManagerTabTitleView = new FileManagerTabTitleView(context);
            DownloadTabBaseFragment downloadTabBaseFragment = this.f71096e;
            if ((downloadTabBaseFragment instanceof FileManagerFragment) && i11 == 2) {
                ((FileManagerFragment) downloadTabBaseFragment).x0(fileManagerTabTitleView);
            }
            fileManagerTabTitleView.setTitle((String) this.f71095d.get(i11));
            fileManagerTabTitleView.setOnClickListener(new b5(i11, downloadTabBaseFragment, this));
            return fileManagerTabTitleView;
        }

        public LinearLayout.LayoutParams h(Context context, int i11) {
            Intrinsics.h(context, "context");
            return j(i11, this.f71095d);
        }

        public final List k() {
            return this.f71095d;
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadTabBaseFragment f71097a;

        b(DownloadTabBaseFragment downloadTabBaseFragment) {
            this.f71097a = downloadTabBaseFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
            this.f71097a.s0(i11);
            MagicIndicator r02 = this.f71097a.r0();
            if (r02 != null) {
                r02.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
            MagicIndicator r02 = this.f71097a.r0();
            if (r02 != null) {
                r02.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            FileManagerTabTitleView l02;
            super.onPageSelected(i11);
            MagicIndicator r02 = this.f71097a.r0();
            if (r02 != null) {
                r02.onPageSelected(i11);
            }
            this.f71097a.y0(i11);
            this.f71097a.t0(i11);
            if (i11 == 2 && (l02 = this.f71097a.l0()) != null) {
                l02.setDotVisibility(false);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadTabBaseFragment f71098a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f71099b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(DownloadTabBaseFragment downloadTabBaseFragment, List list) {
            super((Fragment) downloadTabBaseFragment);
            this.f71098a = downloadTabBaseFragment;
            this.f71099b = list;
        }

        public Fragment createFragment(int i11) {
            return this.f71098a.d0(i11);
        }

        public int getItemCount() {
            return this.f71099b.size();
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71100a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71100a = function1;
        }

        public final Function a() {
            return this.f71100a;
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
            this.f71100a.invoke(obj);
        }
    }

    public DownloadTabBaseFragment() {
        String simpleName = getClass().getSimpleName();
        this.f71083a = "DownloadTab_" + simpleName;
    }

    private final void c0() {
        ViewPager2 z02 = z0();
        if (z02 != null) {
            z02.registerOnPageChangeCallback(new b(this));
        }
        ViewPager2 z03 = z0();
        if (z03 != null) {
            z03.setCurrentItem(this.f71091i, false);
        }
    }

    /* access modifiers changed from: private */
    public static final List e0(DownloadTabBaseFragment downloadTabBaseFragment) {
        return CollectionsKt.q(com.blankj.utilcode.util.c.c(), downloadTabBaseFragment.requireContext().getString(R$string.downloading_Local_files), downloadTabBaseFragment.requireContext().getString(R$string.download_transfer_tab_received));
    }

    private final void initViewModel() {
        if (this instanceof FileManagerFragment) {
            ((FileManagerFragment) this).j0().d0().j(this, new d(new a5(this)));
        }
    }

    private final void n0(List list) {
        ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(requireContext());
        oRCommonNavigator.setFollowTouch(true);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71083a;
        a.C0299a.f(aVar, str, "init tabList：" + list, false, 4, (Object) null);
        a aVar2 = new a(this, z0(), list);
        this.f71090h = aVar2;
        oRCommonNavigator.setAdapter(aVar2);
        this.f71089g = oRCommonNavigator;
        MagicIndicator r02 = r0();
        if (r02 != null) {
            r02.setNavigator(this.f71089g);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit p0(DownloadTabBaseFragment downloadTabBaseFragment, Boolean bool) {
        FileManagerTabTitleView l02;
        if (bool.booleanValue() && (l02 = ((FileManagerFragment) downloadTabBaseFragment).l0()) != null) {
            l02.setDotVisibility(true);
        }
        return Unit.f74408a;
    }

    private final void q0(List list) {
        this.f71088f = new c(this, list);
        ViewPager2 z02 = z0();
        if (z02 != null) {
            z02.setAdapter(this.f71088f);
        }
        c0();
    }

    public abstract Fragment d0(int i11);

    public abstract List f0();

    /* access modifiers changed from: protected */
    public final ORCommonNavigator g0() {
        return this.f71089g;
    }

    /* access modifiers changed from: protected */
    public final String getTAG() {
        return this.f71083a;
    }

    /* access modifiers changed from: protected */
    public final a h0() {
        return this.f71090h;
    }

    /* access modifiers changed from: protected */
    public final List i0() {
        return (List) this.f71086d.getValue();
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        initViewModel();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        o0();
    }

    /* access modifiers changed from: protected */
    public final DownloadViewModel j0() {
        return (DownloadViewModel) this.f71085c.getValue();
    }

    /* access modifiers changed from: protected */
    public final HistoricalPlayRecordViewModel k0() {
        return (HistoricalPlayRecordViewModel) this.f71084b.getValue();
    }

    /* access modifiers changed from: protected */
    public final FileManagerTabTitleView l0() {
        return this.f71092j;
    }

    /* access modifiers changed from: protected */
    public final int m0() {
        return this.f71091i;
    }

    public void o0() {
        List list;
        List f02 = f0();
        if (f02 == null || !(!f02.isEmpty())) {
            u0(i0());
            list = i0();
        } else {
            list = f0();
            Intrinsics.e(list);
        }
        q0(list);
        n0(list);
    }

    public abstract MagicIndicator r0();

    public abstract void s0(int i11);

    public abstract void t0(int i11);

    public abstract void u0(List list);

    /* access modifiers changed from: protected */
    public final void v0(ORCommonNavigator oRCommonNavigator) {
        this.f71089g = oRCommonNavigator;
    }

    /* access modifiers changed from: protected */
    public final void w0(a aVar) {
        this.f71090h = aVar;
    }

    /* access modifiers changed from: protected */
    public final void x0(FileManagerTabTitleView fileManagerTabTitleView) {
        this.f71092j = fileManagerTabTitleView;
    }

    /* access modifiers changed from: protected */
    public final void y0(int i11) {
        this.f71091i = i11;
    }

    public abstract ViewPager2 z0();
}
