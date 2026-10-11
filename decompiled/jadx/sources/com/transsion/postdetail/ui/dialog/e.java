package com.transsion.postdetail.ui.dialog;

import android.view.View;
import com.transsion.postdetail.bean.NegativeFeedbackAction;

/* compiled from: source */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f58328a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f58329b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ NegativeFeedbackAction f58330c;

    public /* synthetic */ e(h hVar, int i11, NegativeFeedbackAction negativeFeedbackAction) {
        this.f58328a = hVar;
        this.f58329b = i11;
        this.f58330c = negativeFeedbackAction;
    }

    public final void onClick(View view) {
        h.o(this.f58328a, this.f58329b, this.f58330c, view);
    }
}
