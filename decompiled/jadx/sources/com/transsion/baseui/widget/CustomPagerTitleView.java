package com.transsion.baseui.widget;

import android.content.Context;
import android.text.TextPaint;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import jg.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/transsion/baseui/widget/CustomPagerTitleView;", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/titles/ColorTransitionPagerTitleView;", "Landroid/content/Context;", "context", "", "gravi", "padding", "<init>", "(Landroid/content/Context;II)V", "(Landroid/content/Context;)V", "", "textSize", "", "setSelectTextSize", "(F)V", "index", "totalCount", "onSelected", "(II)V", "onDeselected", "c", "I", "mPadding", "d", "F", "selectTextSize", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CustomPagerTitleView extends ColorTransitionPagerTitleView {
    public static final int $stable = 8;

    /* renamed from: c  reason: collision with root package name */
    private int f1699c;

    /* renamed from: d  reason: collision with root package name */
    private float f1700d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CustomPagerTitleView(Context context, int i11, int i12) {
        super(context);
        Intrinsics.h(context, "context");
        this.f1700d = 16.0f;
        setNormalColor(b.getColor(context, R$color.text_02));
        setSelectedColor(b.getColor(context, R$color.text_01));
        setGravity(i11);
        getPaint().setTypeface(a.a(context));
        this.f1699c = i12;
        setPadding(i12, 0, i12, 0);
    }

    public void onDeselected(int i11, int i12) {
        super.onDeselected(i11, i12);
        TextPaint paint = getPaint();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        paint.setTypeface(a.d(context));
        setTextSize(2, 14.0f);
        int i13 = this.f1699c;
        setPadding(i13, 0, i13, 0);
    }

    public void onSelected(int i11, int i12) {
        super.onSelected(i11, i12);
        TextPaint paint = getPaint();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        paint.setTypeface(a.a(context));
        setTextSize(2, this.f1700d);
        int i13 = this.f1699c;
        setPadding(i13 - 2, 0, i13 - 2, 0);
    }

    public final void setSelectTextSize(float f11) {
        this.f1700d = f11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public CustomPagerTitleView(Context context) {
        this(context, 17, 0);
        Intrinsics.h(context, "context");
    }
}
