/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.dialog;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.profile.dialog.BlockDialog;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ BlockDialog a;

    public /* synthetic */ c(BlockDialog blockDialog) {
        this.a = blockDialog;
    }

    public final Object invoke(Object object) {
        BlockDialog blockDialog = this.a;
        object = (BaseDto)object;
        return BlockDialog.q0(blockDialog, (BaseDto)object);
    }
}

