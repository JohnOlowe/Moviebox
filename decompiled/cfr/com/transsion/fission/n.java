/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import com.transsion.bean.HomePopupEntity;
import com.transsion.fission.FissionProvider$finishPalmPayTask$1;

public final class n
implements Runnable {
    public final /* synthetic */ HomePopupEntity a;

    public /* synthetic */ n(HomePopupEntity homePopupEntity) {
        this.a = homePopupEntity;
    }

    public final void run() {
        FissionProvider$finishPalmPayTask$1.d(this.a);
    }
}

