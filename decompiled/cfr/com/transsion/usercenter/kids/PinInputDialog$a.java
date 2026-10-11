/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.transsion.usercenter.kids.PinInputDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PinInputDialog$a {
    private PinInputDialog$a() {
    }

    public /* synthetic */ PinInputDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ PinInputDialog b(PinInputDialog$a pinInputDialog$a, boolean bl, Function1 function1, Function0 function0, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 4) != 0) {
            function0 = null;
        }
        return pinInputDialog$a.a(bl, function1, function0);
    }

    public static /* synthetic */ PinInputDialog d(PinInputDialog$a pinInputDialog$a, String string2, boolean bl, Function0 function0, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        return pinInputDialog$a.c(string2, bl, function0);
    }

    public final PinInputDialog a(boolean bl, Function1 object, Function0 object2) {
        Intrinsics.h(object, "onPinSet");
        PinInputDialog.h0((Function1)object);
        PinInputDialog.i0(null);
        PinInputDialog.g0((Function0)object2);
        object = new PinInputDialog();
        object2 = new Bundle();
        ((BaseBundle)object2).putString("arg_mode", "SET");
        ((BaseBundle)object2).putBoolean("arg_is_reset", bl);
        ((Fragment)object).setArguments((Bundle)object2);
        return object;
    }

    public final PinInputDialog c(String string2, boolean bl, Function0 object) {
        Intrinsics.h(string2, "kidsId");
        Intrinsics.h(object, "onVerified");
        PinInputDialog.i0((Function0)object);
        PinInputDialog.h0(null);
        PinInputDialog.g0(null);
        object = new PinInputDialog();
        Bundle bundle = new Bundle();
        bundle.putString("arg_mode", "VERIFY");
        bundle.putString("arg_kids_id", string2);
        bundle.putBoolean("arg_show_forget_pin", bl);
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

