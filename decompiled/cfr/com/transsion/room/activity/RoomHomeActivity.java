/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import ak.x;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import bq.h;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.room.R$id;
import com.transsion.room.api.RoomHomeParentType;
import com.transsion.room.fragment.RoomHomeFragment;
import com.transsion.room.fragment.RoomHomeFragment$a;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import zp.k;

public final class RoomHomeActivity
extends BaseNewActivity {
    public String i;
    public String j;

    public static /* synthetic */ void F0(RoomHomeActivity roomHomeActivity, View view) {
        RoomHomeActivity.H0(roomHomeActivity, view);
    }

    private static final void H0(RoomHomeActivity roomHomeActivity, View view) {
        roomHomeActivity.finish();
    }

    public h G0() {
        h h9 = bq.h.c(this.getLayoutInflater());
        Intrinsics.g(h9, "inflate(...)");
        return h9;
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
        TitleLayout titleLayout = ((h)this.getMViewBinding()).c;
        titleLayout.setBackVisible(true);
        k k8 = new k(this);
        titleLayout.setLeftOnclick(k8);
        Intrinsics.e(titleLayout);
        c.e(titleLayout);
    }

    protected void onCreate(Bundle object) {
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        if (object == null) {
            object = RoomHomeFragment.r;
            Object object2 = RoomHomeParentType.SINGLE_PAGE;
            String string2 = this.i;
            String string3 = this.j;
            object = ((RoomHomeFragment$a)object).a((RoomHomeParentType)((Object)object2), string2, string3);
            object2 = this.getSupportFragmentManager().p();
            int n8 = R$id.fl_container;
            object = ((w)object2).s(n8, (Fragment)object);
            ((w)object).k();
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

