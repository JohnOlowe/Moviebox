/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.view.View;
import com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog;

public final class o
implements Runnable {
    public final /* synthetic */ ShortTvLanguageSelectDialog a;
    public final /* synthetic */ View b;

    public /* synthetic */ o(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        this.a = shortTvLanguageSelectDialog;
        this.b = view;
    }

    public final void run() {
        ShortTvLanguageSelectDialog shortTvLanguageSelectDialog = this.a;
        View view = this.b;
        ShortTvLanguageSelectDialog.p0(shortTvLanguageSelectDialog, view);
    }
}

