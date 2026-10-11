/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ ShortTvEpisodeListDialog a;

    public /* synthetic */ h(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        this.a = shortTvEpisodeListDialog;
    }

    public final Object invoke(Object object) {
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.a;
        object = (Subject)object;
        return ShortTvEpisodeListDialog.p0(shortTvEpisodeListDialog, (Subject)object);
    }
}

