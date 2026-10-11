/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.adapter.suboperate.provider.i;
import com.transsnet.flow.event.sync.event.DownloadDialogShowEvent;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ i a;

    public /* synthetic */ g(i i8) {
        this.a = i8;
    }

    public final Object invoke(Object object) {
        i i8 = this.a;
        object = (DownloadDialogShowEvent)object;
        return i.B(i8, (DownloadDialogShowEvent)object);
    }
}

