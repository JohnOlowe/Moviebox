/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.os.Bundle;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterFragment$a {
    private UGCFilterFragment$a() {
    }

    public /* synthetic */ UGCFilterFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCFilterFragment a(int n8, String string2, String string3, String string4, String string5) {
        String string6 = "category";
        Intrinsics.h(string3, string6);
        String string7 = "fromOptId";
        Intrinsics.h(string5, string7);
        Bundle bundle = new Bundle();
        bundle.putInt("tab_id", n8);
        bundle.putString("tab_code", string2);
        bundle.putString(string6, string3);
        bundle.putString("filter_json", string4);
        bundle.putString(string7, string5);
        UGCFilterFragment uGCFilterFragment = new UGCFilterFragment();
        uGCFilterFragment.setArguments(bundle);
        return uGCFilterFragment;
    }
}

