/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import com.transsion.publish.view.ObservableScrollView$a;

public class ObservableScrollView
extends ScrollView {
    public static final int SCROLL_DOWN = 16;
    public static final int SCROLL_UP = 1;
    private ObservableScrollView$a a;

    public ObservableScrollView(Context context) {
        super(context);
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int n8, int n9) {
        super(context, attributeSet, n8, n9);
    }

    protected void onScrollChanged(int n8, int n9, int n10, int n11) {
        ObservableScrollView$a observableScrollView$a;
        super.onScrollChanged(n8, n9, n10, n11);
        n8 = 40;
        if (n11 > n9 && (n10 = n11 - n9) > n8) {
            ObservableScrollView$a observableScrollView$a2 = this.a;
            if (observableScrollView$a2 != null) {
                n9 = 16;
                observableScrollView$a2.a(n9);
            }
        } else if (n11 < n9 && (n9 -= n11) > n8 && (observableScrollView$a = this.a) != null) {
            n9 = 1;
            observableScrollView$a.a(n9);
        }
    }

    public void setScrollListener(ObservableScrollView$a observableScrollView$a) {
        this.a = observableScrollView$a;
    }
}

