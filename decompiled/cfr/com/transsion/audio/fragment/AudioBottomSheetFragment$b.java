/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.i;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.audio.fragment.AudioBottomSheetFragment$b$a;
import com.transsion.baseui.widget.RoomSimplePagerTitleView;
import j00.a;
import j00.c;
import j00.d;
import kotlin.jvm.internal.Intrinsics;

public final class AudioBottomSheetFragment$b
extends a {
    final /* synthetic */ AudioBottomSheetFragment b;

    AudioBottomSheetFragment$b(AudioBottomSheetFragment audioBottomSheetFragment) {
        this.b = audioBottomSheetFragment;
    }

    public int a() {
        int n8;
        String[] stringArray = AudioBottomSheetFragment.w0(this.b);
        if (stringArray != null) {
            n8 = stringArray.length;
        } else {
            n8 = 0;
            stringArray = null;
        }
        return n8;
    }

    public c b(Context object) {
        object = AudioBottomSheetFragment.r0(this.b);
        if (object != null) {
            object = AudioBottomSheetFragment.r0(this.b);
            Object object2 = null;
            boolean bl = (object = object != null ? ((View)object).getParent() : null) instanceof ViewGroup;
            if (bl) {
                object2 = object;
                object2 = (ViewGroup)object;
            }
            if (object2 != null) {
                object = AudioBottomSheetFragment.r0(this.b);
                ((ViewGroup)object2).removeView((View)object);
            }
            object = AudioBottomSheetFragment.r0(this.b);
            Intrinsics.e(object);
            return object;
        }
        object = this.b;
        Object object3 = this.b.requireContext();
        Intrinsics.g(object3, "requireContext(...)");
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator((Context)object3);
        object3 = this.b;
        gradientLinePagerIndicator.setMode(2);
        float f9 = i.e(3.0f);
        gradientLinePagerIndicator.setLineHeight(f9);
        f9 = i.e(24.0f);
        gradientLinePagerIndicator.setLineWidth(f9);
        f9 = i.e(1.0f);
        gradientLinePagerIndicator.setRoundRadius(f9);
        Object object4 = new AccelerateInterpolator();
        gradientLinePagerIndicator.setStartInterpolator((Interpolator)object4);
        object4 = new DecelerateInterpolator(2.0f);
        gradientLinePagerIndicator.setEndInterpolator((Interpolator)object4);
        object4 = ((Fragment)object3).requireContext();
        int n8 = R$color.brand_gradient_start;
        int n9 = androidx.core.content.b.getColor((Context)object4, n8);
        Context context = ((Fragment)object3).requireContext();
        int n10 = R$color.brand_gradient_center;
        n8 = androidx.core.content.b.getColor(context, n10);
        object3 = ((Fragment)object3).requireContext();
        n10 = R$color.brand_gradient_end;
        int n11 = androidx.core.content.b.getColor((Context)object3, n10);
        gradientLinePagerIndicator.setColors(n9, n8, n11);
        AudioBottomSheetFragment.y0((AudioBottomSheetFragment)object, gradientLinePagerIndicator);
        object = AudioBottomSheetFragment.r0(this.b);
        Intrinsics.e(object);
        return object;
    }

    public d c(Context object, int n8) {
        object = AudioBottomSheetFragment.x0(this.b);
        object = object != null ? object[n8] : null;
        if (object != null) {
            String string2;
            String[] stringArray = ((View)object).getParent();
            String string3 = "null cannot be cast to non-null type android.view.ViewGroup";
            Intrinsics.f(stringArray, string3);
            ((ViewGroup)stringArray).removeView((View)object);
            stringArray = AudioBottomSheetFragment.w0(this.b);
            if (stringArray == null || (string2 = stringArray[n8]) == null) {
                string2 = "";
            }
            ((TextView)object).setText(string2);
            return object;
        }
        RoomSimplePagerTitleView[] roomSimplePagerTitleViewArray = this.b.requireContext();
        Intrinsics.g(roomSimplePagerTitleViewArray, "requireContext(...)");
        object = new RoomSimplePagerTitleView((Context)roomSimplePagerTitleViewArray);
        roomSimplePagerTitleViewArray = this.b;
        ((TextView)object).setSingleLine(false);
        Object object2 = AudioBottomSheetFragment.w0((AudioBottomSheetFragment)roomSimplePagerTitleViewArray);
        if (object2 != null) {
            object2 = object2[n8];
            ((TextView)object).setText((CharSequence)object2);
        }
        object2 = new AudioBottomSheetFragment$b$a((AudioBottomSheetFragment)roomSimplePagerTitleViewArray, n8);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        roomSimplePagerTitleViewArray = AudioBottomSheetFragment.x0(this.b);
        if (roomSimplePagerTitleViewArray != null) {
            roomSimplePagerTitleViewArray[n8] = object;
        }
        return object;
    }
}

