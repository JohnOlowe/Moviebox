/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.DubsInfoData;
import com.transsnet.downloader.dialog.DownloadAudioTrackSelectDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadAudioTrackSelectDialog$a {
    private DownloadAudioTrackSelectDialog$a() {
    }

    public /* synthetic */ DownloadAudioTrackSelectDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DownloadAudioTrackSelectDialog a(DubsInfoData dubsInfoData, boolean bl) {
        DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog = new DownloadAudioTrackSelectDialog();
        Object object = bl;
        object = TuplesKt.a("extra_dialog_style", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        downloadAudioTrackSelectDialog.setArguments((Bundle)object);
        downloadAudioTrackSelectDialog.N0(dubsInfoData);
        return downloadAudioTrackSelectDialog;
    }
}

