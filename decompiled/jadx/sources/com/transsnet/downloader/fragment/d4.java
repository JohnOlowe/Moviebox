package com.transsnet.downloader.fragment;

import java.util.List;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class d4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f71231a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadReDetectorShortTVFragment f71232b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f71233c;

    public /* synthetic */ d4(List list, DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Ref.ObjectRef objectRef) {
        this.f71231a = list;
        this.f71232b = downloadReDetectorShortTVFragment;
        this.f71233c = objectRef;
    }

    public final void run() {
        DownloadReDetectorShortTVFragment.R1(this.f71231a, this.f71232b, this.f71233c);
    }
}
