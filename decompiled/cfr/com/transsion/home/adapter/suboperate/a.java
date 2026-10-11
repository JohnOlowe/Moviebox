/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.home.adapter.suboperate.SubTabAdapter;
import kotlin.jvm.functions.Function2;

public final class a
implements Function2 {
    public final /* synthetic */ SubTabAdapter a;

    public /* synthetic */ a(SubTabAdapter subTabAdapter) {
        this.a = subTabAdapter;
    }

    public final Object invoke(Object object, Object object2) {
        SubTabAdapter subTabAdapter = this.a;
        object = (String)object;
        object2 = (BaseItemProvider)object2;
        return SubTabAdapter.Q1(subTabAdapter, (String)object, (BaseItemProvider)object2);
    }
}

