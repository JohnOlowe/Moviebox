package com.transsion.baseui.widget.jumpingbeans;

import android.text.SpannableStringBuilder;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final JumpingBeansSpan[] f52845a;

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference f52846b;

    /* renamed from: com.transsion.baseui.widget.jumpingbeans.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static class C0669a {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f52847a;

        /* renamed from: b  reason: collision with root package name */
        private int f52848b;

        /* renamed from: c  reason: collision with root package name */
        private int f52849c;

        /* renamed from: d  reason: collision with root package name */
        private float f52850d = 0.65f;

        /* renamed from: e  reason: collision with root package name */
        private int f52851e = 1300;

        /* renamed from: f  reason: collision with root package name */
        private int f52852f = -1;

        /* renamed from: g  reason: collision with root package name */
        private CharSequence f52853g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f52854h;

        C0669a(TextView textView) {
            this.f52847a = textView;
        }

        private JumpingBeansSpan[] b(SpannableStringBuilder spannableStringBuilder) {
            JumpingBeansSpan[] jumpingBeansSpanArr = {new JumpingBeansSpan(this.f52847a, this.f52851e, 0, 0, this.f52850d)};
            spannableStringBuilder.setSpan(jumpingBeansSpanArr[0], this.f52848b, this.f52849c, 33);
            return jumpingBeansSpanArr;
        }

        private JumpingBeansSpan[] c(SpannableStringBuilder spannableStringBuilder) {
            if (this.f52852f == -1) {
                this.f52852f = this.f52851e / ((this.f52849c - this.f52848b) * 3);
            }
            int i11 = this.f52849c;
            int i12 = this.f52848b;
            JumpingBeansSpan[] jumpingBeansSpanArr = new JumpingBeansSpan[(i11 - i12)];
            while (i12 < this.f52849c) {
                JumpingBeansSpan jumpingBeansSpan = new JumpingBeansSpan(this.f52847a, this.f52851e, i12 - this.f52848b, this.f52852f, this.f52850d);
                int i13 = i12 + 1;
                spannableStringBuilder.setSpan(jumpingBeansSpan, i12, i13, 33);
                jumpingBeansSpanArr[i12 - this.f52848b] = jumpingBeansSpan;
                i12 = i13;
            }
            return jumpingBeansSpanArr;
        }

        private static CharSequence d(int i11, int i12, CharSequence charSequence) {
            if (charSequence == null) {
                throw new NullPointerException("The textView text must not be null");
            } else if (i12 < i11) {
                throw new IllegalArgumentException("The start position must be smaller than the end position");
            } else if (i11 < 0) {
                throw new IndexOutOfBoundsException("The start position must be non-negative");
            } else if (i12 <= charSequence.length()) {
                return charSequence;
            } else {
                throw new IndexOutOfBoundsException("The end position must be smaller than the text length");
            }
        }

        public a a() {
            JumpingBeansSpan[] jumpingBeansSpanArr;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f52853g);
            if (this.f52854h) {
                jumpingBeansSpanArr = c(spannableStringBuilder);
            } else {
                jumpingBeansSpanArr = b(spannableStringBuilder);
            }
            this.f52847a.setText(spannableStringBuilder);
            return new a(jumpingBeansSpanArr, this.f52847a);
        }

        public C0669a e(int i11, int i12) {
            CharSequence text = this.f52847a.getText();
            d(i11, i12, text);
            this.f52853g = text;
            this.f52854h = true;
            this.f52848b = i11;
            this.f52849c = i12;
            return this;
        }

        public C0669a f(float f11) {
            if (f11 <= 0.0f || f11 > 1.0f) {
                throw new IllegalArgumentException("The animated range must be in the (0, 1] range");
            }
            this.f52850d = f11;
            return this;
        }

        public C0669a g(boolean z10) {
            this.f52854h = z10;
            return this;
        }

        public C0669a h(int i11) {
            if (i11 >= 1) {
                this.f52851e = i11;
                return this;
            }
            throw new IllegalArgumentException("The loop duration must be bigger than zero");
        }

        public C0669a i(int i11) {
            if (i11 >= 0) {
                this.f52852f = i11;
                return this;
            }
            throw new IllegalArgumentException("The wave char offset must be non-negative");
        }
    }

    public static C0669a a(TextView textView) {
        return new C0669a(textView);
    }

    private a(JumpingBeansSpan[] jumpingBeansSpanArr, TextView textView) {
        this.f52845a = jumpingBeansSpanArr;
        this.f52846b = new WeakReference(textView);
    }
}
