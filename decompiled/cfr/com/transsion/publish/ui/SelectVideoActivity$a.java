/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.view.View;
import com.transsion.publish.adapter.k0;
import com.transsion.publish.ui.SelectVideoActivity;
import io.reactivex.rxjava3.core.o;
import io.reactivex.rxjava3.disposables.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class SelectVideoActivity$a
implements o {
    final /* synthetic */ SelectVideoActivity a;

    SelectVideoActivity$a(SelectVideoActivity selectVideoActivity) {
        this.a = selectVideoActivity;
    }

    public void a(List object) {
        Object object2 = "t";
        Intrinsics.h(object, (String)object2);
        boolean bl = object.isEmpty();
        if (bl) {
            object = SelectVideoActivity.n0(this.a);
            if (object != null) {
                bl = false;
                object2 = null;
                ((View)object).setVisibility(0);
            }
        } else {
            object2 = SelectVideoActivity.o0(this.a);
            if (object2 != null) {
                ((k0)object2).addData((List)object);
            }
        }
        SelectVideoActivity.p0(this.a);
    }

    public void onComplete() {
        int n8;
        Object object = SelectVideoActivity.l0(this.a);
        if (object != null) {
            object.dispose();
        }
        SelectVideoActivity.p0(this.a);
        object = SelectVideoActivity.o0(this.a);
        if ((object == null || (object = SelectVideoActivity.o0(this.a)) != null && (n8 = ((k0)object).getItemCount()) == 0) && (object = SelectVideoActivity.n0(this.a)) != null) {
            ((View)object).setVisibility(0);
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
        SelectVideoActivity.r0(this.a, c9);
    }
}

