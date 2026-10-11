/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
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
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.r;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$id;
import com.transsion.home.R$string;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$a;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$b;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$c;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$d;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$e;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$f;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.home.fragment.hashtag.HashTagPageFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.home.fragment.hashtag.a;
import com.transsion.home.fragment.hashtag.b;
import com.transsion.home.fragment.hashtag.c;
import com.transsion.home.fragment.hashtag.d;
import com.transsion.home.fragment.hashtag.e;
import com.transsion.home.fragment.hashtag.f;
import com.transsion.home.fragment.hashtag.g;
import com.transsion.home.fragment.hashtag.h;
import com.transsion.home.fragment.hashtag.i;
import com.transsion.home.fragment.hashtag.j;
import com.transsion.home.fragment.hashtag.k;
import com.transsion.home.fragment.hashtag.l;
import com.transsion.home.fragment.hashtag.m;
import com.transsion.home.fragment.hashtag.m$a;
import com.transsion.home.hashtag.HashTagViewModel;
import com.transsion.home.hashtag.model.HashTagItem;
import com.transsion.home.hashtag.model.HashTagItemType;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import gl.q;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import uh.b$a;

public final class HashTagPageFragment
extends BaseFragment {
    public static final HashTagPageFragment$a o;
    public static final int p;
    private com.transsion.home.adapter.hashtag.a a;
    private final Lazy b;
    private int c;
    private String d;
    private String e;
    private String f;
    private String g;
    private long h;
    private boolean i;
    private HashTagPageFragment$b j;
    private View k;
    private View l;
    private View m;
    private boolean n;

    static {
        HashTagPageFragment$a hashTagPageFragment$a;
        o = hashTagPageFragment$a = new HashTagPageFragment$a(null);
        p = 8;
    }

    public HashTagPageFragment() {
        Object object = Reflection.b(HashTagViewModel.class);
        HashTagPageFragment$special$$inlined$activityViewModels$default$1 hashTagPageFragment$special$$inlined$activityViewModels$default$1 = new HashTagPageFragment$special$$inlined$activityViewModels$default$1(this);
        HashTagPageFragment$special$$inlined$activityViewModels$default$2 hashTagPageFragment$special$$inlined$activityViewModels$default$2 = new HashTagPageFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, hashTagPageFragment$special$$inlined$activityViewModels$default$1, hashTagPageFragment$special$$inlined$activityViewModels$default$2);
        this.c = 2;
        this.d = object = "";
        this.e = object;
        this.g = object;
    }

    private static final Unit A0(HashTagPageFragment object, RefreshBaseDto object2) {
        int n8;
        Object object3;
        int n9;
        Object object4;
        Object object5;
        Object object6 = lg.a.a;
        String string2 = ((HashTagPageFragment)object).d;
        if (object2 != null) {
            boolean n10 = ((RefreshBaseDto)object2).isRefresh();
            object5 = n10;
        } else {
            boolean bl = false;
            object5 = null;
        }
        if (object2 != null && (object4 = (List)((BaseDto)object2).getData()) != null) {
            n9 = object4.size();
            object4 = n9;
        } else {
            n9 = 0;
            object4 = null;
        }
        if (object2 != null) {
            object3 = ((BaseDto)object2).getCode();
        } else {
            n8 = 0;
            object3 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "observe data: filterId=";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        stringBuilder.append(", isRefresh=");
        stringBuilder.append(object5);
        stringBuilder.append(", dataSize=");
        stringBuilder.append(object4);
        stringBuilder.append(", code=");
        stringBuilder.append((String)object3);
        object5 = stringBuilder.toString();
        n8 = 4;
        stringBuilder = null;
        n9 = 0;
        object4 = null;
        a$a.f((a$a)object6, "HashTagPageFragment", (String)object5, false, n8, null);
        object6 = (q)((BaseFragment)object).getMViewBinding();
        string2 = null;
        if (object6 != null && (object6 = ((q)object6).f) != null) {
            ((SwipeRefreshLayout)object6).setRefreshing(false);
        }
        if (object2 == null) {
            return Unit.a;
        }
        object6 = ((BaseDto)object2).getCode();
        object5 = "0";
        boolean bl = Intrinsics.c(object6, object5);
        int n10 = 1;
        if (!bl) {
            int n11;
            boolean bl2 = ((RefreshBaseDto)object2).isRefresh();
            if (bl2) {
                int n12;
                object2 = (q)((BaseFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((q)object2).f) != null && (n12 = ((SwipeRefreshLayout)object2).isRefreshing()) == n10 && (object2 = (q)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((q)object2).f) != null) {
                    ((SwipeRefreshLayout)object2).setRefreshing(false);
                }
            } else {
                int n13;
                object2 = ((HashTagPageFragment)object).a;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n13 = ((r6.f)object2).r()) == n10 && (object2 = ((HashTagPageFragment)object).a) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                    ((r6.f)object2).v();
                }
            }
            if ((object2 = ((HashTagPageFragment)object).a) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n11 = object2.size()) == 0) {
                object2 = nh.m.a;
                boolean bl3 = ((nh.m)object2).e();
                if (!bl3) {
                    super.G0();
                } else {
                    super.J0();
                }
                return Unit.a;
            }
            object = nh.m.a;
            boolean bl4 = ((nh.m)object).e();
            if (!bl4) {
                object = uh.b.a;
                int n14 = com.tn.lib.widget.R$string.no_network_toast;
                ((b$a)object).d(n14);
            } else {
                object = uh.b.a;
                int n15 = com.transsnet.downloader.R$string.str_ad_video_error_tips;
                ((b$a)object).d(n15);
            }
            return Unit.a;
        }
        object6 = (List)((BaseDto)object2).getData();
        if (object6 != null) {
            boolean bl5;
            boolean bl6 = ((RefreshBaseDto)object2).isRefresh();
            if (bl6) {
                boolean bl7;
                long l8;
                long l9;
                long l10;
                long l11;
                boolean bl8;
                int n16;
                int n17;
                object2 = (q)((BaseFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((q)object2).f) != null && (n17 = ((SwipeRefreshLayout)object2).isRefreshing()) == n10 && (object2 = (q)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((q)object2).f) != null) {
                    ((SwipeRefreshLayout)object2).setRefreshing(false);
                }
                if ((object2 = ((HashTagPageFragment)object).a) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n16 = object2.isEmpty()) == n10 && !(bl8 = ((HashTagPageFragment)object).i) && (l11 = (l10 = (l9 = ((HashTagPageFragment)object).h) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
                    l9 = System.currentTimeMillis();
                    l8 = ((HashTagPageFragment)object).h;
                    object2 = l9 -= l8;
                    ((HashTagPageFragment)object).i = n10;
                } else {
                    boolean bl9 = false;
                    object2 = null;
                }
                object4 = ((HashTagPageFragment)object).d;
                object3 = (HashTagItem)CollectionsKt.k0((List)object6);
                if (object3 == null || (object3 = ((HashTagItem)object3).getUgcVideo()) == null || (object3 = ((UGCVideo)object3).getOps()) == null) {
                    object3 = "";
                }
                super.E0((String)object4, (Long)object2, (String)object3);
                object2 = ((HashTagPageFragment)object).a;
                if (object2 != null) {
                    object4 = object6;
                    object4 = (Collection)object6;
                    ((BaseQuickAdapter)object2).n1((Collection)object4);
                }
                if (bl7 = object6.isEmpty()) {
                    super.J0();
                } else {
                    super.u0();
                }
                object2 = (q)((BaseFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((q)object2).e) != null) {
                    object6 = new i((HashTagPageFragment)object);
                    ((View)object2).post((Runnable)object6);
                }
            } else {
                int n18;
                boolean bl10 = (object6 = (Collection)object6).isEmpty();
                if (!bl10) {
                    object2 = ((HashTagPageFragment)object).a;
                    if (object2 != null) {
                        ((BaseQuickAdapter)object2).q((Collection)object6);
                    }
                    super.u0();
                }
                if ((object2 = ((HashTagPageFragment)object).a) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n18 = ((r6.f)object2).r()) == n10 && (object2 = (q)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((q)object2).e) != null) {
                    object6 = new j((HashTagPageFragment)object);
                    long l12 = 300L;
                    ((View)object2).postDelayed((Runnable)object6, l12);
                }
            }
            if (!(bl5 = ((HashTagViewModel)(object2 = super.t0())).q((String)(object6 = ((HashTagPageFragment)object).d))) && (object = ((HashTagPageFragment)object).a) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                r6.f.u((r6.f)object, false, n10, null);
            }
        }
        return Unit.a;
    }

    private static final void B0(HashTagPageFragment hashTagPageFragment) {
        hashTagPageFragment.r0();
    }

    private static final void C0(HashTagPageFragment object) {
        object = ((HashTagPageFragment)object).a;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).s();
        }
    }

    private static final Unit D0(HashTagPageFragment hashTagPageFragment, Boolean bl) {
        Boolean bl2 = Boolean.TRUE;
        boolean bl3 = Intrinsics.c(bl, bl2);
        if (bl3) {
            hashTagPageFragment.showLoadingView();
        } else {
            hashTagPageFragment.v0();
        }
        return Unit.a;
    }

    private final void E0(String string2, Long l8, String string3) {
        HashTagPageFragment$b hashTagPageFragment$b = this.j;
        if (hashTagPageFragment$b != null) {
            hashTagPageFragment$b.a(string2, l8, string3);
        }
    }

    private final void G0() {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "showNoNetworkView";
        int n9 = 0;
        a$a.f((a$a)object, "HashTagPageFragment", string2, false, n8, null);
        object = this.l;
        Function0 function0 = null;
        if (object == null) {
            object = (q)this.getMViewBinding();
            object = object != null && (object = ((q)object).c) != null ? ((ViewStub)object).inflate() : null;
            this.l = object;
        }
        if ((object = this.l) != null) {
            jg.c.k((View)object);
            int n10 = R$id.state_view;
            object = (NoNetworkBigView)((View)object).findViewById(n10);
            if (object != null) {
                n10 = 0;
                string2 = null;
                n9 = 2;
                NoNetworkBigView.showTitle$default((NoNetworkBigView)object, false, null, n9, null);
                function0 = new k((NoNetworkBigView)object, this);
                ((NoNetworkBigView)object).retry(function0);
                function0 = new l();
                ((NoNetworkBigView)object).goToSetting(function0);
            }
            object = "home_hashtag_page";
            r.a((String)object);
        }
        if ((object = this.k) != null) {
            jg.c.g((View)object);
        }
        if ((object = this.m) != null) {
            jg.c.g((View)object);
        }
    }

    private static final Unit H0(NoNetworkBigView object, HashTagPageFragment object2) {
        jg.c.g((View)object);
        object = ((HashTagPageFragment)object2).t0();
        object2 = ((HashTagPageFragment)object2).d;
        ((HashTagViewModel)object).A((String)object2);
        r.b("home_hashtag_page");
        return Unit.a;
    }

    private static final Unit I0() {
        r.c("home_hashtag_page");
        return Unit.a;
    }

    private final void J0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "HashTagPageFragment";
        Object object3 = "showNoResultView";
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = this.m;
        if (object == null) {
            object = (q)this.getMViewBinding();
            object = object != null && (object = ((q)object).d) != null ? ((ViewStub)object).inflate() : null;
            this.m = object;
        }
        if ((object = this.m) != null) {
            jg.c.k((View)object);
            int n9 = R$id.tv_no_result;
            object2 = (TextView)((View)object).findViewById(n9);
            if (object2 != null) {
                int n10 = R$string.no_filter_result;
                object3 = this.getString(n10);
                ((TextView)object2).setText((CharSequence)object3);
            }
            if ((object2 = ((View)object).findViewById(n9 = R$id.tv_reset)) != null) {
                object3 = new c((View)object, this);
                ((View)object2).setOnClickListener((View.OnClickListener)object3);
            }
        }
        if ((object = this.k) != null) {
            jg.c.g((View)object);
        }
        if ((object = this.l) != null) {
            jg.c.g((View)object);
        }
    }

    private static final void K0(View object, HashTagPageFragment object2, View view) {
        jg.c.g((View)object);
        object = ((HashTagPageFragment)object2).t0();
        object2 = ((HashTagPageFragment)object2).d;
        ((HashTagViewModel)object).A((String)object2);
    }

    private final void L0() {
        Object object = this.a;
        if (object == null) {
            return;
        }
        Object object2 = ((BaseQuickAdapter)object).getData();
        int n8 = object2.isEmpty();
        if (n8 == 0) {
            Object object3;
            int n9;
            object2 = null;
            n8 = ((BaseQuickAdapter)object).getItemViewType(0);
            if (n8 == (n9 = ((Enum)(object3 = HashTagItemType.TAGS)).ordinal())) {
                object = (object = (HashTagItem)CollectionsKt.k0(((BaseQuickAdapter)object).getData())) != null ? ((HashTagItem)object).getSelectedTags() : null;
                object2 = object;
                object2 = (Collection)object;
                if (object2 != null && (n8 = (int)(object2.isEmpty() ? 1 : 0)) == 0) {
                    object3 = object;
                    object3 = (Iterable)object;
                    h h9 = new h();
                    int n10 = 30;
                    object = CollectionsKt.s0((Iterable)object3, " \u00b7 ", null, null, 0, null, h9, n10, null);
                    object2 = lg.a.a;
                    object3 = new StringBuilder();
                    ((StringBuilder)object3).append("showSelectedTagsBar: tagsText=");
                    ((StringBuilder)object3).append((String)object);
                    String string2 = ((StringBuilder)object3).toString();
                    int n11 = 4;
                    object3 = "HashTagPageFragment";
                    a$a.f((a$a)object2, (String)object3, string2, false, n11, null);
                    object2 = (q)this.getMViewBinding();
                    if (object2 != null && (object2 = ((q)object2).g) != null) {
                        ((TextView)object2).setText((CharSequence)object);
                        jg.c.k((View)object2);
                    }
                    return;
                }
                object = (q)this.getMViewBinding();
                if (object != null && (object = ((q)object).g) != null) {
                    jg.c.g((View)object);
                }
            }
        }
    }

    private static final CharSequence M0(UGCVideoHashTag uGCVideoHashTag) {
        Intrinsics.h(uGCVideoHashTag, "it");
        String string2 = uGCVideoHashTag.getTitle();
        if (string2 == null && (string2 = uGCVideoHashTag.getTag()) == null) {
            string2 = "";
        }
        return string2;
    }

    public static /* synthetic */ void a0(HashTagPageFragment hashTagPageFragment) {
        HashTagPageFragment.C0(hashTagPageFragment);
    }

    public static /* synthetic */ void b0(HashTagPageFragment hashTagPageFragment) {
        HashTagPageFragment.x0(hashTagPageFragment);
    }

    public static /* synthetic */ CharSequence c0(UGCVideoHashTag uGCVideoHashTag) {
        return HashTagPageFragment.M0(uGCVideoHashTag);
    }

    public static /* synthetic */ Unit d0(NoNetworkBigView noNetworkBigView, HashTagPageFragment hashTagPageFragment) {
        return HashTagPageFragment.H0(noNetworkBigView, hashTagPageFragment);
    }

    public static /* synthetic */ void e0(HashTagPageFragment hashTagPageFragment) {
        HashTagPageFragment.y0(hashTagPageFragment);
    }

    public static /* synthetic */ void f0(View view, HashTagPageFragment hashTagPageFragment, View view2) {
        HashTagPageFragment.K0(view, hashTagPageFragment, view2);
    }

    public static /* synthetic */ Unit g0() {
        return HashTagPageFragment.I0();
    }

    public static /* synthetic */ Unit h0(HashTagPageFragment hashTagPageFragment, Boolean bl) {
        return HashTagPageFragment.D0(hashTagPageFragment, bl);
    }

    public static /* synthetic */ void i0(HashTagPageFragment hashTagPageFragment) {
        HashTagPageFragment.w0(hashTagPageFragment);
    }

    public static /* synthetic */ Unit j0(HashTagPageFragment hashTagPageFragment, RefreshBaseDto refreshBaseDto) {
        return HashTagPageFragment.A0(hashTagPageFragment, refreshBaseDto);
    }

    public static /* synthetic */ void k0(HashTagPageFragment hashTagPageFragment) {
        HashTagPageFragment.B0(hashTagPageFragment);
    }

    public static final /* synthetic */ void l0(HashTagPageFragment hashTagPageFragment) {
        hashTagPageFragment.r0();
    }

    public static final /* synthetic */ com.transsion.home.adapter.hashtag.a m0(HashTagPageFragment hashTagPageFragment) {
        return hashTagPageFragment.a;
    }

    public static final /* synthetic */ String n0(HashTagPageFragment hashTagPageFragment) {
        return hashTagPageFragment.e;
    }

    public static final /* synthetic */ String o0(HashTagPageFragment hashTagPageFragment) {
        return hashTagPageFragment.g;
    }

    public static final /* synthetic */ String p0(HashTagPageFragment hashTagPageFragment) {
        return hashTagPageFragment.d;
    }

    public static final /* synthetic */ HashTagViewModel q0(HashTagPageFragment hashTagPageFragment) {
        return hashTagPageFragment.t0();
    }

    private final void r0() {
        int n8;
        Object object = (q)this.getMViewBinding();
        Object object2 = null;
        if (object != null && (object = ((q)object).e) != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = object instanceof GridLayoutManager;
        if (n9 != 0) {
            object2 = object;
            object2 = (GridLayoutManager)object;
        }
        if (object2 == null) {
            return;
        }
        object = this.a;
        if (object == null) {
            return;
        }
        Object object3 = ((BaseQuickAdapter)object).getData();
        n9 = object3.isEmpty();
        int n10 = 0;
        if (n9 == 0 && (n8 = ((BaseQuickAdapter)object).getItemViewType(0)) == (n9 = ((Enum)(object3 = HashTagItemType.TAGS)).ordinal())) {
            n8 = ((LinearLayoutManager)object2).findFirstVisibleItemPosition();
            if (n8 > 0) {
                n10 = 1;
            }
            if (n10 != (n8 = (int)(this.n ? 1 : 0))) {
                this.n = n10;
                if (n10 != 0) {
                    this.L0();
                } else {
                    object = (q)this.getMViewBinding();
                    if (object != null && (object = ((q)object).g) != null) {
                        jg.c.g((View)object);
                    }
                }
            }
            return;
        }
        object = (q)this.getMViewBinding();
        if (object != null && (object = ((q)object).g) != null) {
            jg.c.g((View)object);
        }
        this.n = false;
    }

    private final void showLoadingView() {
        long l8;
        long l9;
        long l10;
        boolean bl;
        boolean bl2;
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "HashTagPageFragment";
        String string3 = "showLoadingView";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = this.k;
        if (object == null) {
            object = (q)this.getMViewBinding();
            if (object != null && (object = ((q)object).b) != null) {
                object = ((ViewStub)object).inflate();
            } else {
                bl2 = false;
                object = null;
            }
            this.k = object;
        }
        if ((object = this.a) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true) && (object = this.k) != null) {
            jg.c.k((View)object);
        }
        if (!(bl2 = this.i) && !(bl2 = (l10 = (l9 = this.h) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            this.h = l9 = System.currentTimeMillis();
        }
        if ((object = this.l) != null) {
            jg.c.g((View)object);
        }
        if ((object = this.m) != null) {
            jg.c.g((View)object);
        }
        if ((object = this.m) != null) {
            jg.c.g((View)object);
        }
    }

    private final HashTagViewModel t0() {
        return (HashTagViewModel)this.b.getValue();
    }

    private final void u0() {
        View view = this.k;
        if (view != null) {
            jg.c.g(view);
        }
        if ((view = this.l) != null) {
            jg.c.g(view);
        }
        if ((view = this.m) != null) {
            jg.c.g(view);
        }
    }

    private final void v0() {
        View view = this.k;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private static final void w0(HashTagPageFragment object) {
        Object object2 = nh.m.a;
        boolean bl = ((nh.m)object2).e();
        if (bl) {
            object2 = ((HashTagPageFragment)object).t0();
            object = ((HashTagPageFragment)object).d;
            ((HashTagViewModel)object2).u((String)object);
        } else {
            object2 = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object2).d(n8);
            object2 = (q)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((q)object2).e) != null) {
                g g9 = new g((HashTagPageFragment)object);
                long l8 = 500L;
                ((View)object2).postDelayed(g9, l8);
            }
        }
    }

    private static final void x0(HashTagPageFragment object) {
        object = ((HashTagPageFragment)object).a;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((r6.f)object).v();
        }
    }

    private static final void y0(HashTagPageFragment object) {
        ((HashTagPageFragment)object).u0();
        Object object2 = com.transsion.home.fragment.hashtag.m.a();
        if (object2 != null) {
            ((hl.b)object2).e();
        }
        object2 = ((HashTagPageFragment)object).t0();
        object = ((HashTagPageFragment)object).d;
        ((HashTagViewModel)object2).A((String)object);
    }

    private final void z0() {
        Object object = this.t0();
        Object object2 = this.d;
        object = ((HashTagViewModel)object).s((String)object2);
        object2 = this.getViewLifecycleOwner();
        Function1 function1 = new e(this);
        m$a m$a = new m$a(function1);
        ((LiveData)object).j((u)object2, m$a);
        object = this.t0();
        object2 = this.d;
        object = ((HashTagViewModel)object).v((String)object2);
        object2 = this.getViewLifecycleOwner();
        function1 = new f(this);
        m$a = new m$a(function1);
        ((LiveData)object).j((u)object2, m$a);
    }

    public final void F0(HashTagPageFragment$b hashTagPageFragment$b) {
        this.j = hashTagPageFragment$b;
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        Intrinsics.h(object, "view");
        object = this.getArguments();
        object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString((String)(object3 = "arg_tab_id"))) == null) {
            object = object2;
        }
        this.d = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object3 = "fromOptId"))) == null) {
            object = object2;
        }
        this.e = object;
        object = this.getArguments();
        if (object != null) {
            object3 = "ugc_video_id";
            object = ((BaseBundle)object).getString((String)object3);
        } else {
            object = null;
        }
        this.f = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object3 = "hashtag_title"))) != null) {
            object2 = object;
        }
        this.g = object2;
        object3 = lg.a.a;
        object = this.d;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("initView: filterId=");
        ((StringBuilder)object2).append((String)object);
        Object object4 = ((StringBuilder)object2).toString();
        int n8 = 4;
        Object object5 = "HashTagPageFragment";
        int n9 = 0;
        float f9 = 0.0f;
        a$a.f((a$a)object3, (String)object5, (String)object4, false, n8, null);
        object = (q)this.getMViewBinding();
        int n10 = 1;
        if (object != null && (object = ((q)object).e) != null) {
            int n11;
            object5 = ((View)object).getContext();
            int n12 = this.c;
            object3 = new OffsetGridLayoutManager((Context)object5, n12, n10, false);
            object5 = new HashTagPageFragment$f((RecyclerView)object);
            ((GridLayoutManager)object3).d0((GridLayoutManager$c)object5);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            HashTagPageFragment$c hashTagPageFragment$c = new HashTagPageFragment$c(this);
            int n13 = 4;
            n9 = 1058642330;
            f9 = 0.6f;
            object4 = object3;
            object3 = new hl.b(f9, hashTagPageFragment$c, false, n13, null);
            int n14 = 2;
            ((hl.b)object3).l(n14);
            com.transsion.home.fragment.hashtag.m.b((hl.b)object3);
            object3 = com.transsion.home.fragment.hashtag.m.a();
            Intrinsics.e(object3);
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object3);
            object5 = new HashTagPageFragment$d(this);
            object4 = com.transsion.home.fragment.hashtag.m.a();
            this.a = object3 = new com.transsion.home.adapter.hashtag.a((com.transsion.home.adapter.hashtag.a$a)object5, (hl.b)object4);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            object3 = this.a;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((r6.f)object3).z(n10 != 0);
            }
            if ((object3 = this.a) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((r6.f)object3).y(n10 != 0);
            }
            if ((object3 = this.a) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                object5 = new b(this);
                ((r6.f)object3).D((p6.f)object5);
            }
            if ((n11 = ((RecyclerView)object).getItemDecorationCount()) < n10) {
                object5 = null;
                n14 = a0.a(0.0f);
                float f10 = 4.0f;
                n12 = a0.a(f10);
                f9 = 8.0f;
                n8 = a0.a(f9);
                n9 = a0.a(f9);
                object3 = new a(n14, n12, n8, n9);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
            }
            object3 = new HashTagPageFragment$e(this);
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object3);
        }
        if ((object = (q)this.getMViewBinding()) != null && (object = ((q)object).f) != null) {
            ((SwipeRefreshLayout)object).setEnabled(n10 != 0);
        }
        if ((object = (q)this.getMViewBinding()) != null && (object = ((q)object).f) != null) {
            object2 = new d(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
        this.z0();
    }

    public void lazyLoadData() {
    }

    public void onPause() {
        super.onPause();
        hl.b b9 = com.transsion.home.fragment.hashtag.m.a();
        if (b9 != null) {
            b9.e();
        }
    }

    public void onResume() {
        boolean bl;
        boolean bl2;
        super.onResume();
        Object object = this.l;
        if (object != null && (bl2 = jg.c.i((View)object)) == (bl = true) && (bl2 = ((nh.m)(object = nh.m.a)).e()) && (object = this.a) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == bl) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "HashTagPageFragment";
            String string3 = "onResume: network recovered, auto refresh";
            a$a.f(a$a, string2, string3, false, n8, null);
            object = this.l;
            if (object != null) {
                jg.c.g((View)object);
            }
            object = this.t0();
            String string4 = this.d;
            ((HashTagViewModel)object).A(string4);
        }
    }

    public q s0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = q.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

