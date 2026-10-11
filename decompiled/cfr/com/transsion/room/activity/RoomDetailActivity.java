/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import bq.b;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$id;
import com.transsion.room.fragment.RoomDetailFragmentNew;
import com.transsion.room.fragment.RoomDetailFragmentNew$a;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class RoomDetailActivity
extends BaseNewActivity {
    public RoomItem i;
    public String j;
    public boolean k;
    private RoomDetailFragmentNew l;

    private final void G0() {
        Object object = this.l;
        if (object == null) {
            object = this.getSupportFragmentManager();
            Intrinsics.g(object, "getSupportFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            Object object2 = RoomDetailFragmentNew.z;
            RoomItem roomItem = this.i;
            String string2 = this.j;
            boolean bl = this.k;
            object2 = ((RoomDetailFragmentNew$a)object2).a(roomItem, string2, bl);
            int n8 = R$id.container;
            ((w)object).s(n8, (Fragment)object2);
            this.l = object2;
            ((w)object).j();
        }
    }

    public b F0() {
        b b9 = b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public String getPageName() {
        return "room_detail";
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
        this.v0();
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void p0() {
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        this.z0();
        m m8 = m.a;
        boolean bl = m8.e();
        if (bl) {
            this.x0();
            this.G0();
        } else {
            this.B0();
        }
    }

    public void s0() {
        this.G0();
    }
}

