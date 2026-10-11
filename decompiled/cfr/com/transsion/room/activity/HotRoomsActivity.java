/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import bq.c;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.room.R$id;
import com.transsion.room.fragment.RoomFragment;
import kotlin.jvm.internal.Intrinsics;

public final class HotRoomsActivity
extends BaseActivity {
    private final void initView() {
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        ((w)object).x(true);
        int n8 = R$id.container;
        RoomFragment roomFragment = new RoomFragment();
        ((w)object).s(n8, roomFragment);
        ((w)object).i();
    }

    public c e0() {
        c c9 = c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.initView();
    }
}

