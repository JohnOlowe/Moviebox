/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.content.Context;
import android.content.Intent;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter;
import kotlin.jvm.functions.Function2;

public final class d
implements Function2 {
    public final /* synthetic */ DirectConnectAdapter a;

    public /* synthetic */ d(DirectConnectAdapter directConnectAdapter) {
        this.a = directConnectAdapter;
    }

    public final Object invoke(Object object, Object object2) {
        DirectConnectAdapter directConnectAdapter = this.a;
        object = (Context)object;
        object2 = (Intent)object2;
        return DirectConnectAdapter.m(directConnectAdapter, (Context)object, (Intent)object2);
    }
}

