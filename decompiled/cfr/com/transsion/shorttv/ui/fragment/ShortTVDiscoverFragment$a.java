/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.os.Bundle;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ShortTVDiscoverFragment$a {
    private ShortTVDiscoverFragment$a() {
    }

    public /* synthetic */ ShortTVDiscoverFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ ShortTVDiscoverFragment b(ShortTVDiscoverFragment$a shortTVDiscoverFragment$a, boolean bl, Bundle bundle, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bundle = null;
        }
        return shortTVDiscoverFragment$a.a(bl, bundle);
    }

    public final ShortTVDiscoverFragment a(boolean bl, Bundle bundle) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = new ShortTVDiscoverFragment();
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putBoolean("arg_has_top_tabs", bl);
        shortTVDiscoverFragment.setArguments(bundle2);
        return shortTVDiscoverFragment;
    }
}

