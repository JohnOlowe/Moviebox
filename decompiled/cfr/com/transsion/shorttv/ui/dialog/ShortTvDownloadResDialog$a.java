/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.dialog.ShortTvDownloadResDialog;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ShortTvDownloadResDialog$a {
    private ShortTvDownloadResDialog$a() {
    }

    public /* synthetic */ ShortTvDownloadResDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ShortTvDownloadResDialog a(String object, String object2, Subject serializable, String object3, String object4, boolean bl) {
        ShortTvDownloadResDialog shortTvDownloadResDialog = new ShortTvDownloadResDialog();
        object = TuplesKt.a("page_from", object);
        object2 = TuplesKt.a("last_page_from", object2);
        serializable = TuplesKt.a("subject", serializable);
        object3 = TuplesKt.a("ops", object3);
        object4 = TuplesKt.a("module_name", object4);
        Serializable serializable2 = bl;
        serializable2 = TuplesKt.a("download_scroll_to_download", serializable2);
        Pair[] pairArray = new Pair[]{object, object2, serializable, object3, object4, serializable2};
        object = d.b(pairArray);
        shortTvDownloadResDialog.setArguments((Bundle)object);
        return shortTvDownloadResDialog;
    }
}

