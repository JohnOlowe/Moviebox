package com.transsnet.downloader.fragment;

import ak.g;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import my.e;
import py.s;
import r6.f;
import uh.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J%\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0007J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0007J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0007J\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0017H\u0016¢\u0006\u0004\b$\u0010%J!\u0010*\u001a\u00020\t2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u0010%J\u0011\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0007J)\u00109\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0012H\u0016¢\u0006\u0004\b9\u0010:J/\u0010=\u001a\u00020\t2\u000e\u0010<\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030;2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0017H\u0016¢\u0006\u0004\b?\u0010%J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u0004R$\u0010I\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001b\u0010O\u001a\u00020J8FX\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8DX\u0002¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010SR\"\u0010W\u001a\u00020\u00058\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010\u0007\"\u0004\bX\u0010\u000bR\u0016\u0010Z\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010VR\u001b\u0010_\u001a\u00020[8BX\u0002¢\u0006\f\n\u0004\b\\\u0010L\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0002¢\u0006\f\n\u0004\ba\u0010L\u001a\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lcom/transsnet/downloader/fragment/AllHistoricalPlayRecordFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lpy/s;", "<init>", "()V", "", "U0", "()Z", "visibility", "", "e1", "(Z)V", "g1", "isAll", "Lkotlin/Function0;", "clear", "c1", "(ZLkotlin/jvm/functions/Function0;)V", "", "position", "C0", "(I)V", "A0", "", "title", "B0", "(Ljava/lang/String;)V", "M0", "initAd", "isAudioShowNoNetworkLayout", "isMonitorNetworkState", "isShowPageStateLayoutTitle", "Landroid/view/LayoutInflater;", "inflater", "H0", "(Landroid/view/LayoutInflater;)Lpy/s;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViewData", "initViewModel", "initListener", "retryLoadData", "loadDefaultData", "getEmptyDescText", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "T0", "Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;", "entity", "tabIndex", "Y0", "(Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;II)V", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "V0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Landroid/view/View;I)V", "getPageName", "D0", "onDestroy", "Lcom/transsnet/downloader/adapter/a;", "a", "Lcom/transsnet/downloader/adapter/a;", "F0", "()Lcom/transsnet/downloader/adapter/a;", "b1", "(Lcom/transsnet/downloader/adapter/a;)V", "mAllHistoricalPlayRecordAdapter", "Lcom/transsnet/downloader/viewmodel/HistoricalPlayRecordViewModel;", "b", "Lkotlin/Lazy;", "G0", "()Lcom/transsnet/downloader/viewmodel/HistoricalPlayRecordViewModel;", "mViewModel", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "c", "E0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "d", "Z", "isRequestPermissionFirst", "setRequestPermissionFirst", "e", "isRefreshAll", "Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "f", "getVideoDetailPlayDao", "()Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "videoDetailPlayDao", "Lcom/transsion/baselib/db/video/UGCVideoDetailPlayDao;", "g", "getUgcVideoDetailPlayDao", "()Lcom/transsion/baselib/db/video/UGCVideoDetailPlayDao;", "ugcVideoDetailPlayDao", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "h", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public class AllHistoricalPlayRecordFragment extends PageStatusFragment<s> {

    /* renamed from: a  reason: collision with root package name */
    private com.transsnet.downloader.adapter.a f70845a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f70846b = FragmentViewModelLazyKt.a(this, Reflection.b(HistoricalPlayRecordViewModel.class), new AllHistoricalPlayRecordFragment$special$$inlined$activityViewModels$default$1(this), new AllHistoricalPlayRecordFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f70847c = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new AllHistoricalPlayRecordFragment$special$$inlined$activityViewModels$default$3(this), new AllHistoricalPlayRecordFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: d  reason: collision with root package name */
    private boolean f70848d = true;

    /* renamed from: e  reason: collision with root package name */
    private boolean f70849e = true;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f70850f = LazyKt.b(new o());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f70851g = LazyKt.b(new p());

    /* renamed from: h  reason: collision with root package name */
    private BiddingListManager f70852h;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f70853a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70853a = function1;
        }

        public final Function a() {
            return this.f70853a;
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
            this.f70853a.invoke(obj);
        }
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [kotlin.Unit] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void A0() {
        /*
            r4 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0010 }
            com.transsnet.downloader.adapter.a r0 = r4.f70845a     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x0012
            java.util.List r0 = r0.getData()     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x0012
            r0.clear()     // Catch:{ all -> 0x0010 }
            goto L_0x0012
        L_0x0010:
            r0 = move-exception
            goto L_0x004a
        L_0x0012:
            com.transsnet.downloader.adapter.a r0 = r4.f70845a     // Catch:{ all -> 0x0010 }
            r1 = 0
            if (r0 == 0) goto L_0x001a
            r0.n1(r1)     // Catch:{ all -> 0x0010 }
        L_0x001a:
            r0 = 0
            r4.e1(r0)     // Catch:{ all -> 0x0010 }
            androidx.fragment.app.FragmentActivity r2 = r4.getActivity()     // Catch:{ all -> 0x0010 }
            if (r2 == 0) goto L_0x0046
            com.transsnet.downloader.adapter.a r3 = r4.f70845a     // Catch:{ all -> 0x0010 }
            if (r3 == 0) goto L_0x002f
            android.view.View r0 = r4.getEmptyView(r0)     // Catch:{ all -> 0x0010 }
            r3.Y0(r0)     // Catch:{ all -> 0x0010 }
        L_0x002f:
            r0 = -1
            r2.setResult(r0)     // Catch:{ all -> 0x0010 }
            uh.b$a r0 = uh.b.f35468a     // Catch:{ all -> 0x0010 }
            android.content.Context r2 = r4.getContext()     // Catch:{ all -> 0x0010 }
            if (r2 == 0) goto L_0x0041
            int r1 = com.transsnet.downloader.R$string.download_watch_history_cleared     // Catch:{ all -> 0x0010 }
            java.lang.String r1 = r2.getString(r1)     // Catch:{ all -> 0x0010 }
        L_0x0041:
            r0.e(r1)     // Catch:{ all -> 0x0010 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0010 }
        L_0x0046:
            kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x0010 }
            goto L_0x0053
        L_0x004a:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment.A0():void");
    }

    private final void B0(String str) {
        String str2;
        List<Object> data;
        List<Object> data2;
        FragmentActivity activity;
        if (!(getActivity() == null || (activity = getActivity()) == null)) {
            activity.setResult(-1);
        }
        b.a aVar = b.f35468a;
        Context context = getContext();
        if (context != null) {
            str2 = context.getString(R$string.download_delete_success);
        } else {
            str2 = null;
        }
        aVar.e(str2);
        com.transsnet.downloader.adapter.a aVar2 = this.f70845a;
        if (aVar2 != null && (data = aVar2.getData()) != null) {
            int i11 = 0;
            int i12 = 0;
            HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = null;
            int i13 = 0;
            for (Object next : data) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity2 = (HistoricalPlayRecordMultipleEntity) next;
                if (TextUtils.equals(historicalPlayRecordMultipleEntity2.getTitle(), str)) {
                    i11++;
                    i12 = i13;
                    historicalPlayRecordMultipleEntity = historicalPlayRecordMultipleEntity2;
                }
                i13 = i14;
            }
            if (i11 == 1) {
                com.transsnet.downloader.adapter.a aVar3 = this.f70845a;
                if (!(aVar3 == null || (data2 = aVar3.getData()) == null)) {
                    TypeIntrinsics.a(data2).remove(historicalPlayRecordMultipleEntity);
                }
                com.transsnet.downloader.adapter.a aVar4 = this.f70845a;
                if (aVar4 != null) {
                    aVar4.notifyItemRemoved(i12);
                }
            }
        }
    }

    private final void C0(int i11) {
        int i12;
        String str;
        List<Object> data;
        List<Object> data2;
        List<Object> data3;
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        List<Object> data4;
        com.transsnet.downloader.adapter.a aVar = this.f70845a;
        if (aVar == null || (data4 = aVar.getData()) == null) {
            i12 = 0;
        } else {
            i12 = data4.size();
        }
        if (i11 < i12) {
            com.transsnet.downloader.adapter.a aVar2 = this.f70845a;
            if (aVar2 == null || (data3 = aVar2.getData()) == null || (historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) data3.get(i11)) == null) {
                str = null;
            } else {
                str = historicalPlayRecordMultipleEntity.getTitle();
            }
            com.transsnet.downloader.adapter.a aVar3 = this.f70845a;
            if (!(aVar3 == null || (data2 = aVar3.getData()) == null)) {
                HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity2 = (HistoricalPlayRecordMultipleEntity) data2.remove(i11);
            }
            com.transsnet.downloader.adapter.a aVar4 = this.f70845a;
            if (aVar4 != null) {
                aVar4.notifyItemRemoved(i11);
            }
            com.transsnet.downloader.adapter.a aVar5 = this.f70845a;
            if (aVar5 == null || (data = aVar5.getData()) == null || data.size() != 1) {
                B0(str);
                g1();
                return;
            }
            A0();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit I0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
        if (biddingNativeManager != null) {
            HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = new HistoricalPlayRecordMultipleEntity(3, (HistoricalPlayRecordBean) null, (String) null, biddingNativeManager, 6, (DefaultConstructorMarker) null);
            com.transsnet.downloader.adapter.a aVar = allHistoricalPlayRecordFragment.f70845a;
            if (aVar == null || (data = aVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i11 <= i12) {
                com.transsnet.downloader.adapter.a aVar2 = allHistoricalPlayRecordFragment.f70845a;
                if (aVar2 != null) {
                    aVar2.n(i11, historicalPlayRecordMultipleEntity);
                }
            } else {
                com.transsnet.downloader.adapter.a aVar3 = allHistoricalPlayRecordFragment.f70845a;
                if (aVar3 != null) {
                    aVar3.n(i12, historicalPlayRecordMultipleEntity);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void J0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, View view) {
        allHistoricalPlayRecordFragment.c1(true, new d(allHistoricalPlayRecordFragment));
    }

    /* access modifiers changed from: private */
    public static final Unit K0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        allHistoricalPlayRecordFragment.G0().C(new f(allHistoricalPlayRecordFragment));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        allHistoricalPlayRecordFragment.A0();
        return Unit.f74408a;
    }

    private final void M0() {
        b bVar = new b(this);
        String name = e.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, bVar);
    }

    /* access modifiers changed from: private */
    public static final Unit N0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, e eVar) {
        Intrinsics.h(eVar, "it");
        try {
            allHistoricalPlayRecordFragment.f70849e = true;
            HistoricalPlayRecordViewModel.X(allHistoricalPlayRecordFragment.G0(), false, true, 1, (Object) null);
            allHistoricalPlayRecordFragment.showContentView();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void O0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        allHistoricalPlayRecordFragment.V0(baseQuickAdapter, view, i11);
    }

    /* access modifiers changed from: private */
    public static final void P0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        allHistoricalPlayRecordFragment.V0(baseQuickAdapter, view, i11);
    }

    /* access modifiers changed from: private */
    public static final void Q0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        HistoricalPlayRecordViewModel.X(allHistoricalPlayRecordFragment.G0(), false, false, 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit R0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, List list) {
        SwipeRefreshLayout swipeRefreshLayout;
        s sVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        s sVar2 = (s) allHistoricalPlayRecordFragment.getMViewBinding();
        if (!(sVar2 == null || (swipeRefreshLayout = sVar2.f76624c) == null || !swipeRefreshLayout.isRefreshing() || (sVar = (s) allHistoricalPlayRecordFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = sVar.f76624c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        if (!allHistoricalPlayRecordFragment.U0()) {
            return Unit.f74408a;
        }
        allHistoricalPlayRecordFragment.showContentView();
        com.transsnet.downloader.adapter.a aVar = allHistoricalPlayRecordFragment.f70845a;
        if (aVar != null) {
            if (list.isEmpty()) {
                if (aVar.getData().isEmpty()) {
                    aVar.n1((Collection<Object>) null);
                    aVar.Y0(allHistoricalPlayRecordFragment.getEmptyView(false));
                }
                f.u(aVar.h0(), false, 1, (Object) null);
            } else {
                aVar.n1(list);
                aVar.h0().s();
            }
            allHistoricalPlayRecordFragment.G0().Y();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit S0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, List list) {
        SwipeRefreshLayout swipeRefreshLayout;
        s sVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        s sVar2 = (s) allHistoricalPlayRecordFragment.getMViewBinding();
        if (!(sVar2 == null || (swipeRefreshLayout = sVar2.f76624c) == null || !swipeRefreshLayout.isRefreshing() || (sVar = (s) allHistoricalPlayRecordFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = sVar.f76624c) == null)) {
            swipeRefreshLayout2.setRefreshing(false);
        }
        if (!allHistoricalPlayRecordFragment.U0()) {
            return Unit.f74408a;
        }
        allHistoricalPlayRecordFragment.showContentView();
        com.transsnet.downloader.adapter.a aVar = allHistoricalPlayRecordFragment.f70845a;
        if (aVar != null) {
            if (list.isEmpty()) {
                if (aVar.getData().isEmpty()) {
                    allHistoricalPlayRecordFragment.e1(false);
                    aVar.n1((Collection<Object>) null);
                    aVar.Y0(allHistoricalPlayRecordFragment.getEmptyView(false));
                } else {
                    allHistoricalPlayRecordFragment.g1();
                }
                f.u(aVar.h0(), false, 1, (Object) null);
            } else {
                if (allHistoricalPlayRecordFragment.f70849e) {
                    aVar.n1(list);
                    aVar.h0().s();
                } else {
                    ArrayList arrayList = new ArrayList();
                    List<Object> data = aVar.getData();
                    Intrinsics.e(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) it.next();
                        if (!data.contains(historicalPlayRecordMultipleEntity)) {
                            arrayList.add(historicalPlayRecordMultipleEntity);
                        }
                    }
                    aVar.q(arrayList);
                    aVar.h0().s();
                }
                allHistoricalPlayRecordFragment.g1();
            }
            allHistoricalPlayRecordFragment.f70849e = false;
            allHistoricalPlayRecordFragment.G0().Y();
        }
        return Unit.f74408a;
    }

    private final boolean U0() {
        if ((this instanceof LocalFileFragment) || (this instanceof LocalFileSingleTabFragment)) {
            return a0.f72043a.a();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final Unit W0(int i11, BaseQuickAdapter baseQuickAdapter, AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        if (i11 >= baseQuickAdapter.getData().size()) {
            return Unit.f74408a;
        }
        HistoricalPlayRecordViewModel G0 = allHistoricalPlayRecordFragment.G0();
        Object obj = baseQuickAdapter.getData().get(i11);
        if (obj instanceof HistoricalPlayRecordMultipleEntity) {
            historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) obj;
        } else {
            historicalPlayRecordMultipleEntity = null;
        }
        G0.B(historicalPlayRecordMultipleEntity, new g(allHistoricalPlayRecordFragment, i11));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, int i11) {
        allHistoricalPlayRecordFragment.C0(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, int i11, int i12, String str, String str2) {
        Intrinsics.h(str, "<unused var>");
        if (Intrinsics.c(str2, "transfer_file_2_mb")) {
            allHistoricalPlayRecordFragment.E0().J().q(1);
            if (i11 >= 0) {
                allHistoricalPlayRecordFragment.E0().j0().q(Integer.valueOf(i11));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void a1(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        allHistoricalPlayRecordFragment.D0();
    }

    private final void c1(boolean z10, Function0 function0) {
        int i11;
        DownloadConfirmDialog.a aVar = DownloadConfirmDialog.f70732i;
        String string = getString(R$string.cancel);
        String string2 = getString(R$string.confirm);
        Context requireContext = requireContext();
        if (z10) {
            i11 = R$string.clear_all_history_tips;
        } else {
            i11 = R$string.clear_history_tips;
        }
        DownloadConfirmDialog a11 = aVar.a(string, string2, requireContext.getString(i11), (String) null);
        a11.s0(new h(function0));
        a11.k0(getContext(), "confirm_Dialog");
    }

    /* access modifiers changed from: private */
    public static final Unit d1(Function0 function0, boolean z10) {
        if (z10) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    private final void e1(boolean z10) {
        TitleLayout titleLayout;
        ImageView rightImageView;
        int i11;
        s sVar = (s) getMViewBinding();
        if (sVar != null && (titleLayout = sVar.f76625d) != null && (rightImageView = titleLayout.getRightImageView()) != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            rightImageView.setVisibility(i11);
        }
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao f1() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    private final void g1() {
        List<Object> list;
        boolean z10;
        com.transsnet.downloader.adapter.a aVar = this.f70845a;
        if (aVar != null) {
            list = aVar.getData();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        e1(!z10);
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao h1() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    private final void initAd() {
        RecyclerView recyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        s sVar = (s) getMViewBinding();
        if (sVar != null) {
            recyclerView = sVar.f76623b;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        biddingListManager.A(v.a(this));
        biddingListManager.G("ALLHistoricalPlayRecordScene");
        biddingListManager.z(new q(this));
        this.f70852h = biddingListManager;
    }

    public void D0() {
        G0().N();
    }

    /* access modifiers changed from: protected */
    public final DownloadViewModel E0() {
        return (DownloadViewModel) this.f70847c.getValue();
    }

    public final com.transsnet.downloader.adapter.a F0() {
        return this.f70845a;
    }

    public final HistoricalPlayRecordViewModel G0() {
        return (HistoricalPlayRecordViewModel) this.f70846b.getValue();
    }

    /* renamed from: H0 */
    public s getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        s c11 = s.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean T0() {
        return false;
    }

    /* access modifiers changed from: protected */
    public final void V0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean;
        VideoDetailPlayBean videoDetailPlayBean;
        String str;
        DownloadBean video;
        String str2;
        VideoDetailPlayBean streamVideo;
        int i12;
        String str3;
        HistoricalPlayRecordBean historical;
        VideoDetailPlayBean streamVideo2;
        HistoricalPlayRecordBean historical2;
        VideoDetailPlayBean streamVideo3;
        Integer subjectType;
        HistoricalPlayRecordBean historical3;
        VideoDetailPlayBean streamVideo4;
        HistoricalPlayRecordBean historical4;
        HistoricalPlayRecordBean historical5;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (i11 < baseQuickAdapter.getData().size()) {
            boolean z10 = false;
            if (view.getId() == R$id.ivTopRightCornerPoint) {
                c1(false, new e(i11, baseQuickAdapter, this));
            } else if (view.getId() == R$id.historyRoot) {
                Object obj = baseQuickAdapter.getData().get(i11);
                String str4 = null;
                if (obj instanceof HistoricalPlayRecordMultipleEntity) {
                    historicalPlayRecordMultipleEntity = (HistoricalPlayRecordMultipleEntity) obj;
                } else {
                    historicalPlayRecordMultipleEntity = null;
                }
                if (historicalPlayRecordMultipleEntity == null || (historical5 = historicalPlayRecordMultipleEntity.getHistorical()) == null) {
                    uGCVideoDetailPlayBean = null;
                } else {
                    uGCVideoDetailPlayBean = historical5.getUgcVideo();
                }
                if (historicalPlayRecordMultipleEntity == null || (historical4 = historicalPlayRecordMultipleEntity.getHistorical()) == null) {
                    videoDetailPlayBean = null;
                } else {
                    videoDetailPlayBean = historical4.getStreamVideo();
                }
                if (uGCVideoDetailPlayBean != null || (videoDetailPlayBean != null && g.f50097a.b())) {
                    t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new AllHistoricalPlayRecordFragment$onItemClick$2(uGCVideoDetailPlayBean, videoDetailPlayBean, (Continuation<? super AllHistoricalPlayRecordFragment$onItemClick$2>) null), 3, (Object) null);
                    return;
                }
                if (historicalPlayRecordMultipleEntity == null || (historical3 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (streamVideo4 = historical3.getStreamVideo()) == null) {
                    str = null;
                } else {
                    str = streamVideo4.getDownloadFilePath();
                }
                a0 a0Var = a0.f72043a;
                boolean o11 = a0Var.o(str);
                if ((str == null || str.length() == 0 || !o11) && (historicalPlayRecordMultipleEntity == null || historicalPlayRecordMultipleEntity.getType() != 2)) {
                    Navigator c11 = TheRouter.c("/movie/detail");
                    if (historicalPlayRecordMultipleEntity == null || (historical2 = historicalPlayRecordMultipleEntity.getHistorical()) == null || (streamVideo3 = historical2.getStreamVideo()) == null || (subjectType = streamVideo3.getSubjectType()) == null) {
                        i12 = SubjectType.MOVIE.getValue();
                    } else {
                        i12 = subjectType.intValue();
                    }
                    Navigator F = c11.F("subject_type", i12);
                    if (historicalPlayRecordMultipleEntity == null || (historical = historicalPlayRecordMultipleEntity.getHistorical()) == null || (streamVideo2 = historical.getStreamVideo()) == null) {
                        str3 = null;
                    } else {
                        str3 = streamVideo2.getSubjectId();
                    }
                    Navigator.x(F.K("id", str3).K("module_name", getClass().getSimpleName()), requireContext(), (c) null, 2, (Object) null);
                } else if (historicalPlayRecordMultipleEntity.getType() != 2) {
                    HistoricalPlayRecordBean historical6 = historicalPlayRecordMultipleEntity.getHistorical();
                    if (historical6 == null || (streamVideo = historical6.getStreamVideo()) == null || (str2 = streamVideo.getId()) == null) {
                        str2 = "";
                    }
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    FragmentActivity requireActivity = requireActivity();
                    Intrinsics.g(requireActivity, "requireActivity(...)");
                    a11.t0(requireActivity, str2, getPageName());
                } else {
                    HistoricalPlayRecordBean historical7 = historicalPlayRecordMultipleEntity.getHistorical();
                    if (historical7 != null && ((historical7.getType() == 2 || historical7.getType() == 6 || historical7.getType() == 5) && (video = historical7.getVideo()) != null && video.getFileType() == 2)) {
                        DownloadBean video2 = historical7.getVideo();
                        if (video2 != null) {
                            str4 = video2.getPath();
                        }
                        if (!a0Var.o(str4)) {
                            HistoricalPlayRecordBean historical8 = historicalPlayRecordMultipleEntity.getHistorical();
                            if (historical8 != null) {
                                historical8.setLocalFileDelete(Boolean.TRUE);
                            }
                            com.transsnet.downloader.adapter.a aVar = this.f70845a;
                            if (aVar != null) {
                                aVar.notifyItemChanged(i11);
                                return;
                            }
                            return;
                        }
                    }
                    HistoricalPlayRecordBean historical9 = historicalPlayRecordMultipleEntity.getHistorical();
                    if (historical9 != null) {
                        z10 = Intrinsics.c(historical9.isLocalFileDelete(), Boolean.TRUE);
                    }
                    if (z10) {
                        b.f35468a.e(getString(R$string.download_no_local_file_tips));
                    } else {
                        G0().c0(historicalPlayRecordMultipleEntity, requireActivity(), getPageName());
                    }
                }
            }
        }
    }

    public void Y0(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int i11, int i12) {
        DownloadMoreDialog a11 = DownloadMoreDialog.f70744h.a(CollectionsKt.q(new Pair(Utils.a().getString(R$string.download_transfer_tips), "transfer_file_2_mb")));
        a11.t0(new c(this, i12));
        a11.l0(this, "DownloadMoreDialog");
    }

    public final void b1(com.transsnet.downloader.adapter.a aVar) {
        this.f70845a = aVar;
    }

    public String getEmptyDescText() {
        String string = getString(R$string.download_no_historical_tips);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public String getPageName() {
        return "all_historical_page";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        TitleLayout titleLayout;
        s sVar = (s) getMViewBinding();
        if (sVar != null && (titleLayout = sVar.f76625d) != null) {
            titleLayout.setRightView(R$mipmap.ic_history_clear);
            ImageView rightImageView = titleLayout.getRightImageView();
            if (rightImageView != null) {
                e1(false);
                rightImageView.setOnClickListener(new i(this));
            }
        }
    }

    public void initViewData() {
        RecyclerView recyclerView;
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (recyclerView = sVar.f76623b) == null)) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
            com.transsnet.downloader.adapter.a aVar = new com.transsnet.downloader.adapter.a(T0());
            aVar.w1(new l(this));
            aVar.l(R$id.ivTopRightCornerPoint);
            aVar.s1(new m(this));
            if (!(this instanceof LocalFileFragment)) {
                aVar.h0().D(new n(this));
            }
            this.f70845a = aVar;
            recyclerView.setAdapter(aVar);
        }
        initAd();
    }

    public void initViewModel() {
        if (this instanceof LocalFileBaseFragment) {
            G0().J().j(this, new a(new j(this)));
            return;
        }
        G0().I().j(this, new a(new k(this)));
        M0();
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
        HistoricalPlayRecordViewModel.X(G0(), false, false, 3, (Object) null);
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.f70852h;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        SwipeRefreshLayout swipeRefreshLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        s sVar = (s) getMViewBinding();
        if (sVar != null && (swipeRefreshLayout = sVar.f76624c) != null) {
            if (!(this instanceof LocalFileBaseFragment)) {
                swipeRefreshLayout.setEnabled(false);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                swipeRefreshLayout.setProgressBackgroundColorSchemeColor(androidx.core.content.b.getColor(activity, R$color.bg_01));
                swipeRefreshLayout.setColorSchemeColors(androidx.core.content.b.getColor(activity, R$color.main_gradient_center), androidx.core.content.b.getColor(activity, R$color.main_gradient_start));
            }
            swipeRefreshLayout.setOnRefreshListener(new a(this));
        }
    }

    public void retryLoadData() {
    }
}
