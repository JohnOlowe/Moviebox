package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.CheckInView;

/* compiled from: source */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckInView f55763a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f55764b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CheckInView.b f55765c;

    public /* synthetic */ b(CheckInView checkInView, int i11, CheckInView.b bVar) {
        this.f55763a = checkInView;
        this.f55764b = i11;
        this.f55765c = bVar;
    }

    public final void onClick(View view) {
        CheckInView.a.i(this.f55763a, this.f55764b, this.f55765c, view);
    }
}
