package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;

/* compiled from: source */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70834a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70835b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f70836c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f70837d;

    public /* synthetic */ e(DownloadBean downloadBean, String str, int i11, FragmentActivity fragmentActivity) {
        this.f70834a = downloadBean;
        this.f70835b = str;
        this.f70836c = i11;
        this.f70837d = fragmentActivity;
    }

    public final void run() {
        DownloadManagerApi.E0(this.f70834a, this.f70835b, this.f70836c, this.f70837d);
    }
}
