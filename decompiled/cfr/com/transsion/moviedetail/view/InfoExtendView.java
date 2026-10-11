/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.a0;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.view.n;
import com.transsion.moviedetail.view.o;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class InfoExtendView
extends ConstraintLayout {
    private boolean a;
    private a0 b;
    private String c;
    private final int d;

    public InfoExtendView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public InfoExtendView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public InfoExtendView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.j();
        this.a = true;
        this.d = 3;
    }

    private final String getNewTextByConfig() {
        Object object;
        CharSequence charSequence = this.c;
        if (charSequence == null) {
            charSequence = "";
        }
        if ((object = this.b) != null && (object = ((a0)object).e) != null) {
            int n8;
            TextPaint textPaint = ((TextView)object).getPaint();
            String string2 = "getPaint(...)";
            Intrinsics.g(textPaint, string2);
            int n9 = Build.VERSION.SDK_INT;
            int n10 = 23;
            if (n9 > n10) {
                n9 = charSequence.length();
                n8 = ((View)object).getWidth();
                object = StaticLayout.Builder.obtain(charSequence, 0, n9, textPaint, n8).build();
            } else {
                StaticLayout staticLayout;
                n10 = ((View)object).getWidth();
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                boolean bl = true;
                float f9 = 1.0f;
                object = staticLayout;
                string2 = charSequence;
                staticLayout = new StaticLayout(charSequence, textPaint, n10, alignment, f9, 0.0f, bl);
            }
            Intrinsics.e(object);
            n9 = ((StaticLayout)object).getLineCount();
            int n11 = this.d;
            if (n9 > n11) {
                n8 = ((Layout)object).getLineEnd(n11 += -1) + -3;
                charSequence = charSequence.subSequence(0, n8);
                object = new StringBuilder();
                ((StringBuilder)object).append((Object)charSequence);
                ((StringBuilder)object).append("...");
                charSequence = ((StringBuilder)object).toString();
            }
        }
        return charSequence;
    }

    public static /* synthetic */ void h(InfoExtendView infoExtendView) {
        InfoExtendView.k(infoExtendView);
    }

    public static /* synthetic */ void i(InfoExtendView infoExtendView) {
        InfoExtendView.l(infoExtendView);
    }

    private final void j() {
        Object object = this.getContext();
        int n8 = R$layout.view_info_extend_layout;
        this.b = object = a0.a(View.inflate((Context)object, n8, this));
    }

    private static final void k(InfoExtendView infoExtendView) {
        infoExtendView.m();
    }

    private static final void l(InfoExtendView infoExtendView) {
        infoExtendView.m();
    }

    private final void m() {
        Object object = this.b;
        if (object != null && (object = ((a0)object).e) != null) {
            String string2 = this.c;
            ((TextView)object).setText(string2);
        }
    }

    public final void showData(Subject object) {
        if (object == null || (object = ((Subject)object).getDescription()) == null) {
            object = "";
        }
        this.c = object;
        object = this.b;
        if (object != null && (object = ((a0)object).b()) != null) {
            n n8 = new n(this);
            ((View)object).post(n8);
        }
    }

    public final void showData(String object) {
        if (object == null) {
            object = "";
        }
        this.c = object;
        object = this.b;
        if (object != null && (object = ((a0)object).b()) != null) {
            o o8 = new o(this);
            ((View)object).post(o8);
        }
    }
}

