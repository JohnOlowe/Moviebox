/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCDownloadDialog$a {
    private UGCDownloadDialog$a() {
    }

    public /* synthetic */ UGCDownloadDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCDownloadDialog a(String object, String object2, String object3, String object4, String object5, String object6, String object7, String object8, String object9, String object10, String object11, boolean bl) {
        Intrinsics.h(object, "collectionId");
        Intrinsics.h(object5, "lastPageFrom");
        UGCDownloadDialog uGCDownloadDialog = new UGCDownloadDialog();
        object = TuplesKt.a("collection_id", object);
        object2 = TuplesKt.a("COLLECTION_NAME", object2);
        object3 = TuplesKt.a("CATEGORY", object3);
        object4 = TuplesKt.a("PAGE_FROM", object4);
        object5 = TuplesKt.a("LAST_PAGE_FROM", object5);
        object6 = TuplesKt.a("OPS", object6);
        object7 = TuplesKt.a("SUBJECT_ID", object7);
        object8 = TuplesKt.a("ugc_video_id", object8);
        object9 = TuplesKt.a("TRACK_ID", object9);
        object10 = TuplesKt.a("PREVIOUS_TRACK_ID", object10);
        object11 = TuplesKt.a("PREVIOUS_PAGE_VIDEO_ID", object11);
        Serializable serializable = bl;
        serializable = TuplesKt.a("IS_IMM_VERTICAL_VIDEO", serializable);
        Pair[] pairArray = new Pair[]{object, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, serializable};
        object = d.b(pairArray);
        uGCDownloadDialog.setArguments((Bundle)object);
        return uGCDownloadDialog;
    }

    public final UGCDownloadDialog b(String object, String object2, String object3, String object4, String object5, String object6, String object7, String object8, String object9, boolean bl) {
        Intrinsics.h(object, "ugcVideoId");
        Intrinsics.h(object4, "lastPageFrom");
        UGCDownloadDialog uGCDownloadDialog = new UGCDownloadDialog();
        object = TuplesKt.a("ugc_video_id", object);
        object2 = TuplesKt.a("CATEGORY", object2);
        object3 = TuplesKt.a("PAGE_FROM", object3);
        object4 = TuplesKt.a("LAST_PAGE_FROM", object4);
        object5 = TuplesKt.a("OPS", object5);
        object6 = TuplesKt.a("SUBJECT_ID", object6);
        object7 = TuplesKt.a("TRACK_ID", object7);
        object8 = TuplesKt.a("PREVIOUS_TRACK_ID", object8);
        object9 = TuplesKt.a("PREVIOUS_PAGE_VIDEO_ID", object9);
        Serializable serializable = bl;
        serializable = TuplesKt.a("IS_IMM_VERTICAL_VIDEO", serializable);
        Pair[] pairArray = new Pair[]{object, object2, object3, object4, object5, object6, object7, object8, object9, serializable};
        object = d.b(pairArray);
        uGCDownloadDialog.setArguments((Bundle)object);
        return uGCDownloadDialog;
    }
}

