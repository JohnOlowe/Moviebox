/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway;

import android.content.Context;
import com.transsion.api.gateway.utils.SafeStringUtils;

public final class GateWaySdk$a
implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public GateWaySdk$a(Context context, String string2) {
        this.a = context;
        this.b = string2;
    }

    public void run() {
        SafeStringUtils safeStringUtils = SafeStringUtils.getInstance(this.a);
        String string2 = this.b;
        safeStringUtils.saveString("appid", string2);
    }
}

