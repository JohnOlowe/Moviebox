/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.usercenter.me.adapter.HistoryMineItemProvider;
import com.transsion.usercenter.me.adapter.b;
import com.transsion.usercenter.me.adapter.b0;
import com.transsion.usercenter.me.adapter.f0;
import com.transsion.usercenter.me.adapter.h0;
import com.transsion.usercenter.me.adapter.k;
import com.transsion.usercenter.me.adapter.n;
import com.transsion.usercenter.me.adapter.o$a;
import com.transsion.usercenter.me.adapter.r;
import com.transsion.usercenter.me.adapter.u;
import com.transsion.usercenter.me.adapter.x;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class o
extends BaseProviderMultiAdapter {
    public static final o$a I;
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    public static final int M = 4;
    public static final int N = 5;
    public static final int O = 6;
    public static final int P = 7;
    public static final int Q = 8;
    public static final int R = 9;
    public static final int S = 10;
    public static final int T = 11;
    private final Function1 G;
    private final Function1 H;

    static {
        o$a o$a;
        I = o$a = new o$a(null);
    }

    public o() {
        this(null, null, null, 7, null);
    }

    public o(List object, Function1 function1, Function1 function12) {
        Intrinsics.h(object, "data");
        super((List)object);
        this.G = function1;
        this.H = function12;
        object = new b0(this);
        this.F1((BaseItemProvider)object);
        object = new f0(this);
        this.F1((BaseItemProvider)object);
        object = new x(this);
        this.F1((BaseItemProvider)object);
        object = new u(this);
        this.F1((BaseItemProvider)object);
        object = new h0(this);
        this.F1((BaseItemProvider)object);
        object = new HistoryMineItemProvider(this);
        this.F1((BaseItemProvider)object);
        object = new k(this);
        this.F1((BaseItemProvider)object);
        object = new n(this);
        this.F1((BaseItemProvider)object);
        object = new b();
        this.F1((BaseItemProvider)object);
        object = new r();
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ o(List list2, Function1 function1, Function1 function12, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
        }
        if ((n9 = n8 & 2) != 0) {
            function1 = null;
        }
        if ((n8 &= 4) != 0) {
            function12 = null;
        }
        this(list2, function1, function12);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((MeItemInfo)list2.get(n8)).getType();
    }

    public final Function1 Q1() {
        return this.G;
    }

    public final Function1 R1() {
        return this.H;
    }
}

