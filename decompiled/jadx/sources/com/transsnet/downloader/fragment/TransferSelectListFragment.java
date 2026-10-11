package com.transsnet.downloader.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.mbridge.msdk.MBridgeConstans;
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
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.x0;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import f.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import py.m0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u0000 ^2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u001d\u0010\u000e\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010 J\u0017\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010\u001eJ\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u001cH\u0016¢\u0006\u0004\b.\u0010\u001eJ\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010\u0004J\u0017\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u00020)H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0004J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u001c8\u0002XD¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010A\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0002¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0002¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010:R\u0016\u0010S\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR.\u0010]\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001c Z*\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010Y0Y0X8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/transsnet/downloader/fragment/TransferSelectListFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lpy/m0;", "<init>", "()V", "", "F0", "I0", "L0", "K0", "u0", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "V0", "(Ljava/util/List;)V", "C0", "(Ljava/util/List;)Ljava/util/List;", "data", "S0", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "Landroid/view/View;", "view", "", "position", "R0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "U0", "", "getPageName", "()Ljava/lang/String;", "y0", "()Landroid/view/View;", "D0", "w0", "Landroid/view/LayoutInflater;", "inflater", "E0", "(Landroid/view/LayoutInflater;)Lpy/m0;", "receiveArguments", "getPageStateLayoutTitle", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewData", "getEmptyDescText", "initViewModel", "initListener", "retryLoadData", "hidden", "onHiddenChanged", "(Z)V", "loadDefaultData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "Ljava/lang/String;", "TAG", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "b", "Lkotlin/Lazy;", "v0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "c", "A0", "()Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "mLocalFileViewModel", "Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "d", "B0", "()Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "mTransferViewModel", "e", "Landroid/view/View;", "mEmptyView", "f", "tabName", "g", "I", "tabIndex", "Lcom/transsnet/downloader/adapter/x0;", "h", "Lcom/transsnet/downloader/adapter/x0;", "transferSelectAdapter", "Landroidx/activity/result/b;", "", "kotlin.jvm.PlatformType", "i", "Landroidx/activity/result/b;", "requestMultiplePermission", "j", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TransferSelectListFragment extends PageStatusFragment<m0> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f71171j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f71172a = TransferBottomToolsView.TAG;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f71173b = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new TransferSelectListFragment$special$$inlined$activityViewModels$default$1(this), new TransferSelectListFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f71174c = FragmentViewModelLazyKt.a(this, Reflection.b(LocalFileViewModel.class), new TransferSelectListFragment$special$$inlined$activityViewModels$default$3(this), new TransferSelectListFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f71175d = FragmentViewModelLazyKt.a(this, Reflection.b(TransferReceivedViewModel.class), new TransferSelectListFragment$special$$inlined$activityViewModels$default$5(this), new TransferSelectListFragment$special$$inlined$activityViewModels$default$6(this));

    /* renamed from: e  reason: collision with root package name */
    private View f71176e;

    /* renamed from: f  reason: collision with root package name */
    private String f71177f = "";

    /* renamed from: g  reason: collision with root package name */
    private int f71178g;

    /* renamed from: h  reason: collision with root package name */
    private x0 f71179h;

    /* renamed from: i  reason: collision with root package name */
    private final androidx.activity.result.b f71180i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransferSelectListFragment a(int i11, String str) {
            Intrinsics.h(str, "tabName");
            TransferSelectListFragment transferSelectListFragment = new TransferSelectListFragment();
            transferSelectListFragment.setArguments(d.b(TuplesKt.a("extra_download_out_file_tab_name", str), TuplesKt.a("extra_page_index", Integer.valueOf(i11))));
            return transferSelectListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71181a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71181a = function1;
        }

        public final Function a() {
            return this.f71181a;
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
            this.f71181a.invoke(obj);
        }
    }

    public TransferSelectListFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new h(), new b8(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f71180i = registerForActivityResult;
    }

    private final LocalFileViewModel A0() {
        return (LocalFileViewModel) this.f71174c.getValue();
    }

    private final TransferReceivedViewModel B0() {
        return (TransferReceivedViewModel) this.f71175d.getValue();
    }

    private final List C0(List list) {
        List<Object> data;
        Object obj;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DownloadBean downloadBean = (DownloadBean) it.next();
            x0 x0Var = this.f71179h;
            if (!(x0Var == null || (data = x0Var.getData()) == null)) {
                Iterator it2 = data.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    DownloadBean downloadBean2 = (DownloadBean) obj;
                    if (!downloadBean2.isInnerRes()) {
                        if (Intrinsics.c(downloadBean2.getPath(), downloadBean.getPath()) && Intrinsics.c(downloadBean2.getResourceId(), downloadBean.getResourceId())) {
                            break;
                        }
                    } else if (Intrinsics.c(downloadBean2.getSubjectId(), downloadBean.getSubjectId()) && downloadBean2.getResolution() == downloadBean.getResolution() && downloadBean2.getEp() == downloadBean.getEp() && downloadBean2.getSe() == downloadBean.getSe()) {
                        break;
                    }
                }
                DownloadBean downloadBean3 = (DownloadBean) obj;
                if (downloadBean3 != null) {
                    arrayList.add(downloadBean3);
                }
            }
            arrayList.add(downloadBean);
        }
        return arrayList;
    }

    private final View D0() {
        if (this.f71176e == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            StateView stateView = new StateView(requireContext);
            String string = Utils.a().getString(R$string.download_transfer_received_empty_tips);
            Intrinsics.g(string, "getString(...)");
            stateView.showData(2, 2, false, "", string);
            this.f71176e = stateView;
        }
        View view = this.f71176e;
        Intrinsics.e(view);
        return view;
    }

    private final void F0() {
        v0().O().j(this, new b(new d8(this)));
        v0().i0().j(this, new b(new e8(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit G0(TransferSelectListFragment transferSelectListFragment, List list) {
        SwipeRefreshLayout swipeRefreshLayout;
        m0 m0Var;
        SwipeRefreshLayout swipeRefreshLayout2;
        m0 m0Var2 = (m0) transferSelectListFragment.getMViewBinding();
        if (!(m0Var2 == null || (swipeRefreshLayout = m0Var2.f76564c) == null || !swipeRefreshLayout.isRefreshing() || (m0Var = (m0) transferSelectListFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = m0Var.f76564c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            x0 x0Var = transferSelectListFragment.f71179h;
            if (x0Var != null) {
                x0Var.Y0(transferSelectListFragment.w0());
            }
        } else {
            transferSelectListFragment.V0(CollectionsKt.U0(collection));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit H0(TransferSelectListFragment transferSelectListFragment, DownloadBean downloadBean) {
        List<Object> data;
        x0 x0Var = transferSelectListFragment.f71179h;
        if (!(x0Var == null || (data = x0Var.getData()) == null)) {
            Iterator<Object> it = data.iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                DownloadBean downloadBean2 = (DownloadBean) it.next();
                String str = null;
                boolean z10 = true;
                if (downloadBean2.isInnerRes()) {
                    String subjectId = downloadBean2.getSubjectId();
                    if (downloadBean != null) {
                        str = downloadBean.getSubjectId();
                    }
                    if (!Intrinsics.c(subjectId, str) || downloadBean == null || downloadBean2.getResolution() != downloadBean.getResolution() || downloadBean == null || downloadBean2.getEp() != downloadBean.getEp() || downloadBean == null || downloadBean2.getSe() != downloadBean.getSe()) {
                        z10 = false;
                    }
                } else {
                    String resourceId = downloadBean2.getResourceId();
                    if (downloadBean != null) {
                        str = downloadBean.getResourceId();
                    }
                    z10 = Intrinsics.c(resourceId, str);
                }
                if (z10) {
                    break;
                }
                i11++;
            }
            if (i11 >= 0) {
                a.C0299a.f(lg.a.f27369a, transferSelectListFragment.f71172a, "外部列表，刷新index:" + i11, false, 4, (Object) null);
                x0 x0Var2 = transferSelectListFragment.f71179h;
                if (x0Var2 != null) {
                    x0Var2.notifyItemChanged(i11, downloadBean);
                }
            }
        }
        return Unit.f74408a;
    }

    private final void I0() {
        A0().i().j(this, new b(new g8(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit J0(TransferSelectListFragment transferSelectListFragment, List list) {
        Integer num;
        SwipeRefreshLayout swipeRefreshLayout;
        m0 m0Var;
        SwipeRefreshLayout swipeRefreshLayout2;
        m0 m0Var2 = (m0) transferSelectListFragment.getMViewBinding();
        if (!(m0Var2 == null || (swipeRefreshLayout = m0Var2.f76564c) == null || !swipeRefreshLayout.isRefreshing() || (m0Var = (m0) transferSelectListFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = m0Var.f76564c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = transferSelectListFragment.f71172a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, str, "获取到外部数据all:" + num, false, 4, (Object) null);
        transferSelectListFragment.showContentView();
        if (!a0.f72043a.a()) {
            transferSelectListFragment.U0();
            return Unit.f74408a;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            x0 x0Var = transferSelectListFragment.f71179h;
            if (x0Var != null) {
                x0Var.Y0(transferSelectListFragment.y0());
            }
            return Unit.f74408a;
        }
        transferSelectListFragment.V0(list);
        return Unit.f74408a;
    }

    private final void L0() {
        B0().j().j(this, new b(new f8(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit M0(TransferSelectListFragment transferSelectListFragment, List list) {
        SwipeRefreshLayout swipeRefreshLayout;
        m0 m0Var;
        SwipeRefreshLayout swipeRefreshLayout2;
        m0 m0Var2 = (m0) transferSelectListFragment.getMViewBinding();
        if (!(m0Var2 == null || (swipeRefreshLayout = m0Var2.f76564c) == null || !swipeRefreshLayout.isRefreshing() || (m0Var = (m0) transferSelectListFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = m0Var.f76564c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        transferSelectListFragment.showContentView();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            x0 x0Var = transferSelectListFragment.f71179h;
            if (x0Var != null) {
                x0Var.Y0(transferSelectListFragment.D0());
            }
        } else {
            transferSelectListFragment.V0(list);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void N0(TransferSelectListFragment transferSelectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        DownloadBean downloadBean;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof DownloadBean) {
            downloadBean = (DownloadBean) item;
        } else {
            downloadBean = null;
        }
        if (downloadBean == null || !downloadBean.isSeriesCollection()) {
            transferSelectListFragment.R0(downloadBean, view, i11);
        } else {
            transferSelectListFragment.S0(downloadBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(TransferSelectListFragment transferSelectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        DownloadBean downloadBean;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (view.getId() == R$id.v_more) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof DownloadBean) {
                downloadBean = (DownloadBean) item;
            } else {
                downloadBean = null;
            }
            transferSelectListFragment.R0(downloadBean, view, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(TransferSelectListFragment transferSelectListFragment) {
        transferSelectListFragment.u0();
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(TransferSelectListFragment transferSelectListFragment, Boolean bool) {
        List<Object> data;
        x0 x0Var = transferSelectListFragment.f71179h;
        if (!(x0Var == null || (data = x0Var.getData()) == null)) {
            Iterator it = data.iterator();
            while (it.hasNext()) {
                DownloadBean downloadBean = (DownloadBean) it.next();
                if (downloadBean.isSeriesCollection()) {
                    for (DownloadBean check : downloadBean.getSeriesList()) {
                        check.setCheck(false);
                    }
                }
                downloadBean.setCheck(false);
            }
        }
        x0 x0Var2 = transferSelectListFragment.f71179h;
        if (x0Var2 != null) {
            x0Var2.notifyDataSetChanged();
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        r0 = kotlin.Result.Companion;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00dc, code lost:
        if (r3 < 0) goto L_0x00e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00de, code lost:
        r10.remove(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e4, code lost:
        kotlin.Result.m1constructorimpl(kotlin.Unit.f74408a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ea, code lost:
        r2 = kotlin.Result.Companion;
        kotlin.Result.m1constructorimpl(kotlin.ResultKt.a(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void R0(com.transsion.baselib.db.download.DownloadBean r9, android.view.View r10, int r11) {
        /*
            r8 = this;
            r0 = 1
            com.transsion.baseui.util.c r1 = com.transsion.baseui.util.c.f52699a
            int r10 = r10.getId()
            r2 = 500(0x1f4, double:2.47E-321)
            boolean r10 = r1.a(r10, r2)
            if (r10 == 0) goto L_0x0010
            return
        L_0x0010:
            com.transsnet.downloader.viewmodel.DownloadViewModel r10 = r8.v0()
            androidx.lifecycle.b0 r10 = r10.a0()
            java.lang.String r1 = "status_send"
            r10.q(r1)
            com.transsnet.downloader.viewmodel.DownloadViewModel r10 = r8.v0()
            int r1 = r8.f71178g
            androidx.lifecycle.b0 r10 = r10.f0(r1)
            if (r10 == 0) goto L_0x0031
            java.lang.Object r10 = r10.f()
            java.util.List r10 = (java.util.List) r10
            if (r10 != 0) goto L_0x0036
        L_0x0031:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L_0x0036:
            if (r9 == 0) goto L_0x0108
            boolean r1 = r9.isCheck()
            if (r1 != r0) goto L_0x0108
            com.transsnet.downloader.util.DownloadUtil r1 = com.transsnet.downloader.util.DownloadUtil.f2283a
            boolean r1 = r1.C(r9)
            if (r1 != 0) goto L_0x007d
            r1 = r10
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x004d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0061
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r9)
            if (r3 == 0) goto L_0x004d
            goto L_0x0062
        L_0x0061:
            r2 = 0
        L_0x0062:
            if (r2 != 0) goto L_0x0067
            r10.add(r9)
        L_0x0067:
            com.transsnet.downloader.util.DownloadUtil r1 = com.transsnet.downloader.util.DownloadUtil.f2283a
            r1.I(r0, r9)
            com.transsnet.downloader.viewmodel.DownloadViewModel r0 = r8.v0()
            int r1 = r8.f71178g
            androidx.lifecycle.b0 r0 = r0.f0(r1)
            if (r0 == 0) goto L_0x0126
            r0.q(r10)
            goto L_0x0126
        L_0x007d:
            r1 = 0
            r9.setCheck(r1)
            java.util.Iterator r2 = r10.iterator()
            r3 = r1
        L_0x0086:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00d9
            java.lang.Object r4 = r2.next()
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            boolean r5 = r4.isSeries()
            if (r5 != r0) goto L_0x00c8
            java.lang.String r5 = r4.getSubjectId()
            java.lang.String r6 = r9.getSubjectId()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            if (r5 == 0) goto L_0x00c6
            int r5 = r4.getResolution()
            int r6 = r9.getResolution()
            if (r5 != r6) goto L_0x00c6
            int r5 = r4.getEp()
            int r6 = r9.getEp()
            if (r5 != r6) goto L_0x00c6
            int r4 = r4.getSe()
            int r5 = r9.getSe()
            if (r4 != r5) goto L_0x00c6
            r4 = r0
            goto L_0x00d4
        L_0x00c6:
            r4 = r1
            goto L_0x00d4
        L_0x00c8:
            java.lang.String r4 = r4.getResourceId()
            java.lang.String r5 = r9.getResourceId()
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
        L_0x00d4:
            if (r4 == 0) goto L_0x00d7
            goto L_0x00da
        L_0x00d7:
            int r3 = r3 + r0
            goto L_0x0086
        L_0x00d9:
            r3 = -1
        L_0x00da:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x00e2 }
            if (r3 < 0) goto L_0x00e4
            r10.remove(r3)     // Catch:{ all -> 0x00e2 }
            goto L_0x00e4
        L_0x00e2:
            r0 = move-exception
            goto L_0x00ea
        L_0x00e4:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x00e2 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x00e2 }
            goto L_0x00f3
        L_0x00ea:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x00f3:
            com.transsnet.downloader.util.DownloadUtil r0 = com.transsnet.downloader.util.DownloadUtil.f2283a
            r0.I(r1, r9)
            com.transsnet.downloader.viewmodel.DownloadViewModel r0 = r8.v0()
            int r1 = r8.f71178g
            androidx.lifecycle.b0 r0 = r0.f0(r1)
            if (r0 == 0) goto L_0x0126
            r0.q(r10)
            goto L_0x0126
        L_0x0108:
            if (r9 == 0) goto L_0x010d
            r9.setCheck(r0)
        L_0x010d:
            if (r9 == 0) goto L_0x0126
            r10.add(r9)
            com.transsnet.downloader.util.DownloadUtil r1 = com.transsnet.downloader.util.DownloadUtil.f2283a
            r1.I(r0, r9)
            com.transsnet.downloader.viewmodel.DownloadViewModel r0 = r8.v0()
            int r1 = r8.f71178g
            androidx.lifecycle.b0 r0 = r0.f0(r1)
            if (r0 == 0) goto L_0x0126
            r0.q(r10)
        L_0x0126:
            com.transsnet.downloader.viewmodel.DownloadViewModel r0 = r8.v0()
            androidx.lifecycle.b0 r0 = r0.h0()
            com.transsnet.downloader.util.DownloadUtil r1 = com.transsnet.downloader.util.DownloadUtil.f2283a
            int r1 = r1.w(r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.q(r1)
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r3 = r8.f71172a
            int r10 = r10.size()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "onItemCheckClick selectedList size:"
            r0.append(r1)
            r0.append(r10)
            java.lang.String r4 = r0.toString()
            r6 = 4
            r7 = 0
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            com.transsnet.downloader.adapter.x0 r10 = r8.f71179h
            if (r10 == 0) goto L_0x0161
            r10.notifyItemChanged(r11, r9)
        L_0x0161:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.TransferSelectListFragment.R0(com.transsion.baselib.db.download.DownloadBean, android.view.View, int):void");
    }

    private final void S0(DownloadBean downloadBean) {
        v0().c0().q(Boolean.TRUE);
        v0().b0().q(downloadBean);
    }

    /* access modifiers changed from: private */
    public static final void T0(TransferSelectListFragment transferSelectListFragment, Map map) {
        Intrinsics.h(map, "result");
        if (e.f52519a.c(transferSelectListFragment.requireContext())) {
            transferSelectListFragment.showLoadingView();
            transferSelectListFragment.A0().j(true);
            return;
        }
        transferSelectListFragment.U0();
    }

    private final void U0() {
        x0 x0Var = this.f71179h;
        if (x0Var != null) {
            x0Var.Y0(y0());
        }
    }

    private final void V0(List list) {
        Integer num;
        List<Object> data;
        SwipeRefreshLayout swipeRefreshLayout;
        m0 m0Var;
        SwipeRefreshLayout swipeRefreshLayout2;
        m0 m0Var2 = (m0) getMViewBinding();
        if (!(m0Var2 == null || (swipeRefreshLayout = m0Var2.f76564c) == null || !swipeRefreshLayout.isRefreshing() || (m0Var = (m0) getMViewBinding()) == null || (swipeRefreshLayout2 = m0Var.f76564c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71172a;
        int i11 = this.f71178g;
        int size = list.size();
        x0 x0Var = this.f71179h;
        if (x0Var == null || (data = x0Var.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data.size());
        }
        a.C0299a.f(aVar, str, "updateList tabIndex:" + i11 + ", size:" + size + ", curSize:" + num, false, 4, (Object) null);
        x0 x0Var2 = this.f71179h;
        if (x0Var2 != null) {
            x0Var2.n1(C0(list));
        }
    }

    private final String getPageName() {
        String str;
        int i11 = this.f71178g;
        if (i11 == 0) {
            str = "mb";
        } else if (i11 == 1) {
            str = IntegrationConstants.NAVIGATION_BAR_ALL_ACTION;
        } else if (i11 != 2) {
            str = this.f71177f.toLowerCase(Locale.ROOT);
            Intrinsics.g(str, "toLowerCase(...)");
        } else {
            str = "received";
        }
        return "transfer_tab_" + str;
    }

    private final void u0() {
        loadDefaultData();
    }

    private final DownloadViewModel v0() {
        return (DownloadViewModel) this.f71173b.getValue();
    }

    private final View w0() {
        if (this.f71176e == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            StateView stateView = new StateView(requireContext);
            String string = stateView.getContext().getString(R$string.download_no_historical_tips);
            Intrinsics.g(string, "getString(...)");
            stateView.showData(4, 2, false, "", string);
            String string2 = stateView.getContext().getString(R$string.download_empty_find_free_source);
            Intrinsics.g(string2, "getString(...)");
            stateView.setReTryTxt(string2);
            stateView.retry(new y7(this));
            this.f71176e = stateView;
        }
        View view = this.f71176e;
        Intrinsics.e(view);
        return view;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(TransferSelectListFragment transferSelectListFragment) {
        Navigator.x(TheRouter.c("/home/movieFilter").F("tabId", 2), transferSelectListFragment.requireContext(), (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final View y0() {
        StateView stateView;
        if (this.f71176e == null) {
            if (a0.f72043a.a()) {
                stateView = super.getEmptyView(false);
            } else {
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                StateView stateView2 = new StateView(requireContext);
                stateView2.updateNoContentResId(R$mipmap.ic_no_permission);
                String string = Utils.a().getString(R$string.download_file_permission_tips);
                Intrinsics.g(string, "getString(...)");
                stateView2.showData(4, 2, false, "", string);
                String string2 = Utils.a().getString(R$string.download_no_permission_btn);
                Intrinsics.g(string2, "getString(...)");
                stateView2.setReTryTxt(string2);
                stateView2.retry(new h8(this));
                stateView = stateView2;
            }
            this.f71176e = stateView;
        }
        View view = this.f71176e;
        Intrinsics.e(view);
        return view;
    }

    /* access modifiers changed from: private */
    public static final Unit z0(TransferSelectListFragment transferSelectListFragment) {
        FragmentActivity activity = transferSelectListFragment.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return Unit.f74408a;
        }
        a0 a0Var = a0.f72043a;
        if (a0Var.p(activity)) {
            a0Var.x();
        } else {
            transferSelectListFragment.f71180i.a(e.f52519a.a());
        }
        return Unit.f74408a;
    }

    /* renamed from: E0 */
    public m0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        m0 c11 = m0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getEmptyDescText() {
        int i11 = this.f71178g;
        if (i11 == 0) {
            String string = getString(R$string.newcomer_guide_download_tips);
            Intrinsics.g(string, "getString(...)");
            return string;
        } else if (i11 == 1) {
            String string2 = getString(R$string.download_no_local_file_tips_2);
            Intrinsics.g(string2, "getString(...)");
            return string2;
        } else if (i11 != 2) {
            String string3 = getString(R$string.download_no_local_file_tips_2);
            Intrinsics.g(string3, "getString(...)");
            return string3;
        } else {
            String string4 = getString(R$string.download_transfer_received_empty_tips);
            Intrinsics.g(string4, "getString(...)");
            return string4;
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        SwipeRefreshLayout swipeRefreshLayout;
        RecyclerView recyclerView;
        int i11 = this.f71178g;
        if (!(i11 == 0 || i11 == 2 || a0.f72043a.a())) {
            U0();
        }
        m0 m0Var = (m0) getMViewBinding();
        if (!(m0Var == null || (recyclerView = m0Var.f76563b) == null)) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
            x0 x0Var = new x0(new ArrayList());
            this.f71179h = x0Var;
            x0Var.w1(new x7(this));
            x0Var.l(R$id.v_more);
            x0Var.s1(new z7(this));
            recyclerView.setAdapter(x0Var);
        }
        m0 m0Var2 = (m0) getMViewBinding();
        if (m0Var2 != null && (swipeRefreshLayout = m0Var2.f76564c) != null) {
            swipeRefreshLayout.setProgressBackgroundColorSchemeColor(androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.bg_01));
            swipeRefreshLayout.setColorSchemeColors(androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.main_gradient_center), androidx.core.content.b.getColor(swipeRefreshLayout.getContext(), R$color.main_gradient_start));
            swipeRefreshLayout.setOnRefreshListener(new a8(this));
        }
    }

    public void initViewModel() {
        int i11 = this.f71178g;
        if (i11 == 0) {
            F0();
        } else if (i11 == 1) {
            I0();
        } else if (i11 != 2) {
            K0();
        } else {
            L0();
        }
        v0().e0().j(this, new b(new c8(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        int i11 = this.f71178g;
        if (i11 == 0) {
            v0().M(true);
        } else if (i11 == 1) {
            A0().j(true);
        } else if (i11 == 2) {
            B0().h(true);
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            loadDefaultData();
        }
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void receiveArguments() {
        String str;
        int i11;
        super.receiveArguments();
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("extra_download_out_file_tab_name")) == null) {
            str = "";
        }
        this.f71177f = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i11 = arguments2.getInt("extra_page_index");
        } else {
            i11 = 0;
        }
        this.f71178g = i11;
    }

    private final void K0() {
    }

    public void initListener() {
    }

    public void retryLoadData() {
    }
}
