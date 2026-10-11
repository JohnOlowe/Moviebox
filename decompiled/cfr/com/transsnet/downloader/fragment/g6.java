/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.FileManagerFragment;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

public final class g6
implements Function1 {
    public final /* synthetic */ FileManagerFragment a;

    public /* synthetic */ g6(FileManagerFragment fileManagerFragment) {
        this.a = fileManagerFragment;
    }

    public final Object invoke(Object object) {
        FileManagerFragment fileManagerFragment = this.a;
        object = (DownloadRefreshEvent)object;
        return FileManagerFragment.I0(fileManagerFragment, (DownloadRefreshEvent)object);
    }
}

