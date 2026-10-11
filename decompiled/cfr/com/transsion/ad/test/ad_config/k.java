/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.view.KeyEvent;
import android.widget.TextView;
import com.transsion.ad.test.ad_config.TestAdSceneActivity;

public final class k
implements TextView.OnEditorActionListener {
    public final /* synthetic */ TestAdSceneActivity a;

    public /* synthetic */ k(TestAdSceneActivity testAdSceneActivity) {
        this.a = testAdSceneActivity;
    }

    public final boolean onEditorAction(TextView textView, int n8, KeyEvent keyEvent) {
        return TestAdSceneActivity.T(this.a, textView, n8, keyEvent);
    }
}

