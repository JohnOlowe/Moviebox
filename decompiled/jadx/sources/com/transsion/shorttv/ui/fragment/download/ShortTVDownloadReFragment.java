package com.transsion.shorttv.ui.fragment.download;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import as.b;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.tabs.TabLayout;
import com.noober.background.view.BLImageView;
import com.noober.background.view.BLView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
import com.transsion.shorttv.base.widget.DefaultView;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.bean.DownloadListBean;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.order.EnumPayChannel;
import com.transsion.shorttv.order.b;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import com.transsion.shorttv.ui.adapter.ShortTvDownloadEpListAdapter;
import com.transsion.shorttv.ui.adapter.s;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog;
import com.transsion.shorttv.ui.widget.ShortTvDownloadInfoExtendView;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import ms.z;
import nh.m;
import qs.i;
import qs.k;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000 Ã\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002Ä\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\n\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0015H\u0002¢\u0006\u0004\b1\u0010\u0018J\u0019\u00104\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b6\u0010/J/\u0010<\u001a\u00020\b2\u000e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001072\u0006\u0010:\u001a\u00020\u00152\u0006\u0010;\u001a\u00020\u0015H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0015H\u0002¢\u0006\u0004\b>\u0010\u0018J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\u0004J\u000f\u0010C\u001a\u00020\u000fH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u000fH\u0002¢\u0006\u0004\bE\u0010DJ)\u0010K\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H2\b\b\u0002\u0010J\u001a\u00020\u001bH\u0002¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bM\u0010DJ\u000f\u0010N\u001a\u00020\bH\u0002¢\u0006\u0004\bN\u0010\u0004J\u0017\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u001bH\u0002¢\u0006\u0004\bP\u0010\u001eJ\u0017\u0010Q\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u001bH\u0002¢\u0006\u0004\bQ\u0010\u001eJ\u000f\u0010R\u001a\u00020\u001bH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001bH\u0002¢\u0006\u0004\bU\u0010\u001eJ\u0017\u0010V\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001bH\u0002¢\u0006\u0004\bV\u0010\u001eJ\u0017\u0010W\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bW\u0010\"JQ\u0010_\u001a\u00020\b2\b\u0010X\u001a\u0004\u0018\u00010H2\u0006\u0010Y\u001a\u00020H2\b\u0010Z\u001a\u0004\u0018\u00010H2\b\u0010[\u001a\u0004\u0018\u00010H2\b\u0010\\\u001a\u0004\u0018\u00010H2\b\u0010]\u001a\u0004\u0018\u00010H2\u0006\u0010^\u001a\u00020HH\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\bH\u0002¢\u0006\u0004\ba\u0010\u0004J\u000f\u0010b\u001a\u00020\bH\u0002¢\u0006\u0004\bb\u0010\u0004J/\u0010g\u001a\u00020\b2\b\u0010c\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010d2\b\b\u0002\u0010f\u001a\u00020\u0015H\u0002¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\bH\u0016¢\u0006\u0004\bi\u0010\u0004J\u0019\u0010l\u001a\u00020\b2\b\u0010k\u001a\u0004\u0018\u00010jH\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u00022\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020HH\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u001bH\u0016¢\u0006\u0004\bt\u0010SJ\u000f\u0010u\u001a\u00020\u001bH\u0016¢\u0006\u0004\bu\u0010SJ\u000f\u0010v\u001a\u00020\bH\u0016¢\u0006\u0004\bv\u0010\u0004J\u000f\u0010w\u001a\u00020\bH\u0016¢\u0006\u0004\bw\u0010\u0004J\u000f\u0010x\u001a\u00020\bH\u0016¢\u0006\u0004\bx\u0010\u0004J\u000f\u0010y\u001a\u00020\bH\u0016¢\u0006\u0004\by\u0010\u0004J\u000f\u0010z\u001a\u00020\bH\u0016¢\u0006\u0004\bz\u0010\u0004R\u001e\u0010}\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R&\u0010\u0001\u001a\u0011\u0012\r\u0012\u000b \u0001*\u0004\u0018\u0001000~8\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0017\u0010\u0001\u001a\u00020\u00158\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u00100\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002080\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002080\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010 \u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010Y\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010¤\u0001\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¢\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001a\u0010Z\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¢\u0001R\u001a\u0010\\\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¢\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¢\u0001R\u0019\u0010­\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u0001R\u0019\u0010¯\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b®\u0001\u0010\u0001R\u0019\u0010±\u0001\u001a\u00020H8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¢\u0001R\u0019\u0010´\u0001\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001c\u0010·\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010¶\u0001R\u0019\u0010¹\u0001\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u0001R \u0010»\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bº\u0001\u0010|R\u001a\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010¿\u0001\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010\u0001R\u001b\u0010Â\u0001\u001a\u00020\u00158\u0006¢\u0006\u000f\n\u0006\bÀ\u0001\u0010\u0001\u001a\u0005\bÁ\u0001\u0010$¨\u0006Å\u0001"}, d2 = {"Lcom/transsion/shorttv/ui/fragment/download/ShortTVDownloadReFragment;", "Lcom/transsion/shorttv/ui/fragment/download/ShortTvDownloadReBaseFragment;", "Lms/z;", "<init>", "()V", "Lqs/i;", "loginProvider", "Lkotlin/Function0;", "", "onSuccess", "x1", "(Lqs/i;Lkotlin/jvm/functions/Function0;)V", "J1", "initHistory", "initView", "Landroid/view/View;", "view", "F1", "(Landroid/view/View;)V", "D1", "I1", "", "position", "E1", "(I)V", "X0", "V0", "", "onlyEpisodeList", "y1", "(Z)V", "", "totalSize", "H1", "(J)V", "Y0", "()I", "U1", "Lcom/transsion/shorttv/ui/fragment/download/ShortTVDownloadReFragment$a$a;", "L1", "()Lcom/transsion/shorttv/ui/fragment/download/ShortTVDownloadReFragment$a$a;", "state", "V1", "(Lcom/transsion/shorttv/ui/fragment/download/ShortTVDownloadReFragment$a$a;)V", "Lcom/transsion/shorttv/bean/DownloadListBean;", "listBean", "T1", "(Lcom/transsion/shorttv/bean/DownloadListBean;)V", "totalEpisode", "Q0", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "C1", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "R0", "", "Lcom/transsion/shorttv/bean/DownloadItem;", "list", "start", "end", "W1", "(Ljava/util/List;II)V", "W0", "showNotNetError", "S1", "showLoading", "K1", "f1", "()Landroid/view/View;", "e1", "Landroid/content/Context;", "context", "", "desText", "showRightBtn", "b1", "(Landroid/content/Context;Ljava/lang/String;Z)Landroid/view/View;", "a1", "G1", "selectAll", "M1", "O1", "w1", "()Z", "isSelected", "Q1", "P1", "A1", "pageName", "pageFrom", "subjectId", "miniId", "ops", "resourceId", "taskId", "Z0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "X1", "S0", "userId", "Lcom/transsion/shorttv/bean/Subject;", "dotSubject", "dotEp", "U0", "(Ljava/lang/String;Lcom/transsion/shorttv/bean/Subject;I)V", "initViewData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "h1", "(Landroid/view/LayoutInflater;)Lms/z;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isAudioShowNoNetworkLayout", "isMonitorNetworkState", "initViewModel", "initListener", "retryLoadData", "onStart", "onDestroy", "m", "Lkotlin/jvm/functions/Function0;", "loginSuccessCallback", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "n", "Landroidx/activity/result/b;", "loginLauncher", "o", "I", "padding", "Lcom/transsion/shorttv/utils/b;", "p", "Lkotlin/Lazy;", "g1", "()Lcom/transsion/shorttv/utils/b;", "shortTVReporter", "q", "Z", "isContentDataRequested", "Lcom/transsion/shorttv/ui/adapter/ShortTvDownloadEpListAdapter;", "r", "Lcom/transsion/shorttv/ui/adapter/ShortTvDownloadEpListAdapter;", "shortTVEpAdapter", "s", "", "t", "Ljava/util/Map;", "episodeResourceMap", "u", "inDownloadStatusMap", "v", "startPosition", "w", "endPosition", "x", "curDownloadTabPosition", "y", "Ljava/lang/String;", "z", "lastPageFrom", "A", "Lcom/transsion/shorttv/bean/Subject;", "subject", "B", "C", "D", "moduleName", "E", "scroll2Download", "F", "isSelectAll", "G", "formatSize", "H", "Lcom/transsion/shorttv/ui/fragment/download/ShortTVDownloadReFragment$a$a;", "downloadBtnState", "Lcom/transsion/shorttv/ad/common/STCommonVideoAdHelper;", "Lcom/transsion/shorttv/ad/common/STCommonVideoAdHelper;", "downloadVideoAdHelper", "J", "isRequestingData", "K", "selectAllCallback", "L", "Lcom/transsion/shorttv/bean/DownloadListBean;", "M", "prevSelectedLockedCount", "N", "getAdUnlockEpLimitForDownload", "adUnlockEpLimitForDownload", "O", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class ShortTVDownloadReFragment extends ShortTvDownloadReBaseFragment<z> {
    public static final a O = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public Subject A;
    /* access modifiers changed from: private */
    public String B;
    private String C;
    private String D;
    private boolean E;
    private boolean F;
    private String G = "";
    private a.C0751a H = a.C0751a.c.f65551a;
    private STCommonVideoAdHelper I;
    private boolean J;
    private Function0 K;
    private DownloadListBean L;
    private int M;
    private final int N;

    /* renamed from: m  reason: collision with root package name */
    private Function0 f65535m;

    /* renamed from: n  reason: collision with root package name */
    private final androidx.activity.result.b f65536n;

    /* renamed from: o  reason: collision with root package name */
    private final int f65537o = a0.a(12.0f);

    /* renamed from: p  reason: collision with root package name */
    private final Lazy f65538p = LazyKt.b(new f());

    /* renamed from: q  reason: collision with root package name */
    private boolean f65539q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public ShortTvDownloadEpListAdapter f65540r;

    /* renamed from: s  reason: collision with root package name */
    private int f65541s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final Map f65542t = new LinkedHashMap();

    /* renamed from: u  reason: collision with root package name */
    private final Map f65543u = new LinkedHashMap();

    /* renamed from: v  reason: collision with root package name */
    private int f65544v = 1;

    /* renamed from: w  reason: collision with root package name */
    private int f65545w = 20;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public int f65546x;

    /* renamed from: y  reason: collision with root package name */
    private String f65547y = "";

    /* renamed from: z  reason: collision with root package name */
    private String f65548z = "";

    /* compiled from: source */
    public static final class a {

        /* renamed from: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        private static abstract class C0751a {

            /* renamed from: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$a  reason: collision with other inner class name */
            /* compiled from: source */
            public static final class C0752a extends C0751a {

                /* renamed from: a  reason: collision with root package name */
                public static final C0752a f65549a = new C0752a();

                private C0752a() {
                    super((DefaultConstructorMarker) null);
                }
            }

            /* renamed from: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$b */
            /* compiled from: source */
            public static final class b extends C0751a {

                /* renamed from: a  reason: collision with root package name */
                public static final b f65550a = new b();

                private b() {
                    super((DefaultConstructorMarker) null);
                }
            }

            /* renamed from: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$c */
            /* compiled from: source */
            public static final class c extends C0751a {

                /* renamed from: a  reason: collision with root package name */
                public static final c f65551a = new c();

                private c() {
                    super((DefaultConstructorMarker) null);
                }
            }

            /* renamed from: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$d */
            /* compiled from: source */
            public static final class d extends C0751a {

                /* renamed from: a  reason: collision with root package name */
                private final boolean f65552a;

                public d(boolean z10) {
                    super((DefaultConstructorMarker) null);
                    this.f65552a = z10;
                }

                public final boolean a() {
                    return this.f65552a;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if ((obj instanceof d) && this.f65552a == ((d) obj).f65552a) {
                        return true;
                    }
                    return false;
                }

                public int hashCode() {
                    return androidx.compose.foundation.e.a(this.f65552a);
                }

                public String toString() {
                    boolean z10 = this.f65552a;
                    return "WatchAd(unlockAll=" + z10 + ")";
                }
            }

            public /* synthetic */ C0751a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0751a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShortTVDownloadReFragment a(String str, String str2, Subject subject, String str3, String str4, boolean z10) {
            ShortTVDownloadReFragment shortTVDownloadReFragment = new ShortTVDownloadReFragment();
            shortTVDownloadReFragment.setArguments(androidx.core.os.d.b(TuplesKt.a(WebConstants.PAGE_FROM, str), TuplesKt.a("last_page_from", str2), TuplesKt.a("subject", subject), TuplesKt.a("ops", str3), TuplesKt.a("module_name", str4), TuplesKt.a("download_scroll_to_download", Boolean.valueOf(z10))));
            return shortTVDownloadReFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c implements c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDownloadReFragment f65554a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f65555b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Subject f65556c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f65557d;

        c(ShortTVDownloadReFragment shortTVDownloadReFragment, i iVar, Subject subject, int i11) {
            this.f65554a = shortTVDownloadReFragment;
            this.f65555b = iVar;
            this.f65556c = subject;
            this.f65557d = i11;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v17, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: com.transsion.shorttv.bean.Subject} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onChanged(kotlin.Unit r4) {
            /*
                r3 = this;
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                r4.K1()
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r4 = r4.h0()
                if (r4 == 0) goto L_0x0016
                androidx.lifecycle.b0 r4 = r4.j()
                if (r4 == 0) goto L_0x0016
                r4.o(r3)
            L_0x0016:
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r4 = r4.h0()
                r0 = 0
                if (r4 == 0) goto L_0x0028
                androidx.lifecycle.b0 r4 = r4.j()
                if (r4 == 0) goto L_0x0028
                r4.q(r0)
            L_0x0028:
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r4 = r4.h0()
                if (r4 == 0) goto L_0x003d
                androidx.lifecycle.b0 r4 = r4.p()
                if (r4 == 0) goto L_0x003d
                java.lang.Object r4 = r4.f()
                r0 = r4
                com.transsion.shorttv.bean.Subject r0 = (com.transsion.shorttv.bean.Subject) r0
            L_0x003d:
                if (r0 == 0) goto L_0x007e
                int r4 = r0.isPaid()
                r0 = 1
                if (r4 != r0) goto L_0x007e
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r4.g0()
                r4.R0(r0)
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r4.g0()
                r4.S0()
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                r4.U1()
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r0 = r4.h0()
                if (r0 == 0) goto L_0x0078
                androidx.lifecycle.b0 r0 = r0.r()
                if (r0 == 0) goto L_0x0078
                java.lang.Object r0 = r0.f()
                java.lang.Long r0 = (java.lang.Long) r0
                if (r0 == 0) goto L_0x0078
                long r0 = r0.longValue()
                goto L_0x007a
            L_0x0078:
                r0 = 0
            L_0x007a:
                r4.A1(r0)
                goto L_0x008d
            L_0x007e:
                com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment r4 = r3.f65554a
                qs.i r0 = r3.f65555b
                java.lang.String r0 = r0.getUserId()
                com.transsion.shorttv.bean.Subject r1 = r3.f65556c
                int r2 = r3.f65557d
                r4.U0(r0, r1, r2)
            L_0x008d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment.c.onChanged(kotlin.Unit):void");
        }
    }

    /* compiled from: source */
    public static final class d implements com.transsion.shorttv.order.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDownloadReFragment f65558a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Subject f65559b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f65560c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f65561d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f65562e;

        d(ShortTVDownloadReFragment shortTVDownloadReFragment, Subject subject, int i11, Context context, String str) {
            this.f65558a = shortTVDownloadReFragment;
            this.f65559b = subject;
            this.f65560c = i11;
            this.f65561d = context;
            this.f65562e = str;
        }

        /* access modifiers changed from: private */
        public static final Unit d(ShortTVDownloadReFragment shortTVDownloadReFragment, String str, Subject subject, int i11) {
            shortTVDownloadReFragment.U0(str, subject, i11);
            return Unit.f74408a;
        }

        public void a(String str, String str2) {
            String str3 = str;
            String str4 = str2;
            Intrinsics.h(str3, "errorCode");
            Intrinsics.h(str4, "errorMsg");
            b.a.a(this, str, str2);
            a.C0299a aVar = lg.a.f27369a;
            String tag = this.f65558a.getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.l(aVar, tag, "callPayMethod onPayFail, errorCode=" + str3 + ", errorMsg=" + str4, false, 4, (Object) null);
            ss.b.f77083a.j(this.f65559b, this.f65560c, "fail", str4, str3, "download");
            ShortTvAlertDialog.a aVar2 = ShortTvAlertDialog.f65417e;
            String string = this.f65561d.getString(R$string.short_tv_pay_failed_title);
            Intrinsics.g(string, "getString(...)");
            String string2 = this.f65561d.getString(R$string.short_tv_pay_failed_message);
            Intrinsics.g(string2, "getString(...)");
            String string3 = this.f65561d.getString(R$string.short_tv_payment_retry);
            Intrinsics.g(string3, "getString(...)");
            ShortTvAlertDialog.a.b(aVar2, string, string2, string3, new y(this.f65558a, this.f65562e, this.f65559b, this.f65560c), this.f65561d.getString(R$string.short_tv_payment_cancel), (Function0) null, 32, (Object) null).i0(this.f65561d, "ShortTvAlertDialog");
        }

        public void b(GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity) {
            Integer num;
            String str;
            String str2;
            long j11;
            b0 r11;
            Long l11;
            String orderStatus;
            b.a.b(this, getPaynicornOrderStatusRespEntity);
            if (getPaynicornOrderStatusRespEntity == null || (orderStatus = getPaynicornOrderStatusRespEntity.getOrderStatus()) == null) {
                num = null;
            } else {
                num = StringsKt.v(orderStatus);
            }
            if (num != null && num.intValue() == 2) {
                ss.b.f77083a.j(this.f65559b, this.f65560c, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, "", "0", "download");
                ShortTvDownloadViewModel h02 = this.f65558a.h0();
                if (h02 != null) {
                    h02.s(1);
                }
                this.f65558a.g0().R0(1);
                this.f65558a.g0().S0();
                this.f65558a.U1();
                ShortTVDownloadReFragment shortTVDownloadReFragment = this.f65558a;
                ShortTvDownloadViewModel h03 = shortTVDownloadReFragment.h0();
                if (h03 == null || (r11 = h03.r()) == null || (l11 = (Long) r11.f()) == null) {
                    j11 = 0;
                } else {
                    j11 = l11.longValue();
                }
                shortTVDownloadReFragment.A1(j11);
            } else if (num != null && num.intValue() == 3) {
                ss.b.f77083a.j(this.f65559b, this.f65560c, "cancel", "", "0", "download");
            } else {
                ss.b bVar = ss.b.f77083a;
                Subject subject = this.f65559b;
                int i11 = this.f65560c;
                if (getPaynicornOrderStatusRespEntity == null || (str = getPaynicornOrderStatusRespEntity.getDescription()) == null) {
                    str = "";
                }
                String str3 = str;
                if (num == null || (str2 = num.toString()) == null) {
                    str2 = TmcConstants.COLD_OPEN_TYPE;
                }
                bVar.j(subject, i11, "fail", str3, str2, "download");
            }
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDownloadReFragment f65563a;

        e(ShortTVDownloadReFragment shortTVDownloadReFragment) {
            this.f65563a = shortTVDownloadReFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            GridLayoutManager gridLayoutManager;
            int i13;
            z zVar;
            TabLayout tabLayout;
            TabLayout.Tab tabAt;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i11, i12);
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            } else {
                gridLayoutManager = null;
            }
            if (gridLayoutManager != null) {
                i13 = gridLayoutManager.findFirstVisibleItemPosition();
            } else {
                i13 = 0;
            }
            int i14 = (i13 + 24) / 25;
            if (i14 != this.f65563a.f65546x && (zVar = (z) this.f65563a.getMViewBinding()) != null && (tabLayout = zVar.f75983u) != null && (tabAt = tabLayout.getTabAt(i14)) != null) {
                tabAt.select();
            }
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f65564a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f65564a = function1;
        }

        public final Function a() {
            return this.f65564a;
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
            this.f65564a.invoke(obj);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00de  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ShortTVDownloadReFragment() {
        /*
            r4 = this;
            r4.<init>()
            f.j r0 = new f.j
            r0.<init>()
            com.transsion.shorttv.ui.fragment.download.e r1 = new com.transsion.shorttv.ui.fragment.download.e
            r1.<init>(r4)
            androidx.activity.result.b r0 = r4.registerForActivityResult(r0, r1)
            java.lang.String r1 = "registerForActivityResult(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            r4.f65536n = r0
            r0 = 1094713344(0x41400000, float:12.0)
            int r0 = com.blankj.utilcode.util.a0.a(r0)
            r4.f65537o = r0
            com.transsion.shorttv.ui.fragment.download.f r0 = new com.transsion.shorttv.ui.fragment.download.f
            r0.<init>()
            kotlin.Lazy r0 = kotlin.LazyKt.b(r0)
            r4.f65538p = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r4.f65542t = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r4.f65543u = r0
            r0 = 1
            r4.f65544v = r0
            r0 = 20
            r4.f65545w = r0
            java.lang.String r0 = ""
            r4.f65547y = r0
            r4.f65548z = r0
            r4.G = r0
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a$c r0 = com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment.a.C0751a.c.f65551a
            r4.H = r0
            ur.a r0 = ur.a.f77324a
            java.lang.String r0 = "adUnlockEpLimitForDownload"
            java.lang.String r1 = "ShortTvPlayerUnlockDownloadScene"
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch:{ all -> 0x0062 }
            com.transsion.ad.scene.d r3 = com.transsion.ad.scene.d.f51562a     // Catch:{ all -> 0x0062 }
            com.google.gson.JsonObject r1 = r3.b(r1)     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x0064
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch:{ all -> 0x0062 }
            goto L_0x0065
        L_0x0062:
            r0 = move-exception
            goto L_0x00c4
        L_0x0064:
            r0 = r2
        L_0x0065:
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.b(r1)     // Catch:{ all -> 0x0062 }
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.b(r3)     // Catch:{ all -> 0x0062 }
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r1, r3)     // Catch:{ all -> 0x0062 }
            if (r3 == 0) goto L_0x007e
            if (r0 == 0) goto L_0x007c
            r0.getAsString()     // Catch:{ all -> 0x0062 }
        L_0x007c:
            r0 = r2
            goto L_0x00bf
        L_0x007e:
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0062 }
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.b(r3)     // Catch:{ all -> 0x0062 }
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r1, r3)     // Catch:{ all -> 0x0062 }
            if (r3 == 0) goto L_0x009b
            if (r0 == 0) goto L_0x0095
            int r0 = r0.getAsInt()     // Catch:{ all -> 0x0062 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0062 }
            goto L_0x0096
        L_0x0095:
            r0 = r2
        L_0x0096:
            boolean r1 = r0 instanceof java.lang.Integer     // Catch:{ all -> 0x0062 }
            if (r1 != 0) goto L_0x00bf
            goto L_0x007c
        L_0x009b:
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ all -> 0x0062 }
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.b(r3)     // Catch:{ all -> 0x0062 }
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r1, r3)     // Catch:{ all -> 0x0062 }
            if (r3 == 0) goto L_0x00ad
            if (r0 == 0) goto L_0x007c
            r0.getAsLong()     // Catch:{ all -> 0x0062 }
            goto L_0x007c
        L_0x00ad:
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0062 }
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.b(r3)     // Catch:{ all -> 0x0062 }
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r3)     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x007c
            if (r0 == 0) goto L_0x007c
            r0.getAsBoolean()     // Catch:{ all -> 0x0062 }
            goto L_0x007c
        L_0x00bf:
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0062 }
            goto L_0x00ce
        L_0x00c4:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x00ce:
            java.lang.Throwable r1 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r1 != 0) goto L_0x00d5
            r2 = r0
        L_0x00d5:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L_0x00de
            int r0 = r2.intValue()
            goto L_0x00e0
        L_0x00de:
            r0 = 10
        L_0x00e0:
            r4.N = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment.<init>():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: com.transsion.shorttv.bean.DownloadItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v49, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: com.transsion.shorttv.bean.Subject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v57, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: com.transsion.shorttv.bean.Subject} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A1(long r23) {
        /*
            r22 = this;
            r8 = r22
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a$a r0 = r8.H
            boolean r1 = r0 instanceof com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment.a.C0751a.d
            r2 = 0
            r9 = 0
            if (r1 == 0) goto L_0x003c
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r0 = r22.h0()
            if (r0 == 0) goto L_0x001d
            androidx.lifecycle.b0 r0 = r0.p()
            if (r0 == 0) goto L_0x001d
            java.lang.Object r0 = r0.f()
            r9 = r0
            com.transsion.shorttv.bean.Subject r9 = (com.transsion.shorttv.bean.Subject) r9
        L_0x001d:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r22.g0()
            androidx.lifecycle.b0 r0 = r0.j0()
            java.lang.Object r0 = r0.f()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L_0x0031
            int r2 = r0.intValue()
        L_0x0031:
            ss.b r0 = ss.b.f77083a
            java.lang.String r1 = "minitv_ad"
            r0.d(r9, r2, r1)
            r22.X1()
            return
        L_0x003c:
            boolean r1 = r0 instanceof com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment.a.C0751a.C0752a
            if (r1 == 0) goto L_0x0072
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r0 = r22.h0()
            if (r0 == 0) goto L_0x0053
            androidx.lifecycle.b0 r0 = r0.p()
            if (r0 == 0) goto L_0x0053
            java.lang.Object r0 = r0.f()
            r9 = r0
            com.transsion.shorttv.bean.Subject r9 = (com.transsion.shorttv.bean.Subject) r9
        L_0x0053:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r22.g0()
            androidx.lifecycle.b0 r0 = r0.j0()
            java.lang.Object r0 = r0.f()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L_0x0067
            int r2 = r0.intValue()
        L_0x0067:
            ss.b r0 = ss.b.f77083a
            java.lang.String r1 = "minitv_pay"
            r0.d(r9, r2, r1)
            r22.S0()
            return
        L_0x0072:
            boolean r1 = r0 instanceof com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment.a.C0751a.b
            if (r1 == 0) goto L_0x0082
            fs.b$a r0 = fs.b.f73077a
            int r1 = com.transsion.shorttv.R$string.short_tv_no_unlock_method_available
            java.lang.String r1 = r8.getString(r1)
            r0.e(r1)
            return
        L_0x0082:
            boolean r0 = r0 instanceof com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment.a.C0751a.c
            if (r0 == 0) goto L_0x021e
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r22.g0()
            qs.d r0 = r0.s0()
            r10 = 1
            if (r0 == 0) goto L_0x009a
            r3 = r23
            boolean r0 = r0.e(r3)
            if (r0 != r10) goto L_0x009a
            return
        L_0x009a:
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r0 = r22.h0()
            if (r0 == 0) goto L_0x00e5
            androidx.lifecycle.b0 r0 = r0.q()
            if (r0 == 0) goto L_0x00e5
            java.lang.Object r0 = r0.f()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x00e5
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x00bb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00e5
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.util.Map r3 = r8.f65542t
            java.lang.Object r4 = r1.getKey()
            boolean r3 = r3.containsKey(r4)
            if (r3 == 0) goto L_0x00bb
            java.util.Map r3 = r8.f65542t
            java.lang.Object r1 = r1.getKey()
            java.lang.Object r1 = r3.get(r1)
            com.transsion.shorttv.bean.DownloadItem r1 = (com.transsion.shorttv.bean.DownloadItem) r1
            if (r1 == 0) goto L_0x00bb
            r15.add(r1)
            goto L_0x00bb
        L_0x00e5:
            lg.a$a r16 = lg.a.f27369a
            java.lang.String r0 = r22.getTAG()
            java.lang.String r1 = "<get-TAG>(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            r20 = 4
            r21 = 0
            java.lang.String r18 = "onDownload "
            r19 = 0
            r17 = r0
            lg.a.C0299a.f(r16, r17, r18, r19, r20, r21)
            g4.a r0 = r22.getMViewBinding()
            ms.z r0 = (ms.z) r0
            if (r0 == 0) goto L_0x010c
            android.view.View r0 = r0.G
            if (r0 == 0) goto L_0x010c
            yr.b.e(r0)
        L_0x010c:
            g4.a r0 = r22.getMViewBinding()
            ms.z r0 = (ms.z) r0
            if (r0 == 0) goto L_0x011b
            androidx.appcompat.widget.AppCompatImageView r0 = r0.f75973k
            if (r0 == 0) goto L_0x011b
            yr.b.b(r0)
        L_0x011b:
            g4.a r0 = r22.getMViewBinding()
            ms.z r0 = (ms.z) r0
            if (r0 == 0) goto L_0x012a
            androidx.appcompat.widget.AppCompatTextView r0 = r0.f75985w
            if (r0 == 0) goto L_0x012a
            yr.b.b(r0)
        L_0x012a:
            g4.a r0 = r22.getMViewBinding()
            ms.z r0 = (ms.z) r0
            if (r0 == 0) goto L_0x0139
            android.widget.ProgressBar r0 = r0.f75979q
            if (r0 == 0) goto L_0x0139
            yr.b.e(r0)
        L_0x0139:
            g4.a r0 = r22.getMViewBinding()
            ms.z r0 = (ms.z) r0
            if (r0 == 0) goto L_0x0148
            com.noober.background.view.BLFrameLayout r0 = r0.f75969g
            if (r0 == 0) goto L_0x0148
            yr.b.e(r0)
        L_0x0148:
            java.util.Iterator r11 = r15.iterator()
            r0 = r9
        L_0x014d:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x01c3
            java.lang.Object r1 = r11.next()
            int r12 = r2 + 1
            if (r2 >= 0) goto L_0x015e
            kotlin.collections.CollectionsKt.u()
        L_0x015e:
            r13 = r1
            com.transsion.shorttv.bean.DownloadItem r13 = (com.transsion.shorttv.bean.DownloadItem) r13
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r7 = r1.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r7, r1)
            r13.setTaskId(r7)
            if (r0 == 0) goto L_0x0180
            int r1 = r13.getEp()
            int r2 = r0.getEp()
            if (r1 >= r2) goto L_0x017e
            goto L_0x0180
        L_0x017e:
            r14 = r0
            goto L_0x0181
        L_0x0180:
            r14 = r13
        L_0x0181:
            java.lang.String r1 = r8.f65547y
            java.lang.String r2 = r8.f65548z
            java.lang.String r3 = r8.B
            java.lang.String r4 = r13.getResourceId()
            java.lang.String r5 = r8.C
            java.lang.String r6 = r13.getResourceId()
            r0 = r22
            r0.Z0(r1, r2, r3, r4, r5, r6, r7)
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r8.B
            java.lang.String r2 = r13.getResourceId()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "剧集多资源，下载点击，开始下载: subjectId = "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = ",resourceId = "
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.String r2 = "Download"
            r0.p(r2, r1, r10)
            r2 = r12
            r0 = r14
            goto L_0x014d
        L_0x01c3:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r22.g0()
            qs.d r11 = r0.s0()
            if (r11 == 0) goto L_0x01e1
            com.transsion.shorttv.bean.DownloadListBean r12 = r8.L
            com.transsion.shorttv.bean.Subject r13 = r8.A
            java.lang.String r14 = r8.C
            java.lang.String r0 = r8.f65547y
            java.lang.String r1 = r8.f65548z
            r2 = r15
            r15 = r0
            r16 = r1
            r17 = r2
            r11.h(r12, r13, r14, r15, r16, r17)
            goto L_0x01e2
        L_0x01e1:
            r2 = r15
        L_0x01e2:
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r0 = r22.h0()
            if (r0 == 0) goto L_0x01ed
            java.lang.String r1 = r8.B
            r0.w(r1, r2)
        L_0x01ed:
            androidx.lifecycle.LifecycleCoroutineScope r10 = androidx.lifecycle.v.a(r22)
            com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$onDownload$3 r13 = new com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$onDownload$3
            r13.<init>(r8, r9)
            r14 = 3
            r15 = 0
            r11 = 0
            r12 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r10, r11, r12, r13, r14, r15)
            int r0 = r2.size()
            int r0 = r0 / 20
            int r0 = r0 * 100
            long r0 = (long) r0
            r3 = 300(0x12c, double:1.48E-321)
            long r0 = r0 + r3
            g4.a r3 = r22.getMViewBinding()
            ms.z r3 = (ms.z) r3
            if (r3 == 0) goto L_0x021d
            android.widget.ProgressBar r3 = r3.f75979q
            if (r3 == 0) goto L_0x021d
            com.transsion.shorttv.ui.fragment.download.h r4 = new com.transsion.shorttv.ui.fragment.download.h
            r4.<init>(r8, r2)
            r3.postDelayed(r4, r0)
        L_0x021d:
            return
        L_0x021e:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment.A1(long):void");
    }

    /* access modifiers changed from: private */
    public static final void B1(ShortTVDownloadReFragment shortTVDownloadReFragment, List list) {
        FragmentActivity activity = shortTVDownloadReFragment.getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && !list.isEmpty()) {
            qs.d s02 = shortTVDownloadReFragment.g0().s0();
            if (s02 != null) {
                s02.i(activity, (DownloadItem) CollectionsKt.i0(list), list.size(), shortTVDownloadReFragment.G);
            }
            shortTVDownloadReFragment.f0();
        }
    }

    /* access modifiers changed from: private */
    public final void C1(TabLayout.Tab tab) {
        RecyclerView.m mVar;
        RecyclerView recyclerView;
        if (tab != null && tab.isSelected()) {
            this.f65546x = tab.getPosition();
            int position = tab.getPosition() * 25;
            z zVar = (z) getMViewBinding();
            GridLayoutManager gridLayoutManager = null;
            if (zVar == null || (recyclerView = zVar.f75981s) == null) {
                mVar = null;
            } else {
                mVar = recyclerView.getLayoutManager();
            }
            if (mVar instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) mVar;
            }
            if (gridLayoutManager != null) {
                gridLayoutManager.scrollToPositionWithOffset(position, 0);
            }
        }
    }

    private final void D1(View view) {
        boolean z10;
        ShortTVFavInfo shortTVFavInfo;
        if (!ds.d.f72915a.a(view.getId(), 500)) {
            if (!m.f34545a.e()) {
                fs.b.f73077a.d(R$string.short_tv_no_network_toast);
                return;
            }
            com.transsion.shorttv.utils.b g12 = g1();
            String str = this.B;
            Subject subject = this.A;
            if (subject == null || (shortTVFavInfo = subject.getShortTVFavInfo()) == null) {
                z10 = false;
            } else {
                z10 = shortTVFavInfo.getHasFavorite();
            }
            g12.c(str, "", z10, "minitv_download");
            ShortTvDownloadViewModel h02 = h0();
            if (h02 != null) {
                h02.g(this.A);
            }
        }
    }

    private final void E1(int i11) {
        long j11;
        b0 r11;
        b0 r12;
        b0 r13;
        Long l11;
        Long size;
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f65540r;
        Intrinsics.e(shortTvDownloadEpListAdapter);
        List data = shortTvDownloadEpListAdapter.getData();
        if (i11 < data.size()) {
            js.d dVar = (js.d) data.get(i11);
            if (!dVar.c()) {
                ShortTvDownloadViewModel h02 = h0();
                if (h02 != null) {
                    h02.v(dVar);
                }
                DownloadItem downloadItem = (DownloadItem) this.f65542t.get(Integer.valueOf(i11));
                long j12 = 0;
                if (downloadItem == null || (size = downloadItem.getSize()) == null) {
                    j11 = 0;
                } else {
                    j11 = size.longValue();
                }
                ShortTvDownloadViewModel h03 = h0();
                if (!(h03 == null || (r13 = h03.r()) == null || (l11 = (Long) r13.f()) == null)) {
                    j12 = l11.longValue();
                }
                if (dVar.d()) {
                    dVar.g(false);
                    ShortTvDownloadViewModel h04 = h0();
                    if (!(h04 == null || (r12 = h04.r()) == null)) {
                        r12.q(Long.valueOf(j12 - j11));
                    }
                } else {
                    dVar.g(true);
                    ShortTvDownloadViewModel h05 = h0();
                    if (!(h05 == null || (r11 = h05.r()) == null)) {
                        r11.q(Long.valueOf(j12 + j11));
                    }
                }
                ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter2 = this.f65540r;
                if (shortTvDownloadEpListAdapter2 != null) {
                    shortTvDownloadEpListAdapter2.notifyItemChanged(i11, dVar);
                }
            }
        }
    }

    private final void F1(View view) {
        String str;
        if (!ds.d.f72915a.a(view.getId(), 500)) {
            Navigator c11 = TheRouter.c(ls.a.f75642a.b());
            Subject subject = this.A;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            Navigator.x(c11.K("id", str), getContext(), (bg.c) null, 2, (Object) null);
            f0();
        }
    }

    private final void G1() {
        AppCompatImageView appCompatImageView;
        if (!ds.d.f72915a.a(-912345, 1000)) {
            if (!w1()) {
                fs.b.f73077a.d(R$string.short_tv_download_no_options_toast);
                return;
            }
            z zVar = (z) getMViewBinding();
            if (zVar != null && (appCompatImageView = zVar.f75974l) != null) {
                boolean z10 = !appCompatImageView.isSelected();
                this.F = z10;
                M1(z10);
            }
        }
    }

    private final void H1(long j11) {
        String str;
        if (j11 > 0) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.v(aVar, tag, "observe totalSize:" + j11, false, 4, (Object) null);
            str = com.blankj.utilcode.util.i.b(j11, 1);
            Intrinsics.e(str);
        } else {
            str = "";
        }
        this.G = str;
        U1();
    }

    private final void I1(View view) {
        if (!ds.d.f72915a.a(view.getId(), 500)) {
            String str = null;
            com.transsion.shorttv.utils.b.e(g1(), this.B, (String) null, 2, (Object) null);
            k C0 = g0().C0();
            if (C0 != null) {
                String str2 = this.B;
                Subject subject = this.A;
                if (subject != null) {
                    str = subject.getTitle();
                }
                C0.a(this, str2, str, this.f65547y);
            }
        }
    }

    private final void J1() {
        BiddingVideoManager.Companion.b(BiddingVideoManager.f51407w, "ShortTvPlayerUnlockDownloadScene", (Map) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void K1() {
        FrameLayout frameLayout;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (frameLayout = zVar.f75971i) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(8);
        }
    }

    private final a.C0751a L1() {
        Subject subject;
        boolean z10;
        boolean z11;
        b0 p11;
        ShortTvDownloadViewModel h02 = h0();
        List<Integer> list = null;
        if (h02 == null || (p11 = h02.p()) == null) {
            subject = null;
        } else {
            subject = (Subject) p11.f();
        }
        int Y0 = Y0();
        if (Y0 == 0) {
            return a.C0751a.c.f65551a;
        }
        if (subject != null) {
            list = subject.getUnlockType();
        }
        if (list == null || !list.contains(1)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (list == null || !list.contains(2)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (subject == null || subject.getMiniTvType() != 2) {
            if (!z10 && !z11) {
                return a.C0751a.b.f65550a;
            }
            if (Y0 <= this.N) {
                if (z11) {
                    return new a.C0751a.d(false);
                }
                if (z10) {
                    return a.C0751a.C0752a.f65549a;
                }
                return a.C0751a.b.f65550a;
            } else if (z10) {
                return a.C0751a.C0752a.f65549a;
            } else {
                if (z11) {
                    return new a.C0751a.d(false);
                }
                return a.C0751a.b.f65550a;
            }
        } else if (!z10 && !z11) {
            return a.C0751a.b.f65550a;
        } else {
            if (z10) {
                return a.C0751a.C0752a.f65549a;
            }
            return new a.C0751a.d(true);
        }
    }

    private final void M1(boolean z10) {
        FrameLayout frameLayout;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "selectAll click, selectAll = " + z10 + " ", false, 4, (Object) null);
        this.F = z10;
        if (this.J) {
            z zVar = (z) getMViewBinding();
            if (!(zVar == null || (frameLayout = zVar.f75970h) == null)) {
                yr.b.e(frameLayout);
            }
            this.K = new i(this, z10);
            return;
        }
        O1(z10);
    }

    /* access modifiers changed from: private */
    public static final Unit N1(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean z10) {
        shortTVDownloadReFragment.O1(z10);
        shortTVDownloadReFragment.K = null;
        return Unit.f74408a;
    }

    private final void O1(boolean z10) {
        int i11;
        List data;
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f65540r;
        if (shortTvDownloadEpListAdapter == null || (data = shortTvDownloadEpListAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        if (i11 > 30) {
            Q1(z10);
        } else {
            P1(z10);
        }
    }

    private final void P1(boolean z10) {
        Map map;
        int i11;
        b0 r11;
        b0 q11;
        List data;
        js.d dVar;
        long j11;
        Long size;
        List data2;
        b0 q12;
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (q12 = h02.q()) == null) {
            map = null;
        } else {
            map = (Map) q12.f();
        }
        if (map == null) {
            map = new LinkedHashMap();
        }
        map.clear();
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f65540r;
        if (shortTvDownloadEpListAdapter == null || (data2 = shortTvDownloadEpListAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data2.size();
        }
        long j12 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter2 = this.f65540r;
            if (!(shortTvDownloadEpListAdapter2 == null || (data = shortTvDownloadEpListAdapter2.getData()) == null || (dVar = (js.d) CollectionsKt.l0(data, i12)) == null || dVar.c())) {
                dVar.g(z10);
                if (z10) {
                    DownloadItem downloadItem = (DownloadItem) this.f65542t.get(Integer.valueOf(i12));
                    if (downloadItem == null || (size = downloadItem.getSize()) == null) {
                        j11 = 0;
                    } else {
                        j11 = size.longValue();
                    }
                    j12 += j11;
                    map.put(Integer.valueOf(i12), dVar);
                } else {
                    map.remove(Integer.valueOf(i12));
                }
            }
        }
        ShortTvDownloadViewModel h03 = h0();
        if (!(h03 == null || (q11 = h03.q()) == null)) {
            q11.q(map);
        }
        ShortTvDownloadViewModel h04 = h0();
        if (!(h04 == null || (r11 = h04.r()) == null)) {
            r11.q(Long.valueOf(j12));
        }
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter3 = this.f65540r;
        if (shortTvDownloadEpListAdapter3 != null) {
            shortTvDownloadEpListAdapter3.notifyItemRangeChanged(0, i11);
        }
    }

    private final void Q0(int i11) {
        TabLayout tabLayout;
        TabLayout tabLayout2;
        TabLayout tabLayout3;
        int i12 = (i11 + 24) / 25;
        if (i12 <= 1) {
            z zVar = (z) getMViewBinding();
            if (zVar != null && (tabLayout3 = zVar.f75983u) != null) {
                yr.b.b(tabLayout3);
                return;
            }
            return;
        }
        z zVar2 = (z) getMViewBinding();
        if (!(zVar2 == null || (tabLayout2 = zVar2.f75983u) == null)) {
            tabLayout2.removeAllTabs();
            tabLayout2.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b(this));
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 25;
            int i15 = i14 + 1;
            int i16 = RangesKt.i(i14 + 25, i11);
            z zVar3 = (z) getMViewBinding();
            if (!(zVar3 == null || (tabLayout = zVar3.f75983u) == null)) {
                TabLayout.Tab newTab = tabLayout.newTab();
                tabLayout.addTab(newTab.setText((CharSequence) i15 + "-" + i16));
            }
        }
    }

    private final void Q1(boolean z10) {
        T t11;
        b0 q11;
        FrameLayout frameLayout;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (frameLayout = zVar.f75970h) == null)) {
            yr.b.e(frameLayout);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (q11 = h02.q()) == null) {
            t11 = null;
        } else {
            t11 = (Map) q11.f();
        }
        objectRef.element = t11;
        if (t11 == null) {
            objectRef.element = new LinkedHashMap();
        }
        ((Map) objectRef.element).clear();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(this, z10, objectRef, (Continuation<? super ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1>) null), 3, (Object) null);
    }

    private final void R0(DownloadListBean downloadListBean) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Collection tags = downloadListBean.getTags();
        if (tags == null || tags.isEmpty()) {
            z zVar = (z) getMViewBinding();
            if (zVar != null && (recyclerView = zVar.f75982t) != null) {
                yr.b.b(recyclerView);
                return;
            }
            return;
        }
        List<String> tags2 = downloadListBean.getTags();
        Intrinsics.e(tags2);
        s sVar = new s(tags2);
        z zVar2 = (z) getMViewBinding();
        if (zVar2 != null && (recyclerView2 = zVar2.f75982t) != null) {
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView2.getContext());
            flexboxLayoutManager.c0(0);
            flexboxLayoutManager.d0(1);
            flexboxLayoutManager.e0(0);
            recyclerView2.setLayoutManager(flexboxLayoutManager);
            com.google.android.flexbox.d dVar = new com.google.android.flexbox.d(recyclerView2.getContext());
            dVar.l(3);
            dVar.i(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.short_tv_space_tag_decoration));
            recyclerView2.addItemDecoration(dVar);
            recyclerView2.setAdapter(sVar);
        }
    }

    /* access modifiers changed from: private */
    public static final com.transsion.shorttv.utils.b R1() {
        return new com.transsion.shorttv.utils.b();
    }

    private final void S0() {
        Subject subject;
        int i11;
        b0 p11;
        i B0 = g0().B0();
        if (B0 != null) {
            ShortTvDownloadViewModel h02 = h0();
            if (h02 == null || (p11 = h02.p()) == null) {
                subject = null;
            } else {
                subject = (Subject) p11.f();
            }
            Integer num = (Integer) g0().j0().f();
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 0;
            }
            if (B0.a()) {
                U0(B0.getUserId(), subject, i11);
            } else {
                x1(B0, new m(this, B0, subject, i11));
            }
        }
    }

    private final void S1() {
        FrameLayout frameLayout;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (frameLayout = zVar.f75971i) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(e1());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit T0(ShortTVDownloadReFragment shortTVDownloadReFragment, i iVar, Subject subject, int i11) {
        b0 j11;
        shortTVDownloadReFragment.f65539q = false;
        ShortTvViewModel g02 = shortTVDownloadReFragment.g0();
        String str = shortTVDownloadReFragment.B;
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        g02.M(str);
        shortTVDownloadReFragment.f65544v = 1;
        shortTVDownloadReFragment.f65545w = 20;
        c cVar = new c(shortTVDownloadReFragment, iVar, subject, i11);
        ShortTvDownloadViewModel h02 = shortTVDownloadReFragment.h0();
        if (!(h02 == null || (j11 = h02.j()) == null)) {
            j11.j(shortTVDownloadReFragment.getViewLifecycleOwner(), cVar);
        }
        shortTVDownloadReFragment.showLoading();
        ShortTvDownloadViewModel h03 = shortTVDownloadReFragment.h0();
        if (h03 != null) {
            String str3 = shortTVDownloadReFragment.B;
            if (str3 == null) {
                str3 = str2;
            }
            h03.n(str3, true);
        }
        ShortTvDownloadViewModel h04 = shortTVDownloadReFragment.h0();
        if (h04 != null) {
            String str4 = shortTVDownloadReFragment.B;
            if (str4 != null) {
                str2 = str4;
            }
            h04.i(str2, shortTVDownloadReFragment.f65544v, shortTVDownloadReFragment.f65545w);
        }
        return Unit.f74408a;
    }

    private final void T1(DownloadListBean downloadListBean) {
        int i11;
        int i12;
        List data;
        String str;
        String subjectId;
        ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView;
        BLImageView bLImageView;
        boolean z10;
        AppCompatTextView appCompatTextView;
        String str2;
        ShapeableImageView shapeableImageView;
        String str3;
        String str4;
        String thumbnail;
        String url;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        this.L = downloadListBean;
        if (!this.f65539q) {
            Integer totalEpisode = downloadListBean.getTotalEpisode();
            if (totalEpisode == null || totalEpisode.intValue() != 0) {
                this.f65539q = true;
                z zVar = (z) getMViewBinding();
                if (!(zVar == null || (appCompatTextView3 = zVar.E) == null)) {
                    appCompatTextView3.setText(downloadListBean.getSubjectTitle());
                }
                z zVar2 = (z) getMViewBinding();
                if (!(zVar2 == null || (appCompatTextView2 = zVar2.D) == null)) {
                    appCompatTextView2.setText(downloadListBean.getSubjectTitle());
                }
                z zVar3 = (z) getMViewBinding();
                if (!(zVar3 == null || (shapeableImageView = zVar3.f75976n) == null)) {
                    b.a aVar = as.b.f64415a;
                    Context requireContext = requireContext();
                    Intrinsics.g(requireContext, "requireContext(...)");
                    Cover cover = downloadListBean.getCover();
                    if (cover == null || (url = cover.getUrl()) == null) {
                        str3 = "";
                    } else {
                        str3 = url;
                    }
                    int i13 = R$color.short_tv_module_04;
                    int width = shapeableImageView.getWidth();
                    int height = shapeableImageView.getHeight();
                    Cover cover2 = downloadListBean.getCover();
                    if (cover2 == null || (thumbnail = cover2.getThumbnail()) == null) {
                        str4 = "";
                    } else {
                        str4 = thumbnail;
                    }
                    b.a.l(aVar, requireContext, shapeableImageView, str3, i13, width, height, 0, false, str4, false, false, false, false, false, 0, 32448, (Object) null);
                }
                R0(downloadListBean);
                String genre = downloadListBean.getGenre();
                if (!(genre == null || genre.length() == 0)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    String releaseDate = downloadListBean.getReleaseDate();
                    if (releaseDate != null && releaseDate.length() > 0) {
                        Date l11 = com.blankj.utilcode.util.c0.l(downloadListBean.getReleaseDate(), "yyyy-MM-dd");
                        Calendar instance = Calendar.getInstance();
                        instance.setTime(l11);
                        stringBuffer.append(String.valueOf(instance.get(1)));
                    }
                    String genre2 = downloadListBean.getGenre();
                    if (genre2 != null && genre2.length() > 0) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(" • ");
                        }
                        String genre3 = downloadListBean.getGenre();
                        if (genre3 != null) {
                            str2 = StringsKt.Q(genre3, "，", " • ", false, 4, (Object) null);
                        } else {
                            str2 = null;
                        }
                        stringBuffer.append(str2);
                    }
                    String countryName = downloadListBean.getCountryName();
                    if (countryName != null && countryName.length() > 0) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(" • ");
                        }
                        stringBuffer.append(downloadListBean.getCountryName());
                    }
                    z zVar4 = (z) getMViewBinding();
                    if (!(zVar4 == null || (appCompatTextView = zVar4.f75988z) == null)) {
                        appCompatTextView.setText(stringBuffer);
                    }
                }
                z zVar5 = (z) getMViewBinding();
                if (!(zVar5 == null || (bLImageView = zVar5.f75977o) == null)) {
                    ShortTVFavInfo shortTVFavInfo = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo != null) {
                        z10 = shortTVFavInfo.getHasFavorite();
                    } else {
                        z10 = false;
                    }
                    bLImageView.setSelected(z10);
                }
                z zVar6 = (z) getMViewBinding();
                if (!(zVar6 == null || (shortTvDownloadInfoExtendView = zVar6.f75972j) == null)) {
                    String description = downloadListBean.getDescription();
                    if (description == null) {
                        description = "";
                    }
                    shortTvDownloadInfoExtendView.showData(description);
                }
                Subject subject = this.A;
                if (subject != null) {
                    i11 = subject.getTotalEpisode();
                } else {
                    i11 = 0;
                }
                Integer totalEpisode2 = downloadListBean.getTotalEpisode();
                if (totalEpisode2 != null) {
                    i12 = totalEpisode2.intValue();
                } else {
                    i12 = 0;
                }
                int max = Math.max(i11, i12);
                this.f65541s = max;
                if (max > 0) {
                    Q0(max);
                    int i14 = this.f65541s;
                    for (int i15 = 0; i15 < i14; i15++) {
                        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f65540r;
                        if (!(shortTvDownloadEpListAdapter == null || (data = shortTvDownloadEpListAdapter.getData()) == null)) {
                            Subject subject2 = this.A;
                            if (subject2 == null || (subjectId = subject2.getSubjectId()) == null) {
                                str = "";
                            } else {
                                str = subjectId;
                            }
                            data.add(new js.d(str, i15, false, this.f65543u.containsKey(Integer.valueOf(i15)), (ShortTVItem) null, 20, (DefaultConstructorMarker) null));
                        }
                    }
                    ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter2 = this.f65540r;
                    if (shortTvDownloadEpListAdapter2 != null) {
                        shortTvDownloadEpListAdapter2.notifyItemRangeChanged(0, this.f65541s);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void U0(String str, Subject subject, int i11) {
        String str2;
        b0 p11;
        Subject subject2;
        String str3;
        Context context;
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
                ShortTvDownloadViewModel h02 = h0();
                if (h02 != null && (p11 = h02.p()) != null && (subject2 = (Subject) p11.f()) != null) {
                    SkuInfo skuInfo = subject2.getSkuInfo();
                    if (skuInfo == null) {
                        a.C0299a aVar = lg.a.f27369a;
                        String tag = getTAG();
                        Intrinsics.g(tag, "<get-TAG>(...)");
                        a.C0299a.l(aVar, tag, "callPayMethod failed, no sku info.", false, 4, (Object) null);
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
                            String subjectId = subject2.getSubjectId();
                            if (subjectId != null) {
                                if (subjectId.length() > 0) {
                                    str4 = subjectId;
                                }
                                if (str4 != null && (context = getContext()) != null) {
                                    com.transsion.shorttv.order.d.f65253a.d(context, new CreatePaynicornOrderReqBean("MovieBox", str3, str2, (String) null, (String) null, (String) null, MapsKt.f(TuplesKt.a("subject_id", str4)), false, (EnumPayChannel) null, Sdk$SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, (DefaultConstructorMarker) null), new d(this, subject, i11, context, str2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    a.C0299a aVar2 = lg.a.f27369a;
                    String tag2 = getTAG();
                    Intrinsics.g(tag2, "<get-TAG>(...)");
                    a.C0299a.l(aVar2, tag2, "callPayMethod failed, skuId is empty.", false, 4, (Object) null);
                    return;
                }
                return;
            }
        }
        a.C0299a aVar3 = lg.a.f27369a;
        String tag3 = getTAG();
        Intrinsics.g(tag3, "<get-TAG>(...)");
        a.C0299a.l(aVar3, tag3, "callPayMethod failed, userId is empty.", false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void U1() {
        a.C0751a L1 = L1();
        this.H = L1;
        V1(L1);
    }

    private final void V0() {
        b0 p11;
        Subject subject;
        ShortTvDownloadViewModel h02 = h0();
        if (h02 != null && (p11 = h02.p()) != null && (subject = (Subject) p11.f()) != null) {
            if (!subject.getUnlockType().contains(1)) {
                this.M = Y0();
                return;
            }
            int Y0 = Y0();
            if (Y0 > this.N && Y0 > this.M) {
                fs.b.f73077a.e(getString(R$string.short_tv_download_ad_unlock_limit_reached));
            }
            this.M = Y0;
        }
    }

    private final void V1(a.C0751a aVar) {
        LinearLayoutCompat linearLayoutCompat;
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView2;
        AppCompatImageView appCompatImageView2;
        AppCompatTextView appCompatTextView3;
        AppCompatImageView appCompatImageView3;
        String str;
        AppCompatTextView appCompatTextView4;
        AppCompatImageView appCompatImageView4;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (linearLayoutCompat = zVar.f75966d) != null) {
            if (aVar instanceof a.C0751a.c) {
                linearLayoutCompat.setBackgroundResource(R$drawable.short_tv_btn_normal);
                z zVar2 = (z) getMViewBinding();
                if (!(zVar2 == null || (appCompatImageView4 = zVar2.f75973k) == null)) {
                    appCompatImageView4.setVisibility(8);
                }
                if (this.G.length() > 0) {
                    str = getString(R$string.short_tv_download) + " · " + this.G;
                } else {
                    str = getString(R$string.short_tv_download);
                    Intrinsics.e(str);
                }
                z zVar3 = (z) getMViewBinding();
                if (zVar3 != null && (appCompatTextView4 = zVar3.f75985w) != null) {
                    appCompatTextView4.setText(str);
                }
            } else if (aVar instanceof a.C0751a.b) {
                linearLayoutCompat.setBackgroundResource(R$drawable.short_tv_locked_btn_buy_bg);
                z zVar4 = (z) getMViewBinding();
                if (!(zVar4 == null || (appCompatImageView3 = zVar4.f75973k) == null)) {
                    appCompatImageView3.setVisibility(8);
                }
                z zVar5 = (z) getMViewBinding();
                if (zVar5 != null && (appCompatTextView3 = zVar5.f75985w) != null) {
                    appCompatTextView3.setText(getString(R$string.short_tv_download));
                }
            } else if (aVar instanceof a.C0751a.d) {
                linearLayoutCompat.setBackgroundResource(R$drawable.short_tv_locked_btn_buy_bg);
                z zVar6 = (z) getMViewBinding();
                if (!(zVar6 == null || (appCompatImageView2 = zVar6.f75973k) == null)) {
                    appCompatImageView2.setImageResource(R$mipmap.short_tv_ic_lock_watch_ad);
                    appCompatImageView2.setVisibility(0);
                }
                z zVar7 = (z) getMViewBinding();
                if (zVar7 != null && (appCompatTextView2 = zVar7.f75985w) != null) {
                    appCompatTextView2.setText(getString(R$string.short_tv_download_watch_ad_to_download));
                }
            } else if (aVar instanceof a.C0751a.C0752a) {
                linearLayoutCompat.setBackgroundResource(R$drawable.short_tv_locked_btn_buy_bg);
                z zVar8 = (z) getMViewBinding();
                if (!(zVar8 == null || (appCompatImageView = zVar8.f75973k) == null)) {
                    appCompatImageView.setVisibility(8);
                }
                z zVar9 = (z) getMViewBinding();
                if (zVar9 != null && (appCompatTextView = zVar9.f75985w) != null) {
                    appCompatTextView.setText(getString(R$string.short_tv_download_buy_full_series_to_download));
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final void W0(int i11) {
        int i12 = this.f65541s;
        if (i11 >= i12) {
            this.J = false;
            Function0 function0 = this.K;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        int i13 = i12 - i11;
        if (i13 > 20) {
            this.f65544v = i11 + 1;
            this.f65545w = i11 + 20;
        } else {
            int i14 = i11 + 1;
            this.f65544v = i14;
            this.f65545w = (i14 + i13) - 1;
        }
        y1(true);
    }

    private final void W1(List list, int i11, int i12) {
        Integer num;
        long j11;
        HashMap g11;
        b0 r11;
        DownloadItem downloadItem;
        int i13;
        js.d dVar;
        List data;
        List data2;
        List data3;
        js.d dVar2;
        long j12;
        b0 r12;
        Long l11;
        List list2 = list;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        if (list2 != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, tag, "updateList ,  size = " + num, false, 4, (Object) null);
        Collection collection = list2;
        if (collection == null || collection.isEmpty()) {
            this.J = false;
            Function0 function0 = this.K;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (r12 = h02.r()) == null || (l11 = (Long) r12.f()) == null) {
            j11 = 0;
        } else {
            j11 = l11.longValue();
        }
        String tag2 = getTAG();
        Intrinsics.g(tag2, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag2, "before curTotalSize:" + j11, false, 4, (Object) null);
        int size = collection.size();
        long j13 = j11;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            int i16 = (i11 + i15) - 1;
            DownloadItem downloadItem2 = (DownloadItem) list2.get(i15);
            qs.d s02 = g0().s0();
            if (s02 != null) {
                String resourceId = downloadItem2.getResourceId();
                if (resourceId == null) {
                    resourceId = downloadItem2.getUrl();
                }
                downloadItem = s02.g(resourceId);
            } else {
                downloadItem = null;
            }
            if (this.F) {
                if (downloadItem != null) {
                    downloadItem.setCheck(true);
                }
                downloadItem2.setCheck(true);
                Long size2 = downloadItem2.getSize();
                if (size2 != null) {
                    j12 = size2.longValue();
                } else {
                    j12 = 0;
                }
                j13 += j12;
            }
            if (downloadItem != null) {
                downloadItem.setUploadBy(downloadItem2.getUploadBy());
                i14++;
                downloadItem.setPosition(i16);
                this.f65542t.put(Integer.valueOf(i16), downloadItem);
                a.C0299a aVar2 = lg.a.f27369a;
                String tag3 = getTAG();
                Intrinsics.g(tag3, "<get-TAG>(...)");
                int ep2 = downloadItem.getEp();
                int status = downloadItem.getStatus();
                a.C0299a.f(aVar2, tag3, "in download ep:" + ep2 + ", status:" + status, false, 4, (Object) null);
            } else {
                downloadItem2.setPosition(i16);
                i14++;
                this.f65542t.put(Integer.valueOf(i16), downloadItem2);
            }
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f65540r;
            if (!(shortTvDownloadEpListAdapter == null || (data3 = shortTvDownloadEpListAdapter.getData()) == null || (dVar2 = (js.d) CollectionsKt.l0(data3, i16)) == null)) {
                dVar2.f(downloadItem2.getEpisodeItem());
            }
            if (downloadItem != null && downloadItem.isAvailable()) {
                this.f65543u.put(Integer.valueOf(i16), downloadItem);
                a.C0299a aVar3 = lg.a.f27369a;
                String tag4 = getTAG();
                Intrinsics.g(tag4, "<get-TAG>(...)");
                a.C0299a.v(aVar3, tag4, "unable index:" + i16, false, 4, (Object) null);
                ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter2 = this.f65540r;
                if (shortTvDownloadEpListAdapter2 == null || (data2 = shortTvDownloadEpListAdapter2.getData()) == null) {
                    i13 = 0;
                } else {
                    i13 = data2.size();
                }
                if (i16 < i13) {
                    ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter3 = this.f65540r;
                    if (shortTvDownloadEpListAdapter3 == null || (data = shortTvDownloadEpListAdapter3.getData()) == null) {
                        dVar = null;
                    } else {
                        dVar = (js.d) CollectionsKt.l0(data, i16);
                    }
                    if (dVar != null) {
                        dVar.e(true);
                    }
                }
            }
        }
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter4 = this.f65540r;
        if (shortTvDownloadEpListAdapter4 != null) {
            shortTvDownloadEpListAdapter4.notifyItemRangeChanged(i11 - 1, list.size());
        }
        a.C0299a aVar4 = lg.a.f27369a;
        String tag5 = getTAG();
        Intrinsics.g(tag5, "<get-TAG>(...)");
        a.C0299a.v(aVar4, tag5, "update data curTotalSize:" + j13, false, 4, (Object) null);
        ShortTvDownloadViewModel h03 = h0();
        if (!(h03 == null || (r11 = h03.r()) == null)) {
            r11.q(Long.valueOf(j13));
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            g11.put("size", String.valueOf(i14));
        }
        W0(i12);
    }

    private final void X0() {
        int i11;
        int i12;
        boolean z10;
        AppCompatTextView appCompatTextView;
        boolean z11;
        int i13;
        AppCompatImageView appCompatImageView;
        List data;
        b0 q11;
        Map map;
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (q11 = h02.q()) == null || (map = (Map) q11.f()) == null) {
            i11 = 0;
        } else {
            i11 = map.size();
        }
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f65540r;
        if (shortTvDownloadEpListAdapter == null || (data = shortTvDownloadEpListAdapter.getData()) == null) {
            i12 = 0;
        } else {
            i12 = data.size();
        }
        int size = i12 - this.f65543u.size();
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "checkSelectAll, selectedCount: " + i11 + ", totalSelectable:" + size, false, 4, (Object) null);
        if (i11 == size) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.F = z10;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (appCompatImageView = zVar.f75974l) == null)) {
            appCompatImageView.setSelected(this.F);
        }
        z zVar2 = (z) getMViewBinding();
        if (zVar2 != null && (appCompatTextView = zVar2.f75986x) != null) {
            if (i11 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            appCompatTextView.setVisibility(i13);
            appCompatTextView.setText(Utils.a().getString(R$string.short_tv_download_ep_selected_count, new Object[]{String.valueOf(i11)}));
        }
    }

    private final void X1() {
        LinearLayoutCompat linearLayoutCompat;
        b0 p11;
        if (!m.f34545a.e()) {
            fs.b.f73077a.e(Utils.a().getString(R$string.short_tv_no_network_toast));
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            z zVar = (z) getMViewBinding();
            Subject subject = null;
            if (zVar != null) {
                linearLayoutCompat = zVar.f75966d;
            } else {
                linearLayoutCompat = null;
            }
            int i11 = 0;
            if (linearLayoutCompat != null) {
                linearLayoutCompat.setEnabled(false);
            }
            STCommonVideoAdHelper sTCommonVideoAdHelper = this.I;
            if (sTCommonVideoAdHelper != null) {
                STCommonVideoAdHelper.q(sTCommonVideoAdHelper, 0, 1, (Object) null);
            }
            this.I = new STCommonVideoAdHelper("ShortTvPlayerUnlockDownloadScene", v.a(this));
            ShortTvDownloadViewModel h02 = h0();
            if (!(h02 == null || (p11 = h02.p()) == null)) {
                subject = (Subject) p11.f();
            }
            Subject subject2 = subject;
            Integer num = (Integer) g0().j0().f();
            if (num != null) {
                i11 = num.intValue();
            }
            int i12 = i11;
            STCommonVideoAdHelper sTCommonVideoAdHelper2 = this.I;
            if (sTCommonVideoAdHelper2 != null) {
                sTCommonVideoAdHelper2.t(new n(this, activity, subject2, i12, linearLayoutCompat));
            }
        }
    }

    private final int Y0() {
        Subject subject;
        b0 q11;
        Map map;
        b0 p11;
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (p11 = h02.p()) == null) {
            subject = null;
        } else {
            subject = (Subject) p11.f();
        }
        ShortTvDownloadViewModel h03 = h0();
        int i11 = 0;
        if (!(h03 == null || (q11 = h03.q()) == null || (map = (Map) q11.f()) == null)) {
            for (Map.Entry value : map.entrySet()) {
                if (zr.b.f77580a.c(subject, ((js.d) value.getValue()).a())) {
                    i11++;
                }
            }
        }
        return i11;
    }

    /* access modifiers changed from: private */
    public static final Unit Y1(ShortTVDownloadReFragment shortTVDownloadReFragment, FragmentActivity fragmentActivity, Subject subject, int i11, LinearLayoutCompat linearLayoutCompat, boolean z10, String str, String str2) {
        Intrinsics.h(str, "errorCode");
        Intrinsics.h(str2, "errorMessage");
        if (z10) {
            STCommonVideoAdHelper sTCommonVideoAdHelper = shortTVDownloadReFragment.I;
            if (sTCommonVideoAdHelper != null) {
                sTCommonVideoAdHelper.u(fragmentActivity, new o(shortTVDownloadReFragment), new p(shortTVDownloadReFragment, linearLayoutCompat, subject, i11));
            }
        } else {
            ss.b.f77083a.l(subject, i11, "fail", str2, str, "download");
            fs.b.f73077a.d(R$string.short_tv_ad_unlocked_get_ad_failed);
            shortTVDownloadReFragment.I = null;
            if (linearLayoutCompat != null) {
                linearLayoutCompat.setEnabled(true);
            }
        }
        return Unit.f74408a;
    }

    private final void Z0(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        String str8;
        HashMap hashMap = new HashMap();
        hashMap.put(WebConstants.PAGE_FROM, str2);
        hashMap.put("subject_id", str3);
        hashMap.put("mini_id", str4);
        hashMap.put("ops", str5);
        hashMap.put("resource_id", str6);
        hashMap.put("task_id", str7);
        hashMap.put("module_name", this.D);
        if (this.F) {
            str8 = "1";
        } else {
            str8 = "0";
        }
        hashMap.put("is_select_all", str8);
        hj.i iVar = hj.i.f61672a;
        if (str == null) {
            str = "download_click";
        }
        iVar.s(str, "download_click", hashMap);
        Bundle bundle = new Bundle();
        bundle.putString("resource_id", str6);
        bundle.putString("subject_id", str3);
        qs.f y02 = g0().y0();
        if (y02 != null) {
            y02.b("download_click", bundle, getContext());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Z1(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        b0 p11;
        Subject subject;
        a.C0751a.d dVar;
        boolean z10;
        ShortTvDownloadViewModel h02;
        b0 q11;
        Map map;
        Collection values;
        ShortTvDownloadViewModel h03 = shortTVDownloadReFragment.h0();
        if (h03 == null || (p11 = h03.p()) == null || (subject = (Subject) p11.f()) == null) {
            return Unit.f74408a;
        }
        a.C0751a aVar = shortTVDownloadReFragment.H;
        if (aVar instanceof a.C0751a.d) {
            dVar = (a.C0751a.d) aVar;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            z10 = dVar.a();
        } else {
            z10 = false;
        }
        if (z10) {
            zr.b.f77580a.f(subject);
        } else {
            ShortTvDownloadViewModel h04 = shortTVDownloadReFragment.h0();
            if (!(h04 == null || (q11 = h04.q()) == null || (map = (Map) q11.f()) == null || (values = map.values()) == null)) {
                ArrayList<js.d> arrayList = new ArrayList<>();
                for (Object next : values) {
                    if (zr.b.f77580a.c(subject, ((js.d) next).a())) {
                        arrayList.add(next);
                    }
                }
                ArrayList<ShortTVItem> arrayList2 = new ArrayList<>();
                for (js.d a11 : arrayList) {
                    ShortTVItem a12 = a11.a();
                    if (a12 != null) {
                        arrayList2.add(a12);
                    }
                }
                for (ShortTVItem g11 : arrayList2) {
                    zr.b.f77580a.g(subject, g11, 1);
                }
            }
        }
        shortTVDownloadReFragment.g0().Q0(subject.getAdUnlockedEps());
        String subjectId = subject.getSubjectId();
        if (!(subjectId == null || (h02 = shortTVDownloadReFragment.h0()) == null)) {
            h02.t(subjectId);
        }
        return Unit.f74408a;
    }

    private final View a1() {
        FrameLayout frameLayout;
        LayoutInflater from = LayoutInflater.from(requireContext());
        int i11 = R$layout.short_tv_layout_download_loading;
        z zVar = (z) getMViewBinding();
        if (zVar != null) {
            frameLayout = zVar.f75971i;
        } else {
            frameLayout = null;
        }
        return from.inflate(i11, frameLayout, false);
    }

    /* access modifiers changed from: private */
    public static final Unit a2(ShortTVDownloadReFragment shortTVDownloadReFragment, LinearLayoutCompat linearLayoutCompat, Subject subject, int i11, boolean z10) {
        long j11;
        b0 r11;
        Long l11;
        shortTVDownloadReFragment.I = null;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setEnabled(true);
        }
        if (z10) {
            ss.b.f77083a.l(subject, i11, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, "", "0", "download");
            shortTVDownloadReFragment.g0().S0();
            shortTVDownloadReFragment.U1();
            ShortTvDownloadViewModel h02 = shortTVDownloadReFragment.h0();
            if (h02 == null || (r11 = h02.r()) == null || (l11 = (Long) r11.f()) == null) {
                j11 = 0;
            } else {
                j11 = l11.longValue();
            }
            shortTVDownloadReFragment.A1(j11);
            fs.b.f73077a.d(R$string.short_tv_locked_episode_unlocked);
        } else {
            ss.b.f77083a.l(subject, i11, "cancel", "", "0", "download");
        }
        return Unit.f74408a;
    }

    private final View b1(Context context, String str, boolean z10) {
        int i11;
        DefaultView defaultView = new DefaultView(context, DefaultView.ModelStyle.MODEL_STYLE_NIGHT);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_DES_BTN);
        defaultView.setDescText(str);
        defaultView.setDescTextColor(-1);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_NO_IMAGE);
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        defaultView.setBtnVisibility(i11);
        String string = context.getString(R$string.short_tv_go_to_setting);
        Intrinsics.g(string, "getString(...)");
        defaultView.setBtnText(string);
        defaultView.setTipOperationVisibility(8);
        defaultView.setBtnBg(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.short_tv_download_empty_btn_bg));
        defaultView.setBtnTextColor(-1);
        defaultView.setBackgroundColor(0);
        defaultView.setBtnClickListener(new j());
        defaultView.setLeftBtnVisibility(0);
        String string2 = context.getString(R$string.short_tv_Retry);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setLeftBtnText(string2);
        defaultView.setLeftBtnBg(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.short_tv_download_empty_btn_bg));
        defaultView.setLeftBtnTextColor(-1);
        defaultView.setLeftBtnClickListener(new k(this, defaultView));
        defaultView.setTitleViewVisibility(8);
        int a11 = a0.a(16.0f);
        defaultView.setPadding(a11, a0.a(110.0f), a11, 0);
        defaultView.setVisibility(0);
        return defaultView;
    }

    /* access modifiers changed from: private */
    public static final void c1(View view) {
        NetworkUtils.v();
    }

    /* access modifiers changed from: private */
    public static final void d1(ShortTVDownloadReFragment shortTVDownloadReFragment, DefaultView defaultView, View view) {
        shortTVDownloadReFragment.showLoading();
        if (shortTVDownloadReFragment.f65544v == 1) {
            shortTVDownloadReFragment.y1(false);
        } else {
            shortTVDownloadReFragment.y1(true);
        }
        defaultView.setVisibility(8);
    }

    private final View e1() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        String string = Utils.a().getString(R$string.short_tv_error_load_failed);
        Intrinsics.g(string, "getString(...)");
        return b1(requireContext, string, false);
    }

    private final View f1() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        String string = Utils.a().getString(R$string.short_tv_no_network_title);
        Intrinsics.g(string, "getString(...)");
        return b1(requireContext, string, true);
    }

    private final com.transsion.shorttv.utils.b g1() {
        return (com.transsion.shorttv.utils.b) this.f65538p.getValue();
    }

    /* access modifiers changed from: private */
    public static final void i1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.f0();
    }

    private final void initHistory() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTVDownloadReFragment$initHistory$1(this, (Continuation<? super ShortTVDownloadReFragment$initHistory$1>) null), 3, (Object) null);
    }

    private final void initView() {
        ViewGroup.LayoutParams layoutParams;
        z zVar;
        Group group;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        AppCompatTextView appCompatTextView;
        String str;
        z zVar2 = (z) getMViewBinding();
        CoordinatorLayout.f fVar = null;
        if (!(zVar2 == null || (appCompatTextView = zVar2.D) == null)) {
            Subject subject = this.A;
            if (subject != null) {
                str = subject.getTitle();
            } else {
                str = null;
            }
            appCompatTextView.setText(str);
        }
        z zVar3 = (z) getMViewBinding();
        if (!(zVar3 == null || (appBarLayout2 = zVar3.f75964b) == null)) {
            appBarLayout2.setExpanded(!this.E);
        }
        z zVar4 = (z) getMViewBinding();
        if (zVar4 == null || (appBarLayout = zVar4.f75964b) == null) {
            layoutParams = null;
        } else {
            layoutParams = appBarLayout.getLayoutParams();
        }
        if (layoutParams instanceof CoordinatorLayout.f) {
            fVar = (CoordinatorLayout.f) layoutParams;
        }
        ShortTVDownloadReFragment$initView$behavior$1 shortTVDownloadReFragment$initView$behavior$1 = new ShortTVDownloadReFragment$initView$behavior$1();
        if (fVar != null) {
            fVar.o(shortTVDownloadReFragment$initView$behavior$1);
        }
        z zVar5 = (z) getMViewBinding();
        if (!(zVar5 == null || (recyclerView2 = zVar5.f75981s) == null)) {
            int i11 = this.f65537o;
            recyclerView2.setPadding(i11, 0, i11, 0);
            recyclerView2.setLayoutManager(new GridLayoutManager(recyclerView2.getContext(), 5, 1, false));
            recyclerView2.addOnScrollListener(new e(this));
        }
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = new ShortTvDownloadEpListAdapter();
        shortTvDownloadEpListAdapter.l(new g(this));
        this.f65540r = shortTvDownloadEpListAdapter;
        z zVar6 = (z) getMViewBinding();
        if (!(zVar6 == null || (recyclerView = zVar6.f75981s) == null)) {
            recyclerView.setAdapter(this.f65540r);
        }
        if (lr.c.f75639a.b().d().b() && (zVar = (z) getMViewBinding()) != null && (group = zVar.f75967e) != null) {
            yr.b.b(group);
        }
    }

    /* access modifiers changed from: private */
    public static final void j1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.F1(view);
    }

    /* access modifiers changed from: private */
    public static final void k1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.D1(view);
    }

    /* access modifiers changed from: private */
    public static final void l1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.I1(view);
    }

    /* access modifiers changed from: private */
    public static final void m1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.G1();
    }

    /* access modifiers changed from: private */
    public static final void n1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.G1();
    }

    /* access modifiers changed from: private */
    public static final void o1(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Map map;
        long j11;
        b0 r11;
        Long l11;
        b0 q11;
        FrameLayout frameLayout;
        if (!ds.d.f72915a.a(view.getId(), 500)) {
            if (!m.f34545a.e()) {
                fs.b.f73077a.d(R$string.short_tv_no_network_toast);
                return;
            }
            z zVar = (z) shortTVDownloadReFragment.getMViewBinding();
            if (zVar == null || (frameLayout = zVar.f75970h) == null || frameLayout.getVisibility() != 0) {
                ShortTvDownloadViewModel h02 = shortTVDownloadReFragment.h0();
                if (h02 == null || (q11 = h02.q()) == null) {
                    map = null;
                } else {
                    map = (Map) q11.f();
                }
                if (map == null || map.isEmpty()) {
                    fs.b.f73077a.e(Utils.a().getString(R$string.download_short_tv_unselected_toast));
                    return;
                }
                ShortTvDownloadViewModel h03 = shortTVDownloadReFragment.h0();
                if (h03 == null || (r11 = h03.r()) == null || (l11 = (Long) r11.f()) == null) {
                    j11 = 0;
                } else {
                    j11 = l11.longValue();
                }
                shortTVDownloadReFragment.A1(j11);
                return;
            }
            lg.a.f27369a.p("Download", new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> 当前正在全选中"}, true);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit p1(ShortTVDownloadReFragment shortTVDownloadReFragment, int i11) {
        shortTVDownloadReFragment.E1(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q1(ShortTVDownloadReFragment shortTVDownloadReFragment, DownloadListBean downloadListBean) {
        Integer num;
        int i11;
        List data;
        shortTVDownloadReFragment.K1();
        if (downloadListBean == null) {
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = shortTVDownloadReFragment.f65540r;
            if (!(shortTvDownloadEpListAdapter == null || (data = shortTvDownloadEpListAdapter.getData()) == null || data.size() != 0)) {
                shortTVDownloadReFragment.S1();
            }
            return Unit.f74408a;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = shortTVDownloadReFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        List<DownloadItem> items = downloadListBean.getItems();
        if (items != null) {
            num = Integer.valueOf(items.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, tag, "get data from  net, size = " + num, false, 4, (Object) null);
        Integer totalEpisode = downloadListBean.getTotalEpisode();
        if (totalEpisode != null && totalEpisode.intValue() == 0) {
            Subject subject = shortTVDownloadReFragment.A;
            if (subject != null) {
                i11 = subject.getTotalEpisode();
            } else {
                i11 = 0;
            }
            downloadListBean.setTotalEpisode(Integer.valueOf(i11));
        }
        shortTVDownloadReFragment.T1(downloadListBean);
        shortTVDownloadReFragment.W1(downloadListBean.getItems(), downloadListBean.getStartPosition(), downloadListBean.getEndPosition());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit r1(ShortTVDownloadReFragment shortTVDownloadReFragment, Subject subject) {
        if (subject != null) {
            shortTVDownloadReFragment.A = subject;
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = shortTVDownloadReFragment.f65540r;
            if (shortTvDownloadEpListAdapter != null) {
                shortTvDownloadEpListAdapter.m(subject);
            }
            shortTVDownloadReFragment.U1();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s1(ShortTVDownloadReFragment shortTVDownloadReFragment, Map map) {
        shortTVDownloadReFragment.X0();
        shortTVDownloadReFragment.V0();
        return Unit.f74408a;
    }

    private final void showLoading() {
        FrameLayout frameLayout;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (frameLayout = zVar.f75971i) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(a1());
        }
    }

    private final void showNotNetError() {
        FrameLayout frameLayout;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (frameLayout = zVar.f75971i) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(f1());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit t1(ShortTVDownloadReFragment shortTVDownloadReFragment, Long l11) {
        Intrinsics.e(l11);
        shortTVDownloadReFragment.H1(l11.longValue());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u1(Integer num) {
        int i11;
        if (num != null && num.intValue() == 0) {
            i11 = R$string.short_tv_error_load_failed;
        } else if (num != null && num.intValue() == 2) {
            i11 = R$string.short_tv_favorite_remove_toast;
        } else {
            i11 = R$string.short_tv_favorite_toast;
        }
        fs.b.f73077a.d(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v1(ShortTVDownloadReFragment shortTVDownloadReFragment, uy.c cVar) {
        BLImageView bLImageView;
        ShortTVFavInfo shortTVFavInfo;
        Intrinsics.h(cVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            if (!TextUtils.equals(cVar.c(), shortTVDownloadReFragment.B)) {
                return Unit.f74408a;
            }
            Subject subject = shortTVDownloadReFragment.A;
            if (!(subject == null || (shortTVFavInfo = subject.getShortTVFavInfo()) == null)) {
                shortTVFavInfo.setFavoriteNum(cVar.b());
                shortTVFavInfo.setHasFavorite(cVar.a());
            }
            z zVar = (z) shortTVDownloadReFragment.getMViewBinding();
            if (!(zVar == null || (bLImageView = zVar.f75977o) == null)) {
                bLImageView.setSelected(cVar.a());
            }
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    private final boolean w1() {
        int i11;
        List data;
        int size = this.f65543u.size();
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f65540r;
        if (shortTvDownloadEpListAdapter == null || (data = shortTvDownloadEpListAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        if (size < i11) {
            return true;
        }
        return false;
    }

    private final void x1(i iVar, Function0 function0) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        Intent b11 = iVar.b(requireContext);
        if (b11 != null) {
            this.f65535m = function0;
            this.f65536n.a(b11);
        }
    }

    private final void y1(boolean z10) {
        if (m.f34545a.e()) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            int i11 = this.f65544v;
            int i12 = this.f65545w;
            a.C0299a.f(aVar, tag, "loadData ,  startPosition:" + i11 + ", endPosition:" + i12, false, 4, (Object) null);
            this.J = true;
            String str = "";
            if (z10) {
                ShortTvDownloadViewModel h02 = h0();
                if (h02 != null) {
                    String str2 = this.B;
                    if (str2 != null) {
                        str = str2;
                    }
                    h02.i(str, this.f65544v, this.f65545w);
                    return;
                }
                return;
            }
            ShortTvDownloadViewModel h03 = h0();
            if (h03 != null) {
                String str3 = this.B;
                if (str3 == null) {
                    str3 = str;
                }
                ShortTvDownloadViewModel.o(h03, str3, false, 2, (Object) null);
            }
            ShortTvDownloadViewModel h04 = h0();
            if (h04 != null) {
                String str4 = this.B;
                if (str4 != null) {
                    str = str4;
                }
                h04.i(str, this.f65544v, this.f65545w);
                return;
            }
            return;
        }
        showNotNetError();
    }

    /* access modifiers changed from: private */
    public static final void z1(ShortTVDownloadReFragment shortTVDownloadReFragment, ActivityResult activityResult) {
        Function0 function0;
        if (activityResult.getResultCode() == -1 && (function0 = shortTVDownloadReFragment.f65535m) != null) {
            function0.invoke();
        }
        shortTVDownloadReFragment.f65535m = null;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    /* renamed from: h1 */
    public z getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        z c11 = z.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
        LinearLayoutCompat linearLayoutCompat;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        BLImageView bLImageView;
        BLImageView bLImageView2;
        BLView bLView;
        ImageView imageView;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (imageView = zVar.f75975m) == null)) {
            imageView.setOnClickListener(new a(this));
        }
        z zVar2 = (z) getMViewBinding();
        if (!(zVar2 == null || (bLView = zVar2.H) == null)) {
            bLView.setOnClickListener(new l(this));
        }
        z zVar3 = (z) getMViewBinding();
        if (!(zVar3 == null || (bLImageView2 = zVar3.f75977o) == null)) {
            bLImageView2.setOnClickListener(new q(this));
        }
        z zVar4 = (z) getMViewBinding();
        if (!(zVar4 == null || (bLImageView = zVar4.f75978p) == null)) {
            bLImageView.setOnClickListener(new r(this));
        }
        z zVar5 = (z) getMViewBinding();
        if (!(zVar5 == null || (appCompatTextView = zVar5.B) == null)) {
            appCompatTextView.setOnClickListener(new s(this));
        }
        z zVar6 = (z) getMViewBinding();
        if (!(zVar6 == null || (appCompatImageView = zVar6.f75974l) == null)) {
            appCompatImageView.setOnClickListener(new t(this));
        }
        z zVar7 = (z) getMViewBinding();
        if (zVar7 != null && (linearLayoutCompat = zVar7.f75966d) != null) {
            linearLayoutCompat.setOnClickListener(new u(this));
        }
    }

    public void initViewData() {
        initView();
        J1();
    }

    public void initViewModel() {
        b0 p11;
        b0 l11;
        b0 m11;
        b0 r11;
        b0 q11;
        String str = this.B;
        if (str == null || str.length() == 0) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.l(aVar, tag, "subjectId is null", false, 4, (Object) null);
            return;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            ShortTvDownloadViewModel h02 = h0();
            if (!(h02 == null || (q11 = h02.q()) == null)) {
                q11.j(parentFragment, new f(new v(this)));
            }
            ShortTvDownloadViewModel h03 = h0();
            if (!(h03 == null || (r11 = h03.r()) == null)) {
                r11.j(parentFragment, new f(new w(this)));
            }
            ShortTvDownloadViewModel h04 = h0();
            if (!(h04 == null || (m11 = h04.m()) == null)) {
                m11.j(parentFragment, new f(new x()));
            }
        }
        u viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        b bVar = new b(this);
        String name = uy.c.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(viewLifecycleOwner, name, Lifecycle.State.CREATED, y0.c().d(), false, bVar);
        Fragment parentFragment2 = getParentFragment();
        if (!(parentFragment2 == null || h0() == null)) {
            ShortTvDownloadViewModel h05 = h0();
            if (!(h05 == null || (l11 = h05.l()) == null)) {
                l11.j(parentFragment2, new f(new c(this)));
            }
            ShortTvDownloadViewModel h06 = h0();
            if (!(h06 == null || (p11 = h06.p()) == null)) {
                p11.j(parentFragment2, new f(new d(this)));
            }
        }
        a.C0299a aVar2 = lg.a.f27369a;
        String tag2 = getTAG();
        Intrinsics.g(tag2, "<get-TAG>(...)");
        a.C0299a.f(aVar2, tag2, "initViewModel ,loadData", false, 4, (Object) null);
        showLoading();
        y1(false);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        Serializable serializable;
        String str3;
        boolean z10;
        String str4;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        HashMap g14;
        HashMap g15;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str5 = "";
        if (arguments == null || (str = arguments.getString(WebConstants.PAGE_FROM)) == null) {
            str = str5;
        }
        this.f65547y = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("last_page_from")) == null) {
            str2 = str5;
        }
        this.f65548z = str2;
        Bundle arguments3 = getArguments();
        String str6 = null;
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("subject");
        } else {
            serializable = null;
        }
        this.A = (Subject) serializable;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str3 = arguments4.getString("ops")) == null) {
            str3 = str5;
        }
        this.C = str3;
        Bundle arguments5 = getArguments();
        if (!(arguments5 == null || (string = arguments5.getString("module_name")) == null)) {
            str5 = string;
        }
        this.D = str5;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            z10 = arguments6.getBoolean("download_scroll_to_download");
        } else {
            z10 = false;
        }
        this.E = z10;
        Subject subject = this.A;
        if (subject != null) {
            str4 = subject.getSubjectId();
        } else {
            str4 = null;
        }
        this.B = str4;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "ShortTv download init subjectId:" + this.B, false, 4, (Object) null);
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g15 = logViewConfig.g()) == null)) {
            g15.put(WebConstants.PAGE_FROM, this.f65547y);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g14 = logViewConfig2.g()) == null)) {
            g14.put("last_page_from", this.f65548z);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            Subject subject2 = this.A;
            if (subject2 != null) {
                str6 = subject2.getSubjectId();
            }
            g13.put("subject_id", str6);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            g12.put("ops", this.C);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (!(logViewConfig5 == null || (g11 = logViewConfig5.g()) == null)) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "2");
        }
        com.transsion.shorttv.utils.b.b(g1(), this.B, "dialog_minitv_download", (String) null, 4, (Object) null);
    }

    public void onDestroy() {
        super.onDestroy();
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.I;
        if (sTCommonVideoAdHelper != null) {
            STCommonVideoAdHelper.q(sTCommonVideoAdHelper, 0, 1, (Object) null);
        }
        this.I = null;
    }

    public void onStart() {
        super.onStart();
        initHistory();
    }

    public void retryLoadData() {
        List data;
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f65540r;
        if (shortTvDownloadEpListAdapter != null && (data = shortTvDownloadEpListAdapter.getData()) != null && data.size() == 0) {
            showLoading();
            y1(false);
        }
    }

    /* compiled from: source */
    public static final class b implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDownloadReFragment f65553a;

        b(ShortTVDownloadReFragment shortTVDownloadReFragment) {
            this.f65553a = shortTVDownloadReFragment;
        }

        public void onTabSelected(TabLayout.Tab tab) {
            this.f65553a.C1(tab);
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }
}
