/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.room.sub.adapter.subscription.a;
import com.transsion.room.sub.adapter.subscription.k$a;
import com.transsion.room.sub.adapter.subscription.k$b;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import sj.b;

public final class k
extends BaseProviderMultiAdapter
implements i {
    public static final k$a K;
    private static final String L = "SubscriptionFeedAdapter";
    public static final int M = 1;
    private final b G;
    private final boolean H;
    private ImageView I;
    private a J;

    static {
        k$a k$a;
        K = k$a = new k$a(null);
    }

    public k(List list2, b b9, boolean bl) {
        Intrinsics.h(list2, "data");
        super(list2);
        this.G = b9;
        this.H = bl;
    }

    public /* synthetic */ k(List list2, b b9, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(list2, b9, bl);
    }

    public void B0(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        b b9 = this.G;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(object, string2);
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n9 = 8;
            boolean bl = true;
            b.j(b9, (RecyclerView$m)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return 1;
    }

    public final void Q1(a object) {
        this.J = object;
        Object object2 = this.G;
        boolean bl = this.H;
        object = new k$b((b)object2, bl);
        object2 = this.J;
        ((k$b)object).O((a)object2);
        this.F1((BaseItemProvider)object);
    }

    public BaseViewHolder z0(ViewGroup viewGroup, int n8) {
        Intrinsics.h(viewGroup, "parent");
        return super.z0(viewGroup, n8);
    }
}

