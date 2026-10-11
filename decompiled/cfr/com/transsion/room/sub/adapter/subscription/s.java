/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.room.sub.adapter.subscription.b;
import com.transsion.room.sub.adapter.subscription.s$a;
import com.transsion.room.sub.adapter.subscription.s$b;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class s
extends BaseProviderMultiAdapter
implements i {
    public static final s$a J;
    private static final String K = "FollowingsFeedAdapter";
    public static final int L = 1;
    private final sj.b G;
    private final boolean H;
    private b I;

    static {
        s$a s$a;
        J = s$a = new s$a(null);
    }

    public s(List list2, sj.b b9, boolean bl) {
        Intrinsics.h(list2, "data");
        super(list2);
        this.G = b9;
        this.H = bl;
    }

    public /* synthetic */ s(List list2, sj.b b9, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(list2, b9, bl);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return 1;
    }

    public final void Q1(b object) {
        this.I = object;
        Object object2 = this.G;
        boolean bl = this.H;
        object = new s$b((sj.b)object2, bl);
        object2 = this.I;
        ((s$b)object).D((b)object2);
        this.F1((BaseItemProvider)object);
    }
}

