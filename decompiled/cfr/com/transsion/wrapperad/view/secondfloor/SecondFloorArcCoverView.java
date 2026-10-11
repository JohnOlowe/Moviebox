/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.secondfloor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.wrapperad.R$drawable;
import com.transsion.wrapperad.view.secondfloor.f;
import ey.e;
import jg.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SecondFloorArcCoverView
extends ConstraintLayout {
    private e a;
    private boolean b;

    public SecondFloorArcCoverView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public SecondFloorArcCoverView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public SecondFloorArcCoverView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = e.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
    }

    public /* synthetic */ SecondFloorArcCoverView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void h(SecondFloorArcCoverView secondFloorArcCoverView) {
        SecondFloorArcCoverView.i(secondFloorArcCoverView);
    }

    private static final void i(SecondFloorArcCoverView secondFloorArcCoverView) {
        secondFloorArcCoverView.a.b().performHapticFeedback(1, 2);
    }

    public final e getBinding() {
        return this.a;
    }

    public final void idleTrigger() {
        View view = this.a.d;
        String string2 = "progressBar";
        Intrinsics.g(view, string2);
        c.g(view);
        view = this.a.e;
        int n8 = this.b;
        string2 = n8 != 0 ? "" : "Pull to refresh";
        ((TextView)view).setText(string2);
        n8 = R$drawable.ic_loading_white;
        ((AppCompatTextView)view).setCompoundDrawablesWithIntrinsicBounds(0, n8, 0, 0);
    }

    public final boolean isAbMode() {
        return this.b;
    }

    public final void refreshTrigger() {
        View view = this.a.d;
        String string2 = "progressBar";
        Intrinsics.g(view, string2);
        c.g(view);
        view = this.a.e;
        int n8 = this.b;
        string2 = n8 != 0 ? "" : "Release to refresh or keep pulling";
        ((TextView)view).setText(string2);
        n8 = R$drawable.ic_loading_white;
        ((AppCompatTextView)view).setCompoundDrawablesWithIntrinsicBounds(0, n8, 0, 0);
    }

    public final void refreshing() {
        View view = this.a.d;
        Intrinsics.g(view, "progressBar");
        c.k(view);
        view = this.a.e;
        ((TextView)view).setText("");
        ((AppCompatTextView)view).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
    }

    public final void secondFloorTrigger() {
        View view = this.a.d;
        Intrinsics.g(view, "progressBar");
        c.g(view);
        view = this.a.e;
        ((TextView)view).setText("Release for surprise");
        int n8 = R$drawable.ic_gift_white;
        ((AppCompatTextView)view).setCompoundDrawablesWithIntrinsicBounds(0, n8, 0, 0);
        view = this.a.b();
        f f9 = new f(this);
        view.post(f9);
    }

    public final void setAbMode(boolean bl) {
        this.b = bl;
    }

    public final void setBinding(e e9) {
        Intrinsics.h(e9, "<set-?>");
        this.a = e9;
    }
}

