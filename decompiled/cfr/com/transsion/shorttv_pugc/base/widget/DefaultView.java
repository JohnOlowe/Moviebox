/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.LinearLayoutCompat$a;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle;
import com.transsion.shorttv_pugc.base.widget.DefaultView$ModelStyle;
import com.transsion.shorttv_pugc.base.widget.DefaultView$a;
import com.transsion.shorttv_pugc.base.widget.TRImageView;
import com.transsion.shorttv_pugc.base.widget.a;
import com.transsion.shorttv_pugc.base.widget.b;
import com.transsion.shorttv_pugc.base.widget.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

public final class DefaultView
extends LinearLayoutCompat {
    private TRImageView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView e;
    private LinearLayout f;
    private TextView g;
    private LinearLayoutCompat h;

    public DefaultView(Context context) {
        Intrinsics.h(context, "context");
        DefaultView$ModelStyle defaultView$ModelStyle = DefaultView$ModelStyle.MODEL_STYLE_WHITE;
        this(context, defaultView$ModelStyle);
    }

    public DefaultView(Context object, AttributeSet attributeSet, int n8, DefaultView$ModelStyle defaultView$ModelStyle) {
        Intrinsics.h(object, "context");
        Intrinsics.h((Object)defaultView$ModelStyle, "modelStyle");
        super((Context)object, attributeSet, n8);
        boolean bl = true;
        this.setOrientation(bl ? 1 : 0);
        this.setGravity(49);
        float f9 = 26.0f;
        n8 = a0.a(f9);
        float f10 = 116.0f;
        int n9 = a0.a(f10);
        this.setPadding(n8, n9, n8, 0);
        object = LayoutInflater.from((Context)object);
        n8 = R$layout.pugc_short_tv_base_layout_default_view;
        ((LayoutInflater)object).inflate(n8, (ViewGroup)this, bl);
        int n10 = R$id.iv_default_image;
        this.a = object = (TRImageView)this.findViewById(n10);
        n10 = R$id.tv_default_title;
        this.b = object = (TextView)this.findViewById(n10);
        n10 = R$id.tv_desc;
        this.c = object = (TextView)this.findViewById(n10);
        n10 = R$id.btn_left;
        this.d = object = (TextView)this.findViewById(n10);
        n10 = R$id.btn_right;
        this.e = object = (TextView)this.findViewById(n10);
        n10 = R$id.ll_btn;
        this.f = object = (LinearLayout)this.findViewById(n10);
        n10 = R$id.tv_tip_operation;
        this.g = object = (TextView)this.findViewById(n10);
        n10 = R$id.ll_tip;
        this.h = object = (LinearLayoutCompat)this.findViewById(n10);
        object = this.d;
        if (object != null) {
            ct.b.b((View)object);
        }
    }

    public DefaultView(Context context, AttributeSet attributeSet, DefaultView$ModelStyle defaultView$ModelStyle) {
        Intrinsics.h(context, "context");
        Intrinsics.h((Object)defaultView$ModelStyle, "modelStyle");
        this(context, attributeSet, 0, defaultView$ModelStyle);
    }

    public DefaultView(Context context, DefaultView$ModelStyle defaultView$ModelStyle) {
        Intrinsics.h(context, "context");
        Intrinsics.h((Object)defaultView$ModelStyle, "modelStyle");
        this(context, null, defaultView$ModelStyle);
    }

    public static /* synthetic */ void d(View.OnClickListener onClickListener, View view) {
        DefaultView.h(onClickListener, view);
    }

    public static /* synthetic */ void e(View.OnClickListener onClickListener, View view) {
        DefaultView.g(onClickListener, view);
    }

    public static /* synthetic */ void f(View.OnClickListener onClickListener, View view) {
        DefaultView.i(onClickListener, view);
    }

    private static final void g(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private static final void h(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private static final void i(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private final void j(boolean n8, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        int n9 = 8;
        n8 = n8 != 0 ? 0 : n9;
        this.setDefaultImageViewVisibility(n8);
        n8 = bl ? 0 : n9;
        this.setTitleViewVisibility(n8);
        n8 = bl2 ? 0 : n9;
        this.setBtnLayoutVisibility(n8);
        n8 = bl3 ? 0 : n9;
        this.setDescViewVisibility(n8);
        if (bl4) {
            n9 = 0;
        }
        this.setTipOperationVisibility(n9);
    }

    static /* synthetic */ void k(DefaultView defaultView, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, int n8, Object object) {
        int n9 = n8 & 1;
        boolean bl6 = true;
        if (n9 != 0) {
            bl = bl6;
        }
        if ((n9 = n8 & 2) != 0) {
            bl2 = bl6;
        }
        if ((n9 = n8 & 4) != 0) {
            bl3 = bl6;
        }
        if ((n9 = n8 & 8) != 0) {
            bl4 = bl6;
        }
        if ((n8 &= 0x10) != 0) {
            bl5 = bl6;
        }
        defaultView.j(bl, bl2, bl3, bl4, bl5);
    }

    public final void setBtnBg(Drawable drawable2) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setBackground(drawable2);
        }
    }

    public final void setBtnClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.e;
        if (textView != null) {
            b b9 = new b(onClickListener);
            textView.setOnClickListener(b9);
        }
    }

    public final void setBtnLayoutVisibility(int n8) {
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            linearLayout.setVisibility(n8);
        }
    }

    public final void setBtnText(CharSequence charSequence) {
        Intrinsics.h(charSequence, "text");
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setBtnTextColor(int n8) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setTextColor(n8);
        }
    }

    public final void setBtnVisibility(int n8) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setVisibility(n8);
        }
    }

    public final void setDefaultImage(int n8) {
        TRImageView tRImageView = this.a;
        if (tRImageView != null) {
            tRImageView.setImageResource(n8);
        }
    }

    public final void setDefaultImageViewVisibility(int n8) {
        TRImageView tRImageView = this.a;
        if (tRImageView != null) {
            ((View)tRImageView).setVisibility(n8);
        }
    }

    public final void setDescText(CharSequence charSequence) {
        Intrinsics.h(charSequence, "text");
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setDescTextColor(int n8) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(n8);
        }
    }

    public final void setDescTextSize(float f9) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextSize(f9);
        }
    }

    public final void setDescViewVisibility(int n8) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility(n8);
        }
    }

    public final void setLeftBtnBg(Drawable drawable2) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setBackground(drawable2);
        }
    }

    public final void setLeftBtnClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.d;
        if (textView != null) {
            a a9 = new a(onClickListener);
            textView.setOnClickListener(a9);
        }
    }

    public final void setLeftBtnText(CharSequence charSequence) {
        Intrinsics.h(charSequence, "text");
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setLeftBtnTextColor(int n8) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(n8);
        }
    }

    public final void setLeftBtnVisibility(int n8) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(n8);
        }
    }

    public final void setStyle(DefaultView$DefaultViewStyle defaultView$DefaultViewStyle) {
        Intrinsics.h((Object)defaultView$DefaultViewStyle, "style");
        Object object = DefaultView$a.a;
        int n8 = defaultView$DefaultViewStyle.ordinal();
        int n9 = object[n8];
        float f9 = 14.0f;
        float f10 = 16.0f;
        String string2 = "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat.LayoutParams";
        ViewGroup.LayoutParams layoutParams = null;
        switch (n9) {
            default: {
                object = new NoWhenBranchMatchedException;
                ((NoWhenBranchMatchedException)object)();
                throw object;
            }
            case 12: {
                int n10 = 12;
                n8 = 0;
                Object var10_21 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n10, null);
                object = this.c;
                if (object != null) {
                    ((TextView)object).setTextSize(f9);
                }
                if ((object = this.c) != null) {
                    layoutParams = ((View)object).getLayoutParams();
                }
                Intrinsics.f(layoutParams, string2);
                layoutParams = (LinearLayoutCompat$a)layoutParams;
                ((LinearLayout.LayoutParams)layoutParams).bottomMargin = n9 = a0.a(f10);
                object = this.c;
                if (object == null) break;
                ((View)object).setLayoutParams(layoutParams);
                break;
            }
            case 11: {
                int n11 = 8;
                n8 = 0;
                Object var10_22 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n11, null);
                object = this.c;
                if (object == null) break;
                ((TextView)object).setTextSize(f9);
                break;
            }
            case 10: {
                int n12 = 9;
                n8 = 0;
                Object var10_23 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n12, null);
                object = this.c;
                if (object == null) break;
                ((TextView)object).setTextSize(f9);
                break;
            }
            case 9: {
                int n13 = 16;
                n8 = 0;
                Object var10_24 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n13, null);
                break;
            }
            case 8: {
                int n14 = 24;
                n8 = 0;
                Object var10_25 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n14, null);
                object = this.c;
                if (object != null) {
                    ((TextView)object).setTextSize(f9);
                }
                if ((object = this.c) != null) {
                    layoutParams = ((View)object).getLayoutParams();
                }
                Intrinsics.f(layoutParams, string2);
                layoutParams = (LinearLayoutCompat$a)layoutParams;
                ((LinearLayout.LayoutParams)layoutParams).bottomMargin = n9 = a0.a(f10);
                object = this.c;
                if (object == null) break;
                ((View)object).setLayoutParams(layoutParams);
                break;
            }
            case 7: {
                int n15 = 24;
                n8 = 0;
                Context context = null;
                int n16 = 0;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n15, null);
                object = this.c;
                if (object != null) {
                    context = this.getContext();
                    n16 = R$color.short_tv_text_03;
                    n8 = androidx.core.content.b.getColor(context, n16);
                    ((TextView)object).setTextColor(n8);
                }
                if ((object = this.c) != null) {
                    layoutParams = ((View)object).getLayoutParams();
                }
                Intrinsics.f(layoutParams, string2);
                layoutParams = (LinearLayoutCompat$a)layoutParams;
                ((LinearLayout.LayoutParams)layoutParams).bottomMargin = n9 = a0.a(f10);
                object = this.c;
                if (object == null) break;
                ((View)object).setLayoutParams(layoutParams);
                break;
            }
            case 6: {
                int n17 = 26;
                n8 = 0;
                Object var10_27 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n17, null);
                object = this.c;
                if (object != null) {
                    layoutParams = ((View)object).getLayoutParams();
                }
                Intrinsics.f(layoutParams, string2);
                layoutParams = (LinearLayoutCompat$a)layoutParams;
                ((LinearLayout.LayoutParams)layoutParams).bottomMargin = n9 = a0.a(f10);
                object = this.c;
                if (object == null) break;
                ((View)object).setLayoutParams(layoutParams);
                break;
            }
            case 5: {
                int n18 = 30;
                n8 = 0;
                Object var10_28 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n18, null);
                break;
            }
            case 4: {
                int n19 = 13;
                n8 = 0;
                Object var10_29 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n19, null);
                object = this.c;
                if (object == null) break;
                ((TextView)object).setTextSize(f9);
                break;
            }
            case 3: {
                int n20 = 25;
                n8 = 0;
                Context context = null;
                int n21 = 0;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n20, null);
                object = this.c;
                if (object != null) {
                    context = this.getContext();
                    n21 = R$color.short_tv_text_03;
                    n8 = androidx.core.content.b.getColor(context, n21);
                    ((TextView)object).setTextColor(n8);
                }
                if ((object = this.c) != null) {
                    layoutParams = ((View)object).getLayoutParams();
                }
                Intrinsics.f(layoutParams, string2);
                layoutParams = (LinearLayoutCompat$a)layoutParams;
                ((LinearLayout.LayoutParams)layoutParams).bottomMargin = n9 = a0.a(f10);
                object = this.c;
                if (object == null) break;
                ((View)object).setLayoutParams(layoutParams);
                break;
            }
            case 2: {
                int n22 = 27;
                n8 = 0;
                Object var10_31 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n22, null);
                object = this.c;
                if (object != null) {
                    layoutParams = ((View)object).getLayoutParams();
                }
                Intrinsics.f(layoutParams, string2);
                layoutParams = (LinearLayoutCompat$a)layoutParams;
                ((LinearLayout.LayoutParams)layoutParams).bottomMargin = n9 = a0.a(f10);
                object = this.c;
                if (object == null) break;
                ((View)object).setLayoutParams(layoutParams);
                break;
            }
            case 1: {
                int n23 = 31;
                n8 = 0;
                Object var10_32 = null;
                boolean bl = false;
                object = this;
                DefaultView.k(this, false, false, false, false, false, n23, null);
            }
        }
    }

    public final void setTipOperationClickListener(View.OnClickListener onClickListener) {
        LinearLayoutCompat linearLayoutCompat = this.h;
        if (linearLayoutCompat != null) {
            c c9 = new c(onClickListener);
            linearLayoutCompat.setOnClickListener(c9);
        }
    }

    public final void setTipOperationText(CharSequence charSequence) {
        Intrinsics.h(charSequence, "text");
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setTipOperationVisibility(int n8) {
        LinearLayoutCompat linearLayoutCompat = this.h;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(n8);
        }
    }

    public final void setTipTextColor(int n8) {
        TextView textView = this.g;
        if (textView != null) {
            textView.setTextColor(n8);
        }
    }

    public final void setTitleText(CharSequence charSequence) {
        Intrinsics.h(charSequence, "text");
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setTitleTextColor(int n8) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(n8);
        }
    }

    public final void setTitleViewVisibility(int n8) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setVisibility(n8);
        }
    }
}

