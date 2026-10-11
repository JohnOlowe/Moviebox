/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import com.transsion.ad.monopoly.manager.AdSceneAssetsManager$innerCopy$2;
import com.transsion.ad.monopoly.manager.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

public final class AdSceneAssetsManager
extends c {
    public static final AdSceneAssetsManager b;

    static {
        AdSceneAssetsManager adSceneAssetsManager;
        b = adSceneAssetsManager = new AdSceneAssetsManager();
    }

    private AdSceneAssetsManager() {
    }

    public Object b(Continuation object) {
        Object object2 = y0.b();
        AdSceneAssetsManager$innerCopy$2 adSceneAssetsManager$innerCopy$2 = new AdSceneAssetsManager$innerCopy$2(null);
        if ((object = i.g((CoroutineContext)object2, adSceneAssetsManager$innerCopy$2, (Continuation)object)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

