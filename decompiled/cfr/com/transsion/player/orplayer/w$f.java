/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import ao.e;
import com.aliyun.player.IPlayer$OnLoadingStatusListener;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.w;
import java.util.concurrent.atomic.AtomicBoolean;

public final class w$f
implements IPlayer$OnLoadingStatusListener {
    final /* synthetic */ w a;

    w$f(w w8) {
        this.a = w8;
    }

    public void onLoadingBegin() {
        boolean bl;
        Object object;
        Object object2 = w.A(this.a);
        boolean bl2 = ((AtomicBoolean)object2).get();
        if (bl2) {
            return;
        }
        w.x(this.a);
        object2 = this.a;
        boolean bl3 = true;
        w.D((w)object2, bl3);
        object2 = w.v(this.a);
        if (object2 != null) {
            object = w.u(this.a);
            object2.onLoadingBegin((e)object);
        }
        object2 = w.t(this.a);
        object = this.a;
        object2 = object2.iterator();
        while (bl = object2.hasNext()) {
            f f9 = (f)object2.next();
            e e9 = w.u((w)object);
            f9.onLoadingBegin(e9);
        }
    }

    public void onLoadingEnd() {
        boolean bl;
        Object object = w.A(this.a);
        boolean bl2 = ((AtomicBoolean)object).get();
        if (bl2) {
            return;
        }
        w.x(this.a);
        object = this.a;
        Object object2 = null;
        w.D((w)object, false);
        object = w.v(this.a);
        if (object != null) {
            object2 = w.u(this.a);
            object.onLoadingEnd((e)object2);
        }
        object = w.t(this.a);
        object2 = this.a;
        object = object.iterator();
        while (bl = object.hasNext()) {
            f f9 = (f)object.next();
            e e9 = w.u((w)object2);
            f9.onLoadingEnd(e9);
        }
    }

    public void onLoadingProgress(int n8, float f9) {
        w.x(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onLoadingProgress percent:");
        stringBuilder.append(n8);
        stringBuilder.append(",netSpeed:");
        stringBuilder.append(f9);
    }
}

