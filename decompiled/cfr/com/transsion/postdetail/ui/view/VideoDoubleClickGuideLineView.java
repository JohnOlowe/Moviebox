/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.b;
import com.blankj.utilcode.util.i;
import com.tn.lib.widget.R$color;
import kotlin.jvm.internal.Intrinsics;

public final class VideoDoubleClickGuideLineView
extends View {
    private final Paint a;
    private final Path b;

    public VideoDoubleClickGuideLineView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.a = object = new Paint(1);
        this.b = object = new Path();
        this.a(null, 0, 0);
    }

    public VideoDoubleClickGuideLineView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        this.a = object = new Paint(1);
        this.b = object = new Path();
        this.a(attributeSet, 0, 0);
    }

    public VideoDoubleClickGuideLineView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = object = new Paint(1);
        this.b = object = new Path();
        this.a(attributeSet, n8, 0);
    }

    public VideoDoubleClickGuideLineView(Context object, AttributeSet attributeSet, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8, n9);
        this.a = object = new Paint(1);
        this.b = object = new Path();
        this.a(attributeSet, n8, n9);
    }

    private final void a(AttributeSet object, int n8, int n9) {
        object = this.a;
        n8 = 1;
        ((Paint)object).setAntiAlias(n8 != 0);
        object = this.a;
        Object object2 = this.getContext();
        int n10 = R$color.white_50;
        n9 = androidx.core.content.b.getColor((Context)object2, n10);
        ((Paint)object).setColor(n9);
        object = this.a;
        object2 = Paint.Style.STROKE;
        ((Paint)object).setStyle((Paint.Style)((Object)object2));
        float f9 = i.e(4.0f);
        object2 = this.a;
        float f10 = i.e(1.0f);
        ((Paint)object2).setStrokeWidth(f10);
        object2 = this.a;
        float[] fArray = new float[2];
        fArray[0] = f9;
        fArray[n8] = f9;
        DashPathEffect dashPathEffect = new DashPathEffect(fArray, 0.0f);
        ((Paint)object2).setPathEffect(dashPathEffect);
    }

    protected void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        this.b.reset();
        this.b.moveTo(0.0f, 0.0f);
        Path path = this.b;
        float f9 = i.e(1.0f);
        float f10 = this.getHeight();
        path.lineTo(f9, f10);
        path = this.b;
        Paint paint = this.a;
        canvas.drawPath(path, paint);
    }
}

