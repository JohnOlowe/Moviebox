package com.transsion.push;

import android.view.View;
import androidx.appcompat.widget.AppCompatButton;

/* compiled from: source */
public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushTestActivity f59744a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatButton f59745b;

    public /* synthetic */ k(PushTestActivity pushTestActivity, AppCompatButton appCompatButton) {
        this.f59744a = pushTestActivity;
        this.f59745b = appCompatButton;
    }

    public final void onClick(View view) {
        PushTestActivity.j0(this.f59744a, this.f59745b, view);
    }
}
