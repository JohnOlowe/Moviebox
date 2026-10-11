package com.transsion.shorttv.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.activity.result.ActivityResult;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.cloud.tmc.miniapp.utils.toast.ToastStrategy;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.shorttv.base.util.DeviceKeyMonitor;
import com.transsion.shorttv.base.widget.DefaultView;
import com.transsion.shorttv.base.widget.NoNetworkBigView;
import com.transsion.shorttv.base.widget.toast.core.h;
import com.transsion.shorttv.bean.DubsInfo;
import com.transsion.shorttv.bean.DubsInfoData;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.Trailer;
import com.transsion.shorttv.ui.activity.ShortTvListActivity;
import com.transsion.shorttv.ui.adapter.g;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog;
import com.transsion.shorttv.ui.widget.ShortTvLoadMoreView;
import com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import f.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import js.e;
import js.k;
import js.l;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import lg.a;
import ms.c0;
import qs.i;
import qs.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002Ì\u0001\u0018\u0000 Þ\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002ß\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J\u0017\u0010)\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010\u0005J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u0010%J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010\u0005J\u0011\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0005J#\u0010;\u001a\u00020\u00062\u0006\u00108\u001a\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000609¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0006¢\u0006\u0004\b=\u0010\u0005J\r\u0010>\u001a\u00020\u0006¢\u0006\u0004\b>\u0010\u0005J\u0017\u0010A\u001a\u00020\u00022\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010\nJ\u0019\u0010I\u001a\u00020\u00062\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010\u0005J\u001f\u0010S\u001a\u00020\u00062\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0006H\u0016¢\u0006\u0004\bU\u0010\u0005J\u000f\u0010V\u001a\u00020\u0006H\u0016¢\u0006\u0004\bV\u0010\u0005J\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\u0005J\u0015\u0010X\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0017¢\u0006\u0004\bX\u0010%J\r\u0010Y\u001a\u00020\u0006¢\u0006\u0004\bY\u0010\u0005J\r\u0010Z\u001a\u00020\u0006¢\u0006\u0004\bZ\u0010\u0005J\u000f\u0010[\u001a\u00020\u0006H\u0016¢\u0006\u0004\b[\u0010\u0005J\r\u0010\\\u001a\u00020\u0006¢\u0006\u0004\b\\\u0010\u0005J\r\u0010]\u001a\u00020\u0006¢\u0006\u0004\b]\u0010\u0005J\u000f\u0010^\u001a\u00020\u0006H\u0016¢\u0006\u0004\b^\u0010\u0005J\u0017\u0010`\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\bH\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0006H\u0016¢\u0006\u0004\bb\u0010\u0005J\u000f\u0010c\u001a\u00020\u0006H\u0016¢\u0006\u0004\bc\u0010\u0005J\r\u0010d\u001a\u00020\u0006¢\u0006\u0004\bd\u0010\u0005J\u0019\u0010g\u001a\u00020\u00062\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bg\u0010hJ\u0019\u0010j\u001a\u00020\u00062\b\u0010i\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bj\u0010kJ!\u0010n\u001a\u00020\u00062\u0006\u0010m\u001a\u00020l2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bn\u0010oJ\u0019\u0010p\u001a\u00020\u00062\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bp\u0010hJ\u000f\u0010q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bq\u0010\u0005J\u000f\u0010r\u001a\u00020\u0006H\u0016¢\u0006\u0004\br\u0010\u0005J\r\u0010s\u001a\u00020C¢\u0006\u0004\bs\u0010EJ\u0019\u0010t\u001a\u00020\u00062\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bt\u0010hJ\u0019\u0010u\u001a\u00020\u00062\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bu\u0010hJ\u0017\u0010w\u001a\u00020\u00062\u0006\u0010v\u001a\u00020\bH\u0016¢\u0006\u0004\bw\u0010aJ\u000f\u0010x\u001a\u00020\u0006H\u0016¢\u0006\u0004\bx\u0010\u0005J\u0017\u0010z\u001a\u00020\u00062\u0006\u0010y\u001a\u00020\bH\u0016¢\u0006\u0004\bz\u0010aR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0018\u0010\u0001\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R!\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R)\u0010\u0001\u001a\u0014\u0012\u000f\u0012\r \u0001*\u0005\u0018\u00010\u00010\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R!\u0010¡\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010 \u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010­\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010±\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001c\u0010µ\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0018\u0010(\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010¹\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u0001R\u0019\u0010»\u0001\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0001\u0010\u0001R\u0019\u0010½\u0001\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010\u0001R\u0017\u0010¿\u0001\u001a\u00020C8\u0002XD¢\u0006\b\n\u0006\b¾\u0001\u0010\u0001R\u0019\u0010Á\u0001\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010\u0001R\u0019\u0010Ã\u0001\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010\u0001R'\u0010Ç\u0001\u001a\u00020\b8\u0000@\u0000X\u000e¢\u0006\u0016\n\u0006\bÄ\u0001\u0010\u0001\u001a\u0005\bÅ\u0001\u0010\n\"\u0005\bÆ\u0001\u0010aR\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010È\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0018\u0010Ï\u0001\u001a\u00030Ì\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R*\u0010Ô\u0001\u001a\u00030\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R\u001a\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010Õ\u0001R\u0018\u0010Ù\u0001\u001a\u00030Ö\u00018\u0002X\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001¨\u0006à\u0001"}, d2 = {"Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment;", "Lcom/transsion/shorttv/base/fragment/PageStatusFragment;", "Lms/c0;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "", "initView", "", "D0", "()Z", "U0", "initAdapter", "Lcom/transsion/shorttv/bean/ShortTvInfoEpisodeList;", "subjectBean", "s1", "(Lcom/transsion/shorttv/bean/ShortTvInfoEpisodeList;)V", "", "Ljs/k;", "shortTVItems", "q1", "(Ljava/util/List;)V", "C0", "", "G0", "(Ljava/util/List;)I", "showNotNetError", "showEmpty", "Landroid/content/Context;", "context", "Landroid/view/View;", "getEmptyView", "(Landroid/content/Context;)Landroid/view/View;", "getNotNetErrorView", "loadData", "selectEp", "F0", "(I)V", "j1", "B0", "ep", "N0", "(I)I", "O0", "()I", "H0", "E0", "toPosition", "scrollToPosition", "S0", "o1", "Ljs/j;", "J0", "()Ljs/j;", "initAd", "Lqs/i;", "loginProvider", "Lkotlin/Function0;", "onSuccess", "e1", "(Lqs/i;Lkotlin/jvm/functions/Function0;)V", "n1", "p1", "Landroid/view/LayoutInflater;", "inflater", "P0", "(Landroid/view/LayoutInflater;)Lms/c0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isAudioShowNoNetworkLayout", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "initViewData", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "initViewModel", "initListener", "retryLoadData", "k1", "hideLoading", "startLoading", "onResume", "g1", "h1", "onPause", "hidden", "onHiddenChanged", "(Z)V", "logPause", "logResume", "i1", "Lao/e;", "mediaSource", "onCompletion", "(Lao/e;)V", "uuid", "onMediaItemTransition", "(Ljava/lang/String;)V", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onPrepare", "onDestroyView", "onDestroy", "getPageName", "onVideoPause", "onVideoStart", "videoPlaying", "r1", "onStop", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "Lcom/transsion/shorttv/ui/dialog/ShortTvEpisodeListDialog;", "i", "Lcom/transsion/shorttv/ui/dialog/ShortTvEpisodeListDialog;", "shortListDialog", "j", "Z", "isNewPlayer", "k", "Lkotlin/jvm/functions/Function0;", "loginSuccessCallback", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "l", "Landroidx/activity/result/b;", "loginLauncher", "", "m", "J", "lastShowNetWorkErrToastTime", "n", "Ljava/lang/String;", "mSubjectId", "o", "mOps", "Lcom/transsion/shorttv/bean/Subject;", "p", "Lcom/transsion/shorttv/bean/Subject;", "mSubject", "q", "mItemType", "r", "fromTrending", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "s", "Lkotlin/Lazy;", "K0", "()Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "mShortTvViewModel", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "t", "Lcom/transsion/shorttv/base/pager/PagerLayoutManager;", "mPagerLayoutManager", "Lcom/transsion/shorttv/ui/widget/ShortTvPagerChangeControl;", "u", "Lcom/transsion/shorttv/ui/widget/ShortTvPagerChangeControl;", "mPagerChangeControl", "Lcom/transsion/shorttv/ui/adapter/g;", "v", "Lcom/transsion/shorttv/ui/adapter/g;", "mAdapter", "Llo/f;", "w", "Llo/f;", "mOrPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "x", "Lcom/transsion/player/ui/ORPlayerView;", "mOrPlayerView", "y", "I", "z", "ms", "A", "openDownload", "B", "hasTrailer", "C", "loggerTag", "D", "lastPageFrom", "E", "isHistoryFirst", "F", "isClickPause$shortTvLib_release", "m1", "isClickPause", "Lcom/transsion/shorttv/base/util/DeviceKeyMonitor;", "G", "Lcom/transsion/shorttv/base/util/DeviceKeyMonitor;", "deviceKeyMonitor", "com/transsion/shorttv/ui/fragment/ShortTvDetailListFragment$b", "H", "Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment$b;", "loadingHandler", "getResumeTimeStamp", "()J", "setResumeTimeStamp", "(J)V", "resumeTimeStamp", "Lcom/transsion/player/orplayer/PlayError;", "Lqs/m;", "K", "Lqs/m;", "downloadListener", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "L", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "middleListManager", "M", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvDetailListFragment extends PageStatusFragment<c0> implements f {
    public static final a M = new a((DefaultConstructorMarker) null);
    private boolean A;
    private boolean B;
    private final String C;
    private String D;
    private boolean E;
    private boolean F;
    private DeviceKeyMonitor G;
    private final b H;
    private long I;
    private PlayError J;
    private final m K;
    private BiddingListManager L;

    /* renamed from: i  reason: collision with root package name */
    private ShortTvEpisodeListDialog f65502i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f65503j = true;

    /* renamed from: k  reason: collision with root package name */
    private Function0 f65504k;

    /* renamed from: l  reason: collision with root package name */
    private final androidx.activity.result.b f65505l;

    /* renamed from: m  reason: collision with root package name */
    private long f65506m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public String f65507n;

    /* renamed from: o  reason: collision with root package name */
    private String f65508o;

    /* renamed from: p  reason: collision with root package name */
    private Subject f65509p;

    /* renamed from: q  reason: collision with root package name */
    private String f65510q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f65511r;

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f65512s;

    /* renamed from: t  reason: collision with root package name */
    private PagerLayoutManager f65513t;

    /* renamed from: u  reason: collision with root package name */
    private ShortTvPagerChangeControl f65514u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public g f65515v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public lo.f f65516w;

    /* renamed from: x  reason: collision with root package name */
    private ORPlayerView f65517x;

    /* renamed from: y  reason: collision with root package name */
    private int f65518y;

    /* renamed from: z  reason: collision with root package name */
    private long f65519z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final int f65520a = 1;

        /* renamed from: b  reason: collision with root package name */
        private final long f65521b = 300;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ShortTvDetailListFragment f65522c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ShortTvDetailListFragment shortTvDetailListFragment, Looper looper) {
            super(looper);
            this.f65522c = shortTvDetailListFragment;
        }

        public final long a() {
            return this.f65521b;
        }

        public final int b() {
            return this.f65520a;
        }

        public void handleMessage(Message message) {
            c0 c0Var;
            ProgressBar progressBar;
            Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
            super.handleMessage(message);
            if (message.what == this.f65520a && (c0Var = (c0) this.f65522c.getMViewBinding()) != null && (progressBar = c0Var.f75729b) != null) {
                yr.b.e(progressBar);
            }
        }
    }

    /* compiled from: source */
    public static final class c implements DeviceKeyMonitor.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvDetailListFragment f65523a;

        c(ShortTvDetailListFragment shortTvDetailListFragment) {
            this.f65523a = shortTvDetailListFragment;
        }

        public void onHomeClick() {
            this.f65523a.o1();
        }

        public void onRecentClick() {
            this.f65523a.o1();
        }
    }

    /* compiled from: source */
    static final class d implements androidx.lifecycle.c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f65524a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f65524a = function1;
        }

        public final Function a() {
            return this.f65524a;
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
            this.f65524a.invoke(obj);
        }
    }

    public ShortTvDetailListFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new j(), new g0(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f65505l = registerForActivityResult;
        this.f65507n = "";
        this.f65510q = "";
        this.f65512s = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShortTvDetailListFragment$special$$inlined$activityViewModels$default$1(this), new ShortTvDetailListFragment$special$$inlined$activityViewModels$default$2(this));
        this.f65518y = -1;
        this.C = "ShortTvListFragment";
        this.D = "";
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        this.H = new b(this, myLooper);
        this.K = new ShortTvDetailListFragment$downloadListener$1(this);
    }

    private final void B0() {
        List<Object> data;
        int i11;
        e eVar;
        g gVar = this.f65515v;
        if (gVar != null && (data = gVar.getData()) != null) {
            Integer num = (Integer) K0().j0().f();
            if (num != null) {
                int intValue = num.intValue();
                int i12 = intValue + 1;
                g gVar2 = this.f65515v;
                if (gVar2 != null) {
                    eVar = gVar2.Q1(i12, this.B);
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    K0().d1(i12);
                    a.C0299a aVar = lg.a.f27369a;
                    String str = this.C;
                    a.C0299a.f(aVar, str, "autoPlayNext  currentEp:" + intValue + "  nextEp:" + i12, false, 4, (Object) null);
                    return;
                }
            }
            ShortTvPagerChangeControl shortTvPagerChangeControl = this.f65514u;
            if (shortTvPagerChangeControl != null) {
                i11 = shortTvPagerChangeControl.k();
            } else {
                i11 = 0;
            }
            int size = data.size();
            for (int i13 = i11 + 1; i13 < size; i13++) {
                k kVar = (k) CollectionsKt.l0(data, i13);
                if (kVar instanceof e) {
                    int c11 = ((e) kVar).c();
                    K0().d1(c11);
                    a.C0299a aVar2 = lg.a.f27369a;
                    String str2 = this.C;
                    a.C0299a.f(aVar2, str2, "autoPlayNext  currentPosition:" + i11 + "  nextEp:" + c11, false, 4, (Object) null);
                    return;
                }
            }
        }
    }

    private final void C0() {
        if (this.A) {
            this.A = false;
        }
    }

    private final boolean D0() {
        e eVar;
        Integer num = (Integer) K0().j0().f();
        if (num == null) {
            return false;
        }
        int intValue = num.intValue();
        g gVar = this.f65515v;
        ShortTVItem shortTVItem = null;
        if (gVar != null) {
            eVar = gVar.Q1(intValue, this.B);
        } else {
            eVar = null;
        }
        if (!l.b(eVar)) {
            return true;
        }
        zr.b bVar = zr.b.f77580a;
        Subject subject = (Subject) K0().H0().f();
        if (eVar != null) {
            shortTVItem = eVar.d();
        }
        if (!bVar.c(subject, shortTVItem)) {
            startLoading();
        }
        F0(intValue);
        return false;
    }

    private final void E0() {
        DialogFragment dialogFragment;
        if (isAdded()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            String[] strArr = {"ShortTvLanguageSelectDialog", "ShortTvLanguageSelectDialog_Audio", "ShortTvLanguageSelectDialog_Subtitle"};
            for (int i11 = 0; i11 < 3; i11++) {
                Fragment k02 = childFragmentManager.k0(strArr[i11]);
                if (k02 instanceof DialogFragment) {
                    dialogFragment = (DialogFragment) k02;
                } else {
                    dialogFragment = null;
                }
                if (dialogFragment != null) {
                    dialogFragment.dismissAllowingStateLoss();
                }
            }
        }
    }

    private final void F0(int i11) {
        if (K0().F0().f() != null) {
            K0().w0(this.f65507n, i11);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: js.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: js.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: js.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: js.e} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int G0(java.util.List r10) {
        /*
            r9 = this;
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r9.K0()
            androidx.lifecycle.LiveData r0 = r0.f0()
            java.lang.Object r0 = r0.f()
            com.transsion.shorttv.bean.ShortTvInnerPlayBean r0 = (com.transsion.shorttv.bean.ShortTvInnerPlayBean) r0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r9.K0()
            androidx.lifecycle.b0 r1 = r1.j0()
            java.lang.Object r1 = r1.f()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L_0x0023
            int r1 = r1.intValue()
            goto L_0x0024
        L_0x0023:
            r1 = -1
        L_0x0024:
            lr.c r2 = lr.c.f75639a
            lr.b r2 = r2.b()
            boolean r2 = r2.b()
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r4 = r9.C
            int r5 = r10.size()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "lastEp: "
            r6.append(r7)
            r6.append(r1)
            java.lang.String r7 = ", historyItem: "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r7 = ", size: "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            if (r1 < 0) goto L_0x006c
            int r3 = r10.size()
            if (r1 >= r3) goto L_0x006c
            if (r1 != 0) goto L_0x00da
            if (r2 != 0) goto L_0x00da
            r1 = 1
            goto L_0x00da
        L_0x006c:
            r1 = 0
            if (r0 == 0) goto L_0x007d
            int r0 = r0.getEp()
            if (r0 != 0) goto L_0x0078
            if (r2 != 0) goto L_0x0078
            goto L_0x007d
        L_0x0078:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x007e
        L_0x007d:
            r0 = r1
        L_0x007e:
            if (r0 == 0) goto L_0x0085
            int r2 = r0.intValue()
            goto L_0x0089
        L_0x0085:
            int r2 = r9.H0()
        L_0x0089:
            int r3 = r9.f65518y
            if (r3 <= 0) goto L_0x00d9
            boolean r4 = r9.E
            if (r4 == 0) goto L_0x009a
            if (r0 == 0) goto L_0x009a
            int r0 = r0.intValue()
            if (r0 == r3) goto L_0x009a
            goto L_0x00d9
        L_0x009a:
            int r0 = r9.f65518y
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L_0x00a2:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x00be
            java.lang.Object r2 = r10.next()
            r3 = r2
            js.k r3 = (js.k) r3
            boolean r4 = r3 instanceof js.e
            if (r4 == 0) goto L_0x00a2
            js.e r3 = (js.e) r3
            int r3 = r3.c()
            int r4 = r9.f65518y
            if (r3 != r4) goto L_0x00a2
            r1 = r2
        L_0x00be:
            js.e r1 = (js.e) r1
            com.transsion.shorttv.bean.Subject r10 = r9.f65509p
            if (r1 == 0) goto L_0x00d0
            if (r10 == 0) goto L_0x00d0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r9.K0()
            long r3 = r9.f65519z
            r2.s1(r10, r1, r3)
            goto L_0x00d7
        L_0x00d0:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r10 = r9.K0()
            r10.O()
        L_0x00d7:
            r1 = r0
            goto L_0x00da
        L_0x00d9:
            r1 = r2
        L_0x00da:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment.G0(java.util.List):int");
    }

    private final int H0() {
        if (!this.B || !lr.c.f75639a.b().b()) {
            return 1;
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public static final void I0(ShortTvDetailListFragment shortTvDetailListFragment, DefaultView defaultView, View view) {
        shortTvDetailListFragment.loadData();
        defaultView.setVisibility(8);
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [js.k, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final js.j J0() {
        /*
            r14 = this;
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r14.K0()
            androidx.lifecycle.b0 r0 = r0.j0()
            java.lang.Object r0 = r0.f()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 0
            if (r0 == 0) goto L_0x00a4
            int r0 = r0.intValue()
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = r14.K0()
            androidx.lifecycle.LiveData r2 = r2.F0()
            java.lang.Object r2 = r2.f()
            java.util.List r2 = (java.util.List) r2
            if (r2 != 0) goto L_0x0026
            return r1
        L_0x0026:
            lo.f r3 = r14.f65516w
            if (r3 == 0) goto L_0x00a4
            com.transsion.player.ui.ORPlayerView r3 = r14.f65517x
            if (r3 != 0) goto L_0x0030
            goto L_0x00a4
        L_0x0030:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r3 = r1
        L_0x003c:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x005a
            java.lang.Object r4 = r2.next()
            js.k r4 = (js.k) r4
            boolean r5 = r4 instanceof js.e
            if (r5 == 0) goto L_0x0056
            r5 = r4
            js.e r5 = (js.e) r5
            int r5 = r5.c()
            if (r5 != r0) goto L_0x0056
            r3 = r4
        L_0x0056:
            r13.add(r4)
            goto L_0x003c
        L_0x005a:
            js.j r0 = new js.j
            com.transsion.player.ui.ORPlayerView r5 = r14.f65517x
            kotlin.jvm.internal.Intrinsics.e(r5)
            lo.f r6 = r14.f65516w
            kotlin.jvm.internal.Intrinsics.e(r6)
            js.e r3 = (js.e) r3
            if (r3 == 0) goto L_0x0073
            java.lang.String r2 = r3.e()
            if (r2 != 0) goto L_0x0071
            goto L_0x0073
        L_0x0071:
            r7 = r2
            goto L_0x0076
        L_0x0073:
            java.lang.String r2 = ""
            goto L_0x0071
        L_0x0076:
            if (r3 == 0) goto L_0x0084
            com.transsion.shorttv.bean.ShortTVItem r2 = r3.d()
            if (r2 == 0) goto L_0x0084
            int r2 = r2.getSe()
        L_0x0082:
            r8 = r2
            goto L_0x0086
        L_0x0084:
            r2 = 0
            goto L_0x0082
        L_0x0086:
            if (r3 == 0) goto L_0x008e
            int r2 = r3.c()
        L_0x008c:
            r9 = r2
            goto L_0x0090
        L_0x008e:
            r2 = 1
            goto L_0x008c
        L_0x0090:
            java.lang.String r10 = r14.getPageName()
            com.transsion.shorttv.bean.Subject r2 = r14.f65509p
            if (r2 == 0) goto L_0x009c
            java.lang.String r1 = r2.getOps()
        L_0x009c:
            r11 = r1
            java.lang.String r12 = r14.D
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L_0x00a4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment.J0():js.j");
    }

    /* access modifiers changed from: private */
    public final ShortTvViewModel K0() {
        return (ShortTvViewModel) this.f65512s.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit L0(Context context, NoNetworkBigView noNetworkBigView, ShortTvDetailListFragment shortTvDetailListFragment) {
        if (nh.m.f34545a.j(context)) {
            yr.b.b(noNetworkBigView);
            shortTvDetailListFragment.hideLoading();
            shortTvDetailListFragment.loadData();
        } else {
            fs.b.f73077a.d(R$string.short_tv_no_network_toast);
        }
        com.transsion.shorttv.base.widget.k.b(shortTvDetailListFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M0(ShortTvDetailListFragment shortTvDetailListFragment) {
        com.transsion.shorttv.base.widget.k.c(shortTvDetailListFragment.getPageName());
        return Unit.f74408a;
    }

    private final int N0(int i11) {
        if (this.B || i11 == 0) {
            return i11;
        }
        return i11 - 1;
    }

    private final int O0() {
        int i11 = 0;
        if (this.B) {
            Subject subject = this.f65509p;
            if (subject != null) {
                i11 = subject.getTotalEpisode();
            }
            return i11 + 1;
        }
        Subject subject2 = this.f65509p;
        if (subject2 != null) {
            return subject2.getTotalEpisode();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(ShortTvDetailListFragment shortTvDetailListFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        Intrinsics.h(biddingNativeManager, "current");
        if (biddingNativeManager != null) {
            js.c cVar = new js.c(biddingNativeManager);
            g gVar = shortTvDetailListFragment.f65515v;
            if (gVar == null || (data = gVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i11 <= i12) {
                g gVar2 = shortTvDetailListFragment.f65515v;
                if (gVar2 != null) {
                    gVar2.n(i11, cVar);
                }
            } else {
                g gVar3 = shortTvDetailListFragment.f65515v;
                if (gVar3 != null) {
                    gVar3.p(cVar);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void R0(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.loadData();
    }

    private final void S0() {
        FrameLayout b11;
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null && (b11 = c0Var.getRoot()) != null) {
            b11.post(new h0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void T0(ShortTvDetailListFragment shortTvDetailListFragment) {
        qs.g z02;
        String str;
        FragmentActivity activity = shortTvDetailListFragment.getActivity();
        if (activity != null && (z02 = shortTvDetailListFragment.K0().z0()) != null) {
            String str2 = shortTvDetailListFragment.f65507n;
            String pageName = shortTvDetailListFragment.getPageName();
            Subject subject = shortTvDetailListFragment.f65509p;
            if (subject == null || (str = subject.getOps()) == null) {
                str = shortTvDetailListFragment.f65508o;
            }
            z02.b(activity, str2, pageName, str);
        }
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void U0() {
        /*
            r11 = this;
            com.transsion.player.ui.ORPlayerView r0 = new com.transsion.player.ui.ORPlayerView
            androidx.fragment.app.FragmentActivity r1 = r11.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            com.transsion.player.config.RenderType r2 = com.transsion.player.config.RenderType.SURFACE_VIEW
            r0.<init>(r1, r2)
            r11.f65517x = r0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r11.K0()
            qs.g r0 = r0.z0()
            r1 = 0
            if (r0 == 0) goto L_0x002e
            com.transsion.shorttv.bean.Subject r2 = r11.f65509p
            if (r2 == 0) goto L_0x0027
            java.lang.String r2 = r2.getSubjectId()
            if (r2 != 0) goto L_0x0029
        L_0x0027:
            java.lang.String r2 = r11.f65507n
        L_0x0029:
            com.transsion.player.orplayer.g r0 = r0.d(r2)
            goto L_0x002f
        L_0x002e:
            r0 = r1
        L_0x002f:
            r2 = 1
            if (r0 != 0) goto L_0x0034
            r3 = r2
            goto L_0x0035
        L_0x0034:
            r3 = 0
        L_0x0035:
            r11.f65503j = r3
            lg.a$a r10 = lg.a.f27369a
            java.lang.String r5 = r11.C
            com.transsion.shorttv.bean.Subject r4 = r11.f65509p
            if (r4 == 0) goto L_0x0045
            java.lang.String r4 = r4.getSubjectId()
            if (r4 != 0) goto L_0x0047
        L_0x0045:
            java.lang.String r4 = r11.f65507n
        L_0x0047:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "initOrPlayer isNewPlayer:"
            r6.append(r7)
            r6.append(r3)
            java.lang.String r3 = ", mSubjectId:"
            r6.append(r3)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r10
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L_0x0083
            boolean r3 = r0 instanceof lo.e
            if (r3 == 0) goto L_0x0070
            lo.e r0 = (lo.e) r0
            goto L_0x0071
        L_0x0070:
            r0 = r1
        L_0x0071:
            if (r0 == 0) goto L_0x0081
            com.transsion.player.ui.ORPlayerView r3 = r11.f65517x
            if (r3 == 0) goto L_0x007c
            android.view.SurfaceView r3 = r3.getSurface()
            goto L_0x007d
        L_0x007c:
            r3 = r1
        L_0x007d:
            r0.setSurfaceView(r3)
            goto L_0x0095
        L_0x0081:
            r0 = r1
            goto L_0x0095
        L_0x0083:
            lo.e r0 = new lo.e
            r0.<init>(r1, r2, r1)
            com.transsion.player.ui.ORPlayerView r3 = r11.f65517x
            if (r3 == 0) goto L_0x0091
            android.view.SurfaceView r3 = r3.getSurface()
            goto L_0x0092
        L_0x0091:
            r3 = r1
        L_0x0092:
            r0.setSurfaceView(r3)
        L_0x0095:
            r11.f65516w = r0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r11.K0()
            qs.g r0 = r0.z0()
            if (r0 == 0) goto L_0x00a4
            r0.c()
        L_0x00a4:
            lo.f r0 = r11.f65516w
            if (r0 == 0) goto L_0x00ab
            r0.addPlayerListener(r11)
        L_0x00ab:
            com.transsion.shorttv.bean.Subject r0 = r11.f65509p
            if (r0 == 0) goto L_0x00f2
            com.transsion.shorttv.bean.ShortTVItem r0 = r0.getShortTVFirstEp()
            if (r0 == 0) goto L_0x00f2
            ao.e r0 = r0.toMediaSource()
            if (r0 == 0) goto L_0x00f2
            boolean r3 = r11.f65503j
            if (r3 == 0) goto L_0x00f2
            lo.f r3 = r11.f65516w
            if (r3 == 0) goto L_0x00c6
            r3.addDataSource(r0)
        L_0x00c6:
            lo.f r0 = r11.f65516w
            if (r0 == 0) goto L_0x00cd
            r0.prepare()
        L_0x00cd:
            androidx.fragment.app.FragmentActivity r0 = r11.getActivity()
            boolean r3 = r0 instanceof com.transsion.shorttv.ui.activity.ShortTvListActivity
            if (r3 == 0) goto L_0x00d8
            r1 = r0
            com.transsion.shorttv.ui.activity.ShortTvListActivity r1 = (com.transsion.shorttv.ui.activity.ShortTvListActivity) r1
        L_0x00d8:
            if (r1 == 0) goto L_0x00f2
            boolean r0 = r1.b0()
            if (r0 != r2) goto L_0x00f2
            java.lang.String r5 = r11.C
            r8 = 4
            r9 = 0
            java.lang.String r6 = "initOrPlayer prepare, but isActivityPaused is true, pause"
            r7 = 0
            r4 = r10
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            lo.f r0 = r11.f65516w
            if (r0 == 0) goto L_0x00f2
            r0.pause()
        L_0x00f2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment.U0():void");
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x000b: MOVE  (r0v18 java.util.Collection) = (r8v0 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public static final kotlin.Unit V0(com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment r7, java.util.List r8) {
        /*
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.K0()
            boolean r0 = r0.O0()
            if (r0 == 0) goto L_0x0029
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0015
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0029
        L_0x0015:
            com.transsion.shorttv.ui.adapter.g r0 = r7.f65515v
            if (r0 == 0) goto L_0x0026
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x0026
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0026
            goto L_0x0029
        L_0x0026:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        L_0x0029:
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x00ad
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0036
            goto L_0x00ad
        L_0x0036:
            nh.m r0 = nh.m.f34545a
            boolean r0 = r0.e()
            if (r0 != 0) goto L_0x0041
            r7.p1()
        L_0x0041:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.K0()
            androidx.lifecycle.LiveData r0 = r0.t0()
            java.lang.Object r0 = r0.f()
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r0 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r0
            r1 = 0
            if (r0 == 0) goto L_0x0057
            java.util.List r0 = r0.getItems()
            goto L_0x0058
        L_0x0057:
            r0 = r1
        L_0x0058:
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x00a6
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0064
            goto L_0x00a6
        L_0x0064:
            if (r0 == 0) goto L_0x00a6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x006c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00a6
            java.lang.Object r2 = r0.next()
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            r3 = r8
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x007f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x009d
            java.lang.Object r4 = r3.next()
            r5 = r4
            js.k r5 = (js.k) r5
            boolean r6 = r5 instanceof js.e
            if (r6 == 0) goto L_0x007f
            js.e r5 = (js.e) r5
            int r5 = r5.c()
            int r6 = r2.getEp()
            if (r5 != r6) goto L_0x007f
            goto L_0x009e
        L_0x009d:
            r4 = r1
        L_0x009e:
            js.e r4 = (js.e) r4
            if (r4 == 0) goto L_0x006c
            r4.h(r2)
            goto L_0x006c
        L_0x00a6:
            r7.q1(r8)
            r7.D0()
            goto L_0x00ee
        L_0x00ad:
            r7.hideLoading()
            com.transsion.shorttv.ui.adapter.g r8 = r7.f65515v
            if (r8 == 0) goto L_0x00d0
            java.util.List r8 = r8.getData()
            if (r8 == 0) goto L_0x00d0
            int r8 = r8.size()
            if (r8 != 0) goto L_0x00d0
            nh.m r8 = nh.m.f34545a
            boolean r8 = r8.e()
            if (r8 == 0) goto L_0x00cc
            r7.showEmpty()
            goto L_0x00ee
        L_0x00cc:
            r7.showNotNetError()
            goto L_0x00ee
        L_0x00d0:
            com.transsion.shorttv.ui.adapter.g r8 = r7.f65515v
            if (r8 == 0) goto L_0x00ee
            r6.f r8 = r8.h0()
            if (r8 == 0) goto L_0x00ee
            boolean r8 = r8.r()
            r0 = 1
            if (r8 != r0) goto L_0x00ee
            com.transsion.shorttv.ui.adapter.g r7 = r7.f65515v
            if (r7 == 0) goto L_0x00ee
            r6.f r7 = r7.h0()
            if (r7 == 0) goto L_0x00ee
            r7.v()
        L_0x00ee:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment.V0(com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment, java.util.List):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit W0(ShortTvDetailListFragment shortTvDetailListFragment, ShortTvInfoEpisodeList shortTvInfoEpisodeList) {
        shortTvDetailListFragment.hideLoading();
        shortTvDetailListFragment.s1(shortTvInfoEpisodeList);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(ShortTvDetailListFragment shortTvDetailListFragment, Subject subject) {
        BiddingListManager biddingListManager;
        Subject subject2;
        String subjectId;
        shortTvDetailListFragment.hideLoading();
        if (shortTvDetailListFragment.f65509p == null && subject == null && !nh.m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, com.transsion.baseui.fragment.PageStatusFragment.TAG, "无subject，显示无网页面----", false, 4, (Object) null);
            shortTvDetailListFragment.showNotNetError();
        } else {
            shortTvDetailListFragment.f65509p = subject;
            if (!(subject == null || (subjectId = subject.getSubjectId()) == null)) {
                shortTvDetailListFragment.f65507n = subjectId;
            }
            String str = shortTvDetailListFragment.f65508o;
            if (!(str == null || str.length() == 0 || (subject2 = shortTvDetailListFragment.f65509p) == null)) {
                subject2.setOps(shortTvDetailListFragment.f65508o);
            }
            if (!(subject == null || subject.getNeedPaid() != 0 || (biddingListManager = shortTvDetailListFragment.L) == null)) {
                biddingListManager.C(true);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(ShortTvDetailListFragment shortTvDetailListFragment, Integer num) {
        e eVar;
        e eVar2;
        k kVar;
        Intrinsics.e(num);
        shortTvDetailListFragment.k1(num.intValue());
        g gVar = shortTvDetailListFragment.f65515v;
        ShortTVItem shortTVItem = null;
        if (gVar != null) {
            eVar = gVar.Q1(num.intValue(), shortTvDetailListFragment.B);
        } else {
            eVar = null;
        }
        boolean e11 = nh.m.f34545a.e();
        if (!l.b(eVar)) {
            int N0 = shortTvDetailListFragment.N0(num.intValue());
            g gVar2 = shortTvDetailListFragment.f65515v;
            if (gVar2 != null) {
                kVar = (k) gVar2.f0(N0 + 5);
            } else {
                kVar = null;
            }
            if (kVar instanceof e) {
                e eVar3 = (e) kVar;
                if (l.b(eVar3)) {
                    shortTvDetailListFragment.F0(eVar3.c());
                }
            }
        } else if (e11) {
            shortTvDetailListFragment.D0();
        } else {
            shortTvDetailListFragment.hideLoading();
            shortTvDetailListFragment.p1();
        }
        Integer num2 = (Integer) shortTvDetailListFragment.K0().g0().f();
        if (num2 != null) {
            int intValue = num2.intValue();
            g gVar3 = shortTvDetailListFragment.f65515v;
            if (gVar3 != null) {
                eVar2 = gVar3.Q1(intValue, shortTvDetailListFragment.B);
            } else {
                eVar2 = null;
            }
            if (eVar2 != null) {
                if (e11) {
                    zr.b bVar = zr.b.f77580a;
                    Subject subject = (Subject) shortTvDetailListFragment.K0().H0().f();
                    if (eVar != null) {
                        shortTVItem = eVar.d();
                    }
                    if (!bVar.c(subject, shortTVItem) && eVar2.b() != 0 && eVar != null && eVar.b() == 0) {
                        h.f65196a.h(R$string.short_tv_watching_online);
                    }
                }
                return Unit.f74408a;
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(ShortTvDetailListFragment shortTvDetailListFragment, Boolean bool) {
        Intrinsics.e(bool);
        shortTvDetailListFragment.B = bool.booleanValue();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit a1(ShortTvDetailListFragment shortTvDetailListFragment, ShortTVItem shortTVItem) {
        boolean z10;
        long j11;
        Map a11;
        shortTvDetailListFragment.K0().e1(true);
        ShortTvPagerChangeControl shortTvPagerChangeControl = shortTvDetailListFragment.f65514u;
        if (shortTvPagerChangeControl != null) {
            shortTvPagerChangeControl.m();
        }
        ao.e mediaSource = shortTVItem.toMediaSource();
        if (mediaSource != null) {
            lo.f fVar = shortTvDetailListFragment.f65516w;
            if (fVar == null || (a11 = fVar.a()) == null) {
                z10 = false;
            } else {
                z10 = a11.containsKey(mediaSource.e());
            }
            a.C0299a aVar = lg.a.f27369a;
            String str = shortTvDetailListFragment.C;
            int ep2 = shortTVItem.getEp();
            a.C0299a.r(aVar, str, new String[]{"----------addDataSource----updateShortTvInfoList  ep:" + ep2 + ",inPlayerList:" + z10}, false, 4, (Object) null);
            lo.f fVar2 = shortTvDetailListFragment.f65516w;
            if (fVar2 != null) {
                j11 = fVar2.getCurrentPosition();
            } else {
                j11 = 0;
            }
            long j12 = j11;
            if (!z10) {
                String str2 = shortTvDetailListFragment.C;
                int ep3 = shortTVItem.getEp();
                a.C0299a.r(aVar, str2, new String[]{"-------AudioTrack change----play  ep:" + ep3}, false, 4, (Object) null);
                lo.f fVar3 = shortTvDetailListFragment.f65516w;
                if (fVar3 != null) {
                    fVar3.addDataSource(mediaSource);
                }
                lo.f fVar4 = shortTvDetailListFragment.f65516w;
                if (fVar4 != null) {
                    fVar4.prepare();
                }
            }
            lo.f fVar5 = shortTvDetailListFragment.f65516w;
            if (fVar5 != null) {
                String e11 = mediaSource.e();
                Intrinsics.e(e11);
                fVar5.seekTo(e11, j12);
            }
        }
        View view = shortTvDetailListFragment.getView();
        if (view != null) {
            view.post(new d0(shortTvDetailListFragment));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void b1(ShortTvDetailListFragment shortTvDetailListFragment) {
        shortTvDetailListFragment.K0().e1(false);
    }

    /* access modifiers changed from: private */
    public static final Unit c1(ShortTvDetailListFragment shortTvDetailListFragment, DubsInfoData dubsInfoData) {
        Collection dubs;
        DubsInfo dubsInfo;
        int i11;
        Object obj;
        ShortTvPagerChangeControl shortTvPagerChangeControl = shortTvDetailListFragment.f65514u;
        if (shortTvPagerChangeControl != null) {
            shortTvPagerChangeControl.n();
        }
        if (dubsInfoData != null && (dubs = dubsInfoData.getDubs()) != null && !dubs.isEmpty() && shortTvDetailListFragment.K0().Y() == null) {
            String string = com.transsion.shorttv.utils.h.f65860a.d().getString("k_audio_subject_" + shortTvDetailListFragment.f65507n, (String) null);
            if (string != null && !Intrinsics.c(string, shortTvDetailListFragment.f65507n)) {
                List<DubsInfo> dubs2 = dubsInfoData.getDubs();
                if (dubs2 != null) {
                    Iterator it = dubs2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.c(((DubsInfo) obj).getSubjectId(), string)) {
                            break;
                        }
                    }
                    dubsInfo = (DubsInfo) obj;
                } else {
                    dubsInfo = null;
                }
                if (dubsInfo != null) {
                    a.C0299a.f(lg.a.f27369a, shortTvDetailListFragment.C, "restoring saved audio: " + dubsInfo.getLanName() + ", subjectId=" + string, false, 4, (Object) null);
                    shortTvDetailListFragment.K0().f1(string);
                    shortTvDetailListFragment.K0().X().q(Boolean.TRUE);
                    ShortTvViewModel K0 = shortTvDetailListFragment.K0();
                    Integer num = (Integer) shortTvDetailListFragment.K0().j0().f();
                    int i12 = 1;
                    if (num != null) {
                        i11 = num.intValue();
                    } else {
                        i11 = 1;
                    }
                    K0.v0(string, (Subject) null, i11, false);
                    ShortTvViewModel K02 = shortTvDetailListFragment.K0();
                    Integer num2 = (Integer) shortTvDetailListFragment.K0().j0().f();
                    if (num2 != null) {
                        i12 = num2.intValue();
                    }
                    K02.w0(string, i12);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(ShortTvDetailListFragment shortTvDetailListFragment, Unit unit) {
        View j11;
        k kVar;
        ShortTvPagerChangeControl shortTvPagerChangeControl = shortTvDetailListFragment.f65514u;
        if (shortTvPagerChangeControl == null || (j11 = shortTvPagerChangeControl.j()) == null) {
            return Unit.f74408a;
        }
        if (j11 instanceof ShortTvVideoItemView) {
            ShortTvPagerChangeControl shortTvPagerChangeControl2 = shortTvDetailListFragment.f65514u;
            if (shortTvPagerChangeControl2 == null) {
                return Unit.f74408a;
            }
            int k11 = shortTvPagerChangeControl2.k();
            g gVar = shortTvDetailListFragment.f65515v;
            e eVar = null;
            if (gVar != null) {
                kVar = (k) gVar.f0(k11);
            } else {
                kVar = null;
            }
            if (kVar instanceof e) {
                eVar = (e) kVar;
            }
            if (eVar == null) {
                return Unit.f74408a;
            }
            ShortTvPagerChangeControl shortTvPagerChangeControl3 = shortTvDetailListFragment.f65514u;
            if (shortTvPagerChangeControl3 != null) {
                shortTvPagerChangeControl3.t((ShortTvVideoItemView) j11, k11, eVar);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void f1(ShortTvDetailListFragment shortTvDetailListFragment, ActivityResult activityResult) {
        Function0 function0;
        if (activityResult.getResultCode() == -1 && (function0 = shortTvDetailListFragment.f65504k) != null) {
            function0.invoke();
        }
        shortTvDetailListFragment.f65504k = null;
    }

    private final View getEmptyView(Context context) {
        DefaultView defaultView = new DefaultView(context, DefaultView.ModelStyle.MODEL_STYLE_NIGHT);
        defaultView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        defaultView.setGravity(17);
        defaultView.setDefaultImageViewVisibility(0);
        defaultView.setDefaultImage(R$mipmap.short_tv_ic_no_content);
        String string = context.getString(R$string.short_tv_no_content);
        Intrinsics.g(string, "getString(...)");
        defaultView.setDescText(string);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_IMAGE_DESC_BTN);
        defaultView.setBtnVisibility(0);
        String string2 = context.getString(R$string.short_tv_Retry);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setBtnText(string2);
        defaultView.setBtnClickListener(new e0(this, defaultView));
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final View getNotNetErrorView(Context context) {
        String str;
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(context, true);
        yr.b.a(noNetworkBigView);
        Subject subject = (Subject) K0().H0().f();
        if (subject == null || (str = subject.getTitle()) == null) {
            str = "";
        }
        noNetworkBigView.showTitle(true, str);
        noNetworkBigView.retry(new b0(context, noNetworkBigView, this));
        noNetworkBigView.goToSetting(new c0(this));
        com.transsion.shorttv.base.widget.k.a(getPageName());
        return noNetworkBigView;
    }

    private final void initAd() {
        RecyclerView recyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        c0 c0Var = (c0) getMViewBinding();
        if (c0Var != null) {
            recyclerView = c0Var.f75730c;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        biddingListManager.A(v.a(this));
        biddingListManager.G("ShortTvListScene");
        biddingListManager.C(false);
        biddingListManager.z(new i0(this));
        this.L = biddingListManager;
    }

    private final void initAdapter() {
        g gVar = new g(new ArrayList(), this, false, this.f65507n, this.f65510q, this.f65511r);
        gVar.h0().C(new ShortTvLoadMoreView());
        gVar.h0().z(false);
        gVar.h0().y(false);
        gVar.h0().D(new y(this));
        this.f65515v = gVar;
    }

    private final void initView() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        initAdapter();
        U0();
        S0();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        this.f65513t = new PagerLayoutManager(requireActivity);
        ShortTvPagerChangeControl shortTvPagerChangeControl = new ShortTvPagerChangeControl(this, this.f65515v, this.f65516w, this.f65517x, this.f65513t);
        this.f65514u = shortTvPagerChangeControl;
        PagerLayoutManager pagerLayoutManager = this.f65513t;
        if (pagerLayoutManager != null) {
            pagerLayoutManager.X(shortTvPagerChangeControl);
        }
        c0 c0Var = (c0) getMViewBinding();
        if (!(c0Var == null || (recyclerView2 = c0Var.f75730c) == null)) {
            recyclerView2.setLayoutManager(this.f65513t);
        }
        c0 c0Var2 = (c0) getMViewBinding();
        if (!(c0Var2 == null || (recyclerView = c0Var2.f75730c) == null)) {
            recyclerView.setAdapter(this.f65515v);
        }
        com.transsion.shorttv.utils.e a11 = com.transsion.shorttv.utils.e.f65856c.a();
        FragmentActivity requireActivity2 = requireActivity();
        Intrinsics.g(requireActivity2, "requireActivity(...)");
        a11.e(requireActivity2);
    }

    private final void j1() {
        long j11;
        e Q1;
        Integer num = (Integer) K0().j0().f();
        if (num != null) {
            int intValue = num.intValue();
            ShortTvPagerChangeControl shortTvPagerChangeControl = this.f65514u;
            if (shortTvPagerChangeControl != null) {
                j11 = shortTvPagerChangeControl.l();
            } else {
                j11 = 0;
            }
            g gVar = this.f65515v;
            if (gVar != null && (Q1 = gVar.Q1(intValue, this.B)) != null) {
                K0().b1((Subject) K0().H0().f(), Q1.d(), j11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void l1(ShortTvDetailListFragment shortTvDetailListFragment, int i11) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        PagerLayoutManager pagerLayoutManager = shortTvDetailListFragment.f65513t;
        if (pagerLayoutManager != null) {
            View T = pagerLayoutManager.T();
            String str = shortTvDetailListFragment.C;
            Log.e(str, "post   itemView:" + T);
            if (T == null) {
                int childCount = pagerLayoutManager.getChildCount();
                int i12 = 0;
                while (i12 < childCount) {
                    View childAt = pagerLayoutManager.getChildAt(i12);
                    if (childAt == null || pagerLayoutManager.getPosition(childAt) != i11) {
                        i12++;
                    } else {
                        ShortTvPagerChangeControl shortTvPagerChangeControl = shortTvDetailListFragment.f65514u;
                        if (shortTvPagerChangeControl != null) {
                            shortTvPagerChangeControl.f(i11, true, childAt);
                        }
                        c0 c0Var = (c0) shortTvDetailListFragment.getMViewBinding();
                        if (!(c0Var == null || (recyclerView2 = c0Var.f75730c) == null)) {
                            recyclerView2.requestLayout();
                        }
                        Log.e(shortTvDetailListFragment.C, "post   itemView: 11111");
                        return;
                    }
                }
                return;
            }
            Log.e(shortTvDetailListFragment.C, "post   itemView: 22222");
            ShortTvPagerChangeControl shortTvPagerChangeControl2 = shortTvDetailListFragment.f65514u;
            if (shortTvPagerChangeControl2 != null) {
                shortTvPagerChangeControl2.f(i11, true, T);
            }
            c0 c0Var2 = (c0) shortTvDetailListFragment.getMViewBinding();
            if (c0Var2 != null && (recyclerView = c0Var2.f75730c) != null) {
                recyclerView.requestLayout();
            }
        }
    }

    private final void loadData() {
        K0().v0(this.f65507n, this.f65509p, this.f65518y, this.E);
    }

    /* access modifiers changed from: private */
    public final void o1() {
        js.j J0;
        qs.g z02;
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
            if (this.F) {
                lg.a.f27369a.c("video_float", "shottv 视频暂停，无需触发画中画", true);
            } else if (this.f65516w != null && this.f65517x != null && (J0 = J0()) != null && (z02 = K0().z0()) != null) {
                z02.g(activity, J0);
            }
        }
    }

    private final void q1(List list) {
        boolean z10;
        r6.f h02;
        g gVar;
        r6.f h03;
        r6.f h04;
        r6.f h05;
        r6.f h06;
        r6.f h07;
        ShortTvListActivity shortTvListActivity;
        boolean z11;
        ShortTVItem d11;
        ao.e mediaSource;
        boolean z12;
        boolean z13;
        lo.f fVar;
        Map a11;
        int i11;
        int i12;
        int i13;
        RecyclerView recyclerView;
        Integer num;
        int i14;
        g gVar2 = this.f65515v;
        if (gVar2 != null) {
            List<Object> data = gVar2.getData();
            ArrayList<k> arrayList = new ArrayList<>();
            Subject subject = (Subject) K0().H0().f();
            k kVar = (k) CollectionsKt.v0(data);
            if (kVar == null || !(kVar instanceof e) || !zr.b.f77580a.c(subject, ((e) kVar).d())) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    k kVar2 = (k) it.next();
                    arrayList.add(kVar2);
                    if ((kVar2 instanceof e) && zr.b.f77580a.c(subject, ((e) kVar2).d())) {
                        break;
                    }
                }
                if (gVar2.getData().isEmpty()) {
                    gVar2.q1(arrayList);
                    int G0 = G0(arrayList);
                    ShortTvPagerChangeControl shortTvPagerChangeControl = this.f65514u;
                    if (shortTvPagerChangeControl != null) {
                        num = Integer.valueOf(shortTvPagerChangeControl.k());
                    } else {
                        num = null;
                    }
                    Integer num2 = (Integer) K0().j0().f();
                    if (num2 == null || G0 != num2.intValue()) {
                        K0().d1(G0);
                    } else if (G0 >= 0) {
                        int S1 = gVar2.S1(G0, this.B);
                        if (num == null || num.intValue() != S1) {
                            Integer num3 = (Integer) K0().j0().f();
                            if (num3 != null) {
                                i14 = num3.intValue();
                            } else {
                                i14 = H0();
                            }
                            k1(i14);
                        }
                    }
                    C0();
                } else {
                    Integer num4 = (Integer) K0().j0().f();
                    if (num4 != null) {
                        i11 = num4.intValue();
                    } else {
                        i11 = H0();
                    }
                    ShortTvPagerChangeControl shortTvPagerChangeControl2 = this.f65514u;
                    if (shortTvPagerChangeControl2 != null) {
                        i12 = shortTvPagerChangeControl2.k();
                    } else {
                        i12 = 0;
                    }
                    Iterator it2 = arrayList.iterator();
                    int i15 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i15 = -1;
                            break;
                        }
                        k kVar3 = (k) it2.next();
                        if ((kVar3 instanceof e) && ((e) kVar3).c() == i11) {
                            break;
                        }
                        i15++;
                    }
                    a.C0299a.f(lg.a.f27369a, this.C, "currentPositionInAddList: " + i15 + ", currentPosition: " + i12 + ", currentEpisode: " + i11, false, 4, (Object) null);
                    if (i12 >= 0 && i15 >= 0) {
                        data.set(i12, arrayList.get(i15));
                    }
                    if (i12 < data.size() - 1) {
                        int i16 = i12 + 1;
                        List<Object> subList = data.subList(i16, data.size());
                        int size = subList.size();
                        data.removeAll(subList);
                        gVar2.notifyItemRangeRemoved(i16, size);
                        i13 = 1;
                    } else {
                        i13 = 0;
                    }
                    if (i15 >= 0 && i15 < arrayList.size() - 1) {
                        List subList2 = arrayList.subList(i15 + 1, arrayList.size());
                        int size2 = subList2.size();
                        int i17 = i12 + 1;
                        data.addAll(RangesKt.i(data.size(), i17), subList2);
                        gVar2.notifyItemRangeInserted(i17, size2);
                        i13++;
                    }
                    if (i12 > 0) {
                        data.removeAll(data.subList(0, i12));
                        gVar2.notifyItemRangeRemoved(0, i12);
                        i13++;
                    }
                    if (i15 > 0) {
                        List subList3 = arrayList.subList(0, i15);
                        if (subList3.size() > 0) {
                            data.addAll(0, subList3);
                            gVar2.notifyItemRangeInserted(0, subList3.size());
                            i13++;
                        }
                    }
                    if (i13 > 0) {
                        ShortTvPagerChangeControl shortTvPagerChangeControl3 = this.f65514u;
                        if (shortTvPagerChangeControl3 != null) {
                            shortTvPagerChangeControl3.s(i15);
                        }
                        c0 c0Var = (c0) getMViewBinding();
                        if (!(c0Var == null || (recyclerView = c0Var.f75730c) == null)) {
                            recyclerView.requestLayout();
                        }
                    }
                }
                ShortTvPagerChangeControl shortTvPagerChangeControl4 = this.f65514u;
                if (shortTvPagerChangeControl4 != null) {
                    shortTvPagerChangeControl4.o();
                }
                boolean z14 = false;
                for (k kVar4 : arrayList) {
                    if (!(!(kVar4 instanceof e) || (d11 = ((e) kVar4).d()) == null || (mediaSource = d11.toMediaSource()) == null)) {
                        lo.f fVar2 = this.f65516w;
                        if (fVar2 == null || (a11 = fVar2.a()) == null) {
                            z12 = false;
                        } else {
                            z12 = a11.containsKey(mediaSource.e());
                        }
                        a.C0299a.f(lg.a.f27369a, this.C, "addDataSource----updateData  ep:" + d11.getEp() + ",inPlayerList:" + z12, false, 4, (Object) null);
                        if ((this.f65503j || !z12) && (fVar = this.f65516w) != null) {
                            z13 = fVar.addDataSource(mediaSource);
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            z14 = true;
                        }
                    }
                }
                if (z14) {
                    lo.f fVar3 = this.f65516w;
                    if (fVar3 != null) {
                        fVar3.prepare();
                    }
                    FragmentActivity activity = getActivity();
                    if (activity instanceof ShortTvListActivity) {
                        shortTvListActivity = (ShortTvListActivity) activity;
                    } else {
                        shortTvListActivity = null;
                    }
                    if (shortTvListActivity == null || !shortTvListActivity.b0()) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        a.C0299a.f(lg.a.f27369a, this.C, "updateData prepare, but isActivityPaused is true, pause", false, 4, (Object) null);
                        lo.f fVar4 = this.f65516w;
                        if (fVar4 != null) {
                            fVar4.pause();
                        }
                    }
                }
                if (list.size() < O0()) {
                    g gVar3 = this.f65515v;
                    if (!(gVar3 == null || (h07 = gVar3.h0()) == null)) {
                        h07.v();
                    }
                    g gVar4 = this.f65515v;
                    if (gVar4 != null && (h06 = gVar4.h0()) != null) {
                        h06.z(true);
                        return;
                    }
                    return;
                }
                g gVar5 = this.f65515v;
                if (!(gVar5 == null || (h05 = gVar5.h0()) == null)) {
                    h05.z(false);
                }
                g gVar6 = this.f65515v;
                if (gVar6 == null || (h04 = gVar6.h0()) == null || !h04.r()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!(!z10 || (gVar = this.f65515v) == null || (h03 = gVar.h0()) == null)) {
                    h03.s();
                }
                g gVar7 = this.f65515v;
                if (gVar7 != null && (h02 = gVar7.h0()) != null) {
                    r6.f.u(h02, false, 1, (Object) null);
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r15v5, types: [androidx.fragment.app.FragmentActivity] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void s1(com.transsion.shorttv.bean.ShortTvInfoEpisodeList r15) {
        /*
            r14 = this;
            r0 = 0
            if (r15 == 0) goto L_0x0008
            java.util.List r15 = r15.getItems()
            goto L_0x0009
        L_0x0008:
            r15 = r0
        L_0x0009:
            r1 = r15
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x01e5
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0016
            goto L_0x01e5
        L_0x0016:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r14.K0()
            androidx.lifecycle.b0 r1 = r1.j0()
            java.lang.Object r1 = r1.f()
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = 0
            if (r1 == 0) goto L_0x002c
            int r1 = r1.intValue()
            goto L_0x002d
        L_0x002c:
            r1 = r2
        L_0x002d:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r3 = r14.K0()
            androidx.lifecycle.LiveData r3 = r3.F0()
            java.lang.Object r3 = r3.f()
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L_0x0041
            java.util.List r3 = kotlin.collections.CollectionsKt.l()
        L_0x0041:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r15 = r15.iterator()
            r4 = r2
        L_0x0048:
            boolean r5 = r15.hasNext()
            r6 = 1
            if (r5 == 0) goto L_0x0182
            java.lang.Object r5 = r15.next()
            com.transsion.shorttv.bean.ShortTVItem r5 = (com.transsion.shorttv.bean.ShortTVItem) r5
            int r7 = r5.getEp()
            int r7 = r14.N0(r7)
            java.lang.Object r8 = kotlin.collections.CollectionsKt.l0(r3, r7)
            js.k r8 = (js.k) r8
            boolean r9 = r8 instanceof js.e
            if (r9 == 0) goto L_0x0074
            r9 = r8
            js.e r9 = (js.e) r9
            int r9 = r9.c()
            int r10 = r5.getEp()
            if (r9 == r10) goto L_0x009d
        L_0x0074:
            r8 = r3
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L_0x007b:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0099
            java.lang.Object r9 = r8.next()
            r10 = r9
            js.k r10 = (js.k) r10
            boolean r11 = r10 instanceof js.e
            if (r11 == 0) goto L_0x007b
            js.e r10 = (js.e) r10
            int r10 = r10.c()
            int r11 = r5.getEp()
            if (r10 != r11) goto L_0x007b
            goto L_0x009a
        L_0x0099:
            r9 = r0
        L_0x009a:
            r8 = r9
            js.k r8 = (js.k) r8
        L_0x009d:
            if (r8 == 0) goto L_0x0132
            boolean r9 = r8 instanceof js.e
            if (r9 == 0) goto L_0x0132
            r9 = r8
            js.e r9 = (js.e) r9
            com.transsion.shorttv.bean.ShortTVItem r10 = r9.d()
            if (r10 != 0) goto L_0x00ae
            r10 = r6
            goto L_0x00af
        L_0x00ae:
            r10 = r2
        L_0x00af:
            int r11 = r9.c()
            if (r11 != r1) goto L_0x00d8
            com.transsion.shorttv.bean.ShortTVItem r11 = r9.d()
            if (r11 == 0) goto L_0x00c6
            com.transsion.shorttv.bean.Media r11 = r11.getVideo()
            if (r11 == 0) goto L_0x00c6
            com.transsion.shorttv.bean.Video r11 = r11.getVideoAddress()
            goto L_0x00c7
        L_0x00c6:
            r11 = r0
        L_0x00c7:
            if (r11 != 0) goto L_0x00d8
            com.transsion.shorttv.bean.Media r11 = r5.getVideo()
            if (r11 == 0) goto L_0x00d4
            com.transsion.shorttv.bean.Video r11 = r11.getVideoAddress()
            goto L_0x00d5
        L_0x00d4:
            r11 = r0
        L_0x00d5:
            if (r11 == 0) goto L_0x00d8
            r4 = r6
        L_0x00d8:
            com.transsion.shorttv.bean.ShortTVItem r6 = r9.d()
            if (r6 == 0) goto L_0x00e3
            java.lang.String r6 = r6.getId()
            goto L_0x00e4
        L_0x00e3:
            r6 = r0
        L_0x00e4:
            if (r6 == 0) goto L_0x00f0
            int r11 = r6.length()
            if (r11 != 0) goto L_0x00ed
            goto L_0x00f0
        L_0x00ed:
            r5.setId(r6)
        L_0x00f0:
            r9.h(r5)
            com.transsion.shorttv.ui.adapter.g r6 = r14.f65515v
            if (r6 == 0) goto L_0x00fc
            int r6 = r6.getItemCount()
            goto L_0x00fd
        L_0x00fc:
            r6 = r2
        L_0x00fd:
            if (r7 >= r6) goto L_0x0132
            com.transsion.shorttv.ui.adapter.g r6 = r14.f65515v
            if (r6 == 0) goto L_0x010e
            java.util.List r6 = r6.getData()
            if (r6 == 0) goto L_0x010e
            int r6 = r6.size()
            goto L_0x010f
        L_0x010e:
            r6 = r2
        L_0x010f:
            if (r7 >= r6) goto L_0x0132
            com.transsion.shorttv.ui.adapter.g r6 = r14.f65515v
            if (r6 == 0) goto L_0x0121
            java.util.List r6 = r6.getData()
            if (r6 == 0) goto L_0x0121
            java.lang.Object r6 = r6.set(r7, r8)
            js.k r6 = (js.k) r6
        L_0x0121:
            if (r10 == 0) goto L_0x0132
            com.transsion.shorttv.ui.adapter.g r6 = r14.f65515v
            if (r6 == 0) goto L_0x0132
            int r8 = r5.getEp()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.notifyItemChanged(r7, r8)
        L_0x0132:
            ao.e r6 = r5.toMediaSource()
            if (r6 == 0) goto L_0x0048
            lo.f r7 = r14.f65516w
            if (r7 == 0) goto L_0x014b
            java.util.Map r7 = r7.a()
            if (r7 == 0) goto L_0x014b
            java.lang.String r8 = r6.e()
            boolean r7 = r7.containsKey(r8)
            goto L_0x014c
        L_0x014b:
            r7 = r2
        L_0x014c:
            lg.a$a r8 = lg.a.f27369a
            java.lang.String r9 = r14.C
            int r5 = r5.getEp()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "addDataSource----updateShortTvInfoList  ep:"
            r10.append(r11)
            r10.append(r5)
            java.lang.String r5 = ",inPlayerList:"
            r10.append(r5)
            r10.append(r7)
            java.lang.String r10 = r10.toString()
            r12 = 4
            r13 = 0
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            boolean r5 = r14.f65503j
            if (r5 != 0) goto L_0x0179
            if (r7 != 0) goto L_0x0048
        L_0x0179:
            lo.f r5 = r14.f65516w
            if (r5 == 0) goto L_0x0048
            r5.addDataSource(r6)
            goto L_0x0048
        L_0x0182:
            lo.f r15 = r14.f65516w
            if (r15 == 0) goto L_0x0189
            r15.prepare()
        L_0x0189:
            androidx.fragment.app.FragmentActivity r15 = r14.getActivity()
            boolean r2 = r15 instanceof com.transsion.shorttv.ui.activity.ShortTvListActivity
            if (r2 == 0) goto L_0x0194
            r0 = r15
            com.transsion.shorttv.ui.activity.ShortTvListActivity r0 = (com.transsion.shorttv.ui.activity.ShortTvListActivity) r0
        L_0x0194:
            if (r0 == 0) goto L_0x01af
            boolean r15 = r0.b0()
            if (r15 != r6) goto L_0x01af
            lg.a$a r7 = lg.a.f27369a
            java.lang.String r8 = r14.C
            r11 = 4
            r12 = 0
            java.lang.String r9 = "updateShortTvInfoList prepare, but isActivityPaused is true, pause"
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            lo.f r15 = r14.f65516w
            if (r15 == 0) goto L_0x01af
            r15.pause()
        L_0x01af:
            if (r4 == 0) goto L_0x01e5
            com.transsion.shorttv.ui.adapter.g r15 = r14.f65515v
            if (r15 == 0) goto L_0x01e5
            boolean r0 = r14.B
            js.e r15 = r15.Q1(r1, r0)
            if (r15 != 0) goto L_0x01be
            goto L_0x01e5
        L_0x01be:
            boolean r0 = js.l.b(r15)
            if (r0 == 0) goto L_0x01c8
            r14.D0()
            return
        L_0x01c8:
            com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl r0 = r14.f65514u
            if (r0 == 0) goto L_0x01e5
            android.view.View r0 = r0.j()
            if (r0 != 0) goto L_0x01d3
            goto L_0x01e5
        L_0x01d3:
            boolean r2 = r0 instanceof com.transsion.shorttv.ui.widget.ShortTvVideoItemView
            if (r2 == 0) goto L_0x01e5
            com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl r2 = r14.f65514u
            if (r2 == 0) goto L_0x01e5
            com.transsion.shorttv.ui.widget.ShortTvVideoItemView r0 = (com.transsion.shorttv.ui.widget.ShortTvVideoItemView) r0
            int r1 = r14.N0(r1)
            r2.t(r0, r1, r15)
        L_0x01e5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment.s1(com.transsion.shorttv.bean.ShortTvInfoEpisodeList):void");
    }

    private final void scrollToPosition(int i11) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.f65503j = true;
        c0 c0Var = (c0) getMViewBinding();
        if (!(c0Var == null || (recyclerView2 = c0Var.f75730c) == null)) {
            recyclerView2.scrollToPosition(i11);
        }
        c0 c0Var2 = (c0) getMViewBinding();
        if (c0Var2 != null && (recyclerView = c0Var2.f75730c) != null) {
            recyclerView.post(new f0(this, i11));
        }
    }

    private final void showEmpty() {
        g gVar;
        List<Object> data;
        hideLoading();
        g gVar2 = this.f65515v;
        if (gVar2 == null || (data = gVar2.getData()) == null || !(!data.isEmpty())) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View emptyView = getEmptyView(requireContext);
            if (emptyView != null && (gVar = this.f65515v) != null) {
                gVar.Y0(emptyView);
            }
        }
    }

    private final void showNotNetError() {
        g gVar;
        List<Object> data;
        hideLoading();
        g gVar2 = this.f65515v;
        if (gVar2 == null || (data = gVar2.getData()) == null || !(!data.isEmpty())) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View notNetErrorView = getNotNetErrorView(requireContext);
            if (notNetErrorView != null && (gVar = this.f65515v) != null) {
                gVar.Y0(notNetErrorView);
            }
        }
    }

    /* renamed from: P0 */
    public c0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        c0 c11 = c0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final void e1(i iVar, Function0 function0) {
        Intrinsics.h(iVar, "loginProvider");
        Intrinsics.h(function0, "onSuccess");
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        Intent b11 = iVar.b(requireContext);
        if (b11 != null) {
            this.f65504k = function0;
            this.f65505l.a(b11);
        }
    }

    public final void g1() {
        lo.f fVar = this.f65516w;
        if (fVar != null) {
            fVar.pause();
        }
    }

    public final String getPageName() {
        return "minitv_play";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final void h1() {
        lo.f fVar;
        if (!this.F && !isHidden() && (fVar = this.f65516w) != null) {
            fVar.play();
        }
    }

    public final void hideLoading() {
        ProgressBar progressBar;
        c0 c0Var = (c0) getMViewBinding();
        if (!(c0Var == null || (progressBar = c0Var.f75729b) == null)) {
            yr.b.b(progressBar);
        }
        b bVar = this.H;
        bVar.removeMessages(bVar.b());
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i1() {
        /*
            r7 = this;
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.K0()
            qs.g r0 = r0.z0()
            r1 = 0
            if (r0 == 0) goto L_0x0012
            lo.f r2 = r7.f65516w
            boolean r0 = r0.f(r2)
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            if (r0 == 0) goto L_0x0032
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.K0()
            qs.g r0 = r0.z0()
            if (r0 == 0) goto L_0x0025
            lo.f r1 = r7.f65516w
            boolean r1 = r0.e(r1)
        L_0x0025:
            if (r1 == 0) goto L_0x0032
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r7.C
            java.lang.String r2 = " 播放器在缓存中，这里不能release"
            r3 = 1
            r0.c(r1, r2, r3)
            goto L_0x0040
        L_0x0032:
            lo.f r0 = r7.f65516w
            if (r0 == 0) goto L_0x0039
            r0.stop()
        L_0x0039:
            lo.f r0 = r7.f65516w
            if (r0 == 0) goto L_0x0040
            r0.release()
        L_0x0040:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = r7.C
            r5 = 4
            r6 = 0
            java.lang.String r3 = "onDestroy  removePlayerListener"
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            lo.f r0 = r7.f65516w
            if (r0 == 0) goto L_0x0053
            r0.removePlayerListener(r7)
        L_0x0053:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r7.K0()
            qs.d r0 = r0.s0()
            if (r0 == 0) goto L_0x0060
            r0.c()
        L_0x0060:
            com.transsion.shorttv.base.util.DeviceKeyMonitor r0 = r7.G
            if (r0 == 0) goto L_0x0067
            r0.b()
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment.i1():void");
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initViewData() {
        initView();
        startLoading();
        loadData();
        initAd();
    }

    public void initViewModel() {
        K0().F0().j(this, new d(new j0(this)));
        K0().t0().j(this, new d(new k0(this)));
        K0().H0().j(this, new d(new l0(this)));
        K0().j0().j(this, new d(new m0(this)));
        K0().J0().j(this, new d(new n0(this)));
        K0().V().j(this, new d(new o0(this)));
        K0().Z().j(this, new d(new z(this)));
        K0().m0().j(this, new d(new a0(this)));
        K0().n0(this.f65507n);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public final void k1(int i11) {
        int i12;
        List<Object> data;
        List<Object> data2;
        if (i11 < 0) {
            i12 = 1;
        } else {
            i12 = i11;
        }
        ShortTvPagerChangeControl shortTvPagerChangeControl = this.f65514u;
        if (shortTvPagerChangeControl != null) {
            int k11 = shortTvPagerChangeControl.k();
            g gVar = this.f65515v;
            if (gVar != null && (data = gVar.getData()) != null && k11 < data.size()) {
                k kVar = (k) data.get(k11);
                Integer num = null;
                if (!(kVar instanceof e) || ((e) kVar).c() != i12) {
                    g gVar2 = this.f65515v;
                    int i13 = -1;
                    if (gVar2 != null && (data2 = gVar2.getData()) != null) {
                        Iterator<Object> it = data2.iterator();
                        int i14 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            k kVar2 = (k) it.next();
                            if ((kVar2 instanceof e) && ((e) kVar2).c() == i11) {
                                i13 = i14;
                                break;
                            }
                            i14++;
                        }
                    }
                    if (i13 < 0) {
                        a.C0299a aVar = lg.a.f27369a;
                        String str = this.C;
                        ShortTvPagerChangeControl shortTvPagerChangeControl2 = this.f65514u;
                        if (shortTvPagerChangeControl2 != null) {
                            num = Integer.valueOf(shortTvPagerChangeControl2.k());
                        }
                        a.C0299a.f(aVar, str, "scrollToEpisode current:" + num + " == " + i12 + " indexOfEp:" + i13 + " return", false, 4, (Object) null);
                    } else if (i13 != k11) {
                        ShortTvPagerChangeControl shortTvPagerChangeControl3 = this.f65514u;
                        if (shortTvPagerChangeControl3 != null) {
                            shortTvPagerChangeControl3.r(true);
                        }
                        scrollToPosition(i13);
                    }
                } else {
                    a.C0299a aVar2 = lg.a.f27369a;
                    String str2 = this.C;
                    ShortTvPagerChangeControl shortTvPagerChangeControl4 = this.f65514u;
                    if (shortTvPagerChangeControl4 != null) {
                        num = Integer.valueOf(shortTvPagerChangeControl4.k());
                    }
                    a.C0299a.f(aVar2, str2, "scrollToEpisode current:" + num + " == " + i12, false, 4, (Object) null);
                }
            }
        }
    }

    public void logPause() {
        super.logPause();
        if (this.I != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.I;
            qs.f y02 = K0().y0();
            if (y02 != null) {
                y02.a(getPageName(), Long.valueOf(elapsedRealtime), getContext());
            }
        }
    }

    public void logResume() {
        super.logResume();
        this.I = SystemClock.elapsedRealtime();
    }

    public final void m1(boolean z10) {
        this.F = z10;
    }

    public final void n1() {
        String str;
        if (this.f65502i == null) {
            ShortTvEpisodeListDialog shortTvEpisodeListDialog = new ShortTvEpisodeListDialog();
            shortTvEpisodeListDialog.setArguments(androidx.core.os.d.b(new Pair("hasTrailer", Boolean.valueOf(this.B))));
            this.f65502i = shortTvEpisodeListDialog;
        }
        ShortTvEpisodeListDialog shortTvEpisodeListDialog2 = this.f65502i;
        if (shortTvEpisodeListDialog2 != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            shortTvEpisodeListDialog2.show(childFragmentManager, "immComment");
        }
        ss.b bVar = ss.b.f77083a;
        Subject subject = this.f65509p;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        ss.b.b(bVar, str, this.f65508o, "dialog_minitv_ep", (String) null, 8, (Object) null);
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(ao.e eVar) {
        f.a.e(this, eVar);
        Integer num = (Integer) K0().j0().f();
        if (num != null) {
            K0().Z0(num.intValue());
        }
        B0();
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        lo.f fVar;
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        super.onConnected(network, networkCapabilities);
        Log.e(this.C, "onConnected");
        loadData();
        D0();
        ShortTvPagerChangeControl shortTvPagerChangeControl = this.f65514u;
        if (shortTvPagerChangeControl != null) {
            shortTvPagerChangeControl.p();
        }
        if (this.J != null && (fVar = this.f65516w) != null) {
            fVar.prepare();
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        int i11;
        long j11;
        String str2;
        boolean z10;
        boolean z11;
        Serializable serializable;
        Trailer trailer;
        hj.b logViewConfig;
        HashMap g11;
        HashMap g12;
        String subjectId;
        super.onCreate(bundle);
        hj.i iVar = hj.i.f61672a;
        this.D = iVar.i();
        Bundle arguments = getArguments();
        String str3 = "";
        if (arguments == null || (str = arguments.getString("id")) == null) {
            str = str3;
        }
        this.f65507n = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i11 = arguments2.getInt("ep", this.f65518y);
        } else {
            i11 = this.f65518y;
        }
        this.f65518y = i11;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            j11 = arguments3.getLong("ms", this.f65519z);
        } else {
            j11 = this.f65519z;
        }
        this.f65519z = j11;
        Bundle arguments4 = getArguments();
        Trailer trailer2 = null;
        if (arguments4 != null) {
            str2 = arguments4.getString("ops");
        } else {
            str2 = null;
        }
        this.f65508o = str2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            z10 = arguments5.getBoolean("historyFist", this.E);
        } else {
            z10 = this.E;
        }
        this.E = z10;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            z11 = arguments6.getBoolean("download");
        } else {
            z11 = false;
        }
        this.A = z11;
        this.f65511r = Intrinsics.c(iVar.i(), "Trending");
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            serializable = arguments7.getSerializable("item_object");
        } else {
            serializable = null;
        }
        this.f65509p = (Subject) serializable;
        if (this.f65507n.length() == 0) {
            Subject subject = this.f65509p;
            if (!(subject == null || (subjectId = subject.getSubjectId()) == null)) {
                str3 = subjectId;
            }
            this.f65507n = str3;
        }
        Subject subject2 = this.f65509p;
        if (subject2 != null) {
            trailer = subject2.getTrailer();
        } else {
            trailer = null;
        }
        if (trailer == null || !lr.c.f75639a.b().b()) {
            a.C0299a.f(lg.a.f27369a, this.C, "No trailer", false, 4, (Object) null);
            this.B = false;
        } else {
            this.B = true;
            a.C0299a aVar = lg.a.f27369a;
            String str4 = this.C;
            Subject subject3 = this.f65509p;
            if (subject3 != null) {
                trailer2 = subject3.getTrailer();
            }
            a.C0299a.f(aVar, str4, "Has trailer " + trailer2, false, 4, (Object) null);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g12 = logViewConfig2.g()) == null)) {
            String str5 = (String) g12.put("subject_id", this.f65507n);
        }
        String str6 = this.f65508o;
        if (!(str6 == null || str6.length() == 0 || (logViewConfig = getLogViewConfig()) == null || (g11 = logViewConfig.g()) == null)) {
            String str7 = (String) g11.put("ops", this.f65508o);
        }
        qs.d s02 = K0().s0();
        if (s02 != null) {
            s02.f(this.K);
        }
        Context context = getContext();
        if (context != null) {
            this.G = new DeviceKeyMonitor(context, new c(this));
        }
    }

    public void onDestroy() {
        DeviceKeyMonitor deviceKeyMonitor = this.G;
        if (deviceKeyMonitor != null) {
            deviceKeyMonitor.b();
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        ORPlayerView oRPlayerView = this.f65517x;
        if (oRPlayerView != null) {
            oRPlayerView.removeAllViews();
        }
        this.f65517x = null;
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onHiddenChanged(boolean z10) {
        ShortTvListActivity shortTvListActivity;
        super.onHiddenChanged(z10);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            lo.f fVar = this.f65516w;
            if (fVar != null) {
                fVar.pause();
            }
            logPause();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof ShortTvListActivity) {
            shortTvListActivity = (ShortTvListActivity) activity;
        } else {
            shortTvListActivity = null;
        }
        if (shortTvListActivity == null || !shortTvListActivity.b0()) {
            lo.f fVar2 = this.f65516w;
            if (fVar2 != null) {
                fVar2.play();
            }
            logResume();
            return;
        }
        a.C0299a.f(lg.a.f27369a, this.C, "onHiddenChanged play return, isActivityPaused is true", false, 4, (Object) null);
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
        k kVar;
        List list;
        View j11;
        String str2;
        List<Object> data;
        List<Object> data2;
        E0();
        boolean z10 = false;
        if (K0().N0()) {
            K0().e1(false);
            a.C0299a.f(lg.a.f27369a, this.C, "onMediaItemTransition skipped: audio track switching", false, 4, (Object) null);
            return;
        }
        this.f65503j = true;
        Integer num = (Integer) K0().j0().f();
        if (num != null) {
            int intValue = num.intValue();
            K0().Z0(intValue);
            g gVar = this.f65515v;
            if (gVar != null) {
                int S1 = gVar.S1(intValue, this.B);
                g gVar2 = this.f65515v;
                if (gVar2 != null && (kVar = (k) gVar2.f0(S1)) != null && S1 != -1) {
                    g gVar3 = this.f65515v;
                    if (gVar3 == null || (list = gVar3.getData()) == null) {
                        list = new ArrayList();
                    }
                    int i11 = S1 + 1;
                    k kVar2 = (k) CollectionsKt.l0(list, i11);
                    if (kVar2 != null) {
                        if (kVar2 instanceof js.c) {
                            lo.f fVar = this.f65516w;
                            if (fVar != null) {
                                fVar.pause();
                            }
                            scrollToPosition(i11);
                        } else if (kVar2 instanceof e) {
                            a.C0299a aVar = lg.a.f27369a;
                            String str3 = this.C;
                            a.C0299a.f(aVar, str3, "onMediaItemTransition uuid:" + str + " nextItem:" + kVar2, false, 4, (Object) null);
                            e eVar = (e) kVar2;
                            if (l.b(eVar)) {
                                lo.f fVar2 = this.f65516w;
                                if (fVar2 != null) {
                                    fVar2.pause();
                                }
                                B0();
                                return;
                            }
                            g gVar4 = this.f65515v;
                            if (gVar4 != null) {
                                gVar4.G0(i11);
                            }
                            g gVar5 = this.f65515v;
                            if (!(gVar5 == null || (data2 = gVar5.getData()) == null)) {
                                k kVar3 = (k) data2.set(S1, kVar2);
                            }
                            g gVar6 = this.f65515v;
                            if (!(gVar6 == null || (data = gVar6.getData()) == null)) {
                                data.add(S1, kVar);
                            }
                            g gVar7 = this.f65515v;
                            if (gVar7 != null) {
                                gVar7.notifyItemInserted(S1);
                            }
                            ShortTvPagerChangeControl shortTvPagerChangeControl = this.f65514u;
                            if (shortTvPagerChangeControl != null && (j11 = shortTvPagerChangeControl.j()) != null) {
                                if (j11 instanceof com.transsion.shorttv.ui.widget.d) {
                                    f fVar3 = (f) j11;
                                    ShortTVItem d11 = eVar.d();
                                    if (d11 == null || (str2 = d11.getId()) == null) {
                                        str2 = "";
                                    }
                                    fVar3.onMediaItemTransition(str2);
                                    ((com.transsion.shorttv.ui.widget.d) j11).setData(eVar, this, Integer.valueOf(i11), false, (String) null, (String) null, false, this.f65511r);
                                    int c11 = eVar.c();
                                    Integer num2 = (Integer) K0().j0().f();
                                    if (num2 == null || c11 != num2.intValue()) {
                                        K0().j0().q(Integer.valueOf(eVar.c()));
                                    }
                                    ShortTvPagerChangeControl shortTvPagerChangeControl2 = this.f65514u;
                                    if (shortTvPagerChangeControl2 != null) {
                                        shortTvPagerChangeControl2.f(i11, false, j11);
                                    }
                                    lo.f fVar4 = this.f65516w;
                                    if (fVar4 != null) {
                                        z10 = fVar4.isPlaying();
                                    }
                                    String str4 = this.C;
                                    f fVar5 = fVar3;
                                    a.C0299a.f(aVar, str4, "onMediaItemTransition  isPlaying:" + z10, false, 4, (Object) null);
                                    if (z10) {
                                        fVar5.onRenderFirstFrame();
                                    }
                                }
                                K0().d1(eVar.c());
                            }
                        }
                    }
                }
            }
        }
    }

    public void onPause() {
        super.onPause();
        j1();
    }

    public void onPictureInPictureModeChanged(boolean z10) {
        qs.g z02;
        super.onPictureInPictureModeChanged(z10);
        js.j J0 = J0();
        if (J0 != null && (z02 = K0().z0()) != null) {
            z02.h(z10, getActivity(), J0);
        }
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        this.J = playError;
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(ao.e eVar) {
        f.a.w(this, eVar);
        this.J = null;
    }

    public void onProgress(long j11, ao.e eVar) {
        f.a.y(this, j11, eVar);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onResume() {
        ShortTvListActivity shortTvListActivity;
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity instanceof ShortTvListActivity) {
            shortTvListActivity = (ShortTvListActivity) activity;
        } else {
            shortTvListActivity = null;
        }
        if (shortTvListActivity != null && shortTvListActivity.b0()) {
            a.C0299a.f(lg.a.f27369a, this.C, "onResume isActivityPaused is true, pause player", false, 4, (Object) null);
            lo.f fVar = this.f65516w;
            if (fVar != null) {
                fVar.pause();
            }
        }
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onStop() {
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
        r1(false);
        hideLoading();
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(ao.e eVar) {
        f.a.I(this, eVar);
        r1(true);
    }

    public final void p1() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f65506m > ToastStrategy.LONG_DURATION_TIMEOUT) {
            this.f65506m = currentTimeMillis;
            h.f65196a.h(R$string.short_tv_no_network_toast);
        }
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [kotlin.Unit] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void r1(boolean r6) {
        /*
            r5 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0029 }
            androidx.fragment.app.FragmentActivity r0 = r5.getActivity()     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x003d
            boolean r1 = r0.isDestroyed()     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x003d
            boolean r1 = r0.isFinishing()     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x0015
            goto L_0x003d
        L_0x0015:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r5.K0()     // Catch:{ all -> 0x0029 }
            qs.g r1 = r1.z0()     // Catch:{ all -> 0x0029 }
            r2 = 0
            if (r1 == 0) goto L_0x0039
            com.transsion.player.ui.ORPlayerView r3 = r5.f65517x     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x002b
            android.view.ViewParent r3 = r3.getParent()     // Catch:{ all -> 0x0029 }
            goto L_0x002c
        L_0x0029:
            r6 = move-exception
            goto L_0x003e
        L_0x002b:
            r3 = r2
        L_0x002c:
            boolean r4 = r3 instanceof android.view.ViewGroup     // Catch:{ all -> 0x0029 }
            if (r4 == 0) goto L_0x0033
            r2 = r3
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ all -> 0x0029 }
        L_0x0033:
            r3 = 1
            r1.a(r0, r3, r6, r2)     // Catch:{ all -> 0x0029 }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
        L_0x0039:
            kotlin.Result.m1constructorimpl(r2)     // Catch:{ all -> 0x0029 }
            goto L_0x0047
        L_0x003d:
            return
        L_0x003e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            kotlin.Result.m1constructorimpl(r6)
        L_0x0047:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment.r1(boolean):void");
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public final void startLoading() {
        b bVar = this.H;
        if (!bVar.hasMessages(bVar.b())) {
            b bVar2 = this.H;
            bVar2.sendEmptyMessageDelayed(bVar2.b(), this.H.a());
        }
    }

    public void initListener() {
    }

    public void retryLoadData() {
    }
}
