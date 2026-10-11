/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider;
import kotlin.jvm.functions.Function0;

public final class z
implements View.OnClickListener {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ z(Function0 function0) {
        this.a = function0;
    }

    public final void onClick(View view) {
        RoomUGCProvider.z(this.a, view);
    }
}

