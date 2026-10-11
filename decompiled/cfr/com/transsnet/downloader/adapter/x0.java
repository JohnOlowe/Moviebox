/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ly.h;
import r6.i;

public final class x0
extends BaseProviderMultiAdapter
implements i {
    private final boolean G;

    public x0(List list2) {
        Object object = "dataList";
        Intrinsics.h(list2, (String)object);
        list2 = CollectionsKt.U0(list2);
        super(list2);
        float f9 = a0.a(120.0f);
        int n8 = y.e();
        float f10 = n8;
        double d9 = f9 /= f10;
        double d10 = 0.35;
        double d11 = d9 == d10 ? 0 : (d9 > d10 ? 1 : -1);
        if (d11 >= 0) {
            d11 = 1.0;
            f9 = Float.MIN_VALUE;
        } else {
            d11 = 0.0;
            f9 = 0.0f;
            list2 = null;
        }
        this.G = d11;
        if (d11 != false) {
            d11 = 1093664768;
            f9 = 11.0f;
        } else {
            d11 = 0x41400000;
            f9 = 12.0f;
        }
        object = new h(f9);
        this.F1((BaseItemProvider)object);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return 0;
    }
}

