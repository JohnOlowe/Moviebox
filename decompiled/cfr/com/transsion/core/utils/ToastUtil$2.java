/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.widget.Toast;
import com.transsion.core.utils.ToastUtil;

final class ToastUtil$2
implements Runnable {
    final /* synthetic */ Context val$context;
    final /* synthetic */ String val$msg;

    ToastUtil$2(String string2, Context context) {
        this.val$msg = string2;
        this.val$context = context;
    }

    public void run() {
        Object object = ToastUtil.a();
        if (object != null) {
            object = ToastUtil.a();
            String string2 = this.val$msg;
            ((Toast)object).setText(string2);
            ToastUtil.a().setDuration(0);
            object = ToastUtil.a();
            ToastUtil.c((Toast)object);
        } else {
            object = this.val$context.getApplicationContext();
            String string3 = this.val$msg;
            object = Toast.makeText((Context)object, string3, 0);
            ToastUtil.b((Toast)object);
        }
        ToastUtil.a().show();
    }
}

