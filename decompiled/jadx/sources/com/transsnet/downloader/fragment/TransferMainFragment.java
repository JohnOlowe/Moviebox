package com.transsnet.downloader.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import com.transsnet.downloader.dialog.TransferGuideDialog;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.fragment.TransferSelectListFragment;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import com.transsnet.downloader.widget.TransferSelectSeriesListView;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.l0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00052\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010%\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010\u0004¨\u00061"}, d2 = {"Lcom/transsnet/downloader/fragment/TransferMainFragment;", "Lcom/transsnet/downloader/fragment/DownloadTabBaseFragment;", "Lpy/l0;", "<init>", "()V", "", "initViewModel", "Landroid/view/LayoutInflater;", "inflater", "E0", "(Landroid/view/LayoutInflater;)Lpy/l0;", "Landroidx/viewpager2/widget/ViewPager2;", "z0", "()Landroidx/viewpager2/widget/ViewPager2;", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "r0", "()Lnet/lucode/hackware/magicindicator/MagicIndicator;", "", "position", "t0", "(I)V", "state", "s0", "Landroidx/fragment/app/Fragment;", "d0", "(I)Landroidx/fragment/app/Fragment;", "", "", "f0", "()Ljava/util/List;", "list", "u0", "(Ljava/util/List;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "", "hidden", "onHiddenChanged", "(Z)V", "onStop", "onDestroy", "k", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class TransferMainFragment extends DownloadTabBaseFragment<l0> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f71164k = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransferMainFragment a() {
            TransferMainFragment transferMainFragment = new TransferMainFragment();
            transferMainFragment.setArguments(d.a());
            return transferMainFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71165a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71165a = function1;
        }

        public final Function a() {
            return this.f71165a;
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
            this.f71165a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void F0() {
        TransferGuideDialog.a aVar = TransferGuideDialog.f70792f;
        if (!aVar.a()) {
            aVar.b().k0(com.blankj.utilcode.util.a.b(), "TransferGuideDialog");
            aVar.c();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit G0(TransferMainFragment transferMainFragment, String str) {
        TransferBottomToolsView transferBottomToolsView;
        l0 l0Var = (l0) transferMainFragment.getMViewBinding();
        if (!(l0Var == null || (transferBottomToolsView = l0Var.f76547d) == null)) {
            Intrinsics.e(str);
            transferBottomToolsView.changeStatus(str);
        }
        if (Intrinsics.c(str, TransferBottomToolsView.STATUS_DEFAULT)) {
            transferMainFragment.j0().h0().q(0);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit H0(TransferMainFragment transferMainFragment, Integer num) {
        int i11;
        ViewPager2 z02;
        RecyclerView.Adapter adapter;
        ViewPager2 z03 = transferMainFragment.z0();
        if (z03 == null || (adapter = z03.getAdapter()) == null) {
            i11 = 0;
        } else {
            i11 = adapter.getItemCount();
        }
        if (i11 > num.intValue() && num.intValue() >= 0 && (z02 = transferMainFragment.z0()) != null) {
            Intrinsics.e(num);
            z02.setCurrentItem(num.intValue());
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit I0(TransferMainFragment transferMainFragment, Boolean bool) {
        TransferSelectSeriesListView transferSelectSeriesListView;
        int i11;
        l0 l0Var = (l0) transferMainFragment.getMViewBinding();
        if (!(l0Var == null || (transferSelectSeriesListView = l0Var.f76548e) == null)) {
            Intrinsics.e(bool);
            if (bool.booleanValue()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            transferSelectSeriesListView.setVisibility(i11);
        }
        return Unit.f74408a;
    }

    private final void initViewModel() {
        j0().a0().j(this, new b(new k7(this)));
        j0().j0().j(this, new b(new l7(this)));
        j0().c0().j(this, new b(new m7(this)));
    }

    /* renamed from: E0 */
    public l0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        l0 c11 = l0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public Fragment d0(int i11) {
        String str;
        List k11;
        TransferSelectListFragment.a aVar = TransferSelectListFragment.f71171j;
        DownloadTabBaseFragment.a h02 = h0();
        if (h02 == null || (k11 = h02.k()) == null || (str = (String) k11.get(i11)) == null) {
            str = "";
        }
        return aVar.a(i11, str);
    }

    public List f0() {
        return (List) j0().l0().f();
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        initViewModel();
    }

    public void initView(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        int i11;
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        ConstraintLayout b11;
        TransferBottomToolsView transferBottomToolsView3;
        TransferBottomToolsView transferBottomToolsView4;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        l0 l0Var = (l0) getMViewBinding();
        if (!(l0Var == null || (transferBottomToolsView4 = l0Var.f76547d) == null)) {
            transferBottomToolsView4.setPageStatus(true);
        }
        l0 l0Var2 = (l0) getMViewBinding();
        if (!(l0Var2 == null || (transferBottomToolsView3 = l0Var2.f76547d) == null)) {
            transferBottomToolsView3.setParentFragment(this);
        }
        l0 l0Var3 = (l0) getMViewBinding();
        if (!(l0Var3 == null || (b11 = l0Var3.getRoot()) == null)) {
            b11.post(new n7());
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof vl.b) {
            l0 l0Var4 = (l0) getMViewBinding();
            if (l0Var4 == null || (transferBottomToolsView2 = l0Var4.f76547d) == null) {
                layoutParams = null;
            } else {
                layoutParams = transferBottomToolsView2.getLayoutParams();
            }
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (((vl.b) activity).i()) {
                i11 = 80;
            } else {
                i11 = 56;
            }
            marginLayoutParams.bottomMargin = dk.a.b(i11);
            l0 l0Var5 = (l0) getMViewBinding();
            if (l0Var5 != null && (transferBottomToolsView = l0Var5.f76547d) != null) {
                transferBottomToolsView.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onHiddenChanged(boolean z10) {
        TransferBottomToolsView transferBottomToolsView;
        super.onHiddenChanged(z10);
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null && (transferBottomToolsView = l0Var.f76547d) != null) {
            transferBottomToolsView.onPageNotVisible();
        }
    }

    public void onStop() {
        TransferBottomToolsView transferBottomToolsView;
        super.onStop();
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null && (transferBottomToolsView = l0Var.f76547d) != null) {
            transferBottomToolsView.onPageNotVisible();
        }
    }

    public MagicIndicator r0() {
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null) {
            return l0Var.f76545b;
        }
        return null;
    }

    public void t0(int i11) {
        List list;
        j0().k0().q(Integer.valueOf(i11));
        b0 f02 = j0().f0(i11);
        if (f02 != null) {
            list = (List) f02.f();
        } else {
            list = null;
        }
        j0().h0().q(Integer.valueOf(DownloadUtil.f2283a.w(list)));
    }

    public void u0(List list) {
        j0().l0().q(list);
    }

    public ViewPager2 z0() {
        l0 l0Var = (l0) getMViewBinding();
        if (l0Var != null) {
            return l0Var.f76550g;
        }
        return null;
    }

    public void lazyLoadData() {
    }

    public void s0(int i11) {
    }
}
