package com.transsion.videodetail.music.ui;

import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.report.l;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.bean.GameInfoType;
import com.transsion.commercializationapi.IGameResApi;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.fragment.ResourceDetectorEmptyFragment;
import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.publish.api.IPublishApi;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.VideoEpisodeFragment;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicStateEnum;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.videodetail.music.widget.MusicDetailListOperateView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import fo.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import jx.j;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

@SourceDebugExtension
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002ñ\u0001\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0012J\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010\u0012J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u0006J\u0019\u00104\u001a\u00020\f2\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u0010\u0006J\u000f\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u0010\u0006J\u0019\u00109\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b9\u0010*J\u000f\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010\u0006J\u000f\u0010;\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\fH\u0002¢\u0006\u0004\b<\u0010\u0006J\u000f\u0010=\u001a\u00020\fH\u0002¢\u0006\u0004\b=\u0010\u0006J\u0017\u0010>\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010\u0012J)\u0010D\u001a\u0004\u0018\u00010B2\b\u0010@\u001a\u0004\u0018\u00010?2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0AH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010\u0006J\u0019\u0010I\u001a\u00020\f2\b\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bI\u0010JJ%\u0010M\u001a\b\u0012\u0004\u0012\u00020&0%2\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010AH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020P2\u0006\u0010O\u001a\u00020KH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\fH\u0002¢\u0006\u0004\bS\u0010\u0006J\u000f\u0010T\u001a\u00020\fH\u0002¢\u0006\u0004\bT\u0010\u0006J\u000f\u0010U\u001a\u00020\fH\u0002¢\u0006\u0004\bU\u0010\u0006J\u000f\u0010V\u001a\u00020\fH\u0002¢\u0006\u0004\bV\u0010\u0006J\u000f\u0010W\u001a\u00020\tH\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\fH\u0002¢\u0006\u0004\bY\u0010\u0006J\u0017\u0010[\u001a\u00020\f2\u0006\u0010Z\u001a\u00020\tH\u0002¢\u0006\u0004\b[\u0010\u0017J\u0017\u0010]\u001a\u00020\f2\u0006\u0010\\\u001a\u00020\tH\u0003¢\u0006\u0004\b]\u0010\u0017J\u000f\u0010^\u001a\u00020\fH\u0003¢\u0006\u0004\b^\u0010\u0006J\u000f\u0010_\u001a\u00020\fH\u0003¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010`\u001a\u00020\fH\u0003¢\u0006\u0004\b`\u0010\u0006J\u0017\u0010c\u001a\u00020\f2\u0006\u0010b\u001a\u00020aH\u0003¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\fH\u0003¢\u0006\u0004\be\u0010\u0006J\u0019\u0010h\u001a\u00020\f2\b\u0010g\u001a\u0004\u0018\u00010fH\u0003¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u00020\f2\b\u0010j\u001a\u0004\u0018\u00010BH\u0003¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\fH\u0003¢\u0006\u0004\bm\u0010\u0006J\u000f\u0010n\u001a\u00020\fH\u0002¢\u0006\u0004\bn\u0010\u0006J\u0019\u0010q\u001a\u00020\f2\b\u0010p\u001a\u0004\u0018\u00010oH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\fH\u0016¢\u0006\u0004\bs\u0010\u0006J\u000f\u0010t\u001a\u00020\fH\u0016¢\u0006\u0004\bt\u0010\u0006J\u000f\u0010u\u001a\u00020\fH\u0016¢\u0006\u0004\bu\u0010\u0006J\u000f\u0010v\u001a\u00020\fH\u0016¢\u0006\u0004\bv\u0010\u0006J\u000f\u0010w\u001a\u00020\fH\u0016¢\u0006\u0004\bw\u0010\u0006J\u0017\u0010z\u001a\u00020\u00022\u0006\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u00020\fH\u0016¢\u0006\u0004\b|\u0010\u0006J\u000f\u0010}\u001a\u00020\fH\u0016¢\u0006\u0004\b}\u0010\u0006J\u000f\u0010~\u001a\u00020\fH\u0016¢\u0006\u0004\b~\u0010\u0006J\u000f\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0006J\u0011\u0010\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b\u0001\u0010\u0006J\u0013\u0010\u0001\u001a\u00030\u0001H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0001\u0010XJ\u0012\u0010\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u0015\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u001a\u0010\u0001\u001a\u00020\f2\u0007\u0010\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0001\u0010\u0017J$\u0010\u0001\u001a\u00020\f2\u0010\u0010\u0001\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u00020\u00078\u0006¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010£\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R!\u0010¨\u0001\u001a\u00030¤\u00018BX\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010 \u0001\u001a\u0006\b¦\u0001\u0010§\u0001R!\u0010­\u0001\u001a\u00030©\u00018BX\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010 \u0001\u001a\u0006\b«\u0001\u0010¬\u0001R!\u0010²\u0001\u001a\u00030®\u00018BX\u0002¢\u0006\u0010\n\u0006\b¯\u0001\u0010 \u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001b\u0010´\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010\u0001R\u0019\u0010¹\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001b\u0010»\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0001\u0010\u0001R\u0019\u0010½\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¸\u0001R\u0019\u0010¿\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¸\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010\u0001R(\u0010Ç\u0001\u001a\u0002028\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0005\bÆ\u0001\u00105R\u0019\u0010É\u0001\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Ã\u0001R\u0019\u0010Ë\u0001\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ã\u0001R\u0019\u0010Í\u0001\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Ã\u0001R\u001b\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010¸\u0001R\u0019\u0010Ó\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010¸\u0001R\u001c\u0010×\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R#\u0010Ü\u0001\u001a\u0005\u0018\u00010Ø\u00018BX\u0002¢\u0006\u0010\n\u0006\bÙ\u0001\u0010 \u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R#\u0010á\u0001\u001a\u0005\u0018\u00010Ý\u00018BX\u0002¢\u0006\u0010\n\u0006\bÞ\u0001\u0010 \u0001\u001a\u0006\bß\u0001\u0010à\u0001R\u001a\u0010å\u0001\u001a\u00030â\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u001a\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0019\u0010é\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bè\u0001\u0010¸\u0001R\u0019\u0010ë\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bê\u0001\u0010¸\u0001R\u001a\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\"\u0010ð\u0001\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0018\u0010ô\u0001\u001a\u00030ñ\u00018\u0002X\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001a\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u001c\u0010ú\u0001\u001a\u0005\u0018\u00010÷\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u0019\u0010û\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010¸\u0001R#\u0010þ\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u000f\n\u0006\bä\u0001\u0010ü\u0001\u0012\u0005\bý\u0001\u0010\u0006R \u0010\u0002\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u000f\n\u0006\bÿ\u0001\u0010¸\u0001\u0012\u0005\b\u0002\u0010\u0006R'\u0010\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010f0\u00028\u0002X\u0004¢\u0006\u000f\n\u0006\b\u0002\u0010\u0002\u0012\u0005\b\u0002\u0010\u0006¨\u0006\u0002"}, d2 = {"Lcom/transsion/videodetail/music/ui/MusicDetailFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Ljx/f;", "Lcom/transsion/baselib/report/l$a;", "Lyn/a;", "<init>", "()V", "", "subjectId", "", "isAudioTracksChange", "from", "", "R1", "(Ljava/lang/String;ZLjava/lang/String;)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "H2", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "subject", "p2", "isNoNetwork", "B2", "(Z)V", "x2", "t2", "mMovieDetailBean", "A2", "A1", "m2", "z2", "u2", "h2", "Lcom/transsion/moviedetailapi/bean/Trailer;", "trailer", "i2", "(Lcom/transsion/moviedetailapi/bean/Trailer;)V", "", "Lgo/c;", "v1", "(Lcom/transsion/moviedetailapi/bean/Trailer;)Ljava/util/List;", "c2", "(Ljava/lang/String;)V", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "f2", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "u1", "(Lcom/transsion/baselib/db/download/DownloadBean;)Ljava/util/List;", "G2", "", "visible", "E2", "(I)V", "D2", "H1", "a2", "e2", "y1", "C1", "e1", "f1", "K1", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "history", "", "Lcom/transsion/videodetail/bean/VideoDetailMediaSource;", "episodeMediaList", "q1", "(Lcom/transsion/baselib/db/video/VideoDetailPlayBean;Ljava/util/List;)Lcom/transsion/videodetail/bean/VideoDetailMediaSource;", "d1", "Lgo/a;", "bean", "Z1", "(Lgo/a;)V", "Lcom/transsion/videodetail/bean/VideoDetailStream;", "videoDetailStream", "w1", "(Ljava/util/List;)Ljava/util/List;", "stream", "Lcom/transsion/player/enum/PlayMimeType;", "o1", "(Lcom/transsion/videodetail/bean/VideoDetailStream;)Lcom/transsion/player/enum/PlayMimeType;", "showLoading", "g1", "w2", "h1", "a1", "()Z", "b1", "proactive", "r2", "show", "X1", "E1", "J1", "s2", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "uiType", "Y1", "(Lcom/transsion/player/longvideo/ui/LongVodUiType;)V", "x1", "Lcom/transsion/videodetail/bean/VideoDetailStreamList;", "videoDetailStreamList", "g2", "(Lcom/transsion/videodetail/bean/VideoDetailStreamList;)V", "episodeMedia", "j1", "(Lcom/transsion/videodetail/bean/VideoDetailMediaSource;)V", "c1", "l2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStop", "onDestroy", "receiveArguments", "Landroid/view/LayoutInflater;", "inflater", "t1", "(Landroid/view/LayoutInflater;)Ljx/f;", "initViewData", "initViewModel", "initListener", "loadDefaultData", "retryLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "isAudioShowNoNetworkLayout", "getPageStateLayoutTitle", "()Ljava/lang/String;", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "isBackground", "onBackgroundStatusChange", "Lkotlin/Function0;", "callback", "R", "(Lkotlin/jvm/functions/Function0;)V", "a", "Ljava/lang/String;", "getFragmentId", "fragmentId", "Lfo/a;", "b", "Lfo/a;", "playerControl", "Ltn/e;", "c", "Ltn/e;", "bottomRecHelper", "d", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "e", "Lkotlin/Lazy;", "p1", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "Lcom/transsion/videodetail/VideoDetailViewModel;", "f", "s1", "()Lcom/transsion/videodetail/VideoDetailViewModel;", "videoDetailViewModel", "Lcom/transsion/videodetail/music/data/MusicLikedFragmentViewModel;", "g", "m1", "()Lcom/transsion/videodetail/music/data/MusicLikedFragmentViewModel;", "mViewModel", "Llj/c;", "h", "k1", "()Llj/c;", "downloadDao", "i", "mSubjectId", "j", "ops", "k", "Z", "netResultSuccess", "l", "moduleName", "m", "autoDownload", "n", "autoPlay", "o", "autoPlayResourceId", "p", "I", "getPreloadId", "()I", "setPreloadId", "preloadId", "q", "curSeason", "r", "targetSeason", "s", "targetEp", "t", "lastPageFrom", "u", "isFloatShow", "v", "hasClickedActivityTip", "Lcom/transsion/fissionapi/IFissionProvider;", "w", "Lcom/transsion/fissionapi/IFissionProvider;", "palmPayApi", "Lcom/transsion/memberapi/IMemberApi;", "x", "n1", "()Lcom/transsion/memberapi/IMemberApi;", "memberProvider", "Lcom/transsion/publish/api/IPublishApi;", "y", "r1", "()Lcom/transsion/publish/api/IPublishApi;", "publishedApi", "", "z", "J", "curAudioTrackPlayProgress", "A", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "B", "isMusicLikedFragment", "C", "isMusicFloatViewClick", "D", "Lcom/transsion/baselib/db/download/DownloadBean;", "E", "Lkotlin/jvm/functions/Function0;", "backPressedCallback", "com/transsion/videodetail/music/ui/MusicDetailFragment$e", "F", "Lcom/transsion/videodetail/music/ui/MusicDetailFragment$e;", "networkStatusChangedListener", "G", "Lcom/transsion/videodetail/bean/VideoDetailStreamList;", "Ljx/j;", "H", "Ljx/j;", "loadingViewBinding", "showNetErr", "Landroid/view/View;", "getGameResView$annotations", "gameResView", "K", "isGameResInit$annotations", "isGameResInit", "Landroidx/lifecycle/c0;", "L", "Landroidx/lifecycle/c0;", "getPlayInfoObserver$annotations", "playInfoObserver", "M", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MusicDetailFragment extends PageStatusFragment<jx.f> implements l.a, yn.a {
    public static final a M = new a((DefaultConstructorMarker) null);
    private VideoDetailPlayBean A;
    private boolean B;
    private boolean C;
    /* access modifiers changed from: private */
    public DownloadBean D;
    /* access modifiers changed from: private */
    public Function0 E;
    private final e F = new e(this);
    private VideoDetailStreamList G;
    private j H;
    /* access modifiers changed from: private */
    public boolean I;
    /* access modifiers changed from: private */
    public View J;
    private boolean K;
    private final c0 L = new z(this);

    /* renamed from: a  reason: collision with root package name */
    private final String f69844a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public fo.a f69845b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public tn.e f69846c;

    /* renamed from: d  reason: collision with root package name */
    private Subject f69847d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f69848e = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new MusicDetailFragment$special$$inlined$activityViewModels$default$1(this), new MusicDetailFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f69849f = FragmentViewModelLazyKt.a(this, Reflection.b(VideoDetailViewModel.class), new MusicDetailFragment$special$$inlined$activityViewModels$default$3(this), new MusicDetailFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f69850g = LazyKt.b(new e());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f69851h = LazyKt.b(new p());
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public String f69852i;

    /* renamed from: j  reason: collision with root package name */
    private String f69853j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f69854k;

    /* renamed from: l  reason: collision with root package name */
    private String f69855l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f69856m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f69857n;

    /* renamed from: o  reason: collision with root package name */
    private String f69858o;

    /* renamed from: p  reason: collision with root package name */
    private int f69859p;

    /* renamed from: q  reason: collision with root package name */
    private int f69860q = 1;

    /* renamed from: r  reason: collision with root package name */
    private int f69861r;

    /* renamed from: s  reason: collision with root package name */
    private int f69862s;

    /* renamed from: t  reason: collision with root package name */
    private String f69863t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f69864u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f69865v;

    /* renamed from: w  reason: collision with root package name */
    private IFissionProvider f69866w = ((IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]));

    /* renamed from: x  reason: collision with root package name */
    private final Lazy f69867x = LazyKt.b(new x());

    /* renamed from: y  reason: collision with root package name */
    private final Lazy f69868y = LazyKt.b(new y());

    /* renamed from: z  reason: collision with root package name */
    private long f69869z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MusicDetailFragment a() {
            return new MusicDetailFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f69870a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.videodetail.music.bean.MusicLoopEnum[] r0 = com.transsion.videodetail.music.bean.MusicLoopEnum.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.videodetail.music.bean.MusicLoopEnum r1 = com.transsion.videodetail.music.bean.MusicLoopEnum.NORMAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.videodetail.music.bean.MusicLoopEnum r1 = com.transsion.videodetail.music.bean.MusicLoopEnum.LIST_LOOP     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.videodetail.music.bean.MusicLoopEnum r1 = com.transsion.videodetail.music.bean.MusicLoopEnum.SINGLE_LOOP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f69870a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.ui.MusicDetailFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MusicDetailFragment f69871a;

        c(MusicDetailFragment musicDetailFragment) {
            this.f69871a = musicDetailFragment;
        }

        public void onGlobalLayout() {
            BubbleTextView bubbleTextView;
            BubbleTextView bubbleTextView2;
            ViewTreeObserver viewTreeObserver;
            jx.f fVar = (jx.f) this.f69871a.getMViewBinding();
            if (!(fVar == null || (bubbleTextView2 = fVar.f74286b) == null || (viewTreeObserver = bubbleTextView2.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            jx.f fVar2 = (jx.f) this.f69871a.getMViewBinding();
            if (fVar2 != null) {
                bubbleTextView = fVar2.f74286b;
            } else {
                bubbleTextView = null;
            }
            if (bubbleTextView != null && bubbleTextView.getMeasuredWidth() != 0) {
                float measuredWidth = (float) ((bubbleTextView.getMeasuredWidth() / 2) - (a0.a(16.0f) / 2));
                bubbleTextView.setArrowPosition(measuredWidth);
                a.C0299a aVar = lg.a.f27369a;
                int measuredWidth2 = bubbleTextView.getMeasuredWidth();
                a.C0299a.f(aVar, "MusicDetailFragment", "activity tip width: " + measuredWidth2 + ", arrowPosition: " + measuredWidth, false, 4, (Object) null);
            }
        }
    }

    /* compiled from: source */
    public static final class d extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MusicDetailFragment f69872a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(MusicDetailFragment musicDetailFragment) {
            super(true);
            this.f69872a = musicDetailFragment;
        }

        public void handleOnBackPressed() {
            Function0 N0 = this.f69872a.E;
            if (N0 != null && ((Boolean) N0.invoke()).booleanValue()) {
                return;
            }
            if (this.f69872a.f69845b != null) {
                fo.a T0 = this.f69872a.f69845b;
                if (T0 != null) {
                    T0.onBackPressed();
                    return;
                }
                return;
            }
            FragmentActivity activity = this.f69872a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* compiled from: source */
    public static final class e implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MusicDetailFragment f69873a;

        e(MusicDetailFragment musicDetailFragment) {
            this.f69873a = musicDetailFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            this.f69873a.h1();
            VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) this.f69873a.s1().x().f();
            if (videoDetailMediaSource != null) {
                MusicDetailFragment musicDetailFragment = this.f69873a;
                VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList) musicDetailFragment.s1().w().f();
                if (videoDetailStreamList == null || videoDetailMediaSource.getSe() != videoDetailStreamList.getSe() || videoDetailMediaSource.getEp() != videoDetailStreamList.getEp()) {
                    musicDetailFragment.j1(videoDetailMediaSource);
                }
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69874a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69874a = function1;
        }

        public final Function a() {
            return this.f69874a;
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
            this.f69874a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class g implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MusicDetailFragment f69875a;

        g(MusicDetailFragment musicDetailFragment) {
            this.f69875a = musicDetailFragment;
        }

        public void a() {
            this.f69875a.d1();
        }

        public boolean b() {
            if (this.f69875a.I && m.f34545a.e()) {
                MusicDetailFragment musicDetailFragment = this.f69875a;
                musicDetailFragment.j1((VideoDetailMediaSource) musicDetailFragment.s1().x().f());
            }
            return this.f69875a.I;
        }

        public boolean c(FloatActionType floatActionType) {
            Intrinsics.h(floatActionType, "actionType");
            return false;
        }

        public void d(LongVodUiType longVodUiType) {
            boolean z10;
            MusicDetailListOperateView musicDetailListOperateView;
            Intrinsics.h(longVodUiType, "uiType");
            this.f69875a.Y1(longVodUiType);
            jx.f fVar = (jx.f) this.f69875a.getMViewBinding();
            if (!(fVar == null || (musicDetailListOperateView = fVar.f74299o) == null)) {
                musicDetailListOperateView.setState(MusicStateEnum.CLOSE);
            }
            tn.e O0 = this.f69875a.f69846c;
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
            return this.f69875a.J;
        }

        public void f(go.a aVar) {
            this.f69875a.Z1(aVar);
        }

        public void g(boolean z10) {
            AppCompatImageView appCompatImageView;
            int i11;
            jx.f fVar = (jx.f) this.f69875a.getMViewBinding();
            if (fVar != null && (appCompatImageView = fVar.f74295k) != null) {
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                appCompatImageView.setVisibility(i11);
            }
        }

        public void h(String str) {
            a.b.C0707a.a(this, str);
        }

        public void onCompletion() {
            this.f69875a.d1();
        }
    }

    public MusicDetailFragment() {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        this.f69844a = uuid;
    }

    private final void A1() {
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        Subject subject = this.f69847d;
        jx.f fVar = (jx.f) getMViewBinding();
        if (fVar != null) {
            magicIndicator = fVar.f74298n;
        } else {
            magicIndicator = null;
        }
        jx.f fVar2 = (jx.f) getMViewBinding();
        if (fVar2 != null) {
            viewPager2 = fVar2.f74300p;
        } else {
            viewPager2 = null;
        }
        this.f69846c = new tn.e(this, subject, magicIndicator, viewPager2, "music_stream_detail", false, false, new s(this), 96, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit B1(MusicDetailFragment musicDetailFragment, int i11) {
        GradientTextView gradientTextView;
        DownloadView downloadView;
        boolean z10;
        int i12;
        DownloadView downloadView2;
        DownloadView downloadView3;
        jx.f fVar = (jx.f) musicDetailFragment.getMViewBinding();
        int i13 = 8;
        boolean z11 = true;
        if (fVar == null || (downloadView2 = fVar.f74288d) == null || downloadView2.getShowType() != 1) {
            jx.f fVar2 = (jx.f) musicDetailFragment.getMViewBinding();
            if (!(fVar2 == null || (downloadView = fVar2.f74288d) == null)) {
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
                downloadView.setVisibility(i12);
            }
        } else {
            jx.f fVar3 = (jx.f) musicDetailFragment.getMViewBinding();
            if (!(fVar3 == null || (downloadView3 = fVar3.f74288d) == null)) {
                jg.c.g(downloadView3);
            }
        }
        jx.f fVar4 = (jx.f) musicDetailFragment.getMViewBinding();
        if (!(fVar4 == null || (gradientTextView = fVar4.f74305u) == null)) {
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

    private final void B2(boolean z10) {
        new tn.g(this, R$id.subjectDetailLayout, this.f69847d, "music_stream_detail", this.f69855l, false, false, 96, (DefaultConstructorMarker) null);
    }

    private final void C1() {
        DownloadView downloadView;
        DownloadView downloadView2;
        jx.f fVar = (jx.f) getMViewBinding();
        if (!(fVar == null || (downloadView2 = fVar.f74288d) == null)) {
            DownloadView.setAttrs$default(downloadView2, (Integer) null, Float.valueOf((float) com.transsion.core.utils.e.g(16.0f)), (Integer) null, 5, (Object) null);
        }
        jx.f fVar2 = (jx.f) getMViewBinding();
        if (fVar2 != null && (downloadView = fVar2.f74288d) != null) {
            downloadView.setOnClickListener(new b0(this));
        }
    }

    static /* synthetic */ void C2(MusicDetailFragment musicDetailFragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        musicDetailFragment.B2(z10);
    }

    /* access modifiers changed from: private */
    public static final void D1(MusicDetailFragment musicDetailFragment, View view) {
        ResourceDetectors resourceDetector;
        List<DownloadItem> resolutionList;
        Integer num;
        Subject subject;
        ResourceDetectors resourceDetector2;
        ResourceDetectors resourceDetector3;
        List<DownloadItem> resolutionList2;
        Subject subject2 = musicDetailFragment.f69847d;
        if (!(subject2 == null || (resourceDetector = subject2.getResourceDetector()) == null || (resolutionList = resourceDetector.getResolutionList()) == null || !(!resolutionList.isEmpty()))) {
            Subject subject3 = musicDetailFragment.f69847d;
            if (subject3 == null || (resourceDetector3 = subject3.getResourceDetector()) == null || (resolutionList2 = resourceDetector3.getResolutionList()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(resolutionList2.size());
            }
            Intrinsics.e(num);
            if (!(num.intValue() <= 1 || (subject = musicDetailFragment.f69847d) == null || (resourceDetector2 = subject.getResourceDetector()) == null)) {
                resourceDetector2.setType(1);
            }
        }
        musicDetailFragment.e1();
        musicDetailFragment.f1();
    }

    private final void D2() {
        BubbleTextView bubbleTextView;
        jx.f fVar;
        DownloadView downloadView;
        jx.f fVar2;
        DownloadView downloadView2;
        BubbleTextView bubbleTextView2;
        if (!a1() || (fVar = (jx.f) getMViewBinding()) == null || (downloadView = fVar.f74288d) == null || downloadView.getVisibility() != 0 || (fVar2 = (jx.f) getMViewBinding()) == null || (downloadView2 = fVar2.f74288d) == null || downloadView2.getShowType() != 0) {
            jx.f fVar3 = (jx.f) getMViewBinding();
            if (fVar3 != null && (bubbleTextView = fVar3.f74286b) != null) {
                jg.c.g(bubbleTextView);
                return;
            }
            return;
        }
        jx.f fVar4 = (jx.f) getMViewBinding();
        if (!(fVar4 == null || (bubbleTextView2 = fVar4.f74286b) == null)) {
            jg.c.k(bubbleTextView2);
        }
        b1();
    }

    private final void E1() {
        String str;
        String genre;
        String str2;
        IGameResApi iGameResApi;
        GameInfoType gameInfoType;
        SubjectGameInfo gameInfo;
        SubjectGameInfo gameInfo2;
        SubjectGameInfo gameInfo3;
        SubjectGameInfo gameInfo4;
        this.K = true;
        Subject subject = this.f69847d;
        String str3 = null;
        if (subject == null || (gameInfo4 = subject.getGameInfo()) == null) {
            str = null;
        } else {
            str = gameInfo4.getType();
        }
        if (!(str == null || str.length() == 0)) {
            Subject subject2 = this.f69847d;
            if (subject2 == null || (gameInfo3 = subject2.getGameInfo()) == null) {
                str2 = null;
            } else {
                str2 = gameInfo3.getItemId();
            }
            if (!(str2 == null || str2.length() == 0)) {
                a.C0299a.f(lg.a.f27369a, "GameResLoader", "stream detail game initGameRes", false, 4, (Object) null);
                Context context = getContext();
                if (context != null && (iGameResApi = (IGameResApi) TheRouter.d(IGameResApi.class, new Object[0])) != null) {
                    Subject subject3 = this.f69847d;
                    if (subject3 == null || (gameInfo2 = subject3.getGameInfo()) == null) {
                        gameInfoType = null;
                    } else {
                        gameInfoType = gameInfo2.getGameInfoType();
                    }
                    Intrinsics.e(gameInfoType);
                    Subject subject4 = this.f69847d;
                    if (!(subject4 == null || (gameInfo = subject4.getGameInfo()) == null)) {
                        str3 = gameInfo.getItemId();
                    }
                    String str4 = str3;
                    Intrinsics.e(str4);
                    iGameResApi.a(context, "music_stream_detail", gameInfoType, str4, new o(this));
                    return;
                }
                return;
            }
        }
        Subject subject5 = this.f69847d;
        if (subject5 != null && (genre = subject5.getGenre()) != null) {
            String lowerCase = genre.toLowerCase(Locale.ROOT);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && StringsKt.c0(lowerCase, "game", false, 2, (Object) null)) {
                a.C0299a.l(lg.a.f27369a, "GameResLoader", "stream detail,  game is null", false, 4, (Object) null);
            }
        }
    }

    private final void E2(int i11) {
        String str;
        HashMap g11;
        DownloadView downloadView;
        DownloadView downloadView2;
        DownloadView downloadView3;
        Boolean bool;
        ResourceDetectors resourceDetector;
        DownloadView downloadView4;
        jx.f fVar = (jx.f) getMViewBinding();
        if (!(fVar == null || (downloadView4 = fVar.f74288d) == null)) {
            downloadView4.setVisibility(i11);
        }
        Subject subject = this.f69847d;
        boolean z10 = false;
        String str2 = "";
        if (!(subject == null || (resourceDetector = subject.getResourceDetector()) == null)) {
            String resourceId = resourceDetector.getResourceId();
            if (resourceId != null) {
                str2 = resourceId;
            }
            if (resourceDetector.isMultiResolution()) {
                z10 = true;
            }
        }
        boolean z11 = z10;
        String str3 = str2;
        jx.f fVar2 = (jx.f) getMViewBinding();
        if (!(fVar2 == null || (downloadView3 = fVar2.f74288d) == null)) {
            String str4 = this.f69852i;
            Subject subject2 = this.f69847d;
            if (subject2 != null) {
                bool = Boolean.valueOf(subject2.isSeries());
            } else {
                bool = null;
            }
            DownloadView.setShowType$default(downloadView3, str4, str3, bool, z11, 0, 16, (Object) null);
        }
        jx.f fVar3 = (jx.f) getMViewBinding();
        if (fVar3 == null || (downloadView = fVar3.f74288d) == null || downloadView.getShowType() != 1) {
            str = "download_subject";
        } else {
            jx.f fVar4 = (jx.f) getMViewBinding();
            if (!(fVar4 == null || (downloadView2 = fVar4.f74288d) == null)) {
                downloadView2.setVisibility(8);
            }
            str = "play_subject";
        }
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str5 = (String) g11.put(CampaignEx.KEY_SHOW_TYPE, str);
        }
        D2();
    }

    /* access modifiers changed from: private */
    public static final Unit F1(MusicDetailFragment musicDetailFragment, View view) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        musicDetailFragment.J = view;
        if (view == null) {
            jx.f fVar = (jx.f) musicDetailFragment.getMViewBinding();
            if (!(fVar == null || (frameLayout2 = fVar.f74294j) == null)) {
                jg.c.g(frameLayout2);
            }
            jx.f fVar2 = (jx.f) musicDetailFragment.getMViewBinding();
            if (!(fVar2 == null || (frameLayout = fVar2.f74294j) == null)) {
                frameLayout.removeAllViews();
            }
        } else {
            musicDetailFragment.s2();
        }
        return Unit.f74408a;
    }

    static /* synthetic */ void F2(MusicDetailFragment musicDetailFragment, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        musicDetailFragment.E2(i11);
    }

    /* access modifiers changed from: private */
    public static final void G1(MusicDetailFragment musicDetailFragment, View view) {
        FragmentActivity activity = musicDetailFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void G2() {
        ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) s1().z().f();
        if (resourcesSeasonList != null && this.f69847d != null) {
            if (resourcesSeasonList.isNoSource()) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
                w p11 = childFragmentManager.p();
                Intrinsics.g(p11, "beginTransaction()");
                ResourceDetectorEmptyFragment resourceDetectorEmptyFragment = new ResourceDetectorEmptyFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("data_key_resource_detectors", this.f69847d);
                resourceDetectorEmptyFragment.setArguments(bundle);
                p11.s(R$id.resourceDetectorGroup, resourceDetectorEmptyFragment);
                p11.j();
                E2(8);
                return;
            }
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.g(childFragmentManager2, "getChildFragmentManager(...)");
            w p12 = childFragmentManager2.p();
            Intrinsics.g(p12, "beginTransaction()");
            VideoEpisodeFragment videoEpisodeFragment = new VideoEpisodeFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("data_key_resource_detectors", this.f69847d);
            bundle2.putString("ops", this.f69853j);
            bundle2.putBoolean("auto_play", this.f69857n);
            bundle2.putString("auto_play_resource_id", this.f69858o);
            bundle2.putString("module_name", this.f69855l);
            bundle2.putInt("season", this.f69860q);
            videoEpisodeFragment.setArguments(bundle2);
            p12.s(R$id.resourceDetectorGroup, videoEpisodeFragment);
            p12.j();
            F2(this, 0, 1, (Object) null);
        }
    }

    private final void H1() {
        MusicDetailListOperateView musicDetailListOperateView;
        kx.a aVar = kx.a.f75619a;
        String classTag = getClassTag();
        boolean z10 = this.B;
        aVar.c(classTag + " --> initMusicLikedOperate() --> isMusicLikedFragment = " + z10);
        if (!this.B) {
            jx.f fVar = (jx.f) getMViewBinding();
            if (fVar != null && (musicDetailListOperateView = fVar.f74299o) != null) {
                musicDetailListOperateView.setVisibility(8);
            }
        } else if (this.C) {
            m1().F(this.f69852i, new f(this));
        } else {
            a2();
            kx.b.f75620a.b(true);
        }
    }

    private final void H2(Subject subject) {
        String str;
        Subject subject2;
        this.f69847d = subject;
        if (subject != null) {
            str = subject.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject2 = this.f69847d) != null) {
            subject2.setOps(this.f69853j);
        }
        ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) s1().z().f();
        if (resourcesSeasonList == null || !resourcesSeasonList.isNoSource()) {
            z2();
        } else {
            p2(this.f69847d);
        }
        C2(this, false, 1, (Object) null);
        if (!this.K) {
            E1();
            X1(true);
        }
        t2(this.f69847d);
        A2(this.f69847d);
        m2();
        A1();
        G2();
    }

    /* access modifiers changed from: private */
    public static final Unit I1(MusicDetailFragment musicDetailFragment, boolean z10) {
        MusicDetailListOperateView musicDetailListOperateView;
        if (z10) {
            musicDetailFragment.a2();
            kx.b.f75620a.b(true);
        } else {
            jx.f fVar = (jx.f) musicDetailFragment.getMViewBinding();
            if (!(fVar == null || (musicDetailListOperateView = fVar.f74299o) == null)) {
                musicDetailListOperateView.setVisibility(8);
            }
        }
        return Unit.f74408a;
    }

    private final void J1() {
        ResourcesSeasonList resourcesSeasonList;
        if (this.f69852i != null && (resourcesSeasonList = (ResourcesSeasonList) s1().z().f()) != null) {
            if (resourcesSeasonList.isNoSource()) {
                kx.a aVar = kx.a.f75619a;
                String classTag = getClassTag();
                aVar.a(classTag + " --> initPlayInfo() --> checkPlayInfo --> 没有资源");
            } else if (resourcesSeasonList.isSeries()) {
                kx.a aVar2 = kx.a.f75619a;
                String classTag2 = getClassTag();
                aVar2.a(classTag2 + " --> initPlayInfo() --> checkPlayInfo --> 是剧集，获取记录决定哪集");
                List list = (List) s1().s().f();
                if (list != null) {
                    s1().C(q1(this.A, list));
                }
            } else if (resourcesSeasonList.isMovie()) {
                kx.a aVar3 = kx.a.f75619a;
                String classTag3 = getClassTag();
                aVar3.a(classTag3 + " --> initPlayInfo() --> checkPlayInfo --> 是电影");
                List list2 = (List) s1().s().f();
                if (list2 != null) {
                    s1().C((VideoDetailMediaSource) CollectionsKt.k0(list2));
                }
            } else {
                kx.a aVar4 = kx.a.f75619a;
                String classTag4 = getClassTag();
                aVar4.a(classTag4 + " --> initPlayInfo() --> checkPlayInfo --> 是什么呢。。。");
            }
        }
    }

    private final void K1(Subject subject) {
        String restrictLevel = subject.getRestrictLevel();
        if (restrictLevel != null && restrictLevel.length() != 0 && com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("restrict_tips_dialog_again", true)) {
            fo.a aVar = this.f69845b;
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
            RestrictTipsDialog a11 = RestrictTipsDialog.f55972i.a(str, "music_stream_detail", subject.getSubjectId());
            a11.l0(this, "RestrictTipsDialog");
            a11.y0(new w(a11, this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit L1(RestrictTipsDialog restrictTipsDialog, MusicDetailFragment musicDetailFragment, boolean z10) {
        if (!z10) {
            FragmentActivity activity = restrictTipsDialog.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            fo.a aVar = musicDetailFragment.f69845b;
            if (aVar != null) {
                aVar.onHandlePlay();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M1(MusicDetailFragment musicDetailFragment, List list) {
        musicDetailFragment.J1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit N1(MusicDetailFragment musicDetailFragment, Pair pair) {
        boolean z10;
        HashMap g11;
        HashMap g12;
        CoordinatorLayout coordinatorLayout;
        Subject subject = (Subject) pair.getSecond();
        jx.f fVar = (jx.f) musicDetailFragment.getMViewBinding();
        if (!(fVar == null || (coordinatorLayout = fVar.f74289e) == null)) {
            coordinatorLayout.setVisibility(0);
        }
        if (subject == null) {
            if (Intrinsics.c(pair.getFirst(), "404")) {
                h.f33286a.k(R$string.movie_lost_content);
                t1 unused = k.d(v.a(musicDetailFragment), (CoroutineContext) null, (CoroutineStart) null, new MusicDetailFragment$initViewModel$1$1(musicDetailFragment, (Continuation<? super MusicDetailFragment$initViewModel$1$1>) null), 3, (Object) null);
            }
            if (!m.f34545a.e()) {
                PageStatusFragment.showNoNetworkView$default(musicDetailFragment, false, 1, (Object) null);
            } else {
                PageStatusFragment.showEmptyView$default(musicDetailFragment, false, 1, (Object) null);
            }
        } else {
            kx.a.f75619a.a(musicDetailFragment.getClassTag() + " --> initDetailViewModel() --> 获取到数据 --> subjectId = " + subject.getSubjectId() + " --> 刷新UI");
            MovieDetailViewModel p12 = musicDetailFragment.p1();
            String subjectId = subject.getSubjectId();
            Integer subjectType = subject.getSubjectType();
            Context context = musicDetailFragment.getContext();
            if (context == null || !com.transsion.baseui.util.b.a(context)) {
                z10 = false;
            } else {
                z10 = true;
            }
            MovieDetailViewModel.u(p12, subjectId, subjectType, 0, z10, 4, (Object) null);
            musicDetailFragment.showContentView();
            musicDetailFragment.f69854k = true;
            musicDetailFragment.H2(subject);
            musicDetailFragment.u2(subject);
            hj.b logViewConfig = musicDetailFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            hj.b logViewConfig2 = musicDetailFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.n(musicDetailFragment.f69853j);
            }
            hj.b logViewConfig3 = musicDetailFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
                String subjectId2 = subject.getSubjectId();
                if (subjectId2 == null) {
                    subjectId2 = "";
                }
                g12.put("subject_id", subjectId2);
            }
            hj.b logViewConfig4 = musicDetailFragment.getLogViewConfig();
            if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
                g11.put("has_resource", String.valueOf(subject.getHasResource()));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O1(MusicDetailFragment musicDetailFragment, VideoDetailPlayBean videoDetailPlayBean) {
        String str;
        Subject subject;
        String str2;
        String str3 = musicDetailFragment.f69853j;
        String str4 = null;
        if (str3 == null || str3.length() == 0) {
            if (videoDetailPlayBean != null) {
                str2 = videoDetailPlayBean.getOps();
            } else {
                str2 = null;
            }
            musicDetailFragment.f69853j = str2;
        }
        Subject subject2 = musicDetailFragment.f69847d;
        if (subject2 != null) {
            str = subject2.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject = musicDetailFragment.f69847d) != null) {
            if (videoDetailPlayBean != null) {
                str4 = videoDetailPlayBean.getOps();
            }
            subject.setOps(str4);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit P1(MusicDetailFragment musicDetailFragment, Integer num) {
        Intrinsics.e(num);
        musicDetailFragment.f69860q = num.intValue();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Q1(MusicDetailFragment musicDetailFragment, ResourcesSeasonList resourcesSeasonList) {
        musicDetailFragment.G2();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void R1(String str, boolean z10, String str2) {
        kx.a aVar = kx.a.f75619a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> loadData() --> isAudioTracksChange = " + z10 + " --> subjectId = " + str + " --> from = " + str2 + " --> 开始加载数据");
        if (m.f34545a.e()) {
            if (!z10) {
                showLoadingView();
            }
            if (str != null) {
                MovieDetailViewModel.E(p1(), str, (Integer) null, false, 6, (Object) null);
                s1().r(str);
                return;
            }
            return;
        }
        m1().E(str, new c0(this, str));
    }

    static /* synthetic */ void S1(MusicDetailFragment musicDetailFragment, String str, boolean z10, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        musicDetailFragment.R1(str, z10, str2);
    }

    /* access modifiers changed from: private */
    public static final Unit T1(MusicDetailFragment musicDetailFragment, String str, String str2) {
        CoordinatorLayout coordinatorLayout;
        Intrinsics.h(str2, "path");
        if (TextUtils.isEmpty(str2)) {
            kx.a aVar = kx.a.f75619a;
            String classTag = musicDetailFragment.getClassTag();
            aVar.b(classTag + " --> loadData() --> 无网络 无下载 --> 加载失败，这种情况需要前置拦截");
        } else {
            jx.f fVar = (jx.f) musicDetailFragment.getMViewBinding();
            if (!(fVar == null || (coordinatorLayout = fVar.f74289e) == null)) {
                coordinatorLayout.setVisibility(8);
            }
            musicDetailFragment.c2(str);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final MusicLikedFragmentViewModel U1() {
        return new MusicLikedFragmentViewModel();
    }

    /* access modifiers changed from: private */
    public static final IMemberApi V1() {
        return (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final void W1(MusicDetailFragment musicDetailFragment) {
        Object systemService = Utils.a().getSystemService("keyguard");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        if (!((KeyguardManager) systemService).isKeyguardLocked()) {
            kx.a aVar = kx.a.f75619a;
            String classTag = musicDetailFragment.getClassTag();
            aVar.a(classTag + " --> onBackgroundStatusChange() --> 2Background~~");
            musicDetailFragment.r2(false);
        }
    }

    private final void X1(boolean z10) {
        String genre;
        Subject subject = this.f69847d;
        if (subject != null && (genre = subject.getGenre()) != null) {
            String lowerCase = genre.toLowerCase(Locale.ROOT);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && StringsKt.c0(lowerCase, "game", false, 2, (Object) null)) {
                if (z10) {
                    IMemberApi n12 = n1();
                    if (n12 != null) {
                        n12.i();
                        return;
                    }
                    return;
                }
                IMemberApi n13 = n1();
                if (n13 != null) {
                    n13.q();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void Y1(LongVodUiType longVodUiType) {
        if (this.J != null && longVodUiType == LongVodUiType.MIDDLE) {
            s2();
        }
    }

    /* access modifiers changed from: private */
    public final void Z1(go.a aVar) {
        Navigator K2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY").K("subject_id", this.f69852i);
        Subject subject = this.f69847d;
        if (!(subject == null || subject.getType() != 3 || aVar == null)) {
            K2.I("TV_DATA", new FbTvData(aVar.o(), aVar.l(), aVar.e()));
        }
        Navigator.x(K2, requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final boolean a1() {
        IFissionProvider iFissionProvider;
        if (!this.f69865v && (iFissionProvider = this.f69866w) != null) {
            return iFissionProvider.g();
        }
        return false;
    }

    private final void a2() {
        MusicDetailListOperateView musicDetailListOperateView;
        FrameLayout frameLayout;
        jx.f fVar = (jx.f) getMViewBinding();
        if (fVar != null && (musicDetailListOperateView = fVar.f74299o) != null) {
            musicDetailListOperateView.setVisibility(0);
            String str = this.f69852i;
            jx.f fVar2 = (jx.f) getMViewBinding();
            if (fVar2 != null) {
                frameLayout = fVar2.f74292h;
            } else {
                frameLayout = null;
            }
            FrameLayout frameLayout2 = frameLayout;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            musicDetailListOperateView.setContainer(str, frameLayout2, childFragmentManager, R$id.flMusicContainer, new n(this));
            musicDetailListOperateView.setState(MusicStateEnum.OPEN);
        }
    }

    private final void b1() {
        BubbleTextView bubbleTextView;
        ViewTreeObserver viewTreeObserver;
        jx.f fVar = (jx.f) getMViewBinding();
        if (fVar != null && (bubbleTextView = fVar.f74286b) != null && (viewTreeObserver = bubbleTextView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new c(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit b2(MusicDetailFragment musicDetailFragment, String str, String str2) {
        kx.a aVar = kx.a.f75619a;
        String classTag = musicDetailFragment.getClassTag();
        aVar.a(classTag + " --> setContainer() --> onItemCLick{} --> subjectId = " + str + " --> path = " + str2 + " --> 重置数据，重新加载");
        if (TextUtils.isEmpty(str)) {
            uh.b.f35468a.d(com.tn.lib.widget.R$string.error_load_failed);
            return Unit.f74408a;
        } else if (m.f34545a.e() || !TextUtils.isEmpty(str2)) {
            musicDetailFragment.e2(str);
            return Unit.f74408a;
        } else {
            uh.b.f35468a.d(com.transsion.videodetail.R$string.music_no_network);
            return Unit.f74408a;
        }
    }

    private final void c1() {
        int i11;
        ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) s1().z().f();
        if (resourcesSeasonList != null) {
            boolean z10 = false;
            if (resourcesSeasonList.isSeries()) {
                a.C0299a.f(lg.a.f27369a, "MusicDetailFragment", "checkPlayNextOrReplay 是剧集，判断下一集还是完成 ", false, 4, (Object) null);
                List list = (List) s1().s().f();
                if (list == null) {
                    list = CollectionsKt.l();
                }
                VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) s1().x().f();
                if (videoDetailMediaSource != null) {
                    i11 = list.indexOf(videoDetailMediaSource);
                } else {
                    i11 = -1;
                }
                if (i11 >= 0 && i11 < list.size() - 1) {
                    z10 = true;
                }
            }
            fo.a aVar = this.f69845b;
            if (aVar != null) {
                aVar.hasNextEpisode(z10);
            }
        }
    }

    private final void c2(String str) {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicDetailFragment$playDownloadMusic$1(this, str, (Continuation<? super MusicDetailFragment$playDownloadMusic$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void d1() {
        String str;
        MusicDetailListOperateView musicDetailListOperateView;
        MusicDetailLikedFragment musicDetailLikedFragment;
        MusicLikedMultiItemEntity r02;
        MusicLikedDbBean musicLikedDbBean;
        MusicDetailListOperateView musicDetailListOperateView2;
        MusicDetailLikedFragment musicDetailLikedFragment2;
        int i11 = b.f69870a[kx.c.f75622a.b().ordinal()];
        if (i11 == 1) {
            fo.a aVar = this.f69845b;
            if (aVar != null) {
                aVar.showReplay();
            }
        } else if (i11 == 2) {
            jx.f fVar = (jx.f) getMViewBinding();
            String str2 = null;
            if (fVar == null || (musicDetailListOperateView2 = fVar.f74299o) == null || (musicDetailLikedFragment2 = musicDetailListOperateView2.getMusicDetailLikedFragment()) == null) {
                str = null;
            } else {
                str = musicDetailLikedFragment2.v0();
            }
            if (TextUtils.isEmpty(str)) {
                jx.f fVar2 = (jx.f) getMViewBinding();
                if (!(fVar2 == null || (musicDetailListOperateView = fVar2.f74299o) == null || (musicDetailLikedFragment = musicDetailListOperateView.getMusicDetailLikedFragment()) == null || (r02 = musicDetailLikedFragment.r0()) == null || (musicLikedDbBean = r02.getMusicLikedDbBean()) == null)) {
                    str2 = musicLikedDbBean.getSubjectId();
                }
                str = str2;
            }
            e2(str);
        } else if (i11 == 3) {
            kx.a.f75619a.a(getClassTag() + " --> checkPlayNextOrReplay() --> playerControl?.replay()");
            fo.a aVar2 = this.f69845b;
            if (aVar2 != null) {
                aVar2.replay();
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* access modifiers changed from: private */
    public static final void d2(MusicDetailFragment musicDetailFragment, VideoDetailStreamList videoDetailStreamList) {
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("MusicDetailFragment", "playInfoObserver  playInfo==" + videoDetailStreamList, true);
        musicDetailFragment.x1();
        if (videoDetailStreamList != null || m.f34545a.e()) {
            musicDetailFragment.h1();
        } else {
            musicDetailFragment.w2();
        }
    }

    private final void e1() {
        String str;
        boolean z10;
        String str2;
        String str3;
        String ops;
        String subjectId;
        ResourceDetectors resourceDetector;
        if (getContext() != null) {
            Subject subject = this.f69847d;
            boolean z11 = true;
            String str4 = "";
            int i11 = 0;
            if (subject == null || (resourceDetector = subject.getResourceDetector()) == null) {
                str = str4;
                z10 = false;
            } else {
                String resourceLink = resourceDetector.getResourceLink();
                if (resourceLink == null) {
                    resourceLink = str4;
                }
                String resourceId = resourceDetector.getResourceId();
                if (resourceId != null) {
                    str4 = resourceId;
                }
                if (resourceDetector.isMultiResolution()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                str = resourceLink;
            }
            DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
            DownloadManagerApi a11 = aVar.a();
            Subject subject2 = this.f69847d;
            String str5 = null;
            if (subject2 != null) {
                str2 = subject2.getSubjectId();
            } else {
                str2 = null;
            }
            Subject subject3 = this.f69847d;
            if (subject3 == null || !subject3.isSeries()) {
                z11 = false;
            }
            if (a11.w0(str2, str4, z11, z10)) {
                Subject subject4 = this.f69847d;
                if (subject4 != null && (subjectId = subject4.getSubjectId()) != null) {
                    DownloadManagerApi a12 = aVar.a();
                    Context context = getContext();
                    Intrinsics.e(context);
                    DownloadManagerApi.z0(a12, subjectId, context, "music_stream_detail", (String) null, 8, (Object) null);
                    return;
                }
                return;
            }
            Subject subject5 = this.f69847d;
            if (subject5 != null) {
                Integer subjectType = subject5.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a13 = aVar.a();
                    Context context2 = getContext();
                    Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context2;
                    String str6 = this.f69853j;
                    if (str6 == null || str6.length() == 0) {
                        Subject subject6 = this.f69847d;
                        if (subject6 != null) {
                            str5 = subject6.getOps();
                        }
                    } else {
                        str5 = this.f69853j;
                    }
                    DownloadManagerApi.e0(a13, fragmentActivity, "music_stream_detail", "", str5, "download_subject", true, this.f69847d, (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
            }
            VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource) s1().x().f();
            if (videoDetailMediaSource != null && videoDetailMediaSource.getSe() == this.f69860q) {
                i11 = videoDetailMediaSource.getEp();
            }
            DownloadManagerApi a14 = aVar.a();
            Context context3 = getContext();
            Intrinsics.f(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity2 = (FragmentActivity) context3;
            Subject subject7 = this.f69847d;
            String str7 = this.f69853j;
            if (str7 == null || str7.length() == 0) {
                Subject subject8 = this.f69847d;
                if (subject8 != null) {
                    ops = subject8.getOps();
                } else {
                    str3 = null;
                    DownloadManagerApi.N(a14, fragmentActivity2, subject7, "music_stream_detail", "", str3, str, String.valueOf(i11), this.f69855l, (String) null, false, this.f69860q, false, 768, (Object) null);
                }
            } else {
                ops = this.f69853j;
            }
            str3 = ops;
            DownloadManagerApi.N(a14, fragmentActivity2, subject7, "music_stream_detail", "", str3, str, String.valueOf(i11), this.f69855l, (String) null, false, this.f69860q, false, 768, (Object) null);
        }
    }

    private final void e2(String str) {
        kx.a aVar = kx.a.f75619a;
        String classTag = getClassTag();
        aVar.b(classTag + " --> playNext() --> subjectId = " + str);
        if (TextUtils.isEmpty(str)) {
            uh.b.f35468a.d(com.tn.lib.widget.R$string.error_load_failed);
            return;
        }
        this.f69852i = str;
        this.f69847d = null;
        this.G = null;
        s1().D();
        MovieDetailViewModel p12 = p1();
        int i11 = this.f69859p;
        String str2 = this.f69852i;
        if (str2 == null) {
            str2 = "";
        }
        MovieDetailViewModel.T(p12, i11, str2, (Integer) null, 4, (Object) null);
        R1(this.f69852i, true, "playNext()");
    }

    private final void f1() {
        BubbleTextView bubbleTextView;
        this.f69865v = true;
        jx.f fVar = (jx.f) getMViewBinding();
        if (fVar != null && (bubbleTextView = fVar.f74286b) != null) {
            jg.c.g(bubbleTextView);
        }
    }

    /* access modifiers changed from: private */
    public final void f2(DownloadBean downloadBean) {
        String str;
        String str2;
        String str3;
        String str4;
        this.D = downloadBean;
        z2();
        String str5 = this.f69852i;
        if (str5 != null) {
            PlayMimeType playMimeType = PlayMimeType.DEFAULT;
            String subjectName = downloadBean.getSubjectName();
            if (subjectName == null) {
                str = "";
            } else {
                str = subjectName;
            }
            String str6 = this.f69863t;
            if (str6 == null) {
                str2 = "";
            } else {
                str2 = str6;
            }
            List u12 = u1(downloadBean);
            String cover = downloadBean.getCover();
            if (cover == null) {
                str3 = "";
            } else {
                str3 = cover;
            }
            String thumbnail = downloadBean.getThumbnail();
            if (thumbnail == null) {
                str4 = "";
            } else {
                str4 = thumbnail;
            }
            int subjectType = downloadBean.getSubjectType();
            String ops = downloadBean.getOps();
            go.a aVar = new go.a(str5, playMimeType, 0, 0, 0, str, (String) null, str2, "music_stream_detail", u12, str3, str4, "", 0, Integer.valueOf(subjectType), false, downloadBean.getTitleName(), ops, 32832, (DefaultConstructorMarker) null);
            aVar.A(this.f69847d);
            kx.a aVar2 = kx.a.f75619a;
            String classTag = getClassTag();
            fo.a aVar3 = this.f69845b;
            aVar2.a(classTag + " --> playOfflineMusic() --> 播放本地文件 --> addDataSource = " + aVar + " -->  playerControl = " + aVar3);
            fo.a aVar4 = this.f69845b;
            if (aVar4 != null) {
                aVar4.setDataSource(aVar);
            }
        }
    }

    private final void g1() {
        LinearLayout b11;
        ViewParent parent;
        j jVar = this.H;
        if (jVar != null && (b11 = jVar.getRoot()) != null && (parent = b11.getParent()) != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(b11);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0037: MOVE  (r5v3 java.util.Collection) = 
          (r4v1 java.util.List<com.transsion.videodetail.bean.VideoDetailStream>)
        
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    private final void g2(com.transsion.videodetail.bean.VideoDetailStreamList r29) {
        /*
            r28 = this;
            r0 = r28
            r1 = r29
            kx.a r2 = kx.a.f75619a
            java.lang.String r3 = r28.getClassTag()
            com.transsion.moviedetailapi.bean.Subject r4 = r0.f69847d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r3 = " --> playStream() --> videoDetailStreamList = "
            r5.append(r3)
            r5.append(r1)
            java.lang.String r3 = " --> mMovieDetailBean = "
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            r2.a(r3)
            r3 = 0
            if (r1 == 0) goto L_0x0033
            java.util.List r4 = r29.getStreams()
            goto L_0x0034
        L_0x0033:
            r4 = r3
        L_0x0034:
            if (r1 == 0) goto L_0x01cd
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L_0x01cd
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x0043
            goto L_0x01cd
        L_0x0043:
            com.transsion.videodetail.VideoDetailViewModel r5 = r28.s1()
            androidx.lifecycle.LiveData r5 = r5.x()
            java.lang.Object r5 = r5.f()
            com.transsion.videodetail.bean.VideoDetailMediaSource r5 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r5
            if (r5 != 0) goto L_0x0054
            return
        L_0x0054:
            int r6 = r5.getEp()
            int r7 = r29.getEp()
            if (r6 != r7) goto L_0x01cc
            int r5 = r5.getSe()
            int r6 = r29.getSe()
            if (r5 == r6) goto L_0x006a
            goto L_0x01cc
        L_0x006a:
            long r5 = r0.f69869z
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L_0x008e
            java.lang.String r5 = r28.getClassTag()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r5)
            java.lang.String r5 = " --> playStream() --> 播放历史进度 --> AudioTrack -- seekTo = "
            r6.append(r5)
            r6.append(r7)
            java.lang.String r5 = r6.toString()
            r2.a(r5)
            goto L_0x00c8
        L_0x008e:
            com.transsion.baselib.db.video.VideoDetailPlayBean r5 = r0.A
            if (r5 == 0) goto L_0x00c8
            if (r5 == 0) goto L_0x00c8
            int r6 = r29.getSe()
            int r5 = r5.getSe()
            if (r6 != r5) goto L_0x00c8
            com.transsion.baselib.db.video.VideoDetailPlayBean r5 = r0.A
            if (r5 == 0) goto L_0x00c8
            int r6 = r29.getEp()
            int r5 = r5.getEp()
            if (r6 != r5) goto L_0x00c8
            int r5 = r0.f69861r
            if (r5 <= 0) goto L_0x00bd
            com.transsion.baselib.db.video.VideoDetailPlayBean r5 = r0.A
            if (r5 == 0) goto L_0x00bd
            int r5 = r5.getSe()
            int r6 = r0.f69861r
            if (r5 != r6) goto L_0x00bd
            goto L_0x00c1
        L_0x00bd:
            int r5 = r0.f69861r
            if (r5 > 0) goto L_0x00c8
        L_0x00c1:
            com.transsion.videodetail.VideoDetailViewModel r5 = r28.s1()
            r5.n()
        L_0x00c8:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.i0(r4)
            com.transsion.videodetail.bean.VideoDetailStream r5 = (com.transsion.videodetail.bean.VideoDetailStream) r5
            com.transsion.player.enum.PlayMimeType r8 = r0.o1(r5)
            com.transsion.videodetail.VideoDetailViewModel r5 = r28.s1()
            androidx.lifecycle.LiveData r5 = r5.x()
            java.lang.Object r5 = r5.f()
            com.transsion.videodetail.bean.VideoDetailMediaSource r5 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r5
            r6 = 0
            if (r5 == 0) goto L_0x00e9
            int r7 = r5.getEp()
            r11 = r7
            goto L_0x00ea
        L_0x00e9:
            r11 = r6
        L_0x00ea:
            if (r5 == 0) goto L_0x00f2
            int r5 = r5.getSe()
            r12 = r5
            goto L_0x00f3
        L_0x00f2:
            r12 = r6
        L_0x00f3:
            java.lang.String r7 = r0.f69852i
            if (r7 == 0) goto L_0x01cc
            com.transsion.moviedetailapi.bean.Subject r5 = r0.f69847d
            if (r5 == 0) goto L_0x01cc
            java.lang.String r9 = r5.getTitle()
            java.lang.String r10 = ""
            if (r9 != 0) goto L_0x0105
            r13 = r10
            goto L_0x0106
        L_0x0105:
            r13 = r9
        L_0x0106:
            java.lang.String r14 = r29.getTitle()
            java.lang.String r1 = r0.f69863t
            if (r1 != 0) goto L_0x0110
            r15 = r10
            goto L_0x0111
        L_0x0110:
            r15 = r1
        L_0x0111:
            java.util.List r17 = r0.w1(r4)
            com.transsion.moviedetailapi.bean.Cover r1 = r5.getCover()
            if (r1 == 0) goto L_0x0125
            java.lang.String r1 = r1.getUrl()
            if (r1 != 0) goto L_0x0122
            goto L_0x0125
        L_0x0122:
            r18 = r1
            goto L_0x0127
        L_0x0125:
            r18 = r10
        L_0x0127:
            com.transsion.moviedetailapi.bean.Cover r1 = r5.getCover()
            if (r1 == 0) goto L_0x0137
            java.lang.String r1 = r1.getThumbnail()
            if (r1 != 0) goto L_0x0134
            goto L_0x0137
        L_0x0134:
            r19 = r1
            goto L_0x0139
        L_0x0137:
            r19 = r10
        L_0x0139:
            com.transsion.moviedetailapi.bean.Cover r1 = r5.getCover()
            if (r1 == 0) goto L_0x0149
            java.lang.String r1 = r1.getAverageHueLight()
            if (r1 != 0) goto L_0x0146
            goto L_0x0149
        L_0x0146:
            r20 = r1
            goto L_0x014b
        L_0x0149:
            r20 = r10
        L_0x014b:
            java.lang.Integer r1 = r5.getDurationSeconds()
            if (r1 == 0) goto L_0x0158
            int r1 = r1.intValue()
            r21 = r1
            goto L_0x015a
        L_0x0158:
            r21 = r6
        L_0x015a:
            java.lang.Integer r1 = r5.getSubjectType()
            if (r1 == 0) goto L_0x0165
            int r1 = r1.intValue()
            goto L_0x0166
        L_0x0165:
            r1 = 1
        L_0x0166:
            com.transsion.moviedetailapi.bean.Subject r4 = r0.f69847d
            if (r4 == 0) goto L_0x0171
            java.lang.String r4 = r4.getOps()
            r25 = r4
            goto L_0x0173
        L_0x0171:
            r25 = r3
        L_0x0173:
            com.transsion.moviedetailapi.bean.Subject r4 = r0.f69847d
            if (r4 == 0) goto L_0x017b
            java.lang.String r3 = r4.getTitle()
        L_0x017b:
            r24 = r3
            go.a r3 = new go.a
            r6 = r3
            java.lang.Integer r22 = java.lang.Integer.valueOf(r1)
            r26 = 32768(0x8000, float:4.5918E-41)
            r27 = 0
            r9 = 0
            java.lang.String r16 = "music_stream_detail"
            r23 = 0
            r6.<init>(r7, r8, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            com.transsion.moviedetailapi.bean.Subject r1 = r0.f69847d
            r3.A(r1)
            com.transsion.moviedetailapi.bean.Subject r1 = r0.f69847d
            if (r1 == 0) goto L_0x01aa
            java.util.List r1 = r1.getDubs()
            if (r1 == 0) goto L_0x01aa
            java.util.List r4 = r3.a()
            java.util.Collection r1 = (java.util.Collection) r1
            r4.addAll(r1)
        L_0x01aa:
            r28.z2()
            java.lang.String r1 = r28.getClassTag()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = " --> playStream() --> playerControl?.setDataSource(playBean)"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r2.a(r1)
            fo.a r1 = r0.f69845b
            if (r1 == 0) goto L_0x01cc
            r1.setDataSource(r3)
        L_0x01cc:
            return
        L_0x01cd:
            java.lang.String r3 = r28.getClassTag()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r3 = " --> playStream() --> 空返回 --> videoDetailStreamList = "
            r5.append(r3)
            r5.append(r1)
            java.lang.String r1 = " --> videoDetailStream = "
            r5.append(r1)
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            r2.b(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.ui.MusicDetailFragment.g2(com.transsion.videodetail.bean.VideoDetailStreamList):void");
    }

    /* access modifiers changed from: private */
    public final void h1() {
        fo.a aVar = this.f69845b;
        if (aVar != null) {
            aVar.removeNoNetError();
        }
        this.I = false;
    }

    private final void h2(Subject subject) {
        String str;
        int i11 = 0;
        Integer durationSeconds = subject.getDurationSeconds();
        if (durationSeconds != null) {
            i11 = durationSeconds.intValue();
        }
        Integer valueOf = Integer.valueOf(i11);
        ResourceDetectors resourceDetector = subject.getResourceDetector();
        if (resourceDetector != null) {
            str = resourceDetector.getDownloadUrl();
        } else {
            str = null;
        }
        PreVideoAddress preVideoAddress = new PreVideoAddress((Integer) null, (String) null, valueOf, (Integer) null, (Integer) null, 0L, (Integer) null, str, "", 0);
        Cover stills = subject.getStills();
        if (stills == null) {
            stills = subject.getCover();
        }
        Trailer trailer = new Trailer(SubjectType.MUSIC.getValue(), preVideoAddress, stills, (String) null, (String) null, 24, (DefaultConstructorMarker) null);
        trailer.setSubjectId(subject.getSubjectId());
        trailer.setMusicName(subject.getTitle());
        i2(trailer);
    }

    /* access modifiers changed from: private */
    public static final lj.c i1() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).p1();
    }

    private final void i2(Trailer trailer) {
        Subject subject;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i11;
        int i12;
        String averageHueLight;
        String thumbnail;
        String url;
        z2();
        String str6 = this.f69852i;
        if (str6 != null && (subject = this.f69847d) != null) {
            PlayMimeType playMimeType = PlayMimeType.DEFAULT;
            String title = subject.getTitle();
            if (title == null) {
                str = "";
            } else {
                str = title;
            }
            String str7 = this.f69863t;
            if (str7 == null) {
                str2 = "";
            } else {
                str2 = str7;
            }
            List v12 = v1(trailer);
            Cover cover = trailer.getCover();
            if (cover == null || (url = cover.getUrl()) == null) {
                str3 = "";
            } else {
                str3 = url;
            }
            Cover cover2 = trailer.getCover();
            if (cover2 == null || (thumbnail = cover2.getThumbnail()) == null) {
                str4 = "";
            } else {
                str4 = thumbnail;
            }
            Cover cover3 = subject.getCover();
            if (cover3 == null || (averageHueLight = cover3.getAverageHueLight()) == null) {
                str5 = "";
            } else {
                str5 = averageHueLight;
            }
            Integer durationSeconds = subject.getDurationSeconds();
            if (durationSeconds != null) {
                i11 = durationSeconds.intValue();
            } else {
                i11 = 0;
            }
            int i13 = i11;
            Integer subjectType = subject.getSubjectType();
            if (subjectType != null) {
                i12 = subjectType.intValue();
            } else {
                i12 = 1;
            }
            String ops = subject.getOps();
            go.a aVar = r1;
            String str8 = "music_stream_detail";
            go.a aVar2 = new go.a(str6, playMimeType, 0, 0, 0, str, (String) null, str2, str8, v12, str3, str4, str5, i13, Integer.valueOf(i12), false, subject.getTitle(), ops, 32832, (DefaultConstructorMarker) null);
            go.a aVar3 = aVar;
            aVar3.A(this.f69847d);
            kx.a aVar4 = kx.a.f75619a;
            String classTag = getClassTag();
            fo.a aVar5 = this.f69845b;
            aVar4.a(classTag + " --> playTrailer() --> 当前有网络，没有下载资源 --> 播放流媒体数据 --> addDataSource = " + aVar3 + " -->  playerControl = " + aVar5);
            fo.a aVar6 = this.f69845b;
            if (aVar6 != null) {
                aVar6.setDataSource(aVar3);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void j1(VideoDetailMediaSource videoDetailMediaSource) {
        if (videoDetailMediaSource != null) {
            VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList) s1().w().f();
            if (videoDetailStreamList == null || videoDetailStreamList.getSe() != videoDetailMediaSource.getSe() || videoDetailStreamList.getEp() != videoDetailMediaSource.getEp()) {
                fo.a aVar = this.f69845b;
                if (aVar != null) {
                    aVar.reset();
                }
                showLoading();
                s1().v(videoDetailMediaSource);
                c1();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final IPublishApi j2() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public final lj.c k1() {
        return (lj.c) this.f69851h.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit k2(MusicDetailFragment musicDetailFragment, boolean z10) {
        FragmentActivity activity;
        if (!m.f34545a.e() && musicDetailFragment.C && !z10 && (activity = musicDetailFragment.getActivity()) != null) {
            activity.finish();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void l1(MusicDetailFragment musicDetailFragment, View view) {
        musicDetailFragment.requireActivity().finish();
    }

    private final void l2() {
        long j11;
        com.transsion.player.orplayer.g player;
        if (this.D != null) {
            fo.a aVar = this.f69845b;
            if (aVar == null || (player = aVar.getPlayer()) == null) {
                j11 = 0;
            } else {
                j11 = player.getCurrentPosition();
            }
            if (j11 > 0) {
                t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicDetailFragment$saveDownloadHistory$1(this, j11, (Continuation<? super MusicDetailFragment$saveDownloadHistory$1>) null), 3, (Object) null);
            }
        }
    }

    private final MusicLikedFragmentViewModel m1() {
        return (MusicLikedFragmentViewModel) this.f69850g.getValue();
    }

    private final void m2() {
        GradientTextView gradientTextView;
        AppCompatImageView appCompatImageView;
        Subject subject = this.f69847d;
        if (subject != null) {
            jx.f fVar = (jx.f) getMViewBinding();
            if (!(fVar == null || (appCompatImageView = fVar.f74296l) == null)) {
                appCompatImageView.setOnClickListener(new q(this, subject));
            }
            jx.f fVar2 = (jx.f) getMViewBinding();
            if (fVar2 != null && (gradientTextView = fVar2.f74305u) != null) {
                gradientTextView.setOnClickListener(new r(this, subject));
            }
        }
    }

    private final IMemberApi n1() {
        return (IMemberApi) this.f69867x.getValue();
    }

    /* access modifiers changed from: private */
    public static final void n2(MusicDetailFragment musicDetailFragment, Subject subject, View view) {
        String str;
        IPublishApi r12 = musicDetailFragment.r1();
        if (r12 != null) {
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            String str2 = musicDetailFragment.f69852i;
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
            r12.e(context, str2, str, title, description, 3);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "post", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    private final PlayMimeType o1(VideoDetailStream videoDetailStream) {
        String upperCase = videoDetailStream.getFormat().toUpperCase(Locale.ROOT);
        Intrinsics.g(upperCase, "toUpperCase(...)");
        if (Intrinsics.c(upperCase, "DASH")) {
            return PlayMimeType.DASH;
        }
        if (Intrinsics.c(upperCase, "HLS")) {
            return PlayMimeType.HLS;
        }
        return PlayMimeType.DEFAULT;
    }

    /* access modifiers changed from: private */
    public static final void o2(MusicDetailFragment musicDetailFragment, Subject subject, View view) {
        String str;
        IPublishApi r12 = musicDetailFragment.r1();
        if (r12 != null) {
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            String str2 = musicDetailFragment.f69852i;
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
            r12.e(context, str2, str, title, description, 3);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "post", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    private final MovieDetailViewModel p1() {
        return (MovieDetailViewModel) this.f69848e.getValue();
    }

    private final void p2(Subject subject) {
        Cover cover;
        FrameLayout frameLayout;
        String str;
        String str2;
        if (subject != null) {
            Trailer trailer = subject.getTrailer();
            if ((trailer == null || (cover = trailer.getCover()) == null) && (cover = subject.getStills()) == null) {
                cover = subject.getCover();
            }
            if (cover != null) {
                int f11 = com.transsion.core.utils.e.f();
                jx.f fVar = (jx.f) getMViewBinding();
                if (fVar == null || (frameLayout = fVar.f74293i) == null) {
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
                    com.transsion.base.image.blurhash.e.d(com.transsion.base.image.blurhash.e.f52292a, str2, 0, 0, new v(this), 6, (Object) null);
                    Context context = imageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    aVar.m(context).g(e11).i(R$color.transparent).d(imageView);
                    return;
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: com.transsion.videodetail.bean.VideoDetailMediaSource} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.transsion.videodetail.bean.VideoDetailMediaSource q1(com.transsion.baselib.db.video.VideoDetailPlayBean r12, java.util.List r13) {
        /*
            r11 = this;
            r0 = 1
            r1 = 0
            if (r12 != 0) goto L_0x005e
            lg.a$a r2 = lg.a.f27369a
            int r12 = r11.f69861r
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "getPlayingItem 无历史记录，se:"
            r3.append(r4)
            r3.append(r12)
            java.lang.String r4 = r3.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "MusicDetailFragment"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            int r12 = r11.f69861r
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
            int r5 = r11.f69861r
            if (r4 != r5) goto L_0x002c
            int r3 = r3.getEp()
            if (r3 != r0) goto L_0x002c
            r1 = r2
        L_0x0048:
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            if (r1 != 0) goto L_0x013f
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r13)
            r1 = r12
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            goto L_0x013f
        L_0x0055:
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r13)
            r1 = r12
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            goto L_0x013f
        L_0x005e:
            int r2 = r12.getSe()
            int r3 = r11.f69861r
            java.lang.String r4 = ", ep:"
            if (r2 == r3) goto L_0x00dc
            if (r3 <= 0) goto L_0x00dc
            lg.a$a r5 = lg.a.f27369a
            int r2 = r12.getSe()
            int r12 = r12.getEp()
            int r3 = r11.f69861r
            int r6 = r11.f69862s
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
            java.lang.String r6 = "MusicDetailFragment"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            r12 = r13
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L_0x00ae:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x00d0
            java.lang.Object r2 = r12.next()
            r3 = r2
            com.transsion.videodetail.bean.VideoDetailMediaSource r3 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r3
            int r4 = r3.getSe()
            int r5 = r11.f69861r
            if (r4 != r5) goto L_0x00ae
            int r3 = r3.getEp()
            int r4 = r11.f69862s
            if (r4 <= 0) goto L_0x00cc
            goto L_0x00cd
        L_0x00cc:
            r4 = r0
        L_0x00cd:
            if (r3 != r4) goto L_0x00ae
            r1 = r2
        L_0x00d0:
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            if (r1 != 0) goto L_0x013f
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r13)
            r1 = r12
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            goto L_0x013f
        L_0x00dc:
            int r0 = r12.getSe()
            r11.f69860q = r0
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
            java.lang.String r6 = "MusicDetailFragment"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            r0 = r13
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0112:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0134
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.videodetail.bean.VideoDetailMediaSource r3 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r3
            int r4 = r3.getSe()
            int r5 = r12.getSe()
            if (r4 != r5) goto L_0x0112
            int r3 = r3.getEp()
            int r4 = r12.getEp()
            if (r3 != r4) goto L_0x0112
            r1 = r2
        L_0x0134:
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
            if (r1 != 0) goto L_0x013f
            java.lang.Object r12 = kotlin.collections.CollectionsKt.k0(r13)
            r1 = r12
            com.transsion.videodetail.bean.VideoDetailMediaSource r1 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r1
        L_0x013f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.ui.MusicDetailFragment.q1(com.transsion.baselib.db.video.VideoDetailPlayBean, java.util.List):com.transsion.videodetail.bean.VideoDetailMediaSource");
    }

    /* access modifiers changed from: private */
    public static final Unit q2(MusicDetailFragment musicDetailFragment, BitmapDrawable bitmapDrawable) {
        FrameLayout frameLayout;
        Intrinsics.h(bitmapDrawable, "drawable");
        jx.f fVar = (jx.f) musicDetailFragment.getMViewBinding();
        if (!(fVar == null || (frameLayout = fVar.f74293i) == null)) {
            frameLayout.setBackground(bitmapDrawable);
        }
        return Unit.f74408a;
    }

    private final IPublishApi r1() {
        return (IPublishApi) this.f69868y.getValue();
    }

    private final void r2(boolean z10) {
        Subject subject = this.f69847d;
        if (subject == null || subject.getSubjectType() == null) {
            SubjectType.MOVIE.getValue();
        }
        SubjectType.MUSIC.getValue();
    }

    /* access modifiers changed from: private */
    public final VideoDetailViewModel s1() {
        return (VideoDetailViewModel) this.f69849f.getValue();
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void s2() {
        /*
            r3 = this;
            android.view.View r0 = r3.J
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
            android.view.View r2 = r3.J
            r0.removeView(r2)
        L_0x001a:
            android.view.View r0 = r3.J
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
            jx.f r0 = (jx.f) r0
            if (r0 == 0) goto L_0x0039
            android.widget.FrameLayout r0 = r0.f74294j
            if (r0 == 0) goto L_0x0039
            jg.c.k(r0)
        L_0x0039:
            g4.a r0 = r3.getMViewBinding()
            jx.f r0 = (jx.f) r0
            if (r0 == 0) goto L_0x0048
            android.widget.FrameLayout r0 = r0.f74294j
            if (r0 == 0) goto L_0x0048
            r0.removeAllViews()
        L_0x0048:
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            g4.a r1 = r3.getMViewBinding()
            jx.f r1 = (jx.f) r1
            if (r1 == 0) goto L_0x005f
            android.widget.FrameLayout r1 = r1.f74294j
            if (r1 == 0) goto L_0x005f
            android.view.View r2 = r3.J
            r1.addView(r2, r0)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.ui.MusicDetailFragment.s2():void");
    }

    private final void showLoading() {
        LinearLayout b11;
        jx.f fVar;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Context context = getContext();
        if (context != null) {
            if (this.H == null) {
                LayoutInflater from = LayoutInflater.from(context);
                jx.f fVar2 = (jx.f) getMViewBinding();
                if (fVar2 != null) {
                    frameLayout2 = fVar2.f74293i;
                } else {
                    frameLayout2 = null;
                }
                this.H = j.c(from, frameLayout2, false);
            }
            j jVar = this.H;
            if (jVar != null && (b11 = jVar.getRoot()) != null) {
                if (!(b11.getParent() != null || (fVar = (jx.f) getMViewBinding()) == null || (frameLayout = fVar.f74293i) == null)) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    layoutParams.bottomMargin = i.e(20.0f);
                    Unit unit = Unit.f74408a;
                    frameLayout.addView(b11, layoutParams);
                }
                jg.c.k(b11);
            }
        }
    }

    private final List u1(DownloadBean downloadBean) {
        String str;
        String str2;
        String str3;
        String str4;
        String l11;
        String l12;
        ArrayList arrayList = new ArrayList();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            str = "";
        } else {
            str = resourceId;
        }
        String path = downloadBean.getPath();
        if (path == null) {
            str2 = "";
        } else {
            str2 = path;
        }
        Long size = downloadBean.getSize();
        if (size == null || (l12 = size.toString()) == null) {
            str3 = "";
        } else {
            str3 = l12;
        }
        Long duration = downloadBean.getDuration();
        if (duration == null || (l11 = duration.toString()) == null) {
            str4 = "";
        } else {
            str4 = l11;
        }
        arrayList.add(new go.c(playMimeType, str, str2, "", str3, str4, "", (String) null, 128, (DefaultConstructorMarker) null));
        return arrayList;
    }

    private final void u2(Subject subject) {
        m1().E(subject.getSubjectId(), new t(this, subject));
    }

    private final List v1(Trailer trailer) {
        String str;
        String str2;
        String str3;
        String str4;
        Integer duration;
        String num;
        Long size;
        String l11;
        String url;
        String videoId;
        ArrayList arrayList = new ArrayList();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        PreVideoAddress videoAddress = trailer.getVideoAddress();
        if (videoAddress == null || (videoId = videoAddress.getVideoId()) == null) {
            str = "";
        } else {
            str = videoId;
        }
        PreVideoAddress videoAddress2 = trailer.getVideoAddress();
        if (videoAddress2 == null || (url = videoAddress2.getUrl()) == null) {
            str2 = "";
        } else {
            str2 = url;
        }
        PreVideoAddress videoAddress3 = trailer.getVideoAddress();
        if (videoAddress3 == null || (size = videoAddress3.getSize()) == null || (l11 = size.toString()) == null) {
            str3 = "";
        } else {
            str3 = l11;
        }
        PreVideoAddress videoAddress4 = trailer.getVideoAddress();
        if (videoAddress4 == null || (duration = videoAddress4.getDuration()) == null || (num = duration.toString()) == null) {
            str4 = "";
        } else {
            str4 = num;
        }
        arrayList.add(new go.c(playMimeType, str, str2, "", str3, str4, "", (String) null, 128, (DefaultConstructorMarker) null));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final Unit v2(MusicDetailFragment musicDetailFragment, Subject subject, String str) {
        Intrinsics.h(str, "path");
        if (TextUtils.isEmpty(str)) {
            musicDetailFragment.h2(subject);
        } else {
            musicDetailFragment.c2(subject.getSubjectId());
        }
        return Unit.f74408a;
    }

    private final List w1(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VideoDetailStream videoDetailStream = (VideoDetailStream) it.next();
                arrayList.add(new go.c(o1(videoDetailStream), videoDetailStream.getId(), videoDetailStream.getUrl(), videoDetailStream.getResolutions(), videoDetailStream.getSize(), videoDetailStream.getDuration(), videoDetailStream.getSignCookie(), (String) null, 128, (DefaultConstructorMarker) null));
            }
        }
        return arrayList;
    }

    private final void w2() {
        fo.a aVar = this.f69845b;
        if (aVar != null) {
            aVar.showNoNetError();
        }
        this.I = true;
    }

    private final void x1() {
        VideoDetailStreamList videoDetailStreamList;
        VideoDetailMediaSource videoDetailMediaSource;
        if (this.f69847d != null && (videoDetailStreamList = (VideoDetailStreamList) s1().w().f()) != null && (videoDetailMediaSource = (VideoDetailMediaSource) s1().x().f()) != null && !Intrinsics.c(videoDetailStreamList, this.G) && videoDetailMediaSource.getEp() == videoDetailStreamList.getEp() && videoDetailMediaSource.getSe() == videoDetailStreamList.getSe()) {
            this.G = videoDetailStreamList;
            g1();
            g2(videoDetailStreamList);
        }
    }

    private final void x2() {
        if (!m.f34545a.e()) {
            m1().F(this.f69852i, new a0(this));
        }
    }

    private final void y1() {
        BubbleTextView bubbleTextView;
        BubbleTextView bubbleTextView2;
        BubbleTextView bubbleTextView3;
        jx.f fVar = (jx.f) getMViewBinding();
        if (!(fVar == null || (bubbleTextView3 = fVar.f74286b) == null)) {
            bubbleTextView3.setOnClickListener(new l(this));
        }
        jx.f fVar2 = (jx.f) getMViewBinding();
        if (!(fVar2 == null || (bubbleTextView2 = fVar2.f74286b) == null)) {
            jg.c.k(bubbleTextView2);
        }
        b1();
        jx.f fVar3 = (jx.f) getMViewBinding();
        if (fVar3 != null && (bubbleTextView = fVar3.f74286b) != null) {
            jg.c.g(bubbleTextView);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit y2(MusicDetailFragment musicDetailFragment, boolean z10) {
        kx.a aVar = kx.a.f75619a;
        String classTag = musicDetailFragment.getClassTag();
        aVar.a(classTag + " --> showNoNetworkLayout() --> 当前无网络且是收藏Music");
        musicDetailFragment.B2(true);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void z1(MusicDetailFragment musicDetailFragment, View view) {
        a.C0299a.f(lg.a.f27369a, "MusicDetailFragment", "Click activity tip", false, 4, (Object) null);
        musicDetailFragment.f69865v = true;
        Intrinsics.e(view);
        jg.c.g(view);
    }

    private final void z2() {
        Context context;
        int i11;
        LongVodPageType longVodPageType;
        String str;
        Integer subjectType;
        if (this.f69845b == null && (context = getContext()) != null) {
            Subject subject = this.f69847d;
            if (subject == null || (subjectType = subject.getSubjectType()) == null) {
                i11 = SubjectType.MOVIE.getValue();
            } else {
                i11 = subjectType.intValue();
            }
            if (i11 == SubjectType.MUSIC.getValue()) {
                longVodPageType = LongVodPageType.MUSIC;
            } else {
                longVodPageType = LongVodPageType.MUSIC;
            }
            LongVodPageType longVodPageType2 = longVodPageType;
            jx.f fVar = (jx.f) getMViewBinding();
            if (fVar != null) {
                LongVodPlayerView longVodPlayerView = new LongVodPlayerView(context);
                String name = longVodPageType2.name();
                Subject subject2 = this.f69847d;
                if (subject2 != null) {
                    str = subject2.getSubjectId();
                } else {
                    str = null;
                }
                a.C0706a.a(longVodPlayerView, "music_stream_detail", longVodPageType2, name + str, fVar.f74291g, fVar.f74297m.f61766f, (List) null, (LongVodContentType) null, 96, (Object) null);
                longVodPlayerView.setFeedBackVisible(true);
                longVodPlayerView.setFragmentId(this.f69844a);
                fVar.f74293i.addView(longVodPlayerView);
                longVodPlayerView.setMusicLikedFragment(this.B);
                this.f69845b = longVodPlayerView;
            }
            Subject subject3 = this.f69847d;
            if (subject3 != null) {
                K1(subject3);
            }
            fo.a aVar = this.f69845b;
            if (aVar != null) {
                aVar.setCallback(new g(this));
            }
        }
    }

    public void R(Function0 function0) {
        this.E = function0;
    }

    public View getLoadingView() {
        View inflate = LayoutInflater.from(requireContext()).inflate(R$layout.default_movie_detail_skeleton_drawing_layout, getFlStateView(), false);
        ((AppCompatImageView) inflate.findViewById(R$id.ivBack)).setOnClickListener(new m(this));
        return inflate;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        l.f1671a.g(this);
        requireActivity().getOnBackPressedDispatcher().i(this, new d(this));
        jx.f fVar = (jx.f) getMViewBinding();
        if (fVar != null) {
            fVar.f74295k.setOnClickListener(new d0(this));
        }
    }

    public void initViewData() {
        ViewGroup.LayoutParams layoutParams;
        View view;
        View view2;
        jx.f fVar = (jx.f) getMViewBinding();
        ConstraintLayout.b bVar = null;
        if (fVar == null || (view2 = fVar.f74306v) == null) {
            layoutParams = null;
        } else {
            layoutParams = view2.getLayoutParams();
        }
        if (layoutParams instanceof ConstraintLayout.b) {
            bVar = (ConstraintLayout.b) layoutParams;
        }
        if (bVar != null) {
            bVar.topMargin = com.blankj.utilcode.util.d.c();
        }
        jx.f fVar2 = (jx.f) getMViewBinding();
        if (!(fVar2 == null || (view = fVar2.f74306v) == null)) {
            view.setLayoutParams(bVar);
        }
        y1();
        C1();
        H1();
    }

    public void initViewModel() {
        p1().F().j(this, new f(new g(this)));
        s1().u().j(this, new f(new h(this)));
        p1().K().j(this, new f(new i(this)));
        s1().z().j(this, new f(new j(this)));
        s1().s().j(this, new f(new k(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        S1(this, this.f69852i, false, "loadDefaultData()", 2, (Object) null);
        x2();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("music_stream_detail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onBackgroundStatusChange(boolean z10) {
        jx.f fVar;
        FrameLayout frameLayout;
        if (z10 && (fVar = (jx.f) getMViewBinding()) != null && (frameLayout = fVar.f74293i) != null) {
            frameLayout.postDelayed(new u(this), 500);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kx.a aVar = kx.a.f75619a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onCreate() --> 音乐详情页");
        m.f34545a.l(this.F);
    }

    public void onDestroy() {
        fo.a aVar;
        super.onDestroy();
        MusicFloatManager.a aVar2 = MusicFloatManager.f52649h;
        aVar2.b().w().remove(this.f69844a);
        if (!this.f69864u && aVar2.b().w().isEmpty() && (aVar = this.f69845b) != null) {
            aVar.release();
        }
        fo.a aVar3 = this.f69845b;
        if (aVar3 != null) {
            aVar3.onPageDestroy();
        }
        m.f34545a.m(this.F);
        l.f1671a.u(this);
        if (this.B) {
            kx.b.f75620a.b(false);
        }
    }

    public void onPause() {
        fo.a aVar;
        super.onPause();
        if (!this.f69864u && (aVar = this.f69845b) != null) {
            aVar.onViewPause();
        }
    }

    public void onResume() {
        super.onResume();
        fo.a aVar = this.f69845b;
        if (aVar != null) {
            aVar.onViewResume();
        }
    }

    public void onStop() {
        super.onStop();
        l2();
    }

    public void receiveArguments() {
        String str;
        String str2;
        boolean z10;
        boolean z11;
        String str3;
        int i11;
        String str4;
        int i12;
        int i13;
        boolean z12;
        HashMap g11;
        this.f69863t = hj.i.f61672a.i();
        Bundle arguments = getArguments();
        String str5 = null;
        if (arguments != null) {
            str = arguments.getString("ops");
        } else {
            str = null;
        }
        this.f69853j = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("id");
        } else {
            str2 = null;
        }
        this.f69852i = str2;
        Bundle arguments3 = getArguments();
        boolean z13 = false;
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("auto_download");
        } else {
            z10 = false;
        }
        this.f69856m = z10;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            z11 = arguments4.getBoolean("auto_play");
        } else {
            z11 = false;
        }
        this.f69857n = z11;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str3 = arguments5.getString("auto_play_resource_id");
        } else {
            str3 = null;
        }
        this.f69858o = str3;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            i11 = arguments6.getInt("yy_preload_id");
        } else {
            i11 = 0;
        }
        this.f69859p = i11;
        MovieDetailViewModel p12 = p1();
        int i14 = this.f69859p;
        String str6 = this.f69852i;
        String str7 = "";
        if (str6 == null) {
            str4 = str7;
        } else {
            str4 = str6;
        }
        MovieDetailViewModel.T(p12, i14, str4, (Integer) null, 4, (Object) null);
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            str5 = arguments7.getString("module_name");
        }
        this.f69855l = str5;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            i12 = arguments8.getInt("season");
        } else {
            i12 = 0;
        }
        this.f69861r = i12;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            i13 = arguments9.getInt("episode");
        } else {
            i13 = 0;
        }
        this.f69862s = i13;
        int i15 = this.f69861r;
        if (i15 <= 0) {
            i15 = 1;
        }
        this.f69860q = i15;
        Bundle arguments10 = getArguments();
        if (arguments10 == null || !arguments10.getBoolean("is_music_liked_fragment")) {
            z12 = false;
        } else {
            z12 = true;
        }
        this.B = z12;
        Bundle arguments11 = getArguments();
        if (arguments11 != null && arguments11.getBoolean("is_music_float_view_click")) {
            z13 = true;
        }
        this.C = z13;
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str8 = this.f69852i;
            if (str8 != null) {
                str7 = str8;
            }
            g11.put("subject_id", str7);
        }
        m1().F(this.f69852i, new e0(this));
    }

    public void retryLoadData() {
        if (this.f69847d == null) {
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicDetailFragment$retryLoadData$1(this, (Continuation<? super MusicDetailFragment$retryLoadData$1>) null), 3, (Object) null);
        }
    }

    /* renamed from: t1 */
    public jx.f getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        jx.f c11 = jx.f.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    private final void A2(Subject subject) {
    }

    private final void t2(Subject subject) {
    }
}
