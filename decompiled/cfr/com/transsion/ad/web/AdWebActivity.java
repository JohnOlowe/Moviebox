/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.transsion.ad.R$id;
import com.transsion.ad.web.AdWebActivity$a;
import com.transsion.ad.web.AdWebFragment;
import ji.a;
import kotlin.jvm.internal.Intrinsics;
import ti.i;

public final class AdWebActivity
extends AppCompatActivity {
    public static final AdWebActivity$a a;

    static {
        AdWebActivity$a adWebActivity$a;
        a = adWebActivity$a = new AdWebActivity$a(null);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Object object = ji.a.c(this.getLayoutInflater());
        Intrinsics.g(object, "inflate(...)");
        object = ((a)object).b();
        this.setContentView((View)object);
        AdWebFragment adWebFragment = new AdWebFragment();
        object = new Bundle();
        Object object2 = this.getIntent();
        Object object3 = null;
        String string2 = "url";
        object2 = object2 != null ? ((Intent)object2).getStringExtra(string2) : null;
        ((BaseBundle)object).putString(string2, (String)object2);
        object2 = this.getIntent();
        String string3 = "web_activity_extra_log_tag_key";
        if (object2 != null) {
            object3 = ((Intent)object2).getStringExtra(string3);
        }
        ((BaseBundle)object).putString(string3, (String)object3);
        adWebFragment.setArguments((Bundle)object);
        object2 = i.a;
        object3 = this.getSupportFragmentManager();
        Intrinsics.g(object3, "getSupportFragmentManager(...)");
        int n8 = R$id.flContain;
        int n9 = 24;
        i.b((i)object2, (FragmentManager)object3, n8, adWebFragment, false, null, n9, null);
        oi.a a9 = oi.a.a;
        object = this.getIntent();
        if (object == null || (object = ((Intent)object).getStringExtra(string3)) == null) {
            object = "ad_";
        }
        oi.a.o(a9, (String)object, "AdWebActivity --> onCreate() --> \u5185\u7f6eWebView\u5904\u7406\u5e7f\u544a\u843d\u5730\u9875", 0, false, 12, null);
    }
}

