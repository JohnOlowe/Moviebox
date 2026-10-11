/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class ImmVideoItemView$c
extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ ImmVideoItemView a;

    ImmVideoItemView$c(ImmVideoItemView immVideoItemView) {
        this.a = immVideoItemView;
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        return super.onDoubleTap(motionEvent);
    }

    public void onLongPress(MotionEvent motionEvent) {
        ImmVideoItemView$c immVideoItemView$c = this;
        Intrinsics.h(motionEvent, "e");
        super.onLongPress(motionEvent);
        ImmVideoItemView immVideoItemView = this.a;
        int n8 = ImmVideoItemView.access$getScreenWidth$p(immVideoItemView) / 3;
        float f9 = motionEvent.getX();
        int n9 = (int)f9;
        Object object = this.a;
        int n10 = 1;
        ImmVideoItemView.access$setLongPressTriggered$p((ImmVideoItemView)object, n10 != 0);
        object = ", cut=";
        if (n9 >= 0 && n9 <= n8) {
            a$a a$a = lg.a.a;
            String string2 = ImmVideoItemView.access$getTAG$p(this.a);
            CharSequence charSequence = new StringBuilder();
            charSequence.append("\u5de6\u8fb9\u957f\u6309\uff0cclickX=");
            charSequence.append(n9);
            charSequence.append((String)object);
            charSequence.append(n8);
            charSequence = charSequence.toString();
            int n11 = 4;
            boolean bl = false;
            Object var14_21 = null;
            a$a.f(a$a, string2, (String)charSequence, false, n11, null);
        } else {
            n10 = n8 * 2;
            if (n9 > n10) {
                a$a a$a = lg.a.a;
                String string3 = ImmVideoItemView.access$getTAG$p(immVideoItemView$c.a);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("\u53f3\u8fb9\u957f\u6309\uff0cclickX=");
                stringBuilder.append(n9);
                stringBuilder.append((String)object);
                stringBuilder.append(n8);
                String string4 = stringBuilder.toString();
                int n12 = 4;
                boolean bl = false;
                a$a.f(a$a, string3, string4, false, n12, null);
            } else {
                a$a a$a = lg.a.a;
                String string5 = ImmVideoItemView.access$getTAG$p(immVideoItemView$c.a);
                StringBuilder stringBuilder = new StringBuilder();
                String string6 = "\u4e2d\u95f4\u957f\u6309\uff0cclickX=";
                stringBuilder.append(string6);
                stringBuilder.append(n9);
                stringBuilder.append((String)object);
                stringBuilder.append(n8);
                String string7 = stringBuilder.toString();
                int n13 = 4;
                a$a.f(a$a, string5, string7, false, n13, null);
            }
        }
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        ImmVideoItemView.access$onSingleClick(this.a);
        return super.onSingleTapUp(motionEvent);
    }
}

