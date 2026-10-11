/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.widget.k;
import com.transsion.shorttv_pugc.ui.widget.l;
import com.transsion.shorttv_pugc.ui.widget.m;
import kotlin.jvm.internal.Intrinsics;
import ms.s0;

public final class ShortTvDownloadInfoExtendView
extends ConstraintLayout {
    private boolean a;
    private s0 b;
    private String c;
    private final int d;

    public ShortTvDownloadInfoExtendView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvDownloadInfoExtendView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTvDownloadInfoExtendView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.m();
        this.a = true;
        this.d = 3;
    }

    private final String getNewTextByConfig() {
        AppCompatTextView appCompatTextView;
        Object object;
        CharSequence charSequence = this.c;
        if (charSequence == null) {
            charSequence = "";
        }
        if ((object = this.b) != null && (appCompatTextView = ((s0)object).c) != null) {
            Object object2;
            TextPaint textPaint = appCompatTextView.getPaint();
            object = "getPaint(...)";
            Intrinsics.g(textPaint, (String)object);
            int n8 = Build.VERSION.SDK_INT;
            int n9 = 23;
            if (n8 > n9) {
                n8 = charSequence.length();
                n9 = appCompatTextView.getWidth();
                object = StaticLayout.Builder.obtain(charSequence, 0, n8, textPaint, n9).build();
            } else {
                StaticLayout staticLayout;
                int n10 = appCompatTextView.getWidth();
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                boolean bl = true;
                float f9 = 1.0f;
                object = staticLayout;
                object2 = charSequence;
                staticLayout = new StaticLayout(charSequence, textPaint, n10, alignment, f9, 0.0f, bl);
            }
            Intrinsics.e(object);
            n9 = ((StaticLayout)object).getLineCount();
            int n11 = this.d;
            if (n9 <= n11) {
                n8 = this.l() ? 1 : 0;
                if (n8 == 0 && (object = this.b) != null && (object = ((s0)object).b) != null) {
                    n9 = 8;
                    ((View)object).setVisibility(n9);
                }
            } else {
                object2 = this.b;
                if (object2 != null && (object2 = ((s0)object2).b) != null) {
                    n11 = appCompatTextView.getVisibility();
                    ((View)object2).setVisibility(n11);
                }
                n9 = this.d + -1;
                n8 = ((Layout)object).getLineEnd(n9) + -3;
                charSequence = charSequence.subSequence(0, n8);
                object = new StringBuilder();
                ((StringBuilder)object).append((Object)charSequence);
                ((StringBuilder)object).append("...");
                charSequence = ((StringBuilder)object).toString();
            }
        }
        return charSequence;
    }

    public static /* synthetic */ void h(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView) {
        ShortTvDownloadInfoExtendView.q(shortTvDownloadInfoExtendView);
    }

    public static /* synthetic */ void i(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView, View view) {
        ShortTvDownloadInfoExtendView.n(shortTvDownloadInfoExtendView, view);
    }

    public static /* synthetic */ void j(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView) {
        ShortTvDownloadInfoExtendView.p(shortTvDownloadInfoExtendView);
    }

    private final void k() {
        Object object;
        boolean bl;
        this.a = bl = true;
        Object object2 = this.b;
        if (object2 != null && (object2 = ((s0)object2).b) != null) {
            object = ((View)object2).getContext();
            int n8 = R$string.short_tv_str_hide;
            object = ((Context)object).getString(n8);
            ((TextView)object2).setText((CharSequence)object);
            object = ((View)object2).getContext();
            n8 = R$mipmap.short_tv_ic_up_hide;
            object = ((Context)object).getDrawable(n8);
            if (object != null) {
                n8 = ((Drawable)object).getMinimumWidth();
                int n9 = ((Drawable)object).getMinimumHeight();
                ((Drawable)object).setBounds(0, 0, n8, n9);
            }
            n8 = 0;
            ((AppCompatTextView)object2).setCompoundDrawables(null, null, (Drawable)object, null);
        }
        if ((object2 = this.b) != null && (object2 = ((s0)object2).c) != null) {
            object = this.c;
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private final boolean l() {
        return false;
    }

    private final void m() {
        Object object = this.getContext();
        int n8 = R$layout.short_tv_view_download_info_extend_layout;
        this.b = object = s0.a(View.inflate((Context)object, n8, this));
        if (object != null && (object = ((s0)object).b) != null) {
            m m8 = new m(this);
            ((View)object).setOnClickListener(m8);
        }
    }

    private static final void n(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView, View view) {
        boolean bl = shortTvDownloadInfoExtendView.a;
        if (bl) {
            shortTvDownloadInfoExtendView.o();
        } else {
            shortTvDownloadInfoExtendView.k();
        }
    }

    private final void o() {
        Object object = null;
        this.a = false;
        Object object2 = this.b;
        if (object2 != null && (object2 = ((s0)object2).b) != null) {
            Object object3 = ((View)object2).getContext();
            int n8 = R$string.short_tv_str_more;
            object3 = ((Context)object3).getString(n8);
            ((TextView)object2).setText((CharSequence)object3);
            object3 = ((View)object2).getContext();
            n8 = R$mipmap.short_tv_ic_down_more;
            object3 = ((Context)object3).getDrawable(n8);
            if (object3 != null) {
                n8 = ((Drawable)object3).getMinimumWidth();
                int n9 = ((Drawable)object3).getMinimumHeight();
                ((Drawable)object3).setBounds(0, 0, n8, n9);
            }
            object = null;
            ((AppCompatTextView)object2).setCompoundDrawables(null, null, (Drawable)object3, null);
        }
        if ((object = this.b) != null && (object = ((s0)object).c) != null) {
            object2 = this.getNewTextByConfig();
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    private static final void p(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView) {
        shortTvDownloadInfoExtendView.r();
    }

    private static final void q(ShortTvDownloadInfoExtendView shortTvDownloadInfoExtendView) {
        shortTvDownloadInfoExtendView.r();
    }

    private final void r() {
        this.o();
    }

    public final void showData(Subject object) {
        if (object == null || (object = ((Subject)object).getDescription()) == null) {
            object = "";
        }
        this.c = object;
        object = this.b;
        if (object != null && (object = ((s0)object).b()) != null) {
            l l8 = new l(this);
            ((View)object).post(l8);
        }
    }

    public final void showData(String object) {
        if (object == null) {
            object = "";
        }
        this.c = object;
        object = this.b;
        if (object != null && (object = ((s0)object).b()) != null) {
            k k8 = new k(this);
            ((View)object).post(k8);
        }
    }
}

