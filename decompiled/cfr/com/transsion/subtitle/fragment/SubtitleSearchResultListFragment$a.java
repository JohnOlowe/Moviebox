/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SubtitleSearchResultListFragment$a {
    private SubtitleSearchResultListFragment$a() {
    }

    public /* synthetic */ SubtitleSearchResultListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SubtitleSearchResultListFragment a(DownloadBean object, SubtitleLanguageMapBean pairArray, String string2, String string3) {
        SubtitleSearchResultListFragment subtitleSearchResultListFragment = new SubtitleSearchResultListFragment();
        SubtitleSearchResultListFragment.v0(subtitleSearchResultListFragment, (DownloadBean)object, (SubtitleLanguageMapBean)pairArray, string2);
        object = TuplesKt.a("KEY_PAGE_NAME", string3);
        pairArray = new Pair[]{object};
        object = d.b(pairArray);
        subtitleSearchResultListFragment.setArguments((Bundle)object);
        return subtitleSearchResultListFragment;
    }
}

