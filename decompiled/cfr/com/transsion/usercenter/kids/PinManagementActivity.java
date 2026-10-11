/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.kids.PinManagementActivity$a;
import com.transsion.usercenter.kids.PinManagementFragment;
import com.transsion.usercenter.kids.PinManagementFragment$a;
import fw.i;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import pw.h0;

public final class PinManagementActivity
extends BaseActivity {
    public static final PinManagementActivity$a a;

    static {
        PinManagementActivity$a pinManagementActivity$a;
        a = pinManagementActivity$a = new PinManagementActivity$a(null);
    }

    public static /* synthetic */ void e0(PinManagementActivity pinManagementActivity, View view) {
        PinManagementActivity.g0(pinManagementActivity, view);
    }

    private static final void g0(PinManagementActivity pinManagementActivity, View view) {
        pinManagementActivity.finish();
    }

    public i f0() {
        i i8 = i.c(this.getLayoutInflater());
        Intrinsics.g(i8, "inflate(...)");
        return i8;
    }

    public boolean isStatusDark() {
        return false;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        Object object2 = lg.a.a;
        int n8 = 4;
        Object object3 = "enter PIN management.";
        a$a.f((a$a)object2, "PinManagementActivity", (String)object3, false, n8, null);
        object2 = this.getIntent();
        Object object4 = "arg_kids_id";
        object2 = ((Intent)object2).getStringExtra((String)object4);
        if (object2 == null) {
            object2 = "";
        }
        object4 = ((i)this.getMViewBinding()).d;
        object3 = new h0(this);
        ((View)object4).setOnClickListener((View.OnClickListener)object3);
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n9 = R$id.flContainer;
            object3 = PinManagementFragment.b;
            object2 = ((PinManagementFragment$a)object3).a((String)object2);
            object = ((w)object).s(n9, (Fragment)object2);
            ((w)object).i();
        }
    }
}

