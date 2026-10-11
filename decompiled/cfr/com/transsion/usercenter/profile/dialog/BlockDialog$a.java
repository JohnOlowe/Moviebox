/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.usercenter.profile.dialog.BlockDialog;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class BlockDialog$a {
    private BlockDialog$a() {
    }

    public /* synthetic */ BlockDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final BlockDialog a(String object, boolean bl, UserInfo serializable) {
        BlockDialog blockDialog = new BlockDialog();
        object = TuplesKt.a("report_type", object);
        serializable = TuplesKt.a("userInfo", serializable);
        Serializable serializable2 = bl;
        serializable2 = TuplesKt.a("isBlock", serializable2);
        Pair[] pairArray = new Pair[]{object, serializable, serializable2};
        object = d.b(pairArray);
        blockDialog.setArguments((Bundle)object);
        return blockDialog;
    }
}

