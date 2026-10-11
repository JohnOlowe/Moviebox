/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import com.transsion.room.fragment.RoomBaseFragment$a;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ RoomBaseFragment$a a;
    public final /* synthetic */ int b;

    public /* synthetic */ e(RoomBaseFragment$a roomBaseFragment$a, int n8) {
        this.a = roomBaseFragment$a;
        this.b = n8;
    }

    public final void onClick(View view) {
        RoomBaseFragment$a roomBaseFragment$a = this.a;
        int n8 = this.b;
        RoomBaseFragment$a.i(roomBaseFragment$a, n8, view);
    }
}

