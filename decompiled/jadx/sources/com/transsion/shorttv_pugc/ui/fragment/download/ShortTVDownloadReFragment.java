package com.transsion.shorttv_pugc.ui.fragment.download;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.blankj.utilcode.util.y;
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
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.base.widget.DefaultView;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.DownloadItem;
import com.transsion.shorttv_pugc.bean.DownloadListBean;
import com.transsion.shorttv_pugc.bean.ShortTVFavInfo;
import com.transsion.shorttv_pugc.bean.ShortTVItem;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.bean.SubjectDl;
import com.transsion.shorttv_pugc.bean.Trailer;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvDownloadEpListAdapter;
import com.transsion.shorttv_pugc.ui.adapter.q;
import com.transsion.shorttv_pugc.ui.widget.ShortTvDownloadInfoExtendView;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import et.b;
import java.io.Serializable;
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
import kotlin.TuplesKt;
import kotlin.Unit;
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
import nh.m;
import st.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000fH\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u00020$H\u0002¢\u0006\u0004\b7\u0010'J\u0019\u0010:\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b<\u00105J/\u0010B\u001a\u00020\u00052\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=2\u0006\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020$H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0005H\u0002¢\u0006\u0004\bD\u0010\u0004J\u000f\u0010E\u001a\u00020\u0005H\u0002¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0002¢\u0006\u0004\bG\u0010\u0004J\u000f\u0010H\u001a\u00020\u001eH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u001eH\u0002¢\u0006\u0004\bJ\u0010IJ)\u0010O\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020\u000f2\b\b\u0002\u0010N\u001a\u00020\u0012H\u0002¢\u0006\u0004\bO\u0010PJ\u0011\u0010Q\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bQ\u0010IJ\u000f\u0010R\u001a\u00020\u0005H\u0002¢\u0006\u0004\bR\u0010\u0004J\u0017\u0010T\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u0012H\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u0012H\u0002¢\u0006\u0004\bV\u0010UJ\u000f\u0010W\u001a\u00020\u0012H\u0002¢\u0006\u0004\bW\u0010\u0014J\u0017\u0010Y\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u0012H\u0002¢\u0006\u0004\bY\u0010UJ\u0017\u0010Z\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u0012H\u0002¢\u0006\u0004\bZ\u0010UJ\u0017\u0010[\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b[\u0010.R\u0014\u0010^\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010]R\u001b\u0010f\u001a\u00020a8BX\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0016\u0010i\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010]R\u0016\u0010q\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010]R \u0010u\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020>0r8\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010tR \u0010w\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020>0r8\u0002X\u0004¢\u0006\u0006\n\u0004\bv\u0010tR\u0016\u0010y\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010]R\u0016\u0010{\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010]R\u0016\u0010}\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010]R\u0017\u0010\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R\u0018\u0010\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u0018\u0010\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010hR\u0018\u0010\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010hR\u0018\u0010\u0001\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010]R\u0018\u0010\u0001\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u0017\u0010\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010hR\"\u0010\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/fragment/download/ShortTVDownloadReFragment;", "Lcom/transsion/shorttv_pugc/ui/fragment/download/ShortTvDownloadReBaseFragment;", "Lms/d;", "<init>", "()V", "", "initViewData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "S0", "(Landroid/view/LayoutInflater;)Lms/d;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewModel", "initListener", "retryLoadData", "onStart", "onDestroy", "t1", "initHistory", "initView", "Landroid/view/View;", "view", "n1", "(Landroid/view/View;)V", "l1", "q1", "", "position", "m1", "(I)V", "K0", "loadData", "C1", "", "totalSize", "p1", "(J)V", "type", "r1", "(Ljava/lang/String;)V", "Lcom/transsion/shorttv_pugc/bean/DownloadListBean;", "listBean", "D1", "(Lcom/transsion/shorttv_pugc/bean/DownloadListBean;)V", "totalEpisode", "I0", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "k1", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "J0", "", "Lcom/transsion/shorttv_pugc/bean/DownloadItem;", "list", "start", "end", "E1", "(Ljava/util/List;II)V", "showNotNetError", "B1", "showLoading", "A1", "Q0", "()Landroid/view/View;", "P0", "Landroid/content/Context;", "context", "desText", "showRightBtn", "M0", "(Landroid/content/Context;Ljava/lang/String;Z)Landroid/view/View;", "L0", "o1", "selectAll", "u1", "(Z)V", "w1", "i1", "isSelected", "y1", "x1", "j1", "m", "I", "padding", "n", "itemHeight", "Lcom/transsion/shorttv_pugc/utils/b;", "o", "Lkotlin/Lazy;", "R0", "()Lcom/transsion/shorttv_pugc/utils/b;", "shortTVReporter", "p", "Z", "isContentDataRequested", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTvDownloadEpListAdapter;", "q", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTvDownloadEpListAdapter;", "shortTVEpAdapter", "r", "curUnlockAllCount", "s", "perUnlockCount", "", "t", "Ljava/util/Map;", "unlockDownloadLst", "u", "inDownloadStatusMap", "v", "startPosition", "w", "endPosition", "x", "curDownloadTabPosition", "y", "Ljava/lang/String;", "pageFrom", "z", "lastPageFrom", "Lcom/transsion/shorttv_pugc/bean/Subject;", "A", "Lcom/transsion/shorttv_pugc/bean/Subject;", "subject", "B", "subjectId", "C", "ops", "D", "moduleName", "E", "scroll2Download", "F", "isSelectAll", "G", "unableSize", "H", "formatSize", "isRequestingData", "Lkotlin/Function0;", "J", "Lkotlin/jvm/functions/Function0;", "selectAllCallback", "K", "Lcom/transsion/shorttv_pugc/bean/DownloadListBean;", "L", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class ShortTVDownloadReFragment extends ShortTvDownloadReBaseFragment<ms.d> {
    public static final a L = new a((DefaultConstructorMarker) null);
    private Subject A;
    /* access modifiers changed from: private */
    public String B;
    private String C;
    private String D;
    private boolean E;
    private boolean F;
    private int G;
    private String H = "";
    private boolean I;
    private Function0 J;
    private DownloadListBean K;

    /* renamed from: m  reason: collision with root package name */
    private final int f66417m = a0.a(12.0f);

    /* renamed from: n  reason: collision with root package name */
    private final int f66418n = ((y.e() - a0.a(24.0f)) / 5);

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f66419o = LazyKt.b(new a());

    /* renamed from: p  reason: collision with root package name */
    private boolean f66420p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public ShortTvDownloadEpListAdapter f66421q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public int f66422r;

    /* renamed from: s  reason: collision with root package name */
    private int f66423s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final Map f66424t = new LinkedHashMap();

    /* renamed from: u  reason: collision with root package name */
    private final Map f66425u = new LinkedHashMap();

    /* renamed from: v  reason: collision with root package name */
    private int f66426v = 1;

    /* renamed from: w  reason: collision with root package name */
    private int f66427w = 1;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public int f66428x;

    /* renamed from: y  reason: collision with root package name */
    private String f66429y = "";

    /* renamed from: z  reason: collision with root package name */
    private String f66430z = "";

    /* compiled from: source */
    public static final class a {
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
    public static final class c extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDownloadReFragment f66432a;

        c(ShortTVDownloadReFragment shortTVDownloadReFragment) {
            this.f66432a = shortTVDownloadReFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            GridLayoutManager gridLayoutManager;
            int i13;
            ms.d dVar;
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
            if (i14 != this.f66432a.f66428x && (dVar = (ms.d) this.f66432a.getMViewBinding()) != null && (tabLayout = dVar.f75750t) != null && (tabAt = tabLayout.getTabAt(i14)) != null) {
                tabAt.select();
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66433a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66433a = function1;
        }

        public final Function a() {
            return this.f66433a;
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
            this.f66433a.invoke(obj);
        }
    }

    private final void A1() {
        FrameLayout frameLayout;
        ms.d dVar = (ms.d) getMViewBinding();
        if (dVar != null && (frameLayout = dVar.f75738h) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(8);
        }
    }

    private final void B1() {
        FrameLayout frameLayout;
        ms.d dVar = (ms.d) getMViewBinding();
        if (dVar != null && (frameLayout = dVar.f75738h) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(P0());
        }
    }

    private final void C1() {
        int i11;
        String str;
        b0 e11;
        b0 n11;
        b0 h11;
        List data;
        if (!m.f34545a.e()) {
            kt.b.f75609a.d(R$string.short_tv_no_network_toast);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "showWatchAd", false, 4, (Object) null);
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f66421q;
        if (shortTvDownloadEpListAdapter == null || (data = shortTvDownloadEpListAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        int i12 = i11 - this.f66422r;
        int i13 = this.f66423s;
        if (i12 <= i13) {
            str = Utils.a().getString(R$string.download_short_tv_watch_ad_all);
        } else {
            str = String.valueOf(i13);
        }
        Intrinsics.e(str);
        ShortTvDownloadViewModel h02 = h0();
        if (!(h02 == null || (h11 = h02.h()) == null)) {
            h11.q(str);
        }
        ShortTvDownloadViewModel h03 = h0();
        if (!(h03 == null || (n11 = h03.n()) == null)) {
            n11.q(this.B);
        }
        ShortTvDownloadViewModel h04 = h0();
        if (!(h04 == null || (e11 = h04.e()) == null)) {
            e11.q("download_short_tv_ad");
        }
        com.transsion.shorttv_pugc.utils.b.d(R0(), this.B, "dialog_minitv_download_unlock", (String) null, 4, (Object) null);
    }

    private final void D1(DownloadListBean downloadListBean) {
        int i11;
        ShortTVFavInfo shortTVFavInfo;
        int i12;
        int i13;
        List data;
        String str;
        boolean z10;
        String subjectId;
        ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView;
        BLImageView bLImageView;
        boolean z11;
        AppCompatTextView appCompatTextView;
        ShapeableImageView shapeableImageView;
        String str2;
        String str3;
        String thumbnail;
        String url;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        Subject subject;
        String str4;
        boolean z12;
        String str5;
        int i14;
        this.K = downloadListBean;
        if (!this.f66420p) {
            Integer totalEpisode = downloadListBean.getTotalEpisode();
            if (totalEpisode == null || totalEpisode.intValue() != 0) {
                int i15 = this.f66422r;
                Integer totalEpisode2 = downloadListBean.getTotalEpisode();
                if (totalEpisode2 != null) {
                    i11 = totalEpisode2.intValue();
                } else {
                    i11 = 1;
                }
                if (i15 > i11) {
                    Integer totalEpisode3 = downloadListBean.getTotalEpisode();
                    if (totalEpisode3 != null) {
                        i14 = totalEpisode3.intValue();
                    } else {
                        i14 = 1;
                    }
                    this.f66422r = i14;
                }
                if (this.A == null) {
                    this.A = new Subject(downloadListBean.getSubjectId(), Integer.valueOf(downloadListBean.getSubjectType()), downloadListBean.getSubjectTitle(), (String) null, (Cover) null, (String) null, downloadListBean.getDescription(), (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, -72, 4194303, (DefaultConstructorMarker) null);
                }
                Subject subject2 = this.A;
                String str6 = null;
                if (subject2 != null) {
                    shortTVFavInfo = subject2.getShortTVFavInfo();
                } else {
                    shortTVFavInfo = null;
                }
                if (shortTVFavInfo == null && (subject = this.A) != null) {
                    ShortTVFavInfo shortTVFavInfo2 = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo2 != null) {
                        str4 = shortTVFavInfo2.getFavoriteNum();
                    } else {
                        str4 = null;
                    }
                    ShortTVFavInfo shortTVFavInfo3 = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo3 != null) {
                        z12 = shortTVFavInfo3.getHasFavorite();
                    } else {
                        z12 = false;
                    }
                    ShortTVFavInfo shortTVFavInfo4 = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo4 != null) {
                        str5 = shortTVFavInfo4.getFavoriteTime();
                    } else {
                        str5 = null;
                    }
                    subject.setShortTVFavInfo(new ShortTVFavInfo(str4, z12, str5));
                }
                this.f66420p = true;
                ms.d dVar = (ms.d) getMViewBinding();
                if (!(dVar == null || (appCompatTextView3 = dVar.D) == null)) {
                    appCompatTextView3.setText(downloadListBean.getSubjectTitle());
                }
                ms.d dVar2 = (ms.d) getMViewBinding();
                if (!(dVar2 == null || (appCompatTextView2 = dVar2.C) == null)) {
                    appCompatTextView2.setText(downloadListBean.getSubjectTitle());
                }
                ms.d dVar3 = (ms.d) getMViewBinding();
                if (!(dVar3 == null || (shapeableImageView = dVar3.f75743m) == null)) {
                    b.a aVar = et.b.f72960a;
                    Context requireContext = requireContext();
                    Intrinsics.g(requireContext, "requireContext(...)");
                    Cover cover = downloadListBean.getCover();
                    if (cover == null || (url = cover.getUrl()) == null) {
                        str2 = "";
                    } else {
                        str2 = url;
                    }
                    int i16 = R$color.short_tv_module_04;
                    int width = shapeableImageView.getWidth();
                    int height = shapeableImageView.getHeight();
                    Cover cover2 = downloadListBean.getCover();
                    if (cover2 == null || (thumbnail = cover2.getThumbnail()) == null) {
                        str3 = "";
                    } else {
                        str3 = thumbnail;
                    }
                    b.a.l(aVar, requireContext, shapeableImageView, str2, i16, width, height, 0, false, str3, false, false, false, false, false, 0, 32448, (Object) null);
                }
                J0(downloadListBean);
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
                            str6 = StringsKt.Q(genre3, "，", " • ", false, 4, (Object) null);
                        }
                        stringBuffer.append(str6);
                    }
                    String countryName = downloadListBean.getCountryName();
                    if (countryName != null && countryName.length() > 0) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(" • ");
                        }
                        stringBuffer.append(downloadListBean.getCountryName());
                    }
                    ms.d dVar4 = (ms.d) getMViewBinding();
                    if (!(dVar4 == null || (appCompatTextView = dVar4.f75755y) == null)) {
                        appCompatTextView.setText(stringBuffer);
                    }
                }
                ms.d dVar5 = (ms.d) getMViewBinding();
                if (!(dVar5 == null || (bLImageView = dVar5.f75744n) == null)) {
                    ShortTVFavInfo shortTVFavInfo5 = downloadListBean.getShortTVFavInfo();
                    if (shortTVFavInfo5 != null) {
                        z11 = shortTVFavInfo5.getHasFavorite();
                    } else {
                        z11 = false;
                    }
                    bLImageView.setSelected(z11);
                }
                ms.d dVar6 = (ms.d) getMViewBinding();
                if (!(dVar6 == null || (shortTvDownloadInfoExtendView = dVar6.f75739i) == null)) {
                    String description = downloadListBean.getDescription();
                    if (description == null) {
                        description = "";
                    }
                    shortTvDownloadInfoExtendView.showData(description);
                }
                Subject subject3 = this.A;
                if (subject3 != null) {
                    i12 = subject3.getTotalEpisode();
                } else {
                    i12 = 0;
                }
                Integer totalEpisode4 = downloadListBean.getTotalEpisode();
                if (totalEpisode4 != null) {
                    i13 = totalEpisode4.intValue();
                } else {
                    i13 = 0;
                }
                int max = Math.max(i12, i13);
                if (max > 0) {
                    I0(max);
                    for (int i17 = 0; i17 < max; i17++) {
                        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f66421q;
                        if (!(shortTvDownloadEpListAdapter == null || (data = shortTvDownloadEpListAdapter.getData()) == null)) {
                            Subject subject4 = this.A;
                            if (subject4 == null || (subjectId = subject4.getSubjectId()) == null) {
                                str = "";
                            } else {
                                str = subjectId;
                            }
                            if (i17 < this.f66422r) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            data.add(new ot.c(str, i17, z10, false, this.f66425u.containsKey(Integer.valueOf(i17)), 8, (DefaultConstructorMarker) null));
                        }
                    }
                    ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter2 = this.f66421q;
                    if (shortTvDownloadEpListAdapter2 != null) {
                        shortTvDownloadEpListAdapter2.notifyItemRangeChanged(0, max);
                    }
                }
            }
        }
    }

    private final void I0(int i11) {
        TabLayout tabLayout;
        TabLayout tabLayout2;
        TabLayout tabLayout3;
        int i12 = (i11 + 24) / 25;
        if (i12 <= 1) {
            ms.d dVar = (ms.d) getMViewBinding();
            if (dVar != null && (tabLayout3 = dVar.f75750t) != null) {
                ct.b.b(tabLayout3);
                return;
            }
            return;
        }
        ms.d dVar2 = (ms.d) getMViewBinding();
        if (!(dVar2 == null || (tabLayout2 = dVar2.f75750t) == null)) {
            tabLayout2.removeAllTabs();
            tabLayout2.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b(this));
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 * 25;
            int i15 = i14 + 1;
            int i16 = RangesKt.i(i14 + 25, i11);
            ms.d dVar3 = (ms.d) getMViewBinding();
            if (!(dVar3 == null || (tabLayout = dVar3.f75750t) == null)) {
                TabLayout.Tab newTab = tabLayout.newTab();
                tabLayout.addTab(newTab.setText((CharSequence) i15 + "-" + i16));
            }
        }
    }

    private final void J0(DownloadListBean downloadListBean) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        Collection tags = downloadListBean.getTags();
        if (tags == null || tags.isEmpty()) {
            ms.d dVar = (ms.d) getMViewBinding();
            if (dVar != null && (recyclerView = dVar.f75749s) != null) {
                ct.b.b(recyclerView);
                return;
            }
            return;
        }
        List<String> tags2 = downloadListBean.getTags();
        Intrinsics.e(tags2);
        q qVar = new q(tags2);
        ms.d dVar2 = (ms.d) getMViewBinding();
        if (dVar2 != null && (recyclerView2 = dVar2.f75749s) != null) {
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView2.getContext());
            flexboxLayoutManager.c0(0);
            flexboxLayoutManager.d0(1);
            flexboxLayoutManager.e0(0);
            recyclerView2.setLayoutManager(flexboxLayoutManager);
            com.google.android.flexbox.d dVar3 = new com.google.android.flexbox.d(recyclerView2.getContext());
            dVar3.l(3);
            dVar3.i(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.short_tv_space_tag_decoration));
            recyclerView2.addItemDecoration(dVar3);
            recyclerView2.setAdapter(qVar);
        }
    }

    private final void K0() {
        int i11;
        boolean z10;
        AppCompatTextView appCompatTextView;
        boolean z11;
        int i12;
        AppCompatImageView appCompatImageView;
        b0 l11;
        Map map;
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (l11 = h02.l()) == null || (map = (Map) l11.f()) == null) {
            i11 = 0;
        } else {
            i11 = map.size();
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "checkSelectAll, selectedCount: " + i11 + ", curUnlockCount:" + this.f66422r + ", downloadize:" + this.f66425u.size(), false, 4, (Object) null);
        if (i11 == this.f66422r - this.f66425u.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.F = z10;
        ms.d dVar = (ms.d) getMViewBinding();
        if (!(dVar == null || (appCompatImageView = dVar.f75741k) == null)) {
            appCompatImageView.setSelected(this.F);
        }
        ms.d dVar2 = (ms.d) getMViewBinding();
        if (dVar2 != null && (appCompatTextView = dVar2.f75753w) != null) {
            if (i11 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            appCompatTextView.setVisibility(i12);
            appCompatTextView.setText(Utils.a().getString(R$string.short_tv_download_ep_selected_count, new Object[]{String.valueOf(i11)}));
        }
    }

    private final View L0() {
        FrameLayout frameLayout;
        LayoutInflater from = LayoutInflater.from(requireContext());
        int i11 = R$layout.short_tv_layout_download_loading;
        ms.d dVar = (ms.d) getMViewBinding();
        if (dVar != null) {
            frameLayout = dVar.f75738h;
        } else {
            frameLayout = null;
        }
        return from.inflate(i11, frameLayout, false);
    }

    private final View M0(Context context, String str, boolean z10) {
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
    public static final void N0(View view) {
        NetworkUtils.v();
    }

    /* access modifiers changed from: private */
    public static final void O0(ShortTVDownloadReFragment shortTVDownloadReFragment, DefaultView defaultView, View view) {
        shortTVDownloadReFragment.showLoading();
        shortTVDownloadReFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final View P0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        String string = Utils.a().getString(R$string.short_tv_error_load_failed);
        Intrinsics.g(string, "getString(...)");
        return M0(requireContext, string, false);
    }

    private final View Q0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        String string = Utils.a().getString(R$string.short_tv_no_network_title);
        Intrinsics.g(string, "getString(...)");
        return M0(requireContext, string, true);
    }

    private final com.transsion.shorttv_pugc.utils.b R0() {
        return (com.transsion.shorttv_pugc.utils.b) this.f66419o.getValue();
    }

    /* access modifiers changed from: private */
    public static final void T0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.f0();
    }

    /* access modifiers changed from: private */
    public static final void U0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.n1(view);
    }

    /* access modifiers changed from: private */
    public static final void V0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.l1(view);
    }

    /* access modifiers changed from: private */
    public static final void W0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Intrinsics.e(view);
        shortTVDownloadReFragment.q1(view);
    }

    /* access modifiers changed from: private */
    public static final void X0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.o1();
    }

    /* access modifiers changed from: private */
    public static final void Y0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        shortTVDownloadReFragment.o1();
    }

    /* access modifiers changed from: private */
    public static final void Z0(ShortTVDownloadReFragment shortTVDownloadReFragment, View view) {
        Map map;
        long j11;
        b0 m11;
        Long l11;
        b0 l12;
        FrameLayout frameLayout;
        if (!ht.c.f73788a.a(view.getId(), 500)) {
            if (!m.f34545a.e()) {
                kt.b.f75609a.d(R$string.short_tv_no_network_toast);
                return;
            }
            ms.d dVar = (ms.d) shortTVDownloadReFragment.getMViewBinding();
            if (dVar == null || (frameLayout = dVar.f75737g) == null || frameLayout.getVisibility() != 0) {
                ShortTvDownloadViewModel h02 = shortTVDownloadReFragment.h0();
                if (h02 == null || (l12 = h02.l()) == null) {
                    map = null;
                } else {
                    map = (Map) l12.f();
                }
                if (map == null || map.isEmpty()) {
                    kt.b.f75609a.e(Utils.a().getString(R$string.download_short_tv_unselected_toast));
                    return;
                }
                ShortTvDownloadViewModel h03 = shortTVDownloadReFragment.h0();
                if (h03 == null || (m11 = h03.m()) == null || (l11 = (Long) m11.f()) == null) {
                    j11 = 0;
                } else {
                    j11 = l11.longValue();
                }
                shortTVDownloadReFragment.j1(j11);
                return;
            }
            lg.a.f27369a.p("Download", new String[]{"DownloadReDetectorGroupMainFragment --> onDownload() --> 当前正在全选中"}, true);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit a1(ShortTVDownloadReFragment shortTVDownloadReFragment, int i11) {
        shortTVDownloadReFragment.m1(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b1(ShortTVDownloadReFragment shortTVDownloadReFragment, DownloadListBean downloadListBean) {
        Integer num;
        int i11;
        List data;
        shortTVDownloadReFragment.A1();
        if (downloadListBean == null) {
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = shortTVDownloadReFragment.f66421q;
            if (!(shortTvDownloadEpListAdapter == null || (data = shortTvDownloadEpListAdapter.getData()) == null || data.size() != 0)) {
                shortTVDownloadReFragment.B1();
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
        shortTVDownloadReFragment.D1(downloadListBean);
        shortTVDownloadReFragment.E1(downloadListBean.getItems(), downloadListBean.getStartPosition(), downloadListBean.getEndPosition());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit c1(ShortTVDownloadReFragment shortTVDownloadReFragment, Subject subject) {
        if (subject != null) {
            shortTVDownloadReFragment.A = subject;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(ShortTVDownloadReFragment shortTVDownloadReFragment, Map map) {
        shortTVDownloadReFragment.K0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit e1(ShortTVDownloadReFragment shortTVDownloadReFragment, Long l11) {
        Intrinsics.e(l11);
        shortTVDownloadReFragment.p1(l11.longValue());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit f1(ShortTVDownloadReFragment shortTVDownloadReFragment, String str) {
        Intrinsics.e(str);
        shortTVDownloadReFragment.r1(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(Integer num) {
        int i11;
        if (num != null && num.intValue() == 0) {
            i11 = R$string.short_tv_error_load_failed;
        } else if (num != null && num.intValue() == 2) {
            i11 = R$string.short_tv_favorite_remove_toast;
        } else {
            i11 = R$string.short_tv_favorite_toast;
        }
        kt.b.f75609a.d(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h1(ShortTVDownloadReFragment shortTVDownloadReFragment, uy.c cVar) {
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
            ms.d dVar = (ms.d) shortTVDownloadReFragment.getMViewBinding();
            if (!(dVar == null || (bLImageView = dVar.f75744n) == null)) {
                bLImageView.setSelected(cVar.a());
            }
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    private final boolean i1() {
        if (this.G < this.f66422r) {
            return true;
        }
        return false;
    }

    private final void initHistory() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTVDownloadReFragment$initHistory$1(this, (Continuation<? super ShortTVDownloadReFragment$initHistory$1>) null), 3, (Object) null);
    }

    private final void initView() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        AppBarLayout appBarLayout;
        AppCompatTextView appCompatTextView;
        String str;
        ms.d dVar = (ms.d) getMViewBinding();
        if (!(dVar == null || (appCompatTextView = dVar.C) == null)) {
            Subject subject = this.A;
            if (subject != null) {
                str = subject.getTitle();
            } else {
                str = null;
            }
            appCompatTextView.setText(str);
        }
        ms.d dVar2 = (ms.d) getMViewBinding();
        if (!(dVar2 == null || (appBarLayout = dVar2.f75732b) == null)) {
            appBarLayout.setExpanded(!this.E);
        }
        ms.d dVar3 = (ms.d) getMViewBinding();
        if (!(dVar3 == null || (recyclerView2 = dVar3.f75748r) == null)) {
            int i11 = this.f66417m;
            recyclerView2.setPadding(i11, 0, i11, 0);
            recyclerView2.setLayoutManager(new GridLayoutManager(recyclerView2.getContext(), 5, 1, false));
            recyclerView2.addOnScrollListener(new c(this));
        }
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = new ShortTvDownloadEpListAdapter();
        shortTvDownloadEpListAdapter.l(new s(this));
        this.f66421q = shortTvDownloadEpListAdapter;
        ms.d dVar4 = (ms.d) getMViewBinding();
        if (dVar4 != null && (recyclerView = dVar4.f75748r) != null) {
            recyclerView.setAdapter(this.f66421q);
        }
    }

    /* access modifiers changed from: private */
    public final void k1(TabLayout.Tab tab) {
        RecyclerView.m mVar;
        RecyclerView recyclerView;
        ms.d dVar;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        if (tab != null && tab.isSelected()) {
            this.f66428x = tab.getPosition();
            int position = tab.getPosition() * 25;
            ms.d dVar2 = (ms.d) getMViewBinding();
            GridLayoutManager gridLayoutManager = null;
            if (dVar2 == null || (recyclerView3 = dVar2.f75748r) == null) {
                mVar = null;
            } else {
                mVar = recyclerView3.getLayoutManager();
            }
            if (mVar instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) mVar;
            }
            if (gridLayoutManager != null) {
                int findFirstCompletelyVisibleItemPosition = ((position - gridLayoutManager.findFirstCompletelyVisibleItemPosition()) / 5) * this.f66418n;
                ms.d dVar3 = (ms.d) getMViewBinding();
                if (dVar3 != null && (recyclerView = dVar3.f75748r) != null && recyclerView.canScrollVertically(findFirstCompletelyVisibleItemPosition) && (dVar = (ms.d) getMViewBinding()) != null && (recyclerView2 = dVar.f75748r) != null) {
                    recyclerView2.scrollBy(0, findFirstCompletelyVisibleItemPosition);
                }
            }
        }
    }

    private final void l1(View view) {
        boolean z10;
        ShortTVFavInfo shortTVFavInfo;
        if (!ht.c.f73788a.a(view.getId(), 500)) {
            if (!m.f34545a.e()) {
                kt.b.f75609a.d(R$string.short_tv_no_network_toast);
                return;
            }
            com.transsion.shorttv_pugc.utils.b R0 = R0();
            String str = this.B;
            Subject subject = this.A;
            if (subject == null || (shortTVFavInfo = subject.getShortTVFavInfo()) == null) {
                z10 = false;
            } else {
                z10 = shortTVFavInfo.getHasFavorite();
            }
            R0.e(str, "", z10, "minitv_download");
            ShortTvDownloadViewModel h02 = h0();
            if (h02 != null) {
                h02.d(this.A);
            }
        }
    }

    private final void loadData() {
        String str;
        if (m.f34545a.e()) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            int i11 = this.f66426v;
            int i12 = this.f66427w;
            a.C0299a.f(aVar, tag, "loadData ,  startPosition:" + i11 + ", endPosition:" + i12, false, 4, (Object) null);
            this.I = true;
            ShortTvDownloadViewModel h02 = h0();
            if (h02 != null) {
                Subject subject = this.A;
                if (subject == null || (str = subject.getSubjectId()) == null) {
                    str = "";
                }
                h02.g(str, this.f66426v, this.f66427w);
                return;
            }
            return;
        }
        showNotNetError();
    }

    private final void m1(int i11) {
        long j11;
        b0 m11;
        b0 m12;
        b0 m13;
        Long l11;
        Long size;
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f66421q;
        Intrinsics.e(shortTvDownloadEpListAdapter);
        List data = shortTvDownloadEpListAdapter.getData();
        if (i11 < data.size()) {
            ot.c cVar = (ot.c) data.get(i11);
            if (!cVar.b()) {
                if (cVar.c()) {
                    ShortTvDownloadViewModel h02 = h0();
                    if (h02 != null) {
                        h02.q(cVar);
                    }
                    DownloadItem downloadItem = (DownloadItem) this.f66424t.get(Integer.valueOf(i11));
                    long j12 = 0;
                    if (downloadItem == null || (size = downloadItem.getSize()) == null) {
                        j11 = 0;
                    } else {
                        j11 = size.longValue();
                    }
                    ShortTvDownloadViewModel h03 = h0();
                    if (!(h03 == null || (m13 = h03.m()) == null || (l11 = (Long) m13.f()) == null)) {
                        j12 = l11.longValue();
                    }
                    if (cVar.d()) {
                        cVar.f(false);
                        ShortTvDownloadViewModel h04 = h0();
                        if (!(h04 == null || (m12 = h04.m()) == null)) {
                            m12.q(Long.valueOf(j12 - j11));
                        }
                    } else {
                        cVar.f(true);
                        ShortTvDownloadViewModel h05 = h0();
                        if (!(h05 == null || (m11 = h05.m()) == null)) {
                            m11.q(Long.valueOf(j12 + j11));
                        }
                    }
                    ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter2 = this.f66421q;
                    if (shortTvDownloadEpListAdapter2 != null) {
                        shortTvDownloadEpListAdapter2.notifyItemChanged(i11, cVar);
                    }
                } else if (i11 == this.f66422r) {
                    C1();
                } else {
                    kt.b.f75609a.d(R$string.short_tv_unlock_in_order);
                }
            }
        }
    }

    private final void n1(View view) {
        String str;
        if (!ht.c.f73788a.a(view.getId(), 500)) {
            Navigator c11 = TheRouter.c(ls.a.f75642a.b());
            Subject subject = this.A;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            Navigator.x(c11.K("id", str), requireContext(), (bg.c) null, 2, (Object) null);
            f0();
        }
    }

    private final void o1() {
        AppCompatImageView appCompatImageView;
        if (!ht.c.f73788a.a(-912345, 1000)) {
            if (!i1()) {
                kt.b.f75609a.d(R$string.short_tv_download_no_options_toast);
                return;
            }
            ms.d dVar = (ms.d) getMViewBinding();
            if (dVar != null && (appCompatImageView = dVar.f75741k) != null) {
                boolean z10 = !appCompatImageView.isSelected();
                this.F = z10;
                u1(z10);
            }
        }
    }

    private final void p1(long j11) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        if (j11 <= 0) {
            ms.d dVar = (ms.d) getMViewBinding();
            if (dVar != null && (appCompatTextView2 = dVar.f75752v) != null) {
                appCompatTextView2.setText(Utils.a().getString(R$string.short_tv_download));
                return;
            }
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.v(aVar, tag, "observe totalSize:" + j11, false, 4, (Object) null);
        String b11 = i.b(j11, 1);
        Intrinsics.g(b11, "byte2FitMemorySize(...)");
        this.H = b11;
        ms.d dVar2 = (ms.d) getMViewBinding();
        if (dVar2 != null && (appCompatTextView = dVar2.f75752v) != null) {
            appCompatTextView.setText(Utils.a().getString(R$string.short_tv_download) + " · " + this.H);
        }
    }

    private final void q1(View view) {
        if (!ht.c.f73788a.a(view.getId(), 500)) {
            String str = null;
            com.transsion.shorttv_pugc.utils.b.g(R0(), this.B, (String) null, 2, (Object) null);
            h P = g0().P();
            if (P != null) {
                String str2 = this.B;
                Subject subject = this.A;
                if (subject != null) {
                    str = subject.getTitle();
                }
                P.a(this, str2, str, this.f66429y);
            }
        }
    }

    private final void r1(String str) {
        int i11;
        int i12;
        String str2;
        Map map;
        int i13;
        b0 l11;
        int i14;
        ot.c cVar;
        List data;
        List data2;
        List data3;
        b0 l12;
        List data4;
        int i15;
        List data5;
        List data6;
        int hashCode = str.hashCode();
        if (hashCode != -1747705881) {
            if (hashCode != 229859771) {
                if (hashCode == 298697238) {
                    str.equals("ad_cancel");
                    return;
                }
                return;
            } else if (!str.equals("ad_load_fail")) {
                return;
            }
        } else if (!str.equals("ad_success")) {
            return;
        }
        int i16 = this.f66427w;
        this.f66426v = i16 + 1;
        int i17 = i16 + this.f66423s;
        this.f66427w = i17;
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f66421q;
        if (shortTvDownloadEpListAdapter == null || (data6 = shortTvDownloadEpListAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data6.size();
        }
        if (i17 > i11) {
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter2 = this.f66421q;
            if (shortTvDownloadEpListAdapter2 == null || (data5 = shortTvDownloadEpListAdapter2.getData()) == null) {
                i15 = 0;
            } else {
                i15 = data5.size();
            }
            this.f66427w = i15;
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "广告解锁成功 , 请求新数据， start：" + this.f66426v + ", end:" + this.f66427w, false, 4, (Object) null);
        com.transsion.shorttv_pugc.utils.h hVar = com.transsion.shorttv_pugc.utils.h.f66653a;
        String str3 = this.B;
        if (str3 == null) {
            str3 = "";
        }
        hVar.k(str3, this.f66427w);
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter3 = this.f66421q;
        if (shortTvDownloadEpListAdapter3 == null || (data4 = shortTvDownloadEpListAdapter3.getData()) == null) {
            i12 = 0;
        } else {
            i12 = data4.size();
        }
        if (i12 - this.f66422r <= this.f66423s) {
            str2 = Utils.a().getString(R$string.download_short_tv_watch_ad_all);
        } else {
            str2 = String.valueOf((this.f66427w - this.f66426v) + 1);
        }
        Intrinsics.e(str2);
        new Handler().postDelayed(new h(str2), 400);
        StringBuilder sb2 = new StringBuilder();
        int i18 = this.f66426v;
        int i19 = this.f66427w;
        if (i18 <= i19) {
            while (true) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(i18);
                if (i18 == i19) {
                    break;
                }
                i18++;
            }
        }
        com.transsion.shorttv_pugc.utils.b R0 = R0();
        Subject subject = this.A;
        String sb3 = sb2.toString();
        Intrinsics.g(sb3, "toString(...)");
        com.transsion.shorttv_pugc.utils.b.i(R0, subject, str, sb3, (String) null, 8, (Object) null);
        int i20 = this.f66422r;
        int i21 = this.f66427w;
        if (i20 < i21) {
            this.f66422r = i21;
            ShortTvDownloadViewModel h02 = h0();
            if (h02 == null || (l12 = h02.l()) == null) {
                map = null;
            } else {
                map = (Map) l12.f();
            }
            if (map == null) {
                map = new LinkedHashMap();
            }
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter4 = this.f66421q;
            if (shortTvDownloadEpListAdapter4 == null || (data3 = shortTvDownloadEpListAdapter4.getData()) == null) {
                i13 = 0;
            } else {
                i13 = data3.size();
            }
            int i22 = this.f66427w;
            if (i13 >= i22) {
                for (int i23 = this.f66426v - 1; i23 < i22; i23++) {
                    ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter5 = this.f66421q;
                    if (shortTvDownloadEpListAdapter5 == null || (data2 = shortTvDownloadEpListAdapter5.getData()) == null) {
                        i14 = 0;
                    } else {
                        i14 = data2.size();
                    }
                    if (i23 < i14) {
                        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter6 = this.f66421q;
                        if (shortTvDownloadEpListAdapter6 == null || (data = shortTvDownloadEpListAdapter6.getData()) == null) {
                            cVar = null;
                        } else {
                            cVar = (ot.c) data.get(i23);
                        }
                        if (cVar != null) {
                            if (this.F) {
                                cVar.f(true);
                                map.put(Integer.valueOf(i23), cVar);
                            }
                            cVar.e(true);
                            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter7 = this.f66421q;
                            if (shortTvDownloadEpListAdapter7 != null) {
                                shortTvDownloadEpListAdapter7.notifyItemChanged(i23, cVar);
                            }
                        }
                    }
                }
            }
            ShortTvDownloadViewModel h03 = h0();
            if (!(h03 == null || (l11 = h03.l()) == null)) {
                l11.q(map);
            }
        }
        loadData();
    }

    /* access modifiers changed from: private */
    public static final void s1(String str) {
        kt.b.f75609a.e(Utils.a().getString(R$string.download_short_tv_unlock_success_toast, new Object[]{str}));
    }

    private final void showLoading() {
        FrameLayout frameLayout;
        ms.d dVar = (ms.d) getMViewBinding();
        if (dVar != null && (frameLayout = dVar.f75738h) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(L0());
        }
    }

    private final void showNotNetError() {
        FrameLayout frameLayout;
        ms.d dVar = (ms.d) getMViewBinding();
        if (dVar != null && (frameLayout = dVar.f75738h) != null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            frameLayout.addView(Q0());
        }
    }

    private final void t1() {
        BiddingInterstitialManager.Companion.b(BiddingInterstitialManager.f51323w, "ShortTvInterstitialScene", (Map) null, 2, (Object) null);
        BiddingVideoManager.Companion.b(BiddingVideoManager.f51407w, "ShortTvVideoScene", (Map) null, 2, (Object) null);
    }

    private final void u1(boolean z10) {
        FrameLayout frameLayout;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "selectAll click, selectAll = " + z10 + " ", false, 4, (Object) null);
        this.F = z10;
        if (this.I) {
            ms.d dVar = (ms.d) getMViewBinding();
            if (!(dVar == null || (frameLayout = dVar.f75737g) == null)) {
                ct.b.d(frameLayout);
            }
            this.J = new i(this, z10);
            return;
        }
        w1(z10);
    }

    /* access modifiers changed from: private */
    public static final Unit v1(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean z10) {
        shortTVDownloadReFragment.w1(z10);
        shortTVDownloadReFragment.J = null;
        return Unit.f74408a;
    }

    private final void w1(boolean z10) {
        if (this.f66422r > 30) {
            y1(z10);
        } else {
            x1(z10);
        }
    }

    private final void x1(boolean z10) {
        Map map;
        b0 m11;
        b0 l11;
        int i11;
        ot.c cVar;
        DownloadItem downloadItem;
        long j11;
        Long size;
        List data;
        List data2;
        b0 l12;
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (l12 = h02.l()) == null) {
            map = null;
        } else {
            map = (Map) l12.f();
        }
        if (map == null) {
            map = new LinkedHashMap();
        }
        map.clear();
        int i12 = this.f66422r;
        long j12 = 0;
        for (int i13 = 0; i13 < i12; i13++) {
            ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f66421q;
            if (shortTvDownloadEpListAdapter == null || (data2 = shortTvDownloadEpListAdapter.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data2.size();
            }
            if (i13 < i11) {
                ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter2 = this.f66421q;
                if (shortTvDownloadEpListAdapter2 == null || (data = shortTvDownloadEpListAdapter2.getData()) == null) {
                    cVar = null;
                } else {
                    cVar = (ot.c) data.get(i13);
                }
                if (this.f66424t.containsKey(Integer.valueOf(i13)) && (((downloadItem = (DownloadItem) this.f66424t.get(Integer.valueOf(i13))) == null || !downloadItem.isUnable()) && cVar != null)) {
                    cVar.f(z10);
                    if (z10) {
                        if (downloadItem == null || (size = downloadItem.getSize()) == null) {
                            j11 = 0;
                        } else {
                            j11 = size.longValue();
                        }
                        j12 += j11;
                        map.put(Integer.valueOf(i13), cVar);
                    } else {
                        map.remove(Integer.valueOf(i13));
                    }
                }
            }
        }
        ShortTvDownloadViewModel h03 = h0();
        if (!(h03 == null || (l11 = h03.l()) == null)) {
            l11.q(map);
        }
        ShortTvDownloadViewModel h04 = h0();
        if (!(h04 == null || (m11 = h04.m()) == null)) {
            m11.q(Long.valueOf(j12));
        }
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter3 = this.f66421q;
        if (shortTvDownloadEpListAdapter3 != null) {
            shortTvDownloadEpListAdapter3.notifyItemRangeChanged(0, this.f66422r);
        }
    }

    private final void y1(boolean z10) {
        T t11;
        b0 l11;
        FrameLayout frameLayout;
        ms.d dVar = (ms.d) getMViewBinding();
        if (!(dVar == null || (frameLayout = dVar.f75737g) == null)) {
            ct.b.d(frameLayout);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ShortTvDownloadViewModel h02 = h0();
        if (h02 == null || (l11 = h02.l()) == null) {
            t11 = null;
        } else {
            t11 = (Map) l11.f();
        }
        objectRef.element = t11;
        if (t11 == null) {
            objectRef.element = new LinkedHashMap();
        }
        ((Map) objectRef.element).clear();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(this, z10, objectRef, (Continuation<? super ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final com.transsion.shorttv_pugc.utils.b z1() {
        return new com.transsion.shorttv_pugc.utils.b();
    }

    /* renamed from: S0 */
    public ms.d getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        ms.d c11 = ms.d.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        LinearLayoutCompat linearLayoutCompat;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        BLImageView bLImageView;
        BLImageView bLImageView2;
        BLView bLView;
        ImageView imageView;
        ms.d dVar = (ms.d) getMViewBinding();
        if (!(dVar == null || (imageView = dVar.f75742l) == null)) {
            imageView.setOnClickListener(new t(this));
        }
        ms.d dVar2 = (ms.d) getMViewBinding();
        if (!(dVar2 == null || (bLView = dVar2.G) == null)) {
            bLView.setOnClickListener(new b(this));
        }
        ms.d dVar3 = (ms.d) getMViewBinding();
        if (!(dVar3 == null || (bLImageView2 = dVar3.f75744n) == null)) {
            bLImageView2.setOnClickListener(new c(this));
        }
        ms.d dVar4 = (ms.d) getMViewBinding();
        if (!(dVar4 == null || (bLImageView = dVar4.f75745o) == null)) {
            bLImageView.setOnClickListener(new d(this));
        }
        ms.d dVar5 = (ms.d) getMViewBinding();
        if (!(dVar5 == null || (appCompatTextView = dVar5.A) == null)) {
            appCompatTextView.setOnClickListener(new e(this));
        }
        ms.d dVar6 = (ms.d) getMViewBinding();
        if (!(dVar6 == null || (appCompatImageView = dVar6.f75741k) == null)) {
            appCompatImageView.setOnClickListener(new f(this));
        }
        ms.d dVar7 = (ms.d) getMViewBinding();
        if (dVar7 != null && (linearLayoutCompat = dVar7.f75734d) != null) {
            linearLayoutCompat.setOnClickListener(new g(this));
        }
    }

    public void initViewData() {
        initView();
        t1();
    }

    public void initViewModel() {
        b0 k11;
        b0 i11;
        b0 j11;
        b0 o11;
        b0 m11;
        b0 l11;
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            ShortTvDownloadViewModel h02 = h0();
            if (!(h02 == null || (l11 = h02.l()) == null)) {
                l11.j(parentFragment, new d(new l(this)));
            }
            ShortTvDownloadViewModel h03 = h0();
            if (!(h03 == null || (m11 = h03.m()) == null)) {
                m11.j(parentFragment, new d(new m(this)));
            }
            ShortTvDownloadViewModel h04 = h0();
            if (!(h04 == null || (o11 = h04.o()) == null)) {
                o11.j(parentFragment, new d(new n(this)));
            }
            ShortTvDownloadViewModel h05 = h0();
            if (!(h05 == null || (j11 = h05.j()) == null)) {
                j11.j(parentFragment, new d(new o()));
            }
        }
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        p pVar = new p(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = uy.c.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, pVar);
        Fragment parentFragment2 = getParentFragment();
        if (!(parentFragment2 == null || h0() == null)) {
            ShortTvDownloadViewModel h06 = h0();
            if (!(h06 == null || (i11 = h06.i()) == null)) {
                i11.j(parentFragment2, new d(new q(this)));
            }
            ShortTvDownloadViewModel h07 = h0();
            if (!(h07 == null || (k11 = h07.k()) == null)) {
                k11.j(parentFragment2, new d(new r(this)));
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "initViewModel ,loadData", false, 4, (Object) null);
        showLoading();
        loadData();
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
        String str4;
        boolean z10;
        String str5;
        HashMap g11;
        HashMap g12;
        HashMap g13;
        HashMap g14;
        HashMap g15;
        String subjectId;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str6 = "";
        if (arguments == null || (str = arguments.getString(WebConstants.PAGE_FROM)) == null) {
            str = str6;
        }
        this.f66429y = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("last_page_from")) == null) {
            str2 = str6;
        }
        this.f66430z = str2;
        Bundle arguments3 = getArguments();
        String str7 = null;
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("subject");
        } else {
            serializable = null;
        }
        this.A = (Subject) serializable;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str3 = arguments4.getString("ops")) == null) {
            str3 = str6;
        }
        this.C = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str4 = arguments5.getString("module_name")) == null) {
            str4 = str6;
        }
        this.D = str4;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            z10 = arguments6.getBoolean("download_scroll_to_download");
        } else {
            z10 = false;
        }
        this.E = z10;
        Subject subject = this.A;
        if (subject != null) {
            str5 = subject.getSubjectId();
        } else {
            str5 = null;
        }
        this.B = str5;
        com.transsion.shorttv_pugc.utils.h hVar = com.transsion.shorttv_pugc.utils.h.f66653a;
        Subject subject2 = this.A;
        if (!(subject2 == null || (subjectId = subject2.getSubjectId()) == null)) {
            str6 = subjectId;
        }
        this.f66422r = hVar.e(str6);
        this.f66423s = hVar.h();
        int i11 = this.f66422r;
        if (i11 > 20) {
            i11 = 20;
        }
        this.f66427w = i11;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        a.C0299a.f(aVar, tag, "ShortTv download init subjectId:" + this.B + ", curUnlockAllCount:" + this.f66422r + ", perUnlockCount:" + this.f66423s, false, 4, (Object) null);
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g15 = logViewConfig.g()) == null)) {
            g15.put(WebConstants.PAGE_FROM, this.f66429y);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g14 = logViewConfig2.g()) == null)) {
            g14.put("last_page_from", this.f66430z);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g13 = logViewConfig3.g()) == null)) {
            Subject subject3 = this.A;
            if (subject3 != null) {
                str7 = subject3.getSubjectId();
            }
            g13.put("subject_id", str7);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g12 = logViewConfig4.g()) == null)) {
            g12.put("ops", this.C);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (!(logViewConfig5 == null || (g11 = logViewConfig5.g()) == null)) {
            g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "2");
        }
        com.transsion.shorttv_pugc.utils.b.d(R0(), this.B, "dialog_minitv_download", (String) null, 4, (Object) null);
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onStart() {
        super.onStart();
        initHistory();
    }

    public void retryLoadData() {
        List data;
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.f66421q;
        if (shortTvDownloadEpListAdapter != null && (data = shortTvDownloadEpListAdapter.getData()) != null && data.size() == 0) {
            showLoading();
            loadData();
        }
    }

    /* compiled from: source */
    public static final class b implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDownloadReFragment f66431a;

        b(ShortTVDownloadReFragment shortTVDownloadReFragment) {
            this.f66431a = shortTVDownloadReFragment;
        }

        public void onTabSelected(TabLayout.Tab tab) {
            this.f66431a.k1(tab);
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    private final void j1(long j11) {
    }

    private final void E1(List list, int i11, int i12) {
    }
}
