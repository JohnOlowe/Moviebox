package com.transsion.ad.test.ad_config;

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: source */
public final /* synthetic */ class k implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TestAdSceneActivity f51632a;

    public /* synthetic */ k(TestAdSceneActivity testAdSceneActivity) {
        this.f51632a = testAdSceneActivity;
    }

    public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
        return TestAdSceneActivity.X(this.f51632a, textView, i11, keyEvent);
    }
}
