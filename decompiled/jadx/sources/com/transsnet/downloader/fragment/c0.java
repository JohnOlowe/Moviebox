package com.transsnet.downloader.fragment;

import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadListBaseFragment f71215a;

    public /* synthetic */ c0(DownloadListBaseFragment downloadListBaseFragment) {
        this.f71215a = downloadListBaseFragment;
    }

    public final Object invoke(Object obj) {
        return DownloadListBaseFragment.v0(this.f71215a, (LocalVideoEvent) obj);
    }
}
