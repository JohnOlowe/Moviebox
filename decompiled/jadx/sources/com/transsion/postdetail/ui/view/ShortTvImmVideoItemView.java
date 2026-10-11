package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.util.j;
import com.transsion.baseui.widget.f;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel;
import com.transsion.postdetail.shorttv.k;
import com.transsion.postdetail.util.n;
import com.transsion.postdetail.util.t;
import com.transsion.postdetail.viewmodel.x;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.usercenterapi.ReportType;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import ej.f;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import so.l0;

@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u0002Ä\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B!\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\rB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0011JE\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010#\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J)\u0010.\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\t¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u001b2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\u0006\u00101\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b9\u0010\u0011J\u0019\u0010<\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u000f¢\u0006\u0004\b>\u0010\u0011J\u0015\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u0018¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u0018¢\u0006\u0004\bC\u0010AJ\u000f\u0010D\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010\u0011J\u001f\u0010G\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\tH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u000fH\u0016¢\u0006\u0004\bI\u0010\u0011J\u0019\u0010J\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bJ\u0010=J\u0019\u0010K\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bK\u0010=J\u0019\u0010L\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bL\u0010=J!\u0010O\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020M2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bO\u0010PJ\u0019\u0010Q\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bQ\u0010=J\u0019\u0010R\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bR\u0010=J!\u0010U\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020S2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u000fH\u0016¢\u0006\u0004\bW\u0010\u0011J\u0019\u0010X\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bX\u0010=J\u0019\u0010Z\u001a\u00020\u000f2\b\u0010Y\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bZ\u0010AJ\u000f\u0010[\u001a\u00020\u000fH\u0016¢\u0006\u0004\b[\u0010\u0011J\u0019\u0010]\u001a\u00020\u000f2\b\u0010\\\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u00020\u000f2\b\u0010_\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b`\u0010AJ\u0017\u0010a\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\ba\u0010\rJ\u0017\u0010b\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u000fH\u0002¢\u0006\u0004\bd\u0010\u0011J\u000f\u0010e\u001a\u00020\u000fH\u0002¢\u0006\u0004\be\u0010\u0011J/\u0010h\u001a\u00020\u000f2\b\u0010e\u001a\u0004\u0018\u00010\t2\b\u0010f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u001bH\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bm\u0010nJ\u0017\u0010\\\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b\\\u0010^J\u0019\u0010p\u001a\u00020\u000f2\b\u0010o\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\bp\u0010AJ\u000f\u0010q\u001a\u00020\u000fH\u0002¢\u0006\u0004\bq\u0010\u0011J\u0017\u0010s\u001a\u00020\u000f2\u0006\u0010r\u001a\u00020\u001bH\u0002¢\u0006\u0004\bs\u0010lR\u0014\u0010v\u001a\u00020\u00188\u0002XD¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001b\u0010\u0001\u001a\u0004\u0018\u000108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bf\u0010\u0001R*\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010uR\u001a\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b`\u0010\u0001R\u001b\u0010 \u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bp\u0010\u0001R\"\u0010¥\u0001\u001a\u0005\u0018\u00010¡\u00018BX\u0002¢\u0006\u000f\n\u0005\ba\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¨\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bq\u0010§\u0001R\u0019\u0010«\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010­\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010ª\u0001R\u0018\u0010®\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bm\u0010ª\u0001R\u0019\u0010±\u0001\u001a\u00020M8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0016\u0010³\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\b\\\u0010²\u0001R\u0016\u0010´\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\be\u0010²\u0001R\u0017\u0010¶\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010²\u0001R\u0017\u0010¸\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\b\n\u0006\b·\u0001\u0010²\u0001R\u0017\u0010º\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010²\u0001R\u0016\u0010»\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\bd\u0010²\u0001R\u0017\u0010?\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¼\u0001\u0010uR\u0018\u0010À\u0001\u001a\u00030½\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Á\u0001\u001a\u00020M8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bh\u0010°\u0001R\u0018\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010ª\u0001R\u0018\u0010Ã\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bb\u0010ª\u0001R\u0018\u0010Ç\u0001\u001a\u00030Ä\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010É\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010ª\u0001¨\u0006Ê\u0001²\u0006\f\u0010~\u001a\u00020{8\nX\u0002²\u0006\r\u0010\u0001\u001a\u000208\nX\u0002"}, d2 = {"Lcom/transsion/postdetail/ui/view/ShortTvImmVideoItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/transsion/player/orplayer/f;", "Landroid/view/View$OnClickListener;", "Landroidx/lifecycle/r;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lcom/transsion/moviedetailapi/bean/Subject;", "item", "Landroidx/fragment/app/Fragment;", "fragment", "position", "", "basePostId", "baseItemType", "", "attachToMain", "setData", "(Lcom/transsion/moviedetailapi/bean/Subject;Landroidx/fragment/app/Fragment;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/transsion/player/orplayer/g;", "orPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "setPlayer", "(Lcom/transsion/player/orplayer/g;Lcom/transsion/player/ui/ORPlayerView;)V", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "pagerLayoutManager", "setPagerLayoutManager", "(Lcom/transsion/shorttv/base/pager/PagerLayoutManager;)V", "Landroid/view/View;", "view", "Lcom/transsion/moviedetailapi/bean/Video;", "video", "maxHeight", "addVideoView", "(Landroid/view/View;Lcom/transsion/moviedetailapi/bean/Video;I)V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/lifecycle/u;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "onStateChanged", "(Landroidx/lifecycle/u;Landroidx/lifecycle/Lifecycle$Event;)V", "onPlayerReset", "Lao/e;", "mediaSource", "onPlayerRelease", "(Lao/e;)V", "app2Background", "pageFrom", "videoStartPrepare", "(Ljava/lang/String;)V", "url", "setVideoUrl", "onSetDataSource", "width", "height", "onVideoSizeChanged", "(II)V", "onRenderFirstFrame", "onVideoStart", "onPrepare", "onVideoPause", "", "progress", "onProgress", "(JLao/e;)V", "onLoadingBegin", "onLoadingEnd", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onLoopingStart", "onCompletion", "uuid", "onMediaItemTransition", "setOnSeekCompleteListener", "v", "onClick", "(Landroid/view/View;)V", "type", "n", "p", "F", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "A", "w", "h", "rootHeight", "D", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "show", "setLoading", "(Z)V", "t", "(J)V", "id", "o", "q", "visible", "setContentVisibility", "a", "Ljava/lang/String;", "TAG", "Lso/l0;", "b", "Lso/l0;", "viewBinding", "Lcom/transsion/postdetail/viewmodel/x;", "c", "Lcom/transsion/postdetail/viewmodel/x;", "videoDetailModel", "Lcom/transsion/postdetail/shorttv/ShortTvPlayListViewModel;", "d", "Lcom/transsion/postdetail/shorttv/ShortTvPlayListViewModel;", "shortTvPlayListViewModel", "Lcom/transsion/share/share/ShareDialogFragment;", "e", "Lcom/transsion/share/share/ShareDialogFragment;", "mShareDialog", "f", "Lcom/transsion/moviedetailapi/bean/Subject;", "data", "g", "Landroidx/fragment/app/Fragment;", "Ljava/lang/Boolean;", "videoLoadMore", "i", "Ljava/lang/Integer;", "getPosition", "()Ljava/lang/Integer;", "setPosition", "(Ljava/lang/Integer;)V", "j", "k", "Lcom/transsion/player/orplayer/g;", "l", "Lcom/transsion/player/ui/ORPlayerView;", "m", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "Lcom/transsion/postdetail/ui/view/ImmVideoGuideView;", "Lcom/transsion/postdetail/ui/view/ImmVideoGuideView;", "guideView", "Landroid/view/GestureDetector;", "Landroid/view/GestureDetector;", "gestureDetector", "Lcom/transsnet/loginapi/ILoginApi;", "Lkotlin/Lazy;", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "Lcom/transsion/postdetail/layer/b;", "Lcom/transsion/postdetail/layer/b;", "dotLayer", "r", "Z", "isClickPause", "s", "isHorizontalDragging", "isPageHide", "u", "J", "currentSaveProgress", "I", "resImgLargeWidth", "resImgLargeHeight", "x", "resImgSmallWidth", "y", "resImgSmallHeight", "z", "screenHeight", "dp170", "B", "Ljava/util/concurrent/atomic/AtomicBoolean;", "C", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isSeekToFinish", "nextSeekTo", "E", "isPageRelease", "com/transsion/postdetail/ui/view/ShortTvImmVideoItemView$b", "G", "Lcom/transsion/postdetail/ui/view/ShortTvImmVideoItemView$b;", "favoriteResultObserver", "H", "isPrepare", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvImmVideoItemView extends ConstraintLayout implements f, View.OnClickListener, r {
    private final int A;
    private String B;
    /* access modifiers changed from: private */
    public final AtomicBoolean C;
    /* access modifiers changed from: private */
    public long D;
    private boolean E;
    private boolean F;
    private final b G;
    private boolean H;

    /* renamed from: a  reason: collision with root package name */
    private final String f58905a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final l0 f58906b;

    /* renamed from: c  reason: collision with root package name */
    private x f58907c;

    /* renamed from: d  reason: collision with root package name */
    private ShortTvPlayListViewModel f58908d;

    /* renamed from: e  reason: collision with root package name */
    private ShareDialogFragment f58909e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Subject f58910f;

    /* renamed from: g  reason: collision with root package name */
    private Fragment f58911g;

    /* renamed from: h  reason: collision with root package name */
    private Boolean f58912h;

    /* renamed from: i  reason: collision with root package name */
    private Integer f58913i;

    /* renamed from: j  reason: collision with root package name */
    private String f58914j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public g f58915k;

    /* renamed from: l  reason: collision with root package name */
    private ORPlayerView f58916l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public PagerLayoutManager f58917m;

    /* renamed from: n  reason: collision with root package name */
    private ImmVideoGuideView f58918n;

    /* renamed from: o  reason: collision with root package name */
    private GestureDetector f58919o;

    /* renamed from: p  reason: collision with root package name */
    private final Lazy f58920p;

    /* renamed from: q  reason: collision with root package name */
    private com.transsion.postdetail.layer.b f58921q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f58922r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f58923s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f58924t;

    /* renamed from: u  reason: collision with root package name */
    private long f58925u;

    /* renamed from: v  reason: collision with root package name */
    private final int f58926v;

    /* renamed from: w  reason: collision with root package name */
    private final int f58927w;

    /* renamed from: x  reason: collision with root package name */
    private final int f58928x;

    /* renamed from: y  reason: collision with root package name */
    private final int f58929y;

    /* renamed from: z  reason: collision with root package name */
    private final int f58930z;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f58931a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                androidx.lifecycle.Lifecycle$Event[] r0 = androidx.lifecycle.Lifecycle.Event.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_PAUSE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_RESUME     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_STOP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_START     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f58931a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.ShortTvImmVideoItemView.a.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class b implements c0 {

        /* renamed from: a  reason: collision with root package name */
        private String f58932a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ShortTvImmVideoItemView f58933b;

        b(ShortTvImmVideoItemView shortTvImmVideoItemView) {
            this.f58933b = shortTvImmVideoItemView;
        }

        /* renamed from: a */
        public void onChanged(String str) {
            if (!Intrinsics.c(this.f58932a, str)) {
                this.f58933b.n(str);
            }
        }

        public final void b(String str) {
            this.f58932a = str;
        }
    }

    /* compiled from: source */
    public static final class c extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvImmVideoItemView f58934a;

        c(ShortTvImmVideoItemView shortTvImmVideoItemView) {
            this.f58934a = shortTvImmVideoItemView;
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            return super.onDoubleTap(motionEvent);
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            this.f58934a.w();
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* compiled from: source */
    public static final class e implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvImmVideoItemView f58941a;

        e(ShortTvImmVideoItemView shortTvImmVideoItemView) {
            this.f58941a = shortTvImmVideoItemView;
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
        }

        public void b(String str) {
            this.f58941a.o(str);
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

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvImmVideoItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f58905a = "ImmVideoPlayer";
        this.f58920p = LazyKt.b(new b2());
        this.f58930z = y.c();
        this.A = a0.a(170.0f);
        this.B = "";
        this.C = new AtomicBoolean(true);
        this.E = true;
        this.G = new b(this);
        View.inflate(getContext(), R$layout.layout_short_tv_immersion_video_item_view, this);
        l0 a11 = l0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f58906b = a11;
        a11.f63446s.setOnClickListener(this);
        a11.f63436i.setOnClickListener(this);
        a11.f63438k.setOnClickListener(this);
        a11.f63448u.setOnClickListener(this);
        a11.f63434g.setOnClickListener(this);
        a11.f63437j.setOnClickListener(this);
        a11.f63449v.setOnClickListener(this);
        a11.f63444q.setOnClickListener(this);
        this.f58926v = a0.a(48.0f);
        this.f58927w = a0.a(64.0f);
        this.f58928x = a0.a(24.0f);
        this.f58929y = a0.a(32.0f);
        p(context);
        if (ShortTvImmVideoHelper.f57743k.a().m() > 0) {
            ViewGroup.LayoutParams layoutParams = a11.f63441n.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            if (bVar.bottomMargin < a0.a(35.0f)) {
                bVar.bottomMargin += a0.a(10.0f);
                a11.f63441n.setLayoutParams(bVar);
            }
        }
    }

    private final void A() {
        String str;
        int i11;
        String str2;
        ShortTVItem shortTVFirstEp;
        Media video;
        Video videoAddress;
        Cover cover;
        String url;
        Fragment fragment;
        FragmentActivity activity;
        String str3;
        Cover cover2;
        ShapeableImageView shapeableImageView = this.f58906b.f63438k;
        Intrinsics.g(shapeableImageView, "ivVideoAvatar");
        jg.c.g(shapeableImageView);
        AppCompatImageView appCompatImageView = this.f58906b.f63434g;
        Intrinsics.g(appCompatImageView, "ivDownload");
        jg.c.k(appCompatImageView);
        AppCompatTextView appCompatTextView = this.f58906b.f63449v;
        Intrinsics.g(appCompatTextView, "tvTitle");
        jg.c.k(appCompatTextView);
        BLTextView bLTextView = this.f58906b.f63448u;
        Intrinsics.g(bLTextView, "tvShortTvEp");
        jg.c.k(bLTextView);
        ShapeableImageView shapeableImageView2 = this.f58906b.f63437j;
        Intrinsics.g(shapeableImageView2, "ivShortCover");
        jg.c.k(shapeableImageView2);
        AppCompatTextView appCompatTextView2 = this.f58906b.f63449v;
        Subject subject = this.f58910f;
        T t11 = null;
        if (subject != null) {
            str = subject.getTitle();
        } else {
            str = null;
        }
        appCompatTextView2.setText(str);
        t tVar = t.f59067a;
        Subject subject2 = this.f58910f;
        if (subject2 != null) {
            i11 = subject2.getTotalEpisode();
        } else {
            i11 = 0;
        }
        String a11 = tVar.a(Integer.valueOf(i11));
        AppCompatTextView appCompatTextView3 = this.f58906b.f63444q;
        Subject subject3 = this.f58910f;
        if (subject3 != null) {
            str2 = subject3.getDescription();
        } else {
            str2 = null;
        }
        appCompatTextView3.setText(str2);
        this.f58906b.f63448u.setText(getContext().getString(R$string.short_tv_play_all, new Object[]{a11}));
        com.transsion.baseui.widget.jumpingbeans.a.a(this.f58906b.f63448u).e(0, this.f58906b.f63448u.getText().toString().length()).g(true).i(100).f(0.05f).h(10000).a();
        ShapeableImageView shapeableImageView3 = this.f58906b.f63437j;
        Subject subject4 = this.f58910f;
        if (subject4 == null || !subject4.getBuiltIn()) {
            Subject subject5 = this.f58910f;
            if (!(subject5 == null || (cover = subject5.getCover()) == null || (url = cover.getUrl()) == null || (fragment = this.f58911g) == null || (activity = fragment.getActivity()) == null || activity.isFinishing())) {
                f.b c11 = ej.f.f61182a.m(activity).g(url).m(i.e(21.0f)).c(i.e(30.0f));
                Subject subject6 = this.f58910f;
                if (subject6 == null || (cover2 = subject6.getCover()) == null || (str3 = cover2.getThumbnail()) == null) {
                    str3 = "";
                }
                f.b h11 = c11.l(str3).h(true);
                ShapeableImageView shapeableImageView4 = this.f58906b.f63437j;
                Intrinsics.g(shapeableImageView4, "ivShortCover");
                h11.d(shapeableImageView4);
            }
        } else {
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvImmVideoItemView$updateShortTVInfo$1(this, (Continuation<? super ShortTvImmVideoItemView$updateShortTVInfo$1>) null), 3, (Object) null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Subject subject7 = this.f58910f;
        if (subject7 != null) {
            t11 = subject7.getShortTVFavInfo();
        }
        objectRef.element = t11;
        String str4 = "0";
        if (t11 == null) {
            ShortTVFavInfo shortTVFavInfo = new ShortTVFavInfo((String) null, false, (String) null, 7, (DefaultConstructorMarker) null);
            shortTVFavInfo.setFavoriteNum(str4);
            objectRef.element = shortTVFavInfo;
            Subject subject8 = this.f58910f;
            if (subject8 != null) {
                subject8.setShortTVFavInfo(shortTVFavInfo);
            }
        }
        AppCompatTextView appCompatTextView4 = this.f58906b.f63445r;
        Intrinsics.g(appCompatTextView4, "tvFavorite");
        jg.c.k(appCompatTextView4);
        this.f58906b.f63445r.setSelected(((ShortTVFavInfo) objectRef.element).getHasFavorite());
        AppCompatTextView appCompatTextView5 = this.f58906b.f63445r;
        String favoriteNum = ((ShortTVFavInfo) objectRef.element).getFavoriteNum();
        if (favoriteNum != null) {
            str4 = favoriteNum;
        }
        appCompatTextView5.setText(j.a(Long.parseLong(str4)));
        this.f58906b.f63445r.setOnClickListener(new y1(this, objectRef));
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        z1 z1Var = new z1(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = uy.c.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, z1Var);
        Subject subject9 = this.f58910f;
        if (subject9 != null && (shortTVFirstEp = subject9.getShortTVFirstEp()) != null && (video = shortTVFirstEp.getVideo()) != null && (videoAddress = video.getVideoAddress()) != null) {
            E(this, videoAddress.getWidth(), videoAddress.getHeight(), (Integer) null, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void B(ShortTvImmVideoItemView shortTvImmVideoItemView, Ref.ObjectRef objectRef, View view) {
        String str;
        ShortTvPlayListViewModel shortTvPlayListViewModel;
        k kVar = k.f58113a;
        Subject subject = shortTvImmVideoItemView.f58910f;
        String str2 = null;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Subject subject2 = shortTvImmVideoItemView.f58910f;
        if (subject2 != null) {
            str2 = subject2.getOps();
        }
        k.d(kVar, str, str2, "", ((ShortTVFavInfo) objectRef.element).getHasFavorite(), "shorttv_detail_video", (String) null, 32, (Object) null);
        Subject subject3 = shortTvImmVideoItemView.f58910f;
        if (subject3 != null && (shortTvPlayListViewModel = shortTvImmVideoItemView.f58908d) != null) {
            shortTvPlayListViewModel.d(subject3);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C(ShortTvImmVideoItemView shortTvImmVideoItemView, uy.c cVar) {
        String str;
        String str2;
        ShortTVFavInfo shortTVFavInfo;
        ShortTVFavInfo shortTVFavInfo2;
        Intrinsics.h(cVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            String c11 = cVar.c();
            Subject subject = shortTvImmVideoItemView.f58910f;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            if (!Intrinsics.c(c11, str)) {
                return Unit.f74408a;
            }
            Subject subject2 = shortTvImmVideoItemView.f58910f;
            if (!(subject2 == null || (shortTVFavInfo2 = subject2.getShortTVFavInfo()) == null)) {
                shortTVFavInfo2.update(cVar);
            }
            AppCompatTextView appCompatTextView = shortTvImmVideoItemView.f58906b.f63445r;
            Subject subject3 = shortTvImmVideoItemView.f58910f;
            if (subject3 == null || (shortTVFavInfo = subject3.getShortTVFavInfo()) == null || (str2 = shortTVFavInfo.getFavoriteNum()) == null) {
                str2 = "0";
            }
            appCompatTextView.setText(j.a(Long.parseLong(str2)));
            shortTvImmVideoItemView.f58906b.f63445r.setSelected(cVar.a());
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    private final void D(Integer num, Integer num2, Integer num3) {
        int i11;
        if (num != null && num3 != null && num2 != null && num.intValue() != 0) {
            FrameLayout frameLayout = this.f58906b.f63431d;
            Intrinsics.g(frameLayout, "flContainer");
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                int intValue = (num2.intValue() * y.e()) / num.intValue();
                if (RangesKt.t(1, intValue).o(num3.intValue())) {
                    i11 = (num3.intValue() * num.intValue()) / num2.intValue();
                    intValue = num3.intValue();
                } else {
                    i11 = y.e();
                }
                if (!(i11 == bVar.width && intValue == bVar.height)) {
                    bVar.width = i11;
                    bVar.height = intValue;
                }
                frameLayout.setLayoutParams(bVar);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    static /* synthetic */ void E(ShortTvImmVideoItemView shortTvImmVideoItemView, Integer num, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            ViewGroup viewGroup = (ViewGroup) shortTvImmVideoItemView.f58906b.getRoot().getParent();
            if (viewGroup != null) {
                num3 = Integer.valueOf(viewGroup.getHeight());
            } else {
                num3 = null;
            }
        }
        shortTvImmVideoItemView.D(num, num2, num3);
    }

    private final void F(Subject subject) {
        Media video;
        Cover cover;
        String url;
        Fragment fragment;
        FragmentActivity activity;
        Media video2;
        Cover cover2;
        if (subject.getBuiltIn()) {
            String str = null;
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ShortTvImmVideoItemView$updateVideoInfo$1(subject, this, (Continuation<? super ShortTvImmVideoItemView$updateVideoInfo$1>) null), 3, (Object) null);
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f58905a;
            ShortTVItem shortTVFirstEp = subject.getShortTVFirstEp();
            if (!(shortTVFirstEp == null || (video2 = shortTVFirstEp.getVideo()) == null || (cover2 = video2.getCover()) == null)) {
                str = cover2.getUrl();
            }
            a.C0299a.f(aVar, str2, "set info - cover = " + str, false, 4, (Object) null);
            return;
        }
        ShortTVItem shortTVFirstEp2 = subject.getShortTVFirstEp();
        if (shortTVFirstEp2 != null && (video = shortTVFirstEp2.getVideo()) != null && (cover = video.getCover()) != null && (url = cover.getUrl()) != null && (fragment = this.f58911g) != null && (activity = fragment.getActivity()) != null && !activity.isFinishing()) {
            Glide.with(activity).load(f.a.e(ej.f.f61182a, url, jn.b.f62260e.a(), false, false, 12, (Object) null)).into((ImageView) this.f58906b.f63433f);
        }
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f58920p.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(java.lang.String r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x0046
            int r0 = r3.hashCode()
            r1 = -1550083459(0xffffffffa39b9a7d, float:-1.6870562E-17)
            if (r0 == r1) goto L_0x0036
            r1 = -877500447(0xffffffffcbb267e1, float:-2.3384002E7)
            if (r0 == r1) goto L_0x0026
            r1 = 525878142(0x1f58437e, float:4.5795607E-20)
            if (r0 == r1) goto L_0x0016
            goto L_0x0046
        L_0x0016:
            java.lang.String r0 = "favorite_add"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x001f
            goto L_0x0046
        L_0x001f:
            int r3 = com.transsnet.downloader.R$string.short_tv_favorite_toast
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x0047
        L_0x0026:
            java.lang.String r0 = "favorite_fail"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x002f
            goto L_0x0046
        L_0x002f:
            int r3 = com.tn.lib.widget.R$string.failed_toast
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x0047
        L_0x0036:
            java.lang.String r0 = "favorite_cancel"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x003f
            goto L_0x0046
        L_0x003f:
            int r3 = com.transsnet.downloader.R$string.short_tv_favorite_remove_toast
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x0047
        L_0x0046:
            r3 = 0
        L_0x0047:
            if (r3 == 0) goto L_0x0052
            int r3 = r3.intValue()
            uh.b$a r0 = uh.b.f35468a
            r0.d(r3)
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.ShortTvImmVideoItemView.n(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public final void o(String str) {
        b0 o11;
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f58905a;
        Integer num = this.f58913i;
        a.C0299a.r(aVar, str2, new String[]{"finishAfterReport, position = " + num}, false, 4, (Object) null);
        x xVar = this.f58907c;
        if (xVar != null && (o11 = xVar.o()) != null) {
            o11.q(this.f58913i);
        }
    }

    private final void p(Context context) {
        this.f58919o = new GestureDetector(context, new c(this));
        q();
    }

    private final void q() {
        new com.transsion.baseui.widget.f(getContext(), this.f58906b.f63451x).s(new d(this));
        this.f58906b.f63442o.setOnTouchListener(new d2());
    }

    /* access modifiers changed from: private */
    public static final boolean r(View view, MotionEvent motionEvent) {
        return true;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi s() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public final void setContentVisibility(boolean z10) {
        int i11;
        Group group = this.f58906b.f63432e;
        Intrinsics.g(group, "groupContent");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        group.setVisibility(i11);
    }

    public static /* synthetic */ void setData$default(ShortTvImmVideoItemView shortTvImmVideoItemView, Subject subject, Fragment fragment, Integer num, String str, String str2, boolean z10, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            z10 = false;
        }
        shortTvImmVideoItemView.setData(subject, fragment, num, str, str2, z10);
    }

    private final void setLoading(boolean z10) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.l(aVar, "yy", "setLoading:" + z10 + "  " + this, false, 4, (Object) null);
        if (z10) {
            ClipLoading clipLoading = this.f58906b.f63430c;
            Intrinsics.g(clipLoading, "clLoading");
            jg.c.k(clipLoading);
            ProgressBar progressBar = this.f58906b.f63440m;
            Intrinsics.g(progressBar, "progressBar");
            jg.c.g(progressBar);
            this.f58906b.f63430c.start();
            return;
        }
        ProgressBar progressBar2 = this.f58906b.f63440m;
        Intrinsics.g(progressBar2, "progressBar");
        jg.c.k(progressBar2);
        ClipLoading clipLoading2 = this.f58906b.f63430c;
        Intrinsics.g(clipLoading2, "clLoading");
        jg.c.g(clipLoading2);
        this.f58906b.f63430c.stop();
    }

    private final void t(long j11) {
        if (Intrinsics.c(this.f58912h, Boolean.TRUE)) {
            ShortTvImmVideoHelper.a aVar = ShortTvImmVideoHelper.f57743k;
            if (aVar.a().s() && j11 >= 1000) {
                aVar.a().A();
                ImmVideoGuideView a11 = ImmVideoGuideView.Companion.a(this);
                a11.postDelayed(new c2(this), 5000);
                this.f58918n = a11;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void u(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        ImmVideoGuideView immVideoGuideView = shortTvImmVideoItemView.f58918n;
        if (immVideoGuideView != null) {
            immVideoGuideView.removeGuide();
        }
    }

    private final void v(View view) {
        Fragment fragment;
        FragmentManager childFragmentManager;
        ShareDialogFragment shareDialogFragment;
        String str;
        String str2;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            if (this.f58909e == null) {
                ILoginApi loginApi = getLoginApi();
                if (loginApi != null) {
                    loginApi.i();
                }
                ShareDialogFragment.a aVar = ShareDialogFragment.f64753s;
                PostType postType = PostType.SHORT_TV_TYPE;
                Subject subject = this.f58910f;
                String str3 = null;
                if (subject != null) {
                    str = subject.getSubjectId();
                } else {
                    str = null;
                }
                String value = ReportType.SUBJECT.getValue();
                Subject subject2 = this.f58910f;
                if (subject2 != null) {
                    str2 = subject2.getTitle();
                } else {
                    str2 = null;
                }
                Subject subject3 = this.f58910f;
                if (subject3 != null) {
                    str3 = subject3.getOps();
                }
                ShareDialogFragment a11 = aVar.a(postType, str, "", value, str2, "", false, false, false, "postdetail", str3, view.getContext().getString(R$string.save_video));
                this.f58909e = a11;
                if (a11 != null) {
                    a11.G0(new e(this));
                }
            }
            try {
                Fragment fragment2 = this.f58911g;
                if (fragment2 != null && fragment2.isAdded() && (fragment = this.f58911g) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
                    childFragmentManager.g0();
                    ShareDialogFragment shareDialogFragment2 = this.f58909e;
                    if (shareDialogFragment2 != null && shareDialogFragment2.isAdded()) {
                        return;
                    }
                    if (childFragmentManager.k0("share") == null && (shareDialogFragment = this.f58909e) != null) {
                        shareDialogFragment.show(childFragmentManager, "share");
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void w() {
        ClipLoading clipLoading = this.f58906b.f63430c;
        Intrinsics.g(clipLoading, "clLoading");
        if (clipLoading.getVisibility() != 0) {
            g gVar = this.f58915k;
            if (gVar == null || !gVar.isPlaying()) {
                com.transsion.postdetail.layer.b bVar = this.f58921q;
                if (bVar != null) {
                    bVar.c();
                }
                g gVar2 = this.f58915k;
                if (gVar2 != null) {
                    gVar2.play();
                }
                this.f58922r = false;
                return;
            }
            com.transsion.postdetail.layer.b bVar2 = this.f58921q;
            if (bVar2 != null) {
                bVar2.b();
            }
            g gVar3 = this.f58915k;
            if (gVar3 != null) {
                gVar3.pause();
            }
            this.f58922r = true;
        }
    }

    /* access modifiers changed from: private */
    public static final void x(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        g gVar;
        Fragment fragment = shortTvImmVideoItemView.f58911g;
        if (fragment != null && fragment.isVisible() && (gVar = shortTvImmVideoItemView.f58915k) != null) {
            gVar.play();
        }
    }

    private static final x y(Lazy lazy) {
        return (x) lazy.getValue();
    }

    private static final ShortTvPlayListViewModel z(Lazy lazy) {
        return (ShortTvPlayListViewModel) lazy.getValue();
    }

    public final void addVideoView(View view, Video video, int i11) {
        if (view != null) {
            this.f58906b.f63431d.addView(view, new FrameLayout.LayoutParams(-1, -1));
            if (video != null) {
                D(video.getWidth(), video.getHeight(), Integer.valueOf(i11));
            }
        }
    }

    public final void app2Background() {
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.d(true);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final Integer getPosition() {
        return this.f58913i;
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        u viewLifecycleOwner;
        String str;
        b0 f11;
        b0 f12;
        super.onAttachedToWindow();
        Fragment fragment = this.f58911g;
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            b bVar = this.G;
            ShortTvPlayListViewModel shortTvPlayListViewModel = this.f58908d;
            if (shortTvPlayListViewModel == null || (f12 = shortTvPlayListViewModel.f()) == null) {
                str = null;
            } else {
                str = (String) f12.f();
            }
            bVar.b(str);
            ShortTvPlayListViewModel shortTvPlayListViewModel2 = this.f58908d;
            if (shortTvPlayListViewModel2 != null && (f11 = shortTvPlayListViewModel2.f()) != null) {
                f11.j(viewLifecycleOwner, this.G);
            }
        }
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onClick(View view) {
        Integer num;
        boolean z10;
        String str = null;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i11 = R$id.iv_share;
        if (num != null && num.intValue() == i11) {
            v(view);
            return;
        }
        int i12 = R$id.tv_short_tv_ep;
        if (num != null && num.intValue() == i12) {
            Fragment fragment = this.f58911g;
            if (fragment != null) {
                fragment.getContext();
                return;
            }
            return;
        }
        int i13 = R$id.iv_download;
        if (num == null || num.intValue() != i13) {
            int i14 = R$id.iv_short_cover;
            if (num == null || num.intValue() != i14) {
                int i15 = R$id.tv_title;
                if (num == null || num.intValue() != i15) {
                    int i16 = R$id.tv_desc;
                    if (num == null || num.intValue() != i16) {
                        return;
                    }
                }
            }
        }
        DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        Subject subject = this.f58910f;
        if (subject != null) {
            str = subject.getOps();
        }
        String str2 = str;
        boolean z11 = false;
        if (view.getId() == R$id.iv_download) {
            z10 = true;
        } else {
            z10 = false;
        }
        Subject subject2 = this.f58910f;
        if (view.getId() != R$id.iv_download) {
            z11 = true;
        }
        DownloadManagerApi.e0(a11, fragmentActivity, "shorttv_detail_video", "", str2, "download_subject", z10, subject2, (String) null, Boolean.valueOf(z11), 128, (Object) null);
    }

    public void onCompletion(ao.e eVar) {
        Fragment fragment;
        Subject subject;
        PreVideoAddress preVideoAddress;
        ShortTVItem shortTVFirstEp;
        a.C0299a.r(lg.a.f27369a, this.f58905a, new String[]{"player- onCompletion"}, false, 4, (Object) null);
        Subject subject2 = this.f58910f;
        if (subject2 != null) {
            Integer subjectType = subject2.getSubjectType();
            int value = SubjectType.SHORT_TV.getValue();
            if (subjectType != null && subjectType.intValue() == value && (fragment = this.f58911g) != null && fragment.getContext() != null && (subject = this.f58910f) != null && !subject.getDeleted()) {
                com.transsion.postdetail.layer.b bVar = this.f58921q;
                if (bVar != null) {
                    bVar.d(false);
                }
                Trailer trailer = subject.getTrailer();
                if (trailer != null) {
                    preVideoAddress = trailer.getVideoAddress();
                } else {
                    preVideoAddress = null;
                }
                if (preVideoAddress == null && (shortTVFirstEp = subject.getShortTVFirstEp()) != null) {
                    shortTVFirstEp.getEp();
                }
                g gVar = this.f58915k;
                if (gVar != null) {
                    gVar.seekTo(0);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        b0 f11;
        b0 f12;
        super.onDetachedFromWindow();
        ShortTvPlayListViewModel shortTvPlayListViewModel = this.f58908d;
        if (!(shortTvPlayListViewModel == null || (f12 = shortTvPlayListViewModel.f()) == null)) {
            f12.q((Object) null);
        }
        ShortTvPlayListViewModel shortTvPlayListViewModel2 = this.f58908d;
        if (shortTvPlayListViewModel2 != null && (f11 = shortTvPlayListViewModel2.f()) != null) {
            f11.o(this.G);
        }
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.h();
        }
        setLoading(true);
    }

    public void onLoadingEnd(ao.e eVar) {
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.i();
        }
        setLoading(false);
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.j();
        }
    }

    public void onMediaItemTransition(String str) {
        Fragment fragment;
        Subject subject;
        PreVideoAddress preVideoAddress;
        ShortTVItem shortTVFirstEp;
        f.a.p(this, str);
        Subject subject2 = this.f58910f;
        if (subject2 != null) {
            Integer subjectType = subject2.getSubjectType();
            int value = SubjectType.SHORT_TV.getValue();
            if (subjectType != null && subjectType.intValue() == value && (fragment = this.f58911g) != null && fragment.getContext() != null && (subject = this.f58910f) != null) {
                com.transsion.postdetail.layer.b bVar = this.f58921q;
                if (bVar != null) {
                    bVar.d(false);
                }
                Trailer trailer = subject.getTrailer();
                if (trailer != null) {
                    preVideoAddress = trailer.getVideoAddress();
                } else {
                    preVideoAddress = null;
                }
                if (preVideoAddress == null && (shortTVFirstEp = subject.getShortTVFirstEp()) != null) {
                    shortTVFirstEp.getEp();
                }
                g gVar = this.f58915k;
                if (gVar != null) {
                    gVar.pause();
                }
            }
        }
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        String str;
        Intrinsics.h(playError, "errorInfo");
        this.C.set(true);
        this.D = 0;
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.k(playError);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f58905a;
        Integer errorCode = playError.getErrorCode();
        String errorMessage = playError.getErrorMessage();
        if (eVar != null) {
            str = eVar.k();
        } else {
            str = null;
        }
        aVar.i("i_media", str2 + " --> IPlayerListener --> onPlayError()  errorCode:" + errorCode + " errorMessage:" + errorMessage + " url:" + str + " --> 短播放失败了", true);
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e eVar) {
        f.a.s(this, tnPlayerType, eVar);
    }

    public void onPlayerRelease(ao.e eVar) {
        this.C.set(true);
        this.D = 0;
    }

    public void onPlayerReset() {
        String a11;
        g gVar;
        String str;
        ShortTVItem shortTVFirstEp;
        Media video;
        Video videoAddress;
        String url;
        a.C0299a.f(lg.a.f27369a, this.f58905a, "player- onPlayerReset", false, 4, (Object) null);
        this.H = false;
        this.F = true;
        this.C.set(true);
        this.D = 0;
        setKeepScreenOn(false);
        this.f58922r = false;
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            com.transsion.postdetail.layer.b.e(bVar, false, 1, (Object) null);
        }
        Subject subject = this.f58910f;
        if (!(subject == null || (shortTVFirstEp = subject.getShortTVFirstEp()) == null || (video = shortTVFirstEp.getVideo()) == null || (videoAddress = video.getVideoAddress()) == null || (url = videoAddress.getUrl()) == null)) {
            Long l11 = (Long) ShortTvImmVideoHelper.f57743k.a().o().put(url, Long.valueOf((long) this.f58906b.f63440m.getProgress()));
        }
        g gVar2 = this.f58915k;
        if (gVar2 != null) {
            gVar2.removePlayerListener(this);
        }
        Subject subject2 = this.f58910f;
        if (!(subject2 == null || !subject2.getDeleted() || (a11 = com.transsion.postdetail.control.a.f57727o.a(subject2)) == null || (gVar = this.f58915k) == null)) {
            ShortTVItem shortTVFirstEp2 = subject2.getShortTVFirstEp();
            if (shortTVFirstEp2 != null) {
                str = shortTVFirstEp2.getId();
            } else {
                str = null;
            }
            gVar.removeDataSource(new ao.e(str, a11, 0, (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null));
        }
        AppCompatImageView appCompatImageView = this.f58906b.f63433f;
        Intrinsics.g(appCompatImageView, "ivCover");
        jg.c.k(appCompatImageView);
        AppCompatImageView appCompatImageView2 = this.f58906b.f63435h;
        Intrinsics.g(appCompatImageView2, "ivPause");
        jg.c.g(appCompatImageView2);
        AppCompatSeekBar appCompatSeekBar = this.f58906b.f63442o;
        Intrinsics.g(appCompatSeekBar, "seekBar");
        jg.c.g(appCompatSeekBar);
        ImmVideoGuideView immVideoGuideView = this.f58918n;
        if (immVideoGuideView != null) {
            immVideoGuideView.removeGuide();
        }
        this.f58915k = null;
        this.f58916l = null;
        this.f58917m = null;
        this.f58925u = 0;
    }

    public void onPrepare(ao.e eVar) {
        int i11;
        Fragment fragment;
        ShortTVItem shortTVFirstEp;
        Media video;
        Video videoAddress;
        String url;
        long j11;
        if (!this.H) {
            this.H = true;
            g gVar = this.f58915k;
            if (gVar != null) {
                i11 = (int) gVar.getDuration();
            } else {
                i11 = 0;
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.g(aVar, "shorttv.here.duration: " + i11, false, 2, (Object) null);
            this.f58906b.f63440m.setMax(i11);
            this.f58906b.f63442o.setMax(i11);
            Subject subject = this.f58910f;
            if (!(subject == null || (shortTVFirstEp = subject.getShortTVFirstEp()) == null || (video = shortTVFirstEp.getVideo()) == null || (videoAddress = video.getVideoAddress()) == null || (url = videoAddress.getUrl()) == null)) {
                Long l11 = (Long) ShortTvImmVideoHelper.f57743k.a().o().get(url);
                if (l11 != null) {
                    j11 = l11.longValue();
                } else {
                    j11 = 0;
                }
                a.C0299a.f(aVar, this.f58905a, "player- onPrepare, duration = " + this.f58906b.f63440m.getMax() + ", progress = " + j11, false, 4, (Object) null);
                if (j11 >= 0) {
                    this.f58925u = j11;
                    int i12 = (int) j11;
                    this.f58906b.f63440m.setProgress(i12);
                    this.f58906b.f63442o.setProgress(i12);
                    g gVar2 = this.f58915k;
                    if (gVar2 != null) {
                        gVar2.seekTo(j11);
                    }
                }
            }
            if (!this.f58922r && !this.f58924t && (fragment = this.f58911g) != null && fragment.isVisible()) {
                a.C0299a.f(aVar, this.f58905a, "player- onPrepare， play~", false, 4, (Object) null);
                g gVar3 = this.f58915k;
                if (gVar3 != null) {
                    gVar3.play();
                }
            }
            setKeepScreenOn(true);
        }
    }

    public void onProgress(long j11, ao.e eVar) {
        String str;
        ShortTVItem shortTVFirstEp;
        if (this.C.get() && !this.f58923s) {
            if (ap.b.f50196a.b() && eVar != null) {
                String e11 = eVar.e();
                Subject subject = this.f58910f;
                if (subject == null || (shortTVFirstEp = subject.getShortTVFirstEp()) == null) {
                    str = null;
                } else {
                    str = shortTVFirstEp.getId();
                }
                if (!Intrinsics.c(e11, str)) {
                    a.C0299a.f(lg.a.f27369a, this.f58905a, "onProgress- vid 不同, return", false, 4, (Object) null);
                    return;
                }
            }
            com.transsion.postdetail.layer.b bVar = this.f58921q;
            if (bVar != null) {
                bVar.l(j11);
            }
            int i11 = (int) j11;
            this.f58906b.f63440m.setProgress(i11);
            this.f58906b.f63442o.setProgress(i11);
            t(j11);
        }
    }

    public void onRenderFirstFrame() {
        a.C0299a.f(lg.a.f27369a, this.f58905a, "player- onRenderFirstFrame", false, 4, (Object) null);
        AppCompatImageView appCompatImageView = this.f58906b.f63433f;
        Intrinsics.g(appCompatImageView, "ivCover");
        jg.c.g(appCompatImageView);
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.m();
        }
        setLoading(false);
    }

    public void onSetDataSource() {
        this.F = false;
        this.C.set(true);
        this.D = 0;
        setLoading(true);
    }

    public void onStateChanged(u uVar, Lifecycle.Event event) {
        ShortTVItem shortTVFirstEp;
        Media video;
        Video videoAddress;
        String url;
        Lifecycle lifecycle;
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        int i11 = a.f58931a[event.ordinal()];
        if (i11 == 1) {
            this.f58924t = true;
            a.C0299a.f(lg.a.f27369a, this.f58905a, "player- onPause", false, 4, (Object) null);
            g gVar = this.f58915k;
            if (gVar != null) {
                gVar.pause();
            }
        } else if (i11 == 2) {
            this.f58924t = false;
            if (!this.f58922r) {
                Fragment fragment = this.f58911g;
                if (fragment == null || fragment.isVisible()) {
                    g gVar2 = this.f58915k;
                    if (gVar2 != null) {
                        gVar2.play();
                        return;
                    }
                    return;
                }
                post(new a2(this));
            }
        } else if (i11 == 3) {
            Subject subject = this.f58910f;
            if (subject != null && (shortTVFirstEp = subject.getShortTVFirstEp()) != null && (video = shortTVFirstEp.getVideo()) != null && (videoAddress = video.getVideoAddress()) != null && (url = videoAddress.getUrl()) != null) {
                Long l11 = (Long) ShortTvImmVideoHelper.f57743k.a().o().put(url, Long.valueOf((long) this.f58906b.f63440m.getProgress()));
            }
        } else if (i11 == 5) {
            Fragment fragment2 = this.f58911g;
            if (!(fragment2 == null || (lifecycle = fragment2.getLifecycle()) == null)) {
                lifecycle.d(this);
            }
            com.transsion.postdetail.layer.b bVar = this.f58921q;
            if (bVar != null) {
                bVar.p();
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        GestureDetector gestureDetector = this.f58919o;
        if (gestureDetector == null || !gestureDetector.onTouchEvent(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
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
        a.C0299a.f(lg.a.f27369a, this.f58905a, "player- onVideoPause", false, 4, (Object) null);
        AppCompatImageView appCompatImageView = this.f58906b.f63435h;
        Intrinsics.g(appCompatImageView, "ivPause");
        jg.c.k(appCompatImageView);
        AppCompatSeekBar appCompatSeekBar = this.f58906b.f63442o;
        Intrinsics.g(appCompatSeekBar, "seekBar");
        jg.c.k(appCompatSeekBar);
        ProgressBar progressBar = this.f58906b.f63440m;
        Intrinsics.g(progressBar, "progressBar");
        jg.c.g(progressBar);
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.n();
        }
        setKeepScreenOn(false);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
        E(this, Integer.valueOf(i11), Integer.valueOf(i12), (Integer) null, 4, (Object) null);
    }

    public void onVideoStart(ao.e eVar) {
        a.C0299a.f(lg.a.f27369a, this.f58905a, "player- onVideoStart", false, 4, (Object) null);
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.o();
        }
        AppCompatImageView appCompatImageView = this.f58906b.f63435h;
        Intrinsics.g(appCompatImageView, "ivPause");
        jg.c.g(appCompatImageView);
        AppCompatSeekBar appCompatSeekBar = this.f58906b.f63442o;
        Intrinsics.g(appCompatSeekBar, "seekBar");
        jg.c.g(appCompatSeekBar);
        setLoading(false);
        setKeepScreenOn(true);
    }

    public final void setData(Subject subject, Fragment fragment, Integer num, String str, String str2, boolean z10) {
        Subject subject2 = subject;
        Fragment fragment2 = fragment;
        String str3 = str;
        boolean z11 = z10;
        Intrinsics.h(subject2, WebConstants.FIELD_ITEM);
        Intrinsics.h(fragment2, "fragment");
        com.transsion.postdetail.layer.b bVar = new com.transsion.postdetail.layer.b();
        this.f58921q = bVar;
        bVar.s(str3);
        com.transsion.postdetail.layer.b bVar2 = this.f58921q;
        if (bVar2 != null) {
            bVar2.r(str2);
        }
        com.transsion.postdetail.layer.b bVar3 = this.f58921q;
        if (bVar3 != null) {
            bVar3.y(SubjectType.SHORT_TV.getValue());
        }
        PostSubjectItem postSubjectItem = new PostSubjectItem((String) null, (String) null, (com.transsion.moviedetailapi.bean.Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
        postSubjectItem.setSubject(subject2);
        postSubjectItem.setOps(subject.getOps());
        postSubjectItem.setItemType("7");
        com.transsion.postdetail.layer.b bVar4 = this.f58921q;
        if (bVar4 != null) {
            bVar4.x("", postSubjectItem);
        }
        this.f58911g = fragment2;
        this.f58912h = this.f58912h;
        this.f58914j = str3;
        this.f58913i = num;
        this.E = z11;
        fragment.getLifecycle().a(this);
        ShortTvImmVideoItemView$setData$$inlined$viewModels$default$1 shortTvImmVideoItemView$setData$$inlined$viewModels$default$1 = new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$1(fragment2);
        this.f58907c = y(FragmentViewModelLazyKt.a(fragment2, Reflection.b(x.class), new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$2(shortTvImmVideoItemView$setData$$inlined$viewModels$default$1), new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$3(shortTvImmVideoItemView$setData$$inlined$viewModels$default$1, fragment2)));
        ShortTvImmVideoItemView$setData$$inlined$viewModels$default$4 shortTvImmVideoItemView$setData$$inlined$viewModels$default$4 = new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$4(fragment2);
        this.f58908d = z(FragmentViewModelLazyKt.a(fragment2, Reflection.b(ShortTvPlayListViewModel.class), new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$5(shortTvImmVideoItemView$setData$$inlined$viewModels$default$4), new ShortTvImmVideoItemView$setData$$inlined$viewModels$default$6(shortTvImmVideoItemView$setData$$inlined$viewModels$default$4, fragment2)));
        this.f58910f = subject2;
        F(subject);
        if (z11) {
            ViewGroup.LayoutParams layoutParams = this.f58906b.f63441n.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) layoutParams).bottomMargin = a0.a(16.0f);
            }
        }
        A();
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
        this.C.set(true);
        long j11 = this.D;
        if (j11 > 0) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f58905a;
            a.C0299a.r(aVar, str, new String[]{"seek OnSeekComplete，nextSeekTo:" + j11}, false, 4, (Object) null);
            g gVar = this.f58915k;
            if (gVar != null) {
                gVar.seekTo(this.D);
            }
            this.D = 0;
        }
    }

    public final void setPagerLayoutManager(PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(pagerLayoutManager, "pagerLayoutManager");
        this.f58917m = pagerLayoutManager;
    }

    public final void setPlayer(g gVar, ORPlayerView oRPlayerView) {
        Intrinsics.h(gVar, "orPlayer");
        Intrinsics.h(oRPlayerView, "orPlayerView");
        this.f58915k = gVar;
        this.f58916l = oRPlayerView;
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.v(gVar);
        }
    }

    public final void setPosition(Integer num) {
        this.f58913i = num;
    }

    public final void setVideoUrl(String str) {
        Intrinsics.h(str, "url");
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.A(str);
        }
    }

    public final void videoStartPrepare(String str) {
        Intrinsics.h(str, "pageFrom");
        this.B = str;
        com.transsion.postdetail.layer.b bVar = this.f58921q;
        if (bVar != null) {
            bVar.t(str);
        }
        com.transsion.postdetail.layer.b bVar2 = this.f58921q;
        if (bVar2 != null) {
            bVar2.g();
        }
        com.transsion.postdetail.layer.b bVar3 = this.f58921q;
        if (bVar3 != null) {
            bVar3.a(0, 0);
        }
        com.transsion.postdetail.layer.b bVar4 = this.f58921q;
        if (bVar4 != null) {
            bVar4.w(this.f58913i);
        }
    }

    /* compiled from: source */
    public static final class d implements f.a {

        /* renamed from: a  reason: collision with root package name */
        private int f58935a;

        /* renamed from: b  reason: collision with root package name */
        private int f58936b;

        /* renamed from: c  reason: collision with root package name */
        private int f58937c;

        /* renamed from: d  reason: collision with root package name */
        private String f58938d = "";

        /* renamed from: e  reason: collision with root package name */
        private int f58939e = a0.a(1.5f);

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ShortTvImmVideoItemView f58940f;

        d(ShortTvImmVideoItemView shortTvImmVideoItemView) {
            this.f58940f = shortTvImmVideoItemView;
        }

        public void b(float f11, float f12) {
            int i11 = 0;
            if (!this.f58940f.f58923s) {
                PagerLayoutManager access$getPagerLayoutManager$p = this.f58940f.f58917m;
                if (access$getPagerLayoutManager$p != null) {
                    access$getPagerLayoutManager$p.W(false);
                }
                this.f58935a = this.f58940f.f58906b.f63440m.getProgress();
                this.f58940f.setContentVisibility(false);
                AppCompatTextView appCompatTextView = this.f58940f.f58906b.f63447t;
                Intrinsics.g(appCompatTextView, "tvProgressDes");
                jg.c.k(appCompatTextView);
                AppCompatSeekBar appCompatSeekBar = this.f58940f.f58906b.f63442o;
                Intrinsics.g(appCompatSeekBar, "seekBar");
                jg.c.k(appCompatSeekBar);
                ProgressBar progressBar = this.f58940f.f58906b.f63440m;
                Intrinsics.g(progressBar, "progressBar");
                jg.c.g(progressBar);
                this.f58937c = this.f58940f.f58906b.f63440m.getWidth();
                int max = this.f58940f.f58906b.f63440m.getMax();
                this.f58936b = max;
                this.f58938d = n.c(max);
            }
            this.f58940f.f58923s = true;
            float f13 = f12 - f11;
            int i12 = this.f58936b;
            int i13 = (int) (((float) this.f58935a) + ((f13 * ((float) i12)) / ((float) this.f58937c)));
            if (i13 >= 0) {
                if (i13 > i12) {
                    i11 = i12;
                } else {
                    i11 = i13;
                }
            }
            AppCompatTextView appCompatTextView2 = this.f58940f.f58906b.f63447t;
            String c11 = n.c(i11);
            String str = this.f58938d;
            appCompatTextView2.setText(c11 + " / " + str);
            this.f58940f.f58906b.f63440m.setProgress(i11);
            this.f58940f.f58906b.f63442o.setProgress(i11);
        }

        public void e() {
            g access$getOrPlayer$p;
            PagerLayoutManager access$getPagerLayoutManager$p = this.f58940f.f58917m;
            if (access$getPagerLayoutManager$p != null) {
                access$getPagerLayoutManager$p.W(true);
            }
            if (this.f58940f.f58923s) {
                this.f58940f.f58923s = false;
                this.f58940f.setContentVisibility(true);
                AppCompatTextView appCompatTextView = this.f58940f.f58906b.f63447t;
                Intrinsics.g(appCompatTextView, "tvProgressDes");
                jg.c.g(appCompatTextView);
                AppCompatSeekBar appCompatSeekBar = this.f58940f.f58906b.f63442o;
                Intrinsics.g(appCompatSeekBar, "seekBar");
                jg.c.g(appCompatSeekBar);
                ProgressBar progressBar = this.f58940f.f58906b.f63440m;
                Intrinsics.g(progressBar, "progressBar");
                jg.c.k(progressBar);
                long progress = (long) this.f58940f.f58906b.f63440m.getProgress();
                ShortTvImmVideoItemView shortTvImmVideoItemView = this.f58940f;
                if (shortTvImmVideoItemView.C.compareAndSet(true, false)) {
                    g access$getOrPlayer$p2 = this.f58940f.f58915k;
                    if (access$getOrPlayer$p2 != null) {
                        access$getOrPlayer$p2.seekTo(progress);
                    }
                    progress = 0;
                }
                shortTvImmVideoItemView.D = progress;
                g access$getOrPlayer$p3 = this.f58940f.f58915k;
                if (access$getOrPlayer$p3 != null && !access$getOrPlayer$p3.isPlaying() && (access$getOrPlayer$p = this.f58940f.f58915k) != null) {
                    access$getOrPlayer$p.play();
                }
            }
        }

        public void onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
        }

        public void a() {
        }

        public void c(float f11, float f12) {
        }

        public void d(float f11, float f12) {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvImmVideoItemView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvImmVideoItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
