/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadConfirmDialog$a;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog$a;
import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment$a;
import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment$onItemClick$2;
import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.LocalFileBaseFragment;
import com.transsnet.downloader.fragment.LocalFileFragment;
import com.transsnet.downloader.fragment.LocalFileSingleTabFragment;
import com.transsnet.downloader.fragment.a;
import com.transsnet.downloader.fragment.b;
import com.transsnet.downloader.fragment.c;
import com.transsnet.downloader.fragment.d;
import com.transsnet.downloader.fragment.e;
import com.transsnet.downloader.fragment.f;
import com.transsnet.downloader.fragment.g;
import com.transsnet.downloader.fragment.h;
import com.transsnet.downloader.fragment.i;
import com.transsnet.downloader.fragment.j;
import com.transsnet.downloader.fragment.k;
import com.transsnet.downloader.fragment.l;
import com.transsnet.downloader.fragment.m;
import com.transsnet.downloader.fragment.n;
import com.transsnet.downloader.fragment.o;
import com.transsnet.downloader.fragment.p;
import com.transsnet.downloader.fragment.q;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import py.s;
import uh.b$a;

public class AllHistoricalPlayRecordFragment
extends PageStatusFragment {
    private com.transsnet.downloader.adapter.a a;
    private final Lazy b;
    private final Lazy c;
    private boolean d;
    private boolean e;
    private final Lazy f;
    private final Lazy g;
    private BiddingListManager h;

    public AllHistoricalPlayRecordFragment() {
        boolean bl;
        Object object = Reflection.b(HistoricalPlayRecordViewModel.class);
        Lambda lambda = new AllHistoricalPlayRecordFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new AllHistoricalPlayRecordFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(DownloadViewModel.class);
        super(this);
        super(this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.d = bl = true;
        this.e = bl;
        object = new o();
        this.f = object = LazyKt.b((Function0)object);
        object = new p();
        this.g = object = LazyKt.b((Function0)object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void A0() {
        Throwable throwable2;
        block7: {
            Object object;
            block6: {
                try {
                    object = Result.Companion;
                    object = this.a;
                    if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) break block6;
                    object.clear();
                }
                catch (Throwable throwable2) {
                    break block7;
                }
            }
            object = this.a;
            int n8 = 0;
            Object object2 = null;
            if (object != null) {
                ((BaseQuickAdapter)object).n1(null);
            }
            int n9 = 0;
            object = null;
            this.e1(false);
            Context context = this.getActivity();
            if (context != null) {
                com.transsnet.downloader.adapter.a a9 = this.a;
                if (a9 != null) {
                    object = this.getEmptyView(false);
                    a9.Y0((View)object);
                }
                n9 = -1;
                ((Activity)context).setResult(n9);
                object = uh.b.a;
                context = this.getContext();
                if (context != null) {
                    n8 = R$string.download_watch_history_cleared;
                    object2 = context.getString(n8);
                }
                ((b$a)object).e((CharSequence)object2);
                object2 = Unit.a;
            }
            Result.constructor-impl(object2);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    private final void B0(String object) {
        int n8;
        int n9;
        Object object2 = this.getActivity();
        if (object2 != null && (object2 = this.getActivity()) != null) {
            n9 = -1;
            ((Activity)object2).setResult(n9);
        }
        object2 = uh.b.a;
        Object object3 = this.getContext();
        int n10 = 0;
        if (object3 != null) {
            n8 = R$string.download_delete_success;
            object3 = ((Context)object3).getString(n8);
        } else {
            n9 = 0;
            object3 = null;
        }
        ((b$a)object2).e((CharSequence)object3);
        object2 = this.a;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            n9 = 0;
            object3 = null;
            n8 = 0;
            Object object4 = null;
            n10 = 0;
            while (bl = object2.hasNext()) {
                String string2;
                boolean bl2;
                Object object5 = object2.next();
                int n11 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                if (bl2 = TextUtils.equals(string2 = ((HistoricalPlayRecordMultipleEntity)(object5 = (HistoricalPlayRecordMultipleEntity)object5)).getTitle(), (CharSequence)object)) {
                    ++n9;
                    n8 = n10;
                    object4 = object5;
                }
                n10 = n11;
            }
            int n12 = 1;
            if (n9 == n12) {
                object = this.a;
                if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                    object = TypeIntrinsics.a((Collection)object);
                    object.remove(object4);
                }
                if ((object = this.a) != null) {
                    ((RecyclerView$Adapter)object).notifyItemRemoved(n8);
                }
            }
        }
    }

    private final void C0(int n8) {
        int n9;
        Object object;
        int n10;
        Object object2 = this.a;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n10 = object2.size();
        } else {
            n10 = 0;
            object2 = null;
        }
        if (n8 >= n10) {
            return;
        }
        object2 = this.a;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (object2 = (HistoricalPlayRecordMultipleEntity)object2.get(n8)) != null) {
            object2 = ((HistoricalPlayRecordMultipleEntity)object2).getTitle();
        } else {
            n10 = 0;
            object2 = null;
        }
        Object object3 = this.a;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            object3 = (HistoricalPlayRecordMultipleEntity)object3.remove(n8);
        }
        if ((object3 = this.a) != null) {
            ((RecyclerView$Adapter)object3).notifyItemRemoved(n8);
        }
        if ((object = this.a) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == (n9 = 1)) {
            this.A0();
        } else {
            this.B0((String)object2);
            this.g1();
        }
    }

    private static final Unit I0(AllHistoricalPlayRecordFragment object, int n8, BiddingNativeManager object2) {
        Object object3 = "wrapperNativeManager";
        Intrinsics.h(object2, (String)object3);
        if (object2 != null) {
            int n9;
            int n10 = 6;
            int n11 = 3;
            object3 = new HistoricalPlayRecordMultipleEntity(n11, null, null, (BiddingNativeManager)object2, n10, null);
            object2 = ((AllHistoricalPlayRecordFragment)object).a;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n9 = object2.size();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n8 <= n9) {
                object = ((AllHistoricalPlayRecordFragment)object).a;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n8, object3);
                }
            } else {
                object = ((AllHistoricalPlayRecordFragment)object).a;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object3);
                }
            }
        }
        return Unit.a;
    }

    private static final void J0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, View object) {
        object = new d(allHistoricalPlayRecordFragment);
        allHistoricalPlayRecordFragment.c1(true, (Function0)object);
    }

    private static final Unit K0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        HistoricalPlayRecordViewModel historicalPlayRecordViewModel = allHistoricalPlayRecordFragment.G0();
        f f9 = new f(allHistoricalPlayRecordFragment);
        historicalPlayRecordViewModel.C(f9);
        return Unit.a;
    }

    private static final Unit L0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        allHistoricalPlayRecordFragment.A0();
        return Unit.a;
    }

    private final void M0() {
        b b9 = new b(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = my.e.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, b9);
    }

    private static final Unit N0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, my.e e9) {
        Object object = "it";
        Intrinsics.h(e9, (String)object);
        int n8 = 1;
        allHistoricalPlayRecordFragment.e = n8;
        object = allHistoricalPlayRecordFragment.G0();
        try {
            HistoricalPlayRecordViewModel.X((HistoricalPlayRecordViewModel)object, false, n8 != 0, n8, null);
            allHistoricalPlayRecordFragment.showContentView();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return Unit.a;
    }

    private static final void O0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        allHistoricalPlayRecordFragment.V0(baseQuickAdapter, view, n8);
    }

    private static final void P0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        allHistoricalPlayRecordFragment.V0(baseQuickAdapter, view, n8);
    }

    private static final void Q0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        HistoricalPlayRecordViewModel.X(allHistoricalPlayRecordFragment.G0(), false, false, 3, null);
    }

    private static final Unit R0(AllHistoricalPlayRecordFragment object, List object2) {
        int n8;
        Object object3 = (s)((PageStatusFragment)object).getMViewBinding();
        int n9 = 1;
        if (object3 != null && (object3 = ((s)object3).c) != null && (n8 = ((SwipeRefreshLayout)object3).isRefreshing()) == n9 && (object3 = (s)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((s)object3).c) != null) {
            ((SwipeRefreshLayout)object3).setRefreshing(false);
        }
        if ((n8 = ((AllHistoricalPlayRecordFragment)object).U0()) == 0) {
            return Unit.a;
        }
        ((PageStatusFragment)object).showContentView();
        object3 = ((AllHistoricalPlayRecordFragment)object).a;
        if (object3 != null) {
            boolean bl = object2.isEmpty();
            if (bl) {
                object2 = ((BaseQuickAdapter)object3).getData();
                boolean bl2 = object2.isEmpty();
                bl = false;
                if (bl2) {
                    ((BaseQuickAdapter)object3).n1(null);
                    object2 = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object3).Y0((View)object2);
                }
                object2 = ((BaseQuickAdapter)object3).h0();
                r6.f.u((r6.f)object2, false, n9, null);
            } else {
                object2 = (Collection)object2;
                ((BaseQuickAdapter)object3).n1((Collection)object2);
                object2 = ((BaseQuickAdapter)object3).h0();
                ((r6.f)object2).s();
            }
            object = ((AllHistoricalPlayRecordFragment)object).G0();
            ((HistoricalPlayRecordViewModel)object).Y();
        }
        return Unit.a;
    }

    private static final Unit S0(AllHistoricalPlayRecordFragment object, List object2) {
        int n8;
        Object object3 = (s)((PageStatusFragment)object).getMViewBinding();
        int n9 = 1;
        if (object3 != null && (object3 = ((s)object3).c) != null && (n8 = ((SwipeRefreshLayout)object3).isRefreshing()) == n9 && (object3 = (s)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((s)object3).c) != null) {
            ((SwipeRefreshLayout)object3).setRefreshing(false);
        }
        if ((n8 = ((AllHistoricalPlayRecordFragment)object).U0()) == 0) {
            return Unit.a;
        }
        ((PageStatusFragment)object).showContentView();
        object3 = ((AllHistoricalPlayRecordFragment)object).a;
        if (object3 != null) {
            boolean bl = object2.isEmpty();
            if (bl) {
                object2 = ((BaseQuickAdapter)object3).getData();
                boolean bl2 = object2.isEmpty();
                bl = false;
                Object var7_7 = null;
                if (bl2) {
                    ((AllHistoricalPlayRecordFragment)object).e1(false);
                    ((BaseQuickAdapter)object3).n1(null);
                    object2 = ((PageStatusFragment)object).getEmptyView(false);
                    ((BaseQuickAdapter)object3).Y0((View)object2);
                } else {
                    ((AllHistoricalPlayRecordFragment)object).g1();
                }
                object2 = ((BaseQuickAdapter)object3).h0();
                r6.f.u(object2, false, n9, null);
            } else {
                n9 = ((AllHistoricalPlayRecordFragment)object).e;
                if (n9 != 0) {
                    object2 = (Collection)object2;
                    ((BaseQuickAdapter)object3).n1((Collection)object2);
                    object2 = ((BaseQuickAdapter)object3).h0();
                    ((r6.f)object2).s();
                } else {
                    boolean bl3;
                    ArrayList<HistoricalPlayRecordMultipleEntity> arrayList = new ArrayList<HistoricalPlayRecordMultipleEntity>();
                    List list2 = ((BaseQuickAdapter)object3).getData();
                    Intrinsics.e(object2);
                    object2 = ((Iterable)object2).iterator();
                    while (bl3 = object2.hasNext()) {
                        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity)object2.next();
                        boolean bl4 = list2.contains(historicalPlayRecordMultipleEntity);
                        if (bl4) continue;
                        arrayList.add(historicalPlayRecordMultipleEntity);
                    }
                    ((BaseQuickAdapter)object3).q(arrayList);
                    object2 = ((BaseQuickAdapter)object3).h0();
                    ((r6.f)object2).s();
                }
                ((AllHistoricalPlayRecordFragment)object).g1();
            }
            ((AllHistoricalPlayRecordFragment)object).e = false;
            object = ((AllHistoricalPlayRecordFragment)object).G0();
            ((HistoricalPlayRecordViewModel)object).Y();
        }
        return Unit.a;
    }

    private final boolean U0() {
        boolean bl = this instanceof LocalFileFragment;
        if (!bl && !(bl = this instanceof LocalFileSingleTabFragment)) {
            return true;
        }
        return a0.a.a();
    }

    private static final Unit W0(int n8, BaseQuickAdapter object, AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        Object object2 = ((BaseQuickAdapter)object).getData();
        int n9 = object2.size();
        if (n8 >= n9) {
            return Unit.a;
        }
        object2 = allHistoricalPlayRecordFragment.G0();
        boolean bl = (object = ((BaseQuickAdapter)object).getData().get(n8)) instanceof HistoricalPlayRecordMultipleEntity;
        object = bl ? (HistoricalPlayRecordMultipleEntity)object : null;
        g g9 = new g(allHistoricalPlayRecordFragment, n8);
        ((HistoricalPlayRecordViewModel)object2).B((HistoricalPlayRecordMultipleEntity)object, g9);
        return Unit.a;
    }

    private static final Unit X0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, int n8) {
        allHistoricalPlayRecordFragment.C0(n8);
        return Unit.a;
    }

    private static final Unit Z0(AllHistoricalPlayRecordFragment object, int n8, int n9, String object2, String string2) {
        Intrinsics.h(object2, "<unused var>");
        Object object3 = "transfer_file_2_mb";
        n9 = Intrinsics.c(string2, object3) ? 1 : 0;
        if (n9 != 0) {
            object3 = ((AllHistoricalPlayRecordFragment)object).E0().J();
            int n10 = 1;
            object2 = n10;
            ((b0)object3).q(object2);
            if (n8 >= 0) {
                object = ((AllHistoricalPlayRecordFragment)object).E0().j0();
                Integer n11 = n8;
                ((b0)object).q(n11);
            }
        }
        return Unit.a;
    }

    private static final void a1(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        allHistoricalPlayRecordFragment.D0();
    }

    /*
     * WARNING - void declaration
     */
    private final void c1(boolean bl, Function0 object) {
        Context context;
        void var1_4;
        Object object2 = DownloadConfirmDialog.i;
        int n8 = R$string.cancel;
        String string2 = this.getString(n8);
        int n9 = R$string.confirm;
        String string3 = this.getString(n9);
        Context context2 = this.requireContext();
        if (bl) {
            int n10 = R$string.clear_all_history_tips;
        } else {
            int n11 = R$string.clear_history_tips;
        }
        Object object3 = context2.getString((int)var1_4);
        object3 = ((DownloadConfirmDialog$a)object2).a(string2, string3, (String)object3, null);
        object2 = new h((Function0)((Object)context));
        ((DownloadConfirmDialog)object3).s0((Function1)object2);
        context = this.getContext();
        ((BaseDialog)object3).k0(context, "confirm_Dialog");
    }

    private static final Unit d1(Function0 function0, boolean bl) {
        if (bl) {
            function0.invoke();
        }
        return Unit.a;
    }

    private final void e1(boolean n8) {
        Object object = (s)this.getMViewBinding();
        if (object != null && (object = ((s)object).d) != null && (object = ((TitleLayout)object).getRightImageView()) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    private static final UGCVideoDetailPlayDao f1() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    private final void g1() {
        boolean bl;
        Object object = this.a;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        boolean bl2 = true;
        if (object != null && !(bl = object.isEmpty())) {
            bl = false;
            object = null;
        } else {
            bl = bl2;
        }
        this.e1(bl ^= bl2);
    }

    private static final VideoDetailPlayDao h1() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    private final void initAd() {
        BiddingListManager biddingListManager = new BiddingListManager();
        Object object = (s)this.getMViewBinding();
        object = object != null ? ((s)object).b : null;
        biddingListManager.F((RecyclerView)object);
        object = v.a(this);
        biddingListManager.A((n0)object);
        biddingListManager.G("ALLHistoricalPlayRecordScene");
        object = new q(this);
        biddingListManager.z((Function2)object);
        this.h = biddingListManager;
    }

    public static /* synthetic */ void j0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, View view) {
        AllHistoricalPlayRecordFragment.J0(allHistoricalPlayRecordFragment, view);
    }

    public static /* synthetic */ Unit k0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, int n8, int n9, String string2, String string3) {
        return AllHistoricalPlayRecordFragment.Z0(allHistoricalPlayRecordFragment, n8, n9, string2, string3);
    }

    public static /* synthetic */ Unit l0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        return AllHistoricalPlayRecordFragment.K0(allHistoricalPlayRecordFragment);
    }

    public static /* synthetic */ Unit m0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, int n8) {
        return AllHistoricalPlayRecordFragment.X0(allHistoricalPlayRecordFragment, n8);
    }

    public static /* synthetic */ void n0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        AllHistoricalPlayRecordFragment.Q0(allHistoricalPlayRecordFragment);
    }

    public static /* synthetic */ Unit o0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, List list2) {
        return AllHistoricalPlayRecordFragment.R0(allHistoricalPlayRecordFragment, list2);
    }

    public static /* synthetic */ void p0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        AllHistoricalPlayRecordFragment.O0(allHistoricalPlayRecordFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit q0(Function0 function0, boolean bl) {
        return AllHistoricalPlayRecordFragment.d1(function0, bl);
    }

    public static /* synthetic */ VideoDetailPlayDao r0() {
        return AllHistoricalPlayRecordFragment.h1();
    }

    public static /* synthetic */ Unit s0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        return AllHistoricalPlayRecordFragment.L0(allHistoricalPlayRecordFragment);
    }

    public static /* synthetic */ Unit t0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return AllHistoricalPlayRecordFragment.I0(allHistoricalPlayRecordFragment, n8, biddingNativeManager);
    }

    public static /* synthetic */ void u0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        AllHistoricalPlayRecordFragment.P0(allHistoricalPlayRecordFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit v0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, List list2) {
        return AllHistoricalPlayRecordFragment.S0(allHistoricalPlayRecordFragment, list2);
    }

    public static /* synthetic */ UGCVideoDetailPlayDao w0() {
        return AllHistoricalPlayRecordFragment.f1();
    }

    public static /* synthetic */ void x0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        AllHistoricalPlayRecordFragment.a1(allHistoricalPlayRecordFragment);
    }

    public static /* synthetic */ Unit y0(int n8, BaseQuickAdapter baseQuickAdapter, AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        return AllHistoricalPlayRecordFragment.W0(n8, baseQuickAdapter, allHistoricalPlayRecordFragment);
    }

    public static /* synthetic */ Unit z0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, my.e e9) {
        return AllHistoricalPlayRecordFragment.N0(allHistoricalPlayRecordFragment, e9);
    }

    public void D0() {
        this.G0().N();
    }

    protected final DownloadViewModel E0() {
        return (DownloadViewModel)this.c.getValue();
    }

    public final com.transsnet.downloader.adapter.a F0() {
        return this.a;
    }

    public final HistoricalPlayRecordViewModel G0() {
        return (HistoricalPlayRecordViewModel)this.b.getValue();
    }

    public s H0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = s.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public boolean T0() {
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    protected final void V0(BaseQuickAdapter object, View object2, int n8) {
        Object object3;
        int n9;
        Object object4;
        Intrinsics.h(object, "adapter");
        Intrinsics.h(object2, "view");
        Object object5 = ((BaseQuickAdapter)object).getData();
        int n10 = object5.size();
        if (n8 >= n10) {
            return;
        }
        n10 = ((View)object2).getId();
        int n11 = R$id.ivTopRightCornerPoint;
        boolean bl = false;
        if (n10 == n11) {
            object2 = new e(n8, (BaseQuickAdapter)object, this);
            this.c1(false, (Function0)object2);
            return;
        }
        int n12 = ((View)object2).getId();
        if (n12 != (n10 = R$id.historyRoot)) return;
        object = ((BaseQuickAdapter)object).getData().get(n8);
        n12 = object instanceof HistoricalPlayRecordMultipleEntity;
        n10 = 0;
        object5 = null;
        object = n12 != 0 ? (HistoricalPlayRecordMultipleEntity)object : null;
        if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null) {
            object2 = ((HistoricalPlayRecordBean)object2).getUgcVideo();
        } else {
            n12 = 0;
            object2 = null;
        }
        if (object != null && (object4 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null) {
            object4 = ((HistoricalPlayRecordBean)object4).getStreamVideo();
        } else {
            n11 = 0;
            object4 = null;
        }
        if (object2 == null && (object4 == null || (n9 = ((ak.g)(object3 = ak.g.a)).b()) == 0)) {
            Object object6;
            if (object != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object2 = ((HistoricalPlayRecordBean)object2).getStreamVideo()) != null) {
                object2 = ((VideoDetailPlayBean)object2).getDownloadFilePath();
            } else {
                n12 = 0;
                object2 = null;
            }
            object4 = a0.a;
            n9 = ((a0)object4).o((String)object2);
            int n13 = 2;
            if (object2 != null && (n12 = object2.length()) != 0 && n9 != 0 || object != null && (n12 = ((HistoricalPlayRecordMultipleEntity)object).getType()) == n13) {
                Object object7;
                int n14;
                n12 = ((HistoricalPlayRecordMultipleEntity)object).getType();
                if (n12 != n13) {
                    if ((object = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) == null || (object = ((HistoricalPlayRecordBean)object).getStreamVideo()) == null || (object = ((VideoDetailPlayBean)object).getId()) == null) {
                        object = "";
                    }
                    object2 = DownloadManagerApi.j.a();
                    FragmentActivity fragmentActivity = this.requireActivity();
                    Intrinsics.g(fragmentActivity, "requireActivity(...)");
                    object5 = this.getPageName();
                    ((DownloadManagerApi)object2).t0(fragmentActivity, (String)object, (String)object5);
                    return;
                }
                object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical();
                if (object2 != null && ((n9 = ((HistoricalPlayRecordBean)object2).getType()) == n13 || (n9 = ((HistoricalPlayRecordBean)object2).getType()) == (n14 = 6) || (n9 = ((HistoricalPlayRecordBean)object2).getType()) == (n14 = 5)) && (object3 = ((HistoricalPlayRecordBean)object2).getVideo()) != null && (n9 = ((DownloadBean)object3).getFileType()) == n13) {
                    if ((object2 = ((HistoricalPlayRecordBean)object2).getVideo()) != null) {
                        object5 = ((DownloadBean)object2).getPath();
                    }
                    if ((n12 = (int)(((a0)object4).o((String)object5) ? 1 : 0)) == 0) {
                        if ((object = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null) {
                            object2 = Boolean.TRUE;
                            ((HistoricalPlayRecordBean)object).setLocalFileDelete((Boolean)object2);
                        }
                        if ((object = this.a) == null) return;
                        ((RecyclerView$Adapter)object).notifyItemChanged(n8);
                        return;
                    }
                }
                if ((object2 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null) {
                    object2 = ((HistoricalPlayRecordBean)object2).isLocalFileDelete();
                    object7 = Boolean.TRUE;
                    bl = Intrinsics.c(object2, object7);
                }
                if (bl) {
                    object = uh.b.a;
                    n12 = R$string.download_no_local_file_tips;
                    object2 = this.getString(n12);
                    ((b$a)object).e((CharSequence)object2);
                    return;
                }
                object2 = this.G0();
                object7 = this.requireActivity();
                object5 = this.getPageName();
                ((HistoricalPlayRecordViewModel)object2).c0((HistoricalPlayRecordMultipleEntity)object, (FragmentActivity)object7, (String)object5);
                return;
            }
            object2 = TheRouter.c("/movie/detail");
            if (object != null && (object6 = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object6 = ((HistoricalPlayRecordBean)object6).getStreamVideo()) != null && (object6 = ((VideoDetailPlayBean)object6).getSubjectType()) != null) {
                n8 = (Integer)object6;
            } else {
                object6 = SubjectType.MOVIE;
                n8 = ((SubjectType)((Object)object6)).getValue();
            }
            object4 = "subject_type";
            object2 = ((Navigator)object2).F((String)object4, n8);
            object = object != null && (object = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null && (object = ((HistoricalPlayRecordBean)object).getStreamVideo()) != null ? ((VideoDetailPlayBean)object).getSubjectId() : null;
            object = ((Navigator)object2).K("id", (String)object);
            object2 = this.getClass().getSimpleName();
            object = ((Navigator)object).K("module_name", (String)object2);
            object2 = this.requireContext();
            Navigator.x((Navigator)object, (Context)object2, null, n13, null);
            return;
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        AllHistoricalPlayRecordFragment$onItemClick$2 allHistoricalPlayRecordFragment$onItemClick$2 = new AllHistoricalPlayRecordFragment$onItemClick$2((UGCVideoDetailPlayBean)object2, (VideoDetailPlayBean)object4, null);
        int n15 = 3;
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, allHistoricalPlayRecordFragment$onItemClick$2, n15, null);
    }

    public void Y0(HistoricalPlayRecordMultipleEntity object, int n8, int n9) {
        object = DownloadMoreDialog.h;
        Object[] objectArray = Utils.a();
        int n10 = R$string.download_transfer_tips;
        objectArray = objectArray.getString(n10);
        Object object2 = new Pair(objectArray, "transfer_file_2_mb");
        objectArray = new Pair[]{object2};
        object2 = CollectionsKt.q(objectArray);
        object = ((DownloadMoreDialog$a)object).a((List)object2);
        object2 = new c(this, n9);
        ((DownloadMoreDialog)object).t0((Function3)object2);
        ((BaseDialog)object).l0(this, "DownloadMoreDialog");
    }

    public final void b1(com.transsnet.downloader.adapter.a a9) {
        this.a = a9;
    }

    public String getEmptyDescText() {
        int n8 = R$string.download_no_historical_tips;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public String getPageName() {
        return "all_historical_page";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (s)this.getMViewBinding();
        if (object != null && (object = ((s)object).d) != null) {
            int n8 = R$mipmap.ic_history_clear;
            ((TitleLayout)object).setRightView(n8);
            object = ((TitleLayout)object).getRightImageView();
            if (object != null) {
                n8 = 0;
                this.e1(false);
                i i8 = new i(this);
                ((View)object).setOnClickListener(i8);
            }
        }
    }

    public void initViewData() {
        Object object = (s)this.getMViewBinding();
        if (object != null && (object = ((s)object).b) != null) {
            Object object2 = this.requireContext();
            Object object3 = new NpaLinearLayoutManager((Context)object2);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            int n8 = this.T0();
            object3 = new com.transsnet.downloader.adapter.a(n8 != 0);
            object2 = new l(this);
            ((BaseQuickAdapter)object3).w1((p6.d)object2);
            n8 = R$id.ivTopRightCornerPoint;
            object2 = new int[]{n8};
            ((BaseQuickAdapter)object3).l((int[])object2);
            object2 = new m(this);
            ((BaseQuickAdapter)object3).s1((p6.b)object2);
            n8 = this instanceof LocalFileFragment;
            if (n8 == 0) {
                object2 = ((BaseQuickAdapter)object3).h0();
                n n9 = new n(this);
                ((r6.f)object2).D(n9);
            }
            this.a = object3;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        }
        this.initAd();
    }

    public void initViewModel() {
        boolean bl = this instanceof LocalFileBaseFragment;
        if (bl) {
            b0 b02 = this.G0().J();
            j j8 = new j(this);
            AllHistoricalPlayRecordFragment$a allHistoricalPlayRecordFragment$a = new AllHistoricalPlayRecordFragment$a(j8);
            b02.j(this, allHistoricalPlayRecordFragment$a);
            return;
        }
        b0 b03 = this.G0().I();
        k k8 = new k(this);
        AllHistoricalPlayRecordFragment$a allHistoricalPlayRecordFragment$a = new AllHistoricalPlayRecordFragment$a(k8);
        b03.j(this, allHistoricalPlayRecordFragment$a);
        this.M0();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void loadDefaultData() {
        HistoricalPlayRecordViewModel.X(this.G0(), false, false, 3, null);
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.h;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object = (s)this.getMViewBinding();
        if (object != null && (object = ((s)object).c) != null) {
            int n8 = this instanceof LocalFileBaseFragment;
            if (n8 == 0) {
                n8 = 0;
                object2 = null;
                ((SwipeRefreshLayout)object).setEnabled(false);
            }
            if ((object2 = ((Fragment)this).getActivity()) != null) {
                int n9 = R$color.bg_01;
                n9 = androidx.core.content.b.getColor((Context)object2, n9);
                ((SwipeRefreshLayout)object).setProgressBackgroundColorSchemeColor(n9);
                n9 = R$color.main_gradient_center;
                n9 = androidx.core.content.b.getColor((Context)object2, n9);
                int n10 = R$color.main_gradient_start;
                n8 = androidx.core.content.b.getColor((Context)object2, n10);
                object2 = new int[]{n9, n8};
                ((SwipeRefreshLayout)object).setColorSchemeColors((int[])object2);
            }
            object2 = new a(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
    }

    public void retryLoadData() {
    }
}

