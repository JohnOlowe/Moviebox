/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.permission;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.transfer.wifi.permission.PermissionsBean;
import com.transsion.transfer.wifi.permission.b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseProviderMultiAdapter {
    public c() {
        super(null, 1, null);
        b b9 = new b();
        this.F1(b9);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((PermissionsBean)list2.get(n8)).getItemType();
    }
}

