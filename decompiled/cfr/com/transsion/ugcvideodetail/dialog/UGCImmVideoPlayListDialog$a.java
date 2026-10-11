/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoPlayListDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCImmVideoPlayListDialog$a {
    private UGCImmVideoPlayListDialog$a() {
    }

    public /* synthetic */ UGCImmVideoPlayListDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCImmVideoPlayListDialog a(boolean bl) {
        UGCImmVideoPlayListDialog uGCImmVideoPlayListDialog = new UGCImmVideoPlayListDialog();
        Object object = bl;
        object = TuplesKt.a("ISC_COLLECTION_LIST", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        uGCImmVideoPlayListDialog.setArguments((Bundle)object);
        return uGCImmVideoPlayListDialog;
    }
}

