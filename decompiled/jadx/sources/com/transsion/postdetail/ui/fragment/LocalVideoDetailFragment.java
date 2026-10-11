package com.transsion.postdetail.ui.fragment;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.google.android.gms.common.internal.ImagesContract;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.therouter.TheRouter;
import com.tn.lib.view.MemberGuideBannerView;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.helper.ScreenRotationHelper;
import com.transsion.baselib.report.l;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.util.i;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.mpush.core.config.PushMsgSource;
import com.transsion.player.config.RenderType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$array;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.postdetail.layer.local.g1;
import com.transsion.postdetail.layer.local.u0;
import com.transsion.postdetail.ui.dialog.o;
import com.transsion.postdetail.util.LocalFloatManager;
import com.transsion.postdetail.util.LocalVideoAdHelper;
import com.transsion.postdetail.util.u;
import com.transsion.push.api.IPushProvider;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.h;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.manager.a0;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import ko.l0;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import org.mvel2.ast.ASTNode;
import ox.b;
import so.b0;
import so.d0;
import so.l;
import so.z;
import ti.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\n*\u0004º\u0002Â\u0002\u0018\u0000 Ê\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u0010\u0006J\u0017\u00100\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b0\u0010\u001dJ'\u00103\u001a\u00020\u00072\u0006\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u0010\u0006J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0006J\u001f\u00109\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0016H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b;\u0010\u0015J\u0017\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u0016H\u0002¢\u0006\u0004\b=\u0010\u0019J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0007H\u0002¢\u0006\u0004\bB\u0010\u0006J\u000f\u0010C\u001a\u00020\u0007H\u0002¢\u0006\u0004\bC\u0010\u0006J\u0019\u0010E\u001a\u00020\u00072\b\u0010D\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bE\u0010\u0015J\u000f\u0010F\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010\u0006J\u000f\u0010G\u001a\u00020\u0007H\u0002¢\u0006\u0004\bG\u0010\u0006J\u000f\u0010H\u001a\u00020\u0007H\u0002¢\u0006\u0004\bH\u0010\u0006J\u0017\u0010K\u001a\u00020\u00072\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ+\u0010P\u001a\u00020\u00072\b\u0010M\u001a\u0004\u0018\u00010\u00122\u0006\u0010N\u001a\u00020I2\b\b\u0002\u0010O\u001a\u00020\u0016H\u0002¢\u0006\u0004\bP\u0010QJ\u0018\u0010R\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H@¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0007H\u0002¢\u0006\u0004\bT\u0010\u0006J\u000f\u0010U\u001a\u00020\u0007H\u0002¢\u0006\u0004\bU\u0010\u0006J\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010\u0006J\u000f\u0010W\u001a\u00020\u0007H\u0002¢\u0006\u0004\bW\u0010\u0006J\u000f\u0010X\u001a\u00020\u0016H\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u0016H\u0002¢\u0006\u0004\b[\u0010\u0019J\u000f\u0010\\\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\\\u0010\u0006J\u0017\u0010_\u001a\u00020\u00072\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010c\u001a\u00020\u00022\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0016H\u0016¢\u0006\u0004\be\u0010YJ\u000f\u0010f\u001a\u00020\u001aH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0007H\u0016¢\u0006\u0004\bh\u0010\u0006J\u000f\u0010i\u001a\u00020\u0007H\u0016¢\u0006\u0004\bi\u0010\u0006J\u000f\u0010j\u001a\u00020\u0007H\u0016¢\u0006\u0004\bj\u0010\u0006J\u000f\u0010k\u001a\u00020\u0007H\u0016¢\u0006\u0004\bk\u0010\u0006J\u000f\u0010l\u001a\u00020\u0016H\u0016¢\u0006\u0004\bl\u0010YJ\u000f\u0010m\u001a\u00020\u0007H\u0016¢\u0006\u0004\bm\u0010\u0006J\u001f\u0010r\u001a\u00020\u00072\u0006\u0010o\u001a\u00020n2\u0006\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010v\u001a\u00020\u00072\u0006\u0010u\u001a\u00020tH\u0016¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\u0007H\u0016¢\u0006\u0004\bx\u0010\u0006J\u000f\u0010y\u001a\u00020\u0007H\u0016¢\u0006\u0004\by\u0010\u0006J\u000f\u0010z\u001a\u00020\u0007H\u0016¢\u0006\u0004\bz\u0010\u0006J\u000f\u0010{\u001a\u00020\u0007H\u0016¢\u0006\u0004\b{\u0010\u0006J\r\u0010|\u001a\u00020\u0007¢\u0006\u0004\b|\u0010\u0006J\"\u0010\u001a\u00020\u00072\b\u0010}\u001a\u0004\u0018\u00010\u001a2\b\u0010~\u001a\u0004\u0018\u00010\u001a¢\u0006\u0005\b\u0010\u0001J\u000f\u0010\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0001\u0010\u0006J\"\u0010\u0001\u001a\u00020\u00072\u0006\u0010J\u001a\u00020I2\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u000f\u0010\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0001\u0010\u0006J\u001a\u0010\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0001\u0010\u0019J\u001e\u0010\u0001\u001a\u00020\u00072\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u0013\u0010\u0001\u001a\u00030\u0001H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u001a\u0010\u0001\u001a\u00020\u00072\u0007\u0010\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0001\u0010\u0019J\u0011\u0010\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0001\u0010\u0006J\u0011\u0010\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0001\u0010\u0006J\u001a\u0010\u0001\u001a\u00020\u00072\u0007\u0010\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0001\u0010\u0019J\u0018\u0010\u0001\u001a\u00020\u00072\u0007\u0010\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0001\u0010\u0019J\u000f\u0010\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0001\u0010\u0006J\u000f\u0010\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0001\u0010YR\u0017\u0010\u0001\u001a\u00020\u001a8\u0002XD¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010ª\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b©\u0001\u0010\u0001R\u0019\u0010¬\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b«\u0001\u0010\u0001R\u0019\u0010®\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b­\u0001\u0010\u0001R\u0018\u0010~\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u0001R\u0019\u0010±\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b°\u0001\u0010\u0001R\u0019\u0010³\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010\u0001R\u0018\u0010}\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b´\u0001\u0010\u0001R\u0019\u0010¶\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010\u0001R\u0019\u0010¹\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0019\u0010»\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¸\u0001R\u0019\u0010½\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¸\u0001R\u0018\u0010O\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¸\u0001R\u0019\u0010À\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010¸\u0001R\u001a\u0010D\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R!\u0010È\u0001\u001a\u00030Ã\u00018BX\u0002¢\u0006\u0010\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0018\u0010Ë\u0001\u001a\u00030Ã\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R!\u0010Ð\u0001\u001a\u00030Ì\u00018BX\u0002¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Å\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0018\u0010N\u001a\u00020I8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001a\u0010Õ\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0019\u0010×\u0001\u001a\u00020I8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010Ò\u0001R\u0018\u00101\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0018\u00102\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Ù\u0001R\u0019\u0010Ü\u0001\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ù\u0001R\u0019\u0010Þ\u0001\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Ù\u0001R!\u0010ã\u0001\u001a\n\u0012\u0005\u0012\u00030à\u00010ß\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R!\u0010è\u0001\u001a\u00030ä\u00018BX\u0002¢\u0006\u0010\n\u0006\bå\u0001\u0010Å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R!\u0010í\u0001\u001a\u00030é\u00018BX\u0002¢\u0006\u0010\n\u0006\bê\u0001\u0010Å\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R!\u0010ñ\u0001\u001a\u00030î\u00018BX\u0002¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Å\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R\u0019\u0010ó\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bò\u0001\u0010¸\u0001R\u0019\u0010õ\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bô\u0001\u0010¸\u0001R\u0019\u0010ö\u0001\u001a\u00020I8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ò\u0001R\u0019\u0010÷\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010¸\u0001R\u0019\u0010ù\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bø\u0001\u0010¸\u0001R\u0019\u0010û\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bú\u0001\u0010¸\u0001R\u001a\u0010ÿ\u0001\u001a\u00030ü\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0017\u0010\u0002\u001a\u00020+8\u0002XD¢\u0006\b\n\u0006\b\u0002\u0010Ù\u0001R#\u0010\u0002\u001a\u0005\u0018\u00010\u00028BX\u0002¢\u0006\u0010\n\u0006\b\u0002\u0010Å\u0001\u001a\u0006\b\u0002\u0010\u0002R*\u0010\u0002\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002\"\u0005\b\u0002\u0010\rR'\u0010\u0002\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0002\u0010¸\u0001\u001a\u0005\b\u0002\u0010Y\"\u0005\b\u0002\u0010\u0019R\u001a\u0010\u0002\u001a\u00030\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010¸\u0001R\u0019\u0010\u0002\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010¸\u0001R!\u0010¤\u0002\u001a\u00030 \u00028BX\u0002¢\u0006\u0010\n\u0006\b¡\u0002\u0010Å\u0001\u001a\u0006\b¢\u0002\u0010£\u0002R\u0018\u0010¦\u0002\u001a\u00030Ã\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010Ê\u0001R\u001b\u0010¨\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0002\u0010\u0001R \u0010«\u0002\u001a\u00020I8BX\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010Å\u0001\u001a\u0006\b©\u0002\u0010ª\u0002R \u0010®\u0002\u001a\u00020I8BX\u0002¢\u0006\u0010\n\u0006\b¬\u0002\u0010Å\u0001\u001a\u0006\b­\u0002\u0010ª\u0002R\u0019\u0010°\u0002\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010¸\u0001R\u0017\u0010²\u0002\u001a\u00020+8\u0002X\u0004¢\u0006\b\n\u0006\b±\u0002\u0010Ù\u0001R\u0019\u0010´\u0002\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0002\u0010\u0001R#\u0010¹\u0002\u001a\u0005\u0018\u00010µ\u00028BX\u0002¢\u0006\u0010\n\u0006\b¶\u0002\u0010Å\u0001\u001a\u0006\b·\u0002\u0010¸\u0002R\u0018\u0010½\u0002\u001a\u00030º\u00028\u0002X\u0004¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R\u0018\u0010Á\u0002\u001a\u00030¾\u00028\u0002X\u0004¢\u0006\b\n\u0006\b¿\u0002\u0010À\u0002R\u0018\u0010Å\u0002\u001a\u00030Â\u00028\u0002X\u0004¢\u0006\b\n\u0006\bÃ\u0002\u0010Ä\u0002R\u0018\u0010Ç\u0002\u001a\u00030¾\u00028\u0002X\u0004¢\u0006\b\n\u0006\bÆ\u0002\u0010À\u0002R\u0019\u0010É\u0002\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÈ\u0002\u0010\u0002¨\u0006Ë\u0002"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/LocalVideoDetailFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lso/l;", "Lcom/transsion/player/orplayer/f;", "Lcom/transsion/baselib/report/l$a;", "<init>", "()V", "", "initAd", "initView", "Lcom/transsion/postdetail/layer/local/LocalUiType;", "uiType", "G3", "(Lcom/transsion/postdetail/layer/local/LocalUiType;)V", "A2", "initAudioListener", "U2", "z2", "Lcom/transsion/baselib/db/download/DownloadBean;", "bean", "R2", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "", "isSameResource", "H2", "(Z)V", "", "path", "n3", "(Ljava/lang/String;)V", "u3", "Lcom/transsion/player/mediasession/MediaItem;", "k2", "()Lcom/transsion/player/mediasession/MediaItem;", "Landroid/content/Intent;", "f2", "()Landroid/content/Intent;", "pageName", "i2", "(Ljava/lang/String;)Landroid/content/Intent;", "Landroid/app/PendingIntent;", "l2", "()Landroid/app/PendingIntent;", "", "n2", "()I", "I2", "B2", "Z2", "videoWidth", "videoHeight", "f3", "(IILjava/lang/String;)V", "F2", "c2", "K2", "isStart", "A3", "(Lcom/transsion/baselib/db/download/DownloadBean;Z)V", "c3", "isFirst", "C2", "", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "h2", "()Ljava/util/List;", "J2", "F3", "downloadBean", "o3", "E3", "v2", "I3", "", "progress", "m3", "(J)V", "cvideoBean", "playProgress", "completed", "v3", "(Lcom/transsion/baselib/db/download/DownloadBean;JZ)V", "x3", "(Lcom/transsion/baselib/db/download/DownloadBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e3", "a2", "S2", "y2", "X2", "()Z", "isPortrait", "X1", "t3", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "t2", "(Landroid/view/LayoutInflater;)Lso/l;", "isAudioShowNoNetworkLayout", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewModel", "initListener", "retryLoadData", "initViewData", "isRegisteDeviceKeyMonitor", "onDisconnected", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onResume", "onPause", "onStop", "onDestroy", "q3", "subjectId", "resourceId", "Y1", "(Ljava/lang/String;Ljava/lang/String;)V", "i3", "", "targetPercent", "z3", "(JF)V", "d2", "fromClicked", "r3", "Lao/e;", "mediaSource", "onVideoStart", "(Lao/e;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "onHomeClick", "onRecentClick", "isBackground", "onBackgroundStatusChange", "isLock", "a3", "d3", "W2", "a", "Ljava/lang/String;", "TAG", "Lcom/transsion/player/orplayer/g;", "b", "Lcom/transsion/player/orplayer/g;", "orPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "c", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "Lcom/transsion/postdetail/layer/local/c0;", "d", "Lcom/transsion/postdetail/layer/local/c0;", "localVideoDot", "e", "localPath", "f", "url", "g", "proxyUrl", "h", "i", "name", "j", "postId", "k", "l", "pageFrom", "m", "Z", "isDownloadingPlay", "n", "isDownloadingPlayStart", "o", "isPrepare", "p", "q", "isSeries", "r", "Lcom/transsion/baselib/db/download/DownloadBean;", "Landroid/os/Handler;", "s", "Lkotlin/Lazy;", "getHandler", "()Landroid/os/Handler;", "handler", "t", "Landroid/os/Handler;", "playingDownloadHandler", "Lcom/transsion/postdetail/layer/a;", "u", "j2", "()Lcom/transsion/postdetail/layer/a;", "layerManager", "v", "J", "w", "F", "unplaySeekTargetPercent", "x", "duration", "y", "I", "z", "A", "parentPosition", "B", "position", "", "Leu/a;", "C", "Ljava/util/List;", "subtitleList", "Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "D", "s2", "()Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "videoDetailPlayDao", "Lcom/transsnet/downloader/manager/g;", "E", "g2", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Lcom/transsion/baselib/helper/ScreenRotationHelper;", "q2", "()Lcom/transsion/baselib/helper/ScreenRotationHelper;", "screenHelper", "G", "isNextPlayTipsShow", "H", "isPlayerNetTimeout", "lastReloadTime", "isReload", "K", "isMusic", "L", "isBgPlaying", "Ljava/util/concurrent/atomic/AtomicInteger;", "M", "Ljava/util/concurrent/atomic/AtomicInteger;", "playErrorCount", "Lcom/transsion/subtitle/VideoSubtitleControl;", "N", "Lcom/transsion/subtitle/VideoSubtitleControl;", "subtitleControl", "O", "sDownloadIngAndPlayTimeout", "Lcom/transsion/room/api/IAudioApi;", "P", "e2", "()Lcom/transsion/room/api/IAudioApi;", "audioApi", "Q", "Lcom/transsion/postdetail/layer/local/LocalUiType;", "getMUiType", "()Lcom/transsion/postdetail/layer/local/LocalUiType;", "C3", "mUiType", "R", "isPauseState", "D3", "Lcom/transsion/postdetail/util/LocalVideoAdHelper;", "S", "Lcom/transsion/postdetail/util/LocalVideoAdHelper;", "localVideoAdHelper", "Lcom/transsion/player/orplayer/PlayError;", "T", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "U", "isNewPlayer", "V", "isFloatShow", "Lcom/transsion/postdetail/ui/dialog/o;", "W", "r2", "()Lcom/transsion/postdetail/ui/dialog/o;", "speedViewModel", "X", "playTimeoutHandler", "Y", "curTimeoutPlayPath", "o2", "()J", "playTimeout", "a0", "p2", "playTimeoutDp", "b0", "isAdShowing", "c0", "statusBarHeight", "d0", "traceId", "Lcom/transsion/postdetail/util/o;", "e0", "m2", "()Lcom/transsion/postdetail/util/o;", "orientationEventListener", "com/transsion/postdetail/ui/fragment/LocalVideoDetailFragment$playerListener$1", "f0", "Lcom/transsion/postdetail/ui/fragment/LocalVideoDetailFragment$playerListener$1;", "playerListener", "Ljava/lang/Runnable;", "g0", "Ljava/lang/Runnable;", "playTimeoutRunnable", "com/transsion/postdetail/ui/fragment/LocalVideoDetailFragment$b", "h0", "Lcom/transsion/postdetail/ui/fragment/LocalVideoDetailFragment$b;", "downloadListener", "i0", "notNetRunnable", "j0", "curUiRotation", "k0", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalVideoDetailFragment extends PageStatusFragment<l> implements com.transsion.player.orplayer.f, l.a {

    /* renamed from: k0  reason: collision with root package name */
    public static final a f58382k0 = new a((DefaultConstructorMarker) null);
    private int A;
    private int B;
    /* access modifiers changed from: private */
    public List C;
    private final Lazy D;
    private final Lazy E;
    private final Lazy F;
    /* access modifiers changed from: private */
    public boolean G;
    /* access modifiers changed from: private */
    public boolean H;
    private long I;
    /* access modifiers changed from: private */
    public boolean J;
    private boolean K;
    private boolean L;
    private AtomicInteger M;
    /* access modifiers changed from: private */
    public VideoSubtitleControl N;
    private final int O;
    private final Lazy P;
    private LocalUiType Q;
    private boolean R;
    /* access modifiers changed from: private */
    public LocalVideoAdHelper S;
    /* access modifiers changed from: private */
    public PlayError T;
    private boolean U;
    /* access modifiers changed from: private */
    public boolean V;
    private final Lazy W;

    /* renamed from: X  reason: collision with root package name */
    private final Handler f58383X;
    private String Y;
    private final Lazy Z;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f58384a = "LocalVideoDetail";

    /* renamed from: a0  reason: collision with root package name */
    private final Lazy f58385a0;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public com.transsion.player.orplayer.g f58386b;

    /* renamed from: b0  reason: collision with root package name */
    private boolean f58387b0;

    /* renamed from: c  reason: collision with root package name */
    private ORPlayerView f58388c;

    /* renamed from: c0  reason: collision with root package name */
    private final int f58389c0;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public c0 f58390d;

    /* renamed from: d0  reason: collision with root package name */
    private String f58391d0;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f58392e = "";

    /* renamed from: e0  reason: collision with root package name */
    private final Lazy f58393e0;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f58394f = "";

    /* renamed from: f0  reason: collision with root package name */
    private final LocalVideoDetailFragment$playerListener$1 f58395f0;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f58396g = "";

    /* renamed from: g0  reason: collision with root package name */
    private final Runnable f58397g0;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public String f58398h = "";

    /* renamed from: h0  reason: collision with root package name */
    private final b f58399h0;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public String f58400i = "";
    /* access modifiers changed from: private */

    /* renamed from: i0  reason: collision with root package name */
    public final Runnable f58401i0;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f58402j = "";

    /* renamed from: j0  reason: collision with root package name */
    private LocalUiType f58403j0;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f58404k = "";

    /* renamed from: l  reason: collision with root package name */
    private String f58405l = "";
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f58406m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f58407n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f58408o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f58409p = true;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f58410q = true;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public DownloadBean f58411r;

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f58412s = LazyKt.b(new p());
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final Handler f58413t = new Handler(Looper.getMainLooper());

    /* renamed from: u  reason: collision with root package name */
    private final Lazy f58414u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public long f58415v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public float f58416w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public long f58417x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public int f58418y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public int f58419z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocalVideoDetailFragment a(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, String str8, Integer num, Integer num2, Integer num3, Integer num4) {
            LocalVideoDetailFragment localVideoDetailFragment = new LocalVideoDetailFragment();
            localVideoDetailFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("extra_local_path", str), TuplesKt.a("extra_url", str2), TuplesKt.a("extra_proxy_url", str7), TuplesKt.a("extra_name", str3), TuplesKt.a("extra_resource_id", str4), TuplesKt.a("extra_subject_id", str6), TuplesKt.a("extra_post_id", str5), TuplesKt.a("extra_completed", bool), TuplesKt.a("extra_is_series", bool2), TuplesKt.a("extra_page_from", str8), TuplesKt.a("extra_height", num), TuplesKt.a("extra_width", num2), TuplesKt.a("extra_parent_position", num3), TuplesKt.a("extra_position", num4)));
            return localVideoDetailFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ny.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LocalVideoDetailFragment f58420a;

        b(LocalVideoDetailFragment localVideoDetailFragment) {
            this.f58420a = localVideoDetailFragment;
        }

        public void h(DownloadBean downloadBean, int i11) {
            long j11;
            String str;
            c0 W0;
            String str2;
            Intrinsics.h(downloadBean, "bean");
            this.f58420a.j2().h(LayerFlag.DOWNLOAD_CALLBACK, downloadBean);
            if (Intrinsics.c(this.f58420a.f58398h, downloadBean.getResourceId())) {
                if (downloadBean.getStatus() == 6 && (W0 = this.f58420a.f58390d) != null) {
                    DownloadException exception = downloadBean.getException();
                    if (exception != null) {
                        str2 = exception.getMessage();
                    } else {
                        str2 = null;
                    }
                    W0.H(1, str2);
                }
                if (downloadBean.getSize() != null) {
                    Long size = downloadBean.getSize();
                    if (size != null) {
                        j11 = size.longValue();
                    } else {
                        j11 = 0;
                    }
                    if (j11 > 0) {
                        this.f58420a.f58411r = downloadBean;
                        if (downloadBean.getStatus() == 2 || downloadBean.getStatus() == 5) {
                            this.f58420a.c3(downloadBean);
                            com.transsion.postdetail.layer.a U0 = this.f58420a.j2();
                            LayerFlag layerFlag = LayerFlag.DOWNLOAD_SPEED;
                            if (downloadBean.getStatus() == 5) {
                                str = "";
                            } else {
                                str = i.f52711a.a(downloadBean.getProgress());
                            }
                            U0.h(layerFlag, str);
                            this.f58420a.A3(downloadBean, false);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c implements vo.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LocalVideoDetailFragment f58421a;

        c(LocalVideoDetailFragment localVideoDetailFragment) {
            this.f58421a = localVideoDetailFragment;
        }

        public void a(LocalUiType localUiType) {
            Intrinsics.h(localUiType, "uiType");
            this.f58421a.C3(localUiType);
            VideoSubtitleControl c12 = this.f58421a.N;
            if (c12 != null) {
                c12.P(u.c(localUiType));
            }
            this.f58421a.G3(localUiType);
            this.f58421a.S.r2(localUiType, this.f58421a.f58386b);
            c0 W0 = this.f58421a.f58390d;
            if (W0 != null) {
                W0.l(localUiType);
            }
        }

        public void b(DownloadBean downloadBean) {
            c0 W0 = this.f58421a.f58390d;
            if (W0 != null) {
                W0.p();
            }
            c0 W02 = this.f58421a.f58390d;
            if (W02 != null) {
                W02.g();
            }
            c0 W03 = this.f58421a.f58390d;
            if (W03 != null) {
                W03.a();
            }
            c0 W04 = this.f58421a.f58390d;
            if (W04 != null) {
                W04.o();
            }
        }

        public void c(DownloadBean downloadBean) {
            this.f58421a.V = true;
        }

        public void d(DownloadBean downloadBean) {
            this.f58421a.F3();
            c0 W0 = this.f58421a.f58390d;
            if (W0 != null) {
                c0.c(W0, false, 1, (Object) null);
            }
        }
    }

    /* compiled from: source */
    public static final class d implements vo.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LocalVideoDetailFragment f58422a;

        d(LocalVideoDetailFragment localVideoDetailFragment) {
            this.f58422a = localVideoDetailFragment;
        }

        /* access modifiers changed from: private */
        public static final void d(LocalVideoDetailFragment localVideoDetailFragment) {
            if (!localVideoDetailFragment.f58407n) {
                a.C0299a.f(lg.a.f27369a, localVideoDetailFragment.f58384a, "2------ playNextVideo, postDelayed start video", false, 4, (Object) null);
                localVideoDetailFragment.c2();
            }
        }

        public void a(DownloadBean downloadBean, boolean z10) {
            boolean z11;
            Intrinsics.h(downloadBean, "bean");
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.v(aVar, "LocalVideoMiddle", "onNext", false, 4, (Object) null);
            LocalVideoDetailFragment localVideoDetailFragment = this.f58422a;
            localVideoDetailFragment.v3(localVideoDetailFragment.f58411r, this.f58422a.f58415v, z10);
            this.f58422a.g2().H();
            this.f58422a.g2().o();
            this.f58422a.F3();
            c0 W0 = this.f58422a.f58390d;
            if (W0 != null) {
                c0.c(W0, false, 1, (Object) null);
            }
            c0 W02 = this.f58422a.f58390d;
            if (W02 != null) {
                W02.g();
            }
            c0 W03 = this.f58422a.f58390d;
            if (W03 != null) {
                W03.a();
            }
            this.f58422a.J = false;
            this.f58422a.G = false;
            LocalVideoDetailFragment localVideoDetailFragment2 = this.f58422a;
            String name = downloadBean.getName();
            String str = "";
            if (name == null) {
                name = str;
            }
            localVideoDetailFragment2.f58400i = name;
            LocalVideoDetailFragment localVideoDetailFragment3 = this.f58422a;
            String postId = downloadBean.getPostId();
            if (postId == null) {
                postId = str;
            }
            localVideoDetailFragment3.f58402j = postId;
            LocalVideoDetailFragment localVideoDetailFragment4 = this.f58422a;
            String subjectId = downloadBean.getSubjectId();
            if (subjectId == null) {
                subjectId = str;
            }
            localVideoDetailFragment4.f58404k = subjectId;
            LocalVideoDetailFragment localVideoDetailFragment5 = this.f58422a;
            if (downloadBean.getStatus() == 5) {
                z11 = true;
            } else {
                z11 = false;
            }
            localVideoDetailFragment5.f58409p = z11;
            LocalVideoDetailFragment localVideoDetailFragment6 = this.f58422a;
            localVideoDetailFragment6.f58406m = true ^ localVideoDetailFragment6.f58409p;
            LocalVideoDetailFragment localVideoDetailFragment7 = this.f58422a;
            String resourceId = downloadBean.getResourceId();
            if (resourceId == null) {
                resourceId = str;
            }
            localVideoDetailFragment7.f58398h = resourceId;
            this.f58422a.f58394f = downloadBean.getUrl();
            LocalVideoDetailFragment localVideoDetailFragment8 = this.f58422a;
            String path = downloadBean.getPath();
            if (path != null) {
                str = path;
            }
            localVideoDetailFragment8.f58392e = str;
            if (this.f58422a.f58406m) {
                this.f58422a.g2().k(downloadBean);
                LocalVideoDetailFragment localVideoDetailFragment9 = this.f58422a;
                localVideoDetailFragment9.f58396g = localVideoDetailFragment9.g2().h(downloadBean);
            }
            this.f58422a.f58411r = downloadBean;
            this.f58422a.I2();
            this.f58422a.C.clear();
            VideoSubtitleControl c12 = this.f58422a.N;
            if (c12 != null) {
                c12.Z();
            }
            this.f58422a.C2(false);
            a.C0299a.f(aVar, this.f58422a.f58384a, "playNextVideo, episode = :" + downloadBean.getEpse() + "， isDownloadingPlay = " + this.f58422a.f58406m, false, 4, (Object) null);
            this.f58422a.f58415v = 0;
            this.f58422a.f58408o = false;
            this.f58422a.f58416w = 0.0f;
        }

        public void b(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            this.f58422a.f58407n = false;
            this.f58422a.f58413t.postDelayed(new r0(this.f58422a), 5000);
        }
    }

    /* compiled from: source */
    public static final class e implements hu.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LocalVideoDetailFragment f58423a;

        e(LocalVideoDetailFragment localVideoDetailFragment) {
            this.f58423a = localVideoDetailFragment;
        }
    }

    /* compiled from: source */
    public static final class f extends androidx.activity.u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LocalVideoDetailFragment f58424a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(LocalVideoDetailFragment localVideoDetailFragment) {
            super(true);
            this.f58424a = localVideoDetailFragment;
        }

        public void handleOnBackPressed() {
            a.C0299a.f(lg.a.f27369a, this.f58424a.f58384a, "----------handleOnBackPressed", false, 4, (Object) null);
            this.f58424a.j2().h(LayerFlag.BACK_PRESSED, new Object[0]);
        }
    }

    /* compiled from: source */
    static final class g implements androidx.lifecycle.c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58425a;

        g(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58425a = function1;
        }

        public final Function a() {
            return this.f58425a;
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
            this.f58425a.invoke(obj);
        }
    }

    public LocalVideoDetailFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f58414u = LazyKt.a(lazyThreadSafetyMode, new j0());
        this.A = -1;
        this.B = -1;
        this.C = new ArrayList();
        this.D = LazyKt.b(new k0());
        this.E = LazyKt.b(new l0());
        this.F = LazyKt.b(new m0(this));
        this.M = new AtomicInteger(0);
        this.O = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.P = LazyKt.a(lazyThreadSafetyMode, new n0());
        this.S = new LocalVideoAdHelper();
        this.U = true;
        this.W = FragmentViewModelLazyKt.a(this, Reflection.b(o.class), new LocalVideoDetailFragment$special$$inlined$activityViewModels$default$1(this), new LocalVideoDetailFragment$special$$inlined$activityViewModels$default$2(this));
        this.f58383X = new Handler(Looper.getMainLooper());
        this.Z = LazyKt.b(new o0());
        this.f58385a0 = LazyKt.b(new p0());
        this.f58389c0 = com.blankj.utilcode.util.d.c();
        this.f58391d0 = "";
        this.f58393e0 = LazyKt.b(new q0(this));
        this.f58395f0 = new LocalVideoDetailFragment$playerListener$1(this);
        this.f58397g0 = new q(this);
        this.f58399h0 = new b(this);
        this.f58401i0 = new a0(this);
        this.f58403j0 = LocalUiType.MIDDLE;
    }

    private final void A2() {
        z2();
        B2();
        K2();
        C2(true);
        U2();
        initAudioListener();
        R2(this.f58411r);
        F2();
        initAd();
        S2();
        MediaItem q11 = MusicFloatManager.f52649h.b().q();
        if (q11 != null) {
            q11.setPageName("local_detail");
        }
    }

    /* access modifiers changed from: private */
    public final void A3(DownloadBean downloadBean, boolean z10) {
        int i11;
        int i12;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long j11 = this.f58417x;
        long j12 = 0;
        long j13 = 10000;
        if (j11 > 0) {
            i11 = (int) ((((float) this.f58415v) / ((float) j11)) * ((float) 10000));
        } else {
            i11 = 0;
        }
        boolean z11 = false;
        boolean z12 = false;
        for (DownloadRange downloadRange : downloadBean.getDownloadRanges()) {
            Long size = downloadBean.getSize();
            Intrinsics.e(size);
            float start = ((float) downloadRange.getStart()) / ((float) size.longValue());
            float f11 = (float) j13;
            int i13 = (int) (start * f11);
            if (downloadRange.getProgress() == j12) {
                i12 = 0;
            } else {
                Long size2 = downloadBean.getSize();
                Intrinsics.e(size2);
                i12 = (int) ((((float) downloadRange.totalProgress()) / ((float) size2.longValue())) * f11);
            }
            if (z11) {
                z12 = true;
                if (i11 < i13) {
                    if (i12 < i11) {
                        i12 = i11;
                        i13 = i12;
                    } else {
                        i13 = i11;
                    }
                }
                z11 = false;
            }
            if (i11 > 0 && !z12 && i11 > i12) {
                z11 = true;
            }
            linkedHashMap.put(Integer.valueOf(i13), Integer.valueOf(i12));
            j12 = 0;
            j13 = 10000;
        }
        if (z10) {
            a.C0299a.f(lg.a.f27369a, this.f58384a, "start setDownloadedProgress, progressList = " + linkedHashMap, false, 4, (Object) null);
            this.f58413t.postDelayed(new f0(this, linkedHashMap), 1000);
            return;
        }
        this.f58413t.removeCallbacksAndMessages((Object) null);
        j2().h(LayerFlag.DOWNLOAD_PROGRESS, linkedHashMap);
    }

    private final void B2() {
        c0 c0Var = new c0();
        this.f58390d = c0Var;
        c0Var.g();
        c0 c0Var2 = this.f58390d;
        if (c0Var2 != null) {
            c0Var2.C(this.B);
        }
        c0 c0Var3 = this.f58390d;
        if (c0Var3 != null) {
            c0Var3.B(this.A);
        }
        j2().h(LayerFlag.LAYER_EVENT, new c(this));
    }

    /* access modifiers changed from: private */
    public static final void B3(LocalVideoDetailFragment localVideoDetailFragment, Map map) {
        localVideoDetailFragment.j2().h(LayerFlag.DOWNLOAD_PROGRESS, map);
    }

    /* access modifiers changed from: private */
    public final void C2(boolean z10) {
        boolean z11;
        b0 b0Var;
        MemberGuideBannerView memberGuideBannerView;
        String str;
        Boolean bool;
        Integer num;
        Boolean bool2;
        RewardsCenterData rewardsCenterData;
        String str2;
        boolean z12;
        String str3;
        Lottery lottery;
        Lottery lottery2;
        boolean z13;
        String str4;
        long j11;
        DownloadBean downloadBean;
        DownloadBean downloadBean2;
        DownloadBean downloadBean3;
        DownloadBean downloadBean4;
        g2().e(this.f58399h0);
        DownloadBean q11 = DownloadEsHelper.f2194m.a().q(this.f58398h);
        this.f58411r = q11;
        if (q11 != null) {
            z11 = q11.isSeries();
        } else {
            z11 = this.f58410q;
        }
        this.f58410q = z11;
        String str5 = this.f58404k;
        String str6 = "";
        if (str5.length() == 0 && ((downloadBean4 = this.f58411r) == null || (str5 = downloadBean4.getSubjectId()) == null)) {
            str5 = str6;
        }
        this.f58404k = str5;
        String str7 = this.f58402j;
        if (str7.length() == 0 && ((downloadBean3 = this.f58411r) == null || (str7 = downloadBean3.getPostId()) == null)) {
            str7 = str6;
        }
        this.f58402j = str7;
        if (Intrinsics.c(this.f58405l, PushMsgSource.SOURCE_PUSH) && ((downloadBean = this.f58411r) == null || ((downloadBean != null && downloadBean.getStatus() == 7) || ((downloadBean2 = this.f58411r) != null && downloadBean2.getStatus() == 0)))) {
            uh.b.f35468a.d(R$string.video_has_delete_tip);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        j2().h(LayerFlag.UPDATE_DOWNLOAD_DATA, this.f58411r, this.f58405l, Boolean.valueOf(z10));
        VideoSubtitleControl videoSubtitleControl = this.N;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.j0(this.f58411r);
        }
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0Var.A(this.f58411r, this.f58405l);
        }
        if (this.f58406m) {
            DownloadBean downloadBean5 = this.f58411r;
            if (downloadBean5 != null) {
                j11 = downloadBean5.getProgress();
            } else {
                j11 = 0;
            }
            if (j11 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED && !this.f58407n) {
                a.C0299a.f(lg.a.f27369a, this.f58384a, "3--------initDownloadBean, start video", false, 4, (Object) null);
                c2();
            }
        }
        E3();
        if (z10) {
            com.transsion.postdetail.layer.a j22 = j2();
            LayerFlag layerFlag = LayerFlag.REQUEST_FORYOU;
            DownloadBean downloadBean6 = this.f58411r;
            if (downloadBean6 == null || !downloadBean6.isInnerRes() || this.f58404k.length() == 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            Boolean valueOf = Boolean.valueOf(z13);
            DownloadBean downloadBean7 = this.f58411r;
            if (downloadBean7 == null || !downloadBean7.isInnerRes() || this.f58404k.length() <= 0) {
                DownloadBean downloadBean8 = this.f58411r;
                if (downloadBean8 == null || (str4 = downloadBean8.getName()) == null) {
                    str4 = str6;
                }
            } else {
                str4 = this.f58404k;
            }
            j22.h(layerFlag, valueOf, str4);
            if (this.f58410q) {
                j2().h(LayerFlag.SERIES_INIT, this.f58404k, this.f58398h);
                J2();
            }
        }
        if (this.f58406m && !m.f34545a.e()) {
            this.f58413t.postDelayed(this.f58401i0, 6000);
        }
        VideoSubtitleControl videoSubtitleControl2 = this.N;
        if (videoSubtitleControl2 != null) {
            videoSubtitleControl2.r0(h2());
        }
        this.S.v2(this.f58411r);
        so.l lVar = (so.l) getMViewBinding();
        if (lVar != null && (b0Var = lVar.f63424l) != null && (memberGuideBannerView = b0Var.f63268f) != null) {
            memberGuideBannerView.setVisibility(0);
            this.f58391d0 = n.f63665a.b();
            memberGuideBannerView.setRefreshMemberInfo(new u(this, memberGuideBannerView));
            DownloadBean downloadBean9 = this.f58411r;
            if (downloadBean9 != null) {
                str = downloadBean9.getSubjectId();
            } else {
                str = null;
            }
            String str8 = this.f58391d0;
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
            MemberGuideBannerView.setMemberInfo$default(memberGuideBannerView, "local_video_detail", "video_detail/vip_banner", str8, str, false, bool, num, bool2, 16, (Object) null);
            memberGuideBannerView.setRadius(0.0f);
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
                z12 = true;
            } else {
                z12 = false;
            }
            if (rewardsCenterData == null || (lottery = rewardsCenterData.getLottery()) == null) {
                str3 = null;
            } else {
                str3 = lottery.getBgImage();
            }
            MemberGuideBannerView.setZeroTreasureVisible$default(memberGuideBannerView, z12, false, 2, (Object) null);
            if (z12) {
                if (str3 != null) {
                    str6 = str3;
                }
                memberGuideBannerView.setZeroTreasureIcon(str6);
            }
            memberGuideBannerView.setBtnClickListener(new v(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit D2(LocalVideoDetailFragment localVideoDetailFragment, MemberGuideBannerView memberGuideBannerView) {
        String str;
        Boolean bool;
        Integer num;
        DownloadBean downloadBean = localVideoDetailFragment.f58411r;
        Boolean bool2 = null;
        if (downloadBean != null) {
            str = downloadBean.getSubjectId();
        } else {
            str = null;
        }
        String str2 = localVideoDetailFragment.f58391d0;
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
        memberGuideBannerView.setMemberInfo("local_video_detail", "video_detail/vip_banner", str2, str, true, bool, num, bool2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void E2(LocalVideoDetailFragment localVideoDetailFragment, View view) {
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            iPremiumApi.j(localVideoDetailFragment.f58405l, n.f63665a.b(), "video_detail/vip_banner", localVideoDetailFragment.f58404k);
        }
    }

    private final void E3() {
        DownloadBean downloadBean = this.f58411r;
        if (downloadBean != null && downloadBean.isVideo()) {
            DownloadBean downloadBean2 = this.f58411r;
            if (downloadBean2 == null || !downloadBean2.isMusic()) {
                t1 unused = k.d(o0.a(y0.a()), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoDetailFragment$setSubtitle$1(this, (Continuation<? super LocalVideoDetailFragment$setSubtitle$1>) null), 3, (Object) null);
            }
        }
    }

    private final void F2() {
        if (this.f58406m) {
            this.J = false;
            this.f58407n = false;
            g2().B();
            this.f58413t.postDelayed(new x(this), 5000);
        }
    }

    /* access modifiers changed from: private */
    public final void F3() {
        Map e11;
        Map e12;
        VideoSubtitleControl videoSubtitleControl = this.N;
        if (videoSubtitleControl != null) {
            c0 c0Var = this.f58390d;
            if (!(c0Var == null || (e12 = c0Var.e()) == null)) {
                e12.clear();
            }
            c0 c0Var2 = this.f58390d;
            if (c0Var2 != null && (e11 = c0Var2.e()) != null) {
                e11.putAll(videoSubtitleControl.G());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void G2(LocalVideoDetailFragment localVideoDetailFragment) {
        if (!localVideoDetailFragment.f58407n) {
            localVideoDetailFragment.c2();
        }
    }

    /* access modifiers changed from: private */
    public final void G3(LocalUiType localUiType) {
        ViewGroup.LayoutParams layoutParams;
        int i11;
        ImageView imageView;
        so.l lVar = (so.l) getMViewBinding();
        if (lVar == null || (imageView = lVar.f63427o) == null) {
            layoutParams = null;
        } else {
            layoutParams = imageView.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        if (localUiType == LocalUiType.LAND) {
            i11 = 0;
        } else {
            i11 = this.f58389c0;
        }
        bVar.topMargin = i11;
    }

    private final void H2(boolean z10) {
        boolean z11;
        com.transsion.player.orplayer.g gVar;
        ao.e currentMediaSource;
        c0 c0Var;
        DownloadBean downloadBean = this.f58411r;
        if (downloadBean != null) {
            z11 = downloadBean.isMusic();
        } else {
            z11 = false;
        }
        this.K = z11;
        if (z11 && (c0Var = this.f58390d) != null) {
            c0Var.E("music_play");
        }
        if (!this.K || !z10) {
            this.L = false;
            bo.d dVar = new bo.d(RenderType.SURFACE_VIEW, false, 1000, 0, 0, 0, 3, 0, 0, 0, this.O, false, false, false, false, false, (String) null, 129976, (DefaultConstructorMarker) null);
            com.transsion.player.orplayer.g gVar2 = this.f58386b;
            if (gVar2 != null) {
                gVar2.setPlayerConfig(dVar);
                return;
            }
            return;
        }
        com.transsion.player.orplayer.g gVar3 = this.f58386b;
        if (!(gVar3 == null || (currentMediaSource = gVar3.currentMediaSource()) == null)) {
            MusicFloatManager.a aVar = MusicFloatManager.f52649h;
            aVar.b().C(currentMediaSource.e());
            aVar.b().B(currentMediaSource.i());
        }
        this.L = true;
        com.transsion.player.orplayer.g gVar4 = this.f58386b;
        if (gVar4 != null && !gVar4.isPlaying() && (gVar = this.f58386b) != null) {
            gVar.play();
        }
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao H3() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* access modifiers changed from: private */
    public final void I2() {
        String str;
        HashMap g11;
        HashMap hashMap = new HashMap();
        hashMap.put("resource_id", this.f58398h);
        hashMap.put("subject_id", this.f58404k);
        hashMap.put("post_id", this.f58402j);
        hashMap.put("url", this.f58394f);
        DownloadBean downloadBean = this.f58411r;
        if (downloadBean != null) {
            str = downloadBean.getOps();
        } else {
            str = null;
        }
        hashMap.put("ops", str);
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            g11.putAll(hashMap);
        }
    }

    /* access modifiers changed from: private */
    public final void I3() {
        DownloadBean downloadBean;
        com.transsnet.downloader.util.i.f71911a.c("5");
        if (this.f58406m && (downloadBean = this.f58411r) != null) {
            DownloadUtil downloadUtil = DownloadUtil.f2283a;
            Intrinsics.e(downloadBean);
            downloadUtil.B(downloadBean);
            DownloadBean downloadBean2 = this.f58411r;
            Intrinsics.e(downloadBean2);
            A3(downloadBean2, true);
        }
    }

    private final void J2() {
        a.C0299a.f(lg.a.f27369a, this.f58384a, "---------initSeries", false, 4, (Object) null);
        j2().h(LayerFlag.SERIES_EVENT, new d(this));
    }

    private final void K2() {
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        VideoSubtitleControl videoSubtitleControl = new VideoSubtitleControl(requireActivity, "local_video_detail", com.transsion.baselib.helper.d.f52517a.d(), h2(), new y(this), new z(this), new b0(this), new c0(), new d0(), (Function1) null, new e0(this), 512, (DefaultConstructorMarker) null);
        j2().h(LayerFlag.SUBTITLE_CONTROL, videoSubtitleControl);
        this.N = videoSubtitleControl;
    }

    /* access modifiers changed from: private */
    public static final Unit L2(LocalVideoDetailFragment localVideoDetailFragment, boolean z10) {
        LayerFlag layerFlag;
        com.transsion.postdetail.layer.a j22 = localVideoDetailFragment.j2();
        if (z10) {
            layerFlag = LayerFlag.LOADING_BEGIN;
        } else {
            layerFlag = LayerFlag.LOADING_END;
        }
        j22.g(layerFlag, new Object[0]);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M2(LocalVideoDetailFragment localVideoDetailFragment, boolean z10, boolean z11) {
        if (z10) {
            localVideoDetailFragment.j2().h(LayerFlag.BOTTOM_CONTROL, Boolean.TRUE, Boolean.valueOf(z11));
        } else {
            localVideoDetailFragment.j2().h(LayerFlag.BOTTOM_CONTROL, Boolean.FALSE, Boolean.TRUE);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit N2(LocalVideoDetailFragment localVideoDetailFragment, String str, String str2, int i11) {
        Intrinsics.h(str, "lanName");
        Intrinsics.h(str2, "lan");
        c0 c0Var = localVideoDetailFragment.f58390d;
        if (c0Var != null) {
            c0Var.s(str, str2, i11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O2(DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "it");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit P2(List list) {
        Intrinsics.h(list, "it");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Q2(LocalVideoDetailFragment localVideoDetailFragment, String str, String str2) {
        c0 c0Var = localVideoDetailFragment.f58390d;
        if (c0Var == null) {
            return null;
        }
        c0Var.t(str, str2);
        return Unit.f74408a;
    }

    private final void R2(DownloadBean downloadBean) {
        boolean z10;
        if (downloadBean != null) {
            String str = this.f58392e;
            String str2 = "";
            if (str.length() == 0 && (str = downloadBean.getPath()) == null) {
                str = str2;
            }
            this.f58392e = str;
            String str3 = this.f58394f;
            if (str3.length() == 0) {
                str3 = downloadBean.getUrl();
            }
            this.f58394f = str3;
            String str4 = this.f58404k;
            if (str4.length() == 0 && (str4 = downloadBean.getSubjectId()) == null) {
                str4 = str2;
            }
            this.f58404k = str4;
            String str5 = this.f58400i;
            if (str5.length() == 0 && (str5 = downloadBean.getName()) == null) {
                str5 = str2;
            }
            this.f58400i = str5;
            String str6 = this.f58402j;
            if (str6.length() == 0) {
                String postId = downloadBean.getPostId();
                if (postId != null) {
                    str2 = postId;
                }
                str6 = str2;
            }
            this.f58402j = str6;
            if (downloadBean.getStatus() == 5 || !downloadBean.isInnerRes()) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f58409p = z10;
            this.f58410q = downloadBean.isSeries();
            this.f58419z = downloadBean.getVideoHeight();
            this.f58418y = downloadBean.getVideoWidth();
            boolean z11 = this.f58409p;
            this.f58406m = !z11;
            if (!z11 && this.f58396g.length() == 0 && !this.L) {
                this.f58396g = g2().h(downloadBean);
            }
        }
        Z2(this.f58392e);
        j2().h(LayerFlag.INIT_DATA, this.f58398h, this.f58404k, this.f58402j, Boolean.valueOf(this.f58406m), Boolean.valueOf(this.f58410q));
        j2().h(LayerFlag.LOCAL_UI_CHANGED, LocalUiType.MIDDLE);
        I2();
        this.G = false;
        VideoSubtitleControl videoSubtitleControl = this.N;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.i0(new e(this));
        }
    }

    private final void S2() {
        ConstraintLayout b11;
        so.l lVar = (so.l) getMViewBinding();
        if (lVar != null && (b11 = lVar.getRoot()) != null) {
            b11.post(new r(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void T2(LocalVideoDetailFragment localVideoDetailFragment) {
        String str;
        FragmentActivity activity = localVideoDetailFragment.getActivity();
        if (activity != null) {
            ox.b c11 = ox.b.f76203a.c();
            String str2 = localVideoDetailFragment.f58404k;
            DownloadBean downloadBean = localVideoDetailFragment.f58411r;
            if (downloadBean != null) {
                str = downloadBean.getOps();
            } else {
                str = null;
            }
            c11.e(activity, str2, (String) null, "local_video_detail", str);
        }
    }

    private final void U2() {
        String str;
        String str2;
        boolean z10;
        boolean z11;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        this.f58388c = new ORPlayerView(requireActivity, RenderType.SURFACE_VIEW);
        com.transsnet.downloader.util.i.f71911a.d("1");
        if (this.f58406m) {
            str = this.f58396g;
        } else {
            str = this.f58392e;
        }
        a0 a0Var = a0.f70040a;
        LocalFloatManager localFloatManager = LocalFloatManager.f59030b;
        DownloadBean downloadBean = this.f58411r;
        if (downloadBean == null || (str2 = downloadBean.getResourceId()) == null) {
            DownloadBean downloadBean2 = this.f58411r;
            if (downloadBean2 != null) {
                str2 = downloadBean2.getUrl();
            } else {
                str2 = ImagesContract.LOCAL;
            }
        }
        com.transsion.player.orplayer.g b11 = a0Var.b(localFloatManager.h(str2));
        String valueOf = String.valueOf(str.hashCode());
        l0 l0Var = l0.f2391a;
        com.transsion.player.orplayer.g f11 = l0Var.f(valueOf);
        if (f11 == null && b11 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.U = z10;
        a.C0299a aVar = lg.a.f27369a;
        aVar.c(this.f58384a, "initVideoPlayer, subjectId:" + this.f58404k + ", isNewPlayer:" + z10 + ", id:" + valueOf, true);
        if (b11 != null) {
            j2().h(LayerFlag.PLAYER_FOREGROUND, Boolean.FALSE);
            a.C0299a.f(aVar, this.f58384a, "initVideoPlayer, float player复用", false, 4, (Object) null);
            z11 = true;
        } else if (f11 != null) {
            j2().h(LayerFlag.PLAYER_FOREGROUND, Boolean.FALSE);
            a.C0299a.f(aVar, this.f58384a, "initVideoPlayer, music player复用", false, 4, (Object) null);
            z11 = true;
            b11 = f11;
        } else {
            b11 = l0Var.s();
            z11 = false;
        }
        this.f58386b = b11;
        SurfaceView surfaceView = null;
        b.C0836b.a(ox.b.f76203a.c(), false, 1, (Object) null);
        H2(z11);
        com.transsion.player.orplayer.g gVar = this.f58386b;
        if (gVar != null) {
            ORPlayerView oRPlayerView = this.f58388c;
            if (oRPlayerView != null) {
                surfaceView = oRPlayerView.getSurface();
            }
            gVar.setSurfaceView(surfaceView);
            gVar.setLooping(false);
            gVar.addPlayerListener(this.f58395f0);
            com.transsion.baselib.helper.d dVar = com.transsion.baselib.helper.d.f52517a;
            gVar.setSpeed(dVar.d());
            gVar.setScaleMode(dVar.c());
            c0 c0Var = this.f58390d;
            if (c0Var != null) {
                c0Var.I(gVar);
            }
        }
        j2().e(LayerFlag.SET_PLAYER, this.f58386b, this.f58388c);
        r2().b().j(this, new g(new w(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit V2(LocalVideoDetailFragment localVideoDetailFragment, Float f11) {
        com.transsion.player.orplayer.g gVar = localVideoDetailFragment.f58386b;
        if (gVar != null) {
            Intrinsics.e(f11);
            gVar.setSpeed(f11.floatValue());
        }
        localVideoDetailFragment.j2().h(LayerFlag.UPDATE_SPEED, f11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final IAudioApi W1() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public final void X1(boolean z10) {
        LocalUiType localUiType;
        String str;
        LocalUiType localUiType2 = this.f58403j0;
        boolean isResumed = isResumed();
        LocalUiType localUiType3 = this.Q;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("竖屏: ");
        sb2.append(z10);
        sb2.append("，curUiRation: ");
        sb2.append(localUiType2);
        sb2.append(", isResumed");
        sb2.append(isResumed);
        sb2.append(", ui:");
        sb2.append(localUiType3);
        c0 c0Var = this.f58390d;
        if (c0Var == null || !c0Var.d()) {
            if (z10) {
                t3();
            }
            if (z10) {
                localUiType = LocalUiType.MIDDLE;
            } else {
                localUiType = LocalUiType.LAND;
            }
            if (!isResumed() || this.f58403j0 == localUiType || localUiType == this.Q) {
                this.f58403j0 = localUiType;
                return;
            }
            this.f58403j0 = localUiType;
            hj.i iVar = hj.i.f61672a;
            if (localUiType == LocalUiType.LAND) {
                str = "land";
            } else {
                str = "port";
            }
            iVar.t("auto_screen", MapsKt.f(new Pair("orientation", str)));
            j2().h(LayerFlag.SCREEN_ORIENTATION_CHANGED, localUiType);
        }
    }

    /* access modifiers changed from: private */
    public final boolean X2() {
        return ox.e.f76209a.b().j();
    }

    /* access modifiers changed from: private */
    public static final com.transsion.postdetail.layer.a Y2() {
        return new com.transsion.postdetail.layer.a();
    }

    /* access modifiers changed from: private */
    public static final com.transsnet.downloader.manager.g Z1() {
        return p.f71502a.a(Utils.a());
    }

    private final void Z2(String str) {
        int i11;
        int i12 = this.f58419z;
        if (i12 <= 0 || (i11 = this.f58418y) <= 0) {
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoDetailFragment$localVideoPrepare$1(str, this, (Continuation<? super LocalVideoDetailFragment$localVideoPrepare$1>) null), 3, (Object) null);
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f58384a;
            a.C0299a.f(aVar, str2, "play path = " + str, false, 4, (Object) null);
            return;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        String str3 = this.f58384a;
        a.C0299a.v(aVar2, str3, "localVideoPrepare, videoWidth  = " + i11 + ",videoHeight = " + i12, false, 4, (Object) null);
        f3(this.f58418y, this.f58419z, str);
    }

    /* access modifiers changed from: private */
    public final void a2() {
        if (m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, this.f58384a, "---------has net， delay show toast", false, 4, (Object) null);
            getHandler().postDelayed(new h0(this), 10000);
            return;
        }
        a.C0299a.f(lg.a.f27369a, this.f58384a, "---------no net， show error", false, 4, (Object) null);
        j2().h(LayerFlag.NETWORK_CHANGE, Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static final void b2(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.j2().h(LayerFlag.SHOW_TOAST, Utils.a().getString(R$string.downloading_play_wait_msg));
    }

    /* access modifiers changed from: private */
    public static final void b3(LocalVideoDetailFragment localVideoDetailFragment) {
        a.C0299a.f(lg.a.f27369a, localVideoDetailFragment.f58384a, "---------no net， show error", false, 4, (Object) null);
        localVideoDetailFragment.j2().h(LayerFlag.NETWORK_CHANGE, Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public final void c2() {
        this.f58408o = false;
        this.f58407n = true;
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0Var.a();
        }
        com.transsnet.downloader.util.i.f71911a.b("2");
        n3(this.f58396g);
    }

    /* access modifiers changed from: private */
    public final void c3(DownloadBean downloadBean) {
        this.I = SystemClock.elapsedRealtime();
        if (!this.f58407n && downloadBean.getProgress() >= ((long) lj.b.f62524a.d())) {
            a.C0299a.f(lg.a.f27369a, this.f58384a, "1------ onDownloading, start video", false, 4, (Object) null);
            c2();
        } else if (downloadBean.getProgress() >= 10485760 && !this.f58408o && SystemClock.elapsedRealtime() - this.I > ((long) this.O)) {
            a.C0299a aVar = lg.a.f27369a;
            long progress = downloadBean.getProgress();
            boolean z10 = this.f58408o;
            long currentTimeMillis = System.currentTimeMillis() - this.I;
            aVar.x("long_video_play", "video error，reload~~ from onDownloading progress=" + progress + ",isPrepare=" + z10 + ",waitTime=" + currentTimeMillis, true);
            this.I = SystemClock.elapsedRealtime();
            s3(this, false, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final IAudioApi e2() {
        return (IAudioApi) this.P.getValue();
    }

    /* access modifiers changed from: private */
    public final void e3() {
        j2().g(LayerFlag.COMPLETION, new Object[0]);
    }

    private final Intent f2() {
        String str;
        Intent intent = new Intent();
        intent.putExtra("path", "/video/detail");
        intent.putExtra("id", this.f58404k);
        DownloadBean downloadBean = this.f58411r;
        String str2 = null;
        if (downloadBean != null) {
            str = downloadBean.getResourceId();
        } else {
            str = null;
        }
        intent.putExtra("extra_resource_id", str);
        DownloadBean downloadBean2 = this.f58411r;
        if (downloadBean2 != null) {
            str2 = downloadBean2.getPath();
        }
        intent.putExtra("extra_local_path", str2);
        return intent;
    }

    /* access modifiers changed from: private */
    public final void f3(int i11, int i12, String str) {
        long j11;
        j2().h(LayerFlag.ADD_SURFACE, Integer.valueOf(i11), Integer.valueOf(i12));
        if (this.f58406m) {
            com.transsion.player.orplayer.g gVar = this.f58386b;
            if (gVar != null && !gVar.isPlaying()) {
                j2().g(LayerFlag.LOADING_BEGIN, new Object[0]);
            }
            DownloadBean downloadBean = this.f58411r;
            if (downloadBean != null) {
                j11 = downloadBean.getProgress();
            } else {
                j11 = 0;
            }
            if (j11 < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED && !m.f34545a.e()) {
                j2().h(LayerFlag.NETWORK_CHANGE, Boolean.FALSE);
                return;
            }
            return;
        }
        this.f58408o = false;
        com.transsnet.downloader.util.i.f71911a.b("2");
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0Var.a();
        }
        n3(str);
    }

    /* access modifiers changed from: private */
    public final com.transsnet.downloader.manager.g g2() {
        return (com.transsnet.downloader.manager.g) this.E.getValue();
    }

    /* access modifiers changed from: private */
    public static final com.transsion.postdetail.util.o g3(LocalVideoDetailFragment localVideoDetailFragment) {
        FragmentActivity activity = localVideoDetailFragment.getActivity();
        if (activity != null) {
            return new com.transsion.postdetail.util.o(activity, new g0(localVideoDetailFragment));
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final Handler getHandler() {
        return (Handler) this.f58412s.getValue();
    }

    private final List h2() {
        String str;
        String str2;
        DownloadBean downloadBean = this.f58411r;
        String str3 = null;
        if (downloadBean != null) {
            str = downloadBean.getCurrentDubLanName();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return CollectionsKt.l();
        }
        String str4 = this.f58404k;
        DownloadBean downloadBean2 = this.f58411r;
        if (downloadBean2 != null) {
            str2 = downloadBean2.getCurrentDubLanName();
        } else {
            str2 = null;
        }
        DownloadBean downloadBean3 = this.f58411r;
        if (downloadBean3 != null) {
            str3 = downloadBean3.getCurrentDubLanCode();
        }
        DubsInfo dubsInfo = new DubsInfo(str4, str2, str3, false, 8, (DefaultConstructorMarker) null);
        dubsInfo.setSelected(true);
        return CollectionsKt.e(dubsInfo);
    }

    /* access modifiers changed from: private */
    public static final Unit h3(LocalVideoDetailFragment localVideoDetailFragment, int i11) {
        if (i11 == 1 || i11 == 3) {
            localVideoDetailFragment.j2().h(LayerFlag.UPDATE_ROTATION, Integer.valueOf(i11));
        }
        return Unit.f74408a;
    }

    private final Intent i2(String str) {
        String str2;
        String str3;
        String str4;
        boolean z10 = false;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        DownloadBean downloadBean = this.f58411r;
        if (downloadBean != null) {
            z10 = downloadBean.isCompleted();
        }
        StringBuilder sb2 = new StringBuilder("oneroom://com.community.oneroom?type=");
        sb2.append("/video/detail");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_resource_id");
        sb2.append(UrlUtils.EQUAL_MARK);
        DownloadBean downloadBean2 = this.f58411r;
        if (downloadBean2 != null) {
            str2 = downloadBean2.getResourceId();
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_local_path");
        sb2.append(UrlUtils.EQUAL_MARK);
        DownloadBean downloadBean3 = this.f58411r;
        if (downloadBean3 != null) {
            str3 = downloadBean3.getPath();
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_url");
        sb2.append(UrlUtils.EQUAL_MARK);
        DownloadBean downloadBean4 = this.f58411r;
        if (downloadBean4 != null) {
            str4 = downloadBean4.getUrl();
        } else {
            str4 = null;
        }
        sb2.append(str4);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_page_from");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(str);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("channel=media_notification&");
        sb2.append("extra_completed");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(z10);
        if (iPushProvider == null) {
            return null;
        }
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Intent a12 = iPushProvider.a(a11);
        if (a12 == null) {
            return null;
        }
        a12.addFlags(603979776);
        a12.setData(Uri.parse(sb2.toString()));
        return a12;
    }

    private final void initAd() {
        String str;
        AppCompatImageView appCompatImageView;
        LocalVideoAdHelper localVideoAdHelper = this.S;
        so.l lVar = (so.l) getMViewBinding();
        DownloadBean downloadBean = this.f58411r;
        if (downloadBean != null) {
            str = downloadBean.getGenre();
        } else {
            str = null;
        }
        localVideoAdHelper.n2(lVar, str, new s(this));
        so.l lVar2 = (so.l) getMViewBinding();
        if (lVar2 != null && (appCompatImageView = lVar2.f63426n) != null) {
            appCompatImageView.setOnClickListener(new t(this));
        }
    }

    private final void initAudioListener() {
        IAudioApi e22 = e2();
        if (e22 != null) {
            e22.addPlayerListener(this);
        }
        IAudioApi e23 = e2();
        if (e23 != null) {
            e23.pause();
        }
    }

    private final void initView() {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        b0 b0Var;
        z zVar;
        d0 d0Var;
        ConstraintLayout b11;
        so.l lVar = (so.l) getMViewBinding();
        if (!(lVar == null || (b11 = lVar.getRoot()) == null)) {
            b11.setKeepScreenOn(true);
        }
        so.l lVar2 = (so.l) getMViewBinding();
        ConstraintLayout constraintLayout3 = null;
        if (lVar2 == null || (d0Var = lVar2.f63425m) == null) {
            constraintLayout = null;
        } else {
            constraintLayout = d0Var.f63311i;
        }
        if (constraintLayout != null) {
            j2().h(LayerFlag.INIT_VIEW_TYPE, constraintLayout, LocalUiType.PORTRAIT);
        }
        so.l lVar3 = (so.l) getMViewBinding();
        if (lVar3 == null || (zVar = lVar3.f63423k) == null) {
            constraintLayout2 = null;
        } else {
            constraintLayout2 = zVar.f63636l;
        }
        if (constraintLayout2 != null) {
            j2().h(LayerFlag.INIT_VIEW_TYPE, constraintLayout2, LocalUiType.LAND);
        }
        so.l lVar4 = (so.l) getMViewBinding();
        if (!(lVar4 == null || (b0Var = lVar4.f63424l) == null)) {
            constraintLayout3 = b0Var.f63281s;
        }
        if (constraintLayout3 != null) {
            j2().h(LayerFlag.INIT_VIEW_TYPE, constraintLayout3, LocalUiType.MIDDLE);
        }
        G3(LocalUiType.PORTRAIT);
        y2();
        Context context = getContext();
        if (context != null && !com.transsion.baseui.util.b.a(context)) {
            q2().h();
        }
    }

    /* access modifiers changed from: private */
    public final com.transsion.postdetail.layer.a j2() {
        return (com.transsion.postdetail.layer.a) this.f58414u.getValue();
    }

    /* access modifiers changed from: private */
    public static final long j3() {
        String str;
        Long x10;
        ConfigBean c11 = sm.f.f2508c.a().c("sb_lv_play_timeout_dp", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0 || (x10 = StringsKt.x(str)) == null) {
            return 12000;
        }
        return x10.longValue();
    }

    private final MediaItem k2() {
        String str;
        String str2;
        DownloadBean downloadBean = this.f58411r;
        String str3 = null;
        if (downloadBean != null) {
            str = downloadBean.getTotalTitleName();
        } else {
            str = null;
        }
        String str4 = this.f58404k;
        DownloadBean downloadBean2 = this.f58411r;
        if (downloadBean2 != null) {
            str2 = downloadBean2.getCover();
        } else {
            str2 = null;
        }
        String t11 = MusicFloatManager.f52649h.b().t(this.f58404k);
        PendingIntent l22 = l2();
        Intent f22 = f2();
        DownloadBean downloadBean3 = this.f58411r;
        boolean z10 = false;
        if (downloadBean3 != null && downloadBean3.getType() == 6) {
            z10 = true;
        }
        boolean z11 = z10;
        DownloadBean downloadBean4 = this.f58411r;
        if (downloadBean4 != null) {
            str3 = downloadBean4.getOps();
        }
        return new MediaItem(str, "", str2, (Long) null, (Long) null, (String) null, l22, f22, str4, t11, Boolean.valueOf(z11), "local_detail", (Boolean) null, str3, 4152, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void k3(LocalVideoDetailFragment localVideoDetailFragment) {
        String str = localVideoDetailFragment.Y;
        if (str != null) {
            com.transsion.player.orplayer.g gVar = localVideoDetailFragment.f58386b;
            if (gVar != null) {
                gVar.reset();
            }
            com.transsion.player.orplayer.g gVar2 = localVideoDetailFragment.f58386b;
            if (gVar2 != null) {
                gVar2.stop();
            }
            c0 c0Var = localVideoDetailFragment.f58390d;
            if (c0Var != null) {
                c0Var.M(true);
            }
            String valueOf = String.valueOf(str.hashCode());
            a.C0299a aVar = lg.a.f27369a;
            aVar.c("long_video_play", "playerTimeout,change 2 software decoder, id:" + valueOf + ", path = " + str, true);
            com.transsion.player.orplayer.g gVar3 = localVideoDetailFragment.f58386b;
            if (gVar3 != null) {
                gVar3.enableHardwareDecoder(false);
            }
            com.transsion.player.orplayer.g gVar4 = localVideoDetailFragment.f58386b;
            if (gVar4 != null) {
                ao.e eVar = new ao.e(valueOf, str, 0, (PlayMimeType) null, localVideoDetailFragment.k2(), 12, (DefaultConstructorMarker) null);
                MusicFloatManager.a aVar2 = MusicFloatManager.f52649h;
                aVar2.b().C(eVar.e());
                aVar2.b().B(eVar.i());
                gVar4.setDataSource(eVar);
            }
            com.transsion.player.orplayer.g gVar5 = localVideoDetailFragment.f58386b;
            if (gVar5 != null) {
                gVar5.prepare();
            }
        }
    }

    private final PendingIntent l2() {
        return PendingIntent.getActivity(Utils.a(), 0, i2("media_notification"), n2());
    }

    /* access modifiers changed from: private */
    public static final long l3() {
        String str;
        Long x10;
        ConfigBean c11 = sm.f.f2508c.a().c("sb_lv_play_timeout", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0 || (x10 = StringsKt.x(str)) == null) {
            return 8000;
        }
        return x10.longValue();
    }

    private final com.transsion.postdetail.util.o m2() {
        return (com.transsion.postdetail.util.o) this.f58393e0.getValue();
    }

    private final void m3(long j11) {
        if (!this.L && this.U) {
            com.transsion.player.orplayer.g gVar = this.f58386b;
            if (gVar != null) {
                gVar.seekTo(j11);
            }
            com.transsion.player.orplayer.g gVar2 = this.f58386b;
            if (gVar2 != null) {
                gVar2.play();
            }
            if (this.f58416w <= 0.0f && j11 >= 1000 && !this.J) {
                com.transsion.postdetail.layer.a j22 = j2();
                LayerFlag layerFlag = LayerFlag.SHOW_TOAST;
                String string = Utils.a().getString(R$string.last_played_time);
                String d11 = com.transsion.postdetail.util.n.d(j11);
                j22.h(layerFlag, string + " " + d11);
            }
            if (this.f58406m && !this.J) {
                com.transsion.postdetail.layer.a j23 = j2();
                LayerFlag layerFlag2 = LayerFlag.SHOW_TOAST;
                String string2 = Utils.a().getString(R$string.analysing_from);
                String[] stringArray = Utils.a().getResources().getStringArray(R$array.analysing_array);
                Intrinsics.g(stringArray, "getStringArray(...)");
                Object y02 = ArraysKt.y0(stringArray, Random.Default);
                j23.h(layerFlag2, string2 + " [" + y02 + "]");
            }
        }
    }

    private final int n2() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    private final void n3(String str) {
        String str2;
        String str3;
        String str4;
        long j11;
        VideoSubtitleControl videoSubtitleControl;
        a.C0299a aVar = lg.a.f27369a;
        boolean z10 = this.L;
        DownloadBean downloadBean = this.f58411r;
        String str5 = null;
        if (downloadBean != null) {
            str2 = downloadBean.getSubjectId();
        } else {
            str2 = null;
        }
        DownloadBean downloadBean2 = this.f58411r;
        if (downloadBean2 != null) {
            str3 = downloadBean2.getTotalTitleName();
        } else {
            str3 = null;
        }
        DownloadBean downloadBean3 = this.f58411r;
        if (downloadBean3 != null) {
            str4 = downloadBean3.getResourceId();
        } else {
            str4 = null;
        }
        DownloadBean downloadBean4 = this.f58411r;
        if (downloadBean4 != null) {
            str5 = downloadBean4.getCreateAtFormat();
        }
        aVar.c("long_video_play", "playerSetDataSource, isBgPlaying = " + z10 + ", subjectId = " + str2 + ", name:" + str3 + "resourceId = " + str4 + ", downloadTime:" + str5 + "， orPlayer:" + this.f58386b + ", path = " + str, true);
        if (!this.U && (videoSubtitleControl = this.N) != null) {
            videoSubtitleControl.d0(true);
        }
        if (this.L || !this.U) {
            this.U = true;
            return;
        }
        com.transsion.player.orplayer.g gVar = this.f58386b;
        if (gVar != null) {
            gVar.clearScreen();
        }
        DownloadBean downloadBean5 = this.f58411r;
        if (downloadBean5 != null) {
            downloadBean5.setPlayingUrl(str);
        }
        com.transsion.player.orplayer.g gVar2 = this.f58386b;
        if (gVar2 != null) {
            ao.e eVar = new ao.e(String.valueOf(str.hashCode()), str, 0, (PlayMimeType) null, k2(), 12, (DefaultConstructorMarker) null);
            MusicFloatManager.a aVar2 = MusicFloatManager.f52649h;
            aVar2.b().C(eVar.e());
            aVar2.b().B(eVar.i());
            gVar2.setDataSource(eVar);
        }
        com.transsion.player.orplayer.g gVar3 = this.f58386b;
        if (gVar3 != null) {
            gVar3.prepare();
        }
        u3();
        this.Y = str;
        Handler handler = this.f58383X;
        Runnable runnable = this.f58397g0;
        if (this.f58406m) {
            j11 = p2();
        } else {
            j11 = o2();
        }
        handler.postDelayed(runnable, j11);
    }

    private final long o2() {
        return ((Number) this.Z.getValue()).longValue();
    }

    /* access modifiers changed from: private */
    public final void o3(DownloadBean downloadBean) {
        long j11;
        Long l11;
        String str;
        long j12;
        com.transsion.player.orplayer.g gVar = this.f58386b;
        if (gVar != null) {
            j11 = gVar.getDuration();
        } else {
            j11 = 0;
        }
        this.f58417x = j11;
        this.S.D1(j11);
        a.C0299a aVar = lg.a.f27369a;
        Integer num = null;
        if (downloadBean != null) {
            l11 = Long.valueOf(downloadBean.getReadProgress());
        } else {
            l11 = null;
        }
        long j13 = this.f58417x;
        float f11 = this.f58416w;
        if (downloadBean != null) {
            str = downloadBean.getResourceId();
        } else {
            str = null;
        }
        if (downloadBean != null) {
            num = Integer.valueOf(downloadBean.getEpse());
        }
        aVar.c("long_video_play", "onPrepare history progress " + l11 + "， duration = " + j13 + ", unplaySeekProgress = " + f11 + ", id =" + str + ", epse = " + num, true);
        Ref.LongRef longRef = new Ref.LongRef();
        if (downloadBean != null) {
            j12 = downloadBean.getReadProgress();
        } else {
            j12 = 0;
        }
        longRef.element = j12;
        if (Math.abs(j12 - this.f58417x) < 100) {
            longRef.element = 0;
        }
        float f12 = this.f58416w;
        if (f12 > 0.0f) {
            longRef.element = (long) (f12 * ((float) this.f58417x));
        }
        if (this.C.isEmpty()) {
            m3(longRef.element);
            return;
        }
        ORPlayerView oRPlayerView = this.f58388c;
        if (oRPlayerView != null) {
            oRPlayerView.postDelayed(new i0(this, longRef), 200);
        }
    }

    private final long p2() {
        return ((Number) this.f58385a0.getValue()).longValue();
    }

    /* access modifiers changed from: private */
    public static final void p3(LocalVideoDetailFragment localVideoDetailFragment, Ref.LongRef longRef) {
        localVideoDetailFragment.m3(longRef.element);
    }

    private final ScreenRotationHelper q2() {
        return (ScreenRotationHelper) this.F.getValue();
    }

    private final o r2() {
        return (o) this.W.getValue();
    }

    private final VideoDetailPlayDao s2() {
        return (VideoDetailPlayDao) this.D.getValue();
    }

    public static /* synthetic */ void s3(LocalVideoDetailFragment localVideoDetailFragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        localVideoDetailFragment.r3(z10);
    }

    private final void t3() {
        if (isAdded() && !isDetached() && !isRemoving()) {
            List<Fragment> y02 = getParentFragmentManager().y0();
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
    }

    /* access modifiers changed from: private */
    public static final Handler u2() {
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        return new Handler(myLooper);
    }

    /* access modifiers changed from: private */
    public final void u3() {
        this.Y = null;
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0Var.M(false);
        }
        this.f58383X.removeCallbacks(this.f58397g0);
    }

    /* access modifiers changed from: private */
    public final void v2() {
        VideoSubtitleControl videoSubtitleControl;
        if (isAdded() && !isDetached() && !isRemoving() && !this.K) {
            a.C0299a.r(lg.a.f27369a, "ORSubtitle", new String[]{"没字幕准备提示用户"}, false, 4, (Object) null);
            if (com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("no_subtitle_tip_again", true) && (videoSubtitleControl = this.N) != null) {
                VideoSubtitleControl.m0(videoSubtitleControl, true, false, 2, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void v3(DownloadBean downloadBean, long j11, boolean z10) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoDetailFragment$save$1(z10, this, j11, downloadBean, (Continuation<? super LocalVideoDetailFragment$save$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit w2(LocalVideoDetailFragment localVideoDetailFragment, boolean z10) {
        com.transsion.player.orplayer.g gVar;
        com.transsion.player.orplayer.g gVar2;
        localVideoDetailFragment.f58387b0 = z10;
        if (z10 && (gVar = localVideoDetailFragment.f58386b) != null && gVar.isPlaying() && (gVar2 = localVideoDetailFragment.f58386b) != null) {
            gVar2.pause();
        }
        return Unit.f74408a;
    }

    static /* synthetic */ void w3(LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean, long j11, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        localVideoDetailFragment.v3(downloadBean, j11, z10);
    }

    /* access modifiers changed from: private */
    public static final void x2(LocalVideoDetailFragment localVideoDetailFragment, View view) {
        LocalUiType localUiType = localVideoDetailFragment.Q;
        LocalUiType localUiType2 = LocalUiType.LAND;
        if (localUiType == localUiType2) {
            localUiType2 = LocalUiType.MIDDLE;
        }
        localVideoDetailFragment.j2().h(LayerFlag.SCREEN_ORIENTATION_CHANGED, localUiType2);
    }

    /* access modifiers changed from: private */
    public final Object x3(DownloadBean downloadBean, Continuation continuation) {
        String str;
        String str2;
        String str3;
        Long l11;
        long j11;
        String str4;
        String subjectId = downloadBean.getSubjectId();
        if (subjectId == null) {
            str = "";
        } else {
            str = subjectId;
        }
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            str2 = "";
        } else {
            str2 = resourceId;
        }
        int ep2 = downloadBean.getEp();
        int se2 = downloadBean.getSe();
        long readProgress = downloadBean.getReadProgress();
        Long duration = downloadBean.getDuration();
        String subjectName = downloadBean.getSubjectName();
        if (subjectName == null) {
            subjectName = downloadBean.getFileName();
        }
        String str5 = subjectName;
        String url = downloadBean.getUrl();
        long lastPlayTimeStamp = downloadBean.getLastPlayTimeStamp();
        String cover = downloadBean.getCover();
        String thumbnail = downloadBean.getThumbnail();
        String averageHueLight = downloadBean.getAverageHueLight();
        Integer subjectDurationSeconds = downloadBean.getSubjectDurationSeconds();
        if (subjectDurationSeconds != null) {
            str3 = "";
            l11 = Boxing.e((long) subjectDurationSeconds.intValue());
        } else {
            str3 = "";
            l11 = null;
        }
        Long l12 = l11;
        int subjectType = downloadBean.getSubjectType();
        String value = PlayMode.DOWNLOAD.getValue();
        String url2 = downloadBean.getUrl();
        String path = downloadBean.getPath();
        Long size = downloadBean.getSize();
        if (size != null) {
            j11 = size.longValue();
        } else {
            j11 = 0;
        }
        long j12 = j11;
        String ops = downloadBean.getOps();
        if (ops == null) {
            str4 = str3;
        } else {
            str4 = ops;
        }
        Object p11 = s2().p(new VideoDetailPlayBean(str, str2, ep2, se2, readProgress, str5, cover, thumbnail, url, lastPlayTimeStamp, (String) null, duration, l12, averageHueLight, Boxing.d(subjectType), false, value, url2, path, j12, (ArrayList) null, (Long) null, (Long) null, false, false, false, str4, 66061312, (DefaultConstructorMarker) null), continuation);
        if (p11 == IntrinsicsKt.f()) {
            return p11;
        }
        return Unit.f74408a;
    }

    private final void y2() {
        com.transsion.baselib.report.l.f1671a.g(this);
    }

    /* access modifiers changed from: private */
    public static final ScreenRotationHelper y3(LocalVideoDetailFragment localVideoDetailFragment) {
        Context requireContext = localVideoDetailFragment.requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        return new ScreenRotationHelper(requireContext, new LocalVideoDetailFragment$screenHelper$2$1(localVideoDetailFragment), new LocalVideoDetailFragment$screenHelper$2$2(localVideoDetailFragment));
    }

    private final void z2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("extra_local_path");
            String str = "";
            if (string == null) {
                string = str;
            }
            this.f58392e = string;
            String string2 = arguments.getString("extra_url");
            if (string2 == null) {
                string2 = str;
            }
            this.f58394f = string2;
            String string3 = arguments.getString("extra_proxy_url");
            if (string3 == null) {
                string3 = str;
            }
            this.f58396g = string3;
            String string4 = arguments.getString("extra_resource_id");
            if (string4 == null) {
                string4 = str;
            }
            this.f58398h = string4;
            String string5 = arguments.getString("extra_subject_id");
            if (string5 == null) {
                string5 = str;
            }
            this.f58404k = string5;
            String string6 = arguments.getString("extra_name");
            if (string6 == null) {
                string6 = str;
            }
            this.f58400i = string6;
            String string7 = arguments.getString("extra_post_id");
            if (string7 == null) {
                string7 = str;
            }
            this.f58402j = string7;
            this.f58409p = arguments.getBoolean("extra_completed");
            this.f58410q = arguments.getBoolean("extra_is_series");
            String string8 = arguments.getString("extra_page_from");
            if (string8 != null) {
                str = string8;
            }
            this.f58405l = str;
            this.f58419z = arguments.getInt("extra_height");
            this.f58418y = arguments.getInt("extra_width");
            this.A = arguments.getInt("extra_parent_position", -1);
            this.B = arguments.getInt("extra_position", -1);
            this.f58406m = !this.f58409p;
        }
    }

    public final void C3(LocalUiType localUiType) {
        this.Q = localUiType;
    }

    public final void D3(boolean z10) {
        this.R = z10;
    }

    public final boolean W2() {
        return this.f58387b0;
    }

    public final void Y1(String str, String str2) {
        j2().h(LayerFlag.SERIES_PLAY, str, str2);
    }

    public final void a3(boolean z10) {
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0Var.F(z10);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final void d2() {
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0Var.q();
        }
    }

    public final void d3() {
        this.S.m2();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void i3() {
        com.transsion.player.orplayer.g gVar;
        com.transsion.player.orplayer.g gVar2 = this.f58386b;
        if (gVar2 != null && !gVar2.isPlaying() && !this.f58387b0 && (gVar = this.f58386b) != null) {
            gVar.play();
        }
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initViewData() {
        HashMap g11;
        MusicFloatManager.f52649h.b().u();
        initView();
        A2();
        if (this.f58405l.length() == 0) {
            this.f58405l = hj.i.f61672a.i();
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.put(WebConstants.PAGE_FROM, this.f58405l);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("local_video_detail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    public void onAttach(Context context) {
        Intrinsics.h(context, "context");
        super.onAttach(context);
        j2().d(new g1(this));
        j2().d(new u0(this));
        j2().d(new LocalVideoMiddleLayer(this));
        j2().e(LayerFlag.SET_MANAGER, j2());
        requireActivity().getOnBackPressedDispatcher().i(this, new f(this));
    }

    public void onBackgroundStatusChange(boolean z10) {
        c0 c0Var;
        if (z10 && (c0Var = this.f58390d) != null) {
            c0Var.b(true);
        }
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(ao.e eVar) {
        f.a.e(this, eVar);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f58384a;
        int i11 = configuration.orientation;
        a.C0299a.f(aVar, str, "onConfigurationChanged " + i11, false, 4, (Object) null);
        int i12 = configuration.orientation;
        if (i12 == 2) {
            IAudioApi e22 = e2();
            if (e22 != null) {
                e22.pause();
            }
        } else if (i12 == 1) {
            IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
            if (iFloatingApi != null) {
                iFloatingApi.show();
            }
        }
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        com.transsion.player.orplayer.g gVar;
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        DownloadBean downloadBean = this.f58411r;
        if (downloadBean != null) {
            a.C0299a aVar = lg.a.f27369a;
            String a11 = com.transsion.baselib.report.a.f52567a.a();
            String totalTitleName = downloadBean.getTotalTitleName();
            String subtitleResId = downloadBean.getSubtitleResId();
            aVar.c(a11, "网络连接成功开始检测字幕,name:" + totalTitleName + ", subtitleResId:" + subtitleResId, true);
            h.b.a(h.f2110a.b(), downloadBean, (Function1) null, 2, (Object) null);
        }
        if (this.f58406m && isResumed()) {
            DownloadBean downloadBean2 = this.f58411r;
            if (downloadBean2 != null) {
                g2().k(downloadBean2);
            }
            a.C0299a.v(lg.a.f27369a, this.f58384a, "onNetworkConnected", false, 4, (Object) null);
            com.transsion.player.orplayer.g gVar2 = this.f58386b;
            if ((gVar2 != null && !gVar2.isPlaying()) || ((gVar = this.f58386b) != null && gVar.isLoading())) {
                j2().g(LayerFlag.LOADING_BEGIN, new Object[0]);
                a2();
                if (this.T != null || this.f58387b0) {
                    r3(false);
                } else {
                    com.transsion.player.orplayer.g gVar3 = this.f58386b;
                    if (gVar3 != null) {
                        gVar3.play();
                    }
                }
            }
            j2().h(LayerFlag.NETWORK_CHANGE, Boolean.TRUE);
            if (this.H) {
                j2().h(LayerFlag.PLAYER_TIMEOUT_TIPS, new Object[0]);
            }
        }
    }

    public void onDestroy() {
        ConstraintLayout b11;
        super.onDestroy();
        a.C0299a.f(lg.a.f27369a, this.f58384a, "onDestroy", false, 4, (Object) null);
        DownloadBean downloadBean = this.f58411r;
        if (downloadBean != null) {
            downloadBean.setQuitDPRestart(true);
            downloadBean.setDownloadingPlay(false);
        }
        com.transsion.baselib.report.l.f1671a.u(this);
        if (this.f58406m) {
            g2().d();
        }
        F3();
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0.c(c0Var, false, 1, (Object) null);
        }
        so.l lVar = (so.l) getMViewBinding();
        if (!(lVar == null || (b11 = lVar.getRoot()) == null)) {
            b11.setKeepScreenOn(false);
        }
        VideoSubtitleControl videoSubtitleControl = this.N;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.N();
        }
        j2().h(LayerFlag.FRAGMENT_DESTROY, new Object[0]);
        IAudioApi e22 = e2();
        if (e22 != null) {
            e22.removePlayerListener(this);
        }
        g2().o();
        g2().x(this.f58399h0);
        this.S.l2();
        com.transsion.player.orplayer.g gVar = this.f58386b;
        if (gVar != null) {
            gVar.removePlayerListener(this.f58395f0);
        }
        this.f58383X.removeCallbacks(this.f58397g0);
        Context context = getContext();
        if (context != null && !com.transsion.baseui.util.b.a(context)) {
            q2().l();
        }
        setMViewBinding(null);
    }

    public void onDisconnected() {
        Boolean bool;
        if (this.f58406m) {
            a.C0299a aVar = lg.a.f27369a;
            com.transsion.player.orplayer.g gVar = this.f58386b;
            if (gVar != null) {
                bool = Boolean.valueOf(gVar.isLoading());
            } else {
                bool = null;
            }
            boolean z10 = this.f58408o;
            boolean z11 = this.f58407n;
            aVar.c("long_video_play", "onNetworkDisconnected  isLoading= " + bool + ", isPrepare = " + z10 + ", isDownloadingPlayStart =" + z11, true);
            com.transsion.player.orplayer.g gVar2 = this.f58386b;
            if ((gVar2 != null && gVar2.isLoading()) || !this.f58407n || !this.f58408o) {
                j2().h(LayerFlag.NETWORK_CHANGE, Boolean.FALSE);
            }
        }
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onHomeClick() {
        super.onHomeClick();
        lg.a.f27369a.c("VideoFloat", "local onHomeClick", true);
        j2().h(LayerFlag.SHOW_FLOAT_2_WINDOW, FloatActionType.HOME);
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
        f.a.p(this, str);
    }

    public void onPause() {
        super.onPause();
        if (!this.K) {
            j2().h(LayerFlag.FRAGMENT_PAUSE, new Object[0]);
            com.transsion.postdetail.util.o m22 = m2();
            if (m22 != null) {
                m22.disable();
            }
            this.S.t2();
        }
    }

    public void onPictureInPictureModeChanged(boolean z10) {
        super.onPictureInPictureModeChanged(z10);
        j2().h(LayerFlag.INTO_PIP, Boolean.valueOf(z10));
        ox.e.f76209a.b().onPipModeChanged(z10);
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0Var.D(z10);
        }
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        f.a.q(this, playError, eVar);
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

    public void onRecentClick() {
        super.onRecentClick();
        lg.a.f27369a.c("VideoFloat", "local onRecentClick", true);
        j2().h(LayerFlag.SHOW_FLOAT_2_WINDOW, FloatActionType.HOME);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onResume() {
        super.onResume();
        if (!this.K) {
            j2().h(LayerFlag.FRAGMENT_RESUME, new Object[0]);
            com.transsion.postdetail.util.o m22 = m2();
            if (m22 != null) {
                m22.enable();
            }
            this.S.u2();
        }
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onStop() {
        w3(this, this.f58411r, this.f58415v, false, 4, (Object) null);
        if (!this.K) {
            j2().h(LayerFlag.FRAGMENT_STOP, new Object[0]);
        }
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
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(ao.e eVar) {
        f.a.I(this, eVar);
    }

    public final void q3() {
        if (!this.K) {
            j2().h(LayerFlag.RELEASE_PLAYER, new Object[0]);
        }
        u3();
    }

    public final void r3(boolean z10) {
        String str;
        if (!this.L && this.U) {
            if (z10) {
                this.M.set(0);
            }
            if (this.M.get() <= 2) {
                this.T = null;
                this.M.getAndAdd(1);
                lg.a.f27369a.x("long_video_play", "video error，reload~~", true);
                com.transsion.player.orplayer.g gVar = this.f58386b;
                if (gVar != null) {
                    gVar.stop();
                }
                com.transsion.player.orplayer.g gVar2 = this.f58386b;
                if (gVar2 != null) {
                    gVar2.reset();
                }
                this.f58408o = false;
                this.J = true;
                j2().g(LayerFlag.LOADING_BEGIN, new Object[0]);
                if (!this.f58406m) {
                    str = this.f58392e;
                } else {
                    str = this.f58396g;
                }
                n3(str);
            }
        }
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    /* renamed from: t2 */
    public so.l getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        so.l c11 = so.l.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void z3(long j11, float f11) {
        c0 c0Var = this.f58390d;
        if (c0Var != null) {
            c0Var.q();
        }
        if (!this.f58408o) {
            this.f58416w = f11;
        }
        this.f58415v = j11;
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
