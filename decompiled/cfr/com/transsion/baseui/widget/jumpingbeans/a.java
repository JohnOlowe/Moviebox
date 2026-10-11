/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget.jumpingbeans;

import android.widget.TextView;
import com.transsion.baseui.widget.jumpingbeans.JumpingBeansSpan;
import com.transsion.baseui.widget.jumpingbeans.a$a;
import com.transsion.baseui.widget.jumpingbeans.b;
import java.lang.ref.WeakReference;

public final class a {
    private final JumpingBeansSpan[] a;
    private final WeakReference b;

    private a(JumpingBeansSpan[] object, TextView textView) {
        this.a = object;
        super(textView);
        this.b = object;
    }

    /* synthetic */ a(JumpingBeansSpan[] jumpingBeansSpanArray, TextView textView, b b9) {
        this(jumpingBeansSpanArray, textView);
    }

    public static a$a a(TextView textView) {
        a$a a$a = new a$a(textView);
        return a$a;
    }
}

