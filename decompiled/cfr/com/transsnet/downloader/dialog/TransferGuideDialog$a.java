/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.Bundle;
import com.transsnet.downloader.dialog.TransferGuideDialog;
import com.transsnet.downloader.util.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class TransferGuideDialog$a {
    private TransferGuideDialog$a() {
    }

    public /* synthetic */ TransferGuideDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean a() {
        return f0.a.c();
    }

    public final TransferGuideDialog b() {
        TransferGuideDialog transferGuideDialog = new TransferGuideDialog();
        Bundle bundle = new Bundle();
        transferGuideDialog.setArguments(bundle);
        return transferGuideDialog;
    }

    public final void c() {
        f0.a.e(true);
    }
}

