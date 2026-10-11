/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import androidx.fragment.app.Fragment;
import com.transsion.moviedetail.fragment.HotFragment$a;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetailapi.PostRankType;

public final class HotFragment
extends SubjectListFragment {
    public static final HotFragment$a Companion;
    public static final String TAG = "HotFragment";

    static {
        HotFragment$a hotFragment$a;
        Companion = hotFragment$a = new HotFragment$a(null);
    }

    public static final Fragment newInstance(String string2, String string3, String string4, PostRankType postRankType) {
        return Companion.a(string2, string3, string4, postRankType);
    }
}

