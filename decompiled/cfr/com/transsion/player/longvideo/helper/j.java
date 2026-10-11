/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import android.util.Log;
import android.view.ViewGroup;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.transsion.player.longvideo.helper.j$a;
import com.transsion.player.longvideo.ui.LongVodUiType;
import kotlin.jvm.internal.Intrinsics;

public final class j {
    public static final j$a e;
    private final ho.j a;
    private int b;
    private int c;
    private int d;

    static {
        j$a j$a;
        e = j$a = new j$a(null);
    }

    public j(ho.j j8) {
        int n8;
        String string2 = "viewBinding";
        Intrinsics.h(j8, string2);
        this.a = j8;
        this.b = n8 = y.c();
        this.c = n8 = y.e();
        int n9 = this.b;
        if (n8 < n9) {
            this.c = n9;
            this.b = n8;
        }
        if ((n8 = com.blankj.utilcode.util.d.a()) > (n9 = 10)) {
            this.c = n9 = this.c - n8;
        }
    }

    public final int a() {
        return this.d;
    }

    public final void b(int n8, int n9) {
        com.blankj.utilcode.util.d.c();
    }

    public final void c() {
        this.d = 0;
    }

    public final void d(LongVodUiType object, int n8) {
        int n9;
        Object object2 = "uiType";
        Intrinsics.h(object, (String)object2);
        int n10 = this.d;
        if (n10 == 0) {
            this.d = n10 = com.blankj.utilcode.util.d.c();
        }
        object2 = LongVodUiType.LAND;
        int n11 = 0;
        n9 = object == object2 && n8 == (n9 = 1) ? this.d : 0;
        if (object == object2 && n8 == (n10 = 3)) {
            n11 = this.d;
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("setSpace  uiType:");
        ((StringBuilder)object2).append(object);
        ((StringBuilder)object2).append("  rotation:");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append("  spaceLeft:");
        ((StringBuilder)object2).append(n9);
        ((StringBuilder)object2).append("  spaceRight:");
        ((StringBuilder)object2).append(n11);
        object = ((StringBuilder)object2).toString();
        Log.e("LongVodLandSpace", (String)object);
        object = this.a.j.i.getLayoutParams();
        ViewGroup.LayoutParams layoutParams = this.a.h.C.getLayoutParams();
        ((ViewGroup.LayoutParams)object).width = n9;
        layoutParams.width = n9;
        this.a.j.i.setLayoutParams((ViewGroup.LayoutParams)object);
        this.a.h.C.setLayoutParams(layoutParams);
        object = this.a.j.h.getLayoutParams();
        layoutParams = this.a.h.B.getLayoutParams();
        ((ViewGroup.LayoutParams)object).width = n11;
        layoutParams.width = n11;
        this.a.j.h.setLayoutParams((ViewGroup.LayoutParams)object);
        this.a.h.B.setLayoutParams(layoutParams);
    }
}

