/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.transsion.search_pugc.bean.HotRank;
import com.transsion.search_pugc.fragment.hot.SearchRankPagerFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchRankPagerFragment$a {
    private SearchRankPagerFragment$a() {
    }

    public /* synthetic */ SearchRankPagerFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SearchRankPagerFragment a(HotRank object, int n8) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("hotRank", (Parcelable)object);
        bundle.putInt("index", n8);
        object = new SearchRankPagerFragment();
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

