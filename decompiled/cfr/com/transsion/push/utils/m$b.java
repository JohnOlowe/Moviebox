/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.http.impl.BitmapCallback;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.a;
import com.transsion.push.utils.m$c;

class m$b
extends BitmapCallback {
    final /* synthetic */ String e;
    final /* synthetic */ m$c f;
    final /* synthetic */ int g;

    m$b(String string2, m$c m$c, int n8) {
        this.e = string2;
        this.f = m$c;
        this.g = n8;
    }

    public void y(int n8, Bitmap object, Throwable object2) {
        Object object3 = PushLogUtils.LOG;
        object = new StringBuilder();
        ((StringBuilder)object).append("image download fail, url:");
        object2 = this.e;
        ((StringBuilder)object).append((String)object2);
        object = ((StringBuilder)object).toString();
        ((ObjectLogUtils)object3).i(object);
        object3 = this.f;
        if (object3 != null) {
            object = this.e;
            object2 = null;
            object3.a((String)object, null);
        }
    }

    public void z(int n8, Bitmap object) {
        Object object2 = PushLogUtils.LOG;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("image download complete, url:");
        String string2 = this.e;
        ((StringBuilder)object3).append(string2);
        object3 = ((StringBuilder)object3).toString();
        ((ObjectLogUtils)object2).g(object3);
        object2 = this.f;
        if (object2 != null) {
            int n9 = this.g;
            int n10 = 3;
            if (n9 == n10) {
                object2 = qk.a.a();
                object3 = this.f;
                string2 = this.e;
                object2 = a.a((Context)object2, (Bitmap)object);
                try {
                    object3.a(string2, (Bitmap)object2);
                }
                catch (Exception exception) {
                    object2 = this.f;
                    object = this.e;
                    n9 = 0;
                    object3 = null;
                    object2.a((String)object, null);
                }
            } else {
                object3 = this.e;
                object2.a((String)object3, (Bitmap)object);
            }
        }
    }
}

