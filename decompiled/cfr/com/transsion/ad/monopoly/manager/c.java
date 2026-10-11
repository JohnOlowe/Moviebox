/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import oi.b;
import oi.b$a;

public abstract class c
implements b {
    private AtomicBoolean a;

    public c() {
        AtomicBoolean atomicBoolean;
        this.a = atomicBoolean = new AtomicBoolean(false);
    }

    public final Object a(Continuation object) {
        Object object2 = this.a;
        boolean bl = ((AtomicBoolean)object2).get();
        if (bl) {
            return Unit.a;
        }
        object2 = this.a;
        boolean bl2 = true;
        ((AtomicBoolean)object2).set(bl2);
        object = this.b((Continuation)object);
        object2 = IntrinsicsKt.f();
        if (object == object2) {
            return object;
        }
        return Unit.a;
    }

    public abstract Object b(Continuation var1);

    public String getClassTag() {
        return b$a.a(this);
    }

    public String getLogTag() {
        return "ad_init";
    }

    public String getSceneId() {
        return "";
    }

    public void onLog(int n8, String string2, String string3, boolean bl) {
        b$a.b(this, n8, string2, string3, bl);
    }
}

