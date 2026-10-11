package com.transsion.push;

import android.view.View;
import androidx.appcompat.widget.AppCompatButton;

/* compiled from: source */
public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushTestActivity f59746a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatButton f59747b;

    public /* synthetic */ l(PushTestActivity pushTestActivity, AppCompatButton appCompatButton) {
        this.f59746a = pushTestActivity;
        this.f59747b = appCompatButton;
    }

    public final void onClick(View view) {
        PushTestActivity.k0(this.f59746a, this.f59747b, view);
    }
}
