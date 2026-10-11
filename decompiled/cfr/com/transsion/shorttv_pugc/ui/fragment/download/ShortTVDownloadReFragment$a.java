/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ShortTVDownloadReFragment$a {
    private ShortTVDownloadReFragment$a() {
    }

    public /* synthetic */ ShortTVDownloadReFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ShortTVDownloadReFragment a(String object, String object2, Subject serializable, String object3, String object4, boolean bl) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = new ShortTVDownloadReFragment();
        object = TuplesKt.a("page_from", object);
        object2 = TuplesKt.a("last_page_from", object2);
        serializable = TuplesKt.a("subject", serializable);
        object3 = TuplesKt.a("ops", object3);
        object4 = TuplesKt.a("module_name", object4);
        Serializable serializable2 = bl;
        serializable2 = TuplesKt.a("download_scroll_to_download", serializable2);
        Pair[] pairArray = new Pair[]{object, object2, serializable, object3, object4, serializable2};
        object = d.b(pairArray);
        shortTVDownloadReFragment.setArguments((Bundle)object);
        return shortTVDownloadReFragment;
    }
}

