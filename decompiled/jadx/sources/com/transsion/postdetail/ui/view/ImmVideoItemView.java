package com.transsion.postdetail.ui.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.r;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLConstraintLayout;
import com.noober.background.view.BLLinearLayout;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.expand.ExpandView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baseui.util.j;
import com.transsion.baseui.widget.NestedScrollableHost;
import com.transsion.baseui.widget.f;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.CommentLikeBody;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel;
import com.transsion.postdetail.shorttv.k;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog;
import com.transsion.postdetail.ui.dialog.PostConfirmDialog;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsion.postdetail.util.n;
import com.transsion.postdetail.util.t;
import com.transsion.postdetail.util.u;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IRoomApi;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.usercenterapi.ReportType;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import hj.i;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.m0;
import nh.m;
import okhttp3.internal.http2.Settings;
import so.y;

@Metadata(d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002õ\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B!\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\rB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0011Jk\u0010!\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u001a2\b\b\u0002\u0010 \u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J\u001d\u0010'\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00182\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\u0006\u00101\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000fH\u0016¢\u0006\u0004\b9\u0010\u0011J\u0019\u0010<\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u000f¢\u0006\u0004\b>\u0010\u0011J\u0017\u0010?\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u001a¢\u0006\u0004\bB\u0010@J\u000f\u0010C\u001a\u00020\u000fH\u0016¢\u0006\u0004\bC\u0010\u0011J\u000f\u0010D\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010\u0011J\u0019\u0010E\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bE\u0010=J\u0019\u0010F\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bF\u0010=J\u0019\u0010G\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bG\u0010=J!\u0010J\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020H2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bL\u0010=J\u0019\u0010M\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bM\u0010=J!\u0010P\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020N2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u000fH\u0016¢\u0006\u0004\bR\u0010\u0011J\u0019\u0010S\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bS\u0010=J\u000f\u0010T\u001a\u00020\u000fH\u0016¢\u0006\u0004\bT\u0010\u0011J\u0019\u0010W\u001a\u00020\u000f2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u000f¢\u0006\u0004\bY\u0010\u0011J\u0019\u0010[\u001a\u00020\u000f2\b\u0010Z\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b[\u0010@J\u0017\u0010\\\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\\\u0010\rJ\u0017\u0010]\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b_\u0010^J\u0017\u0010a\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020HH\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u000f2\u0006\u0010c\u001a\u00020HH\u0002¢\u0006\u0004\bd\u0010bJ\u0017\u0010e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\be\u0010^J\u0017\u0010f\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bf\u0010^J\u0017\u0010g\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bg\u0010^J\u001f\u0010j\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\u00182\u0006\u0010i\u001a\u00020\u0018H\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bl\u0010^J\u001f\u0010o\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020m2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bq\u0010^J\u001f\u0010s\u001a\u00020\u000f2\u0006\u0010r\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u000fH\u0002¢\u0006\u0004\bu\u0010\u0011J\u000f\u0010v\u001a\u00020\u000fH\u0002¢\u0006\u0004\bv\u0010\u0011J\u000f\u0010w\u001a\u00020\u000fH\u0002¢\u0006\u0004\bw\u0010\u0011J\u000f\u0010x\u001a\u00020\u000fH\u0002¢\u0006\u0004\bx\u0010\u0011J\u0017\u0010z\u001a\u00020\u000f2\u0006\u0010y\u001a\u00020\u0018H\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\b|\u0010bJ\u0017\u0010~\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0004\b~\u0010XJ\u000f\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0011J\u0019\u0010\u0001\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0005\b\u0001\u0010XJ\u0019\u0010\u0001\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0005\b\u0001\u0010XJ\u0019\u0010\u0001\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0005\b\u0001\u0010XJ\u001c\u0010\u0001\u001a\u00020\u000f2\b\u0010\u0001\u001a\u00030\u0001H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001c\u0010\u0001\u001a\u00020\u000f2\t\u0010\u0001\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0005\b\u0001\u0010@J\u0019\u0010\u0001\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0005\b\u0001\u0010XJ\u0019\u0010\u0001\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0005\b\u0001\u0010XJ\u0019\u0010\u0001\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0005\b\u0001\u0010XJ\u0011\u0010\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0005\b\u0001\u0010\u0011J\u001a\u0010\u0001\u001a\u00020\u000f2\u0007\u0010\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u0001\u0010{J\u0019\u0010\u0001\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0005\b\u0001\u0010XJ\u0019\u0010\u0001\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020UH\u0002¢\u0006\u0005\b\u0001\u0010XR\u0017\u0010\u0001\u001a\u00020\u001a8\u0002XD¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b­\u0001\u0010®\u0001R*\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010\u0001R\u0018\u0010\u001e\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010\u0001R\u001a\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u001c\u0010À\u0001\u001a\u0005\u0018\u00010½\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001c\u0010Ä\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R#\u0010Î\u0001\u001a\u0005\u0018\u00010É\u00018BX\u0002¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0018\u0010Ø\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bV\u0010×\u0001R\u0019\u0010Ú\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010×\u0001R\u0019\u0010Ü\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010×\u0001R\u0018\u0010Ý\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b[\u0010×\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010×\u0001R\u0018\u0010à\u0001\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bo\u0010ß\u0001R\u0015\u0010á\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010vR\u0016\u0010â\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010vR\u0016\u0010ä\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\bã\u0001\u0010vR\u0016\u0010æ\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\bå\u0001\u0010vR\u0016\u0010ç\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010vR\u0016\u0010è\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010vR\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0017\u0010ë\u0001\u001a\u00030é\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bv\u0010ê\u0001R\u0019\u0010ì\u0001\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bß\u0001\u0010ß\u0001R\u0018\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bí\u0001\u0010×\u0001R\u0018\u0010î\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bw\u0010×\u0001R\u0019\u0010ð\u0001\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bï\u0001\u0010×\u0001R\u0016\u0010ñ\u0001\u001a\u00020\t8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010vR\u0018\u0010 \u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010×\u0001R\u001b\u0010ô\u0001\u001a\u0005\u0018\u00010ò\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b|\u0010ó\u0001R\u0018\u0010ø\u0001\u001a\u00030õ\u00018\u0002X\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R!\u0010ý\u0001\u001a\u00030ù\u00018BX\u0002¢\u0006\u0010\n\u0006\bú\u0001\u0010Ë\u0001\u001a\u0006\bû\u0001\u0010ü\u0001R\u001f\u0010\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001a0þ\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b~\u0010ÿ\u0001¨\u0006\u0002²\u0006\u000e\u0010\u0001\u001a\u00030\u00018\nX\u0002²\u0006\u000e\u0010\u0001\u001a\u00030\u00018\nX\u0002²\u0006\u000e\u0010\u0002\u001a\u00030 \u00018\nX\u0002"}, d2 = {"Lcom/transsion/postdetail/ui/view/ImmVideoItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/transsion/player/orplayer/f;", "Landroid/view/View$OnClickListener;", "Landroidx/lifecycle/r;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "Landroidx/fragment/app/Fragment;", "fragment", "position", "", "videoLoadMore", "", "basePostId", "baseItemType", "attachToMain", "commentId", "pageFrom", "isFromDownloaded", "setData", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;Landroidx/fragment/app/Fragment;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "Lcom/transsion/player/orplayer/g;", "orPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "setPlayer", "(Lcom/transsion/player/orplayer/g;Lcom/transsion/player/ui/ORPlayerView;)V", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "pagerLayoutManager", "setPagerLayoutManager", "(Lcom/transsion/shorttv/base/pager/PagerLayoutManager;)V", "Landroid/widget/FrameLayout;", "getPlayerContainer", "()Landroid/widget/FrameLayout;", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/lifecycle/u;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "onStateChanged", "(Landroidx/lifecycle/u;Landroidx/lifecycle/Lifecycle$Event;)V", "onPlayerReset", "Lao/e;", "mediaSource", "onPlayerRelease", "(Lao/e;)V", "app2Background", "videoStartPrepare", "(Ljava/lang/String;)V", "url", "setVideoUrl", "onSetDataSource", "onRenderFirstFrame", "onVideoStart", "onPrepare", "onVideoPause", "", "progress", "onProgress", "(JLao/e;)V", "onLoadingBegin", "onLoadingEnd", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onLoopingStart", "onCompletion", "setOnSeekCompleteListener", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "showCommentDialog", "type", "y", "B", "p0", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "i0", "comment", "e0", "(J)V", "share", "l0", "o0", "setBottomSubjectModuleData", "setBottomRoomModuleData", "isShowSubject", "isShowRoom", "setBottomSubjectAndRoomVisibility", "(ZZ)V", "f0", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "hotComment", "A", "(Lcom/transsion/moviedetailapi/bean/CommentBean;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "W", "moduleName", "X", "(Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "m0", "I", "L", "U", "show", "setLoading", "(Z)V", "P", "view", "S", "j0", "O", "N", "T", "Lcom/transsion/baselib/db/download/DownloadBean;", "download", "Y", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "id", "z", "F", "H", "G", "C", "visible", "setContentVisibility", "c0", "d0", "a", "Ljava/lang/String;", "TAG", "Lso/y;", "b", "Lso/y;", "viewBinding", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "c", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "videoDetailModel", "Lcom/transsion/postdetail/shorttv/ShortTvPlayListViewModel;", "d", "Lcom/transsion/postdetail/shorttv/ShortTvPlayListViewModel;", "shortTvPlayListViewModel", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "e", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "mCommentViewModel", "Lcom/transsion/share/share/ShareDialogFragment;", "f", "Lcom/transsion/share/share/ShareDialogFragment;", "mShareDialog", "g", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "data", "h", "Landroidx/fragment/app/Fragment;", "i", "Ljava/lang/Boolean;", "j", "Ljava/lang/Integer;", "getPosition", "()Ljava/lang/Integer;", "setPosition", "(Ljava/lang/Integer;)V", "k", "l", "m", "Lcom/transsion/player/orplayer/g;", "n", "Lcom/transsion/player/ui/ORPlayerView;", "o", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "Lcom/transsion/room/api/IAudioApi;", "p", "Lcom/transsion/room/api/IAudioApi;", "audioApi", "Lcom/transsion/postdetail/ui/view/ImmVideoGuideView;", "q", "Lcom/transsion/postdetail/ui/view/ImmVideoGuideView;", "guideView", "Landroid/view/GestureDetector;", "r", "Landroid/view/GestureDetector;", "gestureDetector", "Lcom/transsnet/loginapi/ILoginApi;", "s", "Lkotlin/Lazy;", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "Lcom/transsion/postdetail/layer/b;", "t", "Lcom/transsion/postdetail/layer/b;", "dotLayer", "Lcom/transsion/postdetail/ui/dialog/ImmVideoCommentDialog;", "u", "Lcom/transsion/postdetail/ui/dialog/ImmVideoCommentDialog;", "commentDialog", "Z", "isClickPause", "w", "isHorizontalDragging", "x", "isPageHide", "isShowHotComment", "isFavoriteShow", "J", "currentSaveProgress", "resImgLargeWidth", "resImgLargeHeight", "D", "resImgSmallWidth", "E", "resImgSmallHeight", "screenHeight", "dp170", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isSeekToFinish", "nextSeekTo", "K", "isPageRelease", "M", "isLongPressTriggered", "screenWidth", "Landroid/animation/ObjectAnimator;", "Landroid/animation/ObjectAnimator;", "rotateAnimator", "com/transsion/postdetail/ui/view/ImmVideoItemView$b", "Q", "Lcom/transsion/postdetail/ui/view/ImmVideoItemView$b;", "downloadListener", "Lcom/transsnet/downloader/manager/g;", "R", "getDownloadManager", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Landroidx/lifecycle/c0;", "Landroidx/lifecycle/c0;", "favoriteResultObserver", "commentViewModel", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ImmVideoItemView extends ConstraintLayout implements com.transsion.player.orplayer.f, View.OnClickListener, r {
    private long A;
    private final int B;
    private final int C;
    private final int D;
    private final int E;
    private final int F;
    private final int G;
    /* access modifiers changed from: private */
    public String H;
    /* access modifiers changed from: private */
    public final AtomicBoolean I;
    /* access modifiers changed from: private */
    public long J;
    private boolean K;
    private boolean L;
    /* access modifiers changed from: private */
    public boolean M;
    /* access modifiers changed from: private */
    public final int N;
    private boolean O;
    private ObjectAnimator P;
    private final b Q;
    private final Lazy R;
    private final c0 S;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f58782a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final y f58783b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public PostDetailViewModel f58784c;

    /* renamed from: d  reason: collision with root package name */
    private ShortTvPlayListViewModel f58785d;

    /* renamed from: e  reason: collision with root package name */
    private CommentViewModel f58786e;

    /* renamed from: f  reason: collision with root package name */
    private ShareDialogFragment f58787f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public PostSubjectItem f58788g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Fragment f58789h;

    /* renamed from: i  reason: collision with root package name */
    private Boolean f58790i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f58791j;

    /* renamed from: k  reason: collision with root package name */
    private String f58792k;

    /* renamed from: l  reason: collision with root package name */
    private String f58793l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public com.transsion.player.orplayer.g f58794m;

    /* renamed from: n  reason: collision with root package name */
    private ORPlayerView f58795n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public PagerLayoutManager f58796o;

    /* renamed from: p  reason: collision with root package name */
    private IAudioApi f58797p;

    /* renamed from: q  reason: collision with root package name */
    private ImmVideoGuideView f58798q;

    /* renamed from: r  reason: collision with root package name */
    private GestureDetector f58799r;

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f58800s;

    /* renamed from: t  reason: collision with root package name */
    private com.transsion.postdetail.layer.b f58801t;

    /* renamed from: u  reason: collision with root package name */
    private ImmVideoCommentDialog f58802u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f58803v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public boolean f58804w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f58805x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f58806y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f58807z;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f58808a;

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
                f58808a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.ImmVideoItemView.a.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class b implements m0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImmVideoItemView f58809a;

        b(ImmVideoItemView immVideoItemView) {
            this.f58809a = immVideoItemView;
        }

        private final void i(DownloadBean downloadBean) {
            String str;
            String postId = downloadBean.getPostId();
            PostSubjectItem access$getData$p = this.f58809a.f58788g;
            String str2 = null;
            if (access$getData$p != null) {
                str = access$getData$p.getPostId();
            } else {
                str = null;
            }
            if (!Intrinsics.c(postId, str)) {
                String resourceId = downloadBean.getResourceId();
                PostSubjectItem access$getData$p2 = this.f58809a.f58788g;
                if (access$getData$p2 != null) {
                    str2 = access$getData$p2.getPostId();
                }
                if (!Intrinsics.c(resourceId, str2)) {
                    return;
                }
            }
            ImmVideoItemView immVideoItemView = this.f58809a;
            immVideoItemView.post(new r(immVideoItemView));
        }

        /* access modifiers changed from: private */
        public static final void j(ImmVideoItemView immVideoItemView) {
            immVideoItemView.j0();
        }

        public void a(DownloadBean downloadBean, DownloadException downloadException) {
            Intrinsics.h(downloadBean, "bean");
            i(downloadBean);
        }

        public void b(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            i(downloadBean);
        }

        public void c(DownloadBean downloadBean, long j11, long j12) {
            Intrinsics.h(downloadBean, "bean");
            i(downloadBean);
        }

        public void d(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            i(downloadBean);
        }

        public void e(DownloadBean downloadBean, String str) {
            Intrinsics.h(downloadBean, "bean");
            i(downloadBean);
        }

        public void f(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            i(downloadBean);
        }

        public void g(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            i(downloadBean);
        }
    }

    /* compiled from: source */
    public static final class c extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImmVideoItemView f58810a;

        c(ImmVideoItemView immVideoItemView) {
            this.f58810a = immVideoItemView;
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            return super.onDoubleTap(motionEvent);
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            super.onLongPress(motionEvent);
            int access$getScreenWidth$p = this.f58810a.N / 3;
            int x10 = (int) motionEvent.getX();
            this.f58810a.M = true;
            if (x10 >= 0 && x10 <= access$getScreenWidth$p) {
                a.C0299a aVar = lg.a.f27369a;
                String access$getTAG$p = this.f58810a.f58782a;
                a.C0299a.f(aVar, access$getTAG$p, "左边长按，clickX=" + x10 + ", cut=" + access$getScreenWidth$p, false, 4, (Object) null);
            } else if (x10 > access$getScreenWidth$p * 2) {
                a.C0299a aVar2 = lg.a.f27369a;
                String access$getTAG$p2 = this.f58810a.f58782a;
                a.C0299a.f(aVar2, access$getTAG$p2, "右边长按，clickX=" + x10 + ", cut=" + access$getScreenWidth$p, false, 4, (Object) null);
            } else {
                a.C0299a aVar3 = lg.a.f27369a;
                String access$getTAG$p3 = this.f58810a.f58782a;
                a.C0299a.f(aVar3, access$getTAG$p3, "中间长按，clickX=" + x10 + ", cut=" + access$getScreenWidth$p, false, 4, (Object) null);
            }
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            this.f58810a.U();
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* compiled from: source */
    public static final class e implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f58817a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ImmVideoItemView f58818b;

        /* compiled from: source */
        public static final class a implements PostConfirmDialog.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ImmVideoItemView f58819a;

            a(ImmVideoItemView immVideoItemView) {
                this.f58819a = immVideoItemView;
            }

            public void a() {
                String postId;
                PostDetailViewModel access$getVideoDetailModel$p;
                PostSubjectItem access$getData$p = this.f58819a.f58788g;
                if (access$getData$p != null && (postId = access$getData$p.getPostId()) != null && (access$getVideoDetailModel$p = this.f58819a.f58784c) != null) {
                    access$getVideoDetailModel$p.r(postId);
                }
            }
        }

        e(View view, ImmVideoItemView immVideoItemView) {
            this.f58817a = view;
            this.f58818b = immVideoItemView;
        }

        public void a(String str, PostType postType) {
            Fragment access$getFragment$p;
            FragmentManager childFragmentManager;
            Intrinsics.h(str, "id");
            PostConfirmDialog postConfirmDialog = new PostConfirmDialog();
            postConfirmDialog.r0(new a(this.f58818b));
            Fragment access$getFragment$p2 = this.f58818b.f58789h;
            if (access$getFragment$p2 != null && access$getFragment$p2.isAdded() && (access$getFragment$p = this.f58818b.f58789h) != null && (childFragmentManager = access$getFragment$p.getChildFragmentManager()) != null) {
                childFragmentManager.g0();
                if (!postConfirmDialog.isAdded() && childFragmentManager.k0("PostConfirmDialog") == null) {
                    postConfirmDialog.show(childFragmentManager, "PostConfirmDialog");
                }
            }
        }

        public void b(String str) {
            this.f58818b.z(str);
        }

        public void c(String str, String str2, String str3, String str4) {
            List<Video> list;
            String str5;
            String str6;
            String str7;
            String str8;
            Long l11;
            String str9;
            String str10;
            String str11;
            String str12;
            Subject subject;
            ResourceDetectors resourceDetector;
            String resourceLink;
            Media media;
            Cover cover;
            Integer size;
            Media media2;
            Cover cover2;
            String url;
            String url2;
            String url3;
            Media media3;
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
            if (!com.transsion.baseui.util.c.f52699a.a(this.f58817a.getId(), 500)) {
                PostSubjectItem access$getData$p = this.f58818b.f58788g;
                String str13 = null;
                if (access$getData$p == null || (media3 = access$getData$p.getMedia()) == null) {
                    list = null;
                } else {
                    list = media3.getVideo();
                }
                Video a11 = u.a(list);
                PostSubjectItem access$getData$p2 = this.f58818b.f58788g;
                if (access$getData$p2 != null) {
                    str5 = access$getData$p2.getTitle();
                } else {
                    str5 = null;
                }
                if (TextUtils.isEmpty(str5)) {
                    PostSubjectItem access$getData$p3 = this.f58818b.f58788g;
                    if (access$getData$p3 != null) {
                        str5 = access$getData$p3.getContent();
                    } else {
                        str5 = null;
                    }
                }
                String str14 = str5;
                if (a11 == null || (url3 = a11.getUrl()) == null) {
                    str6 = "";
                } else {
                    str6 = url3;
                }
                if (a11 == null || (url2 = a11.getUrl()) == null) {
                    str7 = "";
                } else {
                    str7 = url2;
                }
                PostSubjectItem access$getData$p4 = this.f58818b.f58788g;
                if (access$getData$p4 == null || (media2 = access$getData$p4.getMedia()) == null || (cover2 = media2.getCover()) == null || (url = cover2.getUrl()) == null) {
                    str8 = "";
                } else {
                    str8 = url;
                }
                if (a11 == null || (size = a11.getSize()) == null) {
                    l11 = null;
                } else {
                    l11 = Long.valueOf((long) size.intValue());
                }
                PostSubjectItem access$getData$p5 = this.f58818b.f58788g;
                if (access$getData$p5 != null) {
                    str9 = access$getData$p5.getPostId();
                } else {
                    str9 = null;
                }
                PostSubjectItem access$getData$p6 = this.f58818b.f58788g;
                if (access$getData$p6 != null) {
                    str10 = access$getData$p6.getPostId();
                } else {
                    str10 = null;
                }
                DownloadBean downloadBean = new DownloadBean(str6, str7, str14, str8, l11, str10, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, str9, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -134217792, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
                PostSubjectItem access$getData$p7 = this.f58818b.f58788g;
                if (access$getData$p7 == null || (media = access$getData$p7.getMedia()) == null || (cover = media.getCover()) == null) {
                    str11 = null;
                } else {
                    str11 = cover.getThumbnail();
                }
                downloadBean.setThumbnail(str11);
                PostSubjectItem access$getData$p8 = this.f58818b.f58788g;
                if (access$getData$p8 == null || !access$getData$p8.getBuiltIn()) {
                    DownloadManagerApi a12 = DownloadManagerApi.f2153j.a();
                    Context context = this.f58818b.getContext();
                    Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    PostSubjectItem access$getData$p9 = this.f58818b.f58788g;
                    if (access$getData$p9 != null) {
                        str13 = access$getData$p9.getOps();
                    }
                    String str15 = str13;
                    PostSubjectItem access$getData$p10 = this.f58818b.f58788g;
                    if (access$getData$p10 == null || (subject = access$getData$p10.getSubject()) == null || (resourceDetector = subject.getResourceDetector()) == null || (resourceLink = resourceDetector.getResourceLink()) == null) {
                        str12 = "";
                    } else {
                        str12 = resourceLink;
                    }
                    DownloadManagerApi.P(a12, fragmentActivity, downloadBean, VideoFragment.PAGE_NAME, str15, str12, (Subject) null, (String) null, 96, (Object) null);
                } else {
                    this.f58818b.Y(downloadBean);
                }
                com.transsion.postdetail.helper.a.f57755a.i(this.f58818b.f58788g, VideoFragment.PAGE_NAME, this.f58818b.H);
            }
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }
    }

    /* compiled from: source */
    public static final class f implements CommentFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImmVideoItemView f58820a;

        f(ImmVideoItemView immVideoItemView) {
            this.f58820a = immVideoItemView;
        }

        public void a(long j11) {
            Stat stat;
            PostSubjectItem access$getData$p = this.f58820a.f58788g;
            if (!(access$getData$p == null || (stat = access$getData$p.getStat()) == null)) {
                stat.setCommentCount(Long.valueOf(j11));
            }
            this.f58820a.e0(j11);
        }
    }

    /* compiled from: source */
    public static final class g implements ExpandView.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f58821a;

        g(Ref.BooleanRef booleanRef) {
            this.f58821a = booleanRef;
        }

        public void a(ExpandView expandView) {
            this.f58821a.element = true;
        }

        public void b(ExpandView expandView) {
            this.f58821a.element = false;
        }
    }

    /* compiled from: source */
    public static final class h implements com.transsion.baseui.util.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f58822a;

        h(Ref.ObjectRef objectRef) {
            this.f58822a = objectRef;
        }

        public void a(List list) {
            Intrinsics.h(list, "list");
            this.f58822a.element = list;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImmVideoItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f58782a = "ImmVideoPlayer";
        this.f58793l = "";
        this.f58800s = LazyKt.b(new c());
        this.F = com.blankj.utilcode.util.y.c();
        this.G = a0.a(170.0f);
        this.I = new AtomicBoolean(true);
        this.K = true;
        this.N = com.blankj.utilcode.util.y.e();
        this.Q = new b(this);
        this.R = LazyKt.b(new i());
        this.S = new j(this);
        View.inflate(getContext(), R$layout.layout_immersion_video_item_view, this);
        y a11 = y.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f58783b = a11;
        a11.C.setOnClickListener(this);
        a11.f63622x.setOnClickListener(this);
        a11.E.setOnClickListener(this);
        a11.f63613o.setOnClickListener(this);
        a11.f63615q.setOnClickListener(this);
        a11.f63616r.f63334b.setOnClickListener(this);
        a11.f63616r.f63338f.setOnClickListener(this);
        a11.F.setOnClickListener(this);
        a11.f63608j.setOnClickListener(this);
        a11.f63614p.setOnClickListener(this);
        a11.G.setOnClickListener(this);
        a11.f63602d.setOnClickListener(this);
        this.B = a0.a(48.0f);
        this.C = a0.a(64.0f);
        this.D = a0.a(24.0f);
        this.E = a0.a(32.0f);
        B(context);
        if (ImmVideoHelper.f57729h.a().h() > 0) {
            ViewGroup.LayoutParams layoutParams = a11.f63620v.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            if (bVar.bottomMargin < a0.a(35.0f)) {
                bVar.bottomMargin += a0.a(10.0f);
                a11.f63620v.setLayoutParams(bVar);
            }
        }
    }

    private final void A(CommentBean commentBean, PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.base_net_err);
            return;
        }
        Boolean likeStatu = commentBean.getLikeStatu();
        Boolean bool = Boolean.TRUE;
        boolean c11 = Intrinsics.c(likeStatu, bool);
        AppCompatImageView appCompatImageView = this.f58783b.f63611m;
        if (appCompatImageView != null) {
            if (appCompatImageView.isEnabled()) {
                appCompatImageView.setEnabled(false);
                commentBean.setLikeStatu(Boolean.FALSE);
                if (commentBean.getLikeCnt() > 0) {
                    commentBean.setLikeCnt(commentBean.getLikeCnt() - 1);
                }
            } else {
                appCompatImageView.setEnabled(true);
                commentBean.setLikeStatu(bool);
                commentBean.setLikeCnt(commentBean.getLikeCnt() + 1);
            }
        }
        AppCompatTextView appCompatTextView = this.f58783b.B;
        if (commentBean.getLikeCnt() == 0) {
            str = "";
        } else {
            str = j.a((long) commentBean.getLikeCnt());
        }
        appCompatTextView.setText(str);
        String commentId = commentBean.getCommentId();
        if (commentId != null) {
            if (c11) {
                str2 = "dislike_hot_comment";
            } else {
                str2 = "like_hot_comment";
            }
            X(str2, postSubjectItem);
            CommentLikeBody commentLikeBody = new CommentLikeBody(commentId, Integer.valueOf(c11 ? 1 : 0));
            CommentViewModel commentViewModel = this.f58786e;
            if (commentViewModel != null) {
                commentViewModel.q(commentLikeBody);
            }
            in.b bVar = new in.b(!c11, commentId, commentBean.getLikeCnt());
            String name = in.b.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, bVar, 0);
        }
    }

    private final void B(Context context) {
        this.f58799r = new GestureDetector(context, new c(this));
        L();
        I();
        C();
    }

    private final void C() {
        new com.transsion.baseui.widget.f(getContext(), this.f58783b.J).s(new d(this));
        this.f58783b.f63621w.setOnTouchListener(new g());
    }

    /* access modifiers changed from: private */
    public static final boolean D(View view, MotionEvent motionEvent) {
        return true;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi E() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void F(View view) {
        User user;
        String str;
        String str2;
        String str3;
        String str4;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            UserInfo userInfo = new UserInfo();
            PostSubjectItem postSubjectItem = this.f58788g;
            if (postSubjectItem != null) {
                user = postSubjectItem.getUser();
            } else {
                user = null;
            }
            if (user != null) {
                str = user.getUserId();
            } else {
                str = null;
            }
            userInfo.setUserId(str);
            if (user != null) {
                str2 = user.getNickname();
            } else {
                str2 = null;
            }
            userInfo.setNickname(str2);
            if (user != null) {
                str3 = user.getUsername();
            } else {
                str3 = null;
            }
            userInfo.setUsername(str3);
            if (user != null) {
                str4 = user.getAvatar();
            } else {
                str4 = null;
            }
            userInfo.setAvatar(str4);
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", userInfo.getUserId()), getContext(), (bg.c) null, 2, (Object) null);
            com.transsion.postdetail.helper.a.f57755a.c(this.f58788g, VideoFragment.PAGE_NAME, this.H);
        }
    }

    private final void G(View view) {
        String str;
        String str2;
        Group group;
        Integer num;
        FragmentActivity requireActivity;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            String c11 = hh.b.f2328b.a().c();
            IRoomApi iRoomApi = (IRoomApi) TheRouter.d(IRoomApi.class, new Object[0]);
            if (iRoomApi != null) {
                str = iRoomApi.d();
            } else {
                str = null;
            }
            if (!TextUtils.equals(c11, str) || (num = this.f58791j) == null || num.intValue() != 0) {
                Navigator c12 = TheRouter.c("/room/detail");
                PostSubjectItem postSubjectItem = this.f58788g;
                if (postSubjectItem == null || (group = postSubjectItem.getGroup()) == null) {
                    str2 = null;
                } else {
                    str2 = group.getGroupId();
                }
                Navigator.x(c12.K("id", str2), getContext(), (bg.c) null, 2, (Object) null);
                com.transsion.postdetail.helper.a.f57755a.m(this.f58788g, VideoFragment.PAGE_NAME, this.H);
                return;
            }
            Fragment fragment = this.f58789h;
            if (fragment != null && (requireActivity = fragment.requireActivity()) != null) {
                requireActivity.finish();
            }
        }
    }

    private final void H(View view) {
        String str;
        int i11;
        String str2;
        String str3;
        Subject subject;
        Subject subject2;
        Integer subjectType;
        Subject subject3;
        String str4;
        Subject subject4;
        Integer num;
        FragmentActivity requireActivity;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            String c11 = hh.b.f2328b.a().c();
            IMovieDetailService iMovieDetailService = (IMovieDetailService) TheRouter.d(IMovieDetailService.class, new Object[0]);
            Subject subject5 = null;
            if (iMovieDetailService != null) {
                str = iMovieDetailService.d();
            } else {
                str = null;
            }
            if (!TextUtils.equals(c11, str) || (num = this.f58791j) == null || num.intValue() != 0) {
                PostSubjectItem postSubjectItem = this.f58788g;
                if (!(postSubjectItem == null || (subject3 = postSubjectItem.getSubject()) == null)) {
                    Integer subjectType2 = subject3.getSubjectType();
                    int value = SubjectType.SHORT_TV.getValue();
                    if (subjectType2 != null && subjectType2.intValue() == value) {
                        DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                        Context context = getContext();
                        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        FragmentActivity fragmentActivity = (FragmentActivity) context;
                        PostSubjectItem postSubjectItem2 = this.f58788g;
                        if (postSubjectItem2 == null || (subject4 = postSubjectItem2.getSubject()) == null) {
                            str4 = null;
                        } else {
                            str4 = subject4.getOps();
                        }
                        PostSubjectItem postSubjectItem3 = this.f58788g;
                        if (postSubjectItem3 != null) {
                            subject5 = postSubjectItem3.getSubject();
                        }
                        DownloadManagerApi.e0(a11, fragmentActivity, VideoFragment.PAGE_NAME, "", str4, "download_subject", false, subject5, (String) null, (Boolean) null, 384, (Object) null);
                        com.transsion.postdetail.helper.a.f57755a.C(this.f58788g, VideoFragment.PAGE_NAME, this.H);
                        return;
                    }
                }
                Navigator c12 = TheRouter.c("/movie/detail");
                PostSubjectItem postSubjectItem4 = this.f58788g;
                if (postSubjectItem4 == null || (subject2 = postSubjectItem4.getSubject()) == null || (subjectType = subject2.getSubjectType()) == null) {
                    i11 = SubjectType.MOVIE.getValue();
                } else {
                    i11 = subjectType.intValue();
                }
                Navigator F2 = c12.F("subject_type", i11);
                PostSubjectItem postSubjectItem5 = this.f58788g;
                if (postSubjectItem5 == null || (subject = postSubjectItem5.getSubject()) == null) {
                    str2 = null;
                } else {
                    str2 = subject.getSubjectId();
                }
                Navigator K2 = F2.K("id", str2);
                PostSubjectItem postSubjectItem6 = this.f58788g;
                if (postSubjectItem6 != null) {
                    str3 = postSubjectItem6.getOps();
                } else {
                    str3 = null;
                }
                Navigator.x(K2.K("ops", str3), getContext(), (bg.c) null, 2, (Object) null);
                com.transsion.postdetail.helper.a.f57755a.C(this.f58788g, VideoFragment.PAGE_NAME, this.H);
                return;
            }
            Fragment fragment = this.f58789h;
            if (fragment != null && (requireActivity = fragment.requireActivity()) != null) {
                requireActivity.finish();
            }
        }
    }

    private final void I() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        e eVar = new e(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        flowEventBus.observeEvent((AppCompatActivity) context, name, state, y0.c().d(), false, eVar);
        Context context2 = getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        f fVar = new f(this);
        FlowEventBus flowEventBus2 = (FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls);
        String name2 = uy.c.class.getName();
        Intrinsics.g(name2, "getName(...)");
        flowEventBus2.observeEvent((AppCompatActivity) context2, name2, state, y0.c().d(), false, fVar);
    }

    /* access modifiers changed from: private */
    public static final Unit J(ImmVideoItemView immVideoItemView, AddToDownloadEvent addToDownloadEvent) {
        String str;
        Subject subject;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            String subjectId = addToDownloadEvent.getSubjectId();
            PostSubjectItem postSubjectItem = immVideoItemView.f58788g;
            if (postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null) {
                str = null;
            } else {
                str = subject.getSubjectId();
            }
            if (!TextUtils.equals(subjectId, str)) {
                return Unit.f74408a;
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K(ImmVideoItemView immVideoItemView, uy.c cVar) {
        String str;
        long j11;
        Subject subject;
        ShortTVFavInfo shortTVFavInfo;
        Subject subject2;
        Intrinsics.h(cVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            String c11 = cVar.c();
            PostSubjectItem postSubjectItem = immVideoItemView.f58788g;
            if (postSubjectItem == null || (subject2 = postSubjectItem.getSubject()) == null) {
                str = null;
            } else {
                str = subject2.getSubjectId();
            }
            if (!TextUtils.equals(c11, str)) {
                return Unit.f74408a;
            }
            PostSubjectItem postSubjectItem2 = immVideoItemView.f58788g;
            if (!(postSubjectItem2 == null || (subject = postSubjectItem2.getSubject()) == null || (shortTVFavInfo = subject.getShortTVFavInfo()) == null)) {
                shortTVFavInfo.setFavoriteNum(cVar.b());
                shortTVFavInfo.setHasFavorite(cVar.a());
            }
            immVideoItemView.f58783b.f63623y.setSelected(cVar.a());
            AppCompatTextView appCompatTextView = immVideoItemView.f58783b.f63623y;
            String b11 = cVar.b();
            if (b11 != null) {
                j11 = Long.parseLong(b11);
            } else {
                j11 = 0;
            }
            appCompatTextView.setText(j.a(j11));
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    private final void L() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        h hVar = new h(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = LikeEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, hVar);
    }

    /* access modifiers changed from: private */
    public static final Unit M(ImmVideoItemView immVideoItemView, LikeEvent likeEvent) {
        String str;
        Stat stat;
        Long l11;
        Stat stat2;
        Long likeCount;
        Stat stat3;
        Long l12;
        Stat stat4;
        Long likeCount2;
        Intrinsics.h(likeEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            String subjectId = likeEvent.getSubjectId();
            PostSubjectItem postSubjectItem = immVideoItemView.f58788g;
            if (postSubjectItem != null) {
                str = postSubjectItem.getPostId();
            } else {
                str = null;
            }
            if (!TextUtils.equals(subjectId, str)) {
                return Unit.f74408a;
            }
            PostSubjectItem postSubjectItem2 = immVideoItemView.f58788g;
            if (postSubjectItem2 != null) {
                postSubjectItem2.setHasLike(Boolean.valueOf(likeEvent.getLike()));
            }
            if (likeEvent.getLike()) {
                PostSubjectItem postSubjectItem3 = immVideoItemView.f58788g;
                if (!(postSubjectItem3 == null || (stat3 = postSubjectItem3.getStat()) == null)) {
                    PostSubjectItem postSubjectItem4 = immVideoItemView.f58788g;
                    if (postSubjectItem4 == null || (stat4 = postSubjectItem4.getStat()) == null || (likeCount2 = stat4.getLikeCount()) == null) {
                        l12 = null;
                    } else {
                        l12 = Long.valueOf(likeCount2.longValue() + 1);
                    }
                    stat3.setLikeCount(l12);
                }
            } else {
                PostSubjectItem postSubjectItem5 = immVideoItemView.f58788g;
                if (!(postSubjectItem5 == null || (stat = postSubjectItem5.getStat()) == null)) {
                    PostSubjectItem postSubjectItem6 = immVideoItemView.f58788g;
                    if (postSubjectItem6 == null || (stat2 = postSubjectItem6.getStat()) == null || (likeCount = stat2.getLikeCount()) == null) {
                        l11 = null;
                    } else {
                        l11 = Long.valueOf(likeCount.longValue() - 1);
                    }
                    stat.setLikeCount(l11);
                }
            }
            PostSubjectItem postSubjectItem7 = immVideoItemView.f58788g;
            if (postSubjectItem7 != null) {
                immVideoItemView.i0(postSubjectItem7);
            }
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    private final void N(View view) {
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            showCommentDialog();
        }
    }

    private final void O(View view) {
        boolean z10;
        String str;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            if (m.f34545a.e()) {
                PostSubjectItem postSubjectItem = this.f58788g;
                boolean z11 = false;
                if (postSubjectItem != null) {
                    z10 = Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE);
                } else {
                    z10 = false;
                }
                PostDetailViewModel postDetailViewModel = this.f58784c;
                if (postDetailViewModel != null) {
                    PostSubjectItem postSubjectItem2 = this.f58788g;
                    if (postSubjectItem2 != null) {
                        str = postSubjectItem2.getPostId();
                    } else {
                        str = null;
                    }
                    postDetailViewModel.G(str, z10 ? 1 : 0);
                }
                com.transsion.postdetail.helper.a aVar = com.transsion.postdetail.helper.a.f57755a;
                PostSubjectItem postSubjectItem3 = this.f58788g;
                if (postSubjectItem3 != null) {
                    z11 = Intrinsics.c(postSubjectItem3.getHasLike(), Boolean.TRUE);
                }
                aVar.p(postSubjectItem3, z11, VideoFragment.PAGE_NAME, this.H);
                return;
            }
            uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_tips);
        }
    }

    private final void P(long j11) {
        Boolean bool = this.f58790i;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.c(bool, bool2)) {
            ImmVideoHelper.a aVar = ImmVideoHelper.f57729h;
            if (aVar.a().n() && j11 >= 1000) {
                aVar.a().t();
                ImmVideoGuideView a11 = ImmVideoGuideView.Companion.a(this);
                a11.postDelayed(new p(this), 5000);
                this.f58798q = a11;
                return;
            }
        }
        if (Intrinsics.c(this.f58790i, bool2) && Intrinsics.c(this.H, "Trending")) {
            ImmVideoHelper.a aVar2 = ImmVideoHelper.f57729h;
            if (aVar2.a().o() && j11 >= 1000) {
                aVar2.a().u();
                ImmVideoGuideView a12 = ImmVideoGuideView.Companion.a(this);
                a12.postDelayed(new q(this), 5000);
                this.f58798q = a12;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Q(ImmVideoItemView immVideoItemView) {
        ImmVideoGuideView immVideoGuideView = immVideoItemView.f58798q;
        if (immVideoGuideView != null) {
            immVideoGuideView.removeGuide();
        }
    }

    /* access modifiers changed from: private */
    public static final void R(ImmVideoItemView immVideoItemView) {
        ImmVideoGuideView immVideoGuideView = immVideoItemView.f58798q;
        if (immVideoGuideView != null) {
            immVideoGuideView.removeGuide();
        }
    }

    private final void S(View view) {
        PostSubjectItem postSubjectItem;
        DownloadBean G2;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500) && (postSubjectItem = this.f58788g) != null && (G2 = DownloadUtil.f2283a.G(postSubjectItem)) != null) {
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            String resourceId = G2.getResourceId();
            if (resourceId == null) {
                resourceId = "";
            }
            DownloadBean q11 = a11.q(resourceId);
            if (q11 == null || q11.getStatus() != 5) {
                com.transsion.baseui.util.m.c(R$string.shorts_click_download);
                com.transsion.postdetail.helper.a.f57755a.i(this.f58788g, VideoFragment.PAGE_NAME, this.H);
                getDownloadManager().p(G2);
                j0();
            }
        }
    }

    private final void T(View view) {
        Fragment fragment;
        FragmentManager childFragmentManager;
        ShareDialogFragment shareDialogFragment;
        UserInfo userInfo;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer subjectRate;
        User user;
        User user2;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            com.transsion.postdetail.helper.a.f57755a.A(this.f58788g, VideoFragment.PAGE_NAME, this.H);
            if (this.f58787f == null) {
                ILoginApi loginApi = getLoginApi();
                String str7 = null;
                if (loginApi != null) {
                    userInfo = loginApi.i();
                } else {
                    userInfo = null;
                }
                PostSubjectItem postSubjectItem = this.f58788g;
                if (postSubjectItem == null || (user2 = postSubjectItem.getUser()) == null) {
                    str = null;
                } else {
                    str = user2.getUserId();
                }
                if (userInfo != null) {
                    str2 = userInfo.getUserId();
                } else {
                    str2 = null;
                }
                boolean equals = TextUtils.equals(str, str2);
                ShareDialogFragment.a aVar = ShareDialogFragment.f64753s;
                PostType postType = PostType.POST_TYPE;
                PostSubjectItem postSubjectItem2 = this.f58788g;
                if (postSubjectItem2 != null) {
                    str3 = postSubjectItem2.getPostId();
                } else {
                    str3 = null;
                }
                PostSubjectItem postSubjectItem3 = this.f58788g;
                if (postSubjectItem3 == null || (user = postSubjectItem3.getUser()) == null) {
                    str4 = null;
                } else {
                    str4 = user.getUserId();
                }
                String value = ReportType.POST.getValue();
                PostSubjectItem postSubjectItem4 = this.f58788g;
                if (postSubjectItem4 != null) {
                    str5 = postSubjectItem4.getTitle();
                } else {
                    str5 = null;
                }
                PostSubjectItem postSubjectItem5 = this.f58788g;
                if (postSubjectItem5 == null || (subjectRate = postSubjectItem5.getSubjectRate()) == null) {
                    str6 = null;
                } else {
                    str6 = subjectRate.toString();
                }
                PostSubjectItem postSubjectItem6 = this.f58788g;
                if (postSubjectItem6 != null) {
                    str7 = postSubjectItem6.getOps();
                }
                ShareDialogFragment a11 = aVar.a(postType, str3, str4, value, str5, str6, false, equals, false, "postdetail", str7, view.getContext().getString(R$string.save_video));
                this.f58787f = a11;
                if (a11 != null) {
                    a11.G0(new e(view, this));
                }
            }
            try {
                Fragment fragment2 = this.f58789h;
                if (fragment2 != null && fragment2.isAdded() && (fragment = this.f58789h) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
                    childFragmentManager.g0();
                    ShareDialogFragment shareDialogFragment2 = this.f58787f;
                    if (shareDialogFragment2 != null && shareDialogFragment2.isAdded()) {
                        return;
                    }
                    if (childFragmentManager.k0("share") == null && (shareDialogFragment = this.f58787f) != null) {
                        shareDialogFragment.show(childFragmentManager, "share");
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void U() {
        ClipLoading clipLoading = this.f58783b.f63603e;
        Intrinsics.g(clipLoading, "clLoading");
        if (clipLoading.getVisibility() != 0) {
            com.transsion.player.orplayer.g gVar = this.f58794m;
            if (gVar == null || !gVar.isPlaying()) {
                com.transsion.postdetail.layer.b bVar = this.f58801t;
                if (bVar != null) {
                    bVar.c();
                }
                com.transsion.player.orplayer.g gVar2 = this.f58794m;
                if (gVar2 != null) {
                    gVar2.play();
                }
                this.f58803v = false;
                return;
            }
            com.transsion.postdetail.layer.b bVar2 = this.f58801t;
            if (bVar2 != null) {
                bVar2.b();
            }
            com.transsion.player.orplayer.g gVar3 = this.f58794m;
            if (gVar3 != null) {
                gVar3.pause();
            }
            this.f58803v = true;
        }
    }

    /* access modifiers changed from: private */
    public static final void V(ImmVideoItemView immVideoItemView) {
        com.transsion.player.orplayer.g gVar;
        Fragment fragment = immVideoItemView.f58789h;
        if (fragment != null && fragment.isVisible() && (gVar = immVideoItemView.f58794m) != null) {
            gVar.play();
        }
    }

    private final void W(PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer subjectType;
        String postId = postSubjectItem.getPostId();
        String str7 = "";
        if (postId == null) {
            postId = str7;
        }
        Pair a11 = TuplesKt.a("post_id", postId);
        Pair a12 = TuplesKt.a(WebConstants.PAGE_FROM, this.H);
        Pair a13 = TuplesKt.a("module_name", "hot_comment");
        Pair a14 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
        User user = postSubjectItem.getUser();
        if (user == null || (str = user.getUserId()) == null) {
            str = str7;
        }
        Pair a15 = TuplesKt.a("user_id", str);
        Group group = postSubjectItem.getGroup();
        if (group == null || (str2 = group.getGroupId()) == null) {
            str2 = str7;
        }
        Pair a16 = TuplesKt.a("group_id", str2);
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str3 = subject.getSubjectId()) == null) {
            str3 = str7;
        }
        Pair a17 = TuplesKt.a("subject_id", str3);
        Subject subject2 = postSubjectItem.getSubject();
        if (subject2 == null || (subjectType = subject2.getSubjectType()) == null || (str4 = subjectType.toString()) == null) {
            str4 = str7;
        }
        Pair a18 = TuplesKt.a("subject_type", str4);
        if (postSubjectItem.getBuiltIn()) {
            str5 = "1";
        } else {
            str5 = "0";
        }
        Pair a19 = TuplesKt.a("builtin", str5);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str6 = media.getMediaType()) == null) {
            str6 = MediaType.TEXT.getValue();
        }
        Pair a20 = TuplesKt.a("post_media_type", str6);
        String ops = postSubjectItem.getOps();
        if (ops != null) {
            str7 = ops;
        }
        i.f61672a.D(VideoFragment.PAGE_NAME, MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, a19, a20, TuplesKt.a("ops", str7)));
    }

    private final void X(String str, PostSubjectItem postSubjectItem) {
        String str2;
        String str3;
        String groupId;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        CommentBean hotComment = postSubjectItem.getHotComment();
        String str4 = "";
        if (hotComment == null || (str2 = hotComment.getCommentId()) == null) {
            str2 = str4;
        }
        hashMap.put("comment_id", str2);
        String postId = postSubjectItem.getPostId();
        if (postId == null) {
            postId = str4;
        }
        hashMap.put("post_id", postId);
        String ops = postSubjectItem.getOps();
        if (ops == null) {
            ops = str4;
        }
        hashMap.put("ops", ops);
        Group group = postSubjectItem.getGroup();
        if (!(group == null || (groupId = group.getGroupId()) == null)) {
            str4 = groupId;
        }
        hashMap.put("group_id", str4);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str3 = media.getMediaType()) == null) {
            str3 = MediaType.TEXT.getValue();
        }
        hashMap.put("post_media_type", str3);
        String str5 = this.H;
        if (!(str5 == null || str5.length() == 0)) {
            String str6 = this.H;
            Intrinsics.e(str6);
            hashMap.put(WebConstants.PAGE_FROM, str6);
        }
        com.transsion.baselib.helper.a.f52514a.i(VideoFragment.PAGE_NAME, hashMap);
    }

    /* access modifiers changed from: private */
    public final void Y(DownloadBean downloadBean) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ImmVideoItemView$saveBuiltInVideo$1(downloadBean, (Continuation<? super ImmVideoItemView$saveBuiltInVideo$1>) null), 3, (Object) null);
    }

    private static final PostDetailViewModel Z(Lazy lazy) {
        return (PostDetailViewModel) lazy.getValue();
    }

    private static final ShortTvPlayListViewModel a0(Lazy lazy) {
        return (ShortTvPlayListViewModel) lazy.getValue();
    }

    private static final CommentViewModel b0(Lazy lazy) {
        return (CommentViewModel) lazy.getValue();
    }

    private final void c0(View view) {
        ObjectAnimator objectAnimator = this.P;
        if (objectAnimator != null) {
            Intrinsics.e(objectAnimator);
            if (objectAnimator.isRunning()) {
                return;
            }
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", new float[]{0.0f, 360.0f});
        ofFloat.setDuration(800);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        this.P = ofFloat;
    }

    private final void d0(View view) {
        ObjectAnimator objectAnimator = this.P;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.P = null;
        view.setRotation(0.0f);
    }

    /* access modifiers changed from: private */
    public final void e0(long j11) {
        this.f58783b.f63622x.setText(j.a(j11));
    }

    private final void f0(PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        String url;
        Subject subject;
        PostSubjectItem postSubjectItem2 = this.f58788g;
        if (!(postSubjectItem2 == null || (subject = postSubjectItem2.getSubject()) == null)) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.SHORT_TV.getValue();
            if (subjectType != null && subjectType.intValue() == value) {
                BLConstraintLayout bLConstraintLayout = this.f58783b.f63602d;
                Intrinsics.g(bLConstraintLayout, "clHotComment");
                jg.c.g(bLConstraintLayout);
                return;
            }
        }
        CommentBean hotComment = postSubjectItem.getHotComment();
        if (hotComment != null) {
            str = hotComment.getContent();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            BLConstraintLayout bLConstraintLayout2 = this.f58783b.f63602d;
            Intrinsics.g(bLConstraintLayout2, "clHotComment");
            jg.c.g(bLConstraintLayout2);
            NestedScrollableHost nestedScrollableHost = this.f58783b.f63618t;
            Intrinsics.g(nestedScrollableHost, "nsPostDes");
            jg.c.k(nestedScrollableHost);
            return;
        }
        W(postSubjectItem);
        BLConstraintLayout bLConstraintLayout3 = this.f58783b.f63602d;
        Intrinsics.g(bLConstraintLayout3, "clHotComment");
        jg.c.k(bLConstraintLayout3);
        NestedScrollableHost nestedScrollableHost2 = this.f58783b.f63618t;
        Intrinsics.g(nestedScrollableHost2, "nsPostDes");
        jg.c.g(nestedScrollableHost2);
        this.f58783b.f63624z.setText(str);
        String avatarUrl = hotComment.getAvatarUrl();
        String str3 = "";
        if (avatarUrl == null) {
            avatarUrl = str3;
        }
        if (avatarUrl.length() > 0) {
            f.a aVar = ej.f.f61182a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b c11 = aVar.m(context).g(avatarUrl).m(dk.a.b(20)).c(dk.a.b(20));
            ShapeableImageView shapeableImageView = this.f58783b.f63609k;
            Intrinsics.g(shapeableImageView, "ivHotCommentAvatar");
            c11.d(shapeableImageView);
        }
        AppCompatTextView appCompatTextView = this.f58783b.B;
        if (hotComment.getLikeCnt() == 0) {
            str2 = str3;
        } else {
            str2 = j.a((long) hotComment.getLikeCnt());
        }
        appCompatTextView.setText(str2);
        this.f58783b.f63611m.setEnabled(Intrinsics.c(hotComment.getLikeStatu(), Boolean.TRUE));
        Collection imageList = hotComment.getImageList();
        if (imageList == null || imageList.isEmpty()) {
            ShapeableImageView shapeableImageView2 = this.f58783b.f63604f;
            Intrinsics.g(shapeableImageView2, "commentCover");
            jg.c.g(shapeableImageView2);
        } else {
            ShapeableImageView shapeableImageView3 = this.f58783b.f63604f;
            shapeableImageView3.setVisibility(0);
            f.a aVar2 = ej.f.f61182a;
            Context context2 = shapeableImageView3.getContext();
            Intrinsics.g(context2, "getContext(...)");
            f.b m11 = aVar2.m(context2);
            List<Cover> imageList2 = hotComment.getImageList();
            Intrinsics.e(imageList2);
            Cover cover = imageList2.get(0);
            if (!(cover == null || (url = cover.getUrl()) == null)) {
                str3 = url;
            }
            f.b g11 = m11.g(str3);
            Intrinsics.e(shapeableImageView3);
            g11.d(shapeableImageView3);
            Intrinsics.e(shapeableImageView3);
        }
        this.f58783b.I.setOnClickListener(new l(this, hotComment, postSubjectItem));
        Context context3 = getContext();
        Intrinsics.f(context3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        m mVar = new m(hotComment, this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = in.b.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context3, name, Lifecycle.State.CREATED, y0.c().d(), false, mVar);
    }

    /* access modifiers changed from: private */
    public static final void g0(ImmVideoItemView immVideoItemView, CommentBean commentBean, PostSubjectItem postSubjectItem, View view) {
        immVideoItemView.A(commentBean, postSubjectItem);
    }

    private final com.transsnet.downloader.manager.g getDownloadManager() {
        return (com.transsnet.downloader.manager.g) this.R.getValue();
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f58800s.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit h0(CommentBean commentBean, ImmVideoItemView immVideoItemView, in.b bVar) {
        String str;
        Intrinsics.h(bVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (Intrinsics.c(bVar.a(), commentBean.getCommentId())) {
            commentBean.setLikeStatu(Boolean.valueOf(bVar.c()));
            commentBean.setLikeCnt(bVar.b());
            AppCompatTextView appCompatTextView = immVideoItemView.f58783b.B;
            if (bVar.b() == 0) {
                str = "";
            } else {
                str = j.a((long) bVar.b());
            }
            appCompatTextView.setText(str);
            immVideoItemView.f58783b.f63611m.setEnabled(bVar.c());
        }
        return Unit.f74408a;
    }

    private final void i0(PostSubjectItem postSubjectItem) {
        boolean z10;
        long j11;
        Long likeCount;
        AppCompatTextView appCompatTextView = this.f58783b.C;
        Boolean hasLike = postSubjectItem.getHasLike();
        if (hasLike != null) {
            z10 = hasLike.booleanValue();
        } else {
            z10 = false;
        }
        appCompatTextView.setSelected(z10);
        Stat stat = postSubjectItem.getStat();
        if (stat == null || (likeCount = stat.getLikeCount()) == null) {
            j11 = 0;
        } else {
            j11 = likeCount.longValue();
        }
        String a11 = j.a(j11);
        if (Intrinsics.c(a11, "0")) {
            a11 = "";
        }
        appCompatTextView.setText(a11);
    }

    /* access modifiers changed from: private */
    public final void j0() {
        String postId;
        AppCompatImageView appCompatImageView;
        PostSubjectItem postSubjectItem = this.f58788g;
        if (postSubjectItem != null && (postId = postSubjectItem.getPostId()) != null && (appCompatImageView = this.f58783b.f63613o) != null) {
            DownloadBean q11 = DownloadEsHelper.f2194m.a().q(postId);
            if (q11 != null) {
                int status = q11.getStatus();
                if (status == 1 || status == 2 || status == 3) {
                    appCompatImageView.setImageResource(R$drawable.post_detail_ic_video_downloading);
                    appCompatImageView.setEnabled(false);
                    c0(appCompatImageView);
                } else if (status != 5) {
                    d0(appCompatImageView);
                    appCompatImageView.setImageResource(R$mipmap.post_detail_ic_video_download_new);
                    appCompatImageView.setEnabled(true);
                    appCompatImageView.setOnClickListener(this);
                } else {
                    d0(appCompatImageView);
                    appCompatImageView.setImageResource(R$drawable.post_detail_ic_video_downloaded);
                    appCompatImageView.setEnabled(true);
                    appCompatImageView.setOnClickListener(new n(this, postId));
                }
            } else {
                d0(appCompatImageView);
                appCompatImageView.setImageResource(R$mipmap.post_detail_ic_video_download_new);
                appCompatImageView.setEnabled(true);
                appCompatImageView.setOnClickListener(this);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k0(ImmVideoItemView immVideoItemView, String str, View view) {
        com.transsion.postdetail.helper.a.f57755a.k(immVideoItemView.f58788g, VideoFragment.PAGE_NAME, immVideoItemView.H);
        Navigator.x(TheRouter.c("/download/panel_activity").F("extra_page_index", 0).K("extra_target_resource_id", str), immVideoItemView.getContext(), (bg.c) null, 2, (Object) null);
    }

    private final void l0(long j11) {
        this.f58783b.E.setText(j.a(j11));
    }

    private final void m0() {
        Subject subject;
        String str;
        int i11;
        int i12;
        Subject subject2;
        Subject subject3;
        Subject subject4;
        Cover cover;
        String url;
        String str2;
        Subject subject5;
        Cover cover2;
        Subject subject6;
        Subject subject7;
        ShortTVItem shortTVFirstEp;
        Subject subject8;
        PostSubjectItem postSubjectItem = this.f58788g;
        if (!(postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null)) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.SHORT_TV.getValue();
            if (subjectType != null && subjectType.intValue() == value) {
                BLLinearLayout b11 = this.f58783b.f63616r.getRoot();
                Intrinsics.g(b11, "getRoot(...)");
                jg.c.g(b11);
                ShapeableImageView shapeableImageView = this.f58783b.f63615q;
                Intrinsics.g(shapeableImageView, "ivVideoAvatar");
                jg.c.g(shapeableImageView);
                AppCompatImageView appCompatImageView = this.f58783b.f63608j;
                Intrinsics.g(appCompatImageView, "ivDownload");
                jg.c.k(appCompatImageView);
                AppCompatTextView appCompatTextView = this.f58783b.G;
                Intrinsics.g(appCompatTextView, "tvTitle");
                jg.c.k(appCompatTextView);
                BLTextView bLTextView = this.f58783b.F;
                Intrinsics.g(bLTextView, "tvShortTvEp");
                jg.c.k(bLTextView);
                ShapeableImageView shapeableImageView2 = this.f58783b.f63614p;
                Intrinsics.g(shapeableImageView2, "ivShortCover");
                jg.c.k(shapeableImageView2);
                AppCompatTextView appCompatTextView2 = this.f58783b.G;
                PostSubjectItem postSubjectItem2 = this.f58788g;
                T t11 = null;
                if (postSubjectItem2 == null || (subject8 = postSubjectItem2.getSubject()) == null) {
                    str = null;
                } else {
                    str = subject8.getTitle();
                }
                appCompatTextView2.setText(str);
                t tVar = t.f59067a;
                PostSubjectItem postSubjectItem3 = this.f58788g;
                if (postSubjectItem3 == null || (subject7 = postSubjectItem3.getSubject()) == null || (shortTVFirstEp = subject7.getShortTVFirstEp()) == null) {
                    i11 = 1;
                } else {
                    i11 = shortTVFirstEp.getEp();
                }
                tVar.a(Integer.valueOf(i11));
                PostSubjectItem postSubjectItem4 = this.f58788g;
                if (postSubjectItem4 == null || (subject6 = postSubjectItem4.getSubject()) == null) {
                    i12 = 0;
                } else {
                    i12 = subject6.getTotalEpisode();
                }
                this.f58783b.F.setText(getContext().getString(R$string.short_tv_play_all, new Object[]{tVar.a(Integer.valueOf(i12))}));
                com.transsion.baseui.widget.jumpingbeans.a.a(this.f58783b.F).e(0, this.f58783b.F.getText().toString().length()).g(true).i(100).f(0.05f).h(10000).a();
                ShapeableImageView shapeableImageView3 = this.f58783b.f63614p;
                PostSubjectItem postSubjectItem5 = this.f58788g;
                if (postSubjectItem5 == null || !postSubjectItem5.getBuiltIn()) {
                    PostSubjectItem postSubjectItem6 = this.f58788g;
                    if (!(postSubjectItem6 == null || (subject4 = postSubjectItem6.getSubject()) == null || (cover = subject4.getCover()) == null || (url = cover.getUrl()) == null)) {
                        f.a aVar = ej.f.f61182a;
                        Context context = getContext();
                        Intrinsics.g(context, "getContext(...)");
                        f.b c11 = aVar.m(context).g(url).m(com.blankj.utilcode.util.i.e(21.0f)).c(com.blankj.utilcode.util.i.e(30.0f));
                        PostSubjectItem postSubjectItem7 = this.f58788g;
                        if (postSubjectItem7 == null || (subject5 = postSubjectItem7.getSubject()) == null || (cover2 = subject5.getCover()) == null || (str2 = cover2.getThumbnail()) == null) {
                            str2 = "";
                        }
                        f.b h11 = c11.l(str2).h(true);
                        ShapeableImageView shapeableImageView4 = this.f58783b.f63614p;
                        Intrinsics.g(shapeableImageView4, "ivShortCover");
                        h11.d(shapeableImageView4);
                    }
                } else {
                    t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ImmVideoItemView$updateShortTVInfo$1(this, (Continuation<? super ImmVideoItemView$updateShortTVInfo$1>) null), 3, (Object) null);
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                PostSubjectItem postSubjectItem8 = this.f58788g;
                if (!(postSubjectItem8 == null || (subject3 = postSubjectItem8.getSubject()) == null)) {
                    t11 = subject3.getShortTVFavInfo();
                }
                objectRef.element = t11;
                String str3 = "0";
                if (t11 == null) {
                    ShortTVFavInfo shortTVFavInfo = new ShortTVFavInfo((String) null, false, (String) null, 7, (DefaultConstructorMarker) null);
                    shortTVFavInfo.setFavoriteNum(str3);
                    objectRef.element = shortTVFavInfo;
                    PostSubjectItem postSubjectItem9 = this.f58788g;
                    if (!(postSubjectItem9 == null || (subject2 = postSubjectItem9.getSubject()) == null)) {
                        subject2.setShortTVFavInfo((ShortTVFavInfo) objectRef.element);
                    }
                }
                AppCompatTextView appCompatTextView3 = this.f58783b.f63623y;
                Intrinsics.g(appCompatTextView3, "tvFavorite");
                jg.c.k(appCompatTextView3);
                this.f58783b.f63623y.setSelected(((ShortTVFavInfo) objectRef.element).getHasFavorite());
                AppCompatTextView appCompatTextView4 = this.f58783b.f63623y;
                String favoriteNum = ((ShortTVFavInfo) objectRef.element).getFavoriteNum();
                if (favoriteNum != null) {
                    str3 = favoriteNum;
                }
                appCompatTextView4.setText(j.a(Long.parseLong(str3)));
                this.f58783b.f63623y.setOnClickListener(new o(this, objectRef));
                return;
            }
        }
        AppCompatTextView appCompatTextView5 = this.f58783b.G;
        Intrinsics.g(appCompatTextView5, "tvTitle");
        jg.c.g(appCompatTextView5);
        BLTextView bLTextView2 = this.f58783b.F;
        Intrinsics.g(bLTextView2, "tvShortTvEp");
        jg.c.g(bLTextView2);
        ShapeableImageView shapeableImageView5 = this.f58783b.f63614p;
        Intrinsics.g(shapeableImageView5, "ivShortCover");
        jg.c.g(shapeableImageView5);
        AppCompatImageView appCompatImageView2 = this.f58783b.f63608j;
        Intrinsics.g(appCompatImageView2, "ivDownload");
        jg.c.g(appCompatImageView2);
        ShapeableImageView shapeableImageView6 = this.f58783b.f63615q;
        Intrinsics.g(shapeableImageView6, "ivVideoAvatar");
        jg.c.k(shapeableImageView6);
        AppCompatTextView appCompatTextView6 = this.f58783b.f63623y;
        Intrinsics.g(appCompatTextView6, "tvFavorite");
        jg.c.g(appCompatTextView6);
    }

    /* access modifiers changed from: private */
    public static final void n0(ImmVideoItemView immVideoItemView, Ref.ObjectRef objectRef, View view) {
        String str;
        String str2;
        Subject subject;
        Subject subject2;
        k kVar = k.f58113a;
        PostSubjectItem postSubjectItem = immVideoItemView.f58788g;
        Subject subject3 = null;
        if (postSubjectItem == null || (subject2 = postSubjectItem.getSubject()) == null) {
            str = null;
        } else {
            str = subject2.getSubjectId();
        }
        PostSubjectItem postSubjectItem2 = immVideoItemView.f58788g;
        if (postSubjectItem2 == null || (subject = postSubjectItem2.getSubject()) == null) {
            str2 = null;
        } else {
            str2 = subject.getOps();
        }
        kVar.c(str, str2, "", ((ShortTVFavInfo) objectRef.element).getHasFavorite(), VideoFragment.PAGE_NAME, immVideoItemView.H);
        ShortTvPlayListViewModel shortTvPlayListViewModel = immVideoItemView.f58785d;
        if (shortTvPlayListViewModel != null) {
            PostSubjectItem postSubjectItem3 = immVideoItemView.f58788g;
            if (postSubjectItem3 != null) {
                subject3 = postSubjectItem3.getSubject();
            }
            shortTvPlayListViewModel.d(subject3);
        }
    }

    private final void o0(PostSubjectItem postSubjectItem) {
        boolean z10;
        String str;
        boolean z11 = false;
        if (postSubjectItem.getSubject() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (postSubjectItem.getGroup() != null) {
            z11 = true;
        }
        setBottomSubjectAndRoomVisibility(z10, z11);
        if (postSubjectItem.getSubject() != null) {
            setBottomSubjectModuleData(postSubjectItem);
        }
        if (postSubjectItem.getGroup() != null) {
            Group group = postSubjectItem.getGroup();
            if (group != null) {
                str = group.getName();
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                setBottomRoomModuleData(postSubjectItem);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01fb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void p0(com.transsion.moviedetailapi.bean.PostSubjectItem r15) {
        /*
            r14 = this;
            boolean r0 = r15.getBuiltIn()
            r1 = 0
            if (r0 == 0) goto L_0x006e
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()
            kotlinx.coroutines.n0 r2 = kotlinx.coroutines.o0.a(r0)
            com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$1 r5 = new com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$1
            r5.<init>(r15, r14, r1)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r2, r3, r4, r5, r6, r7)
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()
            kotlinx.coroutines.n0 r2 = kotlinx.coroutines.o0.a(r0)
            com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$2 r5 = new com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$2
            r5.<init>(r15, r14, r1)
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r2, r3, r4, r5, r6, r7)
            lg.a$a r8 = lg.a.f27369a
            java.lang.String r9 = r14.f58782a
            com.transsion.moviedetailapi.bean.Media r0 = r15.getMedia()
            if (r0 == 0) goto L_0x0040
            com.transsion.moviedetailapi.bean.FirstFrame r0 = r0.getFirstFrame()
            if (r0 == 0) goto L_0x0040
            java.lang.String r0 = r0.getUrl()
            goto L_0x0041
        L_0x0040:
            r0 = r1
        L_0x0041:
            com.transsion.moviedetailapi.bean.User r2 = r15.getUser()
            if (r2 == 0) goto L_0x004c
            java.lang.String r2 = r2.getAvatar()
            goto L_0x004d
        L_0x004c:
            r2 = r1
        L_0x004d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "set info - firstFrame = "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = ", avatar = "
            r3.append(r0)
            r3.append(r2)
            java.lang.String r10 = r3.toString()
            r12 = 4
            r13 = 0
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            goto L_0x00e9
        L_0x006e:
            com.transsion.moviedetailapi.bean.Media r0 = r15.getMedia()
            if (r0 == 0) goto L_0x00a4
            com.transsion.moviedetailapi.bean.FirstFrame r0 = r0.getFirstFrame()
            if (r0 == 0) goto L_0x00a4
            java.lang.String r3 = r0.getUrl()
            if (r3 == 0) goto L_0x00a4
            ej.f$a r2 = ej.f.f61182a
            jn.b$a r0 = jn.b.f62260e
            int r4 = r0.a()
            r7 = 12
            r8 = 0
            r5 = 0
            r6 = 0
            java.lang.String r0 = ej.f.a.e(r2, r3, r4, r5, r6, r7, r8)
            android.content.Context r2 = r14.getContext()
            com.bumptech.glide.RequestManager r2 = com.bumptech.glide.Glide.with((android.content.Context) r2)
            com.bumptech.glide.RequestBuilder r0 = r2.load((java.lang.String) r0)
            so.y r2 = r14.f58783b
            androidx.appcompat.widget.AppCompatImageView r2 = r2.f63607i
            r0.into((android.widget.ImageView) r2)
        L_0x00a4:
            ej.f$a r0 = ej.f.f61182a
            android.content.Context r2 = r14.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            ej.f$b r0 = r0.m(r2)
            com.transsion.moviedetailapi.bean.User r2 = r15.getUser()
            if (r2 == 0) goto L_0x00bf
            java.lang.String r2 = r2.getAvatar()
            if (r2 != 0) goto L_0x00c1
        L_0x00bf:
            java.lang.String r2 = ""
        L_0x00c1:
            ej.f$b r0 = r0.g(r2)
            so.y r2 = r14.f58783b
            com.google.android.material.imageview.ShapeableImageView r2 = r2.f63615q
            int r2 = r2.getWidth()
            ej.f$b r0 = r0.m(r2)
            so.y r2 = r14.f58783b
            com.google.android.material.imageview.ShapeableImageView r2 = r2.f63615q
            int r2 = r2.getHeight()
            ej.f$b r0 = r0.c(r2)
            so.y r2 = r14.f58783b
            com.google.android.material.imageview.ShapeableImageView r2 = r2.f63615q
            java.lang.String r3 = "ivVideoAvatar"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            r0.d(r2)
        L_0x00e9:
            com.transsion.moviedetailapi.bean.PostSubjectItem r0 = r14.f58788g
            java.lang.String r2 = "ivSave"
            java.lang.String r3 = "nsPostDes"
            if (r0 == 0) goto L_0x0129
            com.transsion.moviedetailapi.bean.Subject r0 = r0.getSubject()
            if (r0 == 0) goto L_0x0129
            java.lang.Integer r0 = r0.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r4 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r4 = r4.getValue()
            if (r0 != 0) goto L_0x0104
            goto L_0x0129
        L_0x0104:
            int r0 = r0.intValue()
            if (r0 != r4) goto L_0x0129
            so.y r15 = r14.f58783b
            androidx.appcompat.widget.AppCompatTextView r15 = r15.G
            r0 = 1099956224(0x41900000, float:18.0)
            r15.setTextSize(r0)
            so.y r15 = r14.f58783b
            com.transsion.baseui.widget.NestedScrollableHost r15 = r15.f63618t
            kotlin.jvm.internal.Intrinsics.g(r15, r3)
            jg.c.g(r15)
            so.y r15 = r14.f58783b
            androidx.appcompat.widget.AppCompatImageView r15 = r15.f63613o
            kotlin.jvm.internal.Intrinsics.g(r15, r2)
            jg.c.g(r15)
            goto L_0x021f
        L_0x0129:
            so.y r0 = r14.f58783b
            com.transsion.baseui.widget.NestedScrollableHost r0 = r0.f63618t
            kotlin.jvm.internal.Intrinsics.g(r0, r3)
            jg.c.k(r0)
            so.y r0 = r14.f58783b
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f63613o
            kotlin.jvm.internal.Intrinsics.g(r0, r2)
            jg.c.k(r0)
            r14.j0()
            so.y r0 = r14.f58783b
            androidx.appcompat.widget.AppCompatTextView r0 = r0.G
            r2 = 1098907648(0x41800000, float:16.0)
            r0.setTextSize(r2)
            so.y r0 = r14.f58783b
            com.tn.lib.view.expand.ExpandView r0 = r0.f63605g
            kotlin.jvm.internal.Ref$BooleanRef r4 = new kotlin.jvm.internal.Ref$BooleanRef
            r4.<init>()
            r2 = 1
            r4.element = r2
            com.transsion.postdetail.ui.view.ImmVideoItemView$g r2 = new com.transsion.postdetail.ui.view.ImmVideoItemView$g
            r2.<init>(r4)
            r0.setExpandListener(r2)
            java.lang.String r2 = r15.getTitle()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x0178
            java.lang.String r2 = r15.getContent()
            if (r2 == 0) goto L_0x0176
            java.lang.CharSequence r2 = kotlin.text.StringsKt.n1(r2)
            java.lang.String r2 = r2.toString()
            goto L_0x01c5
        L_0x0176:
            r2 = r1
            goto L_0x01c5
        L_0x0178:
            java.lang.String r2 = r15.getContent()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x0191
            java.lang.String r2 = r15.getTitle()
            if (r2 == 0) goto L_0x0176
            java.lang.CharSequence r2 = kotlin.text.StringsKt.n1(r2)
            java.lang.String r2 = r2.toString()
            goto L_0x01c5
        L_0x0191:
            java.lang.String r2 = r15.getTitle()
            if (r2 == 0) goto L_0x01a0
            java.lang.CharSequence r2 = kotlin.text.StringsKt.n1(r2)
            java.lang.String r2 = r2.toString()
            goto L_0x01a1
        L_0x01a0:
            r2 = r1
        L_0x01a1:
            java.lang.String r3 = r15.getContent()
            if (r3 == 0) goto L_0x01b0
            java.lang.CharSequence r3 = kotlin.text.StringsKt.n1(r3)
            java.lang.String r3 = r3.toString()
            goto L_0x01b1
        L_0x01b0:
            r3 = r1
        L_0x01b1:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            java.lang.String r2 = "\n"
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = r5.toString()
        L_0x01c5:
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r14.f58788g
            if (r3 == 0) goto L_0x01ed
            com.transsion.moviedetailapi.bean.Subject r3 = r3.getSubject()
            if (r3 == 0) goto L_0x01ed
            java.lang.Integer r3 = r3.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r5 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r5 = r5.getValue()
            if (r3 != 0) goto L_0x01dc
            goto L_0x01ed
        L_0x01dc:
            int r3 = r3.intValue()
            if (r3 != r5) goto L_0x01ed
            com.transsion.moviedetailapi.bean.Subject r2 = r15.getSubject()
            if (r2 == 0) goto L_0x01ee
            java.lang.String r1 = r2.getDescription()
            goto L_0x01ee
        L_0x01ed:
            r1 = r2
        L_0x01ee:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x01fb
            kotlin.jvm.internal.Intrinsics.e(r0)
            jg.c.g(r0)
            goto L_0x021c
        L_0x01fb:
            kotlin.jvm.internal.Intrinsics.e(r0)
            jg.c.k(r0)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            com.transsion.postdetail.ui.view.ImmVideoItemView$h r8 = new com.transsion.postdetail.ui.view.ImmVideoItemView$h
            r8.<init>(r5)
            com.transsion.postdetail.ui.view.k r9 = new com.transsion.postdetail.ui.view.k
            r2 = r9
            r3 = r0
            r6 = r15
            r7 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            r15 = 0
            android.text.SpannableString r15 = com.transsion.baseui.util.l.b(r0, r1, r15, r8, r9)
            r0.m(r15)
        L_0x021c:
            kotlin.jvm.internal.Intrinsics.e(r0)
        L_0x021f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.ImmVideoItemView.p0(com.transsion.moviedetailapi.bean.PostSubjectItem):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0062, code lost:
        if (r9 == true) goto L_0x0066;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit q0(com.tn.lib.view.expand.ExpandView r8, kotlin.jvm.internal.Ref.BooleanRef r9, kotlin.jvm.internal.Ref.ObjectRef r10, com.transsion.moviedetailapi.bean.PostSubjectItem r11, com.transsion.postdetail.ui.view.ImmVideoItemView r12, android.view.View r13, java.lang.String r14) {
        /*
            java.lang.CharSequence r13 = r8.getText()
            int r13 = r13.length()
            boolean r9 = r9.element
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L_0x0045
            T r9 = r10.element
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L_0x0045
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r10 = r1
        L_0x001b:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L_0x0046
            java.lang.Object r2 = r9.next()
            com.transsion.baseui.util.UrlContent r2 = (com.transsion.baseui.util.UrlContent) r2
            int r3 = r2.getIndexOfUrl()
            int r4 = r2.getIndexOfUrl()
            java.lang.String r2 = r2.getUrl()
            int r2 = r2.length()
            int r4 = r4 + r2
            if (r3 > r13) goto L_0x001b
            if (r4 >= r13) goto L_0x003d
            goto L_0x001b
        L_0x003d:
            if (r3 > r13) goto L_0x001b
            int r4 = r4 + 1
            if (r13 >= r4) goto L_0x001b
            r10 = r0
            goto L_0x001b
        L_0x0045:
            r10 = r1
        L_0x0046:
            if (r10 == 0) goto L_0x004d
            r8.performClick()
            goto L_0x00cb
        L_0x004d:
            com.transsion.moviedetailapi.bean.Subject r9 = r11.getSubject()
            if (r9 == 0) goto L_0x0065
            java.lang.String r9 = r9.getSubjectId()
            if (r9 == 0) goto L_0x0065
            int r9 = r9.length()
            if (r9 <= 0) goto L_0x0061
            r9 = r0
            goto L_0x0062
        L_0x0061:
            r9 = r1
        L_0x0062:
            if (r9 != r0) goto L_0x0065
            goto L_0x0066
        L_0x0065:
            r0 = r1
        L_0x0066:
            r9 = 0
            if (r0 == 0) goto L_0x00b7
            com.transsnet.downloader.DownloadManagerApi$a r10 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r0 = r10.a()
            android.content.Context r8 = r8.getContext()
            java.lang.String r10 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.f(r8, r10)
            r1 = r8
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            com.transsion.moviedetailapi.bean.Subject r2 = r11.getSubject()
            kotlin.jvm.internal.Intrinsics.e(r14)
            com.transsion.moviedetailapi.bean.PostSubjectItem r8 = r12.f58788g
            if (r8 == 0) goto L_0x008c
            java.lang.String r8 = r8.getOps()
            r5 = r8
            goto L_0x008d
        L_0x008c:
            r5 = r9
        L_0x008d:
            com.transsion.moviedetailapi.bean.Subject r8 = r11.getSubject()
            if (r8 == 0) goto L_0x00a2
            com.transsion.moviedetailapi.bean.ResourceDetectors r8 = r8.getResourceDetector()
            if (r8 == 0) goto L_0x00a2
            java.lang.String r8 = r8.getResourceLink()
            if (r8 != 0) goto L_0x00a0
            goto L_0x00a2
        L_0x00a0:
            r6 = r8
            goto L_0x00a5
        L_0x00a2:
            java.lang.String r8 = ""
            goto L_0x00a0
        L_0x00a5:
            com.transsion.moviedetailapi.bean.User r8 = r11.getUser()
            if (r8 == 0) goto L_0x00af
            java.lang.String r9 = r8.getNickname()
        L_0x00af:
            r7 = r9
            java.lang.String r4 = "post_video_detail"
            r3 = r14
            r0.U(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x00cb
        L_0x00b7:
            java.lang.String r10 = "/web/web"
            com.therouter.router.Navigator r10 = com.therouter.TheRouter.c(r10)
            java.lang.String r11 = "url"
            com.therouter.router.Navigator r10 = r10.K(r11, r14)
            android.content.Context r8 = r8.getContext()
            r11 = 2
            com.therouter.router.Navigator.x(r10, r8, r9, r11, r9)
        L_0x00cb:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.ImmVideoItemView.q0(com.tn.lib.view.expand.ExpandView, kotlin.jvm.internal.Ref$BooleanRef, kotlin.jvm.internal.Ref$ObjectRef, com.transsion.moviedetailapi.bean.PostSubjectItem, com.transsion.postdetail.ui.view.ImmVideoItemView, android.view.View, java.lang.String):kotlin.Unit");
    }

    private final void setBottomRoomModuleData(PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        Cover cover;
        AppCompatTextView appCompatTextView = this.f58783b.f63616r.f63339g;
        Group group = postSubjectItem.getGroup();
        String str3 = null;
        if (group != null) {
            str = group.getName();
        } else {
            str = null;
        }
        appCompatTextView.setText(str);
        f.a aVar = ej.f.f61182a;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        f.b m11 = aVar.m(context);
        Group group2 = postSubjectItem.getGroup();
        if (group2 == null || (str2 = group2.getAvatar()) == null) {
            Group group3 = postSubjectItem.getGroup();
            if (!(group3 == null || (cover = group3.getCover()) == null)) {
                str3 = cover.getUrl();
            }
            if (str3 == null) {
                str2 = "";
            } else {
                str2 = str3;
            }
        }
        f.b c11 = m11.g(str2).m(dk.a.b(32)).c(dk.a.b(32));
        ShapeableImageView shapeableImageView = this.f58783b.f63616r.f63335c;
        Intrinsics.g(shapeableImageView, "ivRoomCover");
        c11.d(shapeableImageView);
    }

    private final void setBottomSubjectAndRoomVisibility(boolean z10, boolean z11) {
        int i11;
        int i12;
        int i13;
        int i14 = 8;
        if (ak.g.f50097a.b()) {
            BLLinearLayout b11 = this.f58783b.f63616r.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            if (z11) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            b11.setVisibility(i13);
            ConstraintLayout constraintLayout = this.f58783b.f63616r.f63334b;
            Intrinsics.g(constraintLayout, "clSubjectContent");
            jg.c.g(constraintLayout);
            View view = this.f58783b.f63616r.f63345m;
            Intrinsics.g(view, "vSubjectRoomLine");
            jg.c.g(view);
            LinearLayout linearLayout = this.f58783b.f63616r.f63338f;
            Intrinsics.g(linearLayout, "llRoomTag");
            if (z11) {
                i14 = 0;
            }
            linearLayout.setVisibility(i14);
        } else if (z10) {
            BLLinearLayout b12 = this.f58783b.f63616r.getRoot();
            Intrinsics.g(b12, "getRoot(...)");
            jg.c.k(b12);
            ConstraintLayout constraintLayout2 = this.f58783b.f63616r.f63334b;
            Intrinsics.g(constraintLayout2, "clSubjectContent");
            jg.c.k(constraintLayout2);
            View view2 = this.f58783b.f63616r.f63345m;
            Intrinsics.g(view2, "vSubjectRoomLine");
            if (z11) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            view2.setVisibility(i12);
            LinearLayout linearLayout2 = this.f58783b.f63616r.f63338f;
            Intrinsics.g(linearLayout2, "llRoomTag");
            if (z11) {
                i14 = 0;
            }
            linearLayout2.setVisibility(i14);
        } else {
            BLLinearLayout b13 = this.f58783b.f63616r.getRoot();
            Intrinsics.g(b13, "getRoot(...)");
            if (z11) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            b13.setVisibility(i11);
            ConstraintLayout constraintLayout3 = this.f58783b.f63616r.f63334b;
            Intrinsics.g(constraintLayout3, "clSubjectContent");
            jg.c.g(constraintLayout3);
            View view3 = this.f58783b.f63616r.f63345m;
            Intrinsics.g(view3, "vSubjectRoomLine");
            jg.c.g(view3);
            LinearLayout linearLayout3 = this.f58783b.f63616r.f63338f;
            Intrinsics.g(linearLayout3, "llRoomTag");
            if (z11) {
                i14 = 0;
            }
            linearLayout3.setVisibility(i14);
        }
    }

    private final void setBottomSubjectModuleData(PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        String str3;
        Integer num;
        String str4;
        boolean z10;
        int i11;
        Subject subject;
        String genre;
        List S0;
        String str5;
        Cover cover;
        Cover cover2;
        f.a aVar = ej.f.f61182a;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        f.b m11 = aVar.m(context);
        Subject subject2 = postSubjectItem.getSubject();
        String str6 = "";
        if (subject2 == null || (cover2 = subject2.getCover()) == null || (str = cover2.getUrl()) == null) {
            str = str6;
        }
        f.b c11 = m11.g(str).m(dk.a.b(32)).c(dk.a.b(32));
        Subject subject3 = postSubjectItem.getSubject();
        if (subject3 == null || (cover = subject3.getCover()) == null || (str2 = cover.getThumbnail()) == null) {
            str2 = str6;
        }
        f.b l11 = c11.l(str2);
        ShapeableImageView shapeableImageView = this.f58783b.f63616r.f63336d;
        Intrinsics.g(shapeableImageView, "ivSubjectCover");
        l11.d(shapeableImageView);
        AppCompatTextView appCompatTextView = this.f58783b.f63616r.f63342j;
        Subject subject4 = postSubjectItem.getSubject();
        if (subject4 == null || (str3 = subject4.getTitle()) == null) {
            str3 = str6;
        }
        appCompatTextView.setText(str3);
        Subject subject5 = postSubjectItem.getSubject();
        String str7 = null;
        if (subject5 != null) {
            num = subject5.getSubjectType();
        } else {
            num = null;
        }
        this.f58783b.f63616r.f63337e.setImageResource(com.transsion.moviedetailapi.g.a(num));
        Subject subject6 = postSubjectItem.getSubject();
        if (subject6 != null) {
            str4 = subject6.getReleaseDate();
        } else {
            str4 = null;
        }
        Date l12 = com.blankj.utilcode.util.c0.l(str4, "yyyy-MM-dd");
        Calendar instance = Calendar.getInstance();
        instance.setTime(l12);
        boolean z11 = true;
        this.f58783b.f63616r.f63340h.setText(String.valueOf(instance.get(1)));
        Subject subject7 = postSubjectItem.getSubject();
        if (subject7 != null) {
            str7 = subject7.getGenre();
        }
        if (!(str7 == null || str7.length() == 0 || (subject = postSubjectItem.getSubject()) == null || (genre = subject.getGenre()) == null || (S0 = StringsKt.S0(genre, new String[]{", "}, false, 0, 6, (Object) null)) == null || (str5 = (String) CollectionsKt.k0(S0)) == null)) {
            str6 = str5;
        }
        AppCompatTextView appCompatTextView2 = this.f58783b.f63616r.f63341i;
        Intrinsics.g(appCompatTextView2, "tvSubjectGenre");
        int i12 = 0;
        if (str6.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        appCompatTextView2.setVisibility(i11);
        AppCompatTextView appCompatTextView3 = this.f58783b.f63616r.f63341i;
        Intrinsics.g(appCompatTextView3, "tvSubjectGenre");
        if (str6.length() <= 0) {
            z11 = false;
        }
        if (!z11) {
            i12 = 8;
        }
        appCompatTextView3.setVisibility(i12);
        this.f58783b.f63616r.f63341i.setText(str6);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00dd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setContentVisibility(boolean r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = "tvComment"
            java.lang.String r2 = "tvShare"
            java.lang.String r3 = "tvLike"
            java.lang.String r4 = "progressBar"
            java.lang.String r5 = "nsPostDes"
            java.lang.String r6 = "getRoot(...)"
            java.lang.String r7 = "ivVideoAvatar"
            java.lang.String r8 = "ivShortCover"
            java.lang.String r9 = "ivDownload"
            java.lang.String r10 = "tvTitle"
            java.lang.String r11 = "tvShortTvEp"
            java.lang.String r12 = "clHotComment"
            java.lang.String r13 = "ivSave"
            java.lang.String r14 = "tvFavorite"
            if (r19 == 0) goto L_0x00eb
            com.transsion.moviedetailapi.bean.PostSubjectItem r15 = r0.f58788g
            if (r15 == 0) goto L_0x0068
            com.transsion.moviedetailapi.bean.Subject r15 = r15.getSubject()
            if (r15 == 0) goto L_0x0068
            java.lang.Integer r15 = r15.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r16 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            r17 = r14
            int r14 = r16.getValue()
            if (r15 != 0) goto L_0x0039
            goto L_0x006a
        L_0x0039:
            int r15 = r15.intValue()
            if (r15 != r14) goto L_0x006a
            so.y r5 = r0.f58783b
            com.noober.background.view.BLTextView r5 = r5.F
            kotlin.jvm.internal.Intrinsics.g(r5, r11)
            jg.c.k(r5)
            so.y r5 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r5 = r5.G
            kotlin.jvm.internal.Intrinsics.g(r5, r10)
            jg.c.k(r5)
            so.y r5 = r0.f58783b
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f63608j
            kotlin.jvm.internal.Intrinsics.g(r5, r9)
            jg.c.k(r5)
            so.y r5 = r0.f58783b
            com.google.android.material.imageview.ShapeableImageView r5 = r5.f63614p
            kotlin.jvm.internal.Intrinsics.g(r5, r8)
            jg.c.k(r5)
            goto L_0x0096
        L_0x0068:
            r17 = r14
        L_0x006a:
            so.y r8 = r0.f58783b
            com.google.android.material.imageview.ShapeableImageView r8 = r8.f63615q
            kotlin.jvm.internal.Intrinsics.g(r8, r7)
            jg.c.k(r8)
            so.y r7 = r0.f58783b
            so.e0 r7 = r7.f63616r
            com.noober.background.view.BLLinearLayout r7 = r7.getRoot()
            kotlin.jvm.internal.Intrinsics.g(r7, r6)
            jg.c.k(r7)
            so.y r6 = r0.f58783b
            com.transsion.baseui.widget.NestedScrollableHost r6 = r6.f63618t
            kotlin.jvm.internal.Intrinsics.g(r6, r5)
            jg.c.k(r6)
            so.y r5 = r0.f58783b
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f63613o
            kotlin.jvm.internal.Intrinsics.g(r5, r13)
            jg.c.k(r5)
        L_0x0096:
            so.y r5 = r0.f58783b
            android.widget.ProgressBar r5 = r5.f63619u
            kotlin.jvm.internal.Intrinsics.g(r5, r4)
            jg.c.k(r5)
            so.y r4 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r4 = r4.C
            kotlin.jvm.internal.Intrinsics.g(r4, r3)
            jg.c.k(r4)
            so.y r3 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r3 = r3.E
            kotlin.jvm.internal.Intrinsics.g(r3, r2)
            jg.c.k(r3)
            so.y r2 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r2 = r2.f63622x
            kotlin.jvm.internal.Intrinsics.g(r2, r1)
            jg.c.k(r2)
            boolean r1 = r0.f58806y
            if (r1 == 0) goto L_0x00cc
            so.y r1 = r0.f58783b
            com.noober.background.view.BLConstraintLayout r1 = r1.f63602d
            kotlin.jvm.internal.Intrinsics.g(r1, r12)
            jg.c.k(r1)
        L_0x00cc:
            boolean r1 = r0.f58807z
            if (r1 == 0) goto L_0x00dd
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f63623y
            r14 = r17
            kotlin.jvm.internal.Intrinsics.g(r1, r14)
            jg.c.k(r1)
            goto L_0x00df
        L_0x00dd:
            r14 = r17
        L_0x00df:
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f63623y
            kotlin.jvm.internal.Intrinsics.g(r1, r14)
            jg.c.k(r1)
            goto L_0x01c6
        L_0x00eb:
            so.y r15 = r0.f58783b
            com.noober.background.view.BLConstraintLayout r15 = r15.f63602d
            kotlin.jvm.internal.Intrinsics.g(r15, r12)
            int r15 = r15.getVisibility()
            r16 = r1
            r1 = 1
            if (r15 != 0) goto L_0x0107
            r0.f58806y = r1
            so.y r15 = r0.f58783b
            com.noober.background.view.BLConstraintLayout r15 = r15.f63602d
            kotlin.jvm.internal.Intrinsics.g(r15, r12)
            jg.c.h(r15)
        L_0x0107:
            so.y r12 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r12 = r12.f63623y
            kotlin.jvm.internal.Intrinsics.g(r12, r14)
            int r12 = r12.getVisibility()
            if (r12 != 0) goto L_0x0120
            r0.f58807z = r1
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f63623y
            kotlin.jvm.internal.Intrinsics.g(r1, r14)
            jg.c.h(r1)
        L_0x0120:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58788g
            if (r1 == 0) goto L_0x0166
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            if (r1 == 0) goto L_0x0166
            java.lang.Integer r1 = r1.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r12 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r12 = r12.getValue()
            if (r1 != 0) goto L_0x0137
            goto L_0x0166
        L_0x0137:
            int r1 = r1.intValue()
            if (r1 != r12) goto L_0x0166
            so.y r1 = r0.f58783b
            com.noober.background.view.BLTextView r1 = r1.F
            kotlin.jvm.internal.Intrinsics.g(r1, r11)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r1 = r1.G
            kotlin.jvm.internal.Intrinsics.g(r1, r10)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatImageView r1 = r1.f63608j
            kotlin.jvm.internal.Intrinsics.g(r1, r9)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            com.google.android.material.imageview.ShapeableImageView r1 = r1.f63614p
            kotlin.jvm.internal.Intrinsics.g(r1, r8)
            jg.c.h(r1)
            goto L_0x0192
        L_0x0166:
            so.y r1 = r0.f58783b
            com.google.android.material.imageview.ShapeableImageView r1 = r1.f63615q
            kotlin.jvm.internal.Intrinsics.g(r1, r7)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            so.e0 r1 = r1.f63616r
            com.noober.background.view.BLLinearLayout r1 = r1.getRoot()
            kotlin.jvm.internal.Intrinsics.g(r1, r6)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            com.transsion.baseui.widget.NestedScrollableHost r1 = r1.f63618t
            kotlin.jvm.internal.Intrinsics.g(r1, r5)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatImageView r1 = r1.f63613o
            kotlin.jvm.internal.Intrinsics.g(r1, r13)
            jg.c.h(r1)
        L_0x0192:
            so.y r1 = r0.f58783b
            android.widget.ProgressBar r1 = r1.f63619u
            kotlin.jvm.internal.Intrinsics.g(r1, r4)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r1 = r1.C
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r1 = r1.E
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatImageView r1 = r1.f63613o
            kotlin.jvm.internal.Intrinsics.g(r1, r13)
            jg.c.h(r1)
            so.y r1 = r0.f58783b
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f63622x
            r2 = r16
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            jg.c.h(r1)
        L_0x01c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.ImmVideoItemView.setContentVisibility(boolean):void");
    }

    public static /* synthetic */ void setData$default(ImmVideoItemView immVideoItemView, PostSubjectItem postSubjectItem, Fragment fragment, Integer num, boolean z10, String str, String str2, boolean z11, String str3, String str4, boolean z12, int i11, Object obj) {
        boolean z13;
        String str5;
        String str6;
        boolean z14;
        int i12 = i11;
        if ((i12 & 64) != 0) {
            z13 = false;
        } else {
            z13 = z11;
        }
        if ((i12 & 128) != 0) {
            str5 = "";
        } else {
            str5 = str3;
        }
        if ((i12 & 256) != 0) {
            str6 = "";
        } else {
            str6 = str4;
        }
        if ((i12 & 512) != 0) {
            z14 = false;
        } else {
            z14 = z12;
        }
        immVideoItemView.setData(postSubjectItem, fragment, num, z10, str, str2, z13, str5, str6, z14);
    }

    private final void setLoading(boolean z10) {
        if (z10) {
            ClipLoading clipLoading = this.f58783b.f63603e;
            Intrinsics.g(clipLoading, "clLoading");
            jg.c.k(clipLoading);
            ProgressBar progressBar = this.f58783b.f63619u;
            Intrinsics.g(progressBar, "progressBar");
            jg.c.g(progressBar);
            this.f58783b.f63603e.start();
            return;
        }
        ProgressBar progressBar2 = this.f58783b.f63619u;
        Intrinsics.g(progressBar2, "progressBar");
        jg.c.k(progressBar2);
        ClipLoading clipLoading2 = this.f58783b.f63603e;
        Intrinsics.g(clipLoading2, "clLoading");
        jg.c.g(clipLoading2);
        this.f58783b.f63603e.stop();
    }

    /* access modifiers changed from: private */
    public static final com.transsnet.downloader.manager.g w() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public static final void x(ImmVideoItemView immVideoItemView, String str) {
        immVideoItemView.y(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void y(java.lang.String r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.ImmVideoItemView.y(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public final void z(String str) {
        b0 C2;
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f58782a;
        Integer num = this.f58791j;
        a.C0299a.r(aVar, str2, new String[]{"finishAfterReport, position = " + num}, false, 4, (Object) null);
        PostDetailViewModel postDetailViewModel = this.f58784c;
        if (postDetailViewModel != null && (C2 = postDetailViewModel.C()) != null) {
            C2.q(this.f58791j);
        }
    }

    public final void app2Background() {
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.d(true);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final FrameLayout getPlayerContainer() {
        FrameLayout frameLayout = this.f58783b.f63606h;
        Intrinsics.g(frameLayout, "flContainer");
        return frameLayout;
    }

    public final Integer getPosition() {
        return this.f58791j;
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        androidx.lifecycle.u viewLifecycleOwner;
        ShortTvPlayListViewModel shortTvPlayListViewModel;
        b0 f11;
        super.onAttachedToWindow();
        Fragment fragment = this.f58789h;
        if (!(fragment == null || (viewLifecycleOwner = fragment.getViewLifecycleOwner()) == null || (shortTvPlayListViewModel = this.f58785d) == null || (f11 = shortTvPlayListViewModel.f()) == null)) {
            f11.j(viewLifecycleOwner, this.S);
        }
        getDownloadManager().e(this.Q);
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onClick(View view) {
        Integer num;
        String str;
        Subject subject;
        Context context;
        PostSubjectItem postSubjectItem;
        Subject subject2;
        String str2;
        String str3;
        Subject subject3 = null;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i11 = R$id.tv_like;
        if (num != null && num.intValue() == i11) {
            O(view);
            return;
        }
        int i12 = R$id.tv_comment;
        if (num == null || num.intValue() != i12) {
            int i13 = R$id.clHotComment;
            if (num == null || num.intValue() != i13) {
                int i14 = R$id.tv_share;
                if (num != null && num.intValue() == i14) {
                    T(view);
                    return;
                }
                int i15 = R$id.iv_save;
                if (num != null && num.intValue() == i15) {
                    S(view);
                    return;
                }
                int i16 = R$id.iv_video_avatar;
                if (num != null && num.intValue() == i16) {
                    F(view);
                    return;
                }
                int i17 = R$id.ev_post_des;
                if (num == null || num.intValue() != i17) {
                    int i18 = R$id.cl_subject_content;
                    if (num != null && num.intValue() == i18) {
                        H(view);
                        return;
                    }
                    int i19 = R$id.ll_room_tag;
                    if (num != null && num.intValue() == i19) {
                        G(view);
                        return;
                    }
                    int i20 = R$id.tvShortTvEp;
                    boolean z10 = true;
                    if (num != null && num.intValue() == i20) {
                        Fragment fragment = this.f58789h;
                        if (fragment != null && (context = fragment.getContext()) != null && (postSubjectItem = this.f58788g) != null && (subject2 = postSubjectItem.getSubject()) != null) {
                            PostSubjectItem postSubjectItem2 = this.f58788g;
                            if (postSubjectItem2 != null) {
                                str2 = postSubjectItem2.getOps();
                            } else {
                                str2 = null;
                            }
                            subject2.setOps(str2);
                            Navigator F2 = TheRouter.c(ls.a.f75642a.b()).K("id", subject2.getSubjectId()).F("ep", 1);
                            PostSubjectItem postSubjectItem3 = this.f58788g;
                            if (postSubjectItem3 != null) {
                                str3 = postSubjectItem3.getOps();
                            } else {
                                str3 = null;
                            }
                            Navigator.x(F2.K("ops", str3), context, (bg.c) null, 2, (Object) null);
                            return;
                        }
                        return;
                    }
                    int i21 = R$id.iv_download;
                    if (num == null || num.intValue() != i21) {
                        int i22 = R$id.iv_short_cover;
                        if (num == null || num.intValue() != i22) {
                            int i23 = R$id.tv_title;
                            if (num == null || num.intValue() != i23) {
                                return;
                            }
                        }
                    }
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    Context context2 = getContext();
                    Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context2;
                    PostSubjectItem postSubjectItem4 = this.f58788g;
                    if (postSubjectItem4 == null || (subject = postSubjectItem4.getSubject()) == null) {
                        str = null;
                    } else {
                        str = subject.getOps();
                    }
                    if (view.getId() != R$id.iv_download) {
                        z10 = false;
                    }
                    boolean z11 = z10;
                    PostSubjectItem postSubjectItem5 = this.f58788g;
                    if (postSubjectItem5 != null) {
                        subject3 = postSubjectItem5.getSubject();
                    }
                    DownloadManagerApi.e0(a11, fragmentActivity, VideoFragment.PAGE_NAME, "", str, "download_subject", z11, subject3, (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
                return;
            }
        }
        N(view);
    }

    public void onCompletion(ao.e eVar) {
        Subject subject;
        Fragment fragment;
        Context context;
        PostSubjectItem postSubjectItem;
        Subject subject2;
        String str;
        String str2;
        a.C0299a.r(lg.a.f27369a, this.f58782a, new String[]{"player- onCompletion"}, false, 4, (Object) null);
        PostSubjectItem postSubjectItem2 = this.f58788g;
        if (postSubjectItem2 != null && (subject = postSubjectItem2.getSubject()) != null) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.SHORT_TV.getValue();
            if (subjectType != null && subjectType.intValue() == value && (fragment = this.f58789h) != null && (context = fragment.getContext()) != null && (postSubjectItem = this.f58788g) != null && (subject2 = postSubjectItem.getSubject()) != null) {
                PostSubjectItem postSubjectItem3 = this.f58788g;
                if (postSubjectItem3 != null) {
                    str = postSubjectItem3.getOps();
                } else {
                    str = null;
                }
                subject2.setOps(str);
                Navigator F2 = TheRouter.c(ls.a.f75642a.b()).K("id", subject2.getSubjectId()).F("ep", 1);
                PostSubjectItem postSubjectItem4 = this.f58788g;
                if (postSubjectItem4 != null) {
                    str2 = postSubjectItem4.getOps();
                } else {
                    str2 = null;
                }
                Navigator.x(F2.K("ops", str2), context, (bg.c) null, 2, (Object) null);
                com.transsion.player.orplayer.g gVar = this.f58794m;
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
        ShortTvPlayListViewModel shortTvPlayListViewModel = this.f58785d;
        if (!(shortTvPlayListViewModel == null || (f12 = shortTvPlayListViewModel.f()) == null)) {
            f12.q((Object) null);
        }
        ShortTvPlayListViewModel shortTvPlayListViewModel2 = this.f58785d;
        if (!(shortTvPlayListViewModel2 == null || (f11 = shortTvPlayListViewModel2.f()) == null)) {
            f11.o(this.S);
        }
        getDownloadManager().x(this.Q);
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.h();
        }
        setLoading(true);
    }

    public void onLoadingEnd(ao.e eVar) {
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.i();
        }
        setLoading(false);
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.j();
        }
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        String str;
        Intrinsics.h(playError, "errorInfo");
        this.I.set(true);
        this.J = 0;
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.k(playError);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f58782a;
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
        this.I.set(true);
        this.J = 0;
    }

    public void onPlayerReset() {
        String postId;
        a.C0299a.f(lg.a.f27369a, this.f58782a, "player- onPlayerReset", false, 4, (Object) null);
        this.L = true;
        this.I.set(true);
        this.J = 0;
        setKeepScreenOn(false);
        this.f58803v = false;
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            com.transsion.postdetail.layer.b.e(bVar, false, 1, (Object) null);
        }
        PostSubjectItem postSubjectItem = this.f58788g;
        if (!(postSubjectItem == null || (postId = postSubjectItem.getPostId()) == null)) {
            Long l11 = (Long) ImmVideoHelper.f57729h.a().j().put(postId, Long.valueOf((long) this.f58783b.f63619u.getProgress()));
        }
        AppCompatImageView appCompatImageView = this.f58783b.f63607i;
        Intrinsics.g(appCompatImageView, "ivCover");
        jg.c.k(appCompatImageView);
        AppCompatImageView appCompatImageView2 = this.f58783b.f63612n;
        Intrinsics.g(appCompatImageView2, "ivPause");
        jg.c.g(appCompatImageView2);
        AppCompatSeekBar appCompatSeekBar = this.f58783b.f63621w;
        Intrinsics.g(appCompatSeekBar, "seekBar");
        jg.c.g(appCompatSeekBar);
        this.f58783b.f63605g.reset();
        ImmVideoGuideView immVideoGuideView = this.f58798q;
        if (immVideoGuideView != null) {
            immVideoGuideView.removeGuide();
        }
        this.f58794m = null;
        this.f58795n = null;
        this.f58796o = null;
        this.A = 0;
    }

    public void onPrepare(ao.e eVar) {
        int i11;
        Fragment fragment;
        String postId;
        long j11;
        long j12;
        com.transsion.player.orplayer.g gVar = this.f58794m;
        boolean z10 = false;
        if (gVar != null) {
            i11 = (int) gVar.getDuration();
        } else {
            i11 = 0;
        }
        this.f58783b.f63619u.setMax(i11);
        this.f58783b.f63621w.setMax(i11);
        PostSubjectItem postSubjectItem = this.f58788g;
        if (!(postSubjectItem == null || (postId = postSubjectItem.getPostId()) == null)) {
            if (this.O) {
                j11 = ep.e.f61274a.c(postId);
            } else {
                Long b11 = ep.c.f61272a.b(postId);
                if (b11 != null) {
                    j11 = b11.longValue();
                } else {
                    j11 = 0;
                }
            }
            Long valueOf = Long.valueOf(j11);
            if (valueOf.longValue() <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                long longValue = valueOf.longValue();
                a.C0299a.v(lg.a.f27369a, "PostFeedVideo", "immvideo seek:" + longValue, false, 4, (Object) null);
                com.transsion.player.orplayer.g gVar2 = this.f58794m;
                if (gVar2 != null) {
                    gVar2.seekTo(longValue);
                }
                z10 = true;
            }
            Long l11 = (Long) ImmVideoHelper.f57729h.a().j().get(postId);
            if (l11 != null) {
                j12 = l11.longValue();
            } else {
                j12 = 0;
            }
            a.C0299a.f(lg.a.f27369a, this.f58782a, "player- onPrepare, duration = " + this.f58783b.f63619u.getMax() + ", progress = " + j12, false, 4, (Object) null);
            if (j12 > 0 && !z10) {
                this.A = j12;
                int i12 = (int) j12;
                this.f58783b.f63619u.setProgress(i12);
                this.f58783b.f63621w.setProgress(i12);
                com.transsion.player.orplayer.g gVar3 = this.f58794m;
                if (gVar3 != null) {
                    gVar3.seekTo(j12);
                }
            }
        }
        if (!this.f58803v && !this.f58805x && (fragment = this.f58789h) != null && fragment.isVisible()) {
            a.C0299a.f(lg.a.f27369a, this.f58782a, "player- onPrepare， play~", false, 4, (Object) null);
            com.transsion.player.orplayer.g gVar4 = this.f58794m;
            if (gVar4 != null) {
                gVar4.play();
            }
        }
        setKeepScreenOn(true);
        j0();
    }

    public void onProgress(long j11, ao.e eVar) {
        if (this.I.get() && !this.f58804w) {
            com.transsion.postdetail.layer.b bVar = this.f58801t;
            if (bVar != null) {
                bVar.l(j11);
            }
            int i11 = (int) j11;
            this.f58783b.f63619u.setProgress(i11);
            this.f58783b.f63621w.setProgress(i11);
            P(j11);
        }
    }

    public void onRenderFirstFrame() {
        a.C0299a.f(lg.a.f27369a, this.f58782a, "player- onRenderFirstFrame", false, 4, (Object) null);
        AppCompatImageView appCompatImageView = this.f58783b.f63607i;
        Intrinsics.g(appCompatImageView, "ivCover");
        jg.c.g(appCompatImageView);
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.m();
        }
        setLoading(false);
    }

    public void onSetDataSource() {
        this.L = false;
        this.I.set(true);
        this.J = 0;
        setLoading(true);
    }

    public void onStateChanged(androidx.lifecycle.u uVar, Lifecycle.Event event) {
        String postId;
        String postId2;
        Lifecycle lifecycle;
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        int i11 = a.f58808a[event.ordinal()];
        if (i11 == 1) {
            this.f58805x = true;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, this.f58782a, "player- onPause", false, 4, (Object) null);
            com.transsion.player.orplayer.g gVar = this.f58794m;
            if (gVar != null) {
                gVar.pause();
            }
            PostSubjectItem postSubjectItem = this.f58788g;
            if (postSubjectItem != null && (postId = postSubjectItem.getPostId()) != null) {
                a.C0299a.v(aVar, "PostFeedVideo", "immvideo savePlayProgress:" + ((long) this.f58783b.f63619u.getProgress()), false, 4, (Object) null);
                if (this.O) {
                    ep.e.f61274a.e(postId, (long) this.f58783b.f63619u.getProgress());
                } else {
                    ep.c.f61272a.c(postId, (long) this.f58783b.f63619u.getProgress());
                }
            }
        } else if (i11 == 2) {
            this.f58805x = false;
            if (!this.f58803v) {
                Fragment fragment = this.f58789h;
                if (fragment == null || fragment.isVisible()) {
                    com.transsion.player.orplayer.g gVar2 = this.f58794m;
                    if (gVar2 != null) {
                        gVar2.play();
                        return;
                    }
                    return;
                }
                post(new d(this));
            }
        } else if (i11 == 3) {
            PostSubjectItem postSubjectItem2 = this.f58788g;
            if (postSubjectItem2 != null && (postId2 = postSubjectItem2.getPostId()) != null) {
                Long l11 = (Long) ImmVideoHelper.f57729h.a().j().put(postId2, Long.valueOf((long) this.f58783b.f63619u.getProgress()));
            }
        } else if (i11 == 5) {
            Fragment fragment2 = this.f58789h;
            if (!(fragment2 == null || (lifecycle = fragment2.getLifecycle()) == null)) {
                lifecycle.d(this);
            }
            com.transsion.postdetail.layer.b bVar = this.f58801t;
            if (bVar != null) {
                bVar.p();
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        GestureDetector gestureDetector = this.f58799r;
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
        a.C0299a.f(lg.a.f27369a, this.f58782a, "player- onVideoPause", false, 4, (Object) null);
        AppCompatImageView appCompatImageView = this.f58783b.f63612n;
        Intrinsics.g(appCompatImageView, "ivPause");
        jg.c.k(appCompatImageView);
        AppCompatSeekBar appCompatSeekBar = this.f58783b.f63621w;
        Intrinsics.g(appCompatSeekBar, "seekBar");
        jg.c.k(appCompatSeekBar);
        ProgressBar progressBar = this.f58783b.f63619u;
        Intrinsics.g(progressBar, "progressBar");
        jg.c.g(progressBar);
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.n();
        }
        setKeepScreenOn(false);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(ao.e eVar) {
        a.C0299a.f(lg.a.f27369a, this.f58782a, "player- onVideoStart", false, 4, (Object) null);
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.o();
        }
        AppCompatImageView appCompatImageView = this.f58783b.f63612n;
        Intrinsics.g(appCompatImageView, "ivPause");
        jg.c.g(appCompatImageView);
        AppCompatSeekBar appCompatSeekBar = this.f58783b.f63621w;
        Intrinsics.g(appCompatSeekBar, "seekBar");
        jg.c.g(appCompatSeekBar);
        setLoading(false);
        setKeepScreenOn(true);
        IAudioApi iAudioApi = this.f58797p;
        if (iAudioApi != null) {
            iAudioApi.pause();
        }
    }

    public final void setData(PostSubjectItem postSubjectItem, Fragment fragment, Integer num, boolean z10, String str, String str2, boolean z11, String str3, String str4, boolean z12) {
        long j11;
        Long shareCount;
        Long commentCount;
        int i11;
        Integer subjectType;
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str3, "commentId");
        Intrinsics.h(str4, "pageFrom");
        com.transsion.postdetail.layer.b bVar = new com.transsion.postdetail.layer.b();
        this.f58801t = bVar;
        bVar.s(str);
        com.transsion.postdetail.layer.b bVar2 = this.f58801t;
        if (bVar2 != null) {
            bVar2.r(str2);
        }
        com.transsion.postdetail.layer.b bVar3 = this.f58801t;
        if (bVar3 != null) {
            String postId = postSubjectItem.getPostId();
            if (postId == null) {
                postId = "";
            }
            bVar3.x(postId, postSubjectItem);
        }
        com.transsion.postdetail.layer.b bVar4 = this.f58801t;
        if (bVar4 != null) {
            Subject subject = postSubjectItem.getSubject();
            if (subject == null || (subjectType = subject.getSubjectType()) == null) {
                i11 = 0;
            } else {
                i11 = subjectType.intValue();
            }
            bVar4.y(i11);
        }
        this.f58789h = fragment;
        this.f58790i = Boolean.valueOf(z10);
        this.f58792k = str;
        this.f58791j = num;
        this.K = z11;
        this.f58793l = str3;
        this.H = str4;
        this.O = z12;
        fragment.getLifecycle().a(this);
        ImmVideoItemView$setData$$inlined$viewModels$default$1 immVideoItemView$setData$$inlined$viewModels$default$1 = new ImmVideoItemView$setData$$inlined$viewModels$default$1(fragment);
        this.f58784c = Z(FragmentViewModelLazyKt.a(fragment, Reflection.b(PostDetailViewModel.class), new ImmVideoItemView$setData$$inlined$viewModels$default$2(immVideoItemView$setData$$inlined$viewModels$default$1), new ImmVideoItemView$setData$$inlined$viewModels$default$3(immVideoItemView$setData$$inlined$viewModels$default$1, fragment)));
        ImmVideoItemView$setData$$inlined$viewModels$default$4 immVideoItemView$setData$$inlined$viewModels$default$4 = new ImmVideoItemView$setData$$inlined$viewModels$default$4(fragment);
        this.f58785d = a0(FragmentViewModelLazyKt.a(fragment, Reflection.b(ShortTvPlayListViewModel.class), new ImmVideoItemView$setData$$inlined$viewModels$default$5(immVideoItemView$setData$$inlined$viewModels$default$4), new ImmVideoItemView$setData$$inlined$viewModels$default$6(immVideoItemView$setData$$inlined$viewModels$default$4, fragment)));
        ImmVideoItemView$setData$$inlined$viewModels$default$7 immVideoItemView$setData$$inlined$viewModels$default$7 = new ImmVideoItemView$setData$$inlined$viewModels$default$7(fragment);
        this.f58786e = b0(FragmentViewModelLazyKt.a(fragment, Reflection.b(CommentViewModel.class), new ImmVideoItemView$setData$$inlined$viewModels$default$8(immVideoItemView$setData$$inlined$viewModels$default$7), new ImmVideoItemView$setData$$inlined$viewModels$default$9(immVideoItemView$setData$$inlined$viewModels$default$7, fragment)));
        this.f58788g = postSubjectItem;
        p0(postSubjectItem);
        i0(postSubjectItem);
        Stat stat = postSubjectItem.getStat();
        long j12 = 0;
        if (stat == null || (commentCount = stat.getCommentCount()) == null) {
            j11 = 0;
        } else {
            j11 = commentCount.longValue();
        }
        e0(j11);
        Stat stat2 = postSubjectItem.getStat();
        if (!(stat2 == null || (shareCount = stat2.getShareCount()) == null)) {
            j12 = shareCount.longValue();
        }
        l0(j12);
        o0(postSubjectItem);
        f0(postSubjectItem);
        if (z11) {
            ViewGroup.LayoutParams layoutParams = this.f58783b.f63620v.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) layoutParams).bottomMargin = a0.a(16.0f);
            }
        }
        m0();
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
        this.I.set(true);
        long j11 = this.J;
        if (j11 > 0) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f58782a;
            a.C0299a.r(aVar, str, new String[]{"seek OnSeekComplete，nextSeekTo:" + j11}, false, 4, (Object) null);
            com.transsion.player.orplayer.g gVar = this.f58794m;
            if (gVar != null) {
                gVar.seekTo(this.J);
            }
            this.J = 0;
        }
    }

    public final void setPagerLayoutManager(PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(pagerLayoutManager, "pagerLayoutManager");
        this.f58796o = pagerLayoutManager;
    }

    public final void setPlayer(com.transsion.player.orplayer.g gVar, ORPlayerView oRPlayerView) {
        Intrinsics.h(gVar, "orPlayer");
        Intrinsics.h(oRPlayerView, "orPlayerView");
        this.f58794m = gVar;
        this.f58795n = oRPlayerView;
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.v(gVar);
        }
    }

    public final void setPosition(Integer num) {
        this.f58791j = num;
    }

    public final void setVideoUrl(String str) {
        Intrinsics.h(str, "url");
        com.transsion.postdetail.layer.b bVar = this.f58801t;
        if (bVar != null) {
            bVar.A(str);
        }
    }

    public final void showCommentDialog() {
        FragmentManager childFragmentManager;
        Fragment fragment = this.f58789h;
        if (!(fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null)) {
            ImmVideoCommentDialog b11 = ImmVideoCommentDialog.a.b(ImmVideoCommentDialog.f58302m, this.f58788g, this.f58793l, VideoFragment.PAGE_NAME, (String) null, 8, (Object) null);
            this.f58802u = b11;
            if (b11 != null) {
                b11.show(childFragmentManager, "immComment");
            }
        }
        ImmVideoCommentDialog immVideoCommentDialog = this.f58802u;
        if (immVideoCommentDialog != null) {
            immVideoCommentDialog.A0(new f(this));
        }
        com.transsion.postdetail.helper.a.f57755a.e(this.f58788g, VideoFragment.PAGE_NAME, this.H);
    }

    public final void videoStartPrepare(String str) {
        com.transsion.postdetail.layer.b bVar;
        this.H = str;
        if (!(str == null || (bVar = this.f58801t) == null)) {
            bVar.t(str);
        }
        com.transsion.postdetail.layer.b bVar2 = this.f58801t;
        if (bVar2 != null) {
            bVar2.g();
        }
        com.transsion.postdetail.layer.b bVar3 = this.f58801t;
        if (bVar3 != null) {
            bVar3.a(0, 0);
        }
        com.transsion.postdetail.layer.b bVar4 = this.f58801t;
        if (bVar4 != null) {
            bVar4.w(this.f58791j);
        }
    }

    /* compiled from: source */
    public static final class d implements f.a {

        /* renamed from: a  reason: collision with root package name */
        private int f58811a;

        /* renamed from: b  reason: collision with root package name */
        private int f58812b;

        /* renamed from: c  reason: collision with root package name */
        private int f58813c;

        /* renamed from: d  reason: collision with root package name */
        private String f58814d = "";

        /* renamed from: e  reason: collision with root package name */
        private int f58815e = a0.a(1.5f);

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ImmVideoItemView f58816f;

        d(ImmVideoItemView immVideoItemView) {
            this.f58816f = immVideoItemView;
        }

        public void b(float f11, float f12) {
            int i11 = 0;
            if (!this.f58816f.f58804w) {
                PagerLayoutManager access$getPagerLayoutManager$p = this.f58816f.f58796o;
                if (access$getPagerLayoutManager$p != null) {
                    access$getPagerLayoutManager$p.W(false);
                }
                this.f58811a = this.f58816f.f58783b.f63619u.getProgress();
                this.f58816f.setContentVisibility(false);
                AppCompatTextView appCompatTextView = this.f58816f.f58783b.D;
                Intrinsics.g(appCompatTextView, "tvProgressDes");
                jg.c.k(appCompatTextView);
                AppCompatSeekBar appCompatSeekBar = this.f58816f.f58783b.f63621w;
                Intrinsics.g(appCompatSeekBar, "seekBar");
                jg.c.k(appCompatSeekBar);
                ProgressBar progressBar = this.f58816f.f58783b.f63619u;
                Intrinsics.g(progressBar, "progressBar");
                jg.c.g(progressBar);
                this.f58813c = this.f58816f.f58783b.f63619u.getWidth();
                int max = this.f58816f.f58783b.f63619u.getMax();
                this.f58812b = max;
                this.f58814d = n.c(max);
            }
            this.f58816f.f58804w = true;
            float f13 = f12 - f11;
            int i12 = this.f58812b;
            int i13 = (int) (((float) this.f58811a) + ((f13 * ((float) i12)) / ((float) this.f58813c)));
            if (i13 >= 0) {
                if (i13 > i12) {
                    i11 = i12;
                } else {
                    i11 = i13;
                }
            }
            AppCompatTextView appCompatTextView2 = this.f58816f.f58783b.D;
            String c11 = n.c(i11);
            String str = this.f58814d;
            appCompatTextView2.setText(c11 + " / " + str);
            this.f58816f.f58783b.f63619u.setProgress(i11);
            this.f58816f.f58783b.f63621w.setProgress(i11);
        }

        public void e() {
            com.transsion.player.orplayer.g access$getOrPlayer$p;
            PagerLayoutManager access$getPagerLayoutManager$p = this.f58816f.f58796o;
            if (access$getPagerLayoutManager$p != null) {
                access$getPagerLayoutManager$p.W(true);
            }
            if (this.f58816f.f58804w) {
                this.f58816f.f58804w = false;
                this.f58816f.setContentVisibility(true);
                AppCompatTextView appCompatTextView = this.f58816f.f58783b.D;
                Intrinsics.g(appCompatTextView, "tvProgressDes");
                jg.c.g(appCompatTextView);
                AppCompatSeekBar appCompatSeekBar = this.f58816f.f58783b.f63621w;
                Intrinsics.g(appCompatSeekBar, "seekBar");
                jg.c.g(appCompatSeekBar);
                ProgressBar progressBar = this.f58816f.f58783b.f63619u;
                Intrinsics.g(progressBar, "progressBar");
                jg.c.k(progressBar);
                long progress = (long) this.f58816f.f58783b.f63619u.getProgress();
                ImmVideoItemView immVideoItemView = this.f58816f;
                if (immVideoItemView.I.compareAndSet(true, false)) {
                    com.transsion.player.orplayer.g access$getOrPlayer$p2 = this.f58816f.f58794m;
                    if (access$getOrPlayer$p2 != null) {
                        access$getOrPlayer$p2.seekTo(progress);
                    }
                    progress = 0;
                }
                immVideoItemView.J = progress;
                com.transsion.player.orplayer.g access$getOrPlayer$p3 = this.f58816f.f58794m;
                if (access$getOrPlayer$p3 != null && !access$getOrPlayer$p3.isPlaying() && (access$getOrPlayer$p = this.f58816f.f58794m) != null) {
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
    public ImmVideoItemView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ImmVideoItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
