/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget.text;

import android.app.Application;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.R$color;
import kotlin.jvm.internal.Intrinsics;

public final class GradientTextView
extends AppCompatTextView {
    public static final int $stable = 8;
    private Shader a;
    private float b;
    private boolean c;
    private int[] d;

    public GradientTextView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "attrs");
        super((Context)object, (AttributeSet)object2);
        this.c = true;
        object = Utils.a();
        int n8 = R$color.brand_new_gradient_start;
        int n9 = androidx.core.content.b.getColor((Context)object, n8);
        object2 = Utils.a();
        int n10 = R$color.brand_new_gradient_center;
        n8 = androidx.core.content.b.getColor((Context)object2, n10);
        Application application = Utils.a();
        int n11 = R$color.brand_new_gradient_end;
        n10 = androidx.core.content.b.getColor(application, n11);
        object = new int[]{n9, n8, n10};
        this.d = (int[])object;
    }

    public final boolean getEnableGradientColor() {
        return this.c;
    }

    public final int[] getGradientColors() {
        return this.d;
    }

    protected void onLayout(boolean bl, int n8, int n9, int n10, int n11) {
        float f9;
        float f10;
        super.onLayout(bl, n8, n9, n10, n11);
        bl = this.c;
        if (!bl) {
            return;
        }
        Object object = this.getPaint();
        Object object2 = ((Object)this.getText()).toString();
        float f11 = ((Paint)object).measureText((String)object2);
        object = this.a;
        if (object == null || (bl = (f10 = (f9 = this.b) - f11) == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1))) {
            int[] nArray = this.d;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.a = object = new LinearGradient(0.0f, 0.0f, f11, 0.0f, nArray, null, tileMode);
        }
        object = this.getPaint();
        object2 = this.a;
        ((Paint)object).setShader((Shader)object2);
    }

    public final void setEnableGradientColor(boolean bl) {
        this.c = bl;
    }

    public final void setGradientColors(int[] nArray) {
        Intrinsics.h(nArray, "<set-?>");
        this.d = nArray;
    }
}

