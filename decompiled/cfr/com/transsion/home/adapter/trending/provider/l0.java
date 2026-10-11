/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.exposure.ExposureType;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter;
import com.transsion.home.adapter.suboperate.adapter.a;
import com.transsion.home.adapter.trending.provider.i0;
import com.transsion.home.adapter.trending.provider.j0;
import com.transsion.home.adapter.trending.provider.k0;
import com.transsion.home.adapter.trending.provider.l0$a;
import com.transsion.home.adapter.trending.provider.l0$b;
import com.transsion.home.adapter.trending.provider.l0$c;
import com.transsion.home.adapter.trending.provider.l0$d;
import com.transsion.home.adapter.trending.provider.l0$e;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import hj.i;
import ig.f;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import lg.a$a;
import p6.d;
import rl.h;
import rl.j;
import sj.b;

public final class l0
extends BaseItemProvider {
    public static final l0$a i;
    public static final int j;
    private final int e;
    private final boolean f;
    private b g;
    private final l0$e h;

    static {
        l0$a l0$a;
        i = l0$a = new l0$a(null);
        j = 8;
    }

    public l0(int n8, boolean bl) {
        l0$e l0$e;
        this.e = n8;
        this.f = bl;
        this.h = l0$e = new l0$e();
    }

    public static /* synthetic */ void A(Ref$ObjectRef ref$ObjectRef, l0 l02, OperateItem operateItem, j j8, boolean bl, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        l0.P(ref$ObjectRef, l02, operateItem, j8, bl, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ HashMap B(l0 l02, OperateItem operateItem) {
        return l02.I(operateItem);
    }

    public static final /* synthetic */ String C(l0 l02, OperateItem operateItem, j j8) {
        return l02.J(operateItem, j8);
    }

    public static final /* synthetic */ int D(l0 l02) {
        return l02.e;
    }

    private final String E(String string2, String string3) {
        if (string2 == null) {
            string2 = "";
        }
        Object object = TheRouter.c("/rank/all").K("category", string2);
        int n8 = this.e;
        string2 = ((Navigator)object).F("tabId", n8).K("defaultCategory", string2).K("rankingListId", string3).p();
        string3 = com.blankj.utilcode.util.c.e();
        Intrinsics.g(string3, "getAppPackageName(...)");
        object = new StringBuilder();
        ((StringBuilder)object).append("oneroom");
        ((StringBuilder)object).append("://");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append("?type=");
        ((StringBuilder)object).append(string2);
        return ((StringBuilder)object).toString();
    }

    private final String F(int n8, String charSequence, int n9) {
        if (charSequence == null) {
            charSequence = new StringBuilder();
            String string2 = "pos_";
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append(n9);
            charSequence = ((StringBuilder)charSequence).toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("rank_");
        stringBuilder.append(n8);
        stringBuilder.append("_");
        stringBuilder.append((String)charSequence);
        return stringBuilder.toString();
    }

    private static final void H(l0 l02, OperateItem operateItem, View view) {
        l02.M(operateItem);
    }

    private final HashMap I(OperateItem object) {
        Object object2 = ((OperateItem)object).getOpId();
        Pair[] pairArray = "";
        if (object2 == null) {
            object2 = pairArray;
        }
        String string2 = "opt_id";
        object2 = TuplesKt.a(string2, object2);
        if ((object = ((OperateItem)object).getType()) != null) {
            pairArray = object;
        }
        object = TuplesKt.a("opt_type", pairArray);
        pairArray = new Pair[]{object2, object};
        return MapsKt.j(pairArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final String J(OperateItem object, j object2) {
        Object object3;
        int n8;
        int n9;
        Object object4;
        block5: {
            block4: {
                object4 = ((OperateItem)object).getRankingListData();
                if (object4 == null || (object4 = ((RankingListData)object4).getItems()) == null) {
                    object4 = CollectionsKt.l();
                }
                object = (object = ((OperateItem)object).getRankingListData()) != null ? ((RankingListData)object).getRankingListId() : null;
                n9 = ((j)object2).a();
                n8 = object4.isEmpty();
                if (n8 != 0 || n9 < 0) break block4;
                object3 = object4;
                object3 = (Collection)object4;
                n8 = object3.size();
                if (n9 < n8) break block5;
            }
            n9 = 0;
            object2 = null;
        }
        if (n9 < 0) return "";
        object3 = object4;
        object3 = (Collection)object4;
        n8 = object3.size();
        if (n9 >= n8) return "";
        object2 = ((RankingListItem)object4.get(n9)).getCategoryId();
        return this.E((String)object2, (String)object);
    }

    private final j K(OperateItem object, BaseViewHolder object2) {
        int n8 = this.e;
        object = ((OperateItem)object).getOpId();
        int n9 = ((RecyclerView$b0)object2).getBindingAdapterPosition();
        if ((object2 = (j)this.h.get(object = this.F(n8, (String)object, n9))) == null) {
            object2 = new j();
            l0$e l0$e = this.h;
            l0$e.put(object, object2);
        }
        return object2;
    }

    private final void L(RecyclerView recyclerView, NewStyleRankContentAdapter object, OperateItem operateItem, j j8) {
        l0$b l0$b = new l0$b((NewStyleRankContentAdapter)object, this, operateItem, j8);
        b b9 = new b(0.6f, l0$b, false, 4, null);
        b9.n(1);
        object = ExposureType.NEST_HORIZONTAL;
        b9.o((ExposureType)((Object)object));
        recyclerView.addOnScrollListener(b9);
        this.g = b9;
    }

    private final void N(j object, OperateItem object2) {
        Object object3;
        int n8;
        int n9;
        Object object4;
        block7: {
            block6: {
                object4 = ((OperateItem)object2).getRankingListData();
                if (object4 == null || (object4 = ((RankingListData)object4).getItems()) == null) {
                    object4 = CollectionsKt.l();
                }
                object2 = (object2 = ((OperateItem)object2).getRankingListData()) != null ? ((RankingListData)object2).getRankingListId() : null;
                n9 = ((j)object).a();
                n8 = object4.isEmpty();
                if (n8 != 0 || n9 < 0) break block6;
                object3 = object4;
                object3 = (Collection)object4;
                n8 = object3.size();
                if (n9 < n8) break block7;
            }
            n9 = 0;
            object = null;
        }
        if (n9 >= 0) {
            object3 = object4;
            object3 = (Collection)object4;
            n8 = object3.size();
            if (n9 < n8) {
                object = ((RankingListItem)object4.get(n9)).getCategoryId();
                object4 = TheRouter.c("/rank/all").K("category", (String)object);
                int n10 = this.e;
                object4 = ((Navigator)object4).F("tabId", n10);
                object3 = "defaultCategory";
                object = ((Navigator)object4).K((String)object3, (String)object);
                object4 = "rankingListId";
                object = ((Navigator)object).K((String)object4, (String)object2);
                k.p((Navigator)object);
            }
        }
    }

    private final void O(RecyclerView recyclerView, OperateItem operateItem, j j8) {
        Object object;
        Object object2;
        k0 k02;
        int n8;
        l0 l02 = this;
        RecyclerView recyclerView2 = recyclerView;
        j j9 = j8;
        Object object3 = this.k();
        int n9 = 0;
        Object object4 = null;
        Object object5 = new LinearLayoutManager((Context)object3, 0, false);
        boolean bl = true;
        ((RecyclerView$m)object5).setItemPrefetchEnabled(bl);
        recyclerView.setLayoutManager((RecyclerView$m)object5);
        int n10 = recyclerView.getItemDecorationCount();
        if (n10 == 0) {
            n8 = 6;
            float f9 = 8.0f;
            k02 = null;
            object2 = object5;
            object5 = new f(f9, 0.0f, 0.0f, n8, null);
            recyclerView.addItemDecoration((RecyclerView$l)object5);
        }
        object2 = new Ref$ObjectRef();
        object5 = recyclerView.getAdapter();
        bl = object5 instanceof NewStyleRankContentAdapter;
        if (bl) {
            object5 = (NewStyleRankContentAdapter)object5;
        } else {
            n10 = 0;
            object5 = null;
        }
        ((Ref$ObjectRef)object2).element = object5;
        if (object5 == null) {
            n8 = l02.e;
            boolean bl2 = l02.f;
            int n11 = 1;
            k02 = null;
            object = object5;
            ((Ref$ObjectRef)object2).element = object5 = new NewStyleRankContentAdapter(0, operateItem, n8, false, bl2, n11, null);
            object5 = (RecyclerView$Adapter)object5;
            recyclerView2.setAdapter((RecyclerView$Adapter)object5);
        }
        object = object5 = ((Ref$ObjectRef)object2).element;
        object = (NewStyleRankContentAdapter)object5;
        object5 = k02;
        object3 = object2;
        object4 = this;
        k02 = new k0((Ref$ObjectRef)object2, this, operateItem, j8, false);
        ((BaseQuickAdapter)object).w1(k02);
        n10 = j8.a();
        object3 = operateItem.getRankingListData();
        if (object3 == null || (object3 = ((RankingListData)object3).getItems()) == null) {
            object3 = CollectionsKt.l();
        }
        object4 = object3;
        object4 = (Collection)object3;
        boolean bl3 = object4.isEmpty();
        if (!bl3 && n10 >= 0 && n10 < (n9 = object4.size())) {
            if ((object3 = ((RankingListItem)object3.get(n10)).getSubjects()) == null) {
                object3 = CollectionsKt.l();
            }
            object4 = (NewStyleRankContentAdapter)((Ref$ObjectRef)object2).element;
            object3 = (Collection)object3;
            ((BaseQuickAdapter)object4).n1((Collection)object3);
            j9.b(n10, recyclerView2);
        }
        recyclerView.clearOnScrollListeners();
        object5 = new l0$c(j9, recyclerView2);
        recyclerView2.addOnScrollListener((RecyclerView$r)object5);
        object5 = (NewStyleRankContentAdapter)((Ref$ObjectRef)object2).element;
        object3 = operateItem;
        l02.L(recyclerView2, (NewStyleRankContentAdapter)object5, operateItem, j9);
    }

    private static final void P(Ref$ObjectRef object, l0 object2, OperateItem object3, j object4, boolean bl, BaseQuickAdapter object5, View object6, int n8) {
        Object object7;
        Object object8 = "<unused var>";
        Intrinsics.h(object5, (String)object8);
        Intrinsics.h(object6, (String)object8);
        object5 = ((NewStyleRankContentAdapter)((Ref$ObjectRef)object).element).getData();
        if (object5 == null) {
            return;
        }
        int n9 = object5.size();
        if (n8 >= n9) {
            return;
        }
        if ((object5 = (Subject)CollectionsKt.l0((List)object5, n8)) == null) {
            return;
        }
        object6 = ((l0)object2).I((OperateItem)object3);
        object8 = ((BaseItemProvider)object2).g();
        Integer n10 = null;
        if (object8 != null && (object8 = ((BaseQuickAdapter)object8).getData()) != null) {
            int n11 = object8.indexOf(object3);
            object8 = n11;
        } else {
            boolean bl2 = false;
            object8 = null;
        }
        object8 = String.valueOf(object8);
        String string2 = "sequence";
        ((HashMap)object6).put(string2, object8);
        object8 = ((l0)object2).J((OperateItem)object3, (j)object4);
        Object object9 = (NewStyleRankContentAdapter)((Ref$ObjectRef)object).element;
        int n12 = ((BaseQuickAdapter)object9).getItemViewType(n8);
        int n13 = 100;
        String string3 = "";
        String string4 = "deepkLink";
        if (n12 == n13) {
            object6.put(string4, object8);
            object6.put("module_name", "more");
            object7 = hj.i.a;
            object5 = SubTabFragment.u;
            n12 = ((l0)object2).e;
            object5 = ((SubTabFragment$a)object5).a(n12);
            ((i)object7).p((String)object5, (Map)object6);
            ((l0)object2).N((j)object4, (OperateItem)object3);
        } else {
            object4 = ((Subject)object5).getSubjectId();
            if (object4 == null) {
                object4 = string3;
            }
            object9 = "subject_id";
            object6.put(object9, object4);
            object4 = String.valueOf(n8);
            object6.put(string2, object4);
            object4 = ((Subject)object5).getSubjectType();
            if (object4 == null || (object4 = ((Integer)object4).toString()) == null) {
                object4 = string3;
            }
            object6.put("subject_type", object4);
            object4 = String.valueOf(((Subject)object5).getHasResource());
            object6.put("has_resource", object4);
            object4 = hj.i.a;
            object9 = SubTabFragment.u;
            int n14 = ((l0)object2).e;
            object9 = ((SubTabFragment$a)object9).a(n14);
            ((i)object4).p((String)object9, (Map)object6);
            ((l0)object2).S((Subject)object5, n8, (OperateItem)object3, bl);
        }
        object4 = ((l0)object2).I((OperateItem)object3);
        object7 = ((BaseItemProvider)object2).g();
        if (object7 != null && (object7 = ((BaseQuickAdapter)object7).getData()) != null) {
            int n15 = object7.indexOf(object3);
            n10 = n15;
        }
        object3 = String.valueOf(n10);
        ((HashMap)object4).put(string2, object3);
        object = (NewStyleRankContentAdapter)((Ref$ObjectRef)object).element;
        int n16 = ((BaseQuickAdapter)object).getItemViewType(n8);
        if (n16 == n13) {
            object8 = object = ((HashMap)object6).get(string4);
            object8 = (String)object;
            if (object8 == null) {
                object8 = string3;
            }
        }
        ((HashMap)object4).put(string4, object8);
        object = hj.i.a;
        object3 = SubTabFragment.u;
        int n17 = ((l0)object2).e;
        object2 = ((SubTabFragment$a)object3).a(n17);
        ((i)object).p((String)object2, (Map)object4);
    }

    /*
     * Unable to fully structure code
     */
    private final void Q(RecyclerView var1_1, RecyclerView var2_2, OperateItem var3_3, j var4_4) {
        var5_5 = this;
        var6_6 = var3_3;
        var7_7 = var4_4;
        var9_9 = this.k();
        var10_10 = 0;
        var11_11 = null;
        var8_8 = new LinearLayoutManager((Context)var9_9, 0, false);
        var8_8.setItemPrefetchEnabled(true);
        var1_1.setLayoutManager((RecyclerView$m)var8_8);
        var8_8 = var1_1.getAdapter();
        var12_12 = var8_8 instanceof a;
        var13_13 = null;
        if (var12_12 != 0) {
            var8_8 = (a)var8_8;
        } else {
            var14_14 = 0;
            var8_8 = null;
        }
        if (var8_8 == null) {
            var12_12 = var5_5.e;
            var8_8 = new a(var12_12);
            var1_1.setAdapter((RecyclerView$Adapter)var8_8);
        }
        var15_15 = var8_8;
        var8_8 = var3_3.getRankingListData();
        if (var8_8 != null && (var8_8 = var8_8.getItems()) != null) lbl-1000:
        // 2 sources

        {
            while (true) {
                continue;
                break;
            }
        }
        var8_8 = CollectionsKt.l();
        ** while (true)
        var16_16 = var8_8;
        var14_14 = var4_4.a();
        var12_12 = (int)var8_8.isEmpty();
        if (var12_12 != 0 || var14_14 < 0) ** GOTO lbl-1000
        var9_9 = var8_8;
        var9_9 = (Collection)var8_8;
        var12_12 = var9_9.size();
        if (var14_14 < var12_12) {
            var10_10 = var14_14;
        } else lbl-1000:
        // 2 sources

        {
            var7_7.f(0);
        }
        var8_8 = this.g();
        if (var8_8 != null && (var8_8 = var8_8.getData()) != null) {
            var14_14 = var8_8.indexOf(var6_6);
            var8_8 = var14_14;
        } else {
            var14_14 = 0;
            var8_8 = null;
        }
        var17_17 = String.valueOf(var8_8);
        var8_8 = var3_3.getRankingListData();
        var18_18 = var8_8 != null ? (var8_8 = var8_8.getRankingListId()) : null;
        var8_8 = var16_16;
        var8_8 = ((Iterable)var16_16).iterator();
        while ((var12_12 = (int)var8_8.hasNext()) != 0) {
            var9_9 = (RankingListItem)var8_8.next();
            var13_13 = var9_9.getCategoryId();
            var19_19 = this.I(var6_6);
            var19_19.put("sequence", var17_17);
            var20_20 = "deepkLink";
            var13_13 = this.E((String)var13_13, (String)var18_18);
            var19_19.put(var20_20, var13_13);
            var9_9 = var9_9.getTitle();
            if (var9_9 == null) {
                var9_9 = "";
            }
            var19_19.put("module_name", var9_9);
            var12_12 = var5_5.e;
            var9_9 = String.valueOf(var12_12);
            var19_19.put("tabId", var9_9);
            var9_9 = hj.i.a;
            var13_13 = SubTabFragment.u;
            var21_21 = var5_5.e;
            var13_13 = var13_13.a(var21_21);
            var9_9.D((String)var13_13, (Map)var19_19);
        }
        var8_8 = var16_16;
        var8_8 = (Collection)var16_16;
        var15_15.n1((Collection)var8_8);
        var15_15.D1(var10_10);
        var8_8 = var20_20;
        var9_9 = var1_1;
        var11_11 = var16_16;
        var13_13 = this;
        var16_16 = var18_18;
        var6_6 = var3_3;
        var18_18 = var4_4;
        var19_19 = var2_2;
        var20_20 = new j0(var1_1, (List)var11_11, this, (String)var16_16, var3_3, var4_4, var2_2, var17_17);
        var15_15.w1((d)var20_20);
        var7_7.c(var1_1);
        var1_1.clearOnScrollListeners();
        var8_8 = new l0$d(var7_7, var1_1);
        var1_1.addOnScrollListener((RecyclerView$r)var8_8);
    }

    private static final void R(RecyclerView recyclerView, List list2, l0 l02, String string2, OperateItem operateItem, j j8, RecyclerView recyclerView2, String string3, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        int n9;
        Object object;
        int n10;
        Collection collection = list2;
        Object object2 = l02;
        Object object3 = operateItem;
        j j9 = j8;
        RecyclerView recyclerView3 = recyclerView2;
        String string4 = string3;
        int n11 = n8;
        Object object4 = "<unused var>";
        Intrinsics.h(baseQuickAdapter, (String)object4);
        Intrinsics.h(view, (String)object4);
        object4 = recyclerView.getAdapter();
        int n12 = object4 instanceof a;
        object4 = n12 != 0 ? (a)object4 : null;
        if (object4 == null) {
            return;
        }
        n12 = ((a)object4).C1();
        if (n11 >= 0) {
            Object object5 = collection;
            object5 = collection;
            int n13 = object5.size();
            if (n11 < n13) {
                object5 = (RankingListItem)collection.get(n11);
                String string5 = ((RankingListItem)object5).getCategoryId();
                Object object6 = string2;
                string5 = super.E(string5, string2);
                object6 = super.I((OperateItem)object3);
                String string6 = "sequence";
                ((HashMap)object6).put(string6, string4);
                String string7 = "deepkLink";
                ((HashMap)object6).put(string7, string5);
                object5 = ((RankingListItem)object5).getTitle();
                if (object5 == null) {
                    object5 = "";
                }
                ((HashMap)object6).put("module_name", object5);
                n13 = ((l0)object2).e;
                object5 = String.valueOf(n13);
                ((HashMap)object6).put("tabId", object5);
                object5 = hj.i.a;
                SubTabFragment$a subTabFragment$a = SubTabFragment.u;
                n10 = ((l0)object2).e;
                object = subTabFragment$a.a(n10);
                ((i)object5).p((String)object, (Map)object6);
                object3 = super.I((OperateItem)object3);
                ((HashMap)object3).put(string6, string4);
                ((HashMap)object3).put(string7, string5);
                n9 = ((l0)object2).e;
                object2 = subTabFragment$a.a(n9);
                ((i)object5).p((String)object2, (Map)object3);
            }
        }
        if (n11 == n12) {
            return;
        }
        j9.d(n12, recyclerView3);
        j9.f(n11);
        ((a)object4).D1(n11);
        if (n11 >= 0) {
            object2 = collection;
            object2 = collection;
            n9 = object2.size();
            if (n11 < n9) {
                boolean bl;
                if ((collection = ((RankingListItem)collection.get(n11)).getSubjects()) == null) {
                    collection = CollectionsKt.l();
                }
                if (bl = (object2 = recyclerView2.getAdapter()) instanceof NewStyleRankContentAdapter) {
                    object = object2;
                    object = (NewStyleRankContentAdapter)object2;
                } else {
                    n10 = 0;
                    object = null;
                }
                if (object != null) {
                    collection = collection;
                    ((BaseQuickAdapter)object).n1(collection);
                }
                j9.b(n11, recyclerView3);
            }
        }
    }

    private final void S(Subject subject, int n8, OperateItem operateItem, boolean bl) {
        rl.h.f(subject, "ranking_list_multi_tab");
    }

    public static /* synthetic */ void y(RecyclerView recyclerView, List list2, l0 l02, String string2, OperateItem operateItem, j j8, RecyclerView recyclerView2, String string3, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        l0.R(recyclerView, list2, l02, string2, operateItem, j8, recyclerView2, string3, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void z(l0 l02, OperateItem operateItem, View view) {
        l0.H(l02, operateItem, view);
    }

    public void G(BaseViewHolder object, OperateItem object2) {
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        int n9 = R$id.tvModuleTitle;
        Object object3 = (TextView)((BaseViewHolder)object).getView(n9);
        Object object4 = ((OperateItem)object2).getTitle();
        ((TextView)object3).setText((CharSequence)object4);
        int n10 = R$id.tvRankMore;
        object4 = (TextView)((BaseViewHolder)object).getView(n10);
        Object object5 = ((OperateItem)object2).getDeepLink();
        if (object5 != null && (n8 = object5.length()) != 0) {
            c.k((View)object4);
            object5 = new i0(this, (OperateItem)object2);
            ((View)object3).setOnClickListener((View.OnClickListener)object5);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        } else {
            c.h((View)object4);
        }
        n9 = R$id.rvTabList;
        object3 = (RecyclerView)((BaseViewHolder)object).getView(n9);
        n10 = R$id.rvContentList;
        object4 = (RecyclerView)((BaseViewHolder)object).getView(n10);
        object = this.K((OperateItem)object2, (BaseViewHolder)object);
        this.Q((RecyclerView)object3, (RecyclerView)object4, (OperateItem)object2, (j)object);
        this.O((RecyclerView)object4, (OperateItem)object2, (j)object);
        object = this.I((OperateItem)object2);
        object3 = this.g();
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            n9 = object3.indexOf(object2);
            object3 = n9;
        } else {
            n9 = 0;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        object4 = "sequence";
        ((HashMap)object).put(object4, object3);
        object2 = ((OperateItem)object2).getDeepLink();
        if (object2 == null) {
            object2 = "";
        }
        ((HashMap)object).put("deepkLink", object2);
        object2 = hj.i.a;
        object3 = SubTabFragment.u;
        n10 = this.e;
        object3 = ((SubTabFragment$a)object3).a(n10);
        ((i)object2).D((String)object3, (Map)object);
    }

    public final void M(OperateItem object) {
        Intrinsics.h(object, "item");
        Object object2 = ((OperateItem)object).getDeepLink();
        int n8 = 0;
        Object object3 = null;
        if (object2 != null) {
            int n9 = 1;
            k.h((String)object2, null, n9, null);
        }
        object2 = this.I((OperateItem)object);
        Object object4 = this.g();
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
            n8 = object4.indexOf(object);
            object3 = n8;
        }
        object3 = String.valueOf(object3);
        object4 = "sequence";
        ((HashMap)object2).put(object4, object3);
        object = ((OperateItem)object).getDeepLink();
        if (object == null) {
            object = "";
        }
        ((HashMap)object2).put("deepkLink", object);
        object3 = "module_name";
        object2.put(object3, "all");
        object = hj.i.a;
        object4 = SubTabFragment.u;
        int n10 = this.e;
        String string2 = ((SubTabFragment$a)object4).a(n10);
        ((i)object).p(string2, (Map)object2);
        ((HashMap)object2).remove(object3);
        n8 = this.e;
        object3 = ((SubTabFragment$a)object4).a(n8);
        ((i)object).p((String)object3, (Map)object2);
    }

    public int l() {
        return PostItemType.RANKING_LIST_MULTI_TAB.ordinal();
    }

    public int m() {
        return R$layout.home_item_new_style_ranking;
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        a$a.v(lg.a.a, "StateAwareRankListProvider", "onViewAttachedToWindow", false, 4, null);
    }

    public void u(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.u((BaseViewHolder)object);
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string3 = "StateAwareRankListProvider";
        String string4 = "onViewDetachedFromWindow";
        a$a.v(a$a, string3, string4, false, n8, null);
        object = this.g;
        if (object != null) {
            ((b)object).f();
        }
    }
}

