/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.transfer.R$id;
import com.transsion.transfer.wifi.qrcode.QrCodeUtil;
import com.transsion.transfer.wifi.ui.WifiCreateActivity;
import com.transsion.transfer.wifi.ui.WifiCreateActivity$createSuccess$1$1$1;
import com.transsion.transfer.wifi.util.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import kv.c;
import lv.a;

final class WifiCreateActivity$createSuccess$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ long $duration;
    final /* synthetic */ a $wifiInfoModel;
    long J$0;
    int label;
    final /* synthetic */ WifiCreateActivity this$0;

    WifiCreateActivity$createSuccess$1(a a9, WifiCreateActivity wifiCreateActivity, long l8, Continuation continuation) {
        this.$wifiInfoModel = a9;
        this.this$0 = wifiCreateActivity;
        this.$duration = l8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$wifiInfoModel;
        WifiCreateActivity wifiCreateActivity = this.this$0;
        long l8 = this.$duration;
        object = new WifiCreateActivity$createSuccess$1(a9, wifiCreateActivity, l8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiCreateActivity$createSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiCreateActivity$createSuccess$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            AppCompatImageView appCompatImageView;
            int n8;
            CharSequence charSequence;
            Object object2;
            long l8;
            int n9;
            int n10;
            Object object3;
            block8: {
                block4: {
                    block5: {
                        block6: {
                            object3 = IntrinsicsKt.f();
                            int n11 = this.label;
                            n10 = 1;
                            n9 = 2;
                            if (n11 == 0) break block4;
                            if (n11 == n10) break block5;
                            if (n11 != n9) break block6;
                            ResultKt.b(object);
                            break block7;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    l8 = this.J$0;
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                long l9 = System.currentTimeMillis();
                object2 = QrCodeUtil.a;
                object = this.$wifiInfoModel;
                charSequence = ((QrCodeUtil)object2).b((a)object);
                this.J$0 = l9;
                this.label = n10;
                n8 = 0;
                appCompatImageView = null;
                int n12 = 6;
                object = QrCodeUtil.g((QrCodeUtil)object2, (String)charSequence, 0, 0, this, n12, null);
                if (object == object3) {
                    return object3;
                }
                l8 = l9;
            }
            object = (Bitmap)object;
            if (object != null) {
                object2 = this.this$0;
                long l10 = this.$duration;
                n8 = R$id.ivTransWifiQrCode;
                appCompatImageView = (AppCompatImageView)((AppCompatActivity)object2).findViewById(n8);
                appCompatImageView.setImageBitmap((Bitmap)object);
                WifiCreateActivity.Q0((WifiCreateActivity)object2, false);
                object = c.a;
                long l11 = System.currentTimeMillis() - l8;
                ((c)object).j(l10, l11);
                object = y0.c();
                WifiCreateActivity$createSuccess$1$1$1 wifiCreateActivity$createSuccess$1$1$1 = new WifiCreateActivity$createSuccess$1$1$1((WifiCreateActivity)object2, null);
                this.label = n9;
                object = i.g((CoroutineContext)object, wifiCreateActivity$createSuccess$1$1$1, this);
                if (object == object3) {
                    return object3;
                }
            } else {
                object = this.this$0;
                long l12 = this.$duration;
                g g9 = g.a;
                object2 = ((BaseCommonActivity)object).getClassTag();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(" --> createSuccess() --> syncEncodeQRCode() --> \u521b\u5efa\u4e8c\u7ef4\u7801\u5931\u8d25\u4e86");
                object2 = ((StringBuilder)charSequence).toString();
                g.d(g9, (String)object2, false, n9, null);
                n10 = 103;
                WifiCreateActivity.O0((WifiCreateActivity)object, n10, l12);
            }
        }
        return Unit.a;
    }
}

