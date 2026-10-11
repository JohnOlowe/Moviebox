package com.transsion.shorttv._channel.ui.fragment;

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
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.model.ShortTvPlayListResp;
import com.transsion.shorttv._channel.model.ShortTvPlayListType;
import com.transsion.shorttv._channel.ui.activity.ShortTvPlayListActivity;
import com.transsion.shorttv._channel.ui.adapter.e;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvPlayListViewModel;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.PlayUrl;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Staff;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectDl;
import com.transsion.shorttv.bean.Trailer;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import ms.b0;
import nh.m;
import org.json.JSONObject;
import qr.l;
import qr.n;
import qr.o;
import qr.p;
import qr.q;
import qr.r;
import qr.s;
import qr.t;
import qr.u;
import qr.w;
import qr.x;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0007J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0007J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0007J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0012H\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0012H\u0016¢\u0006\u0004\b5\u0010\u0004R\u0016\u00109\u001a\u0002068\u0002@\u0002X.¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010;R\u0018\u0010B\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010;R\u0016\u0010E\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001b\u0010U\u001a\u00020P8BX\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Lcom/transsion/shorttv/_channel/ui/fragment/ShortTvPlayListFragment;", "Lcom/transsion/shorttv/base/fragment/PageStatusFragment;", "Lms/b0;", "<init>", "()V", "", "Q0", "()Z", "Lcom/transsion/shorttv/_channel/ui/adapter/a;", "E0", "()Lcom/transsion/shorttv/_channel/ui/adapter/a;", "Lcom/transsion/shorttv/_channel/ui/adapter/e;", "I0", "()Lcom/transsion/shorttv/_channel/ui/adapter/e;", "Lcom/transsion/shorttv/bean/Subject;", "subjectItem", "", "position", "", "A0", "(Lcom/transsion/shorttv/bean/Subject;I)V", "Lcom/transsion/shorttv/_channel/model/ShortTvPlayListResp;", "playListResp", "U0", "(Lcom/transsion/shorttv/_channel/model/ShortTvPlayListResp;)V", "reload", "loadData", "loadMore", "isExpand", "z0", "(Z)V", "V0", "S0", "initAd", "Landroid/view/LayoutInflater;", "inflater", "C0", "(Landroid/view/LayoutInflater;)Lms/b0;", "isShowPageStateLayoutTitle", "isAudioShowNoNetworkLayout", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "receiveArguments", "initViewData", "initViewModel", "initListener", "isMonitorNetworkState", "retryLoadData", "loadDefaultData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroy", "Lcom/transsion/shorttv/_channel/ui/viewmodel/ShortTvPlayListViewModel;", "i", "Lcom/transsion/shorttv/_channel/ui/viewmodel/ShortTvPlayListViewModel;", "viewModel", "j", "Ljava/lang/String;", "mLabel", "k", "mCategory", "l", "mRecType", "m", "mTopIds", "n", "I", "mTabId", "Lxr/b;", "o", "Lxr/b;", "mExposureHelper", "p", "Lcom/transsion/shorttv/_channel/ui/adapter/e;", "mSubjectAdapter", "q", "Lcom/transsion/shorttv/_channel/ui/adapter/a;", "mCastAdapter", "Ltr/d;", "r", "Lkotlin/Lazy;", "B0", "()Ltr/d;", "mPlayListDotHelper", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "s", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "t", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvPlayListFragment extends PageStatusFragment<b0> {

    /* renamed from: t  reason: collision with root package name */
    public static final a f64826t = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    private ShortTvPlayListViewModel f64827i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f64828j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f64829k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public String f64830l;

    /* renamed from: m  reason: collision with root package name */
    private String f64831m;

    /* renamed from: n  reason: collision with root package name */
    private int f64832n;

    /* renamed from: o  reason: collision with root package name */
    private xr.b f64833o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public e f64834p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public com.transsion.shorttv._channel.ui.adapter.a f64835q;

    /* renamed from: r  reason: collision with root package name */
    private final Lazy f64836r = LazyKt.b(new p());

    /* renamed from: s  reason: collision with root package name */
    private BiddingListManager f64837s;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShortTvPlayListFragment a(String str, String str2, String str3, String str4, int i11) {
            ShortTvPlayListFragment shortTvPlayListFragment = new ShortTvPlayListFragment();
            shortTvPlayListFragment.setArguments(d.b(TuplesKt.a("label", str), TuplesKt.a("category", str2), TuplesKt.a("recType", str3), TuplesKt.a("topIds", str4), TuplesKt.a("tab_id", Integer.valueOf(i11))));
            return shortTvPlayListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements xr.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvPlayListFragment f64838a;

        b(ShortTvPlayListFragment shortTvPlayListFragment) {
            this.f64838a = shortTvPlayListFragment;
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
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r12 = r10.f64838a
                boolean r12 = r12.Q0()
                r13 = 0
                r14 = 0
                if (r12 == 0) goto L_0x0062
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r12 = r10.f64838a
                com.transsion.shorttv._channel.ui.adapter.a r12 = r12.f64835q
                if (r12 == 0) goto L_0x001c
                java.util.List r12 = r12.getData()
                if (r12 == 0) goto L_0x001c
                int r13 = r12.size()
            L_0x001c:
                if (r11 < r13) goto L_0x001f
                return
            L_0x001f:
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r12 = r10.f64838a
                com.transsion.shorttv._channel.ui.adapter.a r12 = r12.f64835q
                if (r12 == 0) goto L_0x002e
                java.lang.Object r12 = r12.getItem(r11)
                com.transsion.shorttv.bean.Staff r12 = (com.transsion.shorttv.bean.Staff) r12
                goto L_0x002f
            L_0x002e:
                r12 = r14
            L_0x002f:
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r13 = r10.f64838a
                tr.d r0 = r13.B0()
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
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r11 = r10.f64838a
                java.lang.String r5 = r11.f64829k
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r11 = r10.f64838a
                java.lang.String r6 = r11.f64830l
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r11 = r10.f64838a
                java.lang.String r7 = r11.f64828j
                java.lang.String r1 = "playlist"
                r0.b(r1, r2, r3, r4, r5, r6, r7)
                goto L_0x00c7
            L_0x0062:
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r12 = r10.f64838a
                com.transsion.shorttv._channel.ui.adapter.e r12 = r12.f64834p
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
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r12 = r10.f64838a
                com.transsion.shorttv._channel.ui.adapter.e r12 = r12.f64834p
                if (r12 == 0) goto L_0x0088
                java.lang.Object r12 = r12.getItem(r11)
                com.transsion.shorttv.bean.Subject r12 = (com.transsion.shorttv.bean.Subject) r12
                goto L_0x0089
            L_0x0088:
                r12 = r14
            L_0x0089:
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r0 = r10.f64838a
                tr.d r1 = r0.B0()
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
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r11 = r10.f64838a
                java.lang.String r7 = r11.f64829k
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r11 = r10.f64838a
                java.lang.String r8 = r11.f64830l
                com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment r11 = r10.f64838a
                java.lang.String r9 = r11.f64828j
                java.lang.String r2 = "playlist"
                r1.d(r2, r3, r4, r5, r6, r7, r8, r9)
            L_0x00c7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment.b.a(int, long, android.view.View):void");
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f64839a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f64839a = function1;
        }

        public final Function a() {
            return this.f64839a;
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
            this.f64839a.invoke(obj);
        }
    }

    private final void A0(Subject subject, int i11) {
        String str;
        String str2;
        boolean z10;
        Boolean hasResource;
        Context context = getContext();
        if (context != null) {
            ns.a aVar = ns.a.f76053a;
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            String str3 = null;
            if (subject != null) {
                str = subject.getOps();
            } else {
                str = null;
            }
            ns.a.b(aVar, fragmentActivity, "playlist", str, "download_subject", true, subject, (String) null, Boolean.TRUE, 64, (Object) null);
            tr.d B0 = B0();
            if (subject != null) {
                str2 = subject.getSubjectId();
            } else {
                str2 = null;
            }
            if (subject != null) {
                str3 = subject.getOps();
            }
            String str4 = str3;
            Integer valueOf = Integer.valueOf(i11);
            if (subject == null || (hasResource = subject.getHasResource()) == null) {
                z10 = false;
            } else {
                z10 = hasResource.booleanValue();
            }
            B0.a("playlist", "download_subject", str2, str4, valueOf, z10, this.f64829k, this.f64830l, this.f64828j);
        }
    }

    /* access modifiers changed from: private */
    public final tr.d B0() {
        return (tr.d) this.f64836r.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit D0(ShortTvPlayListFragment shortTvPlayListFragment, int i11, BiddingNativeManager biddingNativeManager) {
        List<Object> data;
        List<Object> data2;
        ShortTvPlayListFragment shortTvPlayListFragment2 = shortTvPlayListFragment;
        int i12 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "current");
        if (biddingNativeManager2 != null) {
            int i13 = 0;
            if (shortTvPlayListFragment.Q0()) {
                Staff staff = new Staff();
                staff.setNonAdDelegate(biddingNativeManager2);
                com.transsion.shorttv._channel.ui.adapter.a aVar = shortTvPlayListFragment2.f64835q;
                if (!(aVar == null || (data2 = aVar.getData()) == null)) {
                    i13 = data2.size();
                }
                if (i12 < i13) {
                    com.transsion.shorttv._channel.ui.adapter.a aVar2 = shortTvPlayListFragment2.f64835q;
                    if (aVar2 != null) {
                        aVar2.n(i12, staff);
                    }
                } else {
                    com.transsion.shorttv._channel.ui.adapter.a aVar3 = shortTvPlayListFragment2.f64835q;
                    if (aVar3 != null) {
                        aVar3.p(staff);
                    }
                }
            } else {
                Subject subject = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, (PlayUrl) null, 0, 0, (List) null, 0, (SkuInfo) null, 0, (Set) null, -1, 1073741823, (DefaultConstructorMarker) null);
                subject.setNonAdDelegate(biddingNativeManager2);
                e eVar = shortTvPlayListFragment2.f64834p;
                if (!(eVar == null || (data = eVar.getData()) == null)) {
                    i13 = data.size();
                }
                if (i12 < i13) {
                    e eVar2 = shortTvPlayListFragment2.f64834p;
                    if (eVar2 != null) {
                        eVar2.n(i12, subject);
                    }
                } else {
                    e eVar3 = shortTvPlayListFragment2.f64834p;
                    if (eVar3 != null) {
                        eVar3.p(subject);
                    }
                }
            }
        }
        return Unit.f74408a;
    }

    private final com.transsion.shorttv._channel.ui.adapter.a E0() {
        com.transsion.shorttv._channel.ui.adapter.a aVar = new com.transsion.shorttv._channel.ui.adapter.a(new ArrayList(), this.f64833o);
        aVar.h0().z(true);
        aVar.h0().y(true);
        aVar.h0().D(new t(this));
        aVar.w1(new u(this));
        this.f64835q = aVar;
        return aVar;
    }

    /* access modifiers changed from: private */
    public static final void F0(ShortTvPlayListFragment shortTvPlayListFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            shortTvPlayListFragment.loadMore();
            return;
        }
        fs.b.f73077a.d(R$string.short_tv_no_network);
        b0 b0Var = (b0) shortTvPlayListFragment.getMViewBinding();
        if (b0Var != null && (recyclerView = b0Var.f75717e) != null) {
            recyclerView.postDelayed(new n(shortTvPlayListFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(ShortTvPlayListFragment shortTvPlayListFragment) {
        f h02;
        com.transsion.shorttv._channel.ui.adapter.a aVar = shortTvPlayListFragment.f64835q;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Staff) {
            Staff staff = (Staff) item;
            Navigator.x(TheRouter.c("/movie/staff").K("id", staff.getStaffId()).J("staff", (Serializable) item), shortTvPlayListFragment.requireContext(), (bg.c) null, 2, (Object) null);
            shortTvPlayListFragment.B0().c("playlist", staff.getStaffId(), staff.getOps(), Integer.valueOf(i11), shortTvPlayListFragment.f64829k, shortTvPlayListFragment.f64830l, shortTvPlayListFragment.f64828j);
        }
    }

    private final e I0() {
        e eVar = new e(new ArrayList(), this.f64833o);
        eVar.h0().z(true);
        eVar.h0().y(true);
        eVar.h0().D(new w(this));
        eVar.w1(new x(this));
        eVar.l(R$id.ll_download);
        eVar.s1(new qr.m(this));
        this.f64834p = eVar;
        return eVar;
    }

    /* access modifiers changed from: private */
    public static final void J0(ShortTvPlayListFragment shortTvPlayListFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            shortTvPlayListFragment.loadMore();
            return;
        }
        fs.b.f73077a.d(R$string.short_tv_no_network);
        b0 b0Var = (b0) shortTvPlayListFragment.getMViewBinding();
        if (b0Var != null && (recyclerView = b0Var.f75717e) != null) {
            recyclerView.postDelayed(new o(shortTvPlayListFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(ShortTvPlayListFragment shortTvPlayListFragment) {
        f h02;
        e eVar = shortTvPlayListFragment.f64834p;
        if (eVar != null && (h02 = eVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        boolean z10;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            tr.b.c(subject);
            tr.d B0 = shortTvPlayListFragment.B0();
            String subjectId = subject.getSubjectId();
            String ops = subject.getOps();
            Integer valueOf = Integer.valueOf(i11);
            Boolean hasResource = subject.getHasResource();
            if (hasResource != null) {
                z10 = hasResource.booleanValue();
            } else {
                z10 = false;
            }
            B0.e("playlist", subjectId, ops, valueOf, z10, shortTvPlayListFragment.f64829k, shortTvPlayListFragment.f64830l, shortTvPlayListFragment.f64828j);
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(ShortTvPlayListFragment shortTvPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Subject subject;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!ds.d.f72915a.a(view.getId(), 2000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof Subject) {
                subject = (Subject) item;
            } else {
                subject = null;
            }
            if (view.getId() == R$id.ll_download) {
                shortTvPlayListFragment.A0(subject, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(ShortTvPlayListFragment shortTvPlayListFragment, View view) {
        FragmentActivity activity = shortTvPlayListFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(ShortTvPlayListFragment shortTvPlayListFragment, b0 b0Var, AppBarLayout appBarLayout, int i11) {
        if (shortTvPlayListFragment.getContext() != null) {
            if (Math.abs(i11) >= appBarLayout.getTotalScrollRange()) {
                b0Var.f75718f.setBackgroundColor(androidx.core.content.b.getColor(shortTvPlayListFragment.requireContext(), R$color.short_tv_bg));
                b0Var.f75715c.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(shortTvPlayListFragment.requireContext(), R$color.short_tv_white)));
                AppCompatTextView appCompatTextView = b0Var.f75719g;
                Intrinsics.g(appCompatTextView, "tvTitle");
                yr.b.e(appCompatTextView);
                AppCompatTextView appCompatTextView2 = b0Var.f75720h;
                Intrinsics.g(appCompatTextView2, "tvTitleExpand");
                yr.b.b(appCompatTextView2);
                shortTvPlayListFragment.z0(true);
                return;
            }
            b0Var.f75718f.setBackgroundColor(androidx.core.content.b.getColor(shortTvPlayListFragment.requireContext(), R$color.short_tv_transparent));
            b0Var.f75715c.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(shortTvPlayListFragment.requireContext(), R$color.short_tv_white)));
            AppCompatTextView appCompatTextView3 = b0Var.f75719g;
            Intrinsics.g(appCompatTextView3, "tvTitle");
            yr.b.b(appCompatTextView3);
            AppCompatTextView appCompatTextView4 = b0Var.f75720h;
            Intrinsics.g(appCompatTextView4, "tvTitleExpand");
            yr.b.e(appCompatTextView4);
            shortTvPlayListFragment.z0(false);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit P0(ShortTvPlayListFragment shortTvPlayListFragment, ShortTvPlayListResp shortTvPlayListResp) {
        List<Object> data;
        int i11;
        List<Object> data2;
        e eVar;
        f h02;
        f h03;
        e eVar2;
        f h04;
        List<Object> data3;
        int i12;
        List<Object> data4;
        com.transsion.shorttv._channel.ui.adapter.a aVar;
        f h05;
        f h06;
        com.transsion.shorttv._channel.ui.adapter.a aVar2;
        f h07;
        shortTvPlayListFragment.showContentView();
        shortTvPlayListFragment.U0(shortTvPlayListResp);
        if (shortTvPlayListFragment.Q0()) {
            com.transsion.shorttv._channel.ui.adapter.a aVar3 = shortTvPlayListFragment.f64835q;
            if (!(aVar3 == null || (h06 = aVar3.h0()) == null || !h06.r() || (aVar2 = shortTvPlayListFragment.f64835q) == null || (h07 = aVar2.h0()) == null)) {
                h07.s();
            }
            if (shortTvPlayListResp != null) {
                List<Staff> staffs = shortTvPlayListResp.getStaffs();
                if (staffs != null) {
                    i12 = staffs.size();
                } else {
                    i12 = 0;
                }
                if (!(i12 >= 4 || (aVar = shortTvPlayListFragment.f64835q) == null || (h05 = aVar.h0()) == null)) {
                    f.u(h05, false, 1, (Object) null);
                }
                com.transsion.shorttv._channel.ui.adapter.a aVar4 = shortTvPlayListFragment.f64835q;
                if (aVar4 == null || (data4 = aVar4.getData()) == null || data4.size() != 0 || i12 != 0) {
                    shortTvPlayListFragment.V0(shortTvPlayListResp);
                } else {
                    PageStatusFragment.c0(shortTvPlayListFragment, false, 1, (Object) null);
                }
                hj.b logViewConfig = shortTvPlayListFragment.getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
            } else {
                com.transsion.shorttv._channel.ui.adapter.a aVar5 = shortTvPlayListFragment.f64835q;
                if (!(aVar5 == null || (data3 = aVar5.getData()) == null || data3.size() != 0)) {
                    PageStatusFragment.c0(shortTvPlayListFragment, false, 1, (Object) null);
                }
            }
        } else {
            e eVar3 = shortTvPlayListFragment.f64834p;
            if (!(eVar3 == null || (h03 = eVar3.h0()) == null || !h03.r() || (eVar2 = shortTvPlayListFragment.f64834p) == null || (h04 = eVar2.h0()) == null)) {
                h04.s();
            }
            if (shortTvPlayListResp != null) {
                List<Subject> subjects = shortTvPlayListResp.getSubjects();
                if (subjects != null) {
                    i11 = subjects.size();
                } else {
                    i11 = 0;
                }
                if (!(i11 >= 4 || (eVar = shortTvPlayListFragment.f64834p) == null || (h02 = eVar.h0()) == null)) {
                    f.u(h02, false, 1, (Object) null);
                }
                e eVar4 = shortTvPlayListFragment.f64834p;
                if (eVar4 == null || (data2 = eVar4.getData()) == null || data2.size() != 0 || i11 != 0) {
                    shortTvPlayListFragment.V0(shortTvPlayListResp);
                } else {
                    PageStatusFragment.c0(shortTvPlayListFragment, false, 1, (Object) null);
                }
                hj.b logViewConfig2 = shortTvPlayListFragment.getLogViewConfig();
                if (logViewConfig2 != null) {
                    logViewConfig2.k(true);
                }
            } else {
                e eVar5 = shortTvPlayListFragment.f64834p;
                if (!(eVar5 == null || (data = eVar5.getData()) == null || data.size() != 0)) {
                    PageStatusFragment.c0(shortTvPlayListFragment, false, 1, (Object) null);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final boolean Q0() {
        return Intrinsics.c(this.f64829k, ShortTvPlayListType.CAST.getValue());
    }

    /* access modifiers changed from: private */
    public static final tr.d R0() {
        return new tr.d();
    }

    private final void S0() {
        q qVar = new q(this);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, qVar);
    }

    /* access modifiers changed from: private */
    public static final Unit T0(ShortTvPlayListFragment shortTvPlayListFragment, AddToDownloadEvent addToDownloadEvent) {
        e eVar;
        List<Object> data;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            e eVar2 = shortTvPlayListFragment.f64834p;
            int i11 = -1;
            if (eVar2 != null && (data = eVar2.getData()) != null) {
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
            if (i11 >= 0 && (eVar = shortTvPlayListFragment.f64834p) != null) {
                eVar.notifyItemChanged(i11);
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void U0(ShortTvPlayListResp shortTvPlayListResp) {
        String str;
        JSONObject jSONObject;
        List<Subject> subjects;
        List<Staff> staffs;
        if (shortTvPlayListResp != null) {
            str = shortTvPlayListResp.getOps();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = new JSONObject(str);
        }
        jSONObject.put("rec_type", this.f64830l);
        jSONObject.put("label", this.f64828j);
        String jSONObject2 = jSONObject.toString();
        if (!(shortTvPlayListResp == null || (staffs = shortTvPlayListResp.getStaffs()) == null)) {
            for (Staff staff : staffs) {
                String ops = staff.getOps();
                if (ops == null || ops.length() == 0) {
                    staff.setOps(jSONObject2);
                }
            }
        }
        if (shortTvPlayListResp != null && (subjects = shortTvPlayListResp.getSubjects()) != null) {
            for (Subject subject : subjects) {
                String ops2 = subject.getOps();
                if (ops2 == null || ops2.length() == 0) {
                    subject.setOps(jSONObject2);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: com.transsion.shorttv.bean.Staff} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v1, types: [com.transsion.shorttv.bean.Subject] */
    /* JADX WARNING: type inference failed for: r4v7 */
    /* JADX WARNING: type inference failed for: r4v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void V0(com.transsion.shorttv._channel.model.ShortTvPlayListResp r10) {
        /*
            r9 = this;
            android.content.Context r0 = r9.getContext()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            g4.a r0 = r9.getMViewBinding()
            ms.b0 r0 = (ms.b0) r0
            if (r0 == 0) goto L_0x0124
            java.lang.String r1 = r10.getTitle()
            if (r1 == 0) goto L_0x002d
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x002d
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f75719g
            java.lang.String r2 = r10.getTitle()
            r1.setText(r2)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f75720h
            java.lang.String r2 = r10.getTitle()
            r1.setText(r2)
        L_0x002d:
            boolean r1 = r9.Q0()
            java.lang.String r2 = "ivCover"
            java.lang.String r3 = "requireContext(...)"
            r4 = 0
            r5 = 0
            java.lang.String r6 = ""
            r7 = 1
            if (r1 == 0) goto L_0x0094
            java.util.List r10 = r10.getStaffs()
            if (r10 == 0) goto L_0x004b
            com.transsion.shorttv._channel.ui.adapter.a r1 = r9.f64835q
            if (r1 == 0) goto L_0x004b
            java.util.Collection r10 = (java.util.Collection) r10
            r1.q(r10)
        L_0x004b:
            com.transsion.shorttv._channel.ui.adapter.a r10 = r9.f64835q
            if (r10 == 0) goto L_0x0124
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x0124
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            r10 = r10 ^ r7
            if (r10 != r7) goto L_0x0124
            com.transsion.shorttv._channel.ui.adapter.a r10 = r9.f64835q
            if (r10 == 0) goto L_0x006f
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x006f
            java.lang.Object r10 = r10.get(r5)
            r4 = r10
            com.transsion.shorttv.bean.Staff r4 = (com.transsion.shorttv.bean.Staff) r4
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
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f75716d
            kotlin.jvm.internal.Intrinsics.g(r0, r2)
            r10.d(r0)
            goto L_0x0124
        L_0x0094:
            java.util.List r1 = r10.getSubjects()
            if (r1 == 0) goto L_0x00c4
            java.lang.Boolean r10 = r10.getShowRank()
            com.transsion.shorttv._channel.ui.adapter.e r8 = r9.f64834p
            if (r8 == 0) goto L_0x00bb
            java.util.List r8 = r8.getData()
            if (r8 == 0) goto L_0x00bb
            boolean r8 = r8.isEmpty()
            if (r8 != r7) goto L_0x00bb
            if (r10 == 0) goto L_0x00bb
            com.transsion.shorttv._channel.ui.adapter.e r8 = r9.f64834p
            if (r8 == 0) goto L_0x00bb
            boolean r10 = r10.booleanValue()
            r8.T1(r10)
        L_0x00bb:
            com.transsion.shorttv._channel.ui.adapter.e r10 = r9.f64834p
            if (r10 == 0) goto L_0x00c4
            java.util.Collection r1 = (java.util.Collection) r1
            r10.q(r1)
        L_0x00c4:
            com.transsion.shorttv._channel.ui.adapter.e r10 = r9.f64834p
            if (r10 == 0) goto L_0x0124
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x0124
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            r10 = r10 ^ r7
            if (r10 != r7) goto L_0x0124
            com.transsion.shorttv._channel.ui.adapter.e r10 = r9.f64834p
            if (r10 == 0) goto L_0x00e8
            java.util.List r10 = r10.getData()
            if (r10 == 0) goto L_0x00e8
            java.lang.Object r10 = r10.get(r5)
            r4 = r10
            com.transsion.shorttv.bean.Subject r4 = (com.transsion.shorttv.bean.Subject) r4
        L_0x00e8:
            ej.f$a r10 = ej.f.f61182a
            android.content.Context r1 = r9.requireContext()
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            ej.f$b r10 = r10.m(r1)
            if (r4 == 0) goto L_0x0103
            com.transsion.shorttv.bean.Cover r1 = r4.getCover()
            if (r1 == 0) goto L_0x0103
            java.lang.String r1 = r1.getUrl()
            if (r1 != 0) goto L_0x0104
        L_0x0103:
            r1 = r6
        L_0x0104:
            ej.f$b r10 = r10.g(r1)
            if (r4 == 0) goto L_0x0118
            com.transsion.shorttv.bean.Cover r1 = r4.getCover()
            if (r1 == 0) goto L_0x0118
            java.lang.String r1 = r1.getThumbnail()
            if (r1 != 0) goto L_0x0117
            goto L_0x0118
        L_0x0117:
            r6 = r1
        L_0x0118:
            ej.f$b r10 = r10.l(r6)
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f75716d
            kotlin.jvm.internal.Intrinsics.g(r0, r2)
            r10.d(r0)
        L_0x0124:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment.V0(com.transsion.shorttv._channel.model.ShortTvPlayListResp):void");
    }

    private final void initAd() {
        RecyclerView recyclerView;
        Map a11 = com.transsion.ad.strategy.d.f51589a.a("");
        String str = this.f64829k;
        if (str != null) {
            a11.put("category", str);
        }
        BiddingListManager biddingListManager = new BiddingListManager();
        b0 b0Var = (b0) getMViewBinding();
        if (b0Var != null) {
            recyclerView = b0Var.f75717e;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        biddingListManager.A(v.a(this));
        biddingListManager.G("PlayListScene");
        biddingListManager.B(a11);
        biddingListManager.z(new qr.v(this));
        this.f64837s = biddingListManager;
    }

    private final void loadData() {
        ShortTvPlayListViewModel shortTvPlayListViewModel = this.f64827i;
        if (shortTvPlayListViewModel == null) {
            Intrinsics.z("viewModel");
            shortTvPlayListViewModel = null;
        }
        ShortTvPlayListViewModel shortTvPlayListViewModel2 = shortTvPlayListViewModel;
        String str = this.f64828j;
        if (str == null) {
            str = "";
        }
        String str2 = this.f64829k;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f64830l;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = this.f64831m;
        if (str4 == null) {
            str4 = "";
        }
        shortTvPlayListViewModel2.f(str, str2, str3, str4, this.f64832n);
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

    private final void z0(boolean z10) {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity instanceof ShortTvPlayListActivity) {
                ((ShortTvPlayListActivity) activity).Z(z10);
            }
        }
    }

    /* renamed from: C0 */
    public b0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        b0 c11 = b0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        S0();
    }

    public void initViewData() {
        RecyclerView.Adapter adapter;
        Toolbar toolbar;
        Toolbar toolbar2;
        b0 b0Var = (b0) getMViewBinding();
        if (!(b0Var == null || (toolbar2 = b0Var.f75718f) == null)) {
            tr.b.a(toolbar2);
        }
        pageStateFitStatusBar();
        initAd();
        if (((b0) getMViewBinding()) != null) {
            b0 b0Var2 = (b0) getMViewBinding();
            if (!(b0Var2 == null || (toolbar = b0Var2.f75718f) == null)) {
                tr.b.a(toolbar);
            }
            pageStateFitStatusBar();
            initAd();
            b0 b0Var3 = (b0) getMViewBinding();
            if (b0Var3 != null) {
                b0Var3.f75715c.setOnClickListener(new r(this));
                RecyclerView recyclerView = b0Var3.f75717e;
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                xr.b bVar = new xr.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
                bVar.l(2);
                recyclerView.addOnScrollListener(bVar);
                this.f64833o = bVar;
                if (Q0()) {
                    adapter = E0();
                } else {
                    adapter = I0();
                }
                recyclerView.setAdapter(adapter);
                b0Var3.f75714b.addOnOffsetChangedListener((AppBarLayout.g) new s(this, b0Var3));
            }
        }
    }

    public void initViewModel() {
        ShortTvPlayListViewModel shortTvPlayListViewModel = (ShortTvPlayListViewModel) new v0((androidx.lifecycle.y0) this).a(ShortTvPlayListViewModel.class);
        this.f64827i = shortTvPlayListViewModel;
        ShortTvPlayListViewModel shortTvPlayListViewModel2 = null;
        if (shortTvPlayListViewModel == null) {
            Intrinsics.z("viewModel");
            shortTvPlayListViewModel = null;
        }
        shortTvPlayListViewModel.i(1);
        ShortTvPlayListViewModel shortTvPlayListViewModel3 = this.f64827i;
        if (shortTvPlayListViewModel3 == null) {
            Intrinsics.z("viewModel");
        } else {
            shortTvPlayListViewModel2 = shortTvPlayListViewModel3;
        }
        shortTvPlayListViewModel2.g().j(this, new c(new l(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return true;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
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
        BiddingListManager biddingListManager = this.f64837s;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void receiveArguments() {
        HashMap g11;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f64828j = arguments.getString("label");
            this.f64829k = arguments.getString("category");
            this.f64830l = arguments.getString("recType");
            this.f64831m = arguments.getString("topIds");
            this.f64832n = arguments.getInt("tab_id", 0);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            g11.put("label", this.f64828j);
            g11.put("category", this.f64829k);
            g11.put("rec_type", this.f64830l);
        }
    }

    public void retryLoadData() {
        List<Object> data;
        List<Object> data2;
        if (Q0()) {
            com.transsion.shorttv._channel.ui.adapter.a aVar = this.f64835q;
            if (aVar == null || (data2 = aVar.getData()) == null || data2.size() != 0) {
                com.transsion.shorttv._channel.ui.adapter.a aVar2 = this.f64835q;
                if (aVar2 != null && aVar2.h0().i() == LoadMoreStatus.Fail) {
                    aVar2.h0().w();
                    return;
                }
                return;
            }
            reload();
            return;
        }
        e eVar = this.f64834p;
        if (eVar == null || (data = eVar.getData()) == null || data.size() != 0) {
            e eVar2 = this.f64834p;
            if (eVar2 != null && eVar2.h0().i() == LoadMoreStatus.Fail) {
                eVar2.h0().w();
                return;
            }
            return;
        }
        reload();
    }
}
