/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ ShortTvEpisodeListDialog a;

    public /* synthetic */ i(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        this.a = shortTvEpisodeListDialog;
    }

    public final Object invoke(Object object) {
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.a;
        object = (List)object;
        return ShortTvEpisodeListDialog.n0(shortTvEpisodeListDialog, (List)object);
    }
}

