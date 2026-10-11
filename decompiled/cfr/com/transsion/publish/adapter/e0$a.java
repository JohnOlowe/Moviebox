/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.app.Activity;
import android.view.View;
import com.transsion.baseui.util.c;
import com.transsion.publish.adapter.e0;
import com.transsion.publish.adapter.f0;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.ClippingImageActivity;
import com.transsion.publish.ui.ClippingImageActivity$a;

public final class e0$a
implements View.OnClickListener {
    final /* synthetic */ e0 a;
    final /* synthetic */ PhotoEntity b;
    final /* synthetic */ f0 c;

    e0$a(e0 e02, PhotoEntity photoEntity, f0 f02) {
        this.a = e02;
        this.b = photoEntity;
        this.c = f02;
    }

    /*
     * WARNING - void declaration
     */
    public void onClick(View object) {
        Activity activity;
        int n8;
        int n9;
        void var3_5;
        Object object2 = com.transsion.baseui.util.c.a;
        if (object != null) {
            int bl2 = ((View)object).getId();
        } else {
            boolean bl = false;
            object = null;
        }
        long l8 = 500L;
        boolean bl = ((c)object2).a((int)var3_5, l8);
        if (bl) {
            return;
        }
        object = this.a;
        int n10 = e0.j((e0)object);
        if (n10 != (n9 = 5) && (n8 = e0.j((e0)(object = this.a))) != (n9 = 7)) {
            object = this.a;
            boolean bl2 = e0.l((e0)object);
            n9 = 1;
            if (bl2) {
                object = this.a;
                PhotoEntity photoEntity = this.b;
                f0 f02 = this.c;
                e0.k((e0)object, photoEntity, f02, n9 != 0);
                return;
            }
            object = this.b;
            boolean bl3 = ((PhotoEntity)object).getEnableSelect();
            if (bl3) {
                object = this.a;
                PhotoEntity photoEntity = this.b;
                f0 f03 = this.c;
                e0.k((e0)object, photoEntity, f03, n9 != 0);
            } else {
                object = this.a;
                object2 = this.b;
                f0 f04 = this.c;
                e0.h((e0)object, (PhotoEntity)object2, f04);
            }
            return;
        }
        object = this.b;
        String string2 = ((PhotoEntity)object).getLocalPath();
        if (string2 != null && (activity = e0.i((e0)(object = this.a))) != null) {
            object2 = ClippingImageActivity.j;
            int n11 = e0.j((e0)object);
            int n12 = 8;
            ClippingImageActivity$a.b((ClippingImageActivity$a)object2, activity, string2, n11, null, n12, null);
        }
    }
}

