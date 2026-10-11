/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.baseui.recycler.InterceptView;
import com.transsion.baseui.widget.OperateScrollableHost;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter;
import com.transsion.home.adapter.suboperate.provider.d;
import com.transsion.home.adapter.suboperate.provider.e;
import com.transsion.home.adapter.suboperate.provider.f;
import com.transsion.home.adapter.suboperate.provider.g;
import com.transsion.home.adapter.suboperate.provider.h;
import com.transsion.home.adapter.suboperate.provider.i$a;
import com.transsion.home.adapter.suboperate.provider.i$b;
import com.transsion.home.adapter.suboperate.provider.i$c;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadDialogShowEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;

public final class i
extends BaseItemProvider
implements androidx.lifecycle.f {
    private final int e;
    private final BaseHomeSubFragment f;
    private final Set g;
    private Handler h;
    private ViewPager2 i;
    private ViewPager2 j;
    private InterceptView k;
    private int l;
    private long m;
    private boolean n;
    private com.transsion.home.adapter.suboperate.adapter.u o;
    private SubBannerChildPagerAdapter p;
    private com.transsion.home.adapter.suboperate.adapter.u q;
    private final Runnable r;

    public i(int n8, BaseHomeSubFragment baseHomeSubFragment) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.e = n8;
        this.f = baseHomeSubFragment;
        Object object = new LinkedHashSet();
        this.g = object;
        this.l = -1;
        this.m = 5000L;
        this.U();
        this.r = object = new e(this);
    }

    public static /* synthetic */ void A(i i8) {
        com.transsion.home.adapter.suboperate.provider.i.Z(i8);
    }

    public static /* synthetic */ Unit B(i i8, DownloadDialogShowEvent downloadDialogShowEvent) {
        return com.transsion.home.adapter.suboperate.provider.i.V(i8, downloadDialogShowEvent);
    }

    public static /* synthetic */ Unit C(i i8, List list2) {
        return com.transsion.home.adapter.suboperate.provider.i.Y(i8, list2);
    }

    public static final /* synthetic */ long D(i i8) {
        return i8.m;
    }

    public static final /* synthetic */ int E(i i8) {
        return i8.Q();
    }

    public static final /* synthetic */ int F(i i8) {
        return i8.l;
    }

    public static final /* synthetic */ Handler G(i i8) {
        return i8.h;
    }

    public static final /* synthetic */ Runnable H(i i8) {
        return i8.r;
    }

    public static final /* synthetic */ void I(i i8, int n8) {
        i8.W(n8);
    }

    public static final /* synthetic */ void J(i i8, int n8, boolean bl) {
        i8.a0(n8, bl);
    }

    public static final /* synthetic */ void K(i i8, int n8) {
        i8.l = n8;
    }

    private final List L(List object, Function1 function1) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = object;
        Object object2 = BannerADDataHelper.a;
        boolean bl = ((BannerADDataHelper)object2).m();
        object = (Iterable)object;
        List list2 = new List();
        Object object3 = object.iterator();
        while (true) {
            boolean bl2 = object3.hasNext();
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
            if (!bl2) break;
            Object e9 = object3.next();
            Object object4 = e9;
            object4 = (BannerData)e9;
            if (object4 != null) {
                biddingIntermediateMaterialBean = ((BannerData)object4).getBiddingAdData();
            }
            if (biddingIntermediateMaterialBean == null) continue;
            list2.add(e9);
        }
        list2 = CollectionsKt.U0(list2);
        if (bl || (bl = list2.isEmpty())) {
            boolean bl3;
            object2 = new ArrayList();
            object = object.iterator();
            while (bl3 = object.hasNext()) {
                list2 = object.next();
                object3 = list2;
                object3 = (BannerData)((Object)list2);
                object3 = object3 != null ? ((BannerData)object3).getBiddingAdData() : null;
                if (object3 != null) continue;
                object2.add(list2);
            }
            ref$ObjectRef.element = object = CollectionsKt.U0(object2);
            boolean bl4 = (object = (List)object).isEmpty();
            if (bl4) {
                return (List)ref$ObjectRef.element;
            }
            object = BannerADDataHelper.a;
            object2 = new h(ref$ObjectRef, function1);
            ((BannerADDataHelper)object).k((Function2)object2);
        }
        return (List)ref$ObjectRef.element;
    }

    private static final Unit M(Ref$ObjectRef ref$ObjectRef, Function1 function1, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int n8) {
        Object object;
        Object object2 = ref$ObjectRef;
        if (biddingIntermediateMaterialBean == null) {
            return Unit.a;
        }
        Object object3 = (List)ref$ObjectRef.element;
        int n9 = object3.size();
        if (n9 > n8) {
            Parcelable parcelable;
            object3 = (List)ref$ObjectRef.element;
            int n10 = 2047;
            BannerData bannerData = parcelable;
            parcelable = biddingIntermediateMaterialBean;
            bannerData(null, null, null, false, null, null, null, null, 0, null, null, biddingIntermediateMaterialBean, n10, null);
            object3.add(n8, bannerData);
        } else {
            BannerData bannerData;
            object = (List)ref$ObjectRef.element;
            Object var9_12 = null;
            object3 = bannerData;
            int n11 = 2047;
            boolean bl = false;
            bannerData = new BannerData(null, null, null, false, null, null, null, null, 0, null, null, biddingIntermediateMaterialBean, n11, null);
            object.add(bannerData);
        }
        object2 = ((Ref$ObjectRef)object2).element;
        object = function1;
        function1.invoke(object2);
        return Unit.a;
    }

    private final void N() {
        Handler handler = this.h;
        if (handler != null) {
            Runnable runnable2 = this.r;
            long l8 = this.m;
            handler.postDelayed(runnable2, l8);
        }
    }

    private static final Unit P(i i8, List list2) {
        Intrinsics.h(list2, "data");
        i8.b0(list2);
        return Unit.a;
    }

    private final int Q() {
        ViewPager2 viewPager2 = this.j;
        if (viewPager2 == null) {
            Intrinsics.z("cardPager");
            viewPager2 = null;
        }
        return viewPager2.getCurrentItem();
    }

    private final int R(int n8) {
        int n9 = -1 >>> 2;
        n8 = n9 % n8;
        return n9 - n8;
    }

    private final void S(List object, OperateItem object2) {
        Object object3 = this.j;
        Object object4 = null;
        String string2 = "cardPager";
        if (object3 == null) {
            Intrinsics.z(string2);
            object3 = null;
        }
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        ((ViewPager2)object3).setPageTransformer(compositePageTransformer);
        object3 = this.j;
        if (object3 == null) {
            Intrinsics.z(string2);
            object3 = null;
        }
        ((ViewPager2)object3).setOffscreenPageLimit(3);
        int n8 = this.e;
        this.p = object3 = new SubBannerChildPagerAdapter((List)object, n8, (OperateItem)object2);
        object = this.j;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object2 = this.p;
        ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object2);
        object = this.j;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object4 = object;
        }
        object = new i$b(this);
        ((ViewPager2)object4).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
    }

    private final void U() {
        BaseHomeSubFragment baseHomeSubFragment = this.f;
        g g9 = new g(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = DownloadDialogShowEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(baseHomeSubFragment, string2, lifecycle$State, a22, false, g9);
    }

    private static final Unit V(i object, DownloadDialogShowEvent object2) {
        Object object3 = "value";
        Intrinsics.h(object2, (String)object3);
        boolean bl = ((i)object).n;
        if (bl) {
            boolean bl2 = ((DownloadDialogShowEvent)object2).getShow();
            if (bl2) {
                object2 = ((i)object).h;
                if (object2 != null) {
                    object = ((i)object).r;
                    ((Handler)object2).removeCallbacks((Runnable)object);
                }
            } else {
                object2 = ((i)object).h;
                if (object2 != null) {
                    object3 = ((i)object).r;
                    long l8 = ((i)object).m;
                    ((Handler)object2).postDelayed((Runnable)object3, l8);
                }
            }
        }
        return Unit.a;
    }

    private final void W(int n8) {
        int n9;
        ViewPager2 viewPager2 = this.i;
        ViewPager2 viewPager22 = null;
        String string2 = "viewPager2";
        if (viewPager2 == null) {
            Intrinsics.z(string2);
            n9 = 0;
            viewPager2 = null;
        }
        if (n8 != (n9 = viewPager2.getCurrentItem())) {
            viewPager2 = this.i;
            if (viewPager2 == null) {
                Intrinsics.z(string2);
            } else {
                viewPager22 = viewPager2;
            }
            n9 = 1;
            viewPager22.setCurrentItem(n8, n9 != 0);
        }
    }

    private final void X() {
        Object object = this.f;
        boolean bl = ((Fragment)object).isAdded();
        if (bl && (bl = ((Fragment)(object = this.f)).isVisible())) {
            object = this.i;
            if (object == null) {
                Intrinsics.z("viewPager2");
                bl = false;
                object = null;
            }
            if (bl = ((View)object).isShown()) {
                object = this.q;
                if (object == null || (object = ((com.transsion.home.adapter.suboperate.adapter.u)object).g()) == null || (object = CollectionsKt.U0((Collection)object)) == null) {
                    object = new Object();
                }
                f f9 = new f(this);
                this.L((List)object, f9);
            }
        }
    }

    private static final Unit Y(i i8, List list2) {
        Intrinsics.h(list2, "data");
        i8.b0(list2);
        return Unit.a;
    }

    private static final void Z(i object) {
        Object object2 = ((i)object).f;
        boolean bl = ((Fragment)object2).isVisible();
        if (bl) {
            int n8;
            int n9;
            ViewPager2 viewPager2;
            object2 = ((i)object).i;
            String string2 = "viewPager2";
            Integer n10 = null;
            if (object2 == null) {
                Intrinsics.z(string2);
                bl = false;
                object2 = null;
            }
            if ((viewPager2 = ((i)object).i) == null) {
                Intrinsics.z(string2);
                n9 = 0;
                viewPager2 = null;
            }
            n9 = viewPager2.getCurrentItem() + 1;
            object = ((i)object).i;
            if (object == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object = null;
            }
            if ((object = ((ViewPager2)object).getAdapter()) != null) {
                n8 = ((RecyclerView$Adapter)object).getItemCount();
                n10 = n8;
            }
            Intrinsics.e(n10);
            n8 = n10;
            ((ViewPager2)object2).setCurrentItem(n9 %= n8);
        } else {
            object2 = ((i)object).f;
            bl = ((Fragment)object2).isAdded();
            if (bl) {
                ((i)object).N();
            }
        }
    }

    private final void a0(int n8, boolean bl) {
        int n9 = this.Q();
        if (n8 != n9) {
            ViewPager2 viewPager2 = this.j;
            if (viewPager2 == null) {
                Intrinsics.z("cardPager");
                n9 = 0;
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(n8, bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void b0(List object) {
        Throwable throwable2;
        block7: {
            Object object2;
            block6: {
                try {
                    object2 = Result.Companion;
                    object2 = this.q;
                    if (object2 == null) break block6;
                    ((com.transsion.home.adapter.suboperate.adapter.u)object2).i((List)object);
                }
                catch (Throwable throwable2) {
                    break block7;
                }
            }
            if ((object2 = this.q) != null) {
                ((RecyclerView$Adapter)object2).notifyDataSetChanged();
            }
            if ((object2 = this.p) != null) {
                ((SubBannerChildPagerAdapter)object2).h((List)object);
            }
            if ((object = this.p) != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
                object = Unit.a;
            } else {
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    public static /* synthetic */ Unit y(i i8, List list2) {
        return com.transsion.home.adapter.suboperate.provider.i.P(i8, list2);
    }

    public static /* synthetic */ Unit z(Ref$ObjectRef ref$ObjectRef, Function1 function1, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int n8) {
        return com.transsion.home.adapter.suboperate.provider.i.M(ref$ObjectRef, function1, biddingIntermediateMaterialBean, n8);
    }

    public void O(BaseViewHolder object, OperateItem object2) {
        int n8;
        int n9;
        int n10;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = ((RecyclerView$b0)object).itemView;
        int n11 = R$id.sub_operation_view_pager;
        object3 = (ViewPager2)((View)object3).findViewById(n11);
        this.i = object3;
        int n12 = R$id.cardPager;
        object3 = (ViewPager2)((BaseViewHolder)object).getView(n12);
        this.j = object3;
        n12 = R$id.interestLayout;
        object3 = (InterceptView)((BaseViewHolder)object).getView(n12);
        this.k = object3;
        n11 = 0;
        Object object4 = null;
        if (object3 == null) {
            Intrinsics.z("interestLayout");
            n12 = 0;
            object3 = null;
        }
        Object object5 = this.j;
        String string2 = "cardPager";
        if (object5 == null) {
            Intrinsics.z(string2);
            n10 = 0;
            object5 = null;
        }
        ((InterceptView)object3).setPostView((View)object5);
        n12 = R$id.sub_operation_view_scroll_helper;
        object3 = (OperateScrollableHost)((BaseViewHolder)object).getView(n12);
        n10 = 1;
        ((OperateScrollableHost)object3).interceptAllEvent(n10 != 0);
        n12 = R$id.sub_operation_card_helper;
        ((OperateScrollableHost)((BaseViewHolder)object).getView(n12)).interceptAllEvent(n10 != 0);
        object = ((OperateItem)object2).getBanner();
        if (object == null || (object = ((BannerBean)object).getBanners()) == null || (object = CollectionsKt.U0((Collection)object)) == null) {
            object = new ArrayList();
        }
        object3 = new d(this);
        object = this.L((List)object, (Function1)object3);
        object3 = ((OperateItem)object2).getBanner();
        if (object3 != null) {
            ((BannerBean)object3).setBanners((List)object);
        }
        if ((n12 = (int)(object.isEmpty() ? 1 : 0)) != 0) {
            return;
        }
        object3 = this.q;
        if (object3 == null) {
            n10 = this.e;
            this.q = object3 = new com.transsion.home.adapter.suboperate.adapter.u((List)object, n10, this, (OperateItem)object2);
        } else if (object3 != null) {
            ((com.transsion.home.adapter.suboperate.adapter.u)object3).i((List)object);
        }
        this.o = object3 = this.q;
        object3 = this.i;
        object5 = "viewPager2";
        if (object3 == null) {
            Intrinsics.z((String)object5);
            n12 = 0;
            object3 = null;
        }
        Object object6 = this.o;
        ((ViewPager2)object3).setAdapter((RecyclerView$Adapter)object6);
        this.S((List)object, (OperateItem)object2);
        object3 = this.h;
        if (object3 != null) {
            object6 = this.r;
            ((Handler)object3).removeCallbacks((Runnable)object6);
        }
        object6 = Looper.getMainLooper();
        this.h = object3 = new Handler((Looper)object6);
        object3 = this.i;
        if (object3 == null) {
            Intrinsics.z((String)object5);
            n12 = 0;
            object3 = null;
        }
        object6 = new i$a((OperateItem)object2, this);
        ((ViewPager2)object3).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object6);
        object2 = ((OperateItem)object2).getBanner();
        n12 = 0;
        object3 = null;
        if (object2 != null && (object2 = ((BannerBean)object2).getInterval()) != null && (object2 = StringsKt.v((String)object2)) != null) {
            n9 = (Integer)object2;
        } else {
            n9 = 0;
            object2 = null;
        }
        long l8 = (long)n9 * 1000L;
        long l9 = 0L;
        n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (n9 <= 0) {
            l8 = this.m;
        }
        this.m = l8;
        n9 = this.l;
        if (n9 < 0) {
            n8 = object.size();
            n9 = this.R(n8);
        }
        object = this.i;
        if (object == null) {
            Intrinsics.z((String)object5);
            n8 = 0;
            object = null;
        }
        ((ViewPager2)object).setCurrentItem(n9, false);
        object = this.j;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object4 = object;
        }
        ((ViewPager2)object4).setCurrentItem(n9, false);
    }

    public final boolean T(String string2) {
        boolean bl;
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            Set set = this.g;
            bl = set.add(string2);
        } else {
            bl = false;
            string2 = null;
        }
        return bl;
    }

    public int l() {
        return PostItemType.BANNER.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_banner;
    }

    public /* synthetic */ void onCreate(u u8) {
        androidx.lifecycle.e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        androidx.lifecycle.e.b(this, u8);
    }

    public void onPause(u object) {
        Object object2 = "owner";
        Intrinsics.h(object, (String)object2);
        androidx.lifecycle.e.c(this, (u)object);
        boolean bl = this.n;
        if (bl && (object = this.h) != null) {
            object2 = this.r;
            ((Handler)object).removeCallbacks((Runnable)object2);
        }
    }

    public void onResume(u object) {
        Object object2 = "owner";
        Intrinsics.h(object, (String)object2);
        androidx.lifecycle.e.d(this, (u)object);
        boolean bl = this.n;
        if (bl) {
            object = this.h;
            if (object != null) {
                object2 = this.r;
                long l8 = this.m;
                ((Handler)object).postDelayed((Runnable)object2, l8);
            }
            this.X();
        }
    }

    public /* synthetic */ void onStart(u u8) {
        androidx.lifecycle.e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        androidx.lifecycle.e.f(this, u8);
    }

    public void t(BaseViewHolder baseViewHolder) {
        Object object;
        boolean bl;
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        this.n = bl = true;
        Object object2 = this.h;
        if (object2 != null) {
            object = this.r;
            long l8 = this.m;
            ((Handler)object2).postDelayed((Runnable)object, l8);
        }
        object2 = baseViewHolder.itemView.getViewTreeObserver();
        object = new i$c(baseViewHolder);
        ((ViewTreeObserver)object2).addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)object);
    }

    public void u(BaseViewHolder object) {
        Object object2 = "holder";
        Intrinsics.h(object, (String)object2);
        super.u((BaseViewHolder)object);
        this.n = false;
        object = this.h;
        if (object != null) {
            object2 = this.r;
            ((Handler)object).removeCallbacks((Runnable)object2);
        }
    }
}

