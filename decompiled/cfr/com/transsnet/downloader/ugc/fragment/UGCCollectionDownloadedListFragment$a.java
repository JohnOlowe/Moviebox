/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCCollectionDownloadedListFragment$a {
    private UGCCollectionDownloadedListFragment$a() {
    }

    public /* synthetic */ UGCCollectionDownloadedListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCCollectionDownloadedListFragment a(String object, String object2, int n8) {
        UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment = new UGCCollectionDownloadedListFragment();
        object = TuplesKt.a("collection_id", object);
        object2 = TuplesKt.a("subject_id", object2);
        Serializable serializable = n8;
        serializable = TuplesKt.a("extra_parent_position", serializable);
        Pair[] pairArray = new Pair[]{object, object2, serializable};
        object = d.b(pairArray);
        uGCCollectionDownloadedListFragment.setArguments((Bundle)object);
        return uGCCollectionDownloadedListFragment;
    }
}

