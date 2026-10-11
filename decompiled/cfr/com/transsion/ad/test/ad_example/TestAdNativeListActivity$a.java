/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$b;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class TestAdNativeListActivity$a
extends BaseProviderMultiAdapter
implements i {
    public TestAdNativeListActivity$a() {
        super(null, 1, null);
        BaseItemProvider baseItemProvider = new TestAdNativeListActivity$c();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((TestAdNativeListActivity$b)object.get(n8)).a();
        int n9 = object != null ? 2 : 1;
        return n9;
    }
}

