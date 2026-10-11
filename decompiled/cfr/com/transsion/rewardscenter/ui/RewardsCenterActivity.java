/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.ui.RewardsCenterActivity$a;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import vp.b;

public final class RewardsCenterActivity
extends BaseNewActivity {
    private String i;
    private String j;
    private final RewardsCenterActivity$a k;

    public RewardsCenterActivity() {
        RewardsCenterActivity$a rewardsCenterActivity$a;
        this.k = rewardsCenterActivity$a = new RewardsCenterActivity$a(this);
    }

    public b F0() {
        b b9 = b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public String i0() {
        return "";
    }

    public void n0() {
    }

    public void o0() {
        Object object;
        Object object2;
        boolean bl;
        boolean bl2;
        Object object3 = this.getIntent();
        String string2 = "source";
        object3 = ((Intent)object3).getStringExtra(string2);
        boolean bl3 = false;
        Object object4 = null;
        if (object3 == null) {
            object3 = this.getIntent().getData();
            if (object3 != null) {
                object3 = ((Uri)object3).getQueryParameter(string2);
            } else {
                bl2 = false;
                object3 = null;
            }
        }
        this.i = object3;
        object3 = this.getIntent();
        String string3 = "scene_id";
        if ((object3 = ((Intent)object3).getStringExtra(string3)) == null) {
            object3 = this.getIntent().getData();
            if (object3 != null) {
                object4 = ((Uri)object3).getQueryParameter("sceneId");
            }
        } else {
            object4 = object3;
        }
        this.j = object4;
        object3 = this.getIntent().getData();
        bl3 = false;
        object4 = null;
        if (object3 != null && (bl = Intrinsics.c(object2 = ((Uri)object3).getHost(), object = "member")) && (bl2 = Intrinsics.c(object3 = ((Uri)object3).getPath(), object2 = "/adtask"))) {
            bl3 = true;
        }
        object3 = this.getSupportFragmentManager();
        Intrinsics.g(object3, "getSupportFragmentManager(...)");
        object3 = ((FragmentManager)object3).p();
        Intrinsics.g(object3, "beginTransaction()");
        object2 = new RewardsCenterFragment();
        object = new Bundle();
        String string4 = this.i;
        ((BaseBundle)object).putString(string2, string4);
        string2 = this.j;
        ((BaseBundle)object).putString(string3, string2);
        ((BaseBundle)object).putBoolean("is_from_ad_task", bl3);
        ((Fragment)object2).setArguments((Bundle)object);
        int n8 = R$id.fl_content;
        ((w)object3).t(n8, (Fragment)object2, "RewardsCenter");
        ((w)object3).j();
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        a$a a$a = a.a;
        object = this.i;
        String string2 = this.j;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("RewardsCenterActivity --> onCreate() --> source: ");
        charSequence.append((String)object);
        charSequence.append(", sceneId: ");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        a$a.f(a$a, "RewardsCenter", (String)charSequence, false, 4, null);
    }

    protected void onNewIntent(Intent object) {
        Intrinsics.h(object, "intent");
        super.onNewIntent((Intent)object);
        this.setIntent((Intent)object);
        object = this.getSupportFragmentManager();
        String string2 = "RewardsCenter";
        object = ((FragmentManager)object).k0(string2);
        boolean bl = object instanceof RewardsCenterFragment;
        object = bl ? (RewardsCenterFragment)object : null;
        if (object != null) {
            ((RewardsCenterFragment)object).A1();
        }
    }

    public void p0() {
        OnBackPressedDispatcher onBackPressedDispatcher = this.getOnBackPressedDispatcher();
        RewardsCenterActivity$a rewardsCenterActivity$a = this.k;
        onBackPressedDispatcher.i(this, rewardsCenterActivity$a);
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

