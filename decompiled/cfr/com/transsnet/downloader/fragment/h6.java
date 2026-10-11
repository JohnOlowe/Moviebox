/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.FileManagerFragment;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class h6
implements Function1 {
    public final /* synthetic */ FileManagerFragment a;

    public /* synthetic */ h6(FileManagerFragment fileManagerFragment) {
        this.a = fileManagerFragment;
    }

    public final Object invoke(Object object) {
        FileManagerFragment fileManagerFragment = this.a;
        object = (AddToDownloadEvent)object;
        return FileManagerFragment.B0(fileManagerFragment, (AddToDownloadEvent)object);
    }
}

