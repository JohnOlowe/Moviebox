/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.kids.ManageProfilesActivity$a;
import com.transsion.usercenter.kids.ManageProfilesFragment;
import fw.g;
import kotlin.jvm.internal.Intrinsics;
import pw.s;

public final class ManageProfilesActivity
extends BaseActivity {
    public static final ManageProfilesActivity$a a;

    static {
        ManageProfilesActivity$a manageProfilesActivity$a;
        a = manageProfilesActivity$a = new ManageProfilesActivity$a(null);
    }

    public static /* synthetic */ void e0(ManageProfilesActivity manageProfilesActivity, View view) {
        ManageProfilesActivity.g0(manageProfilesActivity, view);
    }

    private static final void g0(ManageProfilesActivity manageProfilesActivity, View view) {
        manageProfilesActivity.finish();
    }

    public g f0() {
        g g9 = g.c(this.getLayoutInflater());
        Intrinsics.g(g9, "inflate(...)");
        return g9;
    }

    public boolean isStatusDark() {
        return false;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        ImageView imageView = ((g)this.getMViewBinding()).d;
        Object object2 = new s(this);
        imageView.setOnClickListener((View.OnClickListener)object2);
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.flContainer;
            object2 = ManageProfilesFragment.a.a();
            object = ((w)object).s(n8, (Fragment)object2);
            ((w)object).i();
        }
    }
}

