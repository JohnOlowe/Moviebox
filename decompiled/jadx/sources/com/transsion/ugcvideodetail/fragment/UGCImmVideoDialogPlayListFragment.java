package com.transsion.ugcvideodetail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.y;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jg.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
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
import lg.a;
import nh.m;
import qv.l;
import r6.f;
import r6.g;

@SourceDebugExtension
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 W2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J%\u0010\u000b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\r\u0010%\u001a\u00020\u0005¢\u0006\u0004\b%\u0010\u0004J\r\u0010&\u001a\u00020\u0005¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0015H\u0016¢\u0006\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00106\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u00102R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010O\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010JR\u0014\u0010Q\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\bP\u0010JR\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0R8\u0002X\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006X"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDialogPlayListFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lqv/l;", "<init>", "()V", "", "showLoading", "hideLoading", "", "videoId", "previousVideoId", "I0", "(Ljava/lang/String;Ljava/lang/String;)V", "E0", "H0", "ugcVideoId", "C0", "(Ljava/lang/String;)V", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "newList", "", "isLoadDown", "hasMore", "B0", "(Ljava/util/List;ZZ)V", "initExposureHelper", "Landroid/view/LayoutInflater;", "inflater", "t0", "(Landroid/view/LayoutInflater;)Lqv/l;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isAudioShowNoNetworkLayout", "()Z", "receiveArguments", "initViewData", "r0", "G0", "initViewModel", "initListener", "retryLoadData", "onPause", "hidden", "onHiddenChanged", "(Z)V", "Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "a", "Lkotlin/Lazy;", "u0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "viewModel", "b", "s0", "recVideoViewModel", "Lcom/transsion/ugcvideodetail/adapter/b;", "c", "Lcom/transsion/ugcvideodetail/adapter/b;", "playListAdapter", "Lsj/b;", "d", "Lsj/b;", "exposureHelper", "e", "Ljava/lang/String;", "currentPlayingId", "f", "Z", "isCollectionList", "g", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "curVideo", "", "h", "I", "tabIndex", "i", "tabStartPosition", "j", "tabEndPosition", "k", "scrollOffset", "Landroidx/lifecycle/c0;", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideoContent;", "l", "Landroidx/lifecycle/c0;", "playListObserver", "m", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCImmVideoDialogPlayListFragment extends PageStatusFragment<l> {

    /* renamed from: m  reason: collision with root package name */
    public static final a f68213m = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68214a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68215b;

    /* renamed from: c  reason: collision with root package name */
    private com.transsion.ugcvideodetail.adapter.b f68216c;

    /* renamed from: d  reason: collision with root package name */
    private sj.b f68217d;

    /* renamed from: e  reason: collision with root package name */
    private String f68218e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f68219f = true;

    /* renamed from: g  reason: collision with root package name */
    private UGCImmVideo f68220g;

    /* renamed from: h  reason: collision with root package name */
    private int f68221h;

    /* renamed from: i  reason: collision with root package name */
    private int f68222i = 1;

    /* renamed from: j  reason: collision with root package name */
    private int f68223j = 50;

    /* renamed from: k  reason: collision with root package name */
    private final int f68224k = ((y.e() / 2) - dk.a.b(80));

    /* renamed from: l  reason: collision with root package name */
    private final c0 f68225l = new m(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCImmVideoDialogPlayListFragment a(boolean z10, int i11, int i12, int i13) {
            UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment = new UGCImmVideoDialogPlayListFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("ISC_COLLECTION_LIST", z10);
            bundle.putInt("tab_index", i11);
            bundle.putInt("tab_start_position", i12);
            bundle.putInt("tab_end_position", i13);
            uGCImmVideoDialogPlayListFragment.setArguments(bundle);
            return uGCImmVideoDialogPlayListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68226a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68226a = function1;
        }

        public final Function a() {
            return this.f68226a;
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
            this.f68226a.invoke(obj);
        }
    }

    public UGCImmVideoDialogPlayListFragment() {
        Class<UGCImmVideoDetailViewModel> cls = UGCImmVideoDetailViewModel.class;
        this.f68214a = FragmentViewModelLazyKt.a(this, Reflection.b(cls), new UGCImmVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$1(this), new UGCImmVideoDialogPlayListFragment$special$$inlined$activityViewModels$default$2(this));
        UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$1 uGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$1 = new UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$1(this);
        this.f68215b = FragmentViewModelLazyKt.a(this, Reflection.b(cls), new UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$2(uGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$1), new UGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$3(uGCImmVideoDialogPlayListFragment$special$$inlined$viewModels$default$1, this));
    }

    /* access modifiers changed from: private */
    public static final Unit A0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, String str) {
        if (!(str == null || str.length() == 0)) {
            J0(uGCImmVideoDialogPlayListFragment, str, (String) null, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void B0(List list, boolean z10, boolean z11) {
        int i11;
        UGCVideo ugcVideo;
        Integer num;
        boolean z12 = z10;
        com.transsion.ugcvideodetail.adapter.b bVar = this.f68216c;
        if (bVar != null) {
            List<Object> data = bVar.getData();
            if (data.isEmpty()) {
                bVar.n1(CollectionsKt.U0(list));
                if (!z12) {
                    bVar.o0().e(false);
                } else if (z11) {
                    bVar.h0().s();
                } else {
                    f.u(bVar.h0(), false, 1, (Object) null);
                    bVar.h0().z(false);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = data.iterator();
                while (it.hasNext()) {
                    UGCVideo ugcVideo2 = ((UGCImmVideo) it.next()).getUgcVideo();
                    if (ugcVideo2 != null) {
                        num = Integer.valueOf(ugcVideo2.videoUGCPosition());
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        arrayList.add(num);
                    }
                }
                Set W0 = CollectionsKt.W0(arrayList);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (true) {
                    i11 = -1;
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    UGCVideo ugcVideo3 = ((UGCImmVideo) next).getUgcVideo();
                    if (ugcVideo3 != null) {
                        i11 = ugcVideo3.videoUGCPosition();
                    }
                    if (i11 > 0 && !W0.contains(Integer.valueOf(i11))) {
                        arrayList2.add(next);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    if (z12) {
                        bVar.q(arrayList2);
                    } else {
                        bVar.o(0, arrayList2);
                    }
                    if (!z12) {
                        bVar.o0().e(false);
                    } else if (z11) {
                        bVar.h0().s();
                    } else {
                        f.u(bVar.h0(), false, 1, (Object) null);
                        bVar.h0().z(false);
                    }
                    UGCImmVideo uGCImmVideo = (UGCImmVideo) CollectionsKt.k0(bVar.getData());
                    if (!(uGCImmVideo == null || (ugcVideo = uGCImmVideo.getUgcVideo()) == null)) {
                        i11 = ugcVideo.videoUGCPosition();
                    }
                    if (i11 > 1) {
                        bVar.o0().d(true);
                    }
                    a.C0299a.f(lg.a.f27369a, "UGCImmVideoDialogPlayListFragment", "insertCollectionList: isLoadDown=" + z12 + ", inserted=" + arrayList2.size() + ", adapterSize=" + bVar.getData().size() + ", firstPosition=" + i11, false, 4, (Object) null);
                } else if (!z12) {
                    bVar.o0().e(false);
                } else if (z11) {
                    bVar.h0().s();
                } else {
                    f.u(bVar.h0(), false, 1, (Object) null);
                    bVar.h0().z(false);
                }
            }
        }
    }

    private final void C0(String str) {
        l lVar;
        RecyclerView recyclerView;
        if (str != null && str.length() != 0 && getMViewBinding() != null && this.f68216c != null && (lVar = (l) getMViewBinding()) != null && (recyclerView = lVar.f76874c) != null) {
            recyclerView.postDelayed(new t(this, str), 200);
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, String str) {
        int i11;
        RecyclerView.m mVar;
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView;
        List<Object> data;
        List<Object> data2;
        String str2;
        com.transsion.ugcvideodetail.adapter.b bVar = uGCImmVideoDialogPlayListFragment.f68216c;
        int i12 = -1;
        int i13 = 0;
        Unit unit = null;
        if (bVar != null && (data2 = bVar.getData()) != null) {
            Iterator<Object> it = data2.iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UGCVideo ugcVideo = ((UGCImmVideo) it.next()).getUgcVideo();
                if (ugcVideo != null) {
                    str2 = ugcVideo.videoUGCId();
                } else {
                    str2 = null;
                }
                if (Intrinsics.c(str2, str)) {
                    i12 = i14;
                    break;
                }
                i14++;
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        com.transsion.ugcvideodetail.adapter.b bVar2 = uGCImmVideoDialogPlayListFragment.f68216c;
        if (bVar2 == null || (data = bVar2.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        a.C0299a.f(aVar, "UGCImmVideoDialogPlayListFragment", "listScrollToPosition id:" + str + ", position:" + i12 + ", dataSize:" + i11, false, 4, (Object) null);
        if (i12 >= 0) {
            try {
                Result.Companion companion = Result.Companion;
                l lVar = (l) uGCImmVideoDialogPlayListFragment.getMViewBinding();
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
                    int i15 = uGCImmVideoDialogPlayListFragment.f68224k;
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

    private final void E0() {
        UGCVideo ugcVideo;
        UGCVideoBelongToCollection belongToCollection;
        String collectionId;
        List<Object> list;
        int i11;
        f h02;
        f h03;
        UGCVideo ugcVideo2;
        UGCImmVideo uGCImmVideo = this.f68220g;
        if (uGCImmVideo != null && (ugcVideo = uGCImmVideo.getUgcVideo()) != null && (belongToCollection = ugcVideo.getBelongToCollection()) != null && (collectionId = belongToCollection.getCollectionId()) != null) {
            com.transsion.ugcvideodetail.adapter.b bVar = this.f68216c;
            if (bVar == null || (list = bVar.getData()) == null) {
                list = CollectionsKt.l();
            }
            UGCImmVideo uGCImmVideo2 = (UGCImmVideo) CollectionsKt.v0(list);
            if (uGCImmVideo2 == null || (ugcVideo2 = uGCImmVideo2.getUgcVideo()) == null) {
                i11 = this.f68222i - 1;
            } else {
                i11 = ugcVideo2.videoUGCPosition();
            }
            int i12 = this.f68223j;
            if (i11 >= i12) {
                com.transsion.ugcvideodetail.adapter.b bVar2 = this.f68216c;
                if (!(bVar2 == null || (h03 = bVar2.h0()) == null)) {
                    f.u(h03, false, 1, (Object) null);
                }
                com.transsion.ugcvideodetail.adapter.b bVar3 = this.f68216c;
                if (!(bVar3 == null || (h02 = bVar3.h0()) == null)) {
                    h02.z(false);
                }
                a.C0299a aVar = lg.a.f27369a;
                int i13 = this.f68223j;
                a.C0299a.f(aVar, "UGCImmVideoDialogPlayListFragment", "loadMoreData: reached tab end position " + i13 + ", stop loading", false, 4, (Object) null);
                return;
            }
            int i14 = i11 + 1;
            int min = Math.min(i11 + 9, i12);
            a.C0299a aVar2 = lg.a.f27369a;
            int i15 = this.f68221h;
            int i16 = this.f68222i;
            int i17 = this.f68223j;
            a.C0299a.f(aVar2, "UGCImmVideoDialogPlayListFragment", "loadMoreData: tabIndex=" + i15 + ", startPosition=" + i14 + ", endPosition=" + min + ", tabRange=[" + i16 + "-" + i17 + "]", false, 4, (Object) null);
            if (this.f68219f) {
                UGCImmVideoDetailViewModel.Q0(u0(), collectionId, this.f68222i, min, true, false, 16, (Object) null);
            } else {
                s0().P0(collectionId, this.f68222i, min, true, true);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0046  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void F0(com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment r9, com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent r10) {
        /*
            r9.hideLoading()
            if (r10 == 0) goto L_0x000a
            java.util.List r0 = r10.getList()
            goto L_0x000b
        L_0x000a:
            r0 = 0
        L_0x000b:
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x0099
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0018
            goto L_0x0099
        L_0x0018:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.k0(r0)
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r1 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r1
            r2 = -1
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x002a
            boolean r1 = r1.isCollectionList()
            if (r1 != r3) goto L_0x002a
            goto L_0x0040
        L_0x002a:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.k0(r0)
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r1 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r1
            if (r1 == 0) goto L_0x003d
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.getUgcVideo()
            if (r1 == 0) goto L_0x003d
            int r1 = r1.videoUGCPosition()
            goto L_0x003e
        L_0x003d:
            r1 = r2
        L_0x003e:
            if (r1 == r2) goto L_0x0042
        L_0x0040:
            r1 = r3
            goto L_0x0043
        L_0x0042:
            r1 = r4
        L_0x0043:
            if (r1 != 0) goto L_0x0046
            return
        L_0x0046:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0051:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x007b
            java.lang.Object r5 = r0.next()
            r6 = r5
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r6 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r6
            com.transsion.ugcvideodetail.api.bean.UGCVideo r6 = r6.getUgcVideo()
            if (r6 == 0) goto L_0x0069
            int r6 = r6.videoUGCPosition()
            goto L_0x006a
        L_0x0069:
            r6 = r2
        L_0x006a:
            int r7 = r9.f68222i
            int r8 = r9.f68223j
            if (r6 > r8) goto L_0x0074
            if (r7 > r6) goto L_0x0074
            r6 = r3
            goto L_0x0075
        L_0x0074:
            r6 = r4
        L_0x0075:
            if (r6 == 0) goto L_0x0051
            r1.add(r5)
            goto L_0x0051
        L_0x007b:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x0082
            return
        L_0x0082:
            boolean r0 = r10.isLoadDown()
            com.transsion.moviedetailapi.bean.Pager r10 = r10.getPager()
            if (r10 == 0) goto L_0x0096
            java.lang.Boolean r10 = r10.getHasMore()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r10, r2)
        L_0x0096:
            r9.B0(r1, r0, r4)
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment.F0(com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment, com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent):void");
    }

    private final void H0() {
        UGCVideo ugcVideo;
        UGCVideoBelongToCollection belongToCollection;
        String collectionId;
        List<Object> list;
        int i11;
        g o02;
        g o03;
        g o04;
        UGCVideo ugcVideo2;
        UGCImmVideo uGCImmVideo = this.f68220g;
        if (uGCImmVideo != null && (ugcVideo = uGCImmVideo.getUgcVideo()) != null && (belongToCollection = ugcVideo.getBelongToCollection()) != null && (collectionId = belongToCollection.getCollectionId()) != null) {
            com.transsion.ugcvideodetail.adapter.b bVar = this.f68216c;
            if (bVar == null || (list = bVar.getData()) == null) {
                list = CollectionsKt.l();
            }
            UGCImmVideo uGCImmVideo2 = (UGCImmVideo) CollectionsKt.k0(list);
            if (uGCImmVideo2 == null || (ugcVideo2 = uGCImmVideo2.getUgcVideo()) == null) {
                i11 = this.f68222i;
            } else {
                i11 = ugcVideo2.videoUGCPosition();
            }
            if (i11 <= this.f68222i) {
                com.transsion.ugcvideodetail.adapter.b bVar2 = this.f68216c;
                if (!(bVar2 == null || (o04 = bVar2.o0()) == null)) {
                    o04.d(false);
                }
                a.C0299a.f(lg.a.f27369a, "UGCImmVideoDialogPlayListFragment", "upFetchData: reached tab start position " + this.f68222i + ", stop loading", false, 4, (Object) null);
            } else if (i11 <= 1) {
                com.transsion.ugcvideodetail.adapter.b bVar3 = this.f68216c;
                if (bVar3 != null && (o03 = bVar3.o0()) != null) {
                    o03.d(false);
                }
            } else {
                com.transsion.ugcvideodetail.adapter.b bVar4 = this.f68216c;
                if (!(bVar4 == null || (o02 = bVar4.o0()) == null)) {
                    o02.e(true);
                }
                int i12 = i11 - 1;
                int max = Math.max(i11 - 9, this.f68222i);
                a.C0299a.f(lg.a.f27369a, "UGCImmVideoDialogPlayListFragment", "upFetchData: tabIndex=" + this.f68221h + ", startPosition=" + max + ", endPosition=" + i12 + ", tabRange=[" + this.f68222i + "-" + this.f68223j + "]", false, 4, (Object) null);
                if (this.f68219f) {
                    UGCImmVideoDetailViewModel.Q0(u0(), collectionId, this.f68222i, i12, true, false, 16, (Object) null);
                } else {
                    s0().P0(collectionId, this.f68222i, i12, true, true);
                }
            }
        }
    }

    private final void I0(String str, String str2) {
        this.f68218e = str;
        com.transsion.ugcvideodetail.adapter.b bVar = this.f68216c;
        if (bVar != null) {
            if (str2 == null) {
                str2 = str;
            }
            bVar.E1(str, str2);
        }
    }

    static /* synthetic */ void J0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        uGCImmVideoDialogPlayListFragment.I0(str, str2);
    }

    private final void hideLoading() {
        ProgressBar progressBar;
        l lVar = (l) getMViewBinding();
        if (lVar != null && (progressBar = lVar.f76873b) != null) {
            c.g(progressBar);
        }
    }

    private final void initExposureHelper() {
        com.transsion.ugcvideodetail.hepler.g gVar = com.transsion.ugcvideodetail.hepler.g.f68494a;
        g4.a mViewBinding = getMViewBinding();
        Intrinsics.e(mViewBinding);
        RecyclerView recyclerView = ((l) mViewBinding).f76874c;
        Intrinsics.g(recyclerView, "recyclerView");
        this.f68217d = gVar.a(recyclerView, u0(), "/ugc_video/immersive_detail", new r(this), u0().T(), u0().P(), u0().O(), Boolean.valueOf(u0().Y0()));
    }

    private final UGCImmVideoDetailViewModel s0() {
        return (UGCImmVideoDetailViewModel) this.f68215b.getValue();
    }

    private final void showLoading() {
        ProgressBar progressBar;
        l lVar = (l) getMViewBinding();
        if (lVar != null && (progressBar = lVar.f76873b) != null) {
            c.k(progressBar);
        }
    }

    private final UGCImmVideoDetailViewModel u0() {
        return (UGCImmVideoDetailViewModel) this.f68214a.getValue();
    }

    /* access modifiers changed from: private */
    public static final UGCVideo v0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, int i11) {
        List<Object> data;
        UGCImmVideo uGCImmVideo;
        com.transsion.ugcvideodetail.adapter.b bVar = uGCImmVideoDialogPlayListFragment.f68216c;
        if (bVar == null || (data = bVar.getData()) == null || (uGCImmVideo = (UGCImmVideo) CollectionsKt.l0(data, i11)) == null) {
            return null;
        }
        return uGCImmVideo.getUgcVideo();
    }

    /* JADX WARNING: type inference failed for: r9v1, types: [androidx.fragment.app.Fragment] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void w0(com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment r9, com.chad.library.adapter.base.BaseQuickAdapter r10, android.view.View r11, int r12) {
        /*
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r10 = "view"
            kotlin.jvm.internal.Intrinsics.h(r11, r10)
            com.transsion.baseui.util.c r10 = com.transsion.baseui.util.c.f52699a
            int r11 = r11.getId()
            r0 = 2000(0x7d0, double:9.88E-321)
            boolean r10 = r10.a(r11, r0)
            if (r10 == 0) goto L_0x0019
            return
        L_0x0019:
            com.transsion.ugcvideodetail.adapter.b r10 = r9.f68216c
            if (r10 == 0) goto L_0x00c3
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x00c3
            java.lang.Object r10 = kotlin.collections.CollectionsKt.l0(r10, r12)
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r10 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r10
            if (r10 != 0) goto L_0x002d
            goto L_0x00c3
        L_0x002d:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = r10.getUgcVideo()
            r0 = 0
            if (r11 == 0) goto L_0x0039
            java.lang.String r11 = r11.videoUGCId()
            goto L_0x003a
        L_0x0039:
            r11 = r0
        L_0x003a:
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r1 = r9.f68220g
            if (r1 == 0) goto L_0x0049
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.getUgcVideo()
            if (r1 == 0) goto L_0x0049
            java.lang.String r1 = r1.getUgcVideoId()
            goto L_0x004a
        L_0x0049:
            r1 = r0
        L_0x004a:
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r11, r1)
            if (r1 == 0) goto L_0x005a
            if (r11 == 0) goto L_0x005a
            int r1 = r11.length()
            if (r1 != 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            return
        L_0x005a:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r3 = r10.getUgcVideo()
            if (r3 == 0) goto L_0x0080
            com.transsion.ugcvideodetail.hepler.g r2 = com.transsion.ugcvideodetail.hepler.g.f68494a
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r1 = r9.u0()
            java.lang.String r6 = r1.T()
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r1 = r9.u0()
            java.lang.String r7 = r1.P()
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r1 = r9.u0()
            java.lang.String r8 = r1.O()
            java.lang.String r5 = "/ugc_video/immersive_detail"
            r4 = r12
            r2.c(r3, r4, r5, r6, r7, r8)
        L_0x0080:
            boolean r12 = r9.f68219f
            if (r12 == 0) goto L_0x00a0
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r12 = r9.u0()
            androidx.lifecycle.b0 r12 = r12.O0()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r10 = r10.getUgcVideo()
            if (r10 == 0) goto L_0x009b
            int r10 = r10.videoUGCPosition()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            goto L_0x009c
        L_0x009b:
            r10 = r0
        L_0x009c:
            r12.q(r10)
            goto L_0x00ae
        L_0x00a0:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r10 = r10.getUgcVideo()
            if (r10 == 0) goto L_0x00ae
            com.transsion.ugcvideodetail.fragment.s r12 = new com.transsion.ugcvideodetail.fragment.s
            r12.<init>(r9)
            pv.b.a(r10, r12)
        L_0x00ae:
            if (r11 == 0) goto L_0x00b3
            r9.C0(r11)
        L_0x00b3:
            androidx.fragment.app.Fragment r9 = r9.getParentFragment()
            boolean r10 = r9 instanceof com.transsion.baseui.dialog.BaseDialog
            if (r10 == 0) goto L_0x00be
            r0 = r9
            com.transsion.baseui.dialog.BaseDialog r0 = (com.transsion.baseui.dialog.BaseDialog) r0
        L_0x00be:
            if (r0 == 0) goto L_0x00c3
            r0.dismissAllowingStateLoss()
        L_0x00c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment.w0(com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    /* access modifiers changed from: private */
    public static final Navigator x0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment, Navigator navigator) {
        Intrinsics.h(navigator, "navigator");
        return navigator.K("parent_video_id", (String) uGCImmVideoDialogPlayListFragment.u0().D().f()).K("parent_track_id", uGCImmVideoDialogPlayListFragment.u0().T()).K("videoStyle", UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue());
    }

    /* access modifiers changed from: private */
    public static final void y0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment) {
        uGCImmVideoDialogPlayListFragment.E0();
    }

    /* access modifiers changed from: private */
    public static final void z0(UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment) {
        if (m.f34545a.e()) {
            uGCImmVideoDialogPlayListFragment.H0();
        }
    }

    public final void G0() {
        UGCVideo ugcVideo;
        String ugcVideoId;
        List<Object> list;
        String str;
        UGCImmVideo uGCImmVideo = this.f68220g;
        if (uGCImmVideo != null && (ugcVideo = uGCImmVideo.getUgcVideo()) != null && (ugcVideoId = ugcVideo.getUgcVideoId()) != null) {
            com.transsion.ugcvideodetail.adapter.b bVar = this.f68216c;
            if (bVar == null || (list = bVar.getData()) == null) {
                list = CollectionsKt.l();
            }
            if (!list.isEmpty()) {
                Iterable<UGCImmVideo> iterable = list;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    for (UGCImmVideo ugcVideo2 : iterable) {
                        UGCVideo ugcVideo3 = ugcVideo2.getUgcVideo();
                        if (ugcVideo3 != null) {
                            str = ugcVideo3.videoUGCId();
                        } else {
                            str = null;
                        }
                        if (Intrinsics.c(str, ugcVideoId)) {
                            J0(this, ugcVideoId, (String) null, 2, (Object) null);
                            C0(ugcVideoId);
                            return;
                        }
                    }
                }
            }
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        RecyclerView recyclerView;
        this.f68220g = (UGCImmVideo) u0().L0().f();
        com.transsion.ugcvideodetail.adapter.b bVar = new com.transsion.ugcvideodetail.adapter.b(true);
        bVar.w1(new n(this));
        bVar.h0().z(true);
        bVar.h0().y(true);
        bVar.h0().E(3);
        bVar.h0().D(new o(this));
        bVar.o0().d(true);
        bVar.o0().c(2);
        bVar.o0().b(new p(this));
        this.f68216c = bVar;
        l lVar = (l) getMViewBinding();
        if (!(lVar == null || (recyclerView = lVar.f76874c) == null)) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
            recyclerView.setAdapter(this.f68216c);
        }
        initExposureHelper();
    }

    public void initViewModel() {
        List<Object> list;
        int i11;
        if (this.f68219f) {
            List list2 = (List) u0().H0().f();
            if (list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object next : list2) {
                    UGCVideo ugcVideo = ((UGCImmVideo) next).getUgcVideo();
                    if (ugcVideo != null) {
                        i11 = ugcVideo.videoUGCPosition();
                    } else {
                        i11 = -1;
                    }
                    int i12 = this.f68222i;
                    if (i11 <= this.f68223j && i12 <= i11) {
                        arrayList.add(next);
                    }
                }
                com.transsion.ugcvideodetail.adapter.b bVar = this.f68216c;
                if (bVar != null) {
                    list = bVar.getData();
                } else {
                    list = null;
                }
                Collection collection = list;
                if ((collection == null || collection.isEmpty()) && !arrayList.isEmpty()) {
                    com.transsion.ugcvideodetail.adapter.b bVar2 = this.f68216c;
                    if (bVar2 != null) {
                        bVar2.n1(CollectionsKt.U0(arrayList));
                    }
                    String str = (String) u0().D().f();
                    if (str != null) {
                        J0(this, str, (String) null, 2, (Object) null);
                        C0(str);
                    }
                    hideLoading();
                }
            }
            u0().R0().j(this, this.f68225l);
            u0().D().j(this, new b(new q(this)));
            return;
        }
        s0().R0().j(this, this.f68225l);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void onHiddenChanged(boolean z10) {
        sj.b bVar;
        super.onHiddenChanged(z10);
        if (z10 && (bVar = this.f68217d) != null) {
            bVar.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f68217d;
        if (bVar != null) {
            bVar.f();
        }
    }

    public final void r0() {
        List<Object> list;
        UGCVideo ugcVideo;
        UGCVideoBelongToCollection belongToCollection;
        String collectionId;
        int i11;
        com.transsion.ugcvideodetail.adapter.b bVar = this.f68216c;
        if (bVar == null || (list = bVar.getData()) == null) {
            list = CollectionsKt.l();
        }
        if (!list.isEmpty()) {
            hideLoading();
            return;
        }
        if (this.f68219f) {
            List list2 = (List) u0().H0().f();
            if (list2 == null) {
                list2 = CollectionsKt.l();
            }
            Iterable<UGCImmVideo> iterable = list2;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (UGCImmVideo ugcVideo2 : iterable) {
                    UGCVideo ugcVideo3 = ugcVideo2.getUgcVideo();
                    if (ugcVideo3 != null) {
                        i11 = ugcVideo3.videoUGCPosition();
                    } else {
                        i11 = -1;
                    }
                    int i12 = this.f68222i;
                    if (i11 <= this.f68223j && i12 <= i11) {
                        hideLoading();
                        return;
                    }
                }
            }
        }
        showLoading();
        UGCImmVideo uGCImmVideo = this.f68220g;
        if (uGCImmVideo != null && (ugcVideo = uGCImmVideo.getUgcVideo()) != null && (belongToCollection = ugcVideo.getBelongToCollection()) != null && (collectionId = belongToCollection.getCollectionId()) != null) {
            int min = Math.min(this.f68222i + 8, this.f68223j);
            a.C0299a aVar = lg.a.f27369a;
            int i13 = this.f68221h;
            int i14 = this.f68222i;
            a.C0299a.f(aVar, "UGCImmVideoDialogPlayListFragment", "checkAndLoadDataIfNeeded: tabIndex=" + i13 + ", requesting data range=[" + i14 + "-" + min + "]", false, 4, (Object) null);
            if (this.f68219f) {
                UGCImmVideoDetailViewModel.Q0(u0(), collectionId, this.f68222i, min, true, false, 16, (Object) null);
            } else {
                s0().P0(collectionId, this.f68222i, min, true, true);
            }
        }
    }

    public void receiveArguments() {
        boolean z10;
        super.receiveArguments();
        Bundle arguments = getArguments();
        int i11 = 1;
        if (arguments != null) {
            z10 = arguments.getBoolean("ISC_COLLECTION_LIST", true);
        } else {
            z10 = true;
        }
        this.f68219f = z10;
        Bundle arguments2 = getArguments();
        int i12 = 0;
        if (arguments2 != null) {
            i12 = arguments2.getInt("tab_index", 0);
        }
        this.f68221h = i12;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i11 = arguments3.getInt("tab_start_position", 1);
        }
        this.f68222i = i11;
        Bundle arguments4 = getArguments();
        int i13 = 50;
        if (arguments4 != null) {
            i13 = arguments4.getInt("tab_end_position", 50);
        }
        this.f68223j = i13;
    }

    /* renamed from: t0 */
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
