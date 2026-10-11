package com.transsion.baseui.activity;

import android.view.View;
import com.tn.lib.view.DefaultView;

/* compiled from: source */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseActivity f52594a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DefaultView f52595b;

    public /* synthetic */ a(BaseActivity baseActivity, DefaultView defaultView) {
        this.f52594a = baseActivity;
        this.f52595b = defaultView;
    }

    public final void onClick(View view) {
        BaseActivity.c0(this.f52594a, this.f52595b, view);
    }
}
