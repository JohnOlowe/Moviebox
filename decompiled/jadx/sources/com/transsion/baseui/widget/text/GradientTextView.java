package com.transsion.baseui.widget.text;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.R$color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/transsion/baseui/widget/text/GradientTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "changed", "", "left", "top", "right", "bottom", "", "onLayout", "(ZIIII)V", "Landroid/graphics/Shader;", "a", "Landroid/graphics/Shader;", "shader", "", "b", "F", "preWidth", "c", "Z", "getEnableGradientColor", "()Z", "setEnableGradientColor", "(Z)V", "enableGradientColor", "", "d", "[I", "getGradientColors", "()[I", "setGradientColors", "([I)V", "gradientColors", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class GradientTextView extends AppCompatTextView {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private Shader f52912a;

    /* renamed from: b  reason: collision with root package name */
    private float f52913b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f52914c = true;

    /* renamed from: d  reason: collision with root package name */
    private int[] f52915d = {b.getColor(Utils.a(), R$color.brand_new_gradient_start), b.getColor(Utils.a(), R$color.brand_new_gradient_center), b.getColor(Utils.a(), R$color.brand_new_gradient_end)};

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GradientTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
    }

    public final boolean getEnableGradientColor() {
        return this.f52914c;
    }

    public final int[] getGradientColors() {
        return this.f52915d;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        super.onLayout(z10, i11, i12, i13, i14);
        if (this.f52914c) {
            float measureText = getPaint().measureText(getText().toString());
            if (this.f52912a == null || this.f52913b != measureText) {
                this.f52912a = new LinearGradient(0.0f, 0.0f, measureText, 0.0f, this.f52915d, (float[]) null, Shader.TileMode.CLAMP);
            }
            getPaint().setShader(this.f52912a);
        }
    }

    public final void setEnableGradientColor(boolean z10) {
        this.f52914c = z10;
    }

    public final void setGradientColors(int[] iArr) {
        Intrinsics.h(iArr, "<set-?>");
        this.f52915d = iArr;
    }
}
