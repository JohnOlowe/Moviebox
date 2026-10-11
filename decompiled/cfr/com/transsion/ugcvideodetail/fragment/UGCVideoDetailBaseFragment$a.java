/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.app.Activity;
import androidx.activity.u;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;

public final class UGCVideoDetailBaseFragment$a
extends u {
    final /* synthetic */ UGCVideoDetailBaseFragment a;

    UGCVideoDetailBaseFragment$a(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment) {
        this.a = uGCVideoDetailBaseFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        boolean bl;
        boolean bl2;
        Object object = this.a.r0();
        if (object != null && (bl2 = ((Boolean)(object = (Boolean)object.invoke())).booleanValue()) == (bl = true)) {
            return;
        }
        object = this.a.y0();
        if (object != null) {
            object = this.a.y0();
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

