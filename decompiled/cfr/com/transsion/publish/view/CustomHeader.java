/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.h;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.TnTextView;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$styleable;
import kotlin.jvm.internal.Intrinsics;

public final class CustomHeader
extends RelativeLayout {
    private final ImageView a;
    private final TnTextView b;
    private final ImageView c;
    private final TnTextView d;

    public CustomHeader(Context object, AttributeSet object2) {
        int n8;
        int n9;
        String string2;
        String string3;
        int n10;
        Object object3;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        Object object4 = LayoutInflater.from((Context)object);
        int n11 = R$layout.common_layout_header;
        int n12 = 1;
        ((LayoutInflater)object4).inflate(n11, (ViewGroup)this, n12 != 0);
        int n13 = R$id.iv_back;
        object4 = this.findViewById(n13);
        Object object5 = "findViewById(...)";
        Intrinsics.g(object4, (String)object5);
        this.a = object4 = (ImageView)object4;
        n13 = R$id.tv_title;
        object4 = this.findViewById(n13);
        Intrinsics.g(object4, (String)object5);
        this.b = object4 = (TnTextView)object4;
        n13 = R$id.iv_search;
        object4 = this.findViewById(n13);
        Intrinsics.g(object4, (String)object5);
        this.c = object4 = (ImageView)object4;
        n13 = R$id.tv_edit;
        object4 = this.findViewById(n13);
        Intrinsics.g(object4, (String)object5);
        this.d = object4 = (TnTextView)object4;
        n13 = 0;
        object4 = null;
        if (object2 != null) {
            n11 = object2.getAttributeCount();
            object3 = null;
            for (n10 = 0; n10 < n11; ++n10) {
                string3 = object2.getAttributeName(n10);
                n9 = Intrinsics.c(string3, string2 = "titleValue");
                if (n9 == 0) continue;
                n11 = object2.getAttributeResourceValue(n10, 0);
                break;
            }
        } else {
            n11 = 0;
            object5 = null;
        }
        object3 = R$styleable.CustomHeader;
        object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object3);
        object3 = "obtainStyledAttributes(...)";
        Intrinsics.g(object, (String)object3);
        if (n11 != 0) {
            object3 = this.b;
            ((TnTextView)object3).setTextById(n11);
        }
        if (object2 != null) {
            n11 = object2.getAttributeCount();
            object3 = null;
            for (n10 = 0; n10 < n11; ++n10) {
                string3 = object2.getAttributeName(n10);
                n9 = Intrinsics.c(string3, string2 = "rightValue");
                if (n9 == 0) continue;
                n8 = object2.getAttributeResourceValue(n10, 0);
                break;
            }
        } else {
            n8 = 0;
            object2 = null;
        }
        object5 = this.d;
        n10 = h.a(R$color.cl01);
        ((TextView)object5).setTextColor(n10);
        object5 = this.d;
        object3 = Typeface.DEFAULT_BOLD;
        ((TextView)object5).setTypeface((Typeface)object3);
        if (n8 != 0) {
            object5 = this.d;
            ((TnTextView)object5).setTextById(n8);
        }
        n8 = R$styleable.CustomHeader_showSearch;
        n8 = ((TypedArray)object).getBoolean(n8, false) ? 1 : 0;
        n11 = R$styleable.CustomHeader_showEdit;
        n11 = ((TypedArray)object).getBoolean(n11, false) ? 1 : 0;
        object3 = this.c;
        n9 = 8;
        if (n8 != 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = n9;
        }
        ((ImageView)object3).setVisibility(n8);
        object2 = this.d;
        if (n11 == 0) {
            n13 = n9;
        }
        ((View)object2).setVisibility(n13);
        n8 = R$styleable.CustomHeader_isBack;
        n8 = ((TypedArray)object).getBoolean(n8, n12 != 0) ? 1 : 0;
        object4 = this.a;
        n8 = n8 == n12 ? R$mipmap.libui_ic_back_black : R$mipmap.libui_ic_back_black;
        ((ImageView)object4).setImageResource(n8);
        ((TypedArray)object).recycle();
    }

    public final void onSearchClick(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public final void setOnBackClick(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    public final void setOnEditClick(View.OnClickListener onClickListener) {
        this.d.setOnClickListener(onClickListener);
    }

    public final void setTitle(String string2) {
        this.b.setText(string2);
    }
}

