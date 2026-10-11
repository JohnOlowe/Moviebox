/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.favorite;

import android.os.Bundle;
import com.transsion.postdetail.ui.fragment.favorite.UgcFavoriteFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lg.a;
import lg.a$a;

public final class UgcFavoriteFragment$a {
    private UgcFavoriteFragment$a() {
    }

    public /* synthetic */ UgcFavoriteFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UgcFavoriteFragment a() {
        Bundle bundle = new Bundle();
        a$a.f(a.a, "UgcFavoriteListFragment", "favorite newInstance", false, 4, null);
        UgcFavoriteFragment ugcFavoriteFragment = new UgcFavoriteFragment();
        ugcFavoriteFragment.setArguments(bundle);
        return ugcFavoriteFragment;
    }
}

