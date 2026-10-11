/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.fragment.hot.SearchRankPagerFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchRankPagerFragment$a {
    private SearchRankPagerFragment$a() {
    }

    public /* synthetic */ SearchRankPagerFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SearchRankPagerFragment a(HotRankItem object) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("hotRankItem", (Parcelable)object);
        object = new SearchRankPagerFragment();
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

