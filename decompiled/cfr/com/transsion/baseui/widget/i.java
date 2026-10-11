/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

public class i
extends ViewOutlineProvider {
    private float a;
    private int b = 0;

    public i(float f9) {
        this.a = f9;
    }

    public void getOutline(View view, Outline outline) {
        float f9;
        Rect rect;
        Rect rect2 = new Rect();
        view.getGlobalVisibleRect(rect2);
        int n8 = view.getMeasuredWidth();
        int n9 = view.getMeasuredHeight();
        int n10 = this.b;
        int n11 = 1;
        float f10 = Float.MIN_VALUE;
        float f11 = 2.0f;
        if (n10 == n11) {
            float f12 = n8;
            f10 = this.a * f11;
            double d9 = Math.ceil(f12 += f10);
            n8 = (int)d9;
            rect = new Rect(0, 0, n8, n9);
        } else {
            n11 = 2;
            f10 = 2.8E-45f;
            float f13 = -2.0f;
            if (n10 == n11) {
                f10 = this.a * f13;
                double d10 = Math.floor(f10);
                n11 = (int)d10;
                rect = new Rect(n11, 0, n8, n9);
            } else {
                n11 = 3;
                f10 = 4.2E-45f;
                if (n10 == n11) {
                    f9 = n9;
                    f10 = this.a * f11;
                    double d11 = Math.ceil(f9 += f10);
                    n9 = (int)d11;
                    rect = new Rect(0, 0, n8, n9);
                } else {
                    n11 = 4;
                    f10 = 5.6E-45f;
                    if (n10 == n11) {
                        f10 = this.a * f13;
                        double d12 = Math.floor(f10);
                        n11 = (int)d12;
                        rect = new Rect(0, n11, n8, n9);
                    } else {
                        rect = new Rect(0, 0, n8, n9);
                    }
                }
            }
        }
        f9 = this.a;
        outline.setRoundRect(rect, f9);
    }
}

