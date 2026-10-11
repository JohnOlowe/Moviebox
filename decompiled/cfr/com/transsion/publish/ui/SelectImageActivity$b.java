/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.text.TextUtils;
import android.view.View;
import com.transsion.publish.adapter.e0;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import io.reactivex.rxjava3.core.o;
import io.reactivex.rxjava3.disposables.c;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class SelectImageActivity$b
implements o {
    final /* synthetic */ SelectImageActivity a;

    SelectImageActivity$b(SelectImageActivity selectImageActivity) {
        this.a = selectImageActivity;
    }

    public void a(List object) {
        int n8;
        Object object2 = "t";
        Intrinsics.h(object, (String)object2);
        int n9 = object.isEmpty();
        List list2 = null;
        if (n9 == 0 && ((n9 = object.size()) != (n8 = 1) || (n9 = (int)(TextUtils.isEmpty((CharSequence)(object2 = ((PhotoEntity)object.get(0)).getLocalPath())) ? 1 : 0)) == 0)) {
            object2 = this.a;
            list2 = SelectImageActivity.s0((SelectImageActivity)object2);
            list2 = list2 != null ? CollectionsKt.U0(list2) : null;
            SelectImageActivity.n0((SelectImageActivity)object2, (List)object, list2);
            object2 = SelectImageActivity.u0(this.a);
            if (object2 != null) {
                ((e0)object2).addData((List)object);
            }
        } else {
            object = SelectImageActivity.r0(this.a);
            if (object != null) {
                ((View)object).setVisibility(0);
            }
        }
        SelectImageActivity.v0(this.a);
    }

    public void onComplete() {
        c c9 = SelectImageActivity.p0(this.a);
        if (c9 != null) {
            c9.dispose();
        }
    }

    public void onError(Throwable throwable) {
        Intrinsics.h(throwable, "e");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onError e:");
        stringBuilder.append(throwable);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "SelectVideoManager", string2, false, 4, null);
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        SelectImageActivity.x0(this.a, c9);
    }
}

