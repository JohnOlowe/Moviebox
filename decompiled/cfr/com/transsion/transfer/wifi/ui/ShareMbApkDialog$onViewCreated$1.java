/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.a0;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.qrcode.QrCodeUtil;
import com.transsion.transfer.wifi.ui.ShareMbApkDialog;
import com.transsion.transfer.wifi.util.g;
import gv.e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lv.a;
import uh.b;
import uh.b$a;

final class ShareMbApkDialog$onViewCreated$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ShareMbApkDialog this$0;

    ShareMbApkDialog$onViewCreated$1(ShareMbApkDialog shareMbApkDialog, Continuation continuation) {
        this.this$0 = shareMbApkDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShareMbApkDialog shareMbApkDialog = this.this$0;
        object = new ShareMbApkDialog$onViewCreated$1(shareMbApkDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShareMbApkDialog$onViewCreated$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShareMbApkDialog$onViewCreated$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        block10: {
            int n8;
            int n9;
            float f9;
            Object object2;
            int n10;
            Object object3;
            block9: {
                object3 = IntrinsicsKt.f();
                int n11 = this.label;
                n10 = 1;
                if (n11 != 0) {
                    if (n11 != n10) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                } else {
                    ResultKt.b(object);
                    object = QrCodeUtil.a;
                    object2 = ShareMbApkDialog.p0(this.this$0);
                    object2 = ((QrCodeUtil)object).b((a)object2);
                    f9 = 240.0f;
                    n9 = a0.a(f9);
                    n8 = a0.a(f9);
                    this.label = n10;
                    object = ((QrCodeUtil)object).f((String)object2, n9, n8, this);
                    if (object == object3) {
                        return object3;
                    }
                }
                object = (Bitmap)object;
                object3 = null;
                if (object == null) break block9;
                object2 = ShareMbApkDialog.o0(this.this$0);
                if (object2 != null && (object2 = ((e)object2).c) != null) {
                    ((AppCompatImageView)object2).setImageBitmap((Bitmap)object);
                    object = Unit.a;
                } else {
                    object = null;
                }
                if (object != null) break block10;
            }
            object = this.this$0;
            object2 = g.a;
            String string2 = ((BaseDialog)object).getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> createSuccess() --> syncEncodeQRCode() --> \u521b\u5efa\u4e8c\u7ef4\u7801\u5931\u8d25\u4e86");
            string2 = stringBuilder.toString();
            n8 = 0;
            f9 = 0.0f;
            stringBuilder = null;
            n9 = 2;
            g.d((g)object2, string2, false, n9, null);
            object3 = b.a;
            object2 = ((Fragment)object).getResources();
            n10 = R$string.transfer_fail;
            object2 = ((Resources)object2).getString(n10);
            ((b$a)object3).e((CharSequence)object2);
            ((DialogFragment)object).dismissAllowingStateLoss();
        }
        return Unit.a;
    }
}

