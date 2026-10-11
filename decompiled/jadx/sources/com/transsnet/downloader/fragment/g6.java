package com.transsnet.downloader.fragment;

import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g6 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FileManagerFragment f71267a;

    public /* synthetic */ g6(FileManagerFragment fileManagerFragment) {
        this.f71267a = fileManagerFragment;
    }

    public final Object invoke(Object obj) {
        return FileManagerFragment.T0(this.f71267a, (DownloadRefreshEvent) obj);
    }
}
