/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.LocalFileListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class y6
implements Function1 {
    public final /* synthetic */ LocalFileListFragment a;

    public /* synthetic */ y6(LocalFileListFragment localFileListFragment) {
        this.a = localFileListFragment;
    }

    public final Object invoke(Object object) {
        LocalFileListFragment localFileListFragment = this.a;
        object = (List)object;
        return LocalFileListFragment.n1(localFileListFragment, (List)object);
    }
}

