/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.transsion.usercenter.kids.DeleteKidsProfileDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DeleteKidsProfileDialog$a {
    private DeleteKidsProfileDialog$a() {
    }

    public /* synthetic */ DeleteKidsProfileDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final DeleteKidsProfileDialog a(String string2, Function0 object) {
        Intrinsics.h(string2, "kidsId");
        Intrinsics.h(object, "onDeleted");
        DeleteKidsProfileDialog.b0((Function0)object);
        object = new DeleteKidsProfileDialog();
        Bundle bundle = new Bundle();
        bundle.putString("arg_kids_id", string2);
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

