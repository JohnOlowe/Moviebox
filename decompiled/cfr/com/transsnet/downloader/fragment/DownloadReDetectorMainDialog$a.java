/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadReDetectorMainDialog$a {
    private DownloadReDetectorMainDialog$a() {
    }

    public /* synthetic */ DownloadReDetectorMainDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadReDetectorMainDialog a(String object, String object2, Subject serializable, String object3, String object4, String object5, String object6, String object7, int n8, boolean bl) {
        Pair[] pairArray;
        Serializable serializable2;
        int n9 = 2;
        DownloadReDetectorMainDialog downloadReDetectorMainDialog = new DownloadReDetectorMainDialog();
        if (serializable != null) {
            serializable2 = serializable.getSubjectType();
            pairArray = SubjectType.EDUCATION;
            pairArray.getValue();
            if (serializable2 != null) {
                ((Integer)serializable2).intValue();
            }
        }
        serializable2 = Integer.valueOf(n9);
        serializable2 = TuplesKt.a("extra_download_page_type", serializable2);
        object = TuplesKt.a("extra_page_from", object);
        object2 = TuplesKt.a("extra_last_page_from", object2);
        object3 = TuplesKt.a("extra_group_id", object3);
        serializable = TuplesKt.a("extra_subject", serializable);
        object4 = TuplesKt.a("extra_ops", object4);
        object5 = TuplesKt.a("extra_resource", object5);
        object6 = TuplesKt.a("extra_target_resource_id", object6);
        object7 = TuplesKt.a("extra_module_name", object7);
        Serializable serializable3 = n8;
        serializable3 = TuplesKt.a("extra_season", serializable3);
        Serializable serializable4 = bl;
        serializable4 = TuplesKt.a("extra_dialog_style", serializable4);
        pairArray = new Pair[11];
        pairArray[0] = serializable2;
        pairArray[1] = object;
        pairArray[n9] = object2;
        pairArray[3] = object3;
        pairArray[4] = serializable;
        pairArray[5] = object4;
        pairArray[6] = object5;
        pairArray[7] = object6;
        pairArray[8] = object7;
        pairArray[9] = serializable3;
        pairArray[10] = serializable4;
        object = d.b(pairArray);
        downloadReDetectorMainDialog.setArguments((Bundle)object);
        return downloadReDetectorMainDialog;
    }

    public final DownloadReDetectorMainDialog b(String object, String object2, String object3, Subject serializable, String object4, String object5, String object6) {
        Intrinsics.h(object5, "resourceFrom");
        DownloadReDetectorMainDialog downloadReDetectorMainDialog = new DownloadReDetectorMainDialog();
        int n8 = 3;
        Serializable serializable2 = n8;
        serializable2 = TuplesKt.a("extra_download_page_type", serializable2);
        object2 = TuplesKt.a("extra_page_from", object2);
        object3 = TuplesKt.a("extra_last_page_from", object3);
        serializable = TuplesKt.a("extra_subject", serializable);
        object = TuplesKt.a("extra_link_url", object);
        object4 = TuplesKt.a("extra_ops", object4);
        object5 = TuplesKt.a("extra_resource", object5);
        object6 = TuplesKt.a("extra_module_name", object6);
        Pair[] pairArray = new Pair[8];
        pairArray[0] = serializable2;
        pairArray[1] = object2;
        pairArray[2] = object3;
        pairArray[n8] = serializable;
        pairArray[4] = object;
        pairArray[5] = object4;
        pairArray[6] = object5;
        pairArray[7] = object6;
        object = d.b(pairArray);
        downloadReDetectorMainDialog.setArguments((Bundle)object);
        return downloadReDetectorMainDialog;
    }

    public final DownloadReDetectorMainDialog c() {
        DownloadReDetectorMainDialog downloadReDetectorMainDialog = new DownloadReDetectorMainDialog();
        Object object = 4;
        object = TuplesKt.a("extra_download_page_type", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        downloadReDetectorMainDialog.setArguments((Bundle)object);
        return downloadReDetectorMainDialog;
    }

    public final DownloadReDetectorMainDialog d(String object, String object2) {
        Intrinsics.h(object, "resourceFrom");
        DownloadReDetectorMainDialog downloadReDetectorMainDialog = new DownloadReDetectorMainDialog();
        int n8 = 1;
        Serializable serializable = n8;
        serializable = TuplesKt.a("extra_download_page_type", serializable);
        object = TuplesKt.a("extra_resource", object);
        object2 = TuplesKt.a("extra_module_name", object2);
        Pair[] pairArray = new Pair[3];
        pairArray[0] = serializable;
        pairArray[n8] = object;
        pairArray[2] = object2;
        object = d.b(pairArray);
        downloadReDetectorMainDialog.setArguments((Bundle)object);
        return downloadReDetectorMainDialog;
    }
}

