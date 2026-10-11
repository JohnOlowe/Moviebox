/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.aha.adapter.a$a;
import com.transsion.commercialization.aha.adapter.b;
import com.transsion.commercialization.aha.adapter.c;
import com.transsion.commercialization.aha.adapter.f;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseProviderMultiAdapter
implements i {
    private final sj.b G;

    public a(sj.b object, jk.a a9) {
        Intrinsics.h(a9, "gameDotHelper");
        super(null, 1, null);
        this.G = object;
        object = new b();
        this.F1((BaseItemProvider)object);
        object = new c();
        this.F1((BaseItemProvider)object);
        object = new f(a9);
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Object object = "holder";
        Intrinsics.h(baseViewHolder, (String)object);
        super.B0(baseViewHolder);
        sj.b b9 = this.G;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            Intrinsics.f(object, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n8 = baseViewHolder.getBindingAdapterPosition();
            int n9 = 8;
            boolean bl = true;
            sj.b.j(b9, (RecyclerView$m)object2, n8, bl, false, n9, null);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((AhaGameAllGames)object.get(n8)).getGameLayoutType();
        int[] nArray = a$a.a;
        int n9 = ((Enum)object).ordinal();
        n9 = nArray[n9];
        n8 = 1;
        if (n9 != n8) {
            n8 = 2;
            if (n9 != n8) {
                n8 = 3;
                if (n9 != n8) {
                    n8 = 4;
                    if (n9 == n8) {
                        object = GameLayoutType.PEOPLE_PLAYING;
                        return ((Enum)object).ordinal();
                    }
                    object = new NoWhenBranchMatchedException();
                    throw object;
                }
                object = GameLayoutType.ITEM_AD;
                return ((Enum)object).ordinal();
            }
            object = GameLayoutType.ITEM_TITLE;
            return ((Enum)object).ordinal();
        }
        object = GameLayoutType.ITEM_INFO;
        return ((Enum)object).ordinal();
    }
}

