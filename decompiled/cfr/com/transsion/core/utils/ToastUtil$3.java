/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.widget.Toast;
import com.transsion.core.utils.ToastUtil;

final class ToastUtil$3
implements Runnable {
    final /* synthetic */ Context val$context;
    final /* synthetic */ int val$resid;

    ToastUtil$3(int n8, Context context) {
        this.val$resid = n8;
        this.val$context = context;
    }

    public void run() {
        Object object = ToastUtil.a();
        int n8 = 1;
        if (object != null) {
            object = ToastUtil.a();
            int n9 = this.val$resid;
            ((Toast)object).setText(n9);
            ToastUtil.a().setDuration(n8);
            object = ToastUtil.a();
            ToastUtil.c((Toast)object);
        } else {
            object = this.val$context.getApplicationContext();
            int n10 = this.val$resid;
            object = Toast.makeText((Context)object, n10, n8);
            ToastUtil.b((Toast)object);
        }
        ToastUtil.a().show();
    }
}

