/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import com.transsion.home.bean.GradeItem;
import com.transsion.home.fragment.dialog.GradeSelectDialog;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ GradeSelectDialog a;

    public /* synthetic */ f(GradeSelectDialog gradeSelectDialog) {
        this.a = gradeSelectDialog;
    }

    public final Object invoke(Object object) {
        GradeSelectDialog gradeSelectDialog = this.a;
        object = (GradeItem)object;
        return GradeSelectDialog.q0(gradeSelectDialog, (GradeItem)object);
    }
}

