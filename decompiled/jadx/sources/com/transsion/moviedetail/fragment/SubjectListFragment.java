package com.transsion.moviedetail.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import aq.h;
import cn.g;
import cn.x;
import cn.y;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.StateView;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.j;
import com.transsion.moviedetail.view.SubjectCommentsLoadMoreView;
import com.transsion.moviedetail.viewmodel.HotViewModel;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.bean.Audio;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.LikeBean;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.p007enum.PostListSource;
import com.transsion.moviedetailapi.p007enum.ProfileSubSource;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.RoomsViewType;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsion.user.action.sync.event.CommentEvent;
import com.transsion.web.api.WebConstants;
import com.transsion.web.api.WebPageIdentity;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import ig.i;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 ¼\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002½\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J#\u0010\u001d\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0006J\u0019\u0010%\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b%\u0010\"J!\u0010'\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010&\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00072\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b1\u0010/J\u0019\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b3\u0010\"J\u000f\u00104\u001a\u00020\u0007H\u0002¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u0010\u0006J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0006J\u000f\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u0010\u0006J\u000f\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\u0006J\u000f\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010\u0006J\u000f\u0010;\u001a\u00020\u0019H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0019H\u0002¢\u0006\u0004\b=\u0010<J\u001b\u0010@\u001a\u0004\u0018\u00010\u001f2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010G\u001a\u00020\u00072\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00022\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0019H\u0016¢\u0006\u0004\bM\u0010<J\u000f\u0010N\u001a\u00020\u001bH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0007H\u0016¢\u0006\u0004\bP\u0010\u0006J\u001f\u0010U\u001a\u00020\u00072\u0006\u0010R\u001a\u00020Q2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0007H\u0016¢\u0006\u0004\bW\u0010\u0006J\u000f\u0010X\u001a\u00020\u0007H\u0016¢\u0006\u0004\bX\u0010\u0006J\u000f\u0010Y\u001a\u00020\u0007H\u0016¢\u0006\u0004\bY\u0010\u0006J\r\u0010Z\u001a\u00020\u0007¢\u0006\u0004\bZ\u0010\u0006J\u0017\u0010]\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b_\u0010^J1\u0010f\u001a\u00020\u00072\u0006\u0010a\u001a\u00020`2\u0010\u0010c\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00190b2\u0006\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0007H\u0016¢\u0006\u0004\bh\u0010\u0006J\u000f\u0010i\u001a\u00020\u0007H\u0016¢\u0006\u0004\bi\u0010\u0006J\u000f\u0010j\u001a\u00020\u0007H\u0016¢\u0006\u0004\bj\u0010\u0006J\u0011\u0010l\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020k2\u0006\u0010n\u001a\u00020\u001bH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020k2\u0006\u0010n\u001a\u00020\u001bH\u0016¢\u0006\u0004\bq\u0010pJ\u0017\u0010s\u001a\u00020\u00072\u0006\u0010r\u001a\u00020\u001bH\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020\u00072\u0006\u0010x\u001a\u00020\u001bH\u0016¢\u0006\u0004\by\u0010tR\u0018\u0010{\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010~\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\f\u0012\u0005\u0012\u00030\u0001\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R#\u0010 \u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R#\u0010ª\u0001\u001a\u0005\u0018\u00010¦\u00018BX\u0002¢\u0006\u0010\n\u0006\b§\u0001\u0010\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010­\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010±\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001b\u0010³\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R2\u0010º\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u00190µ\u0001j\t\u0012\u0004\u0012\u00020\u0019`¶\u00018BX\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010»\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010²\u0001¨\u0006¾\u0001"}, d2 = {"Lcom/transsion/moviedetail/fragment/SubjectListFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lcn/g;", "Lix/a;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "initExposureHelper", "initLaunch", "initLiveData", "Lcom/transsion/moviedetailapi/bean/PostSubjectBean;", "postSubjectBean", "updateSubjectList", "(Lcom/transsion/moviedetailapi/bean/PostSubjectBean;)V", "initScrollListener", "initPlayer", "checkToShowEmptyView", "Lcom/transsion/moviedetailapi/bean/LikeBean;", "likeBean", "updateLikeStatus", "(Lcom/transsion/moviedetailapi/bean/LikeBean;)V", "lazyLoadData", "loadMore", "initClickListener", "", "postId", "", "hasLike", "like", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "postItem", "onDownLoadClick", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "requestPermission", "showSettingDialog", "share", "fromComment", "openDetail", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;Z)V", "Lcom/tn/lib/net/bean/BaseDto;", "data", "updateDeletePost", "(Lcom/tn/lib/net/bean/BaseDto;)V", "id", "removePost", "(Ljava/lang/String;)V", "url", "toWeb", "item", "showAudioFloating", "observeDelete", "observeLike", "observeComment", "initAd", "insertLast", "initListVideoPreload", "localLogPause", "pageName", "()Ljava/lang/String;", "subpageName", "Lcom/transsion/moviedetailapi/bean/RoomBean;", "bean", "getRecommendRoomsBean", "(Lcom/transsion/moviedetailapi/bean/RoomBean;)Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "", "getPostExposurePercent", "()F", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lcn/g;", "getPageStateLayoutTitle", "isAudioShowNoNetworkLayout", "()Z", "initViewData", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "initViewModel", "initListener", "retryLoadData", "refresh", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onResume", "onPause", "onDestroy", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "isShowTitleLayout", "getLocalNoNetworkView", "(Z)Landroid/view/View;", "getEmptyView", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "fullscreen", "onScreenChange", "Lsj/b;", "mExposureHelper", "Lsj/b;", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "middleListManager", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nativeManager", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "Lcom/transsion/moviedetailapi/AbsSubjectListViewModel;", "mHotViewModel", "Lcom/transsion/moviedetailapi/AbsSubjectListViewModel;", "Lcom/transsion/moviedetail/adapter/j;", "mAdapter", "Lcom/transsion/moviedetail/adapter/j;", "mPostSubjectBean", "Lcom/transsion/moviedetailapi/bean/PostSubjectBean;", "mPostSubjectItem", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "postDetailLauncher", "Landroidx/activity/result/b;", "Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi$delegate", "Lkotlin/Lazy;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/room/api/IAudioApi;", "mAudioApi$delegate", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/room/api/IFloatingApi;", "mFloatApi$delegate", "getMFloatApi", "()Lcom/transsion/room/api/IFloatingApi;", "mFloatApi", "Laq/c;", "mRoomView", "Laq/c;", "mEmptyLayout", "Landroid/view/View;", "Lcom/transsion/room/api/IRoomApi;", "mRoomApi$delegate", "getMRoomApi", "()Lcom/transsion/room/api/IRoomApi;", "mRoomApi", "Lcom/transsion/ninegridview/a;", "mGifPlayerManager", "Lcom/transsion/ninegridview/a;", "Lcom/transsion/moviedetailapi/bean/Subject;", "mSubject", "Lcom/transsion/moviedetailapi/bean/Subject;", "firstLoad", "Z", "curPageName", "Ljava/lang/String;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "mExposureList$delegate", "getMExposureList", "()Ljava/util/HashSet;", "mExposureList", "isFirst", "Companion", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class SubjectListFragment extends PageStatusFragment<g> implements ix.a, TRDialogListener {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String KEY_POST_EXPOSURE_PERCENT = "sa_post_exposure_percent";
    public static final String TAG = "MoveListFragment";
    private String curPageName;
    private boolean firstLoad;
    private boolean isFirst = true;
    /* access modifiers changed from: private */
    public j mAdapter;
    private final Lazy mAudioApi$delegate = LazyKt.b(new i2());
    private View mEmptyLayout;
    private sj.b mExposureHelper;
    private final Lazy mExposureList$delegate = LazyKt.b(new l2());
    private final Lazy mFloatApi$delegate = LazyKt.b(new j2());
    private com.transsion.ninegridview.a mGifPlayerManager;
    /* access modifiers changed from: private */
    public AbsSubjectListViewModel mHotViewModel;
    private final Lazy mLoginApi$delegate = LazyKt.b(new h2());
    private PostSubjectBean mPostSubjectBean;
    private PostSubjectItem mPostSubjectItem;
    private final Lazy mRoomApi$delegate = LazyKt.b(new k2());
    private aq.c mRoomView;
    private Subject mSubject;
    /* access modifiers changed from: private */
    public BiddingListManager middleListManager;
    /* access modifiers changed from: private */
    public BiddingNativeManager nativeManager;
    private androidx.activity.result.b postDetailLauncher;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubjectListFragment a(Bundle bundle, Class cls) {
            Intrinsics.h(bundle, "params");
            Intrinsics.h(cls, NativeComponentConstants.KEY_COMPONENT_TYPE);
            SubjectListFragment subjectListFragment = new SubjectListFragment();
            bundle.putSerializable("view_model_type", cls);
            subjectListFragment.setArguments(bundle);
            return subjectListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubjectListFragment f55994a;

        b(SubjectListFragment subjectListFragment) {
            this.f55994a = subjectListFragment;
        }

        public void a(int i11, long j11, View view) {
            AbsSubjectListViewModel S1;
            PostListSource A;
            SubjectListFragment subjectListFragment = this.f55994a;
            try {
                Result.Companion companion = Result.Companion;
                j access$getMAdapter$p = subjectListFragment.mAdapter;
                if (access$getMAdapter$p != null) {
                    int i12 = i11;
                    PostSubjectItem postSubjectItem = (PostSubjectItem) access$getMAdapter$p.getItem(i11);
                    if (postSubjectItem != null) {
                        String str = "";
                        if (subjectListFragment.mAdapter != null) {
                            j access$getMAdapter$p2 = subjectListFragment.mAdapter;
                            if (access$getMAdapter$p2 == null || (S1 = access$getMAdapter$p2.S1()) == null || (A = S1.A()) == null) {
                                str = null;
                            } else {
                                str = A.name();
                            }
                        }
                        String str2 = str;
                        if (!CollectionsKt.b0(subjectListFragment.getMExposureList(), postSubjectItem.getPostId())) {
                            String postId = postSubjectItem.getPostId();
                            if (postId != null) {
                                subjectListFragment.getMExposureList().add(postId);
                            }
                            com.transsion.postdetail.helper.a.x(com.transsion.postdetail.helper.a.f57755a, str2, subjectListFragment.pageName(), subjectListFragment.subpageName(), i11, j11, postSubjectItem, (String) null, 64, (Object) null);
                        }
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int f55995a;

        /* renamed from: b  reason: collision with root package name */
        private int f55996b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SubjectListFragment f55997c;

        c(SubjectListFragment subjectListFragment) {
            this.f55997c = subjectListFragment;
        }

        private final void d(RecyclerView recyclerView) {
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                this.f55995a = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                this.f55996b = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                return;
            }
            throw new RuntimeException("Unsupported layoutManager.");
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            int i12;
            LoadMoreStatus loadMoreStatus;
            j access$getMAdapter$p;
            f h02;
            f h03;
            Intrinsics.h(recyclerView, "recyclerView");
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            int i13 = 0;
            if (layoutManager != null) {
                i12 = layoutManager.getChildCount();
            } else {
                i12 = 0;
            }
            if (layoutManager != null) {
                i13 = layoutManager.getItemCount();
            }
            if (i11 == 0 && i12 > 0 && this.f55995a >= i13 - 1) {
                j access$getMAdapter$p2 = this.f55997c.mAdapter;
                if (access$getMAdapter$p2 == null || (h03 = access$getMAdapter$p2.h0()) == null) {
                    loadMoreStatus = null;
                } else {
                    loadMoreStatus = h03.i();
                }
                if (loadMoreStatus == LoadMoreStatus.Fail && (access$getMAdapter$p = this.f55997c.mAdapter) != null && (h02 = access$getMAdapter$p.h0()) != null) {
                    h02.w();
                }
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            d(recyclerView);
        }
    }

    /* compiled from: source */
    public static final class d extends DiffUtil.e {
        d() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(PostSubjectItem postSubjectItem, PostSubjectItem postSubjectItem2) {
            Intrinsics.h(postSubjectItem, "oldItem");
            Intrinsics.h(postSubjectItem2, "newItem");
            return Intrinsics.c(String.valueOf(postSubjectItem.getPostId()), String.valueOf(postSubjectItem2.getPostId()));
        }

        /* renamed from: b */
        public boolean areItemsTheSame(PostSubjectItem postSubjectItem, PostSubjectItem postSubjectItem2) {
            String str;
            Intrinsics.h(postSubjectItem, "oldItem");
            Intrinsics.h(postSubjectItem2, "newItem");
            Subject subject = postSubjectItem.getSubject();
            String str2 = null;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            Subject subject2 = postSubjectItem2.getSubject();
            if (subject2 != null) {
                str2 = subject2.getSubjectId();
            }
            return Intrinsics.c(str, str2);
        }
    }

    /* compiled from: source */
    public static final class e implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubjectListFragment f55998a;

        e(SubjectListFragment subjectListFragment) {
            this.f55998a = subjectListFragment;
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
            AbsSubjectListViewModel access$getMHotViewModel$p = this.f55998a.mHotViewModel;
            if (access$getMHotViewModel$p != null) {
                access$getMHotViewModel$p.m(str);
            }
        }

        public void b(String str) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, SubjectListFragment.TAG, "id" + str, false, 4, (Object) null);
            this.f55998a.removePost(str);
        }

        public void c(String str, String str2, String str3, String str4) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }
    }

    private final void checkToShowEmptyView() {
        PostSubjectItem recommendRoomsBean;
        aq.c cVar;
        View view;
        Unit unit;
        aq.c cVar2;
        View view2;
        String str;
        ProfileSubSource B;
        aq.c cVar3;
        RecyclerView recyclerView;
        g gVar;
        RecyclerView recyclerView2;
        j jVar = this.mAdapter;
        if (jVar != null && jVar.getItemCount() == 0) {
            try {
                Result.Companion companion = Result.Companion;
                g gVar2 = (g) getMViewBinding();
                if (!(gVar2 == null || (recyclerView = gVar2.f50771b) == null || recyclerView.getItemDecorationCount() != 0 || (gVar = (g) getMViewBinding()) == null || (recyclerView2 = gVar.f50771b) == null)) {
                    recyclerView2.addItemDecoration(new i(a0.a(16.0f), 0));
                }
                Context context = getContext();
                Unit unit2 = null;
                if (context != null) {
                    if (this.mRoomView == null) {
                        IRoomApi mRoomApi = getMRoomApi();
                        if (mRoomApi != null) {
                            cVar3 = mRoomApi.c(context, RoomsViewType.TYPE_SUBJECT_DETAIL);
                        } else {
                            cVar3 = null;
                        }
                        this.mRoomView = cVar3;
                    }
                    AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
                    if (absSubjectListViewModel instanceof HotViewModel) {
                        Intrinsics.f(absSubjectListViewModel, "null cannot be cast to non-null type com.transsion.moviedetail.viewmodel.HotViewModel");
                        RoomBean roomBean = (RoomBean) ((HotViewModel) absSubjectListViewModel).d0().f();
                        if (!(roomBean == null || (recommendRoomsBean = getRecommendRoomsBean(roomBean)) == null)) {
                            List<RoomItem> roomList = recommendRoomsBean.getRoomList();
                            if (roomList != null) {
                                aq.c cVar4 = this.mRoomView;
                                if (cVar4 != null) {
                                    String pageName = pageName();
                                    AbsSubjectListViewModel absSubjectListViewModel2 = this.mHotViewModel;
                                    if (absSubjectListViewModel2 == null || (B = absSubjectListViewModel2.B()) == null || (str = B.getValue()) == null) {
                                        str = ProfileSubSource.COMMENTS.getValue();
                                    }
                                    cVar4.setReportName(pageName, str);
                                }
                                aq.c cVar5 = this.mRoomView;
                                if (cVar5 != null) {
                                    cVar5.setList(roomList);
                                    unit = Unit.f74408a;
                                } else {
                                    unit = null;
                                }
                                if (!(unit == null || (cVar2 = this.mRoomView) == null || (view2 = cVar2.getView()) == null)) {
                                    jg.c.g(view2);
                                    unit2 = Unit.f74408a;
                                }
                            }
                            if (!(unit2 == null || (cVar = this.mRoomView) == null || (view = cVar.getView()) == null)) {
                                jg.c.g(view);
                            }
                        }
                    }
                    j jVar2 = this.mAdapter;
                    if (jVar2 != null) {
                        jVar2.Y0(getEmptyView(false));
                    }
                    j jVar3 = this.mAdapter;
                    if (jVar3 != null) {
                        jVar3.z1(true);
                    }
                    unit2 = Unit.f74408a;
                }
                Result.m1constructorimpl(unit2);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void getLocalNoNetworkView$lambda$64$lambda$63(SubjectListFragment subjectListFragment, View view) {
        subjectListFragment.retryLoadData();
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi) this.mAudioApi$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final HashSet<String> getMExposureList() {
        return (HashSet) this.mExposureList$delegate.getValue();
    }

    private final IFloatingApi getMFloatApi() {
        return (IFloatingApi) this.mFloatApi$delegate.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.mLoginApi$delegate.getValue();
    }

    private final IRoomApi getMRoomApi() {
        return (IRoomApi) this.mRoomApi$delegate.getValue();
    }

    private final float getPostExposurePercent() {
        Float t11;
        String str = null;
        ConfigBean d11 = sm.f.d(sm.f.f2508c.a(), KEY_POST_EXPOSURE_PERCENT, false, 2, (Object) null);
        if (d11 != null) {
            str = d11.getValue();
        }
        if (str == null || str.length() == 0 || (t11 = StringsKt.t(str)) == null) {
            return 0.6f;
        }
        return t11.floatValue();
    }

    private final PostSubjectItem getRecommendRoomsBean(RoomBean roomBean) {
        List<RoomItem> list;
        List<Object> data;
        PostSubjectItem postSubjectItem;
        if (roomBean != null) {
            list = roomBean.getItems();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        j jVar = this.mAdapter;
        if (jVar != null && (data = jVar.getData()) != null && (postSubjectItem = (PostSubjectItem) CollectionsKt.k0(data)) != null && postSubjectItem.isRoomList()) {
            return null;
        }
        if (list.size() > 3) {
            list = list.subList(0, 3);
        }
        PostSubjectItem postSubjectItem2 = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
        postSubjectItem2.setRoomList(true);
        postSubjectItem2.setRoomList(list);
        return postSubjectItem2;
    }

    private final void initAd() {
        PostListSource postListSource;
        AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
        RecyclerView recyclerView = null;
        if (absSubjectListViewModel != null) {
            postListSource = absSubjectListViewModel.A();
        } else {
            postListSource = null;
        }
        if (postListSource == PostListSource.SUBJECT) {
            BiddingListManager biddingListManager = new BiddingListManager();
            this.middleListManager = biddingListManager;
            g gVar = (g) getMViewBinding();
            if (gVar != null) {
                recyclerView = gVar.f50771b;
            }
            biddingListManager.F(recyclerView);
            BiddingListManager biddingListManager2 = this.middleListManager;
            if (biddingListManager2 != null) {
                biddingListManager2.A(v.a(this));
            }
            BiddingListManager biddingListManager3 = this.middleListManager;
            if (biddingListManager3 != null) {
                biddingListManager3.G("SubjectDetailRecommendScene");
            }
            BiddingListManager biddingListManager4 = this.middleListManager;
            if (biddingListManager4 != null) {
                biddingListManager4.z(new u1(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initAd$lambda$60(SubjectListFragment subjectListFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        SubjectListFragment subjectListFragment2 = subjectListFragment;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "current");
        if (biddingNativeManager2 != null) {
            PostSubjectItem postSubjectItem = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
            postSubjectItem.setNonAdDelegate(biddingNativeManager2);
            j jVar = subjectListFragment2.mAdapter;
            if (jVar == null || (data = jVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 <= i12) {
                j jVar2 = subjectListFragment2.mAdapter;
                if (jVar2 != null) {
                    jVar2.n(i13, postSubjectItem);
                }
            } else {
                j jVar3 = subjectListFragment2.mAdapter;
                if (jVar3 != null) {
                    jVar3.n(i12, postSubjectItem);
                }
            }
        }
        return Unit.f74408a;
    }

    private final void initExposureHelper() {
        RecyclerView recyclerView;
        float postExposurePercent = getPostExposurePercent();
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "PostList", "initExposureHelper, postExposurePercent:" + postExposurePercent, false, 4, (Object) null);
        sj.b bVar = new sj.b(postExposurePercent, new b(this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (recyclerView = gVar.f50771b) == null)) {
            recyclerView.addOnScrollListener(bVar);
        }
        this.mExposureHelper = bVar;
    }

    private final void initLaunch() {
        this.postDetailLauncher = registerForActivityResult(new f.j(), new y1(this));
    }

    /* access modifiers changed from: private */
    public static final void initLaunch$lambda$13(SubjectListFragment subjectListFragment, ActivityResult activityResult) {
        Serializable serializable;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            String str = null;
            if (data != null) {
                serializable = data.getSerializableExtra(MimeTypes.BASE_TYPE_AUDIO);
            } else {
                serializable = null;
            }
            if (serializable instanceof AudioBean) {
                a.C0299a.f(lg.a.f27369a, TAG, "showFloating", false, 4, (Object) null);
                IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
                if (iFloatingApi != null) {
                    iFloatingApi.a(new WeakReference(subjectListFragment.requireActivity()), (AudioBean) serializable);
                }
            }
            Intent data2 = activityResult.getData();
            if (data2 != null) {
                str = data2.getStringExtra("id");
            }
            subjectListFragment.removePost(str);
        }
    }

    private final void initListVideoPreload() {
        PostListSource postListSource;
        RecyclerView recyclerView;
        AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
        if (absSubjectListViewModel != null) {
            if (absSubjectListViewModel != null) {
                postListSource = absSubjectListViewModel.A();
            } else {
                postListSource = null;
            }
            if (postListSource == PostListSource.SUBJECT) {
                jn.b bVar = new jn.b(0.75f, new z1(this));
                g gVar = (g) getMViewBinding();
                if (gVar != null && (recyclerView = gVar.f50771b) != null) {
                    recyclerView.addOnScrollListener(bVar);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final PostSubjectItem initListVideoPreload$lambda$61(SubjectListFragment subjectListFragment, int i11) {
        List<Object> data;
        try {
            j jVar = subjectListFragment.mAdapter;
            if (jVar == null || (data = jVar.getData()) == null) {
                return null;
            }
            return (PostSubjectItem) data.get(i11);
        } catch (Throwable unused) {
            return null;
        }
    }

    private final void initLiveData() {
        AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
        if (absSubjectListViewModel != null) {
            if (absSubjectListViewModel instanceof HotViewModel) {
                ((HotViewModel) absSubjectListViewModel).d0().j(this, new o2(new a2(this)));
            }
            absSubjectListViewModel.x().j(this, new o2(new b2(this)));
            absSubjectListViewModel.r().j(this, new o2(new c2(this)));
            absSubjectListViewModel.n().j(getViewLifecycleOwner(), new o2(new e2(this)));
            absSubjectListViewModel.p().j(getViewLifecycleOwner(), new o2(new f2(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initLiveData$lambda$22$lambda$14(SubjectListFragment subjectListFragment, RoomBean roomBean) {
        List<Object> list;
        AbsSubjectListViewModel absSubjectListViewModel;
        j jVar = subjectListFragment.mAdapter;
        if (jVar != null) {
            list = jVar.getData();
        } else {
            list = null;
        }
        Collection collection = list;
        if ((collection == null || collection.isEmpty()) && (absSubjectListViewModel = subjectListFragment.mHotViewModel) != null) {
            absSubjectListViewModel.E(true);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initLiveData$lambda$22$lambda$16(SubjectListFragment subjectListFragment, PostSubjectBean postSubjectBean) {
        List<PostSubjectItem> list;
        RecyclerView recyclerView;
        hj.b logViewConfig = subjectListFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        subjectListFragment.showContentView();
        subjectListFragment.mPostSubjectBean = postSubjectBean;
        Context context = subjectListFragment.getContext();
        if (postSubjectBean != null) {
            list = postSubjectBean.getItems();
        } else {
            list = null;
        }
        jn.d.d(context, list);
        if (!subjectListFragment.firstLoad) {
            subjectListFragment.firstLoad = true;
            subjectListFragment.updateSubjectList(postSubjectBean);
        } else {
            g gVar = (g) subjectListFragment.getMViewBinding();
            if (!(gVar == null || (recyclerView = gVar.f50771b) == null)) {
                recyclerView.postDelayed(new s1(subjectListFragment, postSubjectBean), 300);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void initLiveData$lambda$22$lambda$16$lambda$15(SubjectListFragment subjectListFragment, PostSubjectBean postSubjectBean) {
        subjectListFragment.updateSubjectList(postSubjectBean);
    }

    /* access modifiers changed from: private */
    public static final Unit initLiveData$lambda$22$lambda$17(SubjectListFragment subjectListFragment, LikeBean likeBean) {
        if (likeBean != null) {
            subjectListFragment.updateLikeStatus(likeBean);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initLiveData$lambda$22$lambda$20(SubjectListFragment subjectListFragment, List list) {
        List list2;
        int i11;
        int i12;
        j jVar;
        f h02;
        RecyclerView recyclerView;
        RecyclerView.m layoutManager;
        List<Object> data;
        PostSubjectItem postSubjectItem;
        if (list != null) {
            j jVar2 = subjectListFragment.mAdapter;
            if (jVar2 == null || (list2 = jVar2.getData()) == null) {
                list2 = new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            if (!list2.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    PostSubjectItem postSubjectItem2 = (PostSubjectItem) it.next();
                    if (!list2.contains(postSubjectItem2)) {
                        arrayList.add(postSubjectItem2);
                    }
                }
            } else {
                arrayList.addAll(list);
            }
            j jVar3 = subjectListFragment.mAdapter;
            if (jVar3 == null || (data = jVar3.getData()) == null || (postSubjectItem = (PostSubjectItem) CollectionsKt.k0(data)) == null || !postSubjectItem.isRoomList()) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            j jVar4 = subjectListFragment.mAdapter;
            if (jVar4 != null) {
                jVar4.o(i11, arrayList);
            }
            g gVar = (g) subjectListFragment.getMViewBinding();
            if (!(gVar == null || (recyclerView = gVar.f50771b) == null || (layoutManager = recyclerView.getLayoutManager()) == null)) {
                try {
                    if ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() <= 1) {
                        ((LinearLayoutManager) layoutManager).scrollToPosition(0);
                    }
                } catch (Exception unused) {
                }
            }
            j jVar5 = subjectListFragment.mAdapter;
            if (jVar5 != null) {
                i12 = jVar5.getItemCount();
            } else {
                i12 = 0;
            }
            if (!(i12 != list.size() || (jVar = subjectListFragment.mAdapter) == null || (h02 = jVar.h0()) == null)) {
                h02.t(false);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initLiveData$lambda$22$lambda$21(SubjectListFragment subjectListFragment, BaseDto baseDto) {
        subjectListFragment.updateDeletePost(baseDto);
        return Unit.f74408a;
    }

    private final void initPlayer() {
        RecyclerView recyclerView;
        com.transsion.ninegridview.a aVar = new com.transsion.ninegridview.a();
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (recyclerView = gVar.f50771b) == null)) {
            aVar.n(recyclerView, this.mAdapter);
        }
        this.mGifPlayerManager = aVar;
    }

    private final void initScrollListener() {
        RecyclerView recyclerView;
        g gVar = (g) getMViewBinding();
        if (gVar != null && (recyclerView = gVar.f50771b) != null) {
            recyclerView.addOnScrollListener(new c(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: java.lang.Boolean} */
    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r1v7, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r1v8, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r1v9, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r7v31 */
    /* JADX WARNING: type inference failed for: r7v32, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r1v13, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r1v14, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:136:?, code lost:
        return;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void initViewData$lambda$11$lambda$10(com.transsion.moviedetail.fragment.SubjectListFragment r5, com.chad.library.adapter.base.BaseQuickAdapter r6, android.view.View r7, int r8) {
        /*
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            com.transsion.baseui.util.c r0 = com.transsion.baseui.util.c.f52699a
            int r1 = r7.getId()
            r2 = 500(0x1f4, double:2.47E-321)
            boolean r0 = r0.a(r1, r2)
            if (r0 == 0) goto L_0x0019
            return
        L_0x0019:
            java.lang.Object r6 = r6.getItem(r8)
            boolean r0 = r6 instanceof com.transsion.moviedetailapi.bean.PostSubjectItem
            r1 = 0
            if (r0 == 0) goto L_0x0025
            com.transsion.moviedetailapi.bean.PostSubjectItem r6 = (com.transsion.moviedetailapi.bean.PostSubjectItem) r6
            goto L_0x0026
        L_0x0025:
            r6 = r1
        L_0x0026:
            int r7 = r7.getId()
            int r0 = com.transsion.postdetail.R$id.v_post_share
            if (r7 != r0) goto L_0x0035
            r5.share(r6)
            java.lang.String r1 = "share"
            goto L_0x01f5
        L_0x0035:
            int r0 = com.transsion.postdetail.R$id.v_post_download
            if (r7 != r0) goto L_0x0042
            r5.onDownLoadClick(r6)
            r5.mPostSubjectItem = r6
            java.lang.String r1 = "download"
            goto L_0x01f5
        L_0x0042:
            int r0 = com.transsion.postdetail.R$id.v_post_like
            if (r7 != r0) goto L_0x006f
            if (r6 == 0) goto L_0x0053
            java.lang.Boolean r7 = r6.getHasLike()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r0)
            goto L_0x0054
        L_0x0053:
            r7 = 0
        L_0x0054:
            if (r7 == 0) goto L_0x0059
            java.lang.String r7 = "dislike"
            goto L_0x005b
        L_0x0059:
            java.lang.String r7 = "like"
        L_0x005b:
            if (r6 == 0) goto L_0x0062
            java.lang.String r0 = r6.getPostId()
            goto L_0x0063
        L_0x0062:
            r0 = r1
        L_0x0063:
            if (r6 == 0) goto L_0x0069
            java.lang.Boolean r1 = r6.getHasLike()
        L_0x0069:
            r5.like(r0, r1)
            r1 = r7
            goto L_0x01f5
        L_0x006f:
            int r0 = com.transsion.postdetail.R$id.v_post_comment
            if (r7 != r0) goto L_0x007b
            r7 = 1
            r5.openDetail(r6, r7)
            java.lang.String r1 = "comment"
            goto L_0x01f5
        L_0x007b:
            int r0 = com.transsion.postdetail.R$id.tv_room_tag
            java.lang.String r2 = "id"
            r3 = 2
            if (r7 != r0) goto L_0x00a5
            java.lang.String r7 = "/room/detail"
            com.therouter.router.Navigator r7 = com.therouter.TheRouter.c(r7)
            if (r6 == 0) goto L_0x0095
            com.transsion.moviedetailapi.bean.Group r0 = r6.getGroup()
            if (r0 == 0) goto L_0x0095
            java.lang.String r0 = r0.getGroupId()
            goto L_0x0096
        L_0x0095:
            r0 = r1
        L_0x0096:
            com.therouter.router.Navigator r7 = r7.K(r2, r0)
            android.content.Context r0 = r5.requireContext()
            com.therouter.router.Navigator.x(r7, r0, r1, r3, r1)
            java.lang.String r1 = "group"
            goto L_0x01f5
        L_0x00a5:
            int r0 = com.transsion.postdetail.R$id.fl_cover
            if (r7 == r0) goto L_0x012b
            int r0 = com.transsion.postdetail.R$id.tv_room_name
            if (r7 == r0) goto L_0x012b
            int r0 = com.transsion.postdetail.R$id.tv_post_date
            if (r7 != r0) goto L_0x00b3
            goto L_0x012b
        L_0x00b3:
            int r0 = com.transsion.moviedetail.R$id.cl_audio
            if (r7 != r0) goto L_0x00be
            r5.showAudioFloating(r6)
            java.lang.String r1 = "audio_play"
            goto L_0x01f5
        L_0x00be:
            int r0 = com.transsion.postdetail.R$id.cl_subject_content
            if (r7 != r0) goto L_0x01f5
            com.transsion.moviedetail.adapter.j r7 = r5.mAdapter
            if (r7 == 0) goto L_0x00d5
            com.transsion.moviedetailapi.AbsSubjectListViewModel r7 = r7.S1()
            if (r7 == 0) goto L_0x00d5
            com.transsion.moviedetailapi.enum.PostListSource r7 = r7.A()
            if (r7 == 0) goto L_0x00d5
            r7.name()
        L_0x00d5:
            java.lang.String r7 = "/movie/detail"
            com.therouter.router.Navigator r7 = com.therouter.TheRouter.c(r7)
            if (r6 == 0) goto L_0x00ee
            com.transsion.moviedetailapi.bean.Subject r0 = r6.getSubject()
            if (r0 == 0) goto L_0x00ee
            java.lang.Integer r0 = r0.getSubjectType()
            if (r0 == 0) goto L_0x00ee
            int r0 = r0.intValue()
            goto L_0x00f4
        L_0x00ee:
            com.transsion.moviedetailapi.SubjectType r0 = com.transsion.moviedetailapi.SubjectType.MOVIE
            int r0 = r0.getValue()
        L_0x00f4:
            java.lang.String r4 = "subject_type"
            com.therouter.router.Navigator r7 = r7.F(r4, r0)
            if (r6 == 0) goto L_0x0107
            com.transsion.moviedetailapi.bean.Subject r0 = r6.getSubject()
            if (r0 == 0) goto L_0x0107
            java.lang.String r0 = r0.getSubjectId()
            goto L_0x0108
        L_0x0107:
            r0 = r1
        L_0x0108:
            com.therouter.router.Navigator r7 = r7.K(r2, r0)
            if (r6 == 0) goto L_0x0119
            com.transsion.moviedetailapi.bean.Subject r0 = r6.getSubject()
            if (r0 == 0) goto L_0x0119
            java.lang.String r0 = r0.getOps()
            goto L_0x011a
        L_0x0119:
            r0 = r1
        L_0x011a:
            java.lang.String r2 = "ops"
            com.therouter.router.Navigator r7 = r7.K(r2, r0)
            android.content.Context r0 = r5.requireContext()
            com.therouter.router.Navigator.x(r7, r0, r1, r3, r1)
            java.lang.String r1 = "subject"
            goto L_0x01f5
        L_0x012b:
            com.transsion.moviedetailapi.AbsSubjectListViewModel r7 = r5.mHotViewModel
            if (r7 == 0) goto L_0x0134
            com.transsion.moviedetailapi.enum.ProfileSubSource r7 = r7.B()
            goto L_0x0135
        L_0x0134:
            r7 = r1
        L_0x0135:
            com.transsion.moviedetailapi.enum.ProfileSubSource r0 = com.transsion.moviedetailapi.p007enum.ProfileSubSource.POSTS
            if (r7 != r0) goto L_0x0193
            java.lang.String r7 = "/post/detail"
            com.therouter.router.Navigator r7 = com.therouter.TheRouter.c(r7)
            java.lang.String r0 = "page_from"
            java.lang.String r4 = r5.pageName()
            com.therouter.router.Navigator r7 = r7.K(r0, r4)
            java.lang.String r0 = "item_object"
            com.therouter.router.Navigator r7 = r7.J(r0, r6)
            if (r6 == 0) goto L_0x0156
            java.lang.String r0 = r6.getOps()
            goto L_0x0157
        L_0x0156:
            r0 = r1
        L_0x0157:
            java.lang.String r4 = "rec_ops"
            com.therouter.router.Navigator r7 = r7.K(r4, r0)
            if (r6 == 0) goto L_0x0164
            java.lang.String r0 = r6.getPostId()
            goto L_0x0165
        L_0x0164:
            r0 = r1
        L_0x0165:
            com.therouter.router.Navigator r7 = r7.K(r2, r0)
            if (r6 == 0) goto L_0x0170
            java.lang.String r0 = r6.getItemType()
            goto L_0x0171
        L_0x0170:
            r0 = r1
        L_0x0171:
            java.lang.String r2 = "item_type"
            com.therouter.router.Navigator r7 = r7.K(r2, r0)
            if (r6 == 0) goto L_0x0184
            com.transsion.moviedetailapi.bean.Media r0 = r6.getMedia()
            if (r0 == 0) goto L_0x0184
            java.lang.String r0 = r0.getMediaType()
            goto L_0x0185
        L_0x0184:
            r0 = r1
        L_0x0185:
            java.lang.String r2 = "media_type"
            com.therouter.router.Navigator r7 = r7.K(r2, r0)
            android.content.Context r0 = r5.requireContext()
            com.therouter.router.Navigator.x(r7, r0, r1, r3, r1)
            goto L_0x01f5
        L_0x0193:
            com.transsnet.loginapi.bean.UserInfo r7 = new com.transsnet.loginapi.bean.UserInfo
            r7.<init>()
            if (r6 == 0) goto L_0x01a5
            com.transsion.moviedetailapi.bean.User r0 = r6.getUser()
            if (r0 == 0) goto L_0x01a5
            java.lang.String r0 = r0.getUserId()
            goto L_0x01a6
        L_0x01a5:
            r0 = r1
        L_0x01a6:
            r7.setUserId(r0)
            if (r6 == 0) goto L_0x01b6
            com.transsion.moviedetailapi.bean.User r0 = r6.getUser()
            if (r0 == 0) goto L_0x01b6
            java.lang.String r0 = r0.getAvatar()
            goto L_0x01b7
        L_0x01b6:
            r0 = r1
        L_0x01b7:
            r7.setAvatar(r0)
            if (r6 == 0) goto L_0x01c7
            com.transsion.moviedetailapi.bean.User r0 = r6.getUser()
            if (r0 == 0) goto L_0x01c7
            java.lang.String r0 = r0.getUsername()
            goto L_0x01c8
        L_0x01c7:
            r0 = r1
        L_0x01c8:
            r7.setUsername(r0)
            if (r6 == 0) goto L_0x01d8
            com.transsion.moviedetailapi.bean.User r0 = r6.getUser()
            if (r0 == 0) goto L_0x01d8
            java.lang.String r0 = r0.getNickname()
            goto L_0x01d9
        L_0x01d8:
            r0 = r1
        L_0x01d9:
            r7.setNickname(r0)
            java.lang.String r0 = "/profile/user_profile"
            com.therouter.router.Navigator r0 = com.therouter.TheRouter.c(r0)
            java.lang.String r2 = "userId"
            java.lang.String r7 = r7.getUserId()
            com.therouter.router.Navigator r7 = r0.K(r2, r7)
            android.content.Context r0 = r5.requireContext()
            com.therouter.router.Navigator.x(r7, r0, r1, r3, r1)
            java.lang.String r1 = "user_center"
        L_0x01f5:
            if (r6 == 0) goto L_0x0206
            com.transsion.moviedetailapi.AbsSubjectListViewModel r7 = r5.mHotViewModel
            if (r7 == 0) goto L_0x0206
            if (r1 != 0) goto L_0x01ff
            java.lang.String r1 = ""
        L_0x01ff:
            java.lang.String r5 = r5.subpageName()
            r7.J(r6, r8, r1, r5)
        L_0x0206:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.SubjectListFragment.initViewData$lambda$11$lambda$10(com.transsion.moviedetail.fragment.SubjectListFragment, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    /* access modifiers changed from: private */
    public static final void initViewData$lambda$11$lambda$7$lambda$6(SubjectListFragment subjectListFragment) {
        subjectListFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void initViewData$lambda$11$lambda$8(SubjectListFragment subjectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof PostSubjectItem) {
                PostSubjectItem postSubjectItem = (PostSubjectItem) item;
                subjectListFragment.openDetail(postSubjectItem, false);
                AbsSubjectListViewModel absSubjectListViewModel = subjectListFragment.mHotViewModel;
                if (absSubjectListViewModel != null) {
                    absSubjectListViewModel.I(postSubjectItem, i11, subjectListFragment.subpageName());
                }
            }
        }
    }

    private final void insertLast() {
        PostListSource postListSource;
        List list;
        AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
        if (absSubjectListViewModel != null) {
            postListSource = absSubjectListViewModel.A();
        } else {
            postListSource = null;
        }
        if (postListSource == PostListSource.SUBJECT) {
            j jVar = this.mAdapter;
            if (jVar == null || (list = jVar.getData()) == null) {
                list = new ArrayList();
            }
            if (list.size() <= com.transsion.ad.scene.a.p(com.transsion.ad.scene.a.f51559a, "SubjectDetailRecommendScene", 0, 2, (Object) null)) {
                t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new SubjectListFragment$insertLast$1(this, list, (Continuation<? super SubjectListFragment$insertLast$1>) null), 3, (Object) null);
            }
        }
    }

    private final void lazyLoadData() {
        if (m.f34545a.e()) {
            showLoadingView();
            if (!(this.mHotViewModel instanceof HotViewModel) || !h.f50200a.a()) {
                AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
                if (absSubjectListViewModel != null) {
                    absSubjectListViewModel.E(true);
                    return;
                }
                return;
            }
            AbsSubjectListViewModel absSubjectListViewModel2 = this.mHotViewModel;
            Intrinsics.f(absSubjectListViewModel2, "null cannot be cast to non-null type com.transsion.moviedetail.viewmodel.HotViewModel");
            HotViewModel.c0((HotViewModel) absSubjectListViewModel2, (String) null, 0, 3, (Object) null);
            return;
        }
        j jVar = this.mAdapter;
        if (jVar != null) {
            jVar.Y0(getLocalNoNetworkView(false));
        }
    }

    private final void like(String str, Boolean bool) {
        boolean c11 = Intrinsics.c(bool, Boolean.TRUE);
        if (m.f34545a.e()) {
            AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
            if (absSubjectListViewModel != null) {
                absSubjectListViewModel.C(str, c11 ? 1 : 0);
                return;
            }
            return;
        }
        uh.b.f35468a.d(R$string.no_network_tips);
    }

    private final void loadMore() {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
            if (absSubjectListViewModel != null) {
                absSubjectListViewModel.E(false);
                return;
            }
            return;
        }
        uh.b.f35468a.d(R$string.no_network_tips);
        g gVar = (g) getMViewBinding();
        if (gVar != null && (recyclerView = gVar.f50771b) != null) {
            recyclerView.postDelayed(new w1(this), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void loadMore$lambda$42(SubjectListFragment subjectListFragment) {
        f h02;
        j jVar = subjectListFragment.mAdapter;
        if (jVar != null && (h02 = jVar.h0()) != null) {
            h02.v();
        }
    }

    private final void localLogPause() {
        sj.b bVar = this.mExposureHelper;
        if (bVar != null) {
            bVar.f();
        }
    }

    /* access modifiers changed from: private */
    public static final IAudioApi mAudioApi_delegate$lambda$1() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final HashSet mExposureList_delegate$lambda$4() {
        return new HashSet();
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi mFloatApi_delegate$lambda$2() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IRoomApi mRoomApi_delegate$lambda$3() {
        return (IRoomApi) TheRouter.d(IRoomApi.class, new Object[0]);
    }

    @JvmStatic
    public static final SubjectListFragment newInstance(Bundle bundle, Class<? extends AbsSubjectListViewModel> cls) {
        return Companion.a(bundle, cls);
    }

    private final void observeComment() {
        g2 g2Var = new g2(this);
        String name = CommentEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, g2Var);
    }

    /* access modifiers changed from: private */
    public static final Unit observeComment$lambda$58(SubjectListFragment subjectListFragment, CommentEvent commentEvent) {
        PostSubjectItem postSubjectItem;
        int i11;
        Stat stat;
        long j11;
        long j12;
        List<Object> data;
        List<Object> data2;
        Intrinsics.h(commentEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            j jVar = subjectListFragment.mAdapter;
            int i12 = -1;
            if (jVar != null && (data2 = jVar.getData()) != null) {
                Iterator<Object> it = data2.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), commentEvent.getSubjectId())) {
                        i12 = i13;
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            if (i12 >= 0) {
                j jVar2 = subjectListFragment.mAdapter;
                if (jVar2 == null || (data = jVar2.getData()) == null) {
                    postSubjectItem = null;
                } else {
                    postSubjectItem = (PostSubjectItem) data.get(i12);
                }
                if (!(postSubjectItem == null || (stat = postSubjectItem.getStat()) == null)) {
                    try {
                        if (commentEvent.getStatus()) {
                            Long commentCount = stat.getCommentCount();
                            if (commentCount != null) {
                                j12 = commentCount.longValue();
                            } else {
                                j12 = 0;
                            }
                            stat.setCommentCount(Long.valueOf(j12 + 1));
                        } else {
                            Long commentCount2 = stat.getCommentCount();
                            if (commentCount2 != null) {
                                j11 = commentCount2.longValue();
                            } else {
                                j11 = 1;
                            }
                            stat.setCommentCount(Long.valueOf(j11 - 1));
                        }
                    } catch (Exception e11) {
                        a.C0299a.g(lg.a.f27369a, " callback change data fail " + e11.getMessage(), false, 2, (Object) null);
                    }
                }
                j jVar3 = subjectListFragment.mAdapter;
                if (jVar3 != null) {
                    if (jVar3 != null) {
                        i11 = jVar3.a0();
                    } else {
                        i11 = 0;
                    }
                    jVar3.notifyItemChanged(i12 + i11);
                }
            }
        } catch (Exception e12) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail " + e12.getMessage(), false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void observeDelete() {
        v1 v1Var = new v1(this);
        String name = uy.b.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, v1Var);
    }

    /* access modifiers changed from: private */
    public static final Unit observeDelete$lambda$51(SubjectListFragment subjectListFragment, uy.b bVar) {
        j jVar;
        List<Object> data;
        Intrinsics.h(bVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            j jVar2 = subjectListFragment.mAdapter;
            int i11 = -1;
            if (jVar2 != null && (data = jVar2.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), bVar.a())) {
                        i11 = i12;
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            if (i11 >= 0 && (jVar = subjectListFragment.mAdapter) != null) {
                jVar.G0(i11);
            }
            subjectListFragment.checkToShowEmptyView();
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void observeLike() {
        x1 x1Var = new x1(this);
        String name = LikeEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, x1Var);
    }

    /* access modifiers changed from: private */
    public static final Unit observeLike$lambda$55(SubjectListFragment subjectListFragment, LikeEvent likeEvent) {
        int i11;
        PostSubjectItem postSubjectItem;
        int i12;
        Stat stat;
        Object obj;
        long j11;
        List<Object> data;
        List<Object> data2;
        int i13 = 1;
        Intrinsics.h(likeEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            j jVar = subjectListFragment.mAdapter;
            if (jVar != null && (data2 = jVar.getData()) != null) {
                Iterator<Object> it = data2.iterator();
                i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c(((PostSubjectItem) it.next()).getPostId(), likeEvent.getSubjectId())) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            i11 = -1;
            if (i11 >= 0) {
                j jVar2 = subjectListFragment.mAdapter;
                if (jVar2 == null || (data = jVar2.getData()) == null) {
                    postSubjectItem = null;
                } else {
                    postSubjectItem = (PostSubjectItem) data.get(i11);
                }
                if (postSubjectItem != null) {
                    postSubjectItem.setHasLike(Boolean.valueOf(likeEvent.getLike()));
                }
                if (!(postSubjectItem == null || (stat = postSubjectItem.getStat()) == null)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        Long likeCount = stat.getLikeCount();
                        if (likeCount != null) {
                            j11 = likeCount.longValue();
                        } else {
                            j11 = 0;
                        }
                        if (!likeEvent.getLike()) {
                            i13 = -1;
                        }
                        stat.setLikeCount(Long.valueOf(j11 + ((long) i13)));
                        obj = Result.m1constructorimpl(Unit.f74408a);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m1constructorimpl(ResultKt.a(th2));
                    }
                    Result.m0boximpl(obj);
                }
                j jVar3 = subjectListFragment.mAdapter;
                if (jVar3 != null) {
                    if (jVar3 != null) {
                        i12 = jVar3.a0();
                    } else {
                        i12 = 0;
                    }
                    jVar3.notifyItemChanged(i11 + i12, Boolean.valueOf(likeEvent.getLike()));
                }
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void onDownLoadClick(PostSubjectItem postSubjectItem) {
        if (Build.VERSION.SDK_INT >= 29) {
            PostSaveHelper.f59033a.e(postSubjectItem);
            return;
        }
        Context context = getContext();
        if (context == null) {
            context = Utils.a();
        }
        if (androidx.core.content.b.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            Context context2 = getContext();
            if (context2 == null) {
                context2 = Utils.a();
            }
            if (androidx.core.content.b.checkSelfPermission(context2, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                PostSaveHelper.f59033a.e(postSubjectItem);
                return;
            }
        }
        requestPermission();
    }

    private final void openDetail(PostSubjectItem postSubjectItem, boolean z10) {
        PostListSource postListSource;
        String str;
        String str2;
        String str3;
        String str4;
        PostListSource postListSource2;
        Media media;
        boolean z11 = false;
        IPostDetailApi iPostDetailApi = (IPostDetailApi) TheRouter.d(IPostDetailApi.class, new Object[0]);
        AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
        if (absSubjectListViewModel != null) {
            postListSource = absSubjectListViewModel.A();
        } else {
            postListSource = null;
        }
        PostListSource postListSource3 = PostListSource.PROFILE;
        if (!(postListSource == postListSource3 || postSubjectItem == null || iPostDetailApi == null)) {
            iPostDetailApi.i(postSubjectItem);
        }
        Navigator J = TheRouter.c("/post/detail").K(WebConstants.PAGE_FROM, pageName()).J("item_object", postSubjectItem);
        if (postSubjectItem != null) {
            str = postSubjectItem.getOps();
        } else {
            str = null;
        }
        Navigator K = J.K("rec_ops", str);
        if (postSubjectItem != null) {
            str2 = postSubjectItem.getPostId();
        } else {
            str2 = null;
        }
        Navigator K2 = K.K("id", str2);
        if (postSubjectItem != null) {
            str3 = postSubjectItem.getItemType();
        } else {
            str3 = null;
        }
        Navigator K3 = K2.K("item_type", str3);
        if (postSubjectItem == null || (media = postSubjectItem.getMedia()) == null) {
            str4 = null;
        } else {
            str4 = media.getMediaType();
        }
        Navigator z12 = K3.K("media_type", str4).z("from_comment", z10);
        AbsSubjectListViewModel absSubjectListViewModel2 = this.mHotViewModel;
        if (absSubjectListViewModel2 != null) {
            postListSource2 = absSubjectListViewModel2.A();
        } else {
            postListSource2 = null;
        }
        if (postListSource2 != postListSource3) {
            z11 = true;
        }
        Navigator.x(z12.z("video_load_more", z11), getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String pageName() {
        String str = this.curPageName;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* access modifiers changed from: private */
    public final void removePost(String str) {
        j jVar = this.mAdapter;
        if (jVar != null) {
            int i11 = 0;
            for (Object next : jVar.getData()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                if (!Intrinsics.c(((PostSubjectItem) next).getPostId(), str)) {
                    i11 = i12;
                } else if (jVar.getItemCount() > 2) {
                    jVar.getData().remove(i11);
                    jVar.notifyDataSetChanged();
                    return;
                } else {
                    jVar.getData().clear();
                    jVar.notifyDataSetChanged();
                    checkToShowEmptyView();
                    return;
                }
            }
        }
    }

    private final void requestPermission() {
        requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, FileHelper.f56571a.l());
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void share(com.transsion.moviedetailapi.bean.PostSubjectItem r18) {
        /*
            r17 = this;
            com.transsnet.loginapi.ILoginApi r0 = r17.getMLoginApi()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            com.transsnet.loginapi.bean.UserInfo r0 = r0.i()
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            if (r0 == 0) goto L_0x0014
            java.lang.String r2 = r0.getUserId()
            goto L_0x0015
        L_0x0014:
            r2 = r1
        L_0x0015:
            if (r2 == 0) goto L_0x0032
            java.lang.String r0 = r0.getUserId()
            if (r18 == 0) goto L_0x0028
            com.transsion.moviedetailapi.bean.User r2 = r18.getUser()
            if (r2 == 0) goto L_0x0028
            java.lang.String r2 = r2.getUserId()
            goto L_0x0029
        L_0x0028:
            r2 = r1
        L_0x0029:
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
            if (r0 == 0) goto L_0x0032
            r0 = 1
        L_0x0030:
            r10 = r0
            goto L_0x0034
        L_0x0032:
            r0 = 0
            goto L_0x0030
        L_0x0034:
            com.transsion.share.share.ShareDialogFragment$a r2 = com.transsion.share.share.ShareDialogFragment.f64753s
            com.transsion.share.bean.PostType r3 = com.transsion.share.bean.PostType.POST_TYPE
            if (r18 == 0) goto L_0x0040
            java.lang.String r0 = r18.getPostId()
            r4 = r0
            goto L_0x0041
        L_0x0040:
            r4 = r1
        L_0x0041:
            if (r18 == 0) goto L_0x004f
            com.transsion.moviedetailapi.bean.User r0 = r18.getUser()
            if (r0 == 0) goto L_0x004f
            java.lang.String r0 = r0.getUserId()
            r5 = r0
            goto L_0x0050
        L_0x004f:
            r5 = r1
        L_0x0050:
            com.transsion.usercenterapi.ReportType r0 = com.transsion.usercenterapi.ReportType.POST
            java.lang.String r6 = r0.getValue()
            if (r18 == 0) goto L_0x005c
            java.lang.String r1 = r18.getTitle()
        L_0x005c:
            r7 = r1
            r15 = 3328(0xd00, float:4.664E-42)
            r16 = 0
            java.lang.String r8 = ""
            r9 = 0
            r11 = 0
            java.lang.String r12 = "postdetail"
            r13 = 0
            r14 = 0
            com.transsion.share.share.ShareDialogFragment r0 = com.transsion.share.share.ShareDialogFragment.a.b(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.transsion.moviedetail.fragment.SubjectListFragment$e r1 = new com.transsion.moviedetail.fragment.SubjectListFragment$e
            r2 = r17
            r1.<init>(r2)
            r0.G0(r1)
            androidx.fragment.app.FragmentManager r1 = r17.getChildFragmentManager()
            java.lang.String r3 = "share"
            r0.show((androidx.fragment.app.FragmentManager) r1, (java.lang.String) r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.SubjectListFragment.share(com.transsion.moviedetailapi.bean.PostSubjectItem):void");
    }

    private final void showAudioFloating(PostSubjectItem postSubjectItem) {
        Audio audio;
        String str;
        Long l11;
        Long l12;
        String str2;
        Integer num;
        String str3;
        String str4;
        String str5;
        Integer size;
        List<Audio> audio2;
        PostSubjectItem postSubjectItem2 = postSubjectItem;
        if (postSubjectItem2 != null) {
            String coverUrl$default = PostSubjectItem.getCoverUrl$default(postSubjectItem2, false, 1, (Object) null);
            Media media = postSubjectItem.getMedia();
            if (media == null || (audio2 = media.getAudio()) == null || audio2.isEmpty()) {
                audio = null;
            } else {
                audio = audio2.get(0);
            }
            Audio audio3 = audio;
            if (audio3 == null || (str = audio3.getUrl()) == null) {
                str = "";
            }
            if (audio3 != null) {
                l11 = audio3.getDuration();
            } else {
                l11 = null;
            }
            if (audio3 == null || (size = audio3.getSize()) == null) {
                l12 = null;
            } else {
                l12 = Long.valueOf((long) size.intValue());
            }
            if (audio3 != null) {
                str2 = audio3.getUrl();
            } else {
                str2 = null;
            }
            String title = postSubjectItem.getTitle();
            String content = postSubjectItem.getContent();
            if (content == null) {
                content = "";
            }
            if (audio3 != null) {
                num = audio3.getBitrate();
            } else {
                num = null;
            }
            String postId = postSubjectItem.getPostId();
            Subject subject = postSubjectItem.getSubject();
            if (subject != null) {
                str3 = subject.getSubjectId();
            } else {
                str3 = null;
            }
            Subject subject2 = postSubjectItem.getSubject();
            if (subject2 != null) {
                str4 = subject2.getTitle();
            } else {
                str4 = null;
            }
            Group group = postSubjectItem.getGroup();
            if (group != null) {
                str5 = group.getGroupId();
            } else {
                str5 = null;
            }
            AudioBean audioBean = new AudioBean(str, coverUrl$default, l11, l12, str2, title, content, num, (Long) null, (Long) null, (String) null, (String) null, (String) null, postId, str3, str5, 0, str4, 0, 0, 859904, (DefaultConstructorMarker) null);
            IFloatingApi mFloatApi = getMFloatApi();
            if (mFloatApi != null) {
                mFloatApi.a(new WeakReference((Activity) getContext()), audioBean);
            }
            audioBean.setOps(postSubjectItem.getRec_ops());
            IAudioApi mAudioApi = getMAudioApi();
            if (mAudioApi != null) {
                IAudioApi.a.a(mAudioApi, audioBean, false, 2, (Object) null);
            }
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

    /* access modifiers changed from: private */
    public final String subpageName() {
        String str;
        AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
        if (absSubjectListViewModel != null) {
            ProfileSubSource B = absSubjectListViewModel.B();
            if (B != null) {
                str = B.getValue();
            } else {
                str = null;
            }
            if (str == null) {
                return "";
            }
            return str;
        }
        return "";
    }

    private final void toWeb(String str) {
        Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", str), requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final void updateDeletePost(BaseDto<String> baseDto) {
        String str;
        List<Object> data;
        List<Object> data2;
        List<Object> data3;
        List<Object> list = null;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "0")) {
            j jVar = this.mAdapter;
            if (jVar != null) {
                list = jVar.getData();
            }
            if (list != null) {
                int i11 = 0;
                for (Object next : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    PostSubjectItem postSubjectItem = (PostSubjectItem) next;
                    if (Intrinsics.c(postSubjectItem.getPostId(), baseDto.getData())) {
                        j jVar2 = this.mAdapter;
                        if (jVar2 == null || (data2 = jVar2.getData()) == null || data2.size() != 1) {
                            j jVar3 = this.mAdapter;
                            if (jVar3 != null) {
                                jVar3.notifyItemRemoved(i11);
                            }
                            j jVar4 = this.mAdapter;
                            if (jVar4 != null && (data = jVar4.getData()) != null) {
                                data.remove(postSubjectItem);
                                return;
                            }
                            return;
                        }
                        j jVar5 = this.mAdapter;
                        if (!(jVar5 == null || (data3 = jVar5.getData()) == null)) {
                            data3.remove(postSubjectItem);
                        }
                        j jVar6 = this.mAdapter;
                        if (jVar6 != null) {
                            jVar6.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    i11 = i12;
                }
                return;
            }
            return;
        }
        uh.b.f35468a.e(getString(com.transsion.moviedetail.R$string.delete_post_failed));
    }

    private final void updateLikeStatus(LikeBean likeBean) {
        List<Object> data;
        Boolean bool;
        j jVar = this.mAdapter;
        if (jVar != null && (data = jVar.getData()) != null) {
            int i11 = 0;
            for (Object next : data) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                PostSubjectItem postSubjectItem = (PostSubjectItem) next;
                if (!Intrinsics.c(likeBean.isAffected(), Boolean.TRUE) || !Intrinsics.c(postSubjectItem.getPostId(), likeBean.getPostId())) {
                    i11 = i12;
                } else {
                    Boolean hasLike = postSubjectItem.getHasLike();
                    Long l11 = null;
                    if (hasLike != null) {
                        bool = Boolean.valueOf(!hasLike.booleanValue());
                    } else {
                        bool = null;
                    }
                    postSubjectItem.setHasLike(bool);
                    Stat stat = postSubjectItem.getStat();
                    if (stat != null) {
                        Integer likes = likeBean.getLikes();
                        if (likes != null) {
                            l11 = Long.valueOf((long) likes.intValue());
                        }
                        stat.setLikeCount(l11);
                    }
                    j jVar2 = this.mAdapter;
                    if (jVar2 != null) {
                        jVar2.notifyItemChanged(i11);
                        return;
                    }
                    return;
                }
            }
        }
    }

    private final void updateSubjectList(PostSubjectBean postSubjectBean) {
        boolean z10;
        Object obj;
        f h02;
        Pager pager;
        f h03;
        j jVar;
        f h04;
        List list;
        PostSubjectItem recommendRoomsBean;
        f h05;
        f h06;
        j jVar2;
        f h07;
        if (postSubjectBean == null) {
            j jVar3 = this.mAdapter;
            if (!(jVar3 == null || (h06 = jVar3.h0()) == null || !h06.r() || (jVar2 = this.mAdapter) == null || (h07 = jVar2.h0()) == null)) {
                h07.v();
            }
        } else {
            if (postSubjectBean.getSubject() != null) {
                this.mSubject = postSubjectBean.getSubject();
            }
            List<PostSubjectItem> items = postSubjectBean.getItems();
            if (items != null) {
                j jVar4 = this.mAdapter;
                if (jVar4 == null || (list = jVar4.getData()) == null) {
                    list = new ArrayList();
                }
                ArrayList arrayList = new ArrayList();
                if (!list.isEmpty()) {
                    for (PostSubjectItem next : items) {
                        if (!list.contains(next)) {
                            Subject subject = this.mSubject;
                            if (subject != null) {
                                next.setSubject(subject);
                            }
                            arrayList.add(next);
                        }
                    }
                } else {
                    for (PostSubjectItem postSubjectItem : items) {
                        Subject subject2 = this.mSubject;
                        if (subject2 != null) {
                            postSubjectItem.setSubject(subject2);
                        }
                    }
                    arrayList.addAll(items);
                }
                List<Object> list2 = null;
                if (arrayList.isEmpty()) {
                    j jVar5 = this.mAdapter;
                    if (!(jVar5 == null || (h05 = jVar5.h0()) == null)) {
                        f.u(h05, false, 1, (Object) null);
                    }
                    checkToShowEmptyView();
                    return;
                }
                if (this.mHotViewModel instanceof HotViewModel) {
                    j jVar6 = this.mAdapter;
                    if (jVar6 != null) {
                        list2 = jVar6.getData();
                    }
                    Collection collection = list2;
                    if (collection == null || collection.isEmpty()) {
                        AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
                        Intrinsics.f(absSubjectListViewModel, "null cannot be cast to non-null type com.transsion.moviedetail.viewmodel.HotViewModel");
                        RoomBean roomBean = (RoomBean) ((HotViewModel) absSubjectListViewModel).d0().f();
                        if (!(roomBean == null || (recommendRoomsBean = getRecommendRoomsBean(roomBean)) == null)) {
                            arrayList.add(0, recommendRoomsBean);
                        }
                    }
                }
                j jVar7 = this.mAdapter;
                if (jVar7 != null) {
                    jVar7.q(arrayList);
                }
            }
        }
        j jVar8 = this.mAdapter;
        if (!(jVar8 == null || (h03 = jVar8.h0()) == null || !h03.r() || (jVar = this.mAdapter) == null || (h04 = jVar.h0()) == null)) {
            h04.s();
        }
        if (postSubjectBean == null || (pager = postSubjectBean.getPager()) == null) {
            z10 = false;
        } else {
            z10 = Intrinsics.c(pager.getHasMore(), Boolean.FALSE);
        }
        if (z10) {
            j jVar9 = this.mAdapter;
            if (!(jVar9 == null || (h02 = jVar9.h0()) == null)) {
                h02.t(false);
            }
            try {
                Result.Companion companion = Result.Companion;
                insertLast();
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m4exceptionOrNullimpl(obj);
        }
        checkToShowEmptyView();
    }

    public View getEmptyView(boolean z10) {
        if (this.mEmptyLayout == null) {
            aq.c cVar = null;
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_hot_empty_view, (ViewGroup) null);
            x a11 = x.a(inflate);
            Intrinsics.g(a11, "bind(...)");
            if (this.mHotViewModel instanceof HotViewModel) {
                if (this.mRoomView == null) {
                    IRoomApi mRoomApi = getMRoomApi();
                    if (mRoomApi != null) {
                        Context context = inflate.getContext();
                        Intrinsics.g(context, "getContext(...)");
                        cVar = mRoomApi.c(context, RoomsViewType.TYPE_SUBJECT_DETAIL);
                    }
                    this.mRoomView = cVar;
                }
                FrameLayout frameLayout = a11.f50949c;
                aq.c cVar2 = this.mRoomView;
                Intrinsics.e(cVar2);
                frameLayout.addView(cVar2.getView());
            }
            FrameLayout frameLayout2 = a11.f50948b;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            StateView stateView = new StateView(requireContext);
            stateView.showData(2, 2, z10, getPageStateLayoutTitle(), getEmptyDescText());
            frameLayout2.addView(stateView);
            this.mEmptyLayout = inflate;
        }
        View view = this.mEmptyLayout;
        Intrinsics.e(view);
        return view;
    }

    public View getLoadingView() {
        return LayoutInflater.from(requireContext()).inflate(R$layout.layout_commnets_loading_view, getFlStateView(), false);
    }

    public View getLocalNoNetworkView(boolean z10) {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.layout_state_view, (ViewGroup) null);
        y a11 = y.a(inflate);
        Intrinsics.g(a11, "bind(...)");
        a11.f50953d.setOnClickListener(new d2(this));
        Intrinsics.g(inflate, "apply(...)");
        return inflate;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        initExposureHelper();
    }

    public void initViewData() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        initAd();
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (recyclerView2 = gVar.f50771b) == null)) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        }
        j jVar = new j(new ArrayList(), this.mHotViewModel, pageName(), hj.i.f61672a.i());
        f h02 = jVar.h0();
        h02.C(new SubjectCommentsLoadMoreView());
        h02.z(true);
        h02.D(new m2(this));
        jVar.R0(new d());
        jVar.w1(new n2(this));
        initScrollListener();
        jVar.l(R$id.fl_cover, R$id.tv_room_name, R$id.tv_post_date, R$id.v_post_like, R$id.v_post_download, R$id.v_post_comment, R$id.v_post_share, R$id.cl_subject_content, R$id.tv_room_tag);
        jVar.s1(new t1(this));
        this.mAdapter = jVar;
        g gVar2 = (g) getMViewBinding();
        if (!(gVar2 == null || (recyclerView = gVar2.f50771b) == null)) {
            recyclerView.setAdapter(this.mAdapter);
        }
        initLiveData();
        initClickListener();
        observeDelete();
        observeLike();
        observeComment();
        initLaunch();
        initPlayer();
        initListVideoPreload();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(pageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        List<Object> data;
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        super.onConnected(network, networkCapabilities);
        j jVar = this.mAdapter;
        if (jVar == null || (data = jVar.getData()) == null || !data.isEmpty()) {
            loadMore();
        } else {
            lazyLoadData();
        }
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [com.transsion.moviedetailapi.AbsSubjectListViewModel] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            super.onCreate(r6)
            android.os.Bundle r6 = r5.getArguments()     // Catch:{ Exception -> 0x00a2 }
            r0 = 0
            if (r6 == 0) goto L_0x0011
            java.lang.String r1 = "view_model_type"
            java.io.Serializable r6 = r6.getSerializable(r1)     // Catch:{ Exception -> 0x00a2 }
            goto L_0x0012
        L_0x0011:
            r6 = r0
        L_0x0012:
            java.lang.String r1 = "null cannot be cast to non-null type java.lang.Class<com.transsion.moviedetailapi.AbsSubjectListViewModel>"
            kotlin.jvm.internal.Intrinsics.f(r6, r1)     // Catch:{ Exception -> 0x00a2 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ Exception -> 0x00a2 }
            androidx.lifecycle.v0 r1 = new androidx.lifecycle.v0     // Catch:{ Exception -> 0x00a2 }
            r1.<init>((androidx.lifecycle.y0) r5)     // Catch:{ Exception -> 0x00a2 }
            androidx.lifecycle.t0 r6 = r1.a(r6)     // Catch:{ Exception -> 0x00a2 }
            com.transsion.moviedetailapi.AbsSubjectListViewModel r6 = (com.transsion.moviedetailapi.AbsSubjectListViewModel) r6     // Catch:{ Exception -> 0x00a2 }
            r5.mHotViewModel = r6     // Catch:{ Exception -> 0x00a2 }
            if (r6 == 0) goto L_0x002f
            android.os.Bundle r1 = r5.getArguments()     // Catch:{ Exception -> 0x00a2 }
            r6.F(r1)     // Catch:{ Exception -> 0x00a2 }
        L_0x002f:
            android.os.Bundle r6 = r5.getArguments()     // Catch:{ Exception -> 0x00a2 }
            if (r6 == 0) goto L_0x003c
            java.lang.String r1 = "page_name"
            java.lang.String r6 = r6.getString(r1)     // Catch:{ Exception -> 0x00a2 }
            goto L_0x003d
        L_0x003c:
            r6 = r0
        L_0x003d:
            r5.curPageName = r6     // Catch:{ Exception -> 0x00a2 }
            com.transsion.moviedetailapi.AbsSubjectListViewModel r6 = r5.mHotViewModel     // Catch:{ Exception -> 0x00a2 }
            if (r6 == 0) goto L_0x004c
            hj.i r1 = hj.i.f61672a     // Catch:{ Exception -> 0x00a2 }
            java.lang.String r1 = r1.i()     // Catch:{ Exception -> 0x00a2 }
            r6.N(r1)     // Catch:{ Exception -> 0x00a2 }
        L_0x004c:
            com.transsion.moviedetailapi.AbsSubjectListViewModel r6 = r5.mHotViewModel     // Catch:{ Exception -> 0x00a2 }
            boolean r6 = r6 instanceof com.transsion.moviedetail.viewmodel.HotViewModel     // Catch:{ Exception -> 0x00a2 }
            if (r6 == 0) goto L_0x00a2
            hj.b r6 = r5.getLogViewConfig()     // Catch:{ Exception -> 0x00a2 }
            java.lang.String r1 = ""
            if (r6 == 0) goto L_0x007b
            java.util.HashMap r6 = r6.g()     // Catch:{ Exception -> 0x00a2 }
            if (r6 == 0) goto L_0x007b
            java.lang.String r2 = "subject_id"
            com.transsion.moviedetailapi.AbsSubjectListViewModel r3 = r5.mHotViewModel     // Catch:{ Exception -> 0x00a2 }
            boolean r4 = r3 instanceof com.transsion.moviedetail.viewmodel.HotViewModel     // Catch:{ Exception -> 0x00a2 }
            if (r4 == 0) goto L_0x006b
            com.transsion.moviedetail.viewmodel.HotViewModel r3 = (com.transsion.moviedetail.viewmodel.HotViewModel) r3     // Catch:{ Exception -> 0x00a2 }
            goto L_0x006c
        L_0x006b:
            r3 = r0
        L_0x006c:
            if (r3 == 0) goto L_0x0074
            java.lang.String r3 = r3.f0()     // Catch:{ Exception -> 0x00a2 }
            if (r3 != 0) goto L_0x0075
        L_0x0074:
            r3 = r1
        L_0x0075:
            java.lang.Object r6 = r6.put(r2, r3)     // Catch:{ Exception -> 0x00a2 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x00a2 }
        L_0x007b:
            hj.b r6 = r5.getLogViewConfig()     // Catch:{ Exception -> 0x00a2 }
            if (r6 == 0) goto L_0x00a2
            java.util.HashMap r6 = r6.g()     // Catch:{ Exception -> 0x00a2 }
            if (r6 == 0) goto L_0x00a2
            java.lang.String r2 = "ops"
            com.transsion.moviedetailapi.AbsSubjectListViewModel r3 = r5.mHotViewModel     // Catch:{ Exception -> 0x00a2 }
            boolean r4 = r3 instanceof com.transsion.moviedetail.viewmodel.HotViewModel     // Catch:{ Exception -> 0x00a2 }
            if (r4 == 0) goto L_0x0092
            r0 = r3
            com.transsion.moviedetail.viewmodel.HotViewModel r0 = (com.transsion.moviedetail.viewmodel.HotViewModel) r0     // Catch:{ Exception -> 0x00a2 }
        L_0x0092:
            if (r0 == 0) goto L_0x009c
            java.lang.String r0 = r0.Z()     // Catch:{ Exception -> 0x00a2 }
            if (r0 != 0) goto L_0x009b
            goto L_0x009c
        L_0x009b:
            r1 = r0
        L_0x009c:
            java.lang.Object r6 = r6.put(r2, r1)     // Catch:{ Exception -> 0x00a2 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x00a2 }
        L_0x00a2:
            hj.b r6 = r5.getLogViewConfig()
            if (r6 == 0) goto L_0x00ba
            java.util.HashMap r6 = r6.g()
            if (r6 == 0) goto L_0x00ba
            java.lang.String r0 = "subpage_name"
            java.lang.String r1 = r5.subpageName()
            java.lang.Object r6 = r6.put(r0, r1)
            java.lang.String r6 = (java.lang.String) r6
        L_0x00ba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.SubjectListFragment.onCreate(android.os.Bundle):void");
    }

    public void onDestroy() {
        com.transsion.ninegridview.a aVar = this.mGifPlayerManager;
        if (aVar != null) {
            aVar.f();
        }
        super.onDestroy();
        androidx.activity.result.b bVar = this.postDetailLauncher;
        if (bVar != null) {
            bVar.c();
        }
        BiddingListManager biddingListManager = this.middleListManager;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
        BiddingNativeManager biddingNativeManager = this.nativeManager;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
                localLogPause();
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        super.onPause();
        localLogPause();
        com.transsion.ninegridview.a aVar = this.mGifPlayerManager;
        if (aVar != null) {
            aVar.k();
        }
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != FileHelper.f56571a.l()) {
            return;
        }
        if (iArr.length > 1 && iArr[0] == 0 && iArr[1] == 0) {
            PostSaveHelper.f59033a.e(this.mPostSubjectItem);
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type android.app.Activity");
        if (!ActivityCompat.j(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            showSettingDialog();
        }
    }

    public void onResume() {
        super.onResume();
        com.transsion.ninegridview.a aVar = this.mGifPlayerManager;
        if (aVar != null) {
            aVar.l();
        }
        if (this.isFirst) {
            this.isFirst = false;
            lazyLoadData();
        }
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        com.transsion.ninegridview.helper.b bVar = com.transsion.ninegridview.helper.b.f56580a;
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type android.app.Activity");
        bVar.a(activity, 101);
    }

    public void onScreenChange(boolean z10) {
        if (!isAdded() || isHidden() || !isResumed()) {
            return;
        }
        if (z10) {
            logPause();
            localLogPause();
            return;
        }
        logResume();
    }

    public final void refresh() {
        AbsSubjectListViewModel absSubjectListViewModel = this.mHotViewModel;
        if (absSubjectListViewModel != null) {
            absSubjectListViewModel.F(getArguments());
        }
        j jVar = this.mAdapter;
        if (jVar != null) {
            jVar.Q1();
        }
        com.transsion.ninegridview.a aVar = this.mGifPlayerManager;
        if (aVar != null) {
            aVar.m();
        }
        lazyLoadData();
    }

    public void retryLoadData() {
        lazyLoadData();
    }

    public g getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        g c11 = g.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    private final void initClickListener() {
    }

    public void initViewModel() {
    }
}
