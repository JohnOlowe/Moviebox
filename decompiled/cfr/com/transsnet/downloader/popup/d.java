/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.content.Context;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class d
implements Function1 {
    public final /* synthetic */ PopupManager a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function2 d;

    public /* synthetic */ d(PopupManager popupManager, Context context, boolean bl, Function2 function2) {
        this.a = popupManager;
        this.b = context;
        this.c = bl;
        this.d = function2;
    }

    public final Object invoke(Object object) {
        PopupManager popupManager = this.a;
        Context context = this.b;
        boolean bl = this.c;
        Function2 function2 = this.d;
        boolean bl2 = (Boolean)object;
        return PopupManager.a(popupManager, context, bl, function2, bl2);
    }
}

