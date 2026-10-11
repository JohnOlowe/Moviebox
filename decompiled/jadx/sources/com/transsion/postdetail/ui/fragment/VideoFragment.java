package com.transsion.postdetail.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.activity.u;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import aq.h;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.TnTextView;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.m;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.control.VideoPagerChangeControl;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.ui.fragment.preload.VideoDataLoader;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2;
import com.transsion.postdetail.ui.view.ImmVideoLoadMoreView;
import com.transsion.postdetail.ui.view.ImmVideoNoNetworkView;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.room.api.IAudioApi;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.web.api.WebConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import nh.n;
import so.r;
import uh.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ¡\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002¢\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0006J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\u0007H\u0002¢\u0006\u0004\b2\u0010\u0006J\u0017\u00105\u001a\u00020\u00022\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J!\u0010?\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u001a2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u001a2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020\u0007H\u0016¢\u0006\u0004\bB\u0010\u0006J\u000f\u0010C\u001a\u00020\u0007H\u0016¢\u0006\u0004\bC\u0010\u0006J\u000f\u0010D\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010\u0006J\u0017\u0010F\u001a\u00020\u00072\u0006\u0010E\u001a\u00020(H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0007H\u0016¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u00020\u0007H\u0016¢\u0006\u0004\bI\u0010\u0006J\u000f\u0010J\u001a\u00020\u0007H\u0016¢\u0006\u0004\bJ\u0010\u0006J\u0017\u0010L\u001a\u00020\u00072\u0006\u0010K\u001a\u000207H\u0016¢\u0006\u0004\bL\u0010:J\u000f\u0010M\u001a\u00020\u0007H\u0016¢\u0006\u0004\bM\u0010\u0006J\u0017\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00072\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bR\u0010QJ1\u0010X\u001a\u00020\u00072\u0006\u0010S\u001a\u00020#2\u0010\u0010U\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0T2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010[R\u0016\u0010]\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R$\u0010a\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\ba\u0010[\u001a\u0004\bb\u0010c\"\u0004\bd\u0010\u0010R\u0016\u0010e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010[R\u0016\u0010f\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010^R\u0016\u0010g\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010`R\u0016\u0010h\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010[R\u0018\u0010i\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010[R\u001b\u0010o\u001a\u00020j8BX\u0002¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001d\u0010t\u001a\u0004\u0018\u00010p8BX\u0002¢\u0006\f\n\u0004\bq\u0010l\u001a\u0004\br\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`R\u0018\u0010\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`R\u0018\u0010\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`R\u0018\u0010\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`R/\u0010\u0001\u001a\u0018\u0012\u0004\u0012\u00020-\u0018\u00010\u0001j\u000b\u0012\u0004\u0012\u00020-\u0018\u0001`\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`R\u0018\u0010\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`R\u0018\u0010\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010^R\u0018\u0010\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010^R\u0018\u0010\u0001\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010`R\u0018\u0010\u0001\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010^R#\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u00018\u0006¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u00030\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010 \u0001¨\u0006£\u0001"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/VideoFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lso/r;", "Lzm/e;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "initPlayer", "initAdapter", "initViewModel", "initBack", "initAudioListener", "", "postId", "removeVideoByPostId", "(Ljava/lang/String;)V", "observeRemoveVideo", "Lcom/transsion/moviedetailapi/bean/PostSubjectBean;", "subjectBean", "updateData", "(Lcom/transsion/moviedetailapi/bean/PostSubjectBean;)V", "showNotNetError", "showEmpty", "Landroid/content/Context;", "context", "Landroid/view/View;", "getEmptyView", "(Landroid/content/Context;)Landroid/view/View;", "getNotNetErrorView", "hideProgress", "showProgress", "loadMore", "loadData", "doLoadData", "", "it", "scrollToPosition", "(I)V", "itemType", "", "checkItemType", "(Ljava/lang/String;)Z", "localLogPause", "initAd", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "setPTParams", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "initNonAd", "showSettingDialog", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lso/r;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "onResume", "onPause", "hidden", "onHiddenChanged", "(Z)V", "logPause", "logResume", "onDestroy", "outState", "onSaveInstanceState", "onMemberStateChange", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "mPostId", "Ljava/lang/String;", "mItemType", "mTabId", "I", "fromComment", "Z", "tran_ops", "getTran_ops", "()Ljava/lang/String;", "setTran_ops", "mNextPage", "mPerPage", "videoLoadMore", "commentId", "pageFrom", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "mVideoViewModel$delegate", "Lkotlin/Lazy;", "getMVideoViewModel", "()Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "mVideoViewModel", "Lcom/transsion/room/api/IAudioApi;", "mAudioApi$delegate", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "mPagerLayoutManager", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "Lcom/transsion/postdetail/control/VideoPagerChangeControl;", "mPagerChangeControl", "Lcom/transsion/postdetail/control/VideoPagerChangeControl;", "Lcom/transsion/postdetail/ui/adapter/e;", "mAdapter", "Lcom/transsion/postdetail/ui/adapter/e;", "Lcom/transsion/player/orplayer/g;", "mOrPlayer", "Lcom/transsion/player/orplayer/g;", "Lcom/transsion/player/ui/ORPlayerView;", "mOrPlayerView", "Lcom/transsion/player/ui/ORPlayerView;", "isLoadingData", "isFirstLoadMore", "attachToMain", "needBackToRoom", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "downloadedShortsList", "Ljava/util/ArrayList;", "prioritizeDownloaded", "isFromDownloaded", "currentDownloadedIndex", "startDownloadedIndex", "hasShownOnlineToast", "savedCurrentIndex", "", "list", "Ljava/util/List;", "getList", "()Ljava/util/List;", "", "resumeTimeStamp", "J", "getResumeTimeStamp", "()J", "setResumeTimeStamp", "(J)V", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "Companion", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoFragment extends BaseFragment<r> implements zm.e, TRDialogListener {
    private static final String CURRENT_INDEX = "CURRENT_INDEX";
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String PAGE_NAME = "postdetail_video";
    private boolean attachToMain;
    private String commentId = "";
    private int currentDownloadedIndex;
    /* access modifiers changed from: private */
    public ArrayList<PostSubjectItem> downloadedShortsList;
    private boolean fromComment;
    /* access modifiers changed from: private */
    public boolean hasShownOnlineToast;
    private boolean isFirstLoadMore;
    /* access modifiers changed from: private */
    public boolean isFromDownloaded;
    private boolean isLoadingData;
    private final List<String> list;
    /* access modifiers changed from: private */
    public com.transsion.postdetail.ui.adapter.e mAdapter;
    private final Lazy mAudioApi$delegate;
    private String mItemType = "";
    private String mNextPage = "1";
    private g mOrPlayer;
    private ORPlayerView mOrPlayerView;
    /* access modifiers changed from: private */
    public VideoPagerChangeControl mPagerChangeControl;
    private PagerLayoutManager mPagerLayoutManager;
    private int mPerPage = 5;
    private String mPostId = "";
    private int mTabId;
    private final Lazy mVideoViewModel$delegate;
    /* access modifiers changed from: private */
    public boolean needBackToRoom;
    private String pageFrom;
    private boolean prioritizeDownloaded;
    private long resumeTimeStamp;
    private int savedCurrentIndex;
    /* access modifiers changed from: private */
    public int startDownloadedIndex;
    private String tran_ops;
    private BiddingListManager v3ListManager;
    private boolean videoLoadMore;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ VideoFragment b(a aVar, String str, String str2, Integer num, boolean z10, boolean z11, String str3, boolean z12, String str4, String str5, boolean z13, ArrayList arrayList, boolean z14, boolean z15, int i11, Object obj) {
            boolean z16;
            String str6;
            boolean z17;
            String str7;
            String str8;
            boolean z18;
            ArrayList arrayList2;
            boolean z19;
            boolean z20;
            int i12 = i11;
            if ((i12 & 16) != 0) {
                z16 = true;
            } else {
                z16 = z11;
            }
            if ((i12 & 32) != 0) {
                str6 = "";
            } else {
                str6 = str3;
            }
            if ((i12 & 64) != 0) {
                z17 = false;
            } else {
                z17 = z12;
            }
            if ((i12 & 128) != 0) {
                str7 = "";
            } else {
                str7 = str4;
            }
            if ((i12 & 256) != 0) {
                str8 = null;
            } else {
                str8 = str5;
            }
            if ((i12 & 512) != 0) {
                z18 = false;
            } else {
                z18 = z13;
            }
            if ((i12 & 1024) != 0) {
                arrayList2 = null;
            } else {
                arrayList2 = arrayList;
            }
            if ((i12 & 2048) != 0) {
                z19 = false;
            } else {
                z19 = z14;
            }
            if ((i12 & 4096) != 0) {
                z20 = false;
            } else {
                z20 = z15;
            }
            return aVar.a(str, str2, num, z10, z16, str6, z17, str7, str8, z18, arrayList2, z19, z20);
        }

        public final VideoFragment a(String str, String str2, Integer num, boolean z10, boolean z11, String str3, boolean z12, String str4, String str5, boolean z13, ArrayList arrayList, boolean z14, boolean z15) {
            int i11;
            String str6 = str;
            String str7 = str5;
            VideoFragment videoFragment = new VideoFragment();
            if (str6 == null || str.length() == 0) {
                VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV2 = new VideoImmersiveDataLoaderV2(str7, "0", "1", 8);
                i11 = qm.e.f62997a.c(videoImmersiveDataLoaderV2);
            } else {
                VideoDataLoader videoDataLoader = new VideoDataLoader(str6);
                i11 = qm.e.f62997a.c(videoDataLoader);
            }
            videoFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("id", str6), TuplesKt.a("item_type", str2), TuplesKt.a("tab_id", num), TuplesKt.a("video_load_more", Boolean.valueOf(z10)), TuplesKt.a("from_comment", Boolean.valueOf(z11)), TuplesKt.a("rec_ops", str3), TuplesKt.a("attach_to_main", Boolean.valueOf(z12)), TuplesKt.a("yy_preload_id", Integer.valueOf(i11)), TuplesKt.a("comment_id", str4), TuplesKt.a(WebConstants.PAGE_FROM, str7), TuplesKt.a("need_back_to_room", Boolean.valueOf(z13)), TuplesKt.a("downloaded_shorts_list", arrayList), TuplesKt.a("prioritize_downloaded", Boolean.valueOf(z14)), TuplesKt.a("is_from_downloaded", Boolean.valueOf(z15))));
            return videoFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VideoFragment f58530a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(VideoFragment videoFragment) {
            super(true);
            this.f58530a = videoFragment;
        }

        public void handleOnBackPressed() {
            if (this.f58530a.needBackToRoom) {
                h.i(h.f50200a, (String) null, (String) null, (String) null, false, 15, (Object) null);
            }
            FragmentActivity activity = this.f58530a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* compiled from: source */
    public static final class c implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VideoFragment f58531a;

        c(VideoFragment videoFragment) {
            this.f58531a = videoFragment;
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
                com.transsion.postdetail.ui.fragment.VideoFragment r2 = r1.f58531a
                com.transsion.postdetail.viewmodel.PostDetailViewModel r2 = r2.getMVideoViewModel()
                androidx.lifecycle.LiveData r2 = r2.v()
                java.lang.Object r2 = r2.f()
                com.transsion.moviedetailapi.bean.PostSubjectBean r2 = (com.transsion.moviedetailapi.bean.PostSubjectBean) r2
                if (r2 != 0) goto L_0x0022
                com.transsion.postdetail.ui.fragment.VideoFragment r2 = r1.f58531a
                r2.loadData()
                goto L_0x003f
            L_0x0022:
                com.transsion.postdetail.ui.fragment.VideoFragment r2 = r1.f58531a
                com.transsion.postdetail.ui.adapter.e r2 = r2.mAdapter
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
                com.transsion.postdetail.ui.fragment.VideoFragment r2 = r1.f58531a
                r2.loadMore()
            L_0x003f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.VideoFragment.c.onConnected(android.net.Network, android.net.NetworkCapabilities):void");
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    public static final class d extends VideoPagerChangeControl {

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ VideoFragment f58532p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(VideoFragment videoFragment, boolean z10, com.transsion.postdetail.ui.adapter.e eVar, g gVar, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager, String str) {
            super(videoFragment, z10, eVar, gVar, oRPlayerView, pagerLayoutManager, str);
            this.f58532p = videoFragment;
        }

        public void f(int i11, boolean z10, View view) {
            int i12;
            int i13;
            super.f(i11, z10, view);
            if (this.f58532p.isFromDownloaded) {
                ArrayList access$getDownloadedShortsList$p = this.f58532p.downloadedShortsList;
                if (access$getDownloadedShortsList$p != null) {
                    i12 = access$getDownloadedShortsList$p.size();
                } else {
                    i12 = 0;
                }
                if (this.f58532p.startDownloadedIndex >= 0) {
                    i13 = i12 - this.f58532p.startDownloadedIndex;
                } else {
                    i13 = 0;
                }
                if (i13 <= 0 || i11 < i13) {
                    this.f58532p.hasShownOnlineToast = false;
                } else if (!this.f58532p.hasShownOnlineToast) {
                    this.f58532p.hasShownOnlineToast = true;
                    m.a(R$string.shorts_view_online_content);
                    com.transsion.baselib.helper.a.f52514a.c(VideoFragment.PAGE_NAME, "online");
                }
            }
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private long f58533a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ VideoFragment f58534b;

        e(VideoFragment videoFragment) {
            this.f58534b = videoFragment;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            int i12;
            List<Object> data;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (this.f58534b.isFromDownloaded && !nh.m.f34545a.e() && i11 != 0) {
                VideoPagerChangeControl access$getMPagerChangeControl$p = this.f58534b.mPagerChangeControl;
                int i13 = 0;
                if (access$getMPagerChangeControl$p != null) {
                    i12 = access$getMPagerChangeControl$p.h();
                } else {
                    i12 = 0;
                }
                com.transsion.postdetail.ui.adapter.e access$getMAdapter$p = this.f58534b.mAdapter;
                if (!(access$getMAdapter$p == null || (data = access$getMAdapter$p.getData()) == null)) {
                    i13 = data.size();
                }
                boolean canScrollVertically = recyclerView.canScrollVertically(1);
                if (i12 >= i13 - 1 && !canScrollVertically) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - this.f58533a > 2000) {
                        this.f58533a = currentTimeMillis;
                        m.e(R$string.shorts_no_more_downloaded);
                        com.transsion.baselib.helper.a.f52514a.c(VideoFragment.PAGE_NAME, OfflineConstantsKt.OFFLINE);
                    }
                }
            }
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58535a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58535a = function1;
        }

        public final Function a() {
            return this.f58535a;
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
            this.f58535a.invoke(obj);
        }
    }

    public VideoFragment() {
        VideoFragment$special$$inlined$viewModels$default$1 videoFragment$special$$inlined$viewModels$default$1 = new VideoFragment$special$$inlined$viewModels$default$1(this);
        this.mVideoViewModel$delegate = FragmentViewModelLazyKt.a(this, Reflection.b(PostDetailViewModel.class), new VideoFragment$special$$inlined$viewModels$default$2(videoFragment$special$$inlined$viewModels$default$1), new VideoFragment$special$$inlined$viewModels$default$3(videoFragment$special$$inlined$viewModels$default$1, this));
        this.mAudioApi$delegate = LazyKt.b(new l6());
        this.isFirstLoadMore = true;
        this.currentDownloadedIndex = -1;
        this.savedCurrentIndex = -1;
        this.list = CollectionsKt.e(PostItemType.SUBJECT.getValue());
    }

    private final boolean checkItemType(String str) {
        return this.list.contains(str);
    }

    private final void doLoadData() {
        int i11;
        ArrayList<PostSubjectItem> arrayList;
        if (!this.isLoadingData) {
            if (this.prioritizeDownloaded && (arrayList = this.downloadedShortsList) != null && !arrayList.isEmpty()) {
                int i12 = this.currentDownloadedIndex + 1;
                this.currentDownloadedIndex = i12;
                ArrayList<PostSubjectItem> arrayList2 = this.downloadedShortsList;
                Intrinsics.e(arrayList2);
                if (i12 < arrayList2.size()) {
                    ArrayList<PostSubjectItem> arrayList3 = this.downloadedShortsList;
                    Intrinsics.e(arrayList3);
                    PostSubjectItem postSubjectItem = arrayList3.get(this.currentDownloadedIndex);
                    Intrinsics.g(postSubjectItem, "get(...)");
                    updateData(new PostSubjectBean(CollectionsKt.q(postSubjectItem), (Pager) null, (Subject) null, (Group) null));
                    return;
                }
                this.prioritizeDownloaded = false;
            }
            this.isLoadingData = true;
            PostDetailViewModel mVideoViewModel = getMVideoViewModel();
            String str = this.mPostId;
            int i13 = this.mTabId;
            String str2 = this.mNextPage;
            int i14 = this.mPerPage;
            boolean z10 = this.videoLoadMore;
            if (!this.attachToMain || !(str == null || str.length() == 0)) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            mVideoViewModel.u(str, i13, str2, i14, z10, i11);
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
        defaultView.setBtnClickListener(new w5(this, defaultView));
        defaultView.setVisibility(0);
        return defaultView;
    }

    /* access modifiers changed from: private */
    public static final void getEmptyView$lambda$25$lambda$24(VideoFragment videoFragment, DefaultView defaultView, View view) {
        videoFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi) this.mAudioApi$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final PostDetailViewModel getMVideoViewModel() {
        return (PostDetailViewModel) this.mVideoViewModel$delegate.getValue();
    }

    private final View getNotNetErrorView(Context context) {
        ImmVideoNoNetworkView immVideoNoNetworkView = new ImmVideoNoNetworkView(context);
        jg.c.e(immVideoNoNetworkView);
        immVideoNoNetworkView.retry(new z5(immVideoNoNetworkView, this));
        immVideoNoNetworkView.goToSetting(new a6());
        com.tn.lib.view.r.a(PAGE_NAME);
        return immVideoNoNetworkView;
    }

    /* access modifiers changed from: private */
    public static final Unit getNotNetErrorView$lambda$28$lambda$26(ImmVideoNoNetworkView immVideoNoNetworkView, VideoFragment videoFragment) {
        jg.c.g(immVideoNoNetworkView);
        videoFragment.showProgress();
        videoFragment.loadData();
        com.tn.lib.view.r.b(PAGE_NAME);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit getNotNetErrorView$lambda$28$lambda$27() {
        com.tn.lib.view.r.c(PAGE_NAME);
        return Unit.f74408a;
    }

    private final void hideProgress() {
        ProgressBar progressBar;
        r rVar = (r) getMViewBinding();
        if (rVar != null && (progressBar = rVar.f63531d) != null) {
            jg.c.g(progressBar);
        }
    }

    private final void initAd() {
        RecyclerView recyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        this.v3ListManager = biddingListManager;
        r rVar = (r) getMViewBinding();
        if (rVar != null) {
            recyclerView = rVar.f63532e;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        BiddingListManager biddingListManager2 = this.v3ListManager;
        if (biddingListManager2 != null) {
            biddingListManager2.A(v.a(this));
        }
        BiddingListManager biddingListManager3 = this.v3ListManager;
        if (biddingListManager3 != null) {
            biddingListManager3.G("VideoForYouListScene");
        }
        BiddingListManager biddingListManager4 = this.v3ListManager;
        if (biddingListManager4 != null) {
            biddingListManager4.z(new c6(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initAd$lambda$34(VideoFragment videoFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        VideoFragment videoFragment2 = videoFragment;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "current");
        if (biddingNativeManager2 != null) {
            PostSubjectItem postSubjectItem = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
            postSubjectItem.setNonAdDelegate(biddingNativeManager2);
            com.transsion.postdetail.ui.adapter.e eVar = videoFragment2.mAdapter;
            if (eVar == null || (data = eVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 <= i12) {
                com.transsion.postdetail.ui.adapter.e eVar2 = videoFragment2.mAdapter;
                if (eVar2 != null) {
                    eVar2.n(i13, postSubjectItem);
                }
            } else {
                com.transsion.postdetail.ui.adapter.e eVar3 = videoFragment2.mAdapter;
                if (eVar3 != null) {
                    eVar3.n(i12, postSubjectItem);
                }
            }
        }
        return Unit.f74408a;
    }

    private final void initAdapter() {
        ArrayList arrayList = new ArrayList();
        boolean z10 = this.videoLoadMore;
        String str = this.mPostId;
        String str2 = this.mItemType;
        boolean z11 = this.attachToMain;
        String str3 = this.commentId;
        String str4 = this.pageFrom;
        if (str4 == null) {
            str4 = "";
        }
        com.transsion.postdetail.ui.adapter.e eVar = new com.transsion.postdetail.ui.adapter.e(arrayList, this, z10, str, str2, z11, str3, str4, this.isFromDownloaded);
        eVar.h0().z(this.videoLoadMore);
        if (this.videoLoadMore) {
            eVar.h0().C(new ImmVideoLoadMoreView());
            eVar.h0().z(true);
            eVar.h0().y(true);
            eVar.h0().E(2);
            eVar.h0().D(new b6(this));
        }
        this.mAdapter = eVar;
    }

    /* access modifiers changed from: private */
    public static final void initAdapter$lambda$7$lambda$6(VideoFragment videoFragment) {
        boolean z10;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ArrayList<PostSubjectItem> arrayList;
        boolean e11 = nh.m.f34545a.e();
        if (!videoFragment.prioritizeDownloaded || (arrayList = videoFragment.downloadedShortsList) == null || arrayList.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!e11 && !z10) {
            r rVar = (r) videoFragment.getMViewBinding();
            if (rVar != null && (recyclerView2 = rVar.f63532e) != null) {
                recyclerView2.postDelayed(new g6(videoFragment), 500);
            }
        } else if (videoFragment.isFirstLoadMore) {
            videoFragment.isFirstLoadMore = false;
            videoFragment.loadMore();
        } else {
            r rVar2 = (r) videoFragment.getMViewBinding();
            if (rVar2 != null && (recyclerView = rVar2.f63532e) != null) {
                recyclerView.postDelayed(new f6(videoFragment), 500);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void initAdapter$lambda$7$lambda$6$lambda$4(VideoFragment videoFragment) {
        videoFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void initAdapter$lambda$7$lambda$6$lambda$5(VideoFragment videoFragment) {
        r6.f h02;
        videoFragment.isLoadingData = false;
        com.transsion.postdetail.ui.adapter.e eVar = videoFragment.mAdapter;
        if (eVar != null && (h02 = eVar.h0()) != null) {
            h02.v();
        }
    }

    private final void initAudioListener() {
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.pause();
        }
    }

    private final void initBack() {
        ViewGroup.LayoutParams layoutParams;
        AppCompatImageView appCompatImageView;
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView2;
        r rVar;
        AppCompatImageView appCompatImageView3;
        AppCompatImageView appCompatImageView4;
        ConstraintLayout constraintLayout;
        r rVar2 = (r) getMViewBinding();
        if (rVar2 == null || (constraintLayout = rVar2.f63533f) == null) {
            layoutParams = null;
        } else {
            layoutParams = constraintLayout.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).topMargin = com.blankj.utilcode.util.d.c();
        r rVar3 = (r) getMViewBinding();
        if (!(rVar3 == null || (appCompatImageView4 = rVar3.f63530c) == null)) {
            appCompatImageView4.setOnClickListener(new x5(this));
        }
        if (!(!this.isFromDownloaded || (rVar = (r) getMViewBinding()) == null || (appCompatImageView3 = rVar.f63530c) == null)) {
            jg.c.g(appCompatImageView3);
        }
        if (this.mPostId.length() == 0) {
            r rVar4 = (r) getMViewBinding();
            if (rVar4 != null && (appCompatImageView2 = rVar4.f63529b) != null) {
                jg.c.g(appCompatImageView2);
                return;
            }
            return;
        }
        r rVar5 = (r) getMViewBinding();
        if (!(rVar5 == null || (tnTextView = rVar5.f63534g) == null)) {
            jg.c.g(tnTextView);
        }
        r rVar6 = (r) getMViewBinding();
        if (!(rVar6 == null || (appCompatImageView = rVar6.f63529b) == null)) {
            appCompatImageView.setOnClickListener(new y5(this));
        }
        requireActivity().getOnBackPressedDispatcher().i(this, new b(this));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.transsion.moviedetailapi.bean.PostSubjectItem} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void initBack$lambda$14(com.transsion.postdetail.ui.fragment.VideoFragment r8, android.view.View r9) {
        /*
            com.transsion.baseui.util.c r0 = com.transsion.baseui.util.c.f52699a
            int r9 = r9.getId()
            r1 = 500(0x1f4, double:2.47E-321)
            boolean r9 = r0.a(r9, r1)
            if (r9 == 0) goto L_0x000f
            return
        L_0x000f:
            com.transsion.shorttv.base.pager.PagerLayoutManager r9 = r8.mPagerLayoutManager
            r0 = 0
            if (r9 == 0) goto L_0x003f
            android.view.View r9 = r9.T()
            if (r9 == 0) goto L_0x003f
            com.transsion.shorttv.base.pager.PagerLayoutManager r1 = r8.mPagerLayoutManager
            if (r1 == 0) goto L_0x0027
            int r9 = r1.getPosition(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L_0x0028
        L_0x0027:
            r9 = r0
        L_0x0028:
            if (r9 == 0) goto L_0x003f
            int r9 = r9.intValue()
            com.transsion.postdetail.ui.adapter.e r1 = r8.mAdapter
            if (r1 == 0) goto L_0x003f
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L_0x003f
            java.lang.Object r9 = kotlin.collections.CollectionsKt.l0(r1, r9)
            r0 = r9
            com.transsion.moviedetailapi.bean.PostSubjectItem r0 = (com.transsion.moviedetailapi.bean.PostSubjectItem) r0
        L_0x003f:
            if (r0 == 0) goto L_0x0085
            java.lang.String r2 = r0.getPostId()
            if (r2 != 0) goto L_0x0048
            goto L_0x0085
        L_0x0048:
            com.transsion.moviedetailapi.bean.User r9 = r0.getUser()
            if (r9 == 0) goto L_0x0057
            java.lang.String r9 = r9.getUserId()
            if (r9 != 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r3 = r9
            goto L_0x005a
        L_0x0057:
            java.lang.String r9 = ""
            goto L_0x0055
        L_0x005a:
            com.transsion.postdetail.helper.a r9 = com.transsion.postdetail.helper.a.f57755a
            java.lang.String r1 = "postdetail_video"
            java.lang.String r4 = r8.pageFrom
            r9.l(r0, r1, r4)
            com.transsion.postdetail.helper.NegativeFeedbackHelper r1 = com.transsion.postdetail.helper.NegativeFeedbackHelper.f57738a
            android.content.Context r4 = r8.requireContext()
            java.lang.String r9 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r9)
            androidx.lifecycle.u r9 = r8.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.Intrinsics.g(r9, r0)
            androidx.lifecycle.LifecycleCoroutineScope r5 = androidx.lifecycle.v.a(r9)
            com.transsion.postdetail.ui.fragment.h6 r7 = new com.transsion.postdetail.ui.fragment.h6
            r7.<init>(r8, r2)
            java.lang.String r6 = "postdetail_video"
            r1.k(r2, r3, r4, r5, r6, r7)
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.VideoFragment.initBack$lambda$14(com.transsion.postdetail.ui.fragment.VideoFragment, android.view.View):void");
    }

    /* access modifiers changed from: private */
    public static final Unit initBack$lambda$14$lambda$13(VideoFragment videoFragment, String str) {
        videoFragment.removeVideoByPostId(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void initBack$lambda$15(VideoFragment videoFragment, View view) {
        if (videoFragment.needBackToRoom) {
            h.i(h.f50200a, (String) null, (String) null, (String) null, false, 15, (Object) null);
        }
        videoFragment.requireActivity().finish();
    }

    private final void initPlayer() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        this.mOrPlayer = new g.a(requireContext).b(new bo.d((RenderType) null, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, true, false, false, false, (String) null, 126975, (DefaultConstructorMarker) null)).a();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        ORPlayerView oRPlayerView = new ORPlayerView(requireActivity, RenderType.TEXTURE_VIEW);
        this.mOrPlayerView = oRPlayerView;
        g gVar = this.mOrPlayer;
        if (gVar != null) {
            gVar.setTextureView(oRPlayerView.getTextureView());
        }
        g gVar2 = this.mOrPlayer;
        if (gVar2 != null) {
            gVar2.setLooping(true);
        }
    }

    private final void initViewModel() {
        getMVideoViewModel().v().j(this, new f(new i6(this)));
        getMVideoViewModel().t().j(this, new f(new j6(this)));
        if (this.attachToMain) {
            ImmVideoHelper.f57729h.a().i().j(this, new f(new k6(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$10(VideoFragment videoFragment, List list2) {
        Collection collection = list2;
        if (collection == null || collection.isEmpty()) {
            videoFragment.showProgress();
            videoFragment.loadData();
        } else {
            a.C0299a aVar = lg.a.f27369a;
            String title = ((PostSubjectItem) list2.get(0)).getTitle();
            a.C0299a.f(aVar, PAGE_NAME, "get cache " + title, false, 4, (Object) null);
            videoFragment.updateData(new PostSubjectBean(CollectionsKt.U0(list2), (Pager) null, (Subject) null, (Group) null));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$8(VideoFragment videoFragment, PostSubjectBean postSubjectBean) {
        r6.f h02;
        com.transsion.postdetail.ui.adapter.e eVar;
        r6.f h03;
        List<Object> data;
        videoFragment.isLoadingData = false;
        if (postSubjectBean == null) {
            com.transsion.postdetail.ui.adapter.e eVar2 = videoFragment.mAdapter;
            if (eVar2 == null || (data = eVar2.getData()) == null || data.size() != 0) {
                com.transsion.postdetail.ui.adapter.e eVar3 = videoFragment.mAdapter;
                if (!(eVar3 == null || (h02 = eVar3.h0()) == null || !h02.r() || (eVar = videoFragment.mAdapter) == null || (h03 = eVar.h0()) == null)) {
                    h03.v();
                }
            } else if (nh.m.f34545a.e()) {
                videoFragment.showEmpty();
            } else {
                videoFragment.showNotNetError();
            }
        } else {
            hj.b logViewConfig = videoFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            videoFragment.updateData(postSubjectBean);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$9(VideoFragment videoFragment, String str) {
        String str2;
        if (TextUtils.equals("0", str)) {
            ty.b.f77254a.a().e(videoFragment.mPostId);
            FragmentActivity activity = videoFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            b.a aVar = uh.b.f35468a;
            FragmentActivity activity2 = videoFragment.getActivity();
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
    public final void loadData() {
        doLoadData();
    }

    /* access modifiers changed from: private */
    public final void loadMore() {
        loadData();
    }

    private final void localLogPause() {
        long j11;
        HashMap g11;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            j11 = logViewConfig.h();
        } else {
            j11 = 0;
        }
        long j12 = elapsedRealtime - j11;
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null && (g11 = logViewConfig2.g()) != null) {
            String str = (String) g11.put("post_duration", String.valueOf(j12));
        }
    }

    /* access modifiers changed from: private */
    public static final IAudioApi mAudioApi_delegate$lambda$0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    private final void observeRemoveVideo() {
        getMVideoViewModel().C().j(this, new f(new e6(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit observeRemoveVideo$lambda$18(VideoFragment videoFragment, Integer num) {
        RecyclerView recyclerView;
        try {
            if (num.intValue() >= 0) {
                VideoPagerChangeControl videoPagerChangeControl = videoFragment.mPagerChangeControl;
                if (videoPagerChangeControl != null) {
                    videoPagerChangeControl.n();
                }
                com.transsion.postdetail.ui.adapter.e eVar = videoFragment.mAdapter;
                if (eVar != null) {
                    Intrinsics.e(num);
                    eVar.G0(num.intValue());
                }
                r rVar = (r) videoFragment.getMViewBinding();
                if (!(rVar == null || (recyclerView = rVar.f63532e) == null)) {
                    recyclerView.post(new d6(videoFragment, num));
                }
            }
        } catch (Throwable unused) {
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void observeRemoveVideo$lambda$18$lambda$17(VideoFragment videoFragment, Integer num) {
        RecyclerView.b0 b0Var;
        RecyclerView recyclerView;
        Integer num2;
        r rVar = (r) videoFragment.getMViewBinding();
        View view = null;
        if (rVar == null || (recyclerView = rVar.f63532e) == null) {
            b0Var = null;
        } else {
            com.transsion.postdetail.ui.adapter.e eVar = videoFragment.mAdapter;
            if (eVar != null) {
                int a02 = eVar.a0();
                Intrinsics.e(num);
                num2 = Integer.valueOf(a02 + num.intValue());
            } else {
                num2 = num;
            }
            Intrinsics.e(num2);
            b0Var = recyclerView.findViewHolderForAdapterPosition(num2.intValue());
        }
        VideoPagerChangeControl videoPagerChangeControl = videoFragment.mPagerChangeControl;
        if (videoPagerChangeControl != null) {
            Intrinsics.e(num);
            int intValue = num.intValue();
            if (b0Var != null) {
                view = b0Var.itemView;
            }
            videoPagerChangeControl.f(intValue, true, view);
        }
    }

    private final void removeVideoByPostId(String str) {
        List<Object> data;
        com.transsion.postdetail.ui.adapter.e eVar = this.mAdapter;
        int i11 = -1;
        if (eVar != null && (data = eVar.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), str)) {
                    i11 = i12;
                    break;
                } else {
                    i12++;
                }
            }
        }
        if (i11 >= 0) {
            getMVideoViewModel().C().q(Integer.valueOf(i11));
            NegativeFeedbackHelper.f57738a.i(str);
        }
    }

    private final void scrollToPosition(int i11) {
        int i12;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<Object> data;
        com.transsion.postdetail.ui.adapter.e eVar = this.mAdapter;
        if (eVar == null || (data = eVar.getData()) == null) {
            i12 = 0;
        } else {
            i12 = data.size();
        }
        if (i12 > i11) {
            r rVar = (r) getMViewBinding();
            if (!(rVar == null || (recyclerView2 = rVar.f63532e) == null)) {
                recyclerView2.scrollToPosition(i11);
            }
            r rVar2 = (r) getMViewBinding();
            if (rVar2 != null && (recyclerView = rVar2.f63532e) != null) {
                recyclerView.post(new v5(this, i11));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void scrollToPosition$lambda$31(VideoFragment videoFragment, int i11) {
        PagerLayoutManager pagerLayoutManager = videoFragment.mPagerLayoutManager;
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
                        a.C0299a.r(aVar, "ImmVideoPlayer", new String[]{"initView， scrollToPosition ：" + i11}, false, 4, (Object) null);
                        VideoPagerChangeControl videoPagerChangeControl = videoFragment.mPagerChangeControl;
                        if (videoPagerChangeControl != null) {
                            videoPagerChangeControl.f(i11, true, childAt);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            a.C0299a aVar2 = lg.a.f27369a;
            a.C0299a.r(aVar2, "ImmVideoPlayer", new String[]{"initView2， scrollToPosition ：" + i11}, false, 4, (Object) null);
            VideoPagerChangeControl videoPagerChangeControl2 = videoFragment.mPagerChangeControl;
            if (videoPagerChangeControl2 != null) {
                videoPagerChangeControl2.f(i11, true, T);
            }
        }
    }

    private final void setPTParams(PostSubjectItem postSubjectItem) {
        HashMap g11;
        HashMap g12;
        String str;
        HashMap g13;
        String str2;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null) {
            logViewConfig2.n(postSubjectItem.getRec_ops());
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            Media media = postSubjectItem.getMedia();
            if (media == null || (str2 = media.getMediaType()) == null) {
                str2 = "";
            }
            g13.put("post_media_type", str2);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        Boolean bool = null;
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            Subject subject = postSubjectItem.getSubject();
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            g12.put("subject_id", str);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (logViewConfig5 != null && (g11 = logViewConfig5.g()) != null) {
            Subject subject2 = postSubjectItem.getSubject();
            if (subject2 != null) {
                bool = subject2.getHasResource();
            }
            g11.put("has_resource", String.valueOf(bool));
        }
    }

    private final void showEmpty() {
        com.transsion.postdetail.ui.adapter.e eVar;
        List<Object> data;
        hideProgress();
        com.transsion.postdetail.ui.adapter.e eVar2 = this.mAdapter;
        if (eVar2 == null || (data = eVar2.getData()) == null || !(!data.isEmpty())) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View emptyView = getEmptyView(requireContext);
            if (emptyView != null && (eVar = this.mAdapter) != null) {
                eVar.Y0(emptyView);
            }
        }
    }

    private final void showNotNetError() {
        com.transsion.postdetail.ui.adapter.e eVar;
        TnTextView tnTextView;
        List<Object> data;
        hideProgress();
        com.transsion.postdetail.ui.adapter.e eVar2 = this.mAdapter;
        if (eVar2 == null || (data = eVar2.getData()) == null || !(!data.isEmpty())) {
            r rVar = (r) getMViewBinding();
            if (!(rVar == null || (tnTextView = rVar.f63534g) == null)) {
                jg.c.g(tnTextView);
            }
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View notNetErrorView = getNotNetErrorView(requireContext);
            if (notNetErrorView != null && (eVar = this.mAdapter) != null) {
                eVar.Y0(notNetErrorView);
            }
        }
    }

    private final void showProgress() {
        ProgressBar progressBar;
        r rVar = (r) getMViewBinding();
        if (rVar != null && (progressBar = rVar.f63531d) != null) {
            jg.c.k(progressBar);
        }
    }

    private final void showSettingDialog() {
        String str = "\"" + Utils.a().getString(com.transsion.baseui.R$string.base_app_name) + "\"";
        String string = Utils.a().getString(com.transsion.ninegridview.R$string.permission_deny_down_tip, new Object[]{str, "\"" + Utils.a().getString(com.transsion.ninegridview.R$string.system_settings) + "\""});
        Intrinsics.g(string, "getString(...)");
        TRDialog.a g11 = new TRDialog.a().g(string);
        String string2 = Utils.a().getString(com.transsion.ninegridview.R$string.cancel);
        Intrinsics.g(string2, "getString(...)");
        TRDialog.a e11 = g11.e(string2);
        String string3 = Utils.a().getString(com.transsion.ninegridview.R$string.system_settings);
        Intrinsics.g(string3, "getString(...)");
        e11.j(string3).f(this).a().show(getChildFragmentManager(), "settings");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a5, code lost:
        if (r6.intValue() != r7) goto L_0x00a8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void updateData(com.transsion.moviedetailapi.bean.PostSubjectBean r15) {
        /*
            r14 = this;
            r14.hideProgress()
            com.transsion.moviedetailapi.bean.Pager r0 = r15.getPager()
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = r0.getNextPage()
            if (r0 != 0) goto L_0x0011
        L_0x000f:
            java.lang.String r0 = "1"
        L_0x0011:
            r14.mNextPage = r0
            java.util.List r0 = r15.getItems()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0102
            java.util.Iterator r3 = r0.iterator()
        L_0x001f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0052
            java.lang.Object r4 = r3.next()
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = (com.transsion.moviedetailapi.bean.PostSubjectItem) r4
            com.transsion.moviedetailapi.bean.Media r5 = r4.getMedia()
            if (r5 == 0) goto L_0x0036
            java.util.List r5 = r5.getVideo()
            goto L_0x0037
        L_0x0036:
            r5 = r2
        L_0x0037:
            if (r5 == 0) goto L_0x004e
            com.transsion.moviedetailapi.bean.Media r4 = r4.getMedia()
            if (r4 == 0) goto L_0x0044
            java.util.List r4 = r4.getVideo()
            goto L_0x0045
        L_0x0044:
            r4 = r2
        L_0x0045:
            kotlin.jvm.internal.Intrinsics.e(r4)
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x001f
        L_0x004e:
            r3.remove()
            goto L_0x001f
        L_0x0052:
            com.transsion.postdetail.ui.adapter.e r3 = r14.mAdapter
            if (r3 == 0) goto L_0x005b
            java.util.List r3 = r3.getData()
            goto L_0x005c
        L_0x005b:
            r3 = r2
        L_0x005c:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r3 == 0) goto L_0x00d8
            r5 = r3
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r1
            if (r5 != r1) goto L_0x00d8
            java.lang.Object r5 = kotlin.collections.CollectionsKt.k0(r3)
            com.transsion.moviedetailapi.bean.PostSubjectItem r5 = (com.transsion.moviedetailapi.bean.PostSubjectItem) r5
            if (r5 == 0) goto L_0x0078
            r14.setPTParams(r5)
        L_0x0078:
            java.util.Iterator r0 = r0.iterator()
        L_0x007c:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x00dd
            java.lang.Object r5 = r0.next()
            com.transsion.moviedetailapi.bean.PostSubjectItem r5 = (com.transsion.moviedetailapi.bean.PostSubjectItem) r5
            boolean r6 = r3.contains(r5)
            if (r6 == 0) goto L_0x00d4
            com.transsion.moviedetailapi.bean.Subject r6 = r5.getSubject()
            if (r6 == 0) goto L_0x00a8
            java.lang.Integer r6 = r6.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r7 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r7 = r7.getValue()
            if (r6 != 0) goto L_0x00a1
            goto L_0x00a8
        L_0x00a1:
            int r6 = r6.intValue()
            if (r6 != r7) goto L_0x00a8
            goto L_0x00d4
        L_0x00a8:
            lg.a$a r8 = lg.a.f27369a
            java.lang.String r6 = r5.getTitle()
            java.lang.String r5 = r5.getPostId()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "find same item title..."
            r7.append(r9)
            r7.append(r6)
            java.lang.String r6 = " id  "
            r7.append(r6)
            r7.append(r5)
            java.lang.String r10 = r7.toString()
            r12 = 4
            r13 = 0
            java.lang.String r9 = "ImmVideoList"
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            goto L_0x007c
        L_0x00d4:
            r4.add(r5)
            goto L_0x007c
        L_0x00d8:
            java.util.Collection r0 = (java.util.Collection) r0
            r4.addAll(r0)
        L_0x00dd:
            com.transsion.postdetail.ui.adapter.e r0 = r14.mAdapter
            if (r0 == 0) goto L_0x00e4
            r0.q(r4)
        L_0x00e4:
            com.transsion.postdetail.control.VideoPagerChangeControl r0 = r14.mPagerChangeControl
            if (r0 == 0) goto L_0x00eb
            r0.k()
        L_0x00eb:
            boolean r0 = r14.attachToMain
            if (r0 == 0) goto L_0x0102
            com.transsion.postdetail.helper.ImmVideoHelper$a r0 = com.transsion.postdetail.helper.ImmVideoHelper.f57729h
            com.transsion.postdetail.helper.ImmVideoHelper r0 = r0.a()
            com.transsion.postdetail.ui.adapter.e r3 = r14.mAdapter
            if (r3 == 0) goto L_0x00fe
            java.util.List r3 = r3.getData()
            goto L_0x00ff
        L_0x00fe:
            r3 = r2
        L_0x00ff:
            r0.r(r3)
        L_0x0102:
            com.transsion.postdetail.ui.adapter.e r0 = r14.mAdapter
            if (r0 == 0) goto L_0x011f
            r6.f r0 = r0.h0()
            if (r0 == 0) goto L_0x011f
            boolean r0 = r0.r()
            if (r0 != r1) goto L_0x011f
            com.transsion.postdetail.ui.adapter.e r0 = r14.mAdapter
            if (r0 == 0) goto L_0x011f
            r6.f r0 = r0.h0()
            if (r0 == 0) goto L_0x011f
            r0.s()
        L_0x011f:
            com.transsion.moviedetailapi.bean.Pager r15 = r15.getPager()
            r0 = 0
            if (r15 == 0) goto L_0x0131
            java.lang.Boolean r15 = r15.getHasMore()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r15 = kotlin.jvm.internal.Intrinsics.c(r15, r3)
            goto L_0x0132
        L_0x0131:
            r15 = r0
        L_0x0132:
            if (r15 == 0) goto L_0x0141
            com.transsion.postdetail.ui.adapter.e r15 = r14.mAdapter
            if (r15 == 0) goto L_0x0141
            r6.f r15 = r15.h0()
            if (r15 == 0) goto L_0x0141
            r6.f.u(r15, r0, r1, r2)
        L_0x0141:
            int r15 = r14.savedCurrentIndex
            if (r15 < 0) goto L_0x014b
            r14.scrollToPosition(r15)
            r15 = -1
            r14.savedCurrentIndex = r15
        L_0x014b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.VideoFragment.updateData(com.transsion.moviedetailapi.bean.PostSubjectBean):void");
    }

    public final List<String> getList() {
        return this.list;
    }

    public final long getResumeTimeStamp() {
        return this.resumeTimeStamp;
    }

    public final String getTran_ops() {
        return this.tran_ops;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002e, code lost:
        if (r4 == null) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initData(android.view.View r4, android.os.Bundle r5) {
        /*
            r3 = this;
            java.lang.String r5 = "view"
            kotlin.jvm.internal.Intrinsics.h(r4, r5)
            com.transsion.postdetail.ui.fragment.VideoFragment$c r4 = new com.transsion.postdetail.ui.fragment.VideoFragment$c
            r4.<init>(r3)
            r3.setNetListener(r4)
            r3.initViewModel()
            com.transsion.postdetail.viewmodel.PostDetailViewModel r4 = r3.getMVideoViewModel()
            com.transsion.moviedetailapi.bean.PostSubjectBean r4 = r4.B()
            if (r4 == 0) goto L_0x0030
            com.transsion.moviedetailapi.bean.Pager r5 = r4.getPager()
            if (r5 == 0) goto L_0x0026
            java.lang.String r5 = r5.getNextPage()
            if (r5 != 0) goto L_0x0028
        L_0x0026:
            java.lang.String r5 = "1"
        L_0x0028:
            r3.mNextPage = r5
            java.util.List r4 = r4.getItems()
            if (r4 != 0) goto L_0x003a
        L_0x0030:
            com.transsion.postdetail.helper.ImmVideoHelper$a r4 = com.transsion.postdetail.helper.ImmVideoHelper.f57729h
            com.transsion.postdetail.helper.ImmVideoHelper r4 = r4.a()
            java.util.List r4 = r4.g()
        L_0x003a:
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x0055
            boolean r4 = r3.attachToMain
            if (r4 == 0) goto L_0x004e
            com.transsion.postdetail.helper.ImmVideoHelper$a r4 = com.transsion.postdetail.helper.ImmVideoHelper.f57729h
            com.transsion.postdetail.helper.ImmVideoHelper r4 = r4.a()
            r4.p()
            goto L_0x00a9
        L_0x004e:
            r3.showProgress()
            r3.loadData()
            goto L_0x00a9
        L_0x0055:
            boolean r5 = r3.isFromDownloaded
            if (r5 == 0) goto L_0x0095
            java.util.ArrayList<com.transsion.moviedetailapi.bean.PostSubjectItem> r5 = r3.downloadedShortsList
            if (r5 == 0) goto L_0x0095
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x0064
            goto L_0x0095
        L_0x0064:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r3.startDownloadedIndex
            java.util.ArrayList<com.transsion.moviedetailapi.bean.PostSubjectItem> r0 = r3.downloadedShortsList
            kotlin.jvm.internal.Intrinsics.e(r0)
            int r0 = r0.size()
        L_0x0074:
            if (r5 >= r0) goto L_0x008a
            java.util.ArrayList<com.transsion.moviedetailapi.bean.PostSubjectItem> r1 = r3.downloadedShortsList
            kotlin.jvm.internal.Intrinsics.e(r1)
            java.lang.Object r1 = r1.get(r5)
            java.lang.String r2 = "get(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            r4.add(r1)
            int r5 = r5 + 1
            goto L_0x0074
        L_0x008a:
            com.transsion.postdetail.ui.adapter.e r5 = r3.mAdapter
            if (r5 == 0) goto L_0x0091
            r5.n1(r4)
        L_0x0091:
            r4 = 0
            r3.prioritizeDownloaded = r4
            goto L_0x00a9
        L_0x0095:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.k0(r4)
            com.transsion.moviedetailapi.bean.PostSubjectItem r5 = (com.transsion.moviedetailapi.bean.PostSubjectItem) r5
            if (r5 == 0) goto L_0x00a0
            r3.setPTParams(r5)
        L_0x00a0:
            com.transsion.postdetail.ui.adapter.e r5 = r3.mAdapter
            if (r5 == 0) goto L_0x00a9
            java.util.Collection r4 = (java.util.Collection) r4
            r5.q(r4)
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.VideoFragment.initData(android.view.View, android.os.Bundle):void");
    }

    public void initView(View view, Bundle bundle) {
        int i11;
        HashMap g11;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (bundle != null) {
            i11 = bundle.getInt(CURRENT_INDEX);
        } else {
            i11 = -1;
        }
        this.savedCurrentIndex = i11;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, "ImmVideoPlayer", new String[]{"initView， savedCurrentIndex ：" + i11}, false, 4, (Object) null);
        initAd();
        initNonAd();
        initAdapter();
        initPlayer();
        initBack();
        initAudioListener();
        observeRemoveVideo();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        PagerLayoutManager pagerLayoutManager = new PagerLayoutManager(requireActivity);
        this.mPagerLayoutManager = pagerLayoutManager;
        d dVar = new d(this, this.fromComment, this.mAdapter, this.mOrPlayer, this.mOrPlayerView, pagerLayoutManager, this.pageFrom);
        this.mPagerChangeControl = dVar;
        PagerLayoutManager pagerLayoutManager2 = this.mPagerLayoutManager;
        if (pagerLayoutManager2 != null) {
            pagerLayoutManager2.X(dVar);
        }
        r rVar = (r) getMViewBinding();
        if (!(rVar == null || (recyclerView3 = rVar.f63532e) == null)) {
            recyclerView3.setLayoutManager(this.mPagerLayoutManager);
        }
        r rVar2 = (r) getMViewBinding();
        if (!(rVar2 == null || (recyclerView2 = rVar2.f63532e) == null)) {
            recyclerView2.setAdapter(this.mAdapter);
        }
        r rVar3 = (r) getMViewBinding();
        if (!(rVar3 == null || (recyclerView = rVar3.f63532e) == null)) {
            recyclerView.addOnScrollListener(new e(this));
        }
        ImmVideoHelper a11 = ImmVideoHelper.f57729h.a();
        FragmentActivity requireActivity2 = requireActivity();
        Intrinsics.g(requireActivity2, "requireActivity(...)");
        a11.k(requireActivity2);
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.put(WebConstants.PAGE_FROM, this.pageFrom);
        }
    }

    public void logPause() {
        super.logPause();
        if (this.resumeTimeStamp != 0) {
            com.transsion.baselib.report.e.f1667a.n(PAGE_NAME, Long.valueOf(SystemClock.elapsedRealtime() - this.resumeTimeStamp), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.resumeTimeStamp = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(PAGE_NAME, false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        int i11;
        boolean z10;
        String str3;
        boolean z11;
        String str4;
        boolean z12;
        Serializable serializable;
        ArrayList<PostSubjectItem> arrayList;
        boolean z13;
        boolean z14;
        HashMap g11;
        String str5;
        HashMap g12;
        HashMap g13;
        ArrayList<PostSubjectItem> arrayList2;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str6 = "";
        if (arguments == null || (str = arguments.getString("id")) == null) {
            str = str6;
        }
        this.mPostId = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("comment_id")) == null) {
            str2 = str6;
        }
        this.commentId = str2;
        Bundle arguments3 = getArguments();
        if (!(arguments3 == null || (string = arguments3.getString("item_type")) == null)) {
            str6 = string;
        }
        this.mItemType = str6;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            i11 = arguments4.getInt("tab_id");
        } else {
            i11 = 0;
        }
        this.mTabId = i11;
        Bundle arguments5 = getArguments();
        boolean z15 = true;
        if (arguments5 != null) {
            z15 = arguments5.getBoolean("video_load_more", true);
        }
        this.videoLoadMore = z15;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            z10 = arguments6.getBoolean("from_comment");
        } else {
            z10 = false;
        }
        this.fromComment = z10;
        Bundle arguments7 = getArguments();
        Integer num = null;
        if (arguments7 != null) {
            str3 = arguments7.getString("rec_ops");
        } else {
            str3 = null;
        }
        this.tran_ops = str3;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            z11 = arguments8.getBoolean("attach_to_main");
        } else {
            z11 = false;
        }
        this.attachToMain = z11;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            str4 = arguments9.getString(WebConstants.PAGE_FROM);
        } else {
            str4 = null;
        }
        this.pageFrom = str4;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            z12 = arguments10.getBoolean("need_back_to_room");
        } else {
            z12 = false;
        }
        this.needBackToRoom = z12;
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            serializable = arguments11.getSerializable("downloaded_shorts_list");
        } else {
            serializable = null;
        }
        if (serializable instanceof ArrayList) {
            arrayList = (ArrayList) serializable;
        } else {
            arrayList = null;
        }
        this.downloadedShortsList = arrayList;
        Bundle arguments12 = getArguments();
        if (arguments12 != null) {
            z13 = arguments12.getBoolean("prioritize_downloaded");
        } else {
            z13 = false;
        }
        this.prioritizeDownloaded = z13;
        Bundle arguments13 = getArguments();
        if (arguments13 != null) {
            z14 = arguments13.getBoolean("is_from_downloaded");
        } else {
            z14 = false;
        }
        this.isFromDownloaded = z14;
        if (this.prioritizeDownloaded && (arrayList2 = this.downloadedShortsList) != null && !arrayList2.isEmpty()) {
            ArrayList<PostSubjectItem> arrayList3 = this.downloadedShortsList;
            int i12 = -1;
            if (arrayList3 != null) {
                Iterator<PostSubjectItem> it = arrayList3.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(it.next().getPostId(), this.mPostId)) {
                        i12 = i13;
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.currentDownloadedIndex = i12;
            if (i12 < 0) {
                i12 = 0;
            }
            this.startDownloadedIndex = i12;
        }
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g13 = logViewConfig.g()) == null)) {
            String str7 = (String) g13.put("base_post_id", this.mPostId);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g12 = logViewConfig2.g()) == null)) {
            String str8 = (String) g12.put("post_id", this.mPostId);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
            if (this.attachToMain) {
                str5 = "0";
            } else {
                str5 = "1";
            }
            String str9 = (String) g11.put("attach_to_main", str5);
        }
        PostDetailViewModel mVideoViewModel = getMVideoViewModel();
        if (mVideoViewModel != null) {
            Bundle arguments14 = getArguments();
            if (arguments14 != null) {
                num = Integer.valueOf(arguments14.getInt("yy_preload_id"));
            }
            mVideoViewModel.F(num, this.pageFrom);
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.E(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        g gVar = this.mOrPlayer;
        this.mOrPlayer = null;
        if (gVar != null) {
            gVar.release();
        }
        ImmVideoHelper.f57729h.a().f();
        BiddingListManager biddingListManager = this.v3ListManager;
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
                g gVar = this.mOrPlayer;
                if (gVar != null) {
                    gVar.pause();
                }
                logPause();
            } else {
                g gVar2 = this.mOrPlayer;
                if (gVar2 != null) {
                    gVar2.play();
                }
                logResume();
            }
            VideoPagerChangeControl videoPagerChangeControl = this.mPagerChangeControl;
            if (videoPagerChangeControl != null) {
                videoPagerChangeControl.l(z10);
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onMemberStateChange() {
        a.C0299a.f(lg.a.f27369a, "co_mem", "VideoFragment --> onMemberStateChange() --> refresh list", false, 4, (Object) null);
        com.transsion.postdetail.ui.adapter.e eVar = this.mAdapter;
        if (eVar != null) {
            eVar.n1((Collection<Object>) null);
        }
        loadData();
    }

    public void onPause() {
        localLogPause();
        super.onPause();
        k.l((String) null, this, (String) null, 5, (Object) null);
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        PostSubjectItem postSubjectItem;
        List<Object> data;
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 == FileHelper.f56571a.l()) {
            if (iArr.length > 1) {
                int i12 = 0;
                if (iArr[0] == 0 && iArr[1] == 0) {
                    PostSaveHelper postSaveHelper = PostSaveHelper.f59033a;
                    com.transsion.postdetail.ui.adapter.e eVar = this.mAdapter;
                    if (eVar == null || (data = eVar.getData()) == null) {
                        postSubjectItem = null;
                    } else {
                        VideoPagerChangeControl videoPagerChangeControl = this.mPagerChangeControl;
                        if (videoPagerChangeControl != null) {
                            i12 = videoPagerChangeControl.h();
                        }
                        postSubjectItem = (PostSubjectItem) data.get(i12);
                    }
                    postSaveHelper.c(postSubjectItem);
                    return;
                }
            }
            FragmentActivity activity = getActivity();
            Intrinsics.f(activity, "null cannot be cast to non-null type android.app.Activity");
            if (!ActivityCompat.j(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                showSettingDialog();
            }
        }
    }

    public void onResume() {
        super.onResume();
        String f11 = NegativeFeedbackHelper.f57738a.f();
        if (f11 != null) {
            removeVideoByPostId(f11);
        }
        boolean isVisible = isVisible();
        k.p((String) null, this, "visible=" + isVisible, 1, (Object) null);
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        com.transsion.ninegridview.helper.b bVar = com.transsion.ninegridview.helper.b.f56580a;
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type android.app.Activity");
        bVar.a(activity, 101);
    }

    public void onSaveInstanceState(Bundle bundle) {
        int i11;
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        VideoPagerChangeControl videoPagerChangeControl = this.mPagerChangeControl;
        if (videoPagerChangeControl != null) {
            i11 = videoPagerChangeControl.h();
        } else {
            i11 = 0;
        }
        bundle.putInt(CURRENT_INDEX, i11);
    }

    public final void setResumeTimeStamp(long j11) {
        this.resumeTimeStamp = j11;
    }

    public final void setTran_ops(String str) {
        this.tran_ops = str;
    }

    public r getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        r c11 = r.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    private final void initNonAd() {
    }

    public void lazyLoadData() {
    }
}
