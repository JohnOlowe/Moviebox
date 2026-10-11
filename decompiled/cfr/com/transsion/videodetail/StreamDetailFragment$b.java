/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.view.View;
import android.view.ViewTreeObserver;
import com.blankj.utilcode.util.a0;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.transsion.videodetail.StreamDetailFragment;
import jx.i;
import lg.a;
import lg.a$a;

public final class StreamDetailFragment$b
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ StreamDetailFragment a;

    StreamDetailFragment$b(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public void onGlobalLayout() {
        int n8;
        int n9;
        Object object = (i)this.a.getMViewBinding();
        if (object != null && (object = ((i)object).b) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            ((ViewTreeObserver)object).removeOnGlobalLayoutListener(this);
        }
        if ((object = (i)this.a.getMViewBinding()) != null) {
            object = ((i)object).b;
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null && (n8 = ((View)object).getMeasuredWidth()) != 0) {
            n8 = ((View)object).getMeasuredWidth() / 2;
            float f9 = 16.0f;
            int n10 = a0.a(f9) / 2;
            float f10 = n8 -= n10;
            ((BubbleTextView)object).setArrowPosition(f10);
            a$a a$a = lg.a.a;
            n9 = ((View)object).getMeasuredWidth();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("activity tip width: ");
            charSequence.append(n9);
            object = ", arrowPosition: ";
            charSequence.append((String)object);
            charSequence.append(f10);
            String string2 = charSequence.toString();
            int n11 = 4;
            charSequence = "videoDetail";
            a$a.f(a$a, (String)charSequence, string2, false, n11, null);
        }
    }
}

