/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.impl.PingPongHelper;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.TimerTask;

public final class PingPongHelper$task$1
extends TimerTask {
    final /* synthetic */ PingPongHelper this$0;

    PingPongHelper$task$1(PingPongHelper pingPongHelper) {
        this.this$0 = pingPongHelper;
    }

    public void run() {
        Object object = this.this$0;
        int n8 = PingPongHelper.c((PingPongHelper)object);
        Object object2 = this.this$0;
        int n9 = PingPongHelper.d((PingPongHelper)object2);
        int n10 = 1;
        if (n8 >= n9) {
            object = PingPongHelper.g(this.this$0);
            object2 = PingPongHelper.h(this.this$0);
            b0 b02 = PingPongHelper.i(this.this$0);
            object.a((String)object2, b02);
            object = this.this$0;
            PingPongHelper.l((PingPongHelper)object, n10 != 0);
        }
        if ((n8 = (int)(PingPongHelper.j((PingPongHelper)(object = this.this$0)) ? 1 : 0)) != 0) {
            return;
        }
        object = PingPongHelper.e(this.this$0);
        PingPongHelper.f(this.this$0).push(object);
        PingPongHelper.i(this.this$0).A((String)object);
        n8 = PingPongHelper.c(this.this$0);
        object2 = this.this$0;
        PingPongHelper.k((PingPongHelper)object2, n8 += n10);
        object = PingPongHelper.f(this.this$0);
        n8 = ((AbstractCollection)object).size();
        object2 = this.this$0;
        n9 = PingPongHelper.d((PingPongHelper)object2);
        if (n8 > n9) {
            object = PingPongHelper.f(this.this$0);
            n9 = 0;
            object2 = null;
            ((AbstractList)object).remove(0);
        }
    }
}

