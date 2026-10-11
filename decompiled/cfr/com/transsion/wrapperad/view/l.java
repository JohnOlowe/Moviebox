/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.transsion.wrapperad.view.NativeSlideshowView;
import kotlin.jvm.functions.Function0;

public final class l
implements Runnable {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ l(Function0 function0) {
        this.a = function0;
    }

    public final void run() {
        NativeSlideshowView.b(this.a);
    }
}

