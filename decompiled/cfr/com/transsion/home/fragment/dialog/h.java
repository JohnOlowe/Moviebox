/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.view.View;
import com.transsion.home.bean.GradeItem;
import com.transsion.home.fragment.dialog.GradeSelectDialog$b;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ GradeSelectDialog$b a;
    public final /* synthetic */ GradeItem b;

    public /* synthetic */ h(GradeSelectDialog$b gradeSelectDialog$b, GradeItem gradeItem) {
        this.a = gradeSelectDialog$b;
        this.b = gradeItem;
    }

    public final void onClick(View view) {
        GradeSelectDialog$b gradeSelectDialog$b = this.a;
        GradeItem gradeItem = this.b;
        GradeSelectDialog$b.B1(gradeSelectDialog$b, gradeItem, view);
    }
}

