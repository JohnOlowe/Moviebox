package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.activity.u;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.viewpager2.widget.ViewPager2;
import cn.h;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.MemberGuideBannerView;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.bean.GameInfoType;
import com.transsion.commercializationapi.IGameResApi;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.publish.api.IPublishApi;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.viewmodel.k0;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import fo.a;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import kotlinx.coroutines.y0;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import org.mvel2.ast.ASTNode;
import ox.e;
import ti.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Ü\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u0019\u0010'\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0019H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\u0005J\u0017\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0011\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\u0005J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010\u0005J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\u000bJ\u0019\u0010A\u001a\u00020\u00062\b\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\bH\u0002¢\u0006\u0004\bD\u0010\u000bJ1\u0010J\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00192\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020F2\b\b\u0002\u0010I\u001a\u00020\u0019H\u0002¢\u0006\u0004\bJ\u0010KJ\u0019\u0010N\u001a\u00020\u00062\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010\u0005J\u0017\u0010S\u001a\u00020\u00022\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020FH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0019H\u0016¢\u0006\u0004\bW\u0010\u001bJ\u000f\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\bX\u0010\u0005J\u000f\u0010Y\u001a\u00020\u0006H\u0016¢\u0006\u0004\bY\u0010\u0005J\u000f\u0010Z\u001a\u00020\u0006H\u0016¢\u0006\u0004\bZ\u0010\u0005J\u000f\u0010[\u001a\u00020\u0006H\u0016¢\u0006\u0004\b[\u0010\u0005J\u000f\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0006H\u0016¢\u0006\u0004\b_\u0010\u0005J\u0011\u0010a\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0006H\u0016¢\u0006\u0004\bc\u0010\u0005J\u000f\u0010d\u001a\u00020\u0006H\u0016¢\u0006\u0004\bd\u0010\u0005J\u000f\u0010e\u001a\u00020\u0006H\u0016¢\u0006\u0004\be\u0010\u0005J\u000f\u0010f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bf\u0010\u0005J\r\u0010g\u001a\u00020\u0006¢\u0006\u0004\bg\u0010\u0005J\u000f\u0010h\u001a\u00020\u0006H\u0016¢\u0006\u0004\bh\u0010\u0005J\u0017\u0010j\u001a\u00020\u00062\u0006\u0010i\u001a\u00020\u0019H\u0016¢\u0006\u0004\bj\u0010/J\u000f\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bk\u0010\u0005J\u000f\u0010l\u001a\u00020\u0006H\u0016¢\u0006\u0004\bl\u0010\u0005J\u001f\u0010o\u001a\u00020\u00062\u000e\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010mH\u0016¢\u0006\u0004\bo\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010{\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u001d\u0010\u0001\u001a\u00020|8BX\u0002¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u0010\u0001R \u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010~\u001a\u0006\b\u0001\u0010\u0001R\"\u0010\u0001\u001a\u0005\u0018\u00010\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010~\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R(\u0010£\u0001\u001a\u00020%8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0005\b¢\u0001\u0010(R\u0019\u0010¥\u0001\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u0001R\u0019\u0010§\u0001\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0001R\u001c\u0010­\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0019\u0010¯\u0001\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b®\u0001\u0010\u0001R\u001b\u0010²\u0001\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010´\u0001\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\"\u0010½\u0001\u001a\u0005\u0018\u00010¹\u00018BX\u0002¢\u0006\u000f\n\u0005\bº\u0001\u0010~\u001a\u0006\b»\u0001\u0010¼\u0001R\u0019\u0010À\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010Ã\u0001\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R!\u0010Æ\u0001\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010È\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010¿\u0001R\u0019\u0010Ê\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010¿\u0001R\u0019\u0010Ì\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bË\u0001\u0010¿\u0001R\u0019\u0010Î\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010¿\u0001R\u0019\u0010Ð\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010¿\u0001R\u0019\u0010Ò\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010¿\u0001R\u0019\u0010Ô\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010¿\u0001R\u0019\u0010Õ\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010¿\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010×\u0001R\u0018\u0010H\u001a\u00020F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010\u0001R\u0019\u0010Û\u0001\u001a\u00020F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010\u0001¨\u0006Ý\u0001"}, d2 = {"Lcom/transsion/moviedetail/fragment/MovieDetailFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lcn/h;", "Lyn/a;", "<init>", "()V", "", "R1", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "Y1", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "I1", "subject", "L1", "Lcom/transsion/moviedetailapi/bean/Trailer;", "trailer", "A1", "(Lcom/transsion/moviedetailapi/bean/Trailer;)V", "", "Lgo/c;", "c1", "(Lcom/transsion/moviedetailapi/bean/Trailer;)Ljava/util/List;", "Q1", "f1", "", "t1", "()Z", "k1", "R0", "U0", "Q0", "d1", "T0", "V1", "V0", "v1", "", "visible", "W1", "(I)V", "", "tsLayoutDone", "D1", "(J)V", "show", "x1", "(Z)V", "n1", "Lcom/transsion/videofloat/bean/FloatActionType;", "actionType", "M1", "(Lcom/transsion/videofloat/bean/FloatActionType;)Z", "Lpx/a;", "W0", "()Lpx/a;", "h1", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "uiType", "y1", "(Lcom/transsion/player/longvideo/ui/LongVodUiType;)V", "P1", "l1", "Lgo/a;", "bean", "z1", "(Lgo/a;)V", "data", "S1", "isShow", "", "sceneId", "traceId", "uiChange", "E1", "(ZLjava/lang/String;Ljava/lang/String;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "receiveArguments", "Landroid/view/LayoutInflater;", "inflater", "b1", "(Landroid/view/LayoutInflater;)Lcn/h;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isRegisteDeviceKeyMonitor", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "loadDefaultData", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "onDestroyView", "onResume", "onPause", "onStop", "C1", "onDestroy", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "onHomeClick", "onRecentClick", "Lkotlin/Function0;", "callback", "R", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/transsnet/downloader/widget/DownloadView;", "a", "Lcom/transsnet/downloader/widget/DownloadView;", "downloadViewFloat", "Ltn/e;", "b", "Ltn/e;", "bottomRecHelper", "c", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "d", "Lkotlin/Lazy;", "Z0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "Lcom/transsnet/downloader/viewmodel/k0;", "e", "getDownloadViewModel", "()Lcom/transsnet/downloader/viewmodel/k0;", "downloadViewModel", "Lcom/transsion/publish/api/IPublishApi;", "f", "a1", "()Lcom/transsion/publish/api/IPublishApi;", "publishedApi", "g", "Ljava/lang/String;", "mSubjectId", "h", "I", "mSubjectType", "i", "ops", "j", "Z", "netResultSuccess", "k", "moduleName", "l", "autoDownload", "m", "autoPlay", "n", "autoPlayResourceId", "o", "getPreloadId", "()I", "setPreloadId", "preloadId", "p", "fetchDownloadFinish", "q", "curSeason", "r", "lastPageFrom", "Lfo/a;", "s", "Lfo/a;", "playerControl", "t", "hasClickedActivityTip", "u", "Landroid/view/View;", "gameResView", "v", "isGameResInit", "Lcom/transsion/fissionapi/IFissionProvider;", "w", "Lcom/transsion/fissionapi/IFissionProvider;", "palmPayApi", "Lcom/transsion/memberapi/IMemberApi;", "x", "Y0", "()Lcom/transsion/memberapi/IMemberApi;", "memberProvider", "y", "J", "curAudioTrackPlayProgress", "z", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "curPlayerUiType", "A", "Lkotlin/jvm/functions/Function0;", "backPressedCallback", "B", "tsEnter", "C", "tsRequestStart", "D", "tsCallback", "E", "tsInitStart", "F", "tsInitDone", "G", "tsAddView", "H", "tsViewCreatedStart", "tsViewCreatedEnd", "Landroidx/fragment/app/Fragment;", "Landroidx/fragment/app/Fragment;", "coverFragment", "K", "L", "curSubjectId", "M", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MovieDetailFragment extends PageStatusFragment<h> implements yn.a {
    public static final a M = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public Function0 A;
    private long B;
    private long C;
    private long D;
    private long E;
    private long F;
    private long G;
    private long H;
    private long I;
    private Fragment J;
    private String K = "";
    private String L = "";

    /* renamed from: a  reason: collision with root package name */
    private DownloadView f55909a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public tn.e f55910b;

    /* renamed from: c  reason: collision with root package name */
    private Subject f55911c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f55912d = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new MovieDetailFragment$special$$inlined$activityViewModels$default$1(this), new MovieDetailFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f55913e = FragmentViewModelLazyKt.a(this, Reflection.b(k0.class), new MovieDetailFragment$special$$inlined$activityViewModels$default$3(this), new MovieDetailFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f55914f = LazyKt.b(new y());

    /* renamed from: g  reason: collision with root package name */
    private String f55915g;

    /* renamed from: h  reason: collision with root package name */
    private int f55916h = SubjectType.MOVIE.getValue();

    /* renamed from: i  reason: collision with root package name */
    private String f55917i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f55918j;

    /* renamed from: k  reason: collision with root package name */
    private String f55919k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f55920l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f55921m;

    /* renamed from: n  reason: collision with root package name */
    private String f55922n;

    /* renamed from: o  reason: collision with root package name */
    private int f55923o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f55924p;

    /* renamed from: q  reason: collision with root package name */
    private int f55925q = 1;

    /* renamed from: r  reason: collision with root package name */
    private String f55926r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public fo.a f55927s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f55928t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public View f55929u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f55930v;

    /* renamed from: w  reason: collision with root package name */
    private IFissionProvider f55931w = ((IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]));

    /* renamed from: x  reason: collision with root package name */
    private final Lazy f55932x = LazyKt.b(new z());

    /* renamed from: y  reason: collision with root package name */
    private long f55933y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public LongVodUiType f55934z = LongVodUiType.MIDDLE;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MovieDetailFragment a() {
            return new MovieDetailFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MovieDetailFragment f55935a;

        b(MovieDetailFragment movieDetailFragment) {
            this.f55935a = movieDetailFragment;
        }

        public void onGlobalLayout() {
            BubbleTextView bubbleTextView;
            BubbleTextView bubbleTextView2;
            ViewTreeObserver viewTreeObserver;
            h hVar = (h) this.f55935a.getMViewBinding();
            if (!(hVar == null || (bubbleTextView2 = hVar.f50773b) == null || (viewTreeObserver = bubbleTextView2.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            h hVar2 = (h) this.f55935a.getMViewBinding();
            if (hVar2 != null) {
                bubbleTextView = hVar2.f50773b;
            } else {
                bubbleTextView = null;
            }
            if (bubbleTextView != null && bubbleTextView.getMeasuredWidth() != 0) {
                float measuredWidth = (float) ((bubbleTextView.getMeasuredWidth() / 2) - (a0.a(16.0f) / 2));
                bubbleTextView.setArrowPosition(measuredWidth);
                a.C0299a aVar = lg.a.f27369a;
                int measuredWidth2 = bubbleTextView.getMeasuredWidth();
                a.C0299a.f(aVar, "movie_detail", "activity tip width: " + measuredWidth2 + ", arrowPosition: " + measuredWidth, false, 4, (Object) null);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MovieDetailFragment f55936a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(MovieDetailFragment movieDetailFragment) {
            super(true);
            this.f55936a = movieDetailFragment;
        }

        public void handleOnBackPressed() {
            Function0 H0 = this.f55936a.A;
            if (H0 != null && ((Boolean) H0.invoke()).booleanValue()) {
                return;
            }
            if (this.f55936a.f55927s != null) {
                fo.a K0 = this.f55936a.f55927s;
                if (K0 != null) {
                    K0.onBackPressed();
                    return;
                }
                return;
            }
            FragmentActivity activity = this.f55936a.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55937a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55937a = function1;
        }

        public final Function a() {
            return this.f55937a;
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
            this.f55937a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class f implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodPlayerView f55938a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MovieDetailFragment f55939b;

        f(LongVodPlayerView longVodPlayerView, MovieDetailFragment movieDetailFragment) {
            this.f55938a = longVodPlayerView;
            this.f55939b = movieDetailFragment;
        }

        public void onGlobalLayout() {
            if (this.f55938a.getWidth() != 0 && this.f55938a.getHeight() != 0) {
                this.f55938a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                this.f55939b.D1(SystemClock.elapsedRealtime());
            }
        }
    }

    private final void A1(Trailer trailer) {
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
        Subject subject2 = this.f55911c;
        if (subject2 == null || !subject2.isFamilyModeIntercept()) {
            Q1();
            String str6 = this.f55915g;
            if (str6 != null && (subject = this.f55911c) != null) {
                PlayMimeType playMimeType = PlayMimeType.DEFAULT;
                long j11 = this.f55933y;
                String title = subject.getTitle();
                if (title == null) {
                    str = "";
                } else {
                    str = title;
                }
                String str7 = this.f55926r;
                if (str7 == null) {
                    str2 = "";
                } else {
                    str2 = str7;
                }
                List c12 = c1(trailer);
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
                go.a aVar = new go.a(str6, playMimeType, j11, 0, 0, str, (String) null, str2, "subjectdetail", c12, str3, str4, str5, i13, Integer.valueOf(i12), false, subject.getTitle(), subject.getOps(), 32832, (DefaultConstructorMarker) null);
                aVar.A(this.f55911c);
                lg.a.f27369a.c("movie_detail", "playTrailer  addDataSource:" + aVar + "  playerControl:" + this.f55927s, true);
                fo.a aVar2 = this.f55927s;
                if (aVar2 != null) {
                    aVar2.setDataSource(aVar);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final IPublishApi B1() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public final void D1(long j11) {
        if (this.B != 0) {
            HashMap hashMap = new HashMap();
            String str = this.f55915g;
            if (str == null) {
                str = "";
            }
            hashMap.put("subject_id", str);
            hashMap.put("t_view_created_start", String.valueOf(this.H - this.B));
            hashMap.put("t_view_created_end", String.valueOf(this.I - this.B));
            hashMap.put("t_request", String.valueOf(this.C - this.B));
            hashMap.put("t_callback", String.valueOf(this.D - this.B));
            hashMap.put("t_init_start", String.valueOf(this.E - this.B));
            hashMap.put("t_init_done", String.valueOf(this.F - this.B));
            hashMap.put("t_add_view", String.valueOf(this.G - this.B));
            hashMap.put("t_layout_done", String.valueOf(j11 - this.B));
            i.f61672a.s("subjectdetail", "app_perf", hashMap);
        }
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void E1(boolean r17, java.lang.String r18, java.lang.String r19, boolean r20) {
        /*
            r16 = this;
            r0 = r16
            if (r17 == 0) goto L_0x0089
            g4.a r1 = r16.getMViewBinding()
            cn.h r1 = (cn.h) r1
            r2 = 0
            if (r1 == 0) goto L_0x0079
            android.widget.FrameLayout r1 = r1.f50780i
            if (r1 == 0) goto L_0x0079
            android.content.Context r4 = r1.getContext()
            if (r4 == 0) goto L_0x0079
            java.lang.Class<com.transsion.memberapi.IPremiumApi> r1 = com.transsion.memberapi.IPremiumApi.class
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Object r1 = com.therouter.TheRouter.d(r1, r3)
            r3 = r1
            com.transsion.memberapi.IPremiumApi r3 = (com.transsion.memberapi.IPremiumApi) r3
            r1 = 0
            if (r3 == 0) goto L_0x0043
            com.transsion.moviedetail.fragment.w r6 = new com.transsion.moviedetail.fragment.w
            r6.<init>(r0)
            com.transsion.moviedetail.fragment.x r7 = new com.transsion.moviedetail.fragment.x
            r7.<init>()
            com.transsion.memberapi.MemberSource r8 = com.transsion.memberapi.MemberSource.SOURCE_LANDSCAPE_PLAY
            java.lang.String r13 = r0.f55915g
            r14 = 32
            r15 = 0
            r5 = 0
            r9 = 0
            java.lang.String r10 = "subjectdetail"
            r11 = r19
            r12 = r18
            android.view.View r3 = com.transsion.memberapi.IPremiumApi.a.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L_0x0044
        L_0x0043:
            r3 = r1
        L_0x0044:
            if (r3 == 0) goto L_0x0079
            g4.a r4 = r16.getMViewBinding()
            cn.h r4 = (cn.h) r4
            if (r4 == 0) goto L_0x0079
            android.widget.FrameLayout r4 = r4.f50780i
            if (r4 == 0) goto L_0x0079
            int r4 = r4.indexOfChild(r3)
            r5 = -1
            if (r4 == r5) goto L_0x005a
            goto L_0x0079
        L_0x005a:
            android.view.ViewParent r4 = r3.getParent()
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x0065
            r1 = r4
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L_0x0065:
            if (r1 == 0) goto L_0x006a
            r1.removeView(r3)
        L_0x006a:
            g4.a r1 = r16.getMViewBinding()
            cn.h r1 = (cn.h) r1
            if (r1 == 0) goto L_0x0079
            android.widget.FrameLayout r1 = r1.f50780i
            if (r1 == 0) goto L_0x0079
            r1.addView(r3)
        L_0x0079:
            g4.a r1 = r16.getMViewBinding()
            cn.h r1 = (cn.h) r1
            if (r1 == 0) goto L_0x009a
            android.widget.FrameLayout r1 = r1.f50780i
            if (r1 == 0) goto L_0x009a
            r1.setVisibility(r2)
            goto L_0x009a
        L_0x0089:
            g4.a r1 = r16.getMViewBinding()
            cn.h r1 = (cn.h) r1
            if (r1 == 0) goto L_0x009a
            android.widget.FrameLayout r1 = r1.f50780i
            if (r1 == 0) goto L_0x009a
            r2 = 8
            r1.setVisibility(r2)
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.MovieDetailFragment.E1(boolean, java.lang.String, java.lang.String, boolean):void");
    }

    static /* synthetic */ void F1(MovieDetailFragment movieDetailFragment, boolean z10, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        movieDetailFragment.E1(z10, str, str2, z11);
    }

    /* access modifiers changed from: private */
    public static final Unit G1(MovieDetailFragment movieDetailFragment) {
        FrameLayout frameLayout;
        h hVar = (h) movieDetailFragment.getMViewBinding();
        if (!(hVar == null || (frameLayout = hVar.f50780i) == null)) {
            frameLayout.setVisibility(8);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit H1() {
        return Unit.f74408a;
    }

    private final void I1() {
        GradientTextView gradientTextView;
        AppCompatImageView appCompatImageView;
        Subject subject = this.f55911c;
        if (subject != null) {
            h hVar = (h) getMViewBinding();
            if (!(hVar == null || (appCompatImageView = hVar.f50784m) == null)) {
                appCompatImageView.setOnClickListener(new r(this, subject));
            }
            h hVar2 = (h) getMViewBinding();
            if (hVar2 != null && (gradientTextView = hVar2.f50791t) != null) {
                gradientTextView.setOnClickListener(new s(this, subject));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void J1(MovieDetailFragment movieDetailFragment, Subject subject, View view) {
        String str;
        IPublishApi a12 = movieDetailFragment.a1();
        if (a12 != null) {
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            String str2 = movieDetailFragment.f55915g;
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
            a12.e(context, str2, str, title, description, 3);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "post", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void K1(MovieDetailFragment movieDetailFragment, Subject subject, View view) {
        String str;
        IPublishApi a12 = movieDetailFragment.a1();
        if (a12 != null) {
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            String str2 = movieDetailFragment.f55915g;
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
            a12.e(context, str2, str, title, description, 3);
        }
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "post", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: androidx.constraintlayout.widget.ConstraintLayout$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: androidx.constraintlayout.widget.ConstraintLayout$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: androidx.constraintlayout.widget.ConstraintLayout$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: androidx.constraintlayout.widget.ConstraintLayout$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: androidx.constraintlayout.widget.ConstraintLayout$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: android.view.ViewGroup$LayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: androidx.constraintlayout.widget.ConstraintLayout$b} */
    /* JADX WARNING: type inference failed for: r2v10, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void L1(com.transsion.moviedetailapi.bean.Subject r26) {
        /*
            r25 = this;
            r0 = r25
            androidx.fragment.app.Fragment r1 = r0.J
            if (r1 != 0) goto L_0x01d5
            if (r26 == 0) goto L_0x01d5
            com.transsion.moviedetailapi.bean.ResourceDetectors r1 = r26.getResourceDetector()
            r2 = 0
            if (r1 == 0) goto L_0x0015
            java.lang.String r1 = r1.getDownloadUrl()
            r11 = r1
            goto L_0x0016
        L_0x0015:
            r11 = r2
        L_0x0016:
            java.lang.Integer r1 = r26.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r14 = com.transsion.moviedetailapi.SubjectType.MUSIC
            int r3 = r14.getValue()
            r4 = 0
            if (r1 != 0) goto L_0x0025
            goto L_0x009b
        L_0x0025:
            int r1 = r1.intValue()
            if (r1 != r3) goto L_0x009b
            if (r11 == 0) goto L_0x009b
            int r1 = r11.length()
            if (r1 != 0) goto L_0x0034
            goto L_0x009b
        L_0x0034:
            com.transsion.moviedetailapi.bean.PreVideoAddress r17 = new com.transsion.moviedetailapi.bean.PreVideoAddress
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r3 = r26.getDurationSeconds()
            if (r3 == 0) goto L_0x0045
            int r3 = r3.intValue()
            goto L_0x0046
        L_0x0045:
            r3 = r4
        L_0x0046:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            r9 = 0
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            r5 = 0
            java.lang.String r12 = ""
            r3 = r17
            r4 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.transsion.moviedetailapi.bean.Cover r1 = r26.getStills()
            if (r1 != 0) goto L_0x0073
            com.transsion.moviedetailapi.bean.Cover r1 = r26.getCover()
        L_0x0073:
            r18 = r1
            com.transsion.moviedetailapi.bean.Trailer r1 = new com.transsion.moviedetailapi.bean.Trailer
            int r16 = r14.getValue()
            r21 = 24
            r22 = 0
            r19 = 0
            r20 = 0
            r15 = r1
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            java.lang.String r3 = r26.getSubjectId()
            r1.setSubjectId(r3)
            java.lang.String r3 = r26.getTitle()
            r1.setMusicName(r3)
            r0.A1(r1)
        L_0x0098:
            r1 = r2
            goto L_0x0174
        L_0x009b:
            java.lang.Integer r1 = r26.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r3 = com.transsion.moviedetailapi.SubjectType.EDUCATION
            int r5 = r3.getValue()
            if (r1 != 0) goto L_0x00a9
            goto L_0x0158
        L_0x00a9:
            int r1 = r1.intValue()
            if (r1 != r5) goto L_0x0158
            boolean r1 = r0.f55924p
            if (r1 == 0) goto L_0x0098
            com.transsion.moviedetail.viewmodel.MovieDetailViewModel r1 = r25.Z0()
            androidx.lifecycle.b0 r1 = r1.y()
            java.lang.Object r1 = r1.f()
            com.transsnet.downloader.bean.DownloadListBean r1 = (com.transsnet.downloader.bean.DownloadListBean) r1
            if (r1 == 0) goto L_0x00d0
            java.util.List r1 = r1.getItems()
            if (r1 == 0) goto L_0x00d0
            java.lang.Object r1 = kotlin.collections.CollectionsKt.k0(r1)
            com.transsion.moviedetailapi.DownloadItem r1 = (com.transsion.moviedetailapi.DownloadItem) r1
            goto L_0x00d1
        L_0x00d0:
            r1 = r2
        L_0x00d1:
            if (r1 != 0) goto L_0x00f1
            com.transsion.moviedetailapi.bean.Trailer r1 = r26.getTrailer()
            if (r1 == 0) goto L_0x00dd
            r0.A1(r1)
            return
        L_0x00dd:
            com.transsion.moviedetailapi.bean.Cover r1 = r26.getStills()
            if (r1 != 0) goto L_0x00e7
            com.transsion.moviedetailapi.bean.Cover r1 = r26.getCover()
        L_0x00e7:
            if (r1 == 0) goto L_0x0098
            com.transsion.moviedetail.fragment.StillsFragment$a r3 = com.transsion.moviedetail.fragment.StillsFragment.f55982a
            com.transsion.moviedetail.fragment.StillsFragment r1 = r3.a(r1)
            goto L_0x0174
        L_0x00f1:
            com.transsion.moviedetailapi.bean.Trailer r13 = new com.transsion.moviedetailapi.bean.Trailer
            r11 = 31
            r12 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.transsion.moviedetailapi.bean.Cover r5 = r26.getStills()
            if (r5 != 0) goto L_0x0109
            com.transsion.moviedetailapi.bean.Cover r5 = r26.getCover()
        L_0x0109:
            r13.setCover(r5)
            int r3 = r3.getValue()
            r13.setSubjectType(r3)
            java.lang.String r3 = r26.getSubjectId()
            r13.setSubjectId(r3)
            com.transsion.moviedetailapi.bean.PreVideoAddress r3 = new com.transsion.moviedetailapi.bean.PreVideoAddress
            java.lang.Integer r15 = java.lang.Integer.valueOf(r4)
            java.lang.Long r5 = r1.getDuration()
            if (r5 == 0) goto L_0x012f
            long r5 = r5.longValue()
            int r2 = (int) r5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L_0x012f:
            r17 = r2
            java.lang.Integer r18 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r4)
            java.lang.Long r20 = r1.getSize()
            java.lang.Integer r21 = java.lang.Integer.valueOf(r4)
            java.lang.String r22 = r1.getUrl()
            java.lang.Integer r24 = java.lang.Integer.valueOf(r4)
            r16 = 0
            r23 = 0
            r14 = r3
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r13.setVideoAddress(r3)
            r0.A1(r13)
            return
        L_0x0158:
            com.transsion.moviedetailapi.bean.Trailer r1 = r26.getTrailer()
            if (r1 == 0) goto L_0x0162
            r0.A1(r1)
            return
        L_0x0162:
            com.transsion.moviedetailapi.bean.Cover r1 = r26.getStills()
            if (r1 != 0) goto L_0x016c
            com.transsion.moviedetailapi.bean.Cover r1 = r26.getCover()
        L_0x016c:
            if (r1 == 0) goto L_0x0098
            com.transsion.moviedetail.fragment.StillsFragment$a r3 = com.transsion.moviedetail.fragment.StillsFragment.f55982a
            com.transsion.moviedetail.fragment.StillsFragment r1 = r3.a(r1)
        L_0x0174:
            if (r1 == 0) goto L_0x01d5
            r0.J = r1
            g4.a r1 = r25.getMViewBinding()
            cn.h r1 = (cn.h) r1
            if (r1 == 0) goto L_0x01d5
            int r1 = com.transsion.core.utils.e.f()
            g4.a r3 = r25.getMViewBinding()
            cn.h r3 = (cn.h) r3
            if (r3 == 0) goto L_0x0194
            android.widget.FrameLayout r3 = r3.f50779h
            if (r3 == 0) goto L_0x0194
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
        L_0x0194:
            if (r2 != 0) goto L_0x01a0
            androidx.constraintlayout.widget.ConstraintLayout$b r2 = new androidx.constraintlayout.widget.ConstraintLayout$b
            int r3 = r1 * 9
            int r3 = r3 / 16
            r2.<init>((int) r1, (int) r3)
            goto L_0x01a6
        L_0x01a0:
            int r1 = r1 * 9
            int r1 = r1 / 16
            r2.height = r1
        L_0x01a6:
            g4.a r1 = r25.getMViewBinding()
            cn.h r1 = (cn.h) r1
            if (r1 == 0) goto L_0x01b5
            android.widget.FrameLayout r1 = r1.f50779h
            if (r1 == 0) goto L_0x01b5
            r1.setLayoutParams(r2)
        L_0x01b5:
            androidx.fragment.app.FragmentManager r1 = r25.getChildFragmentManager()
            java.lang.String r2 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            androidx.fragment.app.w r1 = r1.p()
            java.lang.String r2 = "beginTransaction()"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            int r2 = com.transsion.moviedetail.R$id.fl_player
            androidx.fragment.app.Fragment r3 = r0.J
            kotlin.jvm.internal.Intrinsics.e(r3)
            r1.s(r2, r3)
            r1.j()
        L_0x01d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.MovieDetailFragment.L1(com.transsion.moviedetailapi.bean.Subject):void");
    }

    /* access modifiers changed from: private */
    public final boolean M1(FloatActionType floatActionType) {
        int i11;
        FragmentActivity activity;
        boolean z10;
        boolean z11;
        ConstraintLayout b11;
        Integer subjectType;
        Subject subject = this.f55911c;
        if (subject == null || (subjectType = subject.getSubjectType()) == null) {
            i11 = SubjectType.MOVIE.getValue();
        } else {
            i11 = subjectType.intValue();
        }
        boolean z12 = false;
        if (i11 != SubjectType.MUSIC.getValue() && (activity = getActivity()) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            FloatActionType floatActionType2 = FloatActionType.ICON;
            if (floatActionType == floatActionType2 || com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true)) {
                px.a W0 = W0();
                if (W0 != null) {
                    if (floatActionType == floatActionType2 || W0.f().isPlaying()) {
                        e.a aVar = ox.e.f76209a;
                        if (aVar.b().c()) {
                            lg.a.f27369a.c("VideoFloat-pip", "movie 当前可用画中画，使用画中画播放", true);
                            if (Build.VERSION.SDK_INT < 31 || floatActionType != FloatActionType.HOME) {
                                ox.e b12 = aVar.b();
                                if (this.f55934z == LongVodUiType.LAND) {
                                    z12 = true;
                                }
                                b12.k(activity, W0, floatActionType, z12);
                            } else {
                                h hVar = (h) getMViewBinding();
                                if (!(hVar == null || (b11 = hVar.getRoot()) == null)) {
                                    b11.postDelayed(new i(activity, W0, floatActionType, this), 1000);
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
                        if (this.f55934z == LongVodUiType.LAND) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c11.g(activity, W0, z10, z11, new t(activity), new e());
                    } else {
                        lg.a.f27369a.c("VideoFloat-pip", "movie 视频暂停，无需触发画中画", true);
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

    /* access modifiers changed from: private */
    public static final void N1(FragmentActivity fragmentActivity, px.a aVar, FloatActionType floatActionType, MovieDetailFragment movieDetailFragment) {
        boolean z10;
        ox.e b11 = ox.e.f76209a.b();
        if (movieDetailFragment.f55934z == LongVodUiType.LAND) {
            z10 = true;
        } else {
            z10 = false;
        }
        b11.k(fragmentActivity, aVar, floatActionType, z10);
    }

    /* access modifiers changed from: private */
    public static final Unit O1(FragmentActivity fragmentActivity, boolean z10) {
        if (z10 && fragmentActivity != null) {
            fragmentActivity.finish();
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void P1() {
        /*
            r3 = this;
            android.view.View r0 = r3.f55929u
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
            android.view.View r2 = r3.f55929u
            r0.removeView(r2)
        L_0x001a:
            android.view.View r0 = r3.f55929u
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
            cn.h r0 = (cn.h) r0
            if (r0 == 0) goto L_0x0039
            android.widget.FrameLayout r0 = r0.f50782k
            if (r0 == 0) goto L_0x0039
            jg.c.k(r0)
        L_0x0039:
            g4.a r0 = r3.getMViewBinding()
            cn.h r0 = (cn.h) r0
            if (r0 == 0) goto L_0x0048
            android.widget.FrameLayout r0 = r0.f50782k
            if (r0 == 0) goto L_0x0048
            r0.removeAllViews()
        L_0x0048:
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            g4.a r1 = r3.getMViewBinding()
            cn.h r1 = (cn.h) r1
            if (r1 == 0) goto L_0x005f
            android.widget.FrameLayout r1 = r1.f50782k
            if (r1 == 0) goto L_0x005f
            android.view.View r2 = r3.f55929u
            r1.addView(r2, r0)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.MovieDetailFragment.P1():void");
    }

    private final boolean Q0() {
        IFissionProvider iFissionProvider;
        if (!this.f55928t && (iFissionProvider = this.f55931w) != null) {
            return iFissionProvider.g();
        }
        return false;
    }

    private final void Q1() {
        Context context;
        int i11;
        LongVodPageType longVodPageType;
        String str;
        String str2;
        Integer subjectType;
        if (this.f55927s == null && (context = getContext()) != null) {
            Subject subject = this.f55911c;
            if (subject == null || (subjectType = subject.getSubjectType()) == null) {
                i11 = SubjectType.MOVIE.getValue();
            } else {
                i11 = subjectType.intValue();
            }
            if (i11 == SubjectType.MUSIC.getValue()) {
                longVodPageType = LongVodPageType.MUSIC;
            } else {
                longVodPageType = LongVodPageType.TRAILER;
            }
            LongVodPageType longVodPageType2 = longVodPageType;
            h hVar = (h) getMViewBinding();
            if (hVar != null) {
                this.E = SystemClock.elapsedRealtime();
                LongVodPlayerView longVodPlayerView = new LongVodPlayerView(context);
                String name = longVodPageType2.name();
                Subject subject2 = this.f55911c;
                FrameLayout frameLayout = null;
                if (subject2 != null) {
                    str = subject2.getSubjectId();
                } else {
                    str = null;
                }
                a.C0706a.a(longVodPlayerView, "subjectdetail", longVodPageType2, name + str, hVar.f50778g, hVar.f50785n.f61766f, (List) null, (LongVodContentType) null, 96, (Object) null);
                Subject subject3 = this.f55911c;
                if (subject3 != null) {
                    str2 = subject3.getGenre();
                } else {
                    str2 = null;
                }
                longVodPlayerView.initAdHelper(str2);
                h hVar2 = (h) getMViewBinding();
                if (hVar2 != null) {
                    frameLayout = hVar2.f50780i;
                }
                longVodPlayerView.setPortraitPremiumView(frameLayout);
                longVodPlayerView.setFeedBackVisible(true);
                this.F = SystemClock.elapsedRealtime();
                this.f55927s = longVodPlayerView;
                this.G = SystemClock.elapsedRealtime();
                hVar.f50779h.addView(longVodPlayerView);
                longVodPlayerView.getViewTreeObserver().addOnGlobalLayoutListener(new f(longVodPlayerView, this));
            }
            Subject subject4 = this.f55911c;
            if (subject4 != null) {
                l1(subject4);
            }
            fo.a aVar = this.f55927s;
            if (aVar != null) {
                aVar.setCallback(new g(this));
            }
        }
    }

    private final void R0() {
        DownloadView downloadView;
        if (t1()) {
            Subject subject = this.f55911c;
            if (subject == null || !subject.isFamilyModeIntercept()) {
                h hVar = (h) getMViewBinding();
                if (hVar != null) {
                    downloadView = hVar.f50775d;
                } else {
                    downloadView = null;
                }
                this.f55909a = downloadView;
                if (downloadView != null) {
                    downloadView.setPageFrom("subjectdetail");
                }
                DownloadView downloadView2 = this.f55909a;
                if (downloadView2 != null) {
                    DownloadView.setAttrs$default(downloadView2, (Integer) null, Float.valueOf((float) com.transsion.core.utils.e.g(16.0f)), (Integer) null, 5, (Object) null);
                }
                DownloadView downloadView3 = this.f55909a;
                if (downloadView3 != null) {
                    downloadView3.setOnClickListener(new n(this));
                }
            }
        }
    }

    private final void R1() {
        new tn.g(this, R$id.subjectDetailLayout, this.f55911c, "subjectdetail", this.f55919k, false, false, 96, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void S0(MovieDetailFragment movieDetailFragment, View view) {
        ResourceDetectors resourceDetector;
        List<DownloadItem> resolutionList;
        Integer num;
        Subject subject;
        ResourceDetectors resourceDetector2;
        ResourceDetectors resourceDetector3;
        List<DownloadItem> resolutionList2;
        Subject subject2 = movieDetailFragment.f55911c;
        if (!(subject2 == null || (resourceDetector = subject2.getResourceDetector()) == null || (resolutionList = resourceDetector.getResolutionList()) == null || !(!resolutionList.isEmpty()))) {
            Subject subject3 = movieDetailFragment.f55911c;
            if (subject3 == null || (resourceDetector3 = subject3.getResourceDetector()) == null || (resolutionList2 = resourceDetector3.getResolutionList()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(resolutionList2.size());
            }
            Intrinsics.e(num);
            if (!(num.intValue() <= 1 || (subject = movieDetailFragment.f55911c) == null || (resourceDetector2 = subject.getResourceDetector()) == null)) {
                resourceDetector2.setType(1);
            }
        }
        movieDetailFragment.U0();
    }

    private final void S1(Subject subject) {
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
        if (!TextUtils.equals(this.L, subject.getSubjectId())) {
            String subjectId = subject.getSubjectId();
            String str4 = "";
            if (subjectId == null) {
                subjectId = str4;
            }
            this.L = subjectId;
            this.K = n.f63665a.b();
            if (com.transsion.postdetail.util.h.f59055a.a(subject)) {
                h hVar = (h) getMViewBinding();
                if (!(hVar == null || (memberGuideBannerView3 = hVar.f50781j) == null)) {
                    memberGuideBannerView3.setVisibility(0);
                }
                h hVar2 = (h) getMViewBinding();
                if (hVar2 != null && (memberGuideBannerView2 = hVar2.f50781j) != null) {
                    memberGuideBannerView2.setRefreshMemberInfo(new u(this, memberGuideBannerView2));
                    Subject subject2 = this.f55911c;
                    if (subject2 != null) {
                        str = subject2.getSubjectId();
                    } else {
                        str = null;
                    }
                    String str5 = this.K;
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
                    MemberGuideBannerView.setMemberInfo$default(memberGuideBannerView2, "subjectdetail", "video_detail/vip_banner", str5, str, false, bool, num, bool2, 16, (Object) null);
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
                    memberGuideBannerView2.setBtnClickListener(new v(this, memberGuideBannerView2));
                    return;
                }
                return;
            }
            h hVar3 = (h) getMViewBinding();
            if (hVar3 != null && (memberGuideBannerView = hVar3.f50781j) != null) {
                memberGuideBannerView.setVisibility(8);
            }
        }
    }

    private final void T0() {
        BubbleTextView bubbleTextView;
        ViewTreeObserver viewTreeObserver;
        h hVar = (h) getMViewBinding();
        if (hVar != null && (bubbleTextView = hVar.f50773b) != null && (viewTreeObserver = bubbleTextView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit T1(MovieDetailFragment movieDetailFragment, MemberGuideBannerView memberGuideBannerView) {
        String str;
        Boolean bool;
        Integer num;
        Subject subject = movieDetailFragment.f55911c;
        Boolean bool2 = null;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        String str2 = movieDetailFragment.K;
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
        memberGuideBannerView.setMemberInfo("subjectdetail", "video_detail/vip_banner", str2, str, true, bool, num, bool2);
        return Unit.f74408a;
    }

    private final void U0() {
        List<ResourceDetectors> resourceDetectors;
        if (getContext() != null) {
            V0();
            Subject subject = this.f55911c;
            String str = "";
            if (!(subject == null || (resourceDetectors = subject.getResourceDetectors()) == null || resourceDetectors.isEmpty())) {
                String resourceLink = resourceDetectors.get(0).getResourceLink();
                if (resourceLink != null) {
                    str = resourceLink;
                }
                resourceDetectors.get(0).getResourceId();
                resourceDetectors.get(0).isMultiResolution();
            }
            String str2 = str;
            Subject subject2 = this.f55911c;
            String str3 = null;
            if (subject2 != null) {
                Integer subjectType = subject2.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    Context context = getContext();
                    Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    String str4 = this.f55917i;
                    if (str4 == null || str4.length() == 0) {
                        Subject subject3 = this.f55911c;
                        if (subject3 != null) {
                            str3 = subject3.getOps();
                        }
                    } else {
                        str3 = this.f55917i;
                    }
                    DownloadManagerApi.e0(a11, fragmentActivity, "subjectdetail", "", str3, "download_subject", true, this.f55911c, (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
            }
            DownloadManagerApi a12 = DownloadManagerApi.f2153j.a();
            Context context2 = getContext();
            Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity2 = (FragmentActivity) context2;
            Subject subject4 = this.f55911c;
            String str5 = this.f55917i;
            if (str5 == null || str5.length() == 0) {
                Subject subject5 = this.f55911c;
                if (subject5 != null) {
                    str3 = subject5.getOps();
                }
            } else {
                str3 = this.f55917i;
            }
            DownloadManagerApi.N(a12, fragmentActivity2, subject4, "subjectdetail", "", str3, str2, (String) null, this.f55919k, (String) null, false, this.f55925q, false, 832, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(MovieDetailFragment movieDetailFragment, MemberGuideBannerView memberGuideBannerView, View view) {
        PlaybackInterceptionManager playbackInterceptionManager;
        fo.a aVar = movieDetailFragment.f55927s;
        if (aVar == null || (playbackInterceptionManager = aVar.getPlaybackInterceptionManager()) == null) {
            F1(movieDetailFragment, true, "video_detail/vip_banner", movieDetailFragment.K, false, 8, (Object) null);
            return;
        }
        PlaybackInterceptionManager.X(playbackInterceptionManager, true, "video_detail/vip_banner", movieDetailFragment.K, false, 8, (Object) null);
    }

    private final void V0() {
        BubbleTextView bubbleTextView;
        this.f55928t = true;
        h hVar = (h) getMViewBinding();
        if (hVar != null && (bubbleTextView = hVar.f50773b) != null) {
            jg.c.g(bubbleTextView);
        }
    }

    private final void V1() {
        BubbleTextView bubbleTextView;
        DownloadView downloadView;
        DownloadView downloadView2;
        BubbleTextView bubbleTextView2;
        if (!Q0() || (downloadView = this.f55909a) == null || downloadView.getVisibility() != 0 || (downloadView2 = this.f55909a) == null || downloadView2.getShowType() != 0) {
            h hVar = (h) getMViewBinding();
            if (hVar != null && (bubbleTextView = hVar.f50773b) != null) {
                jg.c.g(bubbleTextView);
                return;
            }
            return;
        }
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (bubbleTextView2 = hVar2.f50773b) == null)) {
            jg.c.k(bubbleTextView2);
        }
        T0();
    }

    private final px.a W0() {
        com.transsion.player.orplayer.g gVar;
        ORPlayerView oRPlayerView;
        String str;
        fo.a aVar = this.f55927s;
        String str2 = null;
        if (aVar != null) {
            gVar = aVar.getPlayer();
        } else {
            gVar = null;
        }
        fo.a aVar2 = this.f55927s;
        if (aVar2 != null) {
            oRPlayerView = aVar2.getPlayerView();
        } else {
            oRPlayerView = null;
        }
        if (oRPlayerView == null || gVar == null) {
            return null;
        }
        a.C0299a aVar3 = lg.a.f27369a;
        Subject subject = this.f55911c;
        if (subject != null) {
            str2 = subject.getTitle();
        }
        aVar3.c("VideoFloat", "trailer--showFloat, title:" + str2, true);
        FloatPlayType floatPlayType = FloatPlayType.TRAILER;
        Subject subject2 = this.f55911c;
        if (subject2 == null || (str = subject2.getSubjectId()) == null) {
            str = "";
        }
        return new px.a(oRPlayerView, gVar, (ViewGroup) null, floatPlayType, str, 0, 0, "", "subjectdetail");
    }

    private final void W1(int i11) {
        HashMap g11;
        ResourceDetectors resourceDetector;
        List<ResourceDetectors> resourceDetectors;
        DownloadView downloadView = this.f55909a;
        if (downloadView != null) {
            downloadView.setVisibility(i11);
        }
        Subject subject = this.f55911c;
        if (!(subject == null || (resourceDetectors = subject.getResourceDetectors()) == null || resourceDetectors.isEmpty())) {
            resourceDetectors.get(0).getResourceId();
            resourceDetectors.get(0).isMultiResolution();
        }
        Subject subject2 = this.f55911c;
        if (!(subject2 == null || (resourceDetector = subject2.getResourceDetector()) == null)) {
            resourceDetector.getResourceId();
            resourceDetector.isMultiResolution();
        }
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str = (String) g11.put(CampaignEx.KEY_SHOW_TYPE, "download_subject");
        }
        V1();
    }

    /* access modifiers changed from: private */
    public static final void X0(MovieDetailFragment movieDetailFragment, View view) {
        movieDetailFragment.requireActivity().finish();
    }

    static /* synthetic */ void X1(MovieDetailFragment movieDetailFragment, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        movieDetailFragment.W1(i11);
    }

    private final IMemberApi Y0() {
        return (IMemberApi) this.f55932x.getValue();
    }

    private final void Y1(Subject subject) {
        String str;
        View view;
        View view2;
        FrameLayout frameLayout;
        Subject subject2;
        this.f55911c = subject;
        if (!this.f55930v) {
            h1();
            x1(true);
        }
        Subject subject3 = this.f55911c;
        if (subject3 != null) {
            str = subject3.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject2 = this.f55911c) != null) {
            subject2.setOps(this.f55917i);
        }
        Subject subject4 = this.f55911c;
        if (subject4 == null || !subject4.isFamilyModeIntercept()) {
            L1(this.f55911c);
        } else {
            h hVar = (h) getMViewBinding();
            if (!(hVar == null || (frameLayout = hVar.f50779h) == null)) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                    bVar.height = dk.a.b(48);
                    frameLayout.setLayoutParams(bVar);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            h hVar2 = (h) getMViewBinding();
            if (!(hVar2 == null || (view2 = hVar2.f50792u) == null)) {
                jg.c.g(view2);
            }
            h hVar3 = (h) getMViewBinding();
            if (!(hVar3 == null || (view = hVar3.f50793v) == null)) {
                view.setBackgroundResource(R$color.bg_01);
            }
        }
        S1(subject);
        if (this.f55909a == null) {
            R0();
            X1(this, 0, 1, (Object) null);
        }
        f1();
        k1();
        if (this.f55920l) {
            this.f55920l = false;
            DownloadView downloadView = this.f55909a;
            if (downloadView != null) {
                downloadView.post(new m(this));
            }
        }
        I1();
    }

    private final MovieDetailViewModel Z0() {
        return (MovieDetailViewModel) this.f55912d.getValue();
    }

    /* access modifiers changed from: private */
    public static final void Z1(MovieDetailFragment movieDetailFragment) {
        movieDetailFragment.U0();
    }

    private final IPublishApi a1() {
        return (IPublishApi) this.f55914f.getValue();
    }

    private final List c1(Trailer trailer) {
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

    private final void d1() {
        BubbleTextView bubbleTextView;
        h hVar = (h) getMViewBinding();
        if (hVar != null && (bubbleTextView = hVar.f50773b) != null) {
            bubbleTextView.setOnClickListener(new b0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void e1(MovieDetailFragment movieDetailFragment, View view) {
        a.C0299a.f(lg.a.f27369a, "movie_detail", "Click activity tip", false, 4, (Object) null);
        movieDetailFragment.f55928t = true;
        Intrinsics.e(view);
        jg.c.g(view);
    }

    private final void f1() {
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        Subject subject = this.f55911c;
        h hVar = (h) getMViewBinding();
        if (hVar != null) {
            magicIndicator = hVar.f50786o;
        } else {
            magicIndicator = null;
        }
        h hVar2 = (h) getMViewBinding();
        if (hVar2 != null) {
            viewPager2 = hVar2.f50787p;
        } else {
            viewPager2 = null;
        }
        this.f55910b = new tn.e(this, subject, magicIndicator, viewPager2, "subjectdetail", false, false, new p(this), 96, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit g1(MovieDetailFragment movieDetailFragment, int i11) {
        GradientTextView gradientTextView;
        boolean z10;
        int i12;
        DownloadView downloadView = movieDetailFragment.f55909a;
        int i13 = 8;
        boolean z11 = true;
        if (!(downloadView == null || downloadView == null)) {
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
        h hVar = (h) movieDetailFragment.getMViewBinding();
        if (!(hVar == null || (gradientTextView = hVar.f50791t) == null)) {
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

    private final void h1() {
        String str;
        String genre;
        String str2;
        IGameResApi iGameResApi;
        GameInfoType gameInfoType;
        SubjectGameInfo gameInfo;
        SubjectGameInfo gameInfo2;
        SubjectGameInfo gameInfo3;
        SubjectGameInfo gameInfo4;
        this.f55930v = true;
        Subject subject = this.f55911c;
        String str3 = null;
        if (subject == null || (gameInfo4 = subject.getGameInfo()) == null) {
            str = null;
        } else {
            str = gameInfo4.getType();
        }
        if (!(str == null || str.length() == 0)) {
            Subject subject2 = this.f55911c;
            if (subject2 == null || (gameInfo3 = subject2.getGameInfo()) == null) {
                str2 = null;
            } else {
                str2 = gameInfo3.getItemId();
            }
            if (!(str2 == null || str2.length() == 0)) {
                a.C0299a.f(lg.a.f27369a, "GameResLoader", "sub detail game initGameRes", false, 4, (Object) null);
                Context context = getContext();
                if (context != null && (iGameResApi = (IGameResApi) TheRouter.d(IGameResApi.class, new Object[0])) != null) {
                    Subject subject3 = this.f55911c;
                    if (subject3 == null || (gameInfo2 = subject3.getGameInfo()) == null) {
                        gameInfoType = null;
                    } else {
                        gameInfoType = gameInfo2.getGameInfoType();
                    }
                    Intrinsics.e(gameInfoType);
                    Subject subject4 = this.f55911c;
                    if (!(subject4 == null || (gameInfo = subject4.getGameInfo()) == null)) {
                        str3 = gameInfo.getItemId();
                    }
                    String str4 = str3;
                    Intrinsics.e(str4);
                    iGameResApi.a(context, "subjectdetail", gameInfoType, str4, new q(this));
                    return;
                }
                return;
            }
        }
        Subject subject5 = this.f55911c;
        if (subject5 != null && (genre = subject5.getGenre()) != null) {
            String lowerCase = genre.toLowerCase(Locale.ROOT);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && StringsKt.c0(lowerCase, "game", false, 2, (Object) null)) {
                a.C0299a.l(lg.a.f27369a, "GameResLoader", "sub detail,  game is null", false, 4, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i1(MovieDetailFragment movieDetailFragment, View view) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        movieDetailFragment.f55929u = view;
        if (view == null) {
            h hVar = (h) movieDetailFragment.getMViewBinding();
            if (!(hVar == null || (frameLayout2 = hVar.f50782k) == null)) {
                jg.c.g(frameLayout2);
            }
            h hVar2 = (h) movieDetailFragment.getMViewBinding();
            if (!(hVar2 == null || (frameLayout = hVar2.f50782k) == null)) {
                frameLayout.removeAllViews();
            }
        } else {
            movieDetailFragment.P1();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void j1(MovieDetailFragment movieDetailFragment, View view) {
        FragmentActivity activity;
        if (movieDetailFragment.f55927s == null) {
            FragmentActivity activity2 = movieDetailFragment.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        } else if (!movieDetailFragment.M1(FloatActionType.BACK) && (activity = movieDetailFragment.getActivity()) != null) {
            activity.finish();
        }
    }

    private final void k1() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        w p11 = childFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        Subject subject = this.f55911c;
        if (subject != null && subject.isFamilyModeIntercept()) {
            ResourceDetectorFamilyModeFragment resourceDetectorFamilyModeFragment = new ResourceDetectorFamilyModeFragment();
            resourceDetectorFamilyModeFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("data_key_resource_detectors", this.f55911c)));
            p11.s(R$id.resourceDetectorGroup, resourceDetectorFamilyModeFragment);
        } else if (t1()) {
            ResourceDetectorFragment resourceDetectorFragment = new ResourceDetectorFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data_key_resource_detectors", this.f55911c);
            bundle.putString("ops", this.f55917i);
            bundle.putBoolean("auto_play", this.f55921m);
            bundle.putString("auto_play_resource_id", this.f55922n);
            bundle.putString("module_name", this.f55919k);
            bundle.putInt("season", this.f55925q);
            resourceDetectorFragment.setArguments(bundle);
            p11.s(R$id.resourceDetectorGroup, resourceDetectorFragment);
        } else {
            ResourceDetectorEmptyFragment resourceDetectorEmptyFragment = new ResourceDetectorEmptyFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("data_key_resource_detectors", this.f55911c);
            resourceDetectorEmptyFragment.setArguments(bundle2);
            p11.s(R$id.resourceDetectorGroup, resourceDetectorEmptyFragment);
        }
        p11.j();
    }

    private final void l1(Subject subject) {
        String restrictLevel = subject.getRestrictLevel();
        if (restrictLevel != null && restrictLevel.length() != 0 && com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("restrict_tips_dialog_again", true)) {
            fo.a aVar = this.f55927s;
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
            RestrictTipsDialog a11 = RestrictTipsDialog.f55972i.a(str, "subjectdetail", subject.getSubjectId());
            a11.l0(this, "RestrictTipsDialog");
            a11.y0(new o(a11, this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit m1(RestrictTipsDialog restrictTipsDialog, MovieDetailFragment movieDetailFragment, boolean z10) {
        if (!z10) {
            FragmentActivity activity = restrictTipsDialog.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            fo.a aVar = movieDetailFragment.f55927s;
            if (aVar != null) {
                aVar.onHandlePlay();
            }
        }
        return Unit.f74408a;
    }

    private final void n1() {
        ConstraintLayout b11;
        h hVar = (h) getMViewBinding();
        if (hVar != null && (b11 = hVar.getRoot()) != null) {
            b11.post(new e0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void o1(MovieDetailFragment movieDetailFragment) {
        Subject subject;
        String subjectId;
        String str;
        String ops;
        FragmentActivity activity = movieDetailFragment.getActivity();
        if (activity != null && (subject = movieDetailFragment.f55911c) != null && (subjectId = subject.getSubjectId()) != null) {
            ox.b c11 = ox.b.f76203a.c();
            Subject subject2 = movieDetailFragment.f55911c;
            if (subject2 == null || (ops = subject2.getOps()) == null) {
                str = movieDetailFragment.f55917i;
            } else {
                str = ops;
            }
            c11.e(activity, subjectId, (String) null, "subjectdetail", str);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit p1(MovieDetailFragment movieDetailFragment, Pair pair) {
        boolean z10;
        int i11;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        movieDetailFragment.D = SystemClock.elapsedRealtime();
        Subject subject = (Subject) pair.getSecond();
        MovieDetailActivity.f55825t.a("movie_detail get movie detail data --> it = " + subject);
        if (subject == null) {
            if (Intrinsics.c(pair.getFirst(), "404")) {
                com.tn.lib.widget.toast.core.h.f33286a.k(R$string.movie_lost_content);
                t1 unused = k.d(v.a(movieDetailFragment), (CoroutineContext) null, (CoroutineStart) null, new MovieDetailFragment$initViewModel$1$1$1(movieDetailFragment, (Continuation<? super MovieDetailFragment$initViewModel$1$1$1>) null), 3, (Object) null);
            }
            if (!m.f34545a.e()) {
                PageStatusFragment.showNoNetworkView$default(movieDetailFragment, false, 1, (Object) null);
            } else {
                PageStatusFragment.showEmptyView$default(movieDetailFragment, false, 1, (Object) null);
            }
        } else if (subject.isRefreshViewOnly()) {
            return Unit.f74408a;
        } else {
            MovieDetailViewModel Z0 = movieDetailFragment.Z0();
            String subjectId = subject.getSubjectId();
            Integer subjectType = subject.getSubjectType();
            Context context = movieDetailFragment.getContext();
            if (context == null || !com.transsion.baseui.util.b.a(context)) {
                z10 = false;
            } else {
                z10 = true;
            }
            MovieDetailViewModel.u(Z0, subjectId, subjectType, 0, z10, 4, (Object) null);
            Integer subjectType2 = subject.getSubjectType();
            if (subjectType2 != null) {
                i11 = subjectType2.intValue();
            } else {
                i11 = movieDetailFragment.f55916h;
            }
            movieDetailFragment.f55916h = i11;
            movieDetailFragment.showContentView();
            movieDetailFragment.f55918j = true;
            movieDetailFragment.Y1(subject);
            movieDetailFragment.R1();
            hj.b logViewConfig = movieDetailFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            hj.b logViewConfig2 = movieDetailFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.n(movieDetailFragment.f55917i);
            }
            hj.b logViewConfig3 = movieDetailFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
                String subjectId2 = subject.getSubjectId();
                if (subjectId2 == null) {
                    subjectId2 = "";
                }
                g13.put("subject_id", subjectId2);
            }
            hj.b logViewConfig4 = movieDetailFragment.getLogViewConfig();
            if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
                g12.put("has_resource", String.valueOf(subject.getHasResource()));
            }
            hj.b logViewConfig5 = movieDetailFragment.getLogViewConfig();
            if (!(logViewConfig5 == null || (g11 = logViewConfig5.g()) == null)) {
                g11.put("module_name", movieDetailFragment.f55919k);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q1(MovieDetailFragment movieDetailFragment, DownloadListBean downloadListBean) {
        movieDetailFragment.f55924p = true;
        Subject subject = movieDetailFragment.f55911c;
        if (subject != null) {
            Integer subjectType = subject.getSubjectType();
            int value = SubjectType.EDUCATION.getValue();
            if (subjectType != null && subjectType.intValue() == value) {
                movieDetailFragment.L1(movieDetailFragment.f55911c);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit r1(MovieDetailFragment movieDetailFragment, Integer num) {
        int i11 = movieDetailFragment.f55925q;
        if (num != null && i11 == num.intValue()) {
            return Unit.f74408a;
        }
        Intrinsics.e(num);
        movieDetailFragment.f55925q = num.intValue();
        String str = movieDetailFragment.f55915g;
        if (str != null) {
            movieDetailFragment.Z0().D(str, Integer.valueOf(movieDetailFragment.f55925q), true);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s1(MovieDetailFragment movieDetailFragment, DubsInfo dubsInfo) {
        long j11;
        fo.a aVar = movieDetailFragment.f55927s;
        if (aVar != null) {
            j11 = aVar.currentPosition();
        } else {
            j11 = 0;
        }
        movieDetailFragment.f55933y = j11;
        movieDetailFragment.f55915g = dubsInfo.getSubjectId();
        movieDetailFragment.f55911c = null;
        MovieDetailViewModel Z0 = movieDetailFragment.Z0();
        int i11 = movieDetailFragment.f55923o;
        String str = movieDetailFragment.f55915g;
        if (str == null) {
            str = "";
        }
        Z0.S(i11, str, Integer.valueOf(movieDetailFragment.f55925q));
        movieDetailFragment.loadDefaultData();
        return Unit.f74408a;
    }

    private final boolean t1() {
        Boolean hasResource;
        Subject subject = this.f55911c;
        if (subject == null || (hasResource = subject.getHasResource()) == null) {
            return false;
        }
        return hasResource.booleanValue();
    }

    /* access modifiers changed from: private */
    public static final IMemberApi u1() {
        return (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
    }

    private final void v1() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        a0 a0Var = new a0(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, a0Var);
    }

    /* access modifiers changed from: private */
    public static final Unit w1(MovieDetailFragment movieDetailFragment, AddToDownloadEvent addToDownloadEvent) {
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            if (!TextUtils.equals(addToDownloadEvent.getSubjectId(), movieDetailFragment.f55915g)) {
                return Unit.f74408a;
            }
            if (movieDetailFragment.f55909a != null) {
                X1(movieDetailFragment, 0, 1, (Object) null);
            }
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    private final void x1(boolean z10) {
        String genre;
        Subject subject = this.f55911c;
        if (subject != null && (genre = subject.getGenre()) != null) {
            String lowerCase = genre.toLowerCase(Locale.ROOT);
            Intrinsics.g(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && StringsKt.c0(lowerCase, "game", false, 2, (Object) null)) {
                if (z10) {
                    IMemberApi Y0 = Y0();
                    if (Y0 != null) {
                        Y0.i();
                        return;
                    }
                    return;
                }
                IMemberApi Y02 = Y0();
                if (Y02 != null) {
                    Y02.q();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void y1(LongVodUiType longVodUiType) {
        if (this.f55929u != null && longVodUiType == LongVodUiType.MIDDLE) {
            P1();
        }
    }

    /* access modifiers changed from: private */
    public final void z1(go.a aVar) {
        Navigator K2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY").K("subject_id", this.f55915g);
        Subject subject = this.f55911c;
        if (!(subject == null || subject.getType() != 3 || aVar == null)) {
            K2.I("TV_DATA", new FbTvData(aVar.o(), aVar.l(), aVar.e()));
        }
        Navigator.x(K2, requireContext(), (bg.c) null, 2, (Object) null);
    }

    public final void C1() {
        com.transsion.player.orplayer.g gVar;
        fo.a aVar;
        ox.c cVar = ox.c.f76208a;
        fo.a aVar2 = this.f55927s;
        if (aVar2 != null) {
            gVar = aVar2.getPlayer();
        } else {
            gVar = null;
        }
        if (!cVar.c(gVar) && (aVar = this.f55927s) != null) {
            aVar.release();
        }
        fo.a aVar3 = this.f55927s;
        if (aVar3 != null) {
            aVar3.onPageDestroy();
        }
    }

    public void R(Function0 function0) {
        this.A = function0;
    }

    /* renamed from: b1 */
    public h getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public View getLoadingView() {
        View inflate = LayoutInflater.from(requireContext()).inflate(R$layout.default_movie_detail_skeleton_drawing_layout_2, getFlStateView(), false);
        ((AppCompatImageView) inflate.findViewById(R$id.ivBack)).setOnClickListener(new c0(this));
        return inflate;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        h hVar = (h) getMViewBinding();
        if (hVar != null) {
            hVar.f50783l.setOnClickListener(new d0(this));
        }
    }

    public void initViewData() {
        View view;
        this.H = SystemClock.elapsedRealtime();
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (view = hVar.f50793v) == null)) {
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
        v1();
        d1();
        n1();
    }

    public void initViewModel() {
        MovieDetailViewModel Z0 = Z0();
        Z0.F().j(this, new d(new f0(this)));
        Z0.y().j(this, new d(new j(this)));
        Z0.K().j(this, new d(new k(this)));
        Z0.P().j(this, new d(new l(this)));
    }

    public boolean isRegisteDeviceKeyMonitor() {
        return true;
    }

    public void loadDefaultData() {
        String str;
        HashMap g11;
        MovieDetailActivity.f55825t.a("movie_detail start load data ....");
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str2 = this.f55915g;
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
        this.f55917i = str;
        if (m.f34545a.e()) {
            showLoadingView();
            String str3 = this.f55915g;
            if (str3 != null) {
                this.C = SystemClock.elapsedRealtime();
                MovieDetailViewModel.E(Z0(), str3, Integer.valueOf(this.f55925q), false, 4, (Object) null);
            }
        }
        this.I = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("subjectdetail", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MovieDetailActivity.f55825t.a("movie_detail------- onCreate ------");
    }

    public void onDestroy() {
        super.onDestroy();
        fo.a aVar = this.f55927s;
        if (aVar != null) {
            aVar.onPageDestroy();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onHomeClick() {
        super.onHomeClick();
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "MovieDetailFragment onHomeClick", false, 4, (Object) null);
        M1(FloatActionType.HOME);
    }

    public void onPause() {
        com.transsion.player.orplayer.g gVar;
        super.onPause();
        ox.c cVar = ox.c.f76208a;
        fo.a aVar = this.f55927s;
        if (aVar != null) {
            gVar = aVar.getPlayer();
        } else {
            gVar = null;
        }
        cVar.c(gVar);
        x1(false);
    }

    public void onPictureInPictureModeChanged(boolean z10) {
        super.onPictureInPictureModeChanged(z10);
        if (z10) {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                px.a W0 = W0();
                if (W0 != null && Build.VERSION.SDK_INT >= 31) {
                    ox.e.f76209a.b().h(activity, W0);
                }
            } else {
                return;
            }
        }
        ox.e.f76209a.b().onPipModeChanged(z10);
    }

    public void onRecentClick() {
        super.onRecentClick();
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "MovieDetailFragment onRecentClick", false, 4, (Object) null);
        M1(FloatActionType.HOME);
    }

    public void onResume() {
        super.onResume();
        fo.a aVar = this.f55927s;
        if (aVar != null) {
            aVar.onViewResume();
        }
        x1(true);
    }

    public void onStop() {
        com.transsion.player.orplayer.g gVar;
        fo.a aVar;
        super.onStop();
        ox.c cVar = ox.c.f76208a;
        fo.a aVar2 = this.f55927s;
        if (aVar2 != null) {
            gVar = aVar2.getPlayer();
        } else {
            gVar = null;
        }
        if (!cVar.c(gVar) && (aVar = this.f55927s) != null) {
            aVar.onViewPause();
        }
    }

    public void receiveArguments() {
        Long l11;
        long j11;
        String str;
        String str2;
        int i11;
        boolean z10;
        boolean z11;
        String str3;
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
        this.B = j11;
        this.f55926r = i.f61672a.i();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("ops");
        } else {
            str = null;
        }
        this.f55917i = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString("id");
        } else {
            str2 = null;
        }
        this.f55915g = str2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            i11 = arguments4.getInt("subject_type", this.f55916h);
        } else {
            i11 = this.f55916h;
        }
        this.f55916h = i11;
        Bundle arguments5 = getArguments();
        int i13 = 0;
        if (arguments5 != null) {
            z10 = arguments5.getBoolean("auto_download");
        } else {
            z10 = false;
        }
        this.f55920l = z10;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            z11 = arguments6.getBoolean("auto_play");
        } else {
            z11 = false;
        }
        this.f55921m = z11;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            str3 = arguments7.getString("auto_play_resource_id");
        } else {
            str3 = null;
        }
        this.f55922n = str3;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            i13 = arguments8.getInt("yy_preload_id");
        }
        this.f55923o = i13;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            str4 = arguments9.getString("module_name");
        }
        this.f55919k = str4;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            i12 = arguments10.getInt("season");
        } else {
            i12 = 1;
        }
        this.f55925q = i12;
        MovieDetailViewModel Z0 = Z0();
        int i14 = this.f55923o;
        String str5 = this.f55915g;
        if (str5 == null) {
            str5 = "";
        }
        Z0.S(i14, str5, Integer.valueOf(this.f55925q));
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.j(this.f55926r);
        }
    }

    public void retryLoadData() {
        if (this.f55911c == null) {
            loadDefaultData();
        }
    }

    /* compiled from: source */
    public static final class g implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MovieDetailFragment f55940a;

        g(MovieDetailFragment movieDetailFragment) {
            this.f55940a = movieDetailFragment;
        }

        public boolean b() {
            return false;
        }

        public boolean c(FloatActionType floatActionType) {
            Intrinsics.h(floatActionType, "actionType");
            return this.f55940a.M1(floatActionType);
        }

        public void d(LongVodUiType longVodUiType) {
            boolean z10;
            Intrinsics.h(longVodUiType, "uiType");
            this.f55940a.f55934z = longVodUiType;
            this.f55940a.y1(longVodUiType);
            tn.e I0 = this.f55940a.f55910b;
            if (I0 != null) {
                if (longVodUiType != LongVodUiType.MIDDLE) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                I0.x(z10);
            }
        }

        public View e() {
            return this.f55940a.f55929u;
        }

        public void f(go.a aVar) {
            this.f55940a.z1(aVar);
        }

        public void g(boolean z10) {
            AppCompatImageView appCompatImageView;
            int i11;
            h hVar = (h) this.f55940a.getMViewBinding();
            if (hVar != null && (appCompatImageView = hVar.f50783l) != null) {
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

        public void a() {
        }

        public void onCompletion() {
        }
    }

    /* compiled from: source */
    public static final class e implements sx.a {
        e() {
        }

        public boolean a(px.a aVar) {
            return false;
        }

        public void b(px.a aVar) {
            String str;
            Intent intent = new Intent("android.intent.action.VIEW");
            if (aVar != null) {
                str = aVar.r();
            } else {
                str = null;
            }
            intent.setData(Uri.parse("oneroom://com.community.oneroom?type=/movie/detail&id=" + str));
            intent.setFlags(ASTNode.DEOP);
            Utils.a().startActivity(intent);
        }

        public void c(px.a aVar) {
        }
    }
}
