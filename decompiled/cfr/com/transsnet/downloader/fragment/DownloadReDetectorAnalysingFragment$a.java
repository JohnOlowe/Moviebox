/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadReDetectorAnalysingFragment$a {
    private DownloadReDetectorAnalysingFragment$a() {
    }

    public /* synthetic */ DownloadReDetectorAnalysingFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadReDetectorAnalysingFragment a(String object, Subject serializable, String object2, String object3, String object4, String object5, Boolean serializable2, String object6) {
        DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment = new DownloadReDetectorAnalysingFragment();
        object2 = TuplesKt.a("extra_page_from", object2);
        object3 = TuplesKt.a("extra_last_page_from", object3);
        serializable = TuplesKt.a("extra_subject", serializable);
        object = TuplesKt.a("extra_link_url", object);
        object4 = TuplesKt.a("extra_ops", object4);
        object5 = TuplesKt.a("extra_resource", object5);
        serializable2 = TuplesKt.a("extra_download_execute_download", serializable2);
        object6 = TuplesKt.a("extra_module_name", object6);
        Pair[] pairArray = new Pair[]{object2, object3, serializable, object, object4, object5, serializable2, object6};
        object = d.b(pairArray);
        downloadReDetectorAnalysingFragment.setArguments((Bundle)object);
        return downloadReDetectorAnalysingFragment;
    }
}

