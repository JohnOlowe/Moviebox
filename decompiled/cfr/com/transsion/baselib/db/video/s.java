/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.u;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class s
implements Function1 {
    public final /* synthetic */ u a;
    public final /* synthetic */ String b;

    public /* synthetic */ s(u u8, String string2) {
        this.a = u8;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        u u8 = this.a;
        String string2 = this.b;
        object = (b)object;
        return u.g(u8, string2, (b)object);
    }
}

