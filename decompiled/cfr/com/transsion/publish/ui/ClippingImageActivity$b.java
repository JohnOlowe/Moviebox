/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Intent;
import android.view.View;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.ClippingImageActivity;
import hp.a;
import io.reactivex.rxjava3.core.o;
import java.io.File;
import java.io.Serializable;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class ClippingImageActivity$b
implements o {
    final /* synthetic */ ClippingImageActivity a;

    ClippingImageActivity$b(ClippingImageActivity clippingImageActivity) {
        this.a = clippingImageActivity;
    }

    public void a(File object) {
        Intrinsics.h(object, "file");
        Object object2 = lg.a.a;
        String string2 = ClippingImageActivity.l0(this.a);
        Object object3 = ((File)object).getAbsolutePath();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onNext e:");
        charSequence.append((String)object3);
        charSequence = charSequence.toString();
        a$a.f((a$a)object2, string2, (String)charSequence, false, 4, null);
        object3 = new Intent();
        object2 = new PhotoEntity();
        int n8 = ClippingImageActivity.j0(this.a);
        ((PhotoEntity)object2).setWidth(n8);
        n8 = ClippingImageActivity.h0(this.a);
        ((PhotoEntity)object2).setHeight(n8);
        object = ((File)object).getAbsolutePath();
        ((PhotoEntity)object2).setLocalPath((String)object);
        long l8 = ClippingImageActivity.i0(this.a);
        ((PhotoEntity)object2).setImageSize(l8);
        ((Intent)object3).putExtra("clip_result", (Serializable)object2);
        this.a.setResult(10003, (Intent)object3);
        this.a.finish();
    }

    public void onComplete() {
        Object object = ((a)this.a.getMViewBinding()).d;
        String string2 = "clipLoading";
        Intrinsics.g(object, string2);
        c.g((View)object);
        object = ClippingImageActivity.k0(this.a);
        if (object != null) {
            object.dispose();
        }
    }

    public void onError(Throwable throwable) {
        Intrinsics.h(throwable, "e");
        Object object = ((a)this.a.getMViewBinding()).d;
        Intrinsics.g(object, "clipLoading");
        c.g((View)object);
        a$a a$a = lg.a.a;
        String string2 = ClippingImageActivity.l0(this.a);
        object = new StringBuilder();
        ((StringBuilder)object).append("onError e:");
        ((StringBuilder)object).append(throwable);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    public void onSubscribe(io.reactivex.rxjava3.disposables.c c9) {
        Intrinsics.h(c9, "d");
        ClippingImageActivity.m0(this.a, c9);
    }
}

