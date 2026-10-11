/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import bq.i;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.room.R$id;
import com.transsion.room.fragment.RoomListMainFragment;
import com.transsion.room.fragment.RoomListMainFragment$a;
import kotlin.jvm.internal.Intrinsics;

public final class RoomListActivity
extends BaseNewActivity {
    public boolean i;
    public int j;

    public i F0() {
        i i8 = bq.i.c(this.getLayoutInflater());
        Intrinsics.g(i8, "inflate(...)");
        return i8;
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
    }

    protected void onCreate(Bundle object) {
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        if (object == null) {
            object = RoomListMainFragment.f;
            boolean bl = this.i;
            int n8 = this.j;
            object = ((RoomListMainFragment$a)object).a(bl, n8);
            w w8 = this.getSupportFragmentManager().p();
            n8 = R$id.fl_container;
            object = w8.s(n8, (Fragment)object);
            ((w)object).l();
        }
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

