/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.country.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import com.transsnet.login.R$dimen;
import com.transsnet.login.country.widget.SideBar$a;
import java.util.List;

public class SideBar
extends View {
    private List a;
    private TextPaint b;
    private int c;
    private SideBar$a d;
    private float e;
    private int f;
    private int g;
    private float h;

    public SideBar(Context context) {
        float f9;
        int n8;
        context = context.getApplicationContext();
        super(context);
        this.c = n8 = -1;
        this.e = f9 = -1.0f;
        this.f = n8;
        this.g = n8;
        this.h = f9;
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        float f9;
        int n8;
        context = context.getApplicationContext();
        super(context, attributeSet);
        this.c = n8 = -1;
        this.e = f9 = -1.0f;
        this.f = n8;
        this.g = n8;
        this.h = f9;
        this.setBackgroundColor(0);
    }

    private void a(Canvas canvas) {
        boolean bl;
        float f9;
        int n8;
        Object object;
        int n9 = this.f;
        if (n9 < 0) {
            object = this.getContext().getResources();
            n8 = R$dimen.side_bar_txt_size;
            this.f = n9 = ((Resources)object).getDimensionPixelSize(n8);
            object = this.getContext();
            n8 = R$color.text_03;
            this.g = n9 = androidx.core.content.b.getColor((Context)object, n8);
            n9 = this.f;
            float f10 = n9;
            n8 = 1069547520;
            f9 = 1.5f;
            this.e = f10 *= f9;
        }
        object = this.a.iterator();
        n8 = 0;
        f9 = 0.0f;
        TextPaint textPaint = null;
        while (bl = object.hasNext()) {
            Object object2;
            String string2 = (String)object.next();
            TextPaint textPaint2 = this.b;
            float f11 = this.f;
            textPaint2.setTextSize(f11);
            textPaint2 = this.b;
            int n10 = 1;
            f11 = Float.MIN_VALUE;
            textPaint2.setAntiAlias(n10 != 0);
            textPaint2 = this.b;
            int n11 = this.g;
            textPaint2.setColor(n11);
            int n12 = this.c;
            if (n8 == n12) {
                textPaint2 = this.b;
                object2 = this.getContext();
                int n13 = R$color.text_01;
                n11 = androidx.core.content.b.getColor((Context)object2, n13);
                textPaint2.setColor(n11);
                textPaint2 = this.b;
                textPaint2.setFakeBoldText(n10 != 0);
            }
            float f12 = this.h;
            n10 = 0;
            f11 = 0.0f;
            float f13 = f12 - 0.0f;
            n12 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
            if (n12 < 0) {
                n12 = this.getWidth();
                f12 = (float)n12 * 1.0f;
                n10 = 0x40000000;
                f11 = 2.0f;
                f12 /= f11;
                object2 = this.b;
                float f14 = ((Paint)object2).measureText(string2) / f11;
                this.h = f12 -= f14;
            }
            f12 = this.e;
            n10 = n8 + 1;
            f9 = (float)n8 * f12 + f12;
            f12 = this.h;
            object2 = this.b;
            canvas.drawText(string2, f12, f9, (Paint)object2);
            textPaint = this.b;
            textPaint.reset();
            n8 = n10;
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int n8;
        Object object = this.a;
        if (object == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int n9 = motionEvent.getAction();
        motionEvent.getX();
        float f9 = motionEvent.getY();
        int n10 = this.c;
        float f10 = this.getHeight();
        f9 /= f10;
        f10 = this.a.size();
        int n11 = (int)(f9 *= f10);
        f10 = 0.0f;
        int n12 = 1;
        if (n9 != n12 && n9 != (n8 = 3)) {
            this.setBackgroundColor(0);
            if (n10 != n11 && n11 >= 0 && n11 < (n9 = (object = this.a).size())) {
                object = this.d;
                if (object != null) {
                    String string2 = (String)this.a.get(n11);
                    object.g(string2);
                }
                this.c = n11;
                this.invalidate();
            }
        } else {
            this.setBackgroundColor(0);
            this.invalidate();
        }
        return n12 != 0;
    }

    protected void onDraw(Canvas canvas) {
        boolean bl;
        super.onDraw(canvas);
        Object object = this.a;
        if (object != null && !(bl = object.isEmpty())) {
            object = this.b;
            if (object == null) {
                int n8 = 1;
                this.b = object = new TextPaint(n8);
            }
            this.a(canvas);
        }
    }

    public void setIndexs(List list2) {
        float f9;
        Object object;
        this.a = list2;
        int n8 = this.f;
        if (n8 < 0) {
            object = this.getContext().getResources();
            int n9 = R$dimen.side_bar_txt_size;
            this.f = n8 = ((Resources)object).getDimensionPixelSize(n9);
            object = this.getContext();
            n9 = R$color.text_03;
            this.g = n8 = androidx.core.content.b.getColor((Context)object, n9);
            n8 = this.f;
            float f10 = n8;
            n9 = 1069547520;
            f9 = 1.5f;
            this.e = f10 *= f9;
        }
        if (list2 != null) {
            int n10;
            object = this.getLayoutParams();
            f9 = this.e;
            float f11 = list2.size();
            ((ViewGroup.LayoutParams)object).height = n10 = (int)(f9 *= f11);
            this.setLayoutParams((ViewGroup.LayoutParams)object);
        }
        this.invalidate();
    }

    public void setScrollerListener(SideBar$a sideBar$a) {
        this.d = sideBar$a;
    }

    public void updateIndex(int n8) {
        this.c = n8;
        this.invalidate();
    }
}

