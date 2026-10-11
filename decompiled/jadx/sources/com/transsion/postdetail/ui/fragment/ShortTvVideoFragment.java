package com.transsion.postdetail.ui.fragment;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.TnTextView;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.report.h;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.control.SubjectVideoPagerChangeControl;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper;
import com.transsion.postdetail.ui.adapter.l;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoader;
import com.transsion.postdetail.ui.view.ImmVideoLoadMoreView;
import com.transsion.postdetail.ui.view.ImmVideoNoNetworkView;
import com.transsion.postdetail.viewmodel.ImmVideoRequestEntity;
import com.transsion.postdetail.viewmodel.x;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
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
import nh.n;
import r6.f;
import so.u;
import uh.b;
import zm.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001BB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b1\u00102J!\u00103\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0005J\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0005J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020)H\u0016¢\u0006\u0004\b?\u0010,J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0005R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010I\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR$\u0010R\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010C\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010CR\u0016\u0010V\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010HR\u0016\u0010X\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010KR\u001b\u0010^\u001a\u00020Y8BX\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010KR\u0016\u0010v\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010KR\u0016\u0010x\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010KR\u0016\u0010z\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010HR%\u0010\u0001\u001a\u00020{8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\"\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/ShortTvVideoFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lso/u;", "Lzm/e;", "<init>", "()V", "", "initPlayer", "initAdapter", "initViewModel", "initBack", "observeRemoveVideo", "Lcom/transsion/moviedetailapi/bean/ShortTVRespData;", "subjectBean", "K0", "(Lcom/transsion/moviedetailapi/bean/ShortTVRespData;)V", "showNotNetError", "showEmpty", "Landroid/content/Context;", "context", "Landroid/view/View;", "getEmptyView", "(Landroid/content/Context;)Landroid/view/View;", "getNotNetErrorView", "hideProgress", "showProgress", "loadMore", "loadData", "doLoadData", "", "it", "scrollToPosition", "(I)V", "initAd", "I0", "(Landroid/content/Context;)V", "initNonAd", "Landroid/view/LayoutInflater;", "inflater", "x0", "(Landroid/view/LayoutInflater;)Lso/u;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "onResume", "onPause", "", "hidden", "onHiddenChanged", "(Z)V", "logPause", "logResume", "onDestroy", "outState", "onSaveInstanceState", "onMemberStateChange", "", "a", "Ljava/lang/String;", "mPostId", "b", "mItemType", "c", "I", "mTabId", "d", "Z", "fromComment", "e", "getTran_ops", "()Ljava/lang/String;", "setTran_ops", "(Ljava/lang/String;)V", "tran_ops", "f", "mNextPage", "g", "mPerPage", "h", "videoLoadMore", "Lcom/transsion/postdetail/viewmodel/x;", "i", "Lkotlin/Lazy;", "u0", "()Lcom/transsion/postdetail/viewmodel/x;", "mVideoViewModel", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "j", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "mPagerLayoutManager", "Lcom/transsion/postdetail/control/SubjectVideoPagerChangeControl;", "k", "Lcom/transsion/postdetail/control/SubjectVideoPagerChangeControl;", "mPagerChangeControl", "Lcom/transsion/postdetail/ui/adapter/l;", "l", "Lcom/transsion/postdetail/ui/adapter/l;", "mAdapter", "Lcom/transsion/player/orplayer/g;", "m", "Lcom/transsion/player/orplayer/g;", "mOrPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "n", "Lcom/transsion/player/ui/ORPlayerView;", "mOrPlayerView", "o", "isLoadingData", "p", "isFirstLoadMore", "q", "attachToMain", "r", "savedCurrentIndex", "", "s", "J", "getResumeTimeStamp", "()J", "setResumeTimeStamp", "(J)V", "resumeTimeStamp", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "t", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "u", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvVideoFragment extends BaseFragment<u> implements e {

    /* renamed from: u  reason: collision with root package name */
    public static final a f58506u = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f58507a = "";

    /* renamed from: b  reason: collision with root package name */
    private String f58508b = "";

    /* renamed from: c  reason: collision with root package name */
    private int f58509c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f58510d;

    /* renamed from: e  reason: collision with root package name */
    private String f58511e;

    /* renamed from: f  reason: collision with root package name */
    private String f58512f = "1";

    /* renamed from: g  reason: collision with root package name */
    private int f58513g = 5;

    /* renamed from: h  reason: collision with root package name */
    private boolean f58514h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f58515i;

    /* renamed from: j  reason: collision with root package name */
    private PagerLayoutManager f58516j;

    /* renamed from: k  reason: collision with root package name */
    private SubjectVideoPagerChangeControl f58517k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public l f58518l;

    /* renamed from: m  reason: collision with root package name */
    private g f58519m;

    /* renamed from: n  reason: collision with root package name */
    private ORPlayerView f58520n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f58521o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f58522p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f58523q;

    /* renamed from: r  reason: collision with root package name */
    private int f58524r;

    /* renamed from: s  reason: collision with root package name */
    private long f58525s;

    /* renamed from: t  reason: collision with root package name */
    private BiddingListManager f58526t;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ShortTvVideoFragment b(a aVar, Context context, String str, String str2, Integer num, boolean z10, boolean z11, String str3, boolean z12, int i11, Object obj) {
            boolean z13;
            String str4;
            boolean z14;
            int i12 = i11;
            if ((i12 & 32) != 0) {
                z13 = true;
            } else {
                z13 = z11;
            }
            if ((i12 & 64) != 0) {
                str4 = "";
            } else {
                str4 = str3;
            }
            if ((i12 & 128) != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            return aVar.a(context, str, str2, num, z10, z13, str4, z14);
        }

        public final ShortTvVideoFragment a(Context context, String str, String str2, Integer num, boolean z10, boolean z11, String str3, boolean z12) {
            String str4;
            int i11;
            Intrinsics.h(context, "context");
            ShortTvVideoFragment shortTvVideoFragment = new ShortTvVideoFragment();
            shortTvVideoFragment.I0(context);
            ImmVideoRequestEntity immVideoRequestEntity = new ImmVideoRequestEntity();
            immVideoRequestEntity.setPage("1");
            immVideoRequestEntity.setPerPage(5);
            immVideoRequestEntity.setSessionId(yg.b.f27678a.h());
            Uri c11 = h.f52571a.c();
            if (c11 == null || (str4 = c11.toString()) == null) {
                str4 = "";
            }
            immVideoRequestEntity.setDeepLink(str4);
            immVideoRequestEntity.setUserPrefer("");
            immVideoRequestEntity.setLatest_events(new wj.a(wj.b.f64003a.e()));
            immVideoRequestEntity.setPostId("0");
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 0;
            }
            immVideoRequestEntity.setTabId(i11);
            immVideoRequestEntity.setImmersiveRecType(1);
            shortTvVideoFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("id", str), TuplesKt.a("item_type", str2), TuplesKt.a("tab_id", num), TuplesKt.a("video_load_more", Boolean.valueOf(z10)), TuplesKt.a("from_comment", Boolean.valueOf(z11)), TuplesKt.a("rec_ops", str3), TuplesKt.a("attach_to_main", Boolean.valueOf(z12)), TuplesKt.a("yy_preload_id", Integer.valueOf(qm.e.f62997a.c(new VideoImmersiveDataLoader(immVideoRequestEntity))))));
            return shortTvVideoFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends androidx.activity.u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoFragment f58527a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ShortTvVideoFragment shortTvVideoFragment) {
            super(true);
            this.f58527a = shortTvVideoFragment;
        }

        public void handleOnBackPressed() {
            FragmentActivity activity = this.f58527a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* compiled from: source */
    public static final class c implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoFragment f58528a;

        c(ShortTvVideoFragment shortTvVideoFragment) {
            this.f58528a = shortTvVideoFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
            r2 = r2.h0();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onConnected(android.net.Network r2, android.net.NetworkCapabilities r3) {
            /*
                r1 = this;
                java.lang.String r0 = "network"
                kotlin.jvm.internal.Intrinsics.h(r2, r0)
                java.lang.String r2 = "networkCapabilities"
                kotlin.jvm.internal.Intrinsics.h(r3, r2)
                com.transsion.postdetail.ui.fragment.ShortTvVideoFragment r2 = r1.f58528a
                com.transsion.postdetail.viewmodel.x r2 = r2.u0()
                androidx.lifecycle.LiveData r2 = r2.l()
                java.lang.Object r2 = r2.f()
                com.transsion.moviedetailapi.bean.ShortTVRespData r2 = (com.transsion.moviedetailapi.bean.ShortTVRespData) r2
                if (r2 != 0) goto L_0x0022
                com.transsion.postdetail.ui.fragment.ShortTvVideoFragment r2 = r1.f58528a
                r2.loadData()
                goto L_0x003f
            L_0x0022:
                com.transsion.postdetail.ui.fragment.ShortTvVideoFragment r2 = r1.f58528a
                com.transsion.postdetail.ui.adapter.l r2 = r2.f58518l
                if (r2 == 0) goto L_0x0035
                r6.f r2 = r2.h0()
                if (r2 == 0) goto L_0x0035
                com.chad.library.adapter.base.loadmore.LoadMoreStatus r2 = r2.i()
                goto L_0x0036
            L_0x0035:
                r2 = 0
            L_0x0036:
                com.chad.library.adapter.base.loadmore.LoadMoreStatus r3 = com.chad.library.adapter.base.loadmore.LoadMoreStatus.Fail
                if (r2 != r3) goto L_0x003f
                com.transsion.postdetail.ui.fragment.ShortTvVideoFragment r2 = r1.f58528a
                r2.loadMore()
            L_0x003f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.ShortTvVideoFragment.c.onConnected(android.net.Network, android.net.NetworkCapabilities):void");
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58529a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58529a = function1;
        }

        public final Function a() {
            return this.f58529a;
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
            this.f58529a.invoke(obj);
        }
    }

    public ShortTvVideoFragment() {
        ShortTvVideoFragment$special$$inlined$viewModels$default$1 shortTvVideoFragment$special$$inlined$viewModels$default$1 = new ShortTvVideoFragment$special$$inlined$viewModels$default$1(this);
        this.f58515i = FragmentViewModelLazyKt.a(this, Reflection.b(x.class), new ShortTvVideoFragment$special$$inlined$viewModels$default$2(shortTvVideoFragment$special$$inlined$viewModels$default$1), new ShortTvVideoFragment$special$$inlined$viewModels$default$3(shortTvVideoFragment$special$$inlined$viewModels$default$1, this));
        this.f58522p = true;
        this.f58524r = -1;
    }

    /* access modifiers changed from: private */
    public static final void A0(ShortTvVideoFragment shortTvVideoFragment) {
        shortTvVideoFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void B0(ShortTvVideoFragment shortTvVideoFragment) {
        f h02;
        shortTvVideoFragment.f58521o = false;
        l lVar = shortTvVideoFragment.f58518l;
        if (lVar != null && (h02 = lVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(ShortTvVideoFragment shortTvVideoFragment, View view) {
        shortTvVideoFragment.requireActivity().finish();
    }

    /* access modifiers changed from: private */
    public static final Unit D0(ShortTvVideoFragment shortTvVideoFragment, ShortTVRespData shortTVRespData) {
        f h02;
        l lVar;
        f h03;
        List<Object> data;
        shortTvVideoFragment.f58521o = false;
        if (shortTVRespData == null) {
            l lVar2 = shortTvVideoFragment.f58518l;
            if (lVar2 == null || (data = lVar2.getData()) == null || data.size() != 0) {
                l lVar3 = shortTvVideoFragment.f58518l;
                if (!(lVar3 == null || (h02 = lVar3.h0()) == null || !h02.r() || (lVar = shortTvVideoFragment.f58518l) == null || (h03 = lVar.h0()) == null)) {
                    h03.v();
                }
            } else if (m.f34545a.e()) {
                shortTvVideoFragment.showEmpty();
            } else {
                shortTvVideoFragment.showNotNetError();
            }
        } else {
            shortTvVideoFragment.K0(shortTVRespData);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E0(ShortTvVideoFragment shortTvVideoFragment, String str) {
        String str2;
        if (TextUtils.equals("0", str)) {
            ty.b.f77254a.a().e(shortTvVideoFragment.f58507a);
            FragmentActivity activity = shortTvVideoFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            b.a aVar = uh.b.f35468a;
            FragmentActivity activity2 = shortTvVideoFragment.getActivity();
            if (activity2 != null) {
                str2 = activity2.getString(R$string.delete_post_failed);
            } else {
                str2 = null;
            }
            aVar.e(str2);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(ShortTvVideoFragment shortTvVideoFragment, List list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            shortTvVideoFragment.showProgress();
            shortTvVideoFragment.loadData();
        } else {
            shortTvVideoFragment.K0(new ShortTVRespData(CollectionsKt.U0(collection), (Pager) null, false));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G0(ShortTvVideoFragment shortTvVideoFragment, Integer num) {
        RecyclerView recyclerView;
        try {
            if (num.intValue() >= 0) {
                SubjectVideoPagerChangeControl subjectVideoPagerChangeControl = shortTvVideoFragment.f58517k;
                if (subjectVideoPagerChangeControl != null) {
                    subjectVideoPagerChangeControl.r();
                }
                l lVar = shortTvVideoFragment.f58518l;
                if (lVar != null) {
                    Intrinsics.e(num);
                    lVar.G0(num.intValue());
                }
                u uVar = (u) shortTvVideoFragment.getMViewBinding();
                if (!(uVar == null || (recyclerView = uVar.f63565d) == null)) {
                    recyclerView.post(new l5(shortTvVideoFragment, num));
                }
            }
        } catch (Throwable unused) {
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void H0(ShortTvVideoFragment shortTvVideoFragment, Integer num) {
        RecyclerView.b0 b0Var;
        RecyclerView recyclerView;
        Integer num2;
        u uVar = (u) shortTvVideoFragment.getMViewBinding();
        View view = null;
        if (uVar == null || (recyclerView = uVar.f63565d) == null) {
            b0Var = null;
        } else {
            l lVar = shortTvVideoFragment.f58518l;
            if (lVar != null) {
                int a02 = lVar.a0();
                Intrinsics.e(num);
                num2 = Integer.valueOf(a02 + num.intValue());
            } else {
                num2 = num;
            }
            Intrinsics.e(num2);
            b0Var = recyclerView.findViewHolderForAdapterPosition(num2.intValue());
        }
        SubjectVideoPagerChangeControl subjectVideoPagerChangeControl = shortTvVideoFragment.f58517k;
        if (subjectVideoPagerChangeControl != null) {
            Intrinsics.e(num);
            int intValue = num.intValue();
            if (b0Var != null) {
                view = b0Var.itemView;
            }
            subjectVideoPagerChangeControl.f(intValue, true, view);
        }
    }

    /* access modifiers changed from: private */
    public final void I0(Context context) {
        ShortTvImmVideoHelper.f57743k.a().v(context);
    }

    /* access modifiers changed from: private */
    public static final void J0(ShortTvVideoFragment shortTvVideoFragment, int i11) {
        PagerLayoutManager pagerLayoutManager = shortTvVideoFragment.f58516j;
        if (pagerLayoutManager != null) {
            View T = pagerLayoutManager.T();
            if (T == null) {
                int childCount = pagerLayoutManager.getChildCount();
                int i12 = 0;
                while (i12 < childCount) {
                    View childAt = pagerLayoutManager.getChildAt(i12);
                    if (childAt == null || pagerLayoutManager.getPosition(childAt) != i11) {
                        i12++;
                    } else {
                        a.C0299a aVar = lg.a.f27369a;
                        a.C0299a.r(aVar, "ShortTvImmVideoPlayer", new String[]{"initView， scrollToPosition ：" + i11}, false, 4, (Object) null);
                        SubjectVideoPagerChangeControl subjectVideoPagerChangeControl = shortTvVideoFragment.f58517k;
                        if (subjectVideoPagerChangeControl != null) {
                            subjectVideoPagerChangeControl.f(i11, true, childAt);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            a.C0299a aVar2 = lg.a.f27369a;
            a.C0299a.r(aVar2, "ShortTvImmVideoPlayer", new String[]{"initView2， scrollToPosition ：" + i11}, false, 4, (Object) null);
            SubjectVideoPagerChangeControl subjectVideoPagerChangeControl2 = shortTvVideoFragment.f58517k;
            if (subjectVideoPagerChangeControl2 != null) {
                subjectVideoPagerChangeControl2.f(i11, true, T);
            }
        }
    }

    private final void K0(ShortTVRespData shortTVRespData) {
        String str;
        boolean z10;
        l lVar;
        f h02;
        f h03;
        l lVar2;
        f h04;
        List<Object> list;
        List<Object> list2;
        Video video;
        Media media;
        Media video2;
        hideProgress();
        Pager pager = shortTVRespData.getPager();
        if (pager == null || (str = pager.getNextPage()) == null) {
            str = "1";
        }
        this.f58512f = str;
        List<Subject> items = shortTVRespData.getItems();
        if (items != null) {
            Iterator<Subject> it = items.iterator();
            while (it.hasNext()) {
                Subject next = it.next();
                ShortTVItem shortTVFirstEp = next.getShortTVFirstEp();
                if (shortTVFirstEp == null || (video2 = shortTVFirstEp.getVideo()) == null) {
                    video = null;
                } else {
                    video = video2.getVideoAddress();
                }
                if (video != null) {
                    ShortTVItem shortTVFirstEp2 = next.getShortTVFirstEp();
                    if (shortTVFirstEp2 != null) {
                        media = shortTVFirstEp2.getVideo();
                    } else {
                        media = null;
                    }
                    Intrinsics.e(media);
                    Video videoAddress = media.getVideoAddress();
                    if (videoAddress != null) {
                        String url = videoAddress.getUrl();
                        if (url != null) {
                            if (url.length() != 0) {
                            }
                        }
                    }
                }
                it.remove();
            }
            l lVar3 = this.f58518l;
            if (lVar3 != null) {
                list = lVar3.getData();
            } else {
                list = null;
            }
            ArrayList arrayList = new ArrayList();
            if (list == null || !(!list.isEmpty())) {
                arrayList.addAll(items);
            } else {
                for (Subject add : items) {
                    arrayList.add(add);
                }
            }
            SubjectVideoPagerChangeControl subjectVideoPagerChangeControl = this.f58517k;
            if (subjectVideoPagerChangeControl != null) {
                subjectVideoPagerChangeControl.g(arrayList);
            }
            SubjectVideoPagerChangeControl subjectVideoPagerChangeControl2 = this.f58517k;
            if (subjectVideoPagerChangeControl2 != null) {
                subjectVideoPagerChangeControl2.o();
            }
            if (this.f58523q) {
                ShortTvImmVideoHelper a11 = ShortTvImmVideoHelper.f57743k.a();
                l lVar4 = this.f58518l;
                if (lVar4 != null) {
                    list2 = lVar4.getData();
                } else {
                    list2 = null;
                }
                a11.z(list2);
            }
        }
        l lVar5 = this.f58518l;
        if (!(lVar5 == null || (h03 = lVar5.h0()) == null || !h03.r() || (lVar2 = this.f58518l) == null || (h04 = lVar2.h0()) == null)) {
            h04.s();
        }
        Pager pager2 = shortTVRespData.getPager();
        if (pager2 != null) {
            z10 = Intrinsics.c(pager2.getHasMore(), Boolean.FALSE);
        } else {
            z10 = false;
        }
        if (!(!z10 || (lVar = this.f58518l) == null || (h02 = lVar.h0()) == null)) {
            f.u(h02, false, 1, (Object) null);
        }
        int i11 = this.f58524r;
        if (i11 >= 0) {
            scrollToPosition(i11);
            this.f58524r = -1;
        }
    }

    private final void doLoadData() {
        if (!this.f58521o) {
            this.f58521o = true;
            u0().k(this.f58507a, this.f58509c, this.f58512f, this.f58513g, 1);
        }
    }

    private final View getEmptyView(Context context) {
        DefaultView defaultView = new DefaultView(context, DefaultView.ModelStyle.MODEL_STYLE_NIGHT);
        defaultView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        defaultView.setGravity(17);
        defaultView.setDefaultImageViewVisibility(0);
        defaultView.setDefaultImage(R$mipmap.ic_no_content);
        String string = context.getString(com.tn.lib.widget.R$string.no_content);
        Intrinsics.g(string, "getString(...)");
        defaultView.setDescText(string);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_IMAGE_DESC_BTN);
        defaultView.setBtnVisibility(0);
        String string2 = context.getString(com.transsion.baseui.R$string.retry_text);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setBtnText(string2);
        defaultView.setBtnClickListener(new r5(this, defaultView));
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final View getNotNetErrorView(Context context) {
        ImmVideoNoNetworkView immVideoNoNetworkView = new ImmVideoNoNetworkView(context);
        jg.c.e(immVideoNoNetworkView);
        immVideoNoNetworkView.retry(new o5(immVideoNoNetworkView, this));
        immVideoNoNetworkView.goToSetting(new p5());
        r.a("shorttv_detail_video");
        return immVideoNoNetworkView;
    }

    private final void initAd() {
        RecyclerView recyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        this.f58526t = biddingListManager;
        u uVar = (u) getMViewBinding();
        if (uVar != null) {
            recyclerView = uVar.f63565d;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        BiddingListManager biddingListManager2 = this.f58526t;
        if (biddingListManager2 != null) {
            biddingListManager2.A(v.a(this));
        }
        BiddingListManager biddingListManager3 = this.f58526t;
        if (biddingListManager3 != null) {
            biddingListManager3.G("VideoForYouListScene");
        }
        BiddingListManager biddingListManager4 = this.f58526t;
        if (biddingListManager4 != null) {
            biddingListManager4.z(new s5(this));
        }
    }

    private final void initAdapter() {
        l lVar = new l(new ArrayList(), this, this.f58507a, this.f58508b, this.f58523q);
        lVar.h0().z(this.f58514h);
        if (this.f58514h) {
            lVar.h0().C(new ImmVideoLoadMoreView());
            lVar.h0().z(true);
            lVar.h0().y(true);
            lVar.h0().E(2);
            lVar.h0().D(new u5(this));
        }
        this.f58518l = lVar;
    }

    private final void initBack() {
        ViewGroup.LayoutParams layoutParams;
        AppCompatImageView appCompatImageView;
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView2;
        ConstraintLayout constraintLayout;
        u uVar = (u) getMViewBinding();
        if (uVar == null || (constraintLayout = uVar.f63566e) == null) {
            layoutParams = null;
        } else {
            layoutParams = constraintLayout.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).topMargin = com.blankj.utilcode.util.d.c();
        if (this.f58507a.length() == 0) {
            u uVar2 = (u) getMViewBinding();
            if (uVar2 != null && (appCompatImageView2 = uVar2.f63563b) != null) {
                jg.c.g(appCompatImageView2);
                return;
            }
            return;
        }
        u uVar3 = (u) getMViewBinding();
        if (!(uVar3 == null || (tnTextView = uVar3.f63567f) == null)) {
            jg.c.g(tnTextView);
        }
        u uVar4 = (u) getMViewBinding();
        if (!(uVar4 == null || (appCompatImageView = uVar4.f63563b) == null)) {
            appCompatImageView.setOnClickListener(new t5(this));
        }
        requireActivity().getOnBackPressedDispatcher().i(this, new b(this));
    }

    private final void initPlayer() {
        lo.e eVar;
        ap.b bVar = ap.b.f50196a;
        if (bVar.b()) {
            lo.e eVar2 = new lo.e((com.transsion.player.shorttv.preload.c) null, 1, (DefaultConstructorMarker) null);
            eVar2.setLooping(true);
            eVar2.prepare();
            eVar2.play();
            eVar = eVar2;
        } else {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            eVar = new g.a(requireContext).b(new bo.d((RenderType) null, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, true, false, false, false, (String) null, 126975, (DefaultConstructorMarker) null)).a();
        }
        this.f58519m = eVar;
        if (bVar.b()) {
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            ORPlayerView oRPlayerView = new ORPlayerView(requireActivity, RenderType.SURFACE_VIEW);
            this.f58520n = oRPlayerView;
            g gVar = this.f58519m;
            if (gVar != null) {
                gVar.setSurfaceView(oRPlayerView.getSurface());
            }
        } else {
            FragmentActivity requireActivity2 = requireActivity();
            Intrinsics.g(requireActivity2, "requireActivity(...)");
            ORPlayerView oRPlayerView2 = new ORPlayerView(requireActivity2, RenderType.TEXTURE_VIEW);
            this.f58520n = oRPlayerView2;
            g gVar2 = this.f58519m;
            if (gVar2 != null) {
                gVar2.setTextureView(oRPlayerView2.getTextureView());
            }
        }
        g gVar3 = this.f58519m;
        if (gVar3 != null) {
            gVar3.setLooping(true);
        }
    }

    private final void initViewModel() {
        u0().l().j(this, new d(new h5(this)));
        u0().j().j(this, new d(new m5(this)));
        if (this.f58523q) {
            ShortTvImmVideoHelper.f57743k.a().n().j(this, new d(new n5(this)));
        }
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        doLoadData();
    }

    /* access modifiers changed from: private */
    public final void loadMore() {
        loadData();
    }

    private final void observeRemoveVideo() {
        u0().o().j(this, new d(new q5(this)));
    }

    private final void scrollToPosition(int i11) {
        int i12;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<Object> data;
        l lVar = this.f58518l;
        if (lVar == null || (data = lVar.getData()) == null) {
            i12 = 0;
        } else {
            i12 = data.size();
        }
        if (i12 > i11) {
            u uVar = (u) getMViewBinding();
            if (!(uVar == null || (recyclerView2 = uVar.f63565d) == null)) {
                recyclerView2.scrollToPosition(i11);
            }
            u uVar2 = (u) getMViewBinding();
            if (uVar2 != null && (recyclerView = uVar2.f63565d) != null) {
                recyclerView.post(new i5(this, i11));
            }
        }
    }

    private final void showEmpty() {
        l lVar;
        List<Object> data;
        hideProgress();
        l lVar2 = this.f58518l;
        if (lVar2 == null || (data = lVar2.getData()) == null || !(!data.isEmpty())) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View emptyView = getEmptyView(requireContext);
            if (emptyView != null && (lVar = this.f58518l) != null) {
                lVar.Y0(emptyView);
            }
        }
    }

    private final void showNotNetError() {
        l lVar;
        List<Object> data;
        hideProgress();
        l lVar2 = this.f58518l;
        if (lVar2 == null || (data = lVar2.getData()) == null || !(!data.isEmpty())) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View notNetErrorView = getNotNetErrorView(requireContext);
            if (notNetErrorView != null && (lVar = this.f58518l) != null) {
                lVar.Y0(notNetErrorView);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(ShortTvVideoFragment shortTvVideoFragment, DefaultView defaultView, View view) {
        shortTvVideoFragment.loadData();
        defaultView.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final x u0() {
        return (x) this.f58515i.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit v0(ImmVideoNoNetworkView immVideoNoNetworkView, ShortTvVideoFragment shortTvVideoFragment) {
        jg.c.g(immVideoNoNetworkView);
        shortTvVideoFragment.showProgress();
        shortTvVideoFragment.loadData();
        r.b("shorttv_detail_video");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w0() {
        r.c("shorttv_detail_video");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y0(ShortTvVideoFragment shortTvVideoFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        ShortTvVideoFragment shortTvVideoFragment2 = shortTvVideoFragment;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "current");
        if (biddingNativeManager2 != null) {
            Subject subject = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
            subject.setNonAdDelegate(biddingNativeManager2);
            l lVar = shortTvVideoFragment2.f58518l;
            if (lVar == null || (data = lVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 <= i12) {
                l lVar2 = shortTvVideoFragment2.f58518l;
                if (lVar2 != null) {
                    lVar2.n(i13, subject);
                }
            } else {
                l lVar3 = shortTvVideoFragment2.f58518l;
                if (lVar3 != null) {
                    lVar3.n(i12, subject);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void z0(ShortTvVideoFragment shortTvVideoFragment) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (!m.f34545a.e()) {
            u uVar = (u) shortTvVideoFragment.getMViewBinding();
            if (uVar != null && (recyclerView = uVar.f63565d) != null) {
                recyclerView.postDelayed(new k5(shortTvVideoFragment), 500);
            }
        } else if (shortTvVideoFragment.f58522p) {
            shortTvVideoFragment.f58522p = false;
            shortTvVideoFragment.loadMore();
        } else {
            u uVar2 = (u) shortTvVideoFragment.getMViewBinding();
            if (uVar2 != null && (recyclerView2 = uVar2.f63565d) != null) {
                recyclerView2.postDelayed(new j5(shortTvVideoFragment), 500);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002e, code lost:
        if (r1 == null) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initData(android.view.View r1, android.os.Bundle r2) {
        /*
            r0 = this;
            java.lang.String r2 = "view"
            kotlin.jvm.internal.Intrinsics.h(r1, r2)
            com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$c r1 = new com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$c
            r1.<init>(r0)
            r0.setNetListener(r1)
            r0.initViewModel()
            com.transsion.postdetail.viewmodel.x r1 = r0.u0()
            com.transsion.moviedetailapi.bean.ShortTVRespData r1 = r1.n()
            if (r1 == 0) goto L_0x0030
            com.transsion.moviedetailapi.bean.Pager r2 = r1.getPager()
            if (r2 == 0) goto L_0x0026
            java.lang.String r2 = r2.getNextPage()
            if (r2 != 0) goto L_0x0028
        L_0x0026:
            java.lang.String r2 = "1"
        L_0x0028:
            r0.f58512f = r2
            java.util.List r1 = r1.getItems()
            if (r1 != 0) goto L_0x003a
        L_0x0030:
            com.transsion.postdetail.helper.ShortTvImmVideoHelper$a r1 = com.transsion.postdetail.helper.ShortTvImmVideoHelper.f57743k
            com.transsion.postdetail.helper.ShortTvImmVideoHelper r1 = r1.a()
            java.util.List r1 = r1.k()
        L_0x003a:
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x0055
            boolean r1 = r0.f58523q
            if (r1 == 0) goto L_0x004e
            com.transsion.postdetail.helper.ShortTvImmVideoHelper$a r1 = com.transsion.postdetail.helper.ShortTvImmVideoHelper.f57743k
            com.transsion.postdetail.helper.ShortTvImmVideoHelper r1 = r1.a()
            r1.t()
            goto L_0x005c
        L_0x004e:
            r0.showProgress()
            r0.loadData()
            goto L_0x005c
        L_0x0055:
            com.transsion.postdetail.control.SubjectVideoPagerChangeControl r2 = r0.f58517k
            if (r2 == 0) goto L_0x005c
            r2.g(r1)
        L_0x005c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.ShortTvVideoFragment.initData(android.view.View, android.os.Bundle):void");
    }

    /* JADX WARNING: type inference failed for: r14v6, types: [com.transsion.postdetail.control.SubjectVideoPagerChangeControl, cs.a] */
    /* JADX WARNING: type inference failed for: r7v1, types: [com.transsion.postdetail.control.SubjectVideoPagerChangeControl] */
    /* JADX WARNING: type inference failed for: r1v3, types: [com.transsion.postdetail.control.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initView(android.view.View r14, android.os.Bundle r15) {
        /*
            r13 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.h(r14, r0)
            if (r15 == 0) goto L_0x000e
            java.lang.String r14 = "CURRENT_INDEX"
            int r14 = r15.getInt(r14)
            goto L_0x000f
        L_0x000e:
            r14 = -1
        L_0x000f:
            r13.f58524r = r14
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r1 = "initView， savedCurrentIndex ："
            r15.append(r1)
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            java.lang.String[] r2 = new java.lang.String[]{r14}
            r4 = 4
            r5 = 0
            java.lang.String r1 = "ShortTvImmVideoPlayer"
            r3 = 0
            lg.a.C0299a.r(r0, r1, r2, r3, r4, r5)
            r13.initAd()
            r13.initNonAd()
            r13.initAdapter()
            r13.initPlayer()
            r13.initBack()
            r13.observeRemoveVideo()
            com.transsion.shorttv.base.pager.PagerLayoutManager r14 = new com.transsion.shorttv.base.pager.PagerLayoutManager
            androidx.fragment.app.FragmentActivity r15 = r13.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.g(r15, r0)
            r14.<init>(r15)
            r13.f58516j = r14
            ap.b r14 = ap.b.f50196a
            boolean r14 = r14.b()
            if (r14 == 0) goto L_0x006a
            com.transsion.postdetail.control.a r14 = new com.transsion.postdetail.control.a
            com.transsion.postdetail.ui.adapter.l r3 = r13.f58518l
            com.transsion.player.orplayer.g r4 = r13.f58519m
            com.transsion.player.ui.ORPlayerView r5 = r13.f58520n
            com.transsion.shorttv.base.pager.PagerLayoutManager r6 = r13.f58516j
            r1 = r14
            r2 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0079
        L_0x006a:
            com.transsion.postdetail.control.SubjectVideoPagerChangeControl r14 = new com.transsion.postdetail.control.SubjectVideoPagerChangeControl
            com.transsion.postdetail.ui.adapter.l r9 = r13.f58518l
            com.transsion.player.orplayer.g r10 = r13.f58519m
            com.transsion.player.ui.ORPlayerView r11 = r13.f58520n
            com.transsion.shorttv.base.pager.PagerLayoutManager r12 = r13.f58516j
            r7 = r14
            r8 = r13
            r7.<init>(r8, r9, r10, r11, r12)
        L_0x0079:
            r13.f58517k = r14
            com.transsion.shorttv.base.pager.PagerLayoutManager r15 = r13.f58516j
            if (r15 == 0) goto L_0x0082
            r15.X(r14)
        L_0x0082:
            g4.a r14 = r13.getMViewBinding()
            so.u r14 = (so.u) r14
            if (r14 == 0) goto L_0x009c
            androidx.recyclerview.widget.RecyclerView r14 = r14.f63565d
            if (r14 == 0) goto L_0x009c
            com.transsion.shorttv.base.pager.PagerLayoutManager r15 = r13.f58516j
            r14.setLayoutManager(r15)
            com.transsion.postdetail.ui.adapter.l r15 = r13.f58518l
            r14.setAdapter(r15)
            r15 = 1
            r14.setHasFixedSize(r15)
        L_0x009c:
            com.transsion.postdetail.helper.ShortTvImmVideoHelper$a r14 = com.transsion.postdetail.helper.ShortTvImmVideoHelper.f57743k
            com.transsion.postdetail.helper.ShortTvImmVideoHelper r14 = r14.a()
            androidx.fragment.app.FragmentActivity r15 = r13.requireActivity()
            kotlin.jvm.internal.Intrinsics.g(r15, r0)
            r14.p(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.ShortTvVideoFragment.initView(android.view.View, android.os.Bundle):void");
    }

    public void logPause() {
        super.logPause();
        if (this.f58525s != 0) {
            com.transsion.baselib.report.e.f1667a.n("shorttv_detail_video", Long.valueOf(SystemClock.elapsedRealtime() - this.f58525s), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.f58525s = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("shorttv_detail_video", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        String str;
        int i11;
        boolean z10;
        String str2;
        boolean z11;
        HashMap g11;
        String str3;
        HashMap g12;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str4 = "";
        if (arguments == null || (str = arguments.getString("id")) == null) {
            str = str4;
        }
        this.f58507a = str;
        Bundle arguments2 = getArguments();
        if (!(arguments2 == null || (string = arguments2.getString("item_type")) == null)) {
            str4 = string;
        }
        this.f58508b = str4;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i11 = arguments3.getInt("tab_id");
        } else {
            i11 = 0;
        }
        this.f58509c = i11;
        Bundle arguments4 = getArguments();
        boolean z12 = true;
        if (arguments4 != null) {
            z12 = arguments4.getBoolean("video_load_more", true);
        }
        this.f58514h = z12;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            z10 = arguments5.getBoolean("from_comment");
        } else {
            z10 = false;
        }
        this.f58510d = z10;
        Bundle arguments6 = getArguments();
        Integer num = null;
        if (arguments6 != null) {
            str2 = arguments6.getString("rec_ops");
        } else {
            str2 = null;
        }
        this.f58511e = str2;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            z11 = arguments7.getBoolean("attach_to_main");
        } else {
            z11 = false;
        }
        this.f58523q = z11;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g12 = logViewConfig.g()) == null)) {
            String str5 = (String) g12.put("base_post_id", this.f58507a);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            if (this.f58523q) {
                str3 = "0";
            } else {
                str3 = "1";
            }
            String str6 = (String) g11.put("attach_to_main", str3);
        }
        x u02 = u0();
        if (u02 != null) {
            Bundle arguments8 = getArguments();
            if (arguments8 != null) {
                num = Integer.valueOf(arguments8.getInt("yy_preload_id"));
            }
            u02.q(num);
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.E(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        g gVar = this.f58519m;
        this.f58519m = null;
        if (gVar != null) {
            gVar.release();
        }
        ShortTvImmVideoHelper.f57743k.a().j();
        BiddingListManager biddingListManager = this.f58526t;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.t(this);
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                g gVar = this.f58519m;
                if (gVar != null) {
                    gVar.pause();
                }
                logPause();
            } else {
                g gVar2 = this.f58519m;
                if (gVar2 != null) {
                    gVar2.play();
                }
                logResume();
            }
            SubjectVideoPagerChangeControl subjectVideoPagerChangeControl = this.f58517k;
            if (subjectVideoPagerChangeControl != null) {
                subjectVideoPagerChangeControl.p(z10);
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onMemberStateChange() {
        a.C0299a.f(lg.a.f27369a, "co_mem", "VideoFragment --> onMemberStateChange() --> refresh list", false, 4, (Object) null);
        l lVar = this.f58518l;
        if (lVar != null) {
            lVar.n1((Collection<Object>) null);
        }
        loadData();
    }

    public void onPause() {
        super.onPause();
        k.l((String) null, this, (String) null, 5, (Object) null);
    }

    public void onResume() {
        super.onResume();
        boolean isVisible = isVisible();
        k.p((String) null, this, "visible=" + isVisible, 1, (Object) null);
    }

    public void onSaveInstanceState(Bundle bundle) {
        int i11;
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        SubjectVideoPagerChangeControl subjectVideoPagerChangeControl = this.f58517k;
        if (subjectVideoPagerChangeControl != null) {
            i11 = subjectVideoPagerChangeControl.i();
        } else {
            i11 = 0;
        }
        bundle.putInt("CURRENT_INDEX", i11);
    }

    /* renamed from: x0 */
    public u getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        u c11 = u.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    private final void hideProgress() {
    }

    private final void initNonAd() {
    }

    private final void showProgress() {
    }

    public void lazyLoadData() {
    }
}
