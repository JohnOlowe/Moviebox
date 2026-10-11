/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.CountDownTimer;
import android.view.View;
import bq.q;
import com.transsion.room.fragment.RoomHomeFragment;
import jg.c;

public final class RoomHomeFragment$e
extends CountDownTimer {
    final /* synthetic */ RoomHomeFragment a;

    RoomHomeFragment$e(RoomHomeFragment roomHomeFragment) {
        this.a = roomHomeFragment;
        super(5000L, 1000L);
    }

    public void onFinish() {
        Object object = (q)this.a.getMViewBinding();
        if (object != null && (object = ((q)object).b) != null) {
            c.g((View)object);
        }
    }

    public void onTick(long l8) {
    }
}

