/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv_pugc.base.widget.toast.core.ToastImpl;
import com.transsion.shorttv_pugc.base.widget.toast.core.f;
import com.transsion.shorttv_pugc.base.widget.toast.core.i;

class ToastImpl$1
implements Runnable {
    final /* synthetic */ ToastImpl this$0;

    ToastImpl$1(ToastImpl toastImpl) {
        this.this$0 = toastImpl;
    }

    public static /* synthetic */ void a(ToastImpl$1 toastImpl$1) {
        toastImpl$1.lambda$run$0();
    }

    private /* synthetic */ void lambda$run$0() {
        this.this$0.e();
    }

    /*
     * WARNING - void declaration
     */
    public void run() {
        block22: {
            boolean bl;
            Object object = ToastImpl.c(this.this$0).a();
            if (object != null && !(bl = ((Activity)object).isFinishing())) {
                void var1_4;
                int n8;
                int n9;
                int n10;
                void var2_10;
                float f9;
                boolean bl2;
                boolean bl3 = ((Activity)object).isDestroyed();
                if (bl3) {
                    return;
                }
                Object object2 = ToastImpl.b(this.this$0).getView();
                int n11 = -2;
                float f10 = 0.0f / 0.0f;
                if (object2 != null && (bl2 = (object2 = ToastImpl.b(this.this$0).getView().getTag()) instanceof Integer)) {
                    object2 = (Integer)ToastImpl.b(this.this$0).getView().getTag();
                    f9 = ((Integer)object2).intValue();
                    int n12 = a0.a(f9);
                } else {
                    int n13 = n11;
                    f9 = f10;
                }
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.height = n11;
                layoutParams.width = var2_10;
                layoutParams.format = -3;
                f9 = 2.406091E-38f;
                layoutParams.windowAnimations = 16973828;
                object2 = ToastImpl.b(this.this$0);
                boolean bl4 = object2.a();
                if (bl4) {
                    int n14 = 136;
                    f9 = 1.9E-43f;
                    layoutParams.flags = n14;
                } else {
                    int n15 = 152;
                    f9 = 2.13E-43f;
                    layoutParams.flags = n15;
                }
                layoutParams.packageName = object2 = ToastImpl.a(this.this$0);
                layoutParams.gravity = n10 = ToastImpl.b(this.this$0).getGravity();
                layoutParams.x = n9 = ToastImpl.b(this.this$0).getXOffset();
                layoutParams.y = n8 = ToastImpl.b(this.this$0).getYOffset();
                layoutParams.verticalMargin = f9 = ToastImpl.b(this.this$0).getVerticalMargin();
                layoutParams.horizontalMargin = f9 = ToastImpl.b(this.this$0).getHorizontalMargin();
                object2 = "window";
                object = (WindowManager)((Activity)object).getSystemService((String)object2);
                if (object == null) {
                    return;
                }
                object2 = this.this$0;
                object2 = ToastImpl.b((ToastImpl)object2);
                object2 = object2.getView();
                object.addView((View)object2, layoutParams);
                object = ToastImpl.d();
                object2 = new f(this);
                Object object3 = this.this$0;
                object3 = ToastImpl.b((ToastImpl)object3);
                boolean bl5 = object3.getDuration();
                boolean bl6 = true;
                long l8 = bl5 == bl6 ? 3500L : 2000L;
                ((Handler)object).postDelayed((Runnable)object2, l8);
                object = this.this$0;
                object = ToastImpl.c((ToastImpl)object);
                object2 = this.this$0;
                ((i)object).b((ToastImpl)object2);
                object = this.this$0;
                try {
                    ((ToastImpl)object).g(bl6);
                    break block22;
                }
                catch (WindowManager.BadTokenException badTokenException) {
                }
                catch (IllegalStateException illegalStateException) {
                    // empty catch block
                }
                var1_4.printStackTrace();
            }
        }
    }
}

