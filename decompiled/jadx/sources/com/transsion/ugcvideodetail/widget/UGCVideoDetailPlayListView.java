package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.adapter.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a;
import lj.i1;
import nh.m;
import qv.q;
import r6.f;
import sv.a1;
import sv.b1;
import sv.c1;
import sv.q0;
import sv.r0;
import sv.s0;
import sv.t0;
import sv.u0;
import sv.v0;
import sv.w0;
import sv.x0;
import sv.z0;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ1\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001c\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010#\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u000eJ\u0019\u0010(\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010.\u001a\u00020\f2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\u000eJ\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020\u001401¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001401¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0011¢\u0006\u0004\b7\u00108R\u0014\u0010;\u001a\u00020 8\u0002XD¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010:R\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010:R\u0018\u0010`\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010:¨\u0006a"}, d2 = {"Lcom/transsion/ugcvideodetail/widget/UGCVideoDetailPlayListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "x", "()V", "v", "C", "", "isLoadDown", "", "Llj/i1;", "items", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoList;", "playList", "N", "(ZLjava/util/List;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoList;)V", "currentList", "newItems", "u", "(Ljava/util/List;Ljava/util/List;ZLcom/transsion/ugcvideodetail/api/bean/UGCVideoList;)Z", "P", "(ZLcom/transsion/ugcvideodetail/api/bean/UGCVideoList;)V", "", "videoId", "previousVideoId", "Q", "(Ljava/lang/String;Ljava/lang/String;)V", "J", "M", "ugcVideoId", "H", "(Ljava/lang/String;)V", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/transsion/ugcvideodetail/hepler/UGCVideoPlayFrom;", "videoPlayFrom", "setParentFragment", "(Landroidx/fragment/app/Fragment;Lcom/transsion/ugcvideodetail/hepler/UGCVideoPlayFrom;)V", "clearExposureCache", "", "getPlayListData", "()Ljava/util/List;", "replacePlayListData", "(Ljava/util/List;)V", "pause", "pauseAnimatedImageSpans", "(Z)V", "a", "Ljava/lang/String;", "TAG", "Lqv/q;", "b", "Lqv/q;", "viewBinding", "Lcom/transsion/ugcvideodetail/adapter/g;", "c", "Lcom/transsion/ugcvideodetail/adapter/g;", "playListAdapter", "d", "Landroidx/fragment/app/Fragment;", "parentFragment", "e", "I", "scrollOffset", "f", "Lcom/transsion/ugcvideodetail/hepler/UGCVideoPlayFrom;", "Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "g", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "viewModel", "Lcom/transsion/ugcvideodetail/viewmodel/UGCLocalVideoDetailViewModel;", "h", "getLocalViewModel", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCLocalVideoDetailViewModel;", "localViewModel", "i", "currentPlayingId", "Lsj/b;", "j", "Lsj/b;", "exposureHelper", "k", "pageName", "l", "currentCollectionId", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCVideoDetailPlayListView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f68680a;

    /* renamed from: b  reason: collision with root package name */
    private final q f68681b;

    /* renamed from: c  reason: collision with root package name */
    private g f68682c;

    /* renamed from: d  reason: collision with root package name */
    private Fragment f68683d;

    /* renamed from: e  reason: collision with root package name */
    private final int f68684e;

    /* renamed from: f  reason: collision with root package name */
    private UGCVideoPlayFrom f68685f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f68686g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f68687h;

    /* renamed from: i  reason: collision with root package name */
    private String f68688i;

    /* renamed from: j  reason: collision with root package name */
    private sj.b f68689j;

    /* renamed from: k  reason: collision with root package name */
    private String f68690k;

    /* renamed from: l  reason: collision with root package name */
    private String f68691l;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f68692a;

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
                f68692a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView.a.<clinit>():void");
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68693a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68693a = function1;
        }

        public final Function a() {
            return this.f68693a;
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
            this.f68693a.invoke(obj);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailPlayListView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void A(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        if (m.f34545a.e()) {
            uGCVideoDetailPlayListView.J();
        }
    }

    /* access modifiers changed from: private */
    public static final void B(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        if (m.f34545a.e()) {
            uGCVideoDetailPlayListView.M();
        }
    }

    private final void C() {
        int i11 = a.f68692a[this.f68685f.ordinal()];
        if (i11 == 1) {
            LiveData k11 = getLocalViewModel().k();
            Fragment fragment = this.f68683d;
            Intrinsics.e(fragment);
            k11.j(fragment, new b(new v0(this)));
            b0 i12 = getLocalViewModel().i();
            Fragment fragment2 = this.f68683d;
            Intrinsics.e(fragment2);
            i12.j(fragment2, new b(new w0(this)));
        } else if (i11 == 2) {
            LiveData M = getViewModel().M();
            Fragment fragment3 = this.f68683d;
            Intrinsics.e(fragment3);
            M.j(fragment3, new b(new q0(this)));
            LiveData G = getViewModel().G();
            Fragment fragment4 = this.f68683d;
            Intrinsics.e(fragment4);
            G.j(fragment4, new b(new u0(this)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.transsion.ugcvideodetail.adapter.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: com.transsion.ugcvideodetail.adapter.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: com.transsion.ugcvideodetail.adapter.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.transsion.ugcvideodetail.adapter.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: com.transsion.ugcvideodetail.adapter.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: com.transsion.ugcvideodetail.adapter.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: com.transsion.ugcvideodetail.adapter.g} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit D(com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView r12, com.transsion.ugcvideodetail.api.bean.UGCVideoList r13) {
        /*
            if (r13 == 0) goto L_0x0120
            java.util.List r0 = r13.getItems()
            if (r0 == 0) goto L_0x0120
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            java.lang.String r3 = "playListAdapter"
            r4 = 0
            if (r1 != 0) goto L_0x00bb
            jg.c.k(r12)
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r1 = r12.getViewModel()
            androidx.lifecycle.b0 r1 = r1.B()
            java.lang.Object r1 = r1.f()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r5 = r12.f68691l
            if (r5 == 0) goto L_0x0077
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r1)
            if (r5 != 0) goto L_0x0077
            if (r1 == 0) goto L_0x0077
            int r5 = r1.length()
            if (r5 != 0) goto L_0x0039
            goto L_0x0077
        L_0x0039:
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r12.f68680a
            java.lang.String r5 = r12.f68691l
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Collection changed: "
            r8.append(r9)
            r8.append(r5)
            java.lang.String r5 = " -> "
            r8.append(r5)
            r8.append(r1)
            java.lang.String r5 = ", clearing list"
            r8.append(r5)
            java.lang.String r8 = r8.toString()
            r10 = 4
            r11 = 0
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            com.transsion.ugcvideodetail.adapter.g r5 = r12.f68682c
            if (r5 != 0) goto L_0x006b
            kotlin.jvm.internal.Intrinsics.z(r3)
            r5 = r4
        L_0x006b:
            java.util.List r3 = kotlin.collections.CollectionsKt.l()
            java.util.Collection r3 = (java.util.Collection) r3
            r5.n1(r3)
            r12.f68691l = r1
            goto L_0x007d
        L_0x0077:
            java.lang.String r3 = r12.f68691l
            if (r3 != 0) goto L_0x007d
            r12.f68691l = r1
        L_0x007d:
            java.lang.String r1 = r12.f68688i
            if (r1 == 0) goto L_0x00ae
            java.util.List r1 = r13.getItems()
            if (r1 == 0) goto L_0x00ae
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x008d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x00a7
            java.lang.Object r3 = r1.next()
            r5 = r3
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r5
            java.lang.String r5 = r5.videoUGCId()
            java.lang.String r6 = r12.f68688i
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            if (r5 == 0) goto L_0x008d
            r4 = r3
        L_0x00a7:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r4 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r4
            if (r4 == 0) goto L_0x00ae
            r4.setVideoIsPlaying(r2)
        L_0x00ae:
            boolean r1 = r13.isLoadDown()
            java.util.List r0 = kotlin.jvm.internal.TypeIntrinsics.c(r0)
            r12.N(r1, r0, r13)
            goto L_0x0120
        L_0x00bb:
            com.transsion.ugcvideodetail.adapter.g r0 = r12.f68682c
            if (r0 != 0) goto L_0x00c3
            kotlin.jvm.internal.Intrinsics.z(r3)
            r0 = r4
        L_0x00c3:
            java.util.List r0 = r0.getData()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0120
            com.transsion.moviedetailapi.bean.Pager r13 = r13.getPager()
            r0 = 0
            if (r13 == 0) goto L_0x00e1
            java.lang.Boolean r13 = r13.getHasMore()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r13 = kotlin.jvm.internal.Intrinsics.c(r13, r1)
            goto L_0x00e2
        L_0x00e1:
            r13 = r0
        L_0x00e2:
            if (r13 == 0) goto L_0x00f5
            com.transsion.ugcvideodetail.adapter.g r12 = r12.f68682c
            if (r12 != 0) goto L_0x00ec
            kotlin.jvm.internal.Intrinsics.z(r3)
            goto L_0x00ed
        L_0x00ec:
            r4 = r12
        L_0x00ed:
            r6.f r12 = r4.h0()
            r12.s()
            goto L_0x0120
        L_0x00f5:
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r12.f68680a
            r9 = 4
            r10 = 0
            java.lang.String r7 = "updateData , no more data=============="
            r8 = 0
            lg.a.C0299a.z(r5, r6, r7, r8, r9, r10)
            com.transsion.ugcvideodetail.adapter.g r13 = r12.f68682c
            if (r13 != 0) goto L_0x0109
            kotlin.jvm.internal.Intrinsics.z(r3)
            r13 = r4
        L_0x0109:
            r6.f r13 = r13.h0()
            r6.f.u(r13, r0, r2, r4)
            com.transsion.ugcvideodetail.adapter.g r12 = r12.f68682c
            if (r12 != 0) goto L_0x0118
            kotlin.jvm.internal.Intrinsics.z(r3)
            goto L_0x0119
        L_0x0118:
            r4 = r12
        L_0x0119:
            r6.f r12 = r4.h0()
            r12.z(r0)
        L_0x0120:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView.D(com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView, com.transsion.ugcvideodetail.api.bean.UGCVideoList):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit E(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, UGCVideo uGCVideo) {
        String ugcVideoId;
        if (!(uGCVideo == null || (ugcVideoId = uGCVideo.getUgcVideoId()) == null)) {
            R(uGCVideoDetailPlayListView, ugcVideoId, (String) null, 2, (Object) null);
            uGCVideoDetailPlayListView.H(ugcVideoId);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, List list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            c.k(uGCVideoDetailPlayListView);
            Intrinsics.f(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.baselib.db.download.UGCVideoPlayable>");
            O(uGCVideoDetailPlayListView, true, TypeIntrinsics.c(list), (UGCVideoList) null, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, DownloadBean downloadBean) {
        String ugcVideoId;
        if (!(downloadBean == null || (ugcVideoId = downloadBean.getUgcVideoId()) == null)) {
            R(uGCVideoDetailPlayListView, ugcVideoId, (String) null, 2, (Object) null);
            uGCVideoDetailPlayListView.H(ugcVideoId);
        }
        return Unit.f74408a;
    }

    private final void H(String str) {
        if (str != null && str.length() != 0) {
            this.f68681b.f76928d.postDelayed(new t0(this, str), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void I(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, String str) {
        g gVar = uGCVideoDetailPlayListView.f68682c;
        g gVar2 = null;
        if (gVar == null) {
            Intrinsics.z("playListAdapter");
            gVar = null;
        }
        Iterator<Object> it = gVar.getData().iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            } else if (Intrinsics.c(((i1) it.next()).videoUGCId(), str)) {
                break;
            } else {
                i12++;
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        String str2 = uGCVideoDetailPlayListView.f68680a;
        g gVar3 = uGCVideoDetailPlayListView.f68682c;
        if (gVar3 == null) {
            Intrinsics.z("playListAdapter");
        } else {
            gVar2 = gVar3;
        }
        a.C0299a.f(aVar, str2, "listScrollToPosition id:" + str + ", position:" + i12 + ", dataSize:" + gVar2.getData().size(), false, 4, (Object) null);
        if (i12 >= 0) {
            try {
                Result.Companion companion = Result.Companion;
                RecyclerView.m layoutManager = uGCVideoDetailPlayListView.f68681b.f76928d.getLayoutManager();
                Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int i13 = uGCVideoDetailPlayListView.f68684e;
                if (i13 > 0) {
                    i11 = i13;
                }
                linearLayoutManager.scrollToPositionWithOffset(i12, i11);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    private final void J() {
        int i11;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, this.f68680a, new String[]{"loadMoreData ------"}, false, 4, (Object) null);
        g gVar = this.f68682c;
        g gVar2 = null;
        if (gVar == null) {
            Intrinsics.z("playListAdapter");
            gVar = null;
        }
        if (!gVar.h0().p()) {
            a.C0299a.z(aVar, this.f68680a, "loadMoreData , unable to load more", false, 4, (Object) null);
            return;
        }
        String str = (String) getViewModel().B().f();
        if (str != null) {
            g gVar3 = this.f68682c;
            if (gVar3 == null) {
                Intrinsics.z("playListAdapter");
            } else {
                gVar2 = gVar3;
            }
            i1 i1Var = (i1) CollectionsKt.v0(gVar2.getData());
            if (i1Var != null) {
                i11 = i1Var.videoUGCPosition();
            } else {
                i11 = 0;
            }
            getViewModel().X(str, i11 + 1, i11 + 9, true);
        }
    }

    /* access modifiers changed from: private */
    public static final UGCLocalVideoDetailViewModel K(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        Context context = uGCVideoDetailPlayListView.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (UGCLocalVideoDetailViewModel) new androidx.lifecycle.v0((y0) (FragmentActivity) context).a(UGCLocalVideoDetailViewModel.class);
    }

    /* access modifiers changed from: private */
    public static final void L(RecyclerView.m mVar, UGCVideoDetailPlayListView uGCVideoDetailPlayListView, boolean z10) {
        RecyclerView.b0 childViewHolder;
        TextView textView;
        int childCount = mVar.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = mVar.getChildAt(i11);
            if (!(childAt == null || (childViewHolder = uGCVideoDetailPlayListView.f68681b.f76928d.getChildViewHolder(childAt)) == null || (textView = (TextView) childViewHolder.itemView.findViewById(R$id.tvTitleGradient)) == null || textView.getVisibility() != 0)) {
                CharSequence text = textView.getText();
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    Object[] spans = spanned.getSpans(0, spanned.length(), com.transsion.baseui.widget.c.class);
                    Intrinsics.g(spans, "getSpans(...)");
                    for (Object obj : spans) {
                        com.transsion.baseui.widget.c cVar = (com.transsion.baseui.widget.c) obj;
                        if (z10) {
                            cVar.m();
                        } else {
                            cVar.k();
                        }
                    }
                }
            }
        }
    }

    private final void M() {
        int i11;
        String str = (String) getViewModel().B().f();
        if (str != null) {
            g gVar = this.f68682c;
            g gVar2 = null;
            if (gVar == null) {
                Intrinsics.z("playListAdapter");
                gVar = null;
            }
            i1 i1Var = (i1) CollectionsKt.k0(gVar.getData());
            if (i1Var != null) {
                i11 = i1Var.videoUGCPosition();
            } else {
                i11 = 1;
            }
            if (i11 <= 1) {
                g gVar3 = this.f68682c;
                if (gVar3 == null) {
                    Intrinsics.z("playListAdapter");
                } else {
                    gVar2 = gVar3;
                }
                gVar2.o0().d(false);
                return;
            }
            g gVar4 = this.f68682c;
            if (gVar4 == null) {
                Intrinsics.z("playListAdapter");
            } else {
                gVar2 = gVar4;
            }
            gVar2.o0().e(true);
            getViewModel().X(str, Math.max(i11 - 9, 1), i11 - 1, false);
        }
    }

    private final void N(boolean z10, List list, UGCVideoList uGCVideoList) {
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        String str;
        UGCVideo uGCVideo;
        UGCVideo uGCVideo2;
        String ops;
        String str2;
        g gVar = this.f68682c;
        if (gVar == null) {
            Intrinsics.z("playListAdapter");
            gVar = null;
        }
        if (gVar.getData().isEmpty() && (str2 = this.f68688i) != null) {
            R(this, str2, (String) null, 2, (Object) null);
        }
        g gVar2 = this.f68682c;
        if (gVar2 == null) {
            Intrinsics.z("playListAdapter");
            gVar2 = null;
        }
        List<Object> data = gVar2.getData();
        if (data.isEmpty() || list.isEmpty() || !u(data, list, z10, uGCVideoList)) {
            Fragment fragment = this.f68683d;
            if (fragment instanceof UGCVideoDetailBaseFragment) {
                uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) fragment;
            } else {
                uGCVideoDetailBaseFragment = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.w0();
            } else {
                str = null;
            }
            if (!(str == null || str.length() == 0)) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    i1 i1Var = (i1) it.next();
                    if ((i1Var instanceof UGCVideo) && ((ops = uGCVideo2.getOps()) == null || ops.length() == 0)) {
                        (uGCVideo2 = (UGCVideo) i1Var).setOps(str);
                    }
                }
            }
            a.C0299a.v(lg.a.f27369a, this.f68680a, "updateData , isLoadDown：" + z10 + ", items:" + list.size(), false, 4, (Object) null);
            if (z10) {
                P(z10, uGCVideoList);
                g gVar3 = this.f68682c;
                if (gVar3 == null) {
                    Intrinsics.z("playListAdapter");
                    gVar3 = null;
                }
                gVar3.q(list);
            } else {
                g gVar4 = this.f68682c;
                if (gVar4 == null) {
                    Intrinsics.z("playListAdapter");
                    gVar4 = null;
                }
                gVar4.o(0, list);
                g gVar5 = this.f68682c;
                if (gVar5 == null) {
                    Intrinsics.z("playListAdapter");
                    gVar5 = null;
                }
                gVar5.o0().e(false);
            }
            if (this.f68685f == UGCVideoPlayFrom.ON_LINE_VIDEO) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    i1 i1Var2 = (i1) it2.next();
                    if (i1Var2 instanceof UGCVideo) {
                        uGCVideo = (UGCVideo) i1Var2;
                    } else {
                        uGCVideo = null;
                    }
                    if (uGCVideo != null) {
                        arrayList.add(uGCVideo);
                    }
                }
                getViewModel().u(arrayList, z10);
                return;
            }
            return;
        }
        a.C0299a.f(lg.a.f27369a, this.f68680a, "updateData: Ignoring non-continuous data. Current list size: " + data.size() + ", New items: " + list.size() + ", isLoadDown: " + z10, false, 4, (Object) null);
        P(z10, uGCVideoList);
    }

    static /* synthetic */ void O(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, boolean z10, List list, UGCVideoList uGCVideoList, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            uGCVideoList = null;
        }
        uGCVideoDetailPlayListView.N(z10, list, uGCVideoList);
    }

    private final void P(boolean z10, UGCVideoList uGCVideoList) {
        boolean z11;
        Pager pager;
        if (z10) {
            if (uGCVideoList == null || (pager = uGCVideoList.getPager()) == null) {
                z11 = false;
            } else {
                z11 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
            }
            a.C0299a.z(lg.a.f27369a, this.f68680a, "updateLoadMoreState , hasMore:" + z11, false, 4, (Object) null);
            g gVar = null;
            if (z11) {
                g gVar2 = this.f68682c;
                if (gVar2 == null) {
                    Intrinsics.z("playListAdapter");
                } else {
                    gVar = gVar2;
                }
                gVar.h0().s();
                return;
            }
            g gVar3 = this.f68682c;
            if (gVar3 == null) {
                Intrinsics.z("playListAdapter");
                gVar3 = null;
            }
            f.u(gVar3.h0(), false, 1, (Object) null);
            g gVar4 = this.f68682c;
            if (gVar4 == null) {
                Intrinsics.z("playListAdapter");
            } else {
                gVar = gVar4;
            }
            gVar.h0().z(false);
        }
    }

    private final void Q(String str, String str2) {
        if (str2 == null) {
            int i11 = a.f68692a[this.f68685f.ordinal()];
            if (i11 == 1) {
                str2 = this.f68688i;
            } else if (i11 == 2) {
                str2 = getViewModel().E();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        int i12 = a.f68692a[this.f68685f.ordinal()];
        if (i12 == 1) {
            getLocalViewModel().f().q(str);
        } else if (i12 == 2) {
            getViewModel().f0(str);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.f68688i = str;
        g gVar = this.f68682c;
        if (gVar == null) {
            Intrinsics.z("playListAdapter");
            gVar = null;
        }
        gVar.E1(str, str2);
    }

    static /* synthetic */ void R(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        uGCVideoDetailPlayListView.Q(str, str2);
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailViewModel S(UGCVideoDetailPlayListView uGCVideoDetailPlayListView) {
        Context context = uGCVideoDetailPlayListView.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (UGCVideoDetailViewModel) new androidx.lifecycle.v0((y0) (FragmentActivity) context).a(UGCVideoDetailViewModel.class);
    }

    private final UGCLocalVideoDetailViewModel getLocalViewModel() {
        return (UGCLocalVideoDetailViewModel) this.f68687h.getValue();
    }

    private final UGCVideoDetailViewModel getViewModel() {
        return (UGCVideoDetailViewModel) this.f68686g.getValue();
    }

    private final boolean u(List list, List list2, boolean z10, UGCVideoList uGCVideoList) {
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14;
        Pager pager;
        if (uGCVideoList == null || (pager = uGCVideoList.getPager()) == null) {
            z11 = false;
        } else {
            z11 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
        }
        if (!z11) {
            return false;
        }
        if (z10) {
            i1 i1Var = (i1) CollectionsKt.v0(list);
            if (i1Var != null) {
                i13 = i1Var.videoUGCPosition();
            } else {
                i13 = 0;
            }
            i1 i1Var2 = (i1) CollectionsKt.k0(list2);
            if (i1Var2 != null) {
                i14 = i1Var2.videoUGCPosition();
            } else {
                i14 = 0;
            }
            if (i14 != i13 + 1) {
                return true;
            }
        } else {
            i1 i1Var3 = (i1) CollectionsKt.k0(list);
            if (i1Var3 != null) {
                i11 = i1Var3.videoUGCPosition();
            } else {
                i11 = 0;
            }
            i1 i1Var4 = (i1) CollectionsKt.v0(list2);
            if (i1Var4 != null) {
                i12 = i1Var4.videoUGCPosition();
            } else {
                i12 = 0;
            }
            if (i12 != i11 - 1) {
                return true;
            }
        }
        return false;
    }

    private final void v() {
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        String str;
        String str2;
        if (this.f68685f == UGCVideoPlayFrom.ON_LINE_VIDEO) {
            Fragment fragment = this.f68683d;
            String str3 = null;
            if (fragment instanceof UGCVideoDetailBaseFragment) {
                uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) fragment;
            } else {
                uGCVideoDetailBaseFragment = null;
            }
            com.transsion.ugcvideodetail.hepler.g gVar = com.transsion.ugcvideodetail.hepler.g.f68494a;
            RecyclerView recyclerView = this.f68681b.f76928d;
            Intrinsics.g(recyclerView, "ugcDetailPlayListRv");
            UGCVideoDetailViewModel viewModel = getViewModel();
            String str4 = this.f68690k;
            x0 x0Var = new x0(this);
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
            this.f68689j = com.transsion.ugcvideodetail.hepler.g.b(gVar, recyclerView, viewModel, str4, x0Var, str, str2, str3, (Boolean) null, 128, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final UGCVideo w(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, int i11) {
        g gVar = uGCVideoDetailPlayListView.f68682c;
        if (gVar == null) {
            Intrinsics.z("playListAdapter");
            gVar = null;
        }
        Object l02 = CollectionsKt.l0(gVar.getData(), i11);
        if (l02 instanceof UGCVideo) {
            return (UGCVideo) l02;
        }
        return null;
    }

    private final void x() {
        g gVar = null;
        g gVar2 = new g(false, 1, (DefaultConstructorMarker) null);
        gVar2.w1(new z0(this, gVar2));
        if (this.f68685f == UGCVideoPlayFrom.ON_LINE_VIDEO) {
            gVar2.h0().z(true);
            gVar2.h0().y(true);
            gVar2.h0().E(3);
            gVar2.h0().D(new a1(this));
            gVar2.h0().C(new UGCVideoDetailHorLoadMoreView());
            gVar2.o0().d(true);
            gVar2.o0().c(2);
            gVar2.o0().b(new b1(this));
        }
        this.f68682c = gVar2;
        RecyclerView recyclerView = this.f68681b.f76928d;
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext(), 0, false));
        g gVar3 = this.f68682c;
        if (gVar3 == null) {
            Intrinsics.z("playListAdapter");
        } else {
            gVar = gVar3;
        }
        recyclerView.setAdapter(gVar);
        recyclerView.addItemDecoration(new ig.c(dk.a.b(12), dk.a.b(8)));
        this.f68681b.f76926b.setOnClickListener(new c1(this));
    }

    /* access modifiers changed from: private */
    public static final void y(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, View view) {
        Fragment fragment = uGCVideoDetailPlayListView.f68683d;
        if (fragment != null) {
            UGCVideoDialogPlayListTabFragment a11 = UGCVideoDialogPlayListTabFragment.f68320j.a();
            a11.setArguments(d.b(TuplesKt.a("VIDEO_FROM", Integer.valueOf(uGCVideoDetailPlayListView.f68685f.getValue()))));
            a11.n0(fragment, R$id.flBottomDialogContainer);
        }
    }

    /* access modifiers changed from: private */
    public static final void z(UGCVideoDetailPlayListView uGCVideoDetailPlayListView, g gVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        String str2;
        String str3;
        String str4;
        UGCVideoDetailPlayListView uGCVideoDetailPlayListView2 = uGCVideoDetailPlayListView;
        BaseQuickAdapter baseQuickAdapter2 = baseQuickAdapter;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            g gVar2 = uGCVideoDetailPlayListView2.f68682c;
            String str5 = null;
            if (gVar2 == null) {
                Intrinsics.z("playListAdapter");
                gVar2 = null;
            }
            i1 i1Var = (i1) CollectionsKt.l0(gVar2.getData(), i11);
            if (i1Var != null) {
                String videoUGCId = i1Var.videoUGCId();
                UGCVideoPlayFrom uGCVideoPlayFrom = uGCVideoDetailPlayListView2.f68685f;
                int[] iArr = a.f68692a;
                int i12 = iArr[uGCVideoPlayFrom.ordinal()];
                if (i12 == 1) {
                    str = uGCVideoDetailPlayListView2.f68688i;
                } else if (i12 == 2) {
                    str = uGCVideoDetailPlayListView.getViewModel().E();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (!Intrinsics.c(videoUGCId, str) || videoUGCId == null || videoUGCId.length() == 0) {
                    Fragment fragment = uGCVideoDetailPlayListView2.f68683d;
                    if (fragment instanceof UGCVideoDetailBaseFragment) {
                        uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) fragment;
                    } else {
                        uGCVideoDetailBaseFragment = null;
                    }
                    if (!(str == null || str.length() == 0 || uGCVideoDetailBaseFragment == null)) {
                        uGCVideoDetailBaseFragment.M0();
                    }
                    int i13 = iArr[uGCVideoDetailPlayListView2.f68685f.ordinal()];
                    if (i13 == 1) {
                        String videoResourceId = i1Var.videoResourceId();
                        if (videoResourceId != null) {
                            uGCVideoDetailPlayListView.getLocalViewModel().h(videoResourceId);
                        }
                    } else if (i13 == 2) {
                        UGCVideoDetailViewModel viewModel = uGCVideoDetailPlayListView.getViewModel();
                        String videoUGCId2 = i1Var.videoUGCId();
                        if (videoUGCId2 == null) {
                            videoUGCId2 = "";
                        }
                        viewModel.c0(videoUGCId2, (String) uGCVideoDetailPlayListView.getViewModel().B().f());
                        if (i1Var instanceof UGCVideo) {
                            com.transsion.ugcvideodetail.hepler.g gVar3 = com.transsion.ugcvideodetail.hepler.g.f68494a;
                            UGCVideo uGCVideo = (UGCVideo) i1Var;
                            String str6 = uGCVideoDetailPlayListView2.f68690k;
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
                            }
                            gVar3.c(uGCVideo, i11, str6, str3, str4, str5);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i14 = iArr[uGCVideoDetailPlayListView2.f68685f.ordinal()];
                    if (i14 == 1) {
                        str2 = uGCVideoDetailPlayListView2.f68688i;
                    } else if (i14 == 2) {
                        str2 = uGCVideoDetailPlayListView.getViewModel().E();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    g gVar4 = gVar;
                    gVar.E1(i1Var.videoUGCId(), str2);
                    uGCVideoDetailPlayListView.H(i1Var.videoUGCId());
                }
            }
        }
    }

    public final void clearExposureCache() {
        sj.b bVar = this.f68689j;
        if (bVar != null) {
            bVar.f();
        }
    }

    public final List<i1> getPlayListData() {
        g gVar = this.f68682c;
        if (gVar == null) {
            Intrinsics.z("playListAdapter");
            gVar = null;
        }
        return gVar.getData();
    }

    public final void pauseAnimatedImageSpans(boolean z10) {
        RecyclerView.m layoutManager = this.f68681b.f76928d.getLayoutManager();
        if (layoutManager != null) {
            this.f68681b.f76928d.post(new sv.y0(layoutManager, this, z10));
        }
    }

    public final void replacePlayListData(List<? extends i1> list) {
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        String str;
        UGCVideo uGCVideo;
        Object obj;
        UGCVideo uGCVideo2;
        String ops;
        Intrinsics.h(list, "items");
        a.C0299a.f(lg.a.f27369a, this.f68680a, "replacePlayListData: Replacing list with " + list.size() + " items", false, 4, (Object) null);
        Fragment fragment = this.f68683d;
        if (fragment instanceof UGCVideoDetailBaseFragment) {
            uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) fragment;
        } else {
            uGCVideoDetailBaseFragment = null;
        }
        if (uGCVideoDetailBaseFragment != null) {
            str = uGCVideoDetailBaseFragment.w0();
        } else {
            str = null;
        }
        List<i1> U0 = CollectionsKt.U0(list);
        if (!(str == null || str.length() == 0)) {
            for (i1 i1Var : U0) {
                if ((i1Var instanceof UGCVideo) && ((ops = uGCVideo2.getOps()) == null || ops.length() == 0)) {
                    (uGCVideo2 = (UGCVideo) i1Var).setOps(str);
                }
            }
        }
        if (this.f68688i != null) {
            Iterator it = U0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((i1) obj).videoUGCId(), this.f68688i)) {
                    break;
                }
            }
            i1 i1Var2 = (i1) obj;
            if (i1Var2 != null) {
                i1Var2.setVideoIsPlaying(true);
            }
        }
        g gVar = this.f68682c;
        if (gVar == null) {
            Intrinsics.z("playListAdapter");
            gVar = null;
        }
        gVar.n1(U0);
        if (this.f68685f == UGCVideoPlayFrom.ON_LINE_VIDEO) {
            ArrayList arrayList = new ArrayList();
            for (i1 i1Var3 : U0) {
                if (i1Var3 instanceof UGCVideo) {
                    uGCVideo = (UGCVideo) i1Var3;
                } else {
                    uGCVideo = null;
                }
                if (uGCVideo != null) {
                    arrayList.add(uGCVideo);
                }
            }
            if (!arrayList.isEmpty()) {
                getViewModel().C().q(CollectionsKt.U0(arrayList));
            }
        }
        String str2 = this.f68688i;
        if (str2 != null) {
            H(str2);
        }
    }

    public final void setParentFragment(Fragment fragment, UGCVideoPlayFrom uGCVideoPlayFrom) {
        String str;
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(uGCVideoPlayFrom, "videoPlayFrom");
        this.f68685f = uGCVideoPlayFrom;
        this.f68683d = fragment;
        if (fragment instanceof UGCVideoDetailBaseFragment) {
            str = ((UGCVideoDetailBaseFragment) fragment).x0();
        } else {
            str = null;
        }
        this.f68690k = str;
        x();
        C();
        v();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailPlayListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailPlayListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f68680a = "UGCVideoDetailPlayListView";
        this.f68684e = (y.e() / 2) - dk.a.b(80);
        this.f68685f = UGCVideoPlayFrom.ON_LINE_VIDEO;
        this.f68686g = LazyKt.b(new r0(this));
        this.f68687h = LazyKt.b(new s0(this));
        View.inflate(context, R$layout.layout_ugc_video_detail_play_list, this);
        q a11 = q.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f68681b = a11;
    }
}
