package com.transsion.ad.monopoly.manager;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import oi.b;

/* compiled from: source */
public abstract class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private AtomicBoolean f51517a = new AtomicBoolean(false);

    public final Object a(Continuation continuation) {
        if (this.f51517a.get()) {
            return Unit.f74408a;
        }
        this.f51517a.set(true);
        Object b11 = b(continuation);
        if (b11 == IntrinsicsKt.f()) {
            return b11;
        }
        return Unit.f74408a;
    }

    public abstract Object b(Continuation continuation);

    public String getClassTag() {
        return b.a.a(this);
    }

    public String getLogTag() {
        return "ad_init";
    }

    public String getSceneId() {
        return "";
    }

    public void onLog(int i11, String str, String str2, boolean z10) {
        b.a.b(this, i11, str, str2, z10);
    }
}
