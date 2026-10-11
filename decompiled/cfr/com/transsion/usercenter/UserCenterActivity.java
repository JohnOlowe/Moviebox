/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.FollowActivity;
import com.transsion.usercenter.ProfileEditActivity;
import com.transsion.usercenter.u;
import com.transsion.usercenter.v;
import com.transsion.usercenter.w;
import fw.o;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class UserCenterActivity
extends BaseActivity {
    public static /* synthetic */ void e0(UserCenterActivity userCenterActivity, View view) {
        UserCenterActivity.j0(userCenterActivity, view);
    }

    public static /* synthetic */ void f0(UserCenterActivity userCenterActivity, View view) {
        UserCenterActivity.l0(userCenterActivity, view);
    }

    public static /* synthetic */ void g0(UserCenterActivity userCenterActivity, View view) {
        UserCenterActivity.k0(userCenterActivity, view);
    }

    private final void i0() {
        TextView textView = ((o)this.getMViewBinding()).b;
        View.OnClickListener onClickListener = new u(this);
        textView.setOnClickListener(onClickListener);
        textView = ((o)this.getMViewBinding()).d;
        onClickListener = new v(this);
        textView.setOnClickListener(onClickListener);
        textView = ((o)this.getMViewBinding()).c;
        onClickListener = new w(this);
        textView.setOnClickListener(onClickListener);
    }

    private static final void j0(UserCenterActivity userCenterActivity, View object) {
        object = new Intent(userCenterActivity, ProfileEditActivity.class);
        ((Context)userCenterActivity).startActivity((Intent)object);
    }

    private static final void k0(UserCenterActivity userCenterActivity, View object) {
        object = new Intent(userCenterActivity, FollowActivity.class);
        ((Intent)object).putExtra("follow_type_key", 1);
        ((Context)userCenterActivity).startActivity((Intent)object);
    }

    private static final void l0(UserCenterActivity userCenterActivity, View object) {
        object = new Intent(userCenterActivity, FollowActivity.class);
        ((Intent)object).putExtra("follow_type_key", 2);
        ((Context)userCenterActivity).startActivity((Intent)object);
    }

    public o h0() {
        o o8 = o.c(this.getLayoutInflater());
        Intrinsics.g(o8, "inflate(...)");
        return o8;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = ((o)this.getMViewBinding()).b();
        Intrinsics.g(object, "getRoot(...)");
        c.e((View)object);
        this.i0();
    }
}

