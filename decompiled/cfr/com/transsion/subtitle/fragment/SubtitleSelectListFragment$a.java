/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.SubtitleSelectListFragment;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleSelectListFragment$a {
    private SubtitleSelectListFragment$a() {
    }

    public /* synthetic */ SubtitleSelectListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SubtitleSelectListFragment a(List object, boolean bl, DownloadBean downloadBean, String string2) {
        Intrinsics.h(object, "subtitleList");
        SubtitleSelectListFragment subtitleSelectListFragment = new SubtitleSelectListFragment();
        SubtitleSelectListFragment.m0(subtitleSelectListFragment, (List)object, bl, downloadBean);
        object = TuplesKt.a("KEY_PAGE_NAME", string2);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        subtitleSelectListFragment.setArguments((Bundle)object);
        return subtitleSelectListFragment;
    }
}

