/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ ShortTvEpisodeListDialog a;

    public /* synthetic */ k(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        this.a = shortTvEpisodeListDialog;
    }

    public final Object invoke(Object object) {
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.a;
        object = (ShortTvInfoEpisodeList)object;
        return ShortTvEpisodeListDialog.q0(shortTvEpisodeListDialog, (ShortTvInfoEpisodeList)object);
    }
}

