/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.transsion.home.fragment.rank.RankAllFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RankAllFragment$a {
    private RankAllFragment$a() {
    }

    public /* synthetic */ RankAllFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RankAllFragment a(String object, Integer n8, String string2, String string3) {
        int n9;
        Bundle bundle = new Bundle();
        String string4 = "category";
        bundle.putString(string4, (String)object);
        if (n8 != null) {
            n9 = n8;
        } else {
            n9 = 0;
            object = null;
        }
        bundle.putInt("tabId", n9);
        bundle.putString("defaultCategory", string2);
        bundle.putString("rankingListId", string3);
        object = new RankAllFragment();
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

