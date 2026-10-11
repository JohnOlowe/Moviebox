package com.transsion.ugcvideodetail.fragment;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.pager.PagerLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import com.transsion.ugcvideodetail.widget.UGCImmVideoLoadMoreView;
import com.transsion.videofloat.manager.a0;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import hj.i;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;
import lo.e;
import nh.m;
import ny.d;
import ox.b;
import qv.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\b\u0006*\u0004¼\u0001Â\u0001\u0018\u0000 Æ\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001SB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0019\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005J\r\u00105\u001a\u00020\u0006¢\u0006\u0004\b5\u0010\u0005J\u001f\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\u00062\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\u00062\b\u0010@\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bA\u0010BJ!\u0010E\u001a\u00020\u00062\u0006\u0010D\u001a\u00020C2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\u00062\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bG\u0010?J\u000f\u0010H\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\u0005J\r\u0010I\u001a\u00020\u0006¢\u0006\u0004\bI\u0010\u0005J\r\u0010J\u001a\u00020\u0006¢\u0006\u0004\bJ\u0010\u0005J\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010\u0005J\u000f\u0010O\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010\u0005J\u0017\u0010Q\u001a\u00020\u00062\b\u0010P\u001a\u0004\u0018\u00010%¢\u0006\u0004\bQ\u0010BR\u001b\u0010W\u001a\u00020R8BX\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0002¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R$\u0010c\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b`\u0010^\u001a\u0004\ba\u0010'\"\u0004\bb\u0010BR\u0018\u0010e\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010^R\u0018\u0010h\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010j\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010^R\u0018\u0010l\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010^R\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010^R\u0018\u0010s\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010^R\"\u0010w\u001a\u00020%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bt\u0010^\u001a\u0004\bu\u0010'\"\u0004\bv\u0010BR$\u0010{\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bx\u0010^\u001a\u0004\by\u0010'\"\u0004\bz\u0010BR$\u0010\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b|\u0010^\u001a\u0004\b}\u0010'\"\u0004\b~\u0010BR(\u0010\u0001\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010^\u001a\u0005\b\u0001\u0010'\"\u0005\b\u0001\u0010BR\u0018\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010 \u0001R\u001a\u0010£\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010^R'\u0010¨\u0001\u001a\u00020\u00108\u0000@\u0000X\u000e¢\u0006\u0016\n\u0005\b¤\u0001\u0010n\u001a\u0005\b¥\u0001\u0010)\"\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010¬\u0001\u001a\u00030©\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R!\u0010±\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010®\u00010­\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R \u0010³\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0­\u00018\u0002X\u0004¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R!\u0010¶\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010´\u00010­\u00018\u0002X\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010°\u0001R\u001f\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030·\u00010­\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010°\u0001R\u001a\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0018\u0010¿\u0001\u001a\u00030¼\u00018\u0002X\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001a\u0010Á\u0001\u001a\u00030©\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010«\u0001R\u0018\u0010Å\u0001\u001a\u00030Â\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001¨\u0006Ç\u0001"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lqv/f;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "", "O0", "initAdapter", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "g1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "newList", "", "isLoadDown", "hasMore", "R0", "(Ljava/util/List;ZZ)V", "B0", "T0", "U0", "e1", "x0", "y0", "Lcom/transsion/baselib/db/download/DownloadBean;", "bean", "f1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "Z0", "V0", "Landroid/view/LayoutInflater;", "inflater", "J0", "(Landroid/view/LayoutInflater;)Lqv/f;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isAudioShowNoNetworkLayout", "()Z", "receiveArguments", "initViewData", "Landroidx/appcompat/widget/AppCompatImageView;", "L0", "()Landroidx/appcompat/widget/AppCompatImageView;", "initViewModel", "initListener", "retryLoadData", "onStop", "onPause", "onResume", "Y0", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "Lao/e;", "mediaSource", "onCompletion", "(Lao/e;)V", "uuid", "onMediaItemTransition", "(Ljava/lang/String;)V", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onPrepare", "onDestroyView", "hideLoading", "startLoading", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "logResume", "logPause", "ugcVideoId", "c1", "Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "a", "Lkotlin/Lazy;", "D0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "detailViewModel", "Lcom/transsnet/downloader/manager/g;", "b", "E0", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "c", "Ljava/lang/String;", "ops", "d", "C0", "setCollectionId", "collectionId", "e", "firstUgcVideoId", "f", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "firstUgcVideo", "g", "ugcVideoType", "h", "subjectId", "i", "Z", "withoutHistory", "j", "tabId", "k", "fromOptId", "l", "I0", "setTrackId", "trackId", "m", "H0", "setPreviousTrackId", "previousTrackId", "n", "G0", "setPreviousPageVideoId", "previousPageVideoId", "o", "F0", "setLastPageFrom", "lastPageFrom", "p", "isNewPlayer", "Llo/f;", "q", "Llo/f;", "orPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "r", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "Lcom/transsion/ugcvideodetail/adapter/a;", "s", "Lcom/transsion/ugcvideodetail/adapter/a;", "detailAdapter", "Lcom/tn/lib/pager/PagerLayoutManager;", "t", "Lcom/tn/lib/pager/PagerLayoutManager;", "pagerLayoutManager", "Lcom/transsion/ugcvideodetail/hepler/b;", "u", "Lcom/transsion/ugcvideodetail/hepler/b;", "pagerChangeControl", "Landroid/os/Handler;", "v", "Landroid/os/Handler;", "downloadPopHandler", "Ljava/lang/Runnable;", "w", "Ljava/lang/Runnable;", "downloadPopHideRunnable", "x", "downloadingUgcVideoId", "y", "isClickPause$UGCVideoDetail_psRelease", "b1", "(Z)V", "isClickPause", "", "z", "J", "pageLoadStartTime", "Landroidx/lifecycle/c0;", "Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;", "A", "Landroidx/lifecycle/c0;", "historyObserver", "B", "detailObserver", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideoContent;", "C", "listObserver", "", "D", "playingEpObserver", "E", "Lcom/transsion/player/orplayer/PlayError;", "com/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment$c", "F", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment$c;", "loadingHandler", "G", "resumeTimeStamp", "com/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment$b", "H", "Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoDetailFragment$b;", "downloadListener", "I", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCImmVideoDetailFragment extends PageStatusFragment<f> implements com.transsion.player.orplayer.f {
    public static final a I = new a((DefaultConstructorMarker) null);
    private final c0 A;
    private final c0 B;
    private final c0 C;
    private final c0 D;
    private PlayError E;
    private final c F;
    private long G;
    private final b H;

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68183a = FragmentViewModelLazyKt.a(this, Reflection.b(UGCImmVideoDetailViewModel.class), new UGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$1(this), new UGCImmVideoDetailFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68184b = LazyKt.b(new a());

    /* renamed from: c  reason: collision with root package name */
    private String f68185c;

    /* renamed from: d  reason: collision with root package name */
    private String f68186d;

    /* renamed from: e  reason: collision with root package name */
    private String f68187e;

    /* renamed from: f  reason: collision with root package name */
    private UGCImmVideo f68188f;

    /* renamed from: g  reason: collision with root package name */
    private String f68189g;

    /* renamed from: h  reason: collision with root package name */
    private String f68190h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f68191i;

    /* renamed from: j  reason: collision with root package name */
    private String f68192j;

    /* renamed from: k  reason: collision with root package name */
    private String f68193k;

    /* renamed from: l  reason: collision with root package name */
    private String f68194l;

    /* renamed from: m  reason: collision with root package name */
    private String f68195m;

    /* renamed from: n  reason: collision with root package name */
    private String f68196n;

    /* renamed from: o  reason: collision with root package name */
    private String f68197o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f68198p;

    /* renamed from: q  reason: collision with root package name */
    private lo.f f68199q;

    /* renamed from: r  reason: collision with root package name */
    private ORPlayerView f68200r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public com.transsion.ugcvideodetail.adapter.a f68201s;

    /* renamed from: t  reason: collision with root package name */
    private PagerLayoutManager f68202t;

    /* renamed from: u  reason: collision with root package name */
    private com.transsion.ugcvideodetail.hepler.b f68203u;

    /* renamed from: v  reason: collision with root package name */
    private final Handler f68204v;

    /* renamed from: w  reason: collision with root package name */
    private Runnable f68205w;

    /* renamed from: x  reason: collision with root package name */
    private String f68206x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f68207y;

    /* renamed from: z  reason: collision with root package name */
    private long f68208z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCImmVideoDetailFragment a() {
            return new UGCImmVideoDetailFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoDetailFragment f68209a;

        b(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
            this.f68209a = uGCImmVideoDetailFragment;
        }

        public void h(DownloadBean downloadBean, int i11) {
            com.transsion.ugcvideodetail.adapter.a v02;
            List<Object> data;
            String str;
            Intrinsics.h(downloadBean, "bean");
            com.transsion.ugcvideodetail.adapter.a v03 = this.f68209a.f68201s;
            int i12 = -1;
            if (v03 != null && (data = v03.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    UGCVideo ugcVideo = ((UGCImmVideo) it.next()).getUgcVideo();
                    if (ugcVideo != null) {
                        str = ugcVideo.getUgcVideoId();
                    } else {
                        str = null;
                    }
                    if (Intrinsics.c(str, downloadBean.getUgcVideoId())) {
                        i12 = i13;
                        break;
                    }
                    i13++;
                }
            }
            if (i12 >= 0 && (v02 = this.f68209a.f68201s) != null) {
                v02.notifyItemChanged(i12, Integer.valueOf(i11));
            }
            this.f68209a.f1(downloadBean);
        }
    }

    /* compiled from: source */
    public static final class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final int f68210a = 1;

        /* renamed from: b  reason: collision with root package name */
        private final long f68211b = 300;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ UGCImmVideoDetailFragment f68212c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, Looper looper) {
            super(looper);
            this.f68212c = uGCImmVideoDetailFragment;
        }

        public final long a() {
            return this.f68211b;
        }

        public final int b() {
            return this.f68210a;
        }

        public void handleMessage(Message message) {
            f fVar;
            ProgressBar progressBar;
            Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
            super.handleMessage(message);
            if (message.what == this.f68210a && (fVar = (f) this.f68212c.getMViewBinding()) != null && (progressBar = fVar.f76805e) != null) {
                jg.c.k(progressBar);
            }
        }
    }

    public UGCImmVideoDetailFragment() {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        this.f68194l = uuid;
        this.f68198p = true;
        this.f68204v = new Handler(Looper.getMainLooper());
        this.A = new d(this);
        this.B = new e(this);
        this.C = new f(this);
        this.D = new g(this);
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        this.F = new c(this, myLooper);
        this.H = new b(this);
    }

    /* access modifiers changed from: private */
    public static final g A0() {
        return p.f71502a.a(Utils.a());
    }

    private final void B0() {
        String str;
        startLoading();
        String str2 = null;
        if (!m.f34545a.e()) {
            String str3 = this.f68187e;
            if (str3 != null) {
                if (StringsKt.q0(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    D0().T0(str3, this.f68186d);
                    return;
                }
            }
            String str4 = this.f68190h;
            if (str4 != null) {
                if (StringsKt.q0(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    hideLoading();
                    PageStatusFragment.showErrorView$default(this, false, 1, (Object) null);
                    return;
                }
                return;
            }
            return;
        }
        String str5 = this.f68186d;
        if (str5 == null || str5.length() == 0 || this.f68191i) {
            a.C0299a.f(lg.a.f27369a, "UGCImmVideoDetail", "firstLoadData---1 withoutHistory:" + this.f68191i, false, 4, (Object) null);
            T0();
            if (!this.f68191i && (str = this.f68187e) != null) {
                D0().Z0(str, false);
                return;
            }
            return;
        }
        String str6 = this.f68187e;
        if (str6 != null) {
            if (StringsKt.q0(str6)) {
                str6 = null;
            }
            if (str6 != null) {
                D0().Z0(str6, true);
                return;
            }
        }
        String str7 = this.f68190h;
        if (str7 != null) {
            if (!StringsKt.q0(str7)) {
                str2 = str7;
            }
            if (str2 != null) {
                D0().K0(str2);
            }
        }
    }

    private final UGCImmVideoDetailViewModel D0() {
        return (UGCImmVideoDetailViewModel) this.f68183a.getValue();
    }

    private final g E0() {
        return (g) this.f68184b.getValue();
    }

    /* access modifiers changed from: private */
    public static final void K0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        a.C0299a aVar = lg.a.f27369a;
        boolean z10 = uGCImmVideoDetailFragment.f68191i;
        boolean U0 = uGCImmVideoDetailFragment.D0().U0();
        a.C0299a.f(aVar, "UGCImmVideoDetail", "historyObserver: " + uGCVideoDetailPlayBean + ", withoutHistory=" + z10 + "， shouldRequestDetail:" + U0, false, 4, (Object) null);
        if (uGCVideoDetailPlayBean != null && !uGCImmVideoDetailFragment.f68191i) {
            uGCImmVideoDetailFragment.f68187e = uGCVideoDetailPlayBean.getUgcVideoId();
            uGCImmVideoDetailFragment.D0().D().q(uGCImmVideoDetailFragment.f68187e);
        }
        if (uGCImmVideoDetailFragment.D0().U0()) {
            uGCImmVideoDetailFragment.T0();
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        uGCImmVideoDetailFragment.U0();
    }

    /* access modifiers changed from: private */
    public static final void N0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        if (m.f34545a.e()) {
            uGCImmVideoDetailFragment.e1();
        }
    }

    private final void O0() {
        boolean z10;
        e eVar;
        TextureView textureView;
        TextureView textureView2;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        this.f68200r = new ORPlayerView(requireActivity, RenderType.TEXTURE_VIEW);
        com.transsion.player.orplayer.g b11 = a0.f70040a.b("ImmVideo" + this.f68187e);
        if (b11 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f68198p = z10;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UGCImmVideoDetail", "initOrPlayer isNewPlayer:" + z10, false, 4, (Object) null);
        if (b11 != null) {
            if (b11 instanceof e) {
                eVar = (e) b11;
            } else {
                eVar = null;
            }
            if (eVar != null) {
                ORPlayerView oRPlayerView = this.f68200r;
                if (oRPlayerView != null) {
                    textureView2 = oRPlayerView.getTextureView();
                } else {
                    textureView2 = null;
                }
                eVar.setTextureView(textureView2);
            } else {
                eVar = null;
            }
        } else {
            eVar = new e((com.transsion.player.shorttv.preload.c) null, 1, (DefaultConstructorMarker) null);
            ORPlayerView oRPlayerView2 = this.f68200r;
            if (oRPlayerView2 != null) {
                textureView = oRPlayerView2.getTextureView();
            } else {
                textureView = null;
            }
            eVar.setTextureView(textureView);
        }
        this.f68199q = eVar;
        b.C0836b.a(ox.b.f76203a.c(), false, 1, (Object) null);
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        boolean z11 = bVar.b().getBoolean("KEY_UGC_IMM_VIDEO_AUTO_PLAY", false);
        float f11 = bVar.b().getFloat("KEY_UGC_IMM_VIDEO_SPEED", 1.0f);
        lo.f fVar = this.f68199q;
        if (fVar != null) {
            fVar.addPlayerListener(this);
        }
        lo.f fVar2 = this.f68199q;
        if (fVar2 != null) {
            fVar2.setLooping(!z11);
        }
        lo.f fVar3 = this.f68199q;
        if (fVar3 != null) {
            fVar3.setSpeed(f11);
        }
        a.C0299a.f(aVar, "UGCImmVideoDetail", "initOrPlayer speed:" + f11 + ", autoPlay:" + z11, false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void P0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, View view) {
        i.f61672a.p("/ugc_video/immersive_detail", MapsKt.l(TuplesKt.a("dialog_name", "download_view"), TuplesKt.a("module_name", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW)));
        uGCImmVideoDetailFragment.V0();
    }

    /* access modifiers changed from: private */
    public static final void Q0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, View view) {
        FragmentActivity activity = uGCImmVideoDetailFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [java.lang.Number, java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x007e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0138 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0135  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void R0(java.util.List r19, boolean r20, boolean r21) {
        /*
            r18 = this;
            r0 = r18
            com.transsion.ugcvideodetail.adapter.a r1 = r0.f68201s
            if (r1 != 0) goto L_0x0007
            return
        L_0x0007:
            java.util.List r2 = r1.getData()
            boolean r3 = r2.isEmpty()
            r4 = 1
            r5 = 0
            r6 = 0
            if (r3 == 0) goto L_0x003f
            r2 = r19
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.List r2 = kotlin.collections.CollectionsKt.U0(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            r1.n1(r2)
            r6.f r2 = r1.h0()
            if (r20 == 0) goto L_0x0028
            r5 = r2
        L_0x0028:
            if (r5 == 0) goto L_0x0037
            if (r21 == 0) goto L_0x0030
            r5.s()
            goto L_0x003e
        L_0x0030:
            r5.t(r4)
            r5.z(r6)
            goto L_0x003e
        L_0x0037:
            r6.g r1 = r1.o0()
            r1.e(r6)
        L_0x003e:
            return
        L_0x003f:
            r3 = r2
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r3.iterator()
        L_0x004b:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x006d
            java.lang.Object r9 = r8.next()
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r9 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r9
            com.transsion.ugcvideodetail.api.bean.UGCVideo r9 = r9.getUgcVideo()
            if (r9 == 0) goto L_0x0066
            int r9 = r9.videoUGCPosition()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L_0x0067
        L_0x0066:
            r9 = r5
        L_0x0067:
            if (r9 == 0) goto L_0x004b
            r7.add(r9)
            goto L_0x004b
        L_0x006d:
            java.util.Set r7 = kotlin.collections.CollectionsKt.W0(r7)
            r8 = r19
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        L_0x007e:
            boolean r10 = r8.hasNext()
            r11 = -1
            if (r10 == 0) goto L_0x00ba
            java.lang.Object r10 = r8.next()
            r12 = r10
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r12 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r12
            com.transsion.ugcvideodetail.api.bean.UGCVideo r13 = r12.getUgcVideo()
            if (r13 == 0) goto L_0x0096
            int r11 = r13.videoUGCPosition()
        L_0x0096:
            if (r11 <= 0) goto L_0x00b3
            r11 = r7
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            com.transsion.ugcvideodetail.api.bean.UGCVideo r12 = r12.getUgcVideo()
            if (r12 == 0) goto L_0x00aa
            int r12 = r12.videoUGCPosition()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            goto L_0x00ab
        L_0x00aa:
            r12 = r5
        L_0x00ab:
            boolean r11 = kotlin.collections.CollectionsKt.b0(r11, r12)
            if (r11 != 0) goto L_0x00b3
            r11 = r4
            goto L_0x00b4
        L_0x00b3:
            r11 = r6
        L_0x00b4:
            if (r11 == 0) goto L_0x007e
            r9.add(r10)
            goto L_0x007e
        L_0x00ba:
            com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$insertCollectionList$$inlined$sortedBy$1 r7 = new com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$insertCollectionList$$inlined$sortedBy$1
            r7.<init>()
            java.util.List r7 = kotlin.collections.CollectionsKt.I0(r9, r7)
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L_0x00e7
            r6.f r2 = r1.h0()
            if (r20 == 0) goto L_0x00d0
            r5 = r2
        L_0x00d0:
            if (r5 == 0) goto L_0x00df
            if (r21 == 0) goto L_0x00d8
            r5.s()
            goto L_0x00e6
        L_0x00d8:
            r5.t(r4)
            r5.z(r6)
            goto L_0x00e6
        L_0x00df:
            r6.g r1 = r1.o0()
            r1.e(r6)
        L_0x00e6:
            return
        L_0x00e7:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r3 = r3.iterator()
            r9 = r6
        L_0x00f1:
            boolean r10 = r3.hasNext()
            if (r10 == 0) goto L_0x013a
            java.lang.Object r10 = r3.next()
            int r12 = r9 + 1
            if (r9 >= 0) goto L_0x0102
            kotlin.collections.CollectionsKt.u()
        L_0x0102:
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r10 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r10
            com.transsion.ugcvideodetail.api.bean.UGCVideo r10 = r10.getUgcVideo()
            if (r10 == 0) goto L_0x0132
            int r10 = r10.videoUGCPosition()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            int r13 = r10.intValue()
            if (r13 <= 0) goto L_0x011a
            r13 = r4
            goto L_0x011b
        L_0x011a:
            r13 = r6
        L_0x011b:
            if (r13 == 0) goto L_0x011e
            goto L_0x011f
        L_0x011e:
            r10 = r5
        L_0x011f:
            if (r10 == 0) goto L_0x0132
            int r10 = r10.intValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r9 = kotlin.TuplesKt.a(r10, r9)
            goto L_0x0133
        L_0x0132:
            r9 = r5
        L_0x0133:
            if (r9 == 0) goto L_0x0138
            r8.add(r9)
        L_0x0138:
            r9 = r12
            goto L_0x00f1
        L_0x013a:
            java.util.Map r3 = kotlin.collections.MapsKt.s(r8)
            r8 = r7
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 10
            int r10 = kotlin.collections.CollectionsKt.v(r8, r10)
            r9.<init>(r10)
            java.util.Iterator r8 = r8.iterator()
        L_0x0150:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x01b1
            java.lang.Object r10 = r8.next()
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r10 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r10
            com.transsion.ugcvideodetail.api.bean.UGCVideo r12 = r10.getUgcVideo()
            if (r12 == 0) goto L_0x0167
            int r12 = r12.videoUGCPosition()
            goto L_0x0168
        L_0x0167:
            r12 = r11
        L_0x0168:
            java.util.Set r13 = r3.entrySet()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L_0x0172:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x0191
            java.lang.Object r14 = r13.next()
            r15 = r14
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15
            java.lang.Object r15 = r15.getKey()
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            if (r15 < r12) goto L_0x018d
            r15 = r4
            goto L_0x018e
        L_0x018d:
            r15 = r6
        L_0x018e:
            if (r15 == 0) goto L_0x0172
            goto L_0x0192
        L_0x0191:
            r14 = r5
        L_0x0192:
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            if (r14 == 0) goto L_0x01a1
            java.lang.Object r12 = r14.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            goto L_0x01a5
        L_0x01a1:
            int r12 = r2.size()
        L_0x01a5:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            kotlin.Pair r10 = kotlin.TuplesKt.a(r10, r12)
            r9.add(r10)
            goto L_0x0150
        L_0x01b1:
            java.util.List r2 = kotlin.collections.CollectionsKt.D0(r9)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x01bb:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01db
            java.lang.Object r3 = r2.next()
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r8 = r3.component1()
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r8 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r8
            java.lang.Object r3 = r3.component2()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r1.n(r3, r8)
            goto L_0x01bb
        L_0x01db:
            r6.f r2 = r1.h0()
            if (r20 == 0) goto L_0x01e2
            goto L_0x01e3
        L_0x01e2:
            r2 = r5
        L_0x01e3:
            if (r2 == 0) goto L_0x01f2
            if (r21 == 0) goto L_0x01eb
            r2.s()
            goto L_0x01f9
        L_0x01eb:
            r6.f.u(r2, r6, r4, r5)
            r2.z(r6)
            goto L_0x01f9
        L_0x01f2:
            r6.g r2 = r1.o0()
            r2.e(r6)
        L_0x01f9:
            java.util.List r2 = r1.getData()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.k0(r2)
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r2 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r2
            if (r2 == 0) goto L_0x0226
            com.transsion.ugcvideodetail.api.bean.UGCVideo r2 = r2.getUgcVideo()
            if (r2 == 0) goto L_0x0226
            int r2 = r2.videoUGCPosition()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r2.intValue()
            if (r3 <= r4) goto L_0x021a
            r6 = r4
        L_0x021a:
            if (r6 == 0) goto L_0x021d
            r5 = r2
        L_0x021d:
            if (r5 == 0) goto L_0x0226
            r6.g r2 = r1.o0()
            r2.d(r4)
        L_0x0226:
            lg.a$a r12 = lg.a.f27369a
            int r2 = r7.size()
            java.util.List r3 = r1.getData()
            int r3 = r3.size()
            java.util.List r1 = r1.getData()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.k0(r1)
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r1 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r1
            if (r1 == 0) goto L_0x024a
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.getUgcVideo()
            if (r1 == 0) goto L_0x024a
            int r11 = r1.videoUGCPosition()
        L_0x024a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "insertCollectionList: inserted="
            r1.append(r4)
            r1.append(r2)
            java.lang.String r2 = ", adapterSize="
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = ", firstPosition="
            r1.append(r2)
            r1.append(r11)
            java.lang.String r14 = r1.toString()
            r16 = 4
            r17 = 0
            java.lang.String r13 = "UGCImmVideoDetail"
            r15 = 0
            lg.a.C0299a.f(r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment.R0(java.util.List, boolean, boolean):void");
    }

    /* access modifiers changed from: private */
    public static final void S0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, UGCImmVideoContent uGCImmVideoContent) {
        List<UGCImmVideo> list;
        int i11;
        int i12;
        boolean z10;
        int i13;
        lo.f fVar;
        Map a11;
        r6.f h02;
        boolean z11;
        boolean z12;
        List<Object> data;
        UGCImmVideo uGCImmVideo;
        UGCVideo ugcVideo;
        UGCVideo ugcVideo2;
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment2 = uGCImmVideoDetailFragment;
        Integer num = null;
        if (uGCImmVideoContent != null) {
            list = uGCImmVideoContent.getList();
        } else {
            list = null;
        }
        a.C0299a aVar = lg.a.f27369a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        }
        a.C0299a.f(aVar, "UGCImmVideoDetail", "listObserver: " + num, false, 4, (Object) null);
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            boolean Y0 = uGCImmVideoDetailFragment.D0().Y0();
            boolean isLoadDown = uGCImmVideoContent.isLoadDown();
            UGCImmVideo uGCImmVideo2 = (UGCImmVideo) CollectionsKt.k0(list);
            if (uGCImmVideo2 == null || (ugcVideo2 = uGCImmVideo2.getUgcVideo()) == null) {
                i11 = -1;
            } else {
                i11 = ugcVideo2.videoUGCPosition();
            }
            com.transsion.ugcvideodetail.adapter.a aVar2 = uGCImmVideoDetailFragment2.f68201s;
            if (aVar2 == null || (data = aVar2.getData()) == null || (uGCImmVideo = (UGCImmVideo) CollectionsKt.k0(data)) == null || (ugcVideo = uGCImmVideo.getUgcVideo()) == null) {
                i12 = -1;
            } else {
                i12 = ugcVideo.videoUGCPosition();
            }
            a.C0299a.f(aVar, "UGCImmVideoDetail", "listObserver, isCollection: " + Y0 + ", isLoadDown:" + isLoadDown + ", firstPosition:" + i11 + ", adapterFirstPosition:" + i12 + " ", false, 4, (Object) null);
            if (Y0) {
                boolean isLoadDown2 = uGCImmVideoContent.isLoadDown();
                Pager pager = uGCImmVideoContent.getPager();
                if (pager != null) {
                    z12 = Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
                } else {
                    z12 = false;
                }
                uGCImmVideoDetailFragment2.R0(list, isLoadDown2, z12);
            } else {
                com.transsion.ugcvideodetail.adapter.a aVar3 = uGCImmVideoDetailFragment2.f68201s;
                if (!(aVar3 == null || (h02 = aVar3.h0()) == null)) {
                    Pager pager2 = uGCImmVideoContent.getPager();
                    if (pager2 != null) {
                        z11 = Intrinsics.c(pager2.getHasMore(), Boolean.TRUE);
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        h02.s();
                    } else {
                        h02.t(true);
                        h02.z(false);
                    }
                }
                com.transsion.ugcvideodetail.adapter.a aVar4 = uGCImmVideoDetailFragment2.f68201s;
                if (aVar4 != null) {
                    aVar4.q(collection);
                }
            }
            for (UGCImmVideo uGCImmVideo3 : list) {
                ao.e mediaSource = uGCImmVideo3.toMediaSource();
                if (mediaSource != null) {
                    lo.f fVar2 = uGCImmVideoDetailFragment2.f68199q;
                    if (fVar2 == null || (a11 = fVar2.a()) == null) {
                        z10 = false;
                    } else {
                        z10 = a11.containsKey(mediaSource.e());
                    }
                    a.C0299a aVar5 = lg.a.f27369a;
                    UGCVideo ugcVideo3 = uGCImmVideo3.getUgcVideo();
                    if (ugcVideo3 != null) {
                        i13 = ugcVideo3.videoUGCPosition();
                    } else {
                        i13 = -1;
                    }
                    a.C0299a.f(aVar5, "UGCImmVideoDetail", "listAddDataSource----isCollection:" + Y0 + " ,inPlayerList:" + z10 + ", Position:" + i13, false, 4, (Object) null);
                    if ((uGCImmVideoDetailFragment2.f68198p || !z10) && (fVar = uGCImmVideoDetailFragment2.f68199q) != null) {
                        fVar.addDataSource(mediaSource);
                    }
                }
            }
        }
    }

    private final void T0() {
        String str = this.f68187e;
        String str2 = null;
        if (str != null) {
            if (StringsKt.q0(str)) {
                str = null;
            }
            if (str != null) {
                D0().J0(str, this.f68186d);
                return;
            }
        }
        String str3 = this.f68190h;
        if (str3 != null) {
            if (!StringsKt.q0(str3)) {
                str2 = str3;
            }
            if (str2 != null) {
                D0().K0(str2);
            }
        }
    }

    private final void U0() {
        List<Object> data;
        UGCImmVideo uGCImmVideo;
        UGCVideo ugcVideo;
        String str = this.f68186d;
        int i11 = 0;
        if (str == null || str.length() == 0) {
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f68187e;
            a.C0299a.f(aVar, "UGCImmVideoDetail", "loadMoreData, getImmVideoRecommentList, ugcVideoId:" + str2, false, 4, (Object) null);
            D0().S0(false, this.f68187e);
            return;
        }
        com.transsion.ugcvideodetail.adapter.a aVar2 = this.f68201s;
        if (!(aVar2 == null || (data = aVar2.getData()) == null || (uGCImmVideo = (UGCImmVideo) CollectionsKt.v0(data)) == null || (ugcVideo = uGCImmVideo.getUgcVideo()) == null)) {
            i11 = ugcVideo.videoUGCPosition();
        }
        int i12 = i11 + 1;
        int i13 = i11 + 9;
        a.C0299a aVar3 = lg.a.f27369a;
        a.C0299a.f(aVar3, "UGCImmVideoDetail", "loadMoreData, startPosition:" + i12 + ", endPosition:" + i13, false, 4, (Object) null);
        UGCImmVideoDetailViewModel D0 = D0();
        String str3 = this.f68186d;
        Intrinsics.e(str3);
        UGCImmVideoDetailViewModel.Q0(D0, str3, i12, i13, true, false, 16, (Object) null);
    }

    private final void V0() {
        Navigator.x(TheRouter.c("/download/ugc_my_downloads").F("main_tab_index", 0), requireContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void W0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, int i11) {
        Boolean bool;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<Object> data;
        com.transsion.ugcvideodetail.adapter.a aVar = uGCImmVideoDetailFragment.f68201s;
        int i12 = -1;
        if (aVar != null && (data = aVar.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i13 = 0;
            while (true) {
                if (it.hasNext()) {
                    UGCVideo ugcVideo = ((UGCImmVideo) it.next()).getUgcVideo();
                    if (ugcVideo != null && ugcVideo.videoUGCPosition() == i11) {
                        i12 = i13;
                        break;
                    }
                    i13++;
                } else {
                    break;
                }
            }
        }
        if (i12 >= 0) {
            a.C0299a aVar2 = lg.a.f27369a;
            a.C0299a.r(aVar2, "UGCImmVideoDetail", new String[]{"scrollToPosition:" + i12 + ", ep:" + i11}, false, 4, (Object) null);
            try {
                Result.Companion companion = Result.Companion;
                f fVar = (f) uGCImmVideoDetailFragment.getMViewBinding();
                if (!(fVar == null || (recyclerView2 = fVar.f76806f) == null)) {
                    recyclerView2.scrollToPosition(i12);
                }
                f fVar2 = (f) uGCImmVideoDetailFragment.getMViewBinding();
                if (fVar2 == null || (recyclerView = fVar2.f76806f) == null) {
                    bool = null;
                } else {
                    bool = Boolean.valueOf(recyclerView.post(new l(uGCImmVideoDetailFragment, i12)));
                }
                Result.m1constructorimpl(bool);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void X0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, int i11) {
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment2 = uGCImmVideoDetailFragment;
        int i12 = i11;
        PagerLayoutManager pagerLayoutManager = uGCImmVideoDetailFragment2.f68202t;
        if (pagerLayoutManager != null) {
            View U = pagerLayoutManager.U();
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.r(aVar, "UGCImmVideoDetail", new String[]{"post   itemView:" + U}, false, 4, (Object) null);
            if (U == null) {
                int childCount = pagerLayoutManager.getChildCount();
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt = pagerLayoutManager.getChildAt(i13);
                    if (childAt == null || pagerLayoutManager.getPosition(childAt) != i12) {
                        i13++;
                    } else {
                        com.transsion.ugcvideodetail.hepler.b bVar = uGCImmVideoDetailFragment2.f68203u;
                        if (bVar != null) {
                            bVar.d(i12, true, childAt);
                        }
                        a.C0299a.r(lg.a.f27369a, "UGCImmVideoDetail", new String[]{"post   itemView: 11111"}, false, 4, (Object) null);
                        return;
                    }
                }
                return;
            }
            a.C0299a.r(aVar, "UGCImmVideoDetail", new String[]{"post   itemView: 22222"}, false, 4, (Object) null);
            com.transsion.ugcvideodetail.hepler.b bVar2 = uGCImmVideoDetailFragment2.f68203u;
            if (bVar2 != null) {
                bVar2.d(i12, true, U);
            }
        }
    }

    private final void Z0() {
        Runnable runnable = this.f68205w;
        if (runnable != null) {
            this.f68204v.removeCallbacks(runnable);
        }
        c cVar = new c(this);
        this.f68205w = cVar;
        Handler handler = this.f68204v;
        Intrinsics.e(cVar);
        handler.postDelayed(cVar, 3000);
    }

    /* access modifiers changed from: private */
    public static final void a1(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        qv.m mVar;
        FrameLayout b11;
        f fVar = (f) uGCImmVideoDetailFragment.getMViewBinding();
        if (fVar != null && (mVar = fVar.f76804d) != null && (b11 = mVar.getRoot()) != null) {
            jg.c.g(b11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit d1(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, DownloadBean downloadBean) {
        uGCImmVideoDetailFragment.f1(downloadBean);
        return Unit.f74408a;
    }

    private final void e1() {
        int i11;
        r6.g o02;
        r6.g o03;
        List<Object> data;
        UGCImmVideo uGCImmVideo;
        UGCVideo ugcVideo;
        com.transsion.ugcvideodetail.adapter.a aVar = this.f68201s;
        if (aVar == null || (data = aVar.getData()) == null || (uGCImmVideo = (UGCImmVideo) CollectionsKt.v0(data)) == null || (ugcVideo = uGCImmVideo.getUgcVideo()) == null) {
            i11 = 1;
        } else {
            i11 = ugcVideo.videoUGCPosition();
        }
        if (i11 <= 1) {
            com.transsion.ugcvideodetail.adapter.a aVar2 = this.f68201s;
            if (aVar2 != null && (o03 = aVar2.o0()) != null) {
                o03.d(false);
                return;
            }
            return;
        }
        com.transsion.ugcvideodetail.adapter.a aVar3 = this.f68201s;
        if (!(aVar3 == null || (o02 = aVar3.o0()) == null)) {
            o02.e(true);
        }
        int max = Math.max(i11 - 9, 1);
        a.C0299a.f(lg.a.f27369a, "UGCImmVideoDetail", "upFetchData, firstPosition:" + i11 + ", startPosition:" + max, false, 4, (Object) null);
        UGCImmVideoDetailViewModel D0 = D0();
        String str = this.f68186d;
        Intrinsics.e(str);
        UGCImmVideoDetailViewModel.Q0(D0, str, max, i11 + -1, false, false, 16, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void f1(DownloadBean downloadBean) {
        String str;
        long j11;
        qv.m mVar;
        AppCompatTextView appCompatTextView;
        String str2 = this.f68206x;
        if (str2 != null) {
            if (downloadBean == null || (str = downloadBean.getUgcVideoId()) == null) {
                if (downloadBean != null) {
                    str = downloadBean.getResourceId();
                } else {
                    str = null;
                }
                if (str == null) {
                    return;
                }
            }
            if (Intrinsics.c(str, str2)) {
                if (downloadBean != null) {
                    j11 = RangesKt.n(downloadBean.getProgress(), 0, 100);
                } else {
                    j11 = 0;
                }
                f fVar = (f) getMViewBinding();
                if (fVar != null && (mVar = fVar.f76804d) != null && (appCompatTextView = mVar.f76877c) != null) {
                    appCompatTextView.setText(j11 + "%");
                }
            }
        }
    }

    private final void g1(UGCVideo uGCVideo) {
        hj.b logViewConfig;
        HashMap g11;
        HashMap g12;
        hj.b logViewConfig2;
        HashMap g13;
        hj.b logViewConfig3;
        HashMap g14;
        HashMap g15;
        boolean z10;
        HashMap g16;
        HashMap g17;
        HashMap g18;
        String str;
        HashMap g19;
        hj.b logViewConfig4 = getLogViewConfig();
        if (logViewConfig4 != null) {
            String ops = uGCVideo.getOps();
            if (ops == null) {
                ops = this.f68185c;
            }
            logViewConfig4.n(ops);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        String str2 = "";
        if (!(logViewConfig5 == null || (g19 = logViewConfig5.g()) == null)) {
            String ugcVideoId = uGCVideo.getUgcVideoId();
            if (ugcVideoId == null) {
                ugcVideoId = str2;
            }
            String str3 = (String) g19.put("content_id", ugcVideoId);
        }
        hj.b logViewConfig6 = getLogViewConfig();
        if (!(logViewConfig6 == null || (g18 = logViewConfig6.g()) == null)) {
            UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
            if ((belongToCollection == null || (str = belongToCollection.getCollectionId()) == null) && (str = this.f68186d) == null) {
                str = str2;
            }
            String str4 = (String) g18.put("belong_to_collection_id", str);
        }
        hj.b logViewConfig7 = getLogViewConfig();
        if (!(logViewConfig7 == null || (g17 = logViewConfig7.g()) == null)) {
            String subjectId = uGCVideo.getSubjectId();
            if (!(subjectId == null && (subjectId = this.f68190h) == null)) {
                str2 = subjectId;
            }
            String str5 = (String) g17.put("refer_subject_id", str2);
        }
        hj.b logViewConfig8 = getLogViewConfig();
        if (!(logViewConfig8 == null || (g16 = logViewConfig8.g()) == null)) {
            String str6 = (String) g16.put("content_type", "ugc_video");
        }
        hj.b logViewConfig9 = getLogViewConfig();
        if (!(logViewConfig9 == null || (g15 = logViewConfig9.g()) == null)) {
            String str7 = this.f68186d;
            if (str7 == null || str7.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            String str8 = (String) g15.put("is_collection", String.valueOf(!z10));
        }
        y0();
        String str9 = this.f68193k;
        if (!(str9 == null || (logViewConfig3 = getLogViewConfig()) == null || (g14 = logViewConfig3.g()) == null)) {
            String str10 = (String) g14.put("from_opt_id", str9);
        }
        String str11 = this.f68196n;
        if (!(str11 == null || (logViewConfig2 = getLogViewConfig()) == null || (g13 = logViewConfig2.g()) == null)) {
            String str12 = (String) g13.put("parent_content_id", str11);
        }
        hj.b logViewConfig10 = getLogViewConfig();
        if (!(logViewConfig10 == null || (g12 = logViewConfig10.g()) == null)) {
            String str13 = (String) g12.put("track_id", this.f68194l);
        }
        String str14 = this.f68195m;
        if (!(str14 == null || (logViewConfig = getLogViewConfig()) == null || (g11 = logViewConfig.g()) == null)) {
            String str15 = (String) g11.put("parent_track_id", str14);
        }
        hj.b logViewConfig11 = getLogViewConfig();
        if (logViewConfig11 != null) {
            logViewConfig11.k(true);
        }
    }

    private final void initAdapter() {
        com.transsion.ugcvideodetail.adapter.a aVar = new com.transsion.ugcvideodetail.adapter.a(this, this.f68194l, this.f68195m, this.f68196n);
        aVar.h0().C(new UGCImmVideoLoadMoreView());
        aVar.h0().z(true);
        aVar.h0().E(3);
        aVar.h0().D(new j(this));
        aVar.o0().d(false);
        aVar.o0().c(2);
        aVar.o0().b(new k(this));
        this.f68201s = aVar;
    }

    private final void x0() {
        int i11;
        UGCImmVideo uGCImmVideo;
        UGCVideo ugcVideo;
        UGCImmVideo uGCImmVideo2 = (UGCImmVideo) D0().L0().f();
        com.transsion.ugcvideodetail.adapter.a aVar = this.f68201s;
        if (aVar != null) {
            int g02 = aVar.g0(uGCImmVideo2) + 1;
            com.transsion.ugcvideodetail.adapter.a aVar2 = this.f68201s;
            if (aVar2 != null) {
                i11 = aVar2.getItemCount();
            } else {
                i11 = 0;
            }
            if (g02 < i11) {
                a.C0299a.f(lg.a.f27369a, "UGCImmVideoDetail", "autoPlayNext", false, 4, (Object) null);
                com.transsion.ugcvideodetail.adapter.a aVar3 = this.f68201s;
                if (aVar3 != null) {
                    uGCImmVideo = (UGCImmVideo) aVar3.f0(g02);
                } else {
                    uGCImmVideo = null;
                }
                if (uGCImmVideo != null && (ugcVideo = uGCImmVideo.getUgcVideo()) != null) {
                    D0().O0().q(Integer.valueOf(ugcVideo.videoUGCPosition()));
                }
            }
        }
    }

    private final void y0() {
        HashMap g11;
        if (this.f68208z > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f68208z;
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str = (String) g11.put("load_duration", String.valueOf(currentTimeMillis));
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "UGCImmVideoDetail", "load_duration: " + currentTimeMillis + " ms", false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, UGCImmVideo uGCImmVideo) {
        String str;
        String str2;
        int i11;
        boolean z10;
        boolean z11;
        lo.f fVar;
        Map a11;
        int i12;
        com.transsion.ugcvideodetail.adapter.a aVar;
        r6.g o02;
        UGCVideoBelongToCollection belongToCollection;
        Integer videoNum;
        String str3;
        UGCVideoBelongToCollection belongToCollection2;
        UGCVideo ugcVideo;
        a.C0299a aVar2 = lg.a.f27369a;
        a.C0299a.f(aVar2, "UGCImmVideoDetail", "detailObserver: " + uGCImmVideo, false, 4, (Object) null);
        if (uGCImmVideo != null) {
            UGCVideo ugcVideo2 = uGCImmVideo.getUgcVideo();
            if (ugcVideo2 != null) {
                str = ugcVideo2.getUgcVideoId();
            } else {
                str = null;
            }
            UGCVideo ugcVideo3 = uGCImmVideo.getUgcVideo();
            if (ugcVideo3 != null) {
                str2 = ugcVideo3.getOps();
            } else {
                str2 = null;
            }
            if ((str2 == null || str2.length() == 0) && (ugcVideo = uGCImmVideo.getUgcVideo()) != null) {
                ugcVideo.setOps(uGCImmVideoDetailFragment.f68185c);
            }
            uGCImmVideoDetailFragment.f68188f = uGCImmVideo;
            UGCVideo ugcVideo4 = uGCImmVideo.getUgcVideo();
            uGCImmVideoDetailFragment.f68187e = str;
            uGCImmVideoDetailFragment.D0().D().q(uGCImmVideoDetailFragment.f68187e);
            String str4 = uGCImmVideoDetailFragment.f68186d;
            if (str4 == null || str4.length() == 0) {
                UGCVideo ugcVideo5 = uGCImmVideo.getUgcVideo();
                if (ugcVideo5 == null || (belongToCollection2 = ugcVideo5.getBelongToCollection()) == null) {
                    str3 = null;
                } else {
                    str3 = belongToCollection2.getCollectionId();
                }
                uGCImmVideoDetailFragment.f68186d = str3;
                uGCImmVideoDetailFragment.D0().B().q(uGCImmVideoDetailFragment.f68186d);
            }
            UGCVideo ugcVideo6 = uGCImmVideo.getUgcVideo();
            boolean z12 = false;
            if (ugcVideo6 == null || (belongToCollection = ugcVideo6.getBelongToCollection()) == null || (videoNum = belongToCollection.getVideoNum()) == null) {
                i11 = 0;
            } else {
                i11 = videoNum.intValue();
            }
            if (i11 <= 1) {
                uGCImmVideoDetailFragment.f68186d = null;
            }
            String str5 = uGCImmVideoDetailFragment.f68186d;
            if (str5 == null || str5.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (ugcVideo4 != null) {
                    i12 = ugcVideo4.videoUGCPosition();
                } else {
                    i12 = 1;
                }
                if (!(i12 <= 1 || (aVar = uGCImmVideoDetailFragment.f68201s) == null || (o02 = aVar.o0()) == null)) {
                    o02.d(true);
                }
            }
            UGCImmVideoDetailViewModel D0 = uGCImmVideoDetailFragment.D0();
            String str6 = uGCImmVideoDetailFragment.f68186d;
            if (str6 == null || str6.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            D0.b1(!z11);
            com.transsion.ugcvideodetail.adapter.a aVar3 = uGCImmVideoDetailFragment.f68201s;
            if (aVar3 != null) {
                aVar3.p(uGCImmVideo);
            }
            UGCVideo ugcVideo7 = uGCImmVideo.getUgcVideo();
            if (ugcVideo7 != null) {
                uGCImmVideoDetailFragment.g1(ugcVideo7);
            }
            ao.e mediaSource = uGCImmVideo.toMediaSource();
            if (mediaSource != null) {
                lo.f fVar2 = uGCImmVideoDetailFragment.f68199q;
                if (!(fVar2 == null || (a11 = fVar2.a()) == null)) {
                    z12 = a11.containsKey(mediaSource.e());
                }
                boolean z13 = z12;
                a.C0299a.f(aVar2, "UGCImmVideoDetail", "detailAddDataSource---- ,inPlayerList:" + z13, false, 4, (Object) null);
                if ((uGCImmVideoDetailFragment.f68198p || !z13) && (fVar = uGCImmVideoDetailFragment.f68199q) != null) {
                    fVar.addDataSource(mediaSource);
                }
                lo.f fVar3 = uGCImmVideoDetailFragment.f68199q;
                if (fVar3 != null) {
                    fVar3.prepare();
                }
                lo.f fVar4 = uGCImmVideoDetailFragment.f68199q;
                if (fVar4 != null) {
                    fVar4.play();
                }
            }
        }
    }

    public final String C0() {
        return this.f68186d;
    }

    public final String F0() {
        return this.f68197o;
    }

    public final String G0() {
        return this.f68196n;
    }

    public final String H0() {
        return this.f68195m;
    }

    public final String I0() {
        return this.f68194l;
    }

    /* renamed from: J0 */
    public f getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        f c11 = f.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final AppCompatImageView L0() {
        f fVar = (f) getMViewBinding();
        if (fVar != null) {
            return fVar.f76803c;
        }
        return null;
    }

    public final void Y0() {
        lo.f fVar = this.f68199q;
        if (fVar != null) {
            fVar.release();
        }
        com.transsion.ugcvideodetail.hepler.b bVar = this.f68203u;
        if (bVar != null) {
            bVar.g();
        }
        E0().x(this.H);
        Runnable runnable = this.f68205w;
        if (runnable != null) {
            this.f68204v.removeCallbacks(runnable);
        }
    }

    public final void b1(boolean z10) {
        this.f68207y = z10;
    }

    public final void c1(String str) {
        qv.m mVar;
        if (str != null && str.length() != 0) {
            this.f68206x = str;
            f fVar = (f) getMViewBinding();
            if (fVar != null && (mVar = fVar.f76804d) != null) {
                FrameLayout b11 = mVar.getRoot();
                Intrinsics.g(b11, "getRoot(...)");
                jg.c.k(b11);
                mVar.f76877c.setText("0%");
                E0().s(str, new b(this));
                Z0();
                i.f61672a.r("/ugc_video/immersive_detail", MapsKt.f(TuplesKt.a("dialog_name", "download_view")));
            }
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void hideLoading() {
        ProgressBar progressBar;
        qv.f fVar = (qv.f) getMViewBinding();
        if (!(fVar == null || (progressBar = fVar.f76805e) == null)) {
            jg.c.g(progressBar);
        }
        c cVar = this.F;
        cVar.removeMessages(cVar.b());
    }

    public void initListener() {
        E0().e(this.H);
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initViewData() {
        AppCompatImageView appCompatImageView;
        FrameLayout frameLayout;
        qv.m mVar;
        FrameLayout b11;
        qv.m mVar2;
        FrameLayout b12;
        qv.m mVar3;
        FrameLayout b13;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.f68208z = System.currentTimeMillis();
        initAdapter();
        O0();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        PagerLayoutManager pagerLayoutManager = new PagerLayoutManager(requireActivity);
        pagerLayoutManager.Y(true);
        this.f68202t = pagerLayoutManager;
        com.transsion.ugcvideodetail.hepler.b bVar = new com.transsion.ugcvideodetail.hepler.b(this, this.f68201s, this.f68199q, this.f68200r, this.f68202t);
        this.f68203u = bVar;
        PagerLayoutManager pagerLayoutManager2 = this.f68202t;
        if (pagerLayoutManager2 != null) {
            pagerLayoutManager2.Z(bVar);
        }
        qv.f fVar = (qv.f) getMViewBinding();
        if (!(fVar == null || (recyclerView2 = fVar.f76806f) == null)) {
            recyclerView2.setLayoutManager(this.f68202t);
        }
        qv.f fVar2 = (qv.f) getMViewBinding();
        if (!(fVar2 == null || (recyclerView = fVar2.f76806f) == null)) {
            recyclerView.setAdapter(this.f68201s);
        }
        qv.f fVar3 = (qv.f) getMViewBinding();
        if (!(fVar3 == null || (mVar3 = fVar3.f76804d) == null || (b13 = mVar3.getRoot()) == null)) {
            jg.c.g(b13);
        }
        qv.f fVar4 = (qv.f) getMViewBinding();
        if (!(fVar4 == null || (mVar2 = fVar4.f76804d) == null || (b12 = mVar2.getRoot()) == null)) {
            jg.c.e(b12);
        }
        qv.f fVar5 = (qv.f) getMViewBinding();
        if (!(fVar5 == null || (mVar = fVar5.f76804d) == null || (b11 = mVar.getRoot()) == null)) {
            b11.setOnClickListener(new h(this));
        }
        qv.f fVar6 = (qv.f) getMViewBinding();
        if (!(fVar6 == null || (frameLayout = fVar6.f76802b) == null)) {
            jg.c.e(frameLayout);
        }
        qv.f fVar7 = (qv.f) getMViewBinding();
        if (fVar7 != null && (appCompatImageView = fVar7.f76803c) != null) {
            appCompatImageView.setOnClickListener(new i(this));
        }
    }

    public void initViewModel() {
        D0().D().q(this.f68187e);
        D0().B().q(this.f68186d);
        D0().J().j(this, this.A);
        D0().I0().j(this, this.B);
        D0().R0().j(this, this.C);
        D0().O0().j(this, this.D);
        D0().d1(this.f68185c);
        D0().j0(this.f68194l);
        D0().h0(this.f68195m);
        D0().g0(this.f68196n);
        B0();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void logPause() {
        super.logPause();
        if (this.G != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.G;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.r(aVar, "Report", new String[]{"UGCImmVideoDetail fb log duration:" + elapsedRealtime}, false, 4, (Object) null);
            com.transsion.baselib.report.e.f1667a.n("UGCImmVideoDetailFragment", Long.valueOf(elapsedRealtime), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.G = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/ugc_video/immersive_detail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(ao.e eVar) {
        f.a.e(this, eVar);
        if (com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("KEY_UGC_IMM_VIDEO_AUTO_PLAY", false)) {
            x0();
        }
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        lo.f fVar;
        UGCImmVideoItemView f11;
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        super.onConnected(network, networkCapabilities);
        a.C0299a.f(lg.a.f27369a, "UGCImmVideoDetail", "onConnected", false, 4, (Object) null);
        T0();
        com.transsion.ugcvideodetail.hepler.b bVar = this.f68203u;
        if (!(bVar == null || (f11 = bVar.f()) == null)) {
            f11.onNetConnect();
        }
        if (this.E != null && (fVar = this.f68199q) != null) {
            fVar.prepare();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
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
        String str2;
        UGCImmVideoItemView f11;
        ao.e mediaSource;
        UGCImmVideo uGCImmVideo = this.f68188f;
        if (uGCImmVideo == null || (mediaSource = uGCImmVideo.toMediaSource()) == null) {
            str2 = null;
        } else {
            str2 = mediaSource.e();
        }
        if (Intrinsics.c(str, str2)) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.r(aVar, "UGCImmVideoDetail", new String[]{"onMediaItemTransition ：" + str + ",是当前视频，跳过"}, false, 4, (Object) null);
            return;
        }
        boolean z10 = com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("KEY_UGC_IMM_VIDEO_AUTO_PLAY", false);
        a.C0299a aVar2 = lg.a.f27369a;
        a.C0299a.f(aVar2, "UGCImmVideoDetail", "onMediaItemTransition autoPlay:" + z10 + ", uuid：" + str, false, 4, (Object) null);
        if (z10) {
            x0();
            com.transsion.ugcvideodetail.hepler.b bVar = this.f68203u;
            if (bVar != null && (f11 = bVar.f()) != null) {
                f11.onItemViewMediaItemTransition();
            }
        }
    }

    public void onPause() {
        UGCImmVideoItemView f11;
        super.onPause();
        com.transsion.ugcvideodetail.hepler.b bVar = this.f68203u;
        if (bVar != null && (f11 = bVar.f()) != null) {
            f11.onPagePause();
        }
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        this.E = playError;
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(ao.e eVar) {
        f.a.w(this, eVar);
        this.E = null;
    }

    public void onProgress(long j11, ao.e eVar) {
        f.a.y(this, j11, eVar);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onResume() {
        UGCImmVideoItemView f11;
        super.onResume();
        com.transsion.ugcvideodetail.hepler.b bVar = this.f68203u;
        if (bVar != null && (f11 = bVar.f()) != null) {
            f11.onPageResume();
        }
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onStop() {
        UGCImmVideoItemView f11;
        super.onStop();
        com.transsion.ugcvideodetail.hepler.b bVar = this.f68203u;
        if (bVar != null && (f11 = bVar.f()) != null) {
            f11.onPageStop();
        }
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
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(ao.e eVar) {
        f.a.I(this, eVar);
    }

    public void receiveArguments() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        super.receiveArguments();
        this.f68197o = i.f61672a.i();
        Bundle arguments = getArguments();
        String str8 = null;
        if (arguments != null) {
            str = arguments.getString("id");
        } else {
            str = null;
        }
        this.f68187e = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("collection_id");
        } else {
            str2 = null;
        }
        this.f68186d = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("subject_id");
        } else {
            str3 = null;
        }
        this.f68190h = str3;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str4 = arguments4.getString("ugcCategory");
        } else {
            str4 = null;
        }
        this.f68189g = str4;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str5 = arguments5.getString("ops");
        } else {
            str5 = null;
        }
        this.f68185c = str5;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            str6 = arguments6.getString("parent_video_id");
        } else {
            str6 = null;
        }
        this.f68196n = str6;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            str7 = arguments7.getString("tab_id");
        } else {
            str7 = null;
        }
        this.f68192j = str7;
        Bundle arguments8 = getArguments();
        boolean z10 = false;
        if (arguments8 != null) {
            z10 = arguments8.getBoolean("ugc_without_history", false);
        }
        this.f68191i = z10;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            str8 = arguments9.getString("from_opt_id");
        }
        this.f68193k = str8;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.j(this.f68197o);
        }
        a.C0299a.f(lg.a.f27369a, "UGCImmVideoDetail", "receiveArguments: collectionId:" + this.f68186d + ", ugcVideoId=" + this.f68187e + ", previousPageVideoId=" + this.f68196n, false, 4, (Object) null);
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public final void startLoading() {
        c cVar = this.F;
        if (!cVar.hasMessages(cVar.b())) {
            c cVar2 = this.F;
            cVar2.sendEmptyMessageDelayed(cVar2.b(), this.F.a());
        }
    }

    public void retryLoadData() {
    }
}
