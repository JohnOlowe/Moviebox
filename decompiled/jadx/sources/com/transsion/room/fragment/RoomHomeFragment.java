package com.transsion.room.fragment;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.viewpager2.widget.ViewPager2;
import aq.h;
import bq.q;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.therouter.TheRouter;
import com.tn.lib.util.networkinfo.NetworkType;
import com.tn.lib.view.RoomCacheAnimationView;
import com.tn.lib.view.RoomCacheStatus;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.baseui.widget.NestedSwipeRefreshLayout;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomTabBean;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.moviedetailapi.bean.RoomTabType;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.bean.PublishResult;
import com.transsion.publish.view.UploadView;
import com.transsion.room.activity.RoomHomeActivity;
import com.transsion.room.api.RoomHomeCacheEvent;
import com.transsion.room.api.RoomHomeParentType;
import com.transsion.room.api.RoomHomeRefreshCacheEvent;
import com.transsion.room.api.RoomTabId;
import com.transsion.room.dialog.RequestCacheRoomDialog;
import com.transsion.room.view.RoomHomeTabTitleView;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.room.widget.CommunityRoomsView;
import com.transsion.web.api.WebConstants;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import sm.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 |2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001}B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0006J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u001bJ\u0019\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0006J\u000f\u00103\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u0010\u0006J\u0017\u00106\u001a\u00020\u00072\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J-\u0010=\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002042\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bG\u0010HJ\u0011\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00030;H\u0016¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u0004\u0018\u00010N2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u000204H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0007H\u0016¢\u0006\u0004\bS\u0010\u0006J\u000f\u0010T\u001a\u00020\u0007H\u0016¢\u0006\u0004\bT\u0010\u0006J\u000f\u0010U\u001a\u00020\u0007H\u0016¢\u0006\u0004\bU\u0010\u0006R\u001b\u0010[\u001a\u00020V8BX\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010_R$\u0010d\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0006\u0012\u0004\u0018\u00010N0a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010iR\u0018\u0010p\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010iR\u0019\u0010v\u001a\u0004\u0018\u00010q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001d\u0010{\u001a\u0004\u0018\u00010w8BX\u0002¢\u0006\f\n\u0004\bx\u0010X\u001a\u0004\by\u0010z¨\u0006~"}, d2 = {"Lcom/transsion/room/fragment/RoomHomeFragment;", "Lcom/transsion/room/fragment/RoomBaseFragment;", "Lbq/q;", "Lcom/transsion/moviedetailapi/bean/RoomTabItem;", "Laq/d;", "<init>", "()V", "", "r1", "b1", "c1", "", "W0", "()Z", "T0", "m1", "w1", "loadData", "z1", "k1", "i1", "Landroid/content/Context;", "context", "A1", "(Landroid/content/Context;)V", "isTabClick", "t1", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "X0", "(Landroid/view/LayoutInflater;)Lbq/q;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "lazyLoadData", "lazyLoadWithoutNet", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "e", "pageFrom", "y", "(Ljava/lang/String;)V", "initViewModel", "initListener", "onStart", "retryLoadData", "onResume", "q1", "", "position", "v0", "(I)V", "Lcom/transsion/room/view/RoomHomeTabTitleView;", "tabView", "index", "", "tabList", "x0", "(Lcom/transsion/room/view/RoomHomeTabTitleView;ILjava/util/List;)V", "Lcom/transsion/publish/bean/PublishResult;", "eventBean", "u1", "(Lcom/transsion/publish/bean/PublishResult;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroidx/viewpager2/widget/ViewPager2;", "z0", "()Landroidx/viewpager2/widget/ViewPager2;", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "u0", "()Lnet/lucode/hackware/magicindicator/MagicIndicator;", "y0", "()Ljava/util/List;", "Landroidx/fragment/app/Fragment;", "m0", "(I)Landroidx/fragment/app/Fragment;", "A", "()I", "t", "F", "O", "Lcom/transsion/room/viewmodel/RoomViewModel;", "g", "Lkotlin/Lazy;", "V0", "()Lcom/transsion/room/viewmodel/RoomViewModel;", "mRoomViewModel", "h", "Lcom/transsion/publish/bean/PublishResult;", "i", "Landroidx/fragment/app/Fragment;", "mExploreFragment", "", "j", "Ljava/util/Map;", "mRefreshViewMap", "k", "I", "mExplorePosition", "l", "Ljava/lang/String;", "insertPostId", "m", "insertPostOps", "n", "parentTypeName", "o", "cache", "Lcom/transsion/mb/config/manager/ConfigBean;", "p", "Lcom/transsion/mb/config/manager/ConfigBean;", "getRoomCacheOpen", "()Lcom/transsion/mb/config/manager/ConfigBean;", "roomCacheOpen", "Lcom/transsion/publish/api/IPublishApi;", "q", "U0", "()Lcom/transsion/publish/api/IPublishApi;", "mPublishedApi", "r", "a", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomHomeFragment extends RoomBaseFragment<q, RoomTabItem> implements aq.d {

    /* renamed from: r  reason: collision with root package name */
    public static final a f60327r = new a((DefaultConstructorMarker) null);

    /* renamed from: s  reason: collision with root package name */
    private static final String f60328s = "net_without_wifi_image_tab";

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f60329g = FragmentViewModelLazyKt.a(this, Reflection.b(RoomViewModel.class), new RoomHomeFragment$special$$inlined$activityViewModels$default$1(this), new RoomHomeFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: h  reason: collision with root package name */
    private PublishResult f60330h;

    /* renamed from: i  reason: collision with root package name */
    private Fragment f60331i;

    /* renamed from: j  reason: collision with root package name */
    private Map f60332j = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f60333k;

    /* renamed from: l  reason: collision with root package name */
    private String f60334l;

    /* renamed from: m  reason: collision with root package name */
    private String f60335m;

    /* renamed from: n  reason: collision with root package name */
    private String f60336n;

    /* renamed from: o  reason: collision with root package name */
    private String f60337o = com.transsion.baselib.report.launch.b.f1681a.b().getString("room_cache_data", "");

    /* renamed from: p  reason: collision with root package name */
    private final ConfigBean f60338p = f.f2508c.a().c("room_cache_open", true);

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f60339q = LazyKt.b(new z0());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RoomHomeFragment b(a aVar, RoomHomeParentType roomHomeParentType, String str, String str2, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str = null;
            }
            if ((i11 & 4) != 0) {
                str2 = null;
            }
            return aVar.a(roomHomeParentType, str, str2);
        }

        public final RoomHomeFragment a(RoomHomeParentType roomHomeParentType, String str, String str2) {
            Intrinsics.h(roomHomeParentType, "parentType");
            RoomHomeFragment roomHomeFragment = new RoomHomeFragment();
            roomHomeFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("post_id", str), TuplesKt.a("ops", str2), TuplesKt.a("parent_type", roomHomeParentType.name())));
            return roomHomeFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f60340a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.tn.lib.util.networkinfo.NetworkType[] r0 = com.tn.lib.util.networkinfo.NetworkType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tn.lib.util.networkinfo.NetworkType r1 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_2G     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tn.lib.util.networkinfo.NetworkType r1 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_3G     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tn.lib.util.networkinfo.NetworkType r1 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_4G     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tn.lib.util.networkinfo.NetworkType r1 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_5G     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f60340a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.fragment.RoomHomeFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomHomeFragment f60341a;

        c(RoomHomeFragment roomHomeFragment) {
            this.f60341a = roomHomeFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            super.onPageScrollStateChanged(i11);
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            super.onPageScrolled(i11, f11, i12);
        }

        public void onPageSelected(int i11) {
            RoomCacheAnimationView roomCacheAnimationView;
            boolean z10;
            super.onPageSelected(i11);
            q qVar = (q) this.f60341a.getMViewBinding();
            if (qVar != null && (roomCacheAnimationView = qVar.f50584d) != null) {
                int i12 = 0;
                if (i11 != this.f60341a.f60333k || !this.f60341a.W0()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    i12 = 8;
                }
                roomCacheAnimationView.setVisibility(i12);
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60342a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60342a = function1;
        }

        public final Function a() {
            return this.f60342a;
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
            this.f60342a.invoke(obj);
        }
    }

    private final void A1(Context context) {
        UploadView uploadView = new UploadView(context);
        uploadView.setPageName("room_home");
        if (!uploadView.isShow()) {
            uploadView.setVisibility(0);
            uploadView.setAlpha(1.0f);
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 == null || b11.isFinishing() || b11.isDestroyed()) {
                b11 = com.blankj.utilcode.util.a.b();
            }
            if (b11 != null && !b11.isFinishing() && !b11.isDestroyed()) {
                uploadView.show(b11);
            } else {
                return;
            }
        }
        uploadView.showFloatView(this.f60330h);
    }

    private final void T0() {
        RoomCacheAnimationView roomCacheAnimationView;
        RoomCacheAnimationView roomCacheAnimationView2;
        String string = com.transsion.baselib.report.launch.b.f1681a.b().getString("room_cache_data", "");
        this.f60337o = string;
        if (string == null || string.length() == 0) {
            q qVar = (q) getMViewBinding();
            if (qVar != null && (roomCacheAnimationView = qVar.f50584d) != null) {
                roomCacheAnimationView.setStatus(RoomCacheStatus.START);
                return;
            }
            return;
        }
        q qVar2 = (q) getMViewBinding();
        if (qVar2 != null && (roomCacheAnimationView2 = qVar2.f50584d) != null) {
            roomCacheAnimationView2.setStatus(RoomCacheStatus.END);
        }
    }

    private final IPublishApi U0() {
        return (IPublishApi) this.f60339q.getValue();
    }

    private final RoomViewModel V0() {
        return (RoomViewModel) this.f60329g.getValue();
    }

    /* access modifiers changed from: private */
    public final boolean W0() {
        String str;
        ConfigBean configBean = this.f60338p;
        String str2 = null;
        if (configBean != null) {
            str = configBean.getValue();
        } else {
            str = null;
        }
        if (!(str == null || str.length() == 0)) {
            ConfigBean configBean2 = this.f60338p;
            if (configBean2 != null) {
                str2 = configBean2.getValue();
            }
            if (Intrinsics.c(str2, "true")) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void Y0(RoomHomeFragment roomHomeFragment, View view) {
        roomHomeFragment.q1();
    }

    /* access modifiers changed from: private */
    public static final void Z0(RoomHomeFragment roomHomeFragment, View view) {
        roomHomeFragment.q1();
    }

    /* access modifiers changed from: private */
    public static final void a1(RoomHomeFragment roomHomeFragment, View view) {
        String string = com.transsion.baselib.report.launch.b.f1681a.b().getString("room_cache_data", "");
        if (string == null || string.length() == 0) {
            roomHomeFragment.w1();
            return;
        }
        IPostDetailApi q02 = roomHomeFragment.q0();
        if (q02 != null) {
            q02.n(roomHomeFragment.f60331i);
        }
    }

    private final void b1() {
        RoomCacheAnimationView roomCacheAnimationView;
        RoomCacheAnimationView roomCacheAnimationView2;
        c1();
        String str = this.f60337o;
        if (str == null || str.length() == 0) {
            q qVar = (q) getMViewBinding();
            if (qVar != null && (roomCacheAnimationView = qVar.f50584d) != null) {
                roomCacheAnimationView.setStatus(RoomCacheStatus.START);
                return;
            }
            return;
        }
        q qVar2 = (q) getMViewBinding();
        if (qVar2 != null && (roomCacheAnimationView2 = qVar2.f50584d) != null) {
            roomCacheAnimationView2.setStatus(RoomCacheStatus.END);
        }
    }

    private final void c1() {
        String str;
        RoomCacheAnimationView roomCacheAnimationView;
        RoomCacheAnimationView roomCacheAnimationView2;
        ConfigBean configBean = this.f60338p;
        String str2 = null;
        if (configBean != null) {
            str = configBean.getValue();
        } else {
            str = null;
        }
        if (!(str == null || str.length() == 0)) {
            ConfigBean configBean2 = this.f60338p;
            if (configBean2 != null) {
                str2 = configBean2.getValue();
            }
            if (Intrinsics.c(str2, "true")) {
                q qVar = (q) getMViewBinding();
                if (qVar != null && (roomCacheAnimationView2 = qVar.f50584d) != null) {
                    jg.c.k(roomCacheAnimationView2);
                    return;
                }
                return;
            }
        }
        q qVar2 = (q) getMViewBinding();
        if (qVar2 != null && (roomCacheAnimationView = qVar2.f50584d) != null) {
            jg.c.g(roomCacheAnimationView);
        }
    }

    /* access modifiers changed from: private */
    public static final void d1(RoomHomeFragment roomHomeFragment) {
        roomHomeFragment.r1();
    }

    /* access modifiers changed from: private */
    public static final void e1(RoomHomeFragment roomHomeFragment, AppBarLayout appBarLayout, int i11) {
        NestedSwipeRefreshLayout nestedSwipeRefreshLayout;
        boolean z10;
        q qVar = (q) roomHomeFragment.getMViewBinding();
        if (qVar != null && (nestedSwipeRefreshLayout = qVar.f50587g) != null) {
            if (i11 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            nestedSwipeRefreshLayout.setEnabled(z10);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit f1(RoomHomeFragment roomHomeFragment, RoomTabBean roomTabBean) {
        int i11;
        boolean z10;
        List<RoomTabItem> items;
        List<RoomTabItem> items2;
        List<RoomTabItem> items3;
        String value;
        List<RoomTabItem> items4;
        NetworkType c11 = m.f34545a.c();
        int i12 = -1;
        if (c11 == null) {
            i11 = -1;
        } else {
            i11 = b.f60340a[c11.ordinal()];
        }
        int i13 = 0;
        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            ConfigBean d11 = f.d(f.f2508c.a(), f60328s, false, 2, (Object) null);
            if (d11 == null || (value = d11.getValue()) == null) {
                z10 = false;
            } else {
                z10 = Boolean.parseBoolean(value);
            }
            if (!z10) {
                if (!(roomTabBean == null || (items = roomTabBean.getItems()) == null)) {
                    Iterator<RoomTabItem> it = items.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (Intrinsics.c(it.next().getTabId(), roomTabBean.getDefTabId())) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    i13 = i12;
                }
                roomHomeFragment.w0(i13);
                roomHomeFragment.initViewPager();
                roomHomeFragment.s0();
                return Unit.f74408a;
            } else if (roomTabBean == null || (items3 = roomTabBean.getItems()) == null) {
                if (!(roomTabBean == null || (items2 = roomTabBean.getItems()) == null)) {
                    Iterator<RoomTabItem> it2 = items2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        } else if (Intrinsics.c(it2.next().getTabId(), roomTabBean.getDefTabId())) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
                roomHomeFragment.w0(i13);
                roomHomeFragment.initViewPager();
                roomHomeFragment.s0();
                return Unit.f74408a;
            } else {
                Iterator<RoomTabItem> it3 = items3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    } else if (Intrinsics.c(it3.next().getTabId(), "images")) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        } else {
            if (!(roomTabBean == null || (items4 = roomTabBean.getItems()) == null)) {
                Iterator<RoomTabItem> it4 = items4.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    } else if (Intrinsics.c(it4.next().getTabId(), roomTabBean.getDefTabId())) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            roomHomeFragment.w0(i13);
            roomHomeFragment.initViewPager();
            roomHomeFragment.s0();
            return Unit.f74408a;
        }
        i12 = i13;
        i13 = i12;
        roomHomeFragment.w0(i13);
        roomHomeFragment.initViewPager();
        roomHomeFragment.s0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(RoomHomeFragment roomHomeFragment, RoomBean roomBean) {
        List<RoomItem> list;
        CommunityRoomsView communityRoomsView;
        CommunityRoomsView communityRoomsView2;
        q qVar;
        CommunityRoomsView communityRoomsView3;
        CommunityRoomsView communityRoomsView4;
        List<RoomItem> list2 = null;
        if (roomBean != null) {
            list = roomBean.getItems();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            q qVar2 = (q) roomHomeFragment.getMViewBinding();
            if (!((qVar2 != null && (communityRoomsView4 = qVar2.f50590j) != null && communityRoomsView4.getVisibility() == 0) || (qVar = (q) roomHomeFragment.getMViewBinding()) == null || (communityRoomsView3 = qVar.f50590j) == null)) {
                jg.c.k(communityRoomsView3);
            }
            q qVar3 = (q) roomHomeFragment.getMViewBinding();
            if (!(qVar3 == null || (communityRoomsView2 = qVar3.f50590j) == null)) {
                if (roomBean != null) {
                    list2 = roomBean.getItems();
                }
                Intrinsics.e(list2);
                communityRoomsView2.setList(list2);
            }
            q qVar4 = (q) roomHomeFragment.getMViewBinding();
            if (!(qVar4 == null || (communityRoomsView = qVar4.f50590j) == null)) {
                communityRoomsView.setReportName("room_home", "room_home_community");
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final IPublishApi h1() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    private final void i1() {
        q0 q0Var = new q0(this);
        String name = PublishResult.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, q0Var);
    }

    /* access modifiers changed from: private */
    public static final Unit j1(RoomHomeFragment roomHomeFragment, PublishResult publishResult) {
        Intrinsics.h(publishResult, "it");
        roomHomeFragment.u1(publishResult);
        return Unit.f74408a;
    }

    private final void k1() {
        t0 t0Var = new t0(this);
        String name = JoinRoomEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, t0Var);
    }

    /* access modifiers changed from: private */
    public static final Unit l1(RoomHomeFragment roomHomeFragment, JoinRoomEvent joinRoomEvent) {
        CommunityRoomsView communityRoomsView;
        List<RoomItem> dataList;
        Object obj;
        Context context;
        Intrinsics.h(joinRoomEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (joinRoomEvent.getJoin()) {
            Context context2 = roomHomeFragment.getContext();
            if (context2 != null) {
                RoomViewModel.u(roomHomeFragment.V0(), context2, (String) null, 0, 6, (Object) null);
            }
        } else {
            q qVar = (q) roomHomeFragment.getMViewBinding();
            if (!(qVar == null || (communityRoomsView = qVar.f50590j) == null || (dataList = communityRoomsView.getDataList()) == null)) {
                Iterator it = dataList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.c(((RoomItem) obj).getGroupId(), joinRoomEvent.getGroupId())) {
                        break;
                    }
                }
                if (!(((RoomItem) obj) == null || (context = roomHomeFragment.getContext()) == null)) {
                    RoomViewModel.u(roomHomeFragment.V0(), context, (String) null, 0, 6, (Object) null);
                }
            }
        }
        return Unit.f74408a;
    }

    private final void loadData() {
        Context context = getContext();
        if (context != null) {
            RoomViewModel.u(V0(), context, (String) null, 0, 6, (Object) null);
        }
    }

    private final void m1() {
        r0 r0Var = new r0(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = RoomHomeCacheEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        Lifecycle.State state = Lifecycle.State.CREATED;
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name, state, y0.c().d(), false, r0Var);
        s0 s0Var = new s0();
        String name2 = RoomHomeRefreshCacheEvent.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).observeEvent(this, name2, state, y0.c().d(), false, s0Var);
    }

    /* access modifiers changed from: private */
    public static final Unit n1(RoomHomeFragment roomHomeFragment, RoomHomeCacheEvent roomHomeCacheEvent) {
        RoomCacheAnimationView roomCacheAnimationView;
        Intrinsics.h(roomHomeCacheEvent, "it");
        q qVar = (q) roomHomeFragment.getMViewBinding();
        if (!(qVar == null || (roomCacheAnimationView = qVar.f50584d) == null)) {
            roomCacheAnimationView.setStatus(RoomCacheStatus.END);
        }
        roomHomeFragment.f60337o = com.transsion.baselib.report.launch.b.f1681a.b().getString("room_cache_data", "");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o1(RoomHomeRefreshCacheEvent roomHomeRefreshCacheEvent) {
        Intrinsics.h(roomHomeRefreshCacheEvent, "it");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void p1(RoomHomeFragment roomHomeFragment) {
        ViewPager2 z02 = roomHomeFragment.z0();
        if (z02 != null) {
            z02.setCurrentItem(roomHomeFragment.o0(), false);
        }
        h.f50200a.q(false);
    }

    private final void r1() {
        ep.b bVar;
        loadData();
        T0();
        Fragment fragment = (Fragment) this.f60332j.get(Integer.valueOf(r0()));
        if (fragment != null) {
            if (fragment instanceof ep.b) {
                bVar = (ep.b) fragment;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar.doRefresh(new e1(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit s1(RoomHomeFragment roomHomeFragment) {
        NestedSwipeRefreshLayout nestedSwipeRefreshLayout;
        q qVar;
        NestedSwipeRefreshLayout nestedSwipeRefreshLayout2;
        q qVar2 = (q) roomHomeFragment.getMViewBinding();
        if (!(qVar2 == null || (nestedSwipeRefreshLayout = qVar2.f50587g) == null || !nestedSwipeRefreshLayout.isRefreshing() || (qVar = (q) roomHomeFragment.getMViewBinding()) == null || (nestedSwipeRefreshLayout2 = qVar.f50587g) == null)) {
            nestedSwipeRefreshLayout2.setRefreshing(false);
        }
        return Unit.f74408a;
    }

    private final void t1(boolean z10) {
        String str;
        String str2;
        List<RoomTabItem> items;
        RoomTabItem roomTabItem;
        String tabId;
        if (z10) {
            str = "tab_refresh";
        } else {
            str = "feed_error";
        }
        Map m11 = MapsKt.m(TuplesKt.a("opt_type", str));
        try {
            Result.Companion companion = Result.Companion;
            RoomTabBean roomTabBean = (RoomTabBean) V0().G().f();
            if (roomTabBean == null || (items = roomTabBean.getItems()) == null || (roomTabItem = items.get(r0())) == null || (tabId = roomTabItem.getTabId()) == null) {
                str2 = null;
            } else {
                str2 = (String) m11.put("subpage_name", "room_home_" + tabId);
            }
            Result.m1constructorimpl(str2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        i.f61672a.p("room_home", m11);
    }

    /* access modifiers changed from: private */
    public static final void v1(RoomHomeFragment roomHomeFragment) {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        roomHomeFragment.A1(a11);
    }

    private final void w1() {
        RequestCacheRoomDialog a11 = RequestCacheRoomDialog.f60239g.a();
        a11.t0(new u0(this));
        Dialog dialog = a11.getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        a11.j0(new v0());
        a11.k0(getContext(), "room_cache_dialog");
    }

    /* access modifiers changed from: private */
    public static final Unit x1(RoomHomeFragment roomHomeFragment) {
        q qVar;
        RoomCacheAnimationView roomCacheAnimationView;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return Unit.f74408a;
        }
        IPostDetailApi q02 = roomHomeFragment.q0();
        if (q02 != null) {
            q02.g(roomHomeFragment.f60331i, false);
        }
        String str = roomHomeFragment.f60337o;
        if (!((str != null && str.length() != 0) || (qVar = (q) roomHomeFragment.getMViewBinding()) == null || (roomCacheAnimationView = qVar.f50584d) == null)) {
            roomCacheAnimationView.setStatus(RoomCacheStatus.LOADING);
        }
        return Unit.f74408a;
    }

    private final void z1() {
        BubbleTextView bubbleTextView;
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        if (!bVar.b().getBoolean("show_room_cache_guide", false) && W0()) {
            e eVar = new e(this);
            q qVar = (q) getMViewBinding();
            if (!(qVar == null || (bubbleTextView = qVar.f50582b) == null)) {
                jg.c.k(bubbleTextView);
            }
            q qVar2 = (q) getMViewBinding();
            if (qVar2 != null && qVar2.f50582b != null) {
                eVar.start();
                bVar.b().putBoolean("show_room_cache_guide", true);
            }
        }
    }

    public int A() {
        return r0();
    }

    public void F() {
        T0();
    }

    public void O() {
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
    }

    /* renamed from: X0 */
    public q getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        q c11 = q.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void e(boolean z10) {
        NestedSwipeRefreshLayout nestedSwipeRefreshLayout;
        AppBarLayout appBarLayout;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        t1(z10);
        q qVar = (q) getMViewBinding();
        if (!(qVar == null || (appBarLayout = qVar.f50583c) == null)) {
            appBarLayout.setExpanded(true);
        }
        q qVar2 = (q) getMViewBinding();
        if (!(qVar2 == null || (nestedSwipeRefreshLayout = qVar2.f50587g) == null)) {
            nestedSwipeRefreshLayout.setRefreshing(true);
        }
        r1();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        ViewPager2 viewPager2;
        RoomCacheAnimationView roomCacheAnimationView;
        GradientTextView gradientTextView;
        AppCompatImageView appCompatImageView;
        q qVar = (q) getMViewBinding();
        if (!(qVar == null || (appCompatImageView = qVar.f50585e) == null)) {
            appCompatImageView.setOnClickListener(new p0(this));
        }
        q qVar2 = (q) getMViewBinding();
        if (!(qVar2 == null || (gradientTextView = qVar2.f50589i) == null)) {
            gradientTextView.setOnClickListener(new x0(this));
        }
        q qVar3 = (q) getMViewBinding();
        if (!(qVar3 == null || (roomCacheAnimationView = qVar3.f50584d) == null)) {
            roomCacheAnimationView.setOnClickListener(new y0(this));
        }
        q qVar4 = (q) getMViewBinding();
        if (qVar4 != null && (viewPager2 = qVar4.f50591k) != null) {
            viewPager2.registerOnPageChangeCallback(new c(this));
        }
    }

    public void initViewData() {
        AppCompatImageView appCompatImageView;
        AppBarLayout appBarLayout;
        NestedSwipeRefreshLayout nestedSwipeRefreshLayout;
        q qVar = (q) getMViewBinding();
        if (!(qVar == null || (nestedSwipeRefreshLayout = qVar.f50587g) == null)) {
            nestedSwipeRefreshLayout.setProgressBackgroundColorSchemeColor(androidx.core.content.b.getColor(nestedSwipeRefreshLayout.getContext(), R$color.bg_01));
            nestedSwipeRefreshLayout.setColorSchemeColors(androidx.core.content.b.getColor(nestedSwipeRefreshLayout.getContext(), R$color.main_gradient_center), androidx.core.content.b.getColor(nestedSwipeRefreshLayout.getContext(), R$color.main_gradient_start));
            nestedSwipeRefreshLayout.setOnRefreshListener(new a1(this));
        }
        q qVar2 = (q) getMViewBinding();
        if (!(qVar2 == null || (appBarLayout = qVar2.f50583c) == null)) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.g) new b1(this));
        }
        q qVar3 = (q) getMViewBinding();
        if (!(qVar3 == null || (appCompatImageView = qVar3.f50585e) == null || (getActivity() instanceof RoomHomeActivity))) {
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = com.transsion.usercenter.setting.labelsfeedback.a.b(104);
            appCompatImageView.setLayoutParams(marginLayoutParams);
        }
        b1();
    }

    public void initViewModel() {
        super.initViewModel();
        V0().v().j(this, new d(new c1(this)));
        V0().G().j(this, new d(new d1(this)));
        i1();
        k1();
        m1();
    }

    public void lazyLoadData() {
        V0().H();
        loadData();
    }

    public void lazyLoadWithoutNet() {
        V0().H();
        loadData();
    }

    public Fragment m0(int i11) {
        Fragment fragment;
        List<RoomTabItem> items;
        RoomTabItem roomTabItem;
        WebFragmentV2 webFragmentV2;
        Fragment fragment2;
        Fragment fragment3;
        Fragment fragment4;
        q qVar;
        RoomCacheAnimationView roomCacheAnimationView;
        RoomCacheAnimationView roomCacheAnimationView2;
        Fragment fragment5 = null;
        try {
            RoomTabBean roomTabBean = (RoomTabBean) V0().G().f();
            if (!(roomTabBean == null || (items = roomTabBean.getItems()) == null || (roomTabItem = items.get(i11)) == null)) {
                String tabId = roomTabItem.getTabId();
                if (Intrinsics.c(tabId, RoomTabId.EXPLORE.getValue())) {
                    IPostDetailApi q02 = q0();
                    if (q02 != null) {
                        webFragmentV2 = q02.d(this.f60336n, this.f60334l, this.f60335m);
                    } else {
                        webFragmentV2 = null;
                    }
                    this.f60333k = i11;
                    if (r0() == i11) {
                        q qVar2 = (q) getMViewBinding();
                        if (qVar2 == null || (roomCacheAnimationView2 = qVar2.f50584d) == null || roomCacheAnimationView2.getVisibility() != 0) {
                            if (!(!W0() || (qVar = (q) getMViewBinding()) == null || (roomCacheAnimationView = qVar.f50584d) == null)) {
                                jg.c.k(roomCacheAnimationView);
                            }
                        }
                    }
                    this.f60331i = webFragmentV2;
                    this.f60332j.put(Integer.valueOf(i11), webFragmentV2);
                } else if (Intrinsics.c(tabId, RoomTabId.NEARBY.getValue())) {
                    IPostDetailApi q03 = q0();
                    if (q03 != null) {
                        fragment4 = q03.l(this.f60336n);
                    } else {
                        fragment4 = null;
                    }
                    this.f60332j.put(Integer.valueOf(i11), webFragmentV2);
                } else if (Intrinsics.c(tabId, RoomTabId.DISCOVER.getValue())) {
                    IPostDetailApi q04 = q0();
                    if (q04 != null) {
                        fragment3 = q04.b(this.f60336n, roomTabItem, i11);
                    } else {
                        fragment3 = null;
                    }
                    this.f60332j.put(Integer.valueOf(i11), webFragmentV2);
                } else if (Intrinsics.c(roomTabItem.getType(), RoomTabType.H5.getValue())) {
                    WebFragmentV2 b11 = WebFragmentV2.A.b();
                    Pair a11 = TuplesKt.a("url", roomTabItem.getUrl());
                    Boolean bool = Boolean.TRUE;
                    b11.setArguments(androidx.core.os.d.b(a11, TuplesKt.a(WebConstants.FIELD_STATUS_BAR_HIDDEN, bool), TuplesKt.a(WebConstants.FIELD_TOOL_BAR_HIDDEN, bool)));
                    webFragmentV2 = b11;
                } else {
                    IPostDetailApi q05 = q0();
                    if (q05 != null) {
                        fragment2 = q05.c(this.f60336n, roomTabItem, i11);
                    } else {
                        fragment2 = null;
                    }
                    this.f60332j.put(Integer.valueOf(i11), webFragmentV2);
                }
                if (webFragmentV2 != null) {
                    return webFragmentV2;
                }
            }
            IPostDetailApi q06 = q0();
            if (q06 != null) {
                fragment = q06.d(this.f60336n, this.f60334l, this.f60335m);
            } else {
                fragment = null;
            }
            this.f60331i = fragment;
            return fragment;
        } catch (Throwable unused) {
            IPostDetailApi q07 = q0();
            if (q07 != null) {
                fragment5 = q07.d(this.f60336n, this.f60334l, this.f60335m);
            }
            this.f60331i = fragment5;
            return fragment5;
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b("room_home", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str3 = null;
        if (arguments != null) {
            str = arguments.getString("post_id");
        } else {
            str = null;
        }
        this.f60334l = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("ops");
        } else {
            str2 = null;
        }
        this.f60335m = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("parent_type");
        }
        this.f60336n = str3;
    }

    public void onResume() {
        ViewPager2 z02;
        super.onResume();
        z1();
        c1();
        if (h.f50200a.f() && (z02 = z0()) != null) {
            z02.postDelayed(new f1(this), 200);
        }
    }

    public void onStart() {
        super.onStart();
    }

    public void q1() {
        IPublishApi U0;
        Context context = getContext();
        if (context != null && (U0 = U0()) != null) {
            U0.b(context);
        }
    }

    public void retryLoadData() {
        loadData();
    }

    public void t() {
        RoomCacheAnimationView roomCacheAnimationView;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        q qVar = (q) getMViewBinding();
        if (!(qVar == null || (roomCacheAnimationView = qVar.f50584d) == null)) {
            roomCacheAnimationView.setStatus(RoomCacheStatus.LOADING);
        }
        IPostDetailApi q02 = q0();
        if (q02 != null) {
            q02.g(this.f60331i, true);
        }
    }

    public MagicIndicator u0() {
        q qVar = (q) getMViewBinding();
        if (qVar != null) {
            return qVar.f50586f;
        }
        return null;
    }

    public final void u1(PublishResult publishResult) {
        Integer num;
        q qVar;
        AppCompatImageView appCompatImageView;
        this.f60330h = publishResult;
        if (publishResult != null) {
            num = Integer.valueOf(publishResult.getState());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0 && (qVar = (q) getMViewBinding()) != null && (appCompatImageView = qVar.f50585e) != null) {
            appCompatImageView.postDelayed(new w0(this), 1500);
        }
    }

    public void v0(int i11) {
        NestedSwipeRefreshLayout nestedSwipeRefreshLayout;
        q qVar = (q) getMViewBinding();
        if (qVar != null && (nestedSwipeRefreshLayout = qVar.f50587g) != null) {
            nestedSwipeRefreshLayout.setEnabled(this.f60332j.containsKey(Integer.valueOf(i11)));
        }
    }

    public void x0(RoomHomeTabTitleView roomHomeTabTitleView, int i11, List list) {
        Intrinsics.h(roomHomeTabTitleView, "tabView");
        Intrinsics.h(list, "tabList");
        RoomTabItem roomTabItem = (RoomTabItem) list.get(i11);
        roomHomeTabTitleView.setTitle(roomTabItem.getName());
        roomHomeTabTitleView.setBadge(roomTabItem);
    }

    public void y(String str) {
        ViewPager2 viewPager2;
        String str2;
        HashMap g11;
        HashMap g12;
        if (!(str == null || str.length() == 0)) {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g12 = logViewConfig.g()) == null)) {
                String str3 = (String) g12.put(WebConstants.PAGE_FROM, str);
            }
            if (getActivity() instanceof RoomHomeActivity) {
                str2 = "sub_page";
            } else {
                str2 = "main";
            }
            hj.b logViewConfig2 = getLogViewConfig();
            if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
                String str4 = (String) g11.put("container_name", str2);
            }
        }
        q qVar = (q) getMViewBinding();
        if (qVar != null && (viewPager2 = qVar.f50591k) != null) {
            viewPager2.setCurrentItem(n0());
        }
    }

    public List y0() {
        List<RoomTabItem> items;
        ArrayList arrayList = new ArrayList();
        RoomTabBean roomTabBean = (RoomTabBean) V0().G().f();
        if (!(roomTabBean == null || (items = roomTabBean.getItems()) == null)) {
            for (RoomTabItem add : items) {
                arrayList.add(add);
            }
        }
        return arrayList;
    }

    public ViewPager2 z0() {
        q qVar = (q) getMViewBinding();
        if (qVar != null) {
            return qVar.f50591k;
        }
        return null;
    }

    /* compiled from: source */
    public static final class e extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomHomeFragment f60343a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(RoomHomeFragment roomHomeFragment) {
            super(5000, 1000);
            this.f60343a = roomHomeFragment;
        }

        public void onFinish() {
            BubbleTextView bubbleTextView;
            q qVar = (q) this.f60343a.getMViewBinding();
            if (qVar != null && (bubbleTextView = qVar.f50582b) != null) {
                jg.c.g(bubbleTextView);
            }
        }

        public void onTick(long j11) {
        }
    }

    /* access modifiers changed from: private */
    public static final void y1(DialogInterface dialogInterface) {
    }
}
