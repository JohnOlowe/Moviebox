/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.fragment.DownloadEpisodesListFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadEpisodesListFragment$a {
    private DownloadEpisodesListFragment$a() {
    }

    public /* synthetic */ DownloadEpisodesListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadEpisodesListFragment a(String object, int n8) {
        DownloadEpisodesListFragment downloadEpisodesListFragment = new DownloadEpisodesListFragment();
        object = TuplesKt.a("extra_subject_id", object);
        Serializable serializable = n8;
        serializable = TuplesKt.a("extra_parent_position", serializable);
        Pair[] pairArray = new Pair[]{object, serializable};
        object = d.b(pairArray);
        downloadEpisodesListFragment.setArguments((Bundle)object);
        return downloadEpisodesListFragment;
    }
}

