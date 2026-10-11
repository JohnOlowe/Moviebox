/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.os.Bundle;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class AccountSwitchDialog$a {
    private AccountSwitchDialog$a() {
    }

    public /* synthetic */ AccountSwitchDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ AccountSwitchDialog b(AccountSwitchDialog$a accountSwitchDialog$a, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        return accountSwitchDialog$a.a(bl);
    }

    public final AccountSwitchDialog a(boolean bl) {
        AccountSwitchDialog accountSwitchDialog = new AccountSwitchDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("arg_record_dismiss_on_close", bl);
        accountSwitchDialog.setArguments(bundle);
        return accountSwitchDialog;
    }
}

