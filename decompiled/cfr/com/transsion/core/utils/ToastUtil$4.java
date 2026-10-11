/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.widget.Toast;
import com.transsion.core.utils.ToastUtil;

final class ToastUtil$4
implements Runnable {
    final /* synthetic */ Context val$context;
    final /* synthetic */ String val$msg;

    ToastUtil$4(String string2, Context context) {
        this.val$msg = string2;
        this.val$context = context;
    }

    public void run() {
        Object object = ToastUtil.a();
        int n8 = 1;
        if (object != null) {
            object = ToastUtil.a();
            String string2 = this.val$msg;
            ((Toast)object).setText(string2);
            ToastUtil.a().setDuration(n8);
            object = ToastUtil.a();
            ToastUtil.c((Toast)object);
        } else {
            object = this.val$context.getApplicationContext();
            String string3 = this.val$msg;
            object = Toast.makeText((Context)object, string3, n8);
            ToastUtil.b((Toast)object);
        }
        ToastUtil.a().show();
    }
}

