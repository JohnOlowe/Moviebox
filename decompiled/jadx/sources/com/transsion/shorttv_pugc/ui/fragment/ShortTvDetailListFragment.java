package com.transsion.shorttv_pugc.ui.fragment;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.cloud.tmc.miniapp.utils.toast.ToastStrategy;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import com.transsion.shorttv_pugc.base.util.DeviceKeyMonitor;
import com.transsion.shorttv_pugc.base.widget.DefaultView;
import com.transsion.shorttv_pugc.base.widget.toast.core.h;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog;
import com.transsion.shorttv_pugc.ui.widget.ShortTvLoadMoreView;
import com.transsion.shorttv_pugc.ui.widget.a;
import com.transsion.shorttv_pugc.ui.widget.u;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import ms.c0;
import st.j;

@SourceDebugExtension
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002¢\u0001\u0018\u0000 f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002µ\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0005J\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0005J\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u0005J\u001f\u00103\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005J\u0015\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0014¢\u0006\u0004\b9\u0010\u0017J\r\u0010:\u001a\u00020\u0006¢\u0006\u0004\b:\u0010\u0005J\r\u0010;\u001a\u00020\u0006¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0005J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020'H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\r\u0010C\u001a\u00020\u0006¢\u0006\u0004\bC\u0010\u0005J\u0019\u0010F\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010I\u001a\u00020\u00062\b\u0010H\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bI\u0010JJ!\u0010M\u001a\u00020\u00062\u0006\u0010L\u001a\u00020K2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bO\u0010GJ\u000f\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010\u0005J\u000f\u0010Q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010\u0005J\u0011\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020$¢\u0006\u0004\bU\u0010&J\u0019\u0010V\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bV\u0010GJ\u0019\u0010W\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bW\u0010GJ\u0017\u0010Y\u001a\u00020\u00062\u0006\u0010X\u001a\u00020'H\u0016¢\u0006\u0004\bY\u0010@J\u000f\u0010Z\u001a\u00020\u0006H\u0016¢\u0006\u0004\bZ\u0010\u0005J\u0017\u0010\\\u001a\u00020\u00062\u0006\u0010[\u001a\u00020'H\u0016¢\u0006\u0004\b\\\u0010@R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010c\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010iR\u0018\u0010p\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010iR\u0018\u0010r\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010iR\u0016\u0010t\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010iR\u0016\u0010v\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010bR\u001b\u0010|\u001a\u00020w8BX\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0019\u0010\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0016\u0010\u0001\u001a\u00020$8\u0002XD¢\u0006\u0007\n\u0005\b\u0001\u0010iR\u0018\u0010\u0001\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010iR\u0019\u0010\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R&\u0010\u0001\u001a\u00020'8\u0000@\u0000X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010b\u001a\u0005\b\u0001\u0010)\"\u0005\b\u0001\u0010@R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010¡\u0001\u001a\u00020d8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010fR\u0018\u0010¥\u0001\u001a\u00030¢\u00018\u0002X\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R(\u0010«\u0001\u001a\u00020d8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b¦\u0001\u0010f\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010­\u0001R\u0018\u0010±\u0001\u001a\u00030®\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010´\u0001\u001a\u00030²\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010³\u0001¨\u0006¶\u0001"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment;", "Lcom/transsion/shorttv_pugc/base/fragment/PageStatusFragment;", "Lms/c0;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "", "initView", "E0", "initAdapter", "showEmpty", "Landroid/content/Context;", "context", "Landroid/view/View;", "getEmptyView", "(Landroid/content/Context;)Landroid/view/View;", "loadData", "J0", "M0", "v0", "", "toPosition", "scrollToPosition", "(I)V", "C0", "R0", "Lot/d;", "x0", "()Lot/d;", "Q0", "K0", "S0", "Landroid/view/LayoutInflater;", "inflater", "y0", "(Landroid/view/LayoutInflater;)Lms/c0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViewData", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "initViewModel", "initListener", "retryLoadData", "ep", "N0", "hideLoading", "startLoading", "onResume", "onPause", "hidden", "onHiddenChanged", "(Z)V", "logPause", "logResume", "L0", "Lao/e;", "mediaSource", "onCompletion", "(Lao/e;)V", "uuid", "onMediaItemTransition", "(Ljava/lang/String;)V", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onPrepare", "onDestroyView", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "getPageName", "onVideoPause", "onVideoStart", "videoPlaying", "T0", "onStop", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "Lcom/transsion/shorttv_pugc/ui/dialog/ShortTvEpisodeListDialog;", "i", "Lcom/transsion/shorttv_pugc/ui/dialog/ShortTvEpisodeListDialog;", "shortListDialog", "j", "Z", "isNewPlayer", "", "k", "J", "lastShowNetWorkErrToastTime", "l", "Ljava/lang/String;", "ugcVideoId", "m", "subjectId", "n", "collectionId", "o", "fromOptId", "p", "ops", "q", "mItemType", "r", "ugcWithoutHistory", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "s", "Lkotlin/Lazy;", "z0", "()Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "viewModel", "Lcom/transsion/shorttv_pugc/base/pager/PagerLayoutManager;", "t", "Lcom/transsion/shorttv_pugc/base/pager/PagerLayoutManager;", "mPagerLayoutManager", "Lcom/transsion/shorttv_pugc/ui/widget/u;", "u", "Lcom/transsion/shorttv_pugc/ui/widget/u;", "mPagerChangeControl", "Lcom/transsion/shorttv_pugc/ui/adapter/e;", "v", "Lcom/transsion/shorttv_pugc/ui/adapter/e;", "mAdapter", "Llo/f;", "w", "Llo/f;", "mOrPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "x", "Lcom/transsion/player/ui/ORPlayerView;", "mOrPlayerView", "y", "loggerTag", "z", "lastPageFrom", "A", "I", "lastEp", "B", "isClickPause$shortTvLib_release", "P0", "isClickPause", "Lcom/transsion/shorttv_pugc/base/util/DeviceKeyMonitor;", "C", "Lcom/transsion/shorttv_pugc/base/util/DeviceKeyMonitor;", "deviceKeyMonitor", "D", "pageStartTime", "com/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment$d", "E", "Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment$d;", "loadingHandler", "F", "getResumeTimeStamp", "()J", "setResumeTimeStamp", "(J)V", "resumeTimeStamp", "G", "Lcom/transsion/player/orplayer/PlayError;", "Lst/j;", "H", "Lst/j;", "downloadListener", "Lbt/b;", "Lbt/b;", "exposureHelper", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvDetailListFragment extends PageStatusFragment<c0> implements com.transsion.player.orplayer.f {
    public static final a J = new a((DefaultConstructorMarker) null);
    private int A;
    private boolean B;
    private DeviceKeyMonitor C;
    private long D = System.currentTimeMillis();
    private final d E;
    private long F;
    private PlayError G;
    private final j H;
    private final bt.b I;

    /* renamed from: i  reason: collision with root package name */
    private ShortTvEpisodeListDialog f66366i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f66367j = true;

    /* renamed from: k  reason: collision with root package name */
    private long f66368k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public String f66369l;

    /* renamed from: m  reason: collision with root package name */
    private String f66370m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public String f66371n;

    /* renamed from: o  reason: collision with root package name */
    private String f66372o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public String f66373p;

    /* renamed from: q  reason: collision with root package name */
    private String f66374q = "";

    /* renamed from: r  reason: collision with root package name */
    private boolean f66375r;

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f66376s = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShortTvDetailListFragment$special$$inlined$activityViewModels$default$1(this), new ShortTvDetailListFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: t  reason: collision with root package name */
    private PagerLayoutManager f66377t;

    /* renamed from: u  reason: collision with root package name */
    private u f66378u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public com.transsion.shorttv_pugc.ui.adapter.e f66379v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public lo.f f66380w;

    /* renamed from: x  reason: collision with root package name */
    private ORPlayerView f66381x;

    /* renamed from: y  reason: collision with root package name */
    private final String f66382y = "ShortTvListFragment";

    /* renamed from: z  reason: collision with root package name */
    private String f66383z = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements bt.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvDetailListFragment f66384a;

        b(ShortTvDetailListFragment shortTvDetailListFragment) {
            this.f66384a = shortTvDetailListFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            com.transsion.shorttv_pugc.ui.adapter.e p02 = this.f66384a.f66379v;
            if (p02 != null && (data = p02.getData()) != null) {
                ShortTvDetailListFragment shortTvDetailListFragment = this.f66384a;
                if (data.size() >= i11) {
                    ut.a aVar = ut.a.f77326a;
                    ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.l0(data, i11);
                    String r02 = shortTvDetailListFragment.f66373p;
                    if (r02 == null) {
                        r02 = "";
                    }
                    aVar.d(j11, uGCVideo, "", r02);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends DiffUtil.e {
        c() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(ShorttvModel.UGCVideo uGCVideo, ShorttvModel.UGCVideo uGCVideo2) {
            Intrinsics.h(uGCVideo, "oldItem");
            Intrinsics.h(uGCVideo2, "newItem");
            if (uGCVideo.getEp() == uGCVideo2.getEp()) {
                return true;
            }
            return false;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(ShorttvModel.UGCVideo uGCVideo, ShorttvModel.UGCVideo uGCVideo2) {
            Intrinsics.h(uGCVideo, "oldItem");
            Intrinsics.h(uGCVideo2, "newItem");
            if (uGCVideo.getEp() == uGCVideo2.getEp()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: source */
    public static final class d extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final int f66385a = 1;

        /* renamed from: b  reason: collision with root package name */
        private final long f66386b = 300;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ShortTvDetailListFragment f66387c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(ShortTvDetailListFragment shortTvDetailListFragment, Looper looper) {
            super(looper);
            this.f66387c = shortTvDetailListFragment;
        }

        public final long a() {
            return this.f66386b;
        }

        public final int b() {
            return this.f66385a;
        }

        public void handleMessage(Message message) {
            c0 c0Var;
            ProgressBar progressBar;
            Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
            super.handleMessage(message);
            if (message.what == this.f66385a && (c0Var = (c0) this.f66387c.getMViewBinding()) != null && (progressBar = c0Var.f75729b) != null) {
                ct.b.d(progressBar);
            }
        }
    }

    /* compiled from: source */
    public static final class e implements DeviceKeyMonitor.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvDetailListFragment f66389a;

        e(ShortTvDetailListFragment shortTvDetailListFragment) {
            this.f66389a = shortTvDetailListFragment;
        }

        public void onHomeClick() {
            this.f66389a.R0();
        }

        public void onRecentClick() {
            this.f66389a.R0();
        }
    }

    /* compiled from: source */
    static final class f implements androidx.lifecycle.c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66390a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66390a = function1;
        }

        public final Function a() {
            return this.f66390a;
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
            this.f66390a.invoke(obj);
        }
    }

    public ShortTvDetailListFragment() {
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        this.E = new d(this, myLooper);
        this.H = new ShortTvDetailListFragment$downloadListener$1(this);
        this.I = new bt.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void A0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.loadData();
    }

    /* access modifiers changed from: private */
    public static final void B0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.J0();
    }

    private final void C0() {
        FrameLayout b11;
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null && (b11 = c0Var.getRoot()) != null) {
            b11.post(new a0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(ShortTvDetailListFragment shortTvDetailListFragment) {
        st.e N;
        FragmentActivity activity = shortTvDetailListFragment.getActivity();
        if (activity != null && (N = shortTvDetailListFragment.z0().N()) != null) {
            String str = shortTvDetailListFragment.f66369l;
            if (str == null) {
                str = "";
            }
            N.b(activity, str, shortTvDetailListFragment.getPageName(), shortTvDetailListFragment.f66373p);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1 */
    /* JADX WARNING: type inference failed for: r1v2, types: [lo.f] */
    /* JADX WARNING: type inference failed for: r1v3 */
    /* JADX WARNING: type inference failed for: r1v4, types: [android.view.SurfaceView] */
    /* JADX WARNING: type inference failed for: r1v6, types: [android.view.SurfaceView] */
    /* JADX WARNING: type inference failed for: r1v8 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void E0() {
        /*
            r10 = this;
            com.transsion.player.ui.ORPlayerView r0 = new com.transsion.player.ui.ORPlayerView
            androidx.fragment.app.FragmentActivity r1 = r10.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            com.transsion.player.config.RenderType r2 = com.transsion.player.config.RenderType.SURFACE_VIEW
            r0.<init>(r1, r2)
            r10.f66381x = r0
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r0 = r10.z0()
            st.e r0 = r0.N()
            r1 = 0
            if (r0 == 0) goto L_0x0024
            java.lang.String r2 = r10.f66369l
            com.transsion.player.orplayer.g r0 = r0.d(r2)
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            r2 = 1
            if (r0 != 0) goto L_0x002a
            r3 = r2
            goto L_0x002b
        L_0x002a:
            r3 = 0
        L_0x002b:
            r10.f66367j = r3
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r5 = r10.f66382y
            java.lang.String r6 = r10.f66369l
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "initOrPlayer isNewPlayer:"
            r7.append(r8)
            r7.append(r3)
            java.lang.String r3 = ", mSubjectId:"
            r7.append(r3)
            r7.append(r6)
            java.lang.String r3 = "}"
            r7.append(r3)
            java.lang.String r6 = r7.toString()
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L_0x006f
            boolean r2 = r0 instanceof lo.e
            if (r2 == 0) goto L_0x0060
            lo.e r0 = (lo.e) r0
            goto L_0x0061
        L_0x0060:
            r0 = r1
        L_0x0061:
            if (r0 == 0) goto L_0x0080
            com.transsion.player.ui.ORPlayerView r2 = r10.f66381x
            if (r2 == 0) goto L_0x006b
            android.view.SurfaceView r1 = r2.getSurface()
        L_0x006b:
            r0.setSurfaceView(r1)
            goto L_0x007f
        L_0x006f:
            lo.e r0 = new lo.e
            r0.<init>(r1, r2, r1)
            com.transsion.player.ui.ORPlayerView r2 = r10.f66381x
            if (r2 == 0) goto L_0x007c
            android.view.SurfaceView r1 = r2.getSurface()
        L_0x007c:
            r0.setSurfaceView(r1)
        L_0x007f:
            r1 = r0
        L_0x0080:
            r10.f66380w = r1
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r0 = r10.z0()
            st.e r0 = r0.N()
            if (r0 == 0) goto L_0x008f
            r0.c()
        L_0x008f:
            lo.f r0 = r10.f66380w
            if (r0 == 0) goto L_0x0096
            r0.addPlayerListener(r10)
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment.E0():void");
    }

    /* access modifiers changed from: private */
    public static final void F0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.K0();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00f6, code lost:
        if (r2 == null) goto L_0x00f8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit G0(com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment r9, com.transsion.shorttv_pugc.ShorttvModel.UGCVideo r10) {
        /*
            hj.b r0 = r9.getLogViewConfig()
            if (r0 == 0) goto L_0x001a
            java.util.HashMap r0 = r0.g()
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r9.D
            long r1 = r1 - r3
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "load_duration"
            r0.put(r2, r1)
        L_0x001a:
            if (r10 == 0) goto L_0x00f8
            hj.b r0 = r9.getLogViewConfig()
            r1 = 1
            if (r0 == 0) goto L_0x0026
            r0.k(r1)
        L_0x0026:
            java.lang.String r0 = r9.f66371n
            r2 = 0
            if (r0 == 0) goto L_0x005b
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0032
            goto L_0x005b
        L_0x0032:
            int r0 = r10.getEp()
            int r0 = r0 + -2
            int r5 = java.lang.Math.max(r1, r0)
            int r6 = r5 + 10
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r0 = r9.z0()
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection r1 = r10.getBelongToCollection()
            if (r1 == 0) goto L_0x004d
            java.lang.String r1 = r1.getCollectionId()
            goto L_0x004e
        L_0x004d:
            r1 = r2
        L_0x004e:
            r0.e0(r1)
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r3 = r9.z0()
            r7 = 1
            r8 = 0
            r4 = 0
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel.a0(r3, r4, r5, r6, r7, r8)
        L_0x005b:
            hj.b r0 = r9.getLogViewConfig()
            if (r0 == 0) goto L_0x007a
            java.util.HashMap r0 = r0.g()
            java.lang.String r1 = r9.f66371n
            if (r1 != 0) goto L_0x0075
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection r1 = r10.getBelongToCollection()
            if (r1 == 0) goto L_0x0074
            java.lang.String r1 = r1.getCollectionId()
            goto L_0x0075
        L_0x0074:
            r1 = r2
        L_0x0075:
            java.lang.String r3 = "belong_to_collection_id"
            r0.put(r3, r1)
        L_0x007a:
            hj.b r0 = r9.getLogViewConfig()
            if (r0 == 0) goto L_0x008d
            java.util.HashMap r0 = r0.g()
            java.lang.String r1 = "refer_subject_id"
            java.lang.String r3 = r10.getSubjectId()
            r0.put(r1, r3)
        L_0x008d:
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r0 = r9.z0()
            java.util.List r0 = r0.p()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00a1
            r9.showEmpty()
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x00a1:
            com.transsion.shorttv_pugc.ui.adapter.e r0 = r9.f66379v
            if (r0 == 0) goto L_0x00b2
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r1 = r9.z0()
            java.util.List r1 = r1.p()
            java.util.Collection r1 = (java.util.Collection) r1
            r0.n1(r1)
        L_0x00b2:
            com.transsion.shorttv_pugc.ui.adapter.e r0 = r9.f66379v
            if (r0 == 0) goto L_0x00b9
            r0.notifyDataSetChanged()
        L_0x00b9:
            r9.hideLoading()
            ao.e r10 = com.transsion.shorttv_pugc.a.a(r10)
            if (r10 == 0) goto L_0x00f6
            java.lang.String r0 = r10.e()
            if (r0 == 0) goto L_0x00f6
            lo.f r1 = r9.f66380w
            if (r1 == 0) goto L_0x00cf
            r1.addDataSource(r10)
        L_0x00cf:
            lo.f r10 = r9.f66380w
            if (r10 == 0) goto L_0x00d6
            r10.prepare()
        L_0x00d6:
            lo.f r10 = r9.f66380w
            if (r10 == 0) goto L_0x00f6
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r1 = r9.z0()
            androidx.lifecycle.LiveData r1 = r1.D()
            java.lang.Object r1 = r1.f()
            com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean r1 = (com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean) r1
            if (r1 == 0) goto L_0x00ef
            long r1 = r1.getProgress()
            goto L_0x00f1
        L_0x00ef:
            r1 = 0
        L_0x00f1:
            r10.seekTo(r0, r1)
            kotlin.Unit r2 = kotlin.Unit.f74408a
        L_0x00f6:
            if (r2 != 0) goto L_0x0105
        L_0x00f8:
            hj.b r10 = r9.getLogViewConfig()
            if (r10 == 0) goto L_0x0102
            r0 = 0
            r10.k(r0)
        L_0x0102:
            r9.showEmpty()
        L_0x0105:
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment.G0(com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment, com.transsion.shorttv_pugc.ShorttvModel$UGCVideo):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit H0(ShortTvDetailListFragment shortTvDetailListFragment, Pair pair) {
        com.transsion.shorttv_pugc.ui.adapter.e eVar;
        List<Object> data;
        List<ShorttvModel.UGCVideo> e11;
        lo.f fVar;
        shortTvDetailListFragment.hideLoading();
        List<ShorttvModel.UGCVideo> list = (List) pair.getSecond();
        if (list != null) {
            for (ShorttvModel.UGCVideo a11 : list) {
                ao.e a12 = com.transsion.shorttv_pugc.a.a(a11);
                if (!(a12 == null || a12.e() == null || (fVar = shortTvDetailListFragment.f66380w) == null)) {
                    fVar.addDataSource(a12);
                }
            }
        }
        List list2 = (List) pair.getSecond();
        if (!(list2 == null || list2.isEmpty() || (eVar = shortTvDetailListFragment.f66379v) == null || (data = eVar.getData()) == null || (e11 = ShortTvExtKt.e(data, list2)) == null)) {
            for (ShorttvModel.UGCVideo uGCVideo : e11) {
                com.transsion.shorttv_pugc.ui.adapter.e eVar2 = shortTvDetailListFragment.f66379v;
                if (eVar2 != null) {
                    eVar2.notifyItemChanged(ShortTvExtKt.d(uGCVideo.getEp()));
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit I0(ShortTvDetailListFragment shortTvDetailListFragment, Integer num) {
        Intrinsics.e(num);
        shortTvDetailListFragment.N0(num.intValue());
        if (shortTvDetailListFragment.A != 0) {
            if (num.intValue() >= shortTvDetailListFragment.A) {
                int G2 = shortTvDetailListFragment.z0().G();
                if (num.intValue() + 3 >= G2) {
                    ShortTvViewModel.a0(shortTvDetailListFragment.z0(), (String) null, G2, G2 + 5, 1, (Object) null);
                }
            } else {
                int F2 = shortTvDetailListFragment.z0().F();
                if (F2 > 1) {
                    ShortTvViewModel.a0(shortTvDetailListFragment.z0(), (String) null, F2 - 6, F2 - 1, 1, (Object) null);
                }
            }
        }
        shortTvDetailListFragment.A = num.intValue();
        return Unit.f74408a;
    }

    private final void J0() {
        int i11;
        String r11 = z0().r();
        if (r11 != null) {
            ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.k0(z0().z());
            if (uGCVideo != null) {
                i11 = uGCVideo.getEp();
            } else {
                Integer num = (Integer) z0().s().f();
                if (num != null) {
                    i11 = num.intValue();
                } else {
                    i11 = 1;
                }
            }
            z0().Z(r11, Math.max(i11 - 10, 1), i11);
        }
    }

    private final void M0() {
        long j11;
        u uVar = this.f66378u;
        long j12 = 0;
        if (uVar != null) {
            j11 = uVar.h();
        } else {
            j11 = 0;
        }
        ShorttvModel.UGCVideo t11 = z0().t();
        if (t11 != null) {
            lo.f fVar = this.f66380w;
            if (fVar != null) {
                j12 = fVar.getDuration();
            }
            t11.setDurationMillis(j12);
            z0().b0(t11, j11);
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(ShortTvDetailListFragment shortTvDetailListFragment, int i11) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        PagerLayoutManager pagerLayoutManager = shortTvDetailListFragment.f66377t;
        if (pagerLayoutManager != null) {
            View T = pagerLayoutManager.T();
            String str = shortTvDetailListFragment.f66382y;
            Log.e(str, "post   itemView:" + T);
            if (T == null) {
                int childCount = pagerLayoutManager.getChildCount();
                int i12 = 0;
                while (i12 < childCount) {
                    View childAt = pagerLayoutManager.getChildAt(i12);
                    if (childAt == null || pagerLayoutManager.getPosition(childAt) != i11) {
                        i12++;
                    } else {
                        u uVar = shortTvDetailListFragment.f66378u;
                        if (uVar != null) {
                            uVar.d(i11, true, childAt);
                        }
                        c0 c0Var = (c0) shortTvDetailListFragment.getMViewBinding();
                        if (!(c0Var == null || (recyclerView2 = c0Var.f75730c) == null)) {
                            recyclerView2.requestLayout();
                        }
                        Log.e(shortTvDetailListFragment.f66382y, "post   itemView: 11111");
                        return;
                    }
                }
                return;
            }
            Log.e(shortTvDetailListFragment.f66382y, "post   itemView: 22222");
            u uVar2 = shortTvDetailListFragment.f66378u;
            if (uVar2 != null) {
                uVar2.d(i11, true, T);
            }
            c0 c0Var2 = (c0) shortTvDetailListFragment.getMViewBinding();
            if (c0Var2 != null && (recyclerView = c0Var2.f75730c) != null) {
                recyclerView.requestLayout();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void R0() {
        ot.d x02;
        st.e N;
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
            if (this.B) {
                lg.a.f27369a.c("video_float", "shottv 视频暂停，无需触发画中画", true);
            } else if (this.f66380w != null && this.f66381x != null && (x02 = x0()) != null && (N = z0().N()) != null) {
                N.h(activity, x02);
            }
        }
    }

    private final View getEmptyView(Context context) {
        DefaultView defaultView = new DefaultView(context, DefaultView.ModelStyle.MODEL_STYLE_NIGHT);
        defaultView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        defaultView.setGravity(17);
        defaultView.setDefaultImageViewVisibility(0);
        defaultView.setDefaultImage(R$mipmap.short_tv_ic_no_content);
        String string = context.getString(R$string.short_tv_no_content);
        Intrinsics.g(string, "getString(...)");
        defaultView.setDescText(string);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_IMAGE_DESC_BTN);
        defaultView.setBtnVisibility(0);
        String string2 = context.getString(R$string.short_tv_Retry);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setBtnText(string2);
        defaultView.setBtnClickListener(new x(this, defaultView));
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final void initAdapter() {
        com.transsion.shorttv_pugc.ui.adapter.e eVar = new com.transsion.shorttv_pugc.ui.adapter.e(new ArrayList(), this, false, this.f66369l, this.f66374q, false, 32, (DefaultConstructorMarker) null);
        eVar.h0().C(new ShortTvLoadMoreView());
        eVar.h0().z(false);
        eVar.h0().y(false);
        eVar.h0().D(new y(this));
        eVar.o0().d(true);
        eVar.o0().c(2);
        eVar.o0().b(new z(this));
        eVar.R0(new c());
        this.f66379v = eVar;
    }

    private final void initView() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        initAdapter();
        E0();
        C0();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        this.f66377t = new PagerLayoutManager(requireActivity);
        u uVar = new u(this, this.f66379v, this.f66380w, this.f66381x, this.f66377t);
        this.f66378u = uVar;
        PagerLayoutManager pagerLayoutManager = this.f66377t;
        if (pagerLayoutManager != null) {
            pagerLayoutManager.X(uVar);
        }
        c0 c0Var = (c0) getMViewBinding();
        if (!(c0Var == null || (recyclerView4 = c0Var.f75730c) == null)) {
            recyclerView4.setLayoutManager(this.f66377t);
        }
        c0 c0Var2 = (c0) getMViewBinding();
        if (!(c0Var2 == null || (recyclerView3 = c0Var2.f75730c) == null)) {
            recyclerView3.setAdapter(this.f66379v);
        }
        c0 c0Var3 = (c0) getMViewBinding();
        if (!(c0Var3 == null || (recyclerView2 = c0Var3.f75730c) == null)) {
            recyclerView2.addOnScrollListener(this.I);
        }
        c0 c0Var4 = (c0) getMViewBinding();
        if (!(c0Var4 == null || (recyclerView = c0Var4.f75730c) == null)) {
            recyclerView.post(new t(this));
        }
        com.transsion.shorttv_pugc.utils.e a11 = com.transsion.shorttv_pugc.utils.e.f66649c.a();
        FragmentActivity requireActivity2 = requireActivity();
        Intrinsics.g(requireActivity2, "requireActivity(...)");
        a11.e(requireActivity2);
    }

    private final void loadData() {
        int i11;
        if (z0().A().f() == null) {
            z0().Y(this.f66369l, this.f66370m, this.f66371n);
            String str = this.f66371n;
            if (str != null && str.length() != 0) {
                t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvDetailListFragment$loadData$1(this, (Continuation<? super ShortTvDetailListFragment$loadData$1>) null), 3, (Object) null);
                return;
            }
            return;
        }
        String r11 = z0().r();
        if (r11 != null) {
            Integer num = (Integer) z0().s().f();
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 1;
            }
            int max = Math.max(1, i11);
            z0().Z(r11, max, max + 10);
        }
    }

    private final void scrollToPosition(int i11) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.f66367j = true;
        c0 c0Var = (c0) getMViewBinding();
        if (!(c0Var == null || (recyclerView2 = c0Var.f75730c) == null)) {
            recyclerView2.scrollToPosition(i11);
        }
        c0 c0Var2 = (c0) getMViewBinding();
        if (c0Var2 != null && (recyclerView = c0Var2.f75730c) != null) {
            recyclerView.post(new b0(this, i11));
        }
    }

    private final void showEmpty() {
        com.transsion.shorttv_pugc.ui.adapter.e eVar;
        List<Object> data;
        hideLoading();
        com.transsion.shorttv_pugc.ui.adapter.e eVar2 = this.f66379v;
        if (eVar2 == null || (data = eVar2.getData()) == null || !(!data.isEmpty())) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View emptyView = getEmptyView(requireContext);
            if (emptyView != null && (eVar = this.f66379v) != null) {
                eVar.Y0(emptyView);
            }
        }
    }

    private final void v0() {
        Integer num = (Integer) z0().s().f();
        if (num != null) {
            int intValue = num.intValue();
            int i11 = intValue + 1;
            com.transsion.shorttv_pugc.ui.adapter.e eVar = this.f66379v;
            ShorttvModel.UGCVideo uGCVideo = null;
            if (eVar != null) {
                uGCVideo = com.transsion.shorttv_pugc.ui.adapter.e.R1(eVar, i11, false, 2, (Object) null);
            }
            if (uGCVideo != null) {
                z0().c0(i11);
                a.C0299a aVar = lg.a.f27369a;
                String str = this.f66382y;
                a.C0299a.f(aVar, str, "autoPlayNext  currentEp:" + intValue + "  nextEp:" + i11, false, 4, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(ShortTvDetailListFragment shortTvDetailListFragment, DefaultView defaultView, View view) {
        shortTvDetailListFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final ot.d x0() {
        String str;
        int i11;
        Integer num = (Integer) z0().s().f();
        String str2 = null;
        if (num != null) {
            int intValue = num.intValue();
            List<ShorttvModel.UGCVideo> p11 = z0().p();
            if (!(this.f66380w == null || this.f66381x == null)) {
                ArrayList arrayList = new ArrayList();
                ShorttvModel.UGCVideo uGCVideo = null;
                for (ShorttvModel.UGCVideo uGCVideo2 : p11) {
                    if (uGCVideo2.getEp() == intValue) {
                        uGCVideo = uGCVideo2;
                    }
                    arrayList.add(uGCVideo2);
                }
                ORPlayerView oRPlayerView = this.f66381x;
                Intrinsics.e(oRPlayerView);
                lo.f fVar = this.f66380w;
                Intrinsics.e(fVar);
                if (uGCVideo == null || (str = uGCVideo.getUgcVideoId()) == null) {
                    str = "";
                }
                String str3 = str;
                if (uGCVideo != null) {
                    i11 = uGCVideo.getEp();
                } else {
                    i11 = 1;
                }
                int i12 = i11;
                String pageName = getPageName();
                if (uGCVideo != null) {
                    str2 = uGCVideo.getOps();
                }
                return new ot.d(oRPlayerView, fVar, str3, i12, pageName, str2, this.f66383z, arrayList, uGCVideo);
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final ShortTvViewModel z0() {
        return (ShortTvViewModel) this.f66376s.getValue();
    }

    public final void K0() {
        if (this.f66366i == null) {
            ShortTvEpisodeListDialog shortTvEpisodeListDialog = new ShortTvEpisodeListDialog(this.f66373p);
            this.f66366i = shortTvEpisodeListDialog;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            shortTvEpisodeListDialog.show(childFragmentManager, "preload");
            ShortTvEpisodeListDialog shortTvEpisodeListDialog2 = this.f66366i;
            if (shortTvEpisodeListDialog2 != null) {
                shortTvEpisodeListDialog2.dismissAllowingStateLoss();
            }
        }
    }

    public final void L0() {
        st.e N = z0().N();
        if (N != null && N.f(this.f66380w)) {
            st.e N2 = z0().N();
            if (N2 == null || !N2.e(this.f66380w)) {
                lo.f fVar = this.f66380w;
                if (fVar != null) {
                    fVar.stop();
                }
                lo.f fVar2 = this.f66380w;
                if (fVar2 != null) {
                    fVar2.release();
                }
            } else {
                lg.a.f27369a.c(this.f66382y, " 播放器在缓存中，这里不能release", true);
                return;
            }
        }
        a.C0299a.f(lg.a.f27369a, this.f66382y, "onDestroy  removePlayerListener", false, 4, (Object) null);
        lo.f fVar3 = this.f66380w;
        if (fVar3 != null) {
            fVar3.removePlayerListener(this);
        }
        st.c L = z0().L();
        if (L != null) {
            L.c();
        }
        DeviceKeyMonitor deviceKeyMonitor = this.C;
        if (deviceKeyMonitor != null) {
            deviceKeyMonitor.b();
        }
    }

    public final void N0(int i11) {
        u uVar = this.f66378u;
        if (uVar != null) {
            int g11 = uVar.g();
            Integer num = null;
            if (g11 == ShortTvExtKt.d(i11)) {
                a.C0299a aVar = lg.a.f27369a;
                String str = this.f66382y;
                u uVar2 = this.f66378u;
                if (uVar2 != null) {
                    num = Integer.valueOf(uVar2.g());
                }
                a.C0299a.f(aVar, str, "scrollToEpisode current:" + num + " == " + i11, false, 4, (Object) null);
            } else if (i11 < 0 || i11 > z0().p().size()) {
                a.C0299a aVar2 = lg.a.f27369a;
                String str2 = this.f66382y;
                u uVar3 = this.f66378u;
                if (uVar3 != null) {
                    num = Integer.valueOf(uVar3.g());
                }
                a.C0299a.f(aVar2, str2, "scrollToEpisode current:" + num + " over bounds", false, 4, (Object) null);
            } else if (g11 < z0().p().size()) {
                u uVar4 = this.f66378u;
                if (uVar4 != null) {
                    uVar4.k(true);
                }
                scrollToPosition(ShortTvExtKt.d(i11));
            }
        }
    }

    public final void P0(boolean z10) {
        this.B = z10;
    }

    public final void Q0() {
        if (this.f66366i == null) {
            this.f66366i = new ShortTvEpisodeListDialog(this.f66373p);
        }
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.f66366i;
        if (shortTvEpisodeListDialog != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            shortTvEpisodeListDialog.show(childFragmentManager, "immComment");
        }
    }

    public final void S0() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f66368k > ToastStrategy.LONG_DURATION_TIMEOUT) {
            this.f66368k = currentTimeMillis;
            h.f66177a.h(R$string.short_tv_no_network_toast);
        }
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [kotlin.Unit] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void T0(boolean r6) {
        /*
            r5 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0029 }
            androidx.fragment.app.FragmentActivity r0 = r5.getActivity()     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x003d
            boolean r1 = r0.isDestroyed()     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x003d
            boolean r1 = r0.isFinishing()     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x0015
            goto L_0x003d
        L_0x0015:
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r1 = r5.z0()     // Catch:{ all -> 0x0029 }
            st.e r1 = r1.N()     // Catch:{ all -> 0x0029 }
            r2 = 0
            if (r1 == 0) goto L_0x0039
            com.transsion.player.ui.ORPlayerView r3 = r5.f66381x     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x002b
            android.view.ViewParent r3 = r3.getParent()     // Catch:{ all -> 0x0029 }
            goto L_0x002c
        L_0x0029:
            r6 = move-exception
            goto L_0x003e
        L_0x002b:
            r3 = r2
        L_0x002c:
            boolean r4 = r3 instanceof android.view.ViewGroup     // Catch:{ all -> 0x0029 }
            if (r4 == 0) goto L_0x0033
            r2 = r3
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ all -> 0x0029 }
        L_0x0033:
            r3 = 1
            r1.a(r0, r3, r6, r2)     // Catch:{ all -> 0x0029 }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
        L_0x0039:
            kotlin.Result.m1constructorimpl(r2)     // Catch:{ all -> 0x0029 }
            goto L_0x0047
        L_0x003d:
            return
        L_0x003e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            kotlin.Result.m1constructorimpl(r6)
        L_0x0047:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment.T0(boolean):void");
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final String getPageName() {
        return "/ugc_shorts/detail";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void hideLoading() {
        ProgressBar progressBar;
        c0 c0Var = (c0) getMViewBinding();
        if (!(c0Var == null || (progressBar = c0Var.f75729b) == null)) {
            ct.b.b(progressBar);
        }
        d dVar = this.E;
        dVar.removeMessages(dVar.b());
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initViewData() {
        initView();
        startLoading();
        loadData();
    }

    public void initViewModel() {
        z0().A().j(getViewLifecycleOwner(), new f(new u(this)));
        z0().u().j(getViewLifecycleOwner(), new f(new v(this)));
        z0().s().j(this, new f(new w(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void logPause() {
        super.logPause();
        if (this.F != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.F;
            st.d M = z0().M();
            if (M != null) {
                M.a(getPageName(), Long.valueOf(elapsedRealtime), getContext());
            }
        }
    }

    public void logResume() {
        super.logResume();
        this.F = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/ugc_shorts/detail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(ao.e eVar) {
        f.a.e(this, eVar);
        v0();
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        lo.f fVar;
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        super.onConnected(network, networkCapabilities);
        Log.e(this.f66382y, "onConnected");
        String r11 = z0().r();
        if (r11 == null || r11.length() == 0) {
            loadData();
        }
        u uVar = this.f66378u;
        if (uVar != null) {
            uVar.i();
        }
        if (this.G != null && (fVar = this.f66380w) != null) {
            fVar.prepare();
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z10;
        HashMap g11;
        super.onCreate(bundle);
        this.f66383z = i.f61672a.i();
        Bundle arguments = getArguments();
        String str5 = null;
        if (arguments != null) {
            str = arguments.getString("id");
        } else {
            str = null;
        }
        this.f66369l = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("subjectId");
        } else {
            str2 = null;
        }
        this.f66370m = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("collectionId");
        } else {
            str3 = null;
        }
        this.f66371n = str3;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str4 = arguments4.getString("fromOptId");
        } else {
            str4 = null;
        }
        this.f66372o = str4;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str5 = arguments5.getString("ops");
        }
        this.f66373p = str5;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            z10 = arguments6.getBoolean("ugc_without_history");
        } else {
            z10 = false;
        }
        this.f66375r = z10;
        z0().g0(this.f66373p);
        z0().h0(this.f66375r);
        String str6 = this.f66369l;
        if (str6 == null || str6.length() == 0) {
            requireActivity().finish();
        }
        st.c L = z0().L();
        if (L != null) {
            L.d(this.H);
        }
        Context context = getContext();
        if (context != null) {
            this.C = new DeviceKeyMonitor(context, new e(this));
        }
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            g11.put("belong_to_collection_id", this.f66371n);
            g11.put("content_id", this.f66369l);
            g11.put("ops", this.f66373p);
            g11.put("content_type", "ugc_video");
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null) {
            logViewConfig2.n(this.f66373p);
        }
    }

    public void onDestroy() {
        DeviceKeyMonitor deviceKeyMonitor = this.C;
        if (deviceKeyMonitor != null) {
            deviceKeyMonitor.b();
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            lo.f fVar = this.f66380w;
            if (fVar != null) {
                fVar.pause();
            }
            logPause();
            return;
        }
        lo.f fVar2 = this.f66380w;
        if (fVar2 != null) {
            fVar2.play();
        }
        logResume();
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        f.a.i(this, eVar);
    }

    public void onLoadingEnd(ao.e eVar) {
        f.a.k(this, eVar);
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        List list;
        View f11;
        ShorttvModel.UGCVideo uGCVideo;
        this.f66367j = true;
        Integer num = (Integer) z0().s().f();
        if (num != null) {
            int intValue = num.intValue();
            com.transsion.shorttv_pugc.ui.adapter.e eVar = this.f66379v;
            if (eVar != null) {
                boolean z10 = false;
                int T1 = com.transsion.shorttv_pugc.ui.adapter.e.T1(eVar, intValue, false, 2, (Object) null);
                com.transsion.shorttv_pugc.ui.adapter.e eVar2 = this.f66379v;
                if (eVar2 != null && ((ShorttvModel.UGCVideo) eVar2.f0(T1)) != null && T1 != -1) {
                    com.transsion.shorttv_pugc.ui.adapter.e eVar3 = this.f66379v;
                    if (eVar3 == null || (list = eVar3.getData()) == null) {
                        list = new ArrayList();
                    }
                    int i11 = T1 + 1;
                    ShorttvModel.UGCVideo uGCVideo2 = (ShorttvModel.UGCVideo) CollectionsKt.l0(list, i11);
                    if (uGCVideo2 != null) {
                        a.C0299a aVar = lg.a.f27369a;
                        String str2 = this.f66382y;
                        a.C0299a.f(aVar, str2, "onMediaItemTransition uuid:" + str + " nextItem:" + uGCVideo2, false, 4, (Object) null);
                        if (uGCVideo2.isDataNotComplete()) {
                            lo.f fVar = this.f66380w;
                            if (fVar != null) {
                                fVar.pause();
                                return;
                            }
                            return;
                        }
                        com.transsion.shorttv_pugc.ui.adapter.e eVar4 = this.f66379v;
                        if (eVar4 != null) {
                            eVar4.notifyItemInserted(T1);
                        }
                        u uVar = this.f66378u;
                        if (uVar != null && (f11 = uVar.f()) != null) {
                            if (f11 instanceof com.transsion.shorttv_pugc.ui.widget.a) {
                                com.transsion.player.orplayer.f fVar2 = (com.transsion.player.orplayer.f) f11;
                                String ugcVideoId = uGCVideo2.getUgcVideoId();
                                if (ugcVideoId == null) {
                                    ugcVideoId = "";
                                }
                                fVar2.onMediaItemTransition(ugcVideoId);
                                com.transsion.player.orplayer.f fVar3 = fVar2;
                                uGCVideo = uGCVideo2;
                                View view = f11;
                                a.C0756a.a((com.transsion.shorttv_pugc.ui.widget.a) f11, uGCVideo2, this, Integer.valueOf(i11), false, (String) null, (String) null, false, false, 128, (Object) null);
                                u uVar2 = this.f66378u;
                                if (uVar2 != null) {
                                    uVar2.d(i11, false, view);
                                }
                                lo.f fVar4 = this.f66380w;
                                if (fVar4 != null) {
                                    z10 = fVar4.isPlaying();
                                }
                                String str3 = this.f66382y;
                                a.C0299a.f(aVar, str3, "onMediaItemTransition  isPlaying:" + z10, false, 4, (Object) null);
                                if (z10) {
                                    fVar3.onRenderFirstFrame();
                                }
                            } else {
                                uGCVideo = uGCVideo2;
                            }
                            z0().c0(uGCVideo.getEp());
                        }
                    }
                }
            }
        }
    }

    public void onPause() {
        super.onPause();
        M0();
    }

    public void onPictureInPictureModeChanged(boolean z10) {
        st.e N;
        super.onPictureInPictureModeChanged(z10);
        ot.d x02 = x0();
        if (x02 != null && (N = z0().N()) != null) {
            N.g(z10, getActivity(), x02);
        }
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        this.G = playError;
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(ao.e eVar) {
        f.a.w(this, eVar);
        this.G = null;
    }

    public void onProgress(long j11, ao.e eVar) {
        f.a.y(this, j11, eVar);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onResume() {
        super.onResume();
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onStop() {
        super.onStop();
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
        f.a.F(this, eVar);
        T0(false);
        hideLoading();
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(ao.e eVar) {
        f.a.I(this, eVar);
        T0(true);
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public final void startLoading() {
        d dVar = this.E;
        if (!dVar.hasMessages(dVar.b())) {
            d dVar2 = this.E;
            dVar2.sendEmptyMessageDelayed(dVar2.b(), this.E.a());
        }
    }

    /* renamed from: y0 */
    public c0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        c0 c11 = c0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void retryLoadData() {
    }
}
