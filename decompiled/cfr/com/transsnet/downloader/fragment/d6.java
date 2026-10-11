/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.FileManagerFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class d6
implements Function1 {
    public final /* synthetic */ FileManagerFragment a;

    public /* synthetic */ d6(FileManagerFragment fileManagerFragment) {
        this.a = fileManagerFragment;
    }

    public final Object invoke(Object object) {
        FileManagerFragment fileManagerFragment = this.a;
        object = (List)object;
        return FileManagerFragment.C0(fileManagerFragment, (List)object);
    }
}

