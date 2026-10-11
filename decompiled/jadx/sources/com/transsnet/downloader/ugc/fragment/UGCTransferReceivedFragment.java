package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import bg.c;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCTransferReceivedFragment;", "Lcom/transsnet/downloader/ugc/fragment/UGCStaggeredListBaseFragment;", "<init>", "()V", "", "loadData", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "list", "v1", "(Ljava/util/List;)V", "entity", "p1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "initViewModel", "initListener", "bean", "Landroid/view/View;", "view", "", "position", "S0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "", "isShowTitleLayout", "getEmptyView", "(Z)Landroid/view/View;", "", "E0", "()Ljava/lang/String;", "Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "l", "Lkotlin/Lazy;", "r1", "()Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "mTransferViewModel", "m", "Landroid/view/View;", "mEmptyView", "n", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCTransferReceivedFragment extends UGCStaggeredListBaseFragment {

    /* renamed from: n  reason: collision with root package name */
    public static final a f71757n = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f71758l = FragmentViewModelLazyKt.a(this, Reflection.b(TransferReceivedViewModel.class), new UGCTransferReceivedFragment$special$$inlined$activityViewModels$default$1(this), new UGCTransferReceivedFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: m  reason: collision with root package name */
    private View f71759m;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCTransferReceivedFragment a() {
            return new UGCTransferReceivedFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71760a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71760a = function1;
        }

        public final Function a() {
            return this.f71760a;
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
            this.f71760a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        TransferReceivedViewModel.i(r1(), false, 1, (Object) null);
    }

    private final void p1(DownloadBean downloadBean) {
        t1 unused = k.d(v.a(this), y0.b(), (CoroutineStart) null, new UGCTransferReceivedFragment$deleteItem$1(downloadBean, this, (Continuation<? super UGCTransferReceivedFragment$deleteItem$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit q1(UGCTransferReceivedFragment uGCTransferReceivedFragment) {
        Navigator.x(TheRouter.c("/download/transfer"), uGCTransferReceivedFragment.requireContext(), (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final TransferReceivedViewModel r1() {
        return (TransferReceivedViewModel) this.f71758l.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit s1(UGCTransferReceivedFragment uGCTransferReceivedFragment, List list) {
        uGCTransferReceivedFragment.v1(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, UGCTransferReceivedFragment uGCTransferReceivedFragment, int i11, String str, String str2) {
        Intrinsics.h(str, "<unused var>");
        if (Intrinsics.c(str2, "transfer_file_2_mb")) {
            Navigator.x(TheRouter.c("/download/transfer"), downloadMoreDialog.requireContext(), (c) null, 2, (Object) null);
        } else if (Intrinsics.c(str2, RequestParameters.SUBRESOURCE_DELETE)) {
            DownloadConfirmDialog a11 = DownloadConfirmDialog.f70732i.a(Utils.a().getString(R$string.cancel), Utils.a().getString(R$string.delete), Utils.a().getString(R$string.download_delete_tips, new Object[]{downloadBean.getTitleName()}), (String) null);
            a11.s0(new c1(uGCTransferReceivedFragment, downloadBean));
            a11.l0(uGCTransferReceivedFragment, "confirm_Dialog");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u1(UGCTransferReceivedFragment uGCTransferReceivedFragment, DownloadBean downloadBean, boolean z10) {
        if (z10) {
            uGCTransferReceivedFragment.p1(downloadBean);
        }
        return Unit.f74408a;
    }

    private final void v1(List<DownloadBean> list) {
        ArrayList arrayList = new ArrayList();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            arrayList.add(c.d.f71598a);
        } else {
            String C0 = C0();
            if (!Intrinsics.c(C0, "ugc_home")) {
                Intrinsics.c(C0, "ugc_sub");
            } else if (list.size() > 3) {
                list = list.subList(0, 3);
            }
            for (DownloadBean bVar : list) {
                arrayList.add(new c.b(bVar));
            }
        }
        a1(arrayList);
        UGCDownloadStaggeredAdapter D0 = D0();
        if (D0 != null) {
            D0.n1(arrayList);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig == null || !logViewConfig.i()) {
            u0();
            hj.b logViewConfig2 = getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
        }
        b1();
    }

    public String E0() {
        String str;
        if (Intrinsics.c(C0(), "ugc_sub")) {
            str = "/download/ugc_my_downloaded";
        } else {
            str = "/download/ugc_downloaded";
        }
        return str + "_received";
    }

    public void S0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadMoreDialog a11 = DownloadMoreDialog.f70744h.a(CollectionsKt.q(new Pair(Utils.a().getString(R$string.download_transfer_tips), "transfer_file_2_mb"), new Pair(Utils.a().getString(R$string.delete), RequestParameters.SUBRESOURCE_DELETE)));
        a11.t0(new b1(a11, downloadBean, this));
        a11.l0(this, "DownloadMoreDialog");
    }

    public View getEmptyView(boolean z10) {
        if (this.f71759m == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            StateView stateView = new StateView(requireContext);
            String string = Utils.a().getString(R$string.download_transfer_received_empty_tips);
            Intrinsics.g(string, "getString(...)");
            stateView.showData(4, 6, false, "", string);
            String string2 = Utils.a().getString(R$string.download_empty_transfer_tips);
            Intrinsics.g(string2, "getString(...)");
            stateView.setReTryTxt(string2);
            stateView.retry(new a1(this));
            this.f71759m = stateView;
        }
        View view = this.f71759m;
        Intrinsics.e(view);
        return view;
    }

    public void initListener() {
        super.initListener();
    }

    public void initViewModel() {
        super.initViewModel();
        r1().j().j(this, new b(new z0(this)));
    }
}
