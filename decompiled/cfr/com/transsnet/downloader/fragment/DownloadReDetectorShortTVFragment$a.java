/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadReDetectorShortTVFragment$a {
    private DownloadReDetectorShortTVFragment$a() {
    }

    public /* synthetic */ DownloadReDetectorShortTVFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadReDetectorShortTVFragment a(String object, String object2, Subject serializable, String object3, String object4, String object5, String object6, boolean bl) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = new DownloadReDetectorShortTVFragment();
        object = TuplesKt.a("extra_page_from", object);
        object2 = TuplesKt.a("extra_last_page_from", object2);
        serializable = TuplesKt.a("extra_subject", serializable);
        object3 = TuplesKt.a("extra_subject_id", object3);
        object4 = TuplesKt.a("extra_group_id", object4);
        object5 = TuplesKt.a("extra_ops", object5);
        object6 = TuplesKt.a("extra_module_name", object6);
        Serializable serializable2 = bl;
        serializable2 = TuplesKt.a("extra_download_scroll_to_download", serializable2);
        Pair[] pairArray = new Pair[]{object, object2, serializable, object3, object4, object5, object6, serializable2};
        object = d.b(pairArray);
        downloadReDetectorShortTVFragment.setArguments((Bundle)object);
        return downloadReDetectorShortTVFragment;
    }
}

