/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.adapter;

import androidx.recyclerview.widget.DiffUtil$e;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.usercenter.setting.adapter.d$a;
import com.transsion.usercenter.setting.adapter.d$b;
import com.transsion.usercenter.setting.adapter.e;
import com.transsion.usercenter.setting.adapter.g;
import com.transsion.usercenter.setting.adapter.h;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import vw.b;

public final class d
extends BaseProviderMultiAdapter {
    public static final d$b G;
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 3;

    static {
        d$b d$b;
        G = d$b = new d$b(null);
    }

    public d() {
        this(null, 1, null);
    }

    public d(List object) {
        Intrinsics.h(object, "data");
        super((List)object);
        object = new e();
        this.F1((BaseItemProvider)object);
        object = new h();
        this.F1((BaseItemProvider)object);
        object = new g();
        this.F1((BaseItemProvider)object);
        object = new d$a();
        this.R0((DiffUtil$e)object);
    }

    public /* synthetic */ d(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
        }
        this(list2);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((b)list2.get(n8)).k();
    }
}

