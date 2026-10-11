/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.os.Bundle;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class CreateKidsProfileDialog$a {
    private CreateKidsProfileDialog$a() {
    }

    public /* synthetic */ CreateKidsProfileDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ CreateKidsProfileDialog b(CreateKidsProfileDialog$a createKidsProfileDialog$a, boolean bl, boolean bl2, boolean bl3, int n8, Object object) {
        int n9 = n8 & 1;
        boolean bl4 = true;
        if (n9 != 0) {
            bl = bl4;
        }
        if ((n9 = n8 & 2) != 0) {
            bl2 = false;
        }
        if ((n8 &= 4) != 0) {
            bl3 = bl4;
        }
        return createKidsProfileDialog$a.a(bl, bl2, bl3);
    }

    public final CreateKidsProfileDialog a(boolean bl, boolean bl2, boolean bl3) {
        CreateKidsProfileDialog createKidsProfileDialog = new CreateKidsProfileDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("arg_show_switch_on_done", bl);
        bundle.putBoolean("arg_record_dismiss_on_close", bl2);
        bundle.putBoolean("arg_auto_show_soft_input", bl3);
        createKidsProfileDialog.setArguments(bundle);
        return createKidsProfileDialog;
    }
}

