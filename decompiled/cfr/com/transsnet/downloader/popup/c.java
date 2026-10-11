/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.content.Context;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.functions.Function3;

public final class c
implements Function3 {
    public final /* synthetic */ PopupManager a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;

    public /* synthetic */ c(PopupManager popupManager, Context context, String string2) {
        this.a = popupManager;
        this.b = context;
        this.c = string2;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        PopupManager popupManager = this.a;
        Context context = this.b;
        String string2 = this.c;
        int n8 = (Integer)object;
        Object object4 = object2;
        object4 = (String)object2;
        Object object5 = object3;
        object5 = (String)object3;
        return PopupManager.b(popupManager, context, string2, n8, (String)object4, (String)object5);
    }
}

