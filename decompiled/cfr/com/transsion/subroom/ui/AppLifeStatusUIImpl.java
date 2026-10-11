/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.ui;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.net.g;
import com.transsion.subroom.ui.WarningMessageDialog;
import kotlin.jvm.internal.Intrinsics;

public final class AppLifeStatusUIImpl
implements g {
    public void a(FragmentActivity fragmentActivity, String string2, String string3) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(string2, "message");
        Intrinsics.h(string3, "reason");
        WarningMessageDialog.d.a(string2, string3).k0(fragmentActivity, "warning_message");
    }
}

