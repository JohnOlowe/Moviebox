/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadReDetectorGroupMainFragment$a {
    private DownloadReDetectorGroupMainFragment$a() {
    }

    public /* synthetic */ DownloadReDetectorGroupMainFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadReDetectorGroupMainFragment a(String object, String object2, Subject serializable, String object3, String object4, String object5, String object6, int n8, boolean bl) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = new DownloadReDetectorGroupMainFragment();
        object = TuplesKt.a("extra_page_from", object);
        object2 = TuplesKt.a("extra_last_page_from", object2);
        serializable = TuplesKt.a("extra_subject", serializable);
        object3 = TuplesKt.a("extra_group_id", object3);
        object4 = TuplesKt.a("extra_ops", object4);
        object5 = TuplesKt.a("extra_target_resource_id", object5);
        object6 = TuplesKt.a("extra_module_name", object6);
        Serializable serializable2 = n8;
        serializable2 = TuplesKt.a("extra_season", serializable2);
        Serializable serializable3 = bl;
        serializable3 = TuplesKt.a("extra_dialog_style", serializable3);
        Pair[] pairArray = new Pair[]{object, object2, serializable, object3, object4, object5, object6, serializable2, serializable3};
        object = d.b(pairArray);
        downloadReDetectorGroupMainFragment.setArguments((Bundle)object);
        return downloadReDetectorGroupMainFragment;
    }
}

