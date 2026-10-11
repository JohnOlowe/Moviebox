package com.transsion.player.longvideo.ui;

import ak.o;
import ak.p;
import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Html;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.cloud.config.utils.XLogUtil;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import com.google.common.collect.ImmutableList;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.strategy.b;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.base.report.athena.ClickType;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.helper.ScreenRotationHelper;
import com.transsion.baselib.report.l;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.MemberSource;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.player.longvideo.R$array;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$string;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import com.transsion.player.longvideo.helper.u;
import com.transsion.player.longvideo.helper.w;
import com.transsion.player.longvideo.helper.x;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.VideoContentInterceptView;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.member.ResolutionMemberManager;
import com.transsion.player.longvideo.member.q;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog;
import com.transsion.player.longvideo.ui.dialog.LongVodTvProDialog;
import com.transsion.player.longvideo.ui.dialog.PlayerSettingDialog;
import com.transsion.player.longvideo.view.LongVodTvProPanelView;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.player.ui.longvideo.ORLongVodPlayerView;
import com.transsion.player.ui.longvideo.a;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.postdetail.layer.local.j1;
import com.transsion.postdetail.layer.local.q1;
import com.transsion.postdetail.ui.view.ImmScaleView;
import com.transsion.postdetail.ui.view.ImmSpeedView;
import com.transsion.push.api.IPushProvider;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.videofloat.bean.FloatActionType;
import ej.f;
import fo.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ko.f0;
import ko.l0;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import lg.a;
import nh.n;
import okhttp3.internal.http2.Settings;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000¦\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0006\u0004\u0004\u0004\u0018\u0000 \u00042\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002©\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJS\u0010'\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010\u0016J\u0019\u0010-\u001a\u00020\u00142\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J!\u00102\u001a\u00020\u00142\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0014H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0014H\u0016¢\u0006\u0004\b6\u00105J\u0017\u00108\u001a\u00020\u00142\u0006\u00107\u001a\u00020/H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00142\u0006\u0010:\u001a\u00020/H\u0016¢\u0006\u0004\b;\u00109J\u000f\u0010<\u001a\u00020/H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0014H\u0016¢\u0006\u0004\b>\u00105J-\u0010B\u001a\u00020\u00142\b\u0010?\u001a\u0004\u0018\u00010\u00122\b\u0010@\u001a\u0004\u0018\u00010\u00122\b\u0010A\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\u00020\u00142\u0006\u0010D\u001a\u00020/¢\u0006\u0004\bE\u00109J2\u0010K\u001a\u00020\u00142#\u0010J\u001a\u001f\u0012\u0013\u0012\u00110#¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\u0014\u0018\u00010F¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u00142\u0006\u0010M\u001a\u00020/H\u0016¢\u0006\u0004\bN\u00109J\u0017\u0010P\u001a\u00020\u00142\u0006\u0010J\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020\u00142\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\u00020\u00142\u0006\u0010V\u001a\u00020/¢\u0006\u0004\bW\u00109J\u000f\u0010X\u001a\u00020\u0014H\u0016¢\u0006\u0004\bX\u00105J\u000f\u0010Y\u001a\u00020\u0014H\u0016¢\u0006\u0004\bY\u00105J\u000f\u0010Z\u001a\u00020\u0014H\u0016¢\u0006\u0004\bZ\u00105J\u000f\u0010[\u001a\u00020\u0014H\u0016¢\u0006\u0004\b[\u00105J\u000f\u0010\\\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\\\u00105J\u000f\u0010]\u001a\u00020\u0014H\u0016¢\u0006\u0004\b]\u00105J\u000f\u0010^\u001a\u00020\u0014H\u0014¢\u0006\u0004\b^\u00105J\u000f\u0010_\u001a\u00020\u0014H\u0014¢\u0006\u0004\b_\u00105J\u000f\u0010`\u001a\u00020\u0014H\u0016¢\u0006\u0004\b`\u00105J\u000f\u0010a\u001a\u00020\u0014H\u0016¢\u0006\u0004\ba\u00105J\u000f\u0010b\u001a\u00020/H\u0016¢\u0006\u0004\bb\u0010=J\u000f\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0014H\u0016¢\u0006\u0004\bf\u00105J\u000f\u0010g\u001a\u00020\u0014H\u0016¢\u0006\u0004\bg\u00105J\u0017\u0010i\u001a\u00020\u00142\u0006\u0010h\u001a\u00020/H\u0016¢\u0006\u0004\bi\u00109J\u0017\u0010l\u001a\u00020\u00142\u0006\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bl\u0010mJ\u0011\u0010o\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0004\bo\u0010pJ\u0011\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\br\u0010sJ\u0011\u0010u\u001a\u0004\u0018\u00010tH\u0016¢\u0006\u0004\bu\u0010vJ\u0011\u0010w\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\bw\u0010xJ\u0011\u0010z\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\u00142\u0006\u0010|\u001a\u00020/H\u0016¢\u0006\u0004\b}\u00109J\"\u0010\u0001\u001a\u00020\u00142\u0006\u0010~\u001a\u00020n2\u0006\u0010\u001a\u00020qH\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u0001\u00105J\u001c\u0010\u0001\u001a\u00020\u00142\b\u0010\u0001\u001a\u00030\u0001H\u0007¢\u0006\u0006\b\u0001\u0010\u0001J\u000f\u0010\u0001\u001a\u00020\u0014¢\u0006\u0005\b\u0001\u00105J#\u0010\u0001\u001a\u00020\u00142\b\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u0012¢\u0006\u0006\b\u0001\u0010\u0001J\u0012\u0010\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0001\u00105J\u0015\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001c\u0010\u0001\u001a\u00020\u00142\t\b\u0002\u0010\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u0001\u00109J%\u0010\u0001\u001a\u00020\u00142\b\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001c\u0010\u0001\u001a\u00020\u00142\b\u0010\u0001\u001a\u00030\u0001H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0012\u0010\u0001\u001a\u00020\fH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0001\u00105J\u0011\u0010\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0001\u00105J\u0012\u0010\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J0\u0010 \u0001\u001a \u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0001j\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012`\u0001H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0011\u0010¢\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¢\u0001\u00105J\u0011\u0010£\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b£\u0001\u00105J\u0011\u0010¤\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¤\u0001\u00105J\u0011\u0010¥\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¥\u0001\u00105J$\u0010¦\u0001\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001a\u0010©\u0001\u001a\u00020\u00142\u0007\u0010¨\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b©\u0001\u00109J\u0011\u0010ª\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bª\u0001\u00105J\u001c\u0010«\u0001\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010­\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b­\u0001\u00105J\u0011\u0010®\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b®\u0001\u00105J\u0011\u0010¯\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¯\u0001\u00105J\u0011\u0010°\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b°\u0001\u00105J\u0011\u0010±\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b±\u0001\u00105J\u0011\u0010²\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b²\u0001\u00105J\u0011\u0010³\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b³\u0001\u00105J\u001c\u0010¶\u0001\u001a\u00020\u00142\b\u0010µ\u0001\u001a\u00030´\u0001H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0011\u0010¸\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¸\u0001\u00105J%\u0010¼\u0001\u001a\u00020\u00142\u0007\u0010¹\u0001\u001a\u00020/2\b\u0010»\u0001\u001a\u00030º\u0001H\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010¾\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¾\u0001\u00105J\u001a\u0010À\u0001\u001a\u00020\u00142\u0007\u0010¿\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bÀ\u0001\u00109J\u0011\u0010Á\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bÁ\u0001\u00105J\u0011\u0010Â\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bÂ\u0001\u0010=J\u0011\u0010Ã\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bÃ\u0001\u00105J\u0011\u0010Ä\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bÄ\u0001\u00105J\u0011\u0010Å\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bÅ\u0001\u0010=J\u0011\u0010Æ\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bÆ\u0001\u00105J\u0011\u0010Ç\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bÇ\u0001\u00105J#\u0010É\u0001\u001a\u00020\u00142\u0006\u0010S\u001a\u00020R2\u0007\u0010È\u0001\u001a\u00020yH\u0002¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J+\u0010Î\u0001\u001a\u00020\u00142\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u00012\t\b\u0002\u0010Í\u0001\u001a\u00020/H\u0002¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u0011\u0010Ð\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bÐ\u0001\u00105J\u0011\u0010Ñ\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bÑ\u0001\u00105J\u001c\u0010Ó\u0001\u001a\u00020\u00142\b\u0010Ò\u0001\u001a\u00030\u0001H\u0002¢\u0006\u0006\bÓ\u0001\u0010\u0001J\u001c\u0010Ô\u0001\u001a\u00020\u00142\b\u0010Ò\u0001\u001a\u00030\u0001H\u0002¢\u0006\u0006\bÔ\u0001\u0010\u0001J\u0011\u0010Õ\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bÕ\u0001\u0010=J+\u0010Ö\u0001\u001a\u00020\u00142\f\b\u0002\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u00012\t\b\u0002\u0010Í\u0001\u001a\u00020/H\u0002¢\u0006\u0006\bÖ\u0001\u0010Ï\u0001J$\u0010Ø\u0001\u001a\u00020\u00142\u0007\u0010×\u0001\u001a\u00020/2\b\b\u0002\u0010|\u001a\u00020/H\u0002¢\u0006\u0005\bØ\u0001\u00103J\u0015\u0010Ú\u0001\u001a\u0005\u0018\u00010Ù\u0001H\u0002¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u0015\u0010Ý\u0001\u001a\u0005\u0018\u00010Ü\u0001H\u0002¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0011\u0010ß\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bß\u0001\u00105J\u0011\u0010à\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bà\u0001\u00105J\"\u0010â\u0001\u001a\u00020\u00142\u0006\u0010|\u001a\u00020/2\u0007\u0010á\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bâ\u0001\u00103J\u001c\u0010ã\u0001\u001a\u00020\u00142\t\b\u0002\u0010á\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bã\u0001\u00109J\u001b\u0010ä\u0001\u001a\u00020\u00142\b\b\u0002\u0010|\u001a\u00020/H\u0002¢\u0006\u0005\bä\u0001\u00109J$\u0010ç\u0001\u001a\u00020\u00142\u0007\u0010å\u0001\u001a\u00020/2\u0007\u0010æ\u0001\u001a\u00020cH\u0002¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001a\u0010ê\u0001\u001a\u00020\u00142\u0007\u0010é\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bê\u0001\u00109J\u001b\u0010ë\u0001\u001a\u00020\u00142\u0007\u0010æ\u0001\u001a\u00020cH\u0002¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u0011\u0010í\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bí\u0001\u00105J\u001a\u0010ï\u0001\u001a\u00020\u00142\u0007\u0010î\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bï\u0001\u00109J\u0019\u0010ð\u0001\u001a\u00020\u00142\u0006\u0010|\u001a\u00020/H\u0002¢\u0006\u0005\bð\u0001\u00109J\u001a\u0010ò\u0001\u001a\u00020\u00142\u0007\u0010ñ\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\bò\u0001\u0010\u0016J\u0011\u0010ó\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bó\u0001\u00105J\u0011\u0010ô\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bô\u0001\u00105J\u001c\u0010ö\u0001\u001a\u00020\u00142\t\b\u0002\u0010õ\u0001\u001a\u00020/H\u0002¢\u0006\u0005\bö\u0001\u00109J\u0011\u0010÷\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b÷\u0001\u0010=J\u0011\u0010ø\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bø\u0001\u00105J\u0011\u0010ù\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bù\u0001\u00105J\u0019\u0010ú\u0001\u001a\u00020\u00142\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0005\bú\u0001\u0010UJ\u0011\u0010û\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bû\u0001\u00105J\u0011\u0010ü\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bü\u0001\u00105J\u0011\u0010ý\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bý\u0001\u00105J#\u0010þ\u0001\u001a\u00020\u00142\u0006\u0010S\u001a\u00020R2\u0007\u0010È\u0001\u001a\u00020yH\u0002¢\u0006\u0006\bþ\u0001\u0010Ê\u0001J\u0011\u0010ÿ\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\bÿ\u0001\u00105J\u0011\u0010\u0002\u001a\u00020/H\u0002¢\u0006\u0005\b\u0002\u0010=J\u0011\u0010\u0002\u001a\u00020/H\u0002¢\u0006\u0005\b\u0002\u0010=J\u0011\u0010\u0002\u001a\u00020/H\u0002¢\u0006\u0005\b\u0002\u0010=J\u0011\u0010\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0002\u00105J\u0011\u0010\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0002\u00105J\u001b\u0010\u0002\u001a\u00020\u00142\u0007\u0010È\u0001\u001a\u00020yH\u0002¢\u0006\u0006\b\u0002\u0010\u0002J\u0011\u0010\u0002\u001a\u00020/H\u0002¢\u0006\u0005\b\u0002\u0010=J\u0011\u0010\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0002\u00105J\u0011\u0010\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0002\u00105J\u001e\u0010\u0002\u001a\u0005\u0018\u00010\u00022\u0007\u0010È\u0001\u001a\u00020yH\u0002¢\u0006\u0006\b\u0002\u0010\u0002J\u001e\u0010\u0002\u001a\u0005\u0018\u00010\u00022\u0007\u0010È\u0001\u001a\u00020yH\u0002¢\u0006\u0006\b\u0002\u0010\u0002J$\u0010\u0002\u001a\u00030\u00022\u0007\u0010È\u0001\u001a\u00020y2\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0006\b\u0002\u0010\u0002J\u0012\u0010\u0002\u001a\u00020\fH\u0002¢\u0006\u0006\b\u0002\u0010\u0001J\u0011\u0010\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0002\u00105J\u0011\u0010\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0002\u00105J\u0011\u0010\u0002\u001a\u00020/H\u0002¢\u0006\u0005\b\u0002\u0010=J\u001a\u0010\u0002\u001a\u00020\u00142\u0007\u0010\u0002\u001a\u00020/H\u0002¢\u0006\u0005\b\u0002\u00109J\u001a\u0010\u0002\u001a\u00020\u00142\u0007\u0010\u0002\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0002\u0010\u0016J!\u0010\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0002H\u0002¢\u0006\u0006\b\u0002\u0010\u0002J\u0011\u0010\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0002\u00105J%\u0010¢\u0002\u001a\u00020\u00142\b\u0010 \u0002\u001a\u00030\u00022\u0007\u0010¡\u0002\u001a\u00020\u0012H\u0002¢\u0006\u0006\b¢\u0002\u0010£\u0002J\u0011\u0010¤\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¤\u0002\u00105J\u0011\u0010¥\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¥\u0002\u00105J\u0011\u0010¦\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¦\u0002\u00105J\u0011\u0010§\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0005\b§\u0002\u00105R\u0018\u0010«\u0002\u001a\u00030¨\u00028\u0002X\u0004¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R \u0010¯\u0002\u001a\u00020\f8BX\u0002¢\u0006\u0010\n\u0006\b¬\u0002\u0010­\u0002\u001a\u0006\b®\u0002\u0010\u0001R\u0017\u0010²\u0002\u001a\u00020\f8\u0002X\u0004¢\u0006\b\n\u0006\b°\u0002\u0010±\u0002R\u0017\u0010´\u0002\u001a\u00020\f8\u0002X\u0004¢\u0006\b\n\u0006\b³\u0002\u0010±\u0002R\u0018\u0010·\u0002\u001a\u00030µ\u00028\u0002X\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010¶\u0002R\u001b\u0010º\u0002\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0002\u0010¹\u0002R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R\u001b\u0010¿\u0002\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u0018\u0010&\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÀ\u0002\u0010Á\u0002R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÂ\u0002\u0010¾\u0002R\u0019\u0010Å\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0002\u0010Ä\u0002R\u0019\u0010Ç\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÆ\u0002\u0010Ä\u0002R\u0019\u0010É\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÈ\u0002\u0010Ä\u0002R\u001a\u0010»\u0001\u001a\u00030º\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010Ë\u0002R\u001a\u0010Í\u0002\u001a\u00030º\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÌ\u0002\u0010Ë\u0002R\u0019\u0010Ï\u0002\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010±\u0002R\u0019\u0010Ñ\u0002\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010±\u0002R\u0019\u0010Ô\u0002\u001a\u00020c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÒ\u0002\u0010Ó\u0002R\u0019\u0010Ö\u0002\u001a\u00020c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÕ\u0002\u0010Ó\u0002R\u0019\u0010Ø\u0002\u001a\u00020c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b×\u0002\u0010Ó\u0002R\u001b\u0010Ú\u0002\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010¾\u0002R\u0019\u0010Ü\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010Ä\u0002R\u0019\u0010Þ\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÝ\u0002\u0010Ä\u0002R\u0019\u0010à\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bß\u0002\u0010Ä\u0002R\u0018\u0010<\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bá\u0002\u0010Ä\u0002R\u0019\u0010ã\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bâ\u0002\u0010Ä\u0002R\u0019\u0010å\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bä\u0002\u0010Ä\u0002R\u0019\u0010ç\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bæ\u0002\u0010Ä\u0002R\u0019\u0010é\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bè\u0002\u0010Ä\u0002R\u0019\u0010ë\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bê\u0002\u0010Ä\u0002R\u0019\u0010í\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bì\u0002\u0010Ä\u0002R\u0019\u0010ï\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bî\u0002\u0010Ä\u0002R\u0019\u0010ñ\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bð\u0002\u0010Ä\u0002R\u0019\u0010ó\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bò\u0002\u0010Ä\u0002R\u0019\u0010ô\u0002\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b±\u0002\u0010Ä\u0002R\u001a\u0010)\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÓ\u0002\u0010¾\u0002R\u001b\u0010÷\u0002\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bõ\u0002\u0010ö\u0002R\u001b\u0010ú\u0002\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bø\u0002\u0010ù\u0002R\u001c\u0010þ\u0002\u001a\u0005\u0018\u00010û\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bü\u0002\u0010ý\u0002R\u001c\u0010\u0003\u001a\u0005\u0018\u00010û\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÿ\u0002\u0010ý\u0002R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0003R\u001a\u0010\u0003\u001a\u00030\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0003R\u001c\u0010\u0003\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0003R\u001c\u0010\u0003\u001a\u0005\u0018\u00010Ü\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0003R\u001c\u0010\u0003\u001a\u0005\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0003R\u001c\u0010\u0003\u001a\u0005\u0018\u00010û\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010ý\u0002R\u001b\u0010\u0003\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010ù\u0002R\u001b\u0010\u0003\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0003R\u001c\u0010\u0003\u001a\u0005\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0003R!\u0010 \u0003\u001a\u00030\u00038BX\u0002¢\u0006\u0010\n\u0006\b\u0003\u0010­\u0002\u001a\u0006\b\u0003\u0010\u0003R!\u0010¤\u0003\u001a\u00030¡\u00038BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010­\u0002\u001a\u0006\b¢\u0003\u0010£\u0003R\u001b\u0010§\u0003\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0003\u0010¦\u0003R\u001c\u0010ª\u0003\u001a\u0005\u0018\u00010¨\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010©\u0003R\u001c\u0010­\u0003\u001a\u0005\u0018\u00010«\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010¬\u0003R\u0018\u0010°\u0003\u001a\u00030®\u00038\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010¯\u0003R\u001c\u0010´\u0003\u001a\u0005\u0018\u00010±\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0003\u0010³\u0003R\u001c\u0010·\u0003\u001a\u0005\u0018\u00010µ\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010¶\u0003R\u001c\u0010»\u0003\u001a\u0005\u0018\u00010¸\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¹\u0003\u0010º\u0003R\u0019\u0010¼\u0003\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010Ä\u0002R\u0019\u0010½\u0003\u001a\u00020j8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010î\u0002R!\u0010Á\u0003\u001a\u00030¾\u00038BX\u0002¢\u0006\u0010\n\u0006\bØ\u0001\u0010­\u0002\u001a\u0006\b¿\u0003\u0010À\u0003R!\u0010Æ\u0003\u001a\u00030Â\u00038BX\u0002¢\u0006\u0010\n\u0006\bÃ\u0003\u0010­\u0002\u001a\u0006\bÄ\u0003\u0010Å\u0003R\u001c\u0010É\u0003\u001a\u0005\u0018\u00010Ç\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010È\u0003R\u001c\u0010Ì\u0003\u001a\u0005\u0018\u00010Ê\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ë\u0003R\u0019\u0010Í\u0003\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ä\u0002R!\u0010Ð\u0003\u001a\n\u0012\u0005\u0012\u00030\u00010Î\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ï\u0003R\u0019\u0010Ñ\u0003\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ä\u0002R\u0018\u0010Ò\u0003\u001a\u00030\u00038\u0002X\u0004¢\u0006\b\n\u0006\bß\u0001\u0010\u0003R\u001c\u0010Õ\u0003\u001a\u0005\u0018\u00010Ó\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010Ô\u0003R\u001f\u0010×\u0003\u001a\u00020c8BX\u0002¢\u0006\u000f\n\u0006\bÂ\u0001\u0010­\u0002\u001a\u0005\bÖ\u0003\u0010eR\u001f\u0010Ú\u0003\u001a\u00020/8BX\u0002¢\u0006\u000f\n\u0006\bØ\u0003\u0010­\u0002\u001a\u0005\bÙ\u0003\u0010=R\u0018\u0010Ý\u0003\u001a\u00030Û\u00038\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010Ü\u0003R6\u0010ß\u0003\u001a\u001f\u0012\u0013\u0012\u00110#¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\u0014\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bí\u0001\u0010Þ\u0003R\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010Ï\u0003R\u0019\u0010à\u0003\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Ä\u0002R\u0019\u0010á\u0003\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010Ä\u0002R\u0019\u0010â\u0003\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b®\u0001\u0010Ä\u0002R\u001b\u0010ä\u0003\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010ã\u0003R\u001c\u0010ç\u0003\u001a\u0005\u0018\u00010å\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010æ\u0003R\u0019\u0010é\u0003\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bè\u0003\u0010Ä\u0002R\u001b\u0010ë\u0003\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bê\u0003\u0010\u0003R\u001c\u0010ï\u0003\u001a\u0005\u0018\u00010ì\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bí\u0003\u0010î\u0003R\u001c\u0010ó\u0003\u001a\u0005\u0018\u00010ð\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bñ\u0003\u0010ò\u0003R\u001e\u0010÷\u0003\u001a\t\u0012\u0004\u0012\u00020\u00120ô\u00038\u0002X\u0004¢\u0006\b\n\u0006\bõ\u0003\u0010ö\u0003R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bø\u0003\u0010\u0003R!\u0010ý\u0003\u001a\u00030ù\u00038BX\u0002¢\u0006\u0010\n\u0006\bú\u0003\u0010­\u0002\u001a\u0006\bû\u0003\u0010ü\u0003R\u0019\u0010ÿ\u0003\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bþ\u0003\u0010Ä\u0002R\u0018\u0010\u0004\u001a\u00030\u00048\u0002X\u0004¢\u0006\b\n\u0006\b\u0004\u0010\u0004R\u0018\u0010\u0004\u001a\u00030\u00048\u0002X\u0004¢\u0006\b\n\u0006\b\u0004\u0010\u0004R\u0019\u0010\u0004\u001a\u00020c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0004\u0010Ó\u0002R\u0018\u0010\u0004\u001a\u00030\u00048\u0002X\u0004¢\u0006\b\n\u0006\b\u0004\u0010\u0004R\u0018\u0010\u0004\u001a\u00030\u00048\u0002X\u0004¢\u0006\b\n\u0006\b\u0004\u0010\u0004R\u0018\u0010\u0004\u001a\u00030\u00048\u0002X\u0004¢\u0006\b\n\u0006\b\u0004\u0010\u0004R\u0019\u0010\u0004\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0004\u0010Ä\u0002R#\u0010\u0004\u001a\u0005\u0018\u00010\u00048BX\u0002¢\u0006\u0010\n\u0006\b\u0004\u0010­\u0002\u001a\u0006\b\u0004\u0010\u0004¨\u0006\u0004"}, d2 = {"Lcom/transsion/player/longvideo/ui/LongVodPlayerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lfo/a;", "Lcom/transsion/baselib/report/l$a;", "Lcom/transsion/ad/strategy/b$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "getPlaybackInterceptionManager", "()Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "", "genre", "", "initAdHelper", "(Ljava/lang/String;)V", "Landroid/widget/FrameLayout;", "flPortraitPremium", "setPortraitPremiumView", "(Landroid/widget/FrameLayout;)V", "pageName", "Lcom/transsion/player/longvideo/constants/LongVodPageType;", "pageType", "tag", "fullscreenContainer", "Landroid/view/ViewGroup;", "subtitleSyncView", "", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "dubs", "Lcom/transsion/player/longvideo/constants/LongVodContentType;", "contentType", "init", "(Ljava/lang/String;Lcom/transsion/player/longvideo/constants/LongVodPageType;Ljava/lang/String;Landroid/widget/FrameLayout;Landroid/view/ViewGroup;Ljava/util/List;Lcom/transsion/player/longvideo/constants/LongVodContentType;)V", "fragmentId", "setFragmentId", "Lcom/transsion/ad/monopoly/model/AdPlans;", "adPlan", "onAdClick", "(Lcom/transsion/ad/monopoly/model/AdPlans;)V", "", "needFinish", "showBackAd", "backClick", "(ZZ)V", "replay", "()V", "showReplay", "fastHide", "hideBottomController", "(Z)V", "isInPipMode", "onPipModeChanged", "isPressedPause", "()Z", "ugcAutoPause2PlayVideo", "parentVideoId", "trackId", "previousTrackId", "updateReportId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "visible", "setFeedBackVisible", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "info", "callback", "setAudioSelectCallback", "(Lkotlin/jvm/functions/Function1;)V", "isBackground", "onBackgroundStatusChange", "Lfo/a$b;", "setCallback", "(Lfo/a$b;)V", "Lgo/a;", "bean", "setDataSource", "(Lgo/a;)V", "from", "setMusicLikedFragment", "onViewResume", "onViewPause", "onHandlePause", "onHandlePlay", "onSaveHistory", "release", "onAttachedToWindow", "onDetachedFromWindow", "onPageDestroy", "reset", "onBackPressed", "", "currentPosition", "()J", "showNoNetError", "removeNoNetError", "hasNext", "hasNextEpisode", "", "speed", "setSpeed", "(F)V", "Lcom/transsion/player/orplayer/g;", "getPlayer", "()Lcom/transsion/player/orplayer/g;", "Lcom/transsion/player/ui/ORPlayerView;", "getPlayerView", "()Lcom/transsion/player/ui/ORPlayerView;", "Lcom/avery/subtitle/widget/SimpleSubtitleView;", "getSubtitleView", "()Lcom/avery/subtitle/widget/SimpleSubtitleView;", "getSubtitleViewGroup", "()Landroid/view/ViewGroup;", "Lgo/c;", "getPlayingStream", "()Lgo/c;", "show", "setFloatIsShow", "orPlayer", "playerView", "floatBack2ExitPage", "(Lcom/transsion/player/orplayer/g;Lcom/transsion/player/ui/ORPlayerView;)V", "exitFullScreen", "Lgo/b;", "config", "onResolutionTipFailedFromDialog", "(Lgo/b;)V", "onResolutionTipFailedFromMemberTipView", "sceneId", "showResolutionIntercept", "(Lgo/b;Ljava/lang/String;)V", "getClassTag", "()Ljava/lang/String;", "h0", "Landroidx/fragment/app/FragmentActivity;", "X1", "()Landroidx/fragment/app/FragmentActivity;", "forceAttach", "u2", "activity", "container", "b0", "(Landroidx/fragment/app/FragmentActivity;Landroid/widget/FrameLayout;)V", "s2", "(Landroidx/fragment/app/FragmentActivity;)V", "getTvProDialogMaxHeight", "()I", "y0", "f0", "getTvProModuleName", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getTvProReportMap", "()Ljava/util/HashMap;", "R1", "Q1", "A0", "d1", "W0", "(Ljava/lang/String;Lgo/a;)V", "videoPlaying", "B2", "C0", "a1", "(Landroid/view/ViewGroup;)V", "D2", "B0", "D0", "x1", "r1", "k0", "X0", "Lcom/tn/lib/view/SecondariesSeekBar;", "seekBarView", "Y0", "(Lcom/tn/lib/view/SecondariesSeekBar;)V", "n0", "fullScreen", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "curUiType", "a2", "(ZLcom/transsion/player/longvideo/ui/LongVodUiType;)V", "L1", "keepScreenOn", "o1", "t1", "u0", "y2", "z0", "m1", "r0", "Z0", "playStream", "V0", "(Lgo/a;Lgo/c;)V", "Landroid/view/MotionEvent;", "e", "isDoubleClick", "H2", "(Landroid/view/MotionEvent;Z)V", "z1", "U1", "selectedBean", "u1", "y1", "i1", "t0", "forward", "l0", "Lcom/transsion/player/longvideo/helper/i;", "getLocalVideoLandForwardViewControl", "()Lcom/transsion/player/longvideo/helper/i;", "Lcom/transsion/postdetail/layer/local/q1;", "getLocalVideoMiddleForwardViewControl", "()Lcom/transsion/postdetail/layer/local/q1;", "s0", "J2", "autoHide", "e0", "f2", "o2", "isSeek", "progress", "C2", "(ZJ)V", "vis", "q1", "E2", "(J)V", "x0", "playing", "setPauseViewStatus", "w2", "content", "r2", "c1", "M1", "isNoNet", "i2", "j1", "K1", "I1", "F2", "d2", "G1", "A2", "P1", "c2", "n1", "k1", "l1", "h2", "w0", "setPlayerDataSourceAdPrepare", "(Lgo/c;)V", "n2", "F1", "S1", "Lcom/transsion/player/mediasession/MediaItem;", "p0", "(Lgo/c;)Lcom/transsion/player/mediasession/MediaItem;", "Landroid/app/PendingIntent;", "q0", "(Lgo/c;)Landroid/app/PendingIntent;", "Landroid/content/Intent;", "o0", "(Lgo/c;Ljava/lang/String;)Landroid/content/Intent;", "getPendingIntentFlag", "Y1", "T1", "h1", "isPortrait", "d0", "type", "O1", "", "getReportNextMap", "()Ljava/util/Map;", "N1", "Lcom/transsion/player/enum/ScaleMode;", "scaleMode", "scaleModeName", "K2", "(Lcom/transsion/player/enum/ScaleMode;Ljava/lang/String;)V", "J1", "H1", "j0", "e2", "Lho/j;", "a", "Lho/j;", "viewBinding", "b", "Lkotlin/Lazy;", "getResolutionPanelTargetWidth", "resolutionPanelTargetWidth", "c", "I", "screenWidth", "d", "screenHeight", "Lcom/transsion/player/ui/longvideo/a;", "Lcom/transsion/player/ui/longvideo/a;", "playerControl", "f", "Landroid/view/ViewGroup;", "playerViewParent", "g", "Lcom/transsion/player/longvideo/constants/LongVodPageType;", "h", "Ljava/lang/String;", "playerTag", "i", "Lcom/transsion/player/longvideo/constants/LongVodContentType;", "j", "k", "Z", "isFloatPlaying", "l", "isUGCPlay", "m", "isUGCPauseShowing", "n", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "o", "curUiRotation", "p", "videoHeight", "q", "videoWidth", "r", "J", "totalDuration", "s", "playProgress", "t", "pressSeekProgress", "u", "subSelectId", "v", "showToolbarAlways", "w", "isShowLoading", "x", "isSeeking", "y", "z", "formUserSeek", "A", "isReload", "B", "isMobilePaused", "C", "isPageResumed", "D", "isHasNext", "E", "isMultipleResChangeResolution", "F", "isNewPlayer", "G", "isFloatShow", "H", "isMultiplePlayer", "isPrepared", "K", "Lgo/a;", "curBean", "L", "Lgo/c;", "curPlayStream", "Landroid/view/View;", "M", "Landroid/view/View;", "errorLayout", "N", "replayLayout", "O", "Landroid/widget/FrameLayout;", "Landroid/os/Handler;", "P", "Landroid/os/Handler;", "handler", "Q", "Lcom/transsion/player/longvideo/helper/i;", "localVideoLandForwardViewControl", "R", "Lcom/transsion/postdetail/layer/local/q1;", "localVideoMiddleForwardViewControl", "Lcom/transsion/postdetail/layer/local/j1;", "S", "Lcom/transsion/postdetail/layer/local/j1;", "localToastControl", "T", "toastLayout", "U", "playingStream", "V", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "Lcom/transsion/postdetail/layer/local/c0;", "W", "Lcom/transsion/postdetail/layer/local/c0;", "videoDot", "Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "a0", "getVideoDetailPlayDao", "()Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "videoDetailPlayDao", "Lcom/transsion/baselib/db/video/UGCVideoDetailPlayDao;", "getUgcVideoDetailPlayDao", "()Lcom/transsion/baselib/db/video/UGCVideoDetailPlayDao;", "ugcVideoDetailPlayDao", "c0", "Lfo/a$b;", "playerCallback", "Lcom/transsion/player/longvideo/helper/LongVodSubtitleHelper;", "Lcom/transsion/player/longvideo/helper/LongVodSubtitleHelper;", "subtitleHelper", "Lcom/transsion/player/longvideo/helper/j;", "Lcom/transsion/player/longvideo/helper/j;", "spaceHelper", "Lcom/transsion/player/longvideo/helper/w;", "Lcom/transsion/player/longvideo/helper/w;", "resolutionHelper", "Lcom/transsion/player/longvideo/helper/g;", "g0", "Lcom/transsion/player/longvideo/helper/g;", "gameResHelper", "Lcom/transsion/player/longvideo/helper/u;", "Lcom/transsion/player/longvideo/helper/u;", "mobileDataHelper", "Lcom/transsion/player/longvideo/helper/c;", "i0", "Lcom/transsion/player/longvideo/helper/c;", "adHelper", "isCompletionBlock", "resumeSpeed", "Lcom/transsion/player/longvideo/ui/dialog/a;", "getConfigViewModel", "()Lcom/transsion/player/longvideo/ui/dialog/a;", "configViewModel", "Lcom/transsion/postdetail/ui/dialog/o;", "m0", "getSpeedViewModel", "()Lcom/transsion/postdetail/ui/dialog/o;", "speedViewModel", "Lmo/d;", "Lmo/d;", "dashVideoTracksGroup", "Lmo/b;", "Lmo/b;", "curVideoFormat", "isFirstSetTracks", "", "Ljava/util/List;", "resolutionList", "hideFloat", "playTimeoutHandler", "Lao/e;", "Lao/e;", "curTimeoutMediaSource", "getPlayTimeoutStream", "playTimeoutStream", "v0", "getPkStyle", "pkStyle", "Lkotlinx/coroutines/n0;", "Lkotlinx/coroutines/n0;", "coroutineScopeIO", "Lkotlin/jvm/functions/Function1;", "audioSelectCallback", "isAdShowing", "isRewardUnlock", "isRewardInterceptShowing", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "playbackInterceptionManager", "Lcom/transsion/player/longvideo/intercept/c;", "Lcom/transsion/player/longvideo/intercept/c;", "playbackBack", "E0", "isTvProPanelShowing", "F0", "tvProPanelContainer", "Lcom/transsion/player/longvideo/view/LongVodTvProPanelView;", "G0", "Lcom/transsion/player/longvideo/view/LongVodTvProPanelView;", "tvProPanelView", "Lcom/transsion/player/longvideo/ui/dialog/LongVodTvProDialog;", "H0", "Lcom/transsion/player/longvideo/ui/dialog/LongVodTvProDialog;", "tvProDialog", "", "I0", "Ljava/util/Set;", "tvProExposureModules", "J0", "Lcom/transsion/baselib/helper/ScreenRotationHelper;", "K0", "getScreenHelper", "()Lcom/transsion/baselib/helper/ScreenRotationHelper;", "screenHelper", "L0", "isPreparedInterceptPlay", "com/transsion/player/longvideo/ui/LongVodPlayerView$c", "M0", "Lcom/transsion/player/longvideo/ui/LongVodPlayerView$c;", "bandwidthRedundancyListener", "com/transsion/player/longvideo/ui/LongVodPlayerView$k", "N0", "Lcom/transsion/player/longvideo/ui/LongVodPlayerView$k;", "playerListener", "O0", "pressTime", "Ljava/lang/Runnable;", "P0", "Ljava/lang/Runnable;", "runnable", "com/transsion/player/longvideo/ui/LongVodPlayerView$h", "Q0", "Lcom/transsion/player/longvideo/ui/LongVodPlayerView$h;", "netListener", "R0", "playTimeoutRunnable", "S0", "isMusicLikedFragment", "Lcom/transsion/postdetail/util/o;", "T0", "getOrientationEventListener", "()Lcom/transsion/postdetail/util/o;", "orientationEventListener", "Companion", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LongVodPlayerView extends ConstraintLayout implements fo.a, l.a, b.a {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String PK_NEW_PLAYER_UI_KEY = "pk_player_ui_key";
    public static final String TAG = "LongVodPlayerView";
    private boolean A;
    /* access modifiers changed from: private */
    public boolean A0;
    /* access modifiers changed from: private */
    public boolean B;
    /* access modifiers changed from: private */
    public boolean B0;
    /* access modifiers changed from: private */
    public boolean C;
    /* access modifiers changed from: private */
    public PlaybackInterceptionManager C0;
    private boolean D;
    private com.transsion.player.longvideo.intercept.c D0;
    /* access modifiers changed from: private */
    public boolean E;
    private boolean E0;
    /* access modifiers changed from: private */
    public boolean F;
    private FrameLayout F0;
    private boolean G;
    private LongVodTvProPanelView G0;
    private boolean H;
    private LongVodTvProDialog H0;
    /* access modifiers changed from: private */
    public boolean I;
    private final Set I0;
    private String J;
    private FrameLayout J0;
    /* access modifiers changed from: private */
    public go.a K;
    private final Lazy K0;
    /* access modifiers changed from: private */
    public go.c L;
    /* access modifiers changed from: private */
    public boolean L0;
    private View M;
    /* access modifiers changed from: private */
    public final c M0;
    /* access modifiers changed from: private */
    public View N;
    private final k N0;
    private FrameLayout O;
    private long O0;
    /* access modifiers changed from: private */
    public Handler P;
    /* access modifiers changed from: private */
    public final Runnable P0;
    private com.transsion.player.longvideo.helper.i Q;
    private final h Q0;
    private q1 R;
    /* access modifiers changed from: private */
    public final Runnable R0;
    private j1 S;
    private boolean S0;
    private View T;
    private final Lazy T0;
    private go.c U;
    private ORPlayerView V;
    /* access modifiers changed from: private */
    public c0 W;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final ho.j f57123a;

    /* renamed from: a0  reason: collision with root package name */
    private final Lazy f57124a0;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f57125b;

    /* renamed from: b0  reason: collision with root package name */
    private final Lazy f57126b0;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f57127c;
    /* access modifiers changed from: private */

    /* renamed from: c0  reason: collision with root package name */
    public a.b f57128c0;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final int f57129d;
    /* access modifiers changed from: private */

    /* renamed from: d0  reason: collision with root package name */
    public LongVodSubtitleHelper f57130d0;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final com.transsion.player.ui.longvideo.a f57131e;
    /* access modifiers changed from: private */

    /* renamed from: e0  reason: collision with root package name */
    public com.transsion.player.longvideo.helper.j f57132e0;

    /* renamed from: f  reason: collision with root package name */
    private ViewGroup f57133f;
    /* access modifiers changed from: private */

    /* renamed from: f0  reason: collision with root package name */
    public final w f57134f0;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public LongVodPageType f57135g;

    /* renamed from: g0  reason: collision with root package name */
    private com.transsion.player.longvideo.helper.g f57136g0;

    /* renamed from: h  reason: collision with root package name */
    private String f57137h;
    /* access modifiers changed from: private */

    /* renamed from: h0  reason: collision with root package name */
    public u f57138h0;

    /* renamed from: i  reason: collision with root package name */
    private LongVodContentType f57139i;
    /* access modifiers changed from: private */

    /* renamed from: i0  reason: collision with root package name */
    public com.transsion.player.longvideo.helper.c f57140i0;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f57141j;

    /* renamed from: j0  reason: collision with root package name */
    private boolean f57142j0;

    /* renamed from: k  reason: collision with root package name */
    private boolean f57143k;

    /* renamed from: k0  reason: collision with root package name */
    private float f57144k0;

    /* renamed from: l  reason: collision with root package name */
    private boolean f57145l;

    /* renamed from: l0  reason: collision with root package name */
    private final Lazy f57146l0;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f57147m;

    /* renamed from: m0  reason: collision with root package name */
    private final Lazy f57148m0;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public LongVodUiType f57149n;
    /* access modifiers changed from: private */

    /* renamed from: n0  reason: collision with root package name */
    public mo.d f57150n0;

    /* renamed from: o  reason: collision with root package name */
    private LongVodUiType f57151o;

    /* renamed from: o0  reason: collision with root package name */
    private mo.b f57152o0;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f57153p;
    /* access modifiers changed from: private */

    /* renamed from: p0  reason: collision with root package name */
    public boolean f57154p0;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f57155q;
    /* access modifiers changed from: private */

    /* renamed from: q0  reason: collision with root package name */
    public List f57156q0;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public long f57157r;

    /* renamed from: r0  reason: collision with root package name */
    private boolean f57158r0;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public long f57159s;
    /* access modifiers changed from: private */

    /* renamed from: s0  reason: collision with root package name */
    public final Handler f57160s0;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public long f57161t;

    /* renamed from: t0  reason: collision with root package name */
    private ao.e f57162t0;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public String f57163u;

    /* renamed from: u0  reason: collision with root package name */
    private final Lazy f57164u0;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f57165v;

    /* renamed from: v0  reason: collision with root package name */
    private final Lazy f57166v0;

    /* renamed from: w  reason: collision with root package name */
    private boolean f57167w;

    /* renamed from: w0  reason: collision with root package name */
    private final n0 f57168w0;

    /* renamed from: x  reason: collision with root package name */
    private boolean f57169x;

    /* renamed from: x0  reason: collision with root package name */
    private Function1 f57170x0;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public boolean f57171y;

    /* renamed from: y0  reason: collision with root package name */
    private List f57172y0;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public boolean f57173z;
    /* access modifiers changed from: private */

    /* renamed from: z0  reason: collision with root package name */
    public boolean f57174z0;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f57175a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f57176b;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0032 */
        static {
            /*
                com.transsion.player.longvideo.constants.LongVodPlayerConfigType[] r0 = com.transsion.player.longvideo.constants.LongVodPlayerConfigType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.transsion.player.longvideo.constants.LongVodPlayerConfigType r2 = com.transsion.player.longvideo.constants.LongVodPlayerConfigType.BITRATE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.transsion.player.longvideo.constants.LongVodPlayerConfigType r3 = com.transsion.player.longvideo.constants.LongVodPlayerConfigType.SPEED     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f57175a = r0
                com.transsion.player.longvideo.constants.LongVodContentType[] r0 = com.transsion.player.longvideo.constants.LongVodContentType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.player.longvideo.constants.LongVodContentType r3 = com.transsion.player.longvideo.constants.LongVodContentType.SUBJECT     // Catch:{ NoSuchFieldError -> 0x002a }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                com.transsion.player.longvideo.constants.LongVodContentType r1 = com.transsion.player.longvideo.constants.LongVodContentType.UGC_VIDEO_LOCAL     // Catch:{ NoSuchFieldError -> 0x0032 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0032 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0032 }
            L_0x0032:
                com.transsion.player.longvideo.constants.LongVodContentType r1 = com.transsion.player.longvideo.constants.LongVodContentType.UGC_VIDEO_ONLINE     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                f57176b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.ui.LongVodPlayerView.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c implements com.transsion.player.orplayer.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57177a;

        c(LongVodPlayerView longVodPlayerView) {
            this.f57177a = longVodPlayerView;
        }

        public void a(Double d11, long j11, long j12, Double d12) {
            boolean i11 = l0.f2391a.i();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onBandwidthRedundancyRate LongVodView:isBandwidthRedundancyRateOn:");
            sb2.append(i11);
            if (i11) {
                c0 access$getVideoDot$p = this.f57177a.W;
                if (access$getVideoDot$p != null) {
                    access$getVideoDot$p.h(d11, j11, j12, d12);
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("onBandwidthRedundancyRate LongVodView: redundancyRate:");
                sb3.append(d11);
                sb3.append("，totalDownloadBytesAll : ");
                sb3.append(j11);
                sb3.append("，consumed:");
                sb3.append(j12);
                sb3.append(",poolPercent:");
                sb3.append(d12);
            }
        }
    }

    /* compiled from: source */
    public static final class d implements com.transsion.mbwidget.guide.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57178a;

        d(LongVodPlayerView longVodPlayerView) {
            this.f57178a = longVodPlayerView;
        }

        public void a() {
            a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "DeskWidget，show stop auto pip", false, 4, (Object) null);
            this.f57178a.B2(false);
        }

        public void onDismiss() {
            LongVodPlayerView longVodPlayerView = this.f57178a;
            try {
                Result.Companion companion = Result.Companion;
                if (longVodPlayerView.f57131e.isPlaying()) {
                    a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "DeskWidget，dismiss resume auto pip", false, 4, (Object) null);
                    longVodPlayerView.B2(true);
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    public static final class e implements a.b {

        /* renamed from: a  reason: collision with root package name */
        private long f57179a;

        /* renamed from: b  reason: collision with root package name */
        private float f57180b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f57181c;

        /* renamed from: d  reason: collision with root package name */
        private long f57182d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57183e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f57184f;

        e(LongVodPlayerView longVodPlayerView, boolean z10) {
            this.f57183e = longVodPlayerView;
            this.f57184f = z10;
        }

        public void a() {
            this.f57183e.x1();
        }

        public void b(float f11, float f12) {
            float f13;
            int i11;
            if (!this.f57181c) {
                this.f57182d = this.f57183e.f57123a.f61785h.f61822t.getProgress();
                this.f57183e.f2(false);
            }
            this.f57183e.f57173z = true;
            this.f57181c = true;
            this.f57183e.P.removeCallbacks(this.f57183e.P0);
            if (this.f57184f) {
                f13 = f11 - f12;
            } else {
                f13 = f12 - f11;
            }
            if (this.f57183e.f57149n == LongVodUiType.LAND) {
                i11 = this.f57183e.f57129d;
            } else {
                i11 = this.f57183e.f57127c;
            }
            long access$getTotalDuration$p = (long) (((float) this.f57182d) + ((f13 * ((float) this.f57183e.f57157r)) / ((float) (i11 * 4))));
            if (access$getTotalDuration$p < 0) {
                access$getTotalDuration$p = 0;
            } else if (access$getTotalDuration$p > this.f57183e.f57157r) {
                access$getTotalDuration$p = this.f57183e.f57157r;
            }
            this.f57183e.f57123a.f61785h.f61822t.setProgress(access$getTotalDuration$p);
            this.f57183e.f57123a.f61786i.f61842n.setProgress(access$getTotalDuration$p);
            this.f57180b = (((float) access$getTotalDuration$p) * 1.0f) / ((float) this.f57183e.f57157r);
            long access$getTotalDuration$p2 = (long) (((float) this.f57183e.f57157r) * this.f57180b);
            this.f57179a = access$getTotalDuration$p2;
            this.f57183e.C2(true, access$getTotalDuration$p2);
        }

        public void c() {
            if (this.f57181c) {
                this.f57183e.f57131e.seekTo(this.f57179a);
                if (!this.f57183e.f57131e.isPlaying() && !this.f57183e.j1()) {
                    if (this.f57183e.m1()) {
                        this.f57183e.y2();
                    } else {
                        this.f57183e.f57131e.play();
                    }
                }
                c0 access$getVideoDot$p = this.f57183e.W;
                if (access$getVideoDot$p != null) {
                    access$getVideoDot$p.q();
                }
                this.f57183e.C2(false, 0);
                this.f57183e.hideBottomController(false);
            }
            this.f57183e.f57173z = false;
            this.f57181c = false;
            this.f57183e.k0();
        }

        public void onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            if (!this.f57183e.f57123a.f61785h.f61814l.isSelected()) {
                a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onDoubleTap ", false, 4, (Object) null);
                this.f57183e.H2(motionEvent, true);
            }
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            this.f57183e.r1();
        }
    }

    /* compiled from: source */
    public static final class f implements v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57185a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f57186b;

        f(LongVodPlayerView longVodPlayerView, Ref.LongRef longRef) {
            this.f57185a = longVodPlayerView;
            this.f57186b = longRef;
        }

        public void a(SecondariesSeekBar secondariesSeekBar) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            a.C0299a aVar = lg.a.f27369a;
            long j11 = this.f57186b.element;
            a.C0299a.f(aVar, LongVodPlayerView.TAG, "onStopTrackingTouch targetProgress:" + j11 + " ", false, 4, (Object) null);
            this.f57185a.f57173z = false;
            this.f57185a.f57131e.seekTo(this.f57186b.element);
            if (!this.f57185a.f57131e.isPlaying() && !this.f57185a.j1()) {
                this.f57185a.f57131e.play();
            }
            c0 access$getVideoDot$p = this.f57185a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.q();
            }
            this.f57185a.C2(false, 0);
            this.f57185a.hideBottomController(false);
        }

        public void b(SecondariesSeekBar secondariesSeekBar, long j11, boolean z10) {
            View access$getReplayLayout$p;
            Intrinsics.h(secondariesSeekBar, "seekBar");
            if (z10) {
                View access$getReplayLayout$p2 = this.f57185a.N;
                if (!(access$getReplayLayout$p2 == null || !jg.c.i(access$getReplayLayout$p2) || (access$getReplayLayout$p = this.f57185a.N) == null)) {
                    jg.c.g(access$getReplayLayout$p);
                }
                if (this.f57185a.m1()) {
                    this.f57185a.y2();
                }
                this.f57185a.f57173z = true;
                this.f57185a.P.removeCallbacks(this.f57185a.P0);
                if (this.f57185a.f57157r > 0) {
                    float access$getTotalDuration$p = ((float) j11) / ((float) this.f57185a.f57157r);
                    this.f57186b.element = (long) (((float) this.f57185a.f57157r) * access$getTotalDuration$p);
                }
                this.f57185a.C2(true, this.f57186b.element);
            }
        }

        public void c(SecondariesSeekBar secondariesSeekBar) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onStartTrackingTouch ", false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class g implements x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57187a;

        g(LongVodPlayerView longVodPlayerView) {
            this.f57187a = longVodPlayerView;
        }

        public void b(boolean z10, boolean z11) {
            this.f57187a.e0(z10, z11);
        }

        public void c(String str) {
            Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
            this.f57187a.r2(str);
        }

        public void d(String str, String str2) {
            c0 access$getVideoDot$p = this.f57187a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.t(str, str2);
            }
        }

        public void e(List list) {
            Intrinsics.h(list, "list");
            c0 access$getVideoDot$p = this.f57187a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.r(list);
            }
        }

        public void f(String str) {
            this.f57187a.f57163u = str;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, LongVodPlayerView.TAG, "onSetSelectId, selectId:" + str + " ", false, 4, (Object) null);
        }

        public void g(String str, String str2, int i11) {
            Intrinsics.h(str, "name");
            Intrinsics.h(str2, "lan");
            c0 access$getVideoDot$p = this.f57187a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.s(str, str2, i11);
            }
        }
    }

    /* compiled from: source */
    public static final class h implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57188a;

        h(LongVodPlayerView longVodPlayerView) {
            this.f57188a = longVodPlayerView;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            this.f57188a.K1();
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, LongVodPlayerView.TAG, "onConnected ", false, 4, (Object) null);
            if (!this.f57188a.f57171y && nh.m.f34545a.e() && this.f57188a.C) {
                boolean access$isPrepared$p = this.f57188a.I;
                aVar.c(LongVodPlayerView.TAG, "onConnected, isPrepared:" + access$isPrepared$p + " ", true);
                if (this.f57188a.I) {
                    aVar.c(LongVodPlayerView.TAG, "onConnected play", true);
                    this.f57188a.f57131e.play();
                } else {
                    go.c access$getCurPlayStream$p = this.f57188a.L;
                    if (access$getCurPlayStream$p != null) {
                        LongVodPlayerView longVodPlayerView = this.f57188a;
                        aVar.c(LongVodPlayerView.TAG, "onConnected setPlayerDataSourceAdPrepare", true);
                        longVodPlayerView.setPlayerDataSourceAdPrepare(access$getCurPlayStream$p);
                    }
                }
            }
            LongVodSubtitleHelper access$getSubtitleHelper$p = this.f57188a.f57130d0;
            if (access$getSubtitleHelper$p != null) {
                access$getSubtitleHelper$p.S();
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    public static final class i implements zx.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57189a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ go.b f57190b;

        i(LongVodPlayerView longVodPlayerView, go.b bVar) {
            this.f57189a = longVodPlayerView;
            this.f57190b = bVar;
        }

        public void a(boolean z10) {
            if (z10) {
                this.f57189a.getConfigViewModel().c(this.f57190b);
            }
            this.f57189a.f57131e.play();
            ok.c cVar = ok.c.f62876a;
            String access$getClassTag = this.f57189a.getClassTag();
            cVar.a(access$getClassTag + " --> onResolutionTipFailedFromDialog() --> 继续播放");
        }
    }

    /* compiled from: source */
    public static final class j implements zx.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57191a;

        j(LongVodPlayerView longVodPlayerView) {
            this.f57191a = longVodPlayerView;
        }

        public void a(boolean z10) {
            if (z10) {
                this.f57191a.f57123a.f61785h.f61820r.onShowComplete();
                go.b a11 = q.f57122a.a(this.f57191a.f57156q0);
                if (a11 != null) {
                    this.f57191a.getConfigViewModel().c(a11);
                    ok.c cVar = ok.c.f62876a;
                    String access$getClassTag = this.f57191a.getClassTag();
                    String d11 = a11.d();
                    cVar.a(access$getClassTag + " --> onResolutionTipFailedFromMemberTipView() --> 自动播放最高分辨率 --> maxResolution = " + d11);
                }
            }
            this.f57191a.f57131e.play();
            ok.c cVar2 = ok.c.f62876a;
            String access$getClassTag2 = this.f57191a.getClassTag();
            cVar2.a(access$getClassTag2 + " --> onResolutionTipFailedFromMemberTipView() --> 继续播放");
        }
    }

    /* compiled from: source */
    public static final class k implements com.transsion.player.orplayer.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57192a;

        /* compiled from: source */
        public static final class a implements com.transsion.player.longvideo.intercept.d {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ LongVodPlayerView f57193a;

            a(LongVodPlayerView longVodPlayerView) {
                this.f57193a = longVodPlayerView;
            }

            public void a() {
                d.a.d(this);
            }

            public void b() {
                d.a.b(this);
            }

            public go.b c() {
                return d.a.a(this);
            }

            public void d() {
                d.a.e(this);
            }

            public void e() {
                d.a.g(this);
            }

            public void f() {
                d.a.f(this);
            }

            public void onComplete() {
                d.a.c(this);
                a.b access$getPlayerCallback$p = this.f57193a.f57128c0;
                if (access$getPlayerCallback$p != null) {
                    access$getPlayerCallback$p.onCompletion();
                }
                if (this.f57193a.f57135g == LongVodPageType.TRAILER) {
                    this.f57193a.h2();
                    this.f57193a.showReplay();
                }
            }
        }

        /* compiled from: source */
        public static final class b implements com.transsion.player.longvideo.intercept.d {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ LongVodPlayerView f57194a;

            b(LongVodPlayerView longVodPlayerView) {
                this.f57194a = longVodPlayerView;
            }

            public void a() {
                d.a.d(this);
            }

            public void b() {
                d.a.b(this);
            }

            public go.b c() {
                return d.a.a(this);
            }

            public void d() {
                d.a.e(this);
            }

            public void e() {
                d.a.g(this);
            }

            public void f() {
                d.a.f(this);
            }

            public void onComplete() {
                d.a.c(this);
                a.C0299a.f(lg.a.f27369a, "premium_p", "StartInterceptAdManager --> 启播逻辑处理完毕，继续播放", false, 4, (Object) null);
                this.f57194a.t1();
            }
        }

        k(LongVodPlayerView longVodPlayerView) {
            this.f57192a = longVodPlayerView;
        }

        public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
            f.a.a(this, z10, i11, i12, dVar);
        }

        public void initPlayer() {
            f.a.b(this);
        }

        public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.z(true);
            }
        }

        public void onBufferedPosition(long j11, ao.e eVar) {
            f.a.d(this, j11, eVar);
        }

        public void onCompletion(ao.e eVar) {
            this.f57192a.B2(false);
            this.f57192a.w2(false);
            this.f57192a.setPauseViewStatus(false);
            f.a.z(this, this.f57192a.f57157r, (ao.e) null, 2, (Object) null);
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.i();
            }
            lg.a.f27369a.c(LongVodPlayerView.TAG, "onCompletion", true);
            PlaybackInterceptionManager access$getPlaybackInterceptionManager$p = this.f57192a.C0;
            if (access$getPlaybackInterceptionManager$p != null) {
                access$getPlaybackInterceptionManager$p.D(eVar, this.f57192a.K, this.f57192a.f57123a.f61793p, new a(this.f57192a));
            }
        }

        public void onFocusChange(boolean z10) {
            f.a.g(this, z10);
        }

        public void onIsPlayingChanged(boolean z10) {
            LongVodSubtitleHelper access$getSubtitleHelper$p = this.f57192a.f57130d0;
            if (access$getSubtitleHelper$p != null) {
                access$getSubtitleHelper$p.e0(z10);
            }
        }

        public void onLoadingBegin(ao.e eVar) {
            go.c access$getCurPlayStream$p;
            this.f57192a.f57165v = false;
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.j();
            }
            if (nh.m.f34545a.e() || (access$getCurPlayStream$p = this.f57192a.L) == null || !access$getCurPlayStream$p.j()) {
                this.f57192a.K1();
                this.f57192a.w2(true);
            } else {
                a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onLoadingBegin， not net----", false, 4, (Object) null);
                LongVodPlayerView.j2(this.f57192a, false, 1, (Object) null);
            }
            a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onLoadingBegin", false, 4, (Object) null);
        }

        public void onLoadingEnd(ao.e eVar) {
            this.f57192a.f57165v = false;
            this.f57192a.K1();
            this.f57192a.w2(false);
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.k();
            }
            a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onLoadingEnd", false, 4, (Object) null);
            this.f57192a.P.removeCallbacksAndMessages((Object) null);
        }

        public void onLoadingProgress(int i11, float f11, ao.e eVar) {
            f.a.m(this, i11, f11, eVar);
        }

        public void onLoopingStart() {
            a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onLoopingStart", false, 4, (Object) null);
        }

        public void onMediaItemTransition(String str) {
            f.a.p(this, str);
        }

        public void onPlayError(PlayError playError, ao.e eVar) {
            Intrinsics.h(playError, "errorInfo");
            this.f57192a.S1();
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.m(playError);
            }
            boolean e11 = nh.m.f34545a.e();
            a.C0299a aVar = lg.a.f27369a;
            Integer errorCode = playError.getErrorCode();
            String errorMessage = playError.getErrorMessage();
            aVar.c(LongVodPlayerView.TAG, "onPlayError， hasNet:" + e11 + ", code:" + errorCode + ", msg:" + errorMessage, true);
            this.f57192a.i2(e11 ^ true);
        }

        public void onPlayerRelease(ao.e eVar) {
            AppCompatActivity appCompatActivity;
            f.a.t(this, eVar);
            if (this.f57192a.k1()) {
                Context context = this.f57192a.getContext();
                if (context instanceof AppCompatActivity) {
                    appCompatActivity = (AppCompatActivity) context;
                } else {
                    appCompatActivity = null;
                }
                if (appCompatActivity != null) {
                    appCompatActivity.finish();
                }
            }
        }

        public void onPlayerReset() {
            a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onPlayerReset", false, 4, (Object) null);
            this.f57192a.f57165v = false;
            this.f57192a.f57157r = 0;
            this.f57192a.f57159s = 0;
        }

        public void onPrepare(ao.e eVar) {
            this.f57192a.S1();
            this.f57192a.I = true;
            LongVodPlayerView longVodPlayerView = this.f57192a;
            longVodPlayerView.f57157r = longVodPlayerView.f57131e.getDuration();
            this.f57192a.e2();
            a.C0299a aVar = lg.a.f27369a;
            long access$getTotalDuration$p = this.f57192a.f57157r;
            aVar.c(LongVodPlayerView.TAG, "onPrepare， totalDuration:" + access$getTotalDuration$p, true);
            this.f57192a.f57123a.f61786i.f61842n.setMax(this.f57192a.f57157r);
            this.f57192a.f57123a.f61785h.f61822t.setMax(this.f57192a.f57157r);
            this.f57192a.Z0();
            if (this.f57192a.L0) {
                this.f57192a.L0 = false;
            } else if (!this.f57192a.B && !this.f57192a.f57147m) {
                this.f57192a.f57131e.play();
            }
            this.f57192a.E = false;
        }

        public void onProgress(long j11, ao.e eVar) {
            if (!this.f57192a.E || j11 != 0 || this.f57192a.f57159s <= 0) {
                this.f57192a.E2(j11);
            } else {
                a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onProgress, 正在切换分辨率，progress重置，不做处理", false, 4, (Object) null);
            }
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.n(j11);
            }
            this.f57192a.f57159s = j11;
            this.f57192a.f57161t = j11;
            com.transsion.player.longvideo.helper.c access$getAdHelper$p = this.f57192a.f57140i0;
            if (access$getAdHelper$p != null) {
                access$getAdHelper$p.e(j11, this.f57192a.f57157r);
            }
            LongVodSubtitleHelper access$getSubtitleHelper$p = this.f57192a.f57130d0;
            if (access$getSubtitleHelper$p != null) {
                access$getSubtitleHelper$p.X(j11);
            }
            this.f57192a.f57123a.f61786i.f61842n.setMax(this.f57192a.f57157r);
            this.f57192a.f57123a.f61785h.f61822t.setMax(this.f57192a.f57157r);
            if (!o.f50104a.i()) {
                ak.g.f50097a.b();
            }
            go.a access$getCurBean$p = this.f57192a.K;
            if (access$getCurBean$p != null) {
                String access$getPageName$p = this.f57192a.f57141j;
                if (access$getPageName$p == null) {
                    access$getPageName$p = "";
                }
                access$getCurBean$p.y(access$getPageName$p);
            }
            PlaybackInterceptionManager access$getPlaybackInterceptionManager$p = this.f57192a.C0;
            if (access$getPlaybackInterceptionManager$p != null) {
                access$getPlaybackInterceptionManager$p.G(j11, this.f57192a.K, this.f57192a.f57131e, this.f57192a.f57123a);
            }
        }

        public void onRenderFirstFrame() {
            lg.a.f27369a.c(LongVodPlayerView.TAG, "onRenderFirstFrame", true);
            if (!this.f57192a.I) {
                this.f57192a.L0 = true;
            }
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.o();
            }
            this.f57192a.f57131e.pause();
            com.transsion.player.orplayer.g orPlayer = this.f57192a.f57131e.getOrPlayer();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("player is :");
            sb2.append(orPlayer);
            if (orPlayer instanceof f0) {
                ((f0) orPlayer).h(this.f57192a.M0);
            }
            go.a access$getCurBean$p = this.f57192a.K;
            if (access$getCurBean$p != null) {
                String access$getPageName$p = this.f57192a.f57141j;
                if (access$getPageName$p == null) {
                    access$getPageName$p = "";
                }
                access$getCurBean$p.y(access$getPageName$p);
            }
            PlaybackInterceptionManager access$getPlaybackInterceptionManager$p = this.f57192a.C0;
            if (access$getPlaybackInterceptionManager$p != null) {
                access$getPlaybackInterceptionManager$p.H(this.f57192a.f57123a.f61793p, this.f57192a.f57123a.f61791n, this.f57192a.K, new b(this.f57192a));
            }
        }

        public void onSetDataSource() {
            f.a.B(this);
        }

        public void onTracksAudioBitrateChange(int i11) {
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.u(i11);
            }
        }

        public void onTracksChange(mo.c cVar) {
            ImmutableList a11;
            PlayMimeType playMimeType;
            c0 access$getVideoDot$p;
            String str;
            Intrinsics.h(cVar, "tracks");
            f.a.D(this, cVar);
            go.a access$getCurBean$p = this.f57192a.K;
            if ((access$getCurBean$p == null || !access$getCurBean$p.w()) && (a11 = cVar.a()) != null && !a11.isEmpty() && this.f57192a.f57154p0) {
                this.f57192a.f57154p0 = false;
                this.f57192a.f57156q0.clear();
                a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onTracksChange, tracks =\n " + cVar, false, 4, (Object) null);
                ImmutableList<mo.d> a12 = cVar.a();
                LongVodPlayerView longVodPlayerView = this.f57192a;
                for (mo.d dVar : a12) {
                    if (dVar.e() == 2) {
                        longVodPlayerView.f57150n0 = dVar;
                        for (mo.b c11 : dVar.b()) {
                            longVodPlayerView.f57156q0.add(new go.b(false, c11.c() + "P", LongVodPlayerConfigType.BITRATE));
                        }
                    }
                }
                go.a access$getCurBean$p2 = this.f57192a.K;
                if (access$getCurBean$p2 != null) {
                    playMimeType = access$getCurBean$p2.v();
                } else {
                    playMimeType = null;
                }
                if (playMimeType == PlayMimeType.HLS && (access$getVideoDot$p = this.f57192a.W) != null) {
                    if (this.f57192a.f57156q0.size() > 1) {
                        str = PrepareException.ERROR_NO_URL;
                    } else {
                        str = "5";
                    }
                    access$getVideoDot$p.K(str);
                }
            }
        }

        public void onTracksVideoBitrateChange(int i11) {
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.v(i11);
            }
        }

        public void onVideoPause(ao.e eVar) {
            this.f57192a.B2(false);
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.w();
            }
            a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onVideoPause", false, 4, (Object) null);
            this.f57192a.o1(false);
            com.transsion.player.longvideo.helper.c access$getAdHelper$p = this.f57192a.f57140i0;
            if (access$getAdHelper$p != null) {
                access$getAdHelper$p.d();
            }
            this.f57192a.setPauseViewStatus(false);
            if (!this.f57192a.f57174z0 && !this.f57192a.B0) {
                LongVodPlayerView.g2(this.f57192a, false, 1, (Object) null);
            }
            PlaybackInterceptionManager access$getPlaybackInterceptionManager$p = this.f57192a.C0;
            if (access$getPlaybackInterceptionManager$p != null) {
                access$getPlaybackInterceptionManager$p.N(this.f57192a.f57123a.f61791n);
            }
        }

        public void onVideoSizeChanged(int i11, int i12) {
            this.f57192a.f57155q = i11;
            this.f57192a.f57153p = i12;
            com.transsion.player.longvideo.helper.j access$getSpaceHelper$p = this.f57192a.f57132e0;
            if (access$getSpaceHelper$p != null) {
                access$getSpaceHelper$p.b(i11, i12);
            }
        }

        public void onVideoStart(ao.e eVar) {
            MediaItem mediaItem;
            u access$getMobileDataHelper$p;
            if (this.f57192a.B0) {
                this.f57192a.f57131e.pause();
                return;
            }
            PlaybackInterceptionManager access$getPlaybackInterceptionManager$p = this.f57192a.C0;
            if (access$getPlaybackInterceptionManager$p != null) {
                VideoContentInterceptView videoContentInterceptView = this.f57192a.f57123a.f61791n;
                Intrinsics.g(videoContentInterceptView, "playbackInterceptView");
                access$getPlaybackInterceptionManager$p.O(eVar, videoContentInterceptView, this.f57192a.f57131e);
            }
            this.f57192a.f57147m = false;
            FrameLayout frameLayout = this.f57192a.f57123a.f61786i.f61830b;
            Intrinsics.g(frameLayout, "flUGCAutoPlayGroup");
            jg.c.g(frameLayout);
            this.f57192a.B2(true);
            u access$getMobileDataHelper$p2 = this.f57192a.f57138h0;
            if (access$getMobileDataHelper$p2 != null) {
                access$getMobileDataHelper$p2.E();
            }
            this.f57192a.f57171y = false;
            this.f57192a.w0();
            this.f57192a.S1();
            c0 access$getVideoDot$p = this.f57192a.W;
            if (access$getVideoDot$p != null) {
                access$getVideoDot$p.x();
            }
            a.C0299a.f(lg.a.f27369a, LongVodPlayerView.TAG, "onVideoStart", false, 4, (Object) null);
            this.f57192a.hideBottomController(false);
            this.f57192a.setPauseViewStatus(true);
            this.f57192a.o1(true);
            this.f57192a.K1();
            this.f57192a.w2(false);
            com.transsion.player.longvideo.helper.c access$getAdHelper$p = this.f57192a.f57140i0;
            if (access$getAdHelper$p != null) {
                access$getAdHelper$p.f();
            }
            if (this.f57192a.B) {
                this.f57192a.B = false;
                LongVodPlayerView longVodPlayerView = this.f57192a;
                String string = Utils.a().getString(R$string.long_vod_load_us_cellular);
                Intrinsics.g(string, "getString(...)");
                longVodPlayerView.r2(string);
            }
            if (this.f57192a.n2() && (access$getMobileDataHelper$p = this.f57192a.f57138h0) != null) {
                access$getMobileDataHelper$p.D();
            }
            MusicFloatManager b11 = MusicFloatManager.f52649h.b();
            if (eVar != null) {
                mediaItem = eVar.i();
            } else {
                mediaItem = null;
            }
            b11.B(mediaItem);
        }

        public void setOnSeekCompleteListener() {
            f.a.K(this);
        }
    }

    /* compiled from: source */
    static final class l implements androidx.lifecycle.c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f57195a;

        l(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f57195a = function1;
        }

        public final Function a() {
            return this.f57195a;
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
            this.f57195a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class m implements com.transsion.player.longvideo.intercept.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f57196a;

        m(LongVodPlayerView longVodPlayerView) {
            this.f57196a = longVodPlayerView;
        }

        public void a() {
            d.a.d(this);
        }

        public void b() {
            d.a.b(this);
            LongVodPlayerView.backClick$default(this.f57196a, false, false, 3, (Object) null);
        }

        public go.b c() {
            return q.f57122a.b(this.f57196a.f57156q0);
        }

        public void d() {
            d.a.e(this);
        }

        public void e() {
            d.a.g(this);
            go.b b11 = q.f57122a.b(this.f57196a.f57156q0);
            if (b11 != null) {
                LongVodPlayerView longVodPlayerView = this.f57196a;
                a.C0299a aVar = lg.a.f27369a;
                String access$getClassTag = longVodPlayerView.getClassTag();
                String d11 = b11.d();
                a.C0299a.f(aVar, "premium_p", access$getClassTag + " --> onResolutionReduction() --> 资源内容拦截,降级分辨率 --> content = " + d11, false, 4, (Object) null);
                longVodPlayerView.getConfigViewModel().c(go.b.b(b11, false, b11.d(), (LongVodPlayerConfigType) null, 5, (Object) null));
            }
        }

        public void f() {
            d.a.f(this);
            this.f57196a.n0();
        }

        public void onComplete() {
            d.a.c(this);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LongVodPlayerView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void A0() {
        if (!getPkStyle()) {
            this.f57123a.f61785h.f61814l.setText((CharSequence) null);
            this.f57123a.f61785h.f61826x.setText((CharSequence) null);
            TextView textView = this.f57123a.f61785h.f61828z;
            Intrinsics.g(textView, "tvPlayScale");
            jg.c.g(textView);
        }
        this.f57123a.f61785h.A.updateSpeed(com.transsion.baselib.helper.d.f52517a.d(), true);
    }

    /* access modifiers changed from: private */
    public static final com.transsion.postdetail.util.o A1(LongVodPlayerView longVodPlayerView) {
        Context context = longVodPlayerView.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
        return new com.transsion.postdetail.util.o((Activity) context, new m(longVodPlayerView));
    }

    private final void A2() {
        com.transsion.baselib.report.l.f1671a.u(this);
        nh.m.f34545a.m(this.Q0);
    }

    /* access modifiers changed from: private */
    public static final Unit B1(LongVodPlayerView longVodPlayerView, int i11) {
        com.transsion.player.longvideo.helper.j jVar;
        if ((i11 == 0 || i11 == 1 || i11 == 3) && (jVar = longVodPlayerView.f57132e0) != null) {
            jVar.d(longVodPlayerView.f57149n, i11);
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [android.view.ViewParent] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B2(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.k1()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0015 }
            android.content.Context r0 = r6.getContext()     // Catch:{ all -> 0x0015 }
            boolean r1 = r0 instanceof androidx.fragment.app.FragmentActivity     // Catch:{ all -> 0x0015 }
            r2 = 0
            if (r1 == 0) goto L_0x0017
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0     // Catch:{ all -> 0x0015 }
            goto L_0x0018
        L_0x0015:
            r7 = move-exception
            goto L_0x005d
        L_0x0017:
            r0 = r2
        L_0x0018:
            if (r0 == 0) goto L_0x005c
            boolean r1 = r0.isDestroyed()     // Catch:{ all -> 0x0015 }
            if (r1 != 0) goto L_0x005c
            boolean r1 = r0.isFinishing()     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0027
            goto L_0x005c
        L_0x0027:
            ox.e$a r1 = ox.e.f76209a     // Catch:{ all -> 0x0015 }
            ox.e r3 = r1.b()     // Catch:{ all -> 0x0015 }
            boolean r3 = r3.c()     // Catch:{ all -> 0x0015 }
            if (r3 != 0) goto L_0x0034
            return
        L_0x0034:
            com.transsion.baselib.report.launch.b r3 = com.transsion.baselib.report.launch.b.f1681a     // Catch:{ all -> 0x0015 }
            com.tencent.mmkv.MMKV r3 = r3.b()     // Catch:{ all -> 0x0015 }
            java.lang.String r4 = "k_pip_enable"
            r5 = 1
            boolean r3 = r3.getBoolean(r4, r5)     // Catch:{ all -> 0x0015 }
            if (r3 != 0) goto L_0x0044
            return
        L_0x0044:
            ox.e r1 = r1.b()     // Catch:{ all -> 0x0015 }
            android.view.ViewParent r3 = r6.getParent()     // Catch:{ all -> 0x0015 }
            boolean r4 = r3 instanceof android.view.ViewGroup     // Catch:{ all -> 0x0015 }
            if (r4 == 0) goto L_0x0053
            r2 = r3
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ all -> 0x0015 }
        L_0x0053:
            r3 = 0
            android.app.PictureInPictureParams r7 = r1.a(r0, r3, r7, r2)     // Catch:{ all -> 0x0015 }
            kotlin.Result.m1constructorimpl(r7)     // Catch:{ all -> 0x0015 }
            goto L_0x0066
        L_0x005c:
            return
        L_0x005d:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.a(r7)
            kotlin.Result.m1constructorimpl(r7)
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.ui.LongVodPlayerView.B2(boolean):void");
    }

    private final void C0() {
        if (n1()) {
            com.transsion.player.longvideo.helper.c cVar = new com.transsion.player.longvideo.helper.c(this.f57123a);
            cVar.a();
            this.f57140i0 = cVar;
        }
    }

    /* access modifiers changed from: private */
    public static final boolean C1() {
        String str = null;
        ConfigBean d11 = sm.f.d(sm.f.f2508c.a(), PK_NEW_PLAYER_UI_KEY, false, 2, (Object) null);
        if (d11 != null) {
            str = d11.getValue();
        }
        if (str == null || str.length() == 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void C2(boolean z10, long j11) {
        this.f57169x = z10;
        if (j1()) {
            AppCompatTextView appCompatTextView = this.f57123a.f61794q;
            Intrinsics.g(appCompatTextView, "tvCenterProgress");
            jg.c.g(appCompatTextView);
        } else if (z10) {
            this.f57123a.f61794q.setVisibility(0);
            this.f57123a.f61794q.setText(Html.fromHtml(Utils.a().getString(R$string.long_vod_progress_tx_style, new Object[]{com.transsion.postdetail.util.n.d(j11), com.transsion.postdetail.util.n.d(this.f57157r)})));
            LongVodSubtitleHelper longVodSubtitleHelper = this.f57130d0;
            if (longVodSubtitleHelper != null) {
                longVodSubtitleHelper.i0(j11);
            }
            q1(false);
            a.C0299a.f(lg.a.f27369a, TAG, "updateSeekbar loading gone", false, 4, (Object) null);
        } else {
            LongVodSubtitleHelper longVodSubtitleHelper2 = this.f57130d0;
            if (longVodSubtitleHelper2 != null) {
                longVodSubtitleHelper2.Y();
            }
            AppCompatTextView appCompatTextView2 = this.f57123a.f61794q;
            Intrinsics.g(appCompatTextView2, "tvCenterProgress");
            jg.c.g(appCompatTextView2);
            a.C0299a aVar = lg.a.f27369a;
            boolean z11 = this.f57167w;
            a.C0299a.f(aVar, TAG, "updateSeekbar loading " + z11, false, 4, (Object) null);
            q1(this.f57167w);
        }
    }

    private final void D0() {
        int i11;
        q1.f57988b.f(this.f57123a);
        this.f57123a.f61786i.f61834f.setOnClickListener(new n(this));
        this.f57123a.f61787j.f61769b.setOnClickListener(new v(this));
        this.f57123a.f61786i.f61833e.setOnClickListener(new x(this));
        this.f57123a.f61785h.f61813k.setOnClickListener(new y(this));
        this.f57123a.f61787j.f61771d.setOnClickListener(new z(this));
        this.f57123a.f61787j.f61772e.setOnClickListener(new a0(this));
        this.f57123a.f61787j.f61773f.setOnClickListener(new b0(this));
        this.f57123a.f61785h.f61823u.setOnClickListener(new c0(this));
        this.f57123a.f61785h.f61827y.setOnClickListener(new d0(this));
        this.f57123a.f61785h.f61805c.f50332d.setOnClickListener(new e0(this));
        this.f57123a.f61785h.f61805c.f50333e.setOnClickListener(new o(this));
        this.f57123a.f61785h.f61805c.f50331c.setOnClickListener(new p(this));
        this.f57123a.f61785h.f61816n.setOnModelChangeListener(new q(this));
        this.f57123a.f61785h.f61819q.setOnClickListener(new r(this));
        this.f57123a.f61787j.f61770c.setOnClickListener(new s(this));
        this.f57123a.f61785h.f61814l.setOnClickListener(new t(this));
        this.f57131e.setGestureListener(new e(this, jg.c.f()));
        AppCompatImageView appCompatImageView = this.f57123a.f61786i.f61832d;
        Intrinsics.g(appCompatImageView, "ivFloat");
        if (l1()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        appCompatImageView.setVisibility(i11);
        this.f57123a.f61786i.f61832d.setOnClickListener(new u(this));
    }

    /* access modifiers changed from: private */
    public static final void D1(LongVodPlayerView longVodPlayerView) {
        ao.e eVar = longVodPlayerView.f57162t0;
        if (eVar != null) {
            longVodPlayerView.f57131e.reset();
            longVodPlayerView.f57131e.stop();
            c0 c0Var = longVodPlayerView.W;
            if (c0Var != null) {
                c0Var.M(true);
            }
            a.C0299a aVar = lg.a.f27369a;
            String k11 = eVar.k();
            aVar.c(TAG, "playerTimeout,change 2 software decoder, path = " + k11, true);
            longVodPlayerView.f57131e.enableHardwareDecoder(false);
            longVodPlayerView.f57131e.setDataSource(eVar);
            longVodPlayerView.f57131e.prepare();
        }
    }

    private final void D2() {
        LongVodSubtitleHelper longVodSubtitleHelper = this.f57130d0;
        if (longVodSubtitleHelper != null) {
            List list = this.f57172y0;
            if (list == null) {
                Intrinsics.z("dubs");
                list = null;
            }
            longVodSubtitleHelper.h0(list);
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.n0();
    }

    /* access modifiers changed from: private */
    public static final long E1() {
        Long x10;
        String str = null;
        ConfigBean d11 = sm.f.d(sm.f.f2508c.a(), "sb_lv_play_timeout_dp", false, 2, (Object) null);
        if (d11 != null) {
            str = d11.getValue();
        }
        if (str == null || str.length() == 0 || (x10 = StringsKt.x(str)) == null) {
            return 12000;
        }
        return x10.longValue();
    }

    /* access modifiers changed from: private */
    public final void E2(long j11) {
        LongVodSubtitleHelper longVodSubtitleHelper = this.f57130d0;
        if (longVodSubtitleHelper != null) {
            longVodSubtitleHelper.i0(j11);
        }
        if (this.f57157r <= 0) {
            this.f57157r = this.f57131e.getDuration();
        }
        if (!this.f57173z) {
            long j12 = this.f57157r;
            if (j12 > 0) {
                int i11 = (int) ((((float) j11) / ((float) j12)) * ((float) j12));
                if (!this.f57169x) {
                    long j13 = (long) i11;
                    this.f57123a.f61785h.f61822t.setProgress(j13);
                    this.f57123a.f61786i.f61842n.setProgress(j13);
                }
            }
        }
        if (this.f57157r >= 0) {
            String d11 = com.transsion.postdetail.util.n.d(j11);
            String d12 = com.transsion.postdetail.util.n.d(this.f57157r);
            this.f57123a.f61785h.f61824v.setText(d11);
            this.f57123a.f61785h.f61825w.setText(d12);
            TextView textView = this.f57123a.f61786i.f61843o;
            textView.setText(d11 + "/" + d12);
        }
    }

    /* access modifiers changed from: private */
    public static final void F0(LongVodPlayerView longVodPlayerView, View view) {
        backClick$default(longVodPlayerView, false, true, 1, (Object) null);
    }

    private final void F1() {
        Long l11;
        long j11 = this.f57159s;
        long j12 = 0;
        if (j11 <= 2000) {
            go.a aVar = this.K;
            if (aVar != null) {
                j11 = aVar.k();
            } else {
                j11 = 0;
            }
        }
        long j13 = this.f57157r;
        if (j11 >= j13 - ((long) 5000)) {
            a.C0299a.v(lg.a.f27369a, TAG, "prepareSeekTo,记录时长已经是播放完成,重置播放 " + j11 + ",<-> " + j13, false, 4, (Object) null);
        } else {
            j12 = j11;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        go.a aVar3 = this.K;
        if (aVar3 != null) {
            l11 = Long.valueOf(aVar3.k());
        } else {
            l11 = null;
        }
        a.C0299a.v(aVar2, TAG, "prepareSeekTo,progress:" + j12 + ", historyProgress:" + l11, false, 4, (Object) null);
        if (j12 >= 1000 && !k1()) {
            aVar2.c(TAG, "prepareSeekTo,progress = " + j12, true);
            this.f57131e.seekTo(j12);
            E2(j12);
            if (!this.A && !this.E) {
                r2(Utils.a().getString(R$string.long_vod_last_played_time) + " " + com.transsion.postdetail.util.n.d(j12));
            }
        }
    }

    private final void F2(go.a aVar) {
        String str;
        if (aVar.e() > 0) {
            str = aVar.p() + " " + ak.i.b(aVar.e(), aVar.l(), aVar.r()) + ak.i.d(aVar.f());
        } else {
            str = aVar.p();
        }
        this.f57123a.f61787j.f61777j.setText(str);
        d2();
    }

    /* access modifiers changed from: private */
    public static final void G0(LongVodPlayerView longVodPlayerView, View view) {
        I2(longVodPlayerView, (MotionEvent) null, false, 3, (Object) null);
    }

    private final void G1() {
        com.transsion.baselib.report.l.f1671a.g(this);
        nh.m.f34545a.l(this.Q0);
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao G2() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* access modifiers changed from: private */
    public static final void H0(LongVodPlayerView longVodPlayerView, View view) {
        String str;
        bo.c cVar = bo.c.f50378a;
        String str2 = longVodPlayerView.f57141j;
        String str3 = longVodPlayerView.f57163u;
        go.a aVar = longVodPlayerView.K;
        if (aVar != null) {
            str = aVar.q();
        } else {
            str = null;
        }
        cVar.a(str2, str3, str, false);
        I2(longVodPlayerView, (MotionEvent) null, false, 3, (Object) null);
    }

    private final void H1() {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            com.transsion.postdetail.util.o orientationEventListener = getOrientationEventListener();
            if (orientationEventListener != null) {
                orientationEventListener.disable();
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public final void H2(MotionEvent motionEvent, boolean z10) {
        if (!com.transsion.baseui.util.c.f52699a.a(this.f57123a.f61786i.f61833e.getId(), 500)) {
            lg.a.f27369a.c(TAG, "videoPause click", true);
            if (!j1()) {
                View view = this.f57123a.f61789l;
                Intrinsics.g(view, "orLongVodPlayerBg");
                jg.c.g(view);
                u uVar = this.f57138h0;
                if (uVar != null) {
                    uVar.E();
                }
                if (this.f57131e.isComplete()) {
                    if (!i1()) {
                        J2();
                    }
                } else if (this.f57131e.isPlaying()) {
                    t0(motionEvent, z10);
                } else {
                    com.transsion.player.longvideo.helper.c cVar = this.f57140i0;
                    if (cVar == null || !cVar.b()) {
                        if (m1()) {
                            y2();
                        } else {
                            this.f57131e.play();
                        }
                        this.f57171y = false;
                        setPauseViewStatus(true);
                        ox.c.f76208a.a();
                    }
                }
            } else if (!nh.m.f34545a.e()) {
                ToastUtils.r(com.transsion.baseui.R$string.base_network_fail);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.z1();
    }

    private final void I1() {
        this.A = true;
        go.a aVar = this.K;
        if (aVar != null) {
            K1();
            this.f57131e.stop();
            setDataSource(aVar);
        }
    }

    static /* synthetic */ void I2(LongVodPlayerView longVodPlayerView, MotionEvent motionEvent, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            motionEvent = null;
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        longVodPlayerView.H2(motionEvent, z10);
    }

    /* access modifiers changed from: private */
    public static final void J0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.Q1();
        v2(longVodPlayerView, false, 1, (Object) null);
    }

    private final void J1() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        List<Fragment> y02 = ((FragmentActivity) context).getSupportFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment fragment : y02) {
            if (fragment instanceof BaseDialog) {
                try {
                    Result.Companion companion = Result.Companion;
                    ((BaseDialog) fragment).dismissAllowingStateLoss();
                    Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m1constructorimpl(ResultKt.a(th2));
                }
            }
        }
    }

    private final void J2() {
        c0 c0Var = this.W;
        if (c0Var != null) {
            c0Var.p();
        }
        View view = this.N;
        if (view != null) {
            jg.c.g(view);
        }
        this.f57131e.seekTo(0);
        this.f57131e.play();
    }

    /* access modifiers changed from: private */
    public static final void K0(LongVodPlayerView longVodPlayerView, View view) {
        AppCompatActivity appCompatActivity;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer r11;
        Context context = longVodPlayerView.getContext();
        String str6 = null;
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            PlayerSettingDialog playerSettingDialog = new PlayerSettingDialog();
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            playerSettingDialog.show(supportFragmentManager, "PlayerSettingDialog");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        go.a aVar = longVodPlayerView.K;
        if (aVar != null) {
            str = aVar.o();
        } else {
            str = null;
        }
        linkedHashMap.put("subject_id", str);
        go.a aVar2 = longVodPlayerView.K;
        if (aVar2 != null) {
            str2 = aVar2.q();
        } else {
            str2 = null;
        }
        linkedHashMap.put("subject_ops", str2);
        go.a aVar3 = longVodPlayerView.K;
        if (aVar3 != null) {
            str3 = aVar3.q();
        } else {
            str3 = null;
        }
        linkedHashMap.put("ops", str3);
        go.a aVar4 = longVodPlayerView.K;
        if (aVar4 != null) {
            str4 = aVar4.p();
        } else {
            str4 = null;
        }
        linkedHashMap.put("subject_name", str4);
        go.a aVar5 = longVodPlayerView.K;
        if (aVar5 != null) {
            str5 = aVar5.t();
        } else {
            str5 = null;
        }
        linkedHashMap.put("title_name", str5);
        go.a aVar6 = longVodPlayerView.K;
        if (!(aVar6 == null || (r11 = aVar6.r()) == null)) {
            str6 = r11.toString();
        }
        linkedHashMap.put("subject_type", str6);
        linkedHashMap.put("module_name", "video_setting");
        String str7 = longVodPlayerView.f57141j;
        if (str7 != null) {
            hj.i.f61672a.p(str7, linkedHashMap);
        }
    }

    /* access modifiers changed from: private */
    public final void K1() {
        View view = this.M;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void K2(ScaleMode scaleMode, String str) {
        this.f57131e.setScaleMode(scaleMode);
        this.f57123a.f61785h.f61828z.setText(str);
    }

    /* access modifiers changed from: private */
    public static final void L0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.U1();
    }

    private final void L1() {
        ViewGroup viewGroup;
        if (getParent() != null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(this);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(LongVodPlayerView longVodPlayerView, View view) {
        hj.i iVar = hj.i.f61672a;
        String str = longVodPlayerView.f57141j;
        if (str == null) {
            str = "";
        }
        iVar.p(str, longVodPlayerView.getReportNextMap());
        a.b bVar = longVodPlayerView.f57128c0;
        if (bVar != null) {
            bVar.a();
        }
    }

    private final void M1() {
        j1 j1Var = this.S;
        if (j1Var != null) {
            j1Var.d();
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(LongVodPlayerView longVodPlayerView, View view) {
        String str;
        bo.c cVar = bo.c.f50378a;
        String str2 = longVodPlayerView.f57141j;
        String str3 = longVodPlayerView.f57163u;
        go.a aVar = longVodPlayerView.K;
        if (aVar != null) {
            str = aVar.q();
        } else {
            str = null;
        }
        cVar.a(str2, str3, str, true);
        I2(longVodPlayerView, (MotionEvent) null, false, 3, (Object) null);
    }

    private final void N1() {
        ho.j jVar = this.f57123a;
        AppCompatTextView appCompatTextView = jVar.f61785h.f61827y;
        Intrinsics.g(appCompatTextView, "tvPlayNext");
        if (appCompatTextView.getVisibility() == 0) {
            ConstraintLayout b11 = jVar.f61785h.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            if (b11.getVisibility() == 0) {
                hj.i iVar = hj.i.f61672a;
                String str = this.f57141j;
                if (str == null) {
                    str = "";
                }
                iVar.D(str, getReportNextMap());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.O1(ToolBar.FORWARD);
        longVodPlayerView.l0(true, false);
        longVodPlayerView.hideBottomController(false);
    }

    private final void O1(String str) {
        String str2;
        String str3;
        List j11;
        go.c cVar;
        hj.i iVar = hj.i.f61672a;
        String str4 = this.f57141j;
        if (str4 == null) {
            str4 = "";
        }
        Pair pair = new Pair("module_name", str);
        go.a aVar = this.K;
        String str5 = null;
        if (aVar != null) {
            str2 = aVar.o();
        } else {
            str2 = null;
        }
        Pair pair2 = new Pair("subject_id", str2);
        go.a aVar2 = this.K;
        if (aVar2 != null) {
            str3 = aVar2.q();
        } else {
            str3 = null;
        }
        Pair a11 = TuplesKt.a("ops", str3);
        go.a aVar3 = this.K;
        if (!(aVar3 == null || (j11 = aVar3.j()) == null || (cVar = (go.c) CollectionsKt.k0(j11)) == null)) {
            str5 = cVar.c();
        }
        iVar.p(str4, MapsKt.l(pair, pair2, a11, new Pair("resource_id", str5)));
    }

    /* access modifiers changed from: private */
    public static final void P0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.O1(ToolBar.BACKWARD);
        longVodPlayerView.hideBottomController(false);
        longVodPlayerView.l0(false, false);
    }

    /* access modifiers changed from: private */
    public final void P1(go.a aVar, go.c cVar) {
        DownloadBean downloadBean;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num;
        UGCVideoBelongToCollection belongToCollection;
        UGCVideoBelongToCollection belongToCollection2;
        UGCVideoBelongToCollection belongToCollection3;
        if (aVar.d() != null) {
            downloadBean = aVar.d();
        } else {
            downloadBean = new DownloadBean(cVar.h(), cVar.c(), aVar.p(), "", StringsKt.x(cVar.g()), "", (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -64, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
            UGCVideo u11 = aVar.u();
            String str6 = null;
            if (u11 != null) {
                str2 = u11.getUgcVideoId();
            } else {
                str2 = null;
            }
            downloadBean.setUgcVideoId(str2);
            UGCVideo u12 = aVar.u();
            if (u12 == null || (belongToCollection3 = u12.getBelongToCollection()) == null) {
                str3 = null;
            } else {
                str3 = belongToCollection3.getCollectionId();
            }
            downloadBean.setUgcVideoCollectionId(str3);
            UGCVideo u13 = aVar.u();
            if (u13 != null) {
                str4 = u13.getTitle();
            } else {
                str4 = null;
            }
            downloadBean.setUgcVideoName(str4);
            UGCVideo u14 = aVar.u();
            if (u14 == null || (belongToCollection2 = u14.getBelongToCollection()) == null) {
                str5 = null;
            } else {
                str5 = belongToCollection2.getCollectionName();
            }
            downloadBean.setUgcVideoCollectionName(str5);
            UGCVideo u15 = aVar.u();
            if (u15 == null || (belongToCollection = u15.getBelongToCollection()) == null) {
                num = null;
            } else {
                num = belongToCollection.getPosition();
            }
            downloadBean.setUgcVideoPosition(num);
            UGCVideo u16 = aVar.u();
            if (u16 != null) {
                str6 = u16.getCategory();
            }
            downloadBean.setUgcVideoType(str6);
            downloadBean.setSubjectId(aVar.o());
            downloadBean.setEp(aVar.e());
            downloadBean.setSe(aVar.l());
            downloadBean.setOps(aVar.q());
            downloadBean.setSubtitleIdType(cVar.d());
        }
        c0 c0Var = this.W;
        if (c0Var != null) {
            c0Var.a();
        }
        c0 c0Var2 = this.W;
        if (c0Var2 != null) {
            c0Var2.A(downloadBean, aVar.h());
        }
        c0 c0Var3 = this.W;
        if (c0Var3 != null) {
            c0Var3.Q(aVar.u());
        }
        if (aVar.v() == PlayMimeType.DASH) {
            c0 c0Var4 = this.W;
            if (c0Var4 != null) {
                c0Var4.K("3");
            }
        } else if (aVar.v() == PlayMimeType.HLS) {
            c0 c0Var5 = this.W;
            if (c0Var5 != null) {
                if (aVar.w()) {
                    str = "5";
                } else {
                    str = PrepareException.ERROR_NO_URL;
                }
                c0Var5.K(str);
            }
        } else if (cVar.j()) {
            c0 c0Var6 = this.W;
            if (c0Var6 != null) {
                c0Var6.K("4");
            }
        } else {
            c0 c0Var7 = this.W;
            if (c0Var7 != null) {
                c0Var7.K("0");
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(LongVodPlayerView longVodPlayerView, ScaleMode scaleMode, String str) {
        Intrinsics.h(scaleMode, "scaleMode");
        Intrinsics.h(str, "scaleModeName");
        longVodPlayerView.K2(scaleMode, str);
    }

    private final void Q1() {
        hj.i iVar = hj.i.f61672a;
        String str = this.f57141j;
        if (str == null) {
            str = "";
        }
        iVar.q(str, getTvProReportMap(), ClickType.FEATURE);
    }

    /* access modifiers changed from: private */
    public static final void R0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.f57123a.f61785h.f61816n.performClick();
    }

    private final void R1() {
        ConstraintLayout b11 = this.f57123a.f61787j.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        if (b11.getVisibility() == 0) {
            GradientTextView gradientTextView = this.f57123a.f61787j.f61772e;
            Intrinsics.g(gradientTextView, "tvPro");
            if (gradientTextView.getVisibility() == 0) {
                String tvProModuleName = getTvProModuleName();
                if (this.I0.add(tvProModuleName)) {
                    hj.i iVar = hj.i.f61672a;
                    String str = this.f57141j;
                    if (str == null) {
                        str = "";
                    }
                    iVar.E(str, MapsKt.j(TuplesKt.a("module_name", tvProModuleName), TuplesKt.a(NativeComponentConstants.KEY_COMPONENT_TYPE, "button")), BrowseType.FEATURE);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void S0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.j0();
    }

    /* access modifiers changed from: private */
    public final void S1() {
        this.f57162t0 = null;
        c0 c0Var = this.W;
        if (c0Var != null) {
            c0Var.M(false);
        }
        this.f57160s0.removeCallbacks(this.R0);
    }

    /* access modifiers changed from: private */
    public static final void T0(LongVodPlayerView longVodPlayerView, View view) {
        String str;
        String str2;
        String str3;
        String o11;
        view.setSelected(!view.isSelected());
        if (view.isSelected()) {
            Context context = longVodPlayerView.getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).setRequestedOrientation(11);
            longVodPlayerView.hideBottomController(true);
            Intrinsics.e(view);
            jg.c.k(view);
        } else {
            Context context2 = longVodPlayerView.getContext();
            Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context2).setRequestedOrientation(6);
            longVodPlayerView.f2(true);
        }
        hj.i iVar = hj.i.f61672a;
        String str4 = longVodPlayerView.f57141j;
        String str5 = "";
        if (str4 == null) {
            str4 = str5;
        }
        Pair pair = new Pair("module_name", "lock");
        go.a aVar = longVodPlayerView.K;
        if (aVar != null) {
            str = aVar.q();
        } else {
            str = null;
        }
        Pair pair2 = new Pair("ops", str);
        go.a aVar2 = longVodPlayerView.K;
        if (!(aVar2 == null || (o11 = aVar2.o()) == null)) {
            str5 = o11;
        }
        Pair pair3 = new Pair("subject_id", str5);
        if (view.isSelected()) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        iVar.p(str4, MapsKt.m(pair, pair2, pair3, new Pair(NativeComponentConstants.KEY_COMPONENT_TYPE, str2)));
        c0 c0Var = longVodPlayerView.W;
        if (c0Var != null) {
            c0Var.F(view.isSelected());
        }
        longVodPlayerView.f57131e.enableGesture(true ^ view.isSelected());
        if (longVodPlayerView.getPkStyle()) {
            AppCompatTextView appCompatTextView = longVodPlayerView.f57123a.f61785h.f61814l;
            if (view.isSelected()) {
                str3 = longVodPlayerView.getContext().getString(com.transsion.baseui.R$string.play_tap_unlock);
            } else {
                str3 = longVodPlayerView.getContext().getString(com.transsion.baseui.R$string.play_tap_lock);
            }
            appCompatTextView.setText(str3);
        }
    }

    private final void T1() {
        if (this.F) {
            lg.a.f27369a.c(TAG, "player resetPlayer", true);
            this.A = false;
            this.f57154p0 = true;
            com.transsion.player.longvideo.helper.j jVar = this.f57132e0;
            if (jVar != null) {
                jVar.c();
            }
            this.f57131e.reset();
            setPauseViewStatus(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(LongVodPlayerView longVodPlayerView, View view) {
        a.b bVar = longVodPlayerView.f57128c0;
        if (bVar != null) {
            bVar.c(FloatActionType.ICON);
        }
    }

    private final void U1() {
        LongVdPlayerConfigDialog longVdPlayerConfigDialog = new LongVdPlayerConfigDialog();
        longVdPlayerConfigDialog.G0(this.f57141j, LongVodPlayerConfigType.BITRATE, this.f57156q0, this.K, this);
        longVdPlayerConfigDialog.k0(getContext(), "LongVdPlayerConfigDialog");
    }

    /* access modifiers changed from: private */
    public final void V0(go.a aVar, go.c cVar) {
        if (cVar.e().length() != 0) {
            a.C0299a aVar2 = lg.a.f27369a;
            String e11 = cVar.e();
            a.C0299a.f(aVar2, TAG, "initMp4Resolution, resolution = " + e11, false, 4, (Object) null);
            c0 c0Var = this.W;
            if (c0Var != null) {
                String e12 = cVar.e();
                c0Var.L(e12 + "P");
            }
            TextView textView = this.f57123a.f61785h.f61823u;
            String e13 = cVar.e();
            textView.setText(e13 + "P");
            this.f57156q0.clear();
            this.f57156q0.addAll(this.f57134f0.e(cVar, aVar.j()));
        }
    }

    /* access modifiers changed from: private */
    public static final int V1() {
        return a0.a(298.0f);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0131 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0180  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void W0(java.lang.String r26, go.a r27) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            com.transsion.player.ui.ORPlayerView r2 = r0.V
            if (r2 == 0) goto L_0x0009
            return
        L_0x0009:
            bo.a r2 = new bo.a
            bo.d r24 = new bo.d
            r3 = r24
            r22 = 130559(0x1fdff, float:1.82952E-40)
            r23 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 512(0x200, float:7.17E-43)
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            com.transsion.baselib.helper.d r3 = com.transsion.baselib.helper.d.f52517a
            float r8 = r3.d()
            com.transsion.player.enum.ScaleMode r9 = r3.c()
            r10 = 10
            r11 = 0
            r5 = 0
            r3 = r2
            r4 = r24
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            com.transsion.player.ui.ORPlayerView r3 = new com.transsion.player.ui.ORPlayerView
            android.content.Context r4 = r25.getContext()
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)
            boolean r5 = r2.c()
            if (r5 == 0) goto L_0x0058
            com.transsion.player.config.RenderType r5 = com.transsion.player.config.RenderType.SURFACE_VIEW
            goto L_0x005a
        L_0x0058:
            com.transsion.player.config.RenderType r5 = com.transsion.player.config.RenderType.TEXTURE_VIEW
        L_0x005a:
            r3.<init>(r4, r5)
            r0.V = r3
            java.util.List r3 = r27.j()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.k0(r3)
            go.c r3 = (go.c) r3
            r4 = 0
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L_0x0121
            java.lang.String r3 = r3.h()
            if (r3 == 0) goto L_0x0121
            lg.a$a r13 = lg.a.f27369a
            java.lang.String r7 = ak.k.k(r3)
            int r7 = r7.hashCode()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "initPayer, id："
            r8.append(r9)
            r8.append(r7)
            java.lang.String r7 = ","
            r8.append(r7)
            java.lang.String r9 = r8.toString()
            r11 = 4
            r12 = 0
            java.lang.String r8 = "LongVodPlayerView"
            r10 = 0
            r7 = r13
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            boolean r7 = r25.k1()
            if (r7 != 0) goto L_0x00a5
            goto L_0x0121
        L_0x00a5:
            com.transsion.baseui.music.MusicFloatManager$a r14 = com.transsion.baseui.music.MusicFloatManager.f52649h
            com.transsion.baseui.music.MusicFloatManager r7 = r14.b()
            com.transsion.player.orplayer.g r15 = r7.s()
            java.lang.String r7 = r0.J
            if (r7 == 0) goto L_0x00be
            com.transsion.baseui.music.MusicFloatManager r8 = r14.b()
            java.util.List r8 = r8.w()
            r8.add(r7)
        L_0x00be:
            com.transsion.baseui.music.MusicFloatManager r7 = r14.b()
            java.lang.String r7 = r7.r()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "music  mediaSourceId:"
            r8.append(r9)
            r8.append(r7)
            java.lang.String r9 = r8.toString()
            r11 = 4
            r12 = 0
            java.lang.String r8 = "LongVodPlayerView"
            r10 = 0
            r7 = r13
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            com.transsion.baseui.music.MusicFloatManager r7 = r14.b()
            java.lang.String r7 = r7.r()
            java.lang.String r3 = ak.k.k(r3)
            int r3 = r3.hashCode()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r7, r3)
            if (r3 == 0) goto L_0x0107
            r11 = 4
            r12 = 0
            java.lang.String r8 = "LongVodPlayerView"
            java.lang.String r9 = "music 是同一个音乐"
            r10 = 0
            r7 = r13
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            r3 = r4
            goto L_0x0123
        L_0x0107:
            r11 = 4
            r12 = 0
            java.lang.String r8 = "LongVodPlayerView"
            java.lang.String r9 = "music 是不同的音乐"
            r10 = 0
            r7 = r13
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            if (r15 == 0) goto L_0x0117
            r15.stop()
        L_0x0117:
            if (r15 == 0) goto L_0x011c
            r15.reset()
        L_0x011c:
            r7 = 0
            r0.f57159s = r7
            goto L_0x0122
        L_0x0121:
            r15 = r5
        L_0x0122:
            r3 = r6
        L_0x0123:
            com.transsion.videofloat.manager.a0 r7 = com.transsion.videofloat.manager.a0.f70040a
            if (r1 != 0) goto L_0x012a
            java.lang.String r8 = ""
            goto L_0x012b
        L_0x012a:
            r8 = r1
        L_0x012b:
            com.transsion.player.orplayer.g r7 = r7.b(r8)
            if (r7 != 0) goto L_0x0135
            if (r3 == 0) goto L_0x0135
            r3 = r6
            goto L_0x0136
        L_0x0135:
            r3 = r4
        L_0x0136:
            r0.F = r3
            lg.a$a r8 = lg.a.f27369a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "initPayer, tag:"
            r9.append(r10)
            r9.append(r1)
            java.lang.String r1 = ", isNewPlayer:"
            r9.append(r1)
            r9.append(r3)
            java.lang.String r1 = r9.toString()
            java.lang.String r3 = "LongVodPlayerView"
            r8.c(r3, r1, r6)
            java.lang.String r1 = "orLongVodPlayerBg"
            if (r15 == 0) goto L_0x0180
            r12 = 4
            r13 = 0
            java.lang.String r9 = "LongVodPlayerView"
            java.lang.String r10 = "initPayer, 音乐播放器复用"
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            com.transsion.player.ui.longvideo.a r3 = r0.f57131e
            com.transsion.player.ui.ORPlayerView r7 = r0.V
            kotlin.jvm.internal.Intrinsics.e(r7)
            r3.setExistPlayer(r2, r15, r7)
            ho.j r2 = r0.f57123a
            android.view.View r2 = r2.f61789l
            kotlin.jvm.internal.Intrinsics.g(r2, r1)
            jg.c.g(r2)
            com.transsion.player.ui.longvideo.a r1 = r0.f57131e
            r1.play()
            goto L_0x01b1
        L_0x0180:
            if (r7 == 0) goto L_0x01a7
            java.lang.String r3 = "initPayer, float播放器复用"
            java.lang.String[] r10 = new java.lang.String[]{r3}
            r12 = 4
            r13 = 0
            java.lang.String r9 = "LongVodPlayerView"
            r11 = 0
            lg.a.C0299a.r(r8, r9, r10, r11, r12, r13)
            ho.j r3 = r0.f57123a
            android.view.View r3 = r3.f61789l
            kotlin.jvm.internal.Intrinsics.g(r3, r1)
            jg.c.g(r3)
            r0.f57143k = r6
            com.transsion.player.ui.longvideo.a r1 = r0.f57131e
            com.transsion.player.ui.ORPlayerView r3 = r0.V
            kotlin.jvm.internal.Intrinsics.e(r3)
            r1.setExistPlayer(r2, r7, r3)
            goto L_0x01b1
        L_0x01a7:
            com.transsion.player.ui.longvideo.a r1 = r0.f57131e
            com.transsion.player.ui.ORPlayerView r3 = r0.V
            kotlin.jvm.internal.Intrinsics.e(r3)
            r1.initLongVodPlayer(r2, r3)
        L_0x01b1:
            ox.b$a r1 = ox.b.f76203a
            ox.b r1 = r1.c()
            ox.b.C0836b.a(r1, r4, r6, r5)
            com.transsion.player.ui.longvideo.a r1 = r0.f57131e
            com.transsion.player.longvideo.ui.LongVodPlayerView$k r2 = r0.N0
            r1.addPlayerListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.ui.LongVodPlayerView.W0(java.lang.String, go.a):void");
    }

    /* access modifiers changed from: private */
    public static final void W1(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.x0();
    }

    private final void X0() {
        SecondariesSeekBar secondariesSeekBar = this.f57123a.f61785h.f61822t;
        Intrinsics.g(secondariesSeekBar, "seekBarLand");
        Y0(secondariesSeekBar);
        SecondariesSeekBar secondariesSeekBar2 = this.f57123a.f61786i.f61842n;
        Intrinsics.g(secondariesSeekBar2, "seekBarMiddle");
        Y0(secondariesSeekBar2);
    }

    private final FragmentActivity X1() {
        FragmentActivity fragmentActivity;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null || fragmentActivity.isDestroyed() || fragmentActivity.isFinishing()) {
            return null;
        }
        return fragmentActivity;
    }

    private final void Y0(SecondariesSeekBar secondariesSeekBar) {
        secondariesSeekBar.setOnSeekBarChangeListener(new f(this, new Ref.LongRef()));
    }

    private final void Y1() {
        t1 unused = k.d(this.f57168w0, (CoroutineContext) null, (CoroutineStart) null, new LongVodPlayerView$saveUGCVideoHistory$1(this, (Continuation<? super LongVodPlayerView$saveUGCVideoHistory$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void Z0() {
        String str;
        go.a aVar = this.K;
        if (aVar == null || !aVar.w()) {
            mo.b currentVideoFormat = this.f57131e.getCurrentVideoFormat();
            this.f57152o0 = currentVideoFormat;
            if (currentVideoFormat != null && currentVideoFormat.c() > 0) {
                this.f57134f0.f(String.valueOf(currentVideoFormat.c()));
            }
            a.C0299a.f(lg.a.f27369a, TAG, "onPrepareInitBitrate, curVideoFormat = " + this.f57152o0, false, 4, (Object) null);
            Integer num = null;
            if (this.f57152o0 != null && !this.f57156q0.isEmpty()) {
                mo.d dVar = this.f57150n0;
                if (dVar != null) {
                    mo.b[] b11 = dVar.b();
                    int length = b11.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            break;
                        }
                        mo.b bVar = b11[i11];
                        mo.b bVar2 = this.f57152o0;
                        if (bVar2 != null) {
                            str = bVar2.d();
                        } else {
                            str = null;
                        }
                        if (Intrinsics.c(str, bVar.d())) {
                            this.f57123a.f61785h.f61823u.setText(bVar.c() + "P");
                            c0 c0Var = this.W;
                            if (c0Var != null) {
                                c0Var.L(bVar.c() + "P");
                            }
                        } else {
                            i11++;
                        }
                    }
                }
                for (go.b bVar3 : this.f57156q0) {
                    String d11 = bVar3.d();
                    mo.b bVar4 = this.f57152o0;
                    Intrinsics.e(bVar4);
                    if (Intrinsics.c(d11, bVar4.c() + "P")) {
                        bVar3.f(true);
                    }
                }
            }
            ok.c cVar = ok.c.f62876a;
            String classTag = getClassTag();
            mo.b bVar5 = this.f57152o0;
            if (bVar5 != null) {
                num = Integer.valueOf(bVar5.c());
            }
            cVar.a(classTag + " --> initStreamResolution() --> 流媒体开始播放 --> curVideoFormat.height = " + num);
        }
    }

    /* access modifiers changed from: private */
    public static final ScreenRotationHelper Z1(LongVodPlayerView longVodPlayerView) {
        Context context = longVodPlayerView.getContext();
        Intrinsics.g(context, "getContext(...)");
        return new ScreenRotationHelper(context, new LongVodPlayerView$screenHelper$2$1(longVodPlayerView), new LongVodPlayerView$screenHelper$2$2(longVodPlayerView));
    }

    private final void a1(ViewGroup viewGroup) {
        if (!n1()) {
            Group group = this.f57123a.f61785h.f61810h;
            Intrinsics.g(group, "groupControlPk");
            jg.c.g(group);
            return;
        }
        ho.j jVar = this.f57123a;
        String str = this.f57141j;
        List list = this.f57172y0;
        if (list == null) {
            Intrinsics.z("dubs");
            list = null;
        }
        LongVodSubtitleHelper longVodSubtitleHelper = new LongVodSubtitleHelper(jVar, str, list, new g(this), new m0(this), false, 32, (DefaultConstructorMarker) null);
        longVodSubtitleHelper.j0(com.transsion.baselib.helper.d.f52517a.d());
        longVodSubtitleHelper.f0(viewGroup);
        this.f57130d0 = longVodSubtitleHelper;
    }

    private final void a2(boolean z10, LongVodUiType longVodUiType) {
        int i11;
        u uVar;
        ViewGroup viewGroup;
        LocalUiType localUiType;
        int i12 = 0;
        if (longVodUiType == LongVodUiType.LAND) {
            this.f57123a.f61787j.f61773f.setVisibility(0);
        } else {
            this.f57123a.f61787j.f61773f.setVisibility(8);
        }
        if (k1()) {
            this.f57123a.f61787j.f61773f.setVisibility(8);
        }
        c1();
        com.transsion.player.longvideo.helper.g gVar = this.f57136g0;
        if (gVar != null) {
            gVar.h(longVodUiType);
        }
        LongVodSubtitleHelper longVodSubtitleHelper = this.f57130d0;
        if (longVodSubtitleHelper != null) {
            longVodSubtitleHelper.W(longVodUiType);
        }
        com.transsion.player.longvideo.helper.c cVar = this.f57140i0;
        if (cVar != null) {
            cVar.c(longVodUiType);
        }
        d2();
        c0 c0Var = this.W;
        if (c0Var != null) {
            if (longVodUiType == LongVodUiType.MIDDLE) {
                localUiType = LocalUiType.MIDDLE;
            } else {
                localUiType = LocalUiType.LAND;
            }
            c0Var.l(localUiType);
        }
        ViewGroup.LayoutParams layoutParams = this.f57123a.f61784g.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        com.transsion.postdetail.util.o orientationEventListener = getOrientationEventListener();
        if (orientationEventListener != null) {
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
            int b11 = orientationEventListener.b((Activity) context);
            if (orientationEventListener.a() != b11) {
                orientationEventListener.c(b11);
            }
        }
        ViewGroup.LayoutParams layoutParams2 = this.f57123a.f61794q.getLayoutParams();
        Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
        if (z10) {
            bVar.f9212l = 0;
            bVar.I = "0";
            bVar2.f9206i = -1;
            bVar2.bottomMargin = dk.a.b(80);
        } else {
            bVar.I = "h,16:9";
            bVar.f9212l = -1;
            bVar2.f9206i = this.f57123a.f61784g.getId();
            bVar2.bottomMargin = 0;
            this.f57123a.f61785h.f61814l.setSelected(false);
        }
        ConstraintLayout b12 = this.f57123a.f61785h.getRoot();
        Intrinsics.g(b12, "getRoot(...)");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        b12.setVisibility(i11);
        ConstraintLayout b13 = this.f57123a.f61786i.getRoot();
        Intrinsics.g(b13, "getRoot(...)");
        if (z10) {
            i12 = 8;
        }
        b13.setVisibility(i12);
        Log.e(TAG, "screenUIChange  fullScreen:" + z10 + "  rotation:" + getRotation());
        if (z10) {
            if (this.f57133f == null) {
                ViewParent parent = getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                this.f57133f = viewGroup;
            }
            ViewGroup viewGroup2 = this.O;
            if (viewGroup2 != null) {
                Intrinsics.e(viewGroup2);
            } else {
                Context context2 = getContext();
                Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
                viewGroup2 = (ViewGroup) ((Activity) context2).findViewById(16908290);
            }
            L1();
            viewGroup2.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            ViewGroup viewGroup3 = this.f57133f;
            if (viewGroup3 != null) {
                L1();
                viewGroup3.addView(this);
            }
        }
        if (n2() && (uVar = this.f57138h0) != null) {
            uVar.C(z10);
        }
        this.f57123a.f61781d.setVisibility(8);
        boolean z11 = this.E0;
        PlaybackInterceptionManager playbackInterceptionManager = this.C0;
        if (playbackInterceptionManager != null) {
            playbackInterceptionManager.M(longVodUiType, this.f57123a);
        }
        if (z11) {
            post(new q0(this));
        }
    }

    private final void b0(FragmentActivity fragmentActivity, FrameLayout frameLayout) {
        f0();
        Context context = frameLayout.getContext();
        Intrinsics.g(context, "getContext(...)");
        LongVodTvProPanelView longVodTvProPanelView = new LongVodTvProPanelView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        frameLayout.removeAllViews();
        frameLayout.addView(longVodTvProPanelView, new FrameLayout.LayoutParams(-1, -1));
        jg.c.k(frameLayout);
        this.F0 = frameLayout;
        this.G0 = longVodTvProPanelView;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        longVodTvProPanelView.bind(supportFragmentManager, this.f57141j, new j0(this));
    }

    /* access modifiers changed from: private */
    public static final Unit b1(LongVodPlayerView longVodPlayerView, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "it");
        Function1 function1 = longVodPlayerView.f57170x0;
        if (function1 != null) {
            function1.invoke(dubsInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void b2(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.u2(true);
    }

    public static /* synthetic */ void backClick$default(LongVodPlayerView longVodPlayerView, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        longVodPlayerView.backClick(z10, z11);
    }

    /* access modifiers changed from: private */
    public static final Unit c0(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.y0();
        return Unit.f74408a;
    }

    private final void c1() {
        int i11;
        com.transsion.player.longvideo.helper.j jVar;
        View view = this.T;
        if (view != null) {
            Intrinsics.e(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            LongVodUiType longVodUiType = this.f57149n;
            LongVodUiType longVodUiType2 = LongVodUiType.LAND;
            int i12 = 0;
            if (longVodUiType == longVodUiType2) {
                i11 = a0.a(72.0f);
            } else {
                i11 = 0;
            }
            bVar.bottomMargin = i11;
            if (this.f57149n == longVodUiType2 && (jVar = this.f57132e0) != null) {
                i12 = jVar.a();
            }
            bVar.setMarginStart(i12);
            View view2 = this.T;
            Intrinsics.e(view2);
            view2.setLayoutParams(bVar);
        }
    }

    private final void c2() {
        Map e11;
        Map e12;
        LongVodSubtitleHelper longVodSubtitleHelper = this.f57130d0;
        if (longVodSubtitleHelper != null) {
            c0 c0Var = this.W;
            if (!(c0Var == null || (e12 = c0Var.e()) == null)) {
                e12.clear();
            }
            c0 c0Var2 = this.W;
            if (c0Var2 != null && (e11 = c0Var2.e()) != null) {
                e11.putAll(longVodSubtitleHelper.M());
            }
        }
    }

    /* access modifiers changed from: private */
    public final void d0(boolean z10) {
        LongVodUiType longVodUiType;
        String str;
        LongVodUiType longVodUiType2 = this.f57149n;
        LongVodUiType longVodUiType3 = this.f57151o;
        boolean z11 = this.C;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("旋转to竖屏: ");
        sb2.append(z10);
        sb2.append("，curUiType：");
        sb2.append(longVodUiType2);
        sb2.append("，curUiRation: ");
        sb2.append(longVodUiType3);
        sb2.append(", resume:");
        sb2.append(z11);
        if (!this.f57123a.f61785h.f61814l.isSelected()) {
            if (z10) {
                longVodUiType = LongVodUiType.MIDDLE;
            } else {
                longVodUiType = LongVodUiType.LAND;
            }
            if (!this.C || this.f57151o == longVodUiType || longVodUiType == this.f57149n) {
                this.f57151o = longVodUiType;
                return;
            }
            this.f57151o = longVodUiType;
            hj.i iVar = hj.i.f61672a;
            if (longVodUiType == LongVodUiType.LAND) {
                str = "land";
            } else {
                str = "port";
            }
            iVar.t("auto_screen", MapsKt.f(new Pair("orientation", str)));
            if (z10) {
                J1();
                backClick$default(this, false, false, 2, (Object) null);
                return;
            }
            n0();
        }
    }

    private final void d1() {
        c0 c0Var;
        ConstraintLayout b11 = this.f57123a.f61785h.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        jg.c.g(b11);
        if (this.f57139i != LongVodContentType.SUBJECT) {
            AppCompatTextView appCompatTextView = this.f57123a.f61787j.f61770c;
            Intrinsics.g(appCompatTextView, "tvDownloadView");
            jg.c.k(appCompatTextView);
        }
        this.f57132e0 = new com.transsion.player.longvideo.helper.j(this.f57123a);
        LiveData b12 = getConfigViewModel().b();
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        b12.j((FragmentActivity) context, new l(new f0(this)));
        LiveData b13 = getSpeedViewModel().b();
        Context context2 = getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        b13.j((FragmentActivity) context2, new l(new g0(this)));
        post(new i0(this));
        if (n1() || k1()) {
            this.W = new c0();
            if (k1() && (c0Var = this.W) != null) {
                c0Var.E("music_play");
            }
        }
        c0 c0Var2 = this.W;
        if (c0Var2 != null) {
            c0Var2.g();
        }
        c0 c0Var3 = this.W;
        if (c0Var3 != null) {
            c0Var3.I(this.f57131e);
        }
        if (k1()) {
            this.f57123a.f61787j.f61773f.setVisibility(8);
        }
    }

    private final void d2() {
        boolean z10;
        AppCompatTextView appCompatTextView = this.f57123a.f61787j.f61777j;
        Intrinsics.g(appCompatTextView, "vdTitle");
        LongVodUiType longVodUiType = this.f57149n;
        LongVodUiType longVodUiType2 = LongVodUiType.MIDDLE;
        int i11 = 0;
        if (longVodUiType != longVodUiType2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            i11 = 8;
        }
        appCompatTextView.setVisibility(i11);
        if (this.f57149n != longVodUiType2 || this.B0) {
            AppCompatImageView appCompatImageView = this.f57123a.f61787j.f61769b;
            Intrinsics.g(appCompatImageView, "ivBack");
            jg.c.k(appCompatImageView);
            return;
        }
        AppCompatImageView appCompatImageView2 = this.f57123a.f61787j.f61769b;
        Intrinsics.g(appCompatImageView2, "ivBack");
        jg.c.h(appCompatImageView2);
    }

    /* access modifiers changed from: private */
    public final void e0(boolean z10, boolean z11) {
        if (z10) {
            f2(z11);
        } else {
            hideBottomController(z11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit e1(LongVodPlayerView longVodPlayerView, go.b bVar) {
        int i11 = b.f57175a[bVar.c().ordinal()];
        if (i11 == 1) {
            Intrinsics.e(bVar);
            longVodPlayerView.u1(bVar);
        } else if (i11 == 2) {
            Intrinsics.e(bVar);
            longVodPlayerView.y1(bVar);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void e2() {
        go.c cVar;
        String a11;
        if (this.f57157r == 0 && (cVar = this.U) != null && (a11 = cVar.a()) != null) {
            Long.parseLong(a11);
        }
    }

    private final void f0() {
        LongVodTvProPanelView longVodTvProPanelView = this.G0;
        if (longVodTvProPanelView != null) {
            longVodTvProPanelView.destroyWebFragment();
        }
        FrameLayout frameLayout = this.F0;
        if (frameLayout != null) {
            frameLayout.removeView(this.G0);
        }
        FrameLayout frameLayout2 = this.F0;
        if (frameLayout2 != null) {
            jg.c.g(frameLayout2);
        }
        this.G0 = null;
        this.F0 = null;
    }

    /* access modifiers changed from: private */
    public static final Unit f1(LongVodPlayerView longVodPlayerView, Float f11) {
        Intrinsics.e(f11);
        longVodPlayerView.setSpeed(f11.floatValue());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void f2(boolean z10) {
        int i11;
        if (!this.f57165v && com.blankj.utilcode.util.c.l()) {
            boolean z11 = true;
            int i12 = 8;
            if (this.f57123a.f61785h.f61814l.isSelected()) {
                AppCompatTextView appCompatTextView = this.f57123a.f61785h.f61814l;
                Intrinsics.g(appCompatTextView, "ivLock");
                AppCompatTextView appCompatTextView2 = this.f57123a.f61785h.f61814l;
                Intrinsics.g(appCompatTextView2, "ivLock");
                if (appCompatTextView2.getVisibility() != 0) {
                    z11 = false;
                }
                if (!z11) {
                    i12 = 0;
                }
                appCompatTextView.setVisibility(i12);
                return;
            }
            AppCompatTextView appCompatTextView3 = this.f57123a.f61785h.f61814l;
            Intrinsics.g(appCompatTextView3, "ivLock");
            appCompatTextView3.setVisibility(0);
            if (z10) {
                hideBottomController(false);
            } else {
                this.P.removeCallbacks(this.P0);
            }
            ConstraintLayout constraintLayout = this.f57123a.f61785h.f61806d;
            Intrinsics.g(constraintLayout, "clBottomControl");
            constraintLayout.setVisibility(0);
            ConstraintLayout b11 = this.f57123a.f61785h.f61805c.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            b11.setVisibility(0);
            if (getPkStyle() && n1()) {
                Group group = this.f57123a.f61785h.f61810h;
                Intrinsics.g(group, "groupControlPk");
                group.setVisibility(0);
            }
            ConstraintLayout b12 = this.f57123a.f61787j.getRoot();
            Intrinsics.g(b12, "getRoot(...)");
            b12.setVisibility(0);
            a.b bVar = this.f57128c0;
            if (bVar != null) {
                bVar.g(true);
            }
            View view = this.f57123a.f61785h.f61818p;
            Intrinsics.g(view, "landGradientTop");
            view.setVisibility(0);
            View view2 = this.f57123a.f61785h.f61817o;
            Intrinsics.g(view2, "landGradientBottom");
            view2.setVisibility(0);
            AppCompatTextView appCompatTextView4 = this.f57123a.f61785h.f61827y;
            Intrinsics.g(appCompatTextView4, "tvPlayNext");
            if (this.D) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            appCompatTextView4.setVisibility(i11);
            View view3 = this.f57123a.f61786i.f61839k;
            Intrinsics.g(view3, "middleGradientTop");
            view3.setVisibility(0);
            LinearLayout linearLayout = this.f57123a.f61786i.f61837i;
            Intrinsics.g(linearLayout, "llMiddleBottomController");
            linearLayout.setVisibility(0);
            View view4 = this.f57123a.f61786i.f61838j;
            Intrinsics.g(view4, "middleGradientBottom");
            view4.setVisibility(0);
            R1();
            N1();
            View findViewById = findViewById(16908299);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final com.transsion.player.longvideo.ui.dialog.a g0(LongVodPlayerView longVodPlayerView) {
        Context context = longVodPlayerView.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (com.transsion.player.longvideo.ui.dialog.a) new v0((y0) (FragmentActivity) context).a(com.transsion.player.longvideo.ui.dialog.a.class);
    }

    /* access modifiers changed from: private */
    public static final void g1(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.G1();
    }

    static /* synthetic */ void g2(LongVodPlayerView longVodPlayerView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        longVodPlayerView.f2(z10);
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = LongVodPlayerView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final com.transsion.player.longvideo.ui.dialog.a getConfigViewModel() {
        return (com.transsion.player.longvideo.ui.dialog.a) this.f57146l0.getValue();
    }

    private final com.transsion.player.longvideo.helper.i getLocalVideoLandForwardViewControl() {
        View inflate;
        if (this.Q == null && (inflate = this.f57123a.f61785h.F.inflate()) != null) {
            ho.c a11 = ho.c.a(inflate);
            Intrinsics.g(a11, "bind(...)");
            this.Q = new com.transsion.player.longvideo.helper.i(a11);
        }
        return this.Q;
    }

    private final q1 getLocalVideoMiddleForwardViewControl() {
        View inflate;
        if (this.R == null && (inflate = this.f57123a.f61786i.f61845q.inflate()) != null) {
            ho.c a11 = ho.c.a(inflate);
            Intrinsics.g(a11, "bind(...)");
            this.R = new q1(a11);
        }
        return this.R;
    }

    private final com.transsion.postdetail.util.o getOrientationEventListener() {
        return (com.transsion.postdetail.util.o) this.T0.getValue();
    }

    private final int getPendingIntentFlag() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    private final boolean getPkStyle() {
        return ((Boolean) this.f57166v0.getValue()).booleanValue();
    }

    /* access modifiers changed from: private */
    public final long getPlayTimeoutStream() {
        return ((Number) this.f57164u0.getValue()).longValue();
    }

    private final Map<String, String> getReportNextMap() {
        String str;
        Pair pair = new Pair("module_name", "play_next");
        go.a aVar = this.K;
        String str2 = null;
        if (aVar != null) {
            str = aVar.o();
        } else {
            str = null;
        }
        Pair pair2 = new Pair("subject_id", str);
        go.a aVar2 = this.K;
        if (aVar2 != null) {
            str2 = aVar2.q();
        }
        return MapsKt.l(pair, pair2, TuplesKt.a("ops", str2));
    }

    private final int getResolutionPanelTargetWidth() {
        return ((Number) this.f57125b.getValue()).intValue();
    }

    private final ScreenRotationHelper getScreenHelper() {
        return (ScreenRotationHelper) this.K0.getValue();
    }

    private final com.transsion.postdetail.ui.dialog.o getSpeedViewModel() {
        return (com.transsion.postdetail.ui.dialog.o) this.f57148m0.getValue();
    }

    private final int getTvProDialogMaxHeight() {
        int i11;
        FrameLayout frameLayout = this.J0;
        if (frameLayout != null) {
            i11 = frameLayout.getHeight();
        } else {
            i11 = 0;
        }
        if (i11 > 0) {
            return i11;
        }
        View rootView = getRootView();
        if (rootView == null) {
            return 0;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        rootView.getLocationOnScreen(iArr);
        getLocationOnScreen(iArr2);
        return RangesKt.f(rootView.getHeight() - ((iArr2[1] - iArr[1]) + getHeight()), 0);
    }

    private final String getTvProModuleName() {
        if (this.f57149n == LongVodUiType.LAND) {
            return "tv_pro";
        }
        return "tv_pro_dialog";
    }

    private final HashMap<String, String> getTvProReportMap() {
        return MapsKt.j(TuplesKt.a("module_name", getTvProModuleName()), TuplesKt.a(NativeComponentConstants.KEY_COMPONENT_TYPE, "button"));
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailPlayDao getUgcVideoDetailPlayDao() {
        return (UGCVideoDetailPlayDao) this.f57126b0.getValue();
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao getVideoDetailPlayDao() {
        return (VideoDetailPlayDao) this.f57124a0.getValue();
    }

    private final void h0() {
        com.transsion.player.longvideo.helper.g gVar = new com.transsion.player.longvideo.helper.g();
        gVar.c(this.f57141j, this.f57123a);
        this.f57136g0 = gVar;
        this.f57138h0 = new u(this.f57123a, new n0(this));
    }

    /* access modifiers changed from: private */
    public final boolean h1() {
        if (ox.e.f76209a.b().j() || m1()) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void h2() {
        boolean z10;
        go.a aVar = this.K;
        if (aVar != null && aVar.c().length() != 0) {
            go.c cVar = (go.c) CollectionsKt.k0(aVar.j());
            if (cVar != null) {
                z10 = cVar.i();
            } else {
                z10 = false;
            }
            a.C0299a aVar2 = lg.a.f27369a;
            aVar2.c(TAG, "showCoverBg, isMp3:" + z10, true);
            if (this.f57135g == LongVodPageType.TRAILER || z10) {
                AppCompatImageView appCompatImageView = this.f57123a.f61788k;
                Intrinsics.g(appCompatImageView, "orLongVodIvBg");
                jg.c.k(appCompatImageView);
                f.a aVar3 = ej.f.f61182a;
                Context context = getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b l11 = aVar3.m(context).g(aVar.c()).l(aVar.s());
                AppCompatImageView appCompatImageView2 = this.f57123a.f61788k;
                Intrinsics.g(appCompatImageView2, "orLongVodIvBg");
                l11.d(appCompatImageView2);
                return;
            }
            AppCompatImageView appCompatImageView3 = this.f57123a.f61788k;
            Intrinsics.g(appCompatImageView3, "orLongVodIvBg");
            jg.c.g(appCompatImageView3);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i0(LongVodPlayerView longVodPlayerView) {
        Context context = longVodPlayerView.getContext();
        Intrinsics.g(context, "getContext(...)");
        if (!com.transsion.baseui.util.b.a(context)) {
            longVodPlayerView.getScreenHelper().h();
        }
        longVodPlayerView.z0();
        I2(longVodPlayerView, (MotionEvent) null, false, 3, (Object) null);
        return Unit.f74408a;
    }

    private final boolean i1() {
        boolean z10;
        if (this.f57149n == LongVodUiType.LAND && this.f57123a.f61785h.f61807e.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f57142j0 = z10;
        return z10;
    }

    /* access modifiers changed from: private */
    public final void i2(boolean z10) {
        TextView textView;
        int i11;
        int i12;
        if (this.M == null) {
            View inflate = this.f57123a.f61799v.inflate();
            this.M = inflate;
            if (inflate != null) {
                TextView textView2 = (TextView) inflate.findViewById(R$id.tv_fail_left_btn);
                Intrinsics.e(textView2);
                if (z10) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                textView2.setVisibility(i12);
                textView2.setOnClickListener(new a(textView2));
                ((TextView) inflate.findViewById(R$id.tv_fail_right_btn)).setOnClickListener(new l(this));
                ((ImageView) inflate.findViewById(R$id.iv_fail_back)).setOnClickListener(new w(this));
            }
        }
        View view = this.M;
        if (!(view == null || (textView = (TextView) view.findViewById(R$id.tv_fail_title)) == null)) {
            Application a11 = Utils.a();
            if (z10) {
                i11 = R$string.long_vod_load_failed;
            } else {
                i11 = com.tn.lib.widget.R$string.error_load_failed;
            }
            textView.setText(a11.getString(i11));
        }
        w2(false);
        View view2 = this.N;
        if (view2 != null) {
            jg.c.g(view2);
        }
        if (this.f57149n == LongVodUiType.MIDDLE) {
            setPauseViewStatus(false);
        }
        this.f57131e.pause();
        View view3 = this.M;
        if (view3 != null) {
            jg.c.k(view3);
        }
    }

    private final void j0() {
        Navigator.x(TheRouter.c("/download/ugc_my_downloads"), getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final boolean j1() {
        View view = this.M;
        if (view == null || view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    static /* synthetic */ void j2(LongVodPlayerView longVodPlayerView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        longVodPlayerView.i2(z10);
    }

    /* access modifiers changed from: private */
    public final void k0() {
        String str;
        if (this.f57144k0 > 0.0f) {
            o2(false);
            setSpeed(this.f57144k0);
            String str2 = this.f57141j;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.O0;
            go.a aVar = this.K;
            String str3 = null;
            if (aVar != null) {
                str = aVar.o();
            } else {
                str = null;
            }
            go.a aVar2 = this.K;
            if (aVar2 != null) {
                str3 = aVar2.q();
            }
            p.b(str2, elapsedRealtime, str, str3, Float.valueOf(this.f57144k0));
            this.f57144k0 = 0.0f;
        }
    }

    /* access modifiers changed from: private */
    public final boolean k1() {
        if (this.f57135g == LongVodPageType.MUSIC) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void k2(TextView textView, View view) {
        try {
            Result.Companion companion = Result.Companion;
            NetworkUtils.v();
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void l0(boolean z10, boolean z11) {
        long j11;
        c0 c0Var = this.W;
        if (c0Var != null) {
            c0Var.q();
        }
        if (z11) {
            if (this.f57149n == LongVodUiType.MIDDLE) {
                q1 localVideoMiddleForwardViewControl = getLocalVideoMiddleForwardViewControl();
                if (localVideoMiddleForwardViewControl != null) {
                    localVideoMiddleForwardViewControl.e(z10);
                }
            } else {
                com.transsion.player.longvideo.helper.i localVideoLandForwardViewControl = getLocalVideoLandForwardViewControl();
                if (localVideoLandForwardViewControl != null) {
                    localVideoLandForwardViewControl.d(z10);
                }
            }
        }
        if (z10) {
            j11 = RangesKt.j(this.f57161t + ((long) 10000), this.f57157r);
        } else {
            j11 = RangesKt.g(this.f57161t - ((long) 10000), 0);
        }
        this.f57161t = j11;
        this.f57131e.seekTo(j11);
    }

    private final boolean l1() {
        if (!this.H || k1() || this.f57158r0) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void l2(LongVodPlayerView longVodPlayerView, View view) {
        a.b bVar = longVodPlayerView.f57128c0;
        if ((bVar == null || !bVar.b()) && nh.m.f34545a.e()) {
            longVodPlayerView.I1();
        }
    }

    static /* synthetic */ void m0(LongVodPlayerView longVodPlayerView, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        longVodPlayerView.l0(z10, z11);
    }

    /* access modifiers changed from: private */
    public final boolean m1() {
        FrameLayout frameLayout = this.f57123a.f61786i.f61830b;
        Intrinsics.g(frameLayout, "flUGCAutoPlayGroup");
        if (frameLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void m2(LongVodPlayerView longVodPlayerView, View view) {
        backClick$default(longVodPlayerView, false, true, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void n0() {
        View view;
        if (!this.f57131e.isPlaying() && !this.f57131e.isComplete() && !j1() && !this.f57174z0 && !this.B0) {
            if (m1()) {
                y2();
            }
            View view2 = this.N;
            if (view2 != null) {
                Intrinsics.e(view2);
                if (jg.c.i(view2) && (view = this.N) != null) {
                    jg.c.g(view);
                }
            }
        }
        ox.c.f76208a.a();
        this.f57149n = LongVodUiType.LAND;
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        ImmersionBar.with((Activity) fragmentActivity).hideBar(BarHide.FLAG_HIDE_BAR).init();
        fragmentActivity.setRequestedOrientation(6);
        this.f57123a.f61798u.setPadding(0, 0, 0, 0);
        a2(true, this.f57149n);
    }

    private final boolean n1() {
        LongVodPageType longVodPageType = this.f57135g;
        if (longVodPageType == LongVodPageType.STREAM || longVodPageType == LongVodPageType.LOCAL_VIDEO) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean n2() {
        boolean z10;
        go.c cVar;
        u uVar;
        nh.m mVar = nh.m.f34545a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        if (!mVar.h(a11) || (cVar = this.L) == null || !cVar.j() || (uVar = this.f57138h0) == null || !uVar.v()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || this.f57139i != LongVodContentType.UGC_VIDEO_ONLINE) {
            return z10;
        }
        return !com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_UGC_VIDEO_AUTO_PLAY", false);
    }

    private final Intent o0(go.c cVar, String str) {
        String str2;
        DownloadBean d11;
        DownloadBean d12;
        String str3;
        UGCVideo u11;
        UGCVideoBelongToCollection belongToCollection;
        UGCVideo u12;
        Intent intent = new Intent();
        int i11 = b.f57176b[this.f57139i.ordinal()];
        String str4 = null;
        if (i11 == 1) {
            intent.putExtra("path", "/playvideo/music_detail");
            go.a aVar = this.K;
            if (aVar != null) {
                str4 = aVar.o();
            }
            intent.putExtra("id", str4);
            intent.putExtra("isMusicLikedFragment", this.S0);
        } else if (i11 == 2) {
            intent.putExtra("path", "/ugc_video/local_detail");
            go.a aVar2 = this.K;
            if (aVar2 == null || (d12 = aVar2.d()) == null) {
                str2 = null;
            } else {
                str2 = d12.getResourceId();
            }
            intent.putExtra("resource_id", str2);
            go.a aVar3 = this.K;
            if (!(aVar3 == null || (d11 = aVar3.d()) == null)) {
                str4 = d11.getUgcVideoId();
            }
            intent.putExtra("id", str4);
            intent.putExtra("isMusicLikedFragment", this.S0);
        } else if (i11 == 3) {
            intent.putExtra("path", "/ugc_video/detail");
            go.a aVar4 = this.K;
            if (aVar4 == null || (u12 = aVar4.u()) == null) {
                str3 = null;
            } else {
                str3 = u12.getUgcVideoId();
            }
            intent.putExtra("id", str3);
            go.a aVar5 = this.K;
            if (!(aVar5 == null || (u11 = aVar5.u()) == null || (belongToCollection = u11.getBelongToCollection()) == null)) {
                str4 = belongToCollection.getCollectionId();
            }
            intent.putExtra("collection_id", str4);
            intent.putExtra("isMusicLikedFragment", this.S0);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return intent;
    }

    /* access modifiers changed from: private */
    public final void o1(boolean z10) {
        this.f57123a.getRoot().setKeepScreenOn(z10);
    }

    private final void o2(boolean z10) {
        if (!z10) {
            AppCompatTextView appCompatTextView = this.f57123a.f61795r;
            Intrinsics.g(appCompatTextView, "tvPressSpeed");
            appCompatTextView.setVisibility(8);
            return;
        }
        hideBottomController(true);
        x0();
        AppCompatTextView appCompatTextView2 = this.f57123a.f61795r;
        Intrinsics.g(appCompatTextView2, "tvPressSpeed");
        appCompatTextView2.setVisibility(0);
    }

    private final MediaItem p0(go.c cVar) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z10;
        LongVodPageType longVodPageType = this.f57135g;
        LongVodPageType longVodPageType2 = LongVodPageType.MUSIC;
        String str5 = null;
        if (longVodPageType != longVodPageType2) {
            return null;
        }
        go.a aVar = this.K;
        if (aVar != null) {
            str = aVar.t();
        } else {
            str = null;
        }
        go.a aVar2 = this.K;
        if (aVar2 != null) {
            str2 = aVar2.o();
        } else {
            str2 = null;
        }
        go.a aVar3 = this.K;
        if (aVar3 != null) {
            str3 = aVar3.c();
        } else {
            str3 = null;
        }
        PendingIntent q02 = q0(cVar);
        Intent o02 = o0(cVar, "media_music_float_notification");
        MusicFloatManager b11 = MusicFloatManager.f52649h.b();
        go.a aVar4 = this.K;
        if (aVar4 != null) {
            str4 = aVar4.o();
        } else {
            str4 = null;
        }
        String t11 = b11.t(str4);
        if (this.f57135g == longVodPageType2) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str6 = this.f57141j;
        go.a aVar5 = this.K;
        if (aVar5 != null) {
            str5 = aVar5.q();
        }
        return new MediaItem(str, "", str3, (Long) null, (Long) null, (String) null, q02, o02, str2, t11, Boolean.valueOf(z10), str6, (Boolean) null, str5, 4152, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit p1(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.y0();
        return Unit.f74408a;
    }

    static /* synthetic */ void p2(LongVodPlayerView longVodPlayerView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        longVodPlayerView.o2(z10);
    }

    private final PendingIntent q0(go.c cVar) {
        String str;
        Integer num;
        int i11;
        int i12;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        DownloadBean d11;
        DownloadBean d12;
        DownloadBean d13;
        String str7;
        String str8;
        String str9;
        UGCVideo u11;
        UGCVideoBelongToCollection belongToCollection;
        UGCVideo u12;
        UGCVideo u13;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        StringBuilder sb2 = new StringBuilder("oneroom://com.community.oneroom?type=");
        int i13 = b.f57176b[this.f57139i.ordinal()];
        Intent intent = null;
        if (i13 == 1) {
            if (k1()) {
                str = "/playvideo/music_detail";
            } else {
                str = "/movie/detail";
            }
            sb2.append(str);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append("extra_resource_id");
            sb2.append(UrlUtils.EQUAL_MARK);
            sb2.append(cVar.c());
            sb2.append(UrlUtils.AND_MARK);
            sb2.append("subject_type");
            sb2.append(UrlUtils.EQUAL_MARK);
            go.a aVar = this.K;
            if (aVar != null) {
                num = aVar.r();
            } else {
                num = null;
            }
            sb2.append(num);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append("season");
            sb2.append(UrlUtils.EQUAL_MARK);
            go.a aVar2 = this.K;
            if (aVar2 != null) {
                i11 = aVar2.l();
            } else {
                i11 = 0;
            }
            sb2.append(i11);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append("episode");
            sb2.append(UrlUtils.EQUAL_MARK);
            go.a aVar3 = this.K;
            if (aVar3 != null) {
                i12 = aVar3.e();
            } else {
                i12 = 0;
            }
            sb2.append(i12);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append("id");
            sb2.append(UrlUtils.EQUAL_MARK);
            go.a aVar4 = this.K;
            if (aVar4 != null) {
                str2 = aVar4.o();
            } else {
                str2 = null;
            }
            sb2.append(str2);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append("ops");
            sb2.append(UrlUtils.EQUAL_MARK);
            go.a aVar5 = this.K;
            if (aVar5 != null) {
                str3 = aVar5.q();
            } else {
                str3 = null;
            }
            sb2.append(str3);
            sb2.append(UrlUtils.AND_MARK);
        } else if (i13 == 2) {
            sb2.append("/ugc_video/local_detail");
            sb2.append("&resource_id=");
            go.a aVar6 = this.K;
            if (aVar6 == null || (d13 = aVar6.d()) == null) {
                str4 = null;
            } else {
                str4 = d13.getResourceId();
            }
            sb2.append(str4);
            sb2.append("&id=");
            go.a aVar7 = this.K;
            if (aVar7 == null || (d12 = aVar7.d()) == null) {
                str5 = null;
            } else {
                str5 = d12.getUgcVideoId();
            }
            sb2.append(str5);
            sb2.append("&collection_id=");
            go.a aVar8 = this.K;
            if (aVar8 == null || (d11 = aVar8.d()) == null) {
                str6 = null;
            } else {
                str6 = d11.getUgcVideoCollectionId();
            }
            sb2.append(str6);
            sb2.append(UrlUtils.AND_MARK);
        } else if (i13 == 3) {
            sb2.append("/ugc_video/detail");
            sb2.append("&id=");
            go.a aVar9 = this.K;
            if (aVar9 == null || (u13 = aVar9.u()) == null) {
                str7 = null;
            } else {
                str7 = u13.getUgcVideoId();
            }
            sb2.append(str7);
            sb2.append("&collection_id=");
            go.a aVar10 = this.K;
            if (aVar10 == null || (u12 = aVar10.u()) == null) {
                str8 = null;
            } else {
                str8 = u12.getUgcVideoId();
            }
            sb2.append(str8);
            sb2.append(UrlUtils.AND_MARK);
            sb2.append("collection_id");
            sb2.append(UrlUtils.EQUAL_MARK);
            go.a aVar11 = this.K;
            if (aVar11 == null || (u11 = aVar11.u()) == null || (belongToCollection = u11.getBelongToCollection()) == null) {
                str9 = null;
            } else {
                str9 = belongToCollection.getCollectionId();
            }
            sb2.append(str9);
            sb2.append(UrlUtils.AND_MARK);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        sb2.append("extra_page_from");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(this.f57141j);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("is_music_liked_fragment");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(this.S0);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("channel=media_notification&");
        if (iPushProvider != null) {
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            Intent a12 = iPushProvider.a(a11);
            if (a12 != null) {
                a12.addFlags(603979776);
                a12.setData(Uri.parse(sb2.toString()));
                intent = a12;
            }
        }
        return PendingIntent.getActivity(Utils.a(), 0, intent, getPendingIntentFlag());
    }

    private final void q1(boolean z10) {
        int i11;
        int i12;
        ProgressBar progressBar = this.f57123a.f61785h.f61805c.f50334f;
        Intrinsics.g(progressBar, "progressBar");
        int i13 = 8;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        progressBar.setVisibility(i11);
        AppCompatImageView appCompatImageView = this.f57123a.f61785h.f61805c.f50332d;
        Intrinsics.g(appCompatImageView, "ivCenterPause");
        if (!z10) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        appCompatImageView.setVisibility(i12);
        LinearLayout b11 = this.f57123a.f61786i.f61836h.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        if (z10) {
            i13 = 0;
        }
        b11.setVisibility(i13);
        if (z10) {
            AppCompatImageView appCompatImageView2 = this.f57123a.f61785h.f61805c.f50332d;
            Intrinsics.g(appCompatImageView2, "ivCenterPause");
            jg.c.h(appCompatImageView2);
        }
    }

    /* access modifiers changed from: private */
    public static final void q2(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.J2();
    }

    /* access modifiers changed from: private */
    public final void r0() {
        lg.a.f27369a.c(TAG, "onPrepare2PlayVideo, is mobile , pause video", true);
        this.B = true;
        s0();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        if (!com.transsion.baseui.util.b.a(context)) {
            getScreenHelper().l();
        }
        u uVar = this.f57138h0;
        if (uVar != null) {
            uVar.q();
        }
    }

    /* access modifiers changed from: private */
    public final void r1() {
        String str;
        if (this.f57131e.isPlaying() && !this.f57123a.f61785h.f61814l.isSelected()) {
            float d11 = com.transsion.baselib.helper.d.f52517a.d();
            this.f57144k0 = d11;
            this.f57131e.setSpeed(d11 * ((float) 2));
            String str2 = null;
            p2(this, false, 1, (Object) null);
            this.O0 = SystemClock.elapsedRealtime();
            String str3 = this.f57141j;
            go.a aVar = this.K;
            if (aVar != null) {
                str = aVar.o();
            } else {
                str = null;
            }
            go.a aVar2 = this.K;
            if (aVar2 != null) {
                str2 = aVar2.q();
            }
            p.a(str3, str, str2, Float.valueOf(this.f57144k0));
        }
    }

    /* access modifiers changed from: private */
    public final void r2(String str) {
        if (this.T == null) {
            this.T = this.f57123a.f61802y.inflate();
            c1();
            View view = this.T;
            Intrinsics.e(view);
            View view2 = this.T;
            Intrinsics.e(view2);
            this.S = new j1((TextView) view.findViewById(R$id.tv_toast_1), (TextView) view2.findViewById(R$id.tv_toast_2));
        }
        j1 j1Var = this.S;
        if (j1Var != null) {
            j1.i(j1Var, str, 0, 2, (Object) null);
        }
    }

    private final void s0() {
        PlaybackInterceptionManager playbackInterceptionManager;
        this.f57171y = true;
        lg.a.f27369a.c(TAG, "----handlePause, pause video", true);
        setPauseViewStatus(false);
        this.f57131e.pause();
        w2(false);
        if (!this.B && (playbackInterceptionManager = this.C0) != null) {
            playbackInterceptionManager.y(this.K, this.f57123a.f61793p, this.f57149n, (com.transsion.player.longvideo.intercept.d) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void s1(LongVodPlayerView longVodPlayerView) {
        try {
            Result.Companion companion = Result.Companion;
            if (longVodPlayerView.f57131e.isPlaying()) {
                a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "onAdClick resume auto pip", false, 4, (Object) null);
                longVodPlayerView.B2(true);
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void s2(FragmentActivity fragmentActivity) {
        f0();
        LongVodTvProDialog longVodTvProDialog = this.H0;
        if (longVodTvProDialog != null) {
            longVodTvProDialog.dismissAllowingStateLoss();
        }
        LongVodTvProDialog b02 = new LongVodTvProDialog().c0(this.f57141j).d0(getTvProDialogMaxHeight()).b0(new l0(this));
        b02.X(fragmentActivity, "LongVodTvPro");
        this.H0 = b02;
    }

    /* access modifiers changed from: private */
    public final void setPauseViewStatus(boolean z10) {
        this.f57123a.f61785h.f61813k.setTag(Boolean.valueOf(z10));
        this.f57123a.f61786i.f61833e.setTag(Boolean.valueOf(z10));
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, TAG, "setPauseViewStatus playing = " + z10, false, 4, (Object) null);
        if (z10) {
            this.f57123a.f61785h.f61813k.setImageResource(R$mipmap.icon_player_pause);
            this.f57123a.f61785h.f61805c.f50332d.setImageResource(R$drawable.ic_player_pause);
            this.f57123a.f61786i.f61833e.setImageResource(R$mipmap.icon_player_pause);
            return;
        }
        this.f57123a.f61785h.f61813k.setImageResource(R$mipmap.icon_player_play);
        this.f57123a.f61785h.f61805c.f50332d.setImageResource(R$drawable.ic_player_play);
        this.f57123a.f61786i.f61833e.setImageResource(R$mipmap.icon_player_play);
    }

    /* access modifiers changed from: private */
    public final void setPlayerDataSourceAdPrepare(go.c cVar) {
        LinkedHashMap linkedHashMap;
        Integer num;
        Integer num2;
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        this.U = cVar;
        if (cVar.f().length() > 0) {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cookie", cVar.f());
        } else {
            linkedHashMap = null;
        }
        ao.e eVar = new ao.e(String.valueOf(ak.k.k(cVar.h()).hashCode()), cVar.h(), 0, cVar.b(), p0(cVar), 4, (DefaultConstructorMarker) null);
        MusicFloatManager.a aVar = MusicFloatManager.f52649h;
        aVar.b().C(eVar.e());
        aVar.b().B(eVar.i());
        eVar.q(linkedHashMap);
        a.C0299a aVar2 = lg.a.f27369a;
        go.a aVar3 = this.K;
        if (aVar3 != null) {
            num = Integer.valueOf(aVar3.l());
        } else {
            num = null;
        }
        go.a aVar4 = this.K;
        if (aVar4 != null) {
            num2 = Integer.valueOf(aVar4.e());
        } else {
            num2 = null;
        }
        aVar2.c(TAG, "setPlayerDataSourceAdPrepare,  se:" + num + " ep:" + num2 + ", resolution:" + cVar.e() + "，id：" + eVar.e() + ",url:" + cVar.h(), true);
        S1();
        this.f57162t0 = eVar;
        this.f57131e.clearScreen();
        this.f57131e.setDataSource(eVar);
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (a11 = androidx.lifecycle.v.a(appCompatActivity)) != null) {
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new LongVodPlayerView$setPlayerDataSourceAdPrepare$1(this, (Continuation<? super LongVodPlayerView$setPlayerDataSourceAdPrepare$1>) null), 3, (Object) null);
        }
    }

    private final void t0(MotionEvent motionEvent, boolean z10) {
        LongVodUiType longVodUiType = this.f57149n;
        if ((longVodUiType == LongVodUiType.LAND || longVodUiType == LongVodUiType.MIDDLE) && z10 && motionEvent != null) {
            int e11 = y.e() / 3;
            int rawX = (int) motionEvent.getRawX();
            boolean f11 = jg.c.f();
            if (rawX >= 0 && rawX <= e11) {
                m0(this, f11, false, 2, (Object) null);
            } else if (rawX > e11 * 2) {
                m0(this, !f11, false, 2, (Object) null);
            } else {
                s0();
            }
        } else {
            s0();
        }
    }

    /* access modifiers changed from: private */
    public final void t1() {
        View view = this.f57123a.f61789l;
        Intrinsics.g(view, "orLongVodPlayerBg");
        jg.c.g(view);
        if (!u0()) {
            if (!this.A && !this.E) {
                String string = Utils.a().getString(R$string.long_vod_analysing_from);
                String[] stringArray = Utils.a().getResources().getStringArray(R$array.long_vod_analysing_array);
                Intrinsics.g(stringArray, "getStringArray(...)");
                Object y02 = ArraysKt.y0(stringArray, Random.Default);
                r2(string + " [" + y02 + "]");
            }
            E2(0);
            F1();
            if (!this.C) {
                lg.a.f27369a.c(TAG, "----onPrepare2PlayVideo, pause video", true);
                this.f57131e.pause();
                w2(false);
            } else if (!n2() || !this.B) {
                w0();
                lg.a.f27369a.c(TAG, "onPrepare2PlayVideo, play", true);
                this.f57131e.play();
            } else {
                lg.a.f27369a.c(TAG, "----onPrepare2PlayVideo, showMobileDataTips pause", true);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit t2(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.E0 = false;
        longVodPlayerView.H0 = null;
        return Unit.f74408a;
    }

    private final boolean u0() {
        if (this.f57139i != LongVodContentType.UGC_VIDEO_ONLINE) {
            this.f57147m = false;
            FrameLayout frameLayout = this.f57123a.f61786i.f61830b;
            Intrinsics.g(frameLayout, "flUGCAutoPlayGroup");
            jg.c.g(frameLayout);
            return false;
        } else if (this.f57145l || this.f57143k || com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_UGC_VIDEO_AUTO_PLAY", false) || o.f50104a.i()) {
            this.f57147m = false;
            FrameLayout frameLayout2 = this.f57123a.f61786i.f61830b;
            Intrinsics.g(frameLayout2, "flUGCAutoPlayGroup");
            jg.c.g(frameLayout2);
            return false;
        } else {
            this.f57147m = true;
            f2(false);
            FrameLayout frameLayout3 = this.f57123a.f61786i.f61830b;
            Intrinsics.g(frameLayout3, "flUGCAutoPlayGroup");
            jg.c.k(frameLayout3);
            this.f57123a.f61786i.f61835g.setOnClickListener(new k0(this));
            return true;
        }
    }

    private final void u1(go.b bVar) {
        int i11;
        Iterator it = this.f57156q0.iterator();
        while (true) {
            i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            go.b bVar2 = (go.b) it.next();
            if (bVar2.e()) {
                bVar2.f(false);
                break;
            }
        }
        Iterator it2 = this.f57156q0.iterator();
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            int i13 = i12 + 1;
            go.b bVar3 = (go.b) it2.next();
            if (Intrinsics.c(bVar.d(), bVar3.d())) {
                bVar3.f(true);
                this.f57123a.f61785h.f61823u.setText(bVar3.d());
                i11 = i12;
                break;
            }
            i12 = i13;
        }
        lg.a.f27369a.c(TAG, "onResolutionChange, content = " + bVar.d() + ", selectedIndex = " + i11, true);
        go.a aVar = this.K;
        if (aVar != null) {
            c0 c0Var = this.W;
            if (c0Var != null) {
                c0Var.L(bVar.d());
            }
            if (aVar.w()) {
                go.c d11 = this.f57134f0.d(aVar, bVar);
                if (d11 != null) {
                    this.f57134f0.f(d11.e());
                    go.a aVar2 = this.K;
                    if (aVar2 != null) {
                        aVar2.z(this.f57131e.getCurrentPosition());
                    }
                    this.E = true;
                    T1();
                    setPlayerDataSourceAdPrepare(d11);
                    return;
                }
                return;
            }
            mo.d dVar = this.f57150n0;
            if (dVar != null) {
                this.f57131e.changeTrackSelection(dVar, i11);
            }
        }
    }

    private final void u2(boolean z10) {
        FragmentActivity X1 = X1();
        if (X1 != null) {
            hideBottomController(true);
            if (this.f57149n == LongVodUiType.LAND) {
                PlaybackInterceptionManager playbackInterceptionManager = this.C0;
                boolean z11 = false;
                if (playbackInterceptionManager != null) {
                    playbackInterceptionManager.W(false, "LongVodTvPro", ti.n.f63665a.b(), true);
                }
                FrameLayout frameLayout = this.f57123a.f61780c;
                Intrinsics.g(frameLayout, "flLandscapePremium");
                if (this.E0 && Intrinsics.c(this.F0, frameLayout) && this.G0 != null) {
                    z11 = true;
                }
                if (z10 || !z11) {
                    this.E0 = true;
                    LongVodTvProDialog longVodTvProDialog = this.H0;
                    if (longVodTvProDialog != null) {
                        longVodTvProDialog.dismissAllowingStateLoss();
                    }
                    this.H0 = null;
                    b0(X1, frameLayout);
                    return;
                }
                jg.c.k(frameLayout);
            } else if (z10 || !this.E0 || this.H0 == null) {
                this.E0 = true;
                s2(X1);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.y2();
    }

    /* access modifiers changed from: private */
    public static final void v1(LongVodPlayerView longVodPlayerView, go.b bVar) {
        AppCompatActivity appCompatActivity;
        ok.c cVar = ok.c.f62876a;
        String classTag = longVodPlayerView.getClassTag();
        cVar.a(classTag + " --> onResolutionTipFailedFromDialog() --> 分辨率面板开通会员失败，继续激励场景 --> config = " + bVar);
        Context context = longVodPlayerView.getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            longVodPlayerView.s0();
            ResolutionMemberManager resolutionMemberManager = ResolutionMemberManager.f57094a;
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            resolutionMemberManager.h(supportFragmentManager, MemberSource.SOURCE_STREAM_RESOLUTION_DIALOG, longVodPlayerView.K, longVodPlayerView.f57141j, new i(longVodPlayerView, bVar));
        }
    }

    static /* synthetic */ void v2(LongVodPlayerView longVodPlayerView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        longVodPlayerView.u2(z10);
    }

    /* access modifiers changed from: private */
    public final void w0() {
        boolean z10;
        List j11;
        go.c cVar;
        go.a aVar = this.K;
        if (aVar == null || (j11 = aVar.j()) == null || (cVar = (go.c) CollectionsKt.k0(j11)) == null) {
            z10 = false;
        } else {
            z10 = cVar.i();
        }
        if (!z10) {
            AppCompatImageView appCompatImageView = this.f57123a.f61788k;
            Intrinsics.g(appCompatImageView, "orLongVodIvBg");
            jg.c.g(appCompatImageView);
        }
    }

    /* access modifiers changed from: private */
    public static final void w1(LongVodPlayerView longVodPlayerView) {
        AppCompatActivity appCompatActivity;
        ok.c cVar = ok.c.f62876a;
        String classTag = longVodPlayerView.getClassTag();
        cVar.a(classTag + " --> onResolutionTipFailedFromMemberTipView() --> 右下角提示开通会员失败，继续激励场景");
        Context context = longVodPlayerView.getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            longVodPlayerView.s0();
            ResolutionMemberManager resolutionMemberManager = ResolutionMemberManager.f57094a;
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            resolutionMemberManager.h(supportFragmentManager, MemberSource.SOURCE_STREAM_RESOLUTION_DIALOG, longVodPlayerView.K, longVodPlayerView.f57141j, new j(longVodPlayerView));
        }
    }

    /* access modifiers changed from: private */
    public final void w2(boolean z10) {
        if (this.f57167w != z10) {
            this.f57167w = z10;
            if (!z10) {
                a.C0299a.f(lg.a.f27369a, TAG, "showVideoLoading gone", false, 4, (Object) null);
                q1(false);
            } else if (!this.f57169x) {
                K1();
                q1(true);
                a.C0299a.f(lg.a.f27369a, TAG, "showVideoLoading visible", false, 4, (Object) null);
            }
        }
    }

    private final void x0() {
        if (!this.f57165v) {
            ConstraintLayout b11 = this.f57123a.f61787j.getRoot();
            Intrinsics.g(b11, "getRoot(...)");
            b11.setVisibility(8);
        }
        a.b bVar = this.f57128c0;
        if (bVar != null) {
            bVar.g(false);
        }
        AppCompatTextView appCompatTextView = this.f57123a.f61785h.f61814l;
        Intrinsics.g(appCompatTextView, "ivLock");
        appCompatTextView.setVisibility(8);
        ConstraintLayout constraintLayout = this.f57123a.f61785h.f61806d;
        Intrinsics.g(constraintLayout, "clBottomControl");
        constraintLayout.setVisibility(8);
        ConstraintLayout b12 = this.f57123a.f61785h.f61805c.getRoot();
        Intrinsics.g(b12, "getRoot(...)");
        b12.setVisibility(8);
        Group group = this.f57123a.f61785h.f61810h;
        Intrinsics.g(group, "groupControlPk");
        group.setVisibility(8);
        AppCompatTextView appCompatTextView2 = this.f57123a.f61785h.f61827y;
        Intrinsics.g(appCompatTextView2, "tvPlayNext");
        appCompatTextView2.setVisibility(8);
        View view = this.f57123a.f61785h.f61818p;
        Intrinsics.g(view, "landGradientTop");
        view.setVisibility(8);
        View view2 = this.f57123a.f61785h.f61817o;
        Intrinsics.g(view2, "landGradientBottom");
        view2.setVisibility(8);
        View view3 = this.f57123a.f61786i.f61839k;
        Intrinsics.g(view3, "middleGradientTop");
        view3.setVisibility(8);
        View view4 = this.f57123a.f61786i.f61838j;
        Intrinsics.g(view4, "middleGradientBottom");
        view4.setVisibility(8);
        LinearLayout linearLayout = this.f57123a.f61786i.f61837i;
        Intrinsics.g(linearLayout, "llMiddleBottomController");
        linearLayout.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final void x1() {
        ConstraintLayout b11 = this.f57123a.f61787j.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        if (b11.getVisibility() == 0) {
            a.C0299a.f(lg.a.f27369a, TAG, "onSingleTap hideBottomController ", false, 4, (Object) null);
            hideBottomController(true);
            return;
        }
        a.C0299a.f(lg.a.f27369a, TAG, "onSingleTap showBottomController ", false, 4, (Object) null);
        g2(this, false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final com.transsion.postdetail.ui.dialog.o x2(LongVodPlayerView longVodPlayerView) {
        Context context = longVodPlayerView.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (com.transsion.postdetail.ui.dialog.o) new v0((y0) (FragmentActivity) context).a(com.transsion.postdetail.ui.dialog.o.class);
    }

    private final void y0() {
        this.E0 = false;
        f0();
        LongVodTvProDialog longVodTvProDialog = this.H0;
        if (longVodTvProDialog != null) {
            longVodTvProDialog.dismissAllowingStateLoss();
        }
        this.H0 = null;
    }

    private final void y1(go.b bVar) {
        Float t11 = StringsKt.t(bVar.d());
        if (t11 != null) {
            this.f57131e.setSpeed(t11.floatValue());
        }
    }

    /* access modifiers changed from: private */
    public final void y2() {
        z0();
        t1();
    }

    private final void z0() {
        this.f57145l = true;
        this.f57147m = false;
        FrameLayout frameLayout = this.f57123a.f61786i.f61830b;
        Intrinsics.g(frameLayout, "flUGCAutoPlayGroup");
        jg.c.g(frameLayout);
    }

    private final void z1() {
        a.b bVar = this.f57128c0;
        if (bVar != null) {
            bVar.f(this.K);
        }
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao z2() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    public final void backClick(boolean z10, boolean z11) {
        com.transsion.player.longvideo.intercept.c cVar;
        if (this.E0) {
            y0();
            return;
        }
        LongVodUiType longVodUiType = this.f57149n;
        LongVodUiType longVodUiType2 = LongVodUiType.MIDDLE;
        boolean z12 = false;
        if (longVodUiType != longVodUiType2) {
            if (longVodUiType == LongVodUiType.LAND) {
                Context context = getContext();
                Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
                Activity activity = (Activity) context;
                ImmersionBar.with(activity).hideBar(BarHide.FLAG_SHOW_BAR).init();
                activity.setRequestedOrientation(1);
            }
            this.f57123a.f61798u.setPadding(0, 0, 0, 0);
            this.f57149n = longVodUiType2;
            a2(false, longVodUiType2);
        } else if (!z10) {
        } else {
            if (!z11 || (cVar = this.D0) == null || !cVar.k()) {
                a.b bVar = this.f57128c0;
                if (bVar != null) {
                    z12 = bVar.c(FloatActionType.BACK);
                }
                if (!z12) {
                    Context context2 = getContext();
                    Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
                    ((Activity) context2).finish();
                }
            }
        }
    }

    public long currentPosition() {
        return this.f57131e.getCurrentPosition();
    }

    public void exitFullScreen() {
        if (this.f57149n != LongVodUiType.MIDDLE) {
            if (this.f57123a.f61785h.f61814l.isSelected()) {
                this.f57123a.f61785h.f61814l.performClick();
            }
            backClick$default(this, false, false, 2, (Object) null);
        }
    }

    public void floatBack2ExitPage(com.transsion.player.orplayer.g gVar, ORPlayerView oRPlayerView) {
        Intrinsics.h(gVar, "orPlayer");
        Intrinsics.h(oRPlayerView, "playerView");
    }

    public PlaybackInterceptionManager getPlaybackInterceptionManager() {
        return this.C0;
    }

    public com.transsion.player.orplayer.g getPlayer() {
        return this.f57131e.getOrPlayer();
    }

    public ORPlayerView getPlayerView() {
        return this.V;
    }

    public go.c getPlayingStream() {
        return this.U;
    }

    public SimpleSubtitleView getSubtitleView() {
        return this.f57123a.f61797t;
    }

    public ViewGroup getSubtitleViewGroup() {
        return this.f57123a.f61783f;
    }

    public void hasNextEpisode(boolean z10) {
        int i11;
        this.D = z10;
        ConstraintLayout constraintLayout = this.f57123a.f61785h.f61806d;
        Intrinsics.g(constraintLayout, "clBottomControl");
        if (constraintLayout.getVisibility() == 0) {
            AppCompatTextView appCompatTextView = this.f57123a.f61785h.f61827y;
            Intrinsics.g(appCompatTextView, "tvPlayNext");
            if (this.D) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            appCompatTextView.setVisibility(i11);
            N1();
        }
    }

    public void hideBottomController(boolean z10) {
        if (!com.blankj.utilcode.util.c.l()) {
            return;
        }
        if (z10) {
            x0();
        } else if (this.f57131e.isPlaying()) {
            this.P.removeCallbacks(this.P0);
            this.P.postDelayed(this.P0, 3000);
        }
    }

    public void init(String str, LongVodPageType longVodPageType, String str2, FrameLayout frameLayout, ViewGroup viewGroup, List<DubsInfo> list, LongVodContentType longVodContentType) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(longVodPageType, "pageType");
        Intrinsics.h(list, "dubs");
        Intrinsics.h(longVodContentType, "contentType");
        Function0 p11 = l0.f2391a.p();
        boolean z10 = false;
        if (p11 != null && ((Boolean) p11.invoke()).booleanValue()) {
            z10 = true;
        }
        this.H = z10;
        this.f57139i = longVodContentType;
        this.f57141j = str;
        this.f57135g = longVodPageType;
        this.O = frameLayout;
        this.f57172y0 = list;
        this.f57137h = str2;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, TAG, "init,pageName:" + str + ", pageType:" + longVodPageType + " ", false, 4, (Object) null);
        a.C0299a.f(aVar, "premium_p", "LongVodPlayerView --> init(播放器初始化)", false, 4, (Object) null);
        d1();
        A0();
        X0();
        C0();
        com.transsion.player.longvideo.intercept.c cVar = new com.transsion.player.longvideo.intercept.c();
        this.D0 = cVar;
        cVar.j(longVodPageType);
        com.transsion.player.longvideo.intercept.c cVar2 = this.D0;
        if (cVar2 != null) {
            cVar2.i(this);
        }
        com.transsion.player.longvideo.intercept.c cVar3 = this.D0;
        if (cVar3 != null) {
            cVar3.g();
        }
        a1(viewGroup);
        D0();
        com.transsion.postdetail.util.o orientationEventListener = getOrientationEventListener();
        if (orientationEventListener != null) {
            orientationEventListener.enable();
        }
        B0();
        com.transsion.ad.strategy.b.f51585a.c(this);
        com.transsion.mbwidget.d.f55196a.r(new d(this));
    }

    public final void initAdHelper(String str) {
        com.transsion.player.longvideo.intercept.c cVar = this.D0;
        if (cVar != null) {
            cVar.h(str);
        }
    }

    public boolean isPressedPause() {
        return this.f57171y;
    }

    public void onAdClick(AdPlans adPlans) {
        a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "onAdClick stop auto pip", false, 4, (Object) null);
        B2(false);
        postDelayed(new h0(this), 3000);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        if (!com.transsion.baseui.util.b.a(context)) {
            getScreenHelper().h();
        }
    }

    public boolean onBackPressed() {
        if (this.E0) {
            y0();
            return true;
        } else if (this.f57149n != LongVodUiType.MIDDLE) {
            backClick$default(this, false, false, 3, (Object) null);
            return true;
        } else {
            backClick$default(this, false, true, 1, (Object) null);
            return false;
        }
    }

    public void onBackgroundStatusChange(boolean z10) {
        if (z10) {
            lg.a.f27369a.c(TAG, "app退至后台 上报埋点", true);
            if (this.f57131e.isPlaying()) {
                this.C = false;
                if (!k1()) {
                    this.f57131e.pause();
                }
                H1();
            }
            c2();
            c0 c0Var = this.W;
            if (c0Var != null) {
                c0Var.b(true);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        if (!com.transsion.baseui.util.b.a(context)) {
            getScreenHelper().l();
        }
    }

    public void onHandlePause() {
        lg.a.f27369a.c(TAG, "onHandlePause", true);
        this.C = false;
        this.f57171y = true;
        if (!k1()) {
            this.f57131e.pause();
        }
        H1();
    }

    public void onHandlePlay() {
        lg.a.f27369a.c(TAG, "onHandlePlay", true);
        this.C = true;
        if (!this.B) {
            I2(this, (MotionEvent) null, false, 3, (Object) null);
        }
    }

    public void onPageDestroy() {
        this.f57154p0 = true;
        c2();
        lg.a.f27369a.c(TAG, "页面关闭 上报埋点", true);
        c0 c0Var = this.W;
        if (c0Var != null) {
            c0.c(c0Var, false, 1, (Object) null);
        }
        this.f57131e.removePlayerListener(this.N0);
        LongVodSubtitleHelper longVodSubtitleHelper = this.f57130d0;
        if (longVodSubtitleHelper != null) {
            longVodSubtitleHelper.R();
        }
        A2();
        S1();
        com.transsion.ad.strategy.b.f51585a.m(this);
        com.transsion.mbwidget.d.f55196a.r((com.transsion.mbwidget.guide.a) null);
        PlaybackInterceptionManager playbackInterceptionManager = this.C0;
        if (playbackInterceptionManager != null) {
            playbackInterceptionManager.w();
        }
        this.f57123a.f61785h.f61820r.destroy();
        y0();
        com.transsion.player.longvideo.intercept.c cVar = this.D0;
        if (cVar != null) {
            cVar.c();
        }
    }

    public void onPipModeChanged(boolean z10) {
        c0 c0Var = this.W;
        if (c0Var != null) {
            c0Var.D(z10);
        }
    }

    @Deprecated
    public final void onResolutionTipFailedFromDialog(go.b bVar) {
        Intrinsics.h(bVar, XLogUtil.TAG);
        if (!o.f50104a.g() && !ak.g.f50097a.b()) {
            if (!PSActivateManager.f51529a.d()) {
                a.C0299a aVar = lg.a.f27369a;
                String classTag = getClassTag();
                a.C0299a.g(aVar, classTag + " --> onResolutionTipFailedFromDialog() --> 分辨率面板 开通会员失败 后续逻辑 --> 没有激活广告，直接返回", false, 2, (Object) null);
            } else if (yx.a.f77567a.k(MemberSource.SOURCE_STREAM_RESOLUTION_DIALOG)) {
                a.C0299a aVar2 = lg.a.f27369a;
                String classTag2 = getClassTag();
                a.C0299a.g(aVar2, classTag2 + " --> onResolutionTipFailedFromDialog() --> 分辨率 --> 没有开启，直接返回", false, 2, (Object) null);
            } else {
                backClick$default(this, false, false, 3, (Object) null);
                ok.c.f62876a.a("LongVdPlayerConfigDialog --> 横竖屏切换完成");
                postDelayed(new p0(this, bVar), 500);
            }
        }
    }

    public final void onResolutionTipFailedFromMemberTipView() {
        if (!o.f50104a.g() && !ak.g.f50097a.b()) {
            if (!PSActivateManager.f51529a.d()) {
                a.C0299a aVar = lg.a.f27369a;
                String classTag = getClassTag();
                a.C0299a.g(aVar, classTag + " --> onResolutionTipFailedFromDialog() --> 分辨率面板 开通会员失败 后续逻辑 --> 没有激活广告，直接返回", false, 2, (Object) null);
            } else if (yx.a.f77567a.k(MemberSource.SOURCE_STREAM_RESOLUTION_TIP)) {
                a.C0299a aVar2 = lg.a.f27369a;
                String classTag2 = getClassTag();
                a.C0299a.g(aVar2, classTag2 + " --> onResolutionTipFailedFromDialog() --> 右下角 --> 没有开启，直接返回", false, 2, (Object) null);
            } else {
                backClick$default(this, false, false, 3, (Object) null);
                ok.c.f62876a.a("LongVdPlayerConfigDialog --> 横竖屏切换完成");
                postDelayed(new o0(this), 500);
            }
        }
    }

    public void onSaveHistory() {
        if (this.f57135g != LongVodPageType.TRAILER && this.f57159s > 0) {
            go.a aVar = this.K;
            LongVodContentType longVodContentType = this.f57139i;
            if (longVodContentType == LongVodContentType.UGC_VIDEO_ONLINE || longVodContentType == LongVodContentType.UGC_VIDEO_LOCAL) {
                Y1();
            } else {
                t1 unused = k.d(this.f57168w0, (CoroutineContext) null, (CoroutineStart) null, new LongVodPlayerView$onSaveHistory$1(aVar, this, (Continuation<? super LongVodPlayerView$onSaveHistory$1>) null), 3, (Object) null);
            }
        }
    }

    public void onViewPause() {
        PlaybackInterceptionManager playbackInterceptionManager = this.C0;
        if (playbackInterceptionManager != null) {
            playbackInterceptionManager.P();
        }
        lg.a.f27369a.c(TAG, "onViewPause", true);
        this.C = false;
        if (!k1()) {
            this.f57131e.pause();
        }
        H1();
    }

    public void onViewResume() {
        PlaybackInterceptionManager playbackInterceptionManager = this.C0;
        if (playbackInterceptionManager != null) {
            playbackInterceptionManager.Q();
        }
        lg.a.f27369a.c(TAG, "onViewResume", true);
        this.C = true;
        com.transsion.postdetail.util.o orientationEventListener = getOrientationEventListener();
        if (orientationEventListener != null) {
            orientationEventListener.enable();
        }
        if (!this.f57171y && nh.m.f34545a.e() && !ox.c.f76208a.d() && !this.f57174z0 && !this.B0) {
            FrameLayout frameLayout = this.f57123a.f61786i.f61830b;
            Intrinsics.g(frameLayout, "flUGCAutoPlayGroup");
            if (frameLayout.getVisibility() != 0) {
                VideoContentInterceptView videoContentInterceptView = this.f57123a.f61791n;
                Intrinsics.g(videoContentInterceptView, "playbackInterceptView");
                if (videoContentInterceptView.getVisibility() != 0) {
                    PlaybackInterceptAdView playbackInterceptAdView = this.f57123a.f61793p;
                    Intrinsics.g(playbackInterceptAdView, "startInterceptView");
                    if (playbackInterceptAdView.getVisibility() != 0) {
                        this.f57131e.play();
                    }
                }
            }
        }
    }

    public void release() {
        String str;
        int i11 = 0;
        this.I = false;
        if (!k1()) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.c(TAG, "release player", true);
            if (com.transsion.videofloat.manager.a0.f70040a.c(getPlayer())) {
                aVar.c(TAG, "播放器在缓存中，后续要用到，不能release", true);
                this.f57131e.clearSurfaceOnly();
                return;
            }
            com.transsion.player.ui.longvideo.a aVar2 = this.f57131e;
            go.c cVar = this.U;
            if (cVar != null) {
                str = cVar.h();
            } else {
                str = null;
            }
            if (str != null) {
                i11 = str.hashCode();
            }
            aVar2.release(String.valueOf(i11));
            return;
        }
        lg.a.f27369a.c(TAG, "music release clearSurfaceOnly", true);
        this.f57131e.clearSurfaceOnly();
    }

    public void removeNoNetError() {
        K1();
    }

    public void replay() {
        J2();
    }

    public void reset() {
        if (this.F) {
            lg.a.f27369a.c(TAG, "player reset", true);
            this.A = false;
            this.I = false;
            this.f57154p0 = true;
            LongVodSubtitleHelper longVodSubtitleHelper = this.f57130d0;
            if (longVodSubtitleHelper != null) {
                longVodSubtitleHelper.Z();
            }
            com.transsion.player.longvideo.helper.j jVar = this.f57132e0;
            if (jVar != null) {
                jVar.c();
            }
            this.f57131e.reset();
            S1();
            E2(0);
            setPauseViewStatus(false);
        }
    }

    public final void setAudioSelectCallback(Function1<? super DubsInfo, Unit> function1) {
        this.f57170x0 = function1;
    }

    public void setCallback(a.b bVar) {
        Intrinsics.h(bVar, "callback");
        this.f57128c0 = bVar;
        com.transsion.player.longvideo.helper.g gVar = this.f57136g0;
        if (gVar != null) {
            gVar.d(bVar);
        }
    }

    public void setDataSource(go.a aVar) {
        String str;
        String str2;
        String str3;
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        String o11;
        Intrinsics.h(aVar, "bean");
        this.B = false;
        this.I = false;
        this.f57159s = 0;
        u uVar = this.f57138h0;
        if (uVar != null) {
            uVar.E();
        }
        this.B0 = false;
        E2(0);
        PlaybackInterceptionManager playbackInterceptionManager = this.C0;
        if (playbackInterceptionManager != null) {
            playbackInterceptionManager.T(aVar, this.f57123a, this.J0, this.f57141j, new m(this));
        }
        W0(this.f57137h, aVar);
        this.f57172y0 = aVar.a();
        D2();
        a.C0299a.f(lg.a.f27369a, TAG, "setDataSource,  isNewPlayer：" + this.F, false, 4, (Object) null);
        onSaveHistory();
        if (this.K != null) {
            c2();
            c0 c0Var = this.W;
            if (c0Var != null) {
                c0.c(c0Var, false, 1, (Object) null);
            }
            c0 c0Var2 = this.W;
            if (c0Var2 != null) {
                c0Var2.g();
            }
        }
        this.f57154p0 = true;
        this.K = aVar;
        c0 c0Var3 = this.W;
        if (c0Var3 != null) {
            c0Var3.J(aVar.i());
        }
        c0 c0Var4 = this.W;
        if (c0Var4 != null) {
            c0Var4.G(this.S0);
        }
        String i11 = aVar.i();
        this.f57141j = i11;
        ImmScaleView immScaleView = this.f57123a.f61785h.f61816n;
        go.a aVar2 = this.K;
        String str4 = "";
        if (aVar2 == null || (str = aVar2.o()) == null) {
            str = str4;
        }
        immScaleView.setPageParams(i11, str);
        ImmSpeedView immSpeedView = this.f57123a.f61785h.A;
        String str5 = this.f57141j;
        go.a aVar3 = this.K;
        if (!(aVar3 == null || (o11 = aVar3.o()) == null)) {
            str4 = o11;
        }
        immSpeedView.setPageParams(str5, str4);
        ImmScaleView immScaleView2 = this.f57123a.f61785h.f61816n;
        go.a aVar4 = this.K;
        if (aVar4 != null) {
            str2 = aVar4.q();
        } else {
            str2 = null;
        }
        immScaleView2.setOps(str2);
        ImmSpeedView immSpeedView2 = this.f57123a.f61785h.A;
        go.a aVar5 = this.K;
        if (aVar5 != null) {
            str3 = aVar5.q();
        } else {
            str3 = null;
        }
        immSpeedView2.setOps(str3);
        F2(aVar);
        if (this.F) {
            h2();
        }
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (a11 = androidx.lifecycle.v.a(appCompatActivity)) != null) {
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new LongVodPlayerView$setDataSource$2(this, aVar, (Continuation<? super LongVodPlayerView$setDataSource$2>) null), 3, (Object) null);
        }
    }

    public final void setFeedBackVisible(boolean z10) {
        AppCompatTextView appCompatTextView = this.f57123a.f61787j.f61771d;
        Intrinsics.g(appCompatTextView, "tvFeedback");
        jg.c.j(appCompatTextView, z10);
        GradientTextView gradientTextView = this.f57123a.f61787j.f61772e;
        Intrinsics.g(gradientTextView, "tvPro");
        jg.c.j(gradientTextView, z10);
        R1();
        if (!z10) {
            y0();
        }
    }

    public void setFloatIsShow(boolean z10) {
        this.G = z10;
    }

    public void setFragmentId(String str) {
        Intrinsics.h(str, "fragmentId");
        this.J = str;
    }

    public final void setMusicLikedFragment(boolean z10) {
        this.S0 = z10;
    }

    public final void setPortraitPremiumView(FrameLayout frameLayout) {
        this.J0 = frameLayout;
    }

    public void setSpeed(float f11) {
        this.f57131e.setSpeed(f11);
        ImmSpeedView.updateSpeed$default(this.f57123a.f61785h.A, f11, false, 2, (Object) null);
        LongVodSubtitleHelper longVodSubtitleHelper = this.f57130d0;
        if (longVodSubtitleHelper != null) {
            longVodSubtitleHelper.j0(f11);
        }
    }

    public void showNoNetError() {
        j2(this, false, 1, (Object) null);
    }

    public void showReplay() {
        if (!j1()) {
            if (this.f57149n == LongVodUiType.MIDDLE) {
                hideBottomController(true);
            } else {
                f2(false);
            }
            setPauseViewStatus(false);
            M1();
            if (this.N == null) {
                this.N = this.f57123a.f61801x.inflate();
            }
            View view = this.N;
            if (view != null) {
                jg.c.k(view);
            }
            View view2 = this.N;
            if (view2 != null) {
                if (this.f57149n == LongVodUiType.LAND) {
                    this.f57142j0 = false;
                }
                ((TextView) view2.findViewById(R$id.tv_replay)).setOnClickListener(new k(this));
            }
        }
    }

    public final void showResolutionIntercept(go.b bVar, String str) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        Intrinsics.h(bVar, XLogUtil.TAG);
        Intrinsics.h(str, "sceneId");
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (a11 = androidx.lifecycle.v.a(appCompatActivity)) != null) {
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new LongVodPlayerView$showResolutionIntercept$1(this, str, (Continuation<? super LongVodPlayerView$showResolutionIntercept$1>) null), 3, (Object) null);
        }
    }

    public void ugcAutoPause2PlayVideo() {
        FrameLayout frameLayout = this.f57123a.f61786i.f61830b;
        Intrinsics.g(frameLayout, "flUGCAutoPlayGroup");
        if (frameLayout.getVisibility() == 0) {
            FrameLayout frameLayout2 = this.f57123a.f61786i.f61830b;
            Intrinsics.g(frameLayout2, "flUGCAutoPlayGroup");
            jg.c.g(frameLayout2);
            this.f57131e.play();
        }
    }

    public void updateReportId(String str, String str2, String str3) {
        c0 c0Var = this.W;
        if (c0Var != null) {
            c0Var.N(str);
        }
        c0 c0Var2 = this.W;
        if (c0Var2 != null) {
            c0Var2.P(str2);
        }
        c0 c0Var3 = this.W;
        if (c0Var3 != null) {
            c0Var3.O(str3);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LongVodPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LongVodPlayerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f57125b = LazyKt.b(new r0());
        this.f57127c = y.e();
        this.f57129d = y.c();
        this.f57139i = LongVodContentType.SUBJECT;
        LongVodUiType longVodUiType = LongVodUiType.MIDDLE;
        this.f57149n = longVodUiType;
        this.f57151o = longVodUiType;
        this.C = true;
        this.F = true;
        this.H = true;
        this.P = new Handler(Looper.getMainLooper());
        this.f57124a0 = LazyKt.b(new b());
        this.f57126b0 = LazyKt.b(new c());
        this.f57146l0 = LazyKt.b(new d(this));
        this.f57148m0 = LazyKt.b(new e(this));
        this.f57154p0 = true;
        this.f57156q0 = new ArrayList();
        this.f57160s0 = new Handler(Looper.getMainLooper());
        this.f57164u0 = LazyKt.b(new f());
        this.f57166v0 = LazyKt.b(new g());
        this.f57168w0 = o0.a(kotlinx.coroutines.y0.b());
        this.I0 = new LinkedHashSet();
        a.C0299a.f(lg.a.f27369a, "premium_p", "LongVodPlayerView --> init()", false, 4, (Object) null);
        PlaybackInterceptionManager playbackInterceptionManager = new PlaybackInterceptionManager();
        playbackInterceptionManager.R(new h(this));
        this.C0 = playbackInterceptionManager;
        ho.j b11 = ho.j.b(LayoutInflater.from(getContext()), this);
        Intrinsics.g(b11, "inflate(...)");
        this.f57123a = b11;
        ORLongVodPlayerView oRLongVodPlayerView = b11.f61790m;
        Intrinsics.g(oRLongVodPlayerView, "orLongVodView");
        this.f57131e = oRLongVodPlayerView;
        this.f57134f0 = new w();
        setClickable(true);
        h0();
        this.K0 = LazyKt.b(new i(this));
        this.M0 = new c(this);
        this.N0 = new k(this);
        this.P0 = new j(this);
        this.Q0 = new h(this);
        this.R0 = new s0(this);
        this.T0 = LazyKt.b(new t0(this));
    }

    private final void B0() {
    }
}
