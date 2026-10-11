/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import androidx.lifecycle.b0;
import com.transsion.transfer.impl.k;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kv.b;

public final class k$a
implements Function4 {
    final /* synthetic */ k a;

    k$a(k k8) {
        this.a = k8;
    }

    public void a(String object, String object2, boolean bl, String string2) {
        Intrinsics.h(object, "clientIp");
        Intrinsics.h(object2, "transferId");
        Serializable serializable = new StringBuilder();
        serializable.append("invoke: clientIp:");
        serializable.append((String)object);
        serializable.append(", transferId:");
        serializable.append((String)object2);
        serializable.append(", isConnect:");
        serializable.append(bl);
        object2 = k.e(this.a);
        Boolean bl2 = bl;
        serializable = new Pair(object, bl2);
        ((b0)object2).n(serializable);
        if (!bl) {
            object = b.a;
            object2 = this.a.t();
            ((b)object).s(string2, (String)object2);
        }
    }
}

