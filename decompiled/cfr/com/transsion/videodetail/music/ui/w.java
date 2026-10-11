/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ RestrictTipsDialog a;
    public final /* synthetic */ MusicDetailFragment b;

    public /* synthetic */ w(RestrictTipsDialog restrictTipsDialog, MusicDetailFragment musicDetailFragment) {
        this.a = restrictTipsDialog;
        this.b = musicDetailFragment;
    }

    public final Object invoke(Object object) {
        RestrictTipsDialog restrictTipsDialog = this.a;
        MusicDetailFragment musicDetailFragment = this.b;
        boolean bl = (Boolean)object;
        return MusicDetailFragment.u0(restrictTipsDialog, musicDetailFragment, bl);
    }
}

