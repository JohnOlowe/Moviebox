package com.transsion.baseui.widget;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: source */
public class i extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    private float f52842a;

    /* renamed from: b  reason: collision with root package name */
    private int f52843b = 0;

    public i(float f11) {
        this.f52842a = f11;
    }

    public void getOutline(View view, Outline outline) {
        Rect rect;
        view.getGlobalVisibleRect(new Rect());
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = this.f52843b;
        if (i11 == 1) {
            rect = new Rect(0, 0, (int) Math.ceil((double) (((float) measuredWidth) + (this.f52842a * 2.0f))), measuredHeight);
        } else if (i11 == 2) {
            rect = new Rect((int) Math.floor((double) (this.f52842a * -2.0f)), 0, measuredWidth, measuredHeight);
        } else if (i11 == 3) {
            rect = new Rect(0, 0, measuredWidth, (int) Math.ceil((double) (((float) measuredHeight) + (this.f52842a * 2.0f))));
        } else if (i11 == 4) {
            rect = new Rect(0, (int) Math.floor((double) (this.f52842a * -2.0f)), measuredWidth, measuredHeight);
        } else {
            rect = new Rect(0, 0, measuredWidth, measuredHeight);
        }
        outline.setRoundRect(rect, this.f52842a);
    }
}
