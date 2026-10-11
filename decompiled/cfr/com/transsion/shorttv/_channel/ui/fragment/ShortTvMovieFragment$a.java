/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

import android.os.Bundle;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ShortTvMovieFragment$a {
    private ShortTvMovieFragment$a() {
    }

    public /* synthetic */ ShortTvMovieFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ShortTvMovieFragment a(boolean bl, String string2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("hide_header_bg", bl);
        bundle.putString("filter_json", string2);
        ShortTvMovieFragment shortTvMovieFragment = new ShortTvMovieFragment();
        shortTvMovieFragment.setArguments(bundle);
        return shortTvMovieFragment;
    }
}

