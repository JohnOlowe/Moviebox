package com.transsion.home.fragment.dialog;

import android.view.View;
import com.transsion.home.bean.GradeItem;
import com.transsion.home.fragment.dialog.GradeSelectDialog;

/* compiled from: source */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GradeSelectDialog.b f54049a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GradeItem f54050b;

    public /* synthetic */ h(GradeSelectDialog.b bVar, GradeItem gradeItem) {
        this.f54049a = bVar;
        this.f54050b = gradeItem;
    }

    public final void onClick(View view) {
        GradeSelectDialog.b.G1(this.f54049a, this.f54050b, view);
    }
}
