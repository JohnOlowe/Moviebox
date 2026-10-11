/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.transsion.push.utils.ServiceUtils;

class ServiceUtils$1
implements Runnable {
    final /* synthetic */ Bundle val$bundle;
    final /* synthetic */ Context val$context;

    ServiceUtils$1(Bundle bundle, Context context) {
        this.val$bundle = bundle;
        this.val$context = context;
    }

    public void run() {
        Intent intent = new Intent();
        Bundle bundle = this.val$bundle;
        intent.putExtras(bundle);
        ServiceUtils.a(this.val$context, intent);
    }
}

