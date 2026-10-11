/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.view.View;
import android.view.WindowManager;
import com.transsion.shorttv_pugc.base.widget.toast.core.ToastImpl;

class ToastImpl$2
implements Runnable {
    final /* synthetic */ ToastImpl this$0;

    ToastImpl$2(ToastImpl toastImpl) {
        this.this$0 = toastImpl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        block8: {
            block9: {
                block7: {
                    var1_1 = this.this$0;
                    var1_1 = ToastImpl.c((ToastImpl)var1_1);
                    var1_1 = var1_1.a();
                    if (var1_1 != null) break block7;
                    ** GOTO lbl16
                    {
                        catch (Throwable var1_2) {
                            break block8;
                        }
                        catch (IllegalArgumentException var1_3) {}
                        {
                            var1_3.printStackTrace();
                            break block9;
                        }
                    }
                }
                var2_4 = "window";
                {
                    block10: {
                        var1_1 = var1_1.getSystemService((String)var2_4);
                        if ((var1_1 = (WindowManager)var1_1) != null) break block10;
lbl16:
                        // 2 sources

                        ToastImpl.c(this.this$0).c();
                        this.this$0.g(false);
                        return;
                    }
                    var2_4 = this.this$0;
                    var2_4 = ToastImpl.b((ToastImpl)var2_4);
                    var2_4 = var2_4.getView();
                    var1_1.removeViewImmediate((View)var2_4);
                }
            }
            ToastImpl.c(this.this$0).c();
            var1_1 = this.this$0;
            var1_1.g(false);
            return;
        }
        ToastImpl.c(this.this$0).c();
        this.this$0.g(false);
        throw var1_2;
    }
}

