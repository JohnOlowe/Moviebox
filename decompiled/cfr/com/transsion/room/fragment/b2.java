/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.room.adapter.a;
import com.transsion.room.fragment.RoomsFragment;
import p6.d;

public final class b2
implements d {
    public final /* synthetic */ a a;
    public final /* synthetic */ RoomsFragment b;

    public /* synthetic */ b2(a a9, RoomsFragment roomsFragment) {
        this.a = a9;
        this.b = roomsFragment;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        a a9 = this.a;
        RoomsFragment roomsFragment = this.b;
        RoomsFragment.O0(a9, roomsFragment, baseQuickAdapter, view, n8);
    }
}

