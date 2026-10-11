package com.transsion.edcation.dialog;

import android.view.View;
import com.transsion.edcation.bean.InterestBean;

/* compiled from: source */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f53270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InterestSelectDialog f53271b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ InterestBean f53272c;

    public /* synthetic */ e(View view, InterestSelectDialog interestSelectDialog, InterestBean interestBean) {
        this.f53270a = view;
        this.f53271b = interestSelectDialog;
        this.f53272c = interestBean;
    }

    public final void onClick(View view) {
        InterestSelectDialog.t0(this.f53270a, this.f53271b, this.f53272c, view);
    }
}
