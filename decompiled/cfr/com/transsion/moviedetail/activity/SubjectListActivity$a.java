/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.transsion.moviedetail.activity.SubjectListActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubjectListActivity$a {
    private SubjectListActivity$a() {
    }

    public /* synthetic */ SubjectListActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, Bundle bundle, Class clazz, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(bundle, "params");
        Intrinsics.h(clazz, "type");
        Intent intent = new Intent(context, SubjectListActivity.class);
        intent.putExtra("subject_params_key", bundle);
        intent.putExtra("view_model_type", clazz);
        intent.putExtra("subject_params_title", string2);
        context.startActivity(intent);
    }
}

