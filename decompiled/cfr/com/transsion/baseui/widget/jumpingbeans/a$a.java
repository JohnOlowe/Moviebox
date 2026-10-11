/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget.jumpingbeans;

import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.transsion.baseui.widget.jumpingbeans.JumpingBeansSpan;
import com.transsion.baseui.widget.jumpingbeans.a;

public class a$a {
    private final TextView a;
    private int b;
    private int c;
    private float d = 0.65f;
    private int e = 1300;
    private int f = -1;
    private CharSequence g;
    private boolean h;

    a$a(TextView textView) {
        this.a = textView;
    }

    private JumpingBeansSpan[] b(SpannableStringBuilder spannableStringBuilder) {
        JumpingBeansSpan[] jumpingBeansSpanArray;
        Object object = this.a;
        int n8 = this.e;
        float f9 = this.d;
        JumpingBeansSpan[] jumpingBeansSpanArray2 = jumpingBeansSpanArray;
        jumpingBeansSpanArray = new JumpingBeansSpan((TextView)object, n8, 0, 0, f9);
        jumpingBeansSpanArray2 = new JumpingBeansSpan[]{jumpingBeansSpanArray};
        object = jumpingBeansSpanArray2[0];
        n8 = this.b;
        int n9 = this.c;
        spannableStringBuilder.setSpan(object, n8, n9, 33);
        return jumpingBeansSpanArray2;
    }

    private JumpingBeansSpan[] c(SpannableStringBuilder spannableStringBuilder) {
        int n8;
        int n9 = this.f;
        int n10 = -1;
        if (n9 == n10) {
            n9 = this.e;
            n10 = this.c;
            n8 = this.b;
            n10 = (n10 - n8) * 3;
            this.f = n9 /= n10;
        }
        n9 = this.c;
        n10 = this.b;
        JumpingBeansSpan[] jumpingBeansSpanArray = new JumpingBeansSpan[n9 -= n10];
        while (n10 < (n8 = this.c)) {
            TextView textView = this.a;
            int n11 = this.e;
            int n12 = this.b;
            int n13 = n10 - n12;
            int n14 = this.f;
            float f9 = this.d;
            JumpingBeansSpan jumpingBeansSpan = new JumpingBeansSpan(textView, n11, n13, n14, f9);
            n12 = n10 + 1;
            spannableStringBuilder.setSpan(jumpingBeansSpan, n10, n12, 33);
            int n15 = this.b;
            jumpingBeansSpanArray[n10 -= n15] = jumpingBeansSpan;
            n10 = n12;
        }
        return jumpingBeansSpanArray;
    }

    private static CharSequence d(int n8, int n9, CharSequence charSequence) {
        if (charSequence != null) {
            if (n9 >= n8) {
                if (n8 >= 0) {
                    n8 = charSequence.length();
                    if (n9 <= n8) {
                        return charSequence;
                    }
                    IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException("The end position must be smaller than the text length");
                    throw indexOutOfBoundsException;
                }
                IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException("The start position must be non-negative");
                throw indexOutOfBoundsException;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The start position must be smaller than the end position");
            throw illegalArgumentException;
        }
        NullPointerException nullPointerException = new NullPointerException("The textView text must not be null");
        throw nullPointerException;
    }

    public a a() {
        JumpingBeansSpan[] jumpingBeansSpanArray = this.g;
        Object object = new SpannableStringBuilder((CharSequence)jumpingBeansSpanArray);
        boolean bl = this.h;
        jumpingBeansSpanArray = bl ? this.c((SpannableStringBuilder)object) : this.b((SpannableStringBuilder)object);
        this.a.setText((CharSequence)object);
        TextView textView = this.a;
        object = new a(jumpingBeansSpanArray, textView, null);
        return object;
    }

    public a$a e(int n8, int n9) {
        CharSequence charSequence = this.a.getText();
        a$a.d(n8, n9, charSequence);
        this.g = charSequence;
        this.h = true;
        this.b = n8;
        this.c = n9;
        return this;
    }

    public a$a f(float f9) {
        float f10;
        float f11 = 0.0f;
        float f12 = f9 - 0.0f;
        float f13 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
        if (f13 > 0 && (f13 = (f10 = f9 - (f11 = 1.0f)) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) <= 0) {
            this.d = f9;
            return this;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The animated range must be in the (0, 1] range");
        throw illegalArgumentException;
    }

    public a$a g(boolean bl) {
        this.h = bl;
        return this;
    }

    public a$a h(int n8) {
        int n9 = 1;
        if (n8 >= n9) {
            this.e = n8;
            return this;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The loop duration must be bigger than zero");
        throw illegalArgumentException;
    }

    public a$a i(int n8) {
        if (n8 >= 0) {
            this.f = n8;
            return this;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The wave char offset must be non-negative");
        throw illegalArgumentException;
    }
}

