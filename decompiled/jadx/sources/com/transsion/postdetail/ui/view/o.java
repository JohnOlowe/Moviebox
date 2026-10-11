package com.transsion.postdetail.ui.view;

import android.view.View;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImmVideoItemView f58989a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f58990b;

    public /* synthetic */ o(ImmVideoItemView immVideoItemView, Ref.ObjectRef objectRef) {
        this.f58989a = immVideoItemView;
        this.f58990b = objectRef;
    }

    public final void onClick(View view) {
        ImmVideoItemView.n0(this.f58989a, this.f58990b, view);
    }
}
