/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv.base.widget.TnTextView;
import kotlin.jvm.internal.Intrinsics;
import sr.s;

public final class ShortTvTitleLayout
extends ConstraintLayout {
    private ConstraintLayout a;
    private ImageView b;
    private TnTextView c;
    private TextView d;
    private ImageView e;
    private View f;
    private View g;

    public ShortTvTitleLayout(Context object, AttributeSet object2) {
        float f9;
        int n8;
        int n9;
        String string2;
        int n10;
        int n11;
        float f10;
        int n12;
        int n13;
        int n14;
        int n15;
        int n16;
        int n17;
        Object object3;
        Object object4;
        block12: {
            Intrinsics.h(object, "context");
            Intrinsics.h(object2, "attrs");
            super((Context)object, (AttributeSet)object2);
            object4 = R$styleable.ShortTvTitleLayout;
            object4 = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object4);
            object3 = "obtainStyledAttributes(...)";
            Intrinsics.g(object4, (String)object3);
            n17 = R$styleable.ShortTvTitleLayout_titleBackgroundColor;
            n16 = R$color.short_tv_white;
            n16 = androidx.core.content.b.getColor((Context)object, n16);
            n17 = ((TypedArray)object4).getColor(n17, n16);
            n16 = R$styleable.ShortTvTitleLayout_backIconRes;
            n15 = R$mipmap.short_tv_libui_ic_back_black;
            n16 = ((TypedArray)object4).getResourceId(n16, n15);
            n15 = R$styleable.ShortTvTitleLayout_isShowBack;
            n14 = 1;
            n15 = ((TypedArray)object4).getBoolean(n15, n14 != 0) ? 1 : 0;
            n13 = R$styleable.ShortTvTitleLayout_titleTextColor;
            n12 = R$color.short_tv_white;
            n12 = androidx.core.content.b.getColor((Context)object, n12);
            n13 = ((TypedArray)object4).getColor(n13, n12);
            n12 = R$styleable.ShortTvTitleLayout_titleTextSize;
            f10 = 16.0f;
            n11 = a0.d(f10);
            n12 = ((TypedArray)object4).getDimensionPixelSize(n12, n11);
            n11 = R$styleable.ShortTvTitleLayout_titleText;
            ((TypedArray)object4).getString(n11);
            n11 = R$styleable.ShortTvTitleLayout_titleText;
            ((TypedArray)object4).getIndex(n11);
            n11 = object2.getAttributeCount();
            for (n10 = 0; n10 < n11; ++n10) {
                String string3 = object2.getAttributeName(n10);
                n9 = Intrinsics.c(string3, string2 = "titleText");
                if (n9 == 0) continue;
                n8 = object2.getAttributeResourceValue(n10, 0);
                break block12;
            }
            n8 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        n11 = R$styleable.ShortTvTitleLayout_showLine;
        n11 = ((TypedArray)object4).getBoolean(n11, n14 != 0) ? 1 : 0;
        n10 = R$styleable.ShortTvTitleLayout_menuRes;
        n10 = ((TypedArray)object4).getResourceId(n10, 17301555);
        n9 = R$styleable.ShortTvTitleLayout_ShortTvTitleGravity;
        n9 = ((TypedArray)object4).getInteger(n9, 0);
        ((TypedArray)object4).recycle();
        object4 = LayoutInflater.from((Context)object);
        int n18 = R$layout.short_tv_libui_layout_title;
        ((LayoutInflater)object4).inflate(n18, (ViewGroup)this, n14 != 0);
        int n19 = R$id.cl_titleBar;
        this.a = object4 = (ConstraintLayout)this.findViewById(n19);
        n19 = R$id.iv_back;
        this.b = object4 = (ImageView)this.findViewById(n19);
        n19 = R$id.tv_titleText;
        this.c = object4 = (TnTextView)this.findViewById(n19);
        n19 = R$id.tv_menu;
        this.d = object4 = (TextView)this.findViewById(n19);
        n19 = R$id.iv_menu;
        this.e = object4 = (ImageView)this.findViewById(n19);
        n19 = R$id.view_red;
        object4 = this.findViewById(n19);
        this.f = object4;
        n19 = R$id.view_line;
        object4 = this.findViewById(n19);
        this.g = object4;
        n18 = 8;
        float f11 = 1.1E-44f;
        if (object4 != null) {
            if (n11 != 0) {
                n11 = 0;
                f10 = 0.0f;
            } else {
                n11 = n18;
                f10 = f11;
            }
            ((View)object4).setVisibility(n11);
        }
        if ((object4 = (Object)this.e) != null) {
            ((ImageView)object4).setImageResource(n10);
        }
        if ((object4 = this.a) != null) {
            ((View)object4).setBackgroundColor(n17);
        }
        if ((object4 = this.b) != null) {
            if (n15 != 0) {
                n18 = 0;
                string2 = null;
                f11 = 0.0f;
            }
            ((ImageView)object4).setVisibility(n18);
            ((ImageView)object4).setImageResource(n16);
            object3 = new s((Context)object);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object4 = this.c) != null) {
            ((TextView)object4).setTextColor(n13);
            float f12 = n12;
            ((AppCompatTextView)object4).setTextSize(0, f12);
            ((TnTextView)object4).setTextById(n8);
            ((View)object4).setSelected(n14 != 0);
            object2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            if (n9 != 0) {
                if (n9 == n14) {
                    object3 = ((View)object4).getLayoutParams();
                    Intrinsics.f(object3, (String)object2);
                    object3 = (ConstraintLayout$b)object3;
                    ((ConstraintLayout$b)object3).u = -1;
                    n8 = 0x42400000;
                    f9 = 48.0f;
                    int n20 = this.i((Context)object, f9);
                    ((ViewGroup.MarginLayoutParams)object3).setMarginStart(n20);
                    ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object3);
                }
            } else {
                object = ((View)object4).getLayoutParams();
                Intrinsics.f(object, (String)object2);
                object = (ConstraintLayout$b)object;
                ((ConstraintLayout$b)object).v = 0;
                ((ViewGroup.MarginLayoutParams)object).setMarginStart(0);
                ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object);
            }
        }
    }

    public static /* synthetic */ void h(Context context, View view) {
        ShortTvTitleLayout.j(context, view);
    }

    private final int i(Context context, float f9) {
        float f10 = context.getResources().getDisplayMetrics().density;
        return (int)(f9 * f10 + 0.5f);
    }

    private static final void j(Context context, View view) {
        Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity)context).onBackPressed();
    }

    public final ImageView getRightImageView() {
        return this.e;
    }

    public final TnTextView getTitleView() {
        return this.c;
    }

    public final void goneRightViewLayout() {
        View view = this.d;
        int n8 = 8;
        if (view != null) {
            view.setVisibility(n8);
        }
        if ((view = this.e) != null) {
            ((ImageView)view).setVisibility(n8);
        }
    }

    public final ShortTvTitleLayout setBackIcon(int n8) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageResource(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setBackVisible(boolean n8) {
        ImageView imageView = this.b;
        if (imageView != null) {
            n8 = n8 != 0 ? 0 : 8;
            imageView.setVisibility(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setLeftOnclick(View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, "l");
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        return this;
    }

    public final ShortTvTitleLayout setRedViewVisible(boolean n8) {
        View view = this.f;
        if (view != null) {
            n8 = n8 != 0 ? 0 : 8;
            view.setVisibility(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightTextSize(float f9) {
        View view = this.e;
        if (view != null) {
            int n8 = 8;
            ((ImageView)view).setVisibility(n8);
        }
        if ((view = this.d) != null) {
            ((TextView)view).setTextSize(f9);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(int n8) {
        int n9;
        View view = this.d;
        if (view != null) {
            n9 = 8;
            view.setVisibility(n9);
        }
        if ((view = this.e) != null) {
            n9 = 0;
            ((ImageView)view).setVisibility(0);
            ((ImageView)view).setImageResource(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(int n8, View.OnClickListener onClickListener) {
        int n9;
        Intrinsics.h(onClickListener, "onClickListener");
        View view = this.d;
        if (view != null) {
            n9 = 8;
            view.setVisibility(n9);
        }
        if ((view = this.e) != null) {
            n9 = 0;
            ((ImageView)view).setVisibility(0);
            ((ImageView)view).setImageResource(n8);
            view.setOnClickListener(onClickListener);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, "onClickListener");
        View view = this.d;
        if (view != null) {
            int n8 = 8;
            view.setVisibility(n8);
        }
        if ((view = this.e) != null) {
            view.setOnClickListener(onClickListener);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(String string2) {
        Intrinsics.h(string2, "text");
        ImageView imageView = this.e;
        if (imageView != null) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(string2);
            }
            int n8 = 8;
            imageView.setVisibility(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(String string2, int n8, View.OnClickListener onClickListener) {
        Intrinsics.h(string2, "text");
        Intrinsics.h(onClickListener, "onClickListener");
        ImageView imageView = this.e;
        if (imageView != null) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(string2);
                textView.setTextColor(n8);
                textView.setOnClickListener(onClickListener);
            }
            int n9 = 8;
            imageView.setVisibility(n9);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(String string2, View.OnClickListener onClickListener) {
        int n8;
        Intrinsics.h(string2, "text");
        Intrinsics.h(onClickListener, "onClickListener");
        View view = this.e;
        if (view != null) {
            n8 = 8;
            ((ImageView)view).setVisibility(n8);
        }
        if ((view = this.d) != null) {
            n8 = 0;
            view.setVisibility(0);
            ((TextView)view).setText(string2);
            view.setOnClickListener(onClickListener);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightViewBackground(int n8) {
        int n9;
        View view = this.e;
        if (view != null) {
            n9 = 8;
            ((ImageView)view).setVisibility(n9);
        }
        if ((view = this.d) != null) {
            n9 = 0;
            view.setVisibility(0);
            view.setBackgroundColor(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightViewColor(int n8) {
        ImageView imageView = this.e;
        if (imageView != null) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(n8);
            }
            n8 = 8;
            imageView.setVisibility(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleBackgroundColor(int n8) {
        ConstraintLayout constraintLayout = this.a;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleText(int n8) {
        TnTextView tnTextView = this.c;
        if (tnTextView != null) {
            tnTextView.setTextById(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleText(String string2) {
        Intrinsics.h(string2, "titleText");
        TnTextView tnTextView = this.c;
        if (tnTextView != null) {
            tnTextView.setTextWithString(string2);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleTextColor(int n8) {
        TnTextView tnTextView = this.c;
        if (tnTextView != null) {
            tnTextView.setTextColor(n8);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleTextSize(int n8) {
        TnTextView tnTextView = this.c;
        if (tnTextView != null) {
            float f9 = n8;
            tnTextView.setTextSize(0, f9);
        }
        return this;
    }

    public final ShortTvTitleLayout setViewLineVisible(boolean n8) {
        View view = this.g;
        if (view != null) {
            n8 = n8 != 0 ? 0 : 8;
            view.setVisibility(n8);
        }
        return this;
    }
}

