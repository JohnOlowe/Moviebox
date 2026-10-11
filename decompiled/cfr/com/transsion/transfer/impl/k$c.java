/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import androidx.lifecycle.b0;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.i;
import com.transsion.transfer.impl.k;
import java.util.List;
import jv.b;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

public final class k$c
implements i {
    final /* synthetic */ k a;

    k$c(k k8) {
        this.a = k8;
    }

    public void K(String string2, String string3, TaskState taskState, long l8, long l9) {
        Intrinsics.h(string2, "clientIp");
        Intrinsics.h(string3, "remoteFilePath");
        Intrinsics.h((Object)taskState, "state");
        b b9 = k.i(this.a);
        Long l10 = l8;
        Long l11 = l9;
        Triple triple = new Triple((Object)taskState, l10, l11);
        Triple triple2 = new Triple(string2, string3, triple);
        b9.n(triple2);
    }

    public void d(String string2) {
        Intrinsics.h(string2, "clientIp");
        k.d(this.a).n(string2);
    }

    public void h(String string2, String string3, long l8, long l9) {
        Intrinsics.h(string2, "clientIp");
        Intrinsics.h(string3, "remoteFilePath");
        b b9 = k.i(this.a);
        TaskState taskState = TaskState.TRANSFERRING;
        Long l10 = l8;
        Long l11 = l9;
        Triple triple = new Triple((Object)taskState, l10, l11);
        Triple triple2 = new Triple(string2, string3, triple);
        b9.n(triple2);
    }

    public void m(String string2) {
        Intrinsics.h(string2, "clientIp");
    }

    public void n(String string2, List list2) {
        Intrinsics.h(string2, "clientIp");
        Intrinsics.h(list2, "files");
        b b9 = k.h(this.a);
        Pair pair = new Pair(string2, list2);
        b9.n(pair);
    }

    public void p(String string2) {
        Intrinsics.h(string2, "clientIp");
        b0 b02 = k.e(this.a);
        Boolean bl = Boolean.FALSE;
        Pair pair = new Pair(string2, bl);
        b02.n(pair);
    }
}

