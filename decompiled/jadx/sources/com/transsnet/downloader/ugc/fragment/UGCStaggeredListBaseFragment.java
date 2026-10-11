package com.transsnet.downloader.ugc.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.p000enum.BottomTabType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.ugc.activity.UGCMyDownloadsActivity;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil;
import com.transsnet.downloader.ugc.util.e;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel;
import com.transsnet.downloader.ugc.widget.SafeStaggeredGridLayoutManager;
import com.transsnet.downloader.ugc.widget.UGCForyouLoadMoreView;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import py.n0;
import r6.f;

@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0011\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0004J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b(\u0010'J'\u0010)\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b)\u0010'J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0014¢\u0006\u0004\b.\u0010\u0004J'\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b1\u00102J'\u00103\u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b3\u00102J\u001f\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u0002042\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0005H\u0014¢\u0006\u0004\b8\u0010\u0004J\u001f\u00109\u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b9\u0010:J'\u0010;\u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b;\u00102J'\u0010<\u001a\u00020\u00052\u0006\u00100\u001a\u00020/2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b<\u00102J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004J1\u0010B\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u00142\u000e\u0010@\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010?2\b\b\u0002\u0010A\u001a\u00020\u0014H\u0014¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0005H\u0004¢\u0006\u0004\bD\u0010\u0004J\u001d\u0010G\u001a\u00020\u00052\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001a0EH\u0004¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0005H\u0016¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010\u0004J\u0017\u0010L\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u0014H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0005H\u0016¢\u0006\u0004\bN\u0010\u0004J\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0007H&¢\u0006\u0004\bR\u0010\tJ\r\u0010S\u001a\u00020\u0007¢\u0006\u0004\bS\u0010\tJ\u001f\u0010V\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$2\u0006\u0010U\u001a\u00020TH\u0004¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\"2\u0006\u0010X\u001a\u00020\u0014H\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0005H\u0004¢\u0006\u0004\b[\u0010\u0004R\u001a\u0010_\u001a\u00020\u00078\u0004X\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010\tR$\u0010e\u001a\u0004\u0018\u00010*8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010-R\u001b\u0010k\u001a\u00020f8DX\u0002¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001b\u0010p\u001a\u00020l8DX\u0002¢\u0006\f\n\u0004\bm\u0010h\u001a\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020q8DX\u0002¢\u0006\f\n\u0004\br\u0010h\u001a\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00070z8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0017\u0010\u0001\u001a\u00020T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R'\u0010\u0001\u001a\u00020\u00078\u0004@\u0004X\u000e¢\u0006\u0016\n\u0005\b\u0001\u0010]\u001a\u0005\b\u0001\u0010\t\"\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCStaggeredListBaseFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lpy/n0;", "<init>", "()V", "", "initExposureHelper", "", "z0", "()Ljava/lang/String;", "G0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "F0", "(Landroid/view/LayoutInflater;)Lpy/n0;", "getPageStateLayoutTitle", "", "isAudioShowNoNetworkLayout", "()Z", "initViewData", "K0", "Landroidx/recyclerview/widget/DiffUtil$e;", "Lcom/transsnet/downloader/ugc/adapter/c;", "v0", "()Landroidx/recyclerview/widget/DiffUtil$e;", "J0", "Landroidx/recyclerview/widget/RecyclerView$l;", "w0", "()Landroidx/recyclerview/widget/RecyclerView$l;", "item", "Landroid/view/View;", "view", "", "position", "U0", "(Lcom/transsnet/downloader/ugc/adapter/c;Landroid/view/View;I)V", "T0", "V0", "Lcom/transsnet/downloader/ugc/adapter/UGCDownloadStaggeredAdapter;", "adapter", "d1", "(Lcom/transsnet/downloader/ugc/adapter/UGCDownloadStaggeredAdapter;)V", "e1", "Lcom/transsion/baselib/db/download/DownloadBean;", "bean", "R0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "Q0", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "X0", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;I)V", "Z0", "W0", "(Lcom/transsion/baselib/db/download/DownloadBean;I)V", "Y0", "S0", "initViewModel", "hasMore", "", "videos", "isFromCache", "h1", "(ZLjava/util/List;Z)V", "b1", "", "currentList", "a1", "(Ljava/util/List;)V", "initListener", "retryLoadData", "hidden", "onHiddenChanged", "(Z)V", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "E0", "getPageName", "", "progress", "g1", "(IJ)Z", "isShowTitleLayout", "getEmptyView", "(Z)Landroid/view/View;", "u0", "a", "Ljava/lang/String;", "getTAG", "TAG", "b", "Lcom/transsnet/downloader/ugc/adapter/UGCDownloadStaggeredAdapter;", "D0", "()Lcom/transsnet/downloader/ugc/adapter/UGCDownloadStaggeredAdapter;", "setStaggeredAdapter", "staggeredAdapter", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "c", "Lkotlin/Lazy;", "x0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Lcom/transsnet/downloader/ugc/viewmodel/UGCForYouViewModel;", "d", "B0", "()Lcom/transsnet/downloader/ugc/viewmodel/UGCForYouViewModel;", "forYouViewModel", "Lcom/transsnet/downloader/ugc/viewmodel/b;", "e", "A0", "()Lcom/transsnet/downloader/ugc/viewmodel/b;", "forYouCacheViewModel", "Lsj/b;", "f", "Lsj/b;", "exposureHelper", "", "g", "Ljava/util/Set;", "exposedForYouVideoIds", "h", "J", "pageLoadStartTime", "i", "C0", "c1", "(Ljava/lang/String;)V", "modeArg", "j", "Z", "forYouRequested", "k", "isLoadingForYou", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class UGCStaggeredListBaseFragment extends PageStatusFragment<n0> {

    /* renamed from: a  reason: collision with root package name */
    private final String f71744a;

    /* renamed from: b  reason: collision with root package name */
    private UGCDownloadStaggeredAdapter f71745b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f71746c = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new UGCStaggeredListBaseFragment$special$$inlined$activityViewModels$default$1(this), new UGCStaggeredListBaseFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f71747d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f71748e;

    /* renamed from: f  reason: collision with root package name */
    private sj.b f71749f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final Set f71750g;

    /* renamed from: h  reason: collision with root package name */
    private long f71751h;

    /* renamed from: i  reason: collision with root package name */
    private String f71752i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f71753j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f71754k;

    /* compiled from: source */
    public static final class a extends DiffUtil.e {
        a() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(com.transsnet.downloader.ugc.adapter.c cVar, com.transsnet.downloader.ugc.adapter.c cVar2) {
            Intrinsics.h(cVar, "oldItem");
            Intrinsics.h(cVar2, "newItem");
            if ((cVar instanceof c.C0772c) && (cVar2 instanceof c.C0772c)) {
                c.C0772c cVar3 = (c.C0772c) cVar;
                c.C0772c cVar4 = (c.C0772c) cVar2;
                if (cVar3.b().getStatus() == cVar4.b().getStatus() && cVar3.b().getProgress() == cVar4.b().getProgress()) {
                    return true;
                }
            } else if ((cVar instanceof c.b) && (cVar2 instanceof c.b)) {
                c.b bVar = (c.b) cVar;
                c.b bVar2 = (c.b) cVar2;
                if (bVar.b().getStatus() == bVar2.b().getStatus() && bVar.b().getProgress() == bVar2.b().getProgress()) {
                    return true;
                }
            } else if ((cVar instanceof c.e) && (cVar2 instanceof c.e)) {
                return Intrinsics.c(((c.e) cVar).a().getUgcVideoId(), ((c.e) cVar2).a().getUgcVideoId());
            }
            return false;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(com.transsnet.downloader.ugc.adapter.c cVar, com.transsnet.downloader.ugc.adapter.c cVar2) {
            Intrinsics.h(cVar, "oldItem");
            Intrinsics.h(cVar2, "newItem");
            if ((cVar instanceof c.C0772c) && (cVar2 instanceof c.C0772c)) {
                return Intrinsics.c(((c.C0772c) cVar).b().getResourceId(), ((c.C0772c) cVar2).b().getResourceId());
            }
            if ((cVar instanceof c.b) && (cVar2 instanceof c.b)) {
                return Intrinsics.c(((c.b) cVar).b().getResourceId(), ((c.b) cVar2).b().getResourceId());
            }
            if (!(cVar instanceof c.e) || !(cVar2 instanceof c.e)) {
                return false;
            }
            return Intrinsics.c(((c.e) cVar).a().getUgcVideoId(), ((c.e) cVar2).a().getUgcVideoId());
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {
        b() {
        }

        /* JADX WARNING: type inference failed for: r5v2, types: [android.view.ViewGroup$LayoutParams] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void getItemOffsets(android.graphics.Rect r4, android.view.View r5, androidx.recyclerview.widget.RecyclerView r6, androidx.recyclerview.widget.RecyclerView.y r7) {
            /*
                r3 = this;
                java.lang.String r0 = "outRect"
                kotlin.jvm.internal.Intrinsics.h(r4, r0)
                java.lang.String r0 = "view"
                kotlin.jvm.internal.Intrinsics.h(r5, r0)
                java.lang.String r0 = "parent"
                kotlin.jvm.internal.Intrinsics.h(r6, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.Intrinsics.h(r7, r0)
                int r7 = r6.getChildAdapterPosition(r5)
                r0 = -1
                if (r7 != r0) goto L_0x001c
                return
            L_0x001c:
                androidx.recyclerview.widget.RecyclerView$Adapter r0 = r6.getAdapter()
                boolean r1 = r0 instanceof com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter
                r2 = 0
                if (r1 == 0) goto L_0x0028
                com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r0 = (com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter) r0
                goto L_0x0029
            L_0x0028:
                r0 = r2
            L_0x0029:
                if (r0 != 0) goto L_0x002c
                return
            L_0x002c:
                int r1 = r0.getItemCount()
                if (r7 < 0) goto L_0x0084
                if (r7 < r1) goto L_0x0035
                goto L_0x0084
            L_0x0035:
                java.lang.Object r7 = r0.getItem(r7)     // Catch:{ IndexOutOfBoundsException -> 0x0084 }
                com.transsnet.downloader.ugc.adapter.c r7 = (com.transsnet.downloader.ugc.adapter.c) r7     // Catch:{ IndexOutOfBoundsException -> 0x0084 }
                if (r7 != 0) goto L_0x003e
                return
            L_0x003e:
                boolean r7 = r7 instanceof com.transsnet.downloader.ugc.adapter.c.e
                if (r7 == 0) goto L_0x007f
                androidx.recyclerview.widget.RecyclerView$m r6 = r6.getLayoutManager()
                boolean r7 = r6 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
                if (r7 == 0) goto L_0x004d
                androidx.recyclerview.widget.StaggeredGridLayoutManager r6 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r6
                goto L_0x004e
            L_0x004d:
                r6 = r2
            L_0x004e:
                if (r6 != 0) goto L_0x0051
                return
            L_0x0051:
                android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
                boolean r6 = r5 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.b
                if (r6 == 0) goto L_0x005c
                r2 = r5
                androidx.recyclerview.widget.StaggeredGridLayoutManager$b r2 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.b) r2
            L_0x005c:
                if (r2 != 0) goto L_0x005f
                return
            L_0x005f:
                int r5 = r2.a()
                r6 = 12
                int r6 = dk.a.b(r6)
                r7 = 8
                int r7 = dk.a.b(r7)
                if (r5 != 0) goto L_0x0078
                r4.left = r6
                int r7 = r7 / 2
                r4.right = r7
                goto L_0x0084
            L_0x0078:
                int r7 = r7 / 2
                r4.left = r7
                r4.right = r6
                goto L_0x0084
            L_0x007f:
                r5 = 0
                r4.left = r5
                r4.right = r5
            L_0x0084:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment.b.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$y):void");
        }
    }

    /* compiled from: source */
    public static final class c implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCStaggeredListBaseFragment f71755a;

        c(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
            this.f71755a = uGCStaggeredListBaseFragment;
        }

        public void a(int i11, long j11, View view) {
            c.e eVar;
            String ugcVideoId;
            try {
                UGCDownloadStaggeredAdapter D0 = this.f71755a.D0();
                if (D0 == null || i11 < 0) {
                    return;
                }
                if (i11 < D0.getItemCount()) {
                    Object item = D0.getItem(i11);
                    if (item instanceof c.e) {
                        eVar = (c.e) item;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null && (ugcVideoId = eVar.a().getUgcVideoId()) != null && !this.f71755a.f71750g.contains(ugcVideoId)) {
                        this.f71755a.f71750g.add(ugcVideoId);
                        e.f71828a.a(this.f71755a.getPageName(), eVar.a(), i11, j11);
                    }
                }
            } catch (Throwable th2) {
                a.C0299a.k(lg.a.f27369a, this.f71755a.getTAG(), "exposure error", th2, false, 8, (Object) null);
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71756a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71756a = function1;
        }

        public final Function a() {
            return this.f71756a;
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
            this.f71756a.invoke(obj);
        }
    }

    public UGCStaggeredListBaseFragment() {
        String simpleName = getClass().getSimpleName();
        this.f71744a = "UGCStaggered_" + simpleName;
        UGCStaggeredListBaseFragment$special$$inlined$viewModels$default$1 uGCStaggeredListBaseFragment$special$$inlined$viewModels$default$1 = new UGCStaggeredListBaseFragment$special$$inlined$viewModels$default$1(this);
        this.f71747d = FragmentViewModelLazyKt.a(this, Reflection.b(UGCForYouViewModel.class), new UGCStaggeredListBaseFragment$special$$inlined$viewModels$default$2(uGCStaggeredListBaseFragment$special$$inlined$viewModels$default$1), new UGCStaggeredListBaseFragment$special$$inlined$viewModels$default$3(uGCStaggeredListBaseFragment$special$$inlined$viewModels$default$1, this));
        this.f71748e = FragmentViewModelLazyKt.a(this, Reflection.b(com.transsnet.downloader.ugc.viewmodel.b.class), new UGCStaggeredListBaseFragment$special$$inlined$activityViewModels$default$3(this), new UGCStaggeredListBaseFragment$special$$inlined$activityViewModels$default$4(this));
        this.f71750g = new LinkedHashSet();
        this.f71752i = "ugc_home";
    }

    private final void G0() {
        r0 r0Var = new r0(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = LocalVideoEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, r0Var);
        s0 s0Var = new s0(this);
        String name2 = DownloadRefreshEvent.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, s0Var);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: com.transsnet.downloader.ugc.adapter.c$c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.transsnet.downloader.ugc.adapter.c$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: com.transsnet.downloader.ugc.adapter.c$c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: com.transsnet.downloader.ugc.adapter.c$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v22, resolved type: com.transsnet.downloader.ugc.adapter.c$b} */
    /* JADX WARNING: type inference failed for: r0v19, types: [com.transsnet.downloader.ugc.adapter.c] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit H0(com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment r8, com.transsnet.flow.event.sync.event.LocalVideoEvent r9) {
        /*
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = r8.f71744a     // Catch:{ all -> 0x0070 }
            java.lang.String r0 = r9.getResourceId()     // Catch:{ all -> 0x0070 }
            long r3 = r9.getReadProgress()     // Catch:{ all -> 0x0070 }
            boolean r5 = r9.isSeries()     // Catch:{ all -> 0x0070 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0070 }
            r6.<init>()     // Catch:{ all -> 0x0070 }
            java.lang.String r7 = "LocalVideoEvent resourceId:"
            r6.append(r7)     // Catch:{ all -> 0x0070 }
            r6.append(r0)     // Catch:{ all -> 0x0070 }
            java.lang.String r0 = ", readProgress:"
            r6.append(r0)     // Catch:{ all -> 0x0070 }
            r6.append(r3)     // Catch:{ all -> 0x0070 }
            java.lang.String r0 = ", isSeries:"
            r6.append(r0)     // Catch:{ all -> 0x0070 }
            r6.append(r5)     // Catch:{ all -> 0x0070 }
            java.lang.String r3 = r6.toString()     // Catch:{ all -> 0x0070 }
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r0 = r8.f71745b     // Catch:{ all -> 0x0070 }
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L_0x0093
            java.util.List r0 = r0.getData()     // Catch:{ all -> 0x0070 }
            if (r0 == 0) goto L_0x0093
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0070 }
            r3 = r2
        L_0x004d:
            boolean r4 = r0.hasNext()     // Catch:{ all -> 0x0070 }
            if (r4 == 0) goto L_0x0093
            java.lang.Object r4 = r0.next()     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.c r4 = (com.transsnet.downloader.ugc.adapter.c) r4     // Catch:{ all -> 0x0070 }
            boolean r5 = r4 instanceof com.transsnet.downloader.ugc.adapter.c.C0772c     // Catch:{ all -> 0x0070 }
            if (r5 == 0) goto L_0x0074
            com.transsnet.downloader.ugc.adapter.c$c r4 = (com.transsnet.downloader.ugc.adapter.c.C0772c) r4     // Catch:{ all -> 0x0070 }
            com.transsion.baselib.db.download.DownloadBean r4 = r4.b()     // Catch:{ all -> 0x0070 }
            java.lang.String r4 = r4.getResourceId()     // Catch:{ all -> 0x0070 }
            java.lang.String r5 = r9.getResourceId()     // Catch:{ all -> 0x0070 }
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)     // Catch:{ all -> 0x0070 }
            goto L_0x008c
        L_0x0070:
            r9 = move-exception
            r3 = r9
            goto L_0x0160
        L_0x0074:
            boolean r5 = r4 instanceof com.transsnet.downloader.ugc.adapter.c.b     // Catch:{ all -> 0x0070 }
            if (r5 == 0) goto L_0x008b
            com.transsnet.downloader.ugc.adapter.c$b r4 = (com.transsnet.downloader.ugc.adapter.c.b) r4     // Catch:{ all -> 0x0070 }
            com.transsion.baselib.db.download.DownloadBean r4 = r4.b()     // Catch:{ all -> 0x0070 }
            java.lang.String r4 = r4.getResourceId()     // Catch:{ all -> 0x0070 }
            java.lang.String r5 = r9.getResourceId()     // Catch:{ all -> 0x0070 }
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)     // Catch:{ all -> 0x0070 }
            goto L_0x008c
        L_0x008b:
            r4 = r2
        L_0x008c:
            if (r4 == 0) goto L_0x0090
            r1 = r3
            goto L_0x0093
        L_0x0090:
            int r3 = r3 + 1
            goto L_0x004d
        L_0x0093:
            if (r1 < 0) goto L_0x016d
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r0 = r8.f71745b     // Catch:{ all -> 0x0070 }
            if (r0 == 0) goto L_0x009d
            int r2 = r0.getItemCount()     // Catch:{ all -> 0x0070 }
        L_0x009d:
            if (r1 >= r2) goto L_0x016d
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r0 = r8.f71745b     // Catch:{ all -> 0x0070 }
            if (r0 == 0) goto L_0x00aa
            java.lang.Object r0 = r0.getItem(r1)     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.c r0 = (com.transsnet.downloader.ugc.adapter.c) r0     // Catch:{ all -> 0x0070 }
            goto L_0x00ab
        L_0x00aa:
            r0 = 0
        L_0x00ab:
            boolean r2 = r0 instanceof com.transsnet.downloader.ugc.adapter.c.C0772c     // Catch:{ all -> 0x0070 }
            r3 = 0
            if (r2 == 0) goto L_0x0107
            r2 = r0
            com.transsnet.downloader.ugc.adapter.c$c r2 = (com.transsnet.downloader.ugc.adapter.c.C0772c) r2     // Catch:{ all -> 0x0070 }
            com.transsion.baselib.db.download.DownloadBean r2 = r2.b()     // Catch:{ all -> 0x0070 }
            long r5 = r9.getReadProgress()     // Catch:{ all -> 0x0070 }
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x00c7
            long r5 = r9.getReadProgress()     // Catch:{ all -> 0x0070 }
            r2.setReadProgress(r5)     // Catch:{ all -> 0x0070 }
        L_0x00c7:
            long r5 = r9.getDuration()     // Catch:{ all -> 0x0070 }
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x00da
            long r3 = r9.getDuration()     // Catch:{ all -> 0x0070 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0070 }
            r2.setDuration(r3)     // Catch:{ all -> 0x0070 }
        L_0x00da:
            com.transsnet.downloader.ugc.adapter.c$c r0 = (com.transsnet.downloader.ugc.adapter.c.C0772c) r0     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.c$c r0 = r0.a(r2)     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r3 = r8.f71745b     // Catch:{ all -> 0x0070 }
            if (r3 == 0) goto L_0x00f0
            java.util.List r3 = r3.getData()     // Catch:{ all -> 0x0070 }
            if (r3 == 0) goto L_0x00f0
            java.lang.Object r0 = r3.set(r1, r0)     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.c r0 = (com.transsnet.downloader.ugc.adapter.c) r0     // Catch:{ all -> 0x0070 }
        L_0x00f0:
            boolean r9 = r9.getRefreshItemAll()     // Catch:{ all -> 0x0070 }
            if (r9 == 0) goto L_0x00ff
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r9 = r8.f71745b     // Catch:{ all -> 0x0070 }
            if (r9 == 0) goto L_0x016d
            r9.notifyItemChanged(r1)     // Catch:{ all -> 0x0070 }
            goto L_0x016d
        L_0x00ff:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r9 = r8.f71745b     // Catch:{ all -> 0x0070 }
            if (r9 == 0) goto L_0x016d
            r9.notifyItemChanged(r1, r2)     // Catch:{ all -> 0x0070 }
            goto L_0x016d
        L_0x0107:
            boolean r2 = r0 instanceof com.transsnet.downloader.ugc.adapter.c.b     // Catch:{ all -> 0x0070 }
            if (r2 == 0) goto L_0x016d
            r2 = r0
            com.transsnet.downloader.ugc.adapter.c$b r2 = (com.transsnet.downloader.ugc.adapter.c.b) r2     // Catch:{ all -> 0x0070 }
            com.transsion.baselib.db.download.DownloadBean r2 = r2.b()     // Catch:{ all -> 0x0070 }
            long r5 = r9.getReadProgress()     // Catch:{ all -> 0x0070 }
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x0121
            long r5 = r9.getReadProgress()     // Catch:{ all -> 0x0070 }
            r2.setReadProgress(r5)     // Catch:{ all -> 0x0070 }
        L_0x0121:
            long r5 = r9.getDuration()     // Catch:{ all -> 0x0070 }
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x0134
            long r3 = r9.getDuration()     // Catch:{ all -> 0x0070 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0070 }
            r2.setDuration(r3)     // Catch:{ all -> 0x0070 }
        L_0x0134:
            com.transsnet.downloader.ugc.adapter.c$b r0 = (com.transsnet.downloader.ugc.adapter.c.b) r0     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.c$b r0 = r0.a(r2)     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r3 = r8.f71745b     // Catch:{ all -> 0x0070 }
            if (r3 == 0) goto L_0x014a
            java.util.List r3 = r3.getData()     // Catch:{ all -> 0x0070 }
            if (r3 == 0) goto L_0x014a
            java.lang.Object r0 = r3.set(r1, r0)     // Catch:{ all -> 0x0070 }
            com.transsnet.downloader.ugc.adapter.c r0 = (com.transsnet.downloader.ugc.adapter.c) r0     // Catch:{ all -> 0x0070 }
        L_0x014a:
            boolean r9 = r9.getRefreshItemAll()     // Catch:{ all -> 0x0070 }
            if (r9 == 0) goto L_0x0158
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r9 = r8.f71745b     // Catch:{ all -> 0x0070 }
            if (r9 == 0) goto L_0x016d
            r9.notifyItemChanged(r1)     // Catch:{ all -> 0x0070 }
            goto L_0x016d
        L_0x0158:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r9 = r8.f71745b     // Catch:{ all -> 0x0070 }
            if (r9 == 0) goto L_0x016d
            r9.notifyItemChanged(r1, r2)     // Catch:{ all -> 0x0070 }
            goto L_0x016d
        L_0x0160:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r8.f71744a
            r5 = 8
            r6 = 0
            java.lang.String r2 = "LocalVideoEvent error"
            r4 = 0
            lg.a.C0299a.k(r0, r1, r2, r3, r4, r5, r6)
        L_0x016d:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment.H0(com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment, com.transsnet.flow.event.sync.event.LocalVideoEvent):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit I0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, DownloadRefreshEvent downloadRefreshEvent) {
        int i11;
        UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter;
        List<Object> data;
        boolean z10;
        List<Object> data2;
        boolean z11;
        Intrinsics.h(downloadRefreshEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        String resourceId = downloadRefreshEvent.getResourceId();
        if (!(resourceId == null || resourceId.length() == 0)) {
            try {
                String subjectId = downloadRefreshEvent.getSubjectId();
                int i12 = -1;
                if (subjectId != null) {
                    if (subjectId.length() != 0) {
                        UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter2 = uGCStaggeredListBaseFragment.f71745b;
                        if (uGCDownloadStaggeredAdapter2 != null && (data2 = uGCDownloadStaggeredAdapter2.getData()) != null) {
                            Iterator<Object> it = data2.iterator();
                            i11 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                com.transsnet.downloader.ugc.adapter.c cVar = (com.transsnet.downloader.ugc.adapter.c) it.next();
                                if (cVar instanceof c.C0772c) {
                                    z11 = Intrinsics.c(((c.C0772c) cVar).b().getSubjectId(), downloadRefreshEvent.getSubjectId());
                                } else if (cVar instanceof c.b) {
                                    z11 = Intrinsics.c(((c.b) cVar).b().getSubjectId(), downloadRefreshEvent.getSubjectId());
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                }
                i11 = -1;
                if (i11 >= 0) {
                    UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter3 = uGCStaggeredListBaseFragment.f71745b;
                    if (uGCDownloadStaggeredAdapter3 != null) {
                        uGCDownloadStaggeredAdapter3.notifyItemChanged(i11);
                    }
                } else {
                    UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter4 = uGCStaggeredListBaseFragment.f71745b;
                    if (uGCDownloadStaggeredAdapter4 != null && (data = uGCDownloadStaggeredAdapter4.getData()) != null) {
                        Iterator<Object> it2 = data.iterator();
                        int i13 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            com.transsnet.downloader.ugc.adapter.c cVar2 = (com.transsnet.downloader.ugc.adapter.c) it2.next();
                            if (cVar2 instanceof c.C0772c) {
                                z10 = Intrinsics.c(((c.C0772c) cVar2).b().getResourceId(), downloadRefreshEvent.getResourceId());
                            } else if (cVar2 instanceof c.b) {
                                z10 = Intrinsics.c(((c.b) cVar2).b().getResourceId(), downloadRefreshEvent.getResourceId());
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                i12 = i13;
                                break;
                            }
                            i13++;
                        }
                    }
                    if (i12 >= 0 && (uGCDownloadStaggeredAdapter = uGCStaggeredListBaseFragment.f71745b) != null) {
                        uGCDownloadStaggeredAdapter.notifyItemChanged(i12);
                    }
                }
            } catch (Throwable th2) {
                a.C0299a.k(lg.a.f27369a, uGCStaggeredListBaseFragment.f71744a, "DownloadRefreshEvent error", th2, false, 8, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final View L0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        return uGCStaggeredListBaseFragment.getEmptyView(false);
    }

    /* access modifiers changed from: private */
    public static final void M0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 1000)) {
            Object item = baseQuickAdapter.getItem(i11);
            Intrinsics.f(item, "null cannot be cast to non-null type com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredItem");
            uGCStaggeredListBaseFragment.U0((com.transsnet.downloader.ugc.adapter.c) item, view, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 1000)) {
            Object item = baseQuickAdapter.getItem(i11);
            Intrinsics.f(item, "null cannot be cast to non-null type com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredItem");
            uGCStaggeredListBaseFragment.T0((com.transsnet.downloader.ugc.adapter.c) item, view, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean O0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredItem");
        uGCStaggeredListBaseFragment.V0((com.transsnet.downloader.ugc.adapter.c) item, view, i11);
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit P0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, UGCContentList uGCContentList) {
        List l11;
        String str;
        Pager pager;
        Pager pager2;
        Boolean hasMore;
        List<UGCContent> items;
        hj.b logViewConfig = uGCStaggeredListBaseFragment.getLogViewConfig();
        boolean z10 = true;
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        if (uGCContentList == null || (items = uGCContentList.getItems()) == null) {
            l11 = CollectionsKt.l();
        } else {
            l11 = new ArrayList();
            for (UGCContent video : items) {
                UGCVideo video2 = video.getVideo();
                if (video2 != null) {
                    l11.add(video2);
                }
            }
        }
        List list = l11;
        if (!(uGCContentList == null || (pager2 = uGCContentList.getPager()) == null || (hasMore = pager2.getHasMore()) == null)) {
            z10 = hasMore.booleanValue();
        }
        boolean z11 = z10;
        if (uGCContentList == null || (pager = uGCContentList.getPager()) == null) {
            str = null;
        } else {
            str = pager.getNextPage();
        }
        String z02 = uGCStaggeredListBaseFragment.z0();
        if (uGCStaggeredListBaseFragment.f71753j && uGCStaggeredListBaseFragment.B0().h().f() != null) {
            if (!uGCStaggeredListBaseFragment.A0().d(z02)) {
                uGCStaggeredListBaseFragment.A0().g(z02, list, str, z11);
            } else {
                uGCStaggeredListBaseFragment.A0().f(z02, list, str, z11);
            }
        }
        i1(uGCStaggeredListBaseFragment, z11, list, false, 4, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void f1(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter) {
        String i11;
        if (uGCStaggeredListBaseFragment.f71754k) {
            a.C0299a.f(lg.a.f27369a, uGCStaggeredListBaseFragment.f71744a, "foryou loadmore--- isLoadingForYou, skip", false, 4, (Object) null);
        } else if (m.f34545a.e()) {
            String b11 = uGCStaggeredListBaseFragment.A0().b(uGCStaggeredListBaseFragment.z0());
            if (b11 != null && b11.length() > 0 && ((i11 = uGCStaggeredListBaseFragment.B0().i()) == null || i11.length() == 0)) {
                uGCStaggeredListBaseFragment.B0().k(b11);
            }
            uGCStaggeredListBaseFragment.f71754k = true;
            uGCStaggeredListBaseFragment.B0().g(false);
        } else {
            f.u(uGCDownloadStaggeredAdapter.h0(), false, 1, (Object) null);
        }
    }

    public static /* synthetic */ void i1(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment, boolean z10, List list, boolean z11, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            uGCStaggeredListBaseFragment.h1(z10, list, z11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateForYouList");
    }

    private final void initExposureHelper() {
        RecyclerView recyclerView;
        if (this.f71749f == null) {
            sj.b bVar = new sj.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
            bVar.n(2);
            this.f71749f = bVar;
            n0 n0Var = (n0) getMViewBinding();
            if (n0Var != null && (recyclerView = n0Var.f76573b) != null) {
                sj.b bVar2 = this.f71749f;
                Intrinsics.e(bVar2);
                recyclerView.addOnScrollListener(bVar2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean j1(com.transsnet.downloader.ugc.adapter.c cVar) {
        Intrinsics.h(cVar, "it");
        if ((cVar instanceof c.e) || (cVar instanceof c.f)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit y0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        Navigator.x(TheRouter.c("/main/tab").K("bottomTab", BottomTabType.TAB_CODE_HOME), uGCStaggeredListBaseFragment.requireContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final String z0() {
        return E0();
    }

    /* access modifiers changed from: protected */
    public final com.transsnet.downloader.ugc.viewmodel.b A0() {
        return (com.transsnet.downloader.ugc.viewmodel.b) this.f71748e.getValue();
    }

    /* access modifiers changed from: protected */
    public final UGCForYouViewModel B0() {
        return (UGCForYouViewModel) this.f71747d.getValue();
    }

    /* access modifiers changed from: protected */
    public final String C0() {
        return this.f71752i;
    }

    /* access modifiers changed from: protected */
    public final UGCDownloadStaggeredAdapter D0() {
        return this.f71745b;
    }

    public abstract String E0();

    /* renamed from: F0 */
    public n0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        n0 c11 = n0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* access modifiers changed from: protected */
    public void J0() {
        RecyclerView recyclerView;
        n0 n0Var = (n0) getMViewBinding();
        if (n0Var != null && (recyclerView = n0Var.f76573b) != null) {
            SafeStaggeredGridLayoutManager safeStaggeredGridLayoutManager = new SafeStaggeredGridLayoutManager(2, 1);
            safeStaggeredGridLayoutManager.f0(2);
            recyclerView.setLayoutManager(safeStaggeredGridLayoutManager);
            recyclerView.setAdapter(this.f71745b);
            recyclerView.addItemDecoration(w0());
        }
    }

    /* access modifiers changed from: protected */
    public void K0() {
        UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter = new UGCDownloadStaggeredAdapter(new u0(this));
        uGCDownloadStaggeredAdapter.R0(v0());
        uGCDownloadStaggeredAdapter.w1(new v0(this));
        if (this instanceof UGCDownloadingListFragment) {
            uGCDownloadStaggeredAdapter.l(R$id.iv_more, R$id.iv_cover);
        } else {
            uGCDownloadStaggeredAdapter.l(R$id.iv_more);
        }
        uGCDownloadStaggeredAdapter.s1(new w0(this));
        uGCDownloadStaggeredAdapter.y1(new x0(this));
        d1(uGCDownloadStaggeredAdapter);
        this.f71745b = uGCDownloadStaggeredAdapter;
    }

    /* access modifiers changed from: protected */
    public void Q0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (downloadBean.getStatus() != 14) {
            if (downloadBean.getStatus() == 10) {
                W0(downloadBean, i11);
            } else {
                Y0(downloadBean, view, i11);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void R0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public abstract void S0(DownloadBean downloadBean, View view, int i11);

    /* access modifiers changed from: protected */
    public void T0(com.transsnet.downloader.ugc.adapter.c cVar, View view, int i11) {
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (cVar instanceof c.C0772c) {
            int id2 = view.getId();
            if (id2 == R$id.iv_more) {
                S0(((c.C0772c) cVar).b(), view, i11);
            } else if (id2 == R$id.iv_cover) {
                Y0(((c.C0772c) cVar).b(), view, i11);
            }
        } else if (cVar instanceof c.b) {
            int id3 = view.getId();
            if (id3 == R$id.iv_more) {
                S0(((c.b) cVar).b(), view, i11);
            } else if (id3 == R$id.iv_cover) {
                Y0(((c.b) cVar).b(), view, i11);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void U0(com.transsnet.downloader.ugc.adapter.c cVar, View view, int i11) {
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (cVar instanceof c.C0772c) {
            c.C0772c cVar2 = (c.C0772c) cVar;
            if (cVar2.b().isMore()) {
                Z0();
            } else {
                R0(cVar2.b(), view, i11);
            }
        } else if (cVar instanceof c.b) {
            Q0(((c.b) cVar).b(), view, i11);
        } else if (cVar instanceof c.e) {
            X0(((c.e) cVar).a(), i11);
        }
    }

    /* access modifiers changed from: protected */
    public void V0(com.transsnet.downloader.ugc.adapter.c cVar, View view, int i11) {
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 1000)) {
            if (cVar instanceof c.C0772c) {
                S0(((c.C0772c) cVar).b(), view, i11);
            } else if (cVar instanceof c.b) {
                S0(((c.b) cVar).b(), view, i11);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void W0(DownloadBean downloadBean, int i11) {
        Context context;
        AppCompatActivity appCompatActivity;
        Intrinsics.h(downloadBean, "bean");
        View view = getView();
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            Navigator c11 = TheRouter.c("/download/ugc_collection_list");
            String ugcVideoCollectionId = downloadBean.getUgcVideoCollectionId();
            String str = "Collection";
            if (ugcVideoCollectionId == null || ugcVideoCollectionId.length() == 0) {
                String subjectName = downloadBean.getSubjectName();
                if (subjectName != null) {
                    str = subjectName;
                }
                c11.K("name", str).K("subject_id", downloadBean.getSubjectId());
            } else {
                String ugcVideoCollectionName = downloadBean.getUgcVideoCollectionName();
                if (ugcVideoCollectionName != null) {
                    str = ugcVideoCollectionName;
                }
                c11.K("name", str).K("collection_id", downloadBean.getUgcVideoCollectionId());
            }
            Navigator.x(c11.F("parent_position", i11), appCompatActivity, (bg.c) null, 2, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public void X0(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "video");
        String ugcVideoId = uGCVideo.getUgcVideoId();
        if (ugcVideoId != null && ugcVideoId.length() != 0) {
            pv.b.b(uGCVideo, (Function1) null, 1, (Object) null);
            e.f71828a.b(getPageName(), uGCVideo, i11);
        }
    }

    /* access modifiers changed from: protected */
    public void Y0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        UGCDownloadOpenUtil.f71823a.r(view, getPageName(), i11, downloadBean);
    }

    /* access modifiers changed from: protected */
    public void Z0() {
        AppCompatActivity appCompatActivity;
        Activity b11 = com.blankj.utilcode.util.a.b();
        if (b11 instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) b11;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            Navigator.x(TheRouter.c("/download/ugc_my_downloads"), appCompatActivity, (bg.c) null, 2, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public final void a1(List list) {
        List<com.transsnet.downloader.ugc.adapter.c> list2;
        String ugcVideoId;
        Iterable data;
        Intrinsics.h(list, "currentList");
        if (Intrinsics.c(this.f71752i, "ugc_home")) {
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                com.transsnet.downloader.ugc.adapter.c cVar = (com.transsnet.downloader.ugc.adapter.c) next;
                if ((cVar instanceof c.e) || (cVar instanceof c.f)) {
                    arrayList.add(next);
                }
            }
            ArrayList<c.e> arrayList2 = new ArrayList<>();
            for (Object next2 : arrayList) {
                if (next2 instanceof c.e) {
                    arrayList2.add(next2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (c.e a11 : arrayList2) {
                String ugcVideoId2 = a11.a().getUgcVideoId();
                if (ugcVideoId2 != null) {
                    arrayList3.add(ugcVideoId2);
                }
            }
            Set W0 = CollectionsKt.W0(arrayList3);
            UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter = this.f71745b;
            if (uGCDownloadStaggeredAdapter == null || (data = uGCDownloadStaggeredAdapter.getData()) == null) {
                list2 = CollectionsKt.l();
            } else {
                list2 = new ArrayList<>();
                for (Object next3 : data) {
                    com.transsnet.downloader.ugc.adapter.c cVar2 = (com.transsnet.downloader.ugc.adapter.c) next3;
                    if ((cVar2 instanceof c.e) || (cVar2 instanceof c.f)) {
                        list2.add(next3);
                    }
                }
            }
            for (com.transsnet.downloader.ugc.adapter.c cVar3 : list2) {
                if (cVar3 instanceof c.f) {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((com.transsnet.downloader.ugc.adapter.c) it.next()) instanceof c.f) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(cVar3);
                } else if ((cVar3 instanceof c.e) && (ugcVideoId = ((c.e) cVar3).a().getUgcVideoId()) != null && !W0.contains(ugcVideoId)) {
                    list.add(cVar3);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void b1() {
        if (Intrinsics.c(this.f71752i, "ugc_home")) {
            String z02 = z0();
            if (A0().d(z02)) {
                a.C0299a aVar = lg.a.f27369a;
                String str = this.f71744a;
                int size = A0().c(z02).size();
                a.C0299a.f(aVar, str, "requestForYouIfNeeded: use cached data, cacheKey=" + z02 + ", size=" + size, false, 4, (Object) null);
                h1(A0().e(z02), A0().c(z02), true);
                this.f71753j = true;
            } else if (!this.f71753j && B0().h().f() == null && m.f34545a.e()) {
                this.f71753j = true;
                this.f71754k = true;
                B0().g(true);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void c1(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f71752i = str;
    }

    /* access modifiers changed from: protected */
    public void d1(UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter) {
        Intrinsics.h(uGCDownloadStaggeredAdapter, "adapter");
    }

    /* access modifiers changed from: protected */
    public void e1() {
        UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter = this.f71745b;
        if (uGCDownloadStaggeredAdapter != null) {
            uGCDownloadStaggeredAdapter.h0().z(true);
            uGCDownloadStaggeredAdapter.h0().y(true);
            uGCDownloadStaggeredAdapter.h0().E(3);
            uGCDownloadStaggeredAdapter.h0().C(new UGCForyouLoadMoreView());
            uGCDownloadStaggeredAdapter.h0().D(new t0(this, uGCDownloadStaggeredAdapter));
        }
    }

    /* access modifiers changed from: protected */
    public final boolean g1(int i11, long j11) {
        int i12;
        UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter;
        com.transsnet.downloader.ugc.adapter.c cVar;
        List<Object> data;
        if (i11 >= 0) {
            UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter2 = this.f71745b;
            if (uGCDownloadStaggeredAdapter2 != null) {
                i12 = uGCDownloadStaggeredAdapter2.getItemCount();
            } else {
                i12 = 0;
            }
            if (i11 < i12 && (uGCDownloadStaggeredAdapter = this.f71745b) != null && (cVar = (com.transsnet.downloader.ugc.adapter.c) uGCDownloadStaggeredAdapter.getItem(i11)) != null && (cVar instanceof c.b)) {
                c.b bVar = (c.b) cVar;
                DownloadBean b11 = bVar.b();
                b11.setReadProgress(j11);
                c.b a11 = bVar.a(b11);
                UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter3 = this.f71745b;
                if (!(uGCDownloadStaggeredAdapter3 == null || (data = uGCDownloadStaggeredAdapter3.getData()) == null)) {
                    com.transsnet.downloader.ugc.adapter.c cVar2 = (com.transsnet.downloader.ugc.adapter.c) data.set(i11, a11);
                }
                UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter4 = this.f71745b;
                if (uGCDownloadStaggeredAdapter4 == null) {
                    return true;
                }
                uGCDownloadStaggeredAdapter4.notifyItemChanged(i11, b11);
                return true;
            }
        }
        return false;
    }

    public View getEmptyView(boolean z10) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        String string = stateView.getContext().getString(R$string.download_no_historical_tips);
        Intrinsics.g(string, "getString(...)");
        stateView.showData(4, 6, false, "", string);
        String string2 = stateView.getContext().getString(R$string.download_empty_find_free_source);
        Intrinsics.g(string2, "getString(...)");
        stateView.setReTryTxt(string2);
        stateView.retry(new p0(this));
        return stateView;
    }

    public final String getPageName() {
        if (Intrinsics.c(this.f71752i, "ugc_home")) {
            return "/download/ugc_download";
        }
        return "/download/ugc_my_download";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    /* access modifiers changed from: protected */
    public final String getTAG() {
        return this.f71744a;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0044 A[EDGE_INSN: B:90:0x0044->B:16:0x0044 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h1(boolean r22, java.util.List r23, boolean r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = 0
            r0.f71754k = r2
            java.lang.String r3 = r0.f71752i
            java.lang.String r4 = "ugc_home"
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r4)
            if (r3 != 0) goto L_0x0012
            return
        L_0x0012:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r3 = r0.f71745b
            if (r3 == 0) goto L_0x0024
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L_0x0024
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List r3 = kotlin.collections.CollectionsKt.U0(r3)
            if (r3 != 0) goto L_0x0029
        L_0x0024:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x0029:
            if (r24 == 0) goto L_0x0033
            com.transsnet.downloader.ugc.fragment.y0 r4 = new com.transsnet.downloader.ugc.fragment.y0
            r4.<init>()
            kotlin.collections.CollectionsKt.I(r3, r4)
        L_0x0033:
            r4 = r3
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r5 = r4 instanceof java.util.Collection
            r6 = 1
            if (r5 == 0) goto L_0x0046
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x0046
        L_0x0044:
            r5 = r2
            goto L_0x005f
        L_0x0046:
            java.util.Iterator r5 = r4.iterator()
        L_0x004a:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0044
            java.lang.Object r7 = r5.next()
            com.transsnet.downloader.ugc.adapter.c r7 = (com.transsnet.downloader.ugc.adapter.c) r7
            boolean r8 = r7 instanceof com.transsnet.downloader.ugc.adapter.c.e
            if (r8 != 0) goto L_0x005e
            boolean r7 = r7 instanceof com.transsnet.downloader.ugc.adapter.c.f
            if (r7 == 0) goto L_0x004a
        L_0x005e:
            r5 = r6
        L_0x005f:
            r7 = r23
            java.util.Collection r7 = (java.util.Collection) r7
            r8 = 0
            if (r7 == 0) goto L_0x018d
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x006e
            goto L_0x018d
        L_0x006e:
            if (r5 != 0) goto L_0x0099
            com.transsnet.downloader.ugc.adapter.c$f r4 = com.transsnet.downloader.ugc.adapter.c.f.f71600a
            r3.add(r4)
            r4 = r23
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x007d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0092
            java.lang.Object r5 = r4.next()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r5
            com.transsnet.downloader.ugc.adapter.c$e r7 = new com.transsnet.downloader.ugc.adapter.c$e
            r7.<init>(r5)
            r3.add(r7)
            goto L_0x007d
        L_0x0092:
            java.util.Set r4 = r0.f71750g
            r4.clear()
            goto L_0x0166
        L_0x0099:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L_0x00a2:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x00b4
            java.lang.Object r7 = r4.next()
            boolean r9 = r7 instanceof com.transsnet.downloader.ugc.adapter.c.e
            if (r9 == 0) goto L_0x00a2
            r5.add(r7)
            goto L_0x00a2
        L_0x00b4:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x00bd:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x00d7
            java.lang.Object r7 = r5.next()
            com.transsnet.downloader.ugc.adapter.c$e r7 = (com.transsnet.downloader.ugc.adapter.c.e) r7
            com.transsion.ugcvideodetail.api.bean.UGCVideo r7 = r7.a()
            java.lang.String r7 = r7.getUgcVideoId()
            if (r7 == 0) goto L_0x00bd
            r4.add(r7)
            goto L_0x00bd
        L_0x00d7:
            java.util.Set r4 = kotlin.collections.CollectionsKt.W0(r4)
            r5 = r23
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x00e8:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x0105
            java.lang.Object r9 = r5.next()
            r10 = r9
            com.transsion.ugcvideodetail.api.bean.UGCVideo r10 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r10
            java.lang.String r10 = r10.getUgcVideoId()
            if (r10 == 0) goto L_0x00e8
            boolean r10 = r4.contains(r10)
            if (r10 != 0) goto L_0x00e8
            r7.add(r9)
            goto L_0x00e8
        L_0x0105:
            boolean r4 = r7.isEmpty()
            if (r4 == 0) goto L_0x0118
            lg.a$a r9 = lg.a.f27369a
            java.lang.String r10 = r0.f71744a
            r13 = 4
            r14 = 0
            java.lang.String r11 = "updateForYouList: 所有视频都已存在，跳过添加"
            r12 = 0
            lg.a.C0299a.z(r9, r10, r11, r12, r13, r14)
            goto L_0x0166
        L_0x0118:
            lg.a$a r15 = lg.a.f27369a
            java.lang.String r4 = r0.f71744a
            int r5 = r7.size()
            int r9 = r23.size()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "updateForYouList: 过滤后新增 "
            r10.append(r11)
            r10.append(r5)
            java.lang.String r5 = " 个视频（原始 "
            r10.append(r5)
            r10.append(r9)
            java.lang.String r5 = " 个）"
            r10.append(r5)
            java.lang.String r17 = r10.toString()
            r19 = 4
            r20 = 0
            r18 = 0
            r16 = r4
            lg.a.C0299a.f(r15, r16, r17, r18, r19, r20)
            java.util.Iterator r4 = r7.iterator()
        L_0x0151:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0166
            java.lang.Object r5 = r4.next()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r5
            com.transsnet.downloader.ugc.adapter.c$e r7 = new com.transsnet.downloader.ugc.adapter.c$e
            r7.<init>(r5)
            r3.add(r7)
            goto L_0x0151
        L_0x0166:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r4 = r0.f71745b
            if (r4 == 0) goto L_0x016f
            java.util.Collection r3 = (java.util.Collection) r3
            r4.n1(r3)
        L_0x016f:
            if (r1 == 0) goto L_0x017f
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r0.f71745b
            if (r1 == 0) goto L_0x018c
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x018c
            r1.s()
            goto L_0x018c
        L_0x017f:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r0.f71745b
            if (r1 == 0) goto L_0x018c
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x018c
            r6.f.u(r1, r2, r6, r8)
        L_0x018c:
            return
        L_0x018d:
            lg.a$a r9 = lg.a.f27369a
            java.lang.String r10 = r0.f71744a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "foryou list is empty，hasExistingForYou:"
            r3.append(r4)
            r3.append(r5)
            java.lang.String r4 = ", hasMore:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r11 = r3.toString()
            r13 = 4
            r14 = 0
            r12 = 0
            lg.a.C0299a.z(r9, r10, r11, r12, r13, r14)
            if (r1 == 0) goto L_0x01c0
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r0.f71745b
            if (r1 == 0) goto L_0x01cd
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x01cd
            r1.v()
            goto L_0x01cd
        L_0x01c0:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r0.f71745b
            if (r1 == 0) goto L_0x01cd
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x01cd
            r6.f.u(r1, r2, r6, r8)
        L_0x01cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment.h1(boolean, java.util.List, boolean):void");
    }

    public void initListener() {
        G0();
    }

    public void initViewData() {
        HashMap g11;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str = (String) g11.put("page_tab_name", E0());
        }
        K0();
        J0();
        if (Intrinsics.c(this.f71752i, "ugc_home")) {
            e1();
            initExposureHelper();
        }
    }

    public void initViewModel() {
        if (Intrinsics.c(this.f71752i, "ugc_home")) {
            B0().h().j(this, new d(new q0(this)));
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        this.f71751h = System.currentTimeMillis();
        if (getActivity() instanceof UGCMyDownloadsActivity) {
            str = "ugc_sub";
        } else {
            str = "ugc_home";
        }
        this.f71752i = str;
    }

    public void onDestroyView() {
        super.onDestroyView();
        sj.b bVar = this.f71749f;
        if (bVar != null) {
            bVar.f();
        }
        this.f71749f = null;
        this.f71750g.clear();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
                sj.b bVar = this.f71749f;
                if (bVar != null) {
                    bVar.f();
                }
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void u0() {
        HashMap g11;
        if (this.f71751h > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f71751h;
            hj.b logViewConfig = getLogViewConfig();
            if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
                String str = (String) g11.put("load_duration", String.valueOf(currentTimeMillis));
            }
        }
    }

    /* access modifiers changed from: protected */
    public DiffUtil.e v0() {
        return new a();
    }

    /* access modifiers changed from: protected */
    public RecyclerView.l w0() {
        return new b();
    }

    /* access modifiers changed from: protected */
    public final DownloadViewModel x0() {
        return (DownloadViewModel) this.f71746c.getValue();
    }

    public void retryLoadData() {
    }
}
