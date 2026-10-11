/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import ak.t;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.AdvRecyclerView;
import com.tn.lib.view.AdvRecyclerView$a;
import com.tn.lib.view.NoNetworkSmallView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadBean$a;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.orplayer.f;
import com.transsion.room.api.IAudioApi;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.DownloadExpandAdapter;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.bean.MovieRecBean;
import com.transsnet.downloader.fragment.DownloadPanelFragment$a;
import com.transsnet.downloader.fragment.DownloadPanelFragment$b;
import com.transsnet.downloader.fragment.DownloadPanelFragment$c;
import com.transsnet.downloader.fragment.DownloadPanelFragment$d;
import com.transsnet.downloader.fragment.DownloadPanelFragment$e;
import com.transsnet.downloader.fragment.DownloadPanelFragment$f;
import com.transsnet.downloader.fragment.DownloadPanelFragment$g;
import com.transsnet.downloader.fragment.DownloadPanelFragment$h;
import com.transsnet.downloader.fragment.DownloadPanelFragment$i;
import com.transsnet.downloader.fragment.DownloadPanelFragment$initData$1;
import com.transsnet.downloader.fragment.DownloadPanelFragment$j;
import com.transsnet.downloader.fragment.DownloadPanelFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.fragment.DownloadPanelFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.DownloadPanelFragment$updateList$1;
import com.transsnet.downloader.fragment.a1;
import com.transsnet.downloader.fragment.b1;
import com.transsnet.downloader.fragment.c1;
import com.transsnet.downloader.fragment.d1;
import com.transsnet.downloader.fragment.e1;
import com.transsnet.downloader.fragment.f1;
import com.transsnet.downloader.fragment.g1;
import com.transsnet.downloader.fragment.h1;
import com.transsnet.downloader.fragment.i1;
import com.transsnet.downloader.fragment.j1;
import com.transsnet.downloader.fragment.k1;
import com.transsnet.downloader.fragment.l1;
import com.transsnet.downloader.fragment.m1;
import com.transsnet.downloader.fragment.n1;
import com.transsnet.downloader.fragment.s0;
import com.transsnet.downloader.fragment.t0;
import com.transsnet.downloader.fragment.u0;
import com.transsnet.downloader.fragment.v0;
import com.transsnet.downloader.fragment.w0;
import com.transsnet.downloader.fragment.x0;
import com.transsnet.downloader.fragment.y0;
import com.transsnet.downloader.fragment.z0;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.widget.DownloadPanelForYouFootView;
import com.transsnet.downloader.widget.DownloadResLoadMoreView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import lj.m0;
import nh.m;
import p6.b;
import p6.d;
import py.x;
import uh.b$a;
import zm.e;

public final class DownloadPanelFragment
extends BaseFragment
implements e {
    public static final DownloadPanelFragment$a u;
    private DownloadExpandAdapter a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private com.transsnet.downloader.adapter.v0 f;
    private final Lazy g;
    private int h;
    private boolean i;
    private boolean j;
    private List k;
    private boolean l;
    private int m;
    private DownloadPanelForYouFootView n;
    private BiddingNativeManager o;
    private BiddingNativeManager p;
    private boolean q;
    private final sj.b r;
    private final DownloadPanelFragment$b s;
    private final DownloadPanelFragment$c t;

    static {
        DownloadPanelFragment$a downloadPanelFragment$a;
        u = downloadPanelFragment$a = new DownloadPanelFragment$a(null);
    }

    public DownloadPanelFragment() {
        boolean bl;
        Object object = new l1();
        this.b = object = LazyKt.b((Function0)object);
        object = new m1();
        this.c = object = LazyKt.b((Function0)object);
        object = Reflection.b(DownloadViewModel.class);
        Object object2 = new DownloadPanelFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda = new DownloadPanelFragment$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = Reflection.b(HistoricalPlayRecordViewModel.class);
        super(this);
        super(this);
        this.e = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = new n1();
        this.g = object = LazyKt.b((Function0)object);
        this.i = bl = true;
        this.l = bl;
        this.m = bl ? 1 : 0;
        DownloadPanelFragment$d downloadPanelFragment$d = new DownloadPanelFragment$d(this);
        object2 = object;
        this.r = object = new sj.b(0.4f, downloadPanelFragment$d, false, 4, null);
        this.s = object = new DownloadPanelFragment$b(this);
        this.t = object = new DownloadPanelFragment$c(this);
    }

    public static final /* synthetic */ String A0(DownloadPanelFragment downloadPanelFragment) {
        return downloadPanelFragment.getPageName();
    }

    public static final /* synthetic */ int B0(DownloadPanelFragment downloadPanelFragment, String string2) {
        return downloadPanelFragment.W0(string2);
    }

    private final void B1(MovieRecBean object) {
        Object object2 = this.a;
        int n8 = 1;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            ((r6.f)object2).t(n8 != 0);
        }
        if ((object2 = this.a) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            ((r6.f)object2).z(false);
        }
        if ((object2 = this.a) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            ((r6.f)object2).y(false);
        }
        if (object != null && (object2 = ((MovieRecBean)object).getPager()) != null && (object2 = ((Pager)object2).getNextPage()) != null && (object2 = StringsKt.v((String)object2)) != null) {
            n8 = (Integer)object2;
        }
        this.m = n8;
        object2 = this.n;
        if (object2 == null) {
            object2 = this.getContext();
            if (object2 != null) {
                DownloadPanelForYouFootView downloadPanelForYouFootView = new DownloadPanelForYouFootView((Context)object2);
                if (object != null && (object = ((MovieRecBean)object).getItems()) != null) {
                    DownloadExpandAdapter downloadExpandAdapter = this.a;
                    if (downloadExpandAdapter != null) {
                        int n9 = 6;
                        BaseQuickAdapter.u(downloadExpandAdapter, downloadPanelForYouFootView, 0, 0, n9, null);
                    }
                    object2 = new e1(this, (List)object);
                    downloadPanelForYouFootView.post((Runnable)object2);
                }
                object = new f1(this);
                downloadPanelForYouFootView.setRefreshClickCallback((Function0)object);
                object = (x)this.getMViewBinding();
                object = object != null && (object = ((x)object).b) != null ? ((AdvRecyclerView)object).getRecyclerView() : null;
                downloadPanelForYouFootView.initBrowseReport((RecyclerView)object);
                this.n = downloadPanelForYouFootView;
            }
        } else if (object != null && (object = ((MovieRecBean)object).getItems()) != null && (object2 = this.n) != null) {
            ((DownloadPanelForYouFootView)object2).setData((List)object);
        }
    }

    public static final /* synthetic */ boolean C0(DownloadPanelFragment downloadPanelFragment) {
        return downloadPanelFragment.l;
    }

    private static final void C1(DownloadPanelFragment object, List list2) {
        object = ((DownloadPanelFragment)object).n;
        if (object != null) {
            ((DownloadPanelForYouFootView)object).setData(list2);
        }
    }

    public static final /* synthetic */ void D0(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.c1();
    }

    private static final Unit D1(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.w1();
        return Unit.a;
    }

    public static final /* synthetic */ void E0(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.d1();
    }

    private final void E1(MovieRecBean list2) {
        int n8 = this.h;
        DownloadPageType downloadPageType = DownloadPageType.DOWNLOAD;
        int n9 = downloadPageType.ordinal();
        if (n8 != n9) {
            return;
        }
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null && (n8 = (int)(((AdvRecyclerView)object).isShowEmpty() ? 1 : 0)) == (n9 = 1)) {
            object = this.f;
            if (object != null) {
                list2 = list2 != null ? ((MovieRecBean)((Object)list2)).getItems() : null;
                list2 = list2;
                ((BaseQuickAdapter)object).n1(list2);
            }
        } else {
            this.B1((MovieRecBean)((Object)list2));
        }
    }

    public static final /* synthetic */ void F0(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.loadData();
    }

    private final void F1() {
        int n8 = this.h;
        Object object = DownloadPageType.DOWNLOAD;
        int n9 = object.ordinal();
        if (n8 != n9) {
            return;
        }
        Object object2 = (x)this.getMViewBinding();
        if (object2 != null && (object2 = ((x)object2).b) != null && (n8 = (int)(((AdvRecyclerView)object2).isShowEmpty() ? 1 : 0)) == (n9 = 1)) {
            int n10;
            object2 = (x)this.getMViewBinding();
            if (object2 != null && (object2 = ((x)object2).b) != null && (object2 = ((AdvRecyclerView)object2).obtainEmptyView()) != null && (object2 = (RecyclerView)((View)object2).findViewById(n10 = R$id.movie_rec_list)) != null) {
                int n11;
                jg.c.k((View)object2);
                n10 = this.a1() ? 1 : 0;
                if (n10 != 0) {
                    return;
                }
                Object object3 = this.U0();
                if (object3 != null) {
                    n11 = 9;
                    ((DownloadViewModel)object3).S(n9, n11);
                }
                object3 = ((View)object2).getContext();
                n11 = 0;
                object = new LinearLayoutManager((Context)object3, 0, false);
                ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
                object3 = new ArrayList();
                object = new com.transsnet.downloader.adapter.v0((List)object3);
                object3 = new z0(this);
                ((BaseQuickAdapter)object).w1((d)object3);
                n10 = R$id.download;
                object3 = new int[]{n10};
                ((BaseQuickAdapter)object).l((int[])object3);
                object3 = new a1(this, (com.transsnet.downloader.adapter.v0)object);
                ((BaseQuickAdapter)object).s1((b)object3);
                this.f = object;
                ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
                object = this.r;
                ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
            }
        } else {
            this.w1();
        }
    }

    public static final /* synthetic */ void G0(DownloadPanelFragment downloadPanelFragment, boolean bl) {
        downloadPanelFragment.q = bl;
    }

    private static final void G1(DownloadPanelFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        String string2 = "view";
        Intrinsics.h(object3, string2);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        boolean bl = object2 instanceof Subject;
        if (bl) {
            object2 = (Subject)object2;
            ((DownloadPanelFragment)object).Z0((Subject)object2);
            object3 = ((DownloadPanelFragment)object).T0();
            object = ((DownloadPanelFragment)object).getPageName();
            ((ry.a)object3).b((String)object, (Subject)object2, n8);
        }
    }

    public static final /* synthetic */ void H0(DownloadPanelFragment downloadPanelFragment, boolean bl) {
        downloadPanelFragment.l = bl;
    }

    private static final void H1(DownloadPanelFragment downloadPanelFragment, com.transsnet.downloader.adapter.v0 object, BaseQuickAdapter object2, View view, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(view, "view");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 2000L;
        boolean bl = c9.a(n9, l8);
        if (bl) {
            return;
        }
        object2 = (n8 = (object2 = ((BaseQuickAdapter)object2).getItem(n8)) instanceof Subject) != 0 ? (Subject)object2 : null;
        int n10 = view.getId();
        if (n10 == (n8 = R$id.download)) {
            object = ((BaseQuickAdapter)object).getContext();
            downloadPanelFragment.N0((Subject)object2, (Context)object);
        }
    }

    public static final /* synthetic */ void I0(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.F1();
    }

    private final void I1() {
        int n8;
        int n9;
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null && (n9 = ((AdvRecyclerView)object).isShowEmpty()) == (n8 = 1) && (object = (x)this.getMViewBinding()) != null && (object = ((x)object).b) != null && (object = ((AdvRecyclerView)object).obtainEmptyView()) != null) {
            n8 = R$id.no_network_view;
            if ((object = (NoNetworkSmallView)((View)object).findViewById(n8)) != null) {
                n8 = jg.c.i((View)object) ? 1 : 0;
                if (n8 != 0) {
                    return;
                }
                jg.c.k((View)object);
                Function0 function0 = new b1((NoNetworkSmallView)object, this);
                ((NoNetworkSmallView)object).retry(function0);
                function0 = new c1(this);
                ((NoNetworkSmallView)object).goToSetting(function0);
            }
            object = this.getPageName();
            com.tn.lib.view.r.a((String)object);
        }
    }

    public static final /* synthetic */ void J0(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.I1();
    }

    private static final Unit J1(NoNetworkSmallView noNetworkSmallView, DownloadPanelFragment downloadPanelFragment) {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            jg.c.g(noNetworkSmallView);
        }
        com.tn.lib.view.r.b(downloadPanelFragment.getPageName());
        return Unit.a;
    }

    private static final IAudioApi K0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final Unit K1(DownloadPanelFragment downloadPanelFragment) {
        com.tn.lib.view.r.c(downloadPanelFragment.getPageName());
        return Unit.a;
    }

    private final void L0() {
        Object object = this.a;
        if (object != null) {
            ((DownloadExpandAdapter)object).K1();
        }
        if ((object = this.k) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                DownloadBean downloadBean = (DownloadBean)object.next();
                downloadBean.setWrapNativeManager(null);
            }
        }
    }

    private final void L1() {
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null) {
            ((AdvRecyclerView)object).showEmpty();
            object = Unit.a;
        }
        this.j1();
        object = nh.m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            this.I1();
        } else {
            this.d1();
            this.F1();
        }
        DownloadPageType.DOWNLOAD.ordinal();
    }

    private final void M0() {
        DownloadListManager$a downloadListManager$a = DownloadListManager.m;
        DownloadListManager downloadListManager = downloadListManager$a.a();
        boolean bl = downloadListManager$a.a().V();
        BiddingNativeManager biddingNativeManager = this.o;
        DownloadListManager.I(downloadListManager, bl, false, biddingNativeManager, 2, null);
    }

    private final void M1(List list2, boolean bl) {
        Object object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            boolean bl2;
            this.A1();
            DownloadPageType.DOWNLOAD.ordinal();
            object = this.getLogViewConfig();
            if (object != null) {
                boolean bl3 = true;
                ((hj.b)object).k(bl3);
            }
            if ((object = this.a) != null) {
                ((DownloadExpandAdapter)object).X1(list2);
            }
            if (bl2 = this.q) {
                return;
            }
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
            DownloadPanelFragment$updateList$1 downloadPanelFragment$updateList$1 = new DownloadPanelFragment$updateList$1(this, null);
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadPanelFragment$updateList$1, 3, null);
            return;
        }
        this.L1();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void N0(Subject subject, Context context) {
        int n8;
        int n9;
        Subject subject2 = subject;
        Object object = context;
        if (subject == null) {
            return;
        }
        Object object2 = subject.getSubjectType();
        Object object3 = SubjectType.SHORT_TV;
        int n10 = ((SubjectType)((Object)object3)).getValue();
        String string2 = "download_subject";
        if (object2 != null && (n9 = ((Integer)object2).intValue()) == n10) {
            object2 = DownloadManagerApi.j.a();
            Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            object3 = context;
            object3 = (FragmentActivity)context;
            object = this.getPageName();
            Subject subject3 = subject;
            DownloadManagerApi.e0((DownloadManagerApi)object2, (FragmentActivity)object3, (String)object, "", null, "download_subject", true, subject, null, null, 384, null);
            object2 = this.T0();
            object3 = this.getPageName();
            ((ry.a)object2).c((String)object3, subject, string2);
            return;
        }
        object2 = ak.t.a;
        n9 = ((t)object2).b() ? 1 : 0;
        String string3 = "play_subject";
        if (n9 != 0) {
            this.Z0(subject);
            object2 = this.T0();
            object3 = this.getPageName();
            ((ry.a)object2).c((String)object3, subject2, string3);
            return;
        }
        object2 = DownloadManagerApi.j;
        DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object2).a();
        String string4 = subject.getSubjectId();
        object3 = subject.getResourceDetector();
        if (object3 != null) {
            object3 = ((ResourceDetectors)object3).getResourceId();
        } else {
            n10 = 0;
            object3 = null;
        }
        Object object4 = object3;
        n10 = subject.isSeries() ? 1 : 0;
        int n11 = 1;
        if (n10 == n11) {
            n8 = n11;
        } else {
            n10 = 0;
            object3 = null;
            n8 = 0;
        }
        int n12 = 8;
        n10 = DownloadManagerApi.x0(downloadManagerApi, string4, (String)object4, n8 != 0, false, n12, null);
        if (n10) {
            object3 = subject.getSubjectId();
            if (object3 != null) {
                object2 = ((DownloadManagerApi$a)object2).a();
                String string5 = this.getPageName();
                int n13 = 8;
                Object var19_21 = null;
                object = context;
                DownloadManagerApi.z0((DownloadManagerApi)object2, (String)object3, context, string5, null, n13, null);
            }
            string2 = string3;
        } else {
            object2 = ((DownloadManagerApi$a)object2).a();
            object3 = this.requireActivity();
            Intrinsics.g(object3, "requireActivity(...)");
            String string6 = this.getPageName();
            String string7 = subject.getOps();
            object = subject.getResourceDetector();
            if (object == null || (object = ((ResourceDetectors)object).getResourceLink()) == null) {
                object = "";
            }
            Object object5 = object;
            int n14 = 960;
            string3 = null;
            object = subject;
            DownloadManagerApi.M((DownloadManagerApi)object2, (FragmentActivity)object3, subject, string6, null, string7, (String)object5, null, null, null, false, n14, null);
        }
        object2 = this.T0();
        object3 = this.getPageName();
        ((ry.a)object2).c((String)object3, subject2, string2);
    }

    static /* synthetic */ void N1(DownloadPanelFragment downloadPanelFragment, List list2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = true;
        }
        downloadPanelFragment.M1(list2, bl);
    }

    private static final g O0() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private static final ry.a P0() {
        ry.a a9 = new ry.a();
        return a9;
    }

    private final IAudioApi Q0() {
        return (IAudioApi)this.b.getValue();
    }

    private final g R0() {
        return (g)this.c.getValue();
    }

    private final ry.a T0() {
        return (ry.a)this.g.getValue();
    }

    private final DownloadViewModel U0() {
        return (DownloadViewModel)this.d.getValue();
    }

    private final HistoricalPlayRecordViewModel V0() {
        return (HistoricalPlayRecordViewModel)this.e.getValue();
    }

    private final int W0(String string2) {
        int n8;
        Object object = this.a;
        int n9 = 0;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        while (n9 < n8) {
            boolean bl;
            Object object2 = this.a;
            Intrinsics.e(object2);
            object2 = (n6.a)((BaseQuickAdapter)object2).getData().get(n9);
            boolean bl2 = object2 instanceof DownloadBean;
            if (bl2 && (bl = Intrinsics.c(object2 = ((DownloadBean)object2).getResourceId(), string2))) {
                return n9;
            }
            ++n9;
        }
        return -1;
    }

    private final void Z0(Subject object) {
        int n8;
        Object object2;
        Object object3;
        if (object != null) {
            int n9;
            object3 = ((Subject)object).getSubjectType();
            object2 = SubjectType.SHORT_TV;
            n8 = ((SubjectType)((Object)object2)).getValue();
            if (object3 != null && (n9 = ((Integer)object3).intValue()) == n8) {
                object2 = DownloadManagerApi.j.a();
                object3 = this.getContext();
                Intrinsics.f(object3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                Object object4 = object3;
                object4 = (FragmentActivity)object3;
                String string2 = this.getPageName();
                String string3 = ((Subject)object).getOps();
                DownloadManagerApi.e0((DownloadManagerApi)object2, (FragmentActivity)object4, string2, "", string3, "download_subject", false, (Subject)object, null, null, 384, null);
                return;
            }
        }
        object3 = TheRouter.c("/movie/detail");
        object2 = ((Subject)object).getSubjectType();
        if (object2 != null) {
            n8 = (Integer)object2;
        } else {
            object2 = SubjectType.MOVIE;
            n8 = ((SubjectType)((Object)object2)).getValue();
        }
        object3 = ((Navigator)object3).F("subject_type", n8);
        String string4 = ((Subject)object).getSubjectId();
        object3 = ((Navigator)object3).K("id", string4);
        object = ((Subject)object).getOps();
        ak.k.p(((Navigator)object3).K("ops", (String)object));
    }

    public static /* synthetic */ Unit a0(NoNetworkSmallView noNetworkSmallView, DownloadPanelFragment downloadPanelFragment) {
        return DownloadPanelFragment.J1(noNetworkSmallView, downloadPanelFragment);
    }

    private final boolean a1() {
        int n8;
        com.transsnet.downloader.adapter.v0 v02 = this.f;
        boolean bl = false;
        if (v02 != null) {
            n8 = v02.getItemCount();
        } else {
            n8 = 0;
            v02 = null;
        }
        if (n8 > 0) {
            bl = true;
        }
        return bl;
    }

    public static /* synthetic */ Unit b0(DownloadPanelFragment downloadPanelFragment) {
        return DownloadPanelFragment.K1(downloadPanelFragment);
    }

    private final void b1() {
        int n8;
        Object object = this.a;
        int n9 = 1;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).t(n9 != 0);
        }
        if ((object = this.a) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).z(false);
        }
        if ((object = this.a) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).y(false);
        }
        if ((object = (x)this.getMViewBinding()) != null && (object = ((x)object).b) != null && (n8 = ((AdvRecyclerView)object).isShowEmpty()) == n9 && (object = (x)this.getMViewBinding()) != null && (object = ((x)object).b) != null && (object = ((AdvRecyclerView)object).obtainEmptyView()) != null && (object = (LinearLayoutCompat)((View)object).findViewById(n9 = R$id.ll_movie_rec)) != null) {
            jg.c.g((View)object);
        }
    }

    public static /* synthetic */ IAudioApi c0() {
        return DownloadPanelFragment.K0();
    }

    private final void c1() {
        int n8;
        int n9;
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null && (n9 = ((AdvRecyclerView)object).isShowEmpty()) == (n8 = 1) && (object = (x)this.getMViewBinding()) != null && (object = ((x)object).b) != null && (object = ((AdvRecyclerView)object).obtainEmptyView()) != null && (object = (RecyclerView)((View)object).findViewById(n8 = R$id.movie_rec_list)) != null) {
            jg.c.g((View)object);
        }
    }

    public static /* synthetic */ Unit d0(DownloadPanelFragment downloadPanelFragment, DownloadBean downloadBean) {
        return DownloadPanelFragment.t1(downloadPanelFragment, downloadBean);
    }

    private final void d1() {
        int n8;
        int n9;
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null && (n9 = ((AdvRecyclerView)object).isShowEmpty()) == (n8 = 1) && (object = (x)this.getMViewBinding()) != null && (object = ((x)object).b) != null && (object = ((AdvRecyclerView)object).obtainEmptyView()) != null && (object = (NoNetworkSmallView)((View)object).findViewById(n8 = R$id.no_network_view)) != null) {
            jg.c.g((View)object);
        }
    }

    public static /* synthetic */ void e0(DownloadPanelFragment downloadPanelFragment) {
        DownloadPanelFragment.r1(downloadPanelFragment);
    }

    private static final Unit e1(DownloadPanelFragment object, int n8, View view, DownloadBean downloadBean, int n9, u0$b u0$b) {
        Intrinsics.h(view, "view");
        Intrinsics.h(downloadBean, "bean");
        PopupManager popupManager = new PopupManager(n8, downloadBean);
        popupManager.J(view, n9);
        y0 y02 = new y0((DownloadPanelFragment)object);
        popupManager.C(y02);
        object = new DownloadPanelFragment$e(u0$b);
        popupManager.B((u0$b)object);
        return Unit.a;
    }

    public static /* synthetic */ void f0(DownloadPanelFragment downloadPanelFragment, com.transsnet.downloader.adapter.v0 v02, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadPanelFragment.H1(downloadPanelFragment, v02, baseQuickAdapter, view, n8);
    }

    private static final Unit f1(DownloadPanelFragment object) {
        int n8 = ((DownloadPanelFragment)object).h;
        Object object2 = DownloadPageType.DOWNLOAD;
        int n9 = ((Enum)object2).ordinal();
        String string2 = null;
        int n10 = 1;
        if (n8 == n9) {
            Object object3 = ((DownloadPanelFragment)object).U0().J();
            object2 = n10;
            ((b0)object3).q(object2);
            object = ((DownloadPanelFragment)object).U0().j0();
            object3 = 0;
            ((b0)object).q(object3);
        } else {
            com.transsnet.downloader.popup.b b9 = new com.transsnet.downloader.popup.b(n10, 0);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            string2 = com.transsnet.downloader.popup.b.class.getName();
            String string3 = "getName(...)";
            Intrinsics.g(string2, string3);
            long l8 = 0L;
            ((FlowEventBus)object2).postEvent(string2, b9, l8);
            object = ((Fragment)object).getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ void g0(DownloadExpandAdapter downloadExpandAdapter, DownloadPanelFragment downloadPanelFragment) {
        DownloadPanelFragment.g1(downloadExpandAdapter, downloadPanelFragment);
    }

    private static final void g1(DownloadExpandAdapter object, DownloadPanelFragment downloadPanelFragment) {
        m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            object = ((BaseQuickAdapter)object).h0();
            ((r6.f)object).w();
            downloadPanelFragment.w1();
        } else {
            object = ((BaseQuickAdapter)object).h0();
            boolean bl2 = true;
            ((r6.f)object).t(bl2);
        }
    }

    private final String getPageName() {
        int n8 = this.h;
        DownloadPageType downloadPageType = DownloadPageType.SERIES;
        int n9 = downloadPageType.ordinal();
        String string2 = n8 == n9 ? downloadPageType.getPageName() : DownloadPageType.DOWNLOAD.getPageName();
        return string2;
    }

    public static /* synthetic */ Unit h0(DownloadPanelFragment downloadPanelFragment) {
        return DownloadPanelFragment.f1(downloadPanelFragment);
    }

    private static final void h1(DownloadPanelFragment downloadPanelFragment, BaseQuickAdapter object, View view, int n8) {
        String string2 = "adapter";
        Intrinsics.h(object, string2);
        object = "view";
        Intrinsics.h(view, (String)object);
        int n9 = view.getId();
        int n10 = R$id.v_all_ep_btn;
        if (n9 == n10) {
            downloadPanelFragment.z1();
        }
    }

    public static /* synthetic */ Unit i0(DownloadPanelFragment downloadPanelFragment, DownloadRefreshEvent downloadRefreshEvent) {
        return DownloadPanelFragment.o1(downloadPanelFragment, downloadRefreshEvent);
    }

    private final void i1(DownloadBean downloadBean) {
        int n8;
        int n9;
        Object object;
        Object object2;
        int n10;
        int n11;
        Object object3;
        block8: {
            block7: {
                object3 = downloadBean.getSeriesList();
                n11 = object3.isEmpty();
                if (n11 != 0) {
                    return;
                }
                object3 = ((Iterable)downloadBean.getSeriesList()).iterator();
                do {
                    n8 = object3.hasNext();
                    n9 = 14;
                    if (n8 == 0) break block7;
                    object2 = object = object3.next();
                } while ((n10 = ((DownloadBean)(object2 = (DownloadBean)object)).getStatus()) != n9);
                break block8;
            }
            n8 = 0;
            object = null;
        }
        object = (DownloadBean)object;
        n11 = 1;
        if (object != null) {
            object = downloadBean.getSeriesList();
            n8 = object.size();
            if (n8 == n11) {
                object3 = downloadBean.getSeriesList();
                object3.clear();
            }
            return;
        }
        n8 = downloadBean.getTotalEpisode();
        if (n8 > (n10 = (object2 = downloadBean.getSeriesList()).size())) {
            n10 = downloadBean.getType();
            if (n10 == n11) {
                object3 = ((Context)Utils.a()).getResources();
                n10 = R$string.download_series_all_chapters;
                object3 = ((Resources)object3).getString(n10);
            } else {
                object3 = ((Context)Utils.a()).getResources();
                n10 = R$string.download_series_all_episodes;
                object3 = ((Resources)object3).getString(n10);
            }
            long l8 = 0L;
            Long l9 = l8;
            char c9 = (char)-1;
            long l10 = 0L;
            long l11 = 0L;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            long l15 = 0L;
            long l16 = 0L;
            int n12 = -32;
            int n13 = -1;
            String string2 = "allEp";
            String string3 = "allEp";
            String string4 = "";
            object = new DownloadBean(string2, string3, (String)object3, string4, l9, null, null, null, null, null, l10, 0, 0, 0, l11, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l13, 0, 0, null, null, l14, null, null, l15, 0, l16, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n12, n13, c9, null);
            ((DownloadBean)object).setStatus(n9);
            object3 = downloadBean.getSeriesList();
            object3.add(object);
        }
    }

    private final void initAdapter() {
        Object object;
        Object object2;
        Object object3;
        int n8 = this.h;
        Object object4 = DownloadPageType.SERIES;
        int n9 = object4.ordinal();
        if (n8 != n9 && (object3 = (x)this.getMViewBinding()) != null && (object3 = ((x)object3).b) != null) {
            n9 = R$layout.layout_download_empty_default;
            ((AdvRecyclerView)object3).resetEmptyView(n9);
        }
        object3 = (x)this.getMViewBinding();
        n9 = 0;
        object4 = null;
        if (object3 != null && (object3 = ((x)object3).b) != null) {
            object3 = ((AdvRecyclerView)object3).getRecyclerView();
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object3 != null) {
            object2 = this.requireContext();
            object = new NpaLinearLayoutManager((Context)object2);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object);
        }
        int n10 = this.h;
        object2 = (x)this.getMViewBinding();
        if (object2 != null) {
            object4 = ((x)object2).b;
        }
        BiddingNativeManager biddingNativeManager = this.o;
        s0 s02 = new s0(this);
        object = new DownloadExpandAdapter(n10, this, (FrameLayout)object4, biddingNativeManager, s02);
        n9 = this.h;
        object2 = DownloadPageType.DOWNLOAD;
        int n11 = ((Enum)object2).ordinal();
        if (n9 == n11) {
            object4 = ((BaseQuickAdapter)object).h0();
            object2 = new DownloadResLoadMoreView();
            ((r6.f)object4).C((q6.a)object2);
            object4 = ((BaseQuickAdapter)object).h0();
            n11 = 1;
            ((r6.f)object4).z(n11 != 0);
            ((BaseQuickAdapter)object).h0().y(n11 != 0);
            object4 = ((BaseQuickAdapter)object).h0();
            n11 = 4;
            ((r6.f)object4).E(n11);
            object4 = ((BaseQuickAdapter)object).h0();
            object2 = new d1((DownloadExpandAdapter)object, this);
            ((r6.f)object4).D((p6.f)object2);
        }
        object4 = new DownloadPanelFragment$f();
        ((BaseQuickAdapter)object).R0((DiffUtil$e)object4);
        object4 = new DownloadPanelFragment$g(this);
        ((DownloadExpandAdapter)object).W1((u0$b)object4);
        n9 = R$id.v_all_ep_btn;
        object4 = new int[]{n9};
        ((BaseQuickAdapter)object).l((int[])object4);
        object4 = new g1(this);
        ((BaseQuickAdapter)object).s1((b)object4);
        this.a = object;
        if (object3 != null) {
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object3 = (x)this.getMViewBinding()) != null && (object3 = ((x)object3).b) != null) {
            object4 = new DownloadPanelFragment$h(this);
            ((AdvRecyclerView)object3).setOnStateClickListener((AdvRecyclerView$a)object4);
        }
    }

    private final void initViewModel() {
        DownloadPanelFragment$j downloadPanelFragment$j;
        Object object = new BiddingNativeManager();
        this.o = object;
        int n8 = this.h;
        Object object2 = DownloadPageType.DOWNLOAD;
        int n9 = object2.ordinal();
        if (n8 == n9) {
            object = DownloadListManager.m;
            object2 = (Collection)((DownloadListManager$a)object).a().B().f();
            int n10 = 1;
            if (object2 != null && (n9 = (int)(object2.isEmpty() ? 1 : 0)) == 0) {
                n9 = 0;
                object2 = null;
            } else {
                n9 = n10;
            }
            this.j = n9 ^= n10;
            object = ((DownloadListManager$a)object).a().B();
            object2 = new u0(this);
            downloadPanelFragment$j = new DownloadPanelFragment$j((Function1)object2);
            ((LiveData)object).j(this, downloadPanelFragment$j);
        } else {
            object2 = DownloadPageType.SERIES;
            n9 = object2.ordinal();
            if (n8 == n9) {
                object = DownloadListManager.m.a().K();
                object2 = new v0(this);
                downloadPanelFragment$j = new DownloadPanelFragment$j((Function1)object2);
                ((LiveData)object).j(this, downloadPanelFragment$j);
            }
        }
        object = this.U0();
        if (object != null && (object = ((DownloadViewModel)object).T()) != null) {
            object2 = new w0(this);
            downloadPanelFragment$j = new DownloadPanelFragment$j((Function1)object2);
            ((LiveData)object).j(this, downloadPanelFragment$j);
        }
    }

    public static /* synthetic */ void j0(DownloadPanelFragment downloadPanelFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadPanelFragment.G1(downloadPanelFragment, baseQuickAdapter, view, n8);
    }

    private final void j1() {
        int n8;
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null && (object = (TextView)((View)object).findViewById(n8 = R$id.tv_transfer)) != null) {
            x0 x02 = new x0(this);
            ((View)object).setOnClickListener(x02);
        }
    }

    public static /* synthetic */ Unit k0(DownloadPanelFragment downloadPanelFragment, uy.a a9) {
        return DownloadPanelFragment.q1(downloadPanelFragment, a9);
    }

    private static final void k1(DownloadPanelFragment object, View object2) {
        object2 = ((DownloadPanelFragment)object).U0().J();
        Integer n8 = 1;
        ((b0)object2).q(n8);
        object = ((DownloadPanelFragment)object).U0().j0();
        object2 = 0;
        ((b0)object).q(object2);
    }

    public static /* synthetic */ Unit l0(DownloadPanelFragment downloadPanelFragment, int n8, View view, DownloadBean downloadBean, int n9, u0$b u0$b) {
        return DownloadPanelFragment.e1(downloadPanelFragment, n8, view, downloadBean, n9, u0$b);
    }

    private final void l1() {
        DownloadPanelFragment$i downloadPanelFragment$i = new DownloadPanelFragment$i(this);
        this.setNetListener(downloadPanelFragment$i);
    }

    private final void loadData() {
        int n8 = this.h;
        Object object = DownloadPageType.DOWNLOAD;
        int n9 = object.ordinal();
        if (n8 == n9) {
            this.startLoading();
            DownloadListManager$a downloadListManager$a = DownloadListManager.m;
            object = downloadListManager$a.a();
            BiddingNativeManager biddingNativeManager = this.o;
            int n10 = 3;
            DownloadListManager.I((DownloadListManager)object, false, false, biddingNativeManager, n10, null);
        } else {
            DownloadPageType downloadPageType = DownloadPageType.SERIES;
            downloadPageType.ordinal();
        }
    }

    public static /* synthetic */ void m0(DownloadPanelFragment downloadPanelFragment, List list2) {
        DownloadPanelFragment.C1(downloadPanelFragment, list2);
    }

    private final void m1() {
        Function1 function1 = new h1(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = LocalVideoEvent.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = kotlinx.coroutines.y0.c().d();
        Object object = this;
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        int n8 = this.h;
        object = DownloadPageType.DOWNLOAD;
        int n9 = ((Enum)object).ordinal();
        if (n8 == n9) {
            function1 = new i1(this);
            flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
            string2 = DownloadRefreshEvent.class.getName();
            Intrinsics.g(string2, string3);
            a22 = kotlinx.coroutines.y0.c().d();
            object = this;
            flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
            function1 = new j1(this);
            flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
            string2 = AddToDownloadEvent.class.getName();
            Intrinsics.g(string2, string3);
            a22 = kotlinx.coroutines.y0.c().d();
            object = this;
            flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        }
        function1 = new k1(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = uy.a.class.getName();
        Intrinsics.g(string2, string3);
        a22 = kotlinx.coroutines.y0.c().d();
        object = this;
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    public static /* synthetic */ Unit n0(DownloadPanelFragment downloadPanelFragment, List list2) {
        return DownloadPanelFragment.s1(downloadPanelFragment, list2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit n1(DownloadPanelFragment var0, LocalVideoEvent var1_2) {
        block11: {
            block9: {
                block12: {
                    block10: {
                        var2_3 = "value";
                        Intrinsics.h(var1_2, (String)var2_3);
                        try {
                            var3_4 = lg.a.a;
                            var4_5 = "LocalVideo-d";
                            var2_3 = var1_2.getResourceId();
                            var5_6 = var1_2.getReadProgress();
                            var7_7 = var1_2.isSeries();
                            var8_8 /* !! */  = new StringBuilder();
                            var9_9 = "observeEvent resourceId:";
                            var8_8 /* !! */ .append(var9_9);
                            var8_8 /* !! */ .append((String)var2_3);
                            var2_3 = ",readProgress: ";
                            var8_8 /* !! */ .append((String)var2_3);
                            var8_8 /* !! */ .append(var5_6);
                            var2_3 = ", isSeries: ";
                            var8_8 /* !! */ .append((String)var2_3);
                            var8_8 /* !! */ .append((boolean)var7_7);
                            var10_10 = var8_8 /* !! */ .toString();
                            var7_7 = 4;
                            var11_11 = 0;
                            var8_8 /* !! */  = null;
                            var12_12 = 0;
                            var13_13 = null;
                            a$a.f(var3_4, (String)var4_5, (String)var10_10, false, var7_7, null);
                            var2_3 = var0.a;
                            var14_14 = -1;
                            var15_15 = 0;
                            var4_5 = null;
                            if (var2_3 == null || (var2_3 = var2_3.getData()) == null) break block9;
                            var2_3 = var2_3.iterator();
                            var16_16 = 0;
                            var10_10 = null;
lbl40:
                            // 2 sources

                            while ((var12_12 = var2_3.hasNext()) != 0) {
                                var13_13 = var2_3.next();
                                break block10;
                            }
                            break block9;
                        }
                        catch (Throwable var0_1) {
                            break block11;
                        }
                    }
                    var7_7 = (var13_13 = (n6.a)var13_13) instanceof DownloadBean;
                    if (var7_7 == 0) break block12;
                    var13_13 = (DownloadBean)var13_13;
                    var12_12 = (int)Intrinsics.c(var13_13 = var13_13.getResourceId(), var17_17 = var1_2.getResourceId());
                    if (var12_12 == 0) break block12;
                    var14_14 = var16_16;
                    break block9;
                }
                ++var16_16;
                ** GOTO lbl40
            }
            if ((var18_18 = var1_2.isSeries()) != 0 && (var18_18 = var0.h) == (var16_16 = (var10_10 = DownloadPageType.DOWNLOAD).ordinal()) && var14_14 < 0) {
                var1_2 = DownloadListManager.m;
                var2_3 = var1_2.a();
                var1_2 = var1_2.a();
                var14_14 = (int)var1_2.V();
                var10_10 = var0.o;
                var12_12 = 2;
                var7_7 = 0;
                var17_17 = null;
                var15_15 = 0;
                var4_5 = null;
                DownloadListManager.I((DownloadListManager)var2_3, (boolean)var14_14, false, (BiddingNativeManager)var10_10, var12_12, null);
                return Unit.a;
            }
            if (var14_14 < 0) return Unit.a;
            var2_3 = var0.a;
            if (var2_3 != null) {
                var15_15 = var2_3.getItemCount();
            }
            if (var14_14 >= var15_15) return Unit.a;
            var2_3 = var0.a;
            Intrinsics.e(var2_3);
            var2_3 = var2_3.getData();
            var2_3 = var2_3.get(var14_14);
            var4_5 = "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean";
            Intrinsics.f(var2_3, (String)var4_5);
            var2_3 = (DownloadBean)var2_3;
            var4_5 = lg.a.a;
            var10_10 = "LocalVideo-d";
            var13_13 = var2_3.getTotalTitleName();
            var17_17 = new StringBuilder();
            var8_8 /* !! */  = "observeEvent index:";
            var17_17.append((String)var8_8 /* !! */ );
            var17_17.append(var14_14);
            var8_8 /* !! */  = ", ";
            var17_17.append((String)var8_8 /* !! */ );
            var17_17.append((String)var13_13);
            var13_13 = var17_17.toString();
            var11_11 = 4;
            var9_9 = null;
            var7_7 = 0;
            var17_17 = null;
            a$a.f((a$a)var4_5, (String)var10_10, (String)var13_13, false, var11_11, null);
            var19_19 = var1_2.getReadProgress();
            var21_20 = 0L;
            var15_15 = var19_19 == var21_20 ? 0 : (var19_19 < var21_20 ? -1 : 1);
            if (var15_15 >= 0) {
                var19_19 = var1_2.getReadProgress();
                var2_3.setReadProgress(var19_19);
            }
            if ((var15_15 = (int)((cfr_temp_0 = (var19_19 = var1_2.getDuration()) - var21_20) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) >= 0) {
                var19_19 = var1_2.getDuration();
                var4_5 = var19_19;
                var2_3.setDuration((Long)var4_5);
            }
            if (var23_21 = var1_2.getRefreshItemAll()) {
                var0 = var0.a;
                if (var0 == null) return Unit.a;
                var0.notifyItemChanged(var14_14);
                return Unit.a;
            }
            var0 = var0.a;
            if (var0 == null) return Unit.a;
            var0.notifyItemChanged(var14_14, var2_3);
            return Unit.a;
        }
        var0_1.printStackTrace();
        return Unit.a;
    }

    public static /* synthetic */ void o0(DownloadPanelFragment downloadPanelFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadPanelFragment.h1(downloadPanelFragment, baseQuickAdapter, view, n8);
    }

    private static final Unit o1(DownloadPanelFragment object, DownloadRefreshEvent object2) {
        int n8;
        Intrinsics.h(object2, "value");
        Iterator iterator = ((DownloadRefreshEvent)object2).getResourceId();
        if (iterator != null && (n8 = iterator.length()) != 0) {
            iterator = ((DownloadRefreshEvent)object2).getSubjectId();
            int n9 = -1;
            if (iterator != null && (n8 = iterator.length()) != 0 && (iterator = ((DownloadPanelFragment)object).a) != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
                boolean bl;
                iterator = iterator.iterator();
                int n10 = 0;
                Object var6_7 = null;
                while (bl = iterator.hasNext()) {
                    Object object3 = (n6.a)iterator.next();
                    boolean bl2 = object3 instanceof DownloadBean;
                    if (bl2) {
                        object3 = ((DownloadBean)object3).getSubjectId();
                        String string2 = ((DownloadRefreshEvent)object2).getSubjectId();
                        bl = Intrinsics.c(object3, string2);
                    } else {
                        bl = false;
                        object3 = null;
                    }
                    if (bl) {
                        n9 = n10;
                        break;
                    }
                    ++n10;
                }
            }
            if (n9 >= 0) {
                object = ((DownloadPanelFragment)object).a;
                if (object != null) {
                    ((RecyclerView$Adapter)object).notifyItemChanged(n9);
                }
            } else {
                iterator = DownloadListManager.m.a().C();
                object2 = ((DownloadRefreshEvent)object2).getResourceId();
                if ((object2 = (Integer)iterator.get(object2)) != null && (n8 = ((Integer)object2).intValue()) >= 0 && (object = ((DownloadPanelFragment)object).a) != null) {
                    int n11 = (Integer)object2;
                    ((RecyclerView$Adapter)object).notifyItemChanged(n11);
                }
            }
        } else {
            object2 = DownloadListManager.m;
            iterator = ((DownloadListManager$a)object2).a();
            object2 = ((DownloadListManager$a)object2).a();
            boolean bl = ((DownloadListManager)object2).V();
            BiddingNativeManager biddingNativeManager = ((DownloadPanelFragment)object).o;
            int n12 = 2;
            boolean bl3 = false;
            Object var10_15 = null;
            DownloadListManager.I((DownloadListManager)((Object)iterator), bl, false, biddingNativeManager, n12, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ void p0(DownloadPanelFragment downloadPanelFragment, View view) {
        DownloadPanelFragment.k1(downloadPanelFragment, view);
    }

    private static final Unit p1(DownloadPanelFragment downloadPanelFragment, AddToDownloadEvent addToDownloadEvent) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        Intrinsics.h(addToDownloadEvent, "value");
        Object object = (x)downloadPanelFragment.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null && (bl3 = ((AdvRecyclerView)object).isShowEmpty()) == (bl2 = true) && (bl3 = downloadPanelFragment.isVisible()) && (bl = addToDownloadEvent.getAdd())) {
            downloadPanelFragment.lazyLoadData();
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit q0(DownloadPanelFragment downloadPanelFragment) {
        return DownloadPanelFragment.D1(downloadPanelFragment);
    }

    private static final Unit q1(DownloadPanelFragment object, uy.a a9) {
        String string2 = "it";
        Intrinsics.h(a9, string2);
        object = ((DownloadPanelFragment)object).a;
        if (object != null) {
            a9 = null;
            ((RecyclerView$Adapter)object).notifyItemChanged(0);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit r0(DownloadPanelFragment downloadPanelFragment, LocalVideoEvent localVideoEvent) {
        return DownloadPanelFragment.n1(downloadPanelFragment, localVideoEvent);
    }

    private static final void r1(DownloadPanelFragment downloadPanelFragment) {
        downloadPanelFragment.M0();
    }

    public static /* synthetic */ Unit s0(DownloadPanelFragment downloadPanelFragment, AddToDownloadEvent addToDownloadEvent) {
        return DownloadPanelFragment.p1(downloadPanelFragment, addToDownloadEvent);
    }

    private static final Unit s1(DownloadPanelFragment downloadPanelFragment, List list2) {
        boolean bl;
        boolean bl2;
        Object object = (x)downloadPanelFragment.getMViewBinding();
        if (object != null && (object = ((x)object).c) != null && (bl2 = ((SwipeRefreshLayout)object).isRefreshing()) == (bl = true) && (object = (x)downloadPanelFragment.getMViewBinding()) != null && (object = ((x)object).c) != null) {
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
        if (bl2 = downloadPanelFragment.j) {
            downloadPanelFragment.j = false;
            return Unit.a;
        }
        DownloadPanelFragment.N1(downloadPanelFragment, list2, false, 2, null);
        return Unit.a;
    }

    public static /* synthetic */ g t0() {
        return DownloadPanelFragment.O0();
    }

    private static final Unit t1(DownloadPanelFragment downloadPanelFragment, DownloadBean object) {
        int n8;
        int n9;
        Object object2 = (x)downloadPanelFragment.getMViewBinding();
        if (object2 != null && (object2 = ((x)object2).c) != null && (n9 = ((SwipeRefreshLayout)object2).isRefreshing()) == (n8 = 1) && (object2 = (x)downloadPanelFragment.getMViewBinding()) != null && (object2 = ((x)object2).c) != null) {
            ((SwipeRefreshLayout)object2).setRefreshing(false);
        }
        if (object != null) {
            a$a a$a = lg.a.a;
            n9 = ((DownloadBean)object).getSeriesList().size();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("updateSeries fragment, size = ");
            charSequence.append(n9);
            String string2 = charSequence.toString();
            int n10 = 4;
            charSequence = "LocalVideo";
            a$a.f(a$a, (String)charSequence, string2, false, n10, null);
            object2 = ((DownloadBean)object).getSeriesList();
            downloadPanelFragment.v1((List)object2);
            downloadPanelFragment.i1((DownloadBean)object);
            object = ((DownloadBean)object).getSeriesList();
            downloadPanelFragment.M1((List)object, false);
        }
        return Unit.a;
    }

    public static /* synthetic */ ry.a u0() {
        return DownloadPanelFragment.P0();
    }

    private static final Unit u1(DownloadPanelFragment downloadPanelFragment, BaseDto object) {
        String string2;
        Object object2 = ((BaseDto)object).getCode();
        boolean bl = Intrinsics.c(object2, string2 = "0");
        if (bl && (object2 = ((BaseDto)object).getData()) != null) {
            object = (MovieRecBean)((BaseDto)object).getData();
            downloadPanelFragment.E1((MovieRecBean)object);
        } else {
            downloadPanelFragment.b1();
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit v0(DownloadPanelFragment downloadPanelFragment, BaseDto baseDto) {
        return DownloadPanelFragment.u1(downloadPanelFragment, baseDto);
    }

    private final void v1(List list2) {
        Object object;
        int n8;
        Object object2;
        int n9;
        List list3 = list2;
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        Object object3 = list2;
        object3 = ((Iterable)list2).iterator();
        int n10 = 0;
        int n11 = 0;
        int n12 = 0;
        Object object4 = null;
        while ((n9 = object3.hasNext()) != 0) {
            int n13;
            int n14;
            object2 = (DownloadBean)object3.next();
            n8 = 1;
            if (n11 == 0 && (n14 = ((DownloadBean)object2).getStatus()) < (n13 = 10)) {
                n11 = n8;
            }
            if ((object = ((DownloadBean)object2).getAdProvide()) == null && (object2 = ((DownloadBean)object2).getWrapNativeManager()) == null) continue;
            n12 = n8;
        }
        if (n11 == 0) {
            list2.clear();
            return;
        }
        if (n12 != 0) {
            return;
        }
        object2 = object3;
        long l8 = 0L;
        Long l9 = l8;
        char c9 = (char)-1;
        long l10 = 0L;
        long l11 = 0L;
        long l12 = 0L;
        long l13 = 0L;
        long l14 = 0L;
        long l15 = 0L;
        long l16 = 0L;
        int n15 = -32;
        int n16 = -1;
        String string2 = "ad";
        String string3 = "";
        object3 = new DownloadBean("ad", "ad", string2, string3, l9, null, null, null, null, null, l10, 0, 0, 0, l11, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l13, 0, 0, null, null, l14, null, null, l15, 0, l16, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n15, n16, c9, null);
        n11 = 13;
        ((DownloadBean)object3).setStatus(n11);
        object4 = this.p;
        ((DownloadBean)object3).setWrapNativeManager((TAdditionalListener)object4);
        object4 = com.transsion.ad.scene.a.a;
        n9 = 2;
        n8 = 0;
        object = "DownloadTvListScene";
        n10 = com.transsion.ad.scene.a.p((a)object4, (String)object, 0, n9, null);
        n12 = list2.size();
        if (n10 >= n12) {
            list3.add(object3);
        } else {
            list3.add(n10, object3);
        }
    }

    public static final /* synthetic */ ry.a w0(DownloadPanelFragment downloadPanelFragment) {
        return downloadPanelFragment.T0();
    }

    private final void w1() {
        int n8 = this.h;
        DownloadPageType downloadPageType = DownloadPageType.DOWNLOAD;
        int n9 = downloadPageType.ordinal();
        if (n8 == n9) {
            DownloadViewModel downloadViewModel = this.U0();
            n9 = this.m;
            int n10 = 9;
            downloadViewModel.S(n9, n10);
        }
    }

    public static final /* synthetic */ DownloadExpandAdapter x0(DownloadPanelFragment downloadPanelFragment) {
        return downloadPanelFragment.a;
    }

    public static final /* synthetic */ com.transsnet.downloader.adapter.v0 y0(DownloadPanelFragment downloadPanelFragment) {
        return downloadPanelFragment.f;
    }

    public static final /* synthetic */ HistoricalPlayRecordViewModel z0(DownloadPanelFragment downloadPanelFragment) {
        return downloadPanelFragment.V0();
    }

    private final void z1() {
        boolean bl;
        boolean bl2;
        DownloadPanelFragment downloadPanelFragment = this;
        Object object = this.a;
        if (object != null && (object == null || (object = ((BaseQuickAdapter)object).getData()) == null || (bl2 = object.isEmpty()) != (bl = true))) {
            Object object2;
            int n8;
            Object object3;
            int n9;
            Object object4;
            block7: {
                object = downloadPanelFragment.a;
                Intrinsics.e(object);
                object = ((BaseQuickAdapter)object).getData().iterator();
                do {
                    bl = object.hasNext();
                    n9 = 0;
                    object4 = null;
                    if (!bl) break block7;
                    object3 = (n6.a)object.next();
                    n8 = object3 instanceof DownloadBean;
                    if (n8 != 0) {
                        object2 = object3;
                        object2 = (DownloadBean)object3;
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    if (object2 == null) continue;
                    object4 = ((DownloadBean)object2).getSubjectId();
                } while (object4 == null || (n9 = object4.length()) <= 0);
                object4 = object3;
            }
            if (object4 == null) {
                object = uh.b.a;
                object3 = Utils.a();
                n9 = com.tn.lib.widget.R$string.no_error_content;
                object3 = ((Context)object3).getString(n9);
                ((b$a)object).e((CharSequence)object3);
                return;
            }
            object2 = object;
            int n10 = -1 >>> 5;
            Object object5 = null;
            String string2 = null;
            String string3 = null;
            String string4 = null;
            Object object6 = null;
            int n11 = 0;
            long l8 = 0L;
            long l9 = 0L;
            int n12 = -1;
            object = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n12, n10, null);
            object4 = (DownloadBean)object4;
            object3 = ((DownloadBean)object4).getSubjectId();
            ((Subject)object).setSubjectId((String)object3);
            object3 = ((DownloadBean)object4).getOps();
            ((Subject)object).setOps((String)object3);
            object3 = ((DownloadBean)object4).getSubjectName();
            ((Subject)object).setTitle((String)object3);
            object3 = DownloadBean.Companion;
            n8 = ((DownloadBean)object4).getType();
            object2 = n8;
            object3 = ((DownloadBean$a)object3).a((Integer)object2);
            ((Subject)object).setSubjectType((Integer)object3);
            bl = ((DownloadBean)object4).isShotTV();
            if (bl) {
                object4 = DownloadManagerApi.j.a();
                object3 = this.getContext();
                Intrinsics.f(object3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                object2 = object3;
                object2 = (FragmentActivity)object3;
                object5 = this.getPageName();
                string3 = ((Subject)object).getOps();
                DownloadManagerApi.e0((DownloadManagerApi)object4, (FragmentActivity)object2, (String)object5, "", string3, "download_subject", true, (Subject)object, null, null, 384, null);
                return;
            }
            object3 = DownloadManagerApi.j.a();
            object2 = this.requireActivity();
            Intrinsics.g(object2, "requireActivity(...)");
            object5 = DownloadPageType.SERIES;
            string2 = object5.getPageName();
            string3 = ((DownloadBean)object4).getGroupId();
            string4 = ((DownloadBean)object4).getOps();
            object4 = ((DownloadBean)object4).getSourceUrl();
            if (object4 == null) {
                object4 = "";
            }
            object6 = object4;
            n11 = 960;
            object4 = object3;
            object5 = object;
            DownloadManagerApi.M((DownloadManagerApi)object3, (FragmentActivity)object2, (Subject)object, string2, string3, string4, (String)object6, null, null, null, false, n11, null);
        }
    }

    public final void A1() {
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null) {
            ((AdvRecyclerView)object).showData();
        }
    }

    public final BiddingNativeManager S0() {
        return this.o;
    }

    public final BiddingNativeManager X0() {
        return this.p;
    }

    public x Y0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = x.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initData(View object, Bundle object2) {
        int n8;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.initData((View)object, (Bundle)object2);
        this.initViewModel();
        this.initAdapter();
        this.m1();
        this.l1();
        object = com.transsion.baselib.report.launch.b.a.b();
        boolean bl = true;
        this.l = n8 = ((MMKV)object).getBoolean("download_transfer_later_guide", bl);
        n8 = this.h;
        object2 = DownloadPageType.DOWNLOAD;
        int n9 = ((Enum)object2).ordinal();
        if (n8 != n9 && (n8 = this.h) == (n9 = ((Enum)(object2 = DownloadPageType.SERIES)).ordinal())) {
            object3 = v.a(this);
            n8 = 0;
            object = null;
            DownloadPanelFragment$initData$1 downloadPanelFragment$initData$1 = new DownloadPanelFragment$initData$1(this, null);
            int n10 = 3;
            kotlinx.coroutines.i.d((n0)object3, null, null, downloadPanelFragment$initData$1, n10, null);
        }
    }

    public void initView(View object, Bundle object2) {
        int n8;
        int n9;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = this.Q0();
        if (object != null) {
            object2 = this.s;
            object.addPlayerListener((f)object2);
        }
        if ((n9 = this.h) == (n8 = ((Enum)(object2 = DownloadPageType.DOWNLOAD)).ordinal())) {
            object = this.R0();
            object2 = this.t;
            object.e((m0)object2);
        }
        if ((object = (x)this.getMViewBinding()) != null && (object = ((x)object).c) != null) {
            n8 = this.h;
            Object object3 = DownloadPageType.SERIES;
            int n10 = object3.ordinal();
            if (n8 == n10) {
                n8 = 0;
                object2 = null;
                ((SwipeRefreshLayout)object).setEnabled(false);
            }
            object2 = ((View)object).getContext();
            n10 = R$color.bg_01;
            n8 = androidx.core.content.b.getColor((Context)object2, n10);
            ((SwipeRefreshLayout)object).setProgressBackgroundColorSchemeColor(n8);
            object2 = ((View)object).getContext();
            n10 = R$color.main_gradient_center;
            n8 = androidx.core.content.b.getColor((Context)object2, n10);
            object3 = ((View)object).getContext();
            int n11 = R$color.main_gradient_start;
            n10 = androidx.core.content.b.getColor((Context)object3, n11);
            object2 = new int[]{n8, n10};
            ((SwipeRefreshLayout)object).setColorSchemeColors((int[])object2);
            object2 = new t0(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
    }

    public void lazyLoadData() {
        this.loadData();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onConfigurationChanged(Configuration object) {
        String string2 = "newConfig";
        Intrinsics.h(object, string2);
        super.onConfigurationChanged((Configuration)object);
        object = this.n;
        if (object != null) {
            ((DownloadPanelForYouFootView)object).configChange();
        }
    }

    public void onCreate(Bundle object) {
        int n8;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object[] objectArray = null;
        if (object != null) {
            String string2 = "extra_page_type";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.h = n8;
        objectArray = new Object[]{};
        object = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
        if (object != null) {
            object.E(this);
        }
    }

    public void onDestroy() {
        Object object;
        Object object2 = this.Q0();
        if (object2 != null) {
            object = this.s;
            object2.removePlayerListener((f)object);
        }
        super.onDestroy();
        int n8 = this.h;
        object = DownloadPageType.DOWNLOAD;
        int n9 = ((Enum)object).ordinal();
        if (n8 == n9) {
            object2 = this.o;
            if (object2 != null) {
                ((BiddingNativeManager)object2).V();
            }
            object2 = this.R0();
            object = this.t;
            object2.x((m0)object);
        } else {
            n8 = this.h;
            object = DownloadPageType.SERIES;
            n9 = ((Enum)object).ordinal();
            if (n8 == n9 && (object2 = this.p) != null) {
                ((BiddingNativeManager)object2).V();
            }
        }
        this.L0();
        n8 = 0;
        this.q = false;
        object = IMemberApi.class;
        object2 = new Object[]{};
        object2 = (IMemberApi)TheRouter.d((Class)object, (Object[])object2);
        if (object2 != null) {
            object2.t(this);
        }
    }

    public void onHiddenChanged(boolean bl) {
        boolean bl2;
        super.onHiddenChanged(bl);
        if (!bl) {
            this.x1();
        }
        if ((bl2 = this.isResumed()) && bl) {
            sj.b b9 = this.r;
            b9.f();
        }
        if (bl2 = this.isResumed()) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onMemberStateChange() {
        BiddingNativeManager biddingNativeManager = this.o;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.o = null;
        DownloadListManager.I(DownloadListManager.m.a(), false, false, null, 3, null);
    }

    public void onPause() {
        super.onPause();
        this.r.f();
    }

    public void onResume() {
        super.onResume();
        DownloadPanelForYouFootView downloadPanelForYouFootView = this.n;
        if (downloadPanelForYouFootView != null) {
            downloadPanelForYouFootView.onPageResume();
        }
    }

    public void onStart() {
        super.onStart();
        int n8 = this.isVisible();
        if (n8 == 0) {
            return;
        }
        n8 = this.i;
        if (n8 != 0) {
            n8 = 0;
            Object var2_2 = null;
            this.i = false;
        } else {
            n8 = this.h;
            Object object = DownloadPageType.DOWNLOAD;
            int n9 = object.ordinal();
            if (n8 == n9) {
                Object object2 = DownloadListManager.m;
                object = ((DownloadListManager$a)object2).a();
                object2 = ((DownloadListManager$a)object2).a();
                boolean bl = ((DownloadListManager)object2).V();
                BiddingNativeManager biddingNativeManager = this.o;
                int n10 = 2;
                DownloadListManager.I((DownloadListManager)object, bl, false, biddingNativeManager, n10, null);
            }
        }
    }

    public void startLoading() {
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null) {
            ((AdvRecyclerView)object).showProgress();
        }
    }

    public final void x1() {
        DownloadListManager$a downloadListManager$a = DownloadListManager.m;
        DownloadListManager downloadListManager = downloadListManager$a.a();
        boolean bl = downloadListManager$a.a().V();
        BiddingNativeManager biddingNativeManager = this.o;
        DownloadListManager.I(downloadListManager, bl, false, biddingNativeManager, 2, null);
    }

    public final void y1(BiddingNativeManager biddingNativeManager) {
        this.p = biddingNativeManager;
    }
}

