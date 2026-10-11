package com.transsnet.downloader.fragment;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class h6 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FileManagerFragment f71277a;

    public /* synthetic */ h6(FileManagerFragment fileManagerFragment) {
        this.f71277a = fileManagerFragment;
    }

    public final Object invoke(Object obj) {
        return FileManagerFragment.U0(this.f71277a, (AddToDownloadEvent) obj);
    }
}
