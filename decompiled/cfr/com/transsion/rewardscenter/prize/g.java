/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.rewardscenter.prize.PrizeItemType;
import com.transsion.rewardscenter.prize.b;
import com.transsion.rewardscenter.prize.d;
import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenter.prize.e$a;
import com.transsion.rewardscenter.prize.e$b;
import com.transsion.rewardscenter.prize.e$c;
import com.transsion.rewardscenter.prize.f;
import com.transsion.rewardscenter.prize.g$a;
import com.transsion.rewardscenter.prize.k;
import com.transsion.rewardscenterapi.DrawChance;
import com.transsion.rewardscenterapi.DrawResult;
import com.transsion.rewardscenterapi.UserPrize;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wp.a;

public final class g
extends BaseProviderMultiAdapter {
    public static final g$a K;
    public static final int L = 0;
    public static final int M = 2;
    private List G;
    private DrawChance H;
    private boolean I;
    private Function0 J;

    static {
        g$a g$a;
        K = g$a = new g$a(null);
        L = 8;
    }

    public g(a object) {
        Intrinsics.h(object, "config");
        super(null, 1, null);
        Object object2 = CollectionsKt.l();
        this.G = object2;
        object2 = new b((a)object);
        this.F1((BaseItemProvider)object2);
        object2 = new k((a)object);
        this.F1((BaseItemProvider)object2);
        object2 = new f(this);
        object = new d((Function0)object2);
        this.F1((BaseItemProvider)object);
    }

    public static /* synthetic */ Unit Q1(g g9) {
        return g.R1(g9);
    }

    private static final Unit R1(g g9) {
        g9.Y1();
        return Unit.a;
    }

    private final void V1() {
        Object object;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object2 = this.H;
        if (object2 != null) {
            object = new e$a((DrawChance)object2);
            arrayList.add(object);
        }
        int n8 = this.I;
        int bl = 10;
        int n9 = 2;
        if (n8 == 0 && (n8 = (object2 = this.G).size()) > n9) {
            boolean bl2;
            object2 = CollectionsKt.K0(this.G, n9);
            int n10 = CollectionsKt.v(object2, bl);
            ArrayList<e$c> arrayList2 = new ArrayList<e$c>(n10);
            object2 = object2.iterator();
            while (bl2 = object2.hasNext()) {
                object = (DrawResult)object2.next();
                e$c e$c = new e$c((DrawResult)object);
                arrayList2.add(e$c);
            }
            arrayList.addAll(arrayList2);
        } else {
            boolean bl3;
            object2 = this.G;
            int n11 = CollectionsKt.v((Iterable)object2, bl);
            ArrayList<e$c> arrayList3 = new ArrayList<e$c>(n11);
            object2 = object2.iterator();
            while (bl3 = object2.hasNext()) {
                object = (DrawResult)object2.next();
                e$c e$c = new e$c((DrawResult)object);
                arrayList3.add(e$c);
            }
            arrayList.addAll(arrayList3);
        }
        object2 = this.G;
        n8 = object2.size();
        if (n8 > n9) {
            boolean bl4 = this.I;
            object2 = new e$b(bl4);
            arrayList.add(object2);
        }
        this.n1(arrayList);
    }

    private final void Y1() {
        Function0 function0;
        boolean bl;
        this.I = bl = this.I ^ true;
        this.V1();
        bl = this.I;
        if (!bl && (function0 = this.J) != null) {
            function0.invoke();
        }
    }

    protected int N1(List object, int n8) {
        block5: {
            int n9;
            block3: {
                block4: {
                    block2: {
                        String string2 = "data";
                        Intrinsics.h(object, string2);
                        object = (e)object.get(n8);
                        n8 = object instanceof e$a;
                        if (n8 == 0) break block2;
                        object = PrizeItemType.DRAW_CHANCE;
                        n9 = ((PrizeItemType)((Object)object)).getValue();
                        break block3;
                    }
                    n8 = object instanceof e$c;
                    if (n8 == 0) break block4;
                    object = PrizeItemType.ROW;
                    n9 = ((PrizeItemType)((Object)object)).getValue();
                    break block3;
                }
                n9 = object instanceof e$b;
                if (n9 == 0) break block5;
                object = PrizeItemType.FOOTER;
                n9 = ((PrizeItemType)((Object)object)).getValue();
            }
            return n9;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    public final Function0 S1() {
        return this.J;
    }

    public final void T1(String string2) {
        g g9 = this;
        String string3 = string2;
        Intrinsics.h(string2, "drawResultId");
        Object object = this.G;
        int n8 = CollectionsKt.v((Iterable)object, 10);
        ArrayList<Object> arrayList = new ArrayList<Object>(n8);
        object = object.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            Object object2 = object.next();
            Object object3 = object2;
            object3 = (DrawResult)object2;
            n8 = Intrinsics.c(object2 = ((DrawResult)object3).getDrawResultId(), string3) ? 1 : 0;
            if (n8 != 0) {
                int n9 = 507;
                String string4 = "CLAIM_STATUS_CLAIMED";
                object3 = DrawResult.copy$default((DrawResult)object3, null, null, string4, null, null, null, null, null, null, n9, null);
            }
            arrayList.add(object3);
        }
        g9.G = arrayList;
        this.V1();
    }

    public final void U1(String string2) {
        g g9 = this;
        String string3 = string2;
        Intrinsics.h(string2, "drawResultId");
        Object object = this.G;
        int n8 = CollectionsKt.v((Iterable)object, 10);
        ArrayList<Object> arrayList = new ArrayList<Object>(n8);
        object = object.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            Object object2 = object.next();
            Object object3 = object2;
            object3 = (DrawResult)object2;
            n8 = Intrinsics.c(object2 = ((DrawResult)object3).getDrawResultId(), string3) ? 1 : 0;
            if (n8 != 0) {
                int n9 = 507;
                String string4 = "CLAIM_STATUS_TOP_UP";
                object3 = DrawResult.copy$default((DrawResult)object3, null, null, string4, null, null, null, null, null, null, n9, null);
            }
            arrayList.add(object3);
        }
        g9.G = arrayList;
        this.V1();
    }

    public final void W1(UserPrize object) {
        DrawChance drawChance = object != null ? ((UserPrize)object).getDrawChance() : null;
        this.H = drawChance;
        if (object == null || (object = ((UserPrize)object).getPrizeItems()) == null) {
            object = CollectionsKt.l();
        }
        this.G = object;
        this.I = false;
        this.V1();
    }

    public final void X1(Function0 function0) {
        this.J = function0;
    }
}

