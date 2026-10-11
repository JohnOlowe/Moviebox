/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import android.graphics.Bitmap;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.usercenter.edit.ProfileEditCenterFragment;
import fw.n0;
import io.reactivex.rxjava3.core.o;
import io.reactivex.rxjava3.disposables.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import lg.a;
import lg.a$a;

public final class ProfileEditCenterFragment$b
implements o {
    final /* synthetic */ Ref$ObjectRef a;
    final /* synthetic */ ProfileEditCenterFragment b;

    ProfileEditCenterFragment$b(Ref$ObjectRef ref$ObjectRef, ProfileEditCenterFragment profileEditCenterFragment) {
        this.a = ref$ObjectRef;
        this.b = profileEditCenterFragment;
    }

    public void a(Bitmap bitmap2) {
        Intrinsics.h(bitmap2, "file");
        Object object = (n0)this.b.getMViewBinding();
        if (object != null && (object = ((n0)object).n) != null) {
            ((AppCompatImageView)object).setImageBitmap(bitmap2);
        }
    }

    public void onComplete() {
    }

    public void onError(Throwable throwable) {
        Intrinsics.h(throwable, "e");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onError e:");
        stringBuilder.append(throwable);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "localAvatar", string2, false, 4, null);
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        this.a.element = c9;
    }
}

