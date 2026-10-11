/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import ak.m;
import android.app.Application;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.memberapi.IMemberApi;
import com.transsion.transfer.impl.entity.FileData;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.fragment.DownloadListBaseFragment;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.fragment.DownloadedListFragment;
import com.transsnet.downloader.fragment.DownloadingListFragment;
import com.transsnet.downloader.fragment.FileManagerFragment$a;
import com.transsnet.downloader.fragment.FileManagerFragment$b;
import com.transsnet.downloader.fragment.FileManagerFragment$initData$1;
import com.transsnet.downloader.fragment.FileManagerFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.fragment.FileManagerFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.LocalFileListFragment;
import com.transsnet.downloader.fragment.TransferReceivedFragment;
import com.transsnet.downloader.fragment.ad.AppDownloadAdFragment;
import com.transsnet.downloader.fragment.ad.TopCardAdFragment;
import com.transsnet.downloader.fragment.c6;
import com.transsnet.downloader.fragment.d6;
import com.transsnet.downloader.fragment.e6;
import com.transsnet.downloader.fragment.f6;
import com.transsnet.downloader.fragment.g6;
import com.transsnet.downloader.fragment.h6;
import com.transsnet.downloader.fragment.i6;
import com.transsnet.downloader.fragment.j6;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import com.transsnet.downloader.widget.FileManagerTabTitleView;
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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import oh.b;
import py.h0;
import zm.e;

public final class FileManagerFragment
extends DownloadTabBaseFragment
implements e {
    public static final FileManagerFragment$a t;
    private boolean k = true;
    private final Lazy l;
    private final Lazy m;
    private Fragment n;
    private Fragment o;
    private final Lazy p;
    private DownloadListBaseFragment q;
    private final Map r;
    private long s;

    static {
        FileManagerFragment$a fileManagerFragment$a;
        t = fileManagerFragment$a = new FileManagerFragment$a(null);
    }

    public FileManagerFragment() {
        LinkedHashMap linkedHashMap = Reflection.b(TransferReceivedViewModel.class);
        Lambda lambda = new FileManagerFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new FileManagerFragment$special$$inlined$activityViewModels$default$2(this);
        linkedHashMap = FragmentViewModelLazyKt.a(this, (KClass)((Object)linkedHashMap), lambda, lambda2);
        this.l = linkedHashMap;
        linkedHashMap = Reflection.b(LocalFileViewModel.class);
        super(this);
        super(this);
        linkedHashMap = FragmentViewModelLazyKt.a(this, (KClass)((Object)linkedHashMap), lambda, lambda2);
        this.m = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.p = linkedHashMap;
        this.r = linkedHashMap = new LinkedHashMap();
    }

    public static /* synthetic */ g A0() {
        return FileManagerFragment.K0();
    }

    public static /* synthetic */ Unit B0(FileManagerFragment fileManagerFragment, AddToDownloadEvent addToDownloadEvent) {
        return FileManagerFragment.U0(fileManagerFragment, addToDownloadEvent);
    }

    public static /* synthetic */ Unit C0(FileManagerFragment fileManagerFragment, List list2) {
        return FileManagerFragment.Y0(fileManagerFragment, list2);
    }

    public static /* synthetic */ Unit D0(FileManagerFragment fileManagerFragment, List list2) {
        return FileManagerFragment.a1(fileManagerFragment, list2);
    }

    public static /* synthetic */ Unit E0(FileManagerFragment fileManagerFragment, jv.e e9) {
        return FileManagerFragment.V0(fileManagerFragment, e9);
    }

    public static /* synthetic */ Unit F0(FileManagerFragment fileManagerFragment, List list2) {
        return FileManagerFragment.Z0(fileManagerFragment, list2);
    }

    public static /* synthetic */ Unit G0(FileManagerFragment fileManagerFragment, List list2) {
        return FileManagerFragment.X0(fileManagerFragment, list2);
    }

    public static /* synthetic */ Unit H0(FileManagerFragment fileManagerFragment) {
        return FileManagerFragment.W0(fileManagerFragment);
    }

    public static /* synthetic */ Unit I0(FileManagerFragment fileManagerFragment, DownloadRefreshEvent downloadRefreshEvent) {
        return FileManagerFragment.T0(fileManagerFragment, downloadRefreshEvent);
    }

    public static final /* synthetic */ g J0(FileManagerFragment fileManagerFragment) {
        return fileManagerFragment.M0();
    }

    private static final g K0() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final void L0() {
        this.j0().H();
        TransferReceivedViewModel.i(this.Q0(), false, 1, null);
    }

    private final g M0() {
        return (g)this.p.getValue();
    }

    private final void N0() {
        this.j0().P();
    }

    private final void O0() {
        LocalFileViewModel.k(this.P0(), false, 1, null);
    }

    private final LocalFileViewModel P0() {
        return (LocalFileViewModel)this.m.getValue();
    }

    private final TransferReceivedViewModel Q0() {
        return (TransferReceivedViewModel)this.l.getValue();
    }

    private final void S0() {
        Function1 function1 = new g6(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = DownloadRefreshEvent.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new h6(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new i6(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = jv.e.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    private static final Unit T0(FileManagerFragment object, DownloadRefreshEvent object2) {
        int n8;
        String string2 = "value";
        Intrinsics.h(object2, string2);
        object2 = ((DownloadRefreshEvent)object2).getResourceId();
        if (object2 == null || (n8 = object2.length()) == 0) {
            object = ((DownloadTabBaseFragment)object).j0();
            ((DownloadViewModel)object).H();
        }
        return Unit.a;
    }

    private static final Unit U0(FileManagerFragment fileManagerFragment, AddToDownloadEvent addToDownloadEvent) {
        boolean bl;
        int n8;
        Intrinsics.h(addToDownloadEvent, "value");
        Object object = (h0)fileManagerFragment.getMViewBinding();
        if (object != null && (object = ((h0)object).d) != null && (n8 = ((View)object).getVisibility()) != 0 && (n8 = (int)(fileManagerFragment.isVisible() ? 1 : 0)) != 0 && (bl = addToDownloadEvent.getAdd())) {
            fileManagerFragment.N0();
        }
        return Unit.a;
    }

    private static final Unit V0(FileManagerFragment fileManagerFragment, jv.e object) {
        Intrinsics.h(object, "value");
        a.a.c("Transfer_d", "TransferFinishEvent\uff0c \u6709\u4f20\u8f93\u5b8c\u6210\uff0c\u5237\u65b0\u9875\u9762", true);
        DownloadViewModel downloadViewModel = fileManagerFragment.j0();
        object = ((jv.e)object).a();
        j6 j62 = new j6(fileManagerFragment);
        downloadViewModel.r0((FileData)object, j62);
        return Unit.a;
    }

    private static final Unit W0(FileManagerFragment object) {
        TransferReceivedViewModel.i(((FileManagerFragment)object).Q0(), false, 1, null);
        object = ((DownloadTabBaseFragment)object).j0().d0();
        Boolean bl = Boolean.TRUE;
        ((b0)object).q(bl);
        return Unit.a;
    }

    private static final Unit X0(FileManagerFragment fileManagerFragment, List list2) {
        int n8;
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            list2 = null;
        }
        fileManagerFragment.c1(0, n8);
        return Unit.a;
    }

    private static final Unit Y0(FileManagerFragment fileManagerFragment, List list2) {
        int n8;
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            list2 = null;
        }
        fileManagerFragment.c1(1, n8);
        return Unit.a;
    }

    private static final Unit Z0(FileManagerFragment fileManagerFragment, List list2) {
        int n8;
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            list2 = null;
        }
        fileManagerFragment.c1(2, n8);
        return Unit.a;
    }

    private static final Unit a1(FileManagerFragment object, List object2) {
        int n8;
        if ((object2 = (Collection)object2) != null && (n8 = object2.isEmpty()) == 0) {
            object2 = (h0)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((h0)object2).d) != null && (n8 = ((View)object2).getVisibility()) == 0) {
                a$a a$a = a.a;
                String string2 = ((DownloadTabBaseFragment)object).getTAG();
                int n9 = 4;
                String string3 = "downloading have data, fragment is shown";
                a$a.f(a$a, string2, string3, false, n9, null);
            } else {
                object2 = (h0)((BaseFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((h0)object2).d) != null) {
                    c.k((View)object2);
                }
                object2 = a.a;
                String string4 = ((DownloadTabBaseFragment)object).getTAG();
                int n10 = 4;
                String string5 = "downloading have data, show fragment";
                Object object3 = object2;
                a$a.f((a$a)object2, string4, string5, false, n10, null);
                object3 = ((Fragment)object).getChildFragmentManager();
                String string6 = "DownloadingListFragment";
                object3 = ((FragmentManager)object3).k0(string6);
                if (object3 == null) {
                    object3 = new DownloadingListFragment();
                }
                Object object4 = object3;
                boolean bl = ((Fragment)object3).isAdded();
                if (bl) {
                    string4 = ((DownloadTabBaseFragment)object).getTAG();
                    n10 = 4;
                    string5 = "downloading have data, isAdded, show";
                    object3 = object2;
                    a$a.f((a$a)object2, string4, string5, false, n10, null);
                    object = ((Fragment)object).getChildFragmentManager().p().y((Fragment)object4);
                    ((w)object).l();
                } else {
                    string4 = ((DownloadTabBaseFragment)object).getTAG();
                    n10 = 4;
                    string5 = "downloading have data, add";
                    object3 = object2;
                    a$a.f((a$a)object2, string4, string5, false, n10, null);
                    object = ((Fragment)object).getChildFragmentManager().p();
                    n8 = R$id.flDownloadingContainer;
                    object = ((w)object).c(n8, (Fragment)object4, string6);
                    ((w)object).l();
                }
            }
        } else {
            a$a a$a = a.a;
            String string7 = ((DownloadTabBaseFragment)object).getTAG();
            int n11 = 4;
            String string8 = "downloading null- hide fragment";
            a$a.z(a$a, string7, string8, false, n11, null);
            object = (h0)((BaseFragment)object).getMViewBinding();
            if (object != null && (object = ((h0)object).d) != null) {
                c.g((View)object);
            }
        }
        return Unit.a;
    }

    private final void c1(int n8, int n9) {
        Object object = a.a;
        Object object2 = this.getTAG();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("updateTabTitle - position:");
        ((StringBuilder)object3).append(n8);
        ((StringBuilder)object3).append(",count:");
        ((StringBuilder)object3).append(n9);
        object3 = ((StringBuilder)object3).toString();
        int n10 = 4;
        boolean bl = false;
        a$a.z((a$a)object, (String)object2, (String)object3, false, n10, null);
        object = this.i0();
        int n11 = object.size();
        if (n8 >= n11) {
            return;
        }
        object = this.i0().get(n8);
        if (n9 > 0) {
            object2 = new StringBuilder();
            object3 = " ";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(n9);
            object2 = ((StringBuilder)object2).toString();
        } else {
            object2 = "";
        }
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(object);
        ((StringBuilder)object3).append((String)object2);
        object = ((StringBuilder)object3).toString();
        object2 = this.g0();
        object3 = null;
        object2 = object2 != null ? ((ORCommonNavigator)object2).getPagerTitleView(n8) : null;
        bl = object2 instanceof FileManagerTabTitleView;
        if (bl) {
            object3 = object2;
            object3 = (FileManagerTabTitleView)object2;
        }
        if (object3 != null) {
            ((FileManagerTabTitleView)object3).setTitle((String)object, n9, n8);
        }
    }

    private final void initAd() {
        Fragment fragment;
        int n8;
        int n9;
        Object object;
        Object object2 = this.getChildFragmentManager();
        Object object3 = "TopCardAdFragment";
        this.n = object2 = ((FragmentManager)object2).k0((String)object3);
        if (object2 == null) {
            this.n = object2 = new TopCardAdFragment();
        }
        Fragment fragment2 = this.n;
        object2 = "getChildFragmentManager(...)";
        if (fragment2 != null) {
            object3 = ak.m.a;
            object = this.getChildFragmentManager();
            Intrinsics.g(object, (String)object2);
            int n10 = R$id.flTopCardAd;
            n9 = 24;
            n8 = 0;
            fragment = null;
            ak.m.b((m)object3, (FragmentManager)object, n10, fragment2, false, null, n9, null);
        }
        object3 = this.getChildFragmentManager();
        object = "AppDownloadAdFragment";
        this.o = object3 = ((FragmentManager)object3).k0((String)object);
        if (object3 == null) {
            this.o = object3 = new AppDownloadAdFragment();
        }
        if ((fragment = this.o) != null) {
            object = ak.m.a;
            FragmentManager fragmentManager = this.getChildFragmentManager();
            Intrinsics.g(fragmentManager, (String)object2);
            int n11 = R$id.flAppDownloadAd;
            n8 = 24;
            n9 = 0;
            ak.m.b((m)object, fragmentManager, n11, fragment, false, null, n8, null);
        }
    }

    private final void initViewModel() {
        b0 b02 = this.j0().O();
        Function1 function1 = new c6(this);
        FileManagerFragment$b fileManagerFragment$b = new FileManagerFragment$b(function1);
        b02.j(this, fileManagerFragment$b);
        b02 = this.P0().i();
        function1 = new d6(this);
        fileManagerFragment$b = new FileManagerFragment$b(function1);
        b02.j(this, fileManagerFragment$b);
        b02 = this.Q0().j();
        function1 = new e6(this);
        fileManagerFragment$b = new FileManagerFragment$b(function1);
        b02.j(this, fileManagerFragment$b);
        b02 = this.j0().Q();
        function1 = new f6(this);
        fileManagerFragment$b = new FileManagerFragment$b(function1);
        b02.j(this, fileManagerFragment$b);
        this.L0();
        this.O0();
    }

    public h0 R0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = h0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void b1() {
        long l8;
        long l9 = com.blankj.utilcode.util.w.a();
        long l10 = l9 - (l8 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l11 = 1;
            String string2 = b.a(l9, (int)l11);
            Object object = (h0)this.getMViewBinding();
            if (object != null && (object = ((h0)object).g) != null) {
                ((TextView)object).setText(string2);
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public Fragment d0(int n8) {
        void var4_5;
        Object object;
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    return DownloadedListFragment.k.a();
                }
                TransferReceivedFragment transferReceivedFragment = TransferReceivedFragment.l.a();
                object = n8;
                Map map2 = this.r;
                map2.put(object, transferReceivedFragment);
                return var4_5;
            }
            LocalFileListFragment localFileListFragment = LocalFileListFragment.o.a();
            object = n8;
            Map map3 = this.r;
            map3.put(object, localFileListFragment);
            return var4_5;
        }
        DownloadedListFragment downloadedListFragment = DownloadedListFragment.k.a();
        object = n8;
        Map map4 = this.r;
        map4.put(object, downloadedListFragment);
        return var4_5;
    }

    public List f0() {
        return (List)this.j0().K().f();
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.initData(view, bundle);
        this.b1();
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        FileManagerFragment$initData$1 fileManagerFragment$initData$1 = new FileManagerFragment$initData$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, fileManagerFragment$initData$1, 3, null);
        DownloadSDCardUtil.a.b();
        this.initViewModel();
        this.S0();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.initView(view, bundle);
        this.initAd();
    }

    public void lazyLoadData() {
    }

    public void logPause() {
        super.logPause();
        long l8 = this.s;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.s;
            com.transsion.baselib.report.e e9 = com.transsion.baselib.report.e.a;
            Long l11 = l8 -= l9;
            Context context = this.getContext();
            String string2 = "downloadpage";
            e9.n(string2, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.s = l8 = SystemClock.elapsedRealtime();
    }

    public void onCreate(Bundle object) {
        int n8;
        Object object2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object[] objectArray = null;
        if (object != null) {
            object2 = "extra_page_index";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.y0(n8);
        object = com.transsnet.downloader.manager.p.a;
        object2 = Utils.a();
        object = ((p$a)object).a((Context)object2);
        n8 = object.i() ? 1 : 0;
        if (n8 != 0) {
            this.y0(0);
        }
        if ((object = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray = new Object[0])) != null) {
            object.E(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object = (IMemberApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.t(this);
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            Fragment fragment = this.n;
            boolean bl2 = fragment instanceof TopCardAdFragment;
            Fragment fragment2 = null;
            if (bl2) {
                fragment = (TopCardAdFragment)fragment;
            } else {
                bl = false;
                fragment = null;
            }
            if (fragment != null) {
                ((TopCardAdFragment)fragment).k0();
            }
            if (bl2 = (fragment = this.o) instanceof AppDownloadAdFragment) {
                fragment2 = fragment;
                fragment2 = (AppDownloadAdFragment)fragment;
            }
            if (fragment2 != null) {
                ((AppDownloadAdFragment)fragment2).o0();
            }
            this.L0();
        }
    }

    public void onMemberStateChange() {
        int n8;
        boolean bl;
        int n9 = 0;
        Object object = null;
        Object object2 = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object2 = (IMemberApi)TheRouter.d(clazz, (Object[])object2)) != null) {
            bl = object2.g();
        } else {
            bl = false;
            object2 = null;
        }
        Object object3 = a.a;
        Object[] objectArray = new StringBuilder();
        objectArray.append("\u4e0b\u8f7d\u7ba1\u7406\u9875\u9762\u6536\u5230\u56de\u8c03 --> skipShowAd = ");
        objectArray.append(bl);
        String string2 = objectArray.toString();
        int n10 = 4;
        a$a.f((a$a)object3, "co_mem", string2, false, n10, null);
        object2 = new oy.c();
        objectArray = new Object[]{};
        object3 = (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
        objectArray = null;
        if (object3 != null) {
            object3 = object3.i();
        } else {
            n8 = 0;
            object3 = null;
        }
        int n11 = 1;
        if (object3 != null && (n8 = ((UserInfo)object3).getUserType()) == 0) {
            ((oy.c)object2).m(n11);
        } else {
            object = new Object[]{};
            n9 = (object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null ? object.D() : n11;
            ((oy.c)object2).m(n9);
        }
        object = com.transsnet.downloader.manager.p.a;
        p$a.b((p$a)object, null, n11, null).r((oy.c)object2);
        p$a.b((p$a)object, null, n11, null).w();
    }

    public void onPause() {
        super.onPause();
        com.transsion.baseui.activity.k.l(null, this, null, 5, null);
    }

    public void onResume() {
        super.onResume();
        boolean bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("visible=");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        com.transsion.baseui.activity.k.p(null, this, string2, 1, null);
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.isVisible();
        if (!bl) {
            return;
        }
        bl = this.k;
        if (bl) {
            bl = false;
            this.k = false;
        } else {
            this.L0();
        }
    }

    public MagicIndicator r0() {
        Object object = (h0)this.getMViewBinding();
        object = object != null ? ((h0)object).f : null;
        return object;
    }

    public void s0(int n8) {
    }

    public void t0(int n8) {
        Map map2 = this.r;
        Object object = n8;
        this.q = object = (DownloadListBaseFragment)map2.get(object);
    }

    public void u0(List list2) {
        this.j0().K().q(list2);
    }

    public ViewPager2 z0() {
        Object object = (h0)this.getMViewBinding();
        object = object != null ? ((h0)object).h : null;
        return object;
    }
}

