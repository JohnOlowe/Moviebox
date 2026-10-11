/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import kotlin.jvm.internal.Intrinsics;
import so.q0;

public final class AdCountDownView
extends LinearLayout {
    private q0 a;

    public AdCountDownView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public AdCountDownView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public AdCountDownView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from(this.getContext());
        int n9 = R$layout.view_ad_count_down_layout;
        this.a = object = q0.a(((LayoutInflater)object).inflate(n9, (ViewGroup)this));
    }

    public final q0 getBind() {
        return this.a;
    }

    public final void refreshCountDown(int n8) {
        Object object = IMemberApi.class;
        int n9 = 8;
        int n10 = 0;
        if (n8 < 0) {
            Object object2 = new Object[]{};
            if ((object2 = (IMemberApi)TheRouter.d(object, (Object[])object2)) != null) {
                n10 = object2.B();
            }
            if (n10 != 0) {
                object2 = this.a;
                if (object2 != null && (object2 = ((q0)object2).f) != null) {
                    ((View)object2).setVisibility(n9);
                }
                if ((object2 = this.a) != null && (object2 = ((q0)object2).e) != null) {
                    object = this.getContext();
                    n9 = R$string.post_count_down_get_ad_free;
                    object = ((Context)object).getString(n9);
                    ((TextView)object2).setText((CharSequence)object);
                }
            } else {
                object2 = this.a;
                if (object2 != null && (object2 = ((q0)object2).c) != null) {
                    ((View)object2).setVisibility(n9);
                }
            }
            if ((object2 = this.a) != null && (object2 = ((q0)object2).d) != null) {
                object = "";
                ((TextView)object2).setText((CharSequence)object);
            }
        } else {
            Object object3;
            boolean bl;
            Object[] objectArray = new Object[0];
            if ((object = (IMemberApi)TheRouter.d(object, objectArray)) != null) {
                bl = object.B();
            } else {
                bl = false;
                object = null;
            }
            if (bl) {
                object = this.a;
                if (object != null && (object = ((q0)object).f) != null) {
                    ((View)object).setVisibility(0);
                }
                if ((object = this.a) != null && (object = ((q0)object).e) != null) {
                    object3 = this.getContext();
                    n10 = R$string.post_count_down_get_ad_free;
                    object3 = ((Context)object3).getString(n10);
                    ((TextView)object).setText((CharSequence)object3);
                }
            } else {
                object = this.a;
                if (object != null && (object = ((q0)object).f) != null) {
                    ((View)object).setVisibility(n9);
                }
                if ((object = this.a) != null && (object = ((q0)object).e) != null) {
                    ((View)object).setVisibility(n9);
                }
                if ((object = this.a) != null && (object = ((q0)object).b) != null) {
                    ((ImageView)object).setVisibility(n9);
                }
            }
            if ((object = this.a) != null && (object = ((q0)object).d) != null) {
                object3 = new StringBuilder();
                ((StringBuilder)object3).append(n8);
                ((StringBuilder)object3).append("s");
                String string2 = ((StringBuilder)object3).toString();
                ((TextView)object).setText(string2);
            }
        }
    }

    public final void setBind(q0 q02) {
        this.a = q02;
    }
}

