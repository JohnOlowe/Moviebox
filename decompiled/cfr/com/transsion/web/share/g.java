/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.content.Context;
import com.transsion.web.share.k;
import kotlin.jvm.functions.Function3;

public final class g
implements Function3 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ k b;

    public /* synthetic */ g(Context context, k k8) {
        this.a = context;
        this.b = k8;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        Context context = this.a;
        k k8 = this.b;
        object = (String)object;
        object2 = (String)object2;
        object3 = (String)object3;
        return k.d(context, k8, (String)object, (String)object2, (String)object3);
    }
}

