package com.transsnet.downloader.adapter;

import android.view.View;
import android.widget.Button;

/* compiled from: source */
public final /* synthetic */ class y implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Button f70642a;

    public /* synthetic */ y(Button button) {
        this.f70642a = button;
    }

    public final void onClick(View view) {
        DownloadedHolder.W(this.f70642a, view);
    }
}
