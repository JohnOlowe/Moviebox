package com.transsion.videodetail;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.u;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.MemberGuideBannerView;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.bean.GameInfoType;
import com.transsion.commercializationapi.IGameResApi;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.h0;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.publish.api.IPublishApi;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import com.transsion.videodetail.util.StreamFloatManager;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.viewmodel.k0;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import fo.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jx.i;
import jx.j;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import nh.n;
import ox.e;
import sx.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n*\u0002ò\u0001\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0019\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J)\u0010 \u001a\u0004\u0018\u00010\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u0019\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J%\u00100\u001a\b\u0012\u0004\u0012\u00020/0.2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\u001eH\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u000eH\u0002¢\u0006\u0004\b7\u0010\u0011J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\u0005J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u000eH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u0010\u0005J\u000f\u0010C\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010\u0005J\u0019\u0010F\u001a\u00020\u00062\b\b\u0002\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0005J\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0005J\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u0011\u0010O\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0006H\u0002¢\u0006\u0004\bQ\u0010\u0005J\u0017\u0010T\u001a\u00020\u00062\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0006H\u0002¢\u0006\u0004\bV\u0010\u0005J\u0017\u0010W\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bW\u0010\u0016J\u0017\u0010Z\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020XH\u0002¢\u0006\u0004\bZ\u0010[J\u0019\u0010^\u001a\u00020\u00062\b\u0010]\u001a\u0004\u0018\u00010\\H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u00062\u0006\u0010`\u001a\u00020\u0013H\u0002¢\u0006\u0004\ba\u0010\u0016J\u0019\u0010d\u001a\u00020\u00062\b\u0010c\u001a\u0004\u0018\u00010bH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bf\u0010\u0005J\u0017\u0010i\u001a\u00020\u00022\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\\H\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u000eH\u0016¢\u0006\u0004\bm\u0010>J\u000f\u0010n\u001a\u00020\u0006H\u0016¢\u0006\u0004\bn\u0010\u0005J\u000f\u0010o\u001a\u00020\u0006H\u0016¢\u0006\u0004\bo\u0010\u0005J\u000f\u0010p\u001a\u00020\u0006H\u0016¢\u0006\u0004\bp\u0010\u0005J\u000f\u0010q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bq\u0010\u0005J\u000f\u0010s\u001a\u00020rH\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u0006H\u0016¢\u0006\u0004\bu\u0010\u0005J\u0011\u0010w\u001a\u0004\u0018\u00010vH\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u0006H\u0016¢\u0006\u0004\by\u0010\u0005J\u000f\u0010z\u001a\u00020\u0006H\u0016¢\u0006\u0004\bz\u0010\u0005J\u000f\u0010{\u001a\u00020\u0006H\u0016¢\u0006\u0004\b{\u0010\u0005J\r\u0010|\u001a\u00020\u0006¢\u0006\u0004\b|\u0010\u0005J\u0017\u0010~\u001a\u00020\u00062\u0006\u0010}\u001a\u00020\u000eH\u0016¢\u0006\u0004\b~\u0010\u0011J\u000f\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0005J\u0011\u0010\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0001\u0010\u0005J\u0011\u0010\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0001\u0010\u0005J$\u0010\u0001\u001a\u00020\u00062\u0010\u0010\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u0017\u0010\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020\u0013¢\u0006\u0005\b\u0001\u0010\u0016R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R!\u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R!\u0010¡\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010 \u0001R#\u0010¦\u0001\u001a\u0005\u0018\u00010¢\u00018BX\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¨\u0001R\u0019\u0010®\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010­\u0001R\u001b\u0010°\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010¨\u0001R\u0019\u0010²\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b±\u0001\u0010­\u0001R\u0019\u0010´\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0001\u0010­\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¨\u0001R(\u0010¼\u0001\u001a\u00020D8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0005\b»\u0001\u0010GR\u0019\u0010¾\u0001\u001a\u00020D8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¸\u0001R\u0019\u0010À\u0001\u001a\u00020D8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010¸\u0001R\u0019\u0010Â\u0001\u001a\u00020D8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010¸\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010¨\u0001R\u0019\u0010Æ\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010­\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010­\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010Ì\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R#\u0010Ô\u0001\u001a\u0005\u0018\u00010Ð\u00018BX\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R\u0019\u0010×\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010Ú\u0001\u001a\u00020R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\"\u0010Ý\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0019\u0010ß\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010­\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010à\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0019\u0010å\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bä\u0001\u0010Ö\u0001R\u0019\u0010ç\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010Ö\u0001R\u0019\u0010é\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ö\u0001R\u0019\u0010ë\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bê\u0001\u0010Ö\u0001R\u0019\u0010í\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bì\u0001\u0010Ö\u0001R\u0019\u0010î\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010Ö\u0001R\u0019\u0010ï\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010Ö\u0001R\u0019\u0010ñ\u0001\u001a\u00020X8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bð\u0001\u0010Ö\u0001R\u0018\u0010õ\u0001\u001a\u00030ò\u00018\u0002X\u0004¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R\u001a\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R \u0010û\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010(0ø\u00018\u0002X\u0004¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u001c\u0010\u0002\u001a\u0005\u0018\u00010þ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010­\u0001R\u0019\u0010\u0002\u001a\u00020\\8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010¨\u0001R\u0019\u0010\u0002\u001a\u00020\\8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010¨\u0001¨\u0006\u0002"}, d2 = {"Lcom/transsion/videodetail/StreamDetailFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Ljx/i;", "Lyn/a;", "<init>", "()V", "", "a2", "r1", "Lcom/transsion/videodetail/bean/VideoDetailMediaSource;", "episodeMedia", "g1", "(Lcom/transsion/videodetail/bean/VideoDetailMediaSource;)V", "a1", "", "isAudioTracksChange", "O1", "(Z)V", "n2", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "w2", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "u1", "u2", "subject", "d2", "B1", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "history", "", "episodeMediaList", "m1", "(Lcom/transsion/baselib/db/video/VideoDetailPlayBean;Ljava/util/List;)Lcom/transsion/videodetail/bean/VideoDetailMediaSource;", "b1", "l2", "Lgo/a;", "bean", "U1", "(Lgo/a;)V", "Lcom/transsion/videodetail/bean/VideoDetailStreamList;", "videoDetailStreamList", "W1", "(Lcom/transsion/videodetail/bean/VideoDetailStreamList;)V", "Lcom/transsion/videodetail/bean/VideoDetailStream;", "videoDetailStream", "", "Lgo/c;", "q1", "(Ljava/util/List;)Ljava/util/List;", "stream", "Lcom/transsion/player/enum/PlayMimeType;", "k1", "(Lcom/transsion/videodetail/bean/VideoDetailStream;)Lcom/transsion/player/enum/PlayMimeType;", "show", "R1", "S1", "showLoading", "e1", "k2", "f1", "Y0", "()Z", "s1", "Z0", "d1", "r2", "w1", "", "visible", "s2", "(I)V", "c1", "E1", "Lcom/transsion/videofloat/bean/FloatActionType;", "actionType", "g2", "(Lcom/transsion/videofloat/bean/FloatActionType;)Z", "Lpx/a;", "h1", "()Lpx/a;", "y1", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "uiType", "T1", "(Lcom/transsion/player/longvideo/ui/LongVodUiType;)V", "j2", "C1", "", "tsLayoutDone", "Z1", "(J)V", "", "genre", "N1", "(Ljava/lang/String;)V", "data", "o2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "receiveArguments", "Landroid/view/LayoutInflater;", "inflater", "p1", "(Landroid/view/LayoutInflater;)Ljx/i;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isRegisteDeviceKeyMonitor", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "loadDefaultData", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "onResume", "onPause", "onStop", "Y1", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "onHomeClick", "onRecentClick", "onDestroy", "Lkotlin/Function0;", "callback", "R", "(Lkotlin/jvm/functions/Function0;)V", "f2", "Lfo/a;", "a", "Lfo/a;", "playerControl", "Ltn/e;", "b", "Ltn/e;", "bottomRecHelper", "c", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "d", "Lkotlin/Lazy;", "l1", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "Lcom/transsion/videodetail/VideoDetailViewModel;", "e", "o1", "()Lcom/transsion/videodetail/VideoDetailViewModel;", "videoDetailViewModel", "Lcom/transsnet/downloader/viewmodel/k0;", "f", "getDownloadViewModel", "()Lcom/transsnet/downloader/viewmodel/k0;", "downloadViewModel", "Lcom/transsion/publish/api/IPublishApi;", "g", "n1", "()Lcom/transsion/publish/api/IPublishApi;", "publishedApi", "h", "Ljava/lang/String;", "mSubjectId", "i", "ops", "j", "Z", "netResultSuccess", "k", "moduleName", "l", "autoDownload", "m", "autoPlay", "n", "autoPlayResourceId", "o", "I", "getPreloadId", "()I", "setPreloadId", "preloadId", "p", "curSeason", "q", "targetSeason", "r", "targetEp", "s", "lastPageFrom", "t", "hasClickedActivityTip", "u", "Landroid/view/View;", "gameResView", "v", "isGameResInit", "Lcom/transsion/fissionapi/IFissionProvider;", "w", "Lcom/transsion/fissionapi/IFissionProvider;", "palmPayApi", "Lcom/transsion/memberapi/IMemberApi;", "x", "j1", "()Lcom/transsion/memberapi/IMemberApi;", "memberProvider", "y", "J", "curAudioTrackPlayProgress", "z", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "curPlayerUiType", "A", "Lkotlin/jvm/functions/Function0;", "backPressedCallback", "B", "hasResource", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageAdHelper;", "C", "Lcom/transsion/wrapperad/view/cardpage/NativeCardPageAdHelper;", "adHelper", "D", "tsEnter", "E", "tsRequestStart", "F", "tsCallback", "G", "tsInitStart", "H", "tsInitDone", "tsAddView", "tsViewCreatedStart", "K", "tsViewCreatedEnd", "com/transsion/videodetail/StreamDetailFragment$d", "L", "Lcom/transsion/videodetail/StreamDetailFragment$d;", "networkStatusChangedListener", "M", "Lcom/transsion/videodetail/bean/VideoDetailStreamList;", "Landroidx/lifecycle/c0;", "N", "Landroidx/lifecycle/c0;", "playInfoObserver", "O", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "Ljx/j;", "P", "Ljx/j;", "loadingViewBinding", "Q", "showNetErr", "traceId", "S", "curSubjectId", "T", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class StreamDetailFragment extends PageStatusFragment<i> implements yn.a {
    public static final a T = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public Function0 A;
    private boolean B = true;
    private NativeCardPageAdHelper C;
    private long D;
    private long E;
    private long F;
    private long G;
    private long H;
    private long I;
    private long J;
    private long K;
    private final d L = new d(this);
    private VideoDetailStreamList M;
    private final c0 N = new j(this);
    private VideoDetailPlayBean O;
    private j P;
    /* access modifiers changed from: private */
    public boolean Q;
    private String R = "";
    private String S = "";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public fo.a f69673a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public tn.e f69674b;

    /* renamed from: c  reason: collision with root package name */
    private Subject f69675c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f69676d = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new StreamDetailFragment$special$$inlined$activityViewModels$default$1(this), new StreamDetailFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f69677e = FragmentViewModelLazyKt.a(this, Reflection.b(VideoDetailViewModel.class), new StreamDetailFragment$special$$inlined$activityViewModels$default$3(this), new StreamDetailFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f69678f = FragmentViewModelLazyKt.a(this, Reflection.b(k0.class), new StreamDetailFragment$special$$inlined$activityViewModels$default$5(this), new StreamDetailFragment$special$$inlined$activityViewModels$default$6(this));

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f69679g = LazyKt.b(new h());

    /* renamed from: h  reason: collision with root package name */
    private String f69680h;

    /* renamed from: i  reason: collision with root package name */
    private String f69681i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f69682j;

    /* renamed from: k  reason: collision with root package name */
    private String f69683k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f69684l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f69685m;

    /* renamed from: n  reason: collision with root package name */
    private String f69686n;

    /* renamed from: o  reason: collision with root package name */
    private int f69687o;

    /* renamed from: p  reason: collision with root package name */
    private int f69688p = 1;

    /* renamed from: q  reason: collision with root package name */
    private int f69689q;

    /* renamed from: r  reason: collision with root package name */
    private int f69690r;

    /* renamed from: s  reason: collision with root package name */
    private String f69691s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f69692t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public View f69693u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f69694v;

    /* renamed from: w  reason: collision with root package name */
    private IFissionProvider f69695w = ((IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]));

    /* renamed from: x  reason: collision with root package name */
    private final Lazy f69696x = LazyKt.b(new i());

    /* renamed from: y  reason: collision with root package name */
    private long f69697y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public LongVodUiType f69698z = LongVodUiType.MIDDLE;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StreamDetailFragment a() {
            return new StreamDetailFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StreamDetailFragment f69699a;

        b(StreamDetailFragment streamDetailFragment) {
            this.f69699a = streamDetailFragment;
        }

        public void onGlobalLayout() {
            BubbleTextView bubbleTextView;
            BubbleTextView bubbleTextView2;
            ViewTreeObserver viewTreeObserver;
            i iVar = (i) this.f69699a.getMViewBinding();
            if (!(iVar == null || (bubbleTextView2 = iVar.f74341b) == null || (viewTreeObserver = bubbleTextView2.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            i iVar2 = (i) this.f69699a.getMViewBinding();
            if (iVar2 != null) {
                bubbleTextView = iVar2.f74341b;
            } else {
                bubbleTextView = null;
            }
            if (bubbleTextView != null && bubbleTextView.getMeasuredWidth() != 0) {
                float measuredWidth = (float) ((bubbleTextView.getMeasuredWidth() / 2) - (a0.a(16.0f) / 2));
                bubbleTextView.setArrowPosition(measuredWidth);
                a.C0299a aVar = lg.a.f27369a;
                int measuredWidth2 = bubbleTextView.getMeasuredWidth();
                a.C0299a.f(aVar, "videoDetail", "activity tip width: " + measuredWidth2 + ", arrowPosition: " + measuredWidth, false, 4, (Object) null);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StreamDetailFragment f69700a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(StreamDetailFragment streamDetailFragment) {
            super(true);
            this.f69700a = streamDetailFragment;
        }

        public void handleOnBackPressed() {
            Function0 N0 = this.f69700a.A;
            if (N0 != null && ((Boolean) N0.invoke()).booleanValue()) {
                return;
            }
            if (this.f69700a.f69673a != null) {
                fo.a Q0 = this.f69700a.f69673a;
                if (Q0 != null) {
                    Q0.onBackPressed();
                    return;
                }
                return;
            }
            FragmentActivity activity = this.f69700a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* compiled from: source */
    public static final class d implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StreamDetailFragment f69701a;

        d(StreamDetailFragment streamDetailFragment) {
            this.f69701a = streamDetailFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            this.f69701a.f1();
            VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) this.f69701a.o1().x().f();
            if (videoDetailMediaSource != null) {
                StreamDetailFragment streamDetailFragment = this.f69701a;
                VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList) streamDetailFragment.o1().w().f();
                if (videoDetailStreamList == null || videoDetailMediaSource.getSe() != videoDetailStreamList.getSe() || videoDetailMediaSource.getEp() != videoDetailStreamList.getEp()) {
                    streamDetailFragment.g1(videoDetailMediaSource);
                }
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69702a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69702a = function1;
        }

        public final Function a() {
            return this.f69702a;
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
            this.f69702a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class f implements sx.a {
        f() {
        }

        public boolean a(px.a aVar) {
            return StreamFloatManager.f69980b.r(aVar);
        }

        public void b(px.a aVar) {
            a.C0846a.a(this, aVar);
            StreamFloatManager.f69980b.q(aVar);
        }

        public void c(px.a aVar) {
            StreamFloatManager streamFloatManager = StreamFloatManager.f69980b;
            streamFloatManager.p();
            streamFloatManager.t(aVar);
        }
    }

    /* compiled from: source */
    public static final class g implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f69703a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ StreamDetailFragment f69704b;

        g(LongVodPlayerView longVodPlayerView, StreamDetailFragment streamDetailFragment) {
            this.f69703a = longVodPlayerView;
            this.f69704b = streamDetailFragment;
        }

        public void onGlobalLayout() {
            if (this.f69703a.getWidth() != 0 && this.f69703a.getHeight() != 0) {
                this.f69703a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                this.f69704b.Z1(SystemClock.elapsedRealtime());
            }
        }
    }

    /* compiled from: source */
    public static final class h implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StreamDetailFragment f69705a;

        h(StreamDetailFragment streamDetailFragment) {
            this.f69705a = streamDetailFragment;
        }

        public void a() {
            this.f69705a.b1();
        }

        public boolean b() {
            if (this.f69705a.Q && m.f34545a.e()) {
                StreamDetailFragment streamDetailFragment = this.f69705a;
                streamDetailFragment.g1((VideoDetailMediaSource) streamDetailFragment.o1().x().f());
            }
            return this.f69705a.Q;
        }

        public boolean c(FloatActionType floatActionType) {
            Intrinsics.h(floatActionType, "actionType");
            return this.f69705a.g2(floatActionType);
        }

        public void d(LongVodUiType longVodUiType) {
            boolean z10;
            Intrinsics.h(longVodUiType, "uiType");
            this.f69705a.f69698z = longVodUiType;
            this.f69705a.T1(longVodUiType);
            tn.e O0 = this.f69705a.f69674b;
            if (O0 != null) {
                if (longVodUiType != LongVodUiType.MIDDLE) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                O0.x(z10);
            }
        }

        public View e() {
            return this.f69705a.f69693u;
        }

        public void f(go.a aVar) {
            this.f69705a.U1(aVar);
        }

        public void g(boolean z10) {
            AppCompatImageView appCompatImageView;
            int i11;
            i iVar = (i) this.f69705a.getMViewBinding();
            if (iVar != null && (appCompatImageView = iVar.f74351l) != null) {
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                appCompatImageView.setVisibility(i11);
            }
        }

        public void h(String str) {
            this.f69705a.o1().y().n(str);
        }

        public void onCompletion() {
            this.f69705a.b1();
        }
    }

    /* access modifiers changed from: private */
    public static final void A1(StreamDetailFragment streamDetailFragment, View view) {
        fo.a aVar = streamDetailFragment.f69673a;
        if (aVar == null) {
            FragmentActivity activity = streamDetailFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else if (aVar != null) {
            aVar.onBackPressed();
        }
    }

    private final void B1() {
        ResourcesSeasonList resourcesSeasonList;
        if (this.f69680h != null && (resourcesSeasonList = (ResourcesSeasonList) o1().z().f()) != null) {
            if (resourcesSeasonList.isNoSource()) {
                a.C0299a.f(lg.a.f27369a, "videoDetail", "checkPlayInfo 没有资源", false, 4, (Object) null);
            } else if (resourcesSeasonList.isSeries()) {
                a.C0299a.f(lg.a.f27369a, "videoDetail", "checkPlayInfo 是剧集，获取记录决定哪集", false, 4, (Object) null);
                List list = (List) o1().s().f();
                if (list != null) {
                    VideoDetailPlayBean videoDetailPlayBean = (VideoDetailPlayBean) o1().u().f();
                    this.O = videoDetailPlayBean;
                    o1().C(m1(videoDetailPlayBean, list));
                }
            } else if (resourcesSeasonList.isMovie()) {
                a.C0299a.f(lg.a.f27369a, "videoDetail", "checkPlayInfo 是电影", false, 4, (Object) null);
                List list2 = (List) o1().s().f();
                if (list2 != null) {
                    this.O = (VideoDetailPlayBean) o1().u().f();
                    o1().C((VideoDetailMediaSource) CollectionsKt.k0(list2));
                }
            }
        }
    }

    private final void C1(Subject subject) {
        String restrictLevel = subject.getRestrictLevel();
        if (restrictLevel != null && restrictLevel.length() != 0 && com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("restrict_tips_dialog_again", true)) {
            fo.a aVar = this.f69673a;
            if (aVar != null) {
                aVar.onHandlePause();
            }
            String str = null;
            ConfigBean d11 = sm.f.d(sm.f.f2508c.a(), "sa_restrict_tips", false, 2, (Object) null);
            if (d11 != null) {
                str = d11.getValue();
            }
            if (str == null || str.length() == 0) {
                str = Utils.a().getString(R$string.movie_detail_restrict_tips);
            }
            RestrictTipsDialog a11 = RestrictTipsDialog.f55972i.a(str, "stream_detail", subject.getSubjectId());
            a11.l0(this, "RestrictTipsDialog");
            a11.y0(new u(a11, this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit D1(RestrictTipsDialog restrictTipsDialog, StreamDetailFragment streamDetailFragment, boolean z10) {
        if (!z10) {
            FragmentActivity activity = restrictTipsDialog.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            fo.a aVar = streamDetailFragment.f69673a;
            if (aVar != null) {
                aVar.onHandlePlay();
            }
        }
        return Unit.f74408a;
    }

    private final void E1() {
        ConstraintLayout b11;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (b11 = iVar.getRoot()) != null) {
            b11.post(new c0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(StreamDetailFragment streamDetailFragment) {
        Subject subject;
        String subjectId;
        String str;
        String ops;
        FragmentActivity activity = streamDetailFragment.getActivity();
        if (activity != null && (subject = streamDetailFragment.f69675c) != null && (subjectId = subject.getSubjectId()) != null) {
            ox.b c11 = ox.b.f76203a.c();
            Subject subject2 = streamDetailFragment.f69675c;
            if (subject2 == null || (ops = subject2.getOps()) == null) {
                str = streamDetailFragment.f69681i;
            } else {
                str = ops;
            }
            c11.e(activity, subjectId, (String) null, "stream_detail", str);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit G1(StreamDetailFragment streamDetailFragment, VideoDetailMediaSource videoDetailMediaSource) {
        a.C0299a.v(lg.a.f27369a, "VideoDetailEpisode", "--------PlayingEpisodeMediaLiveDat:observe", false, 4, (Object) null);
        streamDetailFragment.g1(videoDetailMediaSource);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit H1(StreamDetailFragment streamDetailFragment, VideoDetailPlayBean videoDetailPlayBean) {
        String str;
        Subject subject;
        String str2;
        String str3 = streamDetailFragment.f69681i;
        String str4 = null;
        if (str3 == null || str3.length() == 0) {
            if (videoDetailPlayBean != null) {
                str2 = videoDetailPlayBean.getOps();
            } else {
                str2 = null;
            }
            streamDetailFragment.f69681i = str2;
        }
        Subject subject2 = streamDetailFragment.f69675c;
        if (subject2 != null) {
            str = subject2.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject = streamDetailFragment.f69675c) != null) {
            if (videoDetailPlayBean != null) {
                str4 = videoDetailPlayBean.getOps();
            }
            subject.setOps(str4);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit I1(StreamDetailFragment streamDetailFragment, DubsInfo dubsInfo) {
        long j11;
        fo.a aVar = streamDetailFragment.f69673a;
        if (aVar != null) {
            j11 = aVar.currentPosition();
        } else {
            j11 = 0;
        }
        streamDetailFragment.f69697y = j11;
        streamDetailFragment.f69680h = dubsInfo.getSubjectId();
        streamDetailFragment.f69675c = null;
        streamDetailFragment.M = null;
        streamDetailFragment.o1().D();
        MovieDetailViewModel l12 = streamDetailFragment.l1();
        int i11 = streamDetailFragment.f69687o;
        String str = streamDetailFragment.f69680h;
        if (str == null) {
            str = "";
        }
        l12.S(i11, str, Integer.valueOf(streamDetailFragment.f69688p));
        streamDetailFragment.O1(true);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit J1(StreamDetailFragment streamDetailFragment, Pair pair) {
        boolean z10;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        Subject subject = (Subject) pair.getSecond();
        lg.a.f27369a.c("videoDetail", "get movie detail data==" + pair, true);
        if (subject == null) {
            if (Intrinsics.c(pair.getFirst(), "404")) {
                com.tn.lib.widget.toast.core.h.f33286a.k(R$string.movie_lost_content);
                t1 unused = k.d(v.a(streamDetailFragment), (CoroutineContext) null, (CoroutineStart) null, new StreamDetailFragment$initViewModel$1$1$1(streamDetailFragment, (Continuation<? super StreamDetailFragment$initViewModel$1$1$1>) null), 3, (Object) null);
            }
            if (!m.f34545a.e()) {
                PageStatusFragment.showNoNetworkView$default(streamDetailFragment, false, 1, (Object) null);
            } else {
                PageStatusFragment.showEmptyView$default(streamDetailFragment, false, 1, (Object) null);
            }
        } else if (subject.isRefreshViewOnly()) {
            streamDetailFragment.w2(subject);
            return Unit.f74408a;
        } else {
            streamDetailFragment.F = SystemClock.elapsedRealtime();
            MovieDetailViewModel l12 = streamDetailFragment.l1();
            String subjectId = subject.getSubjectId();
            Integer subjectType = subject.getSubjectType();
            Context context = streamDetailFragment.getContext();
            if (context == null || !com.transsion.baseui.util.b.a(context)) {
                z10 = false;
            } else {
                z10 = true;
            }
            MovieDetailViewModel.u(l12, subjectId, subjectType, 0, z10, 4, (Object) null);
            streamDetailFragment.showContentView();
            streamDetailFragment.f69682j = true;
            streamDetailFragment.w2(subject);
            streamDetailFragment.u2();
            streamDetailFragment.r1();
            streamDetailFragment.n2();
            hj.b logViewConfig = streamDetailFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            hj.b logViewConfig2 = streamDetailFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.n(streamDetailFragment.f69681i);
            }
            hj.b logViewConfig3 = streamDetailFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
                String subjectId2 = subject.getSubjectId();
                if (subjectId2 == null) {
                    subjectId2 = "";
                }
                g13.put("subject_id", subjectId2);
            }
            hj.b logViewConfig4 = streamDetailFragment.getLogViewConfig();
            if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
                g12.put("has_resource", String.valueOf(subject.getHasResource()));
            }
            hj.b logViewConfig5 = streamDetailFragment.getLogViewConfig();
            if (!(logViewConfig5 == null || (g11 = logViewConfig5.g()) == null)) {
                g11.put("module_name", streamDetailFragment.f69683k);
            }
            streamDetailFragment.o2(subject);
            streamDetailFragment.f2(subject);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K1(StreamDetailFragment streamDetailFragment, Integer num) {
        int i11 = streamDetailFragment.f69688p;
        if (num != null && i11 == num.intValue()) {
            return Unit.f74408a;
        }
        Intrinsics.e(num);
        streamDetailFragment.f69688p = num.intValue();
        String str = streamDetailFragment.f69680h;
        if (str != null) {
            streamDetailFragment.l1().D(str, Integer.valueOf(streamDetailFragment.f69688p), true);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L1(StreamDetailFragment streamDetailFragment, ResourcesSeasonList resourcesSeasonList) {
        streamDetailFragment.u2();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M1(StreamDetailFragment streamDetailFragment, List list) {
        streamDetailFragment.B1();
        return Unit.f74408a;
    }

    private final void N1(String str) {
        NativeCardPageView nativeCardPageView;
        NativeCardPageAdHelper G2;
        NativeCardPageAdHelper F2;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (nativeCardPageView = iVar.f74355p) != null) {
            jg.c.g(nativeCardPageView);
            NativeCardPageAdHelper nativeCardPageAdHelper = this.C;
            if (nativeCardPageAdHelper != null && (G2 = nativeCardPageAdHelper.G("StreamingMediaContentScene")) != null && (F2 = G2.F(com.transsion.ad.strategy.d.f51589a.a(str))) != null) {
                F2.u(nativeCardPageView);
            }
        }
    }

    private final void O1(boolean z10) {
        String str;
        HashMap g11;
        MovieDetailActivity.f55825t.a("videoDetail start load data ....");
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str2 = this.f69680h;
            if (str2 == null) {
                str2 = "";
            }
            g11.put("subject_id", str2);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("ops");
        } else {
            str = null;
        }
        this.f69681i = str;
        if (m.f34545a.e()) {
            if (!z10) {
                showLoadingView();
            }
            String str3 = this.f69680h;
            if (str3 != null) {
                this.E = SystemClock.elapsedRealtime();
                MovieDetailViewModel.E(l1(), str3, Integer.valueOf(this.f69688p), false, 4, (Object) null);
                o1().r(str3);
                o1().q(str3);
            }
        }
    }

    static /* synthetic */ void P1(StreamDetailFragment streamDetailFragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        streamDetailFragment.O1(z10);
    }

    /* access modifiers changed from: private */
    public static final IMemberApi Q1() {
        return (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
    }

    private final void R1(boolean z10) {
        String genre;
        Subject subject = this.f69675c;
        if (subject != null && (genre = subject.getGenre()) != null) {
            String lowerCase = genre.toLowerCase(Locale.ROOT);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && StringsKt.c0(lowerCase, "game", false, 2, (Object) null)) {
                if (z10) {
                    IMemberApi j12 = j1();
                    if (j12 != null) {
                        j12.i();
                        return;
                    }
                    return;
                }
                IMemberApi j13 = j1();
                if (j13 != null) {
                    j13.q();
                }
            }
        }
    }

    private final void S1() {
        fo.a aVar = this.f69673a;
        if (aVar != null) {
            aVar.onPageDestroy();
        }
        m.f34545a.m(this.L);
    }

    /* access modifiers changed from: private */
    public final void T1(LongVodUiType longVodUiType) {
        if (this.f69693u != null && longVodUiType == LongVodUiType.MIDDLE) {
            j2();
        }
    }

    /* access modifiers changed from: private */
    public final void U1(go.a aVar) {
        Navigator K2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY").K("subject_id", this.f69680h);
        Subject subject = this.f69675c;
        if (!(subject == null || subject.getType() != 3 || aVar == null)) {
            K2.I("TV_DATA", new FbTvData(aVar.o(), aVar.l(), aVar.e()));
        }
        Navigator.x(K2, requireContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void V1(StreamDetailFragment streamDetailFragment, VideoDetailStreamList videoDetailStreamList) {
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("videoDetail", "playInfoObserver  playInfo==" + videoDetailStreamList, true);
        streamDetailFragment.r1();
        if (videoDetailStreamList != null || m.f34545a.e()) {
            streamDetailFragment.f1();
        } else {
            streamDetailFragment.k2();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0049: MOVE  (r4v5 java.util.Collection) = 
          (r12v0 java.util.List<com.transsion.videodetail.bean.VideoDetailStream>)
        
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    /* JADX WARNING: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x014e  */
    private final void W1(com.transsion.videodetail.bean.VideoDetailStreamList r39) {
        /*
            r38 = this;
            r0 = r38
            r1 = r39
            com.transsion.moviedetailapi.bean.Subject r2 = r0.f69675c
            r3 = 1
            if (r2 == 0) goto L_0x0010
            boolean r2 = r2.isFamilyModeIntercept()
            if (r2 != r3) goto L_0x0010
            return
        L_0x0010:
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r4 = r0.f69680h
            com.transsion.moviedetailapi.bean.Subject r5 = r0.f69675c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "playStream   videoDetailStreamList:"
            r6.append(r7)
            r6.append(r1)
            java.lang.String r7 = "  mSubjectId:"
            r6.append(r7)
            r6.append(r4)
            java.lang.String r4 = "  mMovieDetailBean:"
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            java.lang.String r10 = "videoDetail"
            r2.c(r10, r4, r3)
            r11 = 0
            if (r1 == 0) goto L_0x0045
            java.util.List r4 = r39.getStreams()
            r12 = r4
            goto L_0x0046
        L_0x0045:
            r12 = r11
        L_0x0046:
            if (r1 == 0) goto L_0x022e
            r4 = r12
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L_0x022e
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x0055
            goto L_0x022e
        L_0x0055:
            com.transsion.videodetail.VideoDetailViewModel r4 = r38.o1()
            androidx.lifecycle.LiveData r4 = r4.x()
            java.lang.Object r4 = r4.f()
            com.transsion.videodetail.bean.VideoDetailMediaSource r4 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r4
            if (r4 != 0) goto L_0x0066
            return
        L_0x0066:
            int r5 = r4.getEp()
            int r6 = r39.getEp()
            if (r5 != r6) goto L_0x022d
            int r4 = r4.getSe()
            int r5 = r39.getSe()
            if (r4 == r5) goto L_0x007c
            goto L_0x022d
        L_0x007c:
            long r13 = r0.f69697y
            r4 = 0
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            java.lang.String r7 = " "
            r15 = 0
            if (r6 <= 0) goto L_0x00aa
            r0.f69697y = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "playStream， AudioTrack，seekTo:"
            r4.append(r5)
            r4.append(r13)
            r4.append(r7)
            java.lang.String r6 = r4.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "videoDetail"
            r7 = 0
            r4 = r2
            lg.a.C0299a.v(r4, r5, r6, r7, r8, r9)
        L_0x00a6:
            r19 = r13
            goto L_0x0118
        L_0x00aa:
            com.transsion.baselib.db.video.VideoDetailPlayBean r6 = r0.O
            if (r6 == 0) goto L_0x0116
            if (r6 == 0) goto L_0x0116
            int r8 = r39.getSe()
            int r6 = r6.getSe()
            if (r8 != r6) goto L_0x0116
            com.transsion.baselib.db.video.VideoDetailPlayBean r6 = r0.O
            if (r6 == 0) goto L_0x0116
            int r8 = r39.getEp()
            int r6 = r6.getEp()
            if (r8 != r6) goto L_0x0116
            int r6 = r0.f69689q
            if (r6 <= 0) goto L_0x00d9
            com.transsion.baselib.db.video.VideoDetailPlayBean r6 = r0.O
            if (r6 == 0) goto L_0x00d9
            int r6 = r6.getSe()
            int r8 = r0.f69689q
            if (r6 != r8) goto L_0x00d9
            goto L_0x00e9
        L_0x00d9:
            int r6 = r0.f69689q
            if (r6 <= 0) goto L_0x00e9
            com.transsion.baselib.db.video.VideoDetailPlayBean r6 = r0.O
            if (r6 == 0) goto L_0x00e6
            int r6 = r6.getSe()
            goto L_0x00e7
        L_0x00e6:
            r6 = r15
        L_0x00e7:
            if (r6 > 0) goto L_0x0116
        L_0x00e9:
            com.transsion.videodetail.VideoDetailViewModel r6 = r38.o1()
            r6.n()
            com.transsion.baselib.db.video.VideoDetailPlayBean r6 = r0.O
            if (r6 == 0) goto L_0x0116
            long r13 = r6.getProgress()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "playStream， history，seekTo:"
            r4.append(r5)
            r4.append(r13)
            r4.append(r7)
            java.lang.String r6 = r4.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "videoDetail"
            r7 = 0
            r4 = r2
            lg.a.C0299a.v(r4, r5, r6, r7, r8, r9)
            goto L_0x00a6
        L_0x0116:
            r19 = r4
        L_0x0118:
            java.lang.Object r4 = kotlin.collections.CollectionsKt.k0(r12)
            com.transsion.videodetail.bean.VideoDetailStream r4 = (com.transsion.videodetail.bean.VideoDetailStream) r4
            com.transsion.player.enum.PlayMimeType r18 = r0.k1(r4)
            com.transsion.videodetail.VideoDetailViewModel r4 = r38.o1()
            androidx.lifecycle.LiveData r4 = r4.x()
            java.lang.Object r4 = r4.f()
            com.transsion.videodetail.bean.VideoDetailMediaSource r4 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r4
            if (r4 == 0) goto L_0x0139
            int r5 = r4.getEp()
            r21 = r5
            goto L_0x013b
        L_0x0139:
            r21 = r15
        L_0x013b:
            if (r4 == 0) goto L_0x0144
            int r4 = r4.getSe()
            r22 = r4
            goto L_0x0146
        L_0x0144:
            r22 = r15
        L_0x0146:
            java.lang.String r4 = r0.f69680h
            if (r4 == 0) goto L_0x022d
            com.transsion.moviedetailapi.bean.Subject r5 = r0.f69675c
            if (r5 == 0) goto L_0x022d
            java.lang.String r6 = r5.getTitle()
            java.lang.String r7 = ""
            if (r6 != 0) goto L_0x0159
            r23 = r7
            goto L_0x015b
        L_0x0159:
            r23 = r6
        L_0x015b:
            java.lang.String r24 = r39.getTitle()
            java.lang.String r1 = r0.f69691s
            if (r1 != 0) goto L_0x0166
            r25 = r7
            goto L_0x0168
        L_0x0166:
            r25 = r1
        L_0x0168:
            java.util.List r27 = r0.q1(r12)
            com.transsion.moviedetailapi.bean.Cover r1 = r5.getCover()
            if (r1 == 0) goto L_0x017c
            java.lang.String r1 = r1.getUrl()
            if (r1 != 0) goto L_0x0179
            goto L_0x017c
        L_0x0179:
            r28 = r1
            goto L_0x017e
        L_0x017c:
            r28 = r7
        L_0x017e:
            com.transsion.moviedetailapi.bean.Cover r1 = r5.getCover()
            if (r1 == 0) goto L_0x018e
            java.lang.String r1 = r1.getThumbnail()
            if (r1 != 0) goto L_0x018b
            goto L_0x018e
        L_0x018b:
            r29 = r1
            goto L_0x0190
        L_0x018e:
            r29 = r7
        L_0x0190:
            com.transsion.moviedetailapi.bean.Cover r1 = r5.getCover()
            if (r1 == 0) goto L_0x01a0
            java.lang.String r1 = r1.getAverageHueLight()
            if (r1 != 0) goto L_0x019d
            goto L_0x01a0
        L_0x019d:
            r30 = r1
            goto L_0x01a2
        L_0x01a0:
            r30 = r7
        L_0x01a2:
            java.lang.Integer r1 = r5.getDurationSeconds()
            if (r1 == 0) goto L_0x01ac
            int r15 = r1.intValue()
        L_0x01ac:
            r31 = r15
            java.lang.Integer r1 = r5.getSubjectType()
            if (r1 == 0) goto L_0x01b9
            int r1 = r1.intValue()
            goto L_0x01ba
        L_0x01b9:
            r1 = r3
        L_0x01ba:
            com.transsion.moviedetailapi.bean.Subject r5 = r0.f69675c
            if (r5 == 0) goto L_0x01c5
            java.lang.String r5 = r5.getOps()
            r35 = r5
            goto L_0x01c7
        L_0x01c5:
            r35 = r11
        L_0x01c7:
            com.transsion.moviedetailapi.bean.Subject r5 = r0.f69675c
            if (r5 == 0) goto L_0x01cf
            java.lang.String r11 = r5.getTitle()
        L_0x01cf:
            r34 = r11
            go.a r5 = new go.a
            r16 = r5
            java.lang.Integer r32 = java.lang.Integer.valueOf(r1)
            r36 = 32768(0x8000, float:4.5918E-41)
            r37 = 0
            java.lang.String r26 = "stream_detail"
            r33 = 0
            r17 = r4
            r16.<init>(r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            com.transsion.moviedetailapi.bean.Subject r1 = r0.f69675c
            r5.A(r1)
            java.util.List r1 = r5.a()
            com.transsion.moviedetailapi.bean.Subject r4 = r0.f69675c
            if (r4 == 0) goto L_0x01fd
            java.util.List r4 = r4.getDubs()
            if (r4 == 0) goto L_0x01fd
        L_0x01fa:
            java.util.Collection r4 = (java.util.Collection) r4
            goto L_0x0202
        L_0x01fd:
            java.util.List r4 = kotlin.collections.CollectionsKt.l()
            goto L_0x01fa
        L_0x0202:
            r1.addAll(r4)
            fo.a r1 = r0.f69673a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "playStream  addDataSource:"
            r4.append(r6)
            r4.append(r5)
            java.lang.String r6 = "  playerControl:"
            r4.append(r6)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r2.c(r10, r1, r3)
            r38.l2()
            fo.a r1 = r0.f69673a
            if (r1 == 0) goto L_0x022d
            r1.setDataSource(r5)
        L_0x022d:
            return
        L_0x022e:
            r8 = 4
            r9 = 0
            java.lang.String r5 = "videoDetail"
            java.lang.String r6 = "空返回"
            r7 = 0
            r4 = r2
            lg.a.C0299a.l(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.StreamDetailFragment.W1(com.transsion.videodetail.bean.VideoDetailStreamList):void");
    }

    /* access modifiers changed from: private */
    public static final IPublishApi X1() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    private final boolean Y0() {
        IFissionProvider iFissionProvider;
        if (!this.f69692t && (iFissionProvider = this.f69695w) != null) {
            return iFissionProvider.g();
        }
        return false;
    }

    private final void Z0() {
        BubbleTextView bubbleTextView;
        ViewTreeObserver viewTreeObserver;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (bubbleTextView = iVar.f74341b) != null && (viewTreeObserver = bubbleTextView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public final void Z1(long j11) {
        if (this.D != 0) {
            HashMap hashMap = new HashMap();
            String str = this.f69680h;
            if (str == null) {
                str = "";
            }
            hashMap.put("subject_id", str);
            hashMap.put("t_view_created_start", String.valueOf(this.J - this.D));
            hashMap.put("t_view_created_end", String.valueOf(this.K - this.D));
            hashMap.put("t_request", String.valueOf(this.E - this.D));
            hashMap.put("t_callback", String.valueOf(this.F - this.D));
            hashMap.put("t_init_start", String.valueOf(this.G - this.D));
            hashMap.put("t_init_done", String.valueOf(this.H - this.D));
            hashMap.put("t_add_view", String.valueOf(this.I - this.D));
            hashMap.put("t_layout_done", String.valueOf(j11 - this.D));
            hj.i.f61672a.s("stream_detail", "app_perf", hashMap);
        }
    }

    private final void a1() {
        int i11;
        ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) o1().z().f();
        if (resourcesSeasonList != null) {
            boolean z10 = false;
            if (resourcesSeasonList.isSeries()) {
                a.C0299a.f(lg.a.f27369a, "videoDetail", "checkHasNext 是剧集，判断下一集还是完成 ", false, 4, (Object) null);
                List list = (List) o1().s().f();
                if (list == null) {
                    list = CollectionsKt.l();
                }
                VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) o1().x().f();
                if (videoDetailMediaSource != null) {
                    i11 = list.indexOf(videoDetailMediaSource);
                } else {
                    i11 = -1;
                }
                if (i11 >= 0 && i11 < list.size() - 1) {
                    z10 = true;
                }
            }
            fo.a aVar = this.f69673a;
            if (aVar != null) {
                aVar.hasNextEpisode(z10);
            }
        }
    }

    private final void a2() {
        GradientTextView gradientTextView;
        AppCompatImageView appCompatImageView;
        Subject subject = this.f69675c;
        if (subject != null) {
            i iVar = (i) getMViewBinding();
            if (!(iVar == null || (appCompatImageView = iVar.f74352m) == null)) {
                appCompatImageView.setOnClickListener(new l(this, subject));
            }
            i iVar2 = (i) getMViewBinding();
            if (iVar2 != null && (gradientTextView = iVar2.f74360u) != null) {
                gradientTextView.setOnClickListener(new m(this, subject));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void b1() {
        ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) o1().z().f();
        if (resourcesSeasonList != null) {
            if (resourcesSeasonList.isNoSource()) {
                a.C0299a.f(lg.a.f27369a, "videoDetail", "checkPlayNextOrReplay 没有资源", false, 4, (Object) null);
            } else if (resourcesSeasonList.isSeries()) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, "videoDetail", "checkPlayNextOrReplay 是剧集，判断下一集还是完成 ", false, 4, (Object) null);
                List list = (List) o1().s().f();
                if (list != null) {
                    VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) o1().x().f();
                    if (videoDetailMediaSource == null) {
                        o1().C((VideoDetailMediaSource) CollectionsKt.k0(list));
                        return;
                    }
                    int indexOf = list.indexOf(videoDetailMediaSource);
                    if (indexOf >= list.size() - 1) {
                        a.C0299a.f(aVar, "videoDetail", "checkPlayInfo 是剧集完成播放", false, 4, (Object) null);
                        fo.a aVar2 = this.f69673a;
                        if (aVar2 != null) {
                            aVar2.showReplay();
                            return;
                        }
                        return;
                    }
                    a.C0299a.f(aVar, "videoDetail", "checkPlayInfo 自动播放下一集，currentIndex：" + indexOf, false, 4, (Object) null);
                    o1().C((VideoDetailMediaSource) CollectionsKt.l0(list, indexOf + 1));
                }
            } else if (resourcesSeasonList.isMovie()) {
                a.C0299a.f(lg.a.f27369a, "videoDetail", "checkPlayInfo 是电影", false, 4, (Object) null);
                fo.a aVar3 = this.f69673a;
                if (aVar3 != null) {
                    aVar3.showReplay();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void b2(StreamDetailFragment streamDetailFragment, Subject subject, View view) {
        String str;
        IPublishApi n12 = streamDetailFragment.n1();
        if (n12 != null) {
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            String str2 = streamDetailFragment.f69680h;
            if (str2 == null) {
                str2 = "";
            }
            Cover cover = subject.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = "";
            }
            String title = subject.getTitle();
            if (title == null) {
                title = "";
            }
            String description = subject.getDescription();
            if (description == null) {
                description = "";
            }
            n12.e(context, str2, str, title, description, 3);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "post", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    private final void c1() {
        int i11;
        ResourceDetectors resourceDetector;
        if (getContext() != null) {
            Subject subject = this.f69675c;
            String str = "";
            if (!(subject == null || (resourceDetector = subject.getResourceDetector()) == null)) {
                String resourceLink = resourceDetector.getResourceLink();
                if (resourceLink != null) {
                    str = resourceLink;
                }
                resourceDetector.getResourceId();
                resourceDetector.isMultiResolution();
            }
            String str2 = str;
            Subject subject2 = this.f69675c;
            String str3 = null;
            if (subject2 != null) {
                Integer subjectType = subject2.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    Context context = getContext();
                    Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    String str4 = this.f69681i;
                    if (str4 == null || str4.length() == 0) {
                        Subject subject3 = this.f69675c;
                        if (subject3 != null) {
                            str3 = subject3.getOps();
                        }
                    } else {
                        str3 = this.f69681i;
                    }
                    DownloadManagerApi.e0(a11, fragmentActivity, "subjectdetail", "", str3, "download_subject", true, this.f69675c, (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
            }
            VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) o1().x().f();
            if (videoDetailMediaSource == null || videoDetailMediaSource.getSe() != this.f69688p) {
                i11 = 0;
            } else {
                i11 = videoDetailMediaSource.getEp();
            }
            DownloadManagerApi a12 = DownloadManagerApi.f2153j.a();
            Context context2 = getContext();
            Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity2 = (FragmentActivity) context2;
            Subject subject4 = this.f69675c;
            String str5 = this.f69681i;
            if (str5 == null || str5.length() == 0) {
                Subject subject5 = this.f69675c;
                if (subject5 != null) {
                    str3 = subject5.getOps();
                }
            } else {
                str3 = this.f69681i;
            }
            DownloadManagerApi.N(a12, fragmentActivity2, subject4, "subjectdetail", "", str3, str2, String.valueOf(i11), this.f69683k, (String) null, true, this.f69688p, false, 256, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void c2(StreamDetailFragment streamDetailFragment, Subject subject, View view) {
        String str;
        IPublishApi n12 = streamDetailFragment.n1();
        if (n12 != null) {
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            String str2 = streamDetailFragment.f69680h;
            if (str2 == null) {
                str2 = "";
            }
            Cover cover = subject.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = "";
            }
            String title = subject.getTitle();
            if (title == null) {
                title = "";
            }
            String description = subject.getDescription();
            if (description == null) {
                description = "";
            }
            n12.e(context, str2, str, title, description, 3);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "post", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    private final void d1() {
        BubbleTextView bubbleTextView;
        this.f69692t = true;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (bubbleTextView = iVar.f74341b) != null) {
            jg.c.g(bubbleTextView);
        }
    }

    private final void d2(Subject subject) {
        Cover cover;
        FrameLayout frameLayout;
        String str;
        String str2;
        a.C0299a.l(lg.a.f27369a, "videoDetail", "展示作品大图或者预告片", false, 4, (Object) null);
        if (subject != null) {
            Trailer trailer = subject.getTrailer();
            if ((trailer == null || (cover = trailer.getCover()) == null) && (cover = subject.getStills()) == null) {
                cover = subject.getCover();
            }
            if (cover != null) {
                int f11 = com.transsion.core.utils.e.f();
                i iVar = (i) getMViewBinding();
                if (iVar == null || (frameLayout = iVar.f74347h) == null) {
                    return;
                } else if (frameLayout.getChildCount() == 0) {
                    ImageView imageView = new ImageView(frameLayout.getContext());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    frameLayout.addView(imageView, new FrameLayout.LayoutParams(f11, (f11 * 9) / 16));
                    f.a aVar = ej.f.f61182a;
                    String url = cover.getUrl();
                    if (url == null) {
                        str = "";
                    } else {
                        str = url;
                    }
                    String e11 = f.a.e(aVar, str, f11, false, false, 12, (Object) null);
                    String thumbnail = cover.getThumbnail();
                    if (thumbnail == null) {
                        str2 = "";
                    } else {
                        str2 = thumbnail;
                    }
                    com.transsion.base.image.blurhash.e.d(com.transsion.base.image.blurhash.e.f52292a, str2, 0, 0, new o(this), 6, (Object) null);
                    Context context = imageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    aVar.m(context).g(e11).i(R$color.transparent).d(imageView);
                    return;
                }
            }
        }
    }

    private final void e1() {
        LinearLayout b11;
        ViewParent parent;
        j jVar = this.P;
        if (jVar != null && (b11 = jVar.getRoot()) != null && (parent = b11.getParent()) != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(b11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit e2(StreamDetailFragment streamDetailFragment, BitmapDrawable bitmapDrawable) {
        FrameLayout frameLayout;
        Intrinsics.h(bitmapDrawable, "drawable");
        i iVar = (i) streamDetailFragment.getMViewBinding();
        if (!(iVar == null || (frameLayout = iVar.f74347h) == null)) {
            frameLayout.setBackground(bitmapDrawable);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void f1() {
        fo.a aVar = this.f69673a;
        if (aVar != null) {
            aVar.removeNoNetError();
        }
        this.Q = false;
    }

    /* access modifiers changed from: private */
    public final void g1(VideoDetailMediaSource videoDetailMediaSource) {
        if (videoDetailMediaSource != null) {
            VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList) o1().w().f();
            if (videoDetailStreamList == null || videoDetailStreamList.getSe() != videoDetailMediaSource.getSe() || videoDetailStreamList.getEp() != videoDetailMediaSource.getEp()) {
                fo.a aVar = this.f69673a;
                if (aVar != null) {
                    aVar.reset();
                }
                showLoading();
                o1().v(videoDetailMediaSource);
                a1();
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean g2(FloatActionType floatActionType) {
        int i11;
        FragmentActivity activity;
        boolean z10;
        boolean z11;
        ConstraintLayout b11;
        Integer subjectType;
        Subject subject = this.f69675c;
        if (subject == null || (subjectType = subject.getSubjectType()) == null) {
            i11 = SubjectType.MOVIE.getValue();
        } else {
            i11 = subjectType.intValue();
        }
        boolean z12 = false;
        if (i11 != SubjectType.MUSIC.getValue() && (activity = getActivity()) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            FloatActionType floatActionType2 = FloatActionType.ICON;
            if (floatActionType == floatActionType2 || com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true)) {
                px.a h12 = h1();
                if (h12 != null) {
                    if (floatActionType == floatActionType2 || h12.f().isPlaying()) {
                        e.a aVar = ox.e.f76209a;
                        if (aVar.b().c()) {
                            fo.a aVar2 = this.f69673a;
                            if (aVar2 != null) {
                                aVar2.hideBottomController(true);
                            }
                            lg.a.f27369a.c("VideoFloat-pip", "stream 当前可用画中画，使用画中画播放", true);
                            if (Build.VERSION.SDK_INT < 31 || floatActionType != FloatActionType.HOME) {
                                ox.e b12 = aVar.b();
                                if (this.f69698z == LongVodUiType.LAND) {
                                    z12 = true;
                                }
                                b12.k(activity, h12, floatActionType, z12);
                            } else {
                                i iVar = (i) getMViewBinding();
                                if (!(iVar == null || (b11 = iVar.getRoot()) == null)) {
                                    b11.postDelayed(new d(activity, h12, floatActionType, this), 1000);
                                }
                            }
                            return true;
                        }
                        ox.b c11 = ox.b.f76203a.c();
                        if (floatActionType == floatActionType2) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (this.f69698z == LongVodUiType.LAND) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c11.g(activity, h12, z10, z11, new e(this, activity), new f());
                    } else {
                        lg.a.f27369a.c("VideoFloat-pip", "stream 视频暂停，无需触发画中画", true);
                        return false;
                    }
                }
            } else {
                lg.a.f27369a.c("VideoFloat", "设置页pip开关被关闭了", true);
                return false;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01f1, code lost:
        if (r2 == null) goto L_0x01f3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final px.a h1() {
        /*
            r35 = this;
            r0 = r35
            com.transsion.videodetail.VideoDetailViewModel r1 = r35.o1()
            androidx.lifecycle.LiveData r1 = r1.w()
            java.lang.Object r1 = r1.f()
            com.transsion.videodetail.bean.VideoDetailStreamList r1 = (com.transsion.videodetail.bean.VideoDetailStreamList) r1
            r2 = 0
            if (r1 != 0) goto L_0x0014
            return r2
        L_0x0014:
            com.transsion.videodetail.VideoDetailViewModel r3 = r35.o1()
            androidx.lifecycle.LiveData r3 = r3.s()
            java.lang.Object r3 = r3.f()
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L_0x0025
            return r2
        L_0x0025:
            fo.a r4 = r0.f69673a
            if (r4 == 0) goto L_0x002f
            com.transsion.player.orplayer.g r4 = r4.getPlayer()
            r7 = r4
            goto L_0x0030
        L_0x002f:
            r7 = r2
        L_0x0030:
            fo.a r4 = r0.f69673a
            if (r4 == 0) goto L_0x003a
            com.transsion.player.ui.ORPlayerView r4 = r4.getPlayerView()
            r6 = r4
            goto L_0x003b
        L_0x003a:
            r6 = r2
        L_0x003b:
            fo.a r4 = r0.f69673a
            if (r4 == 0) goto L_0x0044
            com.avery.subtitle.widget.SimpleSubtitleView r4 = r4.getSubtitleView()
            goto L_0x0045
        L_0x0044:
            r4 = r2
        L_0x0045:
            fo.a r5 = r0.f69673a
            if (r5 == 0) goto L_0x004f
            android.view.ViewGroup r5 = r5.getSubtitleViewGroup()
            r8 = r5
            goto L_0x0050
        L_0x004f:
            r8 = r2
        L_0x0050:
            if (r6 == 0) goto L_0x005a
            if (r7 == 0) goto L_0x005a
            com.transsion.moviedetailapi.bean.Subject r5 = r0.f69675c
            if (r5 == 0) goto L_0x005a
            if (r4 != 0) goto L_0x005d
        L_0x005a:
            r1 = r2
            goto L_0x01fe
        L_0x005d:
            java.util.List r4 = r1.getStreams()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.k0(r4)
            com.transsion.videodetail.bean.VideoDetailStream r4 = (com.transsion.videodetail.bean.VideoDetailStream) r4
            com.transsion.player.enum.PlayMimeType r4 = r0.k1(r4)
            com.transsion.moviedetailapi.bean.Subject r5 = r0.f69675c
            kotlin.jvm.internal.Intrinsics.e(r5)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
            java.lang.String r31 = ""
            r14 = r31
        L_0x007f:
            boolean r9 = r3.hasNext()
            r16 = 0
            r13 = 1
            if (r9 == 0) goto L_0x0150
            java.lang.Object r9 = r3.next()
            com.transsion.videodetail.bean.VideoDetailMediaSource r9 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r9
            java.lang.String r10 = r5.getSubjectId()
            if (r10 != 0) goto L_0x0096
            r10 = r31
        L_0x0096:
            int r14 = r9.getEp()
            int r18 = r9.getSe()
            java.lang.String r11 = r5.getTitle()
            if (r11 != 0) goto L_0x00a7
            r20 = r31
            goto L_0x00a9
        L_0x00a7:
            r20 = r11
        L_0x00a9:
            java.lang.String r11 = r0.f69691s
            if (r11 != 0) goto L_0x00b0
            r21 = r31
            goto L_0x00b2
        L_0x00b0:
            r21 = r11
        L_0x00b2:
            java.util.List r9 = r9.getStreams()
            java.util.List r22 = r0.q1(r9)
            com.transsion.moviedetailapi.bean.Cover r9 = r5.getCover()
            if (r9 == 0) goto L_0x00ca
            java.lang.String r9 = r9.getUrl()
            if (r9 != 0) goto L_0x00c7
            goto L_0x00ca
        L_0x00c7:
            r23 = r9
            goto L_0x00cc
        L_0x00ca:
            r23 = r31
        L_0x00cc:
            com.transsion.moviedetailapi.bean.Cover r9 = r5.getCover()
            if (r9 == 0) goto L_0x00dc
            java.lang.String r9 = r9.getThumbnail()
            if (r9 != 0) goto L_0x00d9
            goto L_0x00dc
        L_0x00d9:
            r24 = r9
            goto L_0x00de
        L_0x00dc:
            r24 = r31
        L_0x00de:
            com.transsion.moviedetailapi.bean.Cover r9 = r5.getCover()
            if (r9 == 0) goto L_0x00ee
            java.lang.String r9 = r9.getAverageHueLight()
            if (r9 != 0) goto L_0x00eb
            goto L_0x00ee
        L_0x00eb:
            r32 = r9
            goto L_0x00f0
        L_0x00ee:
            r32 = r31
        L_0x00f0:
            java.lang.Integer r9 = r5.getDurationSeconds()
            if (r9 == 0) goto L_0x00fd
            int r9 = r9.intValue()
            r33 = r9
            goto L_0x00ff
        L_0x00fd:
            r33 = r16
        L_0x00ff:
            java.lang.Integer r9 = r5.getSubjectType()
            if (r9 == 0) goto L_0x0109
            int r13 = r9.intValue()
        L_0x0109:
            java.lang.String r28 = r5.getOps()
            java.lang.String r27 = r5.getTitle()
            go.a r11 = new go.a
            r9 = r11
            java.lang.Integer r25 = java.lang.Integer.valueOf(r13)
            r29 = 32832(0x8040, float:4.6007E-41)
            r30 = 0
            r12 = 0
            r17 = 0
            java.lang.String r19 = "stream_detail"
            r26 = 0
            r2 = r11
            r11 = r4
            r34 = r15
            r15 = r18
            r16 = r20
            r18 = r21
            r20 = r22
            r21 = r23
            r22 = r24
            r23 = r32
            r24 = r33
            r9.<init>(r10, r11, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            io.a r9 = io.a.f62019a
            java.lang.String r14 = r9.a(r2)
            com.transsion.moviedetailapi.bean.Subject r9 = r0.f69675c
            r2.A(r9)
            r9 = r34
            r9.add(r2)
            r15 = r9
            r2 = 0
            goto L_0x007f
        L_0x0150:
            r9 = r15
            lg.a$a r2 = lg.a.f27369a
            com.transsion.moviedetailapi.bean.Subject r3 = r0.f69675c
            if (r3 == 0) goto L_0x015c
            java.lang.String r3 = r3.getTitle()
            goto L_0x015d
        L_0x015c:
            r3 = 0
        L_0x015d:
            int r5 = r1.getSe()
            int r10 = r1.getEp()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "stream-----showFloat, title:"
            r11.append(r12)
            r11.append(r3)
            java.lang.String r3 = ",se:"
            r11.append(r3)
            r11.append(r5)
            java.lang.String r3 = ",ep:"
            r11.append(r3)
            r11.append(r10)
            java.lang.String r3 = r11.toString()
            java.lang.String r5 = "VideoFloat"
            r2.c(r5, r3, r13)
            com.transsion.videodetail.util.StreamFloatManager r2 = com.transsion.videodetail.util.StreamFloatManager.f69980b
            r2.v(r9)
            fo.a r2 = r0.f69673a
            if (r2 == 0) goto L_0x0199
            go.c r2 = r2.getPlayingStream()
            goto L_0x019a
        L_0x0199:
            r2 = 0
        L_0x019a:
            px.a r3 = new px.a
            com.transsion.videofloat.bean.FloatPlayType r9 = com.transsion.videofloat.bean.FloatPlayType.STREAM
            com.transsion.moviedetailapi.bean.Subject r5 = r0.f69675c
            if (r5 == 0) goto L_0x01ab
            java.lang.String r5 = r5.getSubjectId()
            if (r5 != 0) goto L_0x01a9
            goto L_0x01ab
        L_0x01a9:
            r10 = r5
            goto L_0x01ad
        L_0x01ab:
            r10 = r31
        L_0x01ad:
            int r11 = r1.getSe()
            int r12 = r1.getEp()
            if (r2 == 0) goto L_0x01bc
            java.lang.String r1 = r2.e()
            goto L_0x01bd
        L_0x01bc:
            r1 = 0
        L_0x01bd:
            java.lang.String r2 = "stream_detail"
            r5 = r3
            r15 = r13
            r13 = r1
            r1 = r14
            r14 = r2
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r3.I(r4)
            com.transsion.moviedetailapi.bean.Subject r2 = r0.f69675c
            if (r2 == 0) goto L_0x01d3
            java.lang.Integer r2 = r2.getSubjectType()
            goto L_0x01d4
        L_0x01d3:
            r2 = 0
        L_0x01d4:
            r3.J(r2)
            r3.C(r1)
            com.transsion.moviedetailapi.bean.Subject r1 = r0.f69675c
            if (r1 == 0) goto L_0x01f3
            java.lang.String r1 = r1.getOps()
            if (r1 == 0) goto L_0x01f3
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x01ec
            r16 = r15
        L_0x01ec:
            if (r16 == 0) goto L_0x01f0
            r2 = r1
            goto L_0x01f1
        L_0x01f0:
            r2 = 0
        L_0x01f1:
            if (r2 != 0) goto L_0x01f5
        L_0x01f3:
            java.lang.String r2 = r0.f69681i
        L_0x01f5:
            r3.A(r2)
            java.lang.String r1 = r0.f69691s
            r3.B(r1)
            return r3
        L_0x01fe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.StreamDetailFragment.h1():px.a");
    }

    /* access modifiers changed from: private */
    public static final void h2(FragmentActivity fragmentActivity, px.a aVar, FloatActionType floatActionType, StreamDetailFragment streamDetailFragment) {
        boolean z10;
        ox.e b11 = ox.e.f76209a.b();
        if (streamDetailFragment.f69698z == LongVodUiType.LAND) {
            z10 = true;
        } else {
            z10 = false;
        }
        b11.k(fragmentActivity, aVar, floatActionType, z10);
    }

    /* access modifiers changed from: private */
    public static final void i1(StreamDetailFragment streamDetailFragment, View view) {
        streamDetailFragment.requireActivity().finish();
    }

    /* access modifiers changed from: private */
    public static final Unit i2(StreamDetailFragment streamDetailFragment, FragmentActivity fragmentActivity, boolean z10) {
        fo.a aVar;
        if (z10 && (aVar = streamDetailFragment.f69673a) != null) {
            aVar.exitFullScreen();
        }
        fo.a aVar2 = streamDetailFragment.f69673a;
        if (aVar2 != null) {
            aVar2.setFloatIsShow(z10);
        }
        if (z10) {
            fragmentActivity.finish();
        }
        return Unit.f74408a;
    }

    private final IMemberApi j1() {
        return (IMemberApi) this.f69696x.getValue();
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j2() {
        /*
            r3 = this;
            android.view.View r0 = r3.f69693u
            r1 = 0
            if (r0 == 0) goto L_0x000a
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x0012
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            if (r0 == 0) goto L_0x001a
            android.view.View r2 = r3.f69693u
            r0.removeView(r2)
        L_0x001a:
            android.view.View r0 = r3.f69693u
            boolean r2 = r0 instanceof ok.a
            if (r2 == 0) goto L_0x0023
            r1 = r0
            ok.a r1 = (ok.a) r1
        L_0x0023:
            if (r1 == 0) goto L_0x002a
            java.lang.String r0 = "detail"
            r1.setPageStyle(r0)
        L_0x002a:
            g4.a r0 = r3.getMViewBinding()
            jx.i r0 = (jx.i) r0
            if (r0 == 0) goto L_0x0039
            android.widget.FrameLayout r0 = r0.f74350k
            if (r0 == 0) goto L_0x0039
            jg.c.k(r0)
        L_0x0039:
            g4.a r0 = r3.getMViewBinding()
            jx.i r0 = (jx.i) r0
            if (r0 == 0) goto L_0x0048
            android.widget.FrameLayout r0 = r0.f74350k
            if (r0 == 0) goto L_0x0048
            r0.removeAllViews()
        L_0x0048:
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            g4.a r1 = r3.getMViewBinding()
            jx.i r1 = (jx.i) r1
            if (r1 == 0) goto L_0x005f
            android.widget.FrameLayout r1 = r1.f74350k
            if (r1 == 0) goto L_0x005f
            android.view.View r2 = r3.f69693u
            r1.addView(r2, r0)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.StreamDetailFragment.j2():void");
    }

    private final PlayMimeType k1(VideoDetailStream videoDetailStream) {
        String str;
        String format;
        if (videoDetailStream == null || (format = videoDetailStream.getFormat()) == null) {
            str = null;
        } else {
            str = format.toUpperCase(Locale.ROOT);
            Intrinsics.g(str, "toUpperCase(...)");
        }
        if (Intrinsics.c(str, "DASH")) {
            return PlayMimeType.DASH;
        }
        if (Intrinsics.c(str, "HLS")) {
            return PlayMimeType.HLS;
        }
        return PlayMimeType.DEFAULT;
    }

    private final void k2() {
        fo.a aVar = this.f69673a;
        if (aVar != null) {
            aVar.showNoNetError();
        }
        this.Q = true;
    }

    private final MovieDetailViewModel l1() {
        return (MovieDetailViewModel) this.f69676d.getValue();
    }

    private final void l2() {
        Context context;
        int i11;
        LongVodPageType longVodPageType;
        String str;
        List<DubsInfo> l11;
        String str2;
        Integer subjectType;
        if (this.f69673a == null && (context = getContext()) != null) {
            Subject subject = this.f69675c;
            if (subject == null || (subjectType = subject.getSubjectType()) == null) {
                i11 = SubjectType.MOVIE.getValue();
            } else {
                i11 = subjectType.intValue();
            }
            if (i11 == SubjectType.MUSIC.getValue()) {
                longVodPageType = LongVodPageType.MUSIC;
            } else {
                longVodPageType = LongVodPageType.STREAM;
            }
            LongVodPageType longVodPageType2 = longVodPageType;
            i iVar = (i) getMViewBinding();
            if (iVar != null) {
                this.G = SystemClock.elapsedRealtime();
                LongVodPlayerView longVodPlayerView = new LongVodPlayerView(context);
                String name = longVodPageType2.name();
                Subject subject2 = this.f69675c;
                FrameLayout frameLayout = null;
                if (subject2 != null) {
                    str = subject2.getSubjectId();
                } else {
                    str = null;
                }
                String str3 = name + str;
                FrameLayout frameLayout2 = iVar.f74346g;
                LinearLayoutCompat linearLayoutCompat = iVar.f74353n.f61766f;
                Subject subject3 = this.f69675c;
                if (subject3 == null || (l11 = subject3.getDubs()) == null) {
                    l11 = CollectionsKt.l();
                }
                a.C0706a.a(longVodPlayerView, "stream_detail", longVodPageType2, str3, frameLayout2, linearLayoutCompat, l11, (LongVodContentType) null, 64, (Object) null);
                Subject subject4 = this.f69675c;
                if (subject4 != null) {
                    str2 = subject4.getGenre();
                } else {
                    str2 = null;
                }
                longVodPlayerView.initAdHelper(str2);
                i iVar2 = (i) getMViewBinding();
                if (iVar2 != null) {
                    frameLayout = iVar2.f74348i;
                }
                longVodPlayerView.setPortraitPremiumView(frameLayout);
                longVodPlayerView.setFeedBackVisible(true);
                longVodPlayerView.setAudioSelectCallback(new p(this));
                this.H = SystemClock.elapsedRealtime();
                this.I = SystemClock.elapsedRealtime();
                iVar.f74347h.addView(longVodPlayerView);
                this.f69673a = longVodPlayerView;
                longVodPlayerView.getViewTreeObserver().addOnGlobalLayoutListener(new g(longVodPlayerView, this));
            }
            Subject subject5 = this.f69675c;
            if (subject5 != null) {
                C1(subject5);
            }
            fo.a aVar = this.f69673a;
            if (aVar != null) {
                aVar.setCallback(new h(this));
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.transsion.videodetail.bean.VideoDetailMediaSource m1(com.transsion.baselib.db.video.VideoDetailPlayBean r12, java.util.List r13) {
        /*
            r11 = this;
            r0 = 1
            r1 = 0
            if (r12 != 0) goto L_0x005e
            lg.a$a r2 = lg.a.f27369a
            int r12 = r11.f69689q
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "getPlayingItem 无历史记录，se:"
            r3.append(r4)
            r3.append(r12)
            java.lang.String r4 = r3.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "videoDetail"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            int r12 = r11.f69689q
            if (r12 <= 0) goto L_0x0055
            r12 = r13
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L_0x002c:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x0048
            java.lang.Object r2 = r12.next()
            r3 = r2
            com.transsion.videodetail.bean.VideoDetailMediaSource r3 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r3
            int r4 = r3.getSe()
            int r5 = r11.f69689q
            if (r4 != r5) goto L_0x002c
            int r3 = r3.getEp()
            if (r3 != r0) goto L_0x002c
            r1 = r2
        L_0x0048:
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            if (r1 != 0) goto L_0x0145
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r13)
            r1 = r12
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            goto L_0x0145
        L_0x0055:
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r13)
            r1 = r12
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            goto L_0x0145
        L_0x005e:
            int r2 = r12.getSe()
            int r3 = r11.f69689q
            java.lang.String r4 = ", ep:"
            if (r2 == r3) goto L_0x00e2
            if (r3 <= 0) goto L_0x00e2
            int r2 = r12.getSe()
            if (r2 <= 0) goto L_0x00e2
            lg.a$a r5 = lg.a.f27369a
            int r2 = r12.getSe()
            int r12 = r12.getEp()
            int r3 = r11.f69689q
            int r6 = r11.f69690r
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "getPlayingItem 有历史记录，指定季，history se:"
            r7.append(r8)
            r7.append(r2)
            r7.append(r4)
            r7.append(r12)
            java.lang.String r12 = "， target se:"
            r7.append(r12)
            r7.append(r3)
            java.lang.String r12 = ", targetEp:"
            r7.append(r12)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "videoDetail"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            r12 = r13
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L_0x00b4:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x00d6
            java.lang.Object r2 = r12.next()
            r3 = r2
            com.transsion.videodetail.bean.VideoDetailMediaSource r3 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r3
            int r4 = r3.getSe()
            int r5 = r11.f69689q
            if (r4 != r5) goto L_0x00b4
            int r3 = r3.getEp()
            int r4 = r11.f69690r
            if (r4 <= 0) goto L_0x00d2
            goto L_0x00d3
        L_0x00d2:
            r4 = r0
        L_0x00d3:
            if (r3 != r4) goto L_0x00b4
            r1 = r2
        L_0x00d6:
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            if (r1 != 0) goto L_0x0145
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r13)
            r1 = r12
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            goto L_0x0145
        L_0x00e2:
            int r0 = r12.getSe()
            r11.f69688p = r0
            lg.a$a r5 = lg.a.f27369a
            int r0 = r12.getSe()
            int r2 = r12.getEp()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = "getPlayingItem 有历史记录，不指定季使用历史记录，se:"
            r3.append(r6)
            r3.append(r0)
            r3.append(r4)
            r3.append(r2)
            java.lang.String r7 = r3.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "videoDetail"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            r0 = r13
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0118:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x013a
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.videodetail.bean.VideoDetailMediaSource r3 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r3
            int r4 = r3.getSe()
            int r5 = r12.getSe()
            if (r4 != r5) goto L_0x0118
            int r3 = r3.getEp()
            int r4 = r12.getEp()
            if (r3 != r4) goto L_0x0118
            r1 = r2
        L_0x013a:
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            if (r1 != 0) goto L_0x0145
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r13)
            r1 = r12
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
        L_0x0145:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.StreamDetailFragment.m1(com.transsion.baselib.db.video.VideoDetailPlayBean, java.util.List):com.transsion.videodetail.bean.VideoDetailMediaSource");
    }

    /* access modifiers changed from: private */
    public static final Unit m2(StreamDetailFragment streamDetailFragment, DubsInfo dubsInfo) {
        Integer num;
        List<DubsInfo> dubs;
        Intrinsics.h(dubsInfo, "info");
        a.C0299a.g(lg.a.f27369a, "AudioSelectCallback " + dubsInfo, false, 2, (Object) null);
        Subject subject = streamDetailFragment.f69675c;
        if (subject == null || (dubs = subject.getDubs()) == null) {
            num = null;
        } else {
            Iterator<DubsInfo> it = dubs.iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                } else if (Intrinsics.c(it.next().getLanCode(), dubsInfo.getLanCode())) {
                    break;
                } else {
                    i11++;
                }
            }
            num = Integer.valueOf(i11);
        }
        if ((num != null && num.intValue() == -1) || dubsInfo.getSubjectId() == null) {
            a.C0299a.g(lg.a.f27369a, "AudioSelectCallback info can't find in dubs", false, 2, (Object) null);
        } else {
            streamDetailFragment.l1().P().q(dubsInfo);
        }
        return Unit.f74408a;
    }

    private final IPublishApi n1() {
        return (IPublishApi) this.f69679g.getValue();
    }

    private final void n2() {
        new tn.g(this, R$id.subjectDetailLayout, this.f69675c, "stream_detail", this.f69683k, false, false, 96, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public final VideoDetailViewModel o1() {
        return (VideoDetailViewModel) this.f69677e.getValue();
    }

    private final void o2(Subject subject) {
        MemberGuideBannerView memberGuideBannerView;
        MemberGuideBannerView memberGuideBannerView2;
        String str;
        Boolean bool;
        Integer num;
        Boolean bool2;
        RewardsCenterData rewardsCenterData;
        String str2;
        boolean z10;
        String str3;
        Lottery lottery;
        Lottery lottery2;
        MemberGuideBannerView memberGuideBannerView3;
        if (!TextUtils.equals(this.S, subject.getSubjectId())) {
            String subjectId = subject.getSubjectId();
            String str4 = "";
            if (subjectId == null) {
                subjectId = str4;
            }
            this.S = subjectId;
            this.R = ti.n.f63665a.b();
            if (h0.f57028a.d(subject)) {
                i iVar = (i) getMViewBinding();
                if (!(iVar == null || (memberGuideBannerView3 = iVar.f74349j) == null)) {
                    memberGuideBannerView3.setVisibility(0);
                }
                i iVar2 = (i) getMViewBinding();
                if (iVar2 != null && (memberGuideBannerView2 = iVar2.f74349j) != null) {
                    memberGuideBannerView2.setRefreshMemberInfo(new r(this, memberGuideBannerView2));
                    Subject subject2 = this.f69675c;
                    if (subject2 != null) {
                        str = subject2.getSubjectId();
                    } else {
                        str = null;
                    }
                    String str5 = this.R;
                    Class<IPremiumApi> cls = IPremiumApi.class;
                    IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(cls, new Object[0]);
                    if (iPremiumApi != null) {
                        bool = Boolean.valueOf(iPremiumApi.c());
                    } else {
                        bool = null;
                    }
                    IPremiumApi iPremiumApi2 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
                    if (iPremiumApi2 != null) {
                        num = iPremiumApi2.o();
                    } else {
                        num = null;
                    }
                    IPremiumApi iPremiumApi3 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
                    if (iPremiumApi3 != null) {
                        bool2 = Boolean.valueOf(iPremiumApi3.u());
                    } else {
                        bool2 = null;
                    }
                    MemberGuideBannerView.setMemberInfo$default(memberGuideBannerView2, "stream_detail", "video_detail/vip_banner", str5, str, false, bool, num, bool2, 16, (Object) null);
                    memberGuideBannerView2.setRadius(0.0f);
                    IRewardsCenterApi iRewardsCenterApi = (IRewardsCenterApi) TheRouter.d(IRewardsCenterApi.class, new Object[0]);
                    if (iRewardsCenterApi != null) {
                        rewardsCenterData = iRewardsCenterApi.a();
                    } else {
                        rewardsCenterData = null;
                    }
                    if (rewardsCenterData == null || (lottery2 = rewardsCenterData.getLottery()) == null || (str2 = lottery2.getActivityId()) == null) {
                        str2 = "0";
                    }
                    if (Integer.parseInt(str2) > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (rewardsCenterData == null || (lottery = rewardsCenterData.getLottery()) == null) {
                        str3 = null;
                    } else {
                        str3 = lottery.getBgImage();
                    }
                    MemberGuideBannerView.setZeroTreasureVisible$default(memberGuideBannerView2, z10, false, 2, (Object) null);
                    if (z10) {
                        if (str3 != null) {
                            str4 = str3;
                        }
                        memberGuideBannerView2.setZeroTreasureIcon(str4);
                    }
                    memberGuideBannerView2.setBtnClickListener(new s(this));
                    return;
                }
                return;
            }
            i iVar3 = (i) getMViewBinding();
            if (iVar3 != null && (memberGuideBannerView = iVar3.f74349j) != null) {
                memberGuideBannerView.setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit p2(StreamDetailFragment streamDetailFragment, MemberGuideBannerView memberGuideBannerView) {
        String str;
        Boolean bool;
        Integer num;
        Subject subject = streamDetailFragment.f69675c;
        Boolean bool2 = null;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        String str2 = streamDetailFragment.R;
        Class<IPremiumApi> cls = IPremiumApi.class;
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(cls, new Object[0]);
        if (iPremiumApi != null) {
            bool = Boolean.valueOf(iPremiumApi.c());
        } else {
            bool = null;
        }
        IPremiumApi iPremiumApi2 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
        if (iPremiumApi2 != null) {
            num = iPremiumApi2.o();
        } else {
            num = null;
        }
        IPremiumApi iPremiumApi3 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
        if (iPremiumApi3 != null) {
            bool2 = Boolean.valueOf(iPremiumApi3.u());
        }
        memberGuideBannerView.setMemberInfo("stream_detail", "video_detail/vip_banner", str2, str, true, bool, num, bool2);
        return Unit.f74408a;
    }

    private final List q1(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VideoDetailStream videoDetailStream = (VideoDetailStream) it.next();
                arrayList.add(new go.c(k1(videoDetailStream), videoDetailStream.getId(), videoDetailStream.getUrl(), videoDetailStream.getResolutions(), videoDetailStream.getSize(), videoDetailStream.getDuration(), videoDetailStream.getSignCookie(), (String) null, 128, (DefaultConstructorMarker) null));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void q2(StreamDetailFragment streamDetailFragment, View view) {
        PlaybackInterceptionManager playbackInterceptionManager;
        fo.a aVar = streamDetailFragment.f69673a;
        if (aVar != null && (playbackInterceptionManager = aVar.getPlaybackInterceptionManager()) != null) {
            PlaybackInterceptionManager.X(playbackInterceptionManager, true, "video_detail/vip_banner", streamDetailFragment.R, false, 8, (Object) null);
        }
    }

    private final void r1() {
        if (this.f69675c == null) {
            a.C0299a.f(lg.a.f27369a, "videoDetail", "PlayInfoLive  mMovieDetailBean==null", false, 4, (Object) null);
            return;
        }
        VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList) o1().w().f();
        if (videoDetailStreamList == null) {
            a.C0299a.f(lg.a.f27369a, "videoDetail", "PlayInfoLive playInfo==null", false, 4, (Object) null);
            return;
        }
        VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) o1().x().f();
        if (videoDetailMediaSource == null) {
            a.C0299a.f(lg.a.f27369a, "videoDetail", "PlayInfoLive media==null", false, 4, (Object) null);
        } else if (Intrinsics.c(videoDetailStreamList, this.M)) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "videoDetail", "PlayInfoLive data:" + videoDetailStreamList + "  media:" + videoDetailMediaSource + "  重复播放数据，不处理", false, 4, (Object) null);
        } else if (videoDetailMediaSource.getEp() == videoDetailStreamList.getEp() && videoDetailMediaSource.getSe() == videoDetailStreamList.getSe()) {
            this.M = videoDetailStreamList;
            e1();
            W1(videoDetailStreamList);
        } else {
            a.C0299a aVar2 = lg.a.f27369a;
            a.C0299a.f(aVar2, "videoDetail", "PlayInfoLive data:" + videoDetailStreamList + "  media:" + videoDetailMediaSource + "  不相同，不播放", false, 4, (Object) null);
        }
    }

    private final void r2() {
        BubbleTextView bubbleTextView;
        i iVar;
        DownloadView downloadView;
        i iVar2;
        DownloadView downloadView2;
        BubbleTextView bubbleTextView2;
        if (!Y0() || (iVar = (i) getMViewBinding()) == null || (downloadView = iVar.f74343d) == null || downloadView.getVisibility() != 0 || (iVar2 = (i) getMViewBinding()) == null || (downloadView2 = iVar2.f74343d) == null || downloadView2.getShowType() != 0) {
            i iVar3 = (i) getMViewBinding();
            if (iVar3 != null && (bubbleTextView = iVar3.f74341b) != null) {
                jg.c.g(bubbleTextView);
                return;
            }
            return;
        }
        i iVar4 = (i) getMViewBinding();
        if (!(iVar4 == null || (bubbleTextView2 = iVar4.f74341b) == null)) {
            jg.c.k(bubbleTextView2);
        }
        Z0();
    }

    private final void s1() {
        BubbleTextView bubbleTextView;
        BubbleTextView bubbleTextView2;
        BubbleTextView bubbleTextView3;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (bubbleTextView3 = iVar.f74341b) == null)) {
            bubbleTextView3.setOnClickListener(new b0(this));
        }
        i iVar2 = (i) getMViewBinding();
        if (!(iVar2 == null || (bubbleTextView2 = iVar2.f74341b) == null)) {
            jg.c.k(bubbleTextView2);
        }
        Z0();
        i iVar3 = (i) getMViewBinding();
        if (iVar3 != null && (bubbleTextView = iVar3.f74341b) != null) {
            jg.c.g(bubbleTextView);
        }
    }

    private final void s2(int i11) {
        HashMap g11;
        ResourceDetectors resourceDetector;
        DownloadView downloadView;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (downloadView = iVar.f74343d) == null)) {
            downloadView.setVisibility(i11);
        }
        Subject subject = this.f69675c;
        if (!(subject == null || (resourceDetector = subject.getResourceDetector()) == null)) {
            resourceDetector.getResourceId();
            resourceDetector.isMultiResolution();
        }
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str = (String) g11.put(CampaignEx.KEY_SHOW_TYPE, "download_subject");
        }
        r2();
    }

    private final void showLoading() {
        LinearLayout b11;
        i iVar;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Context context = getContext();
        if (context != null) {
            if (this.P == null) {
                LayoutInflater from = LayoutInflater.from(context);
                i iVar2 = (i) getMViewBinding();
                if (iVar2 != null) {
                    frameLayout2 = iVar2.f74347h;
                } else {
                    frameLayout2 = null;
                }
                this.P = j.c(from, frameLayout2, false);
            }
            j jVar = this.P;
            if (jVar != null && (b11 = jVar.getRoot()) != null) {
                if (!(b11.getParent() != null || (iVar = (i) getMViewBinding()) == null || (frameLayout = iVar.f74347h) == null)) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    layoutParams.bottomMargin = com.blankj.utilcode.util.i.e(20.0f);
                    Unit unit = Unit.f74408a;
                    frameLayout.addView(b11, layoutParams);
                }
                jg.c.k(b11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void t1(StreamDetailFragment streamDetailFragment, View view) {
        a.C0299a.f(lg.a.f27369a, "videoDetail", "Click activity tip", false, 4, (Object) null);
        streamDetailFragment.f69692t = true;
        Intrinsics.e(view);
        jg.c.g(view);
    }

    static /* synthetic */ void t2(StreamDetailFragment streamDetailFragment, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        streamDetailFragment.s2(i11);
    }

    private final void u1() {
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        Subject subject = this.f69675c;
        i iVar = (i) getMViewBinding();
        if (iVar != null) {
            magicIndicator = iVar.f74354o;
        } else {
            magicIndicator = null;
        }
        i iVar2 = (i) getMViewBinding();
        if (iVar2 != null) {
            viewPager2 = iVar2.f74356q;
        } else {
            viewPager2 = null;
        }
        this.f69674b = new tn.e(this, subject, magicIndicator, viewPager2, "stream_detail", false, false, new q(this), 96, (DefaultConstructorMarker) null);
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void u2() {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            com.transsion.videodetail.VideoDetailViewModel r2 = r9.o1()
            androidx.lifecycle.LiveData r2 = r2.z()
            java.lang.Object r2 = r2.f()
            com.transsion.moviedetailapi.bean.ResourcesSeasonList r2 = (com.transsion.moviedetailapi.bean.ResourcesSeasonList) r2
            if (r2 == 0) goto L_0x0107
            com.transsion.moviedetailapi.bean.Subject r3 = r9.f69675c
            if (r3 != 0) goto L_0x0018
            goto L_0x0107
        L_0x0018:
            r4 = 8
            java.lang.String r5 = "data_key_resource_detectors"
            java.lang.String r6 = "beginTransaction()"
            java.lang.String r7 = "getChildFragmentManager(...)"
            if (r3 == 0) goto L_0x0058
            boolean r3 = r3.isFamilyModeIntercept()
            if (r3 != r1) goto L_0x0058
            androidx.fragment.app.FragmentManager r2 = r9.getChildFragmentManager()
            kotlin.jvm.internal.Intrinsics.g(r2, r7)
            androidx.fragment.app.w r2 = r2.p()
            kotlin.jvm.internal.Intrinsics.g(r2, r6)
            com.transsion.moviedetail.fragment.ResourceDetectorFamilyModeFragment r3 = new com.transsion.moviedetail.fragment.ResourceDetectorFamilyModeFragment
            r3.<init>()
            com.transsion.moviedetailapi.bean.Subject r6 = r9.f69675c
            kotlin.Pair r5 = kotlin.TuplesKt.a(r5, r6)
            kotlin.Pair[] r1 = new kotlin.Pair[r1]
            r1[r0] = r5
            android.os.Bundle r0 = androidx.core.os.d.b(r1)
            r3.setArguments(r0)
            int r0 = com.transsion.videodetail.R$id.resourceDetectorGroup
            r2.s(r0, r3)
            r2.j()
            r9.s2(r4)
            return
        L_0x0058:
            boolean r3 = r2.isNoSource()
            r3 = r3 ^ r1
            r9.B = r3
            boolean r3 = r2.isNoSource()
            r8 = 0
            if (r3 == 0) goto L_0x0092
            androidx.fragment.app.FragmentManager r0 = r9.getChildFragmentManager()
            kotlin.jvm.internal.Intrinsics.g(r0, r7)
            androidx.fragment.app.w r0 = r0.p()
            kotlin.jvm.internal.Intrinsics.g(r0, r6)
            com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment r1 = new com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment
            r1.<init>()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.transsion.moviedetailapi.bean.Subject r6 = r9.f69675c
            r3.putSerializable(r5, r6)
            r1.setArguments(r3)
            int r3 = com.transsion.videodetail.R$id.resourceDetectorGroup
            r0.s(r3, r1)
            r0.j()
            r9.s2(r4)
            goto L_0x00e8
        L_0x0092:
            androidx.fragment.app.FragmentManager r3 = r9.getChildFragmentManager()
            kotlin.jvm.internal.Intrinsics.g(r3, r7)
            androidx.fragment.app.w r3 = r3.p()
            kotlin.jvm.internal.Intrinsics.g(r3, r6)
            com.transsion.videodetail.VideoEpisodeFragment r4 = new com.transsion.videodetail.VideoEpisodeFragment
            r4.<init>()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            com.transsion.moviedetailapi.bean.Subject r7 = r9.f69675c
            r6.putSerializable(r5, r7)
            java.lang.String r5 = "ops"
            java.lang.String r7 = r9.f69681i
            r6.putString(r5, r7)
            java.lang.String r5 = "auto_play"
            boolean r7 = r9.f69685m
            r6.putBoolean(r5, r7)
            java.lang.String r5 = "auto_play_resource_id"
            java.lang.String r7 = r9.f69686n
            r6.putString(r5, r7)
            java.lang.String r5 = "module_name"
            java.lang.String r7 = r9.f69683k
            r6.putString(r5, r7)
            java.lang.String r5 = "season"
            int r7 = r9.f69688p
            r6.putInt(r5, r7)
            r4.setArguments(r6)
            int r5 = com.transsion.videodetail.R$id.resourceDetectorGroup
            r3.s(r5, r4)
            com.transsion.videodetail.k r5 = new com.transsion.videodetail.k
            r5.<init>(r9)
            r4.P0(r5)
            r3.j()
            t2(r9, r0, r1, r8)
        L_0x00e8:
            boolean r0 = r2.isNoSource()
            if (r0 == 0) goto L_0x0104
            com.transsion.moviedetailapi.bean.Subject r0 = r9.f69675c
            r9.d2(r0)
            androidx.fragment.app.FragmentActivity r0 = r9.getActivity()
            boolean r1 = r0 instanceof com.transsion.baseui.activity.BaseMusicFloatActivity
            if (r1 == 0) goto L_0x00fe
            r8 = r0
            com.transsion.baseui.activity.BaseMusicFloatActivity r8 = (com.transsion.baseui.activity.BaseMusicFloatActivity) r8
        L_0x00fe:
            if (r8 == 0) goto L_0x0107
            r8.showMusicFloating()
            goto L_0x0107
        L_0x0104:
            r9.l2()
        L_0x0107:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.StreamDetailFragment.u2():void");
    }

    /* access modifiers changed from: private */
    public static final Unit v1(StreamDetailFragment streamDetailFragment, int i11) {
        GradientTextView gradientTextView;
        DownloadView downloadView;
        Subject subject;
        DownloadView downloadView2;
        boolean z10;
        int i12;
        int i13 = 8;
        boolean z11 = true;
        if (!streamDetailFragment.B || ((subject = streamDetailFragment.f69675c) != null && subject.isFamilyModeIntercept())) {
            i iVar = (i) streamDetailFragment.getMViewBinding();
            if (!(iVar == null || (downloadView = iVar.f74343d) == null)) {
                jg.c.g(downloadView);
            }
        } else {
            i iVar2 = (i) streamDetailFragment.getMViewBinding();
            if (!(iVar2 == null || (downloadView2 = iVar2.f74343d) == null)) {
                if (i11 != 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                downloadView2.setVisibility(i12);
            }
        }
        i iVar3 = (i) streamDetailFragment.getMViewBinding();
        if (!(iVar3 == null || (gradientTextView = iVar3.f74360u) == null)) {
            if (i11 != 1) {
                z11 = false;
            }
            if (z11) {
                i13 = 0;
            }
            gradientTextView.setVisibility(i13);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v2(StreamDetailFragment streamDetailFragment, DubsInfo dubsInfo) {
        Integer num;
        List<DubsInfo> dubs;
        Intrinsics.h(dubsInfo, "info");
        a.C0299a.g(lg.a.f27369a, "AudioSelectCallback " + dubsInfo, false, 2, (Object) null);
        Subject subject = streamDetailFragment.f69675c;
        if (subject == null || (dubs = subject.getDubs()) == null) {
            num = null;
        } else {
            Iterator<DubsInfo> it = dubs.iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                } else if (Intrinsics.c(it.next().getLanCode(), dubsInfo.getLanCode())) {
                    break;
                } else {
                    i11++;
                }
            }
            num = Integer.valueOf(i11);
        }
        if ((num != null && num.intValue() == -1) || dubsInfo.getSubjectId() == null) {
            a.C0299a.g(lg.a.f27369a, "AudioSelectCallback info can't find in dubs", false, 2, (Object) null);
        } else {
            streamDetailFragment.l1().P().q(dubsInfo);
        }
        return Unit.f74408a;
    }

    private final void w1() {
        DownloadView downloadView;
        DownloadView downloadView2;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (downloadView2 = iVar.f74343d) == null)) {
            DownloadView.setAttrs$default(downloadView2, (Integer) null, Float.valueOf((float) com.transsion.core.utils.e.g(16.0f)), (Integer) null, 5, (Object) null);
        }
        i iVar2 = (i) getMViewBinding();
        if (iVar2 != null && (downloadView = iVar2.f74343d) != null) {
            downloadView.setOnClickListener(new f(this));
        }
    }

    private final void w2(Subject subject) {
        String str;
        View view;
        View view2;
        FrameLayout frameLayout;
        Subject subject2;
        this.f69675c = subject;
        String str2 = null;
        if (subject != null) {
            str = subject.getGenre();
        } else {
            str = null;
        }
        N1(str);
        if (!this.f69694v) {
            y1();
            R1(true);
        }
        Subject subject3 = this.f69675c;
        if (subject3 != null) {
            str2 = subject3.getOps();
        }
        if ((str2 == null || str2.length() == 0) && (subject2 = this.f69675c) != null) {
            subject2.setOps(this.f69681i);
        }
        ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) o1().z().f();
        Subject subject4 = this.f69675c;
        if (subject4 != null && subject4.isFamilyModeIntercept()) {
            i iVar = (i) getMViewBinding();
            if (!(iVar == null || (frameLayout = iVar.f74347h) == null)) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                    bVar.height = dk.a.b(48);
                    frameLayout.setLayoutParams(bVar);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            i iVar2 = (i) getMViewBinding();
            if (!(iVar2 == null || (view2 = iVar2.f74361v) == null)) {
                jg.c.g(view2);
            }
            i iVar3 = (i) getMViewBinding();
            if (!(iVar3 == null || (view = iVar3.f74362w) == null)) {
                view.setBackgroundResource(R$color.bg_01);
            }
        } else if (resourcesSeasonList != null && resourcesSeasonList.isNoSource()) {
            d2(this.f69675c);
        }
        u1();
        a2();
    }

    /* access modifiers changed from: private */
    public static final void x1(StreamDetailFragment streamDetailFragment, View view) {
        ResourceDetectors resourceDetector;
        List<DownloadItem> resolutionList;
        Integer num;
        Subject subject;
        ResourceDetectors resourceDetector2;
        ResourceDetectors resourceDetector3;
        List<DownloadItem> resolutionList2;
        Subject subject2 = streamDetailFragment.f69675c;
        if (!(subject2 == null || (resourceDetector = subject2.getResourceDetector()) == null || (resolutionList = resourceDetector.getResolutionList()) == null || !(!resolutionList.isEmpty()))) {
            Subject subject3 = streamDetailFragment.f69675c;
            if (subject3 == null || (resourceDetector3 = subject3.getResourceDetector()) == null || (resolutionList2 = resourceDetector3.getResolutionList()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(resolutionList2.size());
            }
            Intrinsics.e(num);
            if (!(num.intValue() <= 1 || (subject = streamDetailFragment.f69675c) == null || (resourceDetector2 = subject.getResourceDetector()) == null)) {
                resourceDetector2.setType(1);
            }
        }
        streamDetailFragment.c1();
        streamDetailFragment.d1();
    }

    private final void y1() {
        String str;
        String genre;
        String str2;
        IGameResApi iGameResApi;
        GameInfoType gameInfoType;
        SubjectGameInfo gameInfo;
        SubjectGameInfo gameInfo2;
        SubjectGameInfo gameInfo3;
        SubjectGameInfo gameInfo4;
        this.f69694v = true;
        Subject subject = this.f69675c;
        String str3 = null;
        if (subject == null || (gameInfo4 = subject.getGameInfo()) == null) {
            str = null;
        } else {
            str = gameInfo4.getType();
        }
        if (!(str == null || str.length() == 0)) {
            Subject subject2 = this.f69675c;
            if (subject2 == null || (gameInfo3 = subject2.getGameInfo()) == null) {
                str2 = null;
            } else {
                str2 = gameInfo3.getItemId();
            }
            if (!(str2 == null || str2.length() == 0)) {
                a.C0299a.f(lg.a.f27369a, "GameResLoader", "stream detail game initGameRes", false, 4, (Object) null);
                Context context = getContext();
                if (context != null && (iGameResApi = (IGameResApi) TheRouter.d(IGameResApi.class, new Object[0])) != null) {
                    Subject subject3 = this.f69675c;
                    if (subject3 == null || (gameInfo2 = subject3.getGameInfo()) == null) {
                        gameInfoType = null;
                    } else {
                        gameInfoType = gameInfo2.getGameInfoType();
                    }
                    Intrinsics.e(gameInfoType);
                    Subject subject4 = this.f69675c;
                    if (!(subject4 == null || (gameInfo = subject4.getGameInfo()) == null)) {
                        str3 = gameInfo.getItemId();
                    }
                    String str4 = str3;
                    Intrinsics.e(str4);
                    iGameResApi.a(context, "stream_detail", gameInfoType, str4, new t(this));
                    return;
                }
                return;
            }
        }
        Subject subject5 = this.f69675c;
        if (subject5 != null && (genre = subject5.getGenre()) != null) {
            String lowerCase = genre.toLowerCase(Locale.ROOT);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && StringsKt.c0(lowerCase, "game", false, 2, (Object) null)) {
                a.C0299a.l(lg.a.f27369a, "GameResLoader", "stream detail,  game is null", false, 4, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit z1(StreamDetailFragment streamDetailFragment, View view) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        streamDetailFragment.f69693u = view;
        if (view == null) {
            i iVar = (i) streamDetailFragment.getMViewBinding();
            if (!(iVar == null || (frameLayout2 = iVar.f74350k) == null)) {
                jg.c.g(frameLayout2);
            }
            i iVar2 = (i) streamDetailFragment.getMViewBinding();
            if (!(iVar2 == null || (frameLayout = iVar2.f74350k) == null)) {
                frameLayout.removeAllViews();
            }
        } else {
            streamDetailFragment.j2();
        }
        return Unit.f74408a;
    }

    public void R(Function0 function0) {
        this.A = function0;
    }

    public final void Y1() {
        com.transsion.player.orplayer.g gVar;
        fo.a aVar;
        ox.c cVar = ox.c.f76208a;
        fo.a aVar2 = this.f69673a;
        if (aVar2 != null) {
            gVar = aVar2.getPlayer();
        } else {
            gVar = null;
        }
        if (!cVar.c(gVar) && (aVar = this.f69673a) != null) {
            aVar.release();
        }
    }

    public final void f2(Subject subject) {
        DownloadView downloadView;
        DownloadView downloadView2;
        DownloadView downloadView3;
        DownloadView downloadView4;
        DownloadView downloadView5;
        DownloadView downloadView6;
        Integer requireMemberType;
        DownloadView downloadView7;
        DownloadView downloadView8;
        DownloadView downloadView9;
        Intrinsics.h(subject, "data");
        if (h0.f57028a.d(subject)) {
            VipInfo vipInfo = subject.getVipInfo();
            if (vipInfo == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
                i iVar = (i) getMViewBinding();
                if (!(iVar == null || (downloadView6 = iVar.f74343d) == null)) {
                    downloadView6.setBackgroundResource(R$drawable.bg_btn_radius_20);
                }
                i iVar2 = (i) getMViewBinding();
                if (!(iVar2 == null || (downloadView5 = iVar2.f74343d) == null)) {
                    downloadView5.setDownloadIconSrc(R$drawable.ic_download_btn_left_dark);
                }
                i iVar3 = (i) getMViewBinding();
                if (iVar3 != null && (downloadView4 = iVar3.f74343d) != null) {
                    downloadView4.setIcTintColor(Integer.valueOf(R$color.gray_dark_00));
                    return;
                }
                return;
            }
            i iVar4 = (i) getMViewBinding();
            if (!(iVar4 == null || (downloadView9 = iVar4.f74343d) == null)) {
                downloadView9.setBackgroundResource(R$drawable.bg_btn_radius_20_2);
            }
            i iVar5 = (i) getMViewBinding();
            if (!(iVar5 == null || (downloadView8 = iVar5.f74343d) == null)) {
                downloadView8.setDownloadIconSrc(R$mipmap.p_v2_premium);
            }
            i iVar6 = (i) getMViewBinding();
            if (iVar6 != null && (downloadView7 = iVar6.f74343d) != null) {
                downloadView7.setIcTintColor((Integer) null);
                return;
            }
            return;
        }
        i iVar7 = (i) getMViewBinding();
        if (!(iVar7 == null || (downloadView3 = iVar7.f74343d) == null)) {
            downloadView3.setBackgroundResource(R$drawable.bg_btn_radius_20);
        }
        i iVar8 = (i) getMViewBinding();
        if (!(iVar8 == null || (downloadView2 = iVar8.f74343d) == null)) {
            downloadView2.setDownloadIconSrc(R$drawable.ic_download_btn_left_dark);
        }
        i iVar9 = (i) getMViewBinding();
        if (iVar9 != null && (downloadView = iVar9.f74343d) != null) {
            downloadView.setIcTintColor(Integer.valueOf(R$color.gray_dark_00));
        }
    }

    public View getLoadingView() {
        View inflate = LayoutInflater.from(requireContext()).inflate(R$layout.default_movie_detail_skeleton_drawing_layout, getFlStateView(), false);
        ((AppCompatImageView) inflate.findViewById(R$id.ivBack)).setOnClickListener(new g(this));
        return inflate;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        i iVar = (i) getMViewBinding();
        if (iVar != null) {
            iVar.f74351l.setOnClickListener(new a0(this));
        }
    }

    public void initViewData() {
        View view;
        this.J = SystemClock.elapsedRealtime();
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (view = iVar.f74362w) == null)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.height = com.blankj.utilcode.util.d.c();
                view.setLayoutParams(bVar);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        requireActivity().getOnBackPressedDispatcher().i(this, new c(this));
        s1();
        w1();
        E1();
    }

    public void initViewModel() {
        MovieDetailViewModel l12 = l1();
        l12.F().j(this, new e(new c(this)));
        l12.K().j(this, new e(new n(this)));
        o1().z().j(this, new e(new v(this)));
        o1().s().j(this, new e(new w(this)));
        o1().x().j(this, new e(new x(this)));
        o1().u().j(this, new e(new y(this)));
        l1().P().j(this, new e(new z(this)));
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return true;
    }

    public void loadDefaultData() {
        P1(this, false, 1, (Object) null);
        this.K = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("stream_detail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MovieDetailActivity.f55825t.a("videoDetail------- onCreate ------");
        m.f34545a.l(this.L);
        this.C = new NativeCardPageAdHelper(v.a(this));
    }

    public void onDestroy() {
        super.onDestroy();
        S1();
        setMViewBinding(null);
        NativeCardPageAdHelper nativeCardPageAdHelper = this.C;
        if (nativeCardPageAdHelper != null) {
            nativeCardPageAdHelper.x();
        }
        this.C = null;
    }

    public void onHomeClick() {
        super.onHomeClick();
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "StreamDetail onHomeClick", false, 4, (Object) null);
        g2(FloatActionType.HOME);
    }

    public void onPause() {
        com.transsion.player.orplayer.g gVar;
        super.onPause();
        ox.c cVar = ox.c.f76208a;
        fo.a aVar = this.f69673a;
        if (aVar != null) {
            gVar = aVar.getPlayer();
        } else {
            gVar = null;
        }
        if (!cVar.c(gVar)) {
            o1().w().o(this.N);
        }
        R1(false);
        NativeCardPageAdHelper nativeCardPageAdHelper = this.C;
        if (nativeCardPageAdHelper != null) {
            nativeCardPageAdHelper.C();
        }
    }

    public void onPictureInPictureModeChanged(boolean z10) {
        fo.a aVar;
        super.onPictureInPictureModeChanged(z10);
        if (z10) {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                px.a h12 = h1();
                if (h12 != null && Build.VERSION.SDK_INT >= 31) {
                    a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "onPictureInPictureModeChanged stream--- updateData==2", false, 4, (Object) null);
                    ox.e.f76209a.b().h(activity, h12);
                }
            } else {
                return;
            }
        }
        ox.e.f76209a.b().onPipModeChanged(z10);
        fo.a aVar2 = this.f69673a;
        if (aVar2 != null) {
            aVar2.onPipModeChanged(z10);
        }
        if (!z10 && (aVar = this.f69673a) != null) {
            aVar.exitFullScreen();
        }
    }

    public void onRecentClick() {
        super.onRecentClick();
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "StreamDetail onRecentClick", false, 4, (Object) null);
        g2(FloatActionType.HOME);
    }

    public void onResume() {
        boolean z10;
        MemberGuideBannerView memberGuideBannerView;
        MemberGuideBannerView memberGuideBannerView2;
        MemberGuideBannerView memberGuideBannerView3;
        super.onResume();
        fo.a aVar = this.f69673a;
        if (aVar != null) {
            aVar.onViewResume();
        }
        o1().w().k(this.N);
        R1(true);
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            z10 = iPremiumApi.c();
        } else {
            z10 = false;
        }
        if (z10) {
            i iVar = (i) getMViewBinding();
            if (iVar != null && (memberGuideBannerView3 = iVar.f74349j) != null) {
                memberGuideBannerView3.setVisibility(8);
            }
        } else if (h0.f57028a.d(this.f69675c)) {
            i iVar2 = (i) getMViewBinding();
            if (iVar2 != null && (memberGuideBannerView2 = iVar2.f74349j) != null) {
                memberGuideBannerView2.setVisibility(0);
            }
        } else {
            i iVar3 = (i) getMViewBinding();
            if (iVar3 != null && (memberGuideBannerView = iVar3.f74349j) != null) {
                memberGuideBannerView.setVisibility(8);
            }
        }
    }

    public void onStop() {
        com.transsion.player.orplayer.g gVar;
        fo.a aVar;
        super.onStop();
        fo.a aVar2 = this.f69673a;
        if (aVar2 != null) {
            aVar2.onSaveHistory();
        }
        ox.c cVar = ox.c.f76208a;
        fo.a aVar3 = this.f69673a;
        if (aVar3 != null) {
            gVar = aVar3.getPlayer();
        } else {
            gVar = null;
        }
        if (!cVar.c(gVar) && (aVar = this.f69673a) != null) {
            aVar.onViewPause();
        }
    }

    /* renamed from: p1 */
    public i getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i c11 = i.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void receiveArguments() {
        Long l11;
        long j11;
        String str;
        String str2;
        boolean z10;
        boolean z11;
        String str3;
        int i11;
        int i12;
        Bundle arguments = getArguments();
        String str4 = null;
        if (arguments != null) {
            l11 = Long.valueOf(arguments.getLong("ts_enter", 0));
        } else {
            l11 = null;
        }
        if (l11 != null && l11.longValue() == 0) {
            l11 = null;
        }
        if (l11 != null) {
            j11 = l11.longValue();
        } else {
            j11 = SystemClock.elapsedRealtime();
        }
        this.D = j11;
        this.f69691s = hj.i.f61672a.i();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("ops");
        } else {
            str = null;
        }
        this.f69681i = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString("id");
        } else {
            str2 = null;
        }
        this.f69680h = str2;
        Bundle arguments4 = getArguments();
        int i13 = 0;
        if (arguments4 != null) {
            z10 = arguments4.getBoolean("auto_download");
        } else {
            z10 = false;
        }
        this.f69684l = z10;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            z11 = arguments5.getBoolean("auto_play");
        } else {
            z11 = false;
        }
        this.f69685m = z11;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            str3 = arguments6.getString("auto_play_resource_id");
        } else {
            str3 = null;
        }
        this.f69686n = str3;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            i11 = arguments7.getInt("yy_preload_id");
        } else {
            i11 = 0;
        }
        this.f69687o = i11;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            str4 = arguments8.getString("module_name");
        }
        this.f69683k = str4;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            i12 = arguments9.getInt("season");
        } else {
            i12 = 0;
        }
        this.f69689q = i12;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            i13 = arguments10.getInt("episode");
        }
        this.f69690r = i13;
        int i14 = this.f69689q;
        if (i14 <= 0) {
            i14 = 1;
        }
        this.f69688p = i14;
        MovieDetailViewModel l12 = l1();
        int i15 = this.f69687o;
        String str5 = this.f69680h;
        if (str5 == null) {
            str5 = "";
        }
        l12.S(i15, str5, Integer.valueOf(this.f69688p));
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.j(this.f69691s);
        }
    }

    public void retryLoadData() {
        if (this.f69675c == null) {
            loadDefaultData();
        }
    }
}
