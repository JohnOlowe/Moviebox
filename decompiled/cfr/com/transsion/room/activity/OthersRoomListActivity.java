/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import bq.g;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.room.R$id;
import com.transsion.room.fragment.RoomMyListFragment;
import com.transsion.room.fragment.RoomMyListFragment$a;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import zp.j;

public final class OthersRoomListActivity
extends BaseNewActivity {
    public String i;

    public static /* synthetic */ void F0(OthersRoomListActivity othersRoomListActivity, View view) {
        OthersRoomListActivity.H0(othersRoomListActivity, view);
    }

    private static final void H0(OthersRoomListActivity othersRoomListActivity, View view) {
        othersRoomListActivity.finish();
    }

    public g G0() {
        g g9 = g.c(this.getLayoutInflater());
        Intrinsics.g(g9, "inflate(...)");
        return g9;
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
        TitleLayout titleLayout = ((g)this.getMViewBinding()).c;
        titleLayout.setBackVisible(true);
        j j8 = new j(this);
        titleLayout.setLeftOnclick(j8);
        Intrinsics.e(titleLayout);
        c.e(titleLayout);
    }

    protected void onCreate(Bundle object) {
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        if (object == null) {
            object = RoomMyListFragment.o;
            String string2 = this.i;
            object = ((RoomMyListFragment$a)object).a(false, string2);
            w w8 = this.getSupportFragmentManager().p();
            int n8 = R$id.fl_container;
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

