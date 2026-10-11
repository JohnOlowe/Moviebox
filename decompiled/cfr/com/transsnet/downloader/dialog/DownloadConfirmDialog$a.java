/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadConfirmDialog$a {
    private DownloadConfirmDialog$a() {
    }

    public /* synthetic */ DownloadConfirmDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ DownloadConfirmDialog b(DownloadConfirmDialog$a downloadConfirmDialog$a, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            string5 = null;
        }
        return downloadConfirmDialog$a.a(string2, string3, string4, string5);
    }

    public final DownloadConfirmDialog a(String object, String object2, String object3, String object4) {
        DownloadConfirmDialog downloadConfirmDialog = new DownloadConfirmDialog();
        object = TuplesKt.a("no_text", object);
        object2 = TuplesKt.a("yes_text", object2);
        object3 = TuplesKt.a("title", object3);
        object4 = TuplesKt.a("tips", object4);
        Pair[] pairArray = new Pair[]{object, object2, object3, object4};
        object = d.b(pairArray);
        downloadConfirmDialog.setArguments((Bundle)object);
        return downloadConfirmDialog;
    }
}

