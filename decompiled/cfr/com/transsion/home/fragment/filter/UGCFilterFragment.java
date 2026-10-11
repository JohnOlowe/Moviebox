/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.content.Context;
import android.graphics.Typeface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.bean.UGCFilterVideoItem;
import com.transsion.home.bean.UGCFilterVideoItem$a;
import com.transsion.home.bean.ugc.UGCFilterGrade;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.bean.ugc.UGCFilterResponse;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.fragment.filter.UGCFilterFragment$TabType;
import com.transsion.home.fragment.filter.UGCFilterFragment$a;
import com.transsion.home.fragment.filter.UGCFilterFragment$b;
import com.transsion.home.fragment.filter.UGCFilterFragment$c;
import com.transsion.home.fragment.filter.UGCFilterFragment$d;
import com.transsion.home.fragment.filter.UGCFilterFragment$e;
import com.transsion.home.fragment.filter.UGCFilterFragment$f;
import com.transsion.home.fragment.filter.UGCFilterFragment$g;
import com.transsion.home.fragment.filter.a0;
import com.transsion.home.fragment.filter.b0;
import com.transsion.home.fragment.filter.c0;
import com.transsion.home.fragment.filter.o;
import com.transsion.home.fragment.filter.p;
import com.transsion.home.fragment.filter.q;
import com.transsion.home.fragment.filter.r;
import com.transsion.home.fragment.filter.s;
import com.transsion.home.fragment.filter.t;
import com.transsion.home.fragment.filter.u;
import com.transsion.home.fragment.filter.v;
import com.transsion.home.fragment.filter.w;
import com.transsion.home.fragment.filter.x;
import com.transsion.home.fragment.filter.y;
import com.transsion.home.fragment.filter.z;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.view.filter.expand.UGCFilterExpandView;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import com.transsion.home.viewmodel.UGCFilterViewModel;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import gl.f0;
import gl.n0;
import hj.i;
import hl.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import nh.m;
import nh.n;
import ov.c;
import p6.d;
import r6.f;
import uh.b$a;

public final class UGCFilterFragment
extends BaseHomeSubFragment {
    public static final UGCFilterFragment$a E;
    public static final int F;
    private boolean A;
    private View B;
    private View C;
    private View D;
    private com.transsion.home.adapter.filter.a g;
    private UGCFilterViewModel h;
    private View i;
    private n0 j;
    private UGCFilterExpandView k;
    private int l = 1;
    private UGCFilterFragment$TabType m;
    private String n;
    private volatile String o;
    private String p;
    private UGCFilterResponse q;
    private final Map r;
    private Integer s;
    private Integer t;
    private Integer u;
    private String v;
    private int w;
    private b x;
    private HashMap y;
    private long z;

    static {
        UGCFilterFragment$a uGCFilterFragment$a;
        E = uGCFilterFragment$a = new UGCFilterFragment$a(null);
        F = 8;
    }

    public UGCFilterFragment() {
        Object object;
        this.m = object = UGCFilterFragment$TabType.FOR_U;
        this.n = "Education";
        this.r = object;
        this.w = 12;
    }

    public static /* synthetic */ Unit A0(UGCFilterFragment uGCFilterFragment, RefreshBaseDto refreshBaseDto) {
        return UGCFilterFragment.y1(uGCFilterFragment, refreshBaseDto);
    }

    private final void A1(boolean bl) {
        int n8;
        int n9;
        long l8;
        long l9;
        long l10;
        boolean bl2;
        Object object = lg.a.a;
        int n10 = this.l;
        Object object2 = this.s;
        Object object3 = this.t;
        Integer n11 = this.u;
        String string2 = this.m.getApiValue();
        CharSequence charSequence = new StringBuilder();
        Object object4 = "loadDataWithCurrentFilter: page=";
        charSequence.append((String)object4);
        charSequence.append(n10);
        charSequence.append(", level2=");
        charSequence.append(object2);
        charSequence.append(", level3=");
        charSequence.append(object3);
        charSequence.append(", level4=");
        charSequence.append(n11);
        charSequence.append(", sort=");
        charSequence.append(string2);
        charSequence.append(", isRefresh=");
        charSequence.append(bl);
        Object object5 = charSequence.toString();
        object2 = null;
        object3 = "UGCFilterFragment";
        ((a$a)object).c((String)object3, (String)object5, false);
        object5 = this.Y0();
        object = new HashMap(object5);
        this.y = object;
        if (bl && !(bl2 = this.A) && !(bl2 = (l10 = (l9 = this.z) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            this.z = l9 = System.currentTimeMillis();
        }
        if ((object2 = this.h) != null) {
            object3 = this.n;
            int n12 = this.l;
            int n13 = this.w;
            object = this.m;
            charSequence = ((UGCFilterFragment$TabType)((Object)object)).getApiValue();
            object4 = this.s;
            Integer n14 = this.t;
            Integer n15 = this.u;
            String string3 = this.v;
            ((UGCFilterViewModel)object2).m((String)object3, n12, n13, (String)charSequence, (Integer)object4, n14, n15, string3, bl);
        }
        this.l = bl ? (n9 = 2) : (n8 = this.l + 1);
    }

    public static /* synthetic */ void B0(UGCFilterFragment uGCFilterFragment, View view, View view2) {
        UGCFilterFragment.I1(uGCFilterFragment, view, view2);
    }

    private final void B1(UGCFilterItem uGCFilterItem) {
        a$a a$a = lg.a.a;
        String string2 = uGCFilterItem.getCategoryId();
        String string3 = uGCFilterItem.getName();
        String string4 = uGCFilterItem.getParentId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onUGCFilterItemSelected: id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", parentId=");
        stringBuilder.append(string4);
        string2 = stringBuilder.toString();
        a$a.c("UGCFilterFragment", string2, false);
        this.C1(uGCFilterItem);
    }

    public static /* synthetic */ void C0(UGCFilterFragment uGCFilterFragment) {
        UGCFilterFragment.L1(uGCFilterFragment);
    }

    private final void C1(UGCFilterItem object) {
        com.transsion.baselib.helper.a a9 = com.transsion.baselib.helper.a.a;
        object = this.c1((UGCFilterItem)object, "click_filter");
        a9.i("/home/ugc_filter", (Map)object);
    }

    public static /* synthetic */ void D0(UGCFilterFragment uGCFilterFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCFilterFragment.r1(uGCFilterFragment, baseQuickAdapter, view, n8);
    }

    private final void D1(TabLayout$Tab tabLayout$Tab, String object, boolean bl) {
        int n8;
        Object object2 = LayoutInflater.from(this.requireContext());
        int n9 = R$layout.item_home_filter_tab;
        Object object3 = this.j;
        if (object3 == null) {
            Intrinsics.z("headerBinding");
            n8 = 0;
            object3 = null;
        }
        object3 = ((n0)object3).c;
        object2 = ((LayoutInflater)object2).inflate(n9, (ViewGroup)object3, false);
        n9 = R$id.tv_tab_title;
        TextView textView = (TextView)((View)object2).findViewById(n9);
        textView.setText((CharSequence)object);
        object = "requireContext(...)";
        object3 = this.requireContext();
        Intrinsics.g(object3, (String)object);
        object = bl ? a.c((Context)object3) : a.d((Context)object3);
        if (object != null) {
            textView.setTypeface((Typeface)object);
        }
        object = this.requireContext();
        n8 = bl ? R$color.text_01 : R$color.text_02;
        int n10 = androidx.core.content.b.getColor((Context)object, n8);
        textView.setTextColor(n10);
        if (bl) {
            n10 = R$drawable.bg_item_filter_tab;
            ((View)object2).setBackgroundResource(n10);
        } else {
            ((View)object2).setBackgroundColor(0);
        }
        ((View)object2).setSelected(bl);
        tabLayout$Tab.setCustomView((View)object2);
    }

    public static /* synthetic */ void E0(UGCFilterFragment uGCFilterFragment, View view) {
        UGCFilterFragment.v1(uGCFilterFragment, view);
    }

    private final void E1() {
        Object object = this.B;
        Function0 function0 = null;
        if (object == null) {
            object = this.j;
            if (object == null) {
                Intrinsics.z("headerBinding");
                object = null;
            }
            this.B = object = ((n0)object).e.inflate();
        }
        if ((object = this.B) != null) {
            jg.c.k((View)object);
            int n8 = R$id.state_view;
            object = (NoNetworkBigView)((View)object).findViewById(n8);
            if (object != null) {
                n8 = 0;
                int n9 = 2;
                NoNetworkBigView.showTitle$default((NoNetworkBigView)object, false, null, n9, null);
                function0 = new p((NoNetworkBigView)object, this);
                ((NoNetworkBigView)object).retry(function0);
                function0 = new q();
                ((NoNetworkBigView)object).goToSetting(function0);
            }
            object = "/home/ugc_filter";
            com.tn.lib.view.r.a((String)object);
        }
    }

    public static final /* synthetic */ void F0(UGCFilterFragment uGCFilterFragment, TabLayout$Tab tabLayout$Tab, boolean bl) {
        uGCFilterFragment.X0(tabLayout$Tab, bl);
    }

    private static final Unit F1(NoNetworkBigView noNetworkBigView, UGCFilterFragment uGCFilterFragment) {
        jg.c.g(noNetworkBigView);
        uGCFilterFragment.loadData();
        com.tn.lib.view.r.b("/home/ugc_filter");
        return Unit.a;
    }

    public static final /* synthetic */ String G0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.p;
    }

    private static final Unit G1() {
        com.tn.lib.view.r.c("/home/ugc_filter");
        return Unit.a;
    }

    public static final /* synthetic */ com.transsion.home.adapter.filter.a H0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.g;
    }

    private final void H1(String string2) {
        Object object = this.D;
        if (object == null) {
            object = this.j;
            if (object == null) {
                Intrinsics.z("headerBinding");
                object = null;
            }
            this.D = object = ((n0)object).f.inflate();
        }
        if ((object = this.D) != null) {
            int n8;
            jg.c.k((View)object);
            int n9 = R$id.tv_no_result;
            Object object2 = (TextView)((View)object).findViewById(n9);
            if (object2 != null) {
                ((TextView)object2).setText(string2);
            }
            if ((string2 = ((View)object).findViewById(n8 = R$id.tv_reset)) != null) {
                object2 = new s(this, (View)object);
                ((View)((Object)string2)).setOnClickListener((View.OnClickListener)object2);
            }
        }
    }

    public static final /* synthetic */ String I0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.n;
    }

    private static final void I1(UGCFilterFragment uGCFilterFragment, View view, View view2) {
        uGCFilterFragment.s = null;
        uGCFilterFragment.t = null;
        uGCFilterFragment.u = null;
        uGCFilterFragment.o = "";
        jg.c.g(view);
        uGCFilterFragment.loadData();
    }

    public static final /* synthetic */ UGCFilterFragment$TabType J0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.m;
    }

    private final void J1() {
        String string2;
        int n8;
        Object object = this.q;
        if (object == null || (object = ((UGCFilterResponse)object).getItems()) == null) {
            object = CollectionsKt.l();
        }
        boolean bl = object.isEmpty();
        Object object2 = null;
        String string3 = "UGCFilterFragment";
        Object object3 = null;
        String string4 = "filterView";
        if (bl) {
            object = this.k;
            if (object == null) {
                Intrinsics.z(string4);
            } else {
                object3 = object;
            }
            jg.c.g((View)object3);
            lg.a.a.x(string3, "updateFilterViewData: no filter items", false);
            return;
        }
        Map map2 = MapsKt.c();
        Object object4 = this.s;
        if (object4 != null) {
            n8 = ((Number)object4).intValue();
            string2 = "level2";
            object4 = String.valueOf(n8);
            object4 = (String)map2.put(string2, object4);
        }
        if ((object4 = this.t) != null) {
            n8 = ((Number)object4).intValue();
            string2 = "level3";
            object4 = String.valueOf(n8);
            object4 = (String)map2.put(string2, object4);
        }
        if ((object4 = this.u) != null) {
            n8 = ((Number)object4).intValue();
            string2 = "level4";
            object4 = String.valueOf(n8);
            object4 = (String)map2.put(string2, object4);
        }
        if ((object4 = this.v) != null) {
            string2 = "grade";
            map2.put(string2, object4);
        }
        map2 = MapsKt.b(map2);
        object4 = lg.a.a;
        int n9 = object.size();
        StringBuilder stringBuilder = new StringBuilder();
        String string5 = "updateFilterViewData: items size=";
        stringBuilder.append(string5);
        stringBuilder.append(n9);
        stringBuilder.append(", selected=");
        stringBuilder.append(map2);
        string2 = stringBuilder.toString();
        ((a$a)object4).c(string3, string2, false);
        object2 = this.k;
        if (object2 == null) {
            Intrinsics.z(string4);
            object2 = null;
        }
        jg.c.k((View)object2);
        object2 = this.k;
        if (object2 == null) {
            Intrinsics.z(string4);
        } else {
            object3 = object2;
        }
        object2 = this.q;
        if (object2 == null || (object2 = ((UGCFilterResponse)object2).getGrades()) == null) {
            object2 = CollectionsKt.l();
        }
        ((UGCFilterExpandView)object3).updateList((List)object, "4", map2, (List)object2);
    }

    public static final /* synthetic */ b K0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.x;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void K1(UGCContentList var1_1, boolean var2_2) {
        block37: {
            block39: {
                block38: {
                    var3_3 = lg.a.a;
                    if (var1_1 != null && (var4_4 = var1_1.getItems()) != null) {
                        var5_5 = var4_4.size();
                    } else {
                        var5_5 = 0;
                        var4_4 = null;
                    }
                    var6_6 /* !! */  = new StringBuilder();
                    var6_6 /* !! */ .append("updateMovieList: isRefresh=");
                    var6_6 /* !! */ .append((boolean)var2_2);
                    var7_7 = ", size=";
                    var6_6 /* !! */ .append((String)var7_7);
                    var6_6 /* !! */ .append(var5_5);
                    var4_4 = var6_6 /* !! */ .toString();
                    var6_6 /* !! */  = "UGCFilterFragment";
                    var3_3.c((String)var6_6 /* !! */ , (String)var4_4, false);
                    if (var1_1 == null) break block37;
                    var3_3 = var1_1.getPager();
                    var8_8 = var3_3 != null && (var3_3 = var3_3.getPerPage()) != null ? var3_3.intValue() : 12;
                    this.w = var8_8;
                    var3_3 = var1_1.getItems();
                    var5_5 = 0;
                    var4_4 = null;
                    if (var3_3 != null) {
                        var3_3 = (Iterable)var3_3;
                        var9_9 = CollectionsKt.v((Iterable)var3_3, 10);
                        var7_7 = new ArrayList<Object>(var9_9);
                        var3_3 = var3_3.iterator();
                        while ((var9_9 = (int)var3_3.hasNext()) != 0) {
                            var10_10 = (UGCContent)var3_3.next();
                            var11_11 = UGCFilterVideoItem.Companion;
                            var12_12 = this.n;
                            var13_13 = this.Y0();
                            var10_10 = var11_11.b((UGCContent)var10_10, var12_12, var13_13);
                            var7_7.add(var10_10);
                        }
                        var3_3 = CollectionsKt.U0(var7_7);
                    } else {
                        var8_8 = 0;
                        var3_3 = null;
                    }
                    var14_14 = 1;
                    if (var2_2 == 0) break block38;
                    var15_15 = (gl.o)this.getMViewBinding();
                    if (var15_15 != null && (var15_15 = var15_15.d) != null && (var2_2 = var15_15.isRefreshing()) == var14_14 && (var15_15 = (gl.o)this.getMViewBinding()) != null && (var15_15 = var15_15.d) != null) {
                        var15_15.setRefreshing(false);
                    }
                    if (var3_3 != null && (var15_15 = (UGCFilterVideoItem)CollectionsKt.k0(var3_3)) != null && (var15_15 = var15_15.getContent()) != null && (var15_15 = var15_15.getVideo()) != null) {
                        var15_15 = var15_15.getCategory();
                    } else {
                        var2_2 = 0;
                        var15_15 = null;
                    }
                    var10_10 = UGCVideoType.EDUCATION.getValue();
                    var2_2 = Intrinsics.c(var15_15, var10_10);
                    if (var2_2 != 0) ** GOTO lbl-1000
                    var15_15 = this.g;
                    if (var15_15 != null) {
                        var2_2 = var15_15.S1();
                    } else {
                        var2_2 = 0;
                        var15_15 = null;
                    }
                    if (var2_2 == 0) {
                        var2_2 = 0;
                        var15_15 = null;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var2_2 = var14_14;
                    }
                    var10_10 = this.g;
                    if (var10_10 != null) {
                        var10_10.U1((boolean)var2_2);
                    }
                    if ((var15_15 = this.g) != null) {
                        var10_10 = var3_3;
                        var10_10 = (Collection)var3_3;
                        var15_15.n1((Collection)var10_10);
                    }
                    if (var3_3 != null && (var2_2 = var3_3.isEmpty()) == var14_14) {
                        var2_2 = var14_14;
                    } else {
                        var2_2 = 0;
                        var15_15 = null;
                    }
                    if (var2_2 != 0) {
                        var2_2 = R$string.no_filter_result;
                        var15_15 = this.getString(var2_2);
                        this.H1((String)var15_15);
                    } else {
                        this.h1();
                    }
                    break block39;
                }
                var15_15 = this.g;
                if (var15_15 != null) {
                    var15_15 = var15_15.getData();
                } else {
                    var2_2 = 0;
                    var15_15 = null;
                }
                var10_10 = new ArrayList();
                if (var3_3 == null) {
                    var3_3 = CollectionsKt.l();
                }
                if (var15_15 == null) ** GOTO lbl-1000
                var11_11 = var15_15;
                var11_11 = (Collection)var15_15;
                var16_16 = var11_11.isEmpty() ^ var14_14;
                if (var16_16 == var14_14) {
                    var16_16 = var14_14;
                } else lbl-1000:
                // 2 sources

                {
                    var16_16 = 0;
                    var11_11 = null;
                }
                if (var16_16 != 0) {
                    var3_3 = var3_3.iterator();
                    while ((var16_16 = var3_3.hasNext()) != 0) {
                        var11_11 = (UGCFilterVideoItem)var3_3.next();
                        var17_17 = var15_15.contains(var11_11);
                        if (var17_17) continue;
                        var10_10.add(var11_11);
                    }
                } else {
                    var3_3 = (Collection)var3_3;
                    var10_10.addAll(var3_3);
                }
                if ((var2_2 = var10_10.isEmpty()) != 0) {
                    var1_1 = this.g;
                    if (var1_1 != null && (var1_1 = var1_1.h0()) != null) {
                        r6.f.u((f)var1_1, false, var14_14, null);
                    }
                    lg.a.a.c((String)var6_6 /* !! */ , "updateMovieList: all items are duplicated", false);
                    return;
                }
                var15_15 = this.g;
                if (var15_15 != null) {
                    var15_15.q((Collection)var10_10);
                }
                if ((var15_15 = this.g) != null && (var15_15 = var15_15.h0()) != null && (var2_2 = var15_15.r()) == var14_14) {
                    var2_2 = var14_14;
                } else {
                    var2_2 = 0;
                    var15_15 = null;
                }
                if (var2_2 != 0 && (var15_15 = (gl.o)this.getMViewBinding()) != null && (var15_15 = var15_15.b()) != null) {
                    var3_3 = new r(this);
                    var18_18 = 300L;
                    var15_15.postDelayed((Runnable)var3_3, var18_18);
                }
            }
            var1_1 = var1_1.getPager();
            if (var1_1 != null) {
                var1_1 = var1_1.getHasMore();
                var15_15 = Boolean.FALSE;
                var20_19 = Intrinsics.c(var1_1, var15_15);
            } else {
                var20_19 = false;
                var1_1 = null;
            }
            if (var20_19 && (var1_1 = this.g) != null && (var1_1 = var1_1.h0()) != null) {
                r6.f.u((f)var1_1, false, var14_14, null);
            }
            var1_1 = lg.a.a;
            var15_15 = this.g;
            if (var15_15 != null && (var15_15 = var15_15.getData()) != null) {
                var2_2 = var15_15.size();
            } else {
                var2_2 = 0;
                var15_15 = null;
            }
            var3_3 = new StringBuilder();
            var4_4 = "updateMovieList: final adapter size=";
            var3_3.append((String)var4_4);
            var3_3.append(var2_2);
            var15_15 = var3_3.toString();
            var1_1.c((String)var6_6 /* !! */ , (String)var15_15, false);
        }
    }

    public static final /* synthetic */ UGCFilterResponse L0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.q;
    }

    private static final void L1(UGCFilterFragment object) {
        object = ((UGCFilterFragment)object).g;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).s();
        }
    }

    public static final /* synthetic */ HashMap M0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.y;
    }

    private final void M1() {
        String string2;
        int n8;
        int n9;
        CharSequence charSequence = new StringBuilder();
        Object object = this.s;
        String string3 = " \u2022 ";
        if (object != null) {
            n9 = ((Number)object).intValue();
            object = String.valueOf(n9);
            if ((object = this.a1((String)object)) != null) {
                n8 = com.tn.lib.widget.R$string.all;
                string2 = this.getString(n8);
                if ((n8 = (int)(Intrinsics.c(object, string2) ? 1 : 0)) == 0) {
                    charSequence.append((String)object);
                    charSequence.append(string3);
                }
            }
        }
        if ((object = this.t) != null) {
            n9 = ((Number)object).intValue();
            object = String.valueOf(n9);
            if ((object = this.a1((String)object)) != null) {
                n8 = com.tn.lib.widget.R$string.all;
                string2 = this.getString(n8);
                if ((n8 = (int)(Intrinsics.c(object, string2) ? 1 : 0)) == 0) {
                    charSequence.append((String)object);
                    charSequence.append(string3);
                }
            }
        }
        if ((object = this.u) != null) {
            n9 = ((Number)object).intValue();
            object = String.valueOf(n9);
            if ((object = this.a1((String)object)) != null) {
                n8 = com.tn.lib.widget.R$string.all;
                string2 = this.getString(n8);
                if ((n8 = (int)(Intrinsics.c(object, string2) ? 1 : 0)) == 0) {
                    charSequence.append((String)object);
                    charSequence.append(string3);
                }
            }
        }
        if ((object = this.v) != null && (object = this.b1((String)object)) != null) {
            n8 = com.tn.lib.widget.R$string.all;
            string2 = this.getString(n8);
            if ((n8 = (int)(Intrinsics.c(object, string2) ? 1 : 0)) == 0) {
                charSequence.append((String)object);
                charSequence.append(string3);
            }
        }
        object = null;
        n8 = 0;
        string2 = null;
        int n10 = 2;
        n9 = StringsKt.c0(charSequence, string3, false, n10, null) ? 1 : 0;
        if (n9 != 0) {
            n9 = charSequence.length() - n10;
            charSequence = charSequence.substring(0, n9);
        }
        object = charSequence;
        object = charSequence;
        n9 = object.length();
        if (n9 == 0) {
            int n11 = com.tn.lib.widget.R$string.all;
            charSequence = this.getString(n11);
        }
        if ((object = (gl.o)this.getMViewBinding()) != null && (object = ((gl.o)object).b) != null && (object = ((f0)object).b) != null) {
            charSequence = charSequence;
            ((TextView)object).setText(charSequence);
            jg.c.k((View)object);
        }
    }

    public static final /* synthetic */ View N0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.B;
    }

    public static final /* synthetic */ String O0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.v;
    }

    public static final /* synthetic */ Integer P0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.s;
    }

    public static final /* synthetic */ Integer Q0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.t;
    }

    public static final /* synthetic */ Integer R0(UGCFilterFragment uGCFilterFragment) {
        return uGCFilterFragment.u;
    }

    public static final /* synthetic */ void S0(UGCFilterFragment uGCFilterFragment) {
        uGCFilterFragment.loadData();
    }

    public static final /* synthetic */ void T0(UGCFilterFragment uGCFilterFragment, boolean bl) {
        uGCFilterFragment.A1(bl);
    }

    public static final /* synthetic */ void U0(UGCFilterFragment uGCFilterFragment, UGCFilterFragment$TabType uGCFilterFragment$TabType) {
        uGCFilterFragment.m = uGCFilterFragment$TabType;
    }

    public static final /* synthetic */ void V0(UGCFilterFragment uGCFilterFragment, int n8) {
        uGCFilterFragment.l = n8;
    }

    public static final /* synthetic */ void W0(UGCFilterFragment uGCFilterFragment) {
        uGCFilterFragment.M1();
    }

    private final void X0(TabLayout$Tab object, boolean bl) {
        if ((object = ((TabLayout$Tab)object).getCustomView()) == null) {
            return;
        }
        ((View)object).setSelected(bl);
        int n8 = R$id.tv_tab_title;
        TextView textView = (TextView)((View)object).findViewById(n8);
        if (textView != null) {
            Object object2 = "requireContext(...)";
            Context context = this.requireContext();
            Intrinsics.g(context, (String)object2);
            object2 = bl ? a.c(context) : a.d(context);
            if (object2 != null) {
                textView.setTypeface((Typeface)object2);
            }
            object2 = this.requireContext();
            int n9 = bl ? R$color.text_01 : R$color.text_02;
            int n10 = androidx.core.content.b.getColor((Context)object2, n9);
            textView.setTextColor(n10);
            if (bl) {
                int n11 = R$drawable.bg_item_filter_tab;
                ((View)object).setBackgroundResource(n11);
            } else {
                boolean bl2 = false;
                ((View)object).setBackgroundColor(0);
            }
        }
    }

    private final Map Y0() {
        String string2;
        int n8;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        Object object = this.s;
        if (object != null) {
            n8 = ((Number)object).intValue();
            string2 = "level2";
            object = String.valueOf(n8);
            object = (String)linkedHashMap.put(string2, object);
        }
        if ((object = this.t) != null) {
            n8 = ((Number)object).intValue();
            string2 = "level3";
            object = String.valueOf(n8);
            object = (String)linkedHashMap.put(string2, object);
        }
        if ((object = this.u) != null) {
            n8 = ((Number)object).intValue();
            string2 = "level4";
            object = String.valueOf(n8);
            object = (String)linkedHashMap.put(string2, object);
        }
        if ((object = this.v) != null) {
            string2 = "grade";
            linkedHashMap.put(string2, object);
        }
        return linkedHashMap;
    }

    private final void Z0() {
        Object object;
        Object object2;
        boolean bl;
        Object object3 = this.r;
        Object object4 = "4";
        if ((object3 = object3.get(object4)) == null) {
            object3 = CollectionsKt.l();
        }
        if (bl = (object3 = (List)object3).isEmpty()) {
            return;
        }
        object3 = this.j1();
        object4 = this.m;
        Object object5 = UGCFilterFragment$TabType.FOR_U;
        if (object4 != object5) {
            object4 = this.j;
            object5 = "headerBinding";
            int n8 = 0;
            object2 = null;
            if (object4 == null) {
                Intrinsics.z((String)object5);
                object4 = null;
            }
            if ((object4 = ((n0)object4).g) != null) {
                object = this.j;
                if (object == null) {
                    Intrinsics.z((String)object5);
                    object = null;
                }
                if ((object5 = ((n0)object).g) != null) {
                    n8 = this.m.ordinal();
                    object2 = ((TabLayout)object5).getTabAt(n8);
                }
                ((TabLayout)object4).selectTab((TabLayout$Tab)object2);
            }
        }
        if (!(bl = object3.isEmpty())) {
            this.o = object3 = "";
        }
        object3 = lg.a.a;
        object4 = this.s;
        object5 = this.t;
        object2 = this.u;
        object = new StringBuilder();
        ((StringBuilder)object).append("buildFilterView: level2=");
        ((StringBuilder)object).append(object4);
        ((StringBuilder)object).append(", level3=");
        ((StringBuilder)object).append(object5);
        ((StringBuilder)object).append(", level4=");
        ((StringBuilder)object).append(object2);
        object4 = ((StringBuilder)object).toString();
        ((a$a)object3).c("UGCFilterFragment", (String)object4, false);
        this.J1();
    }

    private final String a1(String string2) {
        Object object = this.q;
        if (object != null && (object = ((UGCFilterResponse)object).getItems()) != null) {
            Object object2;
            block3: {
                boolean bl;
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    object2 = object.next();
                    Object object3 = object2;
                    object3 = ((UGCFilterItem)object2).getCategoryId();
                    boolean bl2 = Intrinsics.c(object3, string2);
                    if (!bl2) continue;
                    break block3;
                }
                bl = false;
                object2 = null;
            }
            object2 = (UGCFilterItem)object2;
            if (object2 != null) {
                return ((UGCFilterItem)object2).getName();
            }
        }
        return null;
    }

    private final String b1(String string2) {
        Object object = this.q;
        if (object != null && (object = ((UGCFilterResponse)object).getGrades()) != null) {
            Object object2;
            block3: {
                boolean bl;
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    object2 = object.next();
                    Object object3 = object2;
                    object3 = ((UGCFilterGrade)object2).getGrade();
                    boolean bl2 = Intrinsics.c(object3, string2);
                    if (!bl2) continue;
                    break block3;
                }
                bl = false;
                object2 = null;
            }
            object2 = (UGCFilterGrade)object2;
            if (object2 != null) {
                return ((UGCFilterGrade)object2).getDescName();
            }
        }
        return null;
    }

    private final Map c1(UGCFilterItem object, String string2) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("event_type", string2);
        string2 = ((UGCFilterItem)object).getName();
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        String string3 = "title";
        hashMap.put(string3, string2);
        object = ((UGCFilterItem)object).getCategoryId();
        if (object == null) {
            object = object2;
        }
        hashMap.put("category_id", object);
        int n8 = this.e0();
        object = String.valueOf(n8);
        hashMap.put("tab_id", object);
        string2 = "btn";
        hashMap.put("rank_category", string2);
        object = this.p;
        if (object == null) {
            object = object2;
        }
        string2 = "from_opt_id";
        hashMap.put(string2, object);
        object = this.g;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (UGCFilterVideoItem)CollectionsKt.k0((List)object)) != null && (object = ((UGCFilterVideoItem)object).getOps()) != null) {
            object2 = object;
        }
        hashMap.put("ops", object2);
        return hashMap;
    }

    private final int d1() {
        return R$layout.home_empty_view_loading;
    }

    private final int e1() {
        int n8;
        int n9;
        FragmentActivity fragmentActivity = this.getActivity();
        n9 = fragmentActivity != null && (n9 = (int)(com.transsion.baseui.util.b.a(fragmentActivity) ? 1 : 0)) == (n8 = 1) ? 3 : 2;
        return n9;
    }

    private final void g1() {
        View view = this.C;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void h1() {
        View view = this.D;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void i1() {
        Object object = this.r;
        Object object2 = "4";
        if ((object = object.get(object2)) == null) {
            object = CollectionsKt.l();
        }
        object = (List)object;
        object2 = lg.a.a;
        int n8 = object.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initChannelView: root categories size=");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        stringBuilder = null;
        String string3 = "UGCFilterFragment";
        ((a$a)object2).c(string3, string2, false);
        boolean bl = object.isEmpty();
        if (bl) {
            object = this.k;
            if (object == null) {
                Intrinsics.z("filterView");
                bl = false;
                object = null;
            }
            jg.c.g((View)object);
            return;
        }
        this.Z0();
        this.A1(true);
    }

    private final void initViewModel() {
        Object object = this.h;
        if (object != null) {
            Object object2 = ((UGCFilterViewModel)object).j();
            Object object3 = new o(this);
            c0 c02 = new c0((Function1)object3);
            ((LiveData)object2).j(this, c02);
            object2 = ((UGCFilterViewModel)object).n();
            object3 = new t(this);
            c02 = new c0((Function1)object3);
            ((LiveData)object2).j(this, c02);
            object = ((UGCFilterViewModel)object).l();
            object2 = new u(this);
            object3 = new c0((Function1)object2);
            ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
        }
    }

    /*
     * Exception decompiling
     */
    private final HashMap j1() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 2[TRYBLOCK] [2 : 64->73)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final void k1() {
        b b9 = this.x;
        if (b9 == null) {
            UGCFilterFragment$c uGCFilterFragment$c = new UGCFilterFragment$c(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object = b9;
            b9 = new b(f9, uGCFilterFragment$c, false, n8, null);
            int n9 = 2;
            b9.l(n9);
            object = (gl.o)this.getMViewBinding();
            if (object != null && (object = ((gl.o)object).c) != null) {
                ((RecyclerView)object).addOnScrollListener(b9);
            }
            this.x = b9;
        }
    }

    private final void l1() {
        Object object = this.k;
        UGCFilterExpandView uGCFilterExpandView = null;
        String string2 = "filterView";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        UGCFilterViewModel uGCFilterViewModel = this.h;
        ((UGCFilterExpandView)object).setFilterViewModel(uGCFilterViewModel);
        object = this.k;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            uGCFilterExpandView = object;
        }
        object = new v(this);
        uGCFilterExpandView.setOnSelectionChanged((Function4)object);
    }

    private final void loadData() {
        this.startLoading();
        Object object = lg.a.a;
        String string2 = this.n;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("loadData: category=");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        stringBuilder = null;
        String string3 = "UGCFilterFragment";
        ((a$a)object).c(string3, string2, false);
        object = this.h;
        if (object != null) {
            string2 = this.n;
            ((UGCFilterViewModel)object).i(string2);
        }
    }

    private final void loadMore() {
        this.A1(false);
    }

    private static final Unit m1(UGCFilterFragment object, String object2, String string2, String string3, String string4) {
        boolean bl;
        a$a a$a = lg.a.a;
        Object object3 = ((UGCFilterFragment)object).h;
        Object object4 = null;
        object3 = object3 != null ? ((UGCFilterViewModel)object3).h((String)object2) : null;
        Object object5 = ((UGCFilterFragment)object).h;
        object5 = object5 != null ? ((UGCFilterViewModel)object5).h(string2) : null;
        Object object6 = ((UGCFilterFragment)object).h;
        object6 = object6 != null ? ((UGCFilterViewModel)object6).h(string3) : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("filter selection changed: lv2=");
        stringBuilder.append((String)object2);
        String string5 = " data=";
        stringBuilder.append(string5);
        stringBuilder.append(object3);
        stringBuilder.append(", lv3=");
        stringBuilder.append(string2);
        stringBuilder.append("  data=");
        stringBuilder.append(object5);
        stringBuilder.append(", lv4=");
        stringBuilder.append(string3);
        stringBuilder.append(" selectedGradeId=");
        stringBuilder.append(string4);
        stringBuilder.append(string5);
        stringBuilder.append(object6);
        object3 = stringBuilder.toString();
        object5 = "UGCFilterFragment";
        object6 = null;
        a$a.c((String)object5, (String)object3, false);
        if (object2 != null) {
            object2 = StringsKt.v((String)object2);
        } else {
            bl = false;
            object2 = null;
        }
        ((UGCFilterFragment)object).s = object2;
        if (string2 != null) {
            object2 = StringsKt.v(string2);
        } else {
            bl = false;
            object2 = null;
        }
        ((UGCFilterFragment)object).t = object2;
        if (string3 != null) {
            object2 = StringsKt.v(string3);
        } else {
            bl = false;
            object2 = null;
        }
        ((UGCFilterFragment)object).u = object2;
        ((UGCFilterFragment)object).v = string4;
        object2 = ((UGCFilterFragment)object).k;
        string2 = "filterView";
        if (object2 == null) {
            Intrinsics.z(string2);
            bl = false;
            object2 = null;
        }
        object2 = ((UGCFilterExpandView)object2).getSelectedIds();
        string3 = "grade";
        ((UGCFilterFragment)object).v = object2 = (String)object2.get(string3);
        object2 = ((UGCFilterFragment)object).k;
        if (object2 == null) {
            Intrinsics.z(string2);
        } else {
            object4 = object2;
        }
        ((UGCFilterExpandView)object4).collapseAll();
        object2 = ((UGCFilterFragment)object).x;
        if (object2 != null) {
            ((b)object2).e();
        }
        bl = true;
        ((UGCFilterFragment)object).l = bl;
        ((UGCFilterFragment)object).A1(bl);
        object = (gl.o)((BaseFragment)object).getMViewBinding();
        if (object != null && (object = ((gl.o)object).c) != null) {
            ((RecyclerView)object).scrollToPosition(0);
        }
        return Unit.a;
    }

    private final void n1() {
        this.r.clear();
        Object object = this.q;
        if (object != null && (object = ((UGCFilterResponse)object).getItems()) != null) {
            Object object2;
            Object object3;
            boolean bl;
            object = (Iterable)object;
            Object object4 = new LinkedHashMap();
            object = object.iterator();
            while (bl = object.hasNext()) {
                Object object5;
                object3 = object.next();
                object2 = object3;
                object2 = ((UGCFilterItem)object3).getParentId();
                if (object2 == null) {
                    object2 = "4";
                }
                if ((object5 = object4.get(object2)) == null) {
                    object5 = new ArrayList();
                    object4.put(object2, object5);
                }
                object5 = (List)object5;
                object5.add((Object)object3);
            }
            this.r.putAll(object4);
            object = lg.a.a;
            int n8 = this.r.size();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("initFilterMap: tree size=");
            ((StringBuilder)object3).append(n8);
            object4 = ((StringBuilder)object3).toString();
            bl = false;
            object3 = null;
            object2 = "UGCFilterFragment";
            ((a$a)object).c((String)object2, (String)object4, false);
        }
    }

    private final void o1() {
        com.transsion.home.adapter.filter.a a9;
        int n8;
        int n9;
        int n10 = this.e1();
        Object object = this.getContext();
        int n11 = 1;
        int n12 = 0;
        float f9 = 0.0f;
        b b9 = null;
        Object object2 = new OffsetGridLayoutManager((Context)object, n10, n11, false);
        object = (gl.o)this.getMViewBinding();
        if (object != null && (object = ((gl.o)object).c) != null) {
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        int n13 = (n9 = ((HomeTabId$a)(object2 = HomeTabId.Companion)).h((Integer)(object = Integer.valueOf(n8 = this.e0())), false)) == 0 && (n9 = StringsKt.H((String)(object2 = UGCVideoType.EDUCATION.getValue()), object = this.n, n11 != 0)) == 0 ? 0 : n11;
        object = new ArrayList();
        b9 = this.x;
        int n14 = 0;
        object2 = a9;
        a9 = new com.transsion.home.adapter.filter.a((List)object, b9, null, n10, n13 != 0);
        a9.h0().z(n11 != 0);
        a9.h0().y(n11 != 0);
        object2 = a9.h0();
        object = new w(this);
        ((f)object2).D((p6.f)object);
        object2 = new UGCFilterFragment$d();
        a9.R0((DiffUtil$e)object2);
        object2 = new x(this);
        a9.w1((d)object2);
        this.g = a9;
        object2 = (gl.o)this.getMViewBinding();
        if (object2 != null && (object2 = ((gl.o)object2).c) != null && (n9 = ((RecyclerView)object2).getItemDecorationCount()) < n11 && (object2 = (gl.o)this.getMViewBinding()) != null && (object2 = ((gl.o)object2).c) != null) {
            f9 = 4.0f;
            n14 = com.blankj.utilcode.util.a0.a(f9);
            n12 = com.blankj.utilcode.util.a0.a(f9);
            float f10 = 16.0f;
            n13 = com.blankj.utilcode.util.a0.a(f10);
            n10 = com.blankj.utilcode.util.a0.a(f10);
            object = new ig.b(n14, n12, n13, n10);
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        }
        if ((object2 = (gl.o)this.getMViewBinding()) != null && (object2 = ((gl.o)object2).c) != null) {
            object = this.g;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    private static final void p1(UGCFilterFragment uGCFilterFragment) {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            uGCFilterFragment.loadMore();
        } else {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            object = (gl.o)uGCFilterFragment.getMViewBinding();
            if (object != null && (object = ((gl.o)object).c) != null) {
                b0 b02 = new b0(uGCFilterFragment);
                long l8 = 500L;
                ((View)object).postDelayed(b02, l8);
            }
        }
    }

    private static final void q1(UGCFilterFragment object) {
        object = ((UGCFilterFragment)object).g;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    public static /* synthetic */ Unit r0(NoNetworkBigView noNetworkBigView, UGCFilterFragment uGCFilterFragment) {
        return UGCFilterFragment.F1(noNetworkBigView, uGCFilterFragment);
    }

    private static final void r1(UGCFilterFragment object, BaseQuickAdapter object2, View hashMap, int n8) {
        Intrinsics.h(object2, "adapter");
        Object object3 = "<unused var>";
        Intrinsics.h(hashMap, (String)object3);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        boolean bl = object2 instanceof UGCFilterVideoItem;
        if (bl) {
            hashMap = lg.a.a;
            object2 = (UGCFilterVideoItem)object2;
            object3 = ((UGCFilterVideoItem)object2).getVideoId();
            String string2 = ((UGCFilterVideoItem)object2).getTitle();
            CharSequence charSequence = new StringBuilder();
            String string3 = "click ugc video: id=";
            charSequence.append(string3);
            charSequence.append((String)object3);
            charSequence.append(", title=");
            charSequence.append(string2);
            object3 = charSequence.toString();
            charSequence = "UGCFilterFragment";
            ((a$a)((Object)hashMap)).c((String)charSequence, (String)object3, false);
            hashMap = ((UGCFilterVideoItem)object2).getContent();
            int n9 = 3;
            c.f((UGCContent)((Object)hashMap), null, null, n9, null);
            hashMap = new HashMap<String, String>();
            string2 = "item";
            hashMap.put("module_name", string2);
            hashMap.put("rank_category", string2);
            object = ((UGCFilterFragment)object).p;
            object3 = "";
            if (object == null) {
                object = object3;
            }
            string2 = "from_opt_id";
            hashMap.put(string2, (String)object);
            object = ((UGCFilterVideoItem)object2).getContent().getVideo();
            if (object == null || (object = ((UGCVideo)object).getBelongToCollection()) == null || (object = ((UGCVideoBelongToCollection)object).getCollectionId()) == null) {
                object = object3;
            }
            string2 = "belong_to_collection_id";
            hashMap.put(string2, (String)object);
            object = ((UGCFilterVideoItem)object2).getVideoId();
            if (object == null) {
                object = object3;
            }
            string2 = "content_id";
            hashMap.put(string2, (String)object);
            object = ((UGCFilterVideoItem)object2).getContent().getVideo();
            if (object == null || (object = ((UGCVideo)object).getSubjectId()) == null) {
                object = object3;
            }
            hashMap.put("refer_subject_id", (String)object);
            string2 = "ugc_video";
            hashMap.put("content_type", string2);
            String string4 = String.valueOf(n8);
            hashMap.put("position", string4);
            object = ((UGCFilterVideoItem)object2).getOps();
            if (object != null) {
                object3 = object;
            }
            hashMap.put("ops", (String)object3);
            object = com.transsion.baselib.helper.a.a;
            object2 = "/home/ugc_filter";
            ((com.transsion.baselib.helper.a)object).f((String)object2, hashMap);
        }
    }

    public static /* synthetic */ void s0(UGCFilterFragment uGCFilterFragment) {
        UGCFilterFragment.q1(uGCFilterFragment);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void s1(View object) {
        int n8;
        object = this.j;
        Object object2 = null;
        String string2 = "headerBinding";
        if (object == null) {
            Intrinsics.z(string2);
            n8 = 0;
            object = null;
        }
        object = ((n0)object).c;
        Intrinsics.g(object, "llTabMovie");
        Object object3 = this.j;
        if (object3 == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object3;
        }
        object2 = ((n0)object2).g;
        Intrinsics.g(object2, "tabMovie");
        jg.c.k((View)object);
        ((TabLayout)object2).removeAllTabs();
        n8 = R$string.item_filter_for_u;
        object = this.getString(n8);
        int n9 = R$string.item_filter_latest;
        string2 = this.getString(n9);
        int n10 = R$string.item_filter_hottest;
        object3 = this.getString(n10);
        object = ((Iterable)CollectionsKt.o(object, string2, object3)).iterator();
        n9 = 0;
        string2 = null;
        n10 = 0;
        object3 = null;
        while (true) {
            boolean bl;
            String string3;
            int n11;
            block13: {
                int[] nArray;
                block12: {
                    block10: {
                        block11: {
                            boolean bl2;
                            if (!(bl2 = object.hasNext())) {
                                object = new UGCFilterFragment$e(this);
                                ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object);
                                return;
                            }
                            Object t8 = object.next();
                            n11 = n10 + 1;
                            if (n10 < 0) {
                                CollectionsKt.u();
                            }
                            string3 = (String)t8;
                            UGCFilterFragment$TabType uGCFilterFragment$TabType = this.m;
                            nArray = UGCFilterFragment$b.a;
                            boolean bl3 = uGCFilterFragment$TabType.ordinal();
                            bl = true;
                            if ((bl3 = nArray[bl3]) == bl) break block10;
                            boolean bl4 = 2 != 0;
                            if (bl3 == bl4) break block11;
                            boolean bl5 = 3 != 0;
                            if (bl3 != bl5) {
                                object = new NoWhenBranchMatchedException();
                                throw object;
                            }
                            if (n10 != bl4) break block12;
                            break block13;
                        }
                        if (n10 != bl) break block12;
                        break block13;
                    }
                    if (n10 == 0) break block13;
                }
                bl = false;
                nArray = null;
            }
            object3 = ((TabLayout)object2).newTab();
            String string4 = "newTab(...)";
            Intrinsics.g(object3, string4);
            Intrinsics.e(string3);
            this.D1((TabLayout$Tab)object3, string3, bl);
            ((TabLayout)object2).addTab((TabLayout$Tab)object3, bl);
            n10 = n11;
        }
    }

    private final void showLoadingView() {
        Object object = this.j;
        if (object == null) {
            Intrinsics.z("headerBinding");
            object = null;
        }
        object = ((n0)object).d;
        Intrinsics.g(object, "loadingStub");
        int n8 = this.d1();
        ((ViewStub)object).setLayoutResource(n8);
        View view = this.C;
        if (view == null) {
            this.C = object = ((ViewStub)object).inflate();
        }
        if ((object = this.C) != null) {
            jg.c.k((View)object);
        }
    }

    public static /* synthetic */ void t0(UGCFilterFragment uGCFilterFragment) {
        UGCFilterFragment.u1(uGCFilterFragment);
    }

    private final void t1(View object) {
        Object object2;
        Object object3 = (gl.o)this.getMViewBinding();
        if (object3 != null && (object3 = ((gl.o)object3).d) != null) {
            object2 = null;
            ((SwipeRefreshLayout)object3).setEnabled(false);
        }
        if ((object3 = (gl.o)this.getMViewBinding()) != null && (object3 = ((gl.o)object3).d) != null) {
            object2 = new y(this);
            ((SwipeRefreshLayout)object3).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
        if ((object3 = (gl.o)this.getMViewBinding()) != null && (object3 = ((gl.o)object3).c) != null) {
            object2 = new UGCFilterFragment$f(this, (View)object);
            ((RecyclerView)object3).addOnScrollListener((RecyclerView$r)object2);
        }
        if ((object = (gl.o)this.getMViewBinding()) != null && (object = ((gl.o)object).b) != null && (object = ((f0)object).c) != null) {
            object3 = new z(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
    }

    public static /* synthetic */ void u0(UGCFilterFragment uGCFilterFragment) {
        UGCFilterFragment.x1(uGCFilterFragment);
    }

    private static final void u1(UGCFilterFragment uGCFilterFragment) {
        uGCFilterFragment.c0();
    }

    public static /* synthetic */ Unit v0() {
        return UGCFilterFragment.G1();
    }

    private static final void v1(UGCFilterFragment object, View view) {
        if ((object = (gl.o)((BaseFragment)object).getMViewBinding()) != null && (object = ((gl.o)object).c) != null) {
            ((RecyclerView)object).scrollToPosition(0);
        }
    }

    public static /* synthetic */ Unit w0(UGCFilterFragment uGCFilterFragment, BaseDto baseDto) {
        return UGCFilterFragment.w1(uGCFilterFragment, baseDto);
    }

    private static final Unit w1(UGCFilterFragment object, BaseDto object2) {
        Object object3;
        Object object4;
        boolean bl;
        String string2 = "UGCFilterFragment";
        if (object2 != null && (bl = Intrinsics.c(object4 = ((BaseDto)object2).getCode(), object3 = "0"))) {
            int n8;
            object4 = lg.a.a;
            object3 = (UGCFilterResponse)((BaseDto)object2).getData();
            if (object3 != null && (object3 = ((UGCFilterResponse)object3).getItems()) != null) {
                n8 = object3.size();
            } else {
                n8 = 0;
                object3 = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "getFilterItems success: items size=";
            stringBuilder.append(string3);
            stringBuilder.append(n8);
            object3 = stringBuilder.toString();
            ((a$a)object4).c(string2, (String)object3, false);
            object2 = (UGCFilterResponse)((BaseDto)object2).getData();
            if (object2 != null) {
                ((UGCFilterFragment)object).hideLoading();
                ((UGCFilterFragment)object).q = object2;
                super.n1();
                super.i1();
            }
            return Unit.a;
        }
        object4 = (gl.o)((BaseFragment)object).getMViewBinding();
        if (object4 != null && (object4 = ((gl.o)object4).d) != null) {
            object3 = new a0((UGCFilterFragment)object);
            long l8 = 200L;
            ((View)object4).postDelayed((Runnable)object3, l8);
        }
        object = lg.a.a;
        bl = false;
        object4 = null;
        if (object2 != null) {
            object3 = ((BaseDto)object2).getCode();
        } else {
            boolean bl2 = false;
            object3 = null;
        }
        if (object2 != null) {
            object4 = ((BaseDto)object2).getMsg();
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("getFilterItems failed: code=");
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(", msg=");
        ((StringBuilder)object2).append((String)object4);
        object2 = ((StringBuilder)object2).toString();
        ((a$a)object).i(string2, (String)object2, true);
        return Unit.a;
    }

    public static /* synthetic */ Unit x0(UGCFilterFragment uGCFilterFragment, UGCFilterItem uGCFilterItem) {
        return UGCFilterFragment.z1(uGCFilterFragment, uGCFilterItem);
    }

    private static final void x1(UGCFilterFragment uGCFilterFragment) {
        int n8 = uGCFilterFragment.isAdded();
        if (n8 != 0 && (n8 = uGCFilterFragment.isDetached()) == 0 && (n8 = uGCFilterFragment.isRemoving()) == 0) {
            uGCFilterFragment.hideLoading();
            n8 = com.transsnet.downloader.R$string.str_ad_video_error_tips;
            String string2 = uGCFilterFragment.getString(n8);
            uGCFilterFragment.H1(string2);
        }
    }

    public static /* synthetic */ void y0(UGCFilterFragment uGCFilterFragment) {
        UGCFilterFragment.p1(uGCFilterFragment);
    }

    private static final Unit y1(UGCFilterFragment object, RefreshBaseDto object2) {
        String string2;
        Object object3;
        int n8;
        Object object4 = (gl.o)((BaseFragment)object).getMViewBinding();
        int n9 = 1;
        if (object4 != null && (object4 = ((gl.o)object4).d) != null) {
            ((SwipeRefreshLayout)object4).setEnabled(n9 != 0);
        }
        object4 = null;
        if (object2 != null && (n8 = Intrinsics.c(object3 = ((BaseDto)object2).getCode(), string2 = "0")) != 0) {
            long l8;
            long l9;
            long l10;
            object3 = ((BaseFragment)object).getLogViewConfig();
            if (object3 != null) {
                ((hj.b)object3).k(n9 != 0);
            }
            object3 = ((UGCFilterFragment)object).g;
            string2 = "ops";
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && (n8 = (int)(object3.isEmpty() ? 1 : 0)) == n9 && (n8 = (int)(((UGCFilterFragment)object).A ? 1 : 0)) == 0 && (n8 = (int)((l10 = (l9 = ((UGCFilterFragment)object).z) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) > 0) {
                l9 = System.currentTimeMillis();
                l8 = ((UGCFilterFragment)object).z;
                l9 -= l8;
                object3 = ((BaseFragment)object).getLogViewConfig();
                if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
                    String string3 = "load_duration";
                    Object object5 = String.valueOf(l9);
                    ((HashMap)object3).put(string3, object5);
                    object5 = (UGCContentList)((BaseDto)object2).getData();
                    if (object5 != null && (object5 = ((UGCContentList)object5).getItems()) != null && (object5 = (UGCContent)CollectionsKt.k0((List)object5)) != null && (object5 = ((UGCContent)object5).getVideo()) != null) {
                        object4 = ((UGCVideo)object5).getOps();
                    }
                    ((HashMap)object3).put(string2, object4);
                }
                ((UGCFilterFragment)object).A = n9;
            } else {
                Object object6 = ((BaseFragment)object).getLogViewConfig();
                if (object6 != null && (object6 = ((hj.b)object6).g()) != null) {
                    object3 = (UGCContentList)((BaseDto)object2).getData();
                    if (object3 != null && (object3 = ((UGCContentList)object3).getItems()) != null && (object3 = (UGCContent)CollectionsKt.k0((List)object3)) != null && (object3 = ((UGCContent)object3).getVideo()) != null) {
                        object4 = ((UGCVideo)object3).getOps();
                    }
                    ((HashMap)object6).put(string2, object4);
                }
            }
            object4 = (UGCContentList)((BaseDto)object2).getData();
            if (object4 != null) {
                boolean bl = ((RefreshBaseDto)object2).isRefresh();
                super.K1((UGCContentList)object4, bl);
                object2 = ((UGCFilterFragment)object).B;
                if (object2 != null) {
                    jg.c.g((View)object2);
                }
            }
            ((UGCFilterFragment)object).hideLoading();
            return Unit.a;
        }
        if (object2 != null && (n8 = ((RefreshBaseDto)object2).isRefresh()) == n9) {
            object3 = (gl.o)((BaseFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((gl.o)object3).d) != null && (n8 = (int)(((SwipeRefreshLayout)object3).isRefreshing() ? 1 : 0)) == n9) {
                object3 = (gl.o)((BaseFragment)object).getMViewBinding();
                if (object3 != null && (object3 = ((gl.o)object3).d) != null) {
                    string2 = null;
                    ((SwipeRefreshLayout)object3).setRefreshing(false);
                }
                ((BaseHomeSubFragment)object).n0();
            }
        } else {
            object3 = ((UGCFilterFragment)object).g;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n8 = ((f)object3).r()) == n9 && (object3 = ((UGCFilterFragment)object).g) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((f)object3).v();
            }
        }
        if ((object3 = ((UGCFilterFragment)object).g) != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && (n8 = object3.size()) == 0) {
            object2 = nh.m.a;
            boolean n10 = ((m)object2).e();
            if (!n10) {
                super.E1();
            } else {
                int n11 = com.transsnet.downloader.R$string.str_ad_video_error_tips;
                object2 = ((Fragment)object).getString(n11);
                super.H1((String)object2);
            }
            return Unit.a;
        }
        object = nh.m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            object = uh.b.a;
            n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
        } else {
            object = uh.b.a;
            n8 = com.transsnet.downloader.R$string.str_ad_video_error_tips;
            ((b$a)object).d(n8);
        }
        object = lg.a.a;
        if (object2 != null) {
            object3 = ((BaseDto)object2).getCode();
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object2 != null) {
            object4 = ((BaseDto)object2).getMsg();
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("getUGCContentList failed: code=");
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(", msg=");
        ((StringBuilder)object2).append((String)object4);
        object2 = ((StringBuilder)object2).toString();
        ((a$a)object).i("UGCFilterFragment", (String)object2, n9 != 0);
        return Unit.a;
    }

    public static /* synthetic */ Unit z0(UGCFilterFragment uGCFilterFragment, String string2, String string3, String string4, String string5) {
        return UGCFilterFragment.m1(uGCFilterFragment, string2, string3, string4, string5);
    }

    private static final Unit z1(UGCFilterFragment object, UGCFilterItem uGCFilterItem) {
        if (uGCFilterItem != null) {
            a$a a$a = lg.a.a;
            String string2 = uGCFilterItem.getCategoryId();
            String string3 = uGCFilterItem.getName();
            CharSequence charSequence = new StringBuilder();
            String string4 = "selectFilterItemLiveData changed: id=";
            charSequence.append(string4);
            charSequence.append(string2);
            charSequence.append(", name=");
            charSequence.append(string3);
            string2 = charSequence.toString();
            string3 = null;
            charSequence = "UGCFilterFragment";
            a$a.c((String)charSequence, string2, false);
            ((UGCFilterFragment)object).B1(uGCFilterItem);
            object = ((UGCFilterFragment)object).x;
            if (object != null) {
                ((b)object).e();
            }
        }
        return Unit.a;
    }

    public void c0() {
        super.c0();
        boolean bl = true;
        this.l = bl;
        this.A1(bl);
        b b9 = this.x;
        if (b9 != null) {
            b9.e();
        }
    }

    public RecyclerView f0() {
        Object object = (gl.o)this.getMViewBinding();
        object = object != null ? ((gl.o)object).c : null;
        return object;
    }

    public gl.o f1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.o.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String g0() {
        int n8;
        int n9 = this.e1();
        String string2 = n9 != (n8 = 2) ? (n9 != (n8 = 3) ? "HomeFragmentListLinearTemplateAd" : "HomeFragmentListGrid3TemplateAd") : "HomeFragmentListGrid2TemplateAd";
        return string2;
    }

    public void hideLoading() {
        this.g1();
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.initView((View)object, (Bundle)object2);
        object = new v0(this);
        this.h = object = (UGCFilterViewModel)((v0)object).a(UGCFilterViewModel.class);
        object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.ugc_header_filter;
        Object object3 = null;
        object = ((LayoutInflater)object).inflate(n8, null);
        this.j = object2 = n0.a((View)object);
        if (object2 == null) {
            object2 = "headerBinding";
            Intrinsics.z((String)object2);
        } else {
            object3 = object2;
        }
        this.k = object2 = ((n0)object3).b;
        this.l1();
        Intrinsics.e(object);
        this.s1((View)object);
        this.k1();
        this.o1();
        this.t1((View)object);
        com.transsion.home.adapter.filter.a a9 = this.g;
        if (a9 != null) {
            int n9 = 6;
            BaseQuickAdapter.y(a9, (View)object, 0, 0, n9, null);
        }
        this.initViewModel();
        object2 = new UGCFilterFragment$g(this);
        this.setNetListener((n)object2);
        this.i = object;
        object = this.requireContext();
        n8 = R$color.module_01;
        int n10 = androidx.core.content.b.getColor((Context)object, n8);
        object2 = (gl.o)this.getMViewBinding();
        if (object2 != null && (object2 = ((gl.o)object2).b) != null && (object2 = ((f0)object2).c) != null) {
            ((View)object2).setBackgroundColor(n10);
        }
    }

    public void l0(int n8, BiddingNativeManager object) {
        Object object2 = "wrapperNativeManager";
        Intrinsics.h(object, (String)object2);
        if (object != null) {
            int n9;
            object2 = UGCFilterVideoItem.Companion;
            String string2 = this.n;
            Object object3 = this.Y0();
            object = ((UGCFilterVideoItem$a)object2).a((BiddingNativeManager)object, string2, (Map)object3);
            object2 = this.g;
            string2 = null;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n9 = object2.size();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n8 >= 0 && n8 <= n9) {
                object2 = this.g;
                if (object2 != null) {
                    ((BaseQuickAdapter)object2).n(n8, object);
                }
            } else {
                object2 = this.g;
                if (object2 != null) {
                    ((BaseQuickAdapter)object2).p(object);
                }
            }
            object = lg.a.a;
            object2 = this.g;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n9 = object2.size();
                object2 = n9;
            } else {
                n9 = 0;
                object2 = null;
            }
            object3 = new StringBuilder();
            String string3 = "onAdCallback: insert ad at position=";
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(n8);
            ((StringBuilder)object3).append(", total size=");
            ((StringBuilder)object3).append(object2);
            String string4 = ((StringBuilder)object3).toString();
            object2 = "UGCFilterFragment";
            ((a$a)object).c((String)object2, string4, false);
        }
    }

    public void lazyLoadData() {
        this.loadData();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("/home/ugc_filter", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        String string2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object object2 = "Education";
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "category")) == null) {
            object = object2;
        }
        this.n = object;
        int n8 = object.length();
        if (n8 == 0) {
            this.n = object2;
        }
        object = this.getArguments();
        object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "filter_json")) == null) {
            object = object2;
        }
        this.o = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString(string2 = "fromOptId")) != null) {
            object2 = object;
        }
        this.p = object2;
        object = lg.a.a;
        object2 = this.n;
        string2 = this.o;
        CharSequence charSequence = new StringBuilder();
        String string3 = "onCreate: category=";
        charSequence.append(string3);
        charSequence.append((String)object2);
        charSequence.append(", filterJson=");
        charSequence.append(string2);
        object2 = charSequence.toString();
        string2 = null;
        charSequence = "UGCFilterFragment";
        ((a$a)object).c((String)charSequence, (String)object2, false);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = hj.i.a.i();
            ((HashMap)object).put("page_from", object2);
            object2 = "from_opt_id";
            string2 = this.p;
            ((HashMap)object).put(object2, string2);
        }
    }

    public void onDestroyView() {
        int n8;
        this.l = n8 = 1;
        Object object = this.h;
        if (object != null && (object = ((UGCFilterViewModel)object).k()) != null) {
            ((androidx.lifecycle.b0)object).q(null);
        }
        if ((object = this.h) != null && (object = ((UGCFilterViewModel)object).o()) != null) {
            ((androidx.lifecycle.b0)object).q(null);
        }
        lg.a.a.c("UGCFilterFragment", "onDestroyView: clear data", false);
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        int n8 = this.e0();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "tabId=";
        stringBuilder.append(string2);
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        int n9 = 1;
        com.transsion.baseui.activity.k.h(null, this, bl, string3, n9, null);
        n8 = this.isResumed() ? 1 : 0;
        if (n8 != 0) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }

    public void onPause() {
        super.onPause();
        Object object = this.x;
        if (object != null) {
            ((b)object).e();
        }
        int n8 = this.e0();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tabId=");
        stringBuilder.append(n8);
        object = stringBuilder.toString();
        com.transsion.baseui.activity.k.l(null, this, (String)object, 1, null);
    }

    public void onResume() {
        int n8;
        super.onResume();
        Object object = this.B;
        int n9 = 1;
        if (object != null && (n8 = jg.c.i((View)object)) == n9 && (n8 = (int)(((m)(object = nh.m.a)).e() ? 1 : 0)) != 0 && (object = this.g) != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n8 = (int)(object.isEmpty() ? 1 : 0)) == n9) {
            object = this.B;
            if (object != null) {
                jg.c.g((View)object);
            }
            this.loadData();
        }
        n8 = this.e0();
        boolean bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tabId=");
        stringBuilder.append(n8);
        stringBuilder.append(" visible=");
        stringBuilder.append(bl);
        object = stringBuilder.toString();
        com.transsion.baseui.activity.k.p(null, this, (String)object, n9, null);
    }

    public void startLoading() {
        this.showLoadingView();
    }
}

