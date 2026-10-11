/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity.favorite;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.ui.fragment.favorite.UgcFavoriteFragment;
import kotlin.jvm.internal.Intrinsics;
import so.a;

public final class FavoriteActivity
extends BaseActivity {
    private final String a;

    public FavoriteActivity() {
        this.a = "UgcFavoriteActivity";
    }

    public a e0() {
        a a9 = so.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public void initView(Bundle object) {
        if (object == null) {
            object = this.getSupportFragmentManager().p();
            int n8 = R$id.container;
            UgcFavoriteFragment ugcFavoriteFragment = UgcFavoriteFragment.n.a();
            object = ((w)object).s(n8, ugcFavoriteFragment);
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

