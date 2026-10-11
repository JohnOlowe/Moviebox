/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.app.Activity;
import androidx.activity.u;
import com.transsion.videodetail.music.ui.MusicDetailFragment;

public final class MusicDetailFragment$d
extends u {
    final /* synthetic */ MusicDetailFragment a;

    MusicDetailFragment$d(MusicDetailFragment musicDetailFragment) {
        this.a = musicDetailFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        boolean bl;
        boolean bl2;
        Object object = MusicDetailFragment.N0(this.a);
        if (object != null && (bl2 = ((Boolean)(object = (Boolean)object.invoke())).booleanValue()) == (bl = true)) {
            return;
        }
        object = MusicDetailFragment.T0(this.a);
        if (object != null) {
            object = MusicDetailFragment.T0(this.a);
            if (object != null) {
                object.onBackPressed();
            }
        } else {
            object = this.a.getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
        }
    }
}

