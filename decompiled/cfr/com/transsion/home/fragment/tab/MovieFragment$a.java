/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.Bundle;
import com.transsion.home.fragment.tab.MovieFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class MovieFragment$a {
    private MovieFragment$a() {
    }

    public /* synthetic */ MovieFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ MovieFragment b(MovieFragment$a movieFragment$a, int n8, boolean bl, String string2, String string3, int n9, Object object) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            bl = false;
        }
        if ((n10 = n9 & 4) != 0) {
            string2 = null;
        }
        if ((n9 &= 8) != 0) {
            string3 = "";
        }
        return movieFragment$a.a(n8, bl, string2, string3);
    }

    public final MovieFragment a(int n8, boolean bl, String string2, String string3) {
        Bundle bundle = new Bundle();
        bundle.putInt("tab_id", n8);
        bundle.putString("tab_code", string3);
        bundle.putBoolean("hide_header_bg", bl);
        bundle.putString("filter_json", string2);
        MovieFragment movieFragment = new MovieFragment();
        movieFragment.setArguments(bundle);
        return movieFragment;
    }
}

