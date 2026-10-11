/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.content.Context;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.functions.Function2;

public final class PopupManager$b
implements PermissionUtils$b {
    final /* synthetic */ PopupManager a;
    final /* synthetic */ Context b;
    final /* synthetic */ boolean c;
    final /* synthetic */ Function2 d;

    PopupManager$b(PopupManager popupManager, Context context, boolean bl, Function2 function2) {
        this.a = popupManager;
        this.b = context;
        this.c = bl;
        this.d = function2;
    }

    public void onDenied() {
        PopupManager popupManager = this.a;
        Context context = this.b;
        boolean bl = this.c;
        Function2 function2 = this.d;
        PopupManager.k(popupManager, context, bl, function2);
    }

    public void onGranted() {
        PopupManager popupManager = this.a;
        Context context = this.b;
        boolean bl = this.c;
        Function2 function2 = this.d;
        PopupManager.k(popupManager, context, bl, function2);
    }
}

