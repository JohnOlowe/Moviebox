/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsnet.downloader.dialog.DownloadSeasonsSelectFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadSeasonsSelectFragment$a {
    private DownloadSeasonsSelectFragment$a() {
    }

    public /* synthetic */ DownloadSeasonsSelectFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadSeasonsSelectFragment a(ResourcesSeasonList resourcesSeasonList, Integer object, boolean bl) {
        DownloadSeasonsSelectFragment downloadSeasonsSelectFragment = new DownloadSeasonsSelectFragment();
        Serializable serializable = bl;
        serializable = TuplesKt.a("extra_dialog_style", serializable);
        object = TuplesKt.a("extra_subject_id_type", object);
        Pair[] pairArray = new Pair[]{serializable, object};
        object = d.b(pairArray);
        downloadSeasonsSelectFragment.setArguments((Bundle)object);
        downloadSeasonsSelectFragment.O0(resourcesSeasonList);
        return downloadSeasonsSelectFragment;
    }
}

