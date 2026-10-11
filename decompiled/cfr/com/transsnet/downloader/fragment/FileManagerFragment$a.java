/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsnet.downloader.fragment.FileManagerFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class FileManagerFragment$a {
    private FileManagerFragment$a() {
    }

    public /* synthetic */ FileManagerFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final FileManagerFragment a(int n8) {
        FileManagerFragment fileManagerFragment = new FileManagerFragment();
        Object object = n8;
        object = TuplesKt.a("extra_page_index", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        fileManagerFragment.setArguments((Bundle)object);
        return fileManagerFragment;
    }
}

