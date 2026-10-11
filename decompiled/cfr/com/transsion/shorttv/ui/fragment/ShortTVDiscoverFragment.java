/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import androidx.viewpager2.widget.ViewPager2$PageTransformer;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.gyf.immersionbar.ImmersionBar;
import com.to.aboomy.pager2banner.Banner;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.base.widget.NpaGridLayoutManager;
import com.transsion.shorttv.base.widget.SafeRecyclerView;
import com.transsion.shorttv.base.widget.StateView;
import com.transsion.shorttv.bean.BannerBean;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.Image;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.OperatingResp;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.bean.ShortTvItemType$a;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.ShortTVBannerAdapter;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$a;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$b;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$c;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$d;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$e;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$f;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$g;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$h;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$i;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$setOtherOperation$$inlined$sortedBy$1;
import com.transsion.shorttv.ui.fragment.a;
import com.transsion.shorttv.ui.fragment.b;
import com.transsion.shorttv.ui.fragment.c;
import com.transsion.shorttv.ui.fragment.d;
import com.transsion.shorttv.ui.fragment.e;
import com.transsion.shorttv.ui.fragment.f;
import com.transsion.shorttv.ui.fragment.h;
import com.transsion.shorttv.ui.fragment.i;
import com.transsion.shorttv.ui.fragment.j;
import com.transsion.shorttv.ui.fragment.k;
import com.transsion.shorttv.ui.fragment.l;
import com.transsion.shorttv.ui.fragment.m;
import com.transsion.shorttv.ui.fragment.n;
import com.transsion.shorttv.ui.fragment.o;
import com.transsion.shorttv.ui.fragment.p;
import com.transsion.shorttv.ui.fragment.q;
import com.transsion.shorttv.ui.fragment.r;
import com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView;
import com.transsion.shorttv.ui.widget.ShortTvCategoryView;
import com.transsion.shorttv.ui.widget.ShortTvLoadMoreView;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import ds.g;
import fs.b$a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a$a;
import ms.q0;
import ms.x;

public class ShortTVDiscoverFragment
extends PageStatusFragment {
    public static final ShortTVDiscoverFragment$a I;
    private Function1 A;
    private RecyclerView$r B;
    private Function1 C;
    private final boolean D;
    private boolean E;
    private int F;
    private final xr.b G;
    private BiddingListManager H;
    private final String i;
    private com.transsion.shorttv.ui.adapter.h j;
    private String k;
    private ShortTvViewModel l;
    private final Lazy m;
    private ShortTVFavoriteView n;
    private boolean o;
    private boolean p;
    private int q;
    private Map r;
    private q0 s;
    private ShortTVBannerAdapter t;
    private OperatingResp u;
    private final Lazy v;
    private int w;
    private long x;
    private boolean y;
    private final int z;

    static {
        ShortTVDiscoverFragment$a shortTVDiscoverFragment$a;
        I = shortTVDiscoverFragment$a = new ShortTVDiscoverFragment$a(null);
    }

    public ShortTVDiscoverFragment() {
        int n8;
        Object object = this.getClass().getSimpleName();
        this.i = object;
        this.k = "1";
        object = new a();
        this.m = object = LazyKt.b((Function0)object);
        this.o = n8 = 1;
        this.p = n8;
        this.q = 13;
        object = new LinkedHashMap();
        this.r = object;
        object = new j(this);
        this.v = object = LazyKt.b((Function0)object);
        this.w = -1;
        this.z = n8 = com.blankj.utilcode.util.d.c();
        ShortTVDiscoverFragment$d shortTVDiscoverFragment$d = new ShortTVDiscoverFragment$d(this);
        this.G = object = new xr.b(0.6f, shortTVDiscoverFragment$d, false, 4, null);
    }

    public static final /* synthetic */ ss.a A0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return shortTVDiscoverFragment.U0();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void A1(List list2) {
        Object object;
        int n8;
        int n9;
        boolean bl;
        Object object2;
        int n10;
        String string2;
        Object object3;
        Object object4;
        boolean bl2;
        Object object5;
        Object object6;
        int n11;
        int n12;
        String string3;
        Object object7;
        Object object8;
        boolean bl3;
        Object object9;
        boolean bl4;
        ShortTVDiscoverFragment shortTVDiscoverFragment;
        block32: {
            block31: {
                block30: {
                    block26: {
                        block28: {
                            block29: {
                                shortTVDiscoverFragment = this;
                                bl4 = this.isAdded();
                                if (!bl4) return;
                                bl4 = this.isDetached();
                                if (bl4) return;
                                bl4 = this.isRemoving();
                                if (bl4) {
                                    return;
                                }
                                object9 = this.getContext();
                                if (object9 == null) {
                                    return;
                                }
                                bl3 = ds.a.a((Context)object9);
                                object8 = lg.a.a;
                                object7 = this.i;
                                string3 = "TAG";
                                Intrinsics.g(object7, string3);
                                n12 = 4;
                                n11 = 0;
                                object6 = null;
                                object5 = "setOtherOps ---";
                                bl2 = false;
                                object4 = null;
                                a$a.f((a$a)object8, (String)object7, (String)object5, false, n12, null);
                                object3 = ShortTvItemType.FILTER.getValue();
                                object8 = new StringBuilder();
                                ((StringBuilder)object8).append((String)object3);
                                string2 = "_";
                                ((StringBuilder)object8).append(string2);
                                object8 = ((StringBuilder)object8).toString();
                                object3 = CollectionsKt.R0(this.r.entrySet());
                                object7 = object3.iterator();
                                while (true) {
                                    block27: {
                                        Throwable throwable2;
                                        block24: {
                                            block23: {
                                                bl4 = object7.hasNext();
                                                n10 = 2;
                                                object5 = null;
                                                bl2 = false;
                                                object4 = null;
                                                if (!bl4) break;
                                                object3 = (Map.Entry)object7.next();
                                                object2 = (String)object3.getKey();
                                                object3 = (ViewGroup)object3.getValue();
                                                bl2 = StringsKt.W((String)object2, (String)object8, false, n10, null);
                                                if (bl2) continue;
                                                try {
                                                    object4 = Result.Companion;
                                                    object4 = shortTVDiscoverFragment.j;
                                                    if (object4 == null) break block23;
                                                    ((BaseQuickAdapter)object4).J0((View)object3);
                                                    object5 = Unit.a;
                                                }
                                                catch (Throwable throwable2) {
                                                    break block24;
                                                }
                                            }
                                            Result.constructor-impl(object5);
                                            break block27;
                                        }
                                        object5 = Result.Companion;
                                        object3 = ResultKt.a(throwable2);
                                        Result.constructor-impl(object3);
                                    }
                                    object3 = shortTVDiscoverFragment.r;
                                    object3.remove(object2);
                                }
                                if (list2 != null) {
                                    block25: {
                                        object3 = list2;
                                        object3 = ((Iterable)list2).iterator();
                                        while (bl = object3.hasNext()) {
                                            object2 = object7 = object3.next();
                                            object2 = ((OperateItem)object7).getType();
                                            n12 = Intrinsics.c(object2, object6 = ShortTvItemType.FILTER.getValue()) ? 1 : 0;
                                            if (n12 == 0) continue;
                                            break block25;
                                        }
                                        bl = false;
                                        object7 = null;
                                    }
                                    object7 = (OperateItem)object7;
                                } else {
                                    bl = false;
                                    object7 = null;
                                }
                                bl4 = true;
                                if (object7 == null) break block26;
                                if (list2 == null) break block28;
                                object7 = list2;
                                object7 = list2;
                                n12 = object7 instanceof Collection;
                                if (n12 == 0) break block29;
                                object2 = object7;
                                object2 = (Collection)object7;
                                n12 = object2.isEmpty() ? 1 : 0;
                                if (n12 != 0) break block28;
                            }
                            object7 = ((Iterable)object7).iterator();
                            while ((n12 = (int)(object7.hasNext() ? 1 : 0)) != 0) {
                                object2 = ((OperateItem)object7.next()).getType();
                                n12 = Intrinsics.c(object2, object6 = ShortTvItemType.FILTER.getValue()) ? 1 : 0;
                                if (n12 == 0) continue;
                                break block26;
                            }
                        }
                        bl = false;
                        object7 = null;
                        break block30;
                    }
                    bl = bl4;
                }
                object2 = shortTVDiscoverFragment.r.keySet();
                n11 = object2 instanceof Collection;
                if (n11 == 0) break block31;
                object6 = object2;
                object6 = (Collection)object2;
                n11 = object6.isEmpty();
                if (n11 != 0) break block32;
            }
            object2 = ((Iterable)object2).iterator();
            while ((n11 = object2.hasNext()) != 0) {
                object6 = (String)object2.next();
                n11 = StringsKt.W((String)object6, (String)object8, false, n10, null);
                if (n11 == 0) continue;
                bl2 = bl4;
                break;
            }
        }
        if (bl && !bl2) {
            object8 = ShortTvItemType.FILTER;
            object7 = new StringBuilder();
            ((StringBuilder)object7).append(object8);
            ((StringBuilder)object7).append("_1");
            object8 = ((StringBuilder)object7).toString();
            bl = shortTVDiscoverFragment.y;
            n12 = bl ? n10 : (int)(bl4 ? 1 : 0);
            object5 = shortTVDiscoverFragment.j;
            if (object5 != null) {
                object4 = new ShortTvCategoryView((Context)object9);
                object3 = shortTVDiscoverFragment.r;
                object3.put(object8, object4);
                n9 = 4;
                n8 = 0;
                n11 = 0;
                object6 = null;
                BaseQuickAdapter.y((BaseQuickAdapter)object5, (View)object4, n12, 0, n9, null);
            }
        }
        if (list2 == null) return;
        object3 = list2;
        object3 = list2;
        object9 = new ShortTVDiscoverFragment$setOtherOperation$$inlined$sortedBy$1();
        if ((object3 = CollectionsKt.I0((Iterable)object3, (Comparator)object9)) == null) return;
        object3 = ((Iterable)object3).iterator();
        while ((object = object3.hasNext()) != 0) {
            int n13;
            object2 = object9 = object3.next();
            object2 = (OperateItem)object9;
            object9 = ShortTvItemType.Companion;
            object8 = ((OperateItem)object2).getType();
            if (object8 == null) {
                object8 = "";
            }
            object9 = ((ShortTvItemType$a)object9).a((String)object8);
            a$a a$a = lg.a.a;
            object8 = shortTVDiscoverFragment.i;
            Intrinsics.g(object8, string3);
            object7 = ((OperateItem)object2).getPosition();
            object5 = ((OperateItem)object2).getTitle();
            object4 = new StringBuilder();
            object6 = "setOtherOps --type:";
            ((StringBuilder)object4).append((String)object6);
            ((StringBuilder)object4).append(object9);
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append(object7);
            object7 = "\uff0c ";
            ((StringBuilder)object4).append((String)object7);
            ((StringBuilder)object4).append((String)object5);
            String string4 = ((StringBuilder)object4).toString();
            int n14 = 4;
            a$a.f(a$a, (String)object8, string4, false, n14, null);
            if (object9 == null) {
                object = -1;
            } else {
                object8 = ShortTVDiscoverFragment$b.a;
                object = ((Enum)object9).ordinal();
                object = object8[object];
            }
            if ((object == n10 || object == (n13 = 3) || object == (n13 = 4) || object == (n13 = 5)) && (object9 = shortTVDiscoverFragment.j) != null) {
                xs.a a9;
                n11 = shortTVDiscoverFragment.q;
                n8 = 6;
                a$a = null;
                bl = false;
                object7 = null;
                object5 = null;
                bl2 = false;
                object4 = null;
                object8 = a9;
                n9 = bl3 ? 1 : 0;
                a9 = null;
                object8 = new xs.a(0, null, null, (OperateItem)object2, n11, bl3, n8, null);
                ((BaseQuickAdapter)object9).p(object8);
            }
            n10 = 2;
        }
    }

    public static final /* synthetic */ boolean B0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return shortTVDiscoverFragment.W0();
    }

    public static final /* synthetic */ void C0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        shortTVDiscoverFragment.l1();
    }

    private final void C1(ShortTVRespData object) {
        boolean bl;
        if (object == null) {
            boolean bl2;
            object = this.s;
            boolean bl3 = true;
            if (object == null && (bl2 = (object = this.r).isEmpty()) && (object = this.j) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == bl3) {
                this.D1();
            } else {
                object = this.j;
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null && (bl2 = ((r6.f)object).r()) == bl3 && (object = this.j) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((r6.f)object).v();
                }
            }
            return;
        }
        Object object2 = ((ShortTVRespData)object).getPager();
        if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
            object2 = "1";
        }
        this.k = object2;
        a$a a$a = lg.a.a;
        String string2 = this.i;
        Intrinsics.g(string2, "TAG");
        object2 = this.k;
        Object object3 = ((ShortTVRespData)object).getItems();
        Boolean bl4 = null;
        if (object3 != null) {
            int n8 = object3.size();
            object3 = n8;
        } else {
            boolean bl5 = false;
            object3 = null;
        }
        Serializable serializable = ((ShortTVRespData)object).getPager();
        if (serializable != null) {
            bl4 = ((Pager)serializable).getHasMore();
        }
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("updateTreadingList,nextPage :");
        ((StringBuilder)serializable).append((String)object2);
        ((StringBuilder)serializable).append(", size:");
        ((StringBuilder)serializable).append(object3);
        ((StringBuilder)serializable).append(", hasMore:");
        ((StringBuilder)serializable).append(bl4);
        object3 = ((StringBuilder)serializable).toString();
        int n9 = 4;
        bl4 = null;
        a$a.f(a$a, string2, (String)object3, false, n9, null);
        object2 = ((ShortTVRespData)object).getItems();
        boolean bl6 = ((ShortTVRespData)object).isRefresh();
        object = ((ShortTVRespData)object).getPager();
        if (object != null && (object = ((Pager)object).getHasMore()) != null) {
            bl = (Boolean)object;
        } else {
            bl = false;
            object = null;
        }
        this.E1((List)object2, bl6, bl);
    }

    public static final /* synthetic */ void D0(ShortTVDiscoverFragment shortTVDiscoverFragment, int n8, int n9, float f9) {
        shortTVDiscoverFragment.n1(n8, n9, f9);
    }

    public static final /* synthetic */ void E0(ShortTVDiscoverFragment shortTVDiscoverFragment, int n8) {
        shortTVDiscoverFragment.o1(n8);
    }

    public static final /* synthetic */ void F0(ShortTVDiscoverFragment shortTVDiscoverFragment, long l8) {
        shortTVDiscoverFragment.x = l8;
    }

    private static final void F1(ShortTVDiscoverFragment object) {
        object = ((ShortTVDiscoverFragment)object).j;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    public static final /* synthetic */ void G0(ShortTVDiscoverFragment shortTVDiscoverFragment, int n8) {
        shortTVDiscoverFragment.w = n8;
    }

    private static final void G1(ShortTVDiscoverFragment object) {
        object = ((ShortTVDiscoverFragment)object).j;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    private final void H0() {
        Object object = this.n;
        if (object != null) {
            return;
        }
        object = this.getContext();
        if (object != null) {
            ShortTVFavoriteView shortTVFavoriteView;
            Object object2 = "collection";
            ss.a a9 = this.U0();
            this.n = shortTVFavoriteView = new ShortTVFavoriteView(this, (String)object2, a9, (Context)object);
            boolean bl = this.y;
            if (bl) {
                object2 = this.j;
                if (object2 != null) {
                    Intrinsics.e(shortTVFavoriteView);
                    int n8 = 4;
                    int n9 = 2;
                    BaseQuickAdapter.y((BaseQuickAdapter)object2, shortTVFavoriteView, n9, 0, n8, null);
                }
            } else {
                object2 = this.j;
                if (object2 != null) {
                    Intrinsics.e(shortTVFavoriteView);
                    int n10 = 4;
                    int n11 = 1;
                    BaseQuickAdapter.y((BaseQuickAdapter)object2, shortTVFavoriteView, n11, 0, n10, null);
                }
            }
        }
    }

    private final void I0() {
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null) {
            ShortTVDiscoverFragment$c shortTVDiscoverFragment$c = new ShortTVDiscoverFragment$c(this);
            ((RecyclerView)object).addOnScrollListener(shortTVDiscoverFragment$c);
        }
    }

    private static final com.transsion.shorttv.utils.a J0(ShortTVDiscoverFragment object) {
        object = ((ShortTVDiscoverFragment)object).getPageName();
        com.transsion.shorttv.utils.a a9 = new com.transsion.shorttv.utils.a((String)object);
        return a9;
    }

    private final void K0(RecyclerView object) {
        int n8;
        if (object != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = object instanceof LinearLayoutManager;
        if (n9 != 0 && (n8 = ((LinearLayoutManager)(object = (LinearLayoutManager)object)).findFirstVisibleItemPosition()) == 0 && (object = this.j) != null && (object = ((BaseQuickAdapter)object).Z()) != null) {
            n9 = ((ViewGroup)object).getChildCount();
            for (int i8 = 0; i8 < n9; ++i8) {
                View view = ((ViewGroup)object).getChildAt(i8);
                int n10 = view instanceof ShortTVDiscoverHeaderView;
                if (n10 == 0 || (n10 = view.getVisibility()) != 0) continue;
                view = (ShortTVDiscoverHeaderView)view;
                ((ShortTVDiscoverHeaderView)view).clearExposureCache();
            }
        }
    }

    private final void L0(boolean bl) {
        int n8;
        Object object;
        if (bl && (bl = this.W0())) {
            object = ImmersionBar.with(this);
            n8 = 0;
            ((ImmersionBar)object).statusBarDarkFont(false);
            ((ImmersionBar)object).init();
        } else {
            object = this.requireContext();
            n8 = R$color.short_tv_bg_02;
            n8 = androidx.core.content.b.getColor((Context)object, n8);
            object = ImmersionBar.with(this);
            g g9 = g.a;
            boolean bl2 = g9.a() ^ true;
            ((ImmersionBar)object).statusBarDarkFont(bl2);
            ((ImmersionBar)object).init();
        }
        object = lr.c.a.b().d();
        bl = object.a();
        if (!bl && (object = (x)this.getMViewBinding()) != null && (object = ((x)object).g) != null) {
            ((View)object).setBackgroundColor(n8);
        }
    }

    private final OperatingResp M0(OperatingResp operatingResp) {
        boolean bl;
        Object object;
        Object object2 = operatingResp.getItems();
        if (object2 == null) {
            return operatingResp;
        }
        boolean bl2 = false;
        Object object3 = object = CollectionsKt.l0((List)object2, 0);
        object3 = (OperateItem)object;
        if (object3 == null) {
            return operatingResp;
        }
        Object object4 = ((OperateItem)object3).getBanner();
        if (object4 == null) {
            return operatingResp;
        }
        object = ((BannerBean)object4).getBanners();
        if (object != null && !(bl = object.isEmpty())) {
            BannerBean bannerBean = BannerBean.copy$default((BannerBean)object4, null, null, null, false, null, 29, null);
            object = OperateItem.copy$default((OperateItem)object3, null, null, null, null, bannerBean, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFEF, null);
            object4 = CollectionsKt.U0((Collection)object2);
            object4.set(0, object);
            object3 = operatingResp;
            object2 = OperatingResp.copy$default(operatingResp, (List)object4, null, null, null, 14, null);
            bl2 = operatingResp.isCache();
            ((OperatingResp)object2).setCache(bl2);
            return object2;
        }
        return operatingResp;
    }

    private final int N0() {
        return yr.a.a(lr.c.a.b().d().d());
    }

    private final com.transsion.shorttv.utils.a O0() {
        return (com.transsion.shorttv.utils.a)this.v.getValue();
    }

    private static final Unit P0(ShortTVDiscoverFragment object) {
        ((ShortTVDiscoverFragment)object).retryLoadData();
        object = ((PageStatusFragment)object).getLogViewConfig();
        if (object != null && (object = ((hj.b)object).f()) != null) {
            com.transsion.shorttv.base.widget.k.b((String)object);
        }
        return Unit.a;
    }

    private final boolean Q0() {
        boolean bl;
        String string2;
        boolean bl2;
        Bundle bundle = this.getArguments();
        boolean bl3 = false;
        if (bundle != null && (bl2 = bundle.getBoolean(string2 = "arg_has_top_tabs", bl = true)) == bl) {
            bl3 = bl;
        }
        return bl3;
    }

    private final ss.a U0() {
        return (ss.a)this.m.getValue();
    }

    private final boolean W0() {
        Object object = this.t;
        boolean bl = false;
        if (object == null) {
            return false;
        }
        Intrinsics.e(object);
        object = ((ShortTVBannerAdapter)object).getData();
        int n8 = object.size();
        if (n8 > 0) {
            bl = true;
        }
        return bl;
    }

    private static final Unit X0(ShortTVDiscoverFragment shortTVDiscoverFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = shortTVDiscoverFragment;
        Object object2 = biddingNativeManager;
        Object object3 = "wrapperNativeManager";
        Intrinsics.h(biddingNativeManager, (String)object3);
        if (biddingNativeManager != null) {
            int n9;
            int n10;
            Object object4 = object3;
            int n11 = -1 >>> 2;
            int n12 = 0;
            int n13 = 0;
            int n14 = 0;
            xs.a a9 = null;
            long l8 = 0L;
            long l9 = 0L;
            int n15 = -1;
            object3 = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, false, null, null, 0, 0, null, 0, null, 0, null, n15, n11, null);
            ((Subject)object3).setNonAdDelegate(biddingNativeManager);
            object2 = shortTVDiscoverFragment.j;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            object4 = shortTVDiscoverFragment.getContext();
            n14 = object4 != null && (n9 = ds.a.a((Context)object4)) == (n12 = 1) && (n9 = n8 % 2) != 0 ? (n9 = n8 + -1) : n8;
            if (n14 <= n10) {
                object = ((ShortTVDiscoverFragment)object).j;
                if (object != null) {
                    n13 = 58;
                    n12 = 1;
                    object4 = object2;
                    object2 = new xs.a(n12, null, (Subject)object3, null, 0, false, n13, null);
                    ((BaseQuickAdapter)object).n(n14, object2);
                }
            } else {
                object = ((ShortTVDiscoverFragment)object).j;
                if (object != null) {
                    n13 = 58;
                    n12 = 1;
                    object4 = a9;
                    a9 = new xs.a(n12, null, (Subject)object3, null, 0, false, n13, null);
                    ((BaseQuickAdapter)object).n(n10, a9);
                }
            }
        }
        return Unit.a;
    }

    private final void Y0() {
        Object object = this.getPageName();
        int n8 = 1;
        float f9 = Float.MIN_VALUE;
        Object object2 = new com.transsion.shorttv.ui.adapter.h((String)object, n8 != 0);
        object = ((BaseQuickAdapter)object2).h0();
        Object object3 = new ShortTvLoadMoreView();
        ((r6.f)object).C((q6.a)object3);
        ((BaseQuickAdapter)object2).h0().z(n8 != 0);
        ((BaseQuickAdapter)object2).h0().y(n8 != 0);
        object = ((BaseQuickAdapter)object2).h0();
        int n9 = 3;
        ((r6.f)object).E(n9);
        object = ((BaseQuickAdapter)object2).h0();
        object3 = new m(this);
        ((r6.f)object).D((p6.f)object3);
        object = new ShortTVDiscoverFragment$e();
        ((BaseQuickAdapter)object2).R0((DiffUtil$e)object);
        object = new n(this);
        ((BaseQuickAdapter)object2).w1((p6.d)object);
        int n10 = R$id.btn_download;
        object = new int[]{n10};
        ((BaseQuickAdapter)object2).l((int[])object);
        object = new o(this, n8 != 0);
        ((BaseQuickAdapter)object2).s1((p6.b)object);
        this.j = object2;
        object2 = (x)this.getMViewBinding();
        n10 = 2;
        if (object2 != null && (object2 = ((x)object2).b) != null) {
            object3 = ((View)object2).getContext();
            Object object4 = new NpaGridLayoutManager((Context)object3, n10);
            object3 = new ShortTVDiscoverFragment$f(this, (SafeRecyclerView)object2);
            ((GridLayoutManager)object4).d0((GridLayoutManager$c)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object4);
            object4 = this.j;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object4);
            n8 = 0;
            f9 = 0.0f;
            ((RecyclerView)object2).setItemAnimator(null);
            object4 = this.G;
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object4);
            this.I0();
            object4 = new ShortTVDiscoverFragment$g();
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object4);
        }
        if ((object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).c) != null) {
            f9 = 30.0f;
            n8 = a0.a(f9);
            n9 = this.z + n8;
            n8 = n8 * n10 + n9;
            n10 = 0;
            ((SwipeRefreshLayout)object2).setProgressViewOffset(false, n9, n8);
            object = new p((SwipeRefreshLayout)object2, this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
    }

    private static final void Z0(SwipeRefreshLayout swipeRefreshLayout, ShortTVDiscoverFragment object) {
        nh.m m8 = nh.m.a;
        int n8 = m8.e();
        if (n8 == 0) {
            object = fs.b.a;
            n8 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n8);
            swipeRefreshLayout.setRefreshing(false);
            return;
        }
        ((ShortTVDiscoverFragment)object).r1();
    }

    private static final void a1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        shortTVDiscoverFragment.loadMore();
    }

    private static final void b1(ShortTVDiscoverFragment shortTVDiscoverFragment, BaseQuickAdapter object, View object2, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, string2);
        object = shortTVDiscoverFragment.j;
        object = object != null && (object = ((BaseQuickAdapter)object).getData()) != null ? (xs.a)CollectionsKt.l0((List)object, n8) : null;
        if (object != null && (object = ((xs.a)object).b()) != null) {
            object2 = shortTVDiscoverFragment.U0();
            string2 = shortTVDiscoverFragment.getPageName();
            String string3 = shortTVDiscoverFragment.R0();
            ((ss.a)object2).c(string2, (Subject)object, n8, string3);
            object2 = null;
            shortTVDiscoverFragment.p1((Subject)object, false);
        }
    }

    private static final void c1(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean bl, BaseQuickAdapter object, View object2, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, string2);
        object = shortTVDiscoverFragment.j;
        object = object != null && (object = ((BaseQuickAdapter)object).getData()) != null ? (xs.a)CollectionsKt.l0((List)object, n8) : null;
        if (object != null && (object = ((xs.a)object).b()) != null) {
            object2 = shortTVDiscoverFragment.U0();
            string2 = shortTVDiscoverFragment.getPageName();
            String string3 = shortTVDiscoverFragment.R0();
            ((ss.a)object2).c(string2, (Subject)object, n8, string3);
            shortTVDiscoverFragment.p1((Subject)object, bl);
        }
    }

    private static final void d1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        int n8 = shortTVDiscoverFragment.isAdded();
        if (n8 == 0) {
            return;
        }
        Object object = (x)shortTVDiscoverFragment.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null) {
            n8 = ((RecyclerView)object).computeVerticalScrollOffset();
        } else {
            n8 = 0;
            object = null;
        }
        shortTVDiscoverFragment.F = 0;
        shortTVDiscoverFragment.o1(n8);
    }

    private static final Unit e1(ShortTVDiscoverFragment shortTVDiscoverFragment, OperatingResp operatingResp) {
        boolean bl;
        shortTVDiscoverFragment.hideLoading();
        boolean bl2 = shortTVDiscoverFragment.D;
        if (bl2) {
            if (operatingResp != null) {
                operatingResp = shortTVDiscoverFragment.M0(operatingResp);
            } else {
                bl = false;
                operatingResp = null;
            }
        }
        shortTVDiscoverFragment.z1(operatingResp);
        bl2 = true;
        if (operatingResp == null || (bl = operatingResp.isCache()) != bl2) {
            shortTVDiscoverFragment.k1(bl2);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit f0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return ShortTVDiscoverFragment.P0(shortTVDiscoverFragment);
    }

    private static final Unit f1(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        shortTVDiscoverFragment.hideLoading();
        shortTVDiscoverFragment.C1(shortTVRespData);
        return Unit.a;
    }

    public static /* synthetic */ void g0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.a1(shortTVDiscoverFragment);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit g1(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData object) {
        List list2 = object != null ? ((ShortTVRespData)object).getItems() : null;
        String string2 = "TAG";
        if (list2 != null) {
            object = ((ShortTVRespData)object).getItems();
            Intrinsics.e(object);
            object = (Collection)object;
            boolean bl = object.isEmpty();
            if (!bl) {
                a$a a$a = lg.a.a;
                String string3 = shortTVDiscoverFragment.i;
                Intrinsics.g(string3, string2);
                int n8 = 4;
                String string4 = "addHeaderView, has Favorite";
                a$a.f(a$a, string3, string4, false, n8, null);
                shortTVDiscoverFragment.H0();
                return Unit.a;
            }
        }
        a$a a$a = lg.a.a;
        String string5 = shortTVDiscoverFragment.i;
        Intrinsics.g(string5, string2);
        int n9 = 4;
        String string6 = "addHeaderView, has no Favorite";
        a$a.z(a$a, string5, string6, false, n9, null);
        shortTVDiscoverFragment.t1();
        return Unit.a;
    }

    public static /* synthetic */ void h0(SwipeRefreshLayout swipeRefreshLayout, ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.Z0(swipeRefreshLayout, shortTVDiscoverFragment);
    }

    private static final void h1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        LoadMoreStatus loadMoreStatus;
        Object object = shortTVDiscoverFragment.j;
        object = object != null && (object = ((BaseQuickAdapter)object).h0()) != null ? ((r6.f)object).i() : null;
        if (object == (loadMoreStatus = LoadMoreStatus.End)) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = shortTVDiscoverFragment.i;
        Intrinsics.g(string2, "TAG");
        a$a.f(a$a, string2, "load more\uff0c loadData", false, 4, null);
        shortTVDiscoverFragment.k1(false);
    }

    private final void hideLoading() {
        this.showContentView();
    }

    public static /* synthetic */ com.transsion.shorttv.utils.a i0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return ShortTVDiscoverFragment.J0(shortTVDiscoverFragment);
    }

    private static final void i1(ShortTVDiscoverFragment object) {
        object = ((ShortTVDiscoverFragment)object).j;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private final void initAd() {
        BiddingListManager biddingListManager = new BiddingListManager();
        Object object = (x)this.getMViewBinding();
        object = object != null ? ((x)object).b : null;
        biddingListManager.F((RecyclerView)object);
        object = androidx.lifecycle.v.a(this);
        biddingListManager.A((n0)object);
        biddingListManager.G("ShortTvDiscoverMostTrendingScene");
        object = new l(this);
        biddingListManager.z((Function2)object);
        this.H = biddingListManager;
    }

    public static /* synthetic */ ss.a j0() {
        return ShortTVDiscoverFragment.q1();
    }

    private final void j1() {
        ShortTvViewModel shortTvViewModel = this.l;
        if (shortTvViewModel != null) {
            int n8 = this.q;
            shortTvViewModel.h0(n8);
        }
    }

    public static /* synthetic */ Unit k0(ShortTVDiscoverFragment shortTVDiscoverFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return ShortTVDiscoverFragment.X0(shortTVDiscoverFragment, n8, biddingNativeManager);
    }

    private final void k1(boolean bl) {
        ShortTvViewModel shortTvViewModel = this.l;
        if (shortTvViewModel != null) {
            String string2 = this.k;
            int n8 = 8;
            shortTvViewModel.r0(string2, n8, bl);
        }
    }

    public static /* synthetic */ void l0(ShortTVDiscoverFragment shortTVDiscoverFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVDiscoverFragment.b1(shortTVDiscoverFragment, baseQuickAdapter, view, n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void l1() {
        int n8;
        ShortTVDiscoverFragment shortTVDiscoverFragment = this;
        int n9 = this.w;
        if (n9 < 0) return;
        Object object = this.t;
        if (object != null && (object = ((ShortTVBannerAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n9 >= n8) {
            return;
        }
        long l8 = shortTVDiscoverFragment.x;
        long l9 = 0L;
        long l10 = l8 - l9;
        n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n9 > 0) {
            l8 = System.currentTimeMillis();
            l9 = shortTVDiscoverFragment.x;
            l9 = l8 - l9;
        }
        long l11 = l9;
        Object object2 = shortTVDiscoverFragment.t;
        if (object2 == null) return;
        if ((object2 = ((ShortTVBannerAdapter)object2).getData()) == null) return;
        n8 = shortTVDiscoverFragment.w;
        if ((object2 = (BannerData)object2.get(n8)) == null) return;
        com.transsion.shorttv.utils.a a9 = this.O0();
        String string2 = this.getPageName();
        object = ShortTvItemType.BANNER;
        String string3 = ((ShortTvItemType)((Object)object)).getValue();
        String string4 = ((BannerData)object2).getSubjectId();
        Object object3 = ((BannerData)object2).getOps();
        Object object4 = object3 == null && (object3 = (object3 = ((BannerData)object2).getSubject()) != null ? ((Subject)object3).getOps() : null) == null ? (object = ((ShortTvItemType)((Object)object)).getValue()) : object3;
        Boolean bl = ((BannerData)object2).getHasResource();
        String string5 = ((BannerData)object2).getDeepLink();
        n8 = shortTVDiscoverFragment.w;
        Integer n10 = n8;
        object = ((BannerData)object2).getImage();
        Object object5 = object != null ? (object = ((Image)object).getUrl()) : null;
        n9 = ((BannerData)object2).getBuiltIn() ? 1 : 0;
        Boolean bl2 = n9 != 0;
        int n11 = 4112;
        String string6 = "opt";
        com.transsion.shorttv.utils.a.b(a9, string2, string6, string3, string4, null, (String)object4, bl, string5, n10, (String)object5, l11, bl2, null, n11, null);
    }

    private final void loadMore() {
        Object object = lg.a.a;
        Object object2 = this.i;
        Intrinsics.g(object2, "TAG");
        int n8 = 4;
        String string2 = "loadMore";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        object = nh.m.a;
        boolean bl = ((nh.m)object).e();
        if (bl) {
            object = this.j;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((r6.f)object).w();
            }
            if ((object = (x)this.getMViewBinding()) != null && (object = ((x)object).b) != null) {
                object2 = new d(this);
                long l8 = 300L;
                ((View)object).postDelayed((Runnable)object2, l8);
            }
        } else {
            object = fs.b.a;
            int n9 = R$string.short_tv_no_network_toast;
            ((b$a)object).d(n9);
            object = (x)this.getMViewBinding();
            if (object != null && (object = ((x)object).b) != null) {
                object2 = new e(this);
                long l9 = 500L;
                ((View)object).postDelayed((Runnable)object2, l9);
            }
        }
    }

    public static /* synthetic */ Unit m0(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        return ShortTVDiscoverFragment.g1(shortTVDiscoverFragment, shortTVRespData);
    }

    private final void m1(int n8, BannerData bannerData) {
        Object object = bannerData.getOps();
        boolean bl = false;
        String string2 = null;
        if (object == null && (object = (object = bannerData.getSubject()) != null ? ((Subject)object).getOps() : null) == null) {
            object = ShortTvItemType.BANNER.getValue();
        }
        Object object2 = this.O0();
        CharSequence charSequence = this.getPageName();
        String string3 = ShortTvItemType.BANNER.getValue();
        String string4 = bannerData.getSubjectId();
        Boolean bl2 = bannerData.getHasResource();
        String string5 = bannerData.getDeepLink();
        Integer n9 = n8;
        Object object3 = bannerData.getImage();
        if (object3 != null) {
            string2 = ((Image)object3).getUrl();
        }
        bl = bannerData.getBuiltIn();
        Boolean bl3 = bl;
        int n10 = 4240;
        object3 = "opt";
        com.transsion.shorttv.utils.a.d((com.transsion.shorttv.utils.a)object2, (String)charSequence, (String)object3, string3, string4, null, (String)object, bl2, null, string5, n9, string2, bl3, null, n10, null);
        string2 = bannerData.getDeepLink();
        if (string2 != null) {
            object2 = zr.a.a;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string2);
            string2 = "&ops=";
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append((String)object);
            object = Uri.parse(((StringBuilder)charSequence).toString());
            object = ((zr.a)object2).a((Uri)object);
            if (object != null) {
                ds.c.j((Uri)object);
            }
        }
    }

    public static /* synthetic */ void n0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.F1(shortTVDiscoverFragment);
    }

    private final void n1(int n8, int n9, float f9) {
        Object object = this.t;
        int n10 = 0;
        Object object2 = null;
        object = object != null && (object = ((ShortTVBannerAdapter)object).getData()) != null ? (BannerData)object.get(n8) : null;
        Object object3 = this.t;
        if (object3 != null && (object3 = ((ShortTVBannerAdapter)object3).getData()) != null) {
            object2 = (BannerData)object3.get(n9);
        }
        if (object != null && (object = ((BannerData)object).getImage()) != null && (object = ((Image)object).getAverageHueDark()) != null && object2 != null && (object2 = ((BannerData)object2).getImage()) != null && (object2 = ((Image)object2).getAverageHueDark()) != null) {
            if (n8 == n9) {
                n8 = Color.parseColor((String)object);
            } else {
                n8 = Color.parseColor((String)object);
                n9 = Color.parseColor((String)object2);
                n8 = i00.a.a(f9, n8, n9);
            }
            n9 = 0;
            ViewGroup.LayoutParams layoutParams = null;
            Object object4 = new int[]{n8, 0};
            object = GradientDrawable.Orientation.TOP_BOTTOM;
            Object object5 = new GradientDrawable((GradientDrawable.Orientation)((Object)object), (int[])object4);
            object4 = lr.c.a.b().d();
            n8 = object4.a() ? 1 : 0;
            if (n8 == 0) {
                object4 = this.s;
                if (object4 != null && (object4 = ((q0)object4).d) != null) {
                    ((View)object4).setBackground((Drawable)object5);
                }
            } else {
                object4 = (x)this.getMViewBinding();
                object = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams";
                if (object4 != null && (object4 = ((x)object4).d) != null) {
                    object2 = ((View)object4).getLayoutParams();
                    if (object2 != null) {
                        object3 = this.s;
                        int n11 = object3 != null && (object3 = ((q0)object3).d) != null ? ((View)object3).getHeight() : 1;
                        ((ViewGroup.LayoutParams)object2).height = n11;
                        ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object2);
                        ((View)object4).setBackground((Drawable)object5);
                    } else {
                        object4 = new NullPointerException((String)object);
                        throw object4;
                    }
                }
                if ((object4 = (x)this.getMViewBinding()) != null && (object4 = ((x)object4).c) != null) {
                    object5 = ((View)object4).getLayoutParams();
                    if (object5 != null) {
                        object5 = (ConstraintLayout$b)object5;
                        n10 = yr.a.a(74);
                        ((ViewGroup.MarginLayoutParams)object5).setMargins(0, n10, 0, 0);
                        ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object5);
                    } else {
                        object4 = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        throw object4;
                    }
                }
                if ((object4 = this.s) != null && (object4 = ((q0)object4).f) != null) {
                    object5 = ((View)object4).getLayoutParams();
                    if (object5 != null) {
                        ((ViewGroup.LayoutParams)object5).height = 0;
                        ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object5);
                    } else {
                        object4 = new NullPointerException((String)object);
                        throw object4;
                    }
                }
                if ((object4 = this.s) != null && (object4 = ((q0)object4).e) != null) {
                    layoutParams = ((View)object4).getLayoutParams();
                    if (layoutParams != null) {
                        int n12;
                        f9 = 5.6E-45f;
                        layoutParams.height = n12 = yr.a.a(4);
                        ((View)object4).setLayoutParams(layoutParams);
                    } else {
                        object4 = new NullPointerException((String)object);
                        throw object4;
                    }
                }
            }
        }
    }

    public static /* synthetic */ void o0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.i1(shortTVDiscoverFragment);
    }

    private final void o1(int n8) {
        int n9;
        this.F = n8 == 0 ? 0 : (n9 = this.F + n8);
        n8 = com.blankj.utilcode.util.y.e() * 9 / 16;
        n9 = Math.abs(this.F);
        boolean bl = true;
        if (n9 > (n8 /= 2)) {
            n8 = this.E ? 1 : 0;
            if (n8 == 0) {
                this.L0(false);
                this.E = bl;
            }
        } else {
            n8 = this.E ? 1 : 0;
            if (n8 != 0) {
                this.L0(bl);
                this.E = false;
            }
        }
    }

    public static /* synthetic */ Unit p0(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        return ShortTVDiscoverFragment.f1(shortTVDiscoverFragment, shortTVRespData);
    }

    private final void p1(Subject subject, boolean bl) {
        Context context = this.getContext();
        if (context != null) {
            ns.a a9 = ns.a.a;
            Context context2 = context;
            context2 = (FragmentActivity)context;
            String string2 = this.getPageName();
            String string3 = subject.getOps();
            int n8 = 192;
            String string4 = "download_subject";
            ns.a.b(a9, (FragmentActivity)context2, string2, string3, string4, bl, subject, null, null, n8, null);
        }
    }

    public static /* synthetic */ Unit q0(ShortTVDiscoverFragment shortTVDiscoverFragment, OperatingResp operatingResp) {
        return ShortTVDiscoverFragment.e1(shortTVDiscoverFragment, operatingResp);
    }

    private static final ss.a q1() {
        ss.a a9 = new ss.a();
        return a9;
    }

    public static /* synthetic */ void r0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.x1(shortTVDiscoverFragment);
    }

    public static /* synthetic */ Unit s0(ShortTVDiscoverFragment shortTVDiscoverFragment, View view, int n8, BannerData bannerData) {
        return ShortTVDiscoverFragment.w1(shortTVDiscoverFragment, view, n8, bannerData);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void s1(boolean bl) {
        Object object;
        int n8 = 0;
        Object object2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        if (bl) {
            ViewGroup.LayoutParams layoutParams;
            Object object3 = (x)this.getMViewBinding();
            if (object3 != null && (object3 = ((x)object3).f) != null) {
                int n9;
                layoutParams = ((View)object3).getLayoutParams();
                if (layoutParams == null) {
                    object3 = new NullPointerException((String)object2);
                    throw object3;
                }
                layoutParams = (ConstraintLayout$b)layoutParams;
                RecyclerView$r recyclerView$r = this.B;
                if (recyclerView$r != null) {
                    n9 = 0;
                    recyclerView$r = null;
                } else {
                    n9 = this.z;
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n9;
                ((View)object3).setLayoutParams(layoutParams);
            }
            if ((object3 = (x)this.getMViewBinding()) == null) return;
            object3 = ((x)object3).e;
            if (object3 == null) return;
            layoutParams = ((View)object3).getLayoutParams();
            if (layoutParams == null) {
                object3 = new NullPointerException((String)object2);
                throw object3;
            }
            layoutParams = (ConstraintLayout$b)layoutParams;
            object2 = this.B;
            if (object2 != null) {
                n8 = yr.a.a(90);
            }
            ((ViewGroup.MarginLayoutParams)layoutParams).height = n8;
            ((View)object3).setLayoutParams(layoutParams);
            return;
        }
        bl = this.Q0();
        if (bl && (bl = (object = lr.c.a.b().d()).a())) {
            ViewGroup.LayoutParams layoutParams;
            object = (x)this.getMViewBinding();
            if (object != null && (object = ((x)object).f) != null) {
                layoutParams = ((View)object).getLayoutParams();
                if (layoutParams == null) {
                    object = new NullPointerException((String)object2);
                    throw object;
                }
                layoutParams = (ConstraintLayout$b)layoutParams;
                int n10 = this.z;
                int n11 = this.N0();
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n10 += n11;
                ((View)object).setLayoutParams(layoutParams);
            }
            if ((object = (x)this.getMViewBinding()) == null) return;
            object = ((x)object).e;
            if (object == null) return;
            layoutParams = ((View)object).getLayoutParams();
            if (layoutParams != null) {
                layoutParams = (ConstraintLayout$b)layoutParams;
                ((ViewGroup.MarginLayoutParams)layoutParams).height = 0;
                ((View)object).setLayoutParams(layoutParams);
                return;
            }
            object = new NullPointerException((String)object2);
            throw object;
        }
        bl = this.Q0();
        if (bl) {
            bl = false;
            object = null;
        } else {
            bl = this.z;
        }
        Object object4 = (x)this.getMViewBinding();
        if (object4 != null && (object4 = ((x)object4).f) != null) {
            ViewGroup.LayoutParams layoutParams = ((View)object4).getLayoutParams();
            if (layoutParams == null) {
                object = new NullPointerException((String)object2);
                throw object;
            }
            layoutParams = (ConstraintLayout$b)layoutParams;
            ((ViewGroup.MarginLayoutParams)layoutParams).height = bl ? 1 : 0;
            ((View)object4).setLayoutParams(layoutParams);
        }
        if ((object = (x)this.getMViewBinding()) == null) return;
        object = ((x)object).e;
        if (object == null) return;
        object4 = ((View)object).getLayoutParams();
        if (object4 != null) {
            object4 = (ConstraintLayout$b)object4;
            ((ViewGroup.MarginLayoutParams)object4).height = 0;
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object4);
            return;
        }
        object = new NullPointerException((String)object2);
        throw object;
    }

    private final void showLoading() {
        this.showLoadingView();
    }

    public static /* synthetic */ void t0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.d1(shortTVDiscoverFragment);
    }

    private final void t1() {
        ShortTVFavoriteView shortTVFavoriteView = this.n;
        if (shortTVFavoriteView == null) {
            return;
        }
        com.transsion.shorttv.ui.adapter.h h9 = this.j;
        if (h9 != null) {
            Intrinsics.e(shortTVFavoriteView);
            h9.J0(shortTVFavoriteView);
        }
        this.n = null;
    }

    public static /* synthetic */ void u0(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean bl, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVDiscoverFragment.c1(shortTVDiscoverFragment, bl, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void v0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.h1(shortTVDiscoverFragment);
    }

    private final void v1(List object) {
        Object object2 = this.s;
        Object object3 = "TAG";
        if (object2 != null) {
            a$a a$a = lg.a.a;
            String string2 = this.i;
            Intrinsics.g(string2, (String)object3);
            int n8 = 4;
            boolean bl = false;
            String string3 = "set banner data";
            boolean bl2 = false;
            a$a.f(a$a, string2, string3, false, n8, null);
            object2 = new ArrayList();
            object = (Collection)object;
            object2.addAll(object);
            object = this.t;
            if (object != null) {
                ((ShortTVBannerAdapter)object).setData((List)object2);
            }
            return;
        }
        object2 = lg.a.a;
        Object object4 = this.i;
        Intrinsics.g(object4, (String)object3);
        int n9 = 4;
        boolean bl = false;
        Object object5 = "add banner HeaderView";
        ConstraintLayout constraintLayout = null;
        object3 = object2;
        a$a.f((a$a)object2, (String)object4, (String)object5, false, n9, null);
        object2 = this.getContext();
        if (object2 != null) {
            float f9;
            int n10;
            float f10;
            int n11;
            this.s = object2 = q0.c(LayoutInflater.from(this.getContext()));
            object2 = object2 != null && (object2 = ((q0)object2).e) != null ? ((View)object2).getLayoutParams() : null;
            object3 = this.B;
            if (object3 != null) {
                if (object2 != null) {
                    n11 = this.z;
                    f10 = 50.0f;
                    n10 = a0.a(f10);
                    ((ViewGroup.LayoutParams)object2).height = n11 += n10;
                }
            } else if (object2 != null) {
                n11 = this.z;
                f10 = 10.0f;
                n10 = a0.a(f10);
                ((ViewGroup.LayoutParams)object2).height = n11 += n10;
            }
            if ((object3 = this.s) != null && (object3 = ((q0)object3).e) != null) {
                ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
            }
            object2 = this.s;
            Intrinsics.e(object2);
            object2 = ((q0)object2).b;
            ((View)object2).getWindowVisibility();
            object3 = new Object();
            object4 = new h(this);
            ((ShortTVBannerAdapter)object3).k((Function3)object4);
            this.t = object3;
            ((Banner)object2).setAutoTurningTime(4000L);
            long l8 = 1000L;
            ((Banner)object2).setPagerScrollDuration(l8);
            object3 = this.requireContext();
            object4 = "requireContext(...)";
            Intrinsics.g(object3, (String)object4);
            n11 = ds.a.a((Context)object3) ? 1 : 0;
            n10 = 1;
            f10 = Float.MIN_VALUE;
            if (n11 != 0) {
                n11 = 3;
                f9 = 4.2E-45f;
            } else {
                n11 = n10;
                f9 = f10;
            }
            f9 = (float)n11 * 44.0f;
            n11 = a0.a(f9);
            float f11 = 16.0f;
            int n12 = a0.a(f11);
            ((Banner)object2).setPageMargin(n11, n12);
            object3 = new Object();
            ((Banner)object2).addPageTransformer((ViewPager2$PageTransformer)object3);
            object3 = new Object(this);
            ((Banner)object2).setOuterPageChangeListener((ViewPager2$OnPageChangeCallback)object3);
            object3 = this.t;
            ((Banner)object2).setAdapter((RecyclerView$Adapter)object3);
            object3 = new Object();
            object = (Collection)object;
            object3.addAll(object);
            object = this.t;
            Intrinsics.e(object);
            ((ShortTVBannerAdapter)object).setData((List)object3);
            object = new i(this);
            ((View)object2).post((Runnable)object);
            object5 = this.j;
            if (object5 != null) {
                object = this.s;
                Intrinsics.e(object);
                constraintLayout = ((q0)object).c;
                object = "root";
                Intrinsics.g(constraintLayout, (String)object);
                int n13 = 4;
                n9 = 0;
                bl = false;
                BaseQuickAdapter.y((BaseQuickAdapter)object5, constraintLayout, 0, 0, n13, null);
            }
            this.y = n10;
        }
    }

    public static /* synthetic */ void w0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        ShortTVDiscoverFragment.G1(shortTVDiscoverFragment);
    }

    private static final Unit w1(ShortTVDiscoverFragment shortTVDiscoverFragment, View view, int n8, BannerData bannerData) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(bannerData, "item");
        shortTVDiscoverFragment.m1(n8, bannerData);
        return Unit.a;
    }

    public static final /* synthetic */ void x0(ShortTVDiscoverFragment shortTVDiscoverFragment, RecyclerView recyclerView) {
        shortTVDiscoverFragment.K0(recyclerView);
    }

    private static final void x1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        shortTVDiscoverFragment.n1(0, 0, 0.0f);
    }

    public static final /* synthetic */ void y0(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean bl) {
        shortTVDiscoverFragment.L0(bl);
    }

    public static final /* synthetic */ int z0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return shortTVDiscoverFragment.w;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void z1(OperatingResp object) {
        Object object2;
        int n8;
        String string2;
        Collection collection;
        Object object3;
        int n9;
        block31: {
            Object object4;
            block28: {
                block29: {
                    int n10;
                    Object object5;
                    int n11;
                    block30: {
                        int n12;
                        n9 = this.isAdded();
                        if (n9 == 0) return;
                        n9 = this.isDetached();
                        if (n9 != 0) return;
                        n9 = this.isRemoving();
                        if (n9 != 0) {
                            return;
                        }
                        n9 = 1;
                        if (object == null) {
                            object = this.s;
                            if (object != null) return;
                            object = this.r;
                            boolean bl = object.isEmpty();
                            if (!bl) return;
                            object = this.j;
                            if (object == null) return;
                            if ((object = ((BaseQuickAdapter)object).getData()) == null) return;
                            bl = object.isEmpty();
                            if (bl != n9) return;
                            this.D1();
                            return;
                        }
                        object3 = this.u;
                        collection = null;
                        if (object3 != null) {
                            object3 = ((OperatingResp)object3).getVersion();
                        } else {
                            n11 = 0;
                            object3 = null;
                        }
                        object4 = ((OperatingResp)object).getVersion();
                        n11 = Intrinsics.c(object3, object4);
                        object4 = "TAG";
                        string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
                        if (n11 != 0) break block28;
                        object3 = lg.a.a;
                        Object object6 = this.i;
                        Intrinsics.g(object6, (String)object4);
                        object5 = this.u;
                        if (object5 != null) {
                            object5 = ((OperatingResp)object5).getVersion();
                        } else {
                            n12 = 0;
                            object5 = null;
                        }
                        Object object7 = ((OperatingResp)object).getVersion();
                        CharSequence charSequence = new StringBuilder();
                        String string3 = "setOperationListData oldVs:";
                        charSequence.append(string3);
                        charSequence.append((String)object5);
                        charSequence.append(", newVs:");
                        charSequence.append((String)object7);
                        object5 = charSequence.toString();
                        object7 = new String[]{object5};
                        int n13 = 4;
                        charSequence = null;
                        object5 = object3;
                        a$a.r((a$a)object3, (String)object6, object7, false, n13, null);
                        object5 = ((OperatingResp)object).getItems();
                        if (object5 == null || (object5 = (OperateItem)CollectionsKt.l0((List)object5, 0)) == null) break block29;
                        object6 = this.u;
                        Object object8 = object6 != null && (object6 = ((OperatingResp)object6).getItems()) != null && (object6 = (OperateItem)CollectionsKt.l0((List)object6, 0)) != null ? (object6 = ((OperateItem)object6).getMd5()) : null;
                        object6 = lh.a.a;
                        object7 = com.blankj.utilcode.util.o.j(object5);
                        charSequence = "toJson(...)";
                        Intrinsics.g(object7, (String)charSequence);
                        String string4 = ((lh.a$a)object6).d((String)object7);
                        ((OperateItem)object5).setMd5(string4);
                        object6 = this.i;
                        Intrinsics.g(object6, (String)object4);
                        object4 = ((OperatingResp)object).getBanners();
                        if (object4 != null) {
                            n10 = object4.size();
                            object4 = n10;
                        } else {
                            n10 = 0;
                            object4 = null;
                        }
                        object5 = new StringBuilder();
                        ((StringBuilder)object5).append("banner size: ");
                        ((StringBuilder)object5).append(object4);
                        object7 = ((StringBuilder)object5).toString();
                        n13 = 4;
                        charSequence = null;
                        object5 = object3;
                        a$a.f((a$a)object3, (String)object6, (String)object7, false, n13, null);
                        object3 = ((OperatingResp)object).getBanners();
                        if (object3 == null || (n11 = (object3 = (Collection)object3).isEmpty() ^ n9) != n9) break block30;
                        n11 = Intrinsics.c(object8, string4) ? 1 : 0;
                        if (n11 == 0) {
                            object3 = ((OperatingResp)object).getBanners();
                            Intrinsics.e(object3);
                            this.v1((List)object3);
                            this.L0(n9 != 0);
                            this.s1(n9 != 0);
                            object3 = this.A;
                            if (object3 != null) {
                                object4 = Boolean.TRUE;
                                object3.invoke(object4);
                            }
                            if ((object3 = (x)this.getMViewBinding()) != null && (object3 = ((x)object3).c) != null) {
                                object4 = ((View)object3).getLayoutParams();
                                if (object4 == null) {
                                    object = new NullPointerException(string2);
                                    throw object;
                                }
                                object4 = (ConstraintLayout$b)object4;
                                object5 = null;
                                n12 = a0.a(0.0f);
                                ((ViewGroup.MarginLayoutParams)object4).setMargins(0, n12, 0, 0);
                                ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object4);
                            }
                        }
                        break block29;
                    }
                    this.L0(false);
                    object3 = this.A;
                    if (object3 != null) {
                        object4 = Boolean.FALSE;
                        object3.invoke(object4);
                    }
                    this.s1(false);
                    n11 = this.Q0() ? 1 : 0;
                    if (n11 != 0 && (n11 = (int)((object3 = lr.c.a.b().d()).a() ? 1 : 0)) != 0) {
                        n11 = this.z;
                        n10 = this.N0();
                        n11 += n10;
                        object4 = (x)this.getMViewBinding();
                        if (object4 != null && (object4 = ((x)object4).c) != null) {
                            object5 = ((View)object4).getLayoutParams();
                            if (object5 == null) {
                                object = new NullPointerException(string2);
                                throw object;
                            }
                            object5 = (ConstraintLayout$b)object5;
                            ((ViewGroup.MarginLayoutParams)object5).setMargins(0, n11, 0, 0);
                            ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object5);
                        }
                    } else {
                        n11 = this.Q0() ? 1 : 0;
                        if (n11 != 0) {
                            n11 = 0;
                            object3 = null;
                        } else {
                            n11 = this.z;
                        }
                        object4 = (x)this.getMViewBinding();
                        if (object4 != null && (object4 = ((x)object4).c) != null) {
                            object5 = ((View)object4).getLayoutParams();
                            if (object5 == null) {
                                object = new NullPointerException(string2);
                                throw object;
                            }
                            object5 = (ConstraintLayout$b)object5;
                            ((ViewGroup.MarginLayoutParams)object5).setMargins(0, n11, 0, 0);
                            ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object5);
                        }
                    }
                }
                object3 = ((OperatingResp)object).getItems();
                this.A1((List)object3);
                this.u = object;
                break block31;
            }
            a$a a$a = lg.a.a;
            String string5 = this.i;
            Intrinsics.g(string5, (String)object4);
            object = ((OperatingResp)object).getVersion();
            object3 = new StringBuilder();
            object4 = "setOperationListData, version same:";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append((String)object);
            object = ((StringBuilder)object3).toString();
            String[] stringArray = new String[]{object};
            int n14 = 4;
            Object var13_18 = null;
            a$a.r(a$a, string5, stringArray, false, n14, null);
        }
        object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).c) != null && (n8 = ((SwipeRefreshLayout)object).isRefreshing()) == n9) {
            object = (x)this.getMViewBinding();
            if (object != null && (object = ((x)object).c) != null) {
                ((SwipeRefreshLayout)object).setRefreshing(false);
            }
        } else {
            object = this.C;
            if (object != null) {
                n9 = this.W0();
                object2 = n9 != 0;
                object.invoke(object2);
            }
        }
        if ((object = this.t) != null) {
            collection = ((ShortTVBannerAdapter)object).getData();
        }
        if ((collection = (Collection)collection) != null) {
            n8 = collection.isEmpty();
            if (n8 == 0) return;
        }
        if ((n8 = this.Q0()) == 0) return;
        object = lr.c.a.b().d();
        n8 = object.a();
        if (n8 == 0) return;
        n8 = this.z;
        n9 = this.N0();
        n8 += n9;
        object2 = (x)this.getMViewBinding();
        if (object2 == null) return;
        object2 = ((x)object2).c;
        if (object2 == null) return;
        object3 = ((View)object2).getLayoutParams();
        if (object3 != null) {
            object3 = (ConstraintLayout$b)object3;
            ((ViewGroup.MarginLayoutParams)object3).setMargins(0, n8, 0, 0);
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
            return;
        }
        object = new NullPointerException(string2);
        throw object;
    }

    public final void B1(RecyclerView$r recyclerView$r, Function1 function1) {
        Intrinsics.h(recyclerView$r, "pageScrollListener");
        Intrinsics.h(function1, "onLoaderSuccess");
        this.B = recyclerView$r;
        this.C = function1;
    }

    public void D1() {
        nh.m m8 = nh.m.a;
        int n8 = m8.e() ? 1 : 0;
        if (n8 == 0) {
            this.showNoNetworkView(false);
        } else {
            n8 = 1;
            PageStatusFragment.c0(this, false, n8, null);
        }
    }

    public void E1(List list2, boolean bl, boolean bl2) {
        Object object;
        int n8;
        int n9;
        int n10;
        Object object2;
        ShortTVDiscoverFragment shortTVDiscoverFragment;
        block51: {
            block53: {
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                boolean bl3;
                block52: {
                    Iterator iterator;
                    Object object7;
                    int n11;
                    shortTVDiscoverFragment = this;
                    object2 = (x)this.getMViewBinding();
                    n10 = 1;
                    if (object2 != null && (object2 = ((x)object2).c) != null) {
                        ((SwipeRefreshLayout)object2).setEnabled(n10 != 0);
                    }
                    if (bl) {
                        object2 = shortTVDiscoverFragment.H;
                        if (object2 != null) {
                            ((BiddingListManager)object2).y();
                        }
                        if (list2 != null && (object2 = (Subject)CollectionsKt.k0(list2)) != null) {
                            ((Subject)object2).setShowTitle(n10 != 0);
                        }
                    }
                    object2 = list2;
                    object2 = list2;
                    n9 = 10;
                    if (object2 == null || (n8 = object2.isEmpty()) != 0) break block51;
                    object2 = shortTVDiscoverFragment.j;
                    if ((object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null || (n8 = object2.isEmpty()) != n10) && !bl) break block52;
                    object2 = (x)this.getMViewBinding();
                    if (object2 != null && (object2 = ((x)object2).c) != null && (n8 = (int)(((SwipeRefreshLayout)object2).isRefreshing() ? 1 : 0)) == n10 && (object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).c) != null) {
                        ((SwipeRefreshLayout)object2).setRefreshing(false);
                    }
                    if ((object2 = this.getLogViewConfig()) != null) {
                        ((hj.b)object2).k(n10 != 0);
                    }
                    if ((object2 = shortTVDiscoverFragment.j) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                        object2 = object2.iterator();
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    while (object2 != null && (n11 = object2.hasNext()) == n10) {
                        object7 = (xs.a)object2.next();
                        n11 = ((xs.a)object7).d();
                        if (n11 != n10) continue;
                        object2.remove();
                    }
                    object2 = shortTVDiscoverFragment.j;
                    if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                        Collection<Object> collection;
                        if (list2 != null) {
                            object7 = list2;
                            object7 = list2;
                            n9 = CollectionsKt.v((Iterable)object7, n9);
                            collection = new Collection<Object>(n9);
                            iterator = object7.iterator();
                            while ((n11 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                                Object object8 = object7 = iterator.next();
                                object8 = (Subject)object7;
                                int n12 = 58;
                                int n13 = 1;
                                Object var16_29 = null;
                                Object object9 = object7;
                                object7 = new xs.a(n13, null, (Subject)object8, null, 0, false, n12, null);
                                collection.add(object7);
                            }
                        } else {
                            iterator = CollectionsKt.l();
                            collection = iterator;
                            collection = (Collection)((Object)iterator);
                        }
                        object2.addAll(collection);
                    }
                    if ((object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).b) != null) {
                        iterator = new Iterator(shortTVDiscoverFragment);
                        ((View)object2).post((Runnable)((Object)iterator));
                    }
                    break block53;
                }
                object2 = shortTVDiscoverFragment.j;
                if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                    object2 = CollectionsKt.l();
                }
                ArrayList<Object> arrayList = list2;
                arrayList = list2;
                Object object10 = new ArrayList();
                arrayList = arrayList.iterator();
                block2: while (bl3 = arrayList.hasNext()) {
                    block55: {
                        boolean bl4;
                        block54: {
                            object5 = object6 = arrayList.next();
                            object5 = (Subject)object6;
                            object4 = object2;
                            object4 = (Iterable)object2;
                            bl4 = object4 instanceof Collection;
                            if (!bl4) break block54;
                            object3 = object4;
                            object3 = (Collection)object4;
                            bl4 = object3.isEmpty();
                            if (bl4) break block55;
                        }
                        object4 = ((Iterable)object4).iterator();
                        while (bl4 = object4.hasNext()) {
                            object3 = ((xs.a)object4.next()).b();
                            bl4 = Intrinsics.c(object3, object5);
                            if (!bl4) continue;
                            continue block2;
                        }
                    }
                    object10.add(object6);
                }
                n8 = object10.isEmpty() ? 1 : 0;
                if (n8 != 0) {
                    object6 = lg.a.a;
                    object5 = shortTVDiscoverFragment.i;
                    Intrinsics.g(object5, "TAG");
                    a$a.f(object6, object5, "updateList \u5168\u90e8\u53bb\u91cd\u4e86", false, 4, null);
                    return;
                }
                object2 = shortTVDiscoverFragment.j;
                if (object2 != null) {
                    boolean bl5;
                    n9 = CollectionsKt.v(object10, n9);
                    arrayList = new ArrayList<Object>(n9);
                    Iterator iterator = object10.iterator();
                    while (bl5 = iterator.hasNext()) {
                        object10 = iterator.next();
                        object3 = object10;
                        object3 = (Subject)object10;
                        int n14 = 58;
                        int n15 = 1;
                        object4 = null;
                        object6 = object10;
                        object10 = new xs.a(n15, null, (Subject)object3, null, 0, false, n14, null);
                        arrayList.add(object10);
                    }
                    ((BaseQuickAdapter)object2).q(arrayList);
                }
            }
            if (bl2) {
                object2 = shortTVDiscoverFragment.j;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n8 = (int)(((r6.f)object2).r() ? 1 : 0)) == n10 && (object2 = shortTVDiscoverFragment.j) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((r6.f)object2).s();
                }
            } else {
                object2 = shortTVDiscoverFragment.j;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    r6.f.u(object2, false, n10, null);
                }
            }
            if ((n8 = (int)(this.W0() ? 1 : 0)) == 0 && (n8 = (int)(this.Q0() ? 1 : 0)) == 0) {
                Object object11;
                shortTVDiscoverFragment.L0(false);
                object2 = shortTVDiscoverFragment.A;
                if (object2 != null) {
                    object11 = Boolean.FALSE;
                    object2.invoke(object11);
                }
                shortTVDiscoverFragment.s1(false);
                object2 = (x)this.getMViewBinding();
                if (object2 != null && (object2 = ((x)object2).c) != null) {
                    object11 = ((View)object2).getLayoutParams();
                    if (object11 != null) {
                        object11 = (ConstraintLayout$b)object11;
                        n9 = shortTVDiscoverFragment.z;
                        ((ViewGroup.MarginLayoutParams)object11).setMargins(0, n9, 0, 0);
                        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object11);
                    } else {
                        object2 = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        throw object2;
                    }
                }
            }
            return;
        }
        if (bl) {
            Object object12;
            int n16;
            object2 = this.getLogViewConfig();
            if (object2 != null) {
                ((hj.b)object2).k(n10 != 0);
            }
            if ((object2 = shortTVDiscoverFragment.j) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                object2 = object2.iterator();
            } else {
                n8 = 0;
                object2 = null;
            }
            while (object2 != null && (n16 = object2.hasNext()) == n10) {
                object12 = (xs.a)object2.next();
                n16 = ((xs.a)object12).d();
                if (n16 != n10) continue;
                object2.remove();
            }
            object2 = shortTVDiscoverFragment.j;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                ArrayList<Object> arrayList;
                if (list2 != null) {
                    object12 = list2;
                    object12 = list2;
                    n9 = CollectionsKt.v((Iterable)object12, n9);
                    arrayList = new ArrayList<Object>(n9);
                    object = object12.iterator();
                    while ((n16 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                        Object object13 = object12 = object.next();
                        object13 = (Subject)object12;
                        int n17 = 58;
                        int n18 = 1;
                        Object var16_31 = null;
                        Object object14 = object12;
                        object12 = new xs.a(n18, null, (Subject)object13, null, 0, false, n17, null);
                        arrayList.add(object12);
                    }
                } else {
                    object = CollectionsKt.l();
                    arrayList = object;
                    arrayList = (Collection)object;
                }
                object2.addAll(arrayList);
            }
            if ((object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).b) != null) {
                object = new f(shortTVDiscoverFragment);
                ((View)object2).post((Runnable)object);
            }
        }
        if ((object2 = shortTVDiscoverFragment.j) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n8 = object2.isEmpty()) == n10) {
            if (bl) {
                object2 = this.getPageName();
                object = "minitv_explore";
                Intrinsics.c(object2, object);
            }
        } else if (bl2) {
            object2 = shortTVDiscoverFragment.j;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n8 = ((r6.f)object2).r()) == n10 && (object2 = shortTVDiscoverFragment.j) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                ((r6.f)object2).s();
            }
        } else {
            object2 = shortTVDiscoverFragment.j;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                r6.f.u(object2, false, n10, null);
            }
        }
        if ((object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).c) != null && (n8 = ((SwipeRefreshLayout)object2).isRefreshing()) == n10 && (object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).c) != null) {
            ((SwipeRefreshLayout)object2).setRefreshing(false);
        }
    }

    public String R0() {
        return "most_trending";
    }

    protected final com.transsion.shorttv.ui.adapter.h S0() {
        return this.j;
    }

    public int T0() {
        return R$layout.short_tv_layout_skeleton_drawing_discover;
    }

    public x V0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = ms.x.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public View getEmptyView(boolean bl) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = new c(this);
        stateView.retry((Function0)object);
        int n8 = this.getScreenType();
        String string2 = this.getPageStateLayoutTitle();
        String string3 = this.getEmptyDescText();
        object = stateView;
        stateView.showData(4, n8, false, string2, string3);
        return stateView;
    }

    public View getLoadingView() {
        String string2;
        Object object;
        block6: {
            block5: {
                Object t8;
                int n8;
                Object object2;
                block2: {
                    block3: {
                        block4: {
                            int n9;
                            object = LayoutInflater.from(this.requireContext());
                            int n10 = this.T0();
                            object2 = this.getFlStateView();
                            n8 = 0;
                            object = ((LayoutInflater)object).inflate(n10, (ViewGroup)object2, false);
                            n10 = R$id.v_bar_space;
                            t8 = ((View)object).findViewById(n10);
                            object2 = this.B;
                            string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
                            if (object2 == null) break block2;
                            int n11 = R$id.v_title;
                            object2 = ((View)object).findViewById(n11);
                            Intrinsics.g(object2, "findViewById(...)");
                            ViewGroup.LayoutParams layoutParams = ((View)object2).getLayoutParams();
                            if (layoutParams == null) break block3;
                            layoutParams = (ConstraintLayout$b)layoutParams;
                            float f9 = 10.0f;
                            ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n9 = a0.a(f9);
                            ((View)object2).setLayoutParams(layoutParams);
                            n11 = this.z;
                            float f10 = 32.0f;
                            int n12 = a0.a(f10);
                            n11 += n12;
                            Intrinsics.e(t8);
                            layoutParams = ((View)t8).getLayoutParams();
                            if (layoutParams == null) break block4;
                            layoutParams = (ConstraintLayout$b)layoutParams;
                            ((ViewGroup.MarginLayoutParams)layoutParams).height = n11;
                            ((View)t8).setLayoutParams(layoutParams);
                            break block5;
                        }
                        object = new NullPointerException(string2);
                        throw object;
                    }
                    object = new NullPointerException(string2);
                    throw object;
                }
                Intrinsics.e(t8);
                object2 = ((View)t8).getLayoutParams();
                if (object2 == null) break block6;
                object2 = (ConstraintLayout$b)object2;
                ((ViewGroup.MarginLayoutParams)object2).height = n8 = this.z;
                ((View)t8).setLayoutParams((ViewGroup.LayoutParams)object2);
            }
            return object;
        }
        object = new NullPointerException(string2);
        throw object;
    }

    public View getNoNetworkView() {
        Object object;
        block3: {
            block2: {
                object = this.l;
                if (object == null || (object = ((ShortTvViewModel)object).E0()) == null) break block2;
                Context context = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(context, string2);
                object = object.a(context);
                if (object != null) break block3;
            }
            object = super.getNoNetworkView();
        }
        int n8 = ((View)object).getPaddingStart();
        int n9 = ((View)object).getPaddingTop();
        int n10 = this.z;
        n9 += n10;
        n10 = a0.a(35.0f);
        n9 += n10;
        n10 = ((View)object).getPaddingEnd();
        int n11 = ((View)object).getPaddingBottom();
        ((View)object).setPadding(n8, n9, n10, n11);
        return object;
    }

    public String getPageName() {
        return "minitv_explore";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public int getScreenType() {
        return 4;
    }

    public void initListener() {
        Object object;
        Object object2 = this.B;
        if (object2 != null) {
            object2 = (x)this.getMViewBinding();
            if (object2 != null && (object2 = ((x)object2).b) != null) {
                object = this.B;
                Intrinsics.e(object);
                ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
            }
        } else {
            object2 = (x)this.getMViewBinding();
            if (object2 != null && (object2 = ((x)object2).b) != null) {
                object = new ShortTVDiscoverFragment$h(this);
                ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
            }
        }
        if ((object2 = (x)this.getMViewBinding()) != null && (object2 = ((x)object2).b) != null) {
            object = new k(this);
            ((View)object2).post((Runnable)object);
        }
    }

    public void initViewData() {
        ViewGroup.LayoutParams layoutParams;
        int n8;
        String string2;
        Object object = this.getArguments();
        if (object != null) {
            string2 = "tab_id";
            int n9 = this.q;
            n8 = ((BaseBundle)object).getInt(string2, n9);
        } else {
            n8 = this.q;
        }
        this.q = n8;
        object = (x)this.getMViewBinding();
        string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        if (object != null && (object = ((x)object).f) != null) {
            layoutParams = ((View)object).getLayoutParams();
            if (layoutParams != null) {
                int n10;
                layoutParams = (ConstraintLayout$b)layoutParams;
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n10 = this.z;
                ((View)object).setLayoutParams(layoutParams);
            } else {
                object = new NullPointerException(string2);
                throw object;
            }
        }
        if ((object = (x)this.getMViewBinding()) != null && (object = ((x)object).e) != null) {
            layoutParams = ((View)object).getLayoutParams();
            if (layoutParams != null) {
                layoutParams = (ConstraintLayout$b)layoutParams;
                string2 = null;
                ((ViewGroup.MarginLayoutParams)layoutParams).height = 0;
                ((View)object).setLayoutParams(layoutParams);
            } else {
                object = new NullPointerException(string2);
                throw object;
            }
        }
        this.Y0();
        this.initAd();
    }

    public void initViewModel() {
        boolean bl;
        Object object = lg.a.a;
        Object object2 = this.i;
        Intrinsics.g(object2, "TAG");
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("initViewModel ");
        ((StringBuilder)object3).append(this);
        object3 = ((StringBuilder)object3).toString();
        int n8 = 4;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = new v0(this);
        object2 = ShortTvViewModel.class;
        this.l = object = (ShortTvViewModel)((v0)object).a((Class)object2);
        if (object != null && (object = ((ShortTvViewModel)object).i0()) != null) {
            object2 = new q(this);
            object3 = new ShortTVDiscoverFragment$i((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
        if ((object = this.l) != null && (object = ((ShortTvViewModel)object).K0()) != null) {
            object2 = new r(this);
            object3 = new ShortTVDiscoverFragment$i((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
        if ((bl = ((lr.b)(object = lr.c.a.b())).c()) && (object = this.l) != null && (object = ((ShortTvViewModel)object).c0()) != null) {
            object2 = new b(this);
            object3 = new ShortTVDiscoverFragment$i((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
        this.t1();
        this.showLoading();
        object = this.getContext();
        if (object != null && (object2 = this.l) != null) {
            ((ShortTvViewModel)object2).P0((Context)object);
        }
        this.r1();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.H;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2 && bl) {
            this.G.e();
            Object object = (x)this.getMViewBinding();
            if (object != null) {
                object = ((x)object).b;
            } else {
                bl2 = false;
                object = null;
            }
            this.K0((RecyclerView)object);
        }
        if (bl2 = this.isResumed()) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public void onPause() {
        boolean bl;
        boolean bl2;
        super.onPause();
        this.l1();
        this.G.e();
        Object object = (x)this.getMViewBinding();
        if (object != null) {
            object = ((x)object).b;
        } else {
            bl2 = false;
            object = null;
        }
        this.K0((RecyclerView)object);
        object = this.s;
        if (object != null && (object = ((q0)object).b) != null && (bl2 = ((View)object).isAttachedToWindow()) == (bl = true)) {
            a$a a$a = lg.a.a;
            String string2 = this.i;
            Intrinsics.g(string2, "TAG");
            int n8 = 4;
            String string3 = "onPause banner stopTurning";
            a$a.f(a$a, string2, string3, false, n8, null);
            object = this.s;
            if (object != null && (object = ((q0)object).b) != null) {
                ((Banner)object).stopTurning();
            }
        }
    }

    public void onResume() {
        boolean bl;
        boolean bl2;
        long l8;
        super.onResume();
        this.x = l8 = System.currentTimeMillis();
        Object object = this.s;
        if (object != null && (object = ((q0)object).b) != null && (bl2 = ((View)object).isAttachedToWindow()) == (bl = true)) {
            a$a a$a = lg.a.a;
            String string2 = this.i;
            Intrinsics.g(string2, "TAG");
            int n8 = 4;
            String string3 = "onResume banner startTurning";
            a$a.f(a$a, string2, string3, false, n8, null);
            object = this.s;
            if (object != null && (object = ((q0)object).b) != null) {
                ((Banner)object).startTurning();
            }
        }
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.isVisible();
        if (!bl) {
            return;
        }
        bl = this.o;
        if (bl) {
            bl = false;
            Object var2_2 = null;
            this.o = false;
        } else {
            Object object = lr.c.a.b();
            bl = ((lr.b)object).c();
            if (bl && (object = this.l) != null) {
                ((ShortTvViewModel)object).o0();
            }
        }
    }

    public void r1() {
        this.j1();
        Object object = lr.c.a.b();
        boolean bl = ((lr.b)object).c();
        if (bl && (object = this.l) != null) {
            ((ShortTvViewModel)object).o0();
        }
        this.k = "1";
    }

    public void retryLoadData() {
        int n8;
        Object object = this.j;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = object.size()) == 0) {
            this.showLoading();
            this.r1();
        } else {
            LoadMoreStatus loadMoreStatus;
            LoadMoreStatus loadMoreStatus2;
            object = this.j;
            if (object != null && (loadMoreStatus2 = ((BaseQuickAdapter)object).h0().i()) == (loadMoreStatus = LoadMoreStatus.Fail)) {
                object = ((BaseQuickAdapter)object).h0();
                ((r6.f)object).w();
            }
        }
    }

    public final void u1() {
        Object object = (x)this.getMViewBinding();
        if (object != null && (object = ((x)object).b) != null) {
            ((RecyclerView)object).smoothScrollToPosition(0);
        }
    }

    public final void y1(boolean bl) {
        this.E = bl;
    }
}

