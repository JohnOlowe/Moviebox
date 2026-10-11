/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SubtitleSearchDownloadFragment$a {
    private SubtitleSearchDownloadFragment$a() {
    }

    public /* synthetic */ SubtitleSearchDownloadFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SubtitleSearchDownloadFragment a(String object, DownloadBean object2, String pairArray) {
        SubtitleSearchDownloadFragment subtitleSearchDownloadFragment = new SubtitleSearchDownloadFragment();
        SubtitleSearchDownloadFragment.o0(subtitleSearchDownloadFragment, (DownloadBean)object2);
        object = TuplesKt.a("EXTRA_NAME", object);
        object2 = TuplesKt.a("KEY_PAGE_NAME", pairArray);
        pairArray = new Pair[]{object, object2};
        object = d.b(pairArray);
        subtitleSearchDownloadFragment.setArguments((Bundle)object);
        return subtitleSearchDownloadFragment;
    }
}

