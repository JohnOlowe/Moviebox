/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.os.Bundle;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvAlertDialog$a {
    private ShortTvAlertDialog$a() {
    }

    public /* synthetic */ ShortTvAlertDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ ShortTvAlertDialog b(ShortTvAlertDialog$a shortTvAlertDialog$a, String string2, String string3, String string4, Function0 function0, String string5, Function0 function02, int n8, Object object) {
        int n9 = n8 & 8;
        Function0 function03 = n9 != 0 ? null : function0;
        n9 = n8 & 0x10;
        String string6 = n9 != 0 ? null : string5;
        n9 = n8 & 0x20;
        Function0 function04 = n9 != 0 ? null : function02;
        return shortTvAlertDialog$a.a(string2, string3, string4, function03, string6, function04);
    }

    public final ShortTvAlertDialog a(String string2, String string3, String string4, Function0 function0, String string5, Function0 function02) {
        int n8;
        String string6 = "title";
        Intrinsics.h(string2, string6);
        String string7 = "message";
        Intrinsics.h(string3, string7);
        Intrinsics.h(string4, "primaryBtnText");
        ShortTvAlertDialog shortTvAlertDialog = new ShortTvAlertDialog();
        Bundle bundle = new Bundle();
        bundle.putString(string6, string2);
        bundle.putString(string7, string3);
        string2 = "primary_btn_text";
        bundle.putString(string2, string4);
        if (string5 != null && (n8 = string5.length()) != 0) {
            string2 = "secondary_btn_text";
            bundle.putString(string2, string5);
        }
        shortTvAlertDialog.setArguments(bundle);
        ShortTvAlertDialog.p0(shortTvAlertDialog, function0);
        ShortTvAlertDialog.q0(shortTvAlertDialog, function02);
        return shortTvAlertDialog;
    }
}

