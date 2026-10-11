/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.net.Uri;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ i(String string2, Function1 function1) {
        this.a = string2;
        this.b = function1;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        Function1 function1 = this.b;
        object = (Uri)object;
        return PopupManager.c(string2, function1, (Uri)object);
    }
}

