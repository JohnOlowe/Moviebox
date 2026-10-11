/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c$d;
import com.transsnet.downloader.ugc.adapter.c$e;
import com.transsnet.downloader.ugc.adapter.c$f;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$b;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$c;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$d;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$e;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$f;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$3;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$special$$inlined$viewModels$default$3;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment$a;
import com.transsnet.downloader.ugc.fragment.l;
import com.transsnet.downloader.ugc.fragment.m;
import com.transsnet.downloader.ugc.fragment.n;
import com.transsnet.downloader.ugc.fragment.o;
import com.transsnet.downloader.ugc.fragment.p;
import com.transsnet.downloader.ugc.fragment.q;
import com.transsnet.downloader.ugc.fragment.r;
import com.transsnet.downloader.ugc.fragment.s;
import com.transsnet.downloader.ugc.util.e;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel;
import com.transsnet.downloader.ugc.widget.UGCForyouLoadMoreView;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import p6.d;
import pv.b;
import py.p0;
import q6.a;
import r6.f;

public final class UGCDownloadedAppFragment
extends BaseFragment {
    public static final UGCDownloadedAppFragment$a o;
    private final String a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final List e;
    private int f;
    private String g;
    private ORCommonNavigator h;
    private UGCDownloadedAppFragment$b i;
    private UGCDownloadStaggeredAdapter j;
    private boolean k;
    private boolean l;
    private boolean m;
    private UGCDownloadedListFragment n;

    static {
        UGCDownloadedAppFragment$a uGCDownloadedAppFragment$a;
        o = uGCDownloadedAppFragment$a = new UGCDownloadedAppFragment$a(null);
    }

    public UGCDownloadedAppFragment() {
        this.a = "UGCDownloadedAppFragment";
        ArrayList arrayList = Reflection.b(DownloadViewModel.class);
        Object object = new UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda = new UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$2(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), (Function0)object, lambda);
        this.b = arrayList;
        arrayList = new ArrayList(this);
        object = Reflection.b(UGCForYouViewModel.class);
        super((Function0)((Object)arrayList));
        UGCDownloadedAppFragment$special$$inlined$viewModels$default$3 uGCDownloadedAppFragment$special$$inlined$viewModels$default$3 = new UGCDownloadedAppFragment$special$$inlined$viewModels$default$3((Function0)((Object)arrayList), this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, uGCDownloadedAppFragment$special$$inlined$viewModels$default$3);
        this.c = arrayList;
        arrayList = Reflection.b(com.transsnet.downloader.ugc.viewmodel.b.class);
        object = new UGCDownloadedAppFragment$special$$inlined$activityViewModels$default$3(this);
        super(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), (Function0)object, lambda);
        this.d = arrayList;
        this.e = arrayList = new ArrayList();
    }

    private final void A0(UGCVideo uGCVideo, int n8) {
        int n9;
        Object object = uGCVideo.getUgcVideoId();
        if (object != null && (n9 = object.length()) != 0) {
            n9 = 1;
            pv.b.b(uGCVideo, null, n9, null);
            object = com.transsnet.downloader.ugc.util.e.a;
            String string2 = "ugc_downloaded_app";
            ((e)object).b(string2, uGCVideo, n8);
        }
    }

    private final void B0() {
        Object object = this.p0();
        Object object2 = this.q0();
        boolean n8 = ((com.transsnet.downloader.ugc.viewmodel.b)object2).d((String)object);
        boolean bl = true;
        if (n8) {
            a$a a$a = lg.a.a;
            String string2 = this.a;
            int n9 = this.q0().c((String)object).size();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("requestForYouIfNeeded: use cached data, cacheKey=");
            charSequence.append((String)object);
            charSequence.append(", size=");
            charSequence.append(n9);
            charSequence = charSequence.toString();
            a$a.f(a$a, string2, (String)charSequence, false, 4, null);
            object2 = this.q0().c((String)object);
            boolean bl3 = this.q0().e((String)object);
            this.F0(bl3, (List)object2, bl);
            this.k = bl;
            return;
        }
        boolean bl2 = this.k;
        if (!bl2 && (object = this.r0().h().f()) == null && (bl2 = ((nh.m)(object = nh.m.a)).e())) {
            this.k = bl;
            this.l = bl;
            object = this.r0();
            ((UGCForYouViewModel)object).g(bl);
        }
    }

    private final void C0() {
        Object object = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        Object object2 = "showAllOnly";
        a$a.f((a$a)object, string2, (String)object2, false, n8, null);
        this.m = false;
        object = (p0)this.getMViewBinding();
        if (object != null && (object = ((p0)object).c) != null) {
            jg.c.g((View)object);
        }
        if ((object = (p0)this.getMViewBinding()) != null && (object = ((p0)object).b) != null) {
            jg.c.k((View)object);
        }
        if ((object = (p0)this.getMViewBinding()) != null && (object = ((p0)object).e) != null) {
            jg.c.g((View)object);
        }
        if ((object = this.n) == null) {
            object = UGCDownloadedListFragment.m;
            string2 = "TAB_ALL";
            this.n = object = ((UGCDownloadedListFragment$a)object).a(string2);
            object = this.getChildFragmentManager().p();
            int n9 = R$id.fl_all_only;
            object2 = this.n;
            Intrinsics.e(object2);
            object = ((w)object).s(n9, (Fragment)object2);
            ((w)object).j();
        }
    }

    private final void D0() {
        this.m = false;
        Object object = (p0)this.getMViewBinding();
        if (object != null && (object = ((p0)object).c) != null) {
            jg.c.k((View)object);
        }
        if ((object = (p0)this.getMViewBinding()) != null && (object = ((p0)object).b) != null) {
            jg.c.g((View)object);
        }
        if ((object = (p0)this.getMViewBinding()) != null && (object = ((p0)object).e) != null) {
            jg.c.g((View)object);
        }
    }

    private final void E0() {
        boolean bl;
        Object object = lg.a.a;
        String string2 = this.a;
        boolean bl2 = this.m;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "showEmptyState, isShowingEmpty:";
        stringBuilder.append(string3);
        stringBuilder.append(bl2);
        String string4 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, string2, string4, false, n8, null);
        this.m = bl = true;
        object = (p0)this.getMViewBinding();
        if (object != null && (object = ((p0)object).c) != null) {
            jg.c.g((View)object);
        }
        if ((object = (p0)this.getMViewBinding()) != null && (object = ((p0)object).b) != null) {
            jg.c.g((View)object);
        }
        if ((object = (p0)this.getMViewBinding()) != null && (object = ((p0)object).e) != null) {
            jg.c.k((View)object);
        }
        this.m0();
        this.B0();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void F0(boolean var1_1, List var2_2, boolean var3_3) {
        block30: {
            block32: {
                block31: {
                    var4_4 = this;
                    var5_5 = var1_1;
                    var6_6 = var3_3;
                    this.l = false;
                    var7_7 = this.j;
                    if (var7_7 == null || (var7_7 = var7_7.getData()) == null || (var7_7 = CollectionsKt.U0((Collection)var7_7)) == null) {
                        var7_7 = new ArrayList();
                    }
                    if (var6_6) {
                        var8_8 = new q();
                        CollectionsKt.I(var7_7, (Function1)var8_8);
                    }
                    var8_8 = var7_7;
                    var8_8 = (Iterable)var7_7;
                    var9_9 = var8_8 instanceof Collection;
                    var10_10 = 1;
                    if (!var9_9) ** GOTO lbl-1000
                    var11_11 = var8_8;
                    var11_11 = (Collection)var8_8;
                    var12_12 = (int)var11_11.isEmpty();
                    if (var12_12 != 0) {
                        while (true) {
                            var12_12 = 0;
                            var11_11 = null;
                            break;
                        }
                    } else lbl-1000:
                    // 2 sources

                    {
                        var11_11 = var8_8.iterator();
                        do {
                            if ((var13_13 = var11_11.hasNext()) == 0) ** continue;
                        } while ((var15_15 = (var14_14 = (com.transsnet.downloader.ugc.adapter.c)var11_11.next()) instanceof c$e) == 0 && (var13_13 = var14_14 instanceof c$f) == 0);
                        var12_12 = var10_10;
                    }
                    var16_16 = lg.a.a;
                    var17_17 = var4_4.a;
                    if (var2_2 != null) {
                        var13_13 = var2_2.size();
                        var14_14 = var13_13;
                    } else {
                        var13_13 = 0;
                        var14_14 = null;
                    }
                    var18_18 /* !! */  = new StringBuilder();
                    var18_18 /* !! */ .append("updateForYouList: hasExistingForYou\uff1a");
                    var18_18 /* !! */ .append((boolean)var12_12);
                    var18_18 /* !! */ .append("\uff0c size:");
                    var18_18 /* !! */ .append(var14_14);
                    var18_18 /* !! */ .append(", isFromCache:");
                    var18_18 /* !! */ .append(var6_6);
                    var18_18 /* !! */  = var18_18 /* !! */ .toString();
                    var19_19 = 4;
                    var6_6 = false;
                    var20_20 = 0;
                    var14_14 = var16_16;
                    a$a.f(var16_16, (String)var17_17, (String)var18_18 /* !! */ , false, var19_19, null);
                    var21_21 = var2_2;
                    var21_21 = var2_2;
                    if (var21_21 == null || (var6_6 = var21_21.isEmpty())) break block30;
                    if (var12_12 != 0) break block31;
                    if (!var9_9) ** GOTO lbl-1000
                    var21_21 = var8_8;
                    var21_21 = (Collection)var8_8;
                    var6_6 = var21_21.isEmpty();
                    if (!var6_6) lbl-1000:
                    // 2 sources

                    {
                        var21_21 = var8_8.iterator();
                        while (var22_22 = var21_21.hasNext()) {
                            var8_8 = (com.transsnet.downloader.ugc.adapter.c)var21_21.next();
                            var22_22 = var8_8 instanceof c$d;
                            if (!var22_22) continue;
                            break;
                        }
                    } else {
                        var21_21 = c$d.a;
                        var7_7.add(0, var21_21);
                    }
                    var21_21 = c$f.a;
                    var7_7.add(var21_21);
                    var21_21 = var2_2;
                    var21_21 = ((Iterable)var2_2).iterator();
                    while (var22_22 = var21_21.hasNext()) {
                        var8_8 = (UGCVideo)var21_21.next();
                        var23_24 = new c$e((UGCVideo)var8_8);
                        var7_7.add(var23_24);
                    }
                    break block32;
                }
                if (!var9_9) ** GOTO lbl-1000
                var21_21 = var8_8;
                var21_21 = (Collection)var8_8;
                var6_6 = var21_21.isEmpty();
                if (!var6_6) lbl-1000:
                // 2 sources

                {
                    var21_21 = var8_8.iterator();
                    while (var9_9 = var21_21.hasNext()) {
                        var23_25 = (com.transsnet.downloader.ugc.adapter.c)var21_21.next();
                        var9_9 = var23_25 instanceof c$d;
                        if (!var9_9) continue;
                        break;
                    }
                } else {
                    var21_21 = c$d.a;
                    var7_7.add(0, var21_21);
                }
                var21_21 = new Object();
                var8_8 = var8_8.iterator();
                while (var9_9 = var8_8.hasNext()) {
                    var23_25 = var8_8.next();
                    var12_12 = var23_25 instanceof c$e;
                    if (var12_12 == 0) continue;
                    var21_21.add(var23_25);
                }
                var8_8 = new ArrayList();
                var21_21 = var21_21.iterator();
                while (var9_9 = var21_21.hasNext()) {
                    var23_25 = ((c$e)var21_21.next()).a().getUgcVideoId();
                    if (var23_25 == null) continue;
                    var8_8.add(var23_25);
                }
                var21_21 = CollectionsKt.W0(var8_8);
                var8_8 = var2_2;
                var8_8 = var2_2;
                var23_25 = new ArrayList();
                var8_8 = var8_8.iterator();
                while ((var12_12 = (int)var8_8.hasNext()) != 0) {
                    var14_14 = var11_11 = var8_8.next();
                    var14_14 = (UGCVideo)var11_11;
                    var17_17 = var14_14.getUgcVideoId();
                    if (var17_17 == null || (var15_15 = var17_17.length()) == 0) continue;
                    var17_17 = var21_21;
                    var17_17 = (Iterable)var21_21;
                    var13_13 = (int)CollectionsKt.b0((Iterable)var17_17, var14_14 = var14_14.getUgcVideoId());
                    if (var13_13 != 0) continue;
                    var23_25.add(var11_11);
                }
                var6_6 = var23_25.isEmpty();
                if (var6_6) {
                    var11_11 = lg.a.a;
                    var14_14 = var4_4.a;
                    var20_20 = 4;
                    var19_19 = 0;
                    var17_17 = "updateForYouList: \u6240\u6709\u89c6\u9891\u90fd\u5df2\u5b58\u5728\uff0c\u8df3\u8fc7\u6dfb\u52a0";
                    var18_18 /* !! */  = null;
                    a$a.z((a$a)var11_11, (String)var14_14, (String)var17_17, false, var20_20, null);
                } else {
                    var24_26 = lg.a.a;
                    var21_21 = var4_4.a;
                    var22_23 = var23_25.size();
                    var12_12 = var2_2.size();
                    var14_14 = new StringBuilder();
                    var17_17 = "updateForYouList: \u8fc7\u6ee4\u540e\u65b0\u589e ";
                    var14_14.append((String)var17_17);
                    var14_14.append(var22_23);
                    var14_14.append(" \u4e2a\u89c6\u9891\uff08\u539f\u59cb ");
                    var14_14.append(var12_12);
                    var8_8 = " \u4e2a\uff09";
                    var14_14.append((String)var8_8);
                    var25_27 = var14_14.toString();
                    var26_28 = 4;
                    a$a.f(var24_26, (String)var21_21, var25_27, false, var26_28, null);
                    var21_21 = var23_25.iterator();
                    while ((var22_23 = (int)var21_21.hasNext()) != 0) {
                        var8_8 = (UGCVideo)var21_21.next();
                        var23_25 = new c$e((UGCVideo)var8_8);
                        var7_7.add(var23_25);
                    }
                }
            }
            if ((var21_21 = var4_4.j) != null) {
                var7_7 = (Collection)var7_7;
                var21_21.n1((Collection)var7_7);
            }
            if (var5_5) {
                var27_29 = var4_4.j;
                if (var27_29 != null && (var27_29 = var27_29.h0()) != null) {
                    var27_29.s();
                }
            } else {
                var27_30 = var4_4.j;
                if (var27_30 != null && (var27_30 = var27_30.h0()) != null) {
                    var6_6 = false;
                    var21_21 = null;
                    r6.f.u((f)var27_30, false, var10_10, null);
                }
            }
            return;
        }
        var6_6 = false;
        var21_21 = null;
        var17_17 = var4_4.a;
        var7_7 = new StringBuilder();
        var7_7.append("foryou list is empty, hasExistingForYou:");
        var7_7.append((boolean)var12_12);
        var8_8 = ", hasMore:";
        var7_7.append((String)var8_8);
        var7_7.append(var5_5);
        var18_18 /* !! */  = var7_7.toString();
        var19_19 = 4;
        var20_20 = 0;
        var14_14 = var16_16;
        a$a.z(var16_16, (String)var17_17, (String)var18_18 /* !! */ , false, var19_19, null);
        if (var5_5) {
            var27_31 = var4_4.j;
            if (var27_31 != null && (var27_31 = var27_31.h0()) != null) {
                var27_31.v();
            }
        } else {
            var27_32 = var4_4.j;
            if (var27_32 != null && (var27_32 = var27_32.h0()) != null) {
                r6.f.u((f)var27_32, false, var10_10, null);
            }
        }
    }

    static /* synthetic */ void G0(UGCDownloadedAppFragment uGCDownloadedAppFragment, boolean bl, List list2, boolean bl2, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            bl2 = false;
        }
        uGCDownloadedAppFragment.F0(bl, list2, bl2);
    }

    private static final boolean H0(com.transsnet.downloader.ugc.adapter.c c9) {
        boolean bl;
        String string2 = "it";
        Intrinsics.h(c9, string2);
        boolean bl2 = c9 instanceof c$e;
        if (!bl2 && !(bl = c9 instanceof c$f)) {
            bl = false;
            c9 = null;
        } else {
            bl = true;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void I0(List var1_1) {
        block6: {
            var2_2 = lg.a.a;
            var3_3 = this.a;
            var4_4 = this.e;
            var5_5 = this.g;
            var6_6 /* !! */  = new StringBuilder();
            var6_6 /* !! */ .append("updateSubTabs: newTabs=");
            var6_6 /* !! */ .append(var1_1);
            var7_7 = ", current subTabList=";
            var6_6 /* !! */ .append(var7_7);
            var6_6 /* !! */ .append(var4_4);
            var6_6 /* !! */ .append(", subTabTitleArg=");
            var6_6 /* !! */ .append(var5_5);
            var5_5 = var6_6 /* !! */ .toString();
            var8_8 = 4;
            var6_6 /* !! */  = null;
            var4_4 = var2_2;
            a$a.f(var2_2, (String)var3_3, var5_5, false, var8_8, null);
            var4_4 = this.e;
            var9_9 = Intrinsics.c(var4_4, var1_1);
            if (var9_9 != 0) {
                var3_3 = this.a;
                var4_4 = var2_2;
                a$a.f(var2_2, (String)var3_3, "updateSubTabs: tabs unchanged, skip update", false, 4, null);
                return;
            }
            this.e.clear();
            var4_4 = this.e;
            var3_3 = var1_1;
            var3_3 = (Collection)var1_1;
            var4_4.addAll(var3_3);
            var4_4 = this.g;
            var3_3 = null;
            if (var4_4 == null || (var9_9 = var4_4.length()) == 0) ** GOTO lbl-1000
            var1_1 = var1_1.iterator();
            var9_9 = 0;
            var4_4 = null;
            while (var10_10 = var1_1.hasNext()) {
                var5_5 = (String)var1_1.next();
                var10_10 = Intrinsics.c(var5_5, var6_6 /* !! */  = this.g);
                if (!var10_10) {
                    ++var9_9;
                    continue;
                }
                break block6;
            }
            var9_9 = -1;
        }
        var1_1 = var9_9;
        var9_9 = var1_1.intValue();
        if (var9_9 < 0) {
            var11_11 = 0;
            var1_1 = null;
        }
        if (var1_1 != null) {
            var11_11 = var1_1.intValue();
        } else lbl-1000:
        // 2 sources

        {
            var11_11 = 0;
            var1_1 = null;
        }
        var9_9 = RangesKt.f(this.e.size() + -1, 0);
        this.f = var11_11 = RangesKt.m(var11_11, 0, var9_9);
        this.J0();
    }

    private final void J0() {
        Object object = lg.a.a;
        Object object2 = this.a;
        int n8 = this.f;
        List list2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updateViewPagerAndIndicator: selectTabIndex=");
        stringBuilder.append(n8);
        stringBuilder.append(", subTabList=");
        stringBuilder.append(list2);
        Object object3 = stringBuilder.toString();
        int n9 = 4;
        list2 = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n9, null);
        object = Utils.a();
        int n10 = R$string.ugc_all;
        object = ((Context)object).getString(n10);
        Intrinsics.g(object, "getString(...)");
        object2 = new UGCDownloadedAppFragment$f(this, (String)object);
        object = (p0)this.getMViewBinding();
        if (object != null && (object = ((p0)object).g) != null) {
            ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object2);
            n10 = this.f;
            object3 = this.e;
            n8 = object3.size() + -1;
            list2 = null;
            n10 = RangesKt.m(n10, 0, n8);
            n8 = this.f;
            if (n10 != n8) {
                this.f = n10;
            }
            object2 = new UGCDownloadedAppFragment$e(this);
            ((ViewPager2)object).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object2);
            n10 = this.f;
            ((ViewPager2)object).setCurrentItem(n10, false);
        }
        if ((object = (p0)this.getMViewBinding()) != null && (object = ((p0)object).d) != null) {
            object2 = new s(this);
            ((View)object).post((Runnable)object2);
        }
        this.x0();
    }

    private static final void K0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        Object object = (p0)uGCDownloadedAppFragment.getMViewBinding();
        if (object != null && (object = ((p0)object).d) != null) {
            int n8 = uGCDownloadedAppFragment.f;
            ((MagicIndicator)object).onPageSelected(n8);
        }
    }

    public static /* synthetic */ void a0(UGCDownloadedAppFragment uGCDownloadedAppFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCDownloadedAppFragment.v0(uGCDownloadedAppFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit b0(UGCDownloadedAppFragment uGCDownloadedAppFragment, UGCContentList uGCContentList) {
        return UGCDownloadedAppFragment.y0(uGCDownloadedAppFragment, uGCContentList);
    }

    public static /* synthetic */ Unit c0(UGCDownloadedAppFragment uGCDownloadedAppFragment, Map map2) {
        return UGCDownloadedAppFragment.z0(uGCDownloadedAppFragment, map2);
    }

    public static /* synthetic */ View d0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        return UGCDownloadedAppFragment.u0(uGCDownloadedAppFragment);
    }

    public static /* synthetic */ boolean e0(com.transsnet.downloader.ugc.adapter.c c9) {
        return UGCDownloadedAppFragment.H0(c9);
    }

    public static /* synthetic */ void f0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        UGCDownloadedAppFragment.K0(uGCDownloadedAppFragment);
    }

    public static /* synthetic */ void g0(UGCDownloadedAppFragment uGCDownloadedAppFragment, UGCDownloadStaggeredAdapter uGCDownloadStaggeredAdapter) {
        UGCDownloadedAppFragment.w0(uGCDownloadedAppFragment, uGCDownloadStaggeredAdapter);
    }

    private final View getEmptyView(boolean bl) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = Utils.a();
        int n8 = R$string.download_no_historical_tips;
        String string2 = ((Context)object).getString(n8);
        String string3 = "getString(...)";
        Intrinsics.g(string2, string3);
        object = stateView;
        stateView.showData(4, 6, false, "", string2);
        object = Utils.a();
        n8 = R$string.download_empty_find_free_source;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string3);
        stateView.setReTryTxt((String)object);
        object = new r(this);
        stateView.retry((Function0)object);
        return stateView;
    }

    public static /* synthetic */ Unit h0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        return UGCDownloadedAppFragment.o0(uGCDownloadedAppFragment);
    }

    public static final /* synthetic */ UGCDownloadStaggeredAdapter i0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        return uGCDownloadedAppFragment.j;
    }

    private final void initViewModel() {
        b0 b02 = this.n0().L();
        Function1 function1 = new o(this);
        UGCDownloadedAppFragment$d uGCDownloadedAppFragment$d = new UGCDownloadedAppFragment$d(function1);
        b02.j(this, uGCDownloadedAppFragment$d);
        b02 = this.r0().h();
        function1 = new p(this);
        uGCDownloadedAppFragment$d = new UGCDownloadedAppFragment$d(function1);
        b02.j(this, uGCDownloadedAppFragment$d);
    }

    public static final /* synthetic */ List j0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        return uGCDownloadedAppFragment.e;
    }

    public static final /* synthetic */ void k0(UGCDownloadedAppFragment uGCDownloadedAppFragment, int n8) {
        uGCDownloadedAppFragment.f = n8;
    }

    private final RecyclerView$l l0() {
        UGCDownloadedAppFragment$c uGCDownloadedAppFragment$c = new UGCDownloadedAppFragment$c(this);
        return uGCDownloadedAppFragment$c;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void m0() {
        var1_1 = this.j;
        if (var1_1 == null || (var1_1 = var1_1.getData()) == null || (var1_1 = CollectionsKt.U0((Collection)var1_1)) == null) {
            var1_1 = new Object();
        }
        var2_2 = var1_1;
        var2_2 = (Iterable)var1_1;
        var3_3 = var2_2 instanceof Collection;
        if (var3_3 == 0) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (Collection)var2_2;
        var3_3 = var4_4.isEmpty();
        if (var3_3 != 0) {
            while (true) {
                var5_5 = false;
                var2_2 = null;
                break;
            }
        } else lbl-1000:
        // 2 sources

        {
            var2_2 = var2_2.iterator();
            do {
                if ((var3_3 = var2_2.hasNext()) == 0) ** continue;
            } while ((var3_3 = (var4_4 = (com.transsnet.downloader.ugc.adapter.c)var2_2.next()) instanceof c$d) == 0);
            var5_5 = true;
        }
        var6_6 = lg.a.a;
        var7_7 = this.a;
        var3_3 = var1_1.size();
        var8_8 /* !! */  = new StringBuilder();
        var8_8 /* !! */ .append("ensureEmptyItemExists: hasEmptyItem=");
        var8_8 /* !! */ .append(var5_5);
        var8_8 /* !! */ .append(", currentListSize=");
        var8_8 /* !! */ .append(var3_3);
        var8_8 /* !! */  = var8_8 /* !! */ .toString();
        var9_9 = 4;
        a$a.f(var6_6, var7_7, (String)var8_8 /* !! */ , false, var9_9, null);
        if (!var5_5) {
            var2_2 = c$d.a;
            var1_1.add(0, var2_2);
            var2_2 = this.j;
            if (var2_2 != null) {
                var1_1 = (Collection)var1_1;
                var2_2.n1((Collection)var1_1);
            }
        }
    }

    private final DownloadViewModel n0() {
        return (DownloadViewModel)this.b.getValue();
    }

    private static final Unit o0(UGCDownloadedAppFragment object) {
        Navigator navigator = TheRouter.c("/main/tab").K("bottomTab", "HOME");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private final String p0() {
        return "UGCDownloadedAppFragment";
    }

    private final com.transsnet.downloader.ugc.viewmodel.b q0() {
        return (com.transsnet.downloader.ugc.viewmodel.b)this.d.getValue();
    }

    private final UGCForYouViewModel r0() {
        return (UGCForYouViewModel)this.c.getValue();
    }

    private final void t0() {
        Object object = new l(this);
        Object object2 = new UGCDownloadStaggeredAdapter((Function0)object);
        object = new m(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        object = ((BaseQuickAdapter)object2).h0();
        int n8 = 1;
        ((f)object).z(n8 != 0);
        ((BaseQuickAdapter)object2).h0().y(n8 != 0);
        object = ((BaseQuickAdapter)object2).h0();
        int n9 = 3;
        ((f)object).E(n9);
        object = ((BaseQuickAdapter)object2).h0();
        Object object3 = new UGCForyouLoadMoreView();
        ((f)object).C((a)object3);
        object = ((BaseQuickAdapter)object2).h0();
        object3 = new n(this, (UGCDownloadStaggeredAdapter)object2);
        ((f)object).D((p6.f)object3);
        this.j = object2;
        object2 = (p0)this.getMViewBinding();
        if (object2 != null && (object2 = ((p0)object2).e) != null) {
            n9 = 2;
            object = new StaggeredGridLayoutManager(n9, n8);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.j;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
            object = this.l0();
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        }
    }

    private static final View u0(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        return uGCDownloadedAppFragment.getEmptyView(false);
    }

    private static final void v0(UGCDownloadedAppFragment uGCDownloadedAppFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof com.transsnet.downloader.ugc.adapter.c;
        object = bl ? (com.transsnet.downloader.ugc.adapter.c)object : null;
        if (object == null) {
            return;
        }
        bl = object instanceof c$e;
        if (bl) {
            object = ((c$e)object).a();
            uGCDownloadedAppFragment.A0((UGCVideo)object, n8);
        }
    }

    private static final void w0(UGCDownloadedAppFragment object, UGCDownloadStaggeredAdapter object2) {
        boolean n8 = ((UGCDownloadedAppFragment)object).l;
        if (n8) {
            a$a a$a = lg.a.a;
            String string2 = ((UGCDownloadedAppFragment)object).a;
            a$a.f(a$a, string2, "foryou loadmore--- isLoadingForYou, skip", false, 4, null);
            return;
        }
        Object object3 = nh.m.a;
        boolean bl = ((nh.m)object3).e();
        Object var3_7 = null;
        int n9 = 1;
        if (bl) {
            int n10;
            int n11;
            a$a a$a = lg.a.a;
            String string3 = ((UGCDownloadedAppFragment)object).a;
            int n12 = 4;
            String string4 = "foryou loadmore---";
            a$a.f(a$a, string3, string4, false, n12, null);
            ((UGCDownloadedAppFragment)object).l = n9;
            object2 = super.q0();
            object3 = super.p0();
            object2 = ((com.transsnet.downloader.ugc.viewmodel.b)object2).b((String)object3);
            if (object2 != null && (n11 = object2.length()) > 0 && ((object3 = super.r0().i()) == null || (n10 = object3.length()) == 0)) {
                object3 = super.r0();
                ((UGCForYouViewModel)object3).k((String)object2);
            }
            object = super.r0();
            ((UGCForYouViewModel)object).g(false);
        } else {
            object = ((BaseQuickAdapter)object2).h0();
            object2 = null;
            r6.f.u((f)object, false, n9, null);
        }
    }

    private final void x0() {
        Object object = this.requireContext();
        Object object2 = new ORCommonNavigator((Context)object);
        boolean bl = true;
        ((ORCommonNavigator)object2).setFollowTouch(bl);
        Object object3 = lg.a.a;
        Object object4 = this.a;
        object = this.e;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("initNavigator: subTabList=");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n8, null);
        object3 = (p0)this.getMViewBinding();
        object3 = object3 != null ? ((p0)object3).g : null;
        object4 = this.e;
        this.i = object = new UGCDownloadedAppFragment$b((ViewPager2)object3, (List)object4);
        ((ORCommonNavigator)object2).setAdapter((ik.a)object);
        this.h = object2;
        object2 = (p0)this.getMViewBinding();
        if (object2 != null && (object2 = ((p0)object2).d) != null) {
            object = this.h;
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit y0(UGCDownloadedAppFragment uGCDownloadedAppFragment, UGCContentList object) {
        Object object2;
        boolean bl;
        Object object3;
        Object object4;
        boolean bl2 = uGCDownloadedAppFragment.m;
        if (!bl2) {
            return Unit.a;
        }
        if (object != null && (object4 = ((UGCContentList)object).getItems()) != null) {
            object4 = (Iterable)object4;
            object3 = new ArrayList();
            object4 = object4.iterator();
            while (bl = object4.hasNext()) {
                object2 = ((UGCContent)object4.next()).getVideo();
                if (object2 == null) continue;
                object3.add(object2);
            }
        } else {
            object3 = CollectionsKt.l();
        }
        ArrayList arrayList = object3;
        bl2 = object != null && (object4 = ((UGCContentList)object).getPager()) != null && (object4 = ((Pager)object4).getHasMore()) != null ? (Boolean)object4 : true;
        boolean bl3 = bl2;
        if (object != null && (object4 = ((UGCContentList)object).getPager()) != null) {
            object4 = ((Pager)object4).getNextPage();
        } else {
            bl2 = false;
            object4 = null;
        }
        object3 = uGCDownloadedAppFragment.p0();
        bl = uGCDownloadedAppFragment.k;
        if (bl && object != null) {
            object = uGCDownloadedAppFragment.q0();
            boolean bl4 = ((com.transsnet.downloader.ugc.viewmodel.b)object).d((String)object3);
            if (!bl4) {
                object = uGCDownloadedAppFragment.q0();
                ((com.transsnet.downloader.ugc.viewmodel.b)object).g((String)object3, arrayList, (String)object4, bl3);
            } else {
                object = uGCDownloadedAppFragment.q0();
                ((com.transsnet.downloader.ugc.viewmodel.b)object).f((String)object3, arrayList, (String)object4, bl3);
            }
        }
        object2 = uGCDownloadedAppFragment;
        UGCDownloadedAppFragment.G0(uGCDownloadedAppFragment, bl3, arrayList, false, 4, null);
        return Unit.a;
    }

    private static final Unit z0(UGCDownloadedAppFragment uGCDownloadedAppFragment, Map object) {
        boolean bl;
        if (object != null && !(bl = object.isEmpty())) {
            bl = (object = CollectionsKt.U0(object.keySet())).isEmpty();
            if (bl) {
                uGCDownloadedAppFragment.E0();
                return Unit.a;
            }
            Object object2 = Utils.a();
            int n8 = R$string.ugc_all;
            object2 = ((Context)object2).getString(n8);
            Intrinsics.g(object2, "getString(...)");
            object2 = CollectionsKt.q(object2);
            object = (Collection)object;
            object2.addAll(object);
            a$a a$a = lg.a.a;
            String string2 = uGCDownloadedAppFragment.a;
            int n9 = object2.size();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("initViewModel: fullTabs=");
            charSequence.append(object2);
            charSequence.append(", size=");
            charSequence.append(n9);
            charSequence = charSequence.toString();
            int n10 = 4;
            a$a.f(a$a, string2, (String)charSequence, false, n10, null);
            n9 = object2.size();
            n8 = 2;
            if (n9 <= n8) {
                uGCDownloadedAppFragment.C0();
            } else {
                uGCDownloadedAppFragment.D0();
                uGCDownloadedAppFragment.I0((List)object2);
            }
            return Unit.a;
        }
        uGCDownloadedAppFragment.E0();
        return Unit.a;
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.initData(view, bundle);
        this.initViewModel();
    }

    public void initListener() {
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.t0();
    }

    public void lazyLoadData() {
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            String string2 = "arg_sub_tab_title";
            this.g = object = ((BaseBundle)object).getString(string2);
        }
    }

    public p0 s0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = p0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

