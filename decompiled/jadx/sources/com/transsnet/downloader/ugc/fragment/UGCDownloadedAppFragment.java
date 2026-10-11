package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.home.p000enum.BottomTabType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel;
import com.transsnet.downloader.ugc.widget.UGCForyouLoadMoreView;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.widget.UGCSecondTabTitleView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import nh.m;
import py.p0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 j2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00027;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J1\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u0012H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0010H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00052\u0006\u00101\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u0004R\u0014\u00109\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010?\u001a\u00020:8BX\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0002¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\bF\u0010<\u001a\u0004\bG\u0010HR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\f0J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u00108R\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\u0016\u0010e\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010`R\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lcom/transsnet/downloader/ugc/fragment/UGCDownloadedAppFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lpy/p0;", "<init>", "()V", "", "t0", "initViewModel", "E0", "m0", "D0", "C0", "", "p0", "()Ljava/lang/String;", "B0", "", "hasMore", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "videos", "isFromCache", "F0", "(ZLjava/util/List;Z)V", "video", "", "position", "A0", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;I)V", "Landroidx/recyclerview/widget/RecyclerView$l;", "l0", "()Landroidx/recyclerview/widget/RecyclerView$l;", "newTabs", "I0", "(Ljava/util/List;)V", "J0", "x0", "isShowTitleLayout", "Landroid/view/View;", "getEmptyView", "(Z)Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "s0", "(Landroid/view/LayoutInflater;)Lpy/p0;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "initListener", "lazyLoadData", "a", "Ljava/lang/String;", "TAG", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "b", "Lkotlin/Lazy;", "n0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Lcom/transsnet/downloader/ugc/viewmodel/UGCForYouViewModel;", "c", "r0", "()Lcom/transsnet/downloader/ugc/viewmodel/UGCForYouViewModel;", "forYouViewModel", "Lcom/transsnet/downloader/ugc/viewmodel/b;", "d", "q0", "()Lcom/transsnet/downloader/ugc/viewmodel/b;", "forYouCacheViewModel", "", "e", "Ljava/util/List;", "subTabList", "f", "I", "selectTabIndex", "g", "subTabTitleArg", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "h", "Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "commonNavigator", "Lcom/transsnet/downloader/ugc/fragment/UGCDownloadedAppFragment$b;", "i", "Lcom/transsnet/downloader/ugc/fragment/UGCDownloadedAppFragment$b;", "commonNavigatorAdapter", "Lcom/transsnet/downloader/ugc/adapter/UGCDownloadStaggeredAdapter;", "j", "Lcom/transsnet/downloader/ugc/adapter/UGCDownloadStaggeredAdapter;", "emptyForYouAdapter", "k", "Z", "forYouRequested", "l", "isLoadingForYou", "m", "isShowingEmpty", "Lcom/transsnet/downloader/ugc/fragment/UGCDownloadedListFragment;", "n", "Lcom/transsnet/downloader/ugc/fragment/UGCDownloadedListFragment;", "allOnlyFragment", "o", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCDownloadedAppFragment extends BaseFragment<p0> {

    /* renamed from: o  reason: collision with root package name */
    public static final a f71682o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f71683a = "UGCDownloadedAppFragment";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f71684b = FragmentViewModelLazyKt.a(this, Reflection.b(DownloadViewModel.class), new UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$1(this), new UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f71685c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f71686d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final List f71687e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f71688f;

    /* renamed from: g  reason: collision with root package name */
    private String f71689g;

    /* renamed from: h  reason: collision with root package name */
    private ORCommonNavigator f71690h;

    /* renamed from: i  reason: collision with root package name */
    private b f71691i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public UGCDownloadStaggeredAdapter f71692j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f71693k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f71694l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f71695m;

    /* renamed from: n  reason: collision with root package name */
    private UGCDownloadedListFragment f71696n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCDownloadedAppFragment a(String str) {
            UGCDownloadedAppFragment uGCDownloadedAppFragment = new UGCDownloadedAppFragment();
            uGCDownloadedAppFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("arg_sub_tab_title", str)));
            return uGCDownloadedAppFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ik.a {

        /* renamed from: b  reason: collision with root package name */
        private final ViewPager2 f71697b;

        /* renamed from: c  reason: collision with root package name */
        private final List f71698c;

        public b(ViewPager2 viewPager2, List list) {
            Intrinsics.h(list, "tabList");
            this.f71697b = viewPager2;
            this.f71698c = list;
        }

        /* access modifiers changed from: private */
        public static final void j(b bVar, int i11, View view) {
            ViewPager2 viewPager2 = bVar.f71697b;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(i11, true);
            }
        }

        public int a() {
            return this.f71698c.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(0, 0, 0);
            return linePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            UGCSecondTabTitleView uGCSecondTabTitleView = new UGCSecondTabTitleView(context);
            uGCSecondTabTitleView.setTitle((String) this.f71698c.get(i11));
            uGCSecondTabTitleView.setOnClickListener(new t(this, i11));
            return uGCSecondTabTitleView;
        }

        public LinearLayout.LayoutParams h(Context context, int i11) {
            int i12;
            Intrinsics.h(context, "context");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            int b11 = dk.a.b(4);
            int i13 = 0;
            if (i11 == 0) {
                i13 = b11 * 3;
                i12 = 0;
            } else if (i11 == this.f71698c.size() - 1) {
                i12 = b11 * 3;
            } else {
                i12 = 0;
            }
            layoutParams.setMarginStart(i13);
            layoutParams.setMarginEnd(i12);
            return layoutParams;
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadedAppFragment f71699a;

        c(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
            this.f71699a = uGCDownloadedAppFragment;
        }

        /* JADX WARNING: type inference failed for: r4v1, types: [android.view.ViewGroup$LayoutParams] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void getItemOffsets(android.graphics.Rect r3, android.view.View r4, androidx.recyclerview.widget.RecyclerView r5, androidx.recyclerview.widget.RecyclerView.y r6) {
            /*
                r2 = this;
                java.lang.String r0 = "outRect"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                java.lang.String r0 = "view"
                kotlin.jvm.internal.Intrinsics.h(r4, r0)
                java.lang.String r0 = "parent"
                kotlin.jvm.internal.Intrinsics.h(r5, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.Intrinsics.h(r6, r0)
                int r6 = r5.getChildAdapterPosition(r4)
                r0 = -1
                if (r6 != r0) goto L_0x001c
                return
            L_0x001c:
                com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment r0 = r2.f71699a
                com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r0 = r0.f71692j
                if (r0 == 0) goto L_0x0078
                java.lang.Object r6 = r0.f0(r6)
                com.transsnet.downloader.ugc.adapter.c r6 = (com.transsnet.downloader.ugc.adapter.c) r6
                if (r6 != 0) goto L_0x002d
                goto L_0x0078
            L_0x002d:
                boolean r6 = r6 instanceof com.transsnet.downloader.ugc.adapter.c.e
                if (r6 == 0) goto L_0x0078
                androidx.recyclerview.widget.RecyclerView$m r5 = r5.getLayoutManager()
                boolean r6 = r5 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
                r0 = 0
                if (r6 == 0) goto L_0x003d
                androidx.recyclerview.widget.StaggeredGridLayoutManager r5 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r5
                goto L_0x003e
            L_0x003d:
                r5 = r0
            L_0x003e:
                if (r5 != 0) goto L_0x0041
                return
            L_0x0041:
                android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
                boolean r5 = r4 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.b
                if (r5 == 0) goto L_0x004c
                r0 = r4
                androidx.recyclerview.widget.StaggeredGridLayoutManager$b r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.b) r0
            L_0x004c:
                if (r0 != 0) goto L_0x004f
                return
            L_0x004f:
                int r4 = r0.a()
                r5 = 12
                int r5 = dk.a.b(r5)
                r6 = 8
                int r0 = dk.a.b(r6)
                if (r4 == 0) goto L_0x006c
                r1 = 1
                if (r4 == r1) goto L_0x0065
                goto L_0x0072
            L_0x0065:
                int r0 = r0 / 2
                r3.left = r0
                r3.right = r5
                goto L_0x0072
            L_0x006c:
                r3.left = r5
                int r0 = r0 / 2
                r3.right = r0
            L_0x0072:
                int r4 = dk.a.b(r6)
                r3.bottom = r4
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment.c.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$y):void");
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71700a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71700a = function1;
        }

        public final Function a() {
            return this.f71700a;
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
            this.f71700a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class e extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadedAppFragment f71701a;

        e(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
            this.f71701a = uGCDownloadedAppFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            p0 p0Var = (p0) this.f71701a.getMViewBinding();
            if (p0Var != null && (magicIndicator = p0Var.f76596d) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            p0 p0Var = (p0) this.f71701a.getMViewBinding();
            if (p0Var != null && (magicIndicator = p0Var.f76596d) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            p0 p0Var = (p0) this.f71701a.getMViewBinding();
            if (!(p0Var == null || (magicIndicator = p0Var.f76596d) == null)) {
                magicIndicator.onPageSelected(i11);
            }
            this.f71701a.f71688f = i11;
        }
    }

    /* compiled from: source */
    public static final class f extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCDownloadedAppFragment f71702a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f71703b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(UGCDownloadedAppFragment uGCDownloadedAppFragment, String str) {
            super((Fragment) uGCDownloadedAppFragment);
            this.f71702a = uGCDownloadedAppFragment;
            this.f71703b = str;
        }

        public Fragment createFragment(int i11) {
            String str = (String) CollectionsKt.l0(this.f71702a.f71687e, i11);
            if (str == null) {
                str = "";
            }
            if (Intrinsics.c(str, this.f71703b)) {
                str = "TAB_ALL";
            }
            return UGCDownloadedListFragment.f71704m.a(str);
        }

        public int getItemCount() {
            return this.f71702a.f71687e.size();
        }
    }

    public UGCDownloadedAppFragment() {
        UGCDownloadedAppFragment$special$$inlined$viewModels$default$1 uGCDownloadedAppFragment$special$$inlined$viewModels$default$1 = new UGCDownloadedAppFragment$special$$inlined$viewModels$default$1(this);
        this.f71685c = FragmentViewModelLazyKt.a(this, Reflection.b(UGCForYouViewModel.class), new UGCDownloadedAppFragment$special$$inlined$viewModels$default$2(uGCDownloadedAppFragment$special$$inlined$viewModels$default$1), new UGCDownloadedAppFragment$special$$inlined$viewModels$default$3(uGCDownloadedAppFragment$special$$inlined$viewModels$default$1, this));
        this.f71686d = FragmentViewModelLazyKt.a(this, Reflection.b(com.transsnet.downloader.ugc.viewmodel.b.class), new UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$3(this), new UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$4(this));
        this.f71687e = new ArrayList();
    }

    private final void A0(UGCVideo uGCVideo, int i11) {
        String ugcVideoId = uGCVideo.getUgcVideoId();
        if (ugcVideoId != null && ugcVideoId.length() != 0) {
            pv.b.b(uGCVideo, (Function1) null, 1, (Object) null);
            com.transsnet.downloader.ugc.util.e.f71828a.b("ugc_downloaded_app", uGCVideo, i11);
        }
    }

    private final void B0() {
        String p02 = p0();
        if (q0().d(p02)) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f71683a;
            int size = q0().c(p02).size();
            a.C0299a.f(aVar, str, "requestForYouIfNeeded: use cached data, cacheKey=" + p02 + ", size=" + size, false, 4, (Object) null);
            F0(q0().e(p02), q0().c(p02), true);
            this.f71693k = true;
        } else if (!this.f71693k && r0().h().f() == null && m.f34545a.e()) {
            this.f71693k = true;
            this.f71694l = true;
            r0().g(true);
        }
    }

    private final void C0() {
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        CoordinatorLayout coordinatorLayout;
        a.C0299a.f(lg.a.f27369a, this.f71683a, "showAllOnly", false, 4, (Object) null);
        this.f71695m = false;
        p0 p0Var = (p0) getMViewBinding();
        if (!(p0Var == null || (coordinatorLayout = p0Var.f76595c) == null)) {
            jg.c.g(coordinatorLayout);
        }
        p0 p0Var2 = (p0) getMViewBinding();
        if (!(p0Var2 == null || (frameLayout = p0Var2.f76594b) == null)) {
            jg.c.k(frameLayout);
        }
        p0 p0Var3 = (p0) getMViewBinding();
        if (!(p0Var3 == null || (recyclerView = p0Var3.f76597e) == null)) {
            jg.c.g(recyclerView);
        }
        if (this.f71696n == null) {
            this.f71696n = UGCDownloadedListFragment.f71704m.a("TAB_ALL");
            w p11 = getChildFragmentManager().p();
            int i11 = R$id.fl_all_only;
            UGCDownloadedListFragment uGCDownloadedListFragment = this.f71696n;
            Intrinsics.e(uGCDownloadedListFragment);
            p11.s(i11, uGCDownloadedListFragment).j();
        }
    }

    private final void D0() {
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        CoordinatorLayout coordinatorLayout;
        this.f71695m = false;
        p0 p0Var = (p0) getMViewBinding();
        if (!(p0Var == null || (coordinatorLayout = p0Var.f76595c) == null)) {
            jg.c.k(coordinatorLayout);
        }
        p0 p0Var2 = (p0) getMViewBinding();
        if (!(p0Var2 == null || (frameLayout = p0Var2.f76594b) == null)) {
            jg.c.g(frameLayout);
        }
        p0 p0Var3 = (p0) getMViewBinding();
        if (p0Var3 != null && (recyclerView = p0Var3.f76597e) != null) {
            jg.c.g(recyclerView);
        }
    }

    private final void E0() {
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        CoordinatorLayout coordinatorLayout;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71683a;
        boolean z10 = this.f71695m;
        a.C0299a.f(aVar, str, "showEmptyState, isShowingEmpty:" + z10, false, 4, (Object) null);
        this.f71695m = true;
        p0 p0Var = (p0) getMViewBinding();
        if (!(p0Var == null || (coordinatorLayout = p0Var.f76595c) == null)) {
            jg.c.g(coordinatorLayout);
        }
        p0 p0Var2 = (p0) getMViewBinding();
        if (!(p0Var2 == null || (frameLayout = p0Var2.f76594b) == null)) {
            jg.c.g(frameLayout);
        }
        p0 p0Var3 = (p0) getMViewBinding();
        if (!(p0Var3 == null || (recyclerView = p0Var3.f76597e) == null)) {
            jg.c.k(recyclerView);
        }
        m0();
        B0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x003b A[EDGE_INSN: B:110:0x003b->B:13:0x003b ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00da A[LOOP:2: B:42:0x00d4->B:44:0x00da, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void F0(boolean r23, java.util.List r24, boolean r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r25
            r3 = 0
            r0.f71694l = r3
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r4 = r0.f71692j
            if (r4 == 0) goto L_0x001b
            java.util.List r4 = r4.getData()
            if (r4 == 0) goto L_0x001b
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.U0(r4)
            if (r4 != 0) goto L_0x0020
        L_0x001b:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x0020:
            if (r2 == 0) goto L_0x002a
            com.transsnet.downloader.ugc.fragment.q r5 = new com.transsnet.downloader.ugc.fragment.q
            r5.<init>()
            kotlin.collections.CollectionsKt.I(r4, r5)
        L_0x002a:
            r5 = r4
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r6 = r5 instanceof java.util.Collection
            r7 = 1
            if (r6 == 0) goto L_0x003d
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L_0x003d
        L_0x003b:
            r8 = r3
            goto L_0x0056
        L_0x003d:
            java.util.Iterator r8 = r5.iterator()
        L_0x0041:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x003b
            java.lang.Object r9 = r8.next()
            com.transsnet.downloader.ugc.adapter.c r9 = (com.transsnet.downloader.ugc.adapter.c) r9
            boolean r10 = r9 instanceof com.transsnet.downloader.ugc.adapter.c.e
            if (r10 != 0) goto L_0x0055
            boolean r9 = r9 instanceof com.transsnet.downloader.ugc.adapter.c.f
            if (r9 == 0) goto L_0x0041
        L_0x0055:
            r8 = r7
        L_0x0056:
            lg.a$a r15 = lg.a.f27369a
            java.lang.String r10 = r0.f71683a
            r14 = 0
            if (r24 == 0) goto L_0x0066
            int r9 = r24.size()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L_0x0067
        L_0x0066:
            r9 = r14
        L_0x0067:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "updateForYouList: hasExistingForYou："
            r11.append(r12)
            r11.append(r8)
            java.lang.String r12 = "， size:"
            r11.append(r12)
            r11.append(r9)
            java.lang.String r9 = ", isFromCache:"
            r11.append(r9)
            r11.append(r2)
            java.lang.String r11 = r11.toString()
            r13 = 4
            r2 = 0
            r12 = 0
            r9 = r15
            r14 = r2
            lg.a.C0299a.f(r9, r10, r11, r12, r13, r14)
            r2 = r24
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x009c
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x009f
        L_0x009c:
            r2 = 0
            goto L_0x0212
        L_0x009f:
            if (r8 != 0) goto L_0x00e9
            if (r6 == 0) goto L_0x00ad
            r2 = r5
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x00ad
            goto L_0x00c2
        L_0x00ad:
            java.util.Iterator r2 = r5.iterator()
        L_0x00b1:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x00c2
            java.lang.Object r5 = r2.next()
            com.transsnet.downloader.ugc.adapter.c r5 = (com.transsnet.downloader.ugc.adapter.c) r5
            boolean r5 = r5 instanceof com.transsnet.downloader.ugc.adapter.c.d
            if (r5 == 0) goto L_0x00b1
            goto L_0x00c7
        L_0x00c2:
            com.transsnet.downloader.ugc.adapter.c$d r2 = com.transsnet.downloader.ugc.adapter.c.d.f71598a
            r4.add(r3, r2)
        L_0x00c7:
            com.transsnet.downloader.ugc.adapter.c$f r2 = com.transsnet.downloader.ugc.adapter.c.f.f71600a
            r4.add(r2)
            r2 = r24
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x00d4:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x01ea
            java.lang.Object r5 = r2.next()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r5
            com.transsnet.downloader.ugc.adapter.c$e r6 = new com.transsnet.downloader.ugc.adapter.c$e
            r6.<init>(r5)
            r4.add(r6)
            goto L_0x00d4
        L_0x00e9:
            if (r6 == 0) goto L_0x00f5
            r2 = r5
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x00f5
            goto L_0x010a
        L_0x00f5:
            java.util.Iterator r2 = r5.iterator()
        L_0x00f9:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L_0x010a
            java.lang.Object r6 = r2.next()
            com.transsnet.downloader.ugc.adapter.c r6 = (com.transsnet.downloader.ugc.adapter.c) r6
            boolean r6 = r6 instanceof com.transsnet.downloader.ugc.adapter.c.d
            if (r6 == 0) goto L_0x00f9
            goto L_0x010f
        L_0x010a:
            com.transsnet.downloader.ugc.adapter.c$d r2 = com.transsnet.downloader.ugc.adapter.c.d.f71598a
            r4.add(r3, r2)
        L_0x010f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x0118:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x012a
            java.lang.Object r6 = r5.next()
            boolean r8 = r6 instanceof com.transsnet.downloader.ugc.adapter.c.e
            if (r8 == 0) goto L_0x0118
            r2.add(r6)
            goto L_0x0118
        L_0x012a:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0133:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L_0x014d
            java.lang.Object r6 = r2.next()
            com.transsnet.downloader.ugc.adapter.c$e r6 = (com.transsnet.downloader.ugc.adapter.c.e) r6
            com.transsion.ugcvideodetail.api.bean.UGCVideo r6 = r6.a()
            java.lang.String r6 = r6.getUgcVideoId()
            if (r6 == 0) goto L_0x0133
            r5.add(r6)
            goto L_0x0133
        L_0x014d:
            java.util.Set r2 = kotlin.collections.CollectionsKt.W0(r5)
            r5 = r24
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x015e:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x0189
            java.lang.Object r8 = r5.next()
            r9 = r8
            com.transsion.ugcvideodetail.api.bean.UGCVideo r9 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r9
            java.lang.String r10 = r9.getUgcVideoId()
            if (r10 == 0) goto L_0x015e
            int r10 = r10.length()
            if (r10 != 0) goto L_0x0178
            goto L_0x015e
        L_0x0178:
            r10 = r2
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.lang.String r9 = r9.getUgcVideoId()
            boolean r9 = kotlin.collections.CollectionsKt.b0(r10, r9)
            if (r9 != 0) goto L_0x015e
            r6.add(r8)
            goto L_0x015e
        L_0x0189:
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L_0x019c
            lg.a$a r8 = lg.a.f27369a
            java.lang.String r9 = r0.f71683a
            r12 = 4
            r13 = 0
            java.lang.String r10 = "updateForYouList: 所有视频都已存在，跳过添加"
            r11 = 0
            lg.a.C0299a.z(r8, r9, r10, r11, r12, r13)
            goto L_0x01ea
        L_0x019c:
            lg.a$a r16 = lg.a.f27369a
            java.lang.String r2 = r0.f71683a
            int r5 = r6.size()
            int r8 = r24.size()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "updateForYouList: 过滤后新增 "
            r9.append(r10)
            r9.append(r5)
            java.lang.String r5 = " 个视频（原始 "
            r9.append(r5)
            r9.append(r8)
            java.lang.String r5 = " 个）"
            r9.append(r5)
            java.lang.String r18 = r9.toString()
            r20 = 4
            r21 = 0
            r19 = 0
            r17 = r2
            lg.a.C0299a.f(r16, r17, r18, r19, r20, r21)
            java.util.Iterator r2 = r6.iterator()
        L_0x01d5:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x01ea
            java.lang.Object r5 = r2.next()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r5
            com.transsnet.downloader.ugc.adapter.c$e r6 = new com.transsnet.downloader.ugc.adapter.c$e
            r6.<init>(r5)
            r4.add(r6)
            goto L_0x01d5
        L_0x01ea:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r2 = r0.f71692j
            if (r2 == 0) goto L_0x01f3
            java.util.Collection r4 = (java.util.Collection) r4
            r2.n1(r4)
        L_0x01f3:
            if (r1 == 0) goto L_0x0203
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r0.f71692j
            if (r1 == 0) goto L_0x0211
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x0211
            r1.s()
            goto L_0x0211
        L_0x0203:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r0.f71692j
            if (r1 == 0) goto L_0x0211
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x0211
            r2 = 0
            r6.f.u(r1, r3, r7, r2)
        L_0x0211:
            return
        L_0x0212:
            java.lang.String r10 = r0.f71683a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "foryou list is empty, hasExistingForYou:"
            r4.append(r5)
            r4.append(r8)
            java.lang.String r5 = ", hasMore:"
            r4.append(r5)
            r4.append(r1)
            java.lang.String r11 = r4.toString()
            r13 = 4
            r14 = 0
            r12 = 0
            r9 = r15
            lg.a.C0299a.z(r9, r10, r11, r12, r13, r14)
            if (r1 == 0) goto L_0x0244
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r0.f71692j
            if (r1 == 0) goto L_0x0251
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x0251
            r1.v()
            goto L_0x0251
        L_0x0244:
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r0.f71692j
            if (r1 == 0) goto L_0x0251
            r6.f r1 = r1.h0()
            if (r1 == 0) goto L_0x0251
            r6.f.u(r1, r3, r7, r2)
        L_0x0251:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment.F0(boolean, java.util.List, boolean):void");
    }

    static /* synthetic */ void G0(UGCDownloadedAppFragment uGCDownloadedAppFragment, boolean z10, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        uGCDownloadedAppFragment.F0(z10, list, z11);
    }

    /* access modifiers changed from: private */
    public static final boolean H0(com.transsnet.downloader.ugc.adapter.c cVar) {
        Intrinsics.h(cVar, "it");
        if ((cVar instanceof c.e) || (cVar instanceof c.f)) {
            return true;
        }
        return false;
    }

    private final void I0(List list) {
        int i11;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, this.f71683a, "updateSubTabs: newTabs=" + list + ", current subTabList=" + this.f71687e + ", subTabTitleArg=" + this.f71689g, false, 4, (Object) null);
        if (Intrinsics.c(this.f71687e, list)) {
            a.C0299a.f(aVar, this.f71683a, "updateSubTabs: tabs unchanged, skip update", false, 4, (Object) null);
            return;
        }
        this.f71687e.clear();
        this.f71687e.addAll(list);
        String str = this.f71689g;
        if (!(str == null || str.length() == 0)) {
            Iterator it = list.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i12 = -1;
                    break;
                } else if (Intrinsics.c((String) it.next(), this.f71689g)) {
                    break;
                } else {
                    i12++;
                }
            }
            Integer valueOf = Integer.valueOf(i12);
            if (valueOf.intValue() < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                i11 = valueOf.intValue();
                this.f71688f = RangesKt.m(i11, 0, RangesKt.f(this.f71687e.size() - 1, 0));
                J0();
            }
        }
        i11 = 0;
        this.f71688f = RangesKt.m(i11, 0, RangesKt.f(this.f71687e.size() - 1, 0));
        J0();
    }

    private final void J0() {
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71683a;
        int i11 = this.f71688f;
        List list = this.f71687e;
        a.C0299a.f(aVar, str, "updateViewPagerAndIndicator: selectTabIndex=" + i11 + ", subTabList=" + list, false, 4, (Object) null);
        String string = Utils.a().getString(R$string.ugc_all);
        Intrinsics.g(string, "getString(...)");
        f fVar = new f(this, string);
        p0 p0Var = (p0) getMViewBinding();
        if (!(p0Var == null || (viewPager2 = p0Var.f76599g) == null)) {
            viewPager2.setAdapter(fVar);
            int m11 = RangesKt.m(this.f71688f, 0, this.f71687e.size() - 1);
            if (m11 != this.f71688f) {
                this.f71688f = m11;
            }
            viewPager2.registerOnPageChangeCallback(new e(this));
            viewPager2.setCurrentItem(this.f71688f, false);
        }
        p0 p0Var2 = (p0) getMViewBinding();
        if (!(p0Var2 == null || (magicIndicator = p0Var2.f76596d) == null)) {
            magicIndicator.post(new s(this));
        }
        x0();
    }

    /* access modifiers changed from: private */
    public static final void K0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        MagicIndicator magicIndicator;
        p0 p0Var = (p0) uGCDownloadedAppFragment.getMViewBinding();
        if (p0Var != null && (magicIndicator = p0Var.f76596d) != null) {
            magicIndicator.onPageSelected(uGCDownloadedAppFragment.f71688f);
        }
    }

    private final View getEmptyView(boolean z10) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        String string = Utils.a().getString(R$string.download_no_historical_tips);
        Intrinsics.g(string, "getString(...)");
        stateView.showData(4, 6, false, "", string);
        String string2 = Utils.a().getString(R$string.download_empty_find_free_source);
        Intrinsics.g(string2, "getString(...)");
        stateView.setReTryTxt(string2);
        stateView.retry(new r(this));
        return stateView;
    }

    private final void initViewModel() {
        n0().L().j(this, new d(new o(this)));
        r0().h().j(this, new d(new p(this)));
    }

    private final RecyclerView.l l0() {
        return new c(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void m0() {
        /*
            r10 = this;
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r0 = r10.f71692j
            if (r0 == 0) goto L_0x0012
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x0012
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.List r0 = kotlin.collections.CollectionsKt.U0(r0)
            if (r0 != 0) goto L_0x0017
        L_0x0012:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0017:
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            r3 = 0
            if (r2 == 0) goto L_0x002a
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x002a
        L_0x0028:
            r1 = r3
            goto L_0x003f
        L_0x002a:
            java.util.Iterator r1 = r1.iterator()
        L_0x002e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0028
            java.lang.Object r2 = r1.next()
            com.transsnet.downloader.ugc.adapter.c r2 = (com.transsnet.downloader.ugc.adapter.c) r2
            boolean r2 = r2 instanceof com.transsnet.downloader.ugc.adapter.c.d
            if (r2 == 0) goto L_0x002e
            r1 = 1
        L_0x003f:
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r5 = r10.f71683a
            int r2 = r0.size()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "ensureEmptyItemExists: hasEmptyItem="
            r6.append(r7)
            r6.append(r1)
            java.lang.String r7 = ", currentListSize="
            r6.append(r7)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            if (r1 != 0) goto L_0x0076
            com.transsnet.downloader.ugc.adapter.c$d r1 = com.transsnet.downloader.ugc.adapter.c.d.f71598a
            r0.add(r3, r1)
            com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter r1 = r10.f71692j
            if (r1 == 0) goto L_0x0076
            java.util.Collection r0 = (java.util.Collection) r0
            r1.n1(r0)
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment.m0():void");
    }

    private final DownloadViewModel n0() {
        return (DownloadViewModel) this.f71684b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit o0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        Navigator.x(TheRouter.c("/main/tab").K("bottomTab", BottomTabType.TAB_CODE_HOME), uGCDownloadedAppFragment.requireContext(), (bg.c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final String p0() {
        return "UGCDownloadedAppFragment";
    }

    private final com.transsnet.downloader.ugc.viewmodel.b q0() {
        return (com.transsnet.downloader.ugc.viewmodel.b) this.f71686d.getValue();
    }

    private final UGCForYouViewModel r0() {
        return (UGCForYouViewModel) this.f71685c.getValue();
    }

    private final void t0() {
        RecyclerView recyclerView;
        UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter = new UGCDownloadStaggeredAdapter(new l(this));
        uGCDownloadStaggeredAdapter.w1(new m(this));
        uGCDownloadStaggeredAdapter.h0().z(true);
        uGCDownloadStaggeredAdapter.h0().y(true);
        uGCDownloadStaggeredAdapter.h0().E(3);
        uGCDownloadStaggeredAdapter.h0().C(new UGCForyouLoadMoreView());
        uGCDownloadStaggeredAdapter.h0().D(new n(this, uGCDownloadStaggeredAdapter));
        this.f71692j = uGCDownloadStaggeredAdapter;
        p0 p0Var = (p0) getMViewBinding();
        if (p0Var != null && (recyclerView = p0Var.f76597e) != null) {
            recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
            recyclerView.setAdapter(this.f71692j);
            recyclerView.addItemDecoration(l0());
        }
    }

    /* access modifiers changed from: private */
    public static final View u0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        return uGCDownloadedAppFragment.getEmptyView(false);
    }

    /* access modifiers changed from: private */
    public static final void v0(UGCDownloadedAppFragment uGCDownloadedAppFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        com.transsnet.downloader.ugc.adapter.c cVar;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof com.transsnet.downloader.ugc.adapter.c) {
            cVar = (com.transsnet.downloader.ugc.adapter.c) item;
        } else {
            cVar = null;
        }
        if (cVar != null && (cVar instanceof c.e)) {
            uGCDownloadedAppFragment.A0(((c.e) cVar).a(), i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(UGCDownloadedAppFragment uGCDownloadedAppFragment, UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter) {
        String i11;
        if (uGCDownloadedAppFragment.f71694l) {
            a.C0299a.f(lg.a.f27369a, uGCDownloadedAppFragment.f71683a, "foryou loadmore--- isLoadingForYou, skip", false, 4, (Object) null);
        } else if (m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, uGCDownloadedAppFragment.f71683a, "foryou loadmore---", false, 4, (Object) null);
            uGCDownloadedAppFragment.f71694l = true;
            String b11 = uGCDownloadedAppFragment.q0().b(uGCDownloadedAppFragment.p0());
            if (b11 != null && b11.length() > 0 && ((i11 = uGCDownloadedAppFragment.r0().i()) == null || i11.length() == 0)) {
                uGCDownloadedAppFragment.r0().k(b11);
            }
            uGCDownloadedAppFragment.r0().g(false);
        } else {
            r6.f.u(uGCDownloadStaggeredAdapter.h0(), false, 1, (Object) null);
        }
    }

    private final void x0() {
        ViewPager2 viewPager2;
        MagicIndicator magicIndicator;
        ORCommonNavigator oRCommonNavigator = new ORCommonNavigator(requireContext());
        oRCommonNavigator.setFollowTouch(true);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f71683a;
        List list = this.f71687e;
        a.C0299a.f(aVar, str, "initNavigator: subTabList=" + list, false, 4, (Object) null);
        p0 p0Var = (p0) getMViewBinding();
        if (p0Var != null) {
            viewPager2 = p0Var.f76599g;
        } else {
            viewPager2 = null;
        }
        b bVar = new b(viewPager2, this.f71687e);
        this.f71691i = bVar;
        oRCommonNavigator.setAdapter(bVar);
        this.f71690h = oRCommonNavigator;
        p0 p0Var2 = (p0) getMViewBinding();
        if (p0Var2 != null && (magicIndicator = p0Var2.f76596d) != null) {
            magicIndicator.setNavigator(this.f71690h);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit y0(UGCDownloadedAppFragment uGCDownloadedAppFragment, UGCContentList uGCContentList) {
        List l11;
        boolean z10;
        String str;
        Pager pager;
        Pager pager2;
        Boolean hasMore;
        List<UGCContent> items;
        if (!uGCDownloadedAppFragment.f71695m) {
            return Unit.f74408a;
        }
        if (uGCContentList == null || (items = uGCContentList.getItems()) == null) {
            l11 = CollectionsKt.l();
        } else {
            l11 = new ArrayList();
            for (UGCContent video : items) {
                UGCVideo video2 = video.getVideo();
                if (video2 != null) {
                    l11.add(video2);
                }
            }
        }
        List list = l11;
        if (uGCContentList == null || (pager2 = uGCContentList.getPager()) == null || (hasMore = pager2.getHasMore()) == null) {
            z10 = true;
        } else {
            z10 = hasMore.booleanValue();
        }
        boolean z11 = z10;
        if (uGCContentList == null || (pager = uGCContentList.getPager()) == null) {
            str = null;
        } else {
            str = pager.getNextPage();
        }
        String p02 = uGCDownloadedAppFragment.p0();
        if (uGCDownloadedAppFragment.f71693k && uGCContentList != null) {
            if (!uGCDownloadedAppFragment.q0().d(p02)) {
                uGCDownloadedAppFragment.q0().g(p02, list, str, z11);
            } else {
                uGCDownloadedAppFragment.q0().f(p02, list, str, z11);
            }
        }
        G0(uGCDownloadedAppFragment, z11, list, false, 4, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z0(UGCDownloadedAppFragment uGCDownloadedAppFragment, Map map) {
        if (map == null || map.isEmpty()) {
            uGCDownloadedAppFragment.E0();
            return Unit.f74408a;
        }
        List U0 = CollectionsKt.U0(map.keySet());
        if (U0.isEmpty()) {
            uGCDownloadedAppFragment.E0();
            return Unit.f74408a;
        }
        String string = Utils.a().getString(R$string.ugc_all);
        Intrinsics.g(string, "getString(...)");
        List q11 = CollectionsKt.q(string);
        q11.addAll(U0);
        a.C0299a aVar = lg.a.f27369a;
        String str = uGCDownloadedAppFragment.f71683a;
        int size = q11.size();
        a.C0299a.f(aVar, str, "initViewModel: fullTabs=" + q11 + ", size=" + size, false, 4, (Object) null);
        if (q11.size() <= 2) {
            uGCDownloadedAppFragment.C0();
        } else {
            uGCDownloadedAppFragment.D0();
            uGCDownloadedAppFragment.I0(q11);
        }
        return Unit.f74408a;
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        initViewModel();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        t0();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71689g = arguments.getString("arg_sub_tab_title");
        }
    }

    /* renamed from: s0 */
    public p0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        p0 c11 = p0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void lazyLoadData() {
    }
}
