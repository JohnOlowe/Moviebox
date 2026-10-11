/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.content.Context;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.functions.Function3;

public final class f
implements Function3 {
    public final /* synthetic */ PopupManager a;
    public final /* synthetic */ Context b;

    public /* synthetic */ f(PopupManager popupManager, Context context) {
        this.a = popupManager;
        this.b = context;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        PopupManager popupManager = this.a;
        Context context = this.b;
        int n8 = (Integer)object;
        object2 = (String)object2;
        object3 = (String)object3;
        return PopupManager.e(popupManager, context, n8, (String)object2, (String)object3);
    }
}

