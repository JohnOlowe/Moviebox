/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import com.transsion.ad.db.scene.AdSceneLimit;
import com.transsion.ad.db.scene.g;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class c
implements Function1 {
    public final /* synthetic */ g a;
    public final /* synthetic */ AdSceneLimit b;

    public /* synthetic */ c(g g9, AdSceneLimit adSceneLimit) {
        this.a = g9;
        this.b = adSceneLimit;
    }

    public final Object invoke(Object object) {
        g g9 = this.a;
        AdSceneLimit adSceneLimit = this.b;
        object = (b)object;
        return g.h(g9, adSceneLimit, (b)object);
    }
}

