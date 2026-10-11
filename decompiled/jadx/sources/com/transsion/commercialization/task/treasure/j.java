package com.transsion.commercialization.task.treasure;

import android.view.View;
import com.transsion.memberapi.PayModule;

/* compiled from: source */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TreasureStyleADialog f53125a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PayModule f53126b;

    public /* synthetic */ j(TreasureStyleADialog treasureStyleADialog, PayModule payModule) {
        this.f53125a = treasureStyleADialog;
        this.f53126b = payModule;
    }

    public final void onClick(View view) {
        TreasureStyleADialog.I0(this.f53125a, this.f53126b, view);
    }
}
