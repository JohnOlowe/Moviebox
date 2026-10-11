/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.intercept.h0;
import go.a;
import go.b;
import jg.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LongVodResolutionMemberView
extends FrameLayout {
    private GradientTextView a;
    private ImageView b;

    public LongVodResolutionMemberView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public LongVodResolutionMemberView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object = LayoutInflater.from((Context)object);
        int n8 = R$layout.long_vod_resolution_member_layout;
        object = ((LayoutInflater)object).inflate(n8, (ViewGroup)this, false);
        n8 = R$id.gradientTextView;
        object2 = ((View)object).findViewById(n8);
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.baseui.widget.GradientTextView");
        this.a = object2 = (GradientTextView)object2;
        n8 = R$id.ivMember;
        object2 = ((View)object).findViewById(n8);
        Intrinsics.f(object2, "null cannot be cast to non-null type android.widget.ImageView");
        this.b = object2 = (ImageView)object2;
        this.addView((View)object);
    }

    public /* synthetic */ LongVodResolutionMemberView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void setConfig(b object, a object2) {
        Intrinsics.h(object, "config");
        GradientTextView gradientTextView = this.a;
        if (gradientTextView != null) {
            int n8;
            int n10;
            Object object3;
            int n11 = 17;
            gradientTextView.setGravity(n11);
            Object object4 = this.b;
            if (object4 != null) {
                Subject subject;
                object3 = h0.a;
                if (object2 != null) {
                    subject = ((a)object2).m();
                } else {
                    n10 = 0;
                    subject = null;
                }
                String string2 = ((b)object).d();
                boolean n9 = ((h0)object3).e(subject, string2);
                c.j((View)object4, n9);
            }
            if ((n11 = (int)(((b)object).e() ? 1 : 0)) != 0) {
                this.setGradientColorsV2((b)object, (a)object2);
            } else {
                object2 = Utils.a();
                n11 = R$color.white;
                n8 = androidx.core.content.b.getColor((Context)object2, n11);
                object4 = Utils.a();
                int n9 = R$color.white;
                n11 = androidx.core.content.b.getColor((Context)object4, n9);
                object3 = Utils.a();
                n10 = R$color.white;
                int n12 = androidx.core.content.b.getColor((Context)object3, n10);
                gradientTextView.setGradientColors(n8, n11, n12);
            }
            n8 = 1098907648;
            float f9 = 16.0f;
            gradientTextView.setTextSize(f9);
            object2 = gradientTextView.getContext();
            object4 = "getContext(...)";
            Intrinsics.g(object2, (String)object4);
            object2 = jg.a.c((Context)object2);
            gradientTextView.setTypeface((Typeface)object2);
            object = ((b)object).d();
            gradientTextView.setText((CharSequence)object);
        }
    }

    public final void setGradientColorsV2(b object, a object2) {
        int n8;
        Intrinsics.h(object, "config");
        Object object3 = h0.a;
        if (object2 != null) {
            object2 = ((a)object2).m();
        } else {
            n8 = 0;
            object2 = null;
        }
        object = ((b)object).d();
        boolean bl = ((h0)object3).e((Subject)object2, (String)object);
        if (bl) {
            object = this.a;
            if (object != null) {
                object2 = "#FED47D";
                int n9 = Color.parseColor((String)object2);
                n8 = Color.parseColor((String)object2);
                String string2 = "#FEBD3C";
                int n10 = Color.parseColor(string2);
                ((GradientTextView)object).setGradientColors(n9, n8, n10);
            }
        } else {
            object = this.a;
            if (object != null) {
                object2 = Utils.a();
                int n11 = R$color.brand_new_gradient_start;
                n8 = androidx.core.content.b.getColor((Context)object2, n11);
                object3 = Utils.a();
                int n12 = R$color.brand_new_gradient_center;
                n11 = androidx.core.content.b.getColor((Context)object3, n12);
                Application application = Utils.a();
                int n13 = R$color.brand_new_gradient_end;
                n12 = androidx.core.content.b.getColor(application, n13);
                ((GradientTextView)object).setGradientColors(n8, n11, n12);
            }
        }
    }

    public final void setTextColor(int n8) {
        GradientTextView gradientTextView = this.a;
        if (gradientTextView != null) {
            gradientTextView.setTextColor(n8);
        }
    }
}

