package com.transsion.usercenter.devicemanagement.fragment;

import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel;
import fw.i0;
import fw.y0;
import hj.i;
import java.util.HashMap;
import java.util.List;
import jw.a;
import jw.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004R\u001b\u00100\u001a\u00020+8BX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/transsion/usercenter/devicemanagement/fragment/DeviceManagementFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lfw/i0;", "<init>", "()V", "Ljw/b;", "model", "", "o0", "(Ljw/b;)V", "s0", "", "isSuccess", "k0", "(Z)V", "isPro", "p0", "", "moduleName", "type", "q0", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentActivity;", "r0", "()Landroidx/fragment/app/FragmentActivity;", "Landroid/view/LayoutInflater;", "inflater", "l0", "(Landroid/view/LayoutInflater;)Lfw/i0;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "loadDefaultData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "refresh", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "retryLoadData", "Lcom/transsion/usercenter/devicemanagement/viewmodel/DeviceManagementViewModel;", "a", "Lkotlin/Lazy;", "m0", "()Lcom/transsion/usercenter/devicemanagement/viewmodel/DeviceManagementViewModel;", "viewModel", "", "b", "J", "loadStartedAt", "c", "Z", "hasReportedFeatureExposure", "Lcom/transsion/usercenter/devicemanagement/adapter/a;", "d", "Lcom/transsion/usercenter/devicemanagement/adapter/a;", "pageAdapter", "e", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DeviceManagementFragment extends PageStatusFragment<i0> {

    /* renamed from: e  reason: collision with root package name */
    public static final a f68809e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68810a;

    /* renamed from: b  reason: collision with root package name */
    private long f68811b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f68812c;

    /* renamed from: d  reason: collision with root package name */
    private final com.transsion.usercenter.devicemanagement.adapter.a f68813d = new com.transsion.usercenter.devicemanagement.adapter.a();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68814a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68814a = function1;
        }

        public final Function a() {
            return this.f68814a;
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
            this.f68814a.invoke(obj);
        }
    }

    public DeviceManagementFragment() {
        DeviceManagementFragment$special$$inlined$viewModels$default$1 deviceManagementFragment$special$$inlined$viewModels$default$1 = new DeviceManagementFragment$special$$inlined$viewModels$default$1(this);
        this.f68810a = FragmentViewModelLazyKt.a(this, Reflection.b(DeviceManagementViewModel.class), new DeviceManagementFragment$special$$inlined$viewModels$default$2(deviceManagementFragment$special$$inlined$viewModels$default$1), new DeviceManagementFragment$special$$inlined$viewModels$default$3(deviceManagementFragment$special$$inlined$viewModels$default$1, this));
    }

    private final void k0(boolean z10) {
        long j11;
        HashMap g11;
        hj.b logViewConfig;
        if (this.f68811b > 0) {
            j11 = SystemClock.elapsedRealtime() - this.f68811b;
        } else {
            j11 = 0;
        }
        if (z10 && (logViewConfig = getLogViewConfig()) != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            String str = (String) g11.put("load_duration", String.valueOf(j11));
        }
        this.f68811b = 0;
    }

    private final DeviceManagementViewModel m0() {
        return (DeviceManagementViewModel) this.f68810a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit n0(DeviceManagementFragment deviceManagementFragment, c cVar) {
        if (deviceManagementFragment.r0() == null) {
            return Unit.f74408a;
        }
        if (Intrinsics.c(cVar, c.b.f74236a)) {
            deviceManagementFragment.showLoadingView();
        } else if (Intrinsics.c(cVar, c.a.f74235a)) {
            deviceManagementFragment.k0(false);
            PageStatusFragment.showErrorView$default(deviceManagementFragment, false, 1, (Object) null);
        } else if (cVar instanceof c.C0818c) {
            c.C0818c cVar2 = (c.C0818c) cVar;
            deviceManagementFragment.o0(cVar2.a());
            deviceManagementFragment.k0(true);
            deviceManagementFragment.p0(cVar2.a().i());
            deviceManagementFragment.showContentView();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f74408a;
    }

    private final void o0(jw.b bVar) {
        List c11 = CollectionsKt.c();
        c11.add(new a.e(bVar));
        if (bVar.i()) {
            c11.add(a.d.f74224a);
        } else {
            c11.add(new a.C0817a(bVar));
        }
        c11.add(new a.c(bVar.d()));
        String c12 = bVar.c();
        if (c12 == null) {
            c12 = "";
        }
        c11.add(new a.b(c12));
        this.f68813d.n1(CollectionsKt.a(c11));
    }

    private final void p0(boolean z10) {
        String str;
        if (!this.f68812c) {
            this.f68812c = true;
            if (z10) {
                str = "pro";
            } else {
                str = "basic";
            }
            q0("link_device", str);
        }
    }

    private final void q0(String str, String str2) {
        i.f61672a.E("/profile/device_management", MapsKt.j(TuplesKt.a("module_name", str), TuplesKt.a(NativeComponentConstants.KEY_COMPONENT_TYPE, str2)), BrowseType.FEATURE);
    }

    private final FragmentActivity r0() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    private final void s0() {
        HashMap g11;
        this.f68811b = SystemClock.elapsedRealtime();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.remove("load_duration");
        }
    }

    public View getLoadingView() {
        ConstraintLayout b11 = y0.c(getLayoutInflater(), getFlStateView(), false).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        return b11;
    }

    public String getPageStateLayoutTitle() {
        String string = getString(R$string.user_center_device_management_title);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public void initViewData() {
        RecyclerView recyclerView;
        i0 i0Var = (i0) getMViewBinding();
        if (!(i0Var == null || (recyclerView = i0Var.f73309b) == null)) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            recyclerView.setAdapter(this.f68813d);
            recyclerView.setOverScrollMode(2);
        }
        showLoadingView();
    }

    public void initViewModel() {
        m0().k().j(getViewLifecycleOwner(), new b(new a(this)));
    }

    /* renamed from: l0 */
    public i0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i0 c11 = i0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void loadDefaultData() {
        retryLoadData();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/profile/device_management", false, 2, (DefaultConstructorMarker) null);
    }

    public final void refresh() {
        retryLoadData();
    }

    public void retryLoadData() {
        s0();
        showLoadingView();
        m0().l();
    }

    public void initListener() {
    }
}
