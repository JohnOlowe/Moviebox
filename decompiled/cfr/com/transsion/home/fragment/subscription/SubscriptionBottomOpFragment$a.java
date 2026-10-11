/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.subscription;

import android.os.Bundle;
import com.transsion.home.fragment.subscription.SubscriptionBottomOpFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SubscriptionBottomOpFragment$a {
    private SubscriptionBottomOpFragment$a() {
    }

    public /* synthetic */ SubscriptionBottomOpFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SubscriptionBottomOpFragment a(int n8, String string2) {
        Bundle bundle = new Bundle();
        bundle.putInt("tab_id", n8);
        bundle.putString("tab_code", string2);
        SubscriptionBottomOpFragment subscriptionBottomOpFragment = new SubscriptionBottomOpFragment();
        subscriptionBottomOpFragment.setArguments(bundle);
        return subscriptionBottomOpFragment;
    }
}

