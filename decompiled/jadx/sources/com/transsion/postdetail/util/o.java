package com.transsion.postdetail.util;

import android.app.Activity;
import android.view.OrientationEventListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class o extends OrientationEventListener {

    /* renamed from: a  reason: collision with root package name */
    private final Activity f59063a;

    /* renamed from: b  reason: collision with root package name */
    private final Function1 f59064b;

    /* renamed from: c  reason: collision with root package name */
    private int f59065c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(Activity activity, Function1 function1) {
        super(activity);
        Intrinsics.h(activity, "activity");
        Intrinsics.h(function1, "callback");
        this.f59063a = activity;
        this.f59064b = function1;
    }

    public final int a() {
        return this.f59065c;
    }

    public final int b(Activity activity) {
        Intrinsics.h(activity, "activity");
        return activity.getWindowManager().getDefaultDisplay().getRotation();
    }

    public final void c(int i11) {
        if (this.f59065c != i11) {
            this.f59065c = i11;
            this.f59064b.invoke(Integer.valueOf(i11));
        }
    }

    public void onOrientationChanged(int i11) {
        if (71 > i11 || i11 >= 110) {
            if (251 <= i11 && i11 < 290 && this.f59065c != 1 && b(this.f59063a) == 1) {
                c(1);
            }
        } else if (this.f59065c != 3 && b(this.f59063a) == 3) {
            c(3);
        }
    }
}
