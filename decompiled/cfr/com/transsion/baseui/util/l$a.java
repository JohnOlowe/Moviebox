/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.transsion.baseui.util.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class l$a
extends ClickableSpan {
    final /* synthetic */ Function2 a;
    final /* synthetic */ String b;
    final /* synthetic */ boolean c;
    final /* synthetic */ int d;

    l$a(Function2 function2, String string2, boolean bl, int n8) {
        this.a = function2;
        this.b = string2;
        this.c = bl;
        this.d = n8;
    }

    public void onClick(View object) {
        boolean bl;
        Intrinsics.h(object, "widget");
        Function2 function2 = this.a;
        if (function2 != null) {
            String string2 = this.b;
            if (string2 == null) {
                string2 = "";
            }
            function2.invoke(object, string2);
        }
        if (bl = this.c) {
            object = this.b;
            l.a((String)object);
        }
    }

    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.h(textPaint, "ds");
        super.updateDrawState(textPaint);
        int n8 = this.d;
        textPaint.setColor(n8);
    }
}

