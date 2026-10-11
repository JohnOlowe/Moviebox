/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.activity.subscription;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.w;
import bq.e;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.room.R$id;
import com.transsion.room.sub.fragment.subscription.SubscriptionListFragment;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionListActivity
extends BaseActivity {
    public e e0() {
        e e9 = e.c(this.getLayoutInflater());
        Intrinsics.g(e9, "inflate(...)");
        return e9;
    }

    public void initView(Bundle object) {
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.container;
            SubscriptionListFragment subscriptionListFragment = new SubscriptionListFragment();
            object = ((w)object).s(n8, subscriptionListFragment);
            ((w)object).k();
        }
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }
}

