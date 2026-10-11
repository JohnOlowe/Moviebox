/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import androidx.activity.u;
import androidx.savedstate.e;
import aq.h;
import com.transsion.postdetail.ui.fragment.VideoFragment;

public final class VideoFragment$b
extends u {
    final /* synthetic */ VideoFragment a;

    VideoFragment$b(VideoFragment videoFragment) {
        this.a = videoFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        e e9 = this.a;
        boolean bl = VideoFragment.access$getNeedBackToRoom$p((VideoFragment)e9);
        if (bl) {
            h h9 = h.a;
            int n8 = 15;
            h.i(h9, null, null, null, false, n8, null);
        }
        if ((e9 = this.a.getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }
}

