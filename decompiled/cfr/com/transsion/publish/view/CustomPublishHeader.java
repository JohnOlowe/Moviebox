/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.TnTextView;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.Intrinsics;

public final class CustomPublishHeader
extends RelativeLayout {
    private final ImageView a;
    private final TnTextView b;
    private final AppCompatTextView c;
    private final ShapeableImageView d;

    public CustomPublishHeader(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object = LayoutInflater.from((Context)object);
        int n8 = R$layout.publish_layout_header;
        ((LayoutInflater)object).inflate(n8, (ViewGroup)this, true);
        int n9 = R$id.iv_back;
        object = this.findViewById(n9);
        object2 = "findViewById(...)";
        Intrinsics.g(object, (String)object2);
        this.a = object = (ImageView)object;
        n9 = R$id.tv_title;
        object = this.findViewById(n9);
        Intrinsics.g(object, (String)object2);
        this.b = object = (TnTextView)object;
        n9 = R$id.tv_publish;
        object = this.findViewById(n9);
        Intrinsics.g(object, (String)object2);
        this.c = object = (AppCompatTextView)object;
        n9 = R$id.iv_title_image;
        object = this.findViewById(n9);
        Intrinsics.g(object, (String)object2);
        this.d = object = (ShapeableImageView)object;
    }

    public final void onSearchClick(View.OnClickListener onClickListener) {
    }

    public final void setHeader(String object, String object2) {
        Object object3 = this.b;
        ((TextView)object3).setText((CharSequence)object);
        if (object2 != null) {
            ((View)this.d).setVisibility(0);
            object = f.a;
            object3 = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object3, string2);
            object = ((f$a)object).m((Context)object3).g((String)object2);
            object2 = this.d;
            ((f$b)object).d((ImageView)object2);
        }
    }

    public final void setOnBackClick(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    public final void setOnEditClick(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public final void setPostEnable(boolean bl) {
        ((View)this.c).setEnabled(bl);
    }

    public final void setTitle(String string2) {
        this.b.setText(string2);
    }
}

