package com.transsnet.downloader.fragment;

import android.app.Application;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import py.s;
import r6.f;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J)\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/transsnet/downloader/fragment/TransferReceivedListFragment;", "Lcom/transsnet/downloader/fragment/LocalFileBaseFragment;", "<init>", "()V", "Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;", "entity", "", "y1", "(Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;)V", "", "position", "s1", "(Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;I)V", "z1", "initViewData", "tabIndex", "Y0", "(Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;II)V", "initViewModel", "D0", "", "getEmptyDescText", "()Ljava/lang/String;", "", "T0", "()Z", "getPageName", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "k", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class TransferReceivedListFragment extends LocalFileBaseFragment {

    /* renamed from: k  reason: collision with root package name */
    public static final a f71169k = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {
        b() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() != null && childAdapterPosition == 0) {
                rect.top = a0.a(12.0f);
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71170a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71170a = function1;
        }

        public final Function a() {
            return this.f71170a;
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
            this.f71170a.invoke(obj);
        }
    }

    private final void s1(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int i11) {
        t1 unused = k.d(v.a(this), y0.b(), (CoroutineStart) null, new TransferReceivedListFragment$deleteItem$1(historicalPlayRecordMultipleEntity, this, (Continuation<? super TransferReceivedListFragment$deleteItem$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void t1(TransferReceivedListFragment transferReceivedListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object obj = baseQuickAdapter.getData().get(i11);
        if (obj instanceof HistoricalPlayRecordMultipleEntity) {
            historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) obj;
        } else {
            historicalPlayRecordMultipleEntity = null;
        }
        transferReceivedListFragment.y1(historicalPlayRecordMultipleEntity);
    }

    /* access modifiers changed from: private */
    public static final void u1(TransferReceivedListFragment transferReceivedListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object obj = baseQuickAdapter.getData().get(i11);
        if (obj instanceof HistoricalPlayRecordMultipleEntity) {
            historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) obj;
        } else {
            historicalPlayRecordMultipleEntity = null;
        }
        transferReceivedListFragment.Y0(historicalPlayRecordMultipleEntity, i11, 2);
    }

    /* access modifiers changed from: private */
    public static final Unit v1(TransferReceivedListFragment transferReceivedListFragment, List list) {
        List<Object> data;
        SwipeRefreshLayout swipeRefreshLayout;
        s sVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        s sVar2 = (s) transferReceivedListFragment.getMViewBinding();
        if (!(sVar2 == null || (swipeRefreshLayout = sVar2.f76624c) == null || !swipeRefreshLayout.isRefreshing() || (sVar = (s) transferReceivedListFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = sVar.f76624c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        transferReceivedListFragment.showContentView();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            com.transsnet.downloader.adapter.a F0 = transferReceivedListFragment.F0();
            if (!(F0 == null || (data = F0.getData()) == null)) {
                data.clear();
            }
            com.transsnet.downloader.adapter.a F02 = transferReceivedListFragment.F0();
            if (F02 != null) {
                F02.n1(collection);
            }
            transferReceivedListFragment.z1();
        } else {
            com.transsnet.downloader.adapter.a F03 = transferReceivedListFragment.F0();
            if (F03 != null) {
                F03.n1(collection);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w1(TransferReceivedListFragment transferReceivedListFragment, int i11, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int i12, String str, String str2) {
        String str3;
        HistoricalPlayRecordBean historical;
        DownloadBean video;
        Intrinsics.h(str, "<unused var>");
        if (Intrinsics.c(str2, "transfer_file_2_mb")) {
            transferReceivedListFragment.E0().J().q(1);
            transferReceivedListFragment.E0().j0().q(Integer.valueOf(i11));
        } else if (Intrinsics.c(str2, RequestParameters.SUBRESOURCE_DELETE)) {
            DownloadConfirmDialog.a aVar = DownloadConfirmDialog.f70732i;
            String string = Utils.a().getString(R$string.cancel);
            String string2 = Utils.a().getString(R$string.delete);
            Application a11 = Utils.a();
            int i13 = R$string.download_delete_tips;
            if (historicalPlayRecordMultipleEntity == null || (historical = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video = historical.getVideo()) == null) {
                str3 = null;
            } else {
                str3 = video.getFileName();
            }
            DownloadConfirmDialog a12 = aVar.a(string, string2, a11.getString(i13, new Object[]{str3}), (String) null);
            a12.s0(new w7(transferReceivedListFragment, historicalPlayRecordMultipleEntity, i12));
            a12.l0(transferReceivedListFragment, "confirm_Dialog");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x1(TransferReceivedListFragment transferReceivedListFragment, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int i11, boolean z10) {
        if (z10) {
            transferReceivedListFragment.s1(historicalPlayRecordMultipleEntity, i11);
        }
        return Unit.f74408a;
    }

    private final void y1(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i11;
        HistoricalPlayRecordBean historical;
        DownloadBean video;
        HistoricalPlayRecordBean historical2;
        DownloadBean video2;
        HistoricalPlayRecordBean historical3;
        DownloadBean video3;
        HistoricalPlayRecordBean historical4;
        DownloadBean video4;
        HistoricalPlayRecordBean historical5;
        DownloadBean video5;
        HistoricalPlayRecordBean historical6;
        DownloadBean video6;
        HistoricalPlayRecordBean historical7;
        DownloadBean video7;
        HistoricalPlayRecordBean historical8;
        DownloadBean video8;
        Navigator c11 = TheRouter.c("/video/detail");
        if (historicalPlayRecordMultipleEntity == null || (historical8 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video8 = historical8.getVideo()) == null) {
            str = null;
        } else {
            str = video8.getPath();
        }
        Navigator K = c11.K("extra_local_path", str);
        if (historicalPlayRecordMultipleEntity == null || (historical7 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video7 = historical7.getVideo()) == null) {
            str2 = null;
        } else {
            str2 = video7.getUrl();
        }
        Navigator K2 = K.K("extra_url", str2);
        if (historicalPlayRecordMultipleEntity == null || (historical6 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video6 = historical6.getVideo()) == null) {
            str3 = null;
        } else {
            str3 = video6.getResourceId();
        }
        Navigator K3 = K2.K("extra_resource_id", str3);
        if (historicalPlayRecordMultipleEntity == null || (historical5 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video5 = historical5.getVideo()) == null) {
            str4 = null;
        } else {
            str4 = video5.getSubjectId();
        }
        Navigator K4 = K3.K("extra_subject_id", str4);
        if (historicalPlayRecordMultipleEntity == null || (historical4 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video4 = historical4.getVideo()) == null) {
            str5 = null;
        } else {
            str5 = video4.getName();
        }
        Navigator K5 = K4.K("extra_name", str5);
        if (historicalPlayRecordMultipleEntity == null || (historical3 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video3 = historical3.getVideo()) == null) {
            str6 = null;
        } else {
            str6 = video3.getPostId();
        }
        Navigator K6 = K5.K("extra_post_id", str6).K("extra_page_from", getPageName());
        int i12 = 0;
        if (historicalPlayRecordMultipleEntity == null || (historical2 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video2 = historical2.getVideo()) == null) {
            i11 = 0;
        } else {
            i11 = video2.getVideoHeight();
        }
        Navigator F = K6.F("extra_height", i11);
        if (!(historicalPlayRecordMultipleEntity == null || (historical = historicalPlayRecordMultipleEntity.getHistorical()) == null || (video = historical.getVideo()) == null)) {
            i12 = video.getVideoWidth();
        }
        Navigator.x(F.F("extra_width", i12), getActivity(), (bg.c) null, 2, (Object) null);
    }

    private final void z1() {
        com.transsnet.downloader.adapter.a F0 = F0();
        if (F0 != null) {
            F0.Y0(getEmptyView(false));
        }
    }

    public void D0() {
        G0().S();
    }

    public boolean T0() {
        return true;
    }

    public void Y0(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int i11, int i12) {
        DownloadMoreDialog a11 = DownloadMoreDialog.f70744h.a(CollectionsKt.q(new Pair(Utils.a().getString(R$string.download_transfer_tips), "transfer_file_2_mb"), new Pair(Utils.a().getString(R$string.delete), RequestParameters.SUBRESOURCE_DELETE)));
        a11.t0(new v7(this, i12, historicalPlayRecordMultipleEntity));
        a11.l0(this, "DownloadMoreDialog");
    }

    public String getEmptyDescText() {
        String string = getString(R$string.download_transfer_received_empty_tips);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public String getPageName() {
        return "file_manager_tab_received";
    }

    public void initViewData() {
        RecyclerView recyclerView;
        f h02;
        TitleLayout titleLayout;
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (titleLayout = sVar.f76625d) == null)) {
            titleLayout.setVisibility(8);
        }
        com.transsnet.downloader.adapter.a F0 = F0();
        if (!(F0 == null || (h02 = F0.h0()) == null)) {
            h02.z(false);
        }
        s sVar2 = (s) getMViewBinding();
        if (sVar2 != null && (recyclerView = sVar2.f76623b) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
            com.transsnet.downloader.adapter.a aVar = new com.transsnet.downloader.adapter.a(T0());
            aVar.w1(new s7(this));
            aVar.l(R$id.ivTopRightCornerPoint);
            aVar.s1(new t7(this));
            b1(aVar);
            recyclerView.setAdapter(F0());
            recyclerView.addItemDecoration(new b());
        }
    }

    public void initViewModel() {
        G0().T().j(this, new c(new u7(this)));
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }
}
