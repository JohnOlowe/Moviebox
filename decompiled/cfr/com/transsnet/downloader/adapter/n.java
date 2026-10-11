/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsnet.downloader.adapter.o;
import com.transsnet.downloader.adapter.p;
import com.transsnet.downloader.adapter.q;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import my.b;

public final class n
extends BaseProviderMultiAdapter {
    public n(boolean bl, List object) {
        Intrinsics.h(object, "data");
        super((List)object);
        object = new p();
        this.F1((BaseItemProvider)object);
        object = new o(bl);
        this.F1((BaseItemProvider)object);
        q q8 = new q();
        this.F1(q8);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((b)list2.get(n8)).getItemType();
    }
}

