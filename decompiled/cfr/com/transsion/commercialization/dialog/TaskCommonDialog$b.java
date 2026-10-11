/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.dialog;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.commercialization.dialog.TaskCommonDialog;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class TaskCommonDialog$b
implements RequestListener {
    final /* synthetic */ TaskCommonDialog a;

    TaskCommonDialog$b(TaskCommonDialog taskCommonDialog) {
        this.a = taskCommonDialog;
    }

    public boolean a(Drawable object, Object object2, Target object3, DataSource dataSource, boolean bl) {
        object3 = "resource";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "model");
        Intrinsics.h((Object)dataSource, "dataSource");
        a$a a$a = lg.a.a;
        object = this.a.getClassTag();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" --> init() --> onResourceReady() --> \u56fe\u7247\u52a0\u8f7d\u6210\u529f");
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        String string3 = "zxb_popup";
        a$a.f(a$a, string3, string2, false, n8, null);
        object = TaskCommonDialog.p0(this.a);
        if (object != null) {
            object2 = Boolean.TRUE;
            object = (Unit)object.invoke(object2);
        }
        TaskCommonDialog.q0(this.a);
        return false;
    }

    public boolean onLoadFailed(GlideException glideException, Object object, Target target, boolean bl) {
        Intrinsics.h(target, "target");
        this.a.dismissAllowingStateLoss();
        return true;
    }
}

