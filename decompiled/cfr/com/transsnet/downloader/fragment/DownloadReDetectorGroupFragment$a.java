/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadReDetectorGroupFragment$a {
    private DownloadReDetectorGroupFragment$a() {
    }

    public /* synthetic */ DownloadReDetectorGroupFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadReDetectorGroupFragment a(String string2, String string3, Subject subject, String string4, String string5, String string6, String string7, Integer n8, int n9, boolean bl, boolean bl2, int n10, int n11) {
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = new DownloadReDetectorGroupFragment();
        Object object = string2;
        Object object2 = TuplesKt.a("extra_page_from", string2);
        Object object3 = string3;
        object = TuplesKt.a("extra_last_page_from", string3);
        Serializable serializable = subject;
        object3 = TuplesKt.a("extra_subject", subject);
        Object object4 = string4;
        serializable = TuplesKt.a("extra_subject_id", string4);
        Object object5 = string5;
        object4 = TuplesKt.a("extra_group_id", string5);
        Object object6 = string6;
        object5 = TuplesKt.a("extra_ops", string6);
        Object object7 = string7;
        object6 = TuplesKt.a("extra_target_resource_id", string7);
        Serializable serializable2 = n8;
        object7 = TuplesKt.a("extra_resolution", n8);
        serializable2 = Boolean.valueOf(bl);
        serializable2 = TuplesKt.a("extra_show_premium_if_need", serializable2);
        Serializable serializable3 = n9;
        serializable3 = TuplesKt.a("extra_resolution_position", serializable3);
        Serializable serializable4 = bl2;
        serializable4 = TuplesKt.a("extra_resolution_is_show_loading", serializable4);
        Serializable serializable5 = n10;
        serializable5 = TuplesKt.a("extra_season", serializable5);
        Serializable serializable6 = n11;
        serializable6 = TuplesKt.a("extra_ep_index", serializable6);
        Pair[] pairArray = new Pair[]{object2, object, object3, serializable, object4, object5, object6, object7, serializable2, serializable3, serializable4, serializable5, serializable6};
        object2 = d.b(pairArray);
        downloadReDetectorGroupFragment.setArguments((Bundle)object2);
        return downloadReDetectorGroupFragment;
    }
}

