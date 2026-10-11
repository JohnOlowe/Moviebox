/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import bt.b;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.RankingData;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.bean.ShortTvItemType$a;
import com.transsion.shorttv_pugc.ui.adapter.c;
import com.transsion.shorttv_pugc.ui.adapter.d$a;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider;
import com.transsion.shorttv_pugc.ui.adapter.provider.f;
import com.transsion.shorttv_pugc.ui.adapter.provider.j;
import com.transsion.shorttv_pugc.ui.adapter.provider.m;
import com.transsion.shorttv_pugc.ui.adapter.provider.q;
import com.transsion.shorttv_pugc.ui.adapter.provider.r;
import com.transsion.shorttv_pugc.ui.adapter.provider.s;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseProviderMultiAdapter {
    private final Fragment G;
    private final String H;
    private final boolean I;
    private final boolean J;
    private final b K;
    private final boolean L;
    private final Lazy M;

    public d(Fragment object, String object2, boolean bl, boolean bl2, b b9, boolean bl3) {
        boolean bl4;
        Intrinsics.h(object, "fragment");
        Intrinsics.h(object2, "pageName");
        int n8 = 1;
        super(null, n8, null);
        this.G = object;
        this.H = object2;
        this.I = bl;
        this.J = bl2;
        this.K = b9;
        this.L = bl3;
        object = new c(this);
        this.M = object = LazyKt.b((Function0)object);
        object = this.R1().values();
        object2 = "<get-values>(...)";
        Intrinsics.g(object, (String)object2);
        object = object.iterator();
        while (bl4 = object.hasNext()) {
            object2 = object.next();
            String string2 = "next(...)";
            Intrinsics.g(object2, string2);
            object2 = (BaseItemProvider)object2;
            this.F1((BaseItemProvider)object2);
        }
    }

    public /* synthetic */ d(Fragment fragment, String string2, boolean bl, boolean bl2, b b9, boolean bl3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 0x20) != 0) {
            bl3 = false;
        }
        this(fragment, string2, bl, bl2, b9, bl3);
    }

    public static /* synthetic */ HashMap Q1(d d9) {
        return d.S1(d9);
    }

    private final HashMap R1() {
        return (HashMap)this.M.getValue();
    }

    private static final HashMap S1(d object) {
        Object object2 = ShortTvItemType.BANNER.getValue();
        Object object3 = ((d)object).G;
        Object object4 = ((d)object).H;
        boolean bl = ((d)object).I;
        boolean bl2 = ((d)object).L;
        Object object5 = new j((Fragment)object3, (String)object4, bl, bl2);
        object2 = TuplesKt.a(object2, object5);
        object5 = ShortTvItemType.FILTER.getValue();
        object3 = new q();
        object5 = TuplesKt.a(object5, object3);
        object3 = ShortTvItemType.APPOINTMENT_LIST.getValue();
        Object object6 = ((d)object).H;
        object4 = new f((String)object6);
        object3 = TuplesKt.a(object3, object4);
        object4 = ShortTvItemType.CUSTOM_DATA.getValue();
        Object object7 = ((d)object).H;
        boolean bl3 = ((d)object).I;
        object6 = new m((String)object7, bl3);
        object4 = TuplesKt.a(object4, object6);
        object6 = ShortTvItemType.TRENDING.getValue();
        Pair[] pairArray = ((d)object).H;
        boolean bl4 = ((d)object).J;
        object7 = new r((String)pairArray, bl4);
        object6 = TuplesKt.a(object6, object7);
        object7 = ShortTvItemType.TRENDING_TITLE.getValue();
        pairArray = new s();
        object7 = TuplesKt.a(object7, pairArray);
        pairArray = ShortTvItemType.FAVORITE.getValue();
        object = ((d)object).G;
        ShortTvFavoriteProvider shortTvFavoriteProvider = new ShortTvFavoriteProvider((Fragment)object);
        object = TuplesKt.a(pairArray, shortTvFavoriteProvider);
        pairArray = new Pair[]{object2, object5, object3, object4, object6, object7, object};
        return MapsKt.j(pairArray);
    }

    public void B0(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        b b9 = this.K;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(object, string2);
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n9 = 8;
            boolean bl = true;
            b.h(b9, (LinearLayoutManager)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List object, int n8) {
        int n9;
        int[] nArray;
        int n10;
        Intrinsics.h(object, "data");
        object = (OperateItem)object.get(n8);
        Object object2 = ShortTvItemType.Companion;
        String string2 = ((OperateItem)object).getType();
        if (string2 == null) {
            string2 = "";
        }
        object2 = ((ShortTvItemType$a)object2).a(string2);
        int n11 = -1;
        if (object2 == null) {
            n10 = n11;
        } else {
            nArray = d$a.a;
            int n12 = ((Enum)object2).ordinal();
            n10 = nArray[n12];
        }
        if (n10 != n11) {
            n11 = 1;
            if (n10 != n11) {
                n9 = ((Enum)object2).ordinal();
            } else {
                n10 = 0;
                nArray = null;
                object2 = new RankingData(null, n11 != 0, n11, null);
                ((OperateItem)object).setRankingData((RankingData)object2);
                object = ShortTvItemType.OP_SUBJECTS_MOVIE;
                n9 = ((Enum)object).ordinal();
            }
        } else {
            object = ShortTvItemType.TRENDING;
            n9 = ((Enum)object).ordinal();
        }
        return n9;
    }
}

