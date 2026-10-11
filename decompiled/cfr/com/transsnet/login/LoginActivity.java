/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import ak.x;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.login.R$id;
import com.transsnet.login.constant.LoginType;
import com.transsnet.login.email.LoginEmailFragment;
import com.transsnet.login.phone.LoginPhoneFragment;
import hj.b;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import zy.a;

public final class LoginActivity
extends BaseActivity {
    private String a;

    public final void e0(LoginType object) {
        Intrinsics.h(object, "type");
        Object object2 = LoginType.EMAIL;
        object = object == object2 ? new LoginEmailFragment() : new LoginPhoneFragment();
        object2 = new Bundle();
        String string2 = this.a;
        ((BaseBundle)object2).putString("source", string2);
        ((Fragment)object).setArguments((Bundle)object2);
        object2 = this.getSupportFragmentManager().p();
        int n8 = R$id.fl_content;
        ((w)object2).s(n8, (Fragment)object);
        ((w)object2).j();
    }

    public a f0() {
        a a9 = zy.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = LoginType.EMAIL;
        Object object2 = this.getIntent();
        String string2 = "source";
        object2 = ((Intent)object2).getStringExtra(string2);
        if (object2 != null) {
            Object object3 = this.getLogViewConfig();
            if (object3 != null && (object3 = ((b)object3).g()) != null) {
                string2 = (String)((HashMap)object3).put(string2, object2);
            }
        } else {
            object2 = null;
        }
        this.a = object2;
        this.e0((LoginType)((Object)object));
    }
}

