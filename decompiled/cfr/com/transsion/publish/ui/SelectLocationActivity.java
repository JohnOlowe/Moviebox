/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.publish.R$id;
import com.transsion.publish.ui.SelectLocationFragment;
import com.transsion.room.api.bean.LocationPlace;
import hp.e;
import kotlin.jvm.internal.Intrinsics;

public final class SelectLocationActivity
extends BaseNewActivity {
    public e F0() {
        e e9 = e.c(this.getLayoutInflater());
        Intrinsics.g(e9, "inflate(...)");
        return e9;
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
            boolean bl;
            object = this.getIntent();
            Object object2 = "location_data";
            boolean bl2 = ((Intent)object).hasExtra((String)object2);
            int n8 = 0;
            Object object3 = null;
            if (bl2 && (bl = (object = this.getIntent().getSerializableExtra((String)object2)) instanceof LocationPlace)) {
                object3 = object;
                object3 = (LocationPlace)object;
            }
            object = SelectLocationFragment.k.a((LocationPlace)object3);
            object2 = this.getSupportFragmentManager().p();
            n8 = R$id.fl_container;
            object = ((w)object2).s(n8, (Fragment)object);
            ((w)object).l();
        }
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

