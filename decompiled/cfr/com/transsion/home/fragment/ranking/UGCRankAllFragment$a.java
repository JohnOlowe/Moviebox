/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.ranking;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.transsion.home.fragment.ranking.UGCRankAllFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCRankAllFragment$a {
    private UGCRankAllFragment$a() {
    }

    public /* synthetic */ UGCRankAllFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCRankAllFragment a(String object, String string2, String string3, String string4) {
        Bundle bundle = new Bundle();
        String string5 = "category";
        bundle.putString(string5, (String)object);
        object = "";
        if (string2 == null) {
            string2 = object;
        }
        string5 = "tabId";
        bundle.putString(string5, string2);
        if (string3 == null) {
            string3 = object;
        }
        string2 = "videoType";
        bundle.putString(string2, string3);
        if (string4 == null) {
            string4 = object;
        }
        bundle.putString("fromOptId", string4);
        object = new UGCRankAllFragment();
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

