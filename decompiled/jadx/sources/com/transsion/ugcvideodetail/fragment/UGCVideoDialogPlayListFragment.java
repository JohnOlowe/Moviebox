package com.transsion.ugcvideodetail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.adapter.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a;
import lj.i1;
import nh.m;
import qv.l;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0004J\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J1\u0010*\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0)2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b-\u0010.J%\u00101\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010\u0004J\u0019\u00106\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b6\u0010.R\u001b\u0010<\u001a\u0002078BX\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0002¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010GR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010Z\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0014\u0010\\\u001a\u00020S8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010U¨\u0006^"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCVideoDialogPlayListFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lqv/l;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "u0", "(Landroid/view/LayoutInflater;)Lqv/l;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "receiveArguments", "initViewData", "s0", "K0", "initViewModel", "initListener", "retryLoadData", "onPause", "", "hidden", "onHiddenChanged", "(Z)V", "showLoading", "hideLoading", "initExposureHelper", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoList;", "playList", "x0", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoList;)V", "", "Llj/i1;", "items", "G0", "(Ljava/util/List;)Z", "isLoadDown", "hasMore", "w0", "(ZZ)V", "", "N0", "(ZLjava/util/List;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoList;)V", "clickedVideoId", "L0", "(Ljava/lang/String;)V", "videoId", "previousVideoId", "O0", "(Ljava/lang/String;Ljava/lang/String;)V", "J0", "M0", "ugcVideoId", "H0", "Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "a", "Lkotlin/Lazy;", "v0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "viewModel", "Lcom/transsion/ugcvideodetail/viewmodel/UGCLocalVideoDetailViewModel;", "b", "t0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCLocalVideoDetailViewModel;", "localViewModel", "Lcom/transsion/ugcvideodetail/adapter/g;", "c", "Lcom/transsion/ugcvideodetail/adapter/g;", "playListAdapter", "d", "Ljava/lang/String;", "currentPlayingId", "Lcom/transsion/ugcvideodetail/hepler/UGCVideoPlayFrom;", "e", "Lcom/transsion/ugcvideodetail/hepler/UGCVideoPlayFrom;", "videoPlayFrom", "Lsj/b;", "f", "Lsj/b;", "exposureHelper", "g", "pageName", "", "h", "I", "tabIndex", "i", "tabStartPosition", "j", "tabEndPosition", "k", "scrollOffset", "l", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCVideoDialogPlayListFragment extends PageStatusFragment<l> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f68306l = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68307a = FragmentViewModelLazyKt.a(this, Reflection.b(UGCVideoDetailViewModel.class), new UGCVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$1(this), new UGCVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68308b = FragmentViewModelLazyKt.a(this, Reflection.b(UGCLocalVideoDetailViewModel.class), new UGCVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$3(this), new UGCVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: c  reason: collision with root package name */
    private g f68309c;

    /* renamed from: d  reason: collision with root package name */
    private String f68310d;

    /* renamed from: e  reason: collision with root package name */
    private UGCVideoPlayFrom f68311e = UGCVideoPlayFrom.ON_LINE_VIDEO;

    /* renamed from: f  reason: collision with root package name */
    private sj.b f68312f;

    /* renamed from: g  reason: collision with root package name */
    private String f68313g;

    /* renamed from: h  reason: collision with root package name */
    private int f68314h;

    /* renamed from: i  reason: collision with root package name */
    private int f68315i = 1;

    /* renamed from: j  reason: collision with root package name */
    private int f68316j = 50;

    /* renamed from: k  reason: collision with root package name */
    private final int f68317k = ((y.e() / 2) - dk.a.b(80));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCVideoDialogPlayListFragment a(int i11, int i12, int i13, UGCVideoPlayFrom uGCVideoPlayFrom) {
            Intrinsics.h(uGCVideoPlayFrom, "videoFrom");
            UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment = new UGCVideoDialogPlayListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("tab_index", i11);
            bundle.putInt("tab_start_position", i12);
            bundle.putInt("tab_end_position", i13);
            bundle.putInt("video_from", uGCVideoPlayFrom.getValue());
            uGCVideoDialogPlayListFragment.setArguments(bundle);
            return uGCVideoDialogPlayListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f68318a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom[] r0 = com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r1 = com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom.LOCAL_VIDEO     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r1 = com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom.ON_LINE_VIDEO     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f68318a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68319a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68319a = function1;
        }

        public final Function a() {
            return this.f68319a;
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
            this.f68319a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment) {
        uGCVideoDialogPlayListFragment.J0();
    }

    /* access modifiers changed from: private */
    public static final void B0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment) {
        if (m.f34545a.e()) {
            uGCVideoDialogPlayListFragment.M0();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, List list) {
        List<Object> list2;
        String ugcVideoId;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return Unit.f74408a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            int playListPosition = ((UGCVideo) next).getPlayListPosition();
            int i11 = uGCVideoDialogPlayListFragment.f68315i;
            if (playListPosition <= uGCVideoDialogPlayListFragment.f68316j && i11 <= playListPosition) {
                arrayList.add(next);
            }
        }
        g gVar = uGCVideoDialogPlayListFragment.f68309c;
        if (gVar != null) {
            list2 = gVar.getData();
        } else {
            list2 = null;
        }
        Collection collection2 = list2;
        if ((collection2 == null || collection2.isEmpty()) && !arrayList.isEmpty()) {
            g gVar2 = uGCVideoDialogPlayListFragment.f68309c;
            if (gVar2 != null) {
                gVar2.n1(CollectionsKt.U0(arrayList));
            }
            UGCVideo uGCVideo = (UGCVideo) uGCVideoDialogPlayListFragment.v0().G().f();
            if (!(uGCVideo == null || (ugcVideoId = uGCVideo.getUgcVideoId()) == null)) {
                P0(uGCVideoDialogPlayListFragment, ugcVideoId, (String) null, 2, (Object) null);
                uGCVideoDialogPlayListFragment.H0(ugcVideoId);
            }
            uGCVideoDialogPlayListFragment.hideLoading();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, UGCVideoList uGCVideoList) {
        if (uGCVideoList != null) {
            uGCVideoDialogPlayListFragment.x0(uGCVideoList);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, List list) {
        String ugcVideoId;
        Integer ugcVideoPosition;
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                DownloadBean downloadBean = (DownloadBean) next;
                int i11 = 0;
                if (!(downloadBean == null || (ugcVideoPosition = downloadBean.getUgcVideoPosition()) == null)) {
                    i11 = ugcVideoPosition.intValue();
                }
                int i12 = uGCVideoDialogPlayListFragment.f68315i;
                if (i11 <= uGCVideoDialogPlayListFragment.f68316j && i12 <= i11) {
                    arrayList.add(next);
                }
            }
            g gVar = uGCVideoDialogPlayListFragment.f68309c;
            if (gVar != null) {
                List U0 = CollectionsKt.U0(arrayList);
                Intrinsics.f(U0, "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.baselib.db.download.UGCVideoPlayable>");
                gVar.n1(TypeIntrinsics.c(U0));
            }
            DownloadBean downloadBean2 = (DownloadBean) uGCVideoDialogPlayListFragment.t0().i().f();
            if (!(downloadBean2 == null || (ugcVideoId = downloadBean2.getUgcVideoId()) == null)) {
                P0(uGCVideoDialogPlayListFragment, ugcVideoId, (String) null, 2, (Object) null);
                uGCVideoDialogPlayListFragment.H0(ugcVideoId);
            }
            uGCVideoDialogPlayListFragment.hideLoading();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, DownloadBean downloadBean) {
        String ugcVideoId;
        if (!(downloadBean == null || (ugcVideoId = downloadBean.getUgcVideoId()) == null)) {
            P0(uGCVideoDialogPlayListFragment, ugcVideoId, (String) null, 2, (Object) null);
            uGCVideoDialogPlayListFragment.H0(ugcVideoId);
        }
        return Unit.f74408a;
    }

    private final boolean G0(List list) {
        int i11;
        int i12;
        boolean z10 = true;
        if (list.isEmpty()) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((i1) it.next()).videoUGCPosition()));
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Integer num = (Integer) CollectionsKt.y0(arrayList);
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        Integer num2 = (Integer) CollectionsKt.w0(arrayList);
        if (num2 != null) {
            i12 = num2.intValue();
        } else {
            i12 = 0;
        }
        int i13 = this.f68316j;
        if (i11 > i13 || i12 < this.f68315i) {
            z10 = false;
        }
        a.C0299a.f(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "isDataForCurrentTab: data range[" + i11 + "-" + i12 + "], tab range[" + this.f68315i + "-" + i13 + "], hasIntersection=" + z10, false, 4, (Object) null);
        return z10;
    }

    private final void H0(String str) {
        l lVar;
        RecyclerView recyclerView;
        if (str != null && str.length() != 0 && getMViewBinding() != null && this.f68309c != null && (lVar = (l) getMViewBinding()) != null && (recyclerView = lVar.f76874c) != null) {
            recyclerView.postDelayed(new o1(this, str), 200);
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, String str) {
        int i11;
        RecyclerView.m mVar;
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView;
        List<Object> data;
        List<Object> data2;
        g gVar = uGCVideoDialogPlayListFragment.f68309c;
        int i12 = -1;
        int i13 = 0;
        if (gVar != null && (data2 = gVar.getData()) != null) {
            Iterator<Object> it = data2.iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.c(((i1) it.next()).videoUGCId(), str)) {
                    i12 = i14;
                    break;
                } else {
                    i14++;
                }
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        g gVar2 = uGCVideoDialogPlayListFragment.f68309c;
        if (gVar2 == null || (data = gVar2.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        a.C0299a.f(aVar, "UGCVideoDialogPlayListFragment", "listScrollToPosition id:" + str + ", position:" + i12 + ", dataSize:" + i11, false, 4, (Object) null);
        if (i12 >= 0) {
            try {
                Result.Companion companion = Result.Companion;
                l lVar = (l) uGCVideoDialogPlayListFragment.getMViewBinding();
                Unit unit = null;
                if (lVar == null || (recyclerView = lVar.f76874c) == null) {
                    mVar = null;
                } else {
                    mVar = recyclerView.getLayoutManager();
                }
                if (mVar instanceof LinearLayoutManager) {
                    linearLayoutManager = (LinearLayoutManager) mVar;
                } else {
                    linearLayoutManager = null;
                }
                if (linearLayoutManager != null) {
                    int i15 = uGCVideoDialogPlayListFragment.f68317k;
                    if (i15 > 0) {
                        i13 = i15;
                    }
                    linearLayoutManager.scrollToPositionWithOffset(i12, i13);
                    unit = Unit.f74408a;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    private final void J0() {
        List<Object> list;
        int i11;
        f h02;
        f h03;
        String str = (String) v0().B().f();
        if (str != null) {
            g gVar = this.f68309c;
            if (gVar == null || (list = gVar.getData()) == null) {
                list = CollectionsKt.l();
            }
            i1 i1Var = (i1) CollectionsKt.v0(list);
            if (i1Var == null) {
                i11 = this.f68315i - 1;
            } else if (i1Var instanceof UGCVideo) {
                i11 = ((UGCVideo) i1Var).getPlayListPosition();
            } else {
                i11 = 0;
            }
            int i12 = this.f68316j;
            if (i11 >= i12) {
                g gVar2 = this.f68309c;
                if (!(gVar2 == null || (h03 = gVar2.h0()) == null)) {
                    f.u(h03, false, 1, (Object) null);
                }
                g gVar3 = this.f68309c;
                if (!(gVar3 == null || (h02 = gVar3.h0()) == null)) {
                    h02.z(false);
                }
                a.C0299a.f(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "loadMoreData: reached tab end position " + this.f68316j + ", stop loading", false, 4, (Object) null);
                return;
            }
            int i13 = i11 + 1;
            int min = Math.min(i11 + 9, i12);
            a.C0299a.f(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "loadMoreData: tabIndex=" + this.f68314h + ", startPosition=" + i13 + ", endPosition=" + min + ", tabRange=[" + this.f68315i + "-" + this.f68316j + "]", false, 4, (Object) null);
            v0().X(str, i13, min, true);
        }
    }

    private final void L0(String str) {
        List<Object> list;
        UGCVideo uGCVideo;
        if (str == null || str.length() == 0) {
            a.C0299a.f(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "syncTabDataToDetailPlayList: clickedVideoId is empty, skipping sync", false, 4, (Object) null);
            return;
        }
        g gVar = this.f68309c;
        if (gVar == null || (list = gVar.getData()) == null) {
            list = CollectionsKt.l();
        }
        if (list.isEmpty()) {
            a.C0299a.f(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "syncTabDataToDetailPlayList: Tab data is empty, skipping sync", false, 4, (Object) null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (i1Var instanceof UGCVideo) {
                uGCVideo = (UGCVideo) i1Var;
            } else {
                uGCVideo = null;
            }
            if (uGCVideo != null) {
                arrayList.add(uGCVideo);
            }
        }
        if (arrayList.isEmpty()) {
            a.C0299a.f(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "syncTabDataToDetailPlayList: No UGCVideo items, skipping sync", false, 4, (Object) null);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        int size = arrayList.size();
        int i11 = this.f68315i;
        int i12 = this.f68316j;
        a.C0299a.f(aVar, "UGCVideoDialogPlayListFragment", "syncTabDataToDetailPlayList: Syncing " + size + " items from tab[" + i11 + "-" + i12 + "] to detail play list via ViewModel for video " + str, false, 4, (Object) null);
        v0().i0(arrayList, str);
    }

    private final void M0() {
        List<Object> list;
        int i11;
        r6.g o02;
        r6.g o03;
        r6.g o04;
        String str = (String) v0().B().f();
        if (str != null) {
            g gVar = this.f68309c;
            if (gVar == null || (list = gVar.getData()) == null) {
                list = CollectionsKt.l();
            }
            i1 i1Var = (i1) CollectionsKt.k0(list);
            if (i1Var == null) {
                i11 = this.f68315i;
            } else if (i1Var instanceof UGCVideo) {
                i11 = ((UGCVideo) i1Var).getPlayListPosition();
            } else {
                i11 = 0;
            }
            if (i11 <= this.f68315i) {
                g gVar2 = this.f68309c;
                if (!(gVar2 == null || (o04 = gVar2.o0()) == null)) {
                    o04.d(false);
                }
                a.C0299a.f(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "upFetchData: reached tab start position " + this.f68315i + ", stop loading", false, 4, (Object) null);
            } else if (i11 <= 1) {
                g gVar3 = this.f68309c;
                if (gVar3 != null && (o03 = gVar3.o0()) != null) {
                    o03.d(false);
                }
            } else {
                g gVar4 = this.f68309c;
                if (!(gVar4 == null || (o02 = gVar4.o0()) == null)) {
                    o02.e(true);
                }
                int i12 = i11 - 1;
                int max = Math.max(i11 - 9, this.f68315i);
                a.C0299a.f(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "upFetchData: tabIndex=" + this.f68314h + ", startPosition=" + max + ", endPosition=" + i12 + ", tabRange=[" + this.f68315i + "-" + this.f68316j + "]", false, 4, (Object) null);
                v0().X(str, max, i12, false);
            }
        }
    }

    private final void N0(boolean z10, List list, UGCVideoList uGCVideoList) {
        List<Object> list2;
        UGCVideo uGCVideo;
        r6.g o02;
        boolean z11;
        f h02;
        f h03;
        f h04;
        Pager pager;
        String str;
        g gVar = this.f68309c;
        if (gVar != null) {
            list2 = gVar.getData();
        } else {
            list2 = null;
        }
        Collection collection = list2;
        if ((collection == null || collection.isEmpty()) && (str = this.f68310d) != null) {
            P0(this, str, (String) null, 2, (Object) null);
        }
        if (z10) {
            if (uGCVideoList == null || (pager = uGCVideoList.getPager()) == null) {
                z11 = false;
            } else {
                z11 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
            }
            if (z11) {
                g gVar2 = this.f68309c;
                if (!(gVar2 == null || (h04 = gVar2.h0()) == null)) {
                    h04.s();
                }
            } else {
                g gVar3 = this.f68309c;
                if (!(gVar3 == null || (h03 = gVar3.h0()) == null)) {
                    f.u(h03, false, 1, (Object) null);
                }
                g gVar4 = this.f68309c;
                if (!(gVar4 == null || (h02 = gVar4.h0()) == null)) {
                    h02.z(false);
                }
            }
            g gVar5 = this.f68309c;
            if (gVar5 != null) {
                gVar5.q(list);
            }
        } else {
            g gVar6 = this.f68309c;
            if (gVar6 != null) {
                gVar6.o(0, list);
            }
            g gVar7 = this.f68309c;
            if (!(gVar7 == null || (o02 = gVar7.o0()) == null)) {
                o02.e(false);
            }
        }
        if (!list.isEmpty()) {
            hideLoading();
        }
        if (this.f68311e == UGCVideoPlayFrom.ON_LINE_VIDEO) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i1 i1Var = (i1) it.next();
                if (i1Var instanceof UGCVideo) {
                    uGCVideo = (UGCVideo) i1Var;
                } else {
                    uGCVideo = null;
                }
                if (uGCVideo != null) {
                    arrayList.add(uGCVideo);
                }
            }
            if (!arrayList.isEmpty()) {
                v0().u(arrayList, z10);
            }
        }
    }

    private final void O0(String str, String str2) {
        if (str2 == null) {
            int i11 = b.f68318a[this.f68311e.ordinal()];
            if (i11 == 1) {
                str2 = this.f68310d;
            } else if (i11 == 2) {
                str2 = v0().E();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        int i12 = b.f68318a[this.f68311e.ordinal()];
        if (i12 == 1) {
            t0().f().q(str);
        } else if (i12 == 2) {
            v0().f0(str);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.f68310d = str;
        g gVar = this.f68309c;
        if (gVar != null) {
            gVar.E1(str, str2);
        }
    }

    static /* synthetic */ void P0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        uGCVideoDialogPlayListFragment.O0(str, str2);
    }

    private final void hideLoading() {
        ProgressBar progressBar;
        l lVar = (l) getMViewBinding();
        if (lVar != null && (progressBar = lVar.f76873b) != null) {
            jg.c.g(progressBar);
        }
    }

    private final void initExposureHelper() {
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        String str;
        String str2;
        if (this.f68311e == UGCVideoPlayFrom.ON_LINE_VIDEO && getMViewBinding() != null) {
            Fragment parentFragment = getParentFragment();
            String str3 = null;
            if (parentFragment instanceof UGCVideoDetailBaseFragment) {
                uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) parentFragment;
            } else {
                uGCVideoDetailBaseFragment = null;
            }
            com.transsion.ugcvideodetail.hepler.g gVar = com.transsion.ugcvideodetail.hepler.g.f68494a;
            g4.a mViewBinding = getMViewBinding();
            Intrinsics.e(mViewBinding);
            RecyclerView recyclerView = ((l) mViewBinding).f76874c;
            Intrinsics.g(recyclerView, "recyclerView");
            UGCVideoDetailViewModel v02 = v0();
            String str4 = this.f68313g;
            n1 n1Var = new n1(this);
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str2 = uGCVideoDetailBaseFragment.A0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.z0();
            }
            this.f68312f = com.transsion.ugcvideodetail.hepler.g.b(gVar, recyclerView, v02, str4, n1Var, str, str2, str3, (Boolean) null, 128, (Object) null);
        }
    }

    private final void showLoading() {
        ProgressBar progressBar;
        l lVar = (l) getMViewBinding();
        if (lVar != null && (progressBar = lVar.f76873b) != null) {
            jg.c.k(progressBar);
        }
    }

    private final UGCLocalVideoDetailViewModel t0() {
        return (UGCLocalVideoDetailViewModel) this.f68308b.getValue();
    }

    private final UGCVideoDetailViewModel v0() {
        return (UGCVideoDetailViewModel) this.f68307a.getValue();
    }

    private final void w0(boolean z10, boolean z11) {
        f h02;
        f h03;
        f h04;
        if (z10) {
            if (z11) {
                g gVar = this.f68309c;
                if (gVar != null && (h04 = gVar.h0()) != null) {
                    h04.s();
                    return;
                }
                return;
            }
            a.C0299a.v(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "handleLoadMoreState false", false, 4, (Object) null);
            g gVar2 = this.f68309c;
            if (!(gVar2 == null || (h03 = gVar2.h0()) == null)) {
                f.u(h03, false, 1, (Object) null);
            }
            g gVar3 = this.f68309c;
            if (gVar3 != null && (h02 = gVar3.h0()) != null) {
                h02.z(false);
            }
        }
    }

    private final void x0(UGCVideoList uGCVideoList) {
        List<Object> list;
        Integer num;
        UGCVideoList uGCVideoList2 = uGCVideoList;
        List<UGCVideo> items = uGCVideoList.getItems();
        if (items != null) {
            g gVar = this.f68309c;
            if (gVar == null || (list = gVar.getData()) == null) {
                list = CollectionsKt.l();
            }
            boolean z10 = false;
            if (items.isEmpty()) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.v(aVar, "UGCVideoDialogPlayListFragment", "handlePlayListData isEmpty", false, 4, (Object) null);
                if (!G0(items)) {
                    a.C0299a.f(aVar, "UGCVideoDialogPlayListFragment", "handlePlayListData: Empty data not for current tab, ignoring", false, 4, (Object) null);
                    return;
                }
                boolean isLoadDown = uGCVideoList.isLoadDown();
                Pager pager = uGCVideoList.getPager();
                if (pager != null) {
                    z10 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
                }
                w0(isLoadDown, z10);
            } else if (!G0(items)) {
                a.C0299a aVar2 = lg.a.f27369a;
                int i11 = this.f68315i;
                int i12 = this.f68316j;
                a.C0299a.f(aVar2, "UGCVideoDialogPlayListFragment", "handlePlayListData: Data not for current tab (tab range: " + i11 + "-" + i12 + "), ignoring", false, 4, (Object) null);
            } else {
                a.C0299a aVar3 = lg.a.f27369a;
                UGCVideo uGCVideo = (UGCVideo) CollectionsKt.k0(items);
                if (uGCVideo != null) {
                    num = Integer.valueOf(uGCVideo.getPlayListPosition());
                } else {
                    num = null;
                }
                a.C0299a.v(aVar3, "UGCVideoDialogPlayListFragment", "handlePlayListData playListPosition:" + num, false, 4, (Object) null);
                ArrayList arrayList = new ArrayList();
                for (Object next : items) {
                    int videoUGCPosition = ((UGCVideo) next).videoUGCPosition();
                    int i13 = this.f68315i;
                    if (videoUGCPosition <= this.f68316j && i13 <= videoUGCPosition) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    a.C0299a.v(lg.a.f27369a, "UGCVideoDialogPlayListFragment", "当前 tab 没有新数据，只处理 loadmore 状态", false, 4, (Object) null);
                    boolean isLoadDown2 = uGCVideoList.isLoadDown();
                    Pager pager2 = uGCVideoList.getPager();
                    if (pager2 != null) {
                        z10 = Intrinsics.c(pager2.getHasMore(), Boolean.TRUE);
                    }
                    w0(isLoadDown2, z10);
                } else if (list.isEmpty()) {
                    N0(uGCVideoList.isLoadDown(), CollectionsKt.U0(arrayList), uGCVideoList2);
                    hideLoading();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String videoUGCId = ((i1) it.next()).videoUGCId();
                        if (videoUGCId != null) {
                            arrayList2.add(videoUGCId);
                        }
                    }
                    Set W0 = CollectionsKt.W0(arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object next2 : arrayList) {
                        if (!CollectionsKt.b0(W0, ((UGCVideo) next2).videoUGCId())) {
                            arrayList3.add(next2);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        N0(uGCVideoList.isLoadDown(), CollectionsKt.U0(arrayList3), uGCVideoList2);
                        hideLoading();
                        return;
                    }
                    boolean isLoadDown3 = uGCVideoList.isLoadDown();
                    Pager pager3 = uGCVideoList.getPager();
                    if (pager3 != null) {
                        z10 = Intrinsics.c(pager3.getHasMore(), Boolean.TRUE);
                    }
                    w0(isLoadDown3, z10);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final UGCVideo y0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, int i11) {
        i1 i1Var;
        List<Object> data;
        g gVar = uGCVideoDialogPlayListFragment.f68309c;
        if (gVar == null || (data = gVar.getData()) == null) {
            i1Var = null;
        } else {
            i1Var = (i1) CollectionsKt.l0(data, i11);
        }
        if (i1Var instanceof UGCVideo) {
            return (UGCVideo) i1Var;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final void z0(UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment, g gVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        g gVar2;
        List<Object> data;
        i1 i1Var;
        String str;
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        String str2;
        String str3;
        String str4;
        String str5;
        UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment2 = uGCVideoDialogPlayListFragment;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000) && (gVar2 = uGCVideoDialogPlayListFragment2.f68309c) != null && (data = gVar2.getData()) != null && (i1Var = (i1) CollectionsKt.l0(data, i11)) != null) {
            String videoUGCId = i1Var.videoUGCId();
            UGCVideoPlayFrom uGCVideoPlayFrom = uGCVideoDialogPlayListFragment2.f68311e;
            int[] iArr = b.f68318a;
            int i12 = iArr[uGCVideoPlayFrom.ordinal()];
            if (i12 == 1) {
                str = uGCVideoDialogPlayListFragment2.f68310d;
            } else if (i12 == 2) {
                str = uGCVideoDialogPlayListFragment.v0().E();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (!Intrinsics.c(videoUGCId, str) || videoUGCId == null || videoUGCId.length() == 0) {
                Fragment parentFragment = uGCVideoDialogPlayListFragment.getParentFragment();
                if (parentFragment instanceof UGCVideoDetailBaseFragment) {
                    uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) parentFragment;
                } else {
                    uGCVideoDetailBaseFragment = null;
                }
                if (!(str == null || str.length() == 0 || uGCVideoDetailBaseFragment == null)) {
                    uGCVideoDetailBaseFragment.M0();
                }
                int i13 = iArr[uGCVideoDialogPlayListFragment2.f68311e.ordinal()];
                if (i13 == 1) {
                    String videoResourceId = i1Var.videoResourceId();
                    if (videoResourceId != null) {
                        uGCVideoDialogPlayListFragment.t0().h(videoResourceId);
                    }
                } else if (i13 == 2) {
                    UGCVideoDetailViewModel v02 = uGCVideoDialogPlayListFragment.v0();
                    String videoUGCId2 = i1Var.videoUGCId();
                    if (videoUGCId2 == null) {
                        videoUGCId2 = "";
                    }
                    v02.c0(videoUGCId2, (String) uGCVideoDialogPlayListFragment.v0().B().f());
                    if (i1Var instanceof UGCVideo) {
                        com.transsion.ugcvideodetail.hepler.g gVar3 = com.transsion.ugcvideodetail.hepler.g.f68494a;
                        UGCVideo uGCVideo = (UGCVideo) i1Var;
                        String str6 = uGCVideoDialogPlayListFragment2.f68313g;
                        if (uGCVideoDetailBaseFragment != null) {
                            str3 = uGCVideoDetailBaseFragment.C0();
                        } else {
                            str3 = null;
                        }
                        if (uGCVideoDetailBaseFragment != null) {
                            str4 = uGCVideoDetailBaseFragment.A0();
                        } else {
                            str4 = null;
                        }
                        if (uGCVideoDetailBaseFragment != null) {
                            str5 = uGCVideoDetailBaseFragment.z0();
                        } else {
                            str5 = null;
                        }
                        gVar3.c(uGCVideo, i11, str6, str3, str4, str5);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                int i14 = iArr[uGCVideoDialogPlayListFragment2.f68311e.ordinal()];
                if (i14 == 1) {
                    str2 = uGCVideoDialogPlayListFragment2.f68310d;
                } else if (i14 == 2) {
                    str2 = uGCVideoDialogPlayListFragment.v0().E();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                g gVar4 = gVar;
                gVar.E1(i1Var.videoUGCId(), str2);
                String videoUGCId3 = i1Var.videoUGCId();
                if (videoUGCId3 != null) {
                    uGCVideoDialogPlayListFragment.H0(videoUGCId3);
                }
                if (uGCVideoDialogPlayListFragment2.f68311e == UGCVideoPlayFrom.ON_LINE_VIDEO) {
                    uGCVideoDialogPlayListFragment.L0(i1Var.videoUGCId());
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void K0() {
        /*
            r5 = this;
            com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r0 = r5.f68311e
            int[] r1 = com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment.b.f68318a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 2
            r3 = 0
            if (r0 == r1) goto L_0x002e
            if (r0 != r2) goto L_0x0028
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r0 = r5.v0()
            androidx.lifecycle.LiveData r0 = r0.G()
            java.lang.Object r0 = r0.f()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r0
            if (r0 == 0) goto L_0x0026
            java.lang.String r0 = r0.getUgcVideoId()
            goto L_0x0042
        L_0x0026:
            r0 = r3
            goto L_0x0042
        L_0x0028:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L_0x002e:
            com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel r0 = r5.t0()
            androidx.lifecycle.b0 r0 = r0.i()
            java.lang.Object r0 = r0.f()
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0
            if (r0 == 0) goto L_0x0026
            java.lang.String r0 = r0.getUgcVideoId()
        L_0x0042:
            if (r0 == 0) goto L_0x0092
            int r1 = r0.length()
            if (r1 != 0) goto L_0x004b
            goto L_0x0092
        L_0x004b:
            com.transsion.ugcvideodetail.adapter.g r1 = r5.f68309c
            if (r1 == 0) goto L_0x0055
            java.util.List r1 = r1.getData()
            if (r1 != 0) goto L_0x0059
        L_0x0055:
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
        L_0x0059:
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0092
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r4 = r1 instanceof java.util.Collection
            if (r4 == 0) goto L_0x0072
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x0072
            goto L_0x0092
        L_0x0072:
            java.util.Iterator r1 = r1.iterator()
        L_0x0076:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0092
            java.lang.Object r4 = r1.next()
            lj.i1 r4 = (lj.i1) r4
            java.lang.String r4 = r4.videoUGCId()
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r0)
            if (r4 == 0) goto L_0x0076
            P0(r5, r0, r3, r2, r3)
            r5.H0(r0)
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment.K0():void");
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        RecyclerView recyclerView;
        g gVar = new g(true);
        gVar.w1(new k1(this, gVar));
        if (this.f68311e == UGCVideoPlayFrom.ON_LINE_VIDEO) {
            gVar.h0().z(true);
            gVar.h0().y(true);
            gVar.h0().E(3);
            gVar.h0().D(new l1(this));
            gVar.o0().d(true);
            gVar.o0().c(2);
            gVar.o0().b(new m1(this));
        }
        this.f68309c = gVar;
        l lVar = (l) getMViewBinding();
        if (!(lVar == null || (recyclerView = lVar.f76874c) == null)) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
            recyclerView.setAdapter(this.f68309c);
        }
        initExposureHelper();
    }

    public void initViewModel() {
        int i11 = b.f68318a[this.f68311e.ordinal()];
        if (i11 == 1) {
            t0().k().j(this, new c(new i1(this)));
            t0().i().j(this, new c(new j1(this)));
        } else if (i11 == 2) {
            v0().C().j(this, new c(new g1(this)));
            v0().M().j(this, new c(new h1(this)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public void onHiddenChanged(boolean z10) {
        sj.b bVar;
        super.onHiddenChanged(z10);
        if (z10 && (bVar = this.f68312f) != null) {
            bVar.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f68312f;
        if (bVar != null) {
            bVar.f();
        }
    }

    public void receiveArguments() {
        int i11;
        Fragment parentFragment;
        super.receiveArguments();
        Bundle arguments = getArguments();
        int i12 = 0;
        if (arguments != null) {
            i12 = arguments.getInt("tab_index", 0);
        }
        this.f68314h = i12;
        Bundle arguments2 = getArguments();
        int i13 = 1;
        if (arguments2 != null) {
            i13 = arguments2.getInt("tab_start_position", 1);
        }
        this.f68315i = i13;
        Bundle arguments3 = getArguments();
        int i14 = 50;
        if (arguments3 != null) {
            i14 = arguments3.getInt("tab_end_position", 50);
        }
        this.f68316j = i14;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            i11 = arguments4.getInt("video_from");
        } else {
            i11 = UGCVideoPlayFrom.ON_LINE_VIDEO.getValue();
        }
        UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (i11 != uGCVideoPlayFrom.getValue()) {
            uGCVideoPlayFrom = UGCVideoPlayFrom.LOCAL_VIDEO;
        }
        this.f68311e = uGCVideoPlayFrom;
        Fragment parentFragment2 = getParentFragment();
        String str = null;
        if (!(parentFragment2 == null || (parentFragment = parentFragment2.getParentFragment()) == null || !(parentFragment instanceof UGCVideoDetailBaseFragment))) {
            str = ((UGCVideoDetailBaseFragment) parentFragment).x0();
        }
        this.f68313g = str;
    }

    public final void s0() {
        List<Object> list;
        if (this.f68311e == UGCVideoPlayFrom.ON_LINE_VIDEO) {
            g gVar = this.f68309c;
            if (gVar == null || (list = gVar.getData()) == null) {
                list = CollectionsKt.l();
            }
            if (!list.isEmpty()) {
                hideLoading();
                return;
            }
            List list2 = (List) v0().C().f();
            if (list2 == null) {
                list2 = CollectionsKt.l();
            }
            Iterable<UGCVideo> iterable = list2;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (UGCVideo playListPosition : iterable) {
                    int playListPosition2 = playListPosition.getPlayListPosition();
                    int i11 = this.f68315i;
                    if (playListPosition2 <= this.f68316j && i11 <= playListPosition2) {
                        hideLoading();
                        return;
                    }
                }
            }
            showLoading();
            String str = (String) v0().B().f();
            if (str != null) {
                int min = Math.min(this.f68315i + 8, this.f68316j);
                a.C0299a aVar = lg.a.f27369a;
                int i12 = this.f68314h;
                int i13 = this.f68315i;
                a.C0299a.f(aVar, "UGCVideoDialogPlayListFragment", "checkAndLoadDataIfNeeded: tabIndex=" + i12 + ", requesting data range=[" + i13 + "-" + min + "]", false, 4, (Object) null);
                v0().X(str, this.f68315i, min, true);
            }
        }
    }

    /* renamed from: u0 */
    public l getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        l c11 = l.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void retryLoadData() {
    }
}
