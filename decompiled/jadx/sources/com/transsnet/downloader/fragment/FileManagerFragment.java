package com.transsnet.downloader.fragment;

import ak.m;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.w;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.memberapi.IMemberApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment;
import com.transsnet.downloader.fragment.ad.TopCardAdFragment;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import com.transsnet.downloader.widget.FileManagerTabTitleView;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.h0;
import zm.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u0000 h2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001iB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00062\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0016¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b0\u00101J!\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005J\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0005R\u0016\u0010B\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010H\u001a\u00020C8BX\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u001b\u0010W\u001a\u00020S8BX\u0002¢\u0006\f\n\u0004\bT\u0010E\u001a\u0004\bU\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010_\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020X0\\8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\"\u0010g\u001a\u00020`8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010f¨\u0006j"}, d2 = {"Lcom/transsnet/downloader/fragment/FileManagerFragment;", "Lcom/transsnet/downloader/fragment/DownloadTabBaseFragment;", "Lpy/h0;", "Lzm/e;", "<init>", "()V", "", "initViewModel", "", "position", "count", "c1", "(II)V", "N0", "L0", "O0", "S0", "initAd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "R0", "(Landroid/view/LayoutInflater;)Lpy/h0;", "Landroidx/viewpager2/widget/ViewPager2;", "z0", "()Landroidx/viewpager2/widget/ViewPager2;", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "r0", "()Lnet/lucode/hackware/magicindicator/MagicIndicator;", "t0", "(I)V", "state", "s0", "Landroidx/fragment/app/Fragment;", "d0", "(I)Landroidx/fragment/app/Fragment;", "", "", "f0", "()Ljava/util/List;", "list", "u0", "(Ljava/util/List;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "b1", "onDestroy", "onStart", "onResume", "", "hidden", "onHiddenChanged", "(Z)V", "onPause", "logPause", "logResume", "onMemberStateChange", "k", "Z", "isFirstStart", "Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "l", "Lkotlin/Lazy;", "Q0", "()Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "mTransferViewModel", "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "m", "P0", "()Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "mLocalFileViewModel", "n", "Landroidx/fragment/app/Fragment;", "topCardAdFragment", "o", "appDownloadAdFragment", "Lcom/transsnet/downloader/manager/g;", "p", "M0", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Lcom/transsnet/downloader/fragment/DownloadListBaseFragment;", "q", "Lcom/transsnet/downloader/fragment/DownloadListBaseFragment;", "currentFragment", "", "r", "Ljava/util/Map;", "fragmentMap", "", "s", "J", "getResumeTimeStamp", "()J", "setResumeTimeStamp", "(J)V", "resumeTimeStamp", "t", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FileManagerFragment extends DownloadTabBaseFragment<h0> implements e {

    /* renamed from: t  reason: collision with root package name */
    public static final a f2184t = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    private boolean f2185k = true;

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f2186l = FragmentViewModelLazyKt.a(this, Reflection.b(TransferReceivedViewModel.class), new FileManagerFragment$special$$inlined$activityViewModels$default$1(this), new FileManagerFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f2187m = FragmentViewModelLazyKt.a(this, Reflection.b(LocalFileViewModel.class), new FileManagerFragment$special$$inlined$activityViewModels$default$3(this), new FileManagerFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: n  reason: collision with root package name */
    private Fragment f2188n;

    /* renamed from: o  reason: collision with root package name */
    private Fragment f2189o;

    /* renamed from: p  reason: collision with root package name */
    private final Lazy f2190p = LazyKt.b(new b6());

    /* renamed from: q  reason: collision with root package name */
    private DownloadListBaseFragment f2191q;

    /* renamed from: r  reason: collision with root package name */
    private final Map f2192r = new LinkedHashMap();

    /* renamed from: s  reason: collision with root package name */
    private long f2193s;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FileManagerFragment a(int i11) {
            FileManagerFragment fileManagerFragment = new FileManagerFragment();
            fileManagerFragment.setArguments(d.b(TuplesKt.a("extra_page_index", Integer.valueOf(i11))));
            return fileManagerFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71128a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71128a = function1;
        }

        public final Function a() {
            return this.f71128a;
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
            this.f71128a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final g K0() {
        return p.f71502a.a(Utils.a());
    }

    private final void L0() {
        j0().H();
        TransferReceivedViewModel.i(Q0(), false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public final g M0() {
        return (g) this.f2190p.getValue();
    }

    private final void N0() {
        j0().P();
    }

    private final void O0() {
        LocalFileViewModel.k(P0(), false, 1, (Object) null);
    }

    private final LocalFileViewModel P0() {
        return (LocalFileViewModel) this.f2187m.getValue();
    }

    private final TransferReceivedViewModel Q0() {
        return (TransferReceivedViewModel) this.f2186l.getValue();
    }

    private final void S0() {
        g6 g6Var = new g6(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = DownloadRefreshEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, g6Var);
        h6 h6Var = new h6(this);
        String name2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, h6Var);
        i6 i6Var = new i6(this);
        String name3 = jv.e.class.getName();
        Intrinsics.g(name3, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name3, state2, y0.c().d(), false, i6Var);
    }

    /* access modifiers changed from: private */
    public static final Unit T0(FileManagerFragment fileManagerFragment, DownloadRefreshEvent downloadRefreshEvent) {
        Intrinsics.h(downloadRefreshEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        String resourceId = downloadRefreshEvent.getResourceId();
        if (resourceId == null || resourceId.length() == 0) {
            fileManagerFragment.j0().H();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit U0(FileManagerFragment fileManagerFragment, AddToDownloadEvent addToDownloadEvent) {
        FrameLayout frameLayout;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        h0 h0Var = (h0) fileManagerFragment.getMViewBinding();
        if (!(h0Var == null || (frameLayout = h0Var.f76460d) == null || frameLayout.getVisibility() == 0 || !fileManagerFragment.isVisible() || !addToDownloadEvent.getAdd())) {
            fileManagerFragment.N0();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V0(FileManagerFragment fileManagerFragment, jv.e eVar) {
        Intrinsics.h(eVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        lg.a.f27369a.c(TransferBottomToolsView.TAG, "TransferFinishEvent， 有传输完成，刷新页面", true);
        fileManagerFragment.j0().r0(eVar.a(), new j6(fileManagerFragment));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit W0(FileManagerFragment fileManagerFragment) {
        TransferReceivedViewModel.i(fileManagerFragment.Q0(), false, 1, (Object) null);
        fileManagerFragment.j0().d0().q(Boolean.TRUE);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(FileManagerFragment fileManagerFragment, List list) {
        int i11;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        fileManagerFragment.c1(0, i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(FileManagerFragment fileManagerFragment, List list) {
        int i11;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        fileManagerFragment.c1(1, i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(FileManagerFragment fileManagerFragment, List list) {
        int i11;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        fileManagerFragment.c1(2, i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit a1(FileManagerFragment fileManagerFragment, List list) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            a.C0299a.z(lg.a.f27369a, fileManagerFragment.getTAG(), "downloading null- hide fragment", false, 4, (Object) null);
            h0 h0Var = (h0) fileManagerFragment.getMViewBinding();
            if (!(h0Var == null || (frameLayout = h0Var.f76460d) == null)) {
                c.g(frameLayout);
            }
        } else {
            h0 h0Var2 = (h0) fileManagerFragment.getMViewBinding();
            if (h0Var2 == null || (frameLayout3 = h0Var2.f76460d) == null || frameLayout3.getVisibility() != 0) {
                h0 h0Var3 = (h0) fileManagerFragment.getMViewBinding();
                if (!(h0Var3 == null || (frameLayout2 = h0Var3.f76460d) == null)) {
                    c.k(frameLayout2);
                }
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, fileManagerFragment.getTAG(), "downloading have data, show fragment", false, 4, (Object) null);
                Fragment k02 = fileManagerFragment.getChildFragmentManager().k0("DownloadingListFragment");
                if (k02 == null) {
                    k02 = new DownloadingListFragment();
                }
                Fragment fragment = k02;
                if (fragment.isAdded()) {
                    a.C0299a.f(aVar, fileManagerFragment.getTAG(), "downloading have data, isAdded, show", false, 4, (Object) null);
                    fileManagerFragment.getChildFragmentManager().p().y(fragment).l();
                } else {
                    a.C0299a.f(aVar, fileManagerFragment.getTAG(), "downloading have data, add", false, 4, (Object) null);
                    fileManagerFragment.getChildFragmentManager().p().c(R$id.flDownloadingContainer, fragment, "DownloadingListFragment").l();
                }
            } else {
                a.C0299a.f(lg.a.f27369a, fileManagerFragment.getTAG(), "downloading have data, fragment is shown", false, 4, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    private final void c1(int i11, int i12) {
        String str;
        Object obj;
        a.C0299a.z(lg.a.f27369a, getTAG(), "updateTabTitle - position:" + i11 + ",count:" + i12, false, 4, (Object) null);
        if (i11 < i0().size()) {
            Object obj2 = i0().get(i11);
            if (i12 > 0) {
                str = " " + i12;
            } else {
                str = "";
            }
            String str2 = obj2 + str;
            ORCommonNavigator g02 = g0();
            FileManagerTabTitleView fileManagerTabTitleView = null;
            if (g02 != null) {
                obj = g02.getPagerTitleView(i11);
            } else {
                obj = null;
            }
            if (obj instanceof FileManagerTabTitleView) {
                fileManagerTabTitleView = (FileManagerTabTitleView) obj;
            }
            if (fileManagerTabTitleView != null) {
                fileManagerTabTitleView.setTitle(str2, i12, i11);
            }
        }
    }

    private final void initAd() {
        Fragment k02 = getChildFragmentManager().k0("TopCardAdFragment");
        this.f2188n = k02;
        if (k02 == null) {
            this.f2188n = new TopCardAdFragment();
        }
        Fragment fragment = this.f2188n;
        if (fragment != null) {
            m mVar = m.f50102a;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            m.b(mVar, childFragmentManager, R$id.flTopCardAd, fragment, false, (String) null, 24, (Object) null);
        }
        Fragment k03 = getChildFragmentManager().k0("AppDownloadAdFragment");
        this.f2189o = k03;
        if (k03 == null) {
            this.f2189o = new AppDownloadAdFragment();
        }
        Fragment fragment2 = this.f2189o;
        if (fragment2 != null) {
            m mVar2 = m.f50102a;
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.g(childFragmentManager2, "getChildFragmentManager(...)");
            m.b(mVar2, childFragmentManager2, R$id.flAppDownloadAd, fragment2, false, (String) null, 24, (Object) null);
        }
    }

    private final void initViewModel() {
        j0().O().j(this, new b(new c6(this)));
        P0().i().j(this, new b(new d6(this)));
        Q0().j().j(this, new b(new e6(this)));
        j0().Q().j(this, new b(new f6(this)));
        L0();
        O0();
    }

    /* renamed from: R0 */
    public h0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h0 c11 = h0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void b1() {
        AppCompatTextView appCompatTextView;
        long a11 = w.a();
        if (a11 > 0) {
            String a12 = oh.b.a(a11, 1);
            h0 h0Var = (h0) getMViewBinding();
            if (h0Var != null && (appCompatTextView = h0Var.f76463g) != null) {
                appCompatTextView.setText(a12);
            }
        }
    }

    public Fragment d0(int i11) {
        Fragment a11;
        if (i11 == 0) {
            a11 = DownloadedListFragment.f71110k.a();
            this.f2192r.put(Integer.valueOf(i11), a11);
        } else if (i11 == 1) {
            a11 = LocalFileListFragment.f71141o.a();
            this.f2192r.put(Integer.valueOf(i11), a11);
        } else if (i11 != 2) {
            return DownloadedListFragment.f71110k.a();
        } else {
            a11 = TransferReceivedFragment.f71166l.a();
            this.f2192r.put(Integer.valueOf(i11), a11);
        }
        return a11;
    }

    public List f0() {
        return (List) j0().K().f();
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        b1();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new FileManagerFragment$initData$1(this, (Continuation<? super FileManagerFragment$initData$1>) null), 3, (Object) null);
        DownloadSDCardUtil.f2278a.b();
        initViewModel();
        S0();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        initAd();
    }

    public void lazyLoadData() {
    }

    public void logPause() {
        super.logPause();
        if (this.f2193s != 0) {
            com.transsion.baselib.report.e.f1667a.n("downloadpage", Long.valueOf(SystemClock.elapsedRealtime() - this.f2193s), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.f2193s = SystemClock.elapsedRealtime();
    }

    public void onCreate(Bundle bundle) {
        int i11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("extra_page_index");
        } else {
            i11 = 0;
        }
        y0(i11);
        if (p.f71502a.a(Utils.a()).i()) {
            y0(0);
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.E(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.t(this);
        }
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [androidx.fragment.app.Fragment] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onHiddenChanged(boolean r3) {
        /*
            r2 = this;
            super.onHiddenChanged(r3)
            if (r3 != 0) goto L_0x0026
            androidx.fragment.app.Fragment r3 = r2.f2188n
            boolean r0 = r3 instanceof com.transsnet.downloader.fragment.ad.TopCardAdFragment
            r1 = 0
            if (r0 == 0) goto L_0x000f
            com.transsnet.downloader.fragment.ad.TopCardAdFragment r3 = (com.transsnet.downloader.fragment.ad.TopCardAdFragment) r3
            goto L_0x0010
        L_0x000f:
            r3 = r1
        L_0x0010:
            if (r3 == 0) goto L_0x0015
            r3.k0()
        L_0x0015:
            androidx.fragment.app.Fragment r3 = r2.f2189o
            boolean r0 = r3 instanceof com.transsnet.downloader.fragment.ad.AppDownloadAdFragment
            if (r0 == 0) goto L_0x001e
            r1 = r3
            com.transsnet.downloader.fragment.ad.AppDownloadAdFragment r1 = (com.transsnet.downloader.fragment.ad.AppDownloadAdFragment) r1
        L_0x001e:
            if (r1 == 0) goto L_0x0023
            r1.o0()
        L_0x0023:
            r2.L0()
        L_0x0026:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.FileManagerFragment.onHiddenChanged(boolean):void");
    }

    public void onMemberStateChange() {
        boolean z10;
        UserInfo userInfo;
        int i11;
        Class<IMemberApi> cls = IMemberApi.class;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(cls, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.g();
        } else {
            z10 = false;
        }
        a.C0299a.f(lg.a.f27369a, "co_mem", "下载管理页面收到回调 --> skipShowAd = " + z10, false, 4, (Object) null);
        oy.c cVar = new oy.c();
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi != null) {
            userInfo = iLoginApi.i();
        } else {
            userInfo = null;
        }
        if (userInfo == null || userInfo.getUserType() != 0) {
            IMemberApi iMemberApi2 = (IMemberApi) TheRouter.d(cls, new Object[0]);
            if (iMemberApi2 != null) {
                i11 = iMemberApi2.D();
            } else {
                i11 = 1;
            }
            cVar.m(i11);
        } else {
            cVar.m(1);
        }
        p.a aVar = p.f71502a;
        p.a.b(aVar, (Context) null, 1, (Object) null).r(cVar);
        p.a.b(aVar, (Context) null, 1, (Object) null).w();
    }

    public void onPause() {
        super.onPause();
        k.l((String) null, this, (String) null, 5, (Object) null);
    }

    public void onResume() {
        super.onResume();
        boolean isVisible = isVisible();
        k.p((String) null, this, "visible=" + isVisible, 1, (Object) null);
    }

    public void onStart() {
        super.onStart();
        if (isVisible()) {
            if (this.f2185k) {
                this.f2185k = false;
            } else {
                L0();
            }
        }
    }

    public MagicIndicator r0() {
        h0 h0Var = (h0) getMViewBinding();
        if (h0Var != null) {
            return h0Var.f76462f;
        }
        return null;
    }

    public void s0(int i11) {
    }

    public void t0(int i11) {
        this.f2191q = (DownloadListBaseFragment) this.f2192r.get(Integer.valueOf(i11));
    }

    public void u0(List list) {
        j0().K().q(list);
    }

    public ViewPager2 z0() {
        h0 h0Var = (h0) getMViewBinding();
        if (h0Var != null) {
            return h0Var.f76464h;
        }
        return null;
    }
}
