/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ PopupManager a;

    public /* synthetic */ k(PopupManager popupManager) {
        this.a = popupManager;
    }

    public final Object invoke(Object object) {
        PopupManager popupManager = this.a;
        boolean bl = (Boolean)object;
        return PopupManager.g(popupManager, bl);
    }
}

