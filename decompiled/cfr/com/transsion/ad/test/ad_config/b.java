/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.view.KeyEvent;
import android.widget.TextView;
import com.transsion.ad.test.ad_config.TestAdMccActivity;

public final class b
implements TextView.OnEditorActionListener {
    public final /* synthetic */ TestAdMccActivity a;

    public /* synthetic */ b(TestAdMccActivity testAdMccActivity) {
        this.a = testAdMccActivity;
    }

    public final boolean onEditorAction(TextView textView, int n8, KeyEvent keyEvent) {
        return TestAdMccActivity.T(this.a, textView, n8, keyEvent);
    }
}

