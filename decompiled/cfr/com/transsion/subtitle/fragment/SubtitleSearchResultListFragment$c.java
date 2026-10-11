/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleSearchResultListFragment$c
extends DiffUtil$e {
    SubtitleSearchResultListFragment$c() {
    }

    public boolean a(a object, a object2) {
        int n8;
        int n9;
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        String string2 = ((a)object).b().getId();
        String string3 = ((a)object2).b().getId();
        boolean bl = Intrinsics.c(string2, string3);
        if (bl && (bl = Intrinsics.c(string2 = ((a)object).b().getUrl(), string3 = ((a)object2).b().getUrl())) && (n9 = ((SubtitleDownloadTable)(object = ((a)object).b())).getStatus()) == (n8 = ((SubtitleDownloadTable)(object2 = ((a)object2).b())).getStatus())) {
            n9 = 1;
        } else {
            n9 = 0;
            object = null;
        }
        return n9 != 0;
    }

    public boolean b(a object, a object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((a)object).b().getUrl();
        object2 = ((a)object2).b().getUrl();
        return Intrinsics.c(object, object2);
    }
}

