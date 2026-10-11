/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import com.transsion.moviedetail.fragment.ForYouFragment;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ForYouFragment$a {
    private ForYouFragment$a() {
    }

    public /* synthetic */ ForYouFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ForYouFragment a(Subject subject, String string2, String string3, boolean bl, boolean bl2) {
        ForYouFragment forYouFragment = new ForYouFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("subject", subject);
        bundle.putString("ops", string2);
        bundle.putString("page_name", string3);
        bundle.putBoolean("isLocalVideo", bl);
        bundle.putBoolean("isOutsideVideo", bl2);
        forYouFragment.setArguments(bundle);
        return forYouFragment;
    }
}

