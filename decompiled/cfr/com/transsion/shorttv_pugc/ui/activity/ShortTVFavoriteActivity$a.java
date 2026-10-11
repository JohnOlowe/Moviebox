/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.activity;

import androidx.activity.u;
import com.transsion.shorttv_pugc.ui.activity.ShortTVFavoriteActivity;
import lg.a;
import lg.a$a;

public final class ShortTVFavoriteActivity$a
extends u {
    final /* synthetic */ ShortTVFavoriteActivity a;

    ShortTVFavoriteActivity$a(ShortTVFavoriteActivity shortTVFavoriteActivity) {
        this.a = shortTVFavoriteActivity;
        super(true);
    }

    public void handleOnBackPressed() {
        a$a.g(lg.a.a, "ShortTVFavoriteActivity --> onBackPress --> handleOnBackPressed() --> setResult(RESULT_OK)", false, 2, null);
        this.a.finish();
    }
}

