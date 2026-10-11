/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.os.Bundle;
import com.transsion.member.dialog.MemberMiddleStateDialog;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class MemberMiddleStateDialog$a {
    private MemberMiddleStateDialog$a() {
    }

    public /* synthetic */ MemberMiddleStateDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final MemberMiddleStateDialog a(boolean bl) {
        MemberMiddleStateDialog memberMiddleStateDialog = new MemberMiddleStateDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_scrolltotask", bl);
        memberMiddleStateDialog.setArguments(bundle);
        return memberMiddleStateDialog;
    }
}

