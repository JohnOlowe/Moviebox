/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import android.content.Context;
import com.transsion.sunflower.FSNManager;
import com.transsion.sunflower.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class FSNManager$notificationHelper$2
extends Lambda
implements Function0 {
    final /* synthetic */ FSNManager this$0;

    FSNManager$notificationHelper$2(FSNManager fSNManager) {
        this.this$0 = fSNManager;
        super(0);
    }

    public final c invoke() {
        Context context = FSNManager.b(this.this$0);
        c c9 = new c(context, "dauupupup", "dauupupup_name");
        return c9;
    }
}

