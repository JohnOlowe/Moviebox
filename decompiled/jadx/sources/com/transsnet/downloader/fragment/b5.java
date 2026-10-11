package com.transsnet.downloader.fragment;

import android.view.View;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;

/* compiled from: source */
public final /* synthetic */ class b5 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f71206a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadTabBaseFragment f71207b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadTabBaseFragment.a f71208c;

    public /* synthetic */ b5(int i11, DownloadTabBaseFragment downloadTabBaseFragment, DownloadTabBaseFragment.a aVar) {
        this.f71206a = i11;
        this.f71207b = downloadTabBaseFragment;
        this.f71208c = aVar;
    }

    public final void onClick(View view) {
        DownloadTabBaseFragment.a.l(this.f71206a, this.f71207b, this.f71208c, view);
    }
}
