/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.videofloat.manager.VideoPipManagerImp;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ VideoPipManagerImp a;

    public /* synthetic */ z(VideoPipManagerImp videoPipManagerImp) {
        this.a = videoPipManagerImp;
    }

    public final Object invoke(Object object) {
        VideoPipManagerImp videoPipManagerImp = this.a;
        boolean bl = (Boolean)object;
        return VideoPipManagerImp.m(videoPipManagerImp, bl);
    }
}

