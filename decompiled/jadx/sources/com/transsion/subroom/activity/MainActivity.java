package com.transsion.subroom.activity;

import ak.g;
import ak.k;
import ak.n;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.material.tabs.TabLayout;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$dimen;
import com.tn.lib.widget.toast.core.h;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.baseui.R$string;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.commercializationapi.ICommonDialogApi;
import com.transsion.home.R$id;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.home.bean.Icon;
import com.transsion.home.fragment.bottom.BottomOpFragment;
import com.transsion.home.fragment.bottom.BottomRoomFragment;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.subscription.SubscriptionBottomOpFragment;
import com.transsion.home.p000enum.BottomTabType;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.preload.MainXMLPreloadControlImp;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.player.config.RenderType;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import com.transsion.startup.StartupManager;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.subroom.R$layout;
import com.transsion.usercenter.me.MeFragment;
import com.transsion.usercenter.profile.report.ReportDialog;
import com.transsion.web.api.WebConstants;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsnet.downloader.fragment.DownloadMainFragment;
import com.transsnet.downloader.manager.DownloadStatusIconManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import hj.i;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0002\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002§\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0014¢\u0006\u0004\b \u0010\u0006J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010'J)\u0010+\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b+\u0010,J/\u00102\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00132\u000e\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0-2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u0010\u000bJ\u0019\u00108\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010\u0010J\r\u0010;\u001a\u00020\t¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010\u0006J\u000f\u0010=\u001a\u00020\u000eH\u0016¢\u0006\u0004\b=\u0010\u0010J'\u0010B\u001a\u00020\t2\u0006\u0010>\u001a\u00020.2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?H\u0016¢\u0006\u0004\bB\u0010CJ4\u0010I\u001a\u00020\t2#\u0010H\u001a\u001f\u0012\u0013\u0012\u00110.¢\u0006\f\bE\u0012\b\bF\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\t\u0018\u00010DH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0013H\u0016¢\u0006\u0004\bK\u0010\u0015J\u000f\u0010L\u001a\u00020\u000eH\u0016¢\u0006\u0004\bL\u0010\u0010J\u000f\u0010M\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010\u0006J\u000f\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bN\u0010\u0006J\u000f\u0010O\u001a\u00020\tH\u0002¢\u0006\u0004\bO\u0010\u0006J\u000f\u0010P\u001a\u00020\tH\u0002¢\u0006\u0004\bP\u0010\u0006J\u000f\u0010Q\u001a\u00020\tH\u0002¢\u0006\u0004\bQ\u0010\u0006J\u0019\u0010T\u001a\u00020\t2\b\u0010S\u001a\u0004\u0018\u00010RH\u0002¢\u0006\u0004\bT\u0010UJ\u001f\u0010Y\u001a\u00020\t2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010VH\u0002¢\u0006\u0004\bY\u0010ZJ\u001f\u0010]\u001a\u00020\t2\u000e\u0010\\\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010[H\u0002¢\u0006\u0004\b]\u0010ZJ\u001f\u0010^\u001a\u00020\u000e2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010[H\u0002¢\u0006\u0004\b^\u0010_J-\u0010f\u001a\u00020e2\u0006\u0010`\u001a\u00020W2\n\u0010c\u001a\u00060aR\u00020b2\b\u0010d\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bf\u0010gJ-\u0010j\u001a\u00020\t2\b\u0010h\u001a\u0004\u0018\u00010W2\b\u0010i\u001a\u0004\u0018\u00010e2\b\u0010d\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bj\u0010kJ\u001f\u0010m\u001a\u00020\t2\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010VH\u0002¢\u0006\u0004\bm\u0010ZJ\u001b\u0010o\u001a\u0004\u0018\u00010n2\b\u0010h\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bo\u0010pJ\u001b\u0010q\u001a\u0004\u0018\u00010n2\b\u0010h\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bq\u0010pJ\u001f\u0010t\u001a\u00020\t2\u0006\u0010r\u001a\u00020n2\u0006\u0010s\u001a\u00020.H\u0002¢\u0006\u0004\bt\u0010uJ\u0019\u0010w\u001a\u00020\t2\b\u0010`\u001a\u0004\u0018\u00010vH\u0002¢\u0006\u0004\bw\u0010xJ\u0019\u0010y\u001a\u00020\t2\b\u0010d\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\u00132\u0006\u0010{\u001a\u00020.H\u0002¢\u0006\u0004\b|\u0010}J\u0017\u0010\u001a\u00020\u00132\u0006\u0010~\u001a\u00020.H\u0002¢\u0006\u0004\b\u0010}J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J$\u0010\u0001\u001a\u00020\t2\u0007\u0010\u0001\u001a\u00020\u00132\u0007\u0010\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J>\u0010\u0001\u001a\u00020\t2\t\u0010\u0001\u001a\u0004\u0018\u00010e2\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\u0007\u0010\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J\u001b\u0010\u0001\u001a\u00020\t2\u0007\u0010\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J%\u0010\u0001\u001a\u00020\u00132\b\u0010~\u001a\u0004\u0018\u00010.2\u0007\u0010\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J\u001d\u0010\u0001\u001a\u00020\t2\t\b\u0002\u0010\u0001\u001a\u00020?H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J%\u0010\u0001\u001a\u00020\t2\b\u0010h\u001a\u0004\u0018\u00010W2\u0007\u0010\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0001\u0010\u0006J\u0011\u0010 \u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b \u0001\u0010\u0006J\u0011\u0010¡\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b¡\u0001\u0010\u0006J\u0016\u0010¢\u0001\u001a\u00020\t*\u00020eH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b¤\u0001\u0010\u0006J\u0011\u0010¥\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b¥\u0001\u0010\u0006R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010­\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R&\u0010±\u0001\u001a\u000f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020n0®\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001a\u0010³\u0001\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\"\u0010²\u0001R\u0019\u0010¶\u0001\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¸\u0001\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b·\u0001\u0010µ\u0001R\u0019\u0010»\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u0019\u0010½\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010º\u0001R\u0018\u0010¾\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b:\u0010º\u0001R#\u0010Ä\u0001\u001a\u0005\u0018\u00010¿\u00018BX\u0002¢\u0006\u0010\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0019\u0010Ç\u0001\u001a\u00020.8\u0006@\u0006X\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010É\u0001\u001a\u00020.8\u0006@\u0006X\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Æ\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010µ\u0001R\u0019\u0010Í\u0001\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010µ\u0001R\u001a\u0010Ñ\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001b\u0010Ô\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001b\u0010×\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010Ù\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010º\u0001R\u0019\u0010Û\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010º\u0001R\u001b\u0010Ý\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Æ\u0001R!\u0010â\u0001\u001a\u00030Þ\u00018BX\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010Á\u0001\u001a\u0006\bà\u0001\u0010á\u0001R\u0019\u0010ä\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bã\u0001\u0010º\u0001R\u0019\u0010æ\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bå\u0001\u0010º\u0001R\u0019\u0010è\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bç\u0001\u0010º\u0001R!\u0010í\u0001\u001a\u00030é\u00018BX\u0002¢\u0006\u0010\n\u0006\bê\u0001\u0010Á\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\u001e\u0010ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\t0î\u00018\u0002X\u0004¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u001a\u0010ó\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bò\u0001\u0010Ð\u0001R\u0019\u0010õ\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bô\u0001\u0010º\u0001R\u001a\u0010ù\u0001\u001a\u00030ö\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010ú\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u0019\u0010ÿ\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010º\u0001R\u0018\u0010\u0002\u001a\u00030\u00028\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010\u0002¨\u0006\u0002"}, d2 = {"Lcom/transsion/subroom/activity/MainActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lau/a;", "Lcom/transsion/home/preload/a;", "Lvl/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "V0", "()Lau/a;", "", "isTranslucent", "()Z", "isChangeStatusBar", "isStatusDark", "", "statusColor", "()I", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onBackPressed", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroy", "Lcom/transsion/home/preload/b;", "d", "()Lcom/transsion/home/preload/b;", "isWhiteFont", "isHomeFragment", "changeStatusFontColor", "(ZZ)V", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "outState", "onSaveInstanceState", "Landroid/view/MotionEvent;", "event", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "i", "W0", "loadTwoLevelAd", "hasAd", "action", "", "distance", "progress", "onAction", "(Ljava/lang/String;FF)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "state", "callback", "setStateCallback", "(Lkotlin/jvm/functions/Function1;)V", "getTipViewBottomMargin", "isShowMemberPushViewTip", "H0", "N0", "x1", "h1", "C1", "Lcom/transsion/home/bean/AppTab;", "homeTab", "I1", "(Lcom/transsion/home/bean/AppTab;)V", "", "Lcom/transsion/home/bean/BottomTabItem;", "bottomTabs", "G0", "(Ljava/util/List;)V", "", "notEmptyBottomTabs", "X0", "I0", "(Ljava/util/List;)Z", "tab", "Lcom/google/android/material/tabs/TabLayout$TabView;", "Lcom/google/android/material/tabs/TabLayout;", "view", "selectedTabItem", "Landroid/view/View;", "S1", "(Lcom/transsion/home/bean/BottomTabItem;Lcom/google/android/material/tabs/TabLayout$TabView;Lcom/transsion/home/bean/BottomTabItem;)Landroid/view/View;", "tabItem", "tabView", "N1", "(Lcom/transsion/home/bean/BottomTabItem;Landroid/view/View;Lcom/transsion/home/bean/BottomTabItem;)V", "tabs", "e1", "Landroidx/fragment/app/Fragment;", "M0", "(Lcom/transsion/home/bean/BottomTabItem;)Landroidx/fragment/app/Fragment;", "R0", "fragment", "tag", "P1", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Lcom/google/android/material/tabs/TabLayout$Tab;", "z1", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "D1", "(Lcom/transsion/home/bean/BottomTabItem;)V", "tabType", "U0", "(Ljava/lang/String;)I", "tabCode", "T0", "initPlayer", "Y0", "status", "size", "O1", "(II)V", "J1", "L1", "vTips", "Landroidx/appcompat/widget/AppCompatTextView;", "tvStatus", "Landroidx/appcompat/widget/AppCompatImageView;", "ivDownloadFail", "Q1", "(Landroid/view/View;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatImageView;I)V", "L0", "R1", "routerPosition", "H1", "(I)V", "G1", "tabId", "S0", "(Ljava/lang/String;I)I", "k1", "bottomMargin", "J0", "(F)V", "isUserAction", "F1", "(Lcom/transsion/home/bean/BottomTabItem;Z)V", "E1", "Z0", "f1", "F0", "(Landroid/view/View;)V", "B1", "A1", "Lny/e;", "a", "Lny/e;", "onDownloadIconStatusListener", "Lcom/transsion/home/fragment/home/HomeFragment;", "b", "Lcom/transsion/home/fragment/home/HomeFragment;", "homeFragment", "", "c", "Ljava/util/Map;", "mFragments", "Landroidx/fragment/app/Fragment;", "currentFragment", "e", "I", "defaultIndex", "f", "currentFragmentIndex", "g", "Z", "mVideoTabIsWhite", "h", "kidsDialogShown", "widgetDialogShowing", "Lcom/transsnet/loginapi/ILoginApi;", "j", "Lkotlin/Lazy;", "O0", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "k", "Ljava/lang/String;", "mTopTabCode", "l", "mBottomTabCode", "m", "mInitTabId", "n", "mSecondTabIndex", "", "o", "J", "mBackTime", "p", "Lcom/transsion/home/preload/b;", "xmlPreload", "q", "Lcom/transsion/home/bean/AppTab;", "mCurrentHomeTab", "r", "runOnce", "s", "isShowHotTips", "t", "showHotTabCode", "Ldu/b;", "u", "P0", "()Ldu/b;", "mbUpdateManager", "v", "mHomeStatusWhite", "w", "isBottomTabLargeType", "x", "isUserBottomTabClickAction", "Lcom/transsion/usercenter/profile/f;", "y", "Q0", "()Lcom/transsion/usercenter/profile/f;", "noticeViewModel", "Lkotlin/Function0;", "z", "Lkotlin/jvm/functions/Function0;", "onConfigLoadedCallback", "A", "lastClickTime", "B", "isColdStart", "Lcom/transsion/subroom/activity/MainDialogAdManager;", "C", "Lcom/transsion/subroom/activity/MainDialogAdManager;", "mainDialogAdManager", "Lcom/transsion/subroom/activity/SecondFloorHelper;", "D", "Lcom/transsion/subroom/activity/SecondFloorHelper;", "secondFloorHelper", "E", "shouldShowGuide", "com/transsion/subroom/activity/MainActivity$c", "F", "Lcom/transsion/subroom/activity/MainActivity$c;", "hiSdkInitListener", "G", "app_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MainActivity extends BaseActivity<au.a> implements com.transsion.home.preload.a, vl.b {
    public static final a G = new a((DefaultConstructorMarker) null);
    private long A;
    private boolean B = true;
    private MainDialogAdManager C = new MainDialogAdManager();
    private SecondFloorHelper D;
    private boolean E = true;
    private final c F = new c(this);

    /* renamed from: a  reason: collision with root package name */
    private ny.e f2070a;

    /* renamed from: b  reason: collision with root package name */
    private HomeFragment f2071b;

    /* renamed from: c  reason: collision with root package name */
    private Map f2072c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private Fragment f2073d;

    /* renamed from: e  reason: collision with root package name */
    private int f2074e;

    /* renamed from: f  reason: collision with root package name */
    private int f2075f = this.f2074e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f2076g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2077h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f2078i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f2079j = LazyKt.b(new p());

    /* renamed from: k  reason: collision with root package name */
    public String f2080k = "UgcTrending";

    /* renamed from: l  reason: collision with root package name */
    public String f2081l = BottomTabType.TAB_CODE_HOME;

    /* renamed from: m  reason: collision with root package name */
    public int f2082m = -1;

    /* renamed from: n  reason: collision with root package name */
    public int f2083n = -1;

    /* renamed from: o  reason: collision with root package name */
    private long f2084o;

    /* renamed from: p  reason: collision with root package name */
    private com.transsion.home.preload.b f2085p;

    /* renamed from: q  reason: collision with root package name */
    private AppTab f2086q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f2087r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f2088s = true;

    /* renamed from: t  reason: collision with root package name */
    private String f2089t = "";

    /* renamed from: u  reason: collision with root package name */
    private final Lazy f2090u = LazyKt.b(new q());

    /* renamed from: v  reason: collision with root package name */
    private boolean f2091v = true;

    /* renamed from: w  reason: collision with root package name */
    private boolean f2092w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f2093x = true;

    /* renamed from: y  reason: collision with root package name */
    private final Lazy f2094y = LazyKt.b(new r(this));

    /* renamed from: z  reason: collision with root package name */
    private final Function0 f2095z = new s(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends AbstractCoroutineContextElement implements j0 {
        public b(j0.a aVar) {
            super(aVar);
        }

        public void o(CoroutineContext coroutineContext, Throwable th2) {
            a.C0299a aVar = lg.a.f27369a;
            String message = th2.getMessage();
            aVar.i("MainActivity", "coroutineExceptionHandler " + message, true);
            th2.printStackTrace();
        }
    }

    /* compiled from: source */
    public static final class c implements com.transsion.ad.hi.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MainActivity f66742a;

        c(MainActivity mainActivity) {
            this.f66742a = mainActivity;
        }

        public void onInitSuccess() {
            this.f66742a.A1();
        }
    }

    /* compiled from: source */
    public static final class d implements ny.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MainActivity f66743a;

        d(MainActivity mainActivity) {
            this.f66743a = mainActivity;
        }

        public void a(int i11, int i12) {
            if (((au.a) this.f66743a.getMViewBinding()).f64449m.getTabCount() > 3) {
                this.f66743a.O1(i11, i12);
            }
        }
    }

    /* compiled from: source */
    public static final class e implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MainActivity f66744a;

        e(MainActivity mainActivity) {
            this.f66744a = mainActivity;
        }

        public void onTabReselected(TabLayout.Tab tab) {
            a.C0299a.f(lg.a.f27369a, "MainActivity", "onTabReselected", false, 4, (Object) null);
        }

        public void onTabSelected(TabLayout.Tab tab) {
            Object obj;
            a.C0299a aVar = lg.a.f27369a;
            if (tab != null) {
                obj = tab.getTag();
            } else {
                obj = null;
            }
            a.C0299a.f(aVar, "MainActivity", "onTabSelected --> tag = " + obj, false, 4, (Object) null);
            this.f66744a.z1(tab);
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            a.C0299a.f(lg.a.f27369a, "MainActivity", "onTabUnselected", false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66745a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66745a = function1;
        }

        public final Function a() {
            return this.f66745a;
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
            this.f66745a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final void A1() {
        BiddingNativeManager.Companion companion = BiddingNativeManager.f51374y;
        BiddingNativeManager.Companion.b(companion, "VideoStartBidScene", (Map) null, 2, (Object) null);
        BiddingNativeManager.Companion.b(companion, "DownloadListScene", (Map) null, 2, (Object) null);
        BiddingNativeManager.Companion.b(companion, "StreamingMediaContentScene", (Map) null, 2, (Object) null);
        BiddingNativeManager.Companion.b(companion, "DownloadCenterAppDistributionScene", (Map) null, 2, (Object) null);
        BiddingNativeManager.Companion.b(companion, "SearchHotNativeScene", (Map) null, 2, (Object) null);
        BiddingIconAdManager.Companion companion2 = BiddingIconAdManager.f51295s;
        BiddingIconAdManager.Companion.b(companion2, "StreamerIconAdScene", (Map) null, 2, (Object) null);
        companion2.a("StreamVideoBackInterstitialScene", (Map) null);
    }

    private final void B1() {
        HiSavanaAdManager hiSavanaAdManager = HiSavanaAdManager.f51475a;
        if (!hiSavanaAdManager.i()) {
            hiSavanaAdManager.e(this.F);
        } else {
            A1();
        }
    }

    private final void C1() {
        List<BottomTabItem> bottomTabs;
        String str;
        I1(PreloadTrendingData.f1831n.a().F());
        AppTab appTab = this.f2086q;
        if (appTab != null && (bottomTabs = appTab.getBottomTabs()) != null) {
            a.C0299a aVar = lg.a.f27369a;
            AppTab appTab2 = this.f2086q;
            Boolean bool = null;
            if (appTab2 != null) {
                str = appTab2.getVersion();
            } else {
                str = null;
            }
            AppTab appTab3 = this.f2086q;
            if (appTab3 != null) {
                bool = Boolean.valueOf(appTab3.isUgcEnabled());
            }
            aVar.c("PreloadTrending", "bottomTab build from cache1 " + str + " ugcMode " + bool, true);
            G0(bottomTabs);
        }
    }

    private final void D1(BottomTabItem bottomTabItem) {
        BottomTabItem bottomTabItem2;
        List<BottomTabItem> bottomTabs;
        TabLayout tabLayout = ((au.a) getMViewBinding()).f64449m;
        int tabCount = tabLayout.getTabCount();
        for (int i11 = 0; i11 < tabCount; i11++) {
            try {
                Result.Companion companion = Result.Companion;
                AppTab appTab = this.f2086q;
                TabLayout.TabView tabView = null;
                if (appTab == null || (bottomTabs = appTab.getBottomTabs()) == null) {
                    bottomTabItem2 = null;
                } else {
                    bottomTabItem2 = (BottomTabItem) CollectionsKt.l0(bottomTabs, i11);
                }
                TabLayout.Tab tabAt = tabLayout.getTabAt(i11);
                if (tabAt != null) {
                    tabView = tabAt.view;
                }
                N1(bottomTabItem2, tabView, bottomTabItem);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    private final void E1() {
        List<BottomTabItem> bottomTabs;
        AppTab appTab = this.f2086q;
        if (appTab != null && (bottomTabs = appTab.getBottomTabs()) != null) {
            for (BottomTabItem bottomTabItem : bottomTabs) {
                i.f61672a.D("main_page", MapsKt.m(TuplesKt.a(WebConstants.TAB_CODE, bottomTabItem.getBtTabCode()), TuplesKt.a("tab_type", bottomTabItem.getBtTabType()), TuplesKt.a("tab_name", bottomTabItem.getName())));
            }
        }
    }

    private final void F0(View view) {
        Integer num;
        if (view.getId() == R$id.image_red_tips && !com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_is_family_mode_badge", true) && (num = (Integer) Q0().h().f()) != null && num.intValue() == 0) {
            view.setVisibility(8);
        }
    }

    private final void F1(BottomTabItem bottomTabItem, boolean z10) {
        String str;
        String str2;
        String str3 = null;
        if (bottomTabItem != null) {
            str = bottomTabItem.getBtTabCode();
        } else {
            str = null;
        }
        Pair a11 = TuplesKt.a(WebConstants.TAB_CODE, str);
        if (bottomTabItem != null) {
            str2 = bottomTabItem.getBtTabType();
        } else {
            str2 = null;
        }
        Pair a12 = TuplesKt.a("tab_type", str2);
        if (bottomTabItem != null) {
            str3 = bottomTabItem.getName();
        }
        i.f61672a.p("main_page", MapsKt.m(a11, a12, TuplesKt.a("tab_name", str3), TuplesKt.a("tab_user_click", String.valueOf(z10))));
    }

    private final void G0(List list) {
        List<BottomTabItem> list2;
        List<BottomTabItem> list3 = null;
        if (list != null) {
            list2 = CollectionsKt.U0(list);
        } else {
            list2 = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            lg.a.f27369a.c("MainActivity", "bottom tabs 异常兜底", true);
            I1(PreloadTrendingData.f1831n.a().A(this));
            AppTab appTab = this.f2086q;
            if (appTab != null) {
                list3 = appTab.getBottomTabs();
            }
            list2 = list3;
        }
        E1();
        e1(list2);
        X0(list2);
        Y0();
        J1();
        L1();
        k1();
    }

    private final void G1() {
        if (!m.f34545a.e()) {
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MainActivity$routerToDownloadsFragment$1(this, (Continuation<? super MainActivity$routerToDownloadsFragment$1>) null), 3, (Object) null);
        }
    }

    private final void H0() {
        ConfigBean c11 = sm.f.f2508c.a().c("sa_key_kid_mode_feature_enable", true);
        StartupManager.a aVar = StartupManager.f2057g;
        if (aVar.a().d0() || c11 != null) {
            N0();
            return;
        }
        a.C0299a.f(lg.a.f27369a, "MainActivity", "config not loaded yet, wait for config callback.", false, 4, (Object) null);
        aVar.a().z(this.f2095z);
    }

    /* access modifiers changed from: private */
    public final void H1(int i11) {
        TabLayout tabLayout = ((au.a) getMViewBinding()).f64449m;
        this.f2093x = false;
        tabLayout.selectTab(tabLayout.getTabAt(i11));
        this.f2093x = true;
    }

    private final boolean I0(List list) {
        int i11;
        boolean z10;
        int i12;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        BottomTabItem bottomTabItem = null;
        if (list != null) {
            int size = list.size() / 2;
            int i13 = 0;
            BottomTabItem bottomTabItem2 = null;
            for (Object next : list) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                BottomTabItem bottomTabItem3 = (BottomTabItem) next;
                if (bottomTabItem3.isLargeUiType()) {
                    if (i13 != size) {
                        Icon icon = bottomTabItem3.getIcon();
                        if (icon != null) {
                            icon.setDefaultBigIcon((String) null);
                        }
                        Icon icon2 = bottomTabItem3.getIcon();
                        if (icon2 != null) {
                            icon2.setSelectBigIcon((String) null);
                        }
                    } else {
                        bottomTabItem2 = bottomTabItem3;
                    }
                }
                i13 = i14;
            }
            bottomTabItem = bottomTabItem2;
        }
        if (bottomTabItem == null || i11 % 2 != 1) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f2092w = z10;
        Group group = ((au.a) getMViewBinding()).f64441e;
        Intrinsics.g(group, "largeBottomBg");
        int i15 = 8;
        if (this.f2092w) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        group.setVisibility(i12);
        ImageView imageView = ((au.a) getMViewBinding()).f64448l;
        Intrinsics.g(imageView, "tabBg");
        if (!this.f2092w) {
            i15 = 0;
        }
        imageView.setVisibility(i15);
        if (bottomTabItem != null) {
            return true;
        }
        return false;
    }

    private final void I1(AppTab appTab) {
        boolean z10;
        this.f2086q = appTab;
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("MainActivity", "setCurrentHomeTab :" + appTab, true);
        g gVar = g.f50097a;
        if (appTab != null) {
            z10 = appTab.isUgcEnabled();
        } else {
            z10 = false;
        }
        gVar.e(z10);
    }

    private final void J0(float f11) {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.x(f11);
        }
    }

    private final void J1() {
        TabLayout.TabView tabView;
        int T0 = T0(BottomTabType.TAB_CODE_HOME);
        TabLayout.Tab tabAt = ((au.a) getMViewBinding()).f64449m.getTabAt(T0);
        if (tabAt != null && (tabView = tabAt.view) != null) {
            tabView.setOnClickListener(new k(this, T0));
        }
    }

    static /* synthetic */ void K0(MainActivity mainActivity, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 50.0f;
        }
        mainActivity.J0(f11);
    }

    /* access modifiers changed from: private */
    public static final void K1(MainActivity mainActivity, int i11, View view) {
        if (mainActivity.f2075f == i11) {
            if (System.currentTimeMillis() - mainActivity.A < 500) {
                HomeFragment homeFragment = mainActivity.f2071b;
                if (homeFragment != null) {
                    homeFragment.c1();
                }
                mainActivity.A = 0;
                return;
            }
            mainActivity.A = System.currentTimeMillis();
        }
    }

    private final void L0() {
        if (!this.f2087r) {
            this.f2087r = true;
            t1 unused = k.d(v.a(this), new b(j0.f75208k1), (CoroutineStart) null, new MainActivity$createDelayTask$1(this, (Continuation<? super MainActivity$createDelayTask$1>) null), 2, (Object) null);
        }
    }

    private final void L1() {
        BottomTabItem bottomTabItem;
        TabLayout.TabView tabView;
        List<BottomTabItem> bottomTabs;
        int T0 = T0(BottomTabType.TAB_CODE_COMMUNITY);
        TabLayout.Tab tabAt = ((au.a) getMViewBinding()).f64449m.getTabAt(T0);
        AppTab appTab = this.f2086q;
        if (appTab == null || (bottomTabs = appTab.getBottomTabs()) == null) {
            bottomTabItem = null;
        } else {
            bottomTabItem = (BottomTabItem) CollectionsKt.l0(bottomTabs, T0);
        }
        if (tabAt != null && (tabView = tabAt.view) != null) {
            tabView.setOnClickListener(new n(this, T0, bottomTabItem));
        }
    }

    private final Fragment M0(BottomTabItem bottomTabItem) {
        boolean z10;
        int i11;
        Fragment fragment = null;
        if (bottomTabItem == null) {
            return null;
        }
        String btTabType = bottomTabItem.getBtTabType();
        if (Intrinsics.c(btTabType, BottomTabType.HOME.getValue())) {
            a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> homeFragment", false, 4, (Object) null);
            Fragment k02 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
            if (k02 instanceof HomeFragment) {
                return (HomeFragment) k02;
            }
            return new HomeFragment();
        } else if (Intrinsics.c(btTabType, BottomTabType.SHORT_TV.getValue())) {
            a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> ShortTVDiscoverFragment", false, 4, (Object) null);
            Fragment k03 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
            if (k03 instanceof ShortTVDiscoverFragment) {
                return (ShortTVDiscoverFragment) k03;
            }
            return ShortTVDiscoverFragment.a.b(ShortTVDiscoverFragment.I, false, (Bundle) null, 2, (Object) null);
        } else if (Intrinsics.c(btTabType, BottomTabType.OPERATION.getValue())) {
            a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> BottomOpFragment:" + bottomTabItem.getOperateTabId(), false, 4, (Object) null);
            Fragment k04 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
            if (k04 instanceof BottomOpFragment) {
                return (BottomOpFragment) k04;
            }
            BottomOpFragment.a aVar = BottomOpFragment.f53997c;
            Integer operateTabId = bottomTabItem.getOperateTabId();
            if (operateTabId != null) {
                i11 = operateTabId.intValue();
            } else {
                i11 = HomeTabId.Companion.e();
            }
            return aVar.a(i11, bottomTabItem.getBtTabCode());
        } else {
            if (Intrinsics.c(btTabType, BottomTabType.PREMIUM.getValue())) {
                a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> memberFragment", false, 4, (Object) null);
                Fragment k05 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
                Class<IMemberApi> cls = IMemberApi.class;
                if (k05 != null) {
                    IMemberApi iMemberApi = (IMemberApi) TheRouter.d(cls, new Object[0]);
                    if (iMemberApi != null) {
                        z10 = iMemberApi.j(k05);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        fragment = k05;
                    }
                }
                IMemberApi iMemberApi2 = (IMemberApi) TheRouter.d(cls, new Object[0]);
                if (iMemberApi2 != null) {
                    fragment = iMemberApi2.r();
                }
            } else if (Intrinsics.c(btTabType, BottomTabType.DOWNLOAD.getValue())) {
                a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> DownloadMainFragment", false, 4, (Object) null);
                Fragment k06 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
                if (k06 instanceof DownloadMainFragment) {
                    return (DownloadMainFragment) k06;
                }
                return DownloadMainFragment.f70884h.a(0);
            } else if (Intrinsics.c(btTabType, BottomTabType.H5TAB.getValue())) {
                a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> WebFragmentV2 --> " + bottomTabItem.getUrl(), false, 4, (Object) null);
                Fragment k07 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
                if (k07 instanceof WebFragmentV2) {
                    fragment = (WebFragmentV2) k07;
                } else {
                    fragment = WebFragmentV2.A.b();
                    fragment.setArguments(androidx.core.os.d.b(TuplesKt.a("url", bottomTabItem.getUrl()), TuplesKt.a(WebConstants.FIELD_TOOL_BAR_HIDDEN, Boolean.TRUE), TuplesKt.a(WebConstants.TAB_CODE, bottomTabItem.getBtTabCode()), TuplesKt.a(WebConstants.BOTTOM_MARGIN, Integer.valueOf((int) getResources().getDimension(R$dimen.tab_bottom_show_height)))));
                }
            } else if (Intrinsics.c(btTabType, BottomTabType.ME.getValue())) {
                a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> MeFragment", false, 4, (Object) null);
                Fragment k08 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
                if (k08 instanceof MeFragment) {
                    return (MeFragment) k08;
                }
                return MeFragment.f69010p.a();
            } else if (Intrinsics.c(btTabType, BottomTabType.ROOM.getValue())) {
                a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> BottomRoomFragment", false, 4, (Object) null);
                Fragment k09 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
                if (k09 instanceof BottomRoomFragment) {
                    return (BottomRoomFragment) k09;
                }
                return new BottomRoomFragment();
            } else if (Intrinsics.c(btTabType, BottomTabType.SUBSCRIPTION.getValue())) {
                a.C0299a.f(lg.a.f27369a, "MainActivity", "createFragment() --> SubscriptionBottomOpFragment", false, 4, (Object) null);
                Fragment k010 = getSupportFragmentManager().k0(bottomTabItem.getBtTabCode());
                if (k010 instanceof SubscriptionBottomOpFragment) {
                    return (SubscriptionBottomOpFragment) k010;
                }
                return SubscriptionBottomOpFragment.f54383c.a(0, "");
            } else {
                WebFragmentV2 b11 = WebFragmentV2.A.b();
                b11.setArguments(androidx.core.os.d.b(TuplesKt.a("url", "https://moviebox.ng/home"), TuplesKt.a(WebConstants.FIELD_TOOL_BAR_HIDDEN, Boolean.TRUE)));
                return b11;
            }
            return fragment;
        }
    }

    /* access modifiers changed from: private */
    public static final void M1(MainActivity mainActivity, int i11, BottomTabItem bottomTabItem, View view) {
        BottomRoomFragment bottomRoomFragment;
        if (mainActivity.f2075f == i11 && !com.transsion.baseui.util.c.f52699a.a(view.getId(), 1000)) {
            try {
                Result.Companion companion = Result.Companion;
                Fragment R0 = mainActivity.R0(bottomTabItem);
                Unit unit = null;
                if (R0 instanceof BottomRoomFragment) {
                    bottomRoomFragment = (BottomRoomFragment) R0;
                } else {
                    bottomRoomFragment = null;
                }
                if (bottomRoomFragment != null) {
                    bottomRoomFragment.b0();
                    unit = Unit.f74408a;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    private final void N0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MainActivity$doShowKidsDialog$1(this, (Continuation<? super MainActivity$doShowKidsDialog$1>) null), 3, (Object) null);
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [kotlin.Unit] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void N1(com.transsion.home.bean.BottomTabItem r12, android.view.View r13, com.transsion.home.bean.BottomTabItem r14) {
        /*
            r11 = this;
            if (r13 == 0) goto L_0x01ec
            com.transsion.home.bean.AppTab r0 = r11.f2086q
            if (r0 == 0) goto L_0x0011
            java.util.List r0 = r0.getBottomTabs()
            if (r0 == 0) goto L_0x0011
            int r0 = r0.size()
            goto L_0x0012
        L_0x0011:
            r0 = 5
        L_0x0012:
            r1 = 4
            if (r0 < r1) goto L_0x001d
            int r1 = com.blankj.utilcode.util.y.e()
            int r1 = r1 / r0
            r13.setMinimumWidth(r1)
        L_0x001d:
            int r0 = com.transsion.home.R$id.tv_tab
            android.view.View r0 = r13.findViewById(r0)
            com.tn.lib.widget.TnTextView r0 = (com.tn.lib.widget.TnTextView) r0
            r1 = 0
            if (r0 == 0) goto L_0x0033
            if (r12 == 0) goto L_0x002f
            java.lang.String r2 = r12.getName()
            goto L_0x0030
        L_0x002f:
            r2 = r1
        L_0x0030:
            r0.setText(r2)
        L_0x0033:
            boolean r14 = kotlin.jvm.internal.Intrinsics.c(r14, r12)
            java.lang.String r0 = ""
            java.lang.String r2 = "getContext(...)"
            if (r14 == 0) goto L_0x0089
            if (r12 == 0) goto L_0x0047
            java.lang.String r14 = r12.getSelectIcon()
            if (r14 != 0) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r0 = r14
        L_0x0047:
            com.transsion.subroom.activity.a r14 = com.transsion.subroom.activity.a.f66789a
            int r14 = r14.b(r12)
            android.content.Context r3 = r13.getContext()
            kotlin.jvm.internal.Intrinsics.g(r3, r2)
            android.graphics.Typeface r3 = jg.a.c(r3)
            if (r12 == 0) goto L_0x0065
            com.transsion.home.bean.Text r4 = r12.getText()
            if (r4 == 0) goto L_0x0065
            java.lang.String r4 = r4.getSelectColor()
            goto L_0x0066
        L_0x0065:
            r4 = r1
        L_0x0066:
            if (r4 == 0) goto L_0x0082
            int r4 = r4.length()
            if (r4 != 0) goto L_0x006f
            goto L_0x0082
        L_0x006f:
            if (r12 == 0) goto L_0x007c
            com.transsion.home.bean.Text r4 = r12.getText()
            if (r4 == 0) goto L_0x007c
            java.lang.String r4 = r4.getSelectColor()
            goto L_0x007d
        L_0x007c:
            r4 = r1
        L_0x007d:
            int r4 = android.graphics.Color.parseColor(r4)
            goto L_0x00d4
        L_0x0082:
            int r4 = com.tn.lib.widget.R$color.text_01
            int r4 = androidx.core.content.b.getColor(r11, r4)
            goto L_0x00d4
        L_0x0089:
            if (r12 == 0) goto L_0x0093
            java.lang.String r14 = r12.getDefaultIcon()
            if (r14 != 0) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r0 = r14
        L_0x0093:
            com.transsion.subroom.activity.a r14 = com.transsion.subroom.activity.a.f66789a
            int r14 = r14.a(r12)
            android.content.Context r3 = r13.getContext()
            kotlin.jvm.internal.Intrinsics.g(r3, r2)
            android.graphics.Typeface r3 = jg.a.d(r3)
            if (r12 == 0) goto L_0x00b1
            com.transsion.home.bean.Text r4 = r12.getText()
            if (r4 == 0) goto L_0x00b1
            java.lang.String r4 = r4.getDefaultColor()
            goto L_0x00b2
        L_0x00b1:
            r4 = r1
        L_0x00b2:
            if (r4 == 0) goto L_0x00ce
            int r4 = r4.length()
            if (r4 != 0) goto L_0x00bb
            goto L_0x00ce
        L_0x00bb:
            if (r12 == 0) goto L_0x00c8
            com.transsion.home.bean.Text r4 = r12.getText()
            if (r4 == 0) goto L_0x00c8
            java.lang.String r4 = r4.getDefaultColor()
            goto L_0x00c9
        L_0x00c8:
            r4 = r1
        L_0x00c9:
            int r4 = android.graphics.Color.parseColor(r4)
            goto L_0x00d4
        L_0x00ce:
            int r4 = com.tn.lib.widget.R$color.text_02
            int r4 = androidx.core.content.b.getColor(r11, r4)
        L_0x00d4:
            int r5 = com.transsion.home.R$id.tv_tab
            android.view.View r5 = r13.findViewById(r5)
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L_0x00e4
            r5.setTextColor(r4)
            r5.setTypeface(r3)
        L_0x00e4:
            int r3 = com.transsion.home.R$id.image_tab_icon
            android.view.View r3 = r13.findViewById(r3)
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            if (r3 == 0) goto L_0x014f
            if (r12 == 0) goto L_0x00fa
            boolean r4 = r12.isLargeUiType()
            r5 = 1
            if (r4 != r5) goto L_0x00fa
            r4 = 1116733440(0x42900000, float:72.0)
            goto L_0x00fc
        L_0x00fa:
            r4 = 1103101952(0x41c00000, float:24.0)
        L_0x00fc:
            lg.a$a r5 = lg.a.f27369a
            if (r12 == 0) goto L_0x0105
            java.lang.String r6 = r12.getName()
            goto L_0x0106
        L_0x0105:
            r6 = r1
        L_0x0106:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "setTabUI() -->name:"
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = " drawableUrl = "
            r7.append(r6)
            r7.append(r0)
            java.lang.String r6 = ", width = "
            r7.append(r6)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "MainActivity"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            ej.f$a r5 = ej.f.f61182a
            android.content.Context r6 = r3.getContext()
            kotlin.jvm.internal.Intrinsics.g(r6, r2)
            ej.f$b r2 = r5.m(r6)
            ej.f$b r0 = r2.g(r0)
            ej.f$b r14 = r0.i(r14)
            int r0 = com.blankj.utilcode.util.a0.a(r4)
            ej.f$b r14 = r14.m(r0)
            r14.d(r3)
        L_0x014f:
            int r14 = com.transsion.home.R$id.iv_download_fail
            android.view.View r14 = r13.findViewById(r14)
            androidx.appcompat.widget.AppCompatImageView r14 = (androidx.appcompat.widget.AppCompatImageView) r14
            if (r14 == 0) goto L_0x015e
            int r0 = com.transsnet.downloader.R$mipmap.ic_download_status_fail_dark
            r14.setImageResource(r0)
        L_0x015e:
            int r14 = com.transsion.home.R$id.tv_download_status
            android.view.View r14 = r13.findViewById(r14)
            androidx.appcompat.widget.AppCompatTextView r14 = (androidx.appcompat.widget.AppCompatTextView) r14
            if (r14 == 0) goto L_0x016d
            int r0 = com.transsnet.downloader.R$drawable.shape_download_icon_status_dark
            r14.setBackgroundResource(r0)
        L_0x016d:
            int r14 = com.transsion.home.R$id.tv_red_tips
            android.view.View r13 = r13.findViewById(r14)
            androidx.appcompat.widget.AppCompatTextView r13 = (androidx.appcompat.widget.AppCompatTextView) r13
            if (r12 == 0) goto L_0x017c
            com.transsion.home.bean.Badge r14 = r12.getBadge()
            goto L_0x017d
        L_0x017c:
            r14 = r1
        L_0x017d:
            if (r14 == 0) goto L_0x01e7
            boolean r14 = r11.f2088s
            if (r14 == 0) goto L_0x01e7
            com.transsion.baselib.report.launch.b r14 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r14 = r14.b()
            java.lang.String r0 = "tab_hot_tips_is_show"
            r2 = 0
            boolean r14 = r14.getBoolean(r0, r2)
            if (r14 != 0) goto L_0x01e7
            if (r13 == 0) goto L_0x0197
            jg.c.k(r13)
        L_0x0197:
            if (r13 == 0) goto L_0x01a6
            android.app.Application r14 = com.blankj.utilcode.util.Utils.a()
            int r0 = com.transsion.subroom.R$string.bottom_tab_tips_hot
            java.lang.String r14 = r14.getString(r0)
            r13.setText(r14)
        L_0x01a6:
            kotlin.Result$Companion r14 = kotlin.Result.Companion     // Catch:{ all -> 0x01b7 }
            if (r13 == 0) goto L_0x01be
            com.transsion.home.bean.Badge r14 = r12.getBadge()     // Catch:{ all -> 0x01b7 }
            if (r14 == 0) goto L_0x01b9
            java.lang.String r14 = r14.getText()     // Catch:{ all -> 0x01b7 }
            if (r14 == 0) goto L_0x01b9
            goto L_0x01bb
        L_0x01b7:
            r13 = move-exception
            goto L_0x01d7
        L_0x01b9:
            java.lang.String r14 = "Hot"
        L_0x01bb:
            r13.setText(r14)     // Catch:{ all -> 0x01b7 }
        L_0x01be:
            if (r13 == 0) goto L_0x01d3
            com.transsion.home.bean.Badge r14 = r12.getBadge()     // Catch:{ all -> 0x01b7 }
            if (r14 == 0) goto L_0x01ca
            java.lang.String r1 = r14.getBgHue()     // Catch:{ all -> 0x01b7 }
        L_0x01ca:
            int r14 = android.graphics.Color.parseColor(r1)     // Catch:{ all -> 0x01b7 }
            r13.setBackgroundColor(r14)     // Catch:{ all -> 0x01b7 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x01b7 }
        L_0x01d3:
            kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x01b7 }
            goto L_0x01e0
        L_0x01d7:
            kotlin.Result$Companion r14 = kotlin.Result.Companion
            java.lang.Object r13 = kotlin.ResultKt.a(r13)
            kotlin.Result.m1constructorimpl(r13)
        L_0x01e0:
            java.lang.String r12 = r12.getBtTabCode()
            r11.f2089t = r12
            goto L_0x01ec
        L_0x01e7:
            if (r13 == 0) goto L_0x01ec
            jg.c.g(r13)
        L_0x01ec:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subroom.activity.MainActivity.N1(com.transsion.home.bean.BottomTabItem, android.view.View, com.transsion.home.bean.BottomTabItem):void");
    }

    private final ILoginApi O0() {
        return (ILoginApi) this.f2079j.getValue();
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [android.view.View] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void O1(int r6, int r7) {
        /*
            r5 = this;
            com.transsion.home.enum.BottomTabType r0 = com.transsion.home.p000enum.BottomTabType.DOWNLOAD
            java.lang.String r0 = r0.getValue()
            int r0 = r5.U0(r0)
            g4.a r1 = r5.getMViewBinding()
            au.a r1 = (au.a) r1
            com.google.android.material.tabs.TabLayout r1 = r1.f64449m
            com.google.android.material.tabs.TabLayout$Tab r0 = r1.getTabAt(r0)
            r1 = 0
            if (r0 == 0) goto L_0x0024
            com.google.android.material.tabs.TabLayout$TabView r2 = r0.view
            if (r2 == 0) goto L_0x0024
            int r3 = com.transsion.home.R$id.image_red_tips
            android.view.View r2 = r2.findViewById(r3)
            goto L_0x0025
        L_0x0024:
            r2 = r1
        L_0x0025:
            if (r0 == 0) goto L_0x0034
            com.google.android.material.tabs.TabLayout$TabView r3 = r0.view
            if (r3 == 0) goto L_0x0034
            int r4 = com.transsion.home.R$id.tv_download_status
            android.view.View r3 = r3.findViewById(r4)
            androidx.appcompat.widget.AppCompatTextView r3 = (androidx.appcompat.widget.AppCompatTextView) r3
            goto L_0x0035
        L_0x0034:
            r3 = r1
        L_0x0035:
            if (r0 == 0) goto L_0x0044
            com.google.android.material.tabs.TabLayout$TabView r0 = r0.view
            if (r0 == 0) goto L_0x0044
            int r1 = com.transsion.home.R$id.iv_download_fail
            android.view.View r0 = r0.findViewById(r1)
            r1 = r0
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
        L_0x0044:
            if (r6 == 0) goto L_0x008a
            r0 = 1
            if (r6 == r0) goto L_0x007a
            r4 = 2
            if (r6 == r4) goto L_0x006a
            r4 = 4
            if (r6 == r4) goto L_0x0066
            r4 = 5
            if (r6 == r4) goto L_0x0062
            r7 = 6
            if (r6 == r7) goto L_0x0056
            goto L_0x0099
        L_0x0056:
            if (r2 == 0) goto L_0x0099
            boolean r6 = jg.c.i(r2)
            if (r6 != r0) goto L_0x0099
            r5.F0(r2)
            goto L_0x0099
        L_0x0062:
            r5.Q1(r2, r3, r1, r7)
            goto L_0x0099
        L_0x0066:
            r5.Q1(r2, r3, r1, r7)
            goto L_0x0099
        L_0x006a:
            if (r1 == 0) goto L_0x006f
            jg.c.k(r1)
        L_0x006f:
            if (r2 == 0) goto L_0x0074
            r5.F0(r2)
        L_0x0074:
            if (r3 == 0) goto L_0x0099
            jg.c.g(r3)
            goto L_0x0099
        L_0x007a:
            if (r2 == 0) goto L_0x007f
            r5.F0(r2)
        L_0x007f:
            if (r3 == 0) goto L_0x0084
            jg.c.g(r3)
        L_0x0084:
            if (r1 == 0) goto L_0x0099
            jg.c.g(r1)
            goto L_0x0099
        L_0x008a:
            if (r2 == 0) goto L_0x008f
            r5.F0(r2)
        L_0x008f:
            if (r3 == 0) goto L_0x0094
            jg.c.g(r3)
        L_0x0094:
            if (r1 == 0) goto L_0x0099
            jg.c.g(r1)
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subroom.activity.MainActivity.O1(int, int):void");
    }

    private final du.b P0() {
        return (du.b) this.f2090u.getValue();
    }

    private final void P1(Fragment fragment, String str) {
        if (!Intrinsics.c(this.f2073d, fragment)) {
            a.C0299a aVar = lg.a.f27369a;
            boolean isAdded = fragment.isAdded();
            aVar.c("MainActivity", "showFragment() --> tag:" + str + " isAdded:" + isAdded, true);
            w p11 = getSupportFragmentManager().p();
            Fragment fragment2 = this.f2073d;
            if (fragment2 != null) {
                p11.p(fragment2);
            }
            this.f2073d = fragment;
            if (!fragment.isAdded()) {
                p11.c(com.transsion.subroom.R$id.container, fragment, str);
                p11.y(fragment);
                p11.l();
                return;
            }
            p11.y(fragment);
            p11.l();
        }
    }

    private final com.transsion.usercenter.profile.f Q0() {
        return (com.transsion.usercenter.profile.f) this.f2094y.getValue();
    }

    private final void Q1(View view, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, int i11) {
        String str;
        if (view != null) {
            F0(view);
        }
        if (appCompatImageView != null) {
            jg.c.g(appCompatImageView);
        }
        if (i11 > 0) {
            if (i11 > 99) {
                str = "99+";
            } else {
                str = String.valueOf(i11);
            }
            if (appCompatTextView != null) {
                jg.c.k(appCompatTextView);
            }
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
        } else if (appCompatTextView != null) {
            jg.c.g(appCompatTextView);
        }
    }

    private final Fragment R0(BottomTabItem bottomTabItem) {
        String btTabCode;
        if (bottomTabItem == null || (btTabCode = bottomTabItem.getBtTabCode()) == null) {
            return null;
        }
        Fragment fragment = (Fragment) this.f2072c.get(btTabCode);
        if (fragment != null) {
            return fragment;
        }
        Fragment k02 = getSupportFragmentManager().k0(btTabCode);
        if (k02 != null) {
            this.f2072c.put(btTabCode, k02);
            if (k02 instanceof HomeFragment) {
                this.f2071b = (HomeFragment) k02;
            }
            return k02;
        }
        Fragment M0 = M0(bottomTabItem);
        if (M0 != null) {
            this.f2072c.put(btTabCode, M0);
            if (M0 instanceof HomeFragment) {
                this.f2071b = (HomeFragment) M0;
            }
            if (Intrinsics.c(bottomTabItem.getBtTabType(), BottomTabType.NOVEL.getValue())) {
                uj.a.f63753a.d(this);
            }
        }
        return M0;
    }

    private final void R1() {
        List<BottomTabItem> list;
        int i11;
        HomeFragment homeFragment;
        BottomTabItem bottomTabItem;
        int S0 = S0(this.f2081l, this.f2082m);
        AppTab appTab = this.f2086q;
        String str = null;
        if (appTab != null) {
            list = appTab.getBottomTabs();
        } else {
            list = null;
        }
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        if (S0 < i11 && S0 >= 0) {
            if (S0 != this.f2075f) {
                H1(S0);
            }
            if (!(list == null || (bottomTabItem = list.get(S0)) == null)) {
                str = bottomTabItem.getBtTabCode();
            }
            if (Intrinsics.c(str, BottomTabType.TAB_CODE_HOME) && (homeFragment = this.f2071b) != null) {
                homeFragment.u1(this.f2080k, this.f2083n);
            }
        }
    }

    /* access modifiers changed from: private */
    public final int S0(String str, int i11) {
        List<BottomTabItem> bottomTabs;
        if (i11 >= 0 && i11 < 5) {
            str = BottomTabType.TAB_CODE_HOME;
            if (!(i11 == 0 || i11 == 1)) {
                if (i11 == 2) {
                    str = BottomTabType.TAB_CODE_SHORT_TV;
                } else if (i11 == 3) {
                    str = BottomTabType.TAB_CODE_ME;
                } else if (i11 == 4) {
                    str = BottomTabType.TAB_CODE_PREMIUM;
                } else if (i11 == 5) {
                    str = BottomTabType.TAB_CODE_MUSIC;
                }
            }
        }
        AppTab appTab = this.f2086q;
        int i12 = 0;
        if (!(appTab == null || (bottomTabs = appTab.getBottomTabs()) == null)) {
            int i13 = 0;
            for (Object next : bottomTabs) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                if (Intrinsics.c(((BottomTabItem) next).getBtTabCode(), str)) {
                    i12 = i13;
                }
                i13 = i14;
            }
        }
        return i12;
    }

    private final View S1(BottomTabItem bottomTabItem, TabLayout.TabView tabView, BottomTabItem bottomTabItem2) {
        int i11;
        LayoutInflater from = LayoutInflater.from(this);
        if (bottomTabItem.isLargeUiType()) {
            i11 = R$layout.layout_center_bottom_tab;
        } else {
            i11 = com.transsion.home.R$layout.tab_bottom;
        }
        View inflate = from.inflate(i11, tabView, false);
        N1(bottomTabItem, inflate, bottomTabItem2);
        Intrinsics.g(inflate, "apply(...)");
        return inflate;
    }

    private final int T0(String str) {
        List<BottomTabItem> bottomTabs;
        AppTab appTab = this.f2086q;
        int i11 = -1;
        if (!(appTab == null || (bottomTabs = appTab.getBottomTabs()) == null)) {
            int i12 = 0;
            for (Object next : bottomTabs) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                if (Intrinsics.c(((BottomTabItem) next).getBtTabCode(), str)) {
                    i11 = i12;
                }
                i12 = i13;
            }
        }
        return i11;
    }

    private final int U0(String str) {
        List<BottomTabItem> bottomTabs;
        AppTab appTab = this.f2086q;
        int i11 = 0;
        if (!(appTab == null || (bottomTabs = appTab.getBottomTabs()) == null)) {
            int i12 = 0;
            for (Object next : bottomTabs) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                if (Intrinsics.c(((BottomTabItem) next).getBtTabType(), str)) {
                    i11 = i12;
                }
                i12 = i13;
            }
        }
        return i11;
    }

    private final void X0(List list) {
        int i11;
        boolean z10;
        ((au.a) getMViewBinding()).f64449m.removeAllTabs();
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        String string = bVar.b().getString("tab_hot_tips_version", "");
        AppTab appTab = this.f2086q;
        if (appTab != null && !TextUtils.equals(string, appTab.getBadgeVer())) {
            bVar.b().putBoolean("tab_hot_tips_is_show", false);
        }
        I0(list);
        this.f2093x = false;
        int i12 = this.f2075f;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        if (i12 >= i11) {
            this.f2075f = this.f2074e;
        }
        if (list != null) {
            int i13 = 0;
            for (Object next : list) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                BottomTabItem bottomTabItem = (BottomTabItem) next;
                TabLayout tabLayout = ((au.a) getMViewBinding()).f64449m;
                TabLayout.Tab newTab = ((au.a) getMViewBinding()).f64449m.newTab();
                newTab.setTag(bottomTabItem.getBtTabCode());
                TabLayout.TabView tabView = newTab.view;
                Intrinsics.g(tabView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                newTab.setCustomView(S1(bottomTabItem, tabView, (BottomTabItem) list.get(this.f2075f)));
                if (this.f2075f == i13) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                tabLayout.addTab(newTab, z10);
                i13 = i14;
            }
        }
        this.f2093x = true;
        f1();
    }

    private final void Y0() {
        this.f2070a = new d(this);
        DownloadStatusIconManager.a aVar = DownloadStatusIconManager.f2235h;
        DownloadStatusIconManager a11 = aVar.a();
        ny.e eVar = this.f2070a;
        Intrinsics.f(eVar, "null cannot be cast to non-null type com.transsnet.downloader.callback.OnDownloadIconStatusListener");
        a11.o(eVar);
        aVar.a().r();
    }

    private final void Z0() {
        t tVar = new t(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = aq.f.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        Lifecycle.State state2 = state;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state2, y0.c().d(), false, tVar);
        u uVar = new u(this);
        String name2 = cx.a.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state2, y0.c().d(), false, uVar);
        v vVar = new v(this);
        String name3 = n.class.getName();
        Intrinsics.g(name3, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name3, state2, y0.c().d(), false, vVar);
        w wVar = new w(this);
        String name4 = vl.a.class.getName();
        Intrinsics.g(name4, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name4, state2, y0.c().d(), false, wVar);
    }

    /* access modifiers changed from: private */
    public static final Unit a1(MainActivity mainActivity, aq.f fVar) {
        Intrinsics.h(fVar, "it");
        com.transsion.room.helper.n.f60490a.c(mainActivity);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b1(MainActivity mainActivity, cx.a aVar) {
        Intrinsics.h(aVar, "it");
        mainActivity.f2075f = mainActivity.f2074e;
        PreloadTrendingData.a aVar2 = PreloadTrendingData.f1831n;
        aVar2.a().z();
        aVar2.a().Q("");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit c1(MainActivity mainActivity, n nVar) {
        Intrinsics.h(nVar, "it");
        mainActivity.f2075f = mainActivity.f2074e;
        PreloadTrendingData.a aVar = PreloadTrendingData.f1831n;
        aVar.a().z();
        aVar.a().G();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(MainActivity mainActivity, vl.a aVar) {
        Intrinsics.h(aVar, "it");
        mainActivity.f2075f = mainActivity.f2074e;
        PreloadTrendingData.a aVar2 = PreloadTrendingData.f1831n;
        aVar2.a().z();
        aVar2.a().Q("");
        return Unit.f74408a;
    }

    private final void e1(List list) {
        int i11;
        BottomTabItem bottomTabItem;
        String str;
        String btTabCode;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "MainActivity", "initFragment() --> 初始化Fragment数据，延迟加载模式", false, 4, (Object) null);
        getSupportFragmentManager().l1((String) null, 1);
        this.f2072c.clear();
        this.f2071b = null;
        int i12 = this.f2075f;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        if (i12 < i11) {
            if (list != null) {
                bottomTabItem = (BottomTabItem) list.get(this.f2075f);
            } else {
                bottomTabItem = null;
            }
            if (bottomTabItem == null || !bottomTabItem.isOpenLandPage()) {
                Fragment M0 = M0(bottomTabItem);
                if (M0 != null) {
                    Map map = this.f2072c;
                    String str2 = "";
                    if (bottomTabItem == null || (str = bottomTabItem.getBtTabCode()) == null) {
                        str = str2;
                    }
                    map.put(str, M0);
                    if (M0 instanceof HomeFragment) {
                        this.f2071b = (HomeFragment) M0;
                    }
                    if (!(bottomTabItem == null || (btTabCode = bottomTabItem.getBtTabCode()) == null)) {
                        str2 = btTabCode;
                    }
                    P1(M0, str2);
                    return;
                }
                return;
            }
            String url = bottomTabItem.getUrl();
            if (url != null) {
                k.h(url, (String) null, 1, (Object) null);
            }
            TabLayout tabLayout = ((au.a) getMViewBinding()).f64449m;
            this.f2093x = false;
            tabLayout.selectTab(tabLayout.getTabAt(this.f2075f));
            this.f2093x = true;
            return;
        }
        aVar.i("MainActivity", "showFragment index error : " + this.f2075f + ", ", true);
    }

    private final void f1() {
        TabLayout.Tab tabAt;
        TabLayout.TabView tabView;
        ImageView imageView;
        int U0 = U0(BottomTabType.ME.getValue());
        if (com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_is_family_mode_badge", true) && (tabAt = ((au.a) getMViewBinding()).f64449m.getTabAt(U0)) != null && (tabView = tabAt.view) != null && (imageView = (ImageView) tabView.findViewById(R$id.image_red_tips)) != null) {
            jg.c.k(imageView);
            l lVar = new l(this, imageView);
            String name = cx.b.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, lVar);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit g1(MainActivity mainActivity, ImageView imageView, cx.b bVar) {
        Intrinsics.h(bVar, "it");
        mainActivity.F0(imageView);
        return Unit.f74408a;
    }

    private final void h1() {
        a.C0299a.f(lg.a.f27369a, "MainActivity", "initTabs() --> 开始创建Tab了", false, 4, (Object) null);
        ((au.a) getMViewBinding()).f64449m.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new e(this));
        C1();
        PreloadTrendingData.a aVar = PreloadTrendingData.f1831n;
        aVar.a().C().j(this, new f(new h(this)));
        aVar.a().D().j(this, new f(new i(this)));
        if (!aVar.a().M()) {
            aVar.a().z();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r0, r2) == false) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit i1(com.transsion.subroom.activity.MainActivity r6, com.transsion.home.bean.AppTab r7) {
        /*
            com.transsion.home.bean.AppTab r0 = r6.f2086q
            r1 = 0
            if (r0 == 0) goto L_0x0023
            if (r7 == 0) goto L_0x000c
            java.lang.String r0 = r7.getVersion()
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            if (r0 == 0) goto L_0x0068
            java.lang.String r0 = r7.getVersion()
            com.transsion.home.bean.AppTab r2 = r6.f2086q
            if (r2 == 0) goto L_0x001c
            java.lang.String r2 = r2.getVersion()
            goto L_0x001d
        L_0x001c:
            r2 = r1
        L_0x001d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
            if (r0 != 0) goto L_0x0068
        L_0x0023:
            r6.I1(r7)
            lg.a$a r0 = lg.a.f27369a
            com.transsion.home.bean.AppTab r2 = r6.f2086q
            if (r2 == 0) goto L_0x0031
            java.lang.String r2 = r2.getVersion()
            goto L_0x0032
        L_0x0031:
            r2 = r1
        L_0x0032:
            com.transsion.home.bean.AppTab r3 = r6.f2086q
            if (r3 == 0) goto L_0x003f
            boolean r3 = r3.isUgcEnabled()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L_0x0040
        L_0x003f:
            r3 = r1
        L_0x0040:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "bottomTab build from cache2: "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = " ugcMode "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            r3 = 1
            java.lang.String r4 = "PreloadTrending"
            r0.c(r4, r2, r3)
            if (r7 == 0) goto L_0x0065
            java.util.List r1 = r7.getBottomTabs()
        L_0x0065:
            r6.G0(r1)
        L_0x0068:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subroom.activity.MainActivity.i1(com.transsion.subroom.activity.MainActivity, com.transsion.home.bean.AppTab):kotlin.Unit");
    }

    private final void initPlayer() {
        bo.b bVar = bo.b.f50376a;
        bo.d dVar = r1;
        bo.d dVar2 = new bo.d(RenderType.SURFACE_VIEW, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, (String) null, 131070, (DefaultConstructorMarker) null);
        bVar.d(dVar);
    }

    /* access modifiers changed from: private */
    public static final Unit j1(MainActivity mainActivity, AppTab appTab) {
        String str;
        List<BottomTabItem> list;
        Boolean bool;
        String str2;
        String str3;
        Collection bottomTabs;
        a.C0299a aVar = lg.a.f27369a;
        List<BottomTabItem> list2 = null;
        if (appTab != null) {
            str = appTab.getVersion();
        } else {
            str = null;
        }
        if (appTab != null) {
            list = appTab.getBottomTabs();
        } else {
            list = null;
        }
        if (appTab != null) {
            bool = Boolean.valueOf(appTab.isUgcEnabled());
        } else {
            bool = null;
        }
        aVar.c("PreloadTrending", "bottomTab has observed " + str + " " + list + " ugcMode" + bool, true);
        if (appTab != null) {
            str2 = appTab.getVersion();
        } else {
            str2 = null;
        }
        if (str2 != null) {
            String version = appTab.getVersion();
            AppTab appTab2 = mainActivity.f2086q;
            if (appTab2 != null) {
                str3 = appTab2.getVersion();
            } else {
                str3 = null;
            }
            if (!Intrinsics.c(version, str3) && (bottomTabs = appTab.getBottomTabs()) != null && !bottomTabs.isEmpty()) {
                mainActivity.I1(appTab);
                AppTab appTab3 = mainActivity.f2086q;
                if (appTab3 != null) {
                    list2 = appTab3.getBottomTabs();
                }
                a.C0299a.f(aVar, "PreloadTrending", "bottomTab build from net:" + list2, false, 4, (Object) null);
                mainActivity.G0(appTab.getBottomTabs());
            }
        }
        return Unit.f74408a;
    }

    private final void k1() {
        TabLayout.TabView tabView;
        TabLayout.Tab tabAt = ((au.a) getMViewBinding()).f64449m.getTabAt(U0(BottomTabType.ME.getValue()));
        if (tabAt != null) {
            tabView = tabAt.view;
        } else {
            tabView = null;
        }
        if (tabView != null) {
            tabView.post(new j(this, tabView));
        }
    }

    /* access modifiers changed from: private */
    public static final void l1(MainActivity mainActivity, TabLayout.TabView tabView) {
        mainActivity.Q0().h().j(mainActivity, new f(new o(tabView, mainActivity)));
        mainActivity.Q0().d();
    }

    /* access modifiers changed from: private */
    public static final Unit m1(TabLayout.TabView tabView, MainActivity mainActivity, Integer num) {
        View findViewById = tabView.findViewById(R$id.image_red_tips);
        if (findViewById != null) {
            if (num.intValue() > 0) {
                jg.c.k(findViewById);
            } else {
                mainActivity.F0(findViewById);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n1(MainActivity mainActivity) {
        a.C0299a.f(lg.a.f27369a, "MainActivity", "MainActivity second floor guide finished", false, 4, (Object) null);
        mainActivity.C.E(mainActivity);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi o1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final du.b p1() {
        return new du.b();
    }

    /* access modifiers changed from: private */
    public static final com.transsion.usercenter.profile.f q1(MainActivity mainActivity) {
        return (com.transsion.usercenter.profile.f) new v0((androidx.lifecycle.y0) mainActivity).a(com.transsion.usercenter.profile.f.class);
    }

    /* access modifiers changed from: private */
    public static final Unit r1(MainActivity mainActivity) {
        mainActivity.runOnUiThread(new c(mainActivity));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void s1(MainActivity mainActivity) {
        if (!mainActivity.isDestroyed() && !mainActivity.isFinishing()) {
            mainActivity.N0();
        }
    }

    /* access modifiers changed from: private */
    public static final void t1(MainActivity mainActivity) {
        ILoginApi O0 = mainActivity.O0();
        hr.a aVar = hr.a.f73775a;
        String string = mainActivity.getString(R$string.base_app_name);
        Intrinsics.g(string, "getString(...)");
        aVar.d(string, new e(O0), new f(), new g());
    }

    /* access modifiers changed from: private */
    public static final String u1(ILoginApi iLoginApi) {
        UserInfo i11;
        if (iLoginApi == null || (i11 = iLoginApi.i()) == null) {
            return null;
        }
        return i11.getUserId();
    }

    /* access modifiers changed from: private */
    public static final Unit v1(Context context, String str, String str2, com.transsion.share.share.a aVar) {
        Intrinsics.h(context, "content");
        Intrinsics.h(str2, "mSubjectId");
        ReportDialog a11 = ReportDialog.f69347h.a(str, str2);
        a11.A0(aVar);
        a11.k0(context, "report");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w1(String str) {
        Intrinsics.h(str, "it");
        h.f33286a.l(str);
        return Unit.f74408a;
    }

    private final void x1() {
        a.C0299a.f(lg.a.f27369a, "MainActivity", "onCreateNext() --> 首页开始初始化了", false, 4, (Object) null);
        h1();
        initPlayer();
        ((au.a) getMViewBinding()).f64440d.setBackgroundResource(R$color.bg_04);
        G1();
        if (!tp.e.f63736a.f(this, NoticePermissionFrom.APP_START)) {
            this.f2078i = com.transsion.mbwidget.d.f55196a.i(new d(this));
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.h();
        }
        ox.e.f76209a.b().e();
    }

    /* access modifiers changed from: private */
    public static final Unit y1(MainActivity mainActivity) {
        mainActivity.f2078i = false;
        if (!mainActivity.f2077h) {
            mainActivity.f2077h = true;
            mainActivity.H0();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void z1(TabLayout.Tab tab) {
        List<BottomTabItem> list;
        int i11;
        BottomTabItem bottomTabItem;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z10;
        String str6;
        if (tab != null) {
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                iMemberApi.G();
            }
            AppTab appTab = this.f2086q;
            String str7 = null;
            if (appTab != null) {
                list = appTab.getBottomTabs();
            } else {
                list = null;
            }
            if (list != null) {
                i11 = list.size();
            } else {
                i11 = 0;
            }
            int position = tab.getPosition();
            if (position >= 0 && position < i11) {
                if (list != null) {
                    bottomTabItem = (BottomTabItem) CollectionsKt.l0(list, tab.getPosition());
                } else {
                    bottomTabItem = null;
                }
                F1(bottomTabItem, this.f2093x);
                if (bottomTabItem == null || !bottomTabItem.isOpenLandPage()) {
                    if (bottomTabItem != null) {
                        str = bottomTabItem.getBtTabCode();
                    } else {
                        str = null;
                    }
                    if (Intrinsics.c(str, this.f2089t)) {
                        this.f2088s = false;
                        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
                        MMKV b11 = bVar.b();
                        AppTab appTab2 = this.f2086q;
                        if (appTab2 != null) {
                            str6 = appTab2.getBadgeVer();
                        } else {
                            str6 = null;
                        }
                        b11.putString("tab_hot_tips_version", str6);
                        bVar.b().putBoolean("tab_hot_tips_is_show", true);
                    }
                    D1(bottomTabItem);
                    this.f2075f = tab.getPosition();
                    Fragment R0 = R0(bottomTabItem);
                    if (R0 == null) {
                        a.C0299a aVar = lg.a.f27369a;
                        if (bottomTabItem != null) {
                            str7 = bottomTabItem.getBtTabCode();
                        }
                        aVar.i("MainActivity", "onTabSelected() --> fragment is null for tab:" + str7, true);
                        return;
                    }
                    if (bottomTabItem == null || (str2 = bottomTabItem.getBtTabCode()) == null) {
                        str2 = "";
                    }
                    P1(R0, str2);
                    if (bottomTabItem != null) {
                        str3 = bottomTabItem.getBtTabType();
                    } else {
                        str3 = null;
                    }
                    BottomTabType bottomTabType = BottomTabType.HOME;
                    if (Intrinsics.c(str3, bottomTabType.getValue())) {
                        BaseActivity.changeStatusFontColor$default(this, this.f2091v, false, 2, (Object) null);
                    } else {
                        if (bottomTabItem == null || !bottomTabItem.getStatusWhite()) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        BaseActivity.changeStatusFontColor$default(this, z10, false, 2, (Object) null);
                    }
                    if (bottomTabItem != null) {
                        str4 = bottomTabItem.getBtTabType();
                    } else {
                        str4 = null;
                    }
                    if (!Intrinsics.c(str4, bottomTabType.getValue())) {
                        if (bottomTabItem != null) {
                            str5 = bottomTabItem.getBtTabType();
                        } else {
                            str5 = null;
                        }
                        if (!Intrinsics.c(str5, BottomTabType.PREMIUM.getValue())) {
                            K0(this, 0.0f, 1, (Object) null);
                        }
                    }
                    if (bottomTabItem != null) {
                        str7 = bottomTabItem.getBtTabType();
                    }
                    if (Intrinsics.c(str7, BottomTabType.DOWNLOAD.getValue())) {
                        O1(6, 0);
                        return;
                    }
                    return;
                }
                String url = bottomTabItem.getUrl();
                if (url != null) {
                    k.h(url, (String) null, 1, (Object) null);
                }
                TabLayout tabLayout = ((au.a) getMViewBinding()).f64449m;
                this.f2093x = false;
                tabLayout.selectTab(tabLayout.getTabAt(this.f2075f));
                this.f2093x = true;
            }
        }
    }

    /* renamed from: V0 */
    public au.a getViewBinding() {
        au.a c11 = au.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void W0() {
        SecondFloorHelper secondFloorHelper = new SecondFloorHelper((au.a) getMViewBinding());
        this.D = secondFloorHelper;
        boolean S = secondFloorHelper.S();
        this.E = S;
        if (!S) {
            this.B = false;
        }
    }

    public void changeStatusFontColor(boolean z10, boolean z11) {
        if (z11) {
            this.f2091v = z10;
        }
        super.changeStatusFontColor(z10, z11);
    }

    public com.transsion.home.preload.b d() {
        return this.f2085p;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            com.transsion.home.view.g gVar = com.transsion.home.view.g.f54866a;
            if (!gVar.a()) {
                gVar.e(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getTipViewBottomMargin() {
        if (ImmersionBar.hasNavigationBar((Activity) this)) {
            return a0.a(68.0f) + ImmersionBar.getNavigationBarHeight((Activity) this);
        }
        return a0.a(68.0f);
    }

    public boolean hasAd() {
        SecondFloorHelper secondFloorHelper = this.D;
        if (secondFloorHelper != null) {
            return secondFloorHelper.Q();
        }
        return false;
    }

    public boolean i() {
        return this.f2092w;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isShowMemberPushViewTip() {
        return true;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void loadTwoLevelAd() {
        SecondFloorHelper secondFloorHelper;
        if (this.E && (secondFloorHelper = this.D) != null) {
            secondFloorHelper.Z(new b(this));
        }
        SecondFloorHelper secondFloorHelper2 = this.D;
        if (secondFloorHelper2 != null) {
            SecondFloorHelper.V(secondFloorHelper2, this.E, false, 2, (Object) null);
        }
        this.E = false;
    }

    public void onAction(String str, float f11, float f12) {
        Intrinsics.h(str, EventConstants.KEY_ACTION);
        SecondFloorHelper secondFloorHelper = this.D;
        if (secondFloorHelper != null) {
            secondFloorHelper.X(str, f11, f12);
        }
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        P0().a(i11, i12, intent);
    }

    public void onBackPressed() {
        HomeFragment homeFragment;
        HomeFragment homeFragment2;
        com.transsion.subroom.deeplink.b bVar = com.transsion.subroom.deeplink.b.f66831a;
        if (bVar.a()) {
            bVar.b(false);
            super.onBackPressed();
            return;
        }
        Fragment fragment = this.f2073d;
        if (fragment instanceof WebFragmentV2) {
            Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.web.fragment.WebFragmentV2");
            if (((WebFragmentV2) fragment).u1()) {
                return;
            }
        }
        Fragment fragment2 = this.f2073d;
        if (fragment2 instanceof HomeFragment) {
            Intrinsics.f(fragment2, "null cannot be cast to non-null type com.transsion.home.fragment.home.HomeFragment");
            if (((HomeFragment) fragment2).Y0()) {
                return;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f2084o > TimeUnit.SECONDS.toMillis(3)) {
            this.f2084o = currentTimeMillis;
            uh.b.f35468a.d(R$string.tap_again_to_exit);
            if (m.f34545a.e() && (homeFragment = this.f2071b) != null && homeFragment.isVisible() && (homeFragment2 = this.f2071b) != null) {
                homeFragment2.v1();
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        HomeFragment homeFragment = this.f2071b;
        if (homeFragment != null) {
            homeFragment.onConfigurationChanged(configuration);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        int i11;
        boolean z10;
        AppStartReport appStartReport = AppStartReport.f2065a;
        appStartReport.f(new AppStartDotState(AppStartDotState.MAIN_CREATE, 0, 2, (DefaultConstructorMarker) null));
        if (Build.VERSION.SDK_INT > 28) {
            this.f2085p = new MainXMLPreloadControlImp(this);
        }
        TheRouter.l(this);
        super.onCreate(bundle);
        appStartReport.l("main_super");
        if (bundle != null) {
            i11 = bundle.getInt("current_fragment_index");
        } else {
            i11 = this.f2074e;
        }
        this.f2075f = i11;
        if (bundle != null) {
            z10 = bundle.getBoolean("video_tab_is_white");
        } else {
            z10 = false;
        }
        this.f2076g = z10;
        com.transsion.startup.pref.consume.c.f66723a.k(this);
        x1();
        appStartReport.l("main_create_next");
        a.C0299a.f(lg.a.f27369a, "MainActivity", "MainActivity onCreate " + com.transsion.home.view.g.f54866a.a(), false, 4, (Object) null);
        changeStatusFontColor(false, true);
        ((au.a) getMViewBinding()).getRoot().post(new m(this));
        fitAndroidV(((au.a) getMViewBinding()).f64444h);
        W0();
        appStartReport.l("main_ad_init");
        Z0();
        B1();
        qw.c.f76958a.b();
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            iPremiumApi.v();
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        com.transsion.home.preload.b bVar = this.f2085p;
        if (bVar != null) {
            bVar.reset();
        }
        this.f2087r = false;
        AppStartReport.f2065a.k();
        P0().b();
        ny.e eVar = this.f2070a;
        if (eVar != null) {
            DownloadStatusIconManager.f2235h.a().v(eVar);
        }
        StartupManager.f2057g.a().k0(this.f2095z);
        com.transsion.subtitle.h.f2110a.b().destroy();
        ShortTvImmVideoHelper.f57743k.a().y();
        com.transsion.home.view.g.f54866a.d();
        bf.c.f36111a.a();
        ICommonDialogApi iCommonDialogApi = (ICommonDialogApi) TheRouter.d(ICommonDialogApi.class, new Object[0]);
        if (iCommonDialogApi != null) {
            iCommonDialogApi.onDestroy();
        }
        hr.a.f73775a.a();
        SecondFloorHelper secondFloorHelper = this.D;
        if (secondFloorHelper != null) {
            secondFloorHelper.D();
        }
        HiSavanaAdManager.f51475a.k(this.F);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        try {
            setIntent(intent);
            TheRouter.l(this);
            R1();
        } catch (Exception unused) {
        }
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
    }

    public void onResume() {
        super.onResume();
        L0();
        if (this.B) {
            this.B = false;
        } else {
            this.C.E(this);
        }
        if (!this.f2077h && !this.f2078i) {
            this.f2077h = true;
            H0();
        }
    }

    /* access modifiers changed from: protected */
    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putInt("current_fragment_index", this.f2075f);
        bundle.putBoolean("video_tab_is_white", this.f2076g);
    }

    public void setStateCallback(Function1 function1) {
        SecondFloorHelper secondFloorHelper = this.D;
        if (secondFloorHelper != null) {
            secondFloorHelper.a0(function1);
        }
    }

    public int statusColor() {
        return R$color.text_01;
    }
}
