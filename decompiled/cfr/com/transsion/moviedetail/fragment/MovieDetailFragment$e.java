/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.blankj.utilcode.util.Utils;
import sx.a;

public final class MovieDetailFragment$e
implements a {
    MovieDetailFragment$e() {
    }

    public boolean a(px.a a9) {
        return false;
    }

    public void b(px.a object) {
        CharSequence charSequence = "android.intent.action.VIEW";
        Intent intent = new Intent((String)charSequence);
        object = object != null ? ((px.a)object).r() : null;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("oneroom://com.community.oneroom?type=/movie/detail&id=");
        ((StringBuilder)charSequence).append((String)object);
        object = Uri.parse(((StringBuilder)charSequence).toString());
        intent.setData((Uri)object);
        intent.setFlags(0x10000000);
        ((Context)Utils.a()).startActivity(intent);
    }

    public void c(px.a a9) {
    }
}

