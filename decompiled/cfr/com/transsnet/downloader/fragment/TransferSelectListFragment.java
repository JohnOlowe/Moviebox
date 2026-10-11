/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.result.a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.helper.e;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.x0;
import com.transsnet.downloader.fragment.TransferSelectListFragment$a;
import com.transsnet.downloader.fragment.TransferSelectListFragment$b;
import com.transsnet.downloader.fragment.TransferSelectListFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.fragment.TransferSelectListFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.a8;
import com.transsnet.downloader.fragment.b8;
import com.transsnet.downloader.fragment.c8;
import com.transsnet.downloader.fragment.d8;
import com.transsnet.downloader.fragment.e8;
import com.transsnet.downloader.fragment.f8;
import com.transsnet.downloader.fragment.g8;
import com.transsnet.downloader.fragment.h8;
import com.transsnet.downloader.fragment.x7;
import com.transsnet.downloader.fragment.y7;
import com.transsnet.downloader.fragment.z7;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import com.transsnet.downloader.viewmodel.a0;
import f.h;
import hj.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import p6.d;
import py.m0;

public final class TransferSelectListFragment
extends PageStatusFragment {
    public static final TransferSelectListFragment$a j;
    private final String a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private View e;
    private String f;
    private int g;
    private x0 h;
    private final androidx.activity.result.b i;

    static {
        TransferSelectListFragment$a transferSelectListFragment$a;
        j = transferSelectListFragment$a = new TransferSelectListFragment$a(null);
    }

    public TransferSelectListFragment() {
        this.a = "Transfer_d";
        Object object = Reflection.b(DownloadViewModel.class);
        Object object2 = new TransferSelectListFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda = new TransferSelectListFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = Reflection.b(LocalFileViewModel.class);
        super(this);
        super(this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        object = Reflection.b(TransferReceivedViewModel.class);
        super(this);
        super(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, lambda);
        this.f = "";
        object = new h();
        object2 = new b8(this);
        object = this.registerForActivityResult((f.a)object, (a)object2);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.i = object;
    }

    private final LocalFileViewModel A0() {
        return (LocalFileViewModel)this.c.getValue();
    }

    private final TransferReceivedViewModel B0() {
        return (TransferReceivedViewModel)this.d.getValue();
    }

    private final List C0(List object) {
        boolean bl;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        object = ((Iterable)((Object)object)).iterator();
        while (bl = object.hasNext()) {
            DownloadBean downloadBean = (DownloadBean)object.next();
            Object object2 = this.h;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                Object object3;
                block4: {
                    boolean bl2;
                    object2 = ((Iterable)object2).iterator();
                    while (bl2 = object2.hasNext()) {
                        int n8;
                        String string2;
                        String string3;
                        int n9;
                        object3 = object2.next();
                        Object object4 = object3;
                        object4 = (DownloadBean)object3;
                        int n10 = ((DownloadBean)object4).isInnerRes();
                        if (!(n10 == (n9 = 1) ? (n10 = Intrinsics.c(string3 = ((DownloadBean)object4).getSubjectId(), string2 = downloadBean.getSubjectId())) != 0 && (n10 = ((DownloadBean)object4).getResolution()) == (n9 = downloadBean.getResolution()) && (n10 = ((DownloadBean)object4).getEp()) == (n9 = downloadBean.getEp()) && (n8 = ((DownloadBean)object4).getSe()) == (n10 = downloadBean.getSe()) : (n10 = Intrinsics.c(string3 = ((DownloadBean)object4).getPath(), string2 = downloadBean.getPath())) != 0 && (n8 = Intrinsics.c(object4 = ((DownloadBean)object4).getResourceId(), string3 = downloadBean.getResourceId())) != 0)) continue;
                        break block4;
                    }
                    bl2 = false;
                    object3 = null;
                }
                object3 = (DownloadBean)object3;
                if (object3 != null) {
                    arrayList.add(object3);
                    continue;
                }
            }
            arrayList.add(downloadBean);
        }
        return arrayList;
    }

    private final View D0() {
        View view = this.e;
        if (view == null) {
            Object object = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object, string2);
            view = new StateView((Context)object);
            object = Utils.a();
            int n8 = R$string.download_transfer_received_empty_tips;
            String string3 = ((Context)object).getString(n8);
            Intrinsics.g(string3, "getString(...)");
            n8 = 2;
            int n9 = 2;
            String string4 = "";
            object = view;
            ((StateView)view).showData(n8, n9, false, string4, string3);
            this.e = view;
        }
        view = this.e;
        Intrinsics.e(view);
        return view;
    }

    private final void F0() {
        b0 b02 = this.v0().O();
        Function1 function1 = new d8(this);
        TransferSelectListFragment$b transferSelectListFragment$b = new TransferSelectListFragment$b(function1);
        b02.j(this, transferSelectListFragment$b);
        b02 = this.v0().i0();
        function1 = new e8(this);
        transferSelectListFragment$b = new TransferSelectListFragment$b(function1);
        b02.j(this, transferSelectListFragment$b);
    }

    private static final Unit G0(TransferSelectListFragment object, List object2) {
        boolean bl;
        boolean bl2;
        Object object3 = (m0)((PageStatusFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((m0)object3).c) != null && (bl2 = ((SwipeRefreshLayout)object3).isRefreshing()) == (bl = true) && (object3 = (m0)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((m0)object3).c) != null) {
            bl = false;
            ((SwipeRefreshLayout)object3).setRefreshing(false);
        }
        if ((object2 = (Collection)object2) != null && !(bl2 = object2.isEmpty())) {
            object2 = CollectionsKt.U0((Collection)object2);
            super.V0((List)object2);
        } else {
            object2 = ((TransferSelectListFragment)object).h;
            if (object2 != null) {
                object = ((TransferSelectListFragment)object).w0();
                ((BaseQuickAdapter)object2).Y0((View)object);
            }
        }
        return Unit.a;
    }

    private static final Unit H0(TransferSelectListFragment object, DownloadBean downloadBean) {
        Object object2 = ((TransferSelectListFragment)object).h;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            String string2;
            int n8;
            String string3;
            Object object3;
            int n9;
            String string4;
            block10: {
                int n10;
                object2 = object2.iterator();
                string4 = null;
                n9 = 0;
                while ((n10 = object2.hasNext()) != 0) {
                    object3 = (DownloadBean)object2.next();
                    int n11 = ((DownloadBean)object3).isInnerRes();
                    int n12 = 0;
                    string3 = null;
                    n8 = 1;
                    if (n11 == n8) {
                        string2 = ((DownloadBean)object3).getSubjectId();
                        if (downloadBean != null) {
                            string3 = downloadBean.getSubjectId();
                        }
                        if ((n11 = Intrinsics.c(string2, string3)) == 0 || downloadBean == null || (n11 = ((DownloadBean)object3).getResolution()) != (n12 = downloadBean.getResolution()) || downloadBean == null || (n11 = ((DownloadBean)object3).getEp()) != (n12 = downloadBean.getEp()) || downloadBean == null || (n10 = ((DownloadBean)object3).getSe()) != (n11 = downloadBean.getSe())) {
                            n8 = 0;
                        }
                    } else {
                        object3 = ((DownloadBean)object3).getResourceId();
                        if (downloadBean != null) {
                            string3 = downloadBean.getResourceId();
                        }
                        n8 = Intrinsics.c(object3, string3);
                    }
                    if (n8 == 0) {
                        ++n9;
                        continue;
                    }
                    break block10;
                }
                n9 = -1;
            }
            if (n9 >= 0) {
                object3 = lg.a.a;
                string2 = ((TransferSelectListFragment)object).a;
                object2 = new StringBuilder();
                string4 = "\u5916\u90e8\u5217\u8868\uff0c\u5237\u65b0index:";
                ((StringBuilder)object2).append(string4);
                ((StringBuilder)object2).append(n9);
                string3 = ((StringBuilder)object2).toString();
                int n13 = 4;
                n8 = 0;
                a$a.f((a$a)object3, string2, string3, false, n13, null);
                object = ((TransferSelectListFragment)object).h;
                if (object != null) {
                    ((RecyclerView$Adapter)object).notifyItemChanged(n9, downloadBean);
                }
            }
        }
        return Unit.a;
    }

    private final void I0() {
        b0 b02 = this.A0().i();
        g8 g82 = new g8(this);
        TransferSelectListFragment$b transferSelectListFragment$b = new TransferSelectListFragment$b(g82);
        b02.j(this, transferSelectListFragment$b);
    }

    private static final Unit J0(TransferSelectListFragment object, List object2) {
        StringBuilder stringBuilder;
        int n8;
        int n9;
        Object object3 = (m0)((PageStatusFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((m0)object3).c) != null && (n9 = ((SwipeRefreshLayout)object3).isRefreshing()) == (n8 = 1) && (object3 = (m0)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((m0)object3).c) != null) {
            n8 = 0;
            stringBuilder = null;
            ((SwipeRefreshLayout)object3).setRefreshing(false);
        }
        a$a a$a = lg.a.a;
        String string2 = ((TransferSelectListFragment)object).a;
        if (object2 != null) {
            n9 = object2.size();
            object3 = n9;
        } else {
            n9 = 0;
            object3 = null;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("\u83b7\u53d6\u5230\u5916\u90e8\u6570\u636eall:");
        stringBuilder.append(object3);
        String string3 = stringBuilder.toString();
        int n10 = 4;
        a$a.f(a$a, string2, string3, false, n10, null);
        ((PageStatusFragment)object).showContentView();
        object3 = a0.a;
        n9 = ((a0)object3).a() ? 1 : 0;
        if (n9 == 0) {
            ((TransferSelectListFragment)object).U0();
            return Unit.a;
        }
        object3 = object2;
        object3 = (Collection)object2;
        if (object3 != null && (n9 = (int)(object3.isEmpty() ? 1 : 0)) == 0) {
            ((TransferSelectListFragment)object).V0((List)object2);
            return Unit.a;
        }
        object2 = ((TransferSelectListFragment)object).h;
        if (object2 != null) {
            object = ((TransferSelectListFragment)object).y0();
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
        return Unit.a;
    }

    private final void K0() {
    }

    private final void L0() {
        b0 b02 = this.B0().j();
        f8 f82 = new f8(this);
        TransferSelectListFragment$b transferSelectListFragment$b = new TransferSelectListFragment$b(f82);
        b02.j(this, transferSelectListFragment$b);
    }

    private static final Unit M0(TransferSelectListFragment object, List object2) {
        boolean bl;
        boolean bl2;
        Object object3 = (m0)((PageStatusFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((m0)object3).c) != null && (bl2 = ((SwipeRefreshLayout)object3).isRefreshing()) == (bl = true) && (object3 = (m0)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((m0)object3).c) != null) {
            bl = false;
            ((SwipeRefreshLayout)object3).setRefreshing(false);
        }
        ((PageStatusFragment)object).showContentView();
        object3 = object2;
        object3 = (Collection)object2;
        if (object3 != null && !(bl2 = object3.isEmpty())) {
            ((TransferSelectListFragment)object).V0((List)object2);
        } else {
            object2 = ((TransferSelectListFragment)object).h;
            if (object2 != null) {
                object = ((TransferSelectListFragment)object).D0();
                ((BaseQuickAdapter)object2).Y0((View)object);
            }
        }
        return Unit.a;
    }

    private static final void N0(TransferSelectListFragment transferSelectListFragment, BaseQuickAdapter object, View view, int n8) {
        boolean bl;
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl2 = object instanceof DownloadBean;
        object = bl2 ? (DownloadBean)object : null;
        if (object != null && (bl2 = ((DownloadBean)object).isSeriesCollection()) == (bl = true)) {
            transferSelectListFragment.S0((DownloadBean)object);
        } else {
            transferSelectListFragment.R0((DownloadBean)object, view, n8);
        }
    }

    private static final void O0(TransferSelectListFragment transferSelectListFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        int n9 = view.getId();
        int n10 = R$id.v_more;
        if (n9 == n10) {
            n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof DownloadBean;
            object = n9 != 0 ? (DownloadBean)object : null;
            transferSelectListFragment.R0((DownloadBean)object, view, n8);
        }
    }

    private static final void P0(TransferSelectListFragment transferSelectListFragment) {
        transferSelectListFragment.u0();
    }

    private static final Unit Q0(TransferSelectListFragment object, Boolean object2) {
        object2 = ((TransferSelectListFragment)object).h;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                boolean bl2;
                DownloadBean downloadBean = (DownloadBean)object2.next();
                boolean bl3 = downloadBean.isSeriesCollection();
                if (bl3 == (bl2 = true)) {
                    Iterator iterator = ((Iterable)downloadBean.getSeriesList()).iterator();
                    while (bl2 = iterator.hasNext()) {
                        DownloadBean downloadBean2 = (DownloadBean)iterator.next();
                        downloadBean2.setCheck(false);
                    }
                }
                downloadBean.setCheck(false);
            }
        }
        if ((object = ((TransferSelectListFragment)object).h) != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void R0(DownloadBean downloadBean, View object, int n8) {
        int n9;
        String string2;
        int n10;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        int n11;
        int n12;
        Object object6;
        block25: {
            block27: {
                Throwable throwable2;
                block22: {
                    block21: {
                        int n13;
                        block20: {
                            int n14;
                            int n15;
                            block26: {
                                block23: {
                                    block24: {
                                        block18: {
                                            boolean bl;
                                            n15 = 1;
                                            object6 = com.transsion.baseui.util.c.a;
                                            n12 = ((View)object).getId();
                                            long l8 = 500L;
                                            if ((n12 = (int)(((c)object6).a(n12, l8) ? 1 : 0)) != 0) {
                                                return;
                                            }
                                            object = this.v0().a0();
                                            object6 = "status_send";
                                            ((b0)object).q(object6);
                                            object = this.v0();
                                            n11 = this.g;
                                            object = ((DownloadViewModel)object).f0(n11);
                                            if (object == null || (object = (List)((LiveData)object).f()) == null) {
                                                object = new ArrayList();
                                            }
                                            if (downloadBean == null || (n11 = (int)(downloadBean.isCheck() ? 1 : 0)) != n15) break block23;
                                            object6 = DownloadUtil.a;
                                            n11 = ((DownloadUtil)object6).C(downloadBean) ? 1 : 0;
                                            if (n11 != 0) break block24;
                                            object6 = object;
                                            object6 = ((Iterable)object).iterator();
                                            while (bl = object6.hasNext()) {
                                                object4 = object5 = object6.next();
                                                object4 = (DownloadBean)object5;
                                                boolean bl2 = Intrinsics.c(object4, downloadBean);
                                                if (!bl2) continue;
                                                break block18;
                                            }
                                            bl = false;
                                            object5 = null;
                                        }
                                        if (object5 == null) {
                                            object.add(downloadBean);
                                        }
                                        object6 = DownloadUtil.a;
                                        ((DownloadUtil)object6).I(n15 != 0, downloadBean);
                                        object3 = this.v0();
                                        n11 = this.g;
                                        object3 = ((DownloadViewModel)object3).f0(n11);
                                        if (object3 != null) {
                                            ((b0)object3).q(object);
                                        }
                                        break block25;
                                    }
                                    n11 = 0;
                                    object6 = null;
                                    downloadBean.setCheck(false);
                                    object5 = object.iterator();
                                    n13 = 0;
                                    object4 = null;
                                    break block26;
                                }
                                if (downloadBean != null) {
                                    downloadBean.setCheck(n15 != 0);
                                }
                                if (downloadBean != null) {
                                    object.add(downloadBean);
                                    object6 = DownloadUtil.a;
                                    ((DownloadUtil)object6).I(n15 != 0, downloadBean);
                                    object3 = this.v0();
                                    n11 = this.g;
                                    object3 = ((DownloadViewModel)object3).f0(n11);
                                    if (object3 != null) {
                                        ((b0)object3).q(object);
                                    }
                                }
                                break block25;
                            }
                            while ((n14 = object5.hasNext()) != 0) {
                                object2 = (DownloadBean)object5.next();
                                n10 = ((DownloadBean)object2).isSeries();
                                if (n10 == n15) {
                                    String string3;
                                    string2 = ((DownloadBean)object2).getSubjectId();
                                    n10 = Intrinsics.c(string2, string3 = downloadBean.getSubjectId()) ? 1 : 0;
                                    if (n10 != 0 && (n10 = ((DownloadBean)object2).getResolution()) == (n9 = downloadBean.getResolution()) && (n10 = ((DownloadBean)object2).getEp()) == (n9 = downloadBean.getEp()) && (n14 = ((DownloadBean)object2).getSe()) == (n10 = downloadBean.getSe())) {
                                        n14 = n15;
                                    } else {
                                        n14 = 0;
                                        object2 = null;
                                    }
                                } else {
                                    object2 = ((DownloadBean)object2).getResourceId();
                                    string2 = downloadBean.getResourceId();
                                    n14 = Intrinsics.c(object2, string2);
                                }
                                if (n14 == 0) {
                                    n13 += n15;
                                    continue;
                                }
                                break block20;
                            }
                            n13 = -1;
                        }
                        try {
                            object3 = Result.Companion;
                            if (n13 < 0) break block21;
                            object.remove(n13);
                        }
                        catch (Throwable throwable2) {
                            break block22;
                        }
                    }
                    object3 = Unit.a;
                    Result.constructor-impl(object3);
                    break block27;
                }
                object5 = Result.Companion;
                object3 = ResultKt.a(throwable2);
                Result.constructor-impl(object3);
            }
            DownloadUtil.a.I(false, downloadBean);
            object3 = this.v0();
            n11 = this.g;
            object3 = ((DownloadViewModel)object3).f0(n11);
            if (object3 != null) {
                ((b0)object3).q(object);
            }
        }
        object3 = this.v0().h0();
        n11 = DownloadUtil.a.w((List)object);
        object6 = n11;
        ((b0)object3).q(object6);
        object5 = lg.a.a;
        object4 = this.a;
        n12 = object.size();
        object3 = new StringBuilder();
        object6 = "onItemCheckClick selectedList size:";
        ((StringBuilder)object3).append((String)object6);
        ((StringBuilder)object3).append(n12);
        object2 = ((StringBuilder)object3).toString();
        n9 = 4;
        n10 = 0;
        string2 = null;
        a$a.f((a$a)object5, (String)object4, (String)object2, false, n9, null);
        object = this.h;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n8, downloadBean);
        }
    }

    private final void S0(DownloadBean downloadBean) {
        b0 b02 = this.v0().c0();
        Boolean bl = Boolean.TRUE;
        b02.q(bl);
        this.v0().b0().q(downloadBean);
    }

    private static final void T0(TransferSelectListFragment object, Map object2) {
        Intrinsics.h(object2, "result");
        object2 = com.transsion.baselib.helper.e.a;
        Context context = ((Fragment)object).requireContext();
        boolean bl = ((e)object2).c(context);
        if (bl) {
            ((PageStatusFragment)object).showLoadingView();
            object = ((TransferSelectListFragment)object).A0();
            bl = true;
            ((LocalFileViewModel)object).j(bl);
        } else {
            ((TransferSelectListFragment)object).U0();
        }
    }

    private final void U0() {
        x0 x02 = this.h;
        if (x02 != null) {
            View view = this.y0();
            x02.Y0(view);
        }
    }

    private final void V0(List collection) {
        int n8;
        int n9;
        Object object = (m0)this.getMViewBinding();
        if (object != null && (object = ((m0)object).c) != null && (n9 = ((SwipeRefreshLayout)object).isRefreshing()) == (n8 = 1) && (object = (m0)this.getMViewBinding()) != null && (object = ((m0)object).c) != null) {
            n8 = 0;
            ((SwipeRefreshLayout)object).setRefreshing(false);
        }
        a$a a$a = lg.a.a;
        String string2 = this.a;
        n9 = this.g;
        n8 = collection.size();
        Object object2 = this.h;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n10 = object2.size();
            object2 = n10;
        } else {
            boolean bl = false;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "updateList tabIndex:";
        stringBuilder.append(string3);
        stringBuilder.append(n9);
        stringBuilder.append(", size:");
        stringBuilder.append(n8);
        stringBuilder.append(", curSize:");
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        int n11 = 4;
        stringBuilder = null;
        a$a.f(a$a, string2, (String)object2, false, n11, null);
        object = this.h;
        if (object != null) {
            collection = this.C0((List)collection);
            ((BaseQuickAdapter)object).n1(collection);
        }
    }

    private final String getPageName() {
        Object object;
        String string2;
        int n8 = this.g;
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    string2 = this.f;
                    object = Locale.ROOT;
                    string2 = string2.toLowerCase((Locale)object);
                    object = "toLowerCase(...)";
                    Intrinsics.g(string2, (String)object);
                } else {
                    string2 = "received";
                }
            } else {
                string2 = "all";
            }
        } else {
            string2 = "mb";
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("transfer_tab_");
        ((StringBuilder)object).append(string2);
        return ((StringBuilder)object).toString();
    }

    public static /* synthetic */ Unit j0(TransferSelectListFragment transferSelectListFragment) {
        return TransferSelectListFragment.z0(transferSelectListFragment);
    }

    public static /* synthetic */ Unit k0(TransferSelectListFragment transferSelectListFragment, List list2) {
        return TransferSelectListFragment.J0(transferSelectListFragment, list2);
    }

    public static /* synthetic */ void l0(TransferSelectListFragment transferSelectListFragment) {
        TransferSelectListFragment.P0(transferSelectListFragment);
    }

    public static /* synthetic */ void m0(TransferSelectListFragment transferSelectListFragment, Map map2) {
        TransferSelectListFragment.T0(transferSelectListFragment, map2);
    }

    public static /* synthetic */ Unit n0(TransferSelectListFragment transferSelectListFragment, List list2) {
        return TransferSelectListFragment.M0(transferSelectListFragment, list2);
    }

    public static /* synthetic */ Unit o0(TransferSelectListFragment transferSelectListFragment, DownloadBean downloadBean) {
        return TransferSelectListFragment.H0(transferSelectListFragment, downloadBean);
    }

    public static /* synthetic */ Unit p0(TransferSelectListFragment transferSelectListFragment, Boolean bl) {
        return TransferSelectListFragment.Q0(transferSelectListFragment, bl);
    }

    public static /* synthetic */ void q0(TransferSelectListFragment transferSelectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TransferSelectListFragment.N0(transferSelectListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void r0(TransferSelectListFragment transferSelectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        TransferSelectListFragment.O0(transferSelectListFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit s0(TransferSelectListFragment transferSelectListFragment, List list2) {
        return TransferSelectListFragment.G0(transferSelectListFragment, list2);
    }

    public static /* synthetic */ Unit t0(TransferSelectListFragment transferSelectListFragment) {
        return TransferSelectListFragment.x0(transferSelectListFragment);
    }

    private final void u0() {
        this.loadDefaultData();
    }

    private final DownloadViewModel v0() {
        return (DownloadViewModel)this.b.getValue();
    }

    private final View w0() {
        View view = this.e;
        if (view == null) {
            Object object = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object, string2);
            view = new StateView((Context)object);
            object = view.getContext();
            int n8 = R$string.download_no_historical_tips;
            String string3 = ((Context)object).getString(n8);
            String string4 = "getString(...)";
            Intrinsics.g(string3, string4);
            int n9 = 2;
            String string5 = "";
            object = view;
            ((StateView)view).showData(4, n9, false, string5, string3);
            object = view.getContext();
            n8 = R$string.download_empty_find_free_source;
            object = ((Context)object).getString(n8);
            Intrinsics.g(object, string4);
            ((StateView)view).setReTryTxt((String)object);
            object = new y7(this);
            ((StateView)view).retry((Function0)object);
            this.e = view;
        }
        view = this.e;
        Intrinsics.e(view);
        return view;
    }

    private static final Unit x0(TransferSelectListFragment object) {
        Navigator navigator = TheRouter.c("/home/movieFilter");
        int n8 = 2;
        navigator = navigator.F("tabId", n8);
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, n8, null);
        return Unit.a;
    }

    private final View y0() {
        Object object = this.e;
        if (object == null) {
            object = a0.a;
            boolean bl = ((a0)object).a();
            if (bl) {
                bl = false;
                object = super.getEmptyView(false);
            } else {
                Object object2 = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(object2, string2);
                object = new StateView((Context)object2);
                int n8 = R$mipmap.ic_no_permission;
                ((StateView)object).updateNoContentResId(n8);
                object2 = Utils.a();
                int n9 = R$string.download_file_permission_tips;
                String string3 = ((Context)object2).getString(n9);
                String string4 = "getString(...)";
                Intrinsics.g(string3, string4);
                int n10 = 2;
                String string5 = "";
                object2 = object;
                ((StateView)object).showData(4, n10, false, string5, string3);
                object2 = Utils.a();
                n9 = R$string.download_no_permission_btn;
                object2 = ((Context)object2).getString(n9);
                Intrinsics.g(object2, string4);
                ((StateView)object).setReTryTxt((String)object2);
                object2 = new h8(this);
                ((StateView)object).retry((Function0)object2);
            }
            this.e = object;
        }
        object = this.e;
        Intrinsics.e(object);
        return object;
    }

    private static final Unit z0(TransferSelectListFragment object) {
        boolean bl;
        String[] stringArray = ((Fragment)object).getActivity();
        if (stringArray != null && !(bl = stringArray.isFinishing()) && !(bl = stringArray.isDestroyed())) {
            a0 a02 = a0.a;
            boolean bl2 = a02.p((Activity)stringArray);
            if (bl2) {
                a02.x();
            } else {
                object = ((TransferSelectListFragment)object).i;
                stringArray = com.transsion.baselib.helper.e.a.a();
                ((androidx.activity.result.b)object).a(stringArray);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    public m0 E0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = m0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getEmptyDescText() {
        String string2;
        int n8 = this.g;
        String string3 = "getString(...)";
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    n8 = R$string.download_no_local_file_tips_2;
                    string2 = this.getString(n8);
                    Intrinsics.g(string2, string3);
                } else {
                    n8 = R$string.download_transfer_received_empty_tips;
                    string2 = this.getString(n8);
                    Intrinsics.g(string2, string3);
                }
            } else {
                n8 = R$string.download_no_local_file_tips_2;
                string2 = this.getString(n8);
                Intrinsics.g(string2, string3);
            }
        } else {
            n8 = R$string.newcomer_guide_download_tips;
            string2 = this.getString(n8);
            Intrinsics.g(string2, string3);
        }
        return string2;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        int n8;
        Object object;
        Object object2;
        Object object3;
        int n9;
        int n10 = this.g;
        if (n10 != 0 && n10 != (n9 = 2) && (n10 = (int)(((a0)(object3 = a0.a)).a() ? 1 : 0)) == 0) {
            this.U0();
        }
        if ((object3 = (m0)this.getMViewBinding()) != null && (object3 = ((m0)object3).b) != null) {
            object2 = this.requireContext();
            object = new NpaLinearLayoutManager((Context)object2);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object);
            object2 = new ArrayList();
            this.h = object = new x0((List)object2);
            object2 = new x7(this);
            ((BaseQuickAdapter)object).w1((d)object2);
            n8 = R$id.v_more;
            object2 = new int[]{n8};
            ((BaseQuickAdapter)object).l((int[])object2);
            object2 = new z7(this);
            ((BaseQuickAdapter)object).s1((p6.b)object2);
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object3 = (m0)this.getMViewBinding()) != null && (object3 = ((m0)object3).c) != null) {
            object = ((View)object3).getContext();
            n8 = R$color.bg_01;
            n9 = androidx.core.content.b.getColor((Context)object, n8);
            ((SwipeRefreshLayout)object3).setProgressBackgroundColorSchemeColor(n9);
            object = ((View)object3).getContext();
            n8 = R$color.main_gradient_center;
            n9 = androidx.core.content.b.getColor((Context)object, n8);
            object2 = ((View)object3).getContext();
            int n11 = R$color.main_gradient_start;
            n8 = androidx.core.content.b.getColor((Context)object2, n11);
            object = new int[]{n9, n8};
            ((SwipeRefreshLayout)object3).setColorSchemeColors((int[])object);
            object = new a8(this);
            ((SwipeRefreshLayout)object3).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
    }

    public void initViewModel() {
        int n8 = this.g;
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    this.K0();
                } else {
                    this.L0();
                }
            } else {
                this.I0();
            }
        } else {
            this.F0();
        }
        b0 b02 = this.v0().e0();
        c8 c82 = new c8(this);
        TransferSelectListFragment$b transferSelectListFragment$b = new TransferSelectListFragment$b(c82);
        b02.j(this, transferSelectListFragment$b);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        boolean bl = this.g;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                boolean bl3 = 2 != 0;
                if (bl == bl3) {
                    TransferReceivedViewModel transferReceivedViewModel = this.B0();
                    transferReceivedViewModel.h(bl2);
                }
            } else {
                LocalFileViewModel localFileViewModel = this.A0();
                localFileViewModel.j(bl2);
            }
        } else {
            DownloadViewModel downloadViewModel = this.v0();
            downloadViewModel.M(bl2);
        }
    }

    public b newLogViewConfig() {
        String string2 = this.getPageName();
        b b9 = new b(string2, false, 2, null);
        return b9;
    }

    public void onHiddenChanged(boolean bl) {
        boolean bl2;
        super.onHiddenChanged(bl);
        if (!bl) {
            this.loadDefaultData();
        }
        if (bl2 = this.isResumed()) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public void receiveArguments() {
        int n8;
        String string2;
        super.receiveArguments();
        Object object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "extra_download_out_file_tab_name")) == null) {
            object = "";
        }
        this.f = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_page_index";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.g = n8;
    }

    public void retryLoadData() {
    }
}

