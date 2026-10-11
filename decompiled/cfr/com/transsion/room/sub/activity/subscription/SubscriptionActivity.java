/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.activity.subscription;

import ak.x;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.fragment.app.w;
import bq.j;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.room.R$id;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionActivity
extends BaseActivity {
    public j e0() {
        j j8 = j.c(this.getLayoutInflater());
        Intrinsics.g(j8, "inflate(...)");
        return j8;
    }

    public void initView(Bundle object) {
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.container;
            SubscriptionFragment subscriptionFragment = SubscriptionFragment.z.a();
            object = ((w)object).s(n8, subscriptionFragment);
            ((w)object).k();
        }
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
    }
}

