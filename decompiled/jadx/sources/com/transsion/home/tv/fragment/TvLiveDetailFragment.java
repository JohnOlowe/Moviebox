package com.transsion.home.tv.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.u;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.NetworkUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.base.report.athena.ClickType;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.R$layout;
import com.transsion.home.tv.adapter.h;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import com.transsion.home.tv.g;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$string;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORVideoView;
import gl.c0;
import hj.i;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import ko.l0;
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

@SourceDebugExtension
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0002\u0001\b\u0007\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001bJ\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u0017\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u0010\u001bJ\u0011\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u0004J\u0017\u00107\u001a\u00020\u00022\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0018H\u0016¢\u0006\u0004\b<\u0010%J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0005H\u0016¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u00020\u0005H\u0016¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0011\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J\u000f\u0010H\u001a\u00020\u0005H\u0016¢\u0006\u0004\bH\u0010\u0004J\u000f\u0010I\u001a\u00020\u0005H\u0016¢\u0006\u0004\bI\u0010\u0004R\u0018\u0010L\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u001b\u0010T\u001a\u00020O8BX\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010a\u001a\u0012\u0012\u0004\u0012\u0002090]j\b\u0012\u0004\u0012\u000209`^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010d\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010k\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0016\u0010o\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010jR\u0016\u0010q\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010jR\u0016\u0010s\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010jR\u0018\u0010u\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010KR\u0018\u0010x\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010{\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010\u001a\u00020|8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010jR\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/home/tv/fragment/TvLiveDetailFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lgl/c0;", "<init>", "()V", "", "loadData", "w1", "y1", "initExposureHelper", "initPlayer", "Lcom/transsion/home/tv/bean/TvChannelItem;", "channel", "p1", "(Lcom/transsion/home/tv/bean/TvChannelItem;)V", "q1", "O0", "P0", "Q0", "r1", "G1", "I1", "h1", "U0", "", "autoHide", "A1", "(Z)V", "W0", "v1", "u1", "show", "F1", "isNoNet", "B1", "Y0", "m1", "()Z", "s1", "Lcom/transsion/player/ui/ORVideoView;", "view", "N0", "(Lcom/transsion/player/ui/ORVideoView;)V", "H1", "n1", "o1", "T0", "isHide", "M0", "Landroidx/fragment/app/FragmentActivity;", "t1", "()Landroidx/fragment/app/FragmentActivity;", "receiveArguments", "Landroid/view/LayoutInflater;", "inflater", "R0", "(Landroid/view/LayoutInflater;)Lgl/c0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isRegisteDeviceKeyMonitor", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "onResume", "onStop", "onDestroyView", "a", "Ljava/lang/String;", "channelId", "b", "countryCode", "Lcom/transsion/home/tv/g;", "c", "Lkotlin/Lazy;", "S0", "()Lcom/transsion/home/tv/g;", "viewModel", "Lcom/transsion/home/tv/adapter/h;", "d", "Lcom/transsion/home/tv/adapter/h;", "channelDetailAdapter", "Lhl/b;", "e", "Lhl/b;", "exposureHelper", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "f", "Ljava/util/HashSet;", "exposedStreamUrls", "g", "Lcom/transsion/player/ui/ORVideoView;", "playerView", "Lpl/a;", "h", "Lpl/a;", "playDotLayer", "i", "Z", "isFullscreen", "j", "isControlsLocked", "k", "isOverlayVisible", "l", "isLockButtonVisible", "m", "isVideoPlaying", "n", "currentChannelName", "o", "Lcom/transsion/home/tv/bean/TvChannelItem;", "currentChannel", "p", "Landroid/view/View;", "errorLayout", "", "q", "J", "loadStartTime", "r", "isFirstPlay", "Landroid/os/Handler;", "s", "Landroid/os/Handler;", "overlayHandler", "Ljava/lang/Runnable;", "t", "Ljava/lang/Runnable;", "hideOverlayRunnable", "u", "hideLockButtonRunnable", "com/transsion/home/tv/fragment/TvLiveDetailFragment$d", "v", "Lcom/transsion/home/tv/fragment/TvLiveDetailFragment$d;", "playerListener", "w", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvLiveDetailFragment extends PageStatusFragment<c0> {

    /* renamed from: w  reason: collision with root package name */
    public static final a f54708w = new a((DefaultConstructorMarker) null);

    /* renamed from: x  reason: collision with root package name */
    public static final int f54709x = 8;

    /* renamed from: a  reason: collision with root package name */
    private String f54710a;

    /* renamed from: b  reason: collision with root package name */
    private String f54711b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f54712c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final h f54713d = new h();

    /* renamed from: e  reason: collision with root package name */
    private hl.b f54714e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f54715f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    private ORVideoView f54716g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public pl.a f54717h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f54718i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f54719j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f54720k = true;

    /* renamed from: l  reason: collision with root package name */
    private boolean f54721l = true;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f54722m;

    /* renamed from: n  reason: collision with root package name */
    private String f54723n;

    /* renamed from: o  reason: collision with root package name */
    private TvChannelItem f54724o;

    /* renamed from: p  reason: collision with root package name */
    private View f54725p;

    /* renamed from: q  reason: collision with root package name */
    private long f54726q = -1;

    /* renamed from: r  reason: collision with root package name */
    private boolean f54727r = true;

    /* renamed from: s  reason: collision with root package name */
    private final Handler f54728s = new Handler(Looper.getMainLooper());

    /* renamed from: t  reason: collision with root package name */
    private final Runnable f54729t = new x(this);

    /* renamed from: u  reason: collision with root package name */
    private final Runnable f54730u = new y(this);

    /* renamed from: v  reason: collision with root package name */
    private final d f54731v = new d(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TvLiveDetailFragment a() {
            return new TvLiveDetailFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TvLiveDetailFragment f54732a;

        b(TvLiveDetailFragment tvLiveDetailFragment) {
            this.f54732a = tvLiveDetailFragment;
        }

        public void a(int i11, long j11, View view) {
            List<StreamItem> streams;
            StreamItem streamItem;
            String url;
            TvChannelItem tvChannelItem = (TvChannelItem) CollectionsKt.l0(this.f54732a.f54713d.getData(), i11);
            if (tvChannelItem != null && (streams = tvChannelItem.getStreams()) != null && (streamItem = streams.get(0)) != null && (url = streamItem.getUrl()) != null && !this.f54732a.f54715f.contains(url)) {
                this.f54732a.f54715f.add(url);
                HashMap hashMap = new HashMap();
                hashMap.put("content_id", url);
                hashMap.put(RequestParameters.POSITION, String.valueOf(i11 + 1));
                i.f61672a.E("tv_channel_detail", hashMap, BrowseType.CONTENT);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TvLiveDetailFragment f54733a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(TvLiveDetailFragment tvLiveDetailFragment) {
            super(true);
            this.f54733a = tvLiveDetailFragment;
        }

        public void handleOnBackPressed() {
            this.f54733a.T0();
        }
    }

    /* compiled from: source */
    public static final class d implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TvLiveDetailFragment f54734a;

        d(TvLiveDetailFragment tvLiveDetailFragment) {
            this.f54734a = tvLiveDetailFragment;
        }

        public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
            f.a.a(this, z10, i11, i12, dVar);
        }

        public void initPlayer() {
            f.a.b(this);
        }

        public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
            f.a.c(this, eVar);
        }

        public void onBufferedPosition(long j11, ao.e eVar) {
            f.a.d(this, j11, eVar);
        }

        public void onCompletion(ao.e eVar) {
            if (this.f54734a.isAdded()) {
                this.f54734a.f54722m = false;
                this.f54734a.F1(false);
                this.f54734a.A1(false);
            }
        }

        public void onFocusChange(boolean z10) {
            f.a.g(this, z10);
        }

        public void onIsPlayingChanged(boolean z10) {
            f.a.h(this, z10);
        }

        public void onLoadingBegin(ao.e eVar) {
            if (this.f54734a.isAdded()) {
                this.f54734a.f54722m = false;
                this.f54734a.Y0();
                this.f54734a.F1(true);
                this.f54734a.A1(false);
                pl.a E0 = this.f54734a.f54717h;
                if (E0 != null) {
                    E0.c();
                }
            }
        }

        public void onLoadingEnd(ao.e eVar) {
            if (this.f54734a.isAdded()) {
                this.f54734a.Y0();
                this.f54734a.F1(false);
                pl.a E0 = this.f54734a.f54717h;
                if (E0 != null) {
                    E0.d();
                }
            }
        }

        public void onLoadingProgress(int i11, float f11, ao.e eVar) {
            f.a.m(this, i11, f11, eVar);
        }

        public void onLoopingStart() {
            f.a.o(this);
        }

        public void onMediaItemTransition(String str) {
            f.a.p(this, str);
        }

        public void onPlayError(PlayError playError, ao.e eVar) {
            Intrinsics.h(playError, "errorInfo");
            if (this.f54734a.isAdded()) {
                this.f54734a.f54722m = false;
                this.f54734a.F1(false);
                this.f54734a.A1(false);
                this.f54734a.B1(!m.f34545a.e());
                pl.a E0 = this.f54734a.f54717h;
                if (E0 != null) {
                    E0.e(playError);
                }
            }
        }

        public void onPlayerRelease(ao.e eVar) {
            f.a.t(this, eVar);
        }

        public void onPlayerReset() {
            f.a.v(this);
        }

        public void onPrepare(ao.e eVar) {
            f.a.w(this, eVar);
        }

        public void onProgress(long j11, ao.e eVar) {
            f.a.y(this, j11, eVar);
        }

        public void onRenderFirstFrame() {
            if (this.f54734a.isAdded()) {
                this.f54734a.Y0();
                this.f54734a.F1(false);
                pl.a E0 = this.f54734a.f54717h;
                if (E0 != null) {
                    E0.g();
                }
            }
        }

        public void onSetDataSource() {
            f.a.B(this);
        }

        public void onTracksAudioBitrateChange(int i11) {
            f.a.C(this, i11);
        }

        public void onTracksChange(mo.c cVar) {
            f.a.D(this, cVar);
        }

        public void onTracksVideoBitrateChange(int i11) {
            f.a.E(this, i11);
        }

        public void onVideoPause(ao.e eVar) {
            if (this.f54734a.isAdded()) {
                this.f54734a.f54722m = false;
                this.f54734a.A1(false);
                pl.a E0 = this.f54734a.f54717h;
                if (E0 != null) {
                    E0.h();
                }
            }
        }

        public void onVideoSizeChanged(int i11, int i12) {
            f.a.H(this, i11, i12);
        }

        public void onVideoStart(ao.e eVar) {
            if (this.f54734a.isAdded()) {
                this.f54734a.f54722m = true;
                this.f54734a.Y0();
                this.f54734a.F1(false);
                TvLiveDetailFragment tvLiveDetailFragment = this.f54734a;
                tvLiveDetailFragment.A1(tvLiveDetailFragment.f54718i);
                pl.a E0 = this.f54734a.f54717h;
                if (E0 != null) {
                    E0.i();
                }
            }
        }

        public void setOnSeekCompleteListener() {
            f.a.K(this);
        }
    }

    /* compiled from: source */
    static final class e implements androidx.lifecycle.c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54735a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54735a = function1;
        }

        public final Function a() {
            return this.f54735a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f54735a.invoke(obj);
        }
    }

    public TvLiveDetailFragment() {
        TvLiveDetailFragment$special$$inlined$viewModels$default$1 tvLiveDetailFragment$special$$inlined$viewModels$default$1 = new TvLiveDetailFragment$special$$inlined$viewModels$default$1(this);
        this.f54712c = FragmentViewModelLazyKt.a(this, Reflection.b(g.class), new TvLiveDetailFragment$special$$inlined$viewModels$default$2(tvLiveDetailFragment$special$$inlined$viewModels$default$1), new TvLiveDetailFragment$special$$inlined$viewModels$default$3(tvLiveDetailFragment$special$$inlined$viewModels$default$1, this));
    }

    /* access modifiers changed from: private */
    public final void A1(boolean z10) {
        if (this.f54719j) {
            this.f54721l = true;
            I1();
            if (z10) {
                u1();
            } else {
                this.f54728s.removeCallbacks(this.f54730u);
            }
        } else {
            this.f54720k = true;
            this.f54721l = true;
            I1();
            if (z10) {
                v1();
            } else {
                this.f54728s.removeCallbacks(this.f54729t);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void B1(boolean z10) {
        c0 c0Var;
        TextView textView;
        int i11;
        TextView textView2;
        int i12;
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.isDestroyed()) {
                FragmentActivity activity2 = getActivity();
                if ((activity2 == null || !activity2.isFinishing()) && (c0Var = (c0) getMViewBinding()) != null) {
                    if (this.f54725p == null) {
                        View inflate = c0Var.f61367s.inflate();
                        ((TextView) inflate.findViewById(R$id.tv_fail_right_btn)).setOnClickListener(new u(this));
                        ((ImageView) inflate.findViewById(R$id.iv_fail_back)).setOnClickListener(new v(this));
                        ((TextView) inflate.findViewById(R$id.tv_fail_left_btn)).setOnClickListener(new w(inflate));
                        this.f54725p = inflate;
                    }
                    View view = this.f54725p;
                    if (!(view == null || (textView2 = (TextView) view.findViewById(R$id.tv_fail_title)) == null)) {
                        if (z10) {
                            i12 = R$string.long_vod_load_failed;
                        } else {
                            i12 = com.tn.lib.widget.R$string.error_load_failed;
                        }
                        textView2.setText(getString(i12));
                    }
                    View view2 = this.f54725p;
                    if (!(view2 == null || (textView = (TextView) view2.findViewById(R$id.tv_fail_left_btn)) == null)) {
                        if (z10) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        textView.setVisibility(i11);
                    }
                    F1(false);
                    this.f54728s.removeCallbacks(this.f54729t);
                    this.f54728s.removeCallbacks(this.f54730u);
                    ORVideoView oRVideoView = this.f54716g;
                    if (oRVideoView != null) {
                        oRVideoView.pause();
                    }
                    View view3 = this.f54725p;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void C1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.s1();
    }

    /* access modifiers changed from: private */
    public static final void D1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.T0();
    }

    /* access modifiers changed from: private */
    public static final void E1(View view, View view2) {
        try {
            Result.Companion companion = Result.Companion;
            NetworkUtils.v();
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public final void F1(boolean z10) {
        ProgressBar progressBar;
        int i11;
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null && (progressBar = c0Var.f61359k) != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            progressBar.setVisibility(i11);
        }
    }

    private final void G1() {
        if (this.f54718i) {
            boolean z10 = this.f54719j;
            this.f54719j = !z10;
            if (!z10) {
                this.f54720k = false;
                this.f54721l = true;
                this.f54728s.removeCallbacks(this.f54729t);
                u1();
                I1();
                return;
            }
            this.f54720k = true;
            this.f54721l = true;
            this.f54728s.removeCallbacks(this.f54730u);
            I1();
            v1();
        }
    }

    private final void H1(ORVideoView oRVideoView) {
        oRVideoView.removePayerListener(this.f54731v);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0104, code lost:
        if (r4 != false) goto L_0x0108;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void I1() {
        /*
            r8 = this;
            g4.a r0 = r8.getMViewBinding()
            gl.c0 r0 = (gl.c0) r0
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            boolean r1 = r8.isAdded()
            if (r1 == 0) goto L_0x0128
            androidx.fragment.app.FragmentActivity r1 = r8.getActivity()
            r2 = 1
            if (r1 == 0) goto L_0x001e
            boolean r1 = r1.isDestroyed()
            if (r1 != r2) goto L_0x001e
            goto L_0x0128
        L_0x001e:
            androidx.fragment.app.FragmentActivity r1 = r8.getActivity()
            if (r1 == 0) goto L_0x002c
            boolean r1 = r1.isFinishing()
            if (r1 != r2) goto L_0x002c
            goto L_0x0128
        L_0x002c:
            boolean r1 = r8.f54718i
            r3 = 0
            if (r1 != 0) goto L_0x0033
        L_0x0031:
            r4 = r2
            goto L_0x003d
        L_0x0033:
            boolean r4 = r8.f54719j
            if (r4 != 0) goto L_0x003c
            boolean r4 = r8.f54720k
            if (r4 == 0) goto L_0x003c
            goto L_0x0031
        L_0x003c:
            r4 = r3
        L_0x003d:
            android.widget.LinearLayout r5 = r0.f61353e
            java.lang.String r6 = "fsControls"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            if (r1 == 0) goto L_0x004f
            boolean r6 = r8.f54718i
            if (r6 == 0) goto L_0x004d
            if (r4 == 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r6 = r3
            goto L_0x0050
        L_0x004f:
            r6 = r2
        L_0x0050:
            r7 = 8
            if (r6 == 0) goto L_0x0056
            r6 = r3
            goto L_0x0057
        L_0x0056:
            r6 = r7
        L_0x0057:
            r5.setVisibility(r6)
            android.widget.LinearLayout r5 = r0.f61351c
            java.lang.String r6 = "btnHelp"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            if (r1 == 0) goto L_0x006c
            boolean r6 = r8.f54718i
            if (r6 == 0) goto L_0x006a
            if (r4 == 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            r6 = r3
            goto L_0x006d
        L_0x006c:
            r6 = r2
        L_0x006d:
            if (r6 == 0) goto L_0x0071
            r6 = r3
            goto L_0x0072
        L_0x0071:
            r6 = r7
        L_0x0072:
            r5.setVisibility(r6)
            android.widget.ImageView r5 = r0.f61354f
            java.lang.String r6 = "ivBack"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            if (r4 == 0) goto L_0x0080
            r6 = r3
            goto L_0x0081
        L_0x0080:
            r6 = r7
        L_0x0081:
            r5.setVisibility(r6)
            android.view.View r5 = r0.f61363o
            java.lang.String r6 = "topGradient"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            if (r4 == 0) goto L_0x008f
            r6 = r3
            goto L_0x0090
        L_0x008f:
            r6 = r7
        L_0x0090:
            r5.setVisibility(r6)
            android.widget.TextView r5 = r0.f61364p
            java.lang.String r6 = "tvChannelName"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            boolean r6 = r8.f54718i
            if (r6 == 0) goto L_0x00a2
            if (r4 == 0) goto L_0x00a2
            r4 = r2
            goto L_0x00a3
        L_0x00a2:
            r4 = r3
        L_0x00a3:
            if (r4 == 0) goto L_0x00a7
            r4 = r3
            goto L_0x00a8
        L_0x00a7:
            r4 = r7
        L_0x00a8:
            r5.setVisibility(r4)
            android.widget.TextView r4 = r0.f61364p
            java.lang.String r5 = r8.f54723n
            r4.setText(r5)
            if (r1 == 0) goto L_0x00bb
            boolean r4 = r8.f54720k
            if (r4 == 0) goto L_0x00b9
            goto L_0x00bb
        L_0x00b9:
            r4 = r3
            goto L_0x00bc
        L_0x00bb:
            r4 = r2
        L_0x00bc:
            android.view.View r5 = r0.f61350b
            java.lang.String r6 = "bottomGradient"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            if (r4 == 0) goto L_0x00c7
            r6 = r3
            goto L_0x00c8
        L_0x00c7:
            r6 = r7
        L_0x00c8:
            r5.setVisibility(r6)
            com.noober.background.view.BLFrameLayout r5 = r0.f61357i
            java.lang.String r6 = "liveBadge"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            if (r4 == 0) goto L_0x00d6
            r6 = r3
            goto L_0x00d7
        L_0x00d6:
            r6 = r7
        L_0x00d7:
            r5.setVisibility(r6)
            android.widget.ImageView r5 = r0.f61355g
            java.lang.String r6 = "ivFullscreen"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            if (r1 != 0) goto L_0x00e7
            if (r4 == 0) goto L_0x00e7
            r1 = r2
            goto L_0x00e8
        L_0x00e7:
            r1 = r3
        L_0x00e8:
            if (r1 == 0) goto L_0x00ec
            r1 = r3
            goto L_0x00ed
        L_0x00ec:
            r1 = r7
        L_0x00ed:
            r5.setVisibility(r1)
            android.widget.LinearLayout r1 = r0.f61362n
            java.lang.String r4 = "tapToLockLayout"
            kotlin.jvm.internal.Intrinsics.g(r1, r4)
            boolean r4 = r8.f54718i
            if (r4 == 0) goto L_0x0107
            boolean r4 = r8.f54719j
            if (r4 == 0) goto L_0x0102
            boolean r4 = r8.f54721l
            goto L_0x0104
        L_0x0102:
            boolean r4 = r8.f54720k
        L_0x0104:
            if (r4 == 0) goto L_0x0107
            goto L_0x0108
        L_0x0107:
            r2 = r3
        L_0x0108:
            if (r2 == 0) goto L_0x010b
            goto L_0x010c
        L_0x010b:
            r3 = r7
        L_0x010c:
            r1.setVisibility(r3)
            android.widget.TextView r1 = r0.f61366r
            boolean r2 = r8.f54719j
            if (r2 == 0) goto L_0x0118
            int r2 = com.transsion.baseui.R$string.play_tap_unlock
            goto L_0x011a
        L_0x0118:
            int r2 = com.transsion.home.R$string.home_tv_fullscreen_tap_to_lock
        L_0x011a:
            java.lang.String r2 = r8.getString(r2)
            r1.setText(r2)
            android.widget.ImageView r0 = r0.f61356h
            boolean r1 = r8.f54719j
            r0.setSelected(r1)
        L_0x0128:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.fragment.TvLiveDetailFragment.I1():void");
    }

    private final void M0(boolean z10) {
        Window window;
        FragmentActivity t12 = t1();
        if (t12 != null && (window = t12.getWindow()) != null) {
            WindowCompat.setDecorFitsSystemWindows(window, !z10);
            WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, window.getDecorView());
            if (z10) {
                windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.systemBars());
                windowInsetsControllerCompat.setSystemBarsBehavior(2);
                return;
            }
            windowInsetsControllerCompat.show(WindowInsetsCompat.Type.systemBars());
        }
    }

    private final void N0(ORVideoView oRVideoView) {
        oRVideoView.addPlayerListener(this.f54731v);
    }

    private final void O0() {
        this.f54718i = true;
        this.f54719j = false;
        this.f54720k = true;
        this.f54721l = true;
        requireActivity().setRequestedOrientation(6);
        M0(true);
        Q0();
        A1(true);
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "full_screen");
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, RewardPlus.ICON);
        i.f61672a.q("tv_channel_detail", hashMap, ClickType.FEATURE);
    }

    private final void P0() {
        this.f54718i = false;
        this.f54719j = false;
        this.f54720k = true;
        this.f54721l = true;
        requireActivity().setRequestedOrientation(1);
        M0(false);
        r1();
        this.f54728s.removeCallbacks(this.f54729t);
        this.f54728s.removeCallbacks(this.f54730u);
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "back");
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, RewardPlus.ICON);
        i.f61672a.q("tv_channel_detail", hashMap, ClickType.FEATURE);
    }

    private final void Q0() {
        ConstraintLayout.b bVar;
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null) {
            ViewGroup.LayoutParams layoutParams = c0Var.f61358j.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) layoutParams;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar.I = null;
                bVar.f9206i = 0;
                bVar.f9208j = -1;
                bVar.f9212l = 0;
                c0Var.f61358j.setLayoutParams(bVar);
                RecyclerView recyclerView = c0Var.f61360l;
                Intrinsics.g(recyclerView, "rvChannels");
                recyclerView.setVisibility(8);
                View view = c0Var.f61361m;
                Intrinsics.g(view, "statusBarPlaceholder");
                view.setVisibility(8);
                I1();
            }
        }
    }

    private final g S0() {
        return (g) this.f54712c.getValue();
    }

    /* access modifiers changed from: private */
    public final void T0() {
        if (this.f54718i) {
            P0();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void U0() {
        if (m1() || !this.f54718i) {
            return;
        }
        if (this.f54719j) {
            this.f54721l = !this.f54721l;
            I1();
            if (this.f54721l) {
                u1();
            } else {
                this.f54728s.removeCallbacks(this.f54730u);
            }
        } else if (this.f54720k) {
            W0();
        } else {
            A1(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void V0(TvLiveDetailFragment tvLiveDetailFragment) {
        if (tvLiveDetailFragment.f54718i && tvLiveDetailFragment.f54719j && tvLiveDetailFragment.f54722m) {
            tvLiveDetailFragment.f54721l = false;
            tvLiveDetailFragment.I1();
        }
    }

    private final void W0() {
        if (!this.f54719j) {
            this.f54720k = false;
            this.f54721l = false;
            this.f54728s.removeCallbacks(this.f54729t);
            I1();
        }
    }

    /* access modifiers changed from: private */
    public static final void X0(TvLiveDetailFragment tvLiveDetailFragment) {
        if (tvLiveDetailFragment.f54718i && !tvLiveDetailFragment.f54719j && tvLiveDetailFragment.f54722m) {
            tvLiveDetailFragment.f54720k = false;
            tvLiveDetailFragment.I1();
        }
    }

    /* access modifiers changed from: private */
    public final void Y0() {
        View view = this.f54725p;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final void Z0(TvLiveDetailFragment tvLiveDetailFragment) {
        String str = tvLiveDetailFragment.f54711b;
        if (str != null) {
            tvLiveDetailFragment.S0().k(str);
        }
    }

    /* access modifiers changed from: private */
    public static final void a1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.A1(tvLiveDetailFragment.f54718i);
        tvLiveDetailFragment.T0();
    }

    /* access modifiers changed from: private */
    public static final void b1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.A1(tvLiveDetailFragment.f54718i);
        if (tvLiveDetailFragment.f54718i) {
            tvLiveDetailFragment.P0();
        } else {
            tvLiveDetailFragment.O0();
        }
    }

    /* access modifiers changed from: private */
    public static final void c1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.A1(tvLiveDetailFragment.f54718i);
        tvLiveDetailFragment.n1();
    }

    /* access modifiers changed from: private */
    public static final void d1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.A1(tvLiveDetailFragment.f54718i);
        tvLiveDetailFragment.o1();
    }

    /* access modifiers changed from: private */
    public static final void e1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.G1();
    }

    /* access modifiers changed from: private */
    public static final ViewGroup f1(TvLiveDetailFragment tvLiveDetailFragment, FragmentActivity fragmentActivity) {
        if (tvLiveDetailFragment.t1() != null) {
            return (ViewGroup) fragmentActivity.findViewById(16908290);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final void g1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.U0();
    }

    private final void h1() {
        FrameLayout frameLayout;
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null && (frameLayout = c0Var.f61358j) != null) {
            frameLayout.setOnClickListener(new n(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void i1(TvLiveDetailFragment tvLiveDetailFragment, View view) {
        tvLiveDetailFragment.U0();
    }

    private final void initExposureHelper() {
        if (this.f54714e == null) {
            hl.b bVar = new hl.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            bVar.l(2);
            this.f54714e = bVar;
        }
    }

    private final void initPlayer() {
        FrameLayout frameLayout;
        FragmentActivity t12 = t1();
        if (t12 != null) {
            pl.a aVar = new pl.a();
            aVar.b();
            this.f54717h = aVar;
            ORVideoView oRVideoView = new ORVideoView(t12);
            oRVideoView.initCreatePlayer(t12, l0.f2391a.s());
            oRVideoView.setActivityContainerCallback(new a0(this, t12));
            N0(oRVideoView);
            oRVideoView.setOnClickListener(new b0(this));
            this.f54716g = oRVideoView;
            c0 c0Var = (c0) getMViewBinding();
            if (!(c0Var == null || (frameLayout = c0Var.f61358j) == null)) {
                frameLayout.addView(oRVideoView, new ViewGroup.LayoutParams(-1, -1));
            }
            showLoadingView();
            loadData();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit j1(TvLiveDetailFragment tvLiveDetailFragment, TvChannelItem tvChannelItem) {
        HashMap g11;
        if (tvLiveDetailFragment.t1() == null) {
            return Unit.f74408a;
        }
        tvLiveDetailFragment.showContentView();
        if (tvChannelItem == null) {
            uh.b.f35468a.d(com.transsion.home.R$string.home_tv_play_error);
            return Unit.f74408a;
        }
        hj.b logViewConfig = tvLiveDetailFragment.getLogViewConfig();
        if (logViewConfig != null && !logViewConfig.i()) {
            hj.b logViewConfig2 = tvLiveDetailFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
            hj.b logViewConfig3 = tvLiveDetailFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
                String str = (String) g11.put("load_duration", String.valueOf(System.currentTimeMillis() - tvLiveDetailFragment.f54726q));
            }
        }
        tvLiveDetailFragment.f54713d.H1(tvChannelItem.getChannelId());
        tvLiveDetailFragment.p1(tvChannelItem);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k1(TvLiveDetailFragment tvLiveDetailFragment, TvChannelListDataBean tvChannelListDataBean) {
        if (tvChannelListDataBean == null) {
            if (tvLiveDetailFragment.f54713d.h0().r()) {
                tvLiveDetailFragment.f54713d.h0().v();
            }
            return Unit.f74408a;
        }
        List<TvChannelItem> items = tvChannelListDataBean.getItems();
        if (items == null) {
            items = CollectionsKt.l();
        }
        if (tvLiveDetailFragment.S0().i()) {
            tvLiveDetailFragment.f54713d.n1(items);
        } else {
            tvLiveDetailFragment.f54713d.q(items);
        }
        if (tvLiveDetailFragment.f54713d.h0().r()) {
            tvLiveDetailFragment.f54713d.h0().s();
        }
        if (!tvLiveDetailFragment.S0().h()) {
            r6.f.u(tvLiveDetailFragment.f54713d.h0(), false, 1, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void l1(TvLiveDetailFragment tvLiveDetailFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        StreamItem streamItem;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        TvChannelItem tvChannelItem = (TvChannelItem) tvLiveDetailFragment.f54713d.getItem(i11);
        String channelId = tvChannelItem.getChannelId();
        if (channelId == null || channelId.length() == 0) {
            uh.b.f35468a.d(com.transsion.home.R$string.home_tv_play_error);
        } else if (!Intrinsics.c(channelId, tvLiveDetailFragment.f54710a)) {
            HashMap hashMap = new HashMap();
            List<StreamItem> streams = tvChannelItem.getStreams();
            if (streams == null || (streamItem = streams.get(0)) == null || (str = streamItem.getUrl()) == null) {
                str = "";
            }
            hashMap.put("content_id", str);
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11 + 1));
            i.f61672a.q("tv_channel_detail", hashMap, ClickType.CONTENT);
            a.C0299a aVar = lg.a.f27369a;
            aVar.c("TvLiveDetailFragment", "switchChannel channelId=" + channelId, false);
            tvLiveDetailFragment.f54710a = channelId;
            tvLiveDetailFragment.S0().j(channelId);
        }
    }

    private final void loadData() {
        this.f54726q = System.currentTimeMillis();
        String str = this.f54710a;
        if (str != null) {
            S0().j(str);
        }
        String str2 = this.f54711b;
        if (str2 != null) {
            S0().l(str2);
        }
    }

    private final boolean m1() {
        View view = this.f54725p;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    private final void n1() {
        Navigator.x(TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY").K("subject_id", this.f54710a), requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final void o1() {
        Navigator.x(TheRouter.c("/profile/watch_option"), requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final void p1(TvChannelItem tvChannelItem) {
        String str;
        c0 c0Var;
        TextView textView;
        StreamItem streamItem;
        List<StreamItem> streams = tvChannelItem.getStreams();
        if (streams == null || (streamItem = (StreamItem) CollectionsKt.k0(streams)) == null) {
            str = null;
        } else {
            str = streamItem.getUrl();
        }
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            a.C0299a aVar = lg.a.f27369a;
            String channelId = tvChannelItem.getChannelId();
            aVar.x("TvLiveDetailFragment", "playStream: stream url is empty for channel=" + channelId, true);
            uh.b.f35468a.d(com.transsion.home.R$string.home_tv_play_error);
            return;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        aVar2.c("TvLiveDetailFragment", "playStream url=" + str2, false);
        if (this.f54727r) {
            this.f54727r = false;
        } else {
            pl.a aVar3 = this.f54717h;
            if (aVar3 != null) {
                aVar3.a();
            }
        }
        pl.a aVar4 = this.f54717h;
        if (aVar4 != null) {
            aVar4.f(str2);
        }
        this.f54723n = tvChannelItem.getTitle();
        this.f54724o = tvChannelItem;
        Y0();
        F1(true);
        A1(false);
        if (!(!this.f54718i || (c0Var = (c0) getMViewBinding()) == null || (textView = c0Var.f61364p) == null)) {
            textView.setText(this.f54723n);
        }
        ao.e eVar = new ao.e(String.valueOf(str2.hashCode()), str2, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null);
        eVar.r(true);
        eVar.p(true);
        eVar.s(true);
        ORVideoView oRVideoView = this.f54716g;
        if (oRVideoView != null) {
            oRVideoView.setMediaData(eVar);
            oRVideoView.prepare();
            oRVideoView.play();
        }
    }

    private final void q1() {
        pl.a aVar = this.f54717h;
        if (aVar != null) {
            aVar.a();
        }
        this.f54717h = null;
        ORVideoView oRVideoView = this.f54716g;
        if (oRVideoView != null) {
            H1(oRVideoView);
        }
        ORVideoView oRVideoView2 = this.f54716g;
        if (oRVideoView2 != null) {
            oRVideoView2.release();
        }
        this.f54716g = null;
        this.f54722m = false;
        this.f54724o = null;
        this.f54725p = null;
        F1(false);
        this.f54728s.removeCallbacks(this.f54729t);
        this.f54728s.removeCallbacks(this.f54730u);
    }

    private final void r1() {
        ConstraintLayout.b bVar;
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null) {
            ViewGroup.LayoutParams layoutParams = c0Var.f61358j.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) layoutParams;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar.I = "h,16:9";
                bVar.f9206i = -1;
                bVar.f9208j = com.transsion.home.R$id.statusBarPlaceholder;
                bVar.f9212l = -1;
                c0Var.f61358j.setLayoutParams(bVar);
                RecyclerView recyclerView = c0Var.f61360l;
                Intrinsics.g(recyclerView, "rvChannels");
                recyclerView.setVisibility(0);
                View view = c0Var.f61361m;
                Intrinsics.g(view, "statusBarPlaceholder");
                view.setVisibility(0);
                I1();
            }
        }
    }

    private final void s1() {
        if (m.f34545a.e()) {
            TvChannelItem tvChannelItem = this.f54724o;
            if (tvChannelItem != null) {
                p1(tvChannelItem);
                return;
            }
            String str = this.f54710a;
            if (str == null || str.length() == 0) {
                uh.b.f35468a.d(com.transsion.home.R$string.home_tv_play_error);
            } else {
                S0().j(str);
            }
        }
    }

    private final FragmentActivity t1() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    private final void u1() {
        this.f54728s.removeCallbacks(this.f54730u);
        if (this.f54718i && this.f54719j && this.f54722m) {
            this.f54728s.postDelayed(this.f54730u, 3000);
        }
    }

    private final void v1() {
        this.f54728s.removeCallbacks(this.f54729t);
        if (this.f54718i && !this.f54719j && this.f54722m) {
            this.f54728s.postDelayed(this.f54729t, 3000);
        }
    }

    private final void w1() {
        RecyclerView recyclerView;
        initExposureHelper();
        this.f54713d.G1(new z(this));
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null && (recyclerView = c0Var.f61360l) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setItemAnimator((RecyclerView.j) null);
            recyclerView.setAdapter(this.f54713d);
            hl.b bVar = this.f54714e;
            if (bVar != null) {
                recyclerView.removeOnScrollListener(bVar);
                recyclerView.addOnScrollListener(bVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit x1(TvLiveDetailFragment tvLiveDetailFragment, int i11) {
        RecyclerView.m mVar;
        hl.b bVar;
        RecyclerView recyclerView;
        c0 c0Var = (c0) tvLiveDetailFragment.getMViewBinding();
        LinearLayoutManager linearLayoutManager = null;
        if (c0Var == null || (recyclerView = c0Var.f61360l) == null) {
            mVar = null;
        } else {
            mVar = recyclerView.getLayoutManager();
        }
        if (mVar instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) mVar;
        }
        if (!(linearLayoutManager == null || (bVar = tvLiveDetailFragment.f54714e) == null)) {
            bVar.h(linearLayoutManager, i11, true);
        }
        return Unit.f74408a;
    }

    private final void y1() {
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null) {
            RecyclerView recyclerView = c0Var.f61360l;
            Intrinsics.g(recyclerView, "rvChannels");
            ViewCompat.setOnApplyWindowInsetsListener(c0Var.getRoot(), new t(recyclerView, recyclerView.getPaddingBottom()));
            ViewCompat.requestApplyInsets(c0Var.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public static final WindowInsetsCompat z1(RecyclerView recyclerView, int i11, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(windowInsetsCompat, "insets");
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i11 + windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).f21406d);
        return windowInsetsCompat;
    }

    /* renamed from: R0 */
    public c0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        c0 c11 = c0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public View getLoadingView() {
        return LayoutInflater.from(requireContext()).inflate(R$layout.default_tv_live_detail_skeleton_drawing_layout, getFlStateView(), false);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null) {
            c0Var.f61354f.setOnClickListener(new f0(this));
            c0Var.f61355g.setOnClickListener(new o(this));
            c0Var.f61351c.setOnClickListener(new p(this));
            c0Var.f61352d.setOnClickListener(new q(this));
            c0Var.f61362n.setOnClickListener(new r(this));
            this.f54713d.h0().D(new s(this));
            requireActivity().getOnBackPressedDispatcher().i(this, new c(this));
        }
    }

    public void initViewData() {
        View view;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        c0 c0Var = (c0) getMViewBinding();
        if (!(c0Var == null || (view2 = c0Var.f61361m) == null || (layoutParams = view2.getLayoutParams()) == null)) {
            layoutParams.height = com.blankj.utilcode.util.d.c();
        }
        c0 c0Var2 = (c0) getMViewBinding();
        if (!(c0Var2 == null || (view = c0Var2.f61361m) == null)) {
            view.requestLayout();
        }
        w1();
        y1();
        initPlayer();
        h1();
        I1();
    }

    public void initViewModel() {
        S0().e().j(getViewLifecycleOwner(), new e(new c0(this)));
        S0().f().j(getViewLifecycleOwner(), new e(new d0(this)));
        this.f54713d.w1(new e0(this));
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("tv_channel_detail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroyView() {
        if (this.f54718i) {
            P0();
        } else {
            M0(false);
        }
        super.onDestroyView();
        q1();
        hl.b bVar = this.f54714e;
        if (bVar != null) {
            bVar.e();
        }
        this.f54714e = null;
    }

    public void onResume() {
        List<StreamItem> streams;
        StreamItem streamItem;
        String url;
        pl.a aVar;
        super.onResume();
        M0(this.f54718i);
        ORVideoView oRVideoView = this.f54716g;
        if ((oRVideoView == null || !oRVideoView.isComplete()) && !m1()) {
            ORVideoView oRVideoView2 = this.f54716g;
            if (oRVideoView2 != null) {
                oRVideoView2.play();
            }
            TvChannelItem tvChannelItem = this.f54724o;
            if (!(tvChannelItem == null || (streams = tvChannelItem.getStreams()) == null || (streamItem = (StreamItem) CollectionsKt.k0(streams)) == null || (url = streamItem.getUrl()) == null || (aVar = this.f54717h) == null)) {
                aVar.f(url);
            }
        }
        if (this.f54718i) {
            v1();
            u1();
        }
    }

    public void onStop() {
        super.onStop();
        ORVideoView oRVideoView = this.f54716g;
        if (oRVideoView != null) {
            oRVideoView.pause();
        }
        hl.b bVar = this.f54714e;
        if (bVar != null) {
            bVar.e();
        }
        this.f54728s.removeCallbacks(this.f54729t);
        this.f54728s.removeCallbacks(this.f54730u);
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isFinishing()) {
            pl.a aVar = this.f54717h;
            if (aVar != null) {
                aVar.a();
                return;
            }
            return;
        }
        q1();
    }

    public void receiveArguments() {
        String str;
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString(TmcStartParams.KEY_CHANNEL_ID);
        } else {
            str = null;
        }
        this.f54710a = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("countryCode");
        }
        this.f54711b = str2;
    }

    public void retryLoadData() {
        loadData();
    }
}
