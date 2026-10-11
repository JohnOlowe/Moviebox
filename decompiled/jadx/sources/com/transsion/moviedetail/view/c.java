package com.transsion.moviedetail.view;

import android.view.View;
import com.transsion.moviedetailapi.bean.Staff;

/* compiled from: source */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HeaderExtensionFragment f56303a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Staff f56304b;

    public /* synthetic */ c(HeaderExtensionFragment headerExtensionFragment, Staff staff) {
        this.f56303a = headerExtensionFragment;
        this.f56304b = staff;
    }

    public final void onClick(View view) {
        HeaderExtensionFragment.Q0(this.f56303a, this.f56304b, view);
    }
}
