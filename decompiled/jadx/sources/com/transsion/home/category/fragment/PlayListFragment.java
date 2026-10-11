package com.transsion.home.category.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.R$id;
import com.transsion.home.bean.PlayListResp;
import com.transsion.home.category.PlayListActivity;
import com.transsion.home.category.adapter.j;
import com.transsion.home.viewmodel.PlayListViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayListType;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import fl.k;
import fl.l;
import fl.n;
import fl.o;
import fl.p;
import fl.q;
import fl.r;
import fl.s;
import fl.u;
import fl.v;
import fl.w;
import gl.t;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import org.json.JSONObject;
import r6.f;
import rl.h;
import rl.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 X2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0007J\u000f\u0010.\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0012H\u0016¢\u0006\u0004\b3\u0010\u0004R\u0016\u00107\u001a\u0002048\u0002@\u0002X.¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0018\u0010@\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u0016\u0010C\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010S\u001a\u00020N8BX\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/transsion/home/category/fragment/PlayListFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lgl/t;", "<init>", "()V", "", "U0", "()Z", "Lcom/transsion/home/category/adapter/b;", "I0", "()Lcom/transsion/home/category/adapter/b;", "Lcom/transsion/home/category/adapter/j;", "M0", "()Lcom/transsion/home/category/adapter/j;", "Lcom/transsion/moviedetailapi/bean/Subject;", "subjectItem", "", "position", "", "E0", "(Lcom/transsion/moviedetailapi/bean/Subject;I)V", "Lcom/transsion/home/bean/PlayListResp;", "playListResp", "Y0", "(Lcom/transsion/home/bean/PlayListResp;)V", "reload", "loadData", "loadMore", "isExpand", "D0", "(Z)V", "Z0", "W0", "initAd", "Landroid/view/LayoutInflater;", "inflater", "G0", "(Landroid/view/LayoutInflater;)Lgl/t;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "receiveArguments", "initViewData", "initViewModel", "initListener", "isMonitorNetworkState", "retryLoadData", "loadDefaultData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroy", "Lcom/transsion/home/viewmodel/PlayListViewModel;", "a", "Lcom/transsion/home/viewmodel/PlayListViewModel;", "viewModel", "b", "Ljava/lang/String;", "mLabel", "c", "mCategory", "d", "mRecType", "e", "mTopIds", "f", "I", "mTabId", "Lhl/b;", "g", "Lhl/b;", "mExposureHelper", "h", "Lcom/transsion/home/category/adapter/j;", "mSubjectAdapter", "i", "Lcom/transsion/home/category/adapter/b;", "mCastAdapter", "Lrl/i;", "j", "Lkotlin/Lazy;", "F0", "()Lrl/i;", "mPlayListDotHelper", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "k", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "l", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PlayListFragment extends PageStatusFragment<t> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f53981l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    public static final int f53982m = 8;

    /* renamed from: a  reason: collision with root package name */
    private PlayListViewModel f53983a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f53984b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f53985c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f53986d;

    /* renamed from: e  reason: collision with root package name */
    private String f53987e;

    /* renamed from: f  reason: collision with root package name */
    private int f53988f;

    /* renamed from: g  reason: collision with root package name */
    private hl.b f53989g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public j f53990h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public com.transsion.home.category.adapter.b f53991i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f53992j = LazyKt.b(new r());

    /* renamed from: k  reason: collision with root package name */
    private BiddingListManager f53993k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PlayListFragment a(String str, String str2, String str3, String str4, int i11) {
            PlayListFragment playListFragment = new PlayListFragment();
            playListFragment.setArguments(d.b(TuplesKt.a("label", str), TuplesKt.a("category", str2), TuplesKt.a("recType", str3), TuplesKt.a("topIds", str4), TuplesKt.a("tabId", Integer.valueOf(i11))));
            return playListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PlayListFragment f53994a;

        b(PlayListFragment playListFragment) {
            this.f53994a = playListFragment;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: boolean} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: int} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(int r11, long r12, android.view.View r14) {
            /*
                r10 = this;
                com.transsion.home.category.fragment.PlayListFragment r12 = r10.f53994a
                boolean r12 = r12.U0()
                r13 = 0
                r14 = 0
                if (r12 == 0) goto L_0x0062
                com.transsion.home.category.fragment.PlayListFragment r12 = r10.f53994a
                com.transsion.home.category.adapter.b r12 = r12.f53991i
                if (r12 == 0) goto L_0x001c
                java.util.List r12 = r12.getData()
                if (r12 == 0) goto L_0x001c
                int r13 = r12.size()
            L_0x001c:
                if (r11 < r13) goto L_0x001f
                return
            L_0x001f:
                com.transsion.home.category.fragment.PlayListFragment r12 = r10.f53994a
                com.transsion.home.category.adapter.b r12 = r12.f53991i
                if (r12 == 0) goto L_0x002e
                java.lang.Object r12 = r12.getItem(r11)
                com.transsion.moviedetailapi.bean.Staff r12 = (com.transsion.moviedetailapi.bean.Staff) r12
                goto L_0x002f
            L_0x002e:
                r12 = r14
            L_0x002f:
                com.transsion.home.category.fragment.PlayListFragment r13 = r10.f53994a
                rl.i r0 = r13.F0()
                if (r12 == 0) goto L_0x003d
                java.lang.String r13 = r12.getStaffId()
                r2 = r13
                goto L_0x003e
            L_0x003d:
                r2 = r14
            L_0x003e:
                if (r12 == 0) goto L_0x0044
                java.lang.String r14 = r12.getOps()
            L_0x0044:
                r3 = r14
                java.lang.Integer r4 = java.lang.Integer.valueOf(r11)
                com.transsion.home.category.fragment.PlayListFragment r11 = r10.f53994a
                java.lang.String r5 = r11.f53985c
                com.transsion.home.category.fragment.PlayListFragment r11 = r10.f53994a
                java.lang.String r6 = r11.f53986d
                com.transsion.home.category.fragment.PlayListFragment r11 = r10.f53994a
                java.lang.String r7 = r11.f53984b
                java.lang.String r1 = "playlist"
                r0.b(r1, r2, r3, r4, r5, r6, r7)
                goto L_0x00c7
            L_0x0062:
                com.transsion.home.category.fragment.PlayListFragment r12 = r10.f53994a
                com.transsion.home.category.adapter.j r12 = r12.f53990h
                if (r12 == 0) goto L_0x0075
                java.util.List r12 = r12.getData()
                if (r12 == 0) goto L_0x0075
                int r12 = r12.size()
                goto L_0x0076
            L_0x0075:
                r12 = r13
            L_0x0076:
                if (r11 < r12) goto L_0x0079
                return
            L_0x0079:
                com.transsion.home.category.fragment.PlayListFragment r12 = r10.f53994a
                com.transsion.home.category.adapter.j r12 = r12.f53990h
                if (r12 == 0) goto L_0x0088
                java.lang.Object r12 = r12.getItem(r11)
                com.transsion.moviedetailapi.bean.Subject r12 = (com.transsion.moviedetailapi.bean.Subject) r12
                goto L_0x0089
            L_0x0088:
                r12 = r14
            L_0x0089:
                com.transsion.home.category.fragment.PlayListFragment r0 = r10.f53994a
                rl.i r1 = r0.F0()
                if (r12 == 0) goto L_0x0097
                java.lang.String r0 = r12.getSubjectId()
                r3 = r0
                goto L_0x0098
            L_0x0097:
                r3 = r14
            L_0x0098:
                if (r12 == 0) goto L_0x009e
                java.lang.String r14 = r12.getOps()
            L_0x009e:
                r4 = r14
                java.lang.Integer r5 = java.lang.Integer.valueOf(r11)
                if (r12 == 0) goto L_0x00af
                java.lang.Boolean r11 = r12.getHasResource()
                if (r11 == 0) goto L_0x00af
                boolean r13 = r11.booleanValue()
            L_0x00af:
                r6 = r13
                com.transsion.home.category.fragment.PlayListFragment r11 = r10.f53994a
                java.lang.String r7 = r11.f53985c
                com.transsion.home.category.fragment.PlayListFragment r11 = r10.f53994a
                java.lang.String r8 = r11.f53986d
                com.transsion.home.category.fragment.PlayListFragment r11 = r10.f53994a
                java.lang.String r9 = r11.f53984b
                java.lang.String r2 = "playlist"
                r1.d(r2, r3, r4, r5, r6, r7, r8, r9)
            L_0x00c7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.category.fragment.PlayListFragment.b.a(int, long, android.view.View):void");
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f53995a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f53995a = function1;
        }

        public final Function a() {
            return this.f53995a;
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
            this.f53995a.invoke(obj);
        }
    }

    private final void D0(boolean z10) {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity instanceof PlayListActivity) {
                ((PlayListActivity) activity).e0(z10);
            }
        }
    }

    private final void E0(Subject subject, int i11) {
        String str;
        boolean z10;
        Boolean hasResource;
        if (getContext() != null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            String g11 = h.g(subject, "playlist", requireContext, "play_list_page");
            i F0 = F0();
            String str2 = null;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            if (subject != null) {
                str2 = subject.getOps();
            }
            String str3 = str2;
            Integer valueOf = Integer.valueOf(i11);
            if (subject == null || (hasResource = subject.getHasResource()) == null) {
                z10 = false;
            } else {
                z10 = hasResource.booleanValue();
            }
            F0.a("playlist", g11, str, str3, valueOf, z10, this.f53985c, this.f53986d, this.f53984b);
        }
    }

    /* access modifiers changed from: private */
    public final i F0() {
        return (i) this.f53992j.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit H0(PlayListFragment playListFragment, int i11, BiddingNativeManager biddingNativeManager) {
        List<Object> data;
        List<Object> data2;
        PlayListFragment playListFragment2 = playListFragment;
        int i12 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "current");
        if (biddingNativeManager2 != null) {
            int i13 = 0;
            if (playListFragment.U0()) {
                Staff staff = new Staff();
                staff.setNonAdDelegate(biddingNativeManager2);
                com.transsion.home.category.adapter.b bVar = playListFragment2.f53991i;
                if (!(bVar == null || (data2 = bVar.getData()) == null)) {
                    i13 = data2.size();
                }
                if (i12 < i13) {
                    com.transsion.home.category.adapter.b bVar2 = playListFragment2.f53991i;
                    if (bVar2 != null) {
                        bVar2.n(i12, staff);
                    }
                } else {
                    com.transsion.home.category.adapter.b bVar3 = playListFragment2.f53991i;
                    if (bVar3 != null) {
                        bVar3.p(staff);
                    }
                }
            } else {
                Subject subject = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
                subject.setNonAdDelegate(biddingNativeManager2);
                j jVar = playListFragment2.f53990h;
                if (!(jVar == null || (data = jVar.getData()) == null)) {
                    i13 = data.size();
                }
                if (i12 < i13) {
                    j jVar2 = playListFragment2.f53990h;
                    if (jVar2 != null) {
                        jVar2.n(i12, subject);
                    }
                } else {
                    j jVar3 = playListFragment2.f53990h;
                    if (jVar3 != null) {
                        jVar3.p(subject);
                    }
                }
            }
        }
        return Unit.f74408a;
    }

    private final com.transsion.home.category.adapter.b I0() {
        com.transsion.home.category.adapter.b bVar = new com.transsion.home.category.adapter.b(new ArrayList(), this.f53989g);
        bVar.h0().z(true);
        bVar.h0().y(true);
        bVar.h0().D(new w(this));
        bVar.w1(new l(bVar, this));
        this.f53991i = bVar;
        return bVar;
    }

    /* access modifiers changed from: private */
    public static final void J0(PlayListFragment playListFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            playListFragment.loadMore();
            return;
        }
        uh.b.f35468a.d(R$string.no_network);
        t tVar = (t) playListFragment.getMViewBinding();
        if (tVar != null && (recyclerView = tVar.f61544e) != null) {
            recyclerView.postDelayed(new fl.m(playListFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(PlayListFragment playListFragment) {
        f h02;
        com.transsion.home.category.adapter.b bVar = playListFragment.f53991i;
        if (bVar != null && (h02 = bVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(com.transsion.home.category.adapter.b bVar, PlayListFragment playListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Staff) {
            Staff staff = (Staff) item;
            Navigator.x(TheRouter.c("/movie/staff").K("id", staff.getStaffId()).J("staff", (Serializable) item), bVar.getContext(), (bg.c) null, 2, (Object) null);
            playListFragment.F0().c("playlist", staff.getStaffId(), staff.getOps(), Integer.valueOf(i11), playListFragment.f53985c, playListFragment.f53986d, playListFragment.f53984b);
        }
    }

    private final j M0() {
        j jVar = new j(new ArrayList(), this.f53989g);
        jVar.h0().z(true);
        jVar.h0().y(true);
        jVar.h0().D(new fl.t(this));
        jVar.w1(new u(this));
        jVar.l(R$id.ll_download);
        jVar.s1(new v(this));
        this.f53990h = jVar;
        return jVar;
    }

    /* access modifiers changed from: private */
    public static final void N0(PlayListFragment playListFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            playListFragment.loadMore();
            return;
        }
        uh.b.f35468a.d(R$string.no_network);
        t tVar = (t) playListFragment.getMViewBinding();
        if (tVar != null && (recyclerView = tVar.f61544e) != null) {
            recyclerView.postDelayed(new n(playListFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(PlayListFragment playListFragment) {
        f h02;
        j jVar = playListFragment.f53990h;
        if (jVar != null && (h02 = jVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(PlayListFragment playListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        boolean z10;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            h.f(subject, "play_list_page");
            i F0 = playListFragment.F0();
            String subjectId = subject.getSubjectId();
            String ops = subject.getOps();
            Integer valueOf = Integer.valueOf(i11);
            Boolean hasResource = subject.getHasResource();
            if (hasResource != null) {
                z10 = hasResource.booleanValue();
            } else {
                z10 = false;
            }
            F0.e("playlist", subjectId, ops, valueOf, z10, playListFragment.f53985c, playListFragment.f53986d, playListFragment.f53984b);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(PlayListFragment playListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Subject subject;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof Subject) {
                subject = (Subject) item;
            } else {
                subject = null;
            }
            if (view.getId() == R$id.ll_download) {
                playListFragment.E0(subject, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void R0(PlayListFragment playListFragment, View view) {
        FragmentActivity activity = playListFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void S0(PlayListFragment playListFragment, t tVar, AppBarLayout appBarLayout, int i11) {
        if (playListFragment.getContext() != null) {
            if (Math.abs(i11) >= appBarLayout.getTotalScrollRange()) {
                tVar.f61545f.setBackgroundColor(androidx.core.content.b.getColor(playListFragment.requireContext(), R$color.bg_01));
                tVar.f61542c.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(playListFragment.requireContext(), R$color.btn_back)));
                AppCompatTextView appCompatTextView = tVar.f61546g;
                Intrinsics.g(appCompatTextView, "tvTitle");
                jg.c.k(appCompatTextView);
                AppCompatTextView appCompatTextView2 = tVar.f61547h;
                Intrinsics.g(appCompatTextView2, "tvTitleExpand");
                jg.c.g(appCompatTextView2);
                playListFragment.D0(true);
                return;
            }
            tVar.f61545f.setBackgroundColor(androidx.core.content.b.getColor(playListFragment.requireContext(), R$color.transparent));
            tVar.f61542c.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(playListFragment.requireContext(), R$color.common_white)));
            AppCompatTextView appCompatTextView3 = tVar.f61546g;
            Intrinsics.g(appCompatTextView3, "tvTitle");
            jg.c.g(appCompatTextView3);
            AppCompatTextView appCompatTextView4 = tVar.f61547h;
            Intrinsics.g(appCompatTextView4, "tvTitleExpand");
            jg.c.k(appCompatTextView4);
            playListFragment.D0(false);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit T0(PlayListFragment playListFragment, PlayListResp playListResp) {
        List<Object> data;
        int i11;
        List<Object> data2;
        j jVar;
        f h02;
        f h03;
        j jVar2;
        f h04;
        List<Object> data3;
        int i12;
        List<Object> data4;
        com.transsion.home.category.adapter.b bVar;
        f h05;
        f h06;
        com.transsion.home.category.adapter.b bVar2;
        f h07;
        playListFragment.showContentView();
        playListFragment.Y0(playListResp);
        if (playListFragment.U0()) {
            com.transsion.home.category.adapter.b bVar3 = playListFragment.f53991i;
            if (!(bVar3 == null || (h06 = bVar3.h0()) == null || !h06.r() || (bVar2 = playListFragment.f53991i) == null || (h07 = bVar2.h0()) == null)) {
                h07.s();
            }
            if (playListResp != null) {
                List<Staff> staffs = playListResp.getStaffs();
                if (staffs != null) {
                    i12 = staffs.size();
                } else {
                    i12 = 0;
                }
                if (!(i12 >= 4 || (bVar = playListFragment.f53991i) == null || (h05 = bVar.h0()) == null)) {
                    f.u(h05, false, 1, (Object) null);
                }
                com.transsion.home.category.adapter.b bVar4 = playListFragment.f53991i;
                if (bVar4 == null || (data4 = bVar4.getData()) == null || data4.size() != 0 || i12 != 0) {
                    playListFragment.Z0(playListResp);
                } else {
                    PageStatusFragment.showEmptyView$default(playListFragment, false, 1, (Object) null);
                }
                hj.b logViewConfig = playListFragment.getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
            } else {
                com.transsion.home.category.adapter.b bVar5 = playListFragment.f53991i;
                if (!(bVar5 == null || (data3 = bVar5.getData()) == null || data3.size() != 0)) {
                    PageStatusFragment.showEmptyView$default(playListFragment, false, 1, (Object) null);
                }
            }
        } else {
            j jVar3 = playListFragment.f53990h;
            if (!(jVar3 == null || (h03 = jVar3.h0()) == null || !h03.r() || (jVar2 = playListFragment.f53990h) == null || (h04 = jVar2.h0()) == null)) {
                h04.s();
            }
            if (playListResp != null) {
                List<Subject> subjects = playListResp.getSubjects();
                if (subjects != null) {
                    i11 = subjects.size();
                } else {
                    i11 = 0;
                }
                if (!(i11 >= 4 || (jVar = playListFragment.f53990h) == null || (h02 = jVar.h0()) == null)) {
                    f.u(h02, false, 1, (Object) null);
                }
                j jVar4 = playListFragment.f53990h;
                if (jVar4 == null || (data2 = jVar4.getData()) == null || data2.size() != 0 || i11 != 0) {
                    playListFragment.Z0(playListResp);
                } else {
                    PageStatusFragment.showEmptyView$default(playListFragment, false, 1, (Object) null);
                }
                hj.b logViewConfig2 = playListFragment.getLogViewConfig();
                if (logViewConfig2 != null) {
                    logViewConfig2.k(true);
                }
            } else {
                j jVar5 = playListFragment.f53990h;
                if (!(jVar5 == null || (data = jVar5.getData()) == null || data.size() != 0)) {
                    PageStatusFragment.showEmptyView$default(playListFragment, false, 1, (Object) null);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final boolean U0() {
        return Intrinsics.c(this.f53985c, PlayListType.CAST.getValue());
    }

    /* access modifiers changed from: private */
    public static final i V0() {
        return new i();
    }

    private final void W0() {
        q qVar = new q(this);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, qVar);
    }

    /* access modifiers changed from: private */
    public static final Unit X0(PlayListFragment playListFragment, AddToDownloadEvent addToDownloadEvent) {
        j jVar;
        List<Object> data;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            j jVar2 = playListFragment.f53990h;
            int i11 = -1;
            if (jVar2 != null && (data = jVar2.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((Subject) it.next()).getSubjectId(), addToDownloadEvent.getSubjectId())) {
                        i11 = i12;
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            if (i11 >= 0 && (jVar = playListFragment.f53990h) != null) {
                jVar.notifyItemChanged(i11);
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void Y0(PlayListResp playListResp) {
        String str;
        JSONObject jSONObject;
        List<Subject> subjects;
        List<Staff> staffs;
        if (playListResp != null) {
            str = playListResp.getOps();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = new JSONObject(str);
        }
        jSONObject.put("rec_type", this.f53986d);
        jSONObject.put("label", this.f53984b);
        String jSONObject2 = jSONObject.toString();
        if (!(playListResp == null || (staffs = playListResp.getStaffs()) == null)) {
            for (Staff staff : staffs) {
                String ops = staff.getOps();
                if (ops == null || ops.length() == 0) {
                    staff.setOps(jSONObject2);
                }
            }
        }
        if (playListResp != null && (subjects = playListResp.getSubjects()) != null) {
            for (Subject subject : subjects) {
                String ops2 = subject.getOps();
                if (ops2 == null || ops2.length() == 0) {
                    subject.setOps(jSONObject2);
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v1, types: [com.transsion.moviedetailapi.bean.Subject] */
    /* JADX WARNING: type inference failed for: r4v4, types: [com.transsion.moviedetailapi.bean.Staff] */
    /* JADX WARNING: type inference failed for: r4v7 */
    /* JADX WARNING: type inference failed for: r4v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Z0(com.transsion.home.bean.PlayListResp r10) {
        /*
            r9 = this;
            android.content.Context r0 = r9.getContext()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            g4.a r0 = r9.getMViewBinding()
            gl.t r0 = (gl.t) r0
            if (r0 == 0) goto L_0x0124
            java.lang.String r1 = r10.getTitle()
            if (r1 == 0) goto L_0x002d
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x002d
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f61546g
            java.lang.String r2 = r10.getTitle()
            r1.setText(r2)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f61547h
            java.lang.String r2 = r10.getTitle()
            r1.setText(r2)
        L_0x002d:
            boolean r1 = r9.U0()
            java.lang.String r2 = "ivCover"
            java.lang.String r3 = "requireContext(...)"
            r4 = 0
            r5 = 0
            java.lang.String r6 = ""
            r7 = 1
            if (r1 == 0) goto L_0x0094
            java.util.List r10 = r10.getStaffs()
            if (r10 == 0) goto L_0x004b
            com.transsion.home.category.adapter.b r1 = r9.f53991i
            if (r1 == 0) goto L_0x004b
            java.util.Collection r10 = (java.util.Collection) r10
            r1.q(r10)
        L_0x004b:
            com.transsion.home.category.adapter.b r10 = r9.f53991i
            if (r10 == 0) goto L_0x0124
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x0124
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            r10 = r10 ^ r7
            if (r10 != r7) goto L_0x0124
            com.transsion.home.category.adapter.b r10 = r9.f53991i
            if (r10 == 0) goto L_0x006f
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x006f
            java.lang.Object r10 = r10.get(r5)
            r4 = r10
            com.transsion.moviedetailapi.bean.Staff r4 = (com.transsion.moviedetailapi.bean.Staff) r4
        L_0x006f:
            ej.f$a r10 = ej.f.f61182a
            android.content.Context r1 = r9.requireContext()
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            ej.f$b r10 = r10.m(r1)
            if (r4 == 0) goto L_0x0086
            java.lang.String r1 = r4.getAvatarUrl()
            if (r1 != 0) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r6 = r1
        L_0x0086:
            ej.f$b r10 = r10.g(r6)
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f61543d
            kotlin.jvm.internal.Intrinsics.g(r0, r2)
            r10.d(r0)
            goto L_0x0124
        L_0x0094:
            java.util.List r1 = r10.getSubjects()
            if (r1 == 0) goto L_0x00c4
            java.lang.Boolean r10 = r10.getShowRank()
            com.transsion.home.category.adapter.j r8 = r9.f53990h
            if (r8 == 0) goto L_0x00bb
            java.util.List r8 = r8.getData()
            if (r8 == 0) goto L_0x00bb
            boolean r8 = r8.isEmpty()
            if (r8 != r7) goto L_0x00bb
            if (r10 == 0) goto L_0x00bb
            com.transsion.home.category.adapter.j r8 = r9.f53990h
            if (r8 == 0) goto L_0x00bb
            boolean r10 = r10.booleanValue()
            r8.T1(r10)
        L_0x00bb:
            com.transsion.home.category.adapter.j r10 = r9.f53990h
            if (r10 == 0) goto L_0x00c4
            java.util.Collection r1 = (java.util.Collection) r1
            r10.q(r1)
        L_0x00c4:
            com.transsion.home.category.adapter.j r10 = r9.f53990h
            if (r10 == 0) goto L_0x0124
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x0124
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            r10 = r10 ^ r7
            if (r10 != r7) goto L_0x0124
            com.transsion.home.category.adapter.j r10 = r9.f53990h
            if (r10 == 0) goto L_0x00e8
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x00e8
            java.lang.Object r10 = r10.get(r5)
            r4 = r10
            com.transsion.moviedetailapi.bean.Subject r4 = (com.transsion.moviedetailapi.bean.Subject) r4
        L_0x00e8:
            ej.f$a r10 = ej.f.f61182a
            android.content.Context r1 = r9.requireContext()
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            ej.f$b r10 = r10.m(r1)
            if (r4 == 0) goto L_0x0103
            com.transsion.moviedetailapi.bean.Cover r1 = r4.getCover()
            if (r1 == 0) goto L_0x0103
            java.lang.String r1 = r1.getUrl()
            if (r1 != 0) goto L_0x0104
        L_0x0103:
            r1 = r6
        L_0x0104:
            ej.f$b r10 = r10.g(r1)
            if (r4 == 0) goto L_0x0118
            com.transsion.moviedetailapi.bean.Cover r1 = r4.getCover()
            if (r1 == 0) goto L_0x0118
            java.lang.String r1 = r1.getThumbnail()
            if (r1 != 0) goto L_0x0117
            goto L_0x0118
        L_0x0117:
            r6 = r1
        L_0x0118:
            ej.f$b r10 = r10.l(r6)
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f61543d
            kotlin.jvm.internal.Intrinsics.g(r0, r2)
            r10.d(r0)
        L_0x0124:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.category.fragment.PlayListFragment.Z0(com.transsion.home.bean.PlayListResp):void");
    }

    private final void initAd() {
        RecyclerView recyclerView;
        Map a11 = com.transsion.ad.strategy.d.f51589a.a("");
        String str = this.f53985c;
        if (str != null) {
            a11.put("category", str);
        }
        BiddingListManager biddingListManager = new BiddingListManager();
        t tVar = (t) getMViewBinding();
        if (tVar != null) {
            recyclerView = tVar.f61544e;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        biddingListManager.A(androidx.lifecycle.v.a(this));
        biddingListManager.G("PlayListScene");
        biddingListManager.B(a11);
        biddingListManager.z(new s(this));
        this.f53993k = biddingListManager;
    }

    private final void loadData() {
        PlayListViewModel playListViewModel = this.f53983a;
        if (playListViewModel == null) {
            Intrinsics.z("viewModel");
            playListViewModel = null;
        }
        PlayListViewModel playListViewModel2 = playListViewModel;
        String str = this.f53984b;
        if (str == null) {
            str = "";
        }
        String str2 = this.f53985c;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f53986d;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = this.f53987e;
        if (str4 == null) {
            str4 = "";
        }
        playListViewModel2.f(str, str2, str3, str4, this.f53988f);
    }

    private final void loadMore() {
        loadData();
    }

    private final void reload() {
        if (m.f34545a.e()) {
            loadDefaultData();
            return;
        }
        showLoadingView();
        showNoNetworkViewDelayed();
    }

    /* renamed from: G0 */
    public t getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        t c11 = t.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        W0();
    }

    public void initViewData() {
        RecyclerView.Adapter adapter;
        Toolbar toolbar;
        t tVar = (t) getMViewBinding();
        if (!(tVar == null || (toolbar = tVar.f61545f) == null)) {
            jg.c.e(toolbar);
        }
        pageStateFitStatusBar();
        initAd();
        t tVar2 = (t) getMViewBinding();
        if (tVar2 != null) {
            tVar2.f61542c.setOnClickListener(new o(this));
            RecyclerView recyclerView = tVar2.f61544e;
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            hl.b bVar = new hl.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            bVar.l(2);
            recyclerView.addOnScrollListener(bVar);
            this.f53989g = bVar;
            if (U0()) {
                adapter = I0();
            } else {
                adapter = M0();
            }
            recyclerView.setAdapter(adapter);
            tVar2.f61541b.addOnOffsetChangedListener((AppBarLayout.g) new p(this, tVar2));
        }
    }

    public void initViewModel() {
        PlayListViewModel playListViewModel = (PlayListViewModel) new v0((androidx.lifecycle.y0) this).a(PlayListViewModel.class);
        this.f53983a = playListViewModel;
        PlayListViewModel playListViewModel2 = null;
        if (playListViewModel == null) {
            Intrinsics.z("viewModel");
            playListViewModel = null;
        }
        playListViewModel.i(1);
        PlayListViewModel playListViewModel3 = this.f53983a;
        if (playListViewModel3 == null) {
            Intrinsics.z("viewModel");
        } else {
            playListViewModel2 = playListViewModel3;
        }
        playListViewModel2.g().j(this, new c(new k(this)));
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void loadDefaultData() {
        if (m.f34545a.e()) {
            showLoadingView();
            loadData();
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b("playlist", false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.f53993k;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void receiveArguments() {
        HashMap g11;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f53984b = arguments.getString("label");
            this.f53985c = arguments.getString("category");
            this.f53986d = arguments.getString("recType");
            this.f53987e = arguments.getString("topIds");
            this.f53988f = arguments.getInt("tabId", 0);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            g11.put("label", this.f53984b);
            g11.put("category", this.f53985c);
            g11.put("rec_type", this.f53986d);
        }
    }

    public void retryLoadData() {
        List<Object> data;
        List<Object> data2;
        if (U0()) {
            com.transsion.home.category.adapter.b bVar = this.f53991i;
            if (bVar == null || (data2 = bVar.getData()) == null || data2.size() != 0) {
                com.transsion.home.category.adapter.b bVar2 = this.f53991i;
                if (bVar2 != null && bVar2.h0().i() == LoadMoreStatus.Fail) {
                    bVar2.h0().w();
                    return;
                }
                return;
            }
            reload();
            return;
        }
        j jVar = this.f53990h;
        if (jVar == null || (data = jVar.getData()) == null || data.size() != 0) {
            j jVar2 = this.f53990h;
            if (jVar2 != null && jVar2.h0().i() == LoadMoreStatus.Fail) {
                jVar2.h0().w();
                return;
            }
            return;
        }
        reload();
    }
}
