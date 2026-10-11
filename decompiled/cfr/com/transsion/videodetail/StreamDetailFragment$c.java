/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.app.Activity;
import androidx.activity.u;
import com.transsion.videodetail.StreamDetailFragment;

public final class StreamDetailFragment$c
extends u {
    final /* synthetic */ StreamDetailFragment a;

    StreamDetailFragment$c(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        boolean bl;
        boolean bl2;
        Object object = StreamDetailFragment.N0(this.a);
        if (object != null && (bl2 = ((Boolean)(object = (Boolean)object.invoke())).booleanValue()) == (bl = true)) {
            return;
        }
        object = StreamDetailFragment.Q0(this.a);
        if (object != null) {
            object = StreamDetailFragment.Q0(this.a);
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

