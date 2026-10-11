package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.noober.background.view.BLTextView;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdContainer;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdManager;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.shorttv.base.widget.e;
import com.transsion.shorttv.base.widget.expand.ExpandView;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.DubsInfo;
import com.transsion.shorttv.bean.DubsInfoData;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectType;
import com.transsion.shorttv.bean.Video;
import com.transsion.shorttv.order.EnumPayChannel;
import com.transsion.shorttv.order.b;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import com.transsion.shorttv.subtitle.a;
import com.transsion.shorttv.subtitle.manager.b;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog;
import com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv.ui.widget.c;
import com.transsion.shorttv.utils.ShortTvVideoCtrBean;
import com.transsion.shorttv.utils.l;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.web.api.WebConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;
import ms.k0;
import nh.m;
import qs.k;

@Metadata(d1 = {"\u0000ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n*\u0002¨\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B!\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000fB\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0013JU\u0010!\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\"J-\u0010'\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b)\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u001aH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010H\u001a\u00020\u00112\u0006\u0010F\u001a\u00020E2\u0006\u0010B\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0011H\u0016¢\u0006\u0004\bJ\u0010\u0013J\r\u0010K\u001a\u00020\u0011¢\u0006\u0004\bK\u0010\u0013J\r\u0010L\u001a\u00020\u0011¢\u0006\u0004\bL\u0010\u0013J\u000f\u0010M\u001a\u00020\u0011H\u0016¢\u0006\u0004\bM\u0010\u0013J\u0015\u0010O\u001a\u00020\u00112\u0006\u0010N\u001a\u00020\u001c¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u001c¢\u0006\u0004\bR\u0010PJ\u000f\u0010S\u001a\u00020\u0011H\u0016¢\u0006\u0004\bS\u0010\u0013J\u000f\u0010T\u001a\u00020\u0011H\u0016¢\u0006\u0004\bT\u0010\u0013J\u0019\u0010W\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bW\u0010XJ\u0019\u0010Y\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bY\u0010XJ\u0019\u0010Z\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bZ\u0010XJ!\u0010]\u001a\u00020\u00112\u0006\u0010\\\u001a\u00020[2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010_\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\b_\u0010XJ\u0019\u0010`\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\b`\u0010XJ!\u0010c\u001a\u00020\u00112\u0006\u0010b\u001a\u00020a2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0011H\u0016¢\u0006\u0004\be\u0010\u0013J\u0019\u0010f\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bf\u0010XJ\u0019\u0010i\u001a\u00020\u00112\b\u0010h\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020\u0011¢\u0006\u0004\bk\u0010\u0013J\u000f\u0010l\u001a\u00020[H\u0016¢\u0006\u0004\bl\u0010mJ\u0019\u0010q\u001a\u00020\u00112\b\u0010n\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\bo\u0010pJ\u0019\u0010t\u001a\u00020\u00112\b\b\u0002\u0010r\u001a\u00020\u001aH\u0000¢\u0006\u0004\bs\u0010@J\r\u0010u\u001a\u00020\u0011¢\u0006\u0004\bu\u0010\u0013J\u000f\u0010v\u001a\u00020\u0011H\u0016¢\u0006\u0004\bv\u0010\u0013J\u000f\u0010w\u001a\u00020\u0011H\u0016¢\u0006\u0004\bw\u0010\u0013J\u001f\u0010z\u001a\u00020\u00112\u0006\u0010\\\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u00020\u00112\u0006\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\b|\u0010}J(\u0010\u0001\u001a\u00020\u00112\u000b\u0010\u0001\u001a\u00060~j\u0002`2\u0007\u0010\u0001\u001a\u00020xH\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u001e\u0010\u0001\u001a\u00020\u00112\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0019\u0010\u0001\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0001\u0010\u000fJ\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u001a\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0005\b\u0001\u0010@J(\u0010\u0001\u001a\u00020\u00112\t\u0010\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0001\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J:\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020\u001c2\b\u0010\u0001\u001a\u00030\u00012\t\u0010\u0016\u001a\u0005\u0018\u00010\u00012\b\b\u0002\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001b\u0010\u0001\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0005\b\u0001\u00101J\u001a\u0010\u0001\u001a\u00020\u00112\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001b\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0001\u001a\u00020[H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0001\u0010\u0013J\u0011\u0010 \u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b \u0001\u0010\u0013J\u001a\u0010¢\u0001\u001a\u00020\u00112\u0007\u0010¡\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0005\b¢\u0001\u0010@J\u001a\u0010¤\u0001\u001a\u00020\u00112\u0007\u0010£\u0001\u001a\u00020gH\u0002¢\u0006\u0005\b¤\u0001\u0010jJ\u0011\u0010¥\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b¥\u0001\u0010\u0013J\u0011\u0010¦\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b¦\u0001\u0010\u0013J\u0011\u0010§\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b§\u0001\u0010\u0013J\u0011\u0010¨\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b¨\u0001\u0010\u0013J&\u0010«\u0001\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%2\n\u0010ª\u0001\u001a\u0005\u0018\u00010©\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010­\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b­\u0001\u0010\u0013J\u0011\u0010®\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b®\u0001\u0010\u0013J\u001b\u0010¯\u0001\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0005\b¯\u0001\u00101J\u0011\u0010°\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b°\u0001\u0010\u0013J)\u0010±\u0001\u001a\u00020\u00112\t\u0010£\u0001\u001a\u0004\u0018\u00010g2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J)\u0010³\u0001\u001a\u00020\u00112\t\u0010£\u0001\u001a\u0004\u0018\u00010g2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0002¢\u0006\u0006\b³\u0001\u0010²\u0001J\u0011\u0010´\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b´\u0001\u0010\u0013J\u0011\u0010µ\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\bµ\u0001\u0010\u0013J\u001c\u0010¸\u0001\u001a\u00030·\u00012\u0007\u0010¶\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001b\u0010»\u0001\u001a\u00020\u00112\u0007\u0010º\u0001\u001a\u00020[H\u0002¢\u0006\u0006\b»\u0001\u0010\u0001J\u0011\u0010¼\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b¼\u0001\u0010\u0013J\u001c\u0010¾\u0001\u001a\u00020\u00112\t\u0010½\u0001\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0005\b¾\u0001\u0010PJ\u0011\u0010¿\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b¿\u0001\u0010\u0013J\u0011\u0010À\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\bÀ\u0001\u0010\u0013J\u0011\u0010Á\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\bÁ\u0001\u0010\u0013J\u0011\u0010Â\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\bÂ\u0001\u0010\u0013J\u0011\u0010Ã\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\bÃ\u0001\u0010\u0013J\u0011\u0010Ä\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\bÄ\u0001\u0010\u0013J\u0011\u0010Å\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\bÅ\u0001\u0010\u0013J\u0011\u0010Æ\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\bÆ\u0001\u0010\u0013J\u001b\u0010È\u0001\u001a\u00020\u00112\u0007\u0010\u0016\u001a\u00030Ç\u0001H\u0002¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u001c\u0010Ì\u0001\u001a\u00020\u00112\b\u0010Ë\u0001\u001a\u00030Ê\u0001H\u0002¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u001b\u0010Î\u0001\u001a\u00020\u00112\u0007\u0010\u0016\u001a\u00030Ç\u0001H\u0002¢\u0006\u0006\bÎ\u0001\u0010É\u0001J\u0012\u0010Ï\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0012\u0010Ñ\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\bÑ\u0001\u0010Ð\u0001J\u0019\u0010Ò\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0005\bÒ\u0001\u00101J\u0019\u0010Ó\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0005\bÓ\u0001\u00101R\u0017\u0010Ö\u0001\u001a\u00020\u001c8\u0002XD¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0017\u0010Ø\u0001\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\b×\u0001\u0010«\u0001R\u0018\u0010Ü\u0001\u001a\u00030Ù\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001b\u0010ß\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010à\u0001R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010æ\u0001R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bç\u0001\u0010Õ\u0001R\u001a\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001a\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001a\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u001c\u0010ñ\u0001\u001a\u0005\u0018\u00010î\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u001c\u0010õ\u0001\u001a\u0005\u0018\u00010ò\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R\u0019\u0010÷\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bö\u0001\u0010\u0001R\u0019\u0010ù\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bø\u0001\u0010\u0001R\u0019\u0010û\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bú\u0001\u0010\u0001R\u0019\u0010ý\u0001\u001a\u00020[8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bü\u0001\u0010±\u0001R(\u0010ÿ\u0001\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bþ\u0001\u0010\u0001\u001a\u0006\bÿ\u0001\u0010Ð\u0001\"\u0005\b\u0002\u0010@R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0017\u0010\u0002\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010«\u0001R\u0016\u0010\u0002\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0007\n\u0005\bh\u0010«\u0001R\u0017\u0010\u0002\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010«\u0001R\u0017\u0010\u0002\u001a\u00020\u000b8\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010«\u0001R\u0018\u0010N\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Õ\u0001R\u001b\u0010\u0002\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010«\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010«\u0001R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001a\u0010\u0002\u001a\u00030\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0017\u0010 \u0002\u001a\u00020\u001a8\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010\u0001R\u0019\u0010¢\u0002\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010\u0001R\u001e\u0010¦\u0002\u001a\t\u0012\u0004\u0012\u00020\u001a0£\u00028\u0002X\u0004¢\u0006\b\n\u0006\b¤\u0002\u0010¥\u0002R \u0010§\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001a0£\u00028\u0002X\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¥\u0002R\u0018\u0010ª\u0002\u001a\u00030¨\u00028\u0002X\u0004¢\u0006\b\n\u0006\b±\u0001\u0010©\u0002R\u0019\u0010«\u0002\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u0001R\u0019\u0010¬\u0002\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010\u0001R\u001d\u0010±\u0002\u001a\b0­\u0002j\u0003`®\u00028\u0002X\u0004¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R\u0019\u0010²\u0002\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u0001R\u0018\u0010µ\u0002\u001a\u00030³\u00028\u0002X\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010´\u0002R\u001d\u0010·\u0002\u001a\b0­\u0002j\u0003`®\u00028\u0002X\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010°\u0002R\u001b\u0010¸\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010æ\u0001R\u001b\u0010»\u0002\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010º\u0002R\u0019\u0010¼\u0002\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u0001R\u001c\u0010À\u0002\u001a\u0005\u0018\u00010½\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u0019\u0010Á\u0002\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R,\u0010È\u0002\u001a\u0005\u0018\u00010Â\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010Ã\u0002\u001a\u0006\bÄ\u0002\u0010Å\u0002\"\u0006\bÆ\u0002\u0010Ç\u0002R\u001c\u0010Ê\u0002\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b°\u0001\u0010É\u0002R\u0019\u0010Ë\u0002\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u0001¨\u0006Ì\u0002"}, d2 = {"Lcom/transsion/shorttv/ui/widget/ShortTvVideoItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/transsion/player/orplayer/f;", "Landroid/view/View$OnClickListener;", "Landroidx/lifecycle/r;", "Lcom/transsion/shorttv/ui/widget/d;", "Lcom/transsion/subtitle_download/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Ljs/e;", "item", "Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment;", "fragment", "position", "", "videoLoadMore", "", "basePostId", "baseItemType", "isPayloads", "fromTrending", "setData", "(Ljs/e;Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;ZZ)V", "Lcom/transsion/player/orplayer/g;", "orPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "onPageSelected", "(Lcom/transsion/player/orplayer/g;Lcom/transsion/player/ui/ORPlayerView;Ljs/e;)V", "updateShortTvInfo", "onPageRelease", "(I)V", "width", "height", "onVideoSizeChanged", "(II)V", "updateLockState", "(Ljs/e;)V", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "pagerLayoutManager", "setPagerLayoutManager", "(Lcom/transsion/shorttv/base/pager/PagerLayoutManager;)V", "Landroid/widget/FrameLayout;", "getPlayerContainer", "()Landroid/widget/FrameLayout;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "getViewModel", "(Landroidx/fragment/app/FragmentActivity;)Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "hasWindowFocus", "onWindowFocusChanged", "(Z)V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/lifecycle/u;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "onStateChanged", "(Landroidx/lifecycle/u;Landroidx/lifecycle/Lifecycle$Event;)V", "onPlayerReset", "onMediaItemTransition", "reset", "app2Background", "pageFrom", "videoStartPrepare", "(Ljava/lang/String;)V", "url", "setVideoUrl", "onSetDataSource", "onRenderFirstFrame", "Lao/e;", "mediaSource", "onVideoStart", "(Lao/e;)V", "onPrepare", "onVideoPause", "", "progress", "onProgress", "(JLao/e;)V", "onLoadingBegin", "onLoadingEnd", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onLoopingStart", "onCompletion", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "showEpisodeListDialog", "getProgress", "()J", "remaining", "updateUnlockCountdownText$shortTvLib_release", "(Ljava/lang/Integer;)V", "updateUnlockCountdownText", "isAuto", "watchAdToUnlock$shortTvLib_release", "watchAdToUnlock", "onNetConnect", "onGetDubsInfo", "onAudioTrackChange", "Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;", "stDownloadTable", "onDownloading", "(ILcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "onComplete", "(Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "dbBean", "onFail", "(Ljava/lang/Exception;Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "T0", "Ljs/f;", "result", "U", "(Ljs/f;)V", "Z", "Y", "Q0", "isImmersive", "Y0", "w", "h", "Z0", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "ep", "Lcom/transsion/shorttv/bean/Subject;", "subject", "Lcom/transsion/shorttv/bean/ShortTVItem;", "I0", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/Subject;Lcom/transsion/shorttv/bean/ShortTVItem;Z)V", "b1", "V0", "(J)V", "max", "W0", "v0", "H0", "O0", "a0", "show", "setLoading", "view", "B0", "e0", "X", "L", "P0", "Lcom/transsion/shorttv/bean/Video;", "video", "I", "(Lcom/transsion/player/ui/ORPlayerView;Lcom/transsion/shorttv/bean/Video;)V", "R0", "S0", "K0", "W", "J", "(Landroid/view/View;Lcom/transsion/shorttv/bean/Subject;)V", "K", "J0", "V", "time", "Landroid/text/SpannableString;", "N", "(Ljava/lang/String;)Landroid/text/SpannableString;", "remainingMs", "U0", "O", "userId", "Q", "h0", "C0", "g0", "z0", "b0", "x0", "q0", "E0", "Lts/b;", "G0", "(Lts/b;)V", "Lcom/transsion/shorttv/bean/DubsInfo;", "info", "s0", "(Lcom/transsion/shorttv/bean/DubsInfo;)V", "S", "j0", "()Z", "i0", "o0", "k0", "a", "Ljava/lang/String;", "TAG", "b", "screenWidth", "Lms/k0;", "c", "Lms/k0;", "viewBinding", "d", "Ljs/e;", "data", "Lcom/transsion/shorttv/bean/Subject;", "shortTvInfo", "f", "Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment;", "g", "Ljava/lang/Boolean;", "Ljava/lang/Integer;", "i", "j", "Lcom/transsion/player/orplayer/g;", "k", "Lcom/transsion/player/ui/ORPlayerView;", "l", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "Landroid/view/GestureDetector;", "m", "Landroid/view/GestureDetector;", "gestureDetector", "Lss/c;", "n", "Lss/c;", "dotLayer", "o", "isClickPause", "p", "isHorizontalDragging", "q", "isPageHide", "r", "currentSaveProgress", "s", "isFirstPlayInSession", "setFirstPlayInSession", "Lcom/transsion/shorttv/ui/widget/c;", "t", "Lcom/transsion/shorttv/ui/widget/c;", "downloadGuideBubbleController", "u", "resImgLargeWidth", "resImgLargeHeight", "resImgSmallWidth", "x", "resImgSmallHeight", "y", "z", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "mShortTvViewModel", "Lws/a;", "A", "Lws/a;", "mShortTvSubViewModel", "B", "videoWidth", "C", "videoHeight", "Lcom/transsion/shorttv/subtitle/a;", "D", "Lcom/transsion/shorttv/subtitle/a;", "subtitleControl", "Landroidx/constraintlayout/widget/Group;", "E", "Landroidx/constraintlayout/widget/Group;", "groupContent", "F", "isOptimizeEnable", "G", "hasAd", "Landroidx/lifecycle/c0;", "H", "Landroidx/lifecycle/c0;", "observer", "favoriteObserver", "com/transsion/shorttv/ui/widget/ShortTvVideoItemView$d", "Lcom/transsion/shorttv/ui/widget/ShortTvVideoItemView$d;", "favoriteResultObserver", "isFirstFrame", "isPrepare", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "M", "Ljava/lang/Runnable;", "delayToastNetErrRunnable", "isLoading", "Landroid/os/Handler;", "Landroid/os/Handler;", "autoHideRightMenuHandle", "P", "autoHideRightMenuRunnable", "watchAdUnlockSeconds", "R", "Landroid/view/View;", "lockedView", "isEpisodeLocked", "Lcom/transsion/shorttv/ad/common/STCommonVideoAdHelper;", "T", "Lcom/transsion/shorttv/ad/common/STCommonVideoAdHelper;", "videoAdHelper", "isFreePreviewMode", "Lcom/transsion/shorttv/ui/widget/a1;", "Lcom/transsion/shorttv/ui/widget/a1;", "getCountdownController", "()Lcom/transsion/shorttv/ui/widget/a1;", "setCountdownController", "(Lcom/transsion/shorttv/ui/widget/a1;)V", "countdownController", "Lts/b;", "subDownloadBean", "hasSubDownloading", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvVideoItemView extends ConstraintLayout implements com.transsion.player.orplayer.f, View.OnClickListener, r, d, com.transsion.subtitle_download.a {
    private ws.a A;
    private int B;
    private int C;
    private com.transsion.shorttv.subtitle.a D;
    private Group E;
    private final boolean F;
    private boolean G;
    private final c0 H;
    private final c0 I;
    private final d J;
    private boolean K;
    private boolean L;
    private final Runnable M;
    /* access modifiers changed from: private */
    public boolean N;
    private final Handler O;
    private final Runnable P;
    private Integer Q;
    private View R;
    private boolean S;
    private STCommonVideoAdHelper T;
    private boolean U;
    private a1 V;
    private ts.b W;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f65718a;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f65719a0;

    /* renamed from: b  reason: collision with root package name */
    private final int f65720b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final k0 f65721c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public js.e f65722d;

    /* renamed from: e  reason: collision with root package name */
    private Subject f65723e;

    /* renamed from: f  reason: collision with root package name */
    private ShortTvDetailListFragment f65724f;

    /* renamed from: g  reason: collision with root package name */
    private Boolean f65725g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f65726h;

    /* renamed from: i  reason: collision with root package name */
    private String f65727i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public com.transsion.player.orplayer.g f65728j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public ORPlayerView f65729k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public PagerLayoutManager f65730l;

    /* renamed from: m  reason: collision with root package name */
    private GestureDetector f65731m;

    /* renamed from: n  reason: collision with root package name */
    private ss.c f65732n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f65733o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f65734p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f65735q;

    /* renamed from: r  reason: collision with root package name */
    private long f65736r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f65737s;

    /* renamed from: t  reason: collision with root package name */
    private c f65738t;

    /* renamed from: u  reason: collision with root package name */
    private final int f65739u;

    /* renamed from: v  reason: collision with root package name */
    private final int f65740v;

    /* renamed from: w  reason: collision with root package name */
    private final int f65741w;

    /* renamed from: x  reason: collision with root package name */
    private final int f65742x;

    /* renamed from: y  reason: collision with root package name */
    private String f65743y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public ShortTvViewModel f65744z;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f65745a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f65746b;

        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|24|25|26|27|28|29|30|31|32|33|35) */
        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|24|25|26|27|28|29|30|31|32|33|35) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0045 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x004d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0055 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x005d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0065 */
        static {
            /*
                androidx.lifecycle.Lifecycle$Event[] r0 = androidx.lifecycle.Lifecycle.Event.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                androidx.lifecycle.Lifecycle$Event r2 = androidx.lifecycle.Lifecycle.Event.ON_PAUSE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                androidx.lifecycle.Lifecycle$Event r3 = androidx.lifecycle.Lifecycle.Event.ON_RESUME     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                androidx.lifecycle.Lifecycle$Event r4 = androidx.lifecycle.Lifecycle.Event.ON_STOP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                androidx.lifecycle.Lifecycle$Event r5 = androidx.lifecycle.Lifecycle.Event.ON_START     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                androidx.lifecycle.Lifecycle$Event r6 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f65745a = r0
                com.transsion.shorttv.ad.AdLoadState[] r0 = com.transsion.shorttv.ad.AdLoadState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.shorttv.ad.AdLoadState r6 = com.transsion.shorttv.ad.AdLoadState.IDLE     // Catch:{ NoSuchFieldError -> 0x0045 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0045 }
                r0[r6] = r1     // Catch:{ NoSuchFieldError -> 0x0045 }
            L_0x0045:
                com.transsion.shorttv.ad.AdLoadState r1 = com.transsion.shorttv.ad.AdLoadState.LOADING     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                com.transsion.shorttv.ad.AdLoadState r1 = com.transsion.shorttv.ad.AdLoadState.FAILED     // Catch:{ NoSuchFieldError -> 0x0055 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0055 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0055 }
            L_0x0055:
                com.transsion.shorttv.ad.AdLoadState r1 = com.transsion.shorttv.ad.AdLoadState.CLOSED     // Catch:{ NoSuchFieldError -> 0x005d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005d }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x005d }
            L_0x005d:
                com.transsion.shorttv.ad.AdLoadState r1 = com.transsion.shorttv.ad.AdLoadState.DESTROYED     // Catch:{ NoSuchFieldError -> 0x0065 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0065 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0065 }
            L_0x0065:
                com.transsion.shorttv.ad.AdLoadState r1 = com.transsion.shorttv.ad.AdLoadState.SUCCEED     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                f65746b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.a.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class b implements c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f65747a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ qs.i f65748b;

        b(ShortTvVideoItemView shortTvVideoItemView, qs.i iVar) {
            this.f65747a = shortTvVideoItemView;
            this.f65748b = iVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v12, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.transsion.shorttv.bean.Subject} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onChanged(kotlin.Unit r4) {
            /*
                r3 = this;
                com.transsion.shorttv.ui.widget.ShortTvVideoItemView r4 = r3.f65747a
                r0 = 0
                r4.setLoading(r0)
                com.transsion.shorttv.ui.widget.ShortTvVideoItemView r4 = r3.f65747a
                com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r4.f65744z
                if (r4 == 0) goto L_0x0017
                androidx.lifecycle.b0 r4 = r4.l0()
                if (r4 == 0) goto L_0x0017
                r4.o(r3)
            L_0x0017:
                com.transsion.shorttv.ui.widget.ShortTvVideoItemView r4 = r3.f65747a
                com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r4.f65744z
                r0 = 0
                if (r4 == 0) goto L_0x0029
                androidx.lifecycle.b0 r4 = r4.l0()
                if (r4 == 0) goto L_0x0029
                r4.q(r0)
            L_0x0029:
                com.transsion.shorttv.ui.widget.ShortTvVideoItemView r4 = r3.f65747a
                com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r4.f65744z
                if (r4 == 0) goto L_0x003e
                androidx.lifecycle.LiveData r4 = r4.H0()
                if (r4 == 0) goto L_0x003e
                java.lang.Object r4 = r4.f()
                r0 = r4
                com.transsion.shorttv.bean.Subject r0 = (com.transsion.shorttv.bean.Subject) r0
            L_0x003e:
                if (r0 == 0) goto L_0x005d
                int r4 = r0.isPaid()
                r0 = 1
                if (r4 != r0) goto L_0x005d
                com.transsion.shorttv.ui.widget.ShortTvVideoItemView r4 = r3.f65747a
                com.transsion.player.orplayer.g r0 = r4.f65728j
                com.transsion.shorttv.ui.widget.ShortTvVideoItemView r1 = r3.f65747a
                com.transsion.player.ui.ORPlayerView r1 = r1.f65729k
                com.transsion.shorttv.ui.widget.ShortTvVideoItemView r2 = r3.f65747a
                js.e r2 = r2.f65722d
                r4.updateShortTvInfo(r0, r1, r2)
                goto L_0x0068
            L_0x005d:
                com.transsion.shorttv.ui.widget.ShortTvVideoItemView r4 = r3.f65747a
                qs.i r0 = r3.f65748b
                java.lang.String r0 = r0.getUserId()
                r4.Q(r0)
            L_0x0068:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.b.onChanged(kotlin.Unit):void");
        }
    }

    /* compiled from: source */
    public static final class c implements com.transsion.shorttv.order.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f65749a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Subject f65750b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f65751c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f65752d;

        c(ShortTvVideoItemView shortTvVideoItemView, Subject subject, int i11, String str) {
            this.f65749a = shortTvVideoItemView;
            this.f65750b = subject;
            this.f65751c = i11;
            this.f65752d = str;
        }

        /* access modifiers changed from: private */
        public static final Unit d(ShortTvVideoItemView shortTvVideoItemView, String str) {
            shortTvVideoItemView.Q(str);
            return Unit.f74408a;
        }

        public void a(String str, String str2) {
            String str3 = str;
            String str4 = str2;
            Intrinsics.h(str3, "errorCode");
            Intrinsics.h(str4, "errorMsg");
            b.a.a(this, str, str2);
            a.C0299a aVar = lg.a.f27369a;
            String access$getTAG$p = this.f65749a.f65718a;
            a.C0299a.l(aVar, access$getTAG$p, "callPayMethod onPayFail, errorCode=" + str3 + ", errorMsg=" + str4, false, 4, (Object) null);
            ss.b.f77083a.j(this.f65750b, this.f65751c, "fail", str4, str3, MediaItem.MUSIC_FLOAT_STATE_PLAY);
            ShortTvAlertDialog.a aVar2 = ShortTvAlertDialog.f65417e;
            String string = this.f65749a.getContext().getString(R$string.short_tv_pay_failed_title);
            Intrinsics.g(string, "getString(...)");
            String string2 = this.f65749a.getContext().getString(R$string.short_tv_pay_failed_message);
            Intrinsics.g(string2, "getString(...)");
            String string3 = this.f65749a.getContext().getString(R$string.short_tv_payment_retry);
            Intrinsics.g(string3, "getString(...)");
            ShortTvAlertDialog.a.b(aVar2, string, string2, string3, new y0(this.f65749a, this.f65752d), this.f65749a.getContext().getString(R$string.short_tv_payment_cancel), (Function0) null, 32, (Object) null).i0(this.f65749a.getContext(), "ShortTvAlertDialog");
        }

        public void b(GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity) {
            Integer num;
            String str;
            String str2;
            String orderStatus;
            GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity2 = getPaynicornOrderStatusRespEntity;
            b.a.b(this, getPaynicornOrderStatusRespEntity);
            a.C0299a aVar = lg.a.f27369a;
            String access$getTAG$p = this.f65749a.f65718a;
            a.C0299a.r(aVar, access$getTAG$p, new String[]{"callPayMethod onPurchase, orderStatus=" + getPaynicornOrderStatusRespEntity2}, false, 4, (Object) null);
            fs.b.f73077a.e(this.f65749a.getContext().getString(R$string.short_tv_pay_series_successfully));
            if (getPaynicornOrderStatusRespEntity2 == null || (orderStatus = getPaynicornOrderStatusRespEntity.getOrderStatus()) == null) {
                num = null;
            } else {
                num = StringsKt.v(orderStatus);
            }
            if (num != null && num.intValue() == 2) {
                ss.b.f77083a.j(this.f65750b, this.f65751c, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, "", "0", MediaItem.MUSIC_FLOAT_STATE_PLAY);
                ShortTvViewModel access$getMShortTvViewModel$p = this.f65749a.f65744z;
                if (access$getMShortTvViewModel$p != null) {
                    access$getMShortTvViewModel$p.R0(1);
                }
                ShortTvVideoItemView shortTvVideoItemView = this.f65749a;
                shortTvVideoItemView.updateShortTvInfo(shortTvVideoItemView.f65728j, this.f65749a.f65729k, this.f65749a.f65722d);
            } else if (num != null && num.intValue() == 3) {
                ss.b.f77083a.j(this.f65750b, this.f65751c, "cancel", "", "0", MediaItem.MUSIC_FLOAT_STATE_PLAY);
            } else {
                ss.b bVar = ss.b.f77083a;
                Subject subject = this.f65750b;
                int i11 = this.f65751c;
                if (getPaynicornOrderStatusRespEntity2 == null || (str = getPaynicornOrderStatusRespEntity.getDescription()) == null) {
                    str = "";
                }
                String str3 = str;
                if (num == null || (str2 = num.toString()) == null) {
                    str2 = TmcConstants.COLD_OPEN_TYPE;
                }
                bVar.j(subject, i11, "fail", str3, str2, MediaItem.MUSIC_FLOAT_STATE_PLAY);
            }
        }
    }

    /* compiled from: source */
    public static final class d implements c0 {

        /* renamed from: a  reason: collision with root package name */
        private js.f f65753a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f65754b;

        d(ShortTvVideoItemView shortTvVideoItemView) {
            this.f65754b = shortTvVideoItemView;
        }

        /* renamed from: a */
        public void onChanged(js.f fVar) {
            if (!Intrinsics.c(this.f65753a, fVar)) {
                this.f65754b.U(fVar);
            }
        }

        public final void b(js.f fVar) {
            this.f65753a = fVar;
        }
    }

    /* compiled from: source */
    public static final class e extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f65755a;

        e(ShortTvVideoItemView shortTvVideoItemView) {
            this.f65755a = shortTvVideoItemView;
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            this.f65755a.v0();
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* compiled from: source */
    public static final class f implements c.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f65756a;

        f(ShortTvVideoItemView shortTvVideoItemView) {
            this.f65756a = shortTvVideoItemView;
        }

        public qs.d a() {
            ShortTvViewModel access$getMShortTvViewModel$p = this.f65756a.f65744z;
            if (access$getMShortTvViewModel$p != null) {
                return access$getMShortTvViewModel$p.s0();
            }
            return null;
        }

        public String b() {
            ShortTVItem d11;
            Media video;
            Video video2;
            js.e access$getData$p = this.f65756a.f65722d;
            if (access$getData$p == null || (d11 = access$getData$p.d()) == null || (video = d11.getVideo()) == null || (video2 = video.getVideo()) == null) {
                return null;
            }
            return video2.getUrl();
        }

        public boolean c() {
            return this.f65756a.N;
        }

        public void d() {
            this.f65756a.P0();
        }
    }

    /* compiled from: source */
    public static final class h implements ExpandView.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f65763a;

        h(ShortTvVideoItemView shortTvVideoItemView) {
            this.f65763a = shortTvVideoItemView;
        }

        public void a(ExpandView expandView) {
            this.f65763a.P0();
        }

        public void b(ExpandView expandView) {
            this.f65763a.L();
        }
    }

    /* compiled from: source */
    public static final class i implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f65764a;

        i(ShortTvVideoItemView shortTvVideoItemView) {
            this.f65764a = shortTvVideoItemView;
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(drawable, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(dataSource, "dataSource");
            a.C0299a aVar = lg.a.f27369a;
            String access$getTAG$p = this.f65764a.f65718a;
            ShortTvVideoItemView shortTvVideoItemView = this.f65764a;
            a.C0299a.f(aVar, access$getTAG$p, "onResourceReady  " + shortTvVideoItemView, false, 4, (Object) null);
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            Intrinsics.h(target, "target");
            a.C0299a aVar = lg.a.f27369a;
            String access$getTAG$p = this.f65764a.f65718a;
            ShortTvVideoItemView shortTvVideoItemView = this.f65764a;
            a.C0299a.f(aVar, access$getTAG$p, "onLoadFailed  " + shortTvVideoItemView, false, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x01ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ShortTvVideoItemView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.h(r4, r0)
            r3.<init>(r4, r5, r6)
            java.lang.String r5 = "ShortTv-Imm"
            r3.f65718a = r5
            int r5 = com.blankj.utilcode.util.y.e()
            r3.f65720b = r5
            java.lang.String r5 = ""
            r3.f65743y = r5
            lr.a r6 = lr.a.f75628a
            boolean r6 = r6.c()
            r3.F = r6
            android.content.Context r6 = r3.getContext()
            int r0 = com.transsion.shorttv.R$layout.short_tv_layout_video_item_view
            android.view.View.inflate(r6, r0, r3)
            ms.k0 r6 = ms.k0.a(r3)
            java.lang.String r0 = "bind(...)"
            kotlin.jvm.internal.Intrinsics.g(r6, r0)
            r3.f65721c = r6
            androidx.appcompat.widget.AppCompatTextView r0 = r6.f75862y
            r0.setText(r5)
            int r5 = com.blankj.utilcode.util.d.c()
            androidx.constraintlayout.widget.ConstraintLayout r0 = r6.f75859v
            r1 = 0
            r0.setPadding(r1, r5, r1, r1)
            com.noober.background.view.BLTextView r0 = r6.H
            java.lang.String r1 = "tvWatchFreeCountdown"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto L_0x01b3
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            r2 = 1092616192(0x41200000, float:10.0)
            int r2 = com.blankj.utilcode.util.a0.a(r2)
            int r5 = r5 + r2
            r1.topMargin = r5
            r0.setLayoutParams(r1)
            androidx.appcompat.widget.AppCompatImageView r5 = r6.f75847j
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.f75863z
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.f75862y
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatImageView r5 = r6.f75851n
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatImageView r5 = r6.f75850m
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatImageView r5 = r6.f75849l
            r5.setOnClickListener(r3)
            com.google.android.material.imageview.ShapeableImageView r5 = r6.f75852o
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.B
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.E
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.A
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.f75860w
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.F
            r5.setOnClickListener(r3)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.D
            r5.setOnClickListener(r3)
            r5 = 1111490560(0x42400000, float:48.0)
            int r5 = com.blankj.utilcode.util.a0.a(r5)
            r3.f65739u = r5
            r5 = 1115684864(0x42800000, float:64.0)
            int r5 = com.blankj.utilcode.util.a0.a(r5)
            r3.f65740v = r5
            r5 = 1103101952(0x41c00000, float:24.0)
            int r5 = com.blankj.utilcode.util.a0.a(r5)
            r3.f65741w = r5
            r5 = 1107296256(0x42000000, float:32.0)
            int r5 = com.blankj.utilcode.util.a0.a(r5)
            r3.f65742x = r5
            lr.c r5 = lr.c.f75639a
            lr.b r5 = r5.b()
            lr.b$d r5 = r5.d()
            boolean r5 = r5.c()
            if (r5 == 0) goto L_0x00e7
            androidx.appcompat.widget.AppCompatImageView r5 = r6.f75851n
            java.lang.String r0 = "ivShare"
            kotlin.jvm.internal.Intrinsics.g(r5, r0)
            yr.b.b(r5)
            androidx.appcompat.widget.AppCompatTextView r5 = r6.f75863z
            java.lang.String r0 = "tvFavorite"
            kotlin.jvm.internal.Intrinsics.g(r5, r0)
            yr.b.b(r5)
            androidx.constraintlayout.widget.Group r5 = r6.f75844g
            kotlin.jvm.internal.Intrinsics.e(r5)
            goto L_0x00ec
        L_0x00e7:
            androidx.constraintlayout.widget.Group r5 = r6.f75845h
            kotlin.jvm.internal.Intrinsics.e(r5)
        L_0x00ec:
            r3.E = r5
            r3.Z(r4)
            r3.a0()
            com.transsion.shorttv.ui.widget.q0 r4 = new com.transsion.shorttv.ui.widget.q0
            r4.<init>(r3)
            r3.H = r4
            com.transsion.shorttv.ui.widget.r0 r4 = new com.transsion.shorttv.ui.widget.r0
            r4.<init>(r3)
            r3.I = r4
            com.transsion.shorttv.ui.widget.ShortTvVideoItemView$d r4 = new com.transsion.shorttv.ui.widget.ShortTvVideoItemView$d
            r4.<init>(r3)
            r3.J = r4
            com.transsion.shorttv.ui.widget.s0 r4 = new com.transsion.shorttv.ui.widget.s0
            r4.<init>(r3)
            r3.M = r4
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.myLooper()
            kotlin.jvm.internal.Intrinsics.e(r5)
            r4.<init>(r5)
            r3.O = r4
            com.transsion.shorttv.ui.widget.t0 r4 = new com.transsion.shorttv.ui.widget.t0
            r4.<init>(r3)
            r3.P = r4
            ur.a r4 = ur.a.f77324a
            java.lang.String r4 = "autoWatchAdCountDown"
            java.lang.String r5 = "ShortTvPlayerUnlockPlayScene"
            r6 = 0
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x013b }
            com.transsion.ad.scene.d r0 = com.transsion.ad.scene.d.f51562a     // Catch:{ all -> 0x013b }
            com.google.gson.JsonObject r5 = r0.b(r5)     // Catch:{ all -> 0x013b }
            if (r5 == 0) goto L_0x013d
            com.google.gson.JsonElement r4 = r5.get(r4)     // Catch:{ all -> 0x013b }
            goto L_0x013e
        L_0x013b:
            r4 = move-exception
            goto L_0x019d
        L_0x013d:
            r4 = r6
        L_0x013e:
            java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
            kotlin.reflect.KClass r5 = kotlin.jvm.internal.Reflection.b(r5)     // Catch:{ all -> 0x013b }
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.b(r0)     // Catch:{ all -> 0x013b }
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r5, r0)     // Catch:{ all -> 0x013b }
            if (r0 == 0) goto L_0x0157
            if (r4 == 0) goto L_0x0155
            r4.getAsString()     // Catch:{ all -> 0x013b }
        L_0x0155:
            r4 = r6
            goto L_0x0198
        L_0x0157:
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch:{ all -> 0x013b }
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.b(r0)     // Catch:{ all -> 0x013b }
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r5, r0)     // Catch:{ all -> 0x013b }
            if (r0 == 0) goto L_0x0174
            if (r4 == 0) goto L_0x016e
            int r4 = r4.getAsInt()     // Catch:{ all -> 0x013b }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x013b }
            goto L_0x016f
        L_0x016e:
            r4 = r6
        L_0x016f:
            boolean r5 = r4 instanceof java.lang.Integer     // Catch:{ all -> 0x013b }
            if (r5 != 0) goto L_0x0198
            goto L_0x0155
        L_0x0174:
            java.lang.Class r0 = java.lang.Long.TYPE     // Catch:{ all -> 0x013b }
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.b(r0)     // Catch:{ all -> 0x013b }
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r5, r0)     // Catch:{ all -> 0x013b }
            if (r0 == 0) goto L_0x0186
            if (r4 == 0) goto L_0x0155
            r4.getAsLong()     // Catch:{ all -> 0x013b }
            goto L_0x0155
        L_0x0186:
            java.lang.Class r0 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x013b }
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.b(r0)     // Catch:{ all -> 0x013b }
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r0)     // Catch:{ all -> 0x013b }
            if (r5 == 0) goto L_0x0155
            if (r4 == 0) goto L_0x0155
            r4.getAsBoolean()     // Catch:{ all -> 0x013b }
            goto L_0x0155
        L_0x0198:
            java.lang.Object r4 = kotlin.Result.m1constructorimpl(r4)     // Catch:{ all -> 0x013b }
            goto L_0x01a7
        L_0x019d:
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.m1constructorimpl(r4)
        L_0x01a7:
            java.lang.Throwable r5 = kotlin.Result.m4exceptionOrNullimpl(r4)
            if (r5 != 0) goto L_0x01ae
            r6 = r4
        L_0x01ae:
            java.lang.Integer r6 = (java.lang.Integer) r6
            r3.Q = r6
            return
        L_0x01b3:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r5 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* JADX WARNING: type inference failed for: r12v2, types: [com.transsion.player.orplayer.g] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit A0(com.transsion.shorttv.ui.widget.ShortTvVideoItemView r12, kotlin.jvm.internal.Ref.IntRef r13, com.transsion.shorttv.bean.ShortTVItem r14, com.transsion.shorttv.utils.ShortTvVideoCtrBean r15) {
        /*
            java.lang.String r0 = "clickItem"
            kotlin.jvm.internal.Intrinsics.h(r15, r0)
            r12.L()
            float r0 = r15.getContent()
            int r13 = r13.element
            float r13 = (float) r13
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r13 != 0) goto L_0x0016
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        L_0x0016:
            com.transsion.shorttv.utils.h r13 = com.transsion.shorttv.utils.h.f65860a
            com.tencent.mmkv.MMKV r13 = r13.d()
            float r1 = r15.getContent()
            int r1 = (int) r1
            java.lang.String r2 = "k_short_tv_resolution"
            r13.putInt(r2, r1)
            ms.k0 r13 = r12.f65721c
            androidx.appcompat.widget.AppCompatTextView r13 = r13.D
            int r1 = (int) r0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = "P"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r13.setText(r1)
            com.transsion.shorttv.bean.Media r13 = r14.getVideo()
            r14 = 0
            r1 = 0
            if (r13 == 0) goto L_0x013f
            java.util.List r13 = r13.getAddressList()
            if (r13 == 0) goto L_0x013f
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L_0x0053:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto L_0x007a
            java.lang.Object r2 = r13.next()
            r3 = r2
            com.transsion.shorttv.bean.Video r3 = (com.transsion.shorttv.bean.Video) r3
            java.lang.String r3 = r3.getResolution()
            if (r3 == 0) goto L_0x0071
            java.lang.Integer r3 = kotlin.text.StringsKt.v(r3)
            if (r3 == 0) goto L_0x0071
            int r3 = r3.intValue()
            goto L_0x0072
        L_0x0071:
            r3 = r1
        L_0x0072:
            float r4 = r15.getContent()
            int r4 = (int) r4
            if (r3 != r4) goto L_0x0053
            goto L_0x007b
        L_0x007a:
            r2 = r14
        L_0x007b:
            com.transsion.shorttv.bean.Video r2 = (com.transsion.shorttv.bean.Video) r2
            if (r2 == 0) goto L_0x013f
            ao.e r13 = new ao.e
            java.lang.String r4 = r2.getUrl()
            java.lang.String r3 = r2.getUrl()
            java.lang.String r11 = ""
            if (r3 != 0) goto L_0x008f
            r5 = r11
            goto L_0x0090
        L_0x008f:
            r5 = r3
        L_0x0090:
            js.e r3 = r12.f65722d
            if (r3 == 0) goto L_0x00a0
            com.transsion.shorttv.bean.ShortTVItem r3 = r3.d()
            if (r3 == 0) goto L_0x00a0
            int r3 = r3.getEp()
            r6 = r3
            goto L_0x00a1
        L_0x00a0:
            r6 = r1
        L_0x00a1:
            r9 = 24
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            com.transsion.player.orplayer.g r3 = r12.f65728j
            boolean r4 = r3 instanceof lo.f
            if (r4 == 0) goto L_0x00b3
            lo.f r3 = (lo.f) r3
            goto L_0x00b4
        L_0x00b3:
            r3 = r14
        L_0x00b4:
            if (r3 == 0) goto L_0x00c5
            java.util.Map r3 = r3.a()
            if (r3 == 0) goto L_0x00c5
            java.lang.String r4 = r13.e()
            boolean r3 = r3.containsKey(r4)
            goto L_0x00c6
        L_0x00c5:
            r3 = r1
        L_0x00c6:
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r5 = r12.f65718a
            float r15 = r15.getContent()
            js.e r6 = r12.f65722d
            if (r6 == 0) goto L_0x00e1
            com.transsion.shorttv.bean.ShortTVItem r6 = r6.d()
            if (r6 == 0) goto L_0x00e1
            int r6 = r6.getEp()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L_0x00e2
        L_0x00e1:
            r6 = r14
        L_0x00e2:
            java.lang.String r2 = r2.getUrl()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "resolution play, res:"
            r7.append(r8)
            r7.append(r15)
            java.lang.String r15 = ", EP:"
            r7.append(r15)
            r7.append(r6)
            java.lang.String r15 = ", inList:"
            r7.append(r15)
            r7.append(r3)
            java.lang.String r15 = ", url:"
            r7.append(r15)
            r7.append(r2)
            java.lang.String r6 = r7.toString()
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            com.transsion.player.orplayer.g r15 = r12.f65728j
            if (r15 == 0) goto L_0x011e
            long r4 = r15.getCurrentPosition()
            goto L_0x0120
        L_0x011e:
            r4 = 0
        L_0x0120:
            if (r3 != 0) goto L_0x0130
            com.transsion.player.orplayer.g r15 = r12.f65728j
            if (r15 == 0) goto L_0x0129
            r15.addDataSource(r13)
        L_0x0129:
            com.transsion.player.orplayer.g r15 = r12.f65728j
            if (r15 == 0) goto L_0x0130
            r15.prepare()
        L_0x0130:
            com.transsion.player.orplayer.g r15 = r12.f65728j
            if (r15 == 0) goto L_0x013f
            java.lang.String r13 = r13.e()
            if (r13 != 0) goto L_0x013b
            goto L_0x013c
        L_0x013b:
            r11 = r13
        L_0x013c:
            r15.seekTo(r11, r4)
        L_0x013f:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r13 = r12.f65744z
            if (r13 == 0) goto L_0x0161
            java.lang.String r15 = java.lang.String.valueOf(r0)
            js.e r0 = r12.f65722d
            if (r0 == 0) goto L_0x0155
            com.transsion.shorttv.bean.ShortTVItem r0 = r0.d()
            if (r0 == 0) goto L_0x0155
            int r1 = r0.getEp()
        L_0x0155:
            com.transsion.player.orplayer.g r12 = r12.f65728j
            boolean r0 = r12 instanceof lo.f
            if (r0 == 0) goto L_0x015e
            r14 = r12
            lo.f r14 = (lo.f) r14
        L_0x015e:
            r13.W0(r15, r1, r14)
        L_0x0161:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.A0(com.transsion.shorttv.ui.widget.ShortTvVideoItemView, kotlin.jvm.internal.Ref$IntRef, com.transsion.shorttv.bean.ShortTVItem, com.transsion.shorttv.utils.ShortTvVideoCtrBean):kotlin.Unit");
    }

    private final void B0(View view) {
        LiveData H0;
        Subject subject;
        Integer num;
        k C0;
        String str;
        ShortTvViewModel shortTvViewModel = this.f65744z;
        if (shortTvViewModel != null && (H0 = shortTvViewModel.H0()) != null && (subject = (Subject) H0.f()) != null) {
            ss.b bVar = ss.b.f77083a;
            String subjectId = subject.getSubjectId();
            String ops = subject.getOps();
            js.e eVar = this.f65722d;
            String str2 = null;
            if (eVar != null) {
                num = Integer.valueOf(eVar.c());
            } else {
                num = null;
            }
            ss.b.n(bVar, subjectId, ops, num, (String) null, 8, (Object) null);
            ShortTvViewModel shortTvViewModel2 = this.f65744z;
            if (shortTvViewModel2 != null && (C0 = shortTvViewModel2.C0()) != null) {
                ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
                String subjectId2 = subject.getSubjectId();
                Subject subject2 = this.f65723e;
                if (subject2 != null) {
                    str2 = subject2.getTitle();
                }
                ShortTvDetailListFragment shortTvDetailListFragment2 = this.f65724f;
                if (shortTvDetailListFragment2 == null || (str = shortTvDetailListFragment2.getPageName()) == null) {
                    str = "";
                }
                C0.a(shortTvDetailListFragment, subjectId2, str2, str);
            }
        }
    }

    private final void C0() {
        boolean z10;
        a.C0299a.f(lg.a.f27369a, this.f65718a, "VideoSpeed, click", false, 4, (Object) null);
        P0();
        float f11 = com.transsion.shorttv.utils.h.f65860a.d().getFloat("k_short_tv_speed", 1.0f);
        for (ShortTvVideoCtrBean shortTvVideoCtrBean : l.b()) {
            if (shortTvVideoCtrBean.getContent() == f11) {
                z10 = true;
            } else {
                z10 = false;
            }
            shortTvVideoCtrBean.setSelect(z10);
        }
        AppCompatTextView appCompatTextView = this.f65721c.E;
        Intrinsics.g(appCompatTextView, "tvSpeed");
        l.c(appCompatTextView, l.b(), new l0(this, f11));
    }

    /* access modifiers changed from: private */
    public static final Unit D0(ShortTvVideoItemView shortTvVideoItemView, float f11, ShortTvVideoCtrBean shortTvVideoCtrBean) {
        String str;
        Intrinsics.h(shortTvVideoCtrBean, "clickItem");
        shortTvVideoItemView.L();
        float content = shortTvVideoCtrBean.getContent();
        if (f11 == content) {
            return Unit.f74408a;
        }
        com.transsion.shorttv.utils.h.f65860a.d().putFloat("k_short_tv_speed", content);
        int i11 = (int) content;
        if (((float) i11) == content) {
            str = String.valueOf(i11);
        } else {
            str = String.valueOf(content);
        }
        AppCompatTextView appCompatTextView = shortTvVideoItemView.f65721c.E;
        appCompatTextView.setText(str + "x");
        com.transsion.player.orplayer.g gVar = shortTvVideoItemView.f65728j;
        if (gVar != null) {
            gVar.setSpeed(content);
        }
        return Unit.f74408a;
    }

    private final void E0() {
        List list;
        b0 d11;
        if (!m.f34545a.e()) {
            fs.b.f73077a.e(Utils.a().getString(R$string.short_tv_no_network_toast));
            return;
        }
        ws.a aVar = this.A;
        if (aVar == null || (d11 = aVar.d()) == null) {
            list = null;
        } else {
            list = (List) d11.f();
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            fs.b.f73077a.e(Utils.a().getString(R$string.short_tv_no_error_content));
            return;
        }
        ShortTvLanguageSelectDialog shortTvLanguageSelectDialog = new ShortTvLanguageSelectDialog();
        shortTvLanguageSelectDialog.D0(2);
        shortTvLanguageSelectDialog.C0(new d0(this));
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null) {
            shortTvLanguageSelectDialog.j0(shortTvDetailListFragment, "ShortTvLanguageSelectDialog_Subtitle");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F0(ShortTvVideoItemView shortTvVideoItemView, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, WebConstants.FIELD_ITEM);
        if (Intrinsics.c(dubsInfo.getLanCode(), "off")) {
            com.transsion.shorttv.subtitle.a aVar = shortTvVideoItemView.D;
            if (aVar != null) {
                aVar.f();
            }
        } else {
            ts.b subInfo = dubsInfo.getSubInfo();
            if (subInfo != null) {
                shortTvVideoItemView.G0(subInfo);
            }
        }
        return Unit.f74408a;
    }

    private final void G0(ts.b bVar) {
        a.C0299a.f(lg.a.f27369a, this.f65718a, "onSubtitleSelect", false, 4, (Object) null);
        com.transsion.shorttv.utils.h.f65860a.d().putString("k_subtitle_language", bVar.a().getLanName());
        com.transsion.subtitle_download.utils.d.f67180a.b().putString("k_subtitle_select_lan", bVar.a().getLan());
        if (!bVar.b()) {
            S(bVar);
            return;
        }
        com.transsion.shorttv.subtitle.a aVar = this.D;
        if (aVar != null) {
            aVar.h(bVar);
        }
        this.W = null;
    }

    /* access modifiers changed from: private */
    public final void H0() {
        com.transsion.player.orplayer.g gVar;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65718a;
        js.e eVar = this.f65722d;
        com.transsion.player.orplayer.g gVar2 = this.f65728j;
        a.C0299a.f(aVar, str, "playVideo   data:" + eVar + "  orPlayer:" + gVar2, false, 4, (Object) null);
        if (this.f65728j != null && !js.l.b(this.f65722d) && this.f65728j != null && !js.l.b(this.f65722d)) {
            if (i0() || this.U) {
                com.transsion.player.orplayer.g gVar3 = this.f65728j;
                if (!(gVar3 == null || !gVar3.isComplete() || (gVar = this.f65728j) == null)) {
                    gVar.seekTo(0);
                }
                com.transsion.player.orplayer.g gVar4 = this.f65728j;
                if (gVar4 != null) {
                    gVar4.play();
                }
                a.C0299a.f(aVar, this.f65718a, "player- startplay    ", false, 4, (Object) null);
                return;
            }
            a.C0299a.f(aVar, this.f65718a, "player- no free now, show pay dialog", false, 4, (Object) null);
            setLoading(false);
            com.transsion.player.orplayer.g gVar5 = this.f65728j;
            if (gVar5 != null) {
                gVar5.pause();
            }
        }
    }

    private final void I(ORPlayerView oRPlayerView, Video video) {
        ViewParent parent = oRPlayerView.getParent();
        if (!Intrinsics.c(parent, this.f65721c.f75842e)) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(oRPlayerView);
            }
            this.f65721c.f75842e.addView(oRPlayerView, new FrameLayout.LayoutParams(-1, -1));
        }
        if (video != null) {
            Z0(video.getWidth(), video.getHeight());
        }
    }

    private final void I0(String str, Subject subject, ShortTVItem shortTVItem, boolean z10) {
        String str2;
        String format;
        String description;
        ExpandView expandView = this.f65721c.f75841d;
        expandView.setExpandListener(new h(this));
        if (shortTVItem == null || (description = shortTVItem.getDescription()) == null || description.length() <= 0) {
            str2 = subject.getDescription();
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = shortTVItem.getDescription();
        }
        if (str2 == null || str2.length() == 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            format = String.format("EP%s", Arrays.copyOf(new Object[]{str}, 1));
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.f74635a;
            format = String.format("EP%s | %s", Arrays.copyOf(new Object[]{str, str2}, 2));
        }
        Intrinsics.g(format, "format(...)");
        expandView.setTitle(format);
    }

    private final void J(View view, Subject subject) {
        List<Integer> list;
        View view2;
        View view3;
        View view4;
        if (subject == null || (list = subject.getUnlockType()) == null) {
            list = CollectionsKt.l();
        }
        boolean contains = list.contains(1);
        boolean contains2 = list.contains(2);
        View view5 = null;
        if (view != null) {
            view2 = view.findViewById(R$id.iv_lock_icon);
        } else {
            view2 = null;
        }
        if (view != null) {
            view3 = view.findViewById(R$id.btn_watch_ad_unlock);
        } else {
            view3 = null;
        }
        if (view != null) {
            view4 = view.findViewById(R$id.tv_buy_to_continue);
        } else {
            view4 = null;
        }
        if (view != null) {
            view5 = view.findViewById(R$id.container_series_info);
        }
        if (contains && contains2) {
            if (view2 != null) {
                yr.b.e(view2);
            }
            if (view3 != null) {
                yr.b.e(view3);
            }
            if (view4 != null) {
                yr.b.b(view4);
            }
            if (view5 != null) {
                yr.b.e(view5);
            }
        } else if (contains) {
            if (view2 != null) {
                yr.b.e(view2);
            }
            if (view3 != null) {
                yr.b.b(view3);
            }
            if (view4 != null) {
                yr.b.e(view4);
            }
            if (view5 != null) {
                yr.b.e(view5);
            }
        } else if (contains2) {
            if (view2 != null) {
                yr.b.e(view2);
            }
            if (view3 != null) {
                yr.b.e(view3);
            }
            if (view4 != null) {
                yr.b.b(view4);
            }
            if (view5 != null) {
                yr.b.b(view5);
            }
        } else {
            if (view2 != null) {
                yr.b.b(view2);
            }
            if (view3 != null) {
                yr.b.b(view3);
            }
            if (view4 != null) {
                yr.b.b(view4);
            }
            if (view5 != null) {
                yr.b.b(view5);
            }
        }
    }

    private final void J0() {
        int i11;
        LiveData H0;
        Subject subject;
        ShortTvViewModel shortTvViewModel = this.f65744z;
        if (shortTvViewModel == null || (H0 = shortTvViewModel.H0()) == null || (subject = (Subject) H0.f()) == null) {
            i11 = 0;
        } else {
            i11 = subject.getUnlockFrom();
        }
        if (i11 > 0) {
            this.U = true;
            String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 60), Integer.valueOf(i11 % 60)}, 2));
            Intrinsics.g(format, "format(...)");
            this.f65721c.H.setText(N(format));
            BLTextView bLTextView = this.f65721c.H;
            Intrinsics.g(bLTextView, "tvWatchFreeCountdown");
            yr.b.e(bLTextView);
        }
    }

    private final void K(View view, Subject subject) {
        List<Integer> list;
        View view2;
        View view3;
        View view4;
        if (subject == null || (list = subject.getUnlockType()) == null) {
            list = CollectionsKt.l();
        }
        View view5 = null;
        if (view != null) {
            view2 = view.findViewById(R$id.iv_lock_icon);
        } else {
            view2 = null;
        }
        if (view != null) {
            view3 = view.findViewById(R$id.btn_watch_ad_unlock);
        } else {
            view3 = null;
        }
        if (view != null) {
            view4 = view.findViewById(R$id.tv_buy_to_continue);
        } else {
            view4 = null;
        }
        if (view != null) {
            view5 = view.findViewById(R$id.container_series_info);
        }
        if (list.contains(1)) {
            if (view2 != null) {
                yr.b.e(view2);
            }
            if (view3 != null) {
                yr.b.b(view3);
            }
            if (view4 != null) {
                yr.b.e(view4);
            }
            if (view5 != null) {
                yr.b.e(view5);
            }
        } else if (list.contains(2)) {
            if (view2 != null) {
                yr.b.e(view2);
            }
            if (view3 != null) {
                yr.b.e(view3);
            }
            if (view4 != null) {
                yr.b.b(view4);
            }
            if (view5 != null) {
                yr.b.b(view5);
            }
        } else {
            if (view2 != null) {
                yr.b.b(view2);
            }
            if (view3 != null) {
                yr.b.b(view3);
            }
            if (view4 != null) {
                yr.b.b(view4);
            }
            if (view5 != null) {
                yr.b.b(view5);
            }
        }
    }

    private final void K0(js.e eVar) {
        Subject subject;
        FragmentActivity fragmentActivity;
        String str;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        boolean z10;
        List<Integer> unlockType;
        List<Integer> unlockType2;
        List<Integer> unlockType3;
        ShortTVItem d11;
        Media video;
        Cover cover;
        Cover cover2;
        AppCompatTextView appCompatTextView;
        Float f11;
        String str2;
        SkuInfo skuInfo;
        SkuInfo skuInfo2;
        String price;
        AppCompatTextView appCompatTextView2;
        String str3;
        LiveData H0;
        AppCompatTextView appCompatTextView3;
        View findViewById;
        int i11 = 0;
        if (this.R == null) {
            View inflate = this.f65721c.L.inflate();
            this.R = inflate;
            if (!(inflate == null || (findViewById = inflate.findViewById(R$id.btn_buy_full_series)) == null)) {
                findViewById.setOnClickListener(new y(this));
            }
        }
        View view = this.R;
        if (!(view == null || (appCompatTextView3 = (AppCompatTextView) view.findViewById(R$id.btn_watch_ad_unlock)) == null)) {
            appCompatTextView3.setOnClickListener(new z(this));
        }
        ShortTvViewModel shortTvViewModel = this.f65744z;
        String str4 = null;
        if (shortTvViewModel == null || (H0 = shortTvViewModel.H0()) == null) {
            subject = null;
        } else {
            subject = (Subject) H0.f();
        }
        View view2 = this.R;
        if (!(view2 == null || (appCompatTextView2 = (AppCompatTextView) view2.findViewById(R$id.tv_series_title)) == null)) {
            if (subject != null) {
                str3 = subject.getTitle();
            } else {
                str3 = null;
            }
            appCompatTextView2.setText(str3);
        }
        View view3 = this.R;
        if (!(view3 == null || (appCompatTextView = (AppCompatTextView) view3.findViewById(R$id.tv_series_price)) == null)) {
            if (subject == null || (skuInfo2 = subject.getSkuInfo()) == null || (price = skuInfo2.getPrice()) == null) {
                f11 = null;
            } else {
                f11 = StringsKt.t(price);
            }
            if (subject == null || (skuInfo = subject.getSkuInfo()) == null || (str2 = skuInfo.getCurrencySymbol()) == null) {
                str2 = "$";
            }
            if (f11 != null) {
                String format = String.format("From " + str2 + "%.2f", Arrays.copyOf(new Object[]{f11}, 1));
                Intrinsics.g(format, "format(...)");
                appCompatTextView.setText(format);
                yr.b.e(appCompatTextView);
            } else {
                yr.b.b(appCompatTextView);
            }
        }
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment == null || (fragmentActivity = shortTvDetailListFragment.getActivity()) == null) {
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
        }
        if (subject == null || (cover2 = subject.getCover()) == null) {
            str = null;
        } else {
            str = cover2.getUrl();
        }
        View view4 = this.R;
        if (view4 != null) {
            appCompatImageView = (AppCompatImageView) view4.findViewById(R$id.iv_series_cover);
        } else {
            appCompatImageView = null;
        }
        if (!(appCompatImageView == null || str == null || str.length() == 0 || fragmentActivity == null)) {
            ((RequestBuilder) Glide.with(fragmentActivity).load(str).centerCrop()).into((ImageView) appCompatImageView);
        }
        View view5 = this.R;
        if (view5 != null) {
            appCompatImageView2 = (AppCompatImageView) view5.findViewById(R$id.iv_blur_bg);
        } else {
            appCompatImageView2 = null;
        }
        if (!(eVar == null || (d11 = eVar.d()) == null || (video = d11.getVideo()) == null || (cover = video.getCover()) == null)) {
            str4 = cover.getUrl();
        }
        String str5 = str4;
        if (!(appCompatImageView2 == null || str5 == null || str5.length() == 0)) {
            com.transsion.shorttv.base.image.blurhash.e.d(com.transsion.shorttv.base.image.blurhash.e.f64998a, str5, 0, 0, new a0(appCompatImageView2), 6, (Object) null);
        }
        if (subject == null || subject.getMiniTvType() != 2) {
            J(this.R, subject);
        } else {
            K(this.R, subject);
        }
        View view6 = this.R;
        if (view6 != null) {
            yr.b.e(view6);
        }
        this.S = true;
        this.O.removeCallbacks(this.P);
        P0();
        if (!(subject == null || (unlockType3 = subject.getUnlockType()) == null || !unlockType3.contains(1))) {
            Group group = this.f65721c.f75846i;
            Intrinsics.g(group, "groupPayLockHide");
            yr.b.b(group);
        }
        V();
        if (subject == null || subject.getMiniTvType() != 2 || (unlockType2 = subject.getUnlockType()) == null || !unlockType2.contains(1)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (subject != null && (unlockType = subject.getUnlockType()) != null && unlockType.contains(2) && !z10) {
            R0();
        }
        ss.b bVar = ss.b.f77083a;
        js.e eVar2 = this.f65722d;
        if (eVar2 != null) {
            i11 = eVar2.c();
        }
        bVar.i(subject, i11);
    }

    /* access modifiers changed from: private */
    public final void L() {
        if (!this.S) {
            AppCompatImageView appCompatImageView = this.f65721c.f75849l;
            Intrinsics.g(appCompatImageView, "ivDownload");
            if (appCompatImageView.getVisibility() == 0) {
                this.O.removeCallbacks(this.P);
                this.O.postDelayed(this.P, 3000);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(ShortTvVideoItemView shortTvVideoItemView, View view) {
        shortTvVideoItemView.S0();
        shortTvVideoItemView.O();
    }

    /* access modifiers changed from: private */
    public static final void M(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.X();
    }

    /* access modifiers changed from: private */
    public static final void M0(ShortTvVideoItemView shortTvVideoItemView, View view) {
        shortTvVideoItemView.S0();
        watchAdToUnlock$shortTvLib_release$default(shortTvVideoItemView, false, 1, (Object) null);
    }

    private final SpannableString N(String str) {
        String string = getContext().getString(R$string.short_tv_watch_free_countdown, new Object[]{str});
        Intrinsics.g(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        int o02 = StringsKt.o0(string, str, 0, false, 6, (Object) null);
        if (o02 < 0) {
            return spannableString;
        }
        int length = str.length() + o02;
        int color = androidx.core.content.b.getColor(getContext(), R$color.short_tv_white_60);
        int color2 = androidx.core.content.b.getColor(getContext(), R$color.short_tv_white);
        if (o02 > 0) {
            spannableString.setSpan(new ForegroundColorSpan(color), 0, o02, 33);
        }
        spannableString.setSpan(new ForegroundColorSpan(color2), o02, length, 33);
        if (length < string.length()) {
            spannableString.setSpan(new ForegroundColorSpan(color), length, string.length(), 33);
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public static final Unit N0(AppCompatImageView appCompatImageView, BitmapDrawable bitmapDrawable) {
        Intrinsics.h(bitmapDrawable, "drawable");
        appCompatImageView.setImageDrawable(bitmapDrawable);
        return Unit.f74408a;
    }

    private final void O() {
        Subject subject;
        int i11;
        qs.i B0;
        ShortTvDetailListFragment shortTvDetailListFragment;
        LiveData H0;
        ss.b bVar = ss.b.f77083a;
        ShortTvViewModel shortTvViewModel = this.f65744z;
        if (shortTvViewModel == null || (H0 = shortTvViewModel.H0()) == null) {
            subject = null;
        } else {
            subject = (Subject) H0.f();
        }
        js.e eVar = this.f65722d;
        if (eVar != null) {
            i11 = eVar.c();
        } else {
            i11 = 0;
        }
        bVar.h(subject, i11, "minitv_pay", "");
        S0();
        ShortTvViewModel shortTvViewModel2 = this.f65744z;
        if (shortTvViewModel2 != null && (B0 = shortTvViewModel2.B0()) != null && (shortTvDetailListFragment = this.f65724f) != null) {
            if (B0.a()) {
                Q(B0.getUserId());
            } else {
                shortTvDetailListFragment.e1(B0, new e0(this, shortTvDetailListFragment, B0));
            }
        }
    }

    private final void O0() {
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.p1();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit P(ShortTvVideoItemView shortTvVideoItemView, ShortTvDetailListFragment shortTvDetailListFragment, qs.i iVar) {
        String e11;
        b0 l02;
        js.e eVar = shortTvVideoItemView.f65722d;
        if (eVar == null || (e11 = eVar.e()) == null) {
            return Unit.f74408a;
        }
        js.e eVar2 = shortTvVideoItemView.f65722d;
        if (eVar2 == null) {
            return Unit.f74408a;
        }
        int c11 = eVar2.c();
        b bVar = new b(shortTvVideoItemView, iVar);
        ShortTvViewModel shortTvViewModel = shortTvVideoItemView.f65744z;
        if (!(shortTvViewModel == null || (l02 = shortTvViewModel.l0()) == null)) {
            l02.j(shortTvDetailListFragment.getViewLifecycleOwner(), bVar);
        }
        shortTvVideoItemView.setLoading(true);
        ShortTvViewModel shortTvViewModel2 = shortTvVideoItemView.f65744z;
        if (shortTvViewModel2 != null) {
            shortTvViewModel2.T(e11, c11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void P0() {
        this.O.removeCallbacks(this.P);
        ShortTvViewModel shortTvViewModel = this.f65744z;
        if (shortTvViewModel != null) {
            shortTvViewModel.q1(true);
        }
    }

    /* access modifiers changed from: private */
    public final void Q(String str) {
        String str2;
        LiveData H0;
        Subject subject;
        String str3;
        int i11;
        if (!m.f34545a.e()) {
            fs.b.f73077a.e(Utils.a().getString(R$string.short_tv_no_network_toast));
            return;
        }
        if (str != null) {
            String str4 = null;
            if (str.length() > 0) {
                str2 = str;
            } else {
                str2 = null;
            }
            if (str2 != null) {
                ShortTvViewModel shortTvViewModel = this.f65744z;
                if (shortTvViewModel != null && (H0 = shortTvViewModel.H0()) != null && (subject = (Subject) H0.f()) != null) {
                    SkuInfo skuInfo = subject.getSkuInfo();
                    if (skuInfo == null) {
                        a.C0299a.l(lg.a.f27369a, this.f65718a, "callPayMethod failed, no sku info.", false, 4, (Object) null);
                        return;
                    }
                    String skuId = skuInfo.getSkuId();
                    if (skuId != null) {
                        if (skuId.length() > 0) {
                            str3 = skuId;
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            String subjectId = subject.getSubjectId();
                            if (subjectId != null) {
                                if (subjectId.length() > 0) {
                                    str4 = subjectId;
                                }
                                if (str4 != null) {
                                    js.e eVar = this.f65722d;
                                    if (eVar != null) {
                                        i11 = eVar.c();
                                    } else {
                                        i11 = 0;
                                    }
                                    int i12 = i11;
                                    com.transsion.shorttv.order.d dVar = com.transsion.shorttv.order.d.f65253a;
                                    Context context = getContext();
                                    CreatePaynicornOrderReqBean createPaynicornOrderReqBean = r3;
                                    CreatePaynicornOrderReqBean createPaynicornOrderReqBean2 = new CreatePaynicornOrderReqBean("MovieBox", str3, str2, (String) null, (String) null, (String) null, MapsKt.f(TuplesKt.a("subject_id", str4)), false, (EnumPayChannel) null, Sdk$SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, (DefaultConstructorMarker) null);
                                    c cVar = new c(this, subject, i12, str2);
                                    dVar.d(context, createPaynicornOrderReqBean, cVar);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    a.C0299a.l(lg.a.f27369a, this.f65718a, "callPayMethod failed, skuId is empty.", false, 4, (Object) null);
                    return;
                }
                return;
            }
        }
        a.C0299a.l(lg.a.f27369a, this.f65718a, "callPayMethod failed, userId is empty.", false, 4, (Object) null);
    }

    private final void Q0() {
        FragmentActivity activity;
        Window window;
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null && (activity = shortTvDetailListFragment.getActivity()) != null && (window = activity.getWindow()) != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsetsController a11 = window.getInsetsController();
                if (a11 != null) {
                    a11.show(WindowInsets.Type.statusBars());
                    return;
                }
                return;
            }
            window.clearFlags(1024);
            window.getDecorView().setSystemUiVisibility(256);
        }
    }

    /* access modifiers changed from: private */
    public static final void R(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.O0();
    }

    private final void R0() {
        a1 a1Var;
        S0();
        Integer num = this.Q;
        if (num == null || num.intValue() <= 0) {
            num = null;
        }
        updateUnlockCountdownText$shortTvLib_release(num);
        if (num != null && (a1Var = this.V) != null) {
            a1Var.a(num.intValue());
        }
    }

    private final void S(ts.b bVar) {
        if (this.f65719a0) {
            fs.b.f73077a.d(R$string.short_tv_subtitle_is_downloading);
        } else if (!m.f34545a.e()) {
            fs.b.f73077a.d(R$string.short_tv_no_network_toast);
        } else {
            b.a aVar = com.transsion.shorttv.subtitle.manager.b.f65297a;
            aVar.b().b(this);
            bVar.a().setStatus(2);
            this.f65719a0 = true;
            a.C0299a aVar2 = lg.a.f27369a;
            String str = this.f65718a;
            String simpleName = ShortTvVideoItemView.class.getSimpleName();
            String name = bVar.a().getName();
            int type = bVar.a().getType();
            String subtitleName = bVar.a().getSubtitleName();
            String resourceId = bVar.a().getResourceId();
            a.C0299a.f(aVar2, str, simpleName + " --> downloadSubtitle() --> 内置字幕列表，下载字幕，name = " + name + ", subtype = " + type + ",download subtitleName = " + subtitleName + ", subResourceId = " + resourceId + "~", false, 4, (Object) null);
            bVar.a().setAutoDownload(false);
            this.W = bVar;
            aVar.b().d(bVar);
        }
    }

    private final void S0() {
        a1 a1Var = this.V;
        if (a1Var != null) {
            a1Var.b();
        }
        updateUnlockCountdownText$shortTvLib_release((Integer) null);
    }

    /* access modifiers changed from: private */
    public static final void T(ShortTvVideoItemView shortTvVideoItemView, Boolean bool) {
        shortTvVideoItemView.T0();
    }

    private final void T0() {
        long j11;
        boolean z10;
        LiveData H0;
        Subject subject;
        ShortTVFavInfo shortTVFavInfo;
        LiveData H02;
        Subject subject2;
        ShortTVFavInfo shortTVFavInfo2;
        String favoriteNum;
        ShortTvViewModel shortTvViewModel = this.f65744z;
        if (shortTvViewModel == null || (H02 = shortTvViewModel.H0()) == null || (subject2 = (Subject) H02.f()) == null || (shortTVFavInfo2 = subject2.getShortTVFavInfo()) == null || (favoriteNum = shortTVFavInfo2.getFavoriteNum()) == null) {
            j11 = 0;
        } else {
            j11 = Long.parseLong(favoriteNum);
        }
        this.f65721c.f75863z.setText(ds.f.a(j11));
        AppCompatTextView appCompatTextView = this.f65721c.f75863z;
        ShortTvViewModel shortTvViewModel2 = this.f65744z;
        if (shortTvViewModel2 == null || (H0 = shortTvViewModel2.H0()) == null || (subject = (Subject) H0.f()) == null || (shortTVFavInfo = subject.getShortTVFavInfo()) == null) {
            z10 = false;
        } else {
            z10 = shortTVFavInfo.getHasFavorite();
        }
        appCompatTextView.setSelected(z10);
    }

    /* access modifiers changed from: private */
    public final void U(js.f fVar) {
        Integer num;
        if (fVar instanceof js.i) {
            num = Integer.valueOf(R$string.short_tv_error_load_failed);
        } else if (fVar instanceof js.h) {
            num = Integer.valueOf(R$string.short_tv_favorite_remove_toast);
        } else if (fVar instanceof js.g) {
            num = Integer.valueOf(R$string.short_tv_favorite_toast);
        } else {
            num = null;
        }
        if (num != null) {
            fs.b.f73077a.d(num.intValue());
        }
    }

    private final void U0(long j11) {
        long g11 = RangesKt.g(j11 / 1000, 0);
        long j12 = (long) 60;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(g11 / j12), Long.valueOf(g11 % j12)}, 2));
        Intrinsics.g(format, "format(...)");
        this.f65721c.H.setText(N(format));
    }

    private final void V() {
        this.U = false;
        BLTextView bLTextView = this.f65721c.H;
        Intrinsics.g(bLTextView, "tvWatchFreeCountdown");
        yr.b.b(bLTextView);
    }

    /* access modifiers changed from: private */
    public final void V0(long j11) {
        int i11 = (int) j11;
        this.f65721c.f75858u.setProgress(i11);
        this.f65721c.f75856s.setProgress(i11);
    }

    private final void W() {
        S0();
        V();
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.T;
        if (sTCommonVideoAdHelper != null) {
            STCommonVideoAdHelper.q(sTCommonVideoAdHelper, 0, 1, (Object) null);
        }
        this.T = null;
        this.S = false;
        View view = this.R;
        if (view != null) {
            yr.b.b(view);
        }
        Group group = this.f65721c.f75846i;
        Intrinsics.g(group, "groupPayLockHide");
        yr.b.e(group);
        L();
    }

    private final void W0(long j11) {
        int i11 = (int) j11;
        this.f65721c.f75858u.setMax(i11);
        this.f65721c.f75856s.setMax(i11);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65718a;
        a.C0299a.f(aVar, str, "updateProgressMax: " + j11 + "  : " + this, false, 4, (Object) null);
    }

    private final void X() {
        if (!this.S) {
            this.O.removeCallbacks(this.P);
            ShortTvViewModel shortTvViewModel = this.f65744z;
            if (shortTvViewModel != null) {
                shortTvViewModel.q1(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void X0(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvViewModel shortTvViewModel = shortTvVideoItemView.f65744z;
        if (shortTvViewModel != null) {
            shortTvViewModel.e1(false);
        }
    }

    private final void Y() {
        FragmentActivity activity;
        Window window;
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null && (activity = shortTvDetailListFragment.getActivity()) != null && (window = activity.getWindow()) != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsetsController a11 = window.getInsetsController();
                if (a11 != null) {
                    a11.hide(WindowInsets.Type.statusBars());
                    a11.setSystemBarsBehavior(2);
                    return;
                }
                return;
            }
            window.addFlags(1024);
            window.getDecorView().setSystemUiVisibility(1284);
        }
    }

    private final void Y0(boolean z10) {
        double d11;
        int c11 = y.c();
        if (z10) {
            d11 = 0.27d;
        } else if (this.G) {
            d11 = 0.4d;
        } else {
            d11 = 0.36d;
        }
        int i11 = (int) (((double) c11) * d11);
        FrameLayout frameLayout = this.f65721c.f75843f;
        Intrinsics.g(frameLayout, "flSubtitle");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.f9210k = -1;
            bVar.f9212l = 0;
            bVar.bottomMargin = i11;
            bVar.f9230u = -1;
            bVar.f9232v = 0;
            frameLayout.setLayoutParams(bVar);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    private final void Z(Context context) {
        this.f65731m = new GestureDetector(context, new e(this));
        e0();
    }

    private final void Z0(Integer num, Integer num2) {
        if (num != null && num2 != null && num.intValue() != 0) {
            if (!this.F) {
                FrameLayout frameLayout = this.f65721c.f75842e;
                Intrinsics.g(frameLayout, "flContainer");
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                    bVar.width = y.e();
                    bVar.height = (num2.intValue() * bVar.width) / num.intValue();
                    frameLayout.setLayoutParams(bVar);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            } else if (getWidth() <= 0 || getHeight() <= 0) {
                post(new m0(this, num, num2));
            } else {
                int width = getWidth();
                int height = getHeight();
                this.G = false;
                a0.a(54.0f);
                int a11 = a0.a(14.0f);
                a0.a(4.0f);
                if (num2.intValue() > num.intValue()) {
                    int a12 = a0.a(50.0f);
                    FrameLayout frameLayout2 = this.f65721c.f75842e;
                    Intrinsics.g(frameLayout2, "flContainer");
                    ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                    if (layoutParams2 != null) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                        bVar2.width = width;
                        bVar2.height = height - a12;
                        bVar2.H = 0.0f;
                        frameLayout2.setLayoutParams(bVar2);
                        com.transsion.player.orplayer.g gVar = this.f65728j;
                        if (gVar != null) {
                            gVar.setScaleMode(ScaleMode.SCALE_ASPECT_FILL);
                        }
                        LinearLayout linearLayout = this.f65721c.f75853p;
                        Intrinsics.g(linearLayout, "llCtr");
                        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                        if (layoutParams3 != null) {
                            ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
                            bVar3.f9212l = 0;
                            bVar3.f9210k = -1;
                            bVar3.bottomMargin = a11;
                            linearLayout.setLayoutParams(bVar3);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                FrameLayout frameLayout3 = this.f65721c.f75842e;
                Intrinsics.g(frameLayout3, "flContainer");
                ViewGroup.LayoutParams layoutParams4 = frameLayout3.getLayoutParams();
                if (layoutParams4 != null) {
                    ConstraintLayout.b bVar4 = (ConstraintLayout.b) layoutParams4;
                    bVar4.width = width;
                    bVar4.height = (num2.intValue() * width) / num.intValue();
                    bVar4.H = 0.5f;
                    frameLayout3.setLayoutParams(bVar4);
                    com.transsion.player.orplayer.g gVar2 = this.f65728j;
                    if (gVar2 != null) {
                        gVar2.setScaleMode(ScaleMode.SCALE_ASPECT_FIT);
                    }
                    LinearLayout linearLayout2 = this.f65721c.f75853p;
                    Intrinsics.g(linearLayout2, "llCtr");
                    ViewGroup.LayoutParams layoutParams5 = linearLayout2.getLayoutParams();
                    if (layoutParams5 != null) {
                        ConstraintLayout.b bVar5 = (ConstraintLayout.b) layoutParams5;
                        bVar5.f9212l = 0;
                        bVar5.f9210k = -1;
                        bVar5.bottomMargin = a11;
                        linearLayout2.setLayoutParams(bVar5);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
    }

    private final void a0() {
        LinearLayout linearLayout = this.f65721c.f75854q;
        Intrinsics.g(linearLayout, "llDownloadGuideBubble");
        this.f65738t = new c(linearLayout, new f(this));
    }

    /* access modifiers changed from: private */
    public static final void a1(ShortTvVideoItemView shortTvVideoItemView, Integer num, Integer num2) {
        shortTvVideoItemView.Z0(num, num2);
    }

    private final void b0() {
        DubsInfoData dubsInfoData;
        boolean z10;
        FragmentActivity activity;
        js.e eVar;
        LiveData H0;
        Subject subject;
        List<DubsInfo> list;
        List<DubsInfo> dubs;
        String str;
        LiveData H02;
        Subject subject2;
        int i11;
        List<DubsInfo> dubs2;
        Collection dubs3;
        LiveData Z;
        a.C0299a aVar = lg.a.f27369a;
        boolean z11 = false;
        a.C0299a.f(aVar, this.f65718a, "initLanguage", false, 4, (Object) null);
        if (this.F) {
            SimpleSubtitleView simpleSubtitleView = this.f65721c.K;
            simpleSubtitleView.setTextSize(2, 24.0f);
            simpleSubtitleView.setTypeface(Typeface.create("sans-serif-medium", 0));
            simpleSubtitleView.setShadowLayer(4.0f, 0.0f, 2.0f, Color.parseColor("#CC000000"));
            simpleSubtitleView.setGravity(17);
        } else {
            SimpleSubtitleView simpleSubtitleView2 = this.f65721c.K;
            simpleSubtitleView2.setTextSize(2, 16.0f);
            simpleSubtitleView2.setTypeface(Typeface.DEFAULT);
            simpleSubtitleView2.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
        ShortTvViewModel shortTvViewModel = this.f65744z;
        String str2 = null;
        if (shortTvViewModel == null || (Z = shortTvViewModel.Z()) == null) {
            dubsInfoData = null;
        } else {
            dubsInfoData = (DubsInfoData) Z.f();
        }
        if (dubsInfoData == null || (dubs3 = dubsInfoData.getDubs()) == null || dubs3.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (this.F) {
            AppCompatTextView appCompatTextView = this.f65721c.A;
            Intrinsics.g(appCompatTextView, "tvLanguage");
            yr.b.b(appCompatTextView);
            if (z10) {
                if (dubsInfoData == null || (dubs2 = dubsInfoData.getDubs()) == null) {
                    i11 = 0;
                } else {
                    i11 = dubs2.size();
                }
                if (i11 > 1) {
                    AppCompatTextView appCompatTextView2 = this.f65721c.f75860w;
                    Intrinsics.g(appCompatTextView2, "tvAudio");
                    yr.b.e(appCompatTextView2);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f65721c.f75860w;
            Intrinsics.g(appCompatTextView3, "tvAudio");
            yr.b.b(appCompatTextView3);
        } else {
            AppCompatTextView appCompatTextView4 = this.f65721c.A;
            Intrinsics.g(appCompatTextView4, "tvLanguage");
            yr.b.e(appCompatTextView4);
            if (z10) {
                String str3 = this.f65718a;
                if (dubsInfoData != null) {
                    list = dubsInfoData.getDubs();
                } else {
                    list = null;
                }
                a.C0299a.f(aVar, str3, "initLanguage--- hasDubs :" + list, false, 4, (Object) null);
                this.f65721c.A.setSelected(true);
                if (dubsInfoData != null && (dubs = dubsInfoData.getDubs()) != null) {
                    for (DubsInfo dubsInfo : dubs) {
                        String subjectId = dubsInfo.getSubjectId();
                        ShortTvViewModel shortTvViewModel2 = this.f65744z;
                        if (shortTvViewModel2 == null || (H02 = shortTvViewModel2.H0()) == null || (subject2 = (Subject) H02.f()) == null) {
                            str = null;
                        } else {
                            str = subject2.getSubjectId();
                        }
                        if (Intrinsics.c(subjectId, str)) {
                            this.f65721c.A.setText(dubsInfo.getLanName());
                        }
                    }
                    return;
                }
                return;
            }
        }
        js.e eVar2 = this.f65722d;
        if (eVar2 != null && eVar2.c() == 0) {
            z11 = true;
        }
        if (z11) {
            a.C0299a.f(aVar, this.f65718a, "预告片没有字幕，不处理", false, 4, (Object) null);
            return;
        }
        a.C0299a.f(aVar, this.f65718a, ">>>>>>>--------------------initLanguage subtitle, position:" + this.f65726h, false, 4, (Object) null);
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null && (activity = shortTvDetailListFragment.getActivity()) != null && !activity.isDestroyed() && !activity.isFinishing() && (eVar = this.f65722d) != null) {
            com.transsion.shorttv.subtitle.a aVar2 = this.D;
            if (aVar2 != null) {
                aVar2.onDestroy();
            }
            a.C0748a aVar3 = com.transsion.shorttv.subtitle.a.f65282a;
            k0 k0Var = this.f65721c;
            ShortTvViewModel shortTvViewModel3 = this.f65744z;
            if (!(shortTvViewModel3 == null || (H0 = shortTvViewModel3.H0()) == null || (subject = (Subject) H0.f()) == null)) {
                str2 = subject.getOps();
            }
            com.transsion.shorttv.subtitle.a a11 = aVar3.a(activity, k0Var, shortTvViewModel3, eVar, str2);
            a11.e();
            a11.a(new b0(this));
            a11.b(new c0(this));
            this.D = a11;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0071  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void b1(js.e r13) {
        /*
            r12 = this;
            r0 = 1
            r1 = 0
            r12.V0(r1)
            if (r13 == 0) goto L_0x0045
            int r1 = r13.c()
            if (r1 != 0) goto L_0x0020
            ms.k0 r0 = r12.f65721c
            com.transsion.shorttv.base.widget.TnTextView r0 = r0.G
            android.content.Context r1 = r12.getContext()
            int r2 = com.transsion.shorttv.R$string.short_tv_trailer
            java.lang.String r1 = r1.getString(r2)
            r0.setText(r1)
            goto L_0x0045
        L_0x0020:
            ms.k0 r2 = r12.f65721c
            com.transsion.shorttv.base.widget.TnTextView r2 = r2.G
            kotlin.jvm.internal.StringCompanionObject r3 = kotlin.jvm.internal.StringCompanionObject.f74635a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r1 = com.transsion.shorttv.utils.i.e(r1)
            java.lang.Object[] r3 = new java.lang.Object[r0]
            r4 = 0
            r3[r4] = r1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r1 = "EP%s"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            java.lang.String r1 = "format(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            r2.setText(r0)
        L_0x0045:
            r0 = 0
            if (r13 == 0) goto L_0x00d6
            com.transsion.shorttv.bean.ShortTVItem r13 = r13.d()
            if (r13 == 0) goto L_0x00d6
            com.transsion.shorttv.bean.Media r13 = r13.getVideo()
            if (r13 == 0) goto L_0x00d6
            com.transsion.shorttv.bean.FirstFrame r1 = r13.getFirstFrame()
            if (r1 == 0) goto L_0x0063
            java.lang.String r1 = r1.getUrl()
            if (r1 != 0) goto L_0x0061
            goto L_0x0063
        L_0x0061:
            r3 = r1
            goto L_0x006f
        L_0x0063:
            com.transsion.shorttv.bean.Cover r13 = r13.getCover()
            if (r13 == 0) goto L_0x006e
            java.lang.String r1 = r13.getUrl()
            goto L_0x0061
        L_0x006e:
            r3 = r0
        L_0x006f:
            if (r3 == 0) goto L_0x00d6
            as.b$a r2 = as.b.f64415a
            int r5 = r12.f65720b
            r10 = 120(0x78, float:1.68E-43)
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r4 = r5
            java.lang.String r13 = as.b.a.e(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            ms.k0 r0 = r12.f65721c
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f75848k
            java.lang.Object r0 = r0.getTag()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r13, r0)
            if (r0 == 0) goto L_0x0090
            return
        L_0x0090:
            com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment r0 = r12.f65724f
            if (r0 == 0) goto L_0x00dd
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 != 0) goto L_0x009b
            goto L_0x00dd
        L_0x009b:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = r12.f65718a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "into  "
            r3.append(r4)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            ms.k0 r1 = r12.f65721c
            androidx.appcompat.widget.AppCompatImageView r1 = r1.f75848k
            r1.setTag(r13)
            com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with((androidx.fragment.app.FragmentActivity) r0)
            com.bumptech.glide.RequestBuilder r13 = r0.load((java.lang.String) r13)
            com.transsion.shorttv.ui.widget.ShortTvVideoItemView$i r0 = new com.transsion.shorttv.ui.widget.ShortTvVideoItemView$i
            r0.<init>(r12)
            com.bumptech.glide.RequestBuilder r13 = r13.addListener(r0)
            ms.k0 r0 = r12.f65721c
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f75848k
            r13.into((android.widget.ImageView) r0)
            goto L_0x00dd
        L_0x00d6:
            ms.k0 r13 = r12.f65721c
            androidx.appcompat.widget.AppCompatImageView r13 = r13.f75848k
            r13.setImageDrawable(r0)
        L_0x00dd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.b1(js.e):void");
    }

    /* access modifiers changed from: private */
    public static final Unit c0(ShortTvVideoItemView shortTvVideoItemView, boolean z10) {
        DubsInfoData dubsInfoData;
        Collection dubs;
        LiveData Z;
        int i11;
        if (shortTvVideoItemView.F) {
            AppCompatTextView appCompatTextView = shortTvVideoItemView.f65721c.F;
            Intrinsics.g(appCompatTextView, "tvSubtitles");
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            appCompatTextView.setVisibility(i11);
        } else {
            ShortTvViewModel shortTvViewModel = shortTvVideoItemView.f65744z;
            if (shortTvViewModel == null || (Z = shortTvViewModel.Z()) == null) {
                dubsInfoData = null;
            } else {
                dubsInfoData = (DubsInfoData) Z.f();
            }
            if (dubsInfoData != null && (dubs = dubsInfoData.getDubs()) != null && !dubs.isEmpty()) {
                return Unit.f74408a;
            }
            shortTvVideoItemView.f65721c.A.setSelected(z10);
            if (!z10) {
                shortTvVideoItemView.f65721c.A.setText(Utils.a().getString(R$string.short_tv_language));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit c1(ShortTvVideoItemView shortTvVideoItemView, FragmentActivity fragmentActivity, Subject subject, int i11, AppCompatTextView appCompatTextView, js.e eVar, boolean z10, String str, String str2) {
        Intrinsics.h(str, "errorCode");
        Intrinsics.h(str2, "errorMessage");
        if (z10) {
            STCommonVideoAdHelper sTCommonVideoAdHelper = shortTvVideoItemView.T;
            if (sTCommonVideoAdHelper != null) {
                sTCommonVideoAdHelper.u(fragmentActivity, new j0(shortTvVideoItemView, eVar), new k0(shortTvVideoItemView, subject, i11, eVar, appCompatTextView));
            }
        } else {
            ss.b.f77083a.l(subject, i11, "fail", str2, str, MediaItem.MUSIC_FLOAT_STATE_PLAY);
            fs.b.f73077a.d(R$string.short_tv_ad_unlocked_get_ad_failed);
            shortTvVideoItemView.T = null;
            if (appCompatTextView != null) {
                appCompatTextView.setEnabled(true);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d0(ShortTvVideoItemView shortTvVideoItemView, ts.b bVar) {
        String str;
        SubtitleDownloadTable a11;
        if (!shortTvVideoItemView.F) {
            AppCompatTextView appCompatTextView = shortTvVideoItemView.f65721c.A;
            if (bVar == null || (a11 = bVar.a()) == null) {
                str = null;
            } else {
                str = a11.getLanName();
            }
            appCompatTextView.setText(str);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ae  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit d1(com.transsion.shorttv.ui.widget.ShortTvVideoItemView r5, js.e r6) {
        /*
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r5.f65744z
            if (r0 == 0) goto L_0x00c4
            androidx.lifecycle.LiveData r0 = r0.H0()
            if (r0 == 0) goto L_0x00c4
            java.lang.Object r0 = r0.f()
            com.transsion.shorttv.bean.Subject r0 = (com.transsion.shorttv.bean.Subject) r0
            if (r0 != 0) goto L_0x0014
            goto L_0x00c4
        L_0x0014:
            if (r6 == 0) goto L_0x00b4
            com.transsion.shorttv.bean.ShortTVItem r6 = r6.d()
            if (r6 == 0) goto L_0x00b4
            ur.a r1 = ur.a.f77324a
            java.lang.String r1 = "unlockEpCount"
            java.lang.String r2 = "ShortTvPlayerUnlockPlayScene"
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch:{ all -> 0x0032 }
            com.transsion.ad.scene.d r4 = com.transsion.ad.scene.d.f51562a     // Catch:{ all -> 0x0032 }
            com.google.gson.JsonObject r2 = r4.b(r2)     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x0034
            com.google.gson.JsonElement r1 = r2.get(r1)     // Catch:{ all -> 0x0032 }
            goto L_0x0035
        L_0x0032:
            r1 = move-exception
            goto L_0x0094
        L_0x0034:
            r1 = r3
        L_0x0035:
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.b(r2)     // Catch:{ all -> 0x0032 }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            kotlin.reflect.KClass r4 = kotlin.jvm.internal.Reflection.b(r4)     // Catch:{ all -> 0x0032 }
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r2, r4)     // Catch:{ all -> 0x0032 }
            if (r4 == 0) goto L_0x004e
            if (r1 == 0) goto L_0x004c
            r1.getAsString()     // Catch:{ all -> 0x0032 }
        L_0x004c:
            r1 = r3
            goto L_0x008f
        L_0x004e:
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0032 }
            kotlin.reflect.KClass r4 = kotlin.jvm.internal.Reflection.b(r4)     // Catch:{ all -> 0x0032 }
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r2, r4)     // Catch:{ all -> 0x0032 }
            if (r4 == 0) goto L_0x006b
            if (r1 == 0) goto L_0x0065
            int r1 = r1.getAsInt()     // Catch:{ all -> 0x0032 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0032 }
            goto L_0x0066
        L_0x0065:
            r1 = r3
        L_0x0066:
            boolean r2 = r1 instanceof java.lang.Integer     // Catch:{ all -> 0x0032 }
            if (r2 != 0) goto L_0x008f
            goto L_0x004c
        L_0x006b:
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch:{ all -> 0x0032 }
            kotlin.reflect.KClass r4 = kotlin.jvm.internal.Reflection.b(r4)     // Catch:{ all -> 0x0032 }
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r2, r4)     // Catch:{ all -> 0x0032 }
            if (r4 == 0) goto L_0x007d
            if (r1 == 0) goto L_0x004c
            r1.getAsLong()     // Catch:{ all -> 0x0032 }
            goto L_0x004c
        L_0x007d:
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0032 }
            kotlin.reflect.KClass r4 = kotlin.jvm.internal.Reflection.b(r4)     // Catch:{ all -> 0x0032 }
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r4)     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x004c
            if (r1 == 0) goto L_0x004c
            r1.getAsBoolean()     // Catch:{ all -> 0x0032 }
            goto L_0x004c
        L_0x008f:
            java.lang.Object r1 = kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x0032 }
            goto L_0x009e
        L_0x0094:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.a(r1)
            java.lang.Object r1 = kotlin.Result.m1constructorimpl(r1)
        L_0x009e:
            java.lang.Throwable r2 = kotlin.Result.m4exceptionOrNullimpl(r1)
            if (r2 != 0) goto L_0x00a5
            r3 = r1
        L_0x00a5:
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L_0x00ae
            int r1 = r3.intValue()
            goto L_0x00af
        L_0x00ae:
            r1 = 1
        L_0x00af:
            zr.b r2 = zr.b.f77580a
            r2.g(r0, r6, r1)
        L_0x00b4:
            java.lang.String r6 = r0.getSubjectId()
            if (r6 == 0) goto L_0x00c1
            com.transsion.shorttv.viewmodel.ShortTvViewModel r5 = r5.f65744z
            if (r5 == 0) goto L_0x00c1
            r5.a1(r6)
        L_0x00c1:
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        L_0x00c4:
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.d1(com.transsion.shorttv.ui.widget.ShortTvVideoItemView, js.e):kotlin.Unit");
    }

    private final void e0() {
        new com.transsion.shorttv.base.widget.e(getContext(), this.f65721c.J).r(new g(this));
        this.f65721c.f75858u.setOnTouchListener(new n0());
    }

    /* access modifiers changed from: private */
    public static final Unit e1(ShortTvVideoItemView shortTvVideoItemView, Subject subject, int i11, js.e eVar, AppCompatTextView appCompatTextView, boolean z10) {
        shortTvVideoItemView.T = null;
        if (z10) {
            ss.b.f77083a.l(subject, i11, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, "", "0", MediaItem.MUSIC_FLOAT_STATE_PLAY);
            shortTvVideoItemView.updateShortTvInfo(shortTvVideoItemView.f65728j, shortTvVideoItemView.f65729k, eVar);
            if (eVar != null) {
                shortTvVideoItemView.o0(eVar);
            }
            fs.b.f73077a.d(R$string.short_tv_locked_episode_unlocked);
        } else {
            ss.b.f77083a.l(subject, i11, "cancel", "", "0", MediaItem.MUSIC_FLOAT_STATE_PLAY);
        }
        if (appCompatTextView != null) {
            appCompatTextView.setEnabled(true);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final boolean f0(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        if (r2 == null) goto L_0x003a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void g0() {
        /*
            r12 = this;
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r12.f65744z
            r1 = 0
            if (r0 == 0) goto L_0x003a
            androidx.lifecycle.b0 r0 = r0.a0()
            if (r0 == 0) goto L_0x003a
            java.lang.Object r0 = r0.f()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x003a
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0019:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0035
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.shorttv.bean.ShortTVItem r3 = (com.transsion.shorttv.bean.ShortTVItem) r3
            js.e r4 = r12.f65722d
            if (r4 == 0) goto L_0x0019
            int r3 = r3.getEp()
            int r4 = r4.c()
            if (r3 != r4) goto L_0x0019
            goto L_0x0036
        L_0x0035:
            r2 = r1
        L_0x0036:
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            if (r2 != 0) goto L_0x0044
        L_0x003a:
            js.e r0 = r12.f65722d
            if (r0 == 0) goto L_0x0043
            com.transsion.shorttv.bean.ShortTVItem r2 = r0.d()
            goto L_0x0044
        L_0x0043:
            r2 = r1
        L_0x0044:
            if (r2 == 0) goto L_0x0050
            com.transsion.shorttv.bean.Media r0 = r2.getVideo()
            if (r0 == 0) goto L_0x0050
            java.util.List r1 = r0.getAddressList()
        L_0x0050:
            ms.k0 r0 = r12.f65721c
            androidx.appcompat.widget.AppCompatTextView r0 = r0.D
            java.lang.String r2 = "tvResolution"
            kotlin.jvm.internal.Intrinsics.g(r0, r2)
            yr.b.e(r0)
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            r2 = 0
            java.lang.String r3 = "k_short_tv_resolution"
            java.lang.String r4 = "P"
            if (r0 == 0) goto L_0x0103
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x006e
            goto L_0x0103
        L_0x006e:
            int r0 = r1.size()
            r5 = 1
            if (r0 != r5) goto L_0x00a2
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r12.f65718a
            r10 = 4
            r11 = 0
            java.lang.String r8 = "initResolution, size 1"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            ms.k0 r0 = r12.f65721c
            androidx.appcompat.widget.AppCompatTextView r0 = r0.D
            java.lang.Object r1 = kotlin.collections.CollectionsKt.i0(r1)
            com.transsion.shorttv.bean.Video r1 = (com.transsion.shorttv.bean.Video) r1
            java.lang.String r1 = r1.getResolution()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = r2.toString()
            r0.setText(r1)
            return
        L_0x00a2:
            com.transsion.shorttv.utils.h r0 = com.transsion.shorttv.utils.h.f65860a
            com.tencent.mmkv.MMKV r0 = r0.d()
            int r0 = r0.getInt(r3, r2)
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r6 = r12.f65718a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "initResolution, --save resolution:"
            r3.append(r5)
            r3.append(r0)
            java.lang.String r7 = r3.toString()
            r9 = 4
            r10 = 0
            r8 = 0
            r5 = r2
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            com.transsion.shorttv.bean.Video r1 = com.transsion.shorttv.utils.i.d(r1, r0)
            if (r1 == 0) goto L_0x0102
            java.lang.String r6 = r12.f65718a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "initResolution, --target resolution:"
            r3.append(r5)
            r3.append(r0)
            java.lang.String r7 = r3.toString()
            r9 = 4
            r10 = 0
            r8 = 0
            r5 = r2
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            ms.k0 r0 = r12.f65721c
            androidx.appcompat.widget.AppCompatTextView r0 = r0.D
            java.lang.String r1 = r1.getResolution()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = r2.toString()
            r0.setText(r1)
        L_0x0102:
            return
        L_0x0103:
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r12.f65718a
            r9 = 4
            r10 = 0
            java.lang.String r7 = "initResolution, 分辨率列表为空"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            ms.k0 r0 = r12.f65721c
            androidx.appcompat.widget.AppCompatTextView r0 = r0.D
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L_0x011f
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0144
        L_0x011f:
            com.transsion.shorttv.utils.h r0 = com.transsion.shorttv.utils.h.f65860a
            com.tencent.mmkv.MMKV r0 = r0.d()
            int r0 = r0.getInt(r3, r2)
            if (r0 <= 0) goto L_0x012c
            goto L_0x012e
        L_0x012c:
            r0 = 720(0x2d0, float:1.009E-42)
        L_0x012e:
            ms.k0 r1 = r12.f65721c
            androidx.appcompat.widget.AppCompatTextView r1 = r1.D
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = r2.toString()
            r1.setText(r0)
        L_0x0144:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.g0():void");
    }

    private final void h0() {
        String str;
        float f11 = com.transsion.shorttv.utils.h.f65860a.d().getFloat("k_short_tv_speed", 1.0f);
        int i11 = (int) f11;
        if (((float) i11) == f11) {
            str = String.valueOf(i11);
        } else {
            str = String.valueOf(f11);
        }
        AppCompatTextView appCompatTextView = this.f65721c.E;
        appCompatTextView.setText(str + "x");
        com.transsion.player.orplayer.g gVar = this.f65728j;
        if (gVar != null) {
            gVar.setSpeed(f11);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f65718a;
        a.C0299a.f(aVar, str2, "initVideoSpeed, speed:" + f11, false, 4, (Object) null);
    }

    private final boolean i0() {
        return !j0();
    }

    private final boolean j0() {
        Subject subject;
        LiveData H0;
        zr.b bVar = zr.b.f77580a;
        ShortTvViewModel shortTvViewModel = this.f65744z;
        ShortTVItem shortTVItem = null;
        if (shortTvViewModel == null || (H0 = shortTvViewModel.H0()) == null) {
            subject = null;
        } else {
            subject = (Subject) H0.f();
        }
        js.e eVar = this.f65722d;
        if (eVar != null) {
            shortTVItem = eVar.d();
        }
        return bVar.c(subject, shortTVItem);
    }

    private final void k0(js.e eVar) {
        ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer = this.f65721c.f75839b;
        Intrinsics.g(shortTvPlayerOverlayAdContainer, "adOverlayContainerView");
        shortTvPlayerOverlayAdContainer.setVisibility(8);
        if (j0()) {
            ur.a.e(ur.a.f77324a, "overlay", "loadAd, this video is locked, don't load", (String) null, 4, (Object) null);
            return;
        }
        com.transsion.shorttv.ad.playeroverlayad.a c11 = ShortTvPlayerOverlayAdManager.f64923a.c(eVar.a());
        if (c11 != null) {
            if (!c11.d()) {
                ur.a aVar = ur.a.f77324a;
                String a11 = eVar.a();
                ur.a.c(aVar, "overlay", "loadAd, this video no need to load, key=" + a11, (String) null, 4, (Object) null);
                return;
            }
            c11.i(true);
            ur.a aVar2 = ur.a.f77324a;
            AdLoadState c12 = c11.c();
            ur.a.g(aVar2, "overlay", "loadAd, adLoadState=" + c12, (String) null, 4, (Object) null);
            switch (a.f65746b[c11.c().ordinal()]) {
                case 1:
                    c11.g(AdLoadState.LOADING);
                    com.transsion.shorttv.ad.playeroverlayad.e b11 = c11.b();
                    if (b11 != null) {
                        b11.i(new x(c11, this, shortTvPlayerOverlayAdContainer));
                        return;
                    }
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                    return;
                case 6:
                    if (j0()) {
                        ur.a.e(aVar2, "overlay", "show cached ad, video is locked, skip show", (String) null, 4, (Object) null);
                        return;
                    }
                    com.transsion.shorttv.ad.playeroverlayad.e b12 = c11.b();
                    if (b12 != null) {
                        b12.k(shortTvPlayerOverlayAdContainer, new i0(c11));
                        return;
                    }
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit l0(com.transsion.shorttv.ad.playeroverlayad.a aVar, ShortTvVideoItemView shortTvVideoItemView, ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, boolean z10) {
        if (z10) {
            aVar.g(AdLoadState.SUCCEED);
            if (shortTvVideoItemView.j0()) {
                ur.a.e(ur.a.f77324a, "overlay", "loadAd callback, video is now locked, skip show", (String) null, 4, (Object) null);
                return Unit.f74408a;
            }
            com.transsion.shorttv.ad.playeroverlayad.e b11 = aVar.b();
            if (b11 != null) {
                b11.k(shortTvPlayerOverlayAdContainer, new f0(aVar));
            }
        } else {
            aVar.a();
            aVar.g(AdLoadState.FAILED);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m0(com.transsion.shorttv.ad.playeroverlayad.a aVar) {
        aVar.a();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n0(com.transsion.shorttv.ad.playeroverlayad.a aVar) {
        aVar.a();
        return Unit.f74408a;
    }

    private final void o0(js.e eVar) {
        k0(eVar);
    }

    /* access modifiers changed from: private */
    public static final void p0(ShortTvVideoItemView shortTvVideoItemView, boolean z10) {
        ShortTvViewModel shortTvViewModel;
        LiveData H0;
        Subject subject;
        List<Integer> unlockType;
        if (shortTvVideoItemView.F) {
            shortTvVideoItemView.Y0(!z10);
        }
        if (z10) {
            yr.b.e(shortTvVideoItemView.E);
            Group group = shortTvVideoItemView.f65721c.f75846i;
            Intrinsics.g(group, "groupPayLockHide");
            yr.b.e(group);
            LinearLayout linearLayout = shortTvVideoItemView.f65721c.f75853p;
            Intrinsics.g(linearLayout, "llCtr");
            yr.b.e(linearLayout);
            if (!(!shortTvVideoItemView.S || (shortTvViewModel = shortTvVideoItemView.f65744z) == null || (H0 = shortTvViewModel.H0()) == null || (subject = (Subject) H0.f()) == null || (unlockType = subject.getUnlockType()) == null || !unlockType.contains(1))) {
                Group group2 = shortTvVideoItemView.f65721c.f75846i;
                Intrinsics.g(group2, "groupPayLockHide");
                yr.b.b(group2);
            }
            if (shortTvVideoItemView.F) {
                ProgressBar progressBar = shortTvVideoItemView.f65721c.f75856s;
                Intrinsics.g(progressBar, "progressBar");
                yr.b.e(progressBar);
            }
            shortTvVideoItemView.Q0();
            return;
        }
        yr.b.b(shortTvVideoItemView.E);
        Group group3 = shortTvVideoItemView.f65721c.f75846i;
        Intrinsics.g(group3, "groupPayLockHide");
        yr.b.b(group3);
        LinearLayout linearLayout2 = shortTvVideoItemView.f65721c.f75853p;
        Intrinsics.g(linearLayout2, "llCtr");
        yr.b.b(linearLayout2);
        c cVar = shortTvVideoItemView.f65738t;
        if (cVar != null) {
            cVar.f();
        }
        if (shortTvVideoItemView.F) {
            ProgressBar progressBar2 = shortTvVideoItemView.f65721c.f75856s;
            Intrinsics.g(progressBar2, "progressBar");
            yr.b.b(progressBar2);
        }
        shortTvVideoItemView.Y();
    }

    private final void q0() {
        DubsInfoData dubsInfoData;
        Collection dubs;
        LiveData Z;
        if (!m.f34545a.e()) {
            fs.b.f73077a.e(Utils.a().getString(R$string.short_tv_no_network_toast));
            return;
        }
        ShortTvViewModel shortTvViewModel = this.f65744z;
        if (shortTvViewModel == null || (Z = shortTvViewModel.Z()) == null) {
            dubsInfoData = null;
        } else {
            dubsInfoData = (DubsInfoData) Z.f();
        }
        if (dubsInfoData == null || (dubs = dubsInfoData.getDubs()) == null || dubs.isEmpty()) {
            fs.b.f73077a.e(Utils.a().getString(R$string.short_tv_no_error_content));
            return;
        }
        ShortTvLanguageSelectDialog shortTvLanguageSelectDialog = new ShortTvLanguageSelectDialog();
        shortTvLanguageSelectDialog.D0(1);
        shortTvLanguageSelectDialog.C0(new h0(this));
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null) {
            shortTvLanguageSelectDialog.j0(shortTvDetailListFragment, "ShortTvLanguageSelectDialog_Audio");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r0(ShortTvVideoItemView shortTvVideoItemView, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, WebConstants.FIELD_ITEM);
        shortTvVideoItemView.s0(dubsInfo);
        return Unit.f74408a;
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [com.transsion.player.orplayer.g] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void s0(com.transsion.shorttv.bean.DubsInfo r20) {
        /*
            r19 = this;
            r0 = r19
            lg.a$a r7 = lg.a.f27369a
            java.lang.String r2 = r0.f65718a
            java.lang.String r1 = r20.getLanName()
            java.lang.String r3 = r20.getSubjectId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "onAudioTrackSelect, lanName:"
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = ", subjectId:"
            r4.append(r1)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r7
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r0.f65744z
            r8 = 0
            if (r1 == 0) goto L_0x0046
            androidx.lifecycle.LiveData r1 = r1.H0()
            if (r1 == 0) goto L_0x0046
            java.lang.Object r1 = r1.f()
            com.transsion.shorttv.bean.Subject r1 = (com.transsion.shorttv.bean.Subject) r1
            if (r1 == 0) goto L_0x0046
            java.lang.String r1 = r1.getSubjectId()
            goto L_0x0047
        L_0x0046:
            r1 = r8
        L_0x0047:
            if (r1 == 0) goto L_0x006d
            java.lang.String r2 = r20.getSubjectId()
            if (r2 == 0) goto L_0x006d
            com.transsion.shorttv.utils.h r2 = com.transsion.shorttv.utils.h.f65860a
            com.tencent.mmkv.MMKV r2 = r2.d()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "k_audio_subject_"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r3 = r20.getSubjectId()
            r2.putString(r1, r3)
        L_0x006d:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r0.f65744z
            if (r1 == 0) goto L_0x0078
            java.lang.String r2 = r20.getSubjectId()
            r1.f1(r2)
        L_0x0078:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r0.f65744z
            r9 = 0
            if (r1 == 0) goto L_0x008c
            java.util.concurrent.ConcurrentHashMap r1 = r1.u0()
            if (r1 == 0) goto L_0x008c
            java.lang.String r2 = r20.getSubjectId()
            boolean r1 = r1.containsKey(r2)
            goto L_0x008d
        L_0x008c:
            r1 = r9
        L_0x008d:
            r10 = 1
            if (r1 == 0) goto L_0x01ef
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r0.f65744z
            if (r1 == 0) goto L_0x00d9
            java.util.concurrent.ConcurrentHashMap r1 = r1.u0()
            if (r1 == 0) goto L_0x00d9
            java.lang.String r2 = r20.getSubjectId()
            java.lang.Object r1 = r1.get(r2)
            androidx.lifecycle.b0 r1 = (androidx.lifecycle.b0) r1
            if (r1 == 0) goto L_0x00d9
            java.lang.Object r1 = r1.f()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x00d9
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x00b4:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00d5
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.transsion.shorttv.bean.ShortTVItem r3 = (com.transsion.shorttv.bean.ShortTVItem) r3
            js.e r4 = r0.f65722d
            if (r4 == 0) goto L_0x00d1
            int r3 = r3.getEp()
            int r4 = r4.c()
            if (r3 != r4) goto L_0x00d1
            r3 = r10
            goto L_0x00d2
        L_0x00d1:
            r3 = r9
        L_0x00d2:
            if (r3 == 0) goto L_0x00b4
            goto L_0x00d6
        L_0x00d5:
            r2 = r8
        L_0x00d6:
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            goto L_0x00da
        L_0x00d9:
            r2 = r8
        L_0x00da:
            if (r2 != 0) goto L_0x0120
            lg.a$a r11 = lg.a.f27369a
            java.lang.String r12 = r0.f65718a
            r15 = 4
            r16 = 0
            java.lang.String r13 = "onAudioTrackSelect, 有该作品信息，没有该集信息，需要请求"
            r14 = 0
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            java.lang.String r1 = r20.getSubjectId()
            if (r1 == 0) goto L_0x022f
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r0.f65744z
            if (r2 == 0) goto L_0x00fe
            androidx.lifecycle.b0 r2 = r2.X()
            if (r2 == 0) goto L_0x00fe
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.q(r3)
        L_0x00fe:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r0.f65744z
            if (r2 == 0) goto L_0x010f
            js.e r3 = r0.f65722d
            if (r3 == 0) goto L_0x010b
            int r3 = r3.c()
            goto L_0x010c
        L_0x010b:
            r3 = r10
        L_0x010c:
            r2.v0(r1, r8, r3, r9)
        L_0x010f:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r0.f65744z
            if (r2 == 0) goto L_0x022f
            js.e r3 = r0.f65722d
            if (r3 == 0) goto L_0x011b
            int r10 = r3.c()
        L_0x011b:
            r2.w0(r1, r10)
            goto L_0x022f
        L_0x0120:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r12 = r0.f65718a
            r15 = 4
            r16 = 0
            java.lang.String r13 = "onAudioTrackSelect, 有该作品信息，直接播放"
            r14 = 0
            r11 = r1
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            com.transsion.shorttv.bean.Media r2 = r2.getVideo()
            if (r2 == 0) goto L_0x01eb
            com.transsion.shorttv.bean.Video r2 = r2.getVideo()
            if (r2 == 0) goto L_0x01eb
            java.lang.String r2 = r2.getUrl()
            if (r2 == 0) goto L_0x01eb
            ao.e r3 = new ao.e
            js.e r4 = r0.f65722d
            if (r4 == 0) goto L_0x0152
            com.transsion.shorttv.bean.ShortTVItem r4 = r4.d()
            if (r4 == 0) goto L_0x0152
            int r4 = r4.getEp()
            r14 = r4
            goto L_0x0153
        L_0x0152:
            r14 = r9
        L_0x0153:
            r17 = 24
            r18 = 0
            r15 = 0
            r16 = 0
            r11 = r3
            r12 = r2
            r13 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            com.transsion.player.orplayer.g r4 = r0.f65728j
            boolean r5 = r4 instanceof lo.f
            if (r5 == 0) goto L_0x0169
            lo.f r4 = (lo.f) r4
            goto L_0x016a
        L_0x0169:
            r4 = r8
        L_0x016a:
            if (r4 == 0) goto L_0x017b
            java.util.Map r4 = r4.a()
            if (r4 == 0) goto L_0x017b
            java.lang.String r5 = r3.e()
            boolean r4 = r4.containsKey(r5)
            goto L_0x017c
        L_0x017b:
            r4 = r9
        L_0x017c:
            java.lang.String r12 = r0.f65718a
            js.e r5 = r0.f65722d
            if (r5 == 0) goto L_0x0191
            com.transsion.shorttv.bean.ShortTVItem r5 = r5.d()
            if (r5 == 0) goto L_0x0191
            int r5 = r5.getEp()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x0192
        L_0x0191:
            r5 = r8
        L_0x0192:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "onAudioTrackSelect, url:"
            r6.append(r7)
            r6.append(r2)
            java.lang.String r2 = ",EP:"
            r6.append(r2)
            r6.append(r5)
            java.lang.String r2 = ",inList:"
            r6.append(r2)
            r6.append(r4)
            java.lang.String r13 = r6.toString()
            r15 = 4
            r16 = 0
            r14 = 0
            r11 = r1
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            if (r4 != 0) goto L_0x01cb
            com.transsion.player.orplayer.g r1 = r0.f65728j
            if (r1 == 0) goto L_0x01c4
            r1.addDataSource(r3)
        L_0x01c4:
            com.transsion.player.orplayer.g r1 = r0.f65728j
            if (r1 == 0) goto L_0x01cb
            r1.prepare()
        L_0x01cb:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r0.f65744z
            if (r1 == 0) goto L_0x01d2
            r1.e1(r10)
        L_0x01d2:
            com.transsion.player.orplayer.g r1 = r0.f65728j
            if (r1 == 0) goto L_0x01e3
            java.lang.String r2 = r3.e()
            if (r2 != 0) goto L_0x01de
            java.lang.String r2 = ""
        L_0x01de:
            r3 = 0
            r1.seekTo(r2, r3)
        L_0x01e3:
            com.transsion.shorttv.ui.widget.p0 r1 = new com.transsion.shorttv.ui.widget.p0
            r1.<init>(r0)
            r0.post(r1)
        L_0x01eb:
            r19.onAudioTrackChange()
            goto L_0x022f
        L_0x01ef:
            java.lang.String r2 = r0.f65718a
            r5 = 4
            r6 = 0
            java.lang.String r3 = "onAudioTrackSelect, 没有该作品信息，需要重新请求"
            r4 = 0
            r1 = r7
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = r20.getSubjectId()
            if (r1 == 0) goto L_0x022f
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r0.f65744z
            if (r2 == 0) goto L_0x020f
            androidx.lifecycle.b0 r2 = r2.X()
            if (r2 == 0) goto L_0x020f
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.q(r3)
        L_0x020f:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r0.f65744z
            if (r2 == 0) goto L_0x0220
            js.e r3 = r0.f65722d
            if (r3 == 0) goto L_0x021c
            int r3 = r3.c()
            goto L_0x021d
        L_0x021c:
            r3 = r10
        L_0x021d:
            r2.v0(r1, r8, r3, r9)
        L_0x0220:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r0.f65744z
            if (r2 == 0) goto L_0x022f
            js.e r3 = r0.f65722d
            if (r3 == 0) goto L_0x022c
            int r10 = r3.c()
        L_0x022c:
            r2.w0(r1, r10)
        L_0x022f:
            java.lang.String r1 = r20.getSubjectId()
            if (r1 == 0) goto L_0x024d
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r0.f65744z
            if (r2 == 0) goto L_0x024d
            js.e r3 = r0.f65722d
            if (r3 == 0) goto L_0x0241
            int r9 = r3.c()
        L_0x0241:
            com.transsion.player.orplayer.g r3 = r0.f65728j
            boolean r4 = r3 instanceof lo.f
            if (r4 == 0) goto L_0x024a
            r8 = r3
            lo.f r8 = (lo.f) r8
        L_0x024a:
            r2.U0(r1, r9, r8)
        L_0x024d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.s0(com.transsion.shorttv.bean.DubsInfo):void");
    }

    /* access modifiers changed from: private */
    public final void setLoading(boolean z10) {
        this.N = z10;
        if (z10) {
            ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
            Intrinsics.f(shortTvDetailListFragment, "null cannot be cast to non-null type com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment");
            shortTvDetailListFragment.startLoading();
            return;
        }
        ShortTvDetailListFragment shortTvDetailListFragment2 = this.f65724f;
        Intrinsics.f(shortTvDetailListFragment2, "null cannot be cast to non-null type com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment");
        shortTvDetailListFragment2.hideLoading();
    }

    /* access modifiers changed from: private */
    public static final void t0(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvViewModel shortTvViewModel = shortTvVideoItemView.f65744z;
        if (shortTvViewModel != null) {
            shortTvViewModel.e1(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(ShortTvVideoItemView shortTvVideoItemView, SubtitleDownloadTable subtitleDownloadTable) {
        String str;
        SubtitleDownloadTable a11;
        ts.b bVar = shortTvVideoItemView.W;
        if (bVar != null) {
            if (bVar == null || (a11 = bVar.a()) == null) {
                str = null;
            } else {
                str = a11.getLan();
            }
            if (Intrinsics.c(str, subtitleDownloadTable.getLan())) {
                a.C0299a aVar = lg.a.f27369a;
                String str2 = shortTvVideoItemView.f65718a;
                String name = subtitleDownloadTable.getName();
                String resourceId = subtitleDownloadTable.getResourceId();
                String name2 = subtitleDownloadTable.getName();
                String lan = subtitleDownloadTable.getLan();
                int status = subtitleDownloadTable.getStatus();
                a.C0299a.f(aVar, str2, "内置字幕点击下载成功，name = " + name + ", videoResourceId = " + resourceId + ", download subtitleName = " + name2 + ", lan = " + lan + "， status:" + status + "~", false, 4, (Object) null);
                ts.b bVar2 = shortTvVideoItemView.W;
                Intrinsics.e(bVar2);
                shortTvVideoItemView.G0(bVar2);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void v0() {
        if (!this.S) {
            if (this.N) {
                AppCompatImageView appCompatImageView = this.f65721c.f75849l;
                Intrinsics.g(appCompatImageView, "ivDownload");
                if (appCompatImageView.getVisibility() == 0) {
                    X();
                } else {
                    P0();
                }
            } else {
                com.transsion.player.orplayer.g gVar = this.f65728j;
                if (gVar == null || !gVar.isPlaying()) {
                    AppCompatImageView appCompatImageView2 = this.f65721c.f75849l;
                    Intrinsics.g(appCompatImageView2, "ivDownload");
                    if (appCompatImageView2.getVisibility() != 0) {
                        P0();
                    }
                    ss.c cVar = this.f65732n;
                    if (cVar != null) {
                        cVar.c();
                    }
                    H0();
                    this.f65733o = false;
                    ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
                    if (shortTvDetailListFragment != null) {
                        shortTvDetailListFragment.m1(false);
                        return;
                    }
                    return;
                }
                AppCompatImageView appCompatImageView3 = this.f65721c.f75849l;
                Intrinsics.g(appCompatImageView3, "ivDownload");
                if (appCompatImageView3.getVisibility() == 0) {
                    this.f65733o = true;
                    ShortTvDetailListFragment shortTvDetailListFragment2 = this.f65724f;
                    if (shortTvDetailListFragment2 != null) {
                        shortTvDetailListFragment2.m1(true);
                    }
                    ss.c cVar2 = this.f65732n;
                    if (cVar2 != null) {
                        cVar2.b();
                    }
                    com.transsion.player.orplayer.g gVar2 = this.f65728j;
                    if (gVar2 != null) {
                        gVar2.pause();
                    }
                    P0();
                    return;
                }
                P0();
                L();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(ShortTvVideoItemView shortTvVideoItemView, SubtitleDownloadTable subtitleDownloadTable) {
        ts.b bVar = shortTvVideoItemView.W;
        if (bVar != null) {
            bVar.e(subtitleDownloadTable);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = shortTvVideoItemView.f65718a;
        String simpleName = ShortTvVideoItemView.class.getSimpleName();
        String name = subtitleDownloadTable.getName();
        String resourceId = subtitleDownloadTable.getResourceId();
        String name2 = subtitleDownloadTable.getName();
        String lan = subtitleDownloadTable.getLan();
        int status = subtitleDownloadTable.getStatus();
        a.C0299a.f(aVar, str, simpleName + " --> onFail() --> 内置字幕点击下载失败TnT，name = " + name + ", videoResourceId = " + resourceId + ", download subtitleName = " + name2 + ", lan = " + lan + "， status:" + status + "~", false, 4, (Object) null);
    }

    public static /* synthetic */ void watchAdToUnlock$shortTvLib_release$default(ShortTvVideoItemView shortTvVideoItemView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        shortTvVideoItemView.watchAdToUnlock$shortTvLib_release(z10);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x004b: MOVE  (r1v6 java.util.Collection) = (r1v1 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    private final void x0() {
        /*
            r3 = this;
            nh.m r0 = nh.m.f34545a
            boolean r0 = r0.e()
            if (r0 != 0) goto L_0x0018
            fs.b$a r0 = fs.b.f73077a
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()
            int r2 = com.transsion.shorttv.R$string.short_tv_no_network_toast
            java.lang.String r1 = r1.getString(r2)
            r0.e(r1)
            return
        L_0x0018:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r3.f65744z
            r1 = 0
            if (r0 == 0) goto L_0x002a
            androidx.lifecycle.LiveData r0 = r0.Z()
            if (r0 == 0) goto L_0x002a
            java.lang.Object r0 = r0.f()
            com.transsion.shorttv.bean.DubsInfoData r0 = (com.transsion.shorttv.bean.DubsInfoData) r0
            goto L_0x002b
        L_0x002a:
            r0 = r1
        L_0x002b:
            ws.a r2 = r3.A
            if (r2 == 0) goto L_0x003b
            androidx.lifecycle.b0 r2 = r2.d()
            if (r2 == 0) goto L_0x003b
            java.lang.Object r1 = r2.f()
            java.util.List r1 = (java.util.List) r1
        L_0x003b:
            if (r0 == 0) goto L_0x006d
            java.util.List r0 = r0.getDubs()
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x004b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0056
        L_0x004b:
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x006d
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x0056
            goto L_0x006d
        L_0x0056:
            com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog r0 = new com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog
            r0.<init>()
            com.transsion.shorttv.ui.widget.g0 r1 = new com.transsion.shorttv.ui.widget.g0
            r1.<init>(r3)
            r0.C0(r1)
            com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment r1 = r3.f65724f
            if (r1 == 0) goto L_0x006c
            java.lang.String r2 = "ShortTvLanguageSelectDialog"
            r0.j0(r1, r2)
        L_0x006c:
            return
        L_0x006d:
            fs.b$a r0 = fs.b.f73077a
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()
            int r2 = com.transsion.shorttv.R$string.short_tv_no_error_content
            java.lang.String r1 = r1.getString(r2)
            r0.e(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.x0():void");
    }

    /* access modifiers changed from: private */
    public static final Unit y0(ShortTvVideoItemView shortTvVideoItemView, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, WebConstants.FIELD_ITEM);
        if (dubsInfo.isSubtitle()) {
            ts.b subInfo = dubsInfo.getSubInfo();
            if (subInfo != null) {
                shortTvVideoItemView.f65721c.A.setText(subInfo.a().getLanName());
                shortTvVideoItemView.G0(subInfo);
            }
        } else {
            shortTvVideoItemView.f65721c.A.setText(dubsInfo.getLanName());
            shortTvVideoItemView.s0(dubsInfo);
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        if (r2 == null) goto L_0x003a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void z0() {
        /*
            r12 = this;
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r12.f65744z
            r1 = 0
            if (r0 == 0) goto L_0x003a
            androidx.lifecycle.b0 r0 = r0.a0()
            if (r0 == 0) goto L_0x003a
            java.lang.Object r0 = r0.f()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x003a
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0019:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0035
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.shorttv.bean.ShortTVItem r3 = (com.transsion.shorttv.bean.ShortTVItem) r3
            js.e r4 = r12.f65722d
            if (r4 == 0) goto L_0x0019
            int r3 = r3.getEp()
            int r4 = r4.c()
            if (r3 != r4) goto L_0x0019
            goto L_0x0036
        L_0x0035:
            r2 = r1
        L_0x0036:
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            if (r2 != 0) goto L_0x0044
        L_0x003a:
            js.e r0 = r12.f65722d
            if (r0 == 0) goto L_0x0043
            com.transsion.shorttv.bean.ShortTVItem r2 = r0.d()
            goto L_0x0044
        L_0x0043:
            r2 = r1
        L_0x0044:
            if (r2 == 0) goto L_0x0100
            com.transsion.shorttv.bean.Media r0 = r2.getVideo()
            if (r0 == 0) goto L_0x0100
            java.util.List r0 = r0.getAddressList()
            if (r0 != 0) goto L_0x0054
            goto L_0x0100
        L_0x0054:
            com.transsion.shorttv.utils.h r3 = com.transsion.shorttv.utils.h.f65860a
            com.tencent.mmkv.MMKV r3 = r3.d()
            java.lang.String r4 = "k_short_tv_resolution"
            r5 = 0
            int r3 = r3.getInt(r4, r5)
            com.transsion.shorttv.bean.Video r4 = com.transsion.shorttv.utils.i.d(r0, r3)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
            r7.<init>()
            r7.element = r3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0077:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00ec
            java.lang.Object r3 = r0.next()
            com.transsion.shorttv.bean.Video r3 = (com.transsion.shorttv.bean.Video) r3
            com.transsion.shorttv.utils.ShortTvVideoCtrBean r8 = new com.transsion.shorttv.utils.ShortTvVideoCtrBean
            java.lang.String r9 = r3.getResolution()
            if (r9 == 0) goto L_0x0096
            java.lang.Float r9 = kotlin.text.StringsKt.t(r9)
            if (r9 == 0) goto L_0x0096
            float r9 = r9.floatValue()
            goto L_0x0097
        L_0x0096:
            r9 = 0
        L_0x0097:
            java.lang.String r10 = r3.getResolution()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = "P"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r8.<init>(r9, r10)
            java.lang.String r9 = r3.getResolution()
            if (r4 == 0) goto L_0x00ba
            java.lang.String r10 = r4.getResolution()
            goto L_0x00bb
        L_0x00ba:
            r10 = r1
        L_0x00bb:
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r9, r10)
            if (r9 == 0) goto L_0x00d5
            java.lang.String r9 = r3.getResolution()
            if (r9 == 0) goto L_0x00d2
            java.lang.Integer r9 = kotlin.text.StringsKt.v(r9)
            if (r9 == 0) goto L_0x00d2
            int r9 = r9.intValue()
            goto L_0x00d3
        L_0x00d2:
            r9 = r5
        L_0x00d3:
            r7.element = r9
        L_0x00d5:
            java.lang.String r3 = r3.getResolution()
            if (r4 == 0) goto L_0x00e0
            java.lang.String r9 = r4.getResolution()
            goto L_0x00e1
        L_0x00e0:
            r9 = r1
        L_0x00e1:
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r9)
            r8.setSelect(r3)
            r6.add(r8)
            goto L_0x0077
        L_0x00ec:
            r12.P0()
            ms.k0 r0 = r12.f65721c
            androidx.appcompat.widget.AppCompatTextView r0 = r0.D
            java.lang.String r1 = "tvResolution"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            com.transsion.shorttv.ui.widget.o0 r1 = new com.transsion.shorttv.ui.widget.o0
            r1.<init>(r12, r7, r2)
            com.transsion.shorttv.utils.l.c(r0, r6, r1)
        L_0x0100:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.z0():void");
    }

    public void app2Background() {
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            cVar.e(i0(), true);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final a1 getCountdownController() {
        return this.V;
    }

    public FrameLayout getPlayerContainer() {
        FrameLayout frameLayout = this.f65721c.f75842e;
        Intrinsics.g(frameLayout, "flContainer");
        return frameLayout;
    }

    public long getProgress() {
        return (long) this.f65721c.f75858u.getProgress();
    }

    public ShortTvViewModel getViewModel(FragmentActivity fragmentActivity) {
        Intrinsics.h(fragmentActivity, "activity");
        return (ShortTvViewModel) new v0((y0) fragmentActivity).a(ShortTvViewModel.class);
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public final boolean isFirstPlayInSession() {
        return this.f65737s;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        u viewLifecycleOwner;
        js.f fVar;
        LiveData e02;
        LiveData e03;
        LiveData d02;
        super.onAttachedToWindow();
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null && (viewLifecycleOwner = shortTvDetailListFragment.getViewLifecycleOwner()) != null) {
            ShortTvViewModel shortTvViewModel = this.f65744z;
            if (!(shortTvViewModel == null || (d02 = shortTvViewModel.d0()) == null)) {
                d02.j(viewLifecycleOwner, this.I);
            }
            d dVar = this.J;
            ShortTvViewModel shortTvViewModel2 = this.f65744z;
            if (shortTvViewModel2 == null || (e03 = shortTvViewModel2.e0()) == null) {
                fVar = null;
            } else {
                fVar = (js.f) e03.f();
            }
            dVar.b(fVar);
            ShortTvViewModel shortTvViewModel3 = this.f65744z;
            if (shortTvViewModel3 != null && (e02 = shortTvViewModel3.e0()) != null) {
                e02.j(viewLifecycleOwner, this.J);
            }
        }
    }

    public void onAudioTrackChange() {
        a.C0299a.f(lg.a.f27369a, this.f65718a, "onAudioTrackChange initResolution", false, 4, (Object) null);
        g0();
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onClick(View view) {
        int i11;
        Integer num;
        LiveData H0;
        Subject subject;
        ShortTvDetailListFragment shortTvDetailListFragment;
        FragmentActivity activity;
        int i12;
        boolean z10;
        boolean z11;
        FragmentActivity activity2;
        LiveData H02;
        Subject subject2;
        String str;
        ds.d dVar = ds.d.f72915a;
        boolean z12 = false;
        if (view != null) {
            i11 = view.getId();
        } else {
            i11 = 0;
        }
        if (!dVar.a(i11, 500)) {
            if (this.S) {
                S0();
            }
            a.C0299a.f(lg.a.f27369a, this.f65718a, "onclick, " + view, false, 4, (Object) null);
            String str2 = null;
            if (view != null) {
                num = Integer.valueOf(view.getId());
            } else {
                num = null;
            }
            int i13 = R$id.tv_episode;
            if (num != null && num.intValue() == i13) {
                showEpisodeListDialog();
                return;
            }
            int i14 = R$id.tv_favorite;
            if (num != null && num.intValue() == i14) {
                ShortTvViewModel shortTvViewModel = this.f65744z;
                if (shortTvViewModel != null && (H02 = shortTvViewModel.H0()) != null && (subject2 = (Subject) H02.f()) != null) {
                    if (m.f34545a.e()) {
                        if (this.f65722d != null) {
                            ss.b bVar = ss.b.f77083a;
                            String subjectId = subject2.getSubjectId();
                            String ops = subject2.getOps();
                            ShortTVFavInfo shortTVFavInfo = subject2.getShortTVFavInfo();
                            if (shortTVFavInfo != null) {
                                z12 = shortTVFavInfo.getHasFavorite();
                            }
                            boolean z13 = z12;
                            ShortTvDetailListFragment shortTvDetailListFragment2 = this.f65724f;
                            if (shortTvDetailListFragment2 == null || (str = shortTvDetailListFragment2.getPageName()) == null) {
                                str = "";
                            }
                            ss.b.g(bVar, subjectId, ops, "", z13, str, (String) null, 32, (Object) null);
                        }
                        ShortTvViewModel shortTvViewModel2 = this.f65744z;
                        if (shortTvViewModel2 != null) {
                            shortTvViewModel2.P(subject2);
                            return;
                        }
                        return;
                    }
                    O0();
                    return;
                }
                return;
            }
            int i15 = R$id.iv_play_status;
            if (num != null && num.intValue() == i15) {
                v0();
                return;
            }
            int i16 = R$id.iv_share;
            if (num != null && num.intValue() == i16) {
                B0(view);
                return;
            }
            int i17 = R$id.iv_download;
            if (num == null || num.intValue() != i17) {
                int i18 = R$id.iv_short_cover;
                if (num == null || num.intValue() != i18) {
                    int i19 = R$id.tv_name;
                    if (num == null || num.intValue() != i19) {
                        int i20 = R$id.iv_back;
                        if (num != null && num.intValue() == i20) {
                            ShortTvDetailListFragment shortTvDetailListFragment3 = this.f65724f;
                            if (shortTvDetailListFragment3 != null && (activity2 = shortTvDetailListFragment3.getActivity()) != null) {
                                activity2.finish();
                                return;
                            }
                            return;
                        }
                        int i21 = R$id.tv_language;
                        if (num == null || num.intValue() != i21) {
                            int i22 = R$id.tv_audio;
                            if (num != null && num.intValue() == i22) {
                                q0();
                                return;
                            }
                            int i23 = R$id.tv_subtitles;
                            if (num != null && num.intValue() == i23) {
                                E0();
                                return;
                            }
                            int i24 = R$id.tv_resolution;
                            if (num != null && num.intValue() == i24) {
                                z0();
                                return;
                            }
                            int i25 = R$id.tv_speed;
                            if (num != null && num.intValue() == i25) {
                                C0();
                                return;
                            }
                            return;
                        } else if (this.f65721c.A.isSelected()) {
                            x0();
                            return;
                        } else {
                            fs.b.f73077a.d(R$string.short_tv_no_language_toast);
                            return;
                        }
                    }
                }
            }
            c cVar = this.f65738t;
            if (cVar != null) {
                cVar.f();
            }
            ShortTvViewModel shortTvViewModel3 = this.f65744z;
            if (shortTvViewModel3 != null && (H0 = shortTvViewModel3.H0()) != null && (subject = (Subject) H0.f()) != null && (shortTvDetailListFragment = this.f65724f) != null && (activity = shortTvDetailListFragment.getActivity()) != null) {
                js.e eVar = this.f65722d;
                if (eVar != null) {
                    i12 = eVar.c();
                } else {
                    i12 = 0;
                }
                ss.b bVar2 = ss.b.f77083a;
                if (subject.getNeedPaid() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bVar2.c(subject, i12, z10, !j0(), zr.b.f77580a.b(subject, i12));
                ns.a aVar = ns.a.f76053a;
                ShortTvDetailListFragment shortTvDetailListFragment4 = this.f65724f;
                if (shortTvDetailListFragment4 != null) {
                    str2 = shortTvDetailListFragment4.getPageName();
                }
                String str3 = str2;
                String ops2 = subject.getOps();
                if (view.getId() == R$id.iv_download) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (view.getId() != R$id.iv_download) {
                    z12 = true;
                }
                ns.a.b(aVar, activity, str3, ops2, "download_subject", z11, subject, (String) null, Boolean.valueOf(z12), 64, (Object) null);
            }
        }
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        this.f65719a0 = false;
        ThreadUtils.k(new w0(this, subtitleDownloadTable));
    }

    public void onCompletion(ao.e eVar) {
        a.C0299a.r(lg.a.f27369a, this.f65718a, new String[]{"onCompletion， play next"}, false, 4, (Object) null);
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            f.a.f(cVar, (ao.e) null, 1, (Object) null);
        }
        V0(0);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        LiveData e02;
        LiveData d02;
        super.onDetachedFromWindow();
        ShortTvViewModel shortTvViewModel = this.f65744z;
        if (!(shortTvViewModel == null || (d02 = shortTvViewModel.d0()) == null)) {
            d02.o(this.I);
        }
        this.O.removeCallbacksAndMessages((Object) null);
        c cVar = this.f65738t;
        if (cVar != null) {
            cVar.c();
        }
        S0();
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.T;
        if (sTCommonVideoAdHelper != null) {
            STCommonVideoAdHelper.q(sTCommonVideoAdHelper, 0, 1, (Object) null);
        }
        this.T = null;
        V();
        ShortTvViewModel shortTvViewModel2 = this.f65744z;
        if (!(shortTvViewModel2 == null || (e02 = shortTvViewModel2.e0()) == null)) {
            e02.o(this.J);
        }
        ShortTvViewModel shortTvViewModel3 = this.f65744z;
        if (shortTvViewModel3 != null) {
            shortTvViewModel3.N();
        }
        com.transsion.shorttv.subtitle.manager.b.f65297a.b().c(this);
        com.transsion.shorttv.subtitle.a aVar = this.D;
        if (aVar != null) {
            aVar.onDestroy();
        }
    }

    public void onDownloading(int i11, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception exc, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exc, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.f65719a0 = false;
        ThreadUtils.k(new x0(this, subtitleDownloadTable));
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onGetDubsInfo() {
        b0();
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            f.a.j(cVar, (ao.e) null, 1, (Object) null);
        }
        setLoading(true);
        c cVar2 = this.f65738t;
        if (cVar2 != null) {
            cVar2.i();
        }
    }

    public void onLoadingEnd(ao.e eVar) {
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            f.a.l(cVar, (ao.e) null, 1, (Object) null);
        }
        setLoading(false);
        removeCallbacks(this.M);
        c cVar2 = this.f65738t;
        if (cVar2 != null) {
            cVar2.h();
        }
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public final void onNetConnect() {
        a.C0299a.f(lg.a.f27369a, "ORSubtitle_v", "onNetConnect, 网络恢复，检测字幕", false, 4, (Object) null);
        com.transsion.shorttv.subtitle.a aVar = this.D;
        if (aVar != null) {
            aVar.e();
        }
    }

    public void onPageRelease(int i11) {
        LiveData G0;
        js.e eVar = this.f65722d;
        if (eVar != null) {
            int c11 = eVar.c();
            ShortTvViewModel shortTvViewModel = this.f65744z;
            if (shortTvViewModel != null) {
                shortTvViewModel.K(c11, getProgress());
            }
        }
        S0();
        this.V = null;
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.T;
        if (sTCommonVideoAdHelper != null) {
            STCommonVideoAdHelper.q(sTCommonVideoAdHelper, 0, 1, (Object) null);
        }
        this.T = null;
        onPlayerReset();
        ShortTvViewModel shortTvViewModel2 = this.f65744z;
        if (shortTvViewModel2 != null && (G0 = shortTvViewModel2.G0()) != null) {
            G0.o(this.H);
        }
    }

    public void onPageSelected(com.transsion.player.orplayer.g gVar, ORPlayerView oRPlayerView, js.e eVar) {
        Subject subject;
        int i11;
        boolean z10;
        LiveData H0;
        ShortTvViewModel shortTvViewModel;
        LiveData G0;
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null && shortTvDetailListFragment.isAdded() && shortTvDetailListFragment.getView() != null) {
            c cVar = this.f65738t;
            if (cVar != null) {
                cVar.d();
            }
            u viewLifecycleOwner = shortTvDetailListFragment.getViewLifecycleOwner();
            Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            ShortTvViewModel shortTvViewModel2 = this.f65744z;
            if (!(shortTvViewModel2 == null || (G0 = shortTvViewModel2.G0()) == null)) {
                G0.j(viewLifecycleOwner, this.H);
            }
            this.f65728j = gVar;
            this.f65729k = oRPlayerView;
            ss.c cVar2 = this.f65732n;
            if (cVar2 != null) {
                cVar2.p(gVar);
            }
            ss.c cVar3 = this.f65732n;
            if (!(cVar3 == null || gVar == null)) {
                gVar.addPlayerListener(cVar3);
            }
            if (!(eVar == null || (shortTvViewModel = this.f65744z) == null)) {
                shortTvViewModel.d1(eVar.c());
            }
            updateShortTvInfo(gVar, oRPlayerView, eVar);
            b0();
            g0();
            h0();
            P0();
            L();
            if (eVar != null) {
                o0(eVar);
            }
            ShortTvViewModel shortTvViewModel3 = this.f65744z;
            if (shortTvViewModel3 == null || (H0 = shortTvViewModel3.H0()) == null) {
                subject = null;
            } else {
                subject = (Subject) H0.f();
            }
            Subject subject2 = subject;
            js.e eVar2 = this.f65722d;
            if (eVar2 != null) {
                i11 = eVar2.c();
            } else {
                i11 = 0;
            }
            String b11 = zr.b.f77580a.b(subject2, i11);
            ss.b bVar = ss.b.f77083a;
            if (subject2 == null || subject2.getNeedPaid() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            bVar.k(subject2, i11, z10, !j0(), b11);
        }
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        Integer errorCode;
        Intrinsics.h(playError, "errorInfo");
        ss.c cVar = this.f65732n;
        String str = null;
        if (cVar != null) {
            f.a.r(cVar, playError, (ao.e) null, 2, (Object) null);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f65718a;
        Integer errorCode2 = playError.getErrorCode();
        String errorMessage = playError.getErrorMessage();
        if (eVar != null) {
            str = eVar.k();
        }
        aVar.i("i_media", str2 + " --> IPlayerListener --> onPlayError()  errorCode:" + errorCode2 + " errorMessage:" + errorMessage + " url:" + str + " --> 短播放失败了", true);
        setLoading(false);
        c cVar2 = this.f65738t;
        if (cVar2 != null) {
            cVar2.h();
        }
        Integer errorCode3 = playError.getErrorCode();
        if ((errorCode3 != null && errorCode3.intValue() == 2001) || ((errorCode = playError.getErrorCode()) != null && errorCode.intValue() == 2002)) {
            O0();
        }
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e eVar) {
        f.a.s(this, tnPlayerType, eVar);
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        com.transsion.player.orplayer.g gVar;
        ShortTvViewModel shortTvViewModel;
        Subject subject;
        LiveData H0;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, this.f65718a, "player- onPlayerReset data: " + this.f65722d, false, 4, (Object) null);
        c cVar = this.f65738t;
        if (cVar != null) {
            cVar.d();
        }
        V();
        com.transsion.shorttv.subtitle.a aVar2 = this.D;
        if (aVar2 != null) {
            aVar2.onDestroy();
        }
        this.D = null;
        setKeepScreenOn(false);
        this.f65733o = false;
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.m1(false);
        }
        this.K = false;
        this.L = false;
        boolean i02 = i0();
        ss.c cVar2 = this.f65732n;
        if (cVar2 != null) {
            cVar2.e(i02, false);
        }
        if (i02 && (shortTvViewModel = this.f65744z) != null) {
            if (shortTvViewModel == null || (H0 = shortTvViewModel.H0()) == null) {
                subject = null;
            } else {
                subject = (Subject) H0.f();
            }
            shortTvViewModel.s1(subject, this.f65722d, (long) this.f65721c.f75858u.getProgress());
        }
        AppCompatImageView appCompatImageView = this.f65721c.f75848k;
        Intrinsics.g(appCompatImageView, "ivCover");
        yr.b.e(appCompatImageView);
        a.C0299a.f(aVar, this.f65718a, "onPlayerReset   visible  " + this, false, 4, (Object) null);
        AppCompatImageView appCompatImageView2 = this.f65721c.f75850m;
        Intrinsics.g(appCompatImageView2, "ivPlayStatus");
        yr.b.b(appCompatImageView2);
        com.transsion.player.orplayer.g gVar2 = this.f65728j;
        if (gVar2 != null) {
            gVar2.removePlayerListener(this);
        }
        ss.c cVar3 = this.f65732n;
        if (!(cVar3 == null || (gVar = this.f65728j) == null)) {
            gVar.removePlayerListener(cVar3);
        }
        this.f65728j = null;
        this.f65729k = null;
        this.f65730l = null;
        this.f65736r = 0;
        V0(0);
        W0(100);
    }

    public void onPrepare(ao.e eVar) {
        long j11;
        ShortTvDetailListFragment shortTvDetailListFragment;
        LiveData f02;
        ShortTvInnerPlayBean shortTvInnerPlayBean;
        js.e eVar2;
        ShortTVItem d11;
        if (!this.L) {
            this.L = true;
            com.transsion.player.orplayer.g gVar = this.f65728j;
            if (gVar != null) {
                j11 = gVar.getDuration();
            } else {
                j11 = 0;
            }
            W0(j11);
            if (j11 / ((long) 1000) >= 30) {
                ShortTvVideoProgressDragGestureView shortTvVideoProgressDragGestureView = this.f65721c.J;
                Intrinsics.g(shortTvVideoProgressDragGestureView, "vProgressGesture");
                yr.b.e(shortTvVideoProgressDragGestureView);
            } else {
                ShortTvVideoProgressDragGestureView shortTvVideoProgressDragGestureView2 = this.f65721c.J;
                Intrinsics.g(shortTvVideoProgressDragGestureView2, "vProgressGesture");
                yr.b.b(shortTvVideoProgressDragGestureView2);
            }
            ShortTvViewModel shortTvViewModel = this.f65744z;
            if (!(shortTvViewModel == null || (f02 = shortTvViewModel.f0()) == null || (shortTvInnerPlayBean = (ShortTvInnerPlayBean) f02.f()) == null || (eVar2 = this.f65722d) == null || (d11 = eVar2.d()) == null || shortTvInnerPlayBean.getEp() != d11.getEp())) {
                long progress = shortTvInnerPlayBean.getProgress();
                a.C0299a.f(lg.a.f27369a, this.f65718a, "player- onPrepare, duration = " + this.f65721c.f75858u.getProgress() + ", progress = " + progress + "  this = " + this, false, 4, (Object) null);
                if (progress > 0) {
                    this.f65736r = progress;
                    com.transsion.player.orplayer.g gVar2 = this.f65728j;
                    if (gVar2 != null) {
                        gVar2.seekTo(progress);
                    }
                }
                ShortTvViewModel shortTvViewModel2 = this.f65744z;
                if (shortTvViewModel2 != null) {
                    shortTvViewModel2.O();
                }
            }
            if (!this.f65733o && !this.f65735q && (shortTvDetailListFragment = this.f65724f) != null && shortTvDetailListFragment.isVisible()) {
                a.C0299a.f(lg.a.f27369a, this.f65718a, "player- onPrepare， play~", false, 4, (Object) null);
            }
            setKeepScreenOn(true);
        }
    }

    public void onProgress(long j11, ao.e eVar) {
        Subject subject;
        LiveData H0;
        com.transsion.player.orplayer.g gVar;
        long j12;
        com.transsion.player.orplayer.g gVar2;
        long j13 = j11;
        if (!this.f65734p) {
            long max = (long) this.f65721c.f75858u.getMax();
            if (max <= 0 || max == 100 || (gVar2 = this.f65728j) == null || max != gVar2.getDuration()) {
                com.transsion.player.orplayer.g gVar3 = this.f65728j;
                if (gVar3 != null) {
                    j12 = gVar3.getDuration();
                } else {
                    j12 = 0;
                }
                if (j12 <= 0) {
                    a.C0299a.f(lg.a.f27369a, this.f65718a, "onProgress- duration <= 0, return", false, 4, (Object) null);
                    return;
                }
                W0(j12);
            }
            ss.c cVar = this.f65732n;
            if (cVar != null) {
                f.a.z(cVar, j11, (ao.e) null, 2, (Object) null);
            }
            com.transsion.shorttv.subtitle.a aVar = this.D;
            if (aVar != null) {
                aVar.d(j13);
            }
            V0(j11);
            setLoading(false);
            if (j13 > 0) {
                AppCompatImageView appCompatImageView = this.f65721c.f75848k;
                Intrinsics.g(appCompatImageView, "ivCover");
                if (appCompatImageView.getVisibility() == 0 && (gVar = this.f65728j) != null && gVar.isPlaying()) {
                    a.C0299a.f(lg.a.f27369a, this.f65718a, "onProgress-progress>= cover gone", false, 4, (Object) null);
                    AppCompatImageView appCompatImageView2 = this.f65721c.f75848k;
                    Intrinsics.g(appCompatImageView2, "ivCover");
                    yr.b.b(appCompatImageView2);
                }
            }
            ShortTvViewModel shortTvViewModel = this.f65744z;
            if (shortTvViewModel == null || (H0 = shortTvViewModel.H0()) == null) {
                subject = null;
            } else {
                subject = (Subject) H0.f();
            }
            if (subject != null && subject.getMiniTvType() == 2 && j0()) {
                long unlockFrom = ((long) subject.getUnlockFrom()) * 1000;
                if (1 <= unlockFrom && unlockFrom <= j13) {
                    com.transsion.player.orplayer.g gVar4 = this.f65728j;
                    if (gVar4 != null) {
                        gVar4.pause();
                    }
                    V();
                    K0(this.f65722d);
                } else if (unlockFrom > 0) {
                    U0(unlockFrom - j13);
                }
            }
        }
    }

    public void onRenderFirstFrame() {
        boolean z10;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65718a;
        AppCompatImageView appCompatImageView = this.f65721c.f75848k;
        Intrinsics.g(appCompatImageView, "ivCover");
        if (appCompatImageView.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.f(aVar, str, "player-   viewBinding.ivCover.isVisible:" + z10 + " onRenderFirstFrame" + this, false, 4, (Object) null);
        if (!this.K) {
            this.K = true;
            ss.c cVar = this.f65732n;
            if (cVar != null) {
                cVar.onRenderFirstFrame();
            }
        }
        setLoading(false);
        c cVar2 = this.f65738t;
        if (cVar2 != null) {
            cVar2.h();
        }
        AppCompatImageView appCompatImageView2 = this.f65721c.f75848k;
        Intrinsics.g(appCompatImageView2, "ivCover");
        yr.b.b(appCompatImageView2);
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.a(this, subtitleDownloadTable);
    }

    public void onStateChanged(u uVar, Lifecycle.Event event) {
        com.transsion.player.orplayer.g gVar;
        qs.g z02;
        ShortTvDetailListFragment shortTvDetailListFragment;
        com.transsion.player.orplayer.g gVar2;
        Lifecycle lifecycle;
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        int i11 = a.f65745a[event.ordinal()];
        if (i11 == 1) {
            this.f65735q = true;
            a.C0299a.f(lg.a.f27369a, this.f65718a, "player- onPause", false, 4, (Object) null);
            ShortTvViewModel shortTvViewModel = this.f65744z;
            if ((shortTvViewModel == null || (z02 = shortTvViewModel.z0()) == null || !z02.f(this.f65728j)) && (gVar = this.f65728j) != null) {
                gVar.pause();
            }
        } else if (i11 == 2) {
            this.f65735q = false;
            if (!this.f65733o && (shortTvDetailListFragment = this.f65724f) != null && shortTvDetailListFragment.isVisible()) {
                a.C0299a.f(lg.a.f27369a, this.f65718a, "ON_RESUME", false, 4, (Object) null);
                H0();
            }
        } else if (i11 == 5) {
            ShortTvDetailListFragment shortTvDetailListFragment2 = this.f65724f;
            if (!(shortTvDetailListFragment2 == null || (lifecycle = shortTvDetailListFragment2.getLifecycle()) == null)) {
                lifecycle.d(this);
            }
            ss.c cVar = this.f65732n;
            if (cVar != null) {
                cVar.h();
            }
            com.transsion.player.orplayer.g gVar3 = this.f65728j;
            if (gVar3 != null) {
                gVar3.removePlayerListener(this);
            }
            ss.c cVar2 = this.f65732n;
            if (cVar2 != null && (gVar2 = this.f65728j) != null) {
                gVar2.removePlayerListener(cVar2);
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        GestureDetector gestureDetector = this.f65731m;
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

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.b(this, subtitleDownloadTable);
    }

    public void onVideoPause(ao.e eVar) {
        a.C0299a.f(lg.a.f27369a, this.f65718a, "player- onVideoPause", false, 4, (Object) null);
        if (this.f65733o) {
            AppCompatImageView appCompatImageView = this.f65721c.f75850m;
            Intrinsics.g(appCompatImageView, "ivPlayStatus");
            appCompatImageView.setVisibility(0);
        }
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            f.a.G(cVar, (ao.e) null, 1, (Object) null);
        }
        com.transsion.shorttv.subtitle.a aVar = this.D;
        if (aVar != null) {
            aVar.c(false);
        }
        setKeepScreenOn(false);
        P0();
    }

    public void onVideoSizeChanged(int i11, int i12) {
        this.B = i11;
        this.C = i12;
        Z0(Integer.valueOf(i11), Integer.valueOf(i12));
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65718a;
        a.C0299a.f(aVar, str, "onVideoSizeChanged " + this, false, 4, (Object) null);
    }

    public void onVideoStart(ao.e eVar) {
        a.C0299a.f(lg.a.f27369a, this.f65718a, "player- onVideoStart", false, 4, (Object) null);
        onPrepare(eVar);
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            f.a.J(cVar, (ao.e) null, 1, (Object) null);
        }
        AppCompatImageView appCompatImageView = this.f65721c.f75850m;
        Intrinsics.g(appCompatImageView, "ivPlayStatus");
        appCompatImageView.setVisibility(8);
        com.transsion.shorttv.subtitle.a aVar = this.D;
        if (aVar != null) {
            aVar.c(true);
        }
        setLoading(false);
        setKeepScreenOn(true);
        L();
    }

    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }

    public final void reset() {
        ShortTvViewModel shortTvViewModel;
        Subject subject;
        LiveData H0;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65718a;
        js.e eVar = this.f65722d;
        a.C0299a.f(aVar, str, "playNewMedia data: " + eVar, false, 4, (Object) null);
        setKeepScreenOn(false);
        this.f65733o = false;
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.m1(false);
        }
        this.K = false;
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            cVar.e(i0(), false);
        }
        if (i0() && (shortTvViewModel = this.f65744z) != null) {
            if (shortTvViewModel == null || (H0 = shortTvViewModel.H0()) == null) {
                subject = null;
            } else {
                subject = (Subject) H0.f();
            }
            shortTvViewModel.s1(subject, this.f65722d, (long) this.f65721c.f75858u.getProgress());
        }
        AppCompatImageView appCompatImageView = this.f65721c.f75850m;
        Intrinsics.g(appCompatImageView, "ivPlayStatus");
        yr.b.b(appCompatImageView);
        this.f65736r = 0;
        V0(0);
        W0(100);
    }

    public final void setCountdownController(a1 a1Var) {
        this.V = a1Var;
    }

    /* JADX WARNING: type inference failed for: r9v4, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r10v3, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01f8, code lost:
        if (com.blankj.utilcode.util.d.a() > 1) goto L_0x01fc;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setData(js.e r24, com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment r25, java.lang.Integer r26, boolean r27, java.lang.String r28, java.lang.String r29, boolean r30, boolean r31) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r28
            java.lang.String r5 = "item"
            kotlin.jvm.internal.Intrinsics.h(r1, r5)
            java.lang.String r5 = "fragment"
            kotlin.jvm.internal.Intrinsics.h(r2, r5)
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r0.f65718a
            int r5 = r24.c()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "setData position:"
            r8.append(r9)
            r8.append(r3)
            java.lang.String r9 = "  ep:"
            r8.append(r9)
            r8.append(r5)
            java.lang.String r5 = " item:"
            r8.append(r5)
            r8.append(r1)
            java.lang.String r5 = " "
            r8.append(r5)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            r10 = 4
            r11 = 0
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            r0.f65724f = r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r27)
            r0.f65725g = r5
            r0.f65727i = r4
            r0.f65726h = r3
            androidx.fragment.app.FragmentActivity r3 = r25.getActivity()
            if (r3 == 0) goto L_0x0072
            com.transsion.shorttv.viewmodel.ShortTvViewModel r5 = r0.getViewModel(r3)
            r0.f65744z = r5
            androidx.lifecycle.v0 r5 = new androidx.lifecycle.v0
            r5.<init>((androidx.lifecycle.y0) r3)
            java.lang.Class<ws.a> r3 = ws.a.class
            androidx.lifecycle.t0 r3 = r5.a(r3)
            ws.a r3 = (ws.a) r3
            r0.A = r3
        L_0x0072:
            androidx.lifecycle.Lifecycle r3 = r25.getLifecycle()
            r3.a(r0)
            r0.f65722d = r1
            com.transsion.shorttv.bean.ShortTVItem r3 = r24.d()
            if (r3 == 0) goto L_0x0084
            r23.g0()
        L_0x0084:
            if (r30 != 0) goto L_0x008f
            ss.c r3 = new ss.c
            com.transsion.shorttv.viewmodel.ShortTvViewModel r5 = r0.f65744z
            r3.<init>(r2, r5)
            r0.f65732n = r3
        L_0x008f:
            ss.c r3 = r0.f65732n
            if (r3 == 0) goto L_0x0096
            r3.k(r4)
        L_0x0096:
            ss.c r3 = r0.f65732n
            if (r3 == 0) goto L_0x009f
            r4 = r29
            r3.j(r4)
        L_0x009f:
            ss.c r3 = r0.f65732n
            if (r3 == 0) goto L_0x00aa
            java.lang.String r4 = r25.getPageName()
            r3.r(r4)
        L_0x00aa:
            ss.c r3 = r0.f65732n
            if (r3 == 0) goto L_0x00b5
            int r4 = r24.b()
            r3.l(r4)
        L_0x00b5:
            r23.T0()
            com.transsion.shorttv.viewmodel.ShortTvViewModel r3 = r0.f65744z
            r4 = 0
            if (r3 == 0) goto L_0x01bd
            androidx.lifecycle.LiveData r3 = r3.H0()
            if (r3 == 0) goto L_0x01bd
            java.lang.Object r3 = r3.f()
            com.transsion.shorttv.bean.Subject r3 = (com.transsion.shorttv.bean.Subject) r3
            if (r3 == 0) goto L_0x01bd
            ss.c r5 = r0.f65732n
            if (r5 == 0) goto L_0x00d2
            r5.t(r3)
        L_0x00d2:
            r0.f65723e = r3
            js.e r5 = r0.f65722d
            if (r5 == 0) goto L_0x00e1
            int r5 = r5.c()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x00e2
        L_0x00e1:
            r5 = r4
        L_0x00e2:
            java.lang.String r5 = com.transsion.shorttv.utils.i.e(r5)
            com.transsion.shorttv.bean.Subject r6 = r0.f65723e
            if (r6 == 0) goto L_0x00f7
            int r6 = r6.getTotalEpisode()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r6 = com.transsion.shorttv.utils.i.e(r6)
            goto L_0x00f8
        L_0x00f7:
            r6 = r4
        L_0x00f8:
            int r7 = r24.c()
            java.lang.String r8 = " / EP"
            if (r7 != 0) goto L_0x0124
            android.content.Context r7 = r23.getContext()
            int r9 = com.transsion.shorttv.R$string.short_tv_trailer
            java.lang.String r7 = r7.getString(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r7)
            r9.append(r8)
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            ms.k0 r7 = r0.f65721c
            androidx.appcompat.widget.AppCompatTextView r7 = r7.f75862y
            r7.setText(r6)
            goto L_0x0142
        L_0x0124:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "EP"
            r7.append(r9)
            r7.append(r5)
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            ms.k0 r7 = r0.f65721c
            androidx.appcompat.widget.AppCompatTextView r7 = r7.f75862y
            r7.setText(r6)
        L_0x0142:
            com.transsion.shorttv.bean.Cover r6 = r3.getCover()
            if (r6 == 0) goto L_0x018c
            androidx.fragment.app.FragmentActivity r8 = r25.getActivity()
            if (r8 != 0) goto L_0x014f
            goto L_0x018c
        L_0x014f:
            as.b$a r7 = as.b.f64415a
            ms.k0 r2 = r0.f65721c
            com.google.android.material.imageview.ShapeableImageView r9 = r2.f75852o
            java.lang.String r2 = "ivShortCover"
            kotlin.jvm.internal.Intrinsics.g(r9, r2)
            java.lang.String r2 = r6.getUrl()
            java.lang.String r10 = ""
            if (r2 != 0) goto L_0x0163
            r2 = r10
        L_0x0163:
            r11 = 1101529088(0x41a80000, float:21.0)
            int r11 = com.blankj.utilcode.util.i.e(r11)
            r12 = 1106247680(0x41f00000, float:30.0)
            int r12 = com.blankj.utilcode.util.i.e(r12)
            java.lang.String r6 = r6.getThumbnail()
            if (r6 != 0) goto L_0x0177
            r14 = r10
            goto L_0x0178
        L_0x0177:
            r14 = r6
        L_0x0178:
            r21 = 8096(0x1fa0, float:1.1345E-41)
            r22 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r10 = r2
            as.b.a.m(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
        L_0x018c:
            com.transsion.shorttv.bean.ShortTVItem r2 = r24.d()
            if (r2 == 0) goto L_0x01a9
            com.transsion.shorttv.bean.Media r2 = r2.getVideo()
            if (r2 == 0) goto L_0x01a9
            com.transsion.shorttv.bean.Video r2 = r2.getVideoAddress()
            if (r2 == 0) goto L_0x01a9
            java.lang.Integer r6 = r2.getWidth()
            java.lang.Integer r2 = r2.getHeight()
            r0.Z0(r6, r2)
        L_0x01a9:
            ms.k0 r2 = r0.f65721c
            androidx.appcompat.widget.AppCompatTextView r2 = r2.B
            java.lang.String r6 = r3.getTitle()
            r2.setText(r6)
            com.transsion.shorttv.bean.ShortTVItem r2 = r24.d()
            r6 = r31
            r0.I0(r5, r3, r2, r6)
        L_0x01bd:
            boolean r2 = r0.F
            if (r2 != 0) goto L_0x02b4
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 < r3) goto L_0x02b4
            android.content.Context r2 = r23.getContext()
            java.lang.String r3 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.f(r2, r3)
            android.app.Activity r2 = (android.app.Activity) r2
            android.view.Window r2 = r2.getWindow()
            if (r2 == 0) goto L_0x02b4
            android.view.View r3 = r2.getDecorView()
            android.view.WindowInsets r3 = r3.getRootWindowInsets()
            if (r3 == 0) goto L_0x02b4
            int r5 = android.view.WindowInsets.Type.tappableElement()
            android.graphics.Insets r3 = r3.getInsets(r5)
            if (r3 == 0) goto L_0x02b4
            boolean r2 = com.blankj.utilcode.util.d.e(r2)
            r5 = 0
            if (r2 == 0) goto L_0x01fb
            int r2 = com.blankj.utilcode.util.d.a()
            r6 = 1
            if (r2 <= r6) goto L_0x01fb
            goto L_0x01fc
        L_0x01fb:
            r6 = r5
        L_0x01fc:
            r2 = 1098907648(0x41800000, float:16.0)
            int r2 = com.blankj.utilcode.util.i.e(r2)
            java.lang.String r7 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            java.lang.String r8 = "progressGuideline"
            if (r6 != 0) goto L_0x0265
            int r6 = r3.top
            if (r6 <= 0) goto L_0x0265
            ms.k0 r6 = r0.f65721c
            android.widget.Space r6 = r6.f75857t
            kotlin.jvm.internal.Intrinsics.g(r6, r8)
            android.view.ViewGroup$LayoutParams r8 = r6.getLayoutParams()
            if (r8 == 0) goto L_0x025f
            androidx.constraintlayout.widget.ConstraintLayout$b r8 = (androidx.constraintlayout.widget.ConstraintLayout.b) r8
            android.view.ViewGroup$LayoutParams r7 = r23.getLayoutParams()
            boolean r9 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r9 == 0) goto L_0x0228
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto L_0x0229
        L_0x0228:
            r7 = r4
        L_0x0229:
            if (r7 == 0) goto L_0x022e
            int r7 = r7.leftMargin
            goto L_0x022f
        L_0x022e:
            r7 = r5
        L_0x022f:
            android.view.ViewGroup$LayoutParams r9 = r23.getLayoutParams()
            boolean r10 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L_0x023a
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            goto L_0x023b
        L_0x023a:
            r9 = r4
        L_0x023b:
            if (r9 == 0) goto L_0x0240
            int r9 = r9.topMargin
            goto L_0x0241
        L_0x0240:
            r9 = r5
        L_0x0241:
            android.view.ViewGroup$LayoutParams r10 = r23.getLayoutParams()
            boolean r11 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto L_0x024c
            r4 = r10
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
        L_0x024c:
            if (r4 == 0) goto L_0x0250
            int r5 = r4.rightMargin
        L_0x0250:
            int r3 = r3.top
            int r2 = kotlin.ranges.RangesKt.f(r2, r3)
            r8.setMargins(r7, r9, r5, r2)
            r6.setLayoutParams(r8)
            goto L_0x02b4
        L_0x025f:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            r1.<init>(r7)
            throw r1
        L_0x0265:
            ms.k0 r3 = r0.f65721c
            android.widget.Space r3 = r3.f75857t
            kotlin.jvm.internal.Intrinsics.g(r3, r8)
            android.view.ViewGroup$LayoutParams r6 = r3.getLayoutParams()
            if (r6 == 0) goto L_0x02ae
            androidx.constraintlayout.widget.ConstraintLayout$b r6 = (androidx.constraintlayout.widget.ConstraintLayout.b) r6
            android.view.ViewGroup$LayoutParams r7 = r23.getLayoutParams()
            boolean r8 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L_0x027f
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto L_0x0280
        L_0x027f:
            r7 = r4
        L_0x0280:
            if (r7 == 0) goto L_0x0285
            int r7 = r7.leftMargin
            goto L_0x0286
        L_0x0285:
            r7 = r5
        L_0x0286:
            android.view.ViewGroup$LayoutParams r8 = r23.getLayoutParams()
            boolean r9 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r9 == 0) goto L_0x0291
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            goto L_0x0292
        L_0x0291:
            r8 = r4
        L_0x0292:
            if (r8 == 0) goto L_0x0297
            int r8 = r8.topMargin
            goto L_0x0298
        L_0x0297:
            r8 = r5
        L_0x0298:
            android.view.ViewGroup$LayoutParams r9 = r23.getLayoutParams()
            boolean r10 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L_0x02a3
            r4 = r9
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
        L_0x02a3:
            if (r4 == 0) goto L_0x02a7
            int r5 = r4.rightMargin
        L_0x02a7:
            r6.setMargins(r7, r8, r5, r2)
            r3.setLayoutParams(r6)
            goto L_0x02b4
        L_0x02ae:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            r1.<init>(r7)
            throw r1
        L_0x02b4:
            r23.b1(r24)
            r23.updateLockState(r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.setData(js.e, com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment, java.lang.Integer, boolean, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void setFirstPlayInSession(boolean z10) {
        this.f65737s = z10;
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public void setPagerLayoutManager(PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(pagerLayoutManager, "pagerLayoutManager");
        this.f65730l = pagerLayoutManager;
    }

    public final void setVideoUrl(String str) {
        Intrinsics.h(str, "url");
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            cVar.v(str);
        }
    }

    public final void showEpisodeListDialog() {
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65724f;
        Intrinsics.f(shortTvDetailListFragment, "null cannot be cast to non-null type com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment");
        shortTvDetailListFragment.n1();
    }

    public void updateLockState(js.e eVar) {
        Subject subject;
        LiveData H0;
        if (eVar != null) {
            if (!j0()) {
                W();
                V();
                return;
            }
            ShortTvViewModel shortTvViewModel = this.f65744z;
            if (shortTvViewModel == null || (H0 = shortTvViewModel.H0()) == null) {
                subject = null;
            } else {
                subject = (Subject) H0.f();
            }
            if (subject == null || subject.getMiniTvType() != 2 || subject.getUnlockFrom() <= 0) {
                K0(eVar);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x01e6  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01eb  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x025c  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0264  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01db  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void updateShortTvInfo(com.transsion.player.orplayer.g r24, com.transsion.player.ui.ORPlayerView r25, js.e r26) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r0.f65744z
            r5 = 0
            if (r4 == 0) goto L_0x001a
            androidx.lifecycle.LiveData r4 = r4.H0()
            if (r4 == 0) goto L_0x001a
            java.lang.Object r4 = r4.f()
            com.transsion.shorttv.bean.Subject r4 = (com.transsion.shorttv.bean.Subject) r4
            goto L_0x001b
        L_0x001a:
            r4 = r5
        L_0x001b:
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r0.f65718a
            java.lang.Integer r8 = r0.f65726h
            if (r4 == 0) goto L_0x0028
            java.lang.String r4 = r4.getSubjectId()
            goto L_0x0029
        L_0x0028:
            r4 = r5
        L_0x0029:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "updateShortTvInfo:"
            r9.append(r10)
            r9.append(r8)
            java.lang.String r8 = " subjectId:"
            r9.append(r8)
            r9.append(r4)
            java.lang.String r4 = r9.toString()
            r8 = 1
            r6.u(r7, r4, r8)
            boolean r4 = r23.j0()
            java.lang.String r7 = "onPageSelect position:"
            if (r4 == 0) goto L_0x0097
            java.lang.String r4 = r0.f65718a
            java.lang.Integer r9 = r0.f65726h
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r7)
            r10.append(r9)
            java.lang.String r9 = " item is locked"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r6.c(r4, r9, r8)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r0.f65744z
            if (r4 == 0) goto L_0x007a
            androidx.lifecycle.LiveData r4 = r4.H0()
            if (r4 == 0) goto L_0x007a
            java.lang.Object r4 = r4.f()
            com.transsion.shorttv.bean.Subject r4 = (com.transsion.shorttv.bean.Subject) r4
            goto L_0x007b
        L_0x007a:
            r4 = r5
        L_0x007b:
            if (r4 == 0) goto L_0x008e
            int r6 = r4.getMiniTvType()
            r9 = 2
            if (r6 != r9) goto L_0x008e
            int r4 = r4.getUnlockFrom()
            if (r4 <= 0) goto L_0x008e
            r23.J0()
            goto L_0x009d
        L_0x008e:
            if (r1 == 0) goto L_0x0093
            r24.pause()
        L_0x0093:
            r0.K0(r3)
            return
        L_0x0097:
            r23.W()
            r23.V()
        L_0x009d:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r0.f65744z
            if (r4 == 0) goto L_0x00ef
            java.util.concurrent.ConcurrentHashMap r4 = r4.u0()
            if (r4 == 0) goto L_0x00ef
            if (r3 == 0) goto L_0x00ae
            java.lang.String r6 = r26.e()
            goto L_0x00af
        L_0x00ae:
            r6 = r5
        L_0x00af:
            java.lang.Object r4 = r4.get(r6)
            androidx.lifecycle.b0 r4 = (androidx.lifecycle.b0) r4
            if (r4 == 0) goto L_0x00ef
            java.lang.Object r4 = r4.f()
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L_0x00ef
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x00c5:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x00df
            java.lang.Object r6 = r4.next()
            r9 = r6
            com.transsion.shorttv.bean.ShortTVItem r9 = (com.transsion.shorttv.bean.ShortTVItem) r9
            if (r3 == 0) goto L_0x00c5
            int r9 = r9.getEp()
            int r10 = r26.c()
            if (r9 != r10) goto L_0x00c5
            goto L_0x00e0
        L_0x00df:
            r6 = r5
        L_0x00e0:
            com.transsion.shorttv.bean.ShortTVItem r6 = (com.transsion.shorttv.bean.ShortTVItem) r6
            if (r6 == 0) goto L_0x00ef
            com.transsion.shorttv.bean.Media r4 = r6.getVideo()
            if (r4 == 0) goto L_0x00ef
            com.transsion.shorttv.bean.Video r4 = r4.getVideo()
            goto L_0x00f0
        L_0x00ef:
            r4 = r5
        L_0x00f0:
            if (r3 == 0) goto L_0x0103
            com.transsion.shorttv.bean.ShortTVItem r6 = r26.d()
            if (r6 == 0) goto L_0x0103
            com.transsion.shorttv.bean.Media r6 = r6.getVideo()
            if (r6 == 0) goto L_0x0103
            com.transsion.shorttv.bean.Video r6 = r6.getVideo()
            goto L_0x0104
        L_0x0103:
            r6 = r5
        L_0x0104:
            if (r4 != 0) goto L_0x010a
            if (r6 != 0) goto L_0x0109
            return
        L_0x0109:
            r4 = r6
        L_0x010a:
            boolean r6 = js.l.b(r26)
            if (r6 == 0) goto L_0x0133
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r3 = r0.f65718a
            java.lang.Integer r4 = r0.f65726h
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r7)
            r5.append(r4)
            java.lang.String r4 = " item is null "
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r2.c(r3, r4, r8)
            if (r1 == 0) goto L_0x0132
            r24.pause()
        L_0x0132:
            return
        L_0x0133:
            if (r1 == 0) goto L_0x0138
            r1.setPlayerListener(r0)
        L_0x0138:
            if (r2 == 0) goto L_0x015d
            if (r3 == 0) goto L_0x014d
            com.transsion.shorttv.bean.ShortTVItem r6 = r26.d()
            if (r6 == 0) goto L_0x014d
            com.transsion.shorttv.bean.Media r6 = r6.getVideo()
            if (r6 == 0) goto L_0x014d
            com.transsion.shorttv.bean.Video r6 = r6.getVideoAddress()
            goto L_0x014e
        L_0x014d:
            r6 = r5
        L_0x014e:
            r0.I(r2, r6)
            lg.a$a r9 = lg.a.f27369a
            java.lang.String r10 = r0.f65718a
            r13 = 4
            r14 = 0
            java.lang.String r11 = "addView-----"
            r12 = 0
            lg.a.C0299a.f(r9, r10, r11, r12, r13, r14)
        L_0x015d:
            java.lang.String r2 = r0.f65743y
            r0.videoStartPrepare(r2)
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r10 = r0.f65718a
            java.lang.String r6 = r4.getUrl()
            java.lang.Integer r7 = r4.getWidth()
            java.lang.Integer r9 = r4.getHeight()
            java.lang.Integer r11 = r4.getDuration()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "play url="
            r12.append(r13)
            r12.append(r6)
            java.lang.String r6 = "  width:"
            r12.append(r6)
            r12.append(r7)
            java.lang.String r6 = ",height:"
            r12.append(r6)
            r12.append(r9)
            java.lang.String r6 = ", duration: "
            r12.append(r6)
            r12.append(r11)
            java.lang.String r6 = ", builtIn = false"
            r12.append(r6)
            java.lang.String r11 = r12.toString()
            r13 = 4
            r14 = 0
            r12 = 0
            r9 = r2
            lg.a.C0299a.f(r9, r10, r11, r12, r13, r14)
            java.lang.String r6 = r4.getUrl()
            if (r6 == 0) goto L_0x026c
            if (r3 == 0) goto L_0x01d4
            int r7 = r26.c()
            com.transsion.shorttv.viewmodel.ShortTvViewModel r9 = r0.f65744z
            if (r9 == 0) goto L_0x01be
            r9.L(r7)
        L_0x01be:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r9 = r0.f65744z
            if (r9 == 0) goto L_0x01cb
            long r9 = r9.W(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r9)
            goto L_0x01cc
        L_0x01cb:
            r7 = r5
        L_0x01cc:
            if (r7 == 0) goto L_0x01d4
            long r9 = r7.longValue()
        L_0x01d2:
            r13 = r9
            goto L_0x01d7
        L_0x01d4:
            r9 = 0
            goto L_0x01d2
        L_0x01d7:
            boolean r7 = r1 instanceof lo.f
            if (r7 == 0) goto L_0x01de
            r5 = r1
            lo.f r5 = (lo.f) r5
        L_0x01de:
            if (r5 == 0) goto L_0x01eb
            java.util.Map r5 = r5.a()
            if (r5 == 0) goto L_0x01eb
            boolean r5 = r5.containsKey(r6)
            goto L_0x01ec
        L_0x01eb:
            r5 = r8
        L_0x01ec:
            if (r5 != 0) goto L_0x0225
            com.transsion.shorttv.viewmodel.ShortTvViewModel r7 = r0.f65744z
            if (r7 == 0) goto L_0x01f5
            r7.e1(r8)
        L_0x01f5:
            ao.e r7 = new ao.e
            if (r3 == 0) goto L_0x0206
            com.transsion.shorttv.bean.ShortTVItem r3 = r26.d()
            if (r3 == 0) goto L_0x0206
            int r3 = r3.getEp()
        L_0x0203:
            r18 = r3
            goto L_0x0208
        L_0x0206:
            r3 = 0
            goto L_0x0203
        L_0x0208:
            r21 = 24
            r22 = 0
            r19 = 0
            r20 = 0
            r15 = r7
            r16 = r6
            r17 = r6
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r3 = r1
            lo.f r3 = (lo.f) r3
            if (r3 == 0) goto L_0x0220
            r3.addDataSource(r7)
        L_0x0220:
            if (r3 == 0) goto L_0x0225
            r3.prepare()
        L_0x0225:
            java.lang.String r10 = r0.f65718a
            java.lang.String r3 = r4.getResolution()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "------seekTo resolution:"
            r4.append(r7)
            r4.append(r3)
            java.lang.String r3 = ",url="
            r4.append(r3)
            r4.append(r6)
            java.lang.String r3 = ", cachedProgress="
            r4.append(r3)
            r4.append(r13)
            java.lang.String r3 = r4.toString()
            java.lang.String[] r11 = new java.lang.String[]{r3}
            r3 = 4
            r4 = 0
            r12 = 0
            r9 = r2
            r7 = r13
            r13 = r3
            r14 = r4
            lg.a.C0299a.r(r9, r10, r11, r12, r13, r14)
            if (r1 == 0) goto L_0x025f
            r1.seekTo(r6, r7)
        L_0x025f:
            r0.setVideoUrl(r6)
            if (r5 != 0) goto L_0x026c
            com.transsion.shorttv.ui.widget.v0 r1 = new com.transsion.shorttv.ui.widget.v0
            r1.<init>(r0)
            r0.post(r1)
        L_0x026c:
            r23.H0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.updateShortTvInfo(com.transsion.player.orplayer.g, com.transsion.player.ui.ORPlayerView, js.e):void");
    }

    public final void updateUnlockCountdownText$shortTvLib_release(Integer num) {
        AppCompatTextView appCompatTextView;
        View view = this.R;
        if (view != null) {
            appCompatTextView = (AppCompatTextView) view.findViewById(R$id.btn_watch_ad_unlock);
        } else {
            appCompatTextView = null;
        }
        String string = getContext().getString(R$string.short_tv_locked_watch_ad_unlock_static);
        Intrinsics.g(string, "getString(...)");
        if (num != null) {
            if (appCompatTextView != null) {
                appCompatTextView.setText(string + " · " + num + "s");
            }
        } else if (appCompatTextView != null) {
            appCompatTextView.setText(string);
        }
    }

    public final void videoStartPrepare(String str) {
        int i11;
        Intrinsics.h(str, "pageFrom");
        this.K = false;
        this.f65743y = str;
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            cVar.q(str);
        }
        ss.c cVar2 = this.f65732n;
        if (cVar2 != null) {
            cVar2.o("immersive_play");
        }
        ss.c cVar3 = this.f65732n;
        if (cVar3 != null) {
            cVar3.u(SubjectType.SHORT_TV.getValue());
        }
        ss.c cVar4 = this.f65732n;
        if (cVar4 != null) {
            js.e eVar = this.f65722d;
            if (eVar != null) {
                i11 = eVar.c();
            } else {
                i11 = 0;
            }
            cVar4.m(String.valueOf(i11));
        }
        ss.c cVar5 = this.f65732n;
        if (cVar5 != null) {
            cVar5.g(this, false);
        }
        ss.c cVar6 = this.f65732n;
        if (cVar6 != null) {
            cVar6.a(0, 0);
        }
        ss.c cVar7 = this.f65732n;
        if (cVar7 != null) {
            cVar7.s(this.f65726h);
        }
        ss.c cVar8 = this.f65732n;
        if (cVar8 != null) {
            cVar8.n(this.f65737s);
        }
        setLoading(true);
        ShortTvViewModel shortTvViewModel = this.f65744z;
        if (shortTvViewModel != null) {
            shortTvViewModel.T0();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.transsion.shorttv.bean.Subject} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void watchAdToUnlock$shortTvLib_release(boolean r13) {
        /*
            r12 = this;
            ss.b r0 = ss.b.f77083a
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r12.f65744z
            r2 = 0
            if (r1 == 0) goto L_0x0014
            androidx.lifecycle.LiveData r1 = r1.H0()
            if (r1 == 0) goto L_0x0014
            java.lang.Object r1 = r1.f()
            com.transsion.shorttv.bean.Subject r1 = (com.transsion.shorttv.bean.Subject) r1
            goto L_0x0015
        L_0x0014:
            r1 = r2
        L_0x0015:
            js.e r3 = r12.f65722d
            r4 = 0
            if (r3 == 0) goto L_0x001f
            int r3 = r3.c()
            goto L_0x0020
        L_0x001f:
            r3 = r4
        L_0x0020:
            if (r13 == 0) goto L_0x0025
            java.lang.String r13 = "auto"
            goto L_0x0027
        L_0x0025:
            java.lang.String r13 = "manual"
        L_0x0027:
            java.lang.String r5 = "minitv_ad"
            r0.h(r1, r3, r5, r13)
            nh.m r13 = nh.m.f34545a
            boolean r13 = r13.e()
            if (r13 != 0) goto L_0x0044
            fs.b$a r13 = fs.b.f73077a
            android.app.Application r0 = com.blankj.utilcode.util.Utils.a()
            int r1 = com.transsion.shorttv.R$string.short_tv_no_network_toast
            java.lang.String r0 = r0.getString(r1)
            r13.e(r0)
            return
        L_0x0044:
            com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment r13 = r12.f65724f
            if (r13 == 0) goto L_0x00cd
            android.view.View r0 = r13.getView()
            if (r0 == 0) goto L_0x004f
            goto L_0x0050
        L_0x004f:
            r13 = r2
        L_0x0050:
            if (r13 != 0) goto L_0x0054
            goto L_0x00cd
        L_0x0054:
            androidx.lifecycle.u r13 = r13.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.Intrinsics.g(r13, r0)
            androidx.lifecycle.LifecycleCoroutineScope r13 = androidx.lifecycle.v.a(r13)
            com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment r0 = r12.f65724f
            if (r0 == 0) goto L_0x006e
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 != 0) goto L_0x006c
            goto L_0x006e
        L_0x006c:
            r7 = r0
            goto L_0x007d
        L_0x006e:
            android.content.Context r0 = r12.getContext()
            boolean r1 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r1 == 0) goto L_0x0079
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            goto L_0x007a
        L_0x0079:
            r0 = r2
        L_0x007a:
            if (r0 != 0) goto L_0x006c
            return
        L_0x007d:
            android.view.View r0 = r12.R
            if (r0 == 0) goto L_0x008b
            int r1 = com.transsion.shorttv.R$id.btn_watch_ad_unlock
            android.view.View r0 = r0.findViewById(r1)
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r10 = r0
            goto L_0x008c
        L_0x008b:
            r10 = r2
        L_0x008c:
            if (r10 == 0) goto L_0x0091
            r10.setEnabled(r4)
        L_0x0091:
            js.e r11 = r12.f65722d
            com.transsion.shorttv.ad.common.STCommonVideoAdHelper r0 = r12.T
            if (r0 == 0) goto L_0x009b
            r1 = 1
            com.transsion.shorttv.ad.common.STCommonVideoAdHelper.q(r0, r4, r1, r2)
        L_0x009b:
            com.transsion.shorttv.ad.common.STCommonVideoAdHelper r0 = new com.transsion.shorttv.ad.common.STCommonVideoAdHelper
            java.lang.String r1 = "ShortTvPlayerUnlockPlayScene"
            r0.<init>(r1, r13)
            r12.T = r0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r13 = r12.f65744z
            if (r13 == 0) goto L_0x00b5
            androidx.lifecycle.LiveData r13 = r13.H0()
            if (r13 == 0) goto L_0x00b5
            java.lang.Object r13 = r13.f()
            r2 = r13
            com.transsion.shorttv.bean.Subject r2 = (com.transsion.shorttv.bean.Subject) r2
        L_0x00b5:
            r8 = r2
            js.e r13 = r12.f65722d
            if (r13 == 0) goto L_0x00be
            int r4 = r13.c()
        L_0x00be:
            r9 = r4
            com.transsion.shorttv.ad.common.STCommonVideoAdHelper r13 = r12.T
            if (r13 == 0) goto L_0x00cd
            com.transsion.shorttv.ui.widget.u0 r0 = new com.transsion.shorttv.ui.widget.u0
            r5 = r0
            r6 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r13.t(r0)
        L_0x00cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvVideoItemView.watchAdToUnlock$shortTvLib_release(boolean):void");
    }

    public final void onMediaItemTransition() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65718a;
        int max = this.f65721c.f75856s.getMax();
        a.C0299a.f(aVar, str, "onMediaItemTransition: " + max + "  : " + this, false, 4, (Object) null);
        ss.c cVar = this.f65732n;
        if (cVar != null) {
            f.a.f(cVar, (ao.e) null, 1, (Object) null);
        }
        reset();
    }

    /* compiled from: source */
    public static final class g implements e.a {

        /* renamed from: a  reason: collision with root package name */
        private int f65757a;

        /* renamed from: b  reason: collision with root package name */
        private int f65758b;

        /* renamed from: c  reason: collision with root package name */
        private int f65759c;

        /* renamed from: d  reason: collision with root package name */
        private String f65760d = "";

        /* renamed from: e  reason: collision with root package name */
        private int f65761e = a0.a(1.5f);

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ShortTvVideoItemView f65762f;

        g(ShortTvVideoItemView shortTvVideoItemView) {
            this.f65762f = shortTvVideoItemView;
        }

        public void b(float f11, float f12) {
            int i11 = 0;
            if (!this.f65762f.f65734p) {
                PagerLayoutManager access$getPagerLayoutManager$p = this.f65762f.f65730l;
                if (access$getPagerLayoutManager$p != null) {
                    access$getPagerLayoutManager$p.W(false);
                }
                this.f65757a = this.f65762f.f65721c.f75856s.getProgress();
                AppCompatTextView appCompatTextView = this.f65762f.f65721c.C;
                Intrinsics.g(appCompatTextView, "tvProgressDes");
                yr.b.e(appCompatTextView);
                AppCompatSeekBar appCompatSeekBar = this.f65762f.f65721c.f75858u;
                Intrinsics.g(appCompatSeekBar, "seekBar");
                yr.b.e(appCompatSeekBar);
                ProgressBar progressBar = this.f65762f.f65721c.f75856s;
                Intrinsics.g(progressBar, "progressBar");
                yr.b.b(progressBar);
                this.f65759c = this.f65762f.f65721c.f75856s.getWidth();
                int max = this.f65762f.f65721c.f75856s.getMax();
                this.f65758b = max;
                this.f65760d = com.transsion.shorttv.utils.m.a(max);
            }
            this.f65762f.f65734p = true;
            float f13 = f12 - f11;
            int i12 = this.f65758b;
            int i13 = (int) (((float) this.f65757a) + ((f13 * ((float) i12)) / ((float) this.f65759c)));
            if (i13 >= 0) {
                if (i13 > i12) {
                    i11 = i12;
                } else {
                    i11 = i13;
                }
            }
            AppCompatTextView appCompatTextView2 = this.f65762f.f65721c.C;
            String a11 = com.transsion.shorttv.utils.m.a(i11);
            String str = this.f65760d;
            appCompatTextView2.setText(a11 + " / " + str);
            this.f65762f.V0((long) i11);
        }

        public void e() {
            PagerLayoutManager access$getPagerLayoutManager$p = this.f65762f.f65730l;
            if (access$getPagerLayoutManager$p != null) {
                access$getPagerLayoutManager$p.W(true);
            }
            if (this.f65762f.f65734p) {
                this.f65762f.f65734p = false;
                AppCompatTextView appCompatTextView = this.f65762f.f65721c.C;
                Intrinsics.g(appCompatTextView, "tvProgressDes");
                yr.b.b(appCompatTextView);
                AppCompatSeekBar appCompatSeekBar = this.f65762f.f65721c.f75858u;
                Intrinsics.g(appCompatSeekBar, "seekBar");
                yr.b.b(appCompatSeekBar);
                ProgressBar progressBar = this.f65762f.f65721c.f75856s;
                Intrinsics.g(progressBar, "progressBar");
                yr.b.e(progressBar);
                long progress = (long) this.f65762f.f65721c.f75856s.getProgress();
                js.e access$getData$p = this.f65762f.f65722d;
                if (access$getData$p == null || !js.l.a(access$getData$p)) {
                    a.C0299a.f(lg.a.f27369a, this.f65762f.f65718a, "数据还没有拉下来，不进行seek", false, 4, (Object) null);
                    return;
                }
                com.transsion.player.orplayer.g access$getOrPlayer$p = this.f65762f.f65728j;
                if (access$getOrPlayer$p != null) {
                    access$getOrPlayer$p.seekTo(progress);
                }
                com.transsion.player.orplayer.g access$getOrPlayer$p2 = this.f65762f.f65728j;
                if (access$getOrPlayer$p2 != null && !access$getOrPlayer$p2.isPlaying()) {
                    this.f65762f.H0();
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

    public void onLoopingStart() {
    }

    public void onSetDataSource() {
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvVideoItemView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvVideoItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
