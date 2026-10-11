/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.fragment.TransferSelectListFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TransferSelectListFragment$a {
    private TransferSelectListFragment$a() {
    }

    public /* synthetic */ TransferSelectListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final TransferSelectListFragment a(int n8, String object) {
        Intrinsics.h(object, "tabName");
        TransferSelectListFragment transferSelectListFragment = new TransferSelectListFragment();
        object = TuplesKt.a("extra_download_out_file_tab_name", object);
        Object object2 = n8;
        object2 = TuplesKt.a("extra_page_index", object2);
        Pair[] pairArray = new Pair[]{object, object2};
        object2 = d.b(pairArray);
        transferSelectListFragment.setArguments((Bundle)object2);
        return transferSelectListFragment;
    }
}

