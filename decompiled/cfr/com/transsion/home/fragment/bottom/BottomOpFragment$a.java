/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.bottom;

import android.os.Bundle;
import com.transsion.home.fragment.bottom.BottomOpFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class BottomOpFragment$a {
    private BottomOpFragment$a() {
    }

    public /* synthetic */ BottomOpFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final BottomOpFragment a(int n8, String string2) {
        Bundle bundle = new Bundle();
        bundle.putInt("tab_id", n8);
        bundle.putString("tab_code", string2);
        BottomOpFragment bottomOpFragment = new BottomOpFragment();
        bottomOpFragment.setArguments(bundle);
        return bottomOpFragment;
    }
}

