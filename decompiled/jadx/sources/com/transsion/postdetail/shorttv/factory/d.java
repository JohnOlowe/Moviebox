package com.transsion.postdetail.shorttv.factory;

import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv.bean.DownloadItem;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadItem f58102a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f58103b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f58104c;

    public /* synthetic */ d(DownloadItem downloadItem, int i11, FragmentActivity fragmentActivity) {
        this.f58102a = downloadItem;
        this.f58103b = i11;
        this.f58104c = fragmentActivity;
    }

    public final void run() {
        ShortTvDownloadProvider.q(this.f58102a, this.f58103b, this.f58104c);
    }
}
