package com.transsnet.downloader.fragment;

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
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel;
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

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J'\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/transsnet/downloader/fragment/TransferReceivedFragment;", "Lcom/transsnet/downloader/fragment/DownloadedBaseFragment;", "<init>", "()V", "", "loadData", "Lcom/transsion/baselib/db/download/DownloadBean;", "entity", "n1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "initViewModel", "bean", "Landroid/view/View;", "view", "", "position", "X0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "", "isShowTitleLayout", "getEmptyView", "(Z)Landroid/view/View;", "", "getPageName", "()Ljava/lang/String;", "Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "k", "Lkotlin/Lazy;", "p1", "()Lcom/transsnet/downloader/viewmodel/TransferReceivedViewModel;", "mTransferViewModel", "l", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TransferReceivedFragment extends DownloadedBaseFragment {

    /* renamed from: l  reason: collision with root package name */
    public static final a f71166l = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f71167k = FragmentViewModelLazyKt.a(this, Reflection.b(TransferReceivedViewModel.class), new TransferReceivedFragment$special$$inlined$activityViewModels$default$1(this), new TransferReceivedFragment$special$$inlined$activityViewModels$default$2(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransferReceivedFragment a() {
            return new TransferReceivedFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71168a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71168a = function1;
        }

        public final Function a() {
            return this.f71168a;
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
            this.f71168a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        TransferReceivedViewModel.i(p1(), false, 1, (Object) null);
    }

    private final void n1(DownloadBean downloadBean) {
        t1 unused = k.d(v.a(this), y0.b(), (CoroutineStart) null, new TransferReceivedFragment$deleteItem$1(downloadBean, this, (Continuation<? super TransferReceivedFragment$deleteItem$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit o1(TransferReceivedFragment transferReceivedFragment) {
        Navigator.x(TheRouter.c("/download/transfer"), transferReceivedFragment.requireContext(), (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final TransferReceivedViewModel p1() {
        return (TransferReceivedViewModel) this.f71167k.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit q1(TransferReceivedFragment transferReceivedFragment, List list) {
        transferReceivedFragment.D0(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit r1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, TransferReceivedFragment transferReceivedFragment, int i11, String str, String str2) {
        Intrinsics.h(str, "<unused var>");
        if (Intrinsics.c(str2, "transfer_file_2_mb")) {
            Navigator.x(TheRouter.c("/download/transfer"), downloadMoreDialog.requireContext(), (c) null, 2, (Object) null);
        } else if (Intrinsics.c(str2, RequestParameters.SUBRESOURCE_DELETE)) {
            DownloadConfirmDialog a11 = DownloadConfirmDialog.f70732i.a(Utils.a().getString(R$string.cancel), Utils.a().getString(R$string.delete), Utils.a().getString(R$string.download_delete_tips, new Object[]{downloadBean.getTitleName()}), (String) null);
            a11.s0(new r7(transferReceivedFragment, downloadBean));
            a11.l0(transferReceivedFragment, "confirm_Dialog");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s1(TransferReceivedFragment transferReceivedFragment, DownloadBean downloadBean, boolean z10) {
        if (z10) {
            transferReceivedFragment.n1(downloadBean);
        }
        return Unit.f74408a;
    }

    public void X0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadMoreDialog a11 = DownloadMoreDialog.f70744h.a(CollectionsKt.q(new Pair(Utils.a().getString(R$string.download_transfer_tips), "transfer_file_2_mb"), new Pair(Utils.a().getString(R$string.delete), RequestParameters.SUBRESOURCE_DELETE)));
        a11.t0(new q7(a11, downloadBean, this));
        a11.l0(this, "DownloadMoreDialog");
    }

    public View getEmptyView(boolean z10) {
        if (R0() == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            StateView stateView = new StateView(requireContext);
            String string = Utils.a().getString(R$string.download_transfer_received_empty_tips);
            Intrinsics.g(string, "getString(...)");
            stateView.showData(4, 6, false, "", string);
            String string2 = Utils.a().getString(R$string.download_empty_transfer_tips);
            Intrinsics.g(string2, "getString(...)");
            stateView.setReTryTxt(string2);
            stateView.retry(new p7(this));
            f1(stateView);
        }
        View R0 = R0();
        Intrinsics.e(R0);
        return R0;
    }

    public String getPageName() {
        return "file_manager_tab_received";
    }

    public void initViewModel() {
        super.initViewModel();
        p1().j().j(this, new b(new o7(this)));
    }
}
