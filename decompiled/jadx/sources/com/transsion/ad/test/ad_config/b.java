package com.transsion.ad.test.ad_config;

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: source */
public final /* synthetic */ class b implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TestAdMccActivity f51624a;

    public /* synthetic */ b(TestAdMccActivity testAdMccActivity) {
        this.f51624a = testAdMccActivity;
    }

    public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
        return TestAdMccActivity.c0(this.f51624a, textView, i11, keyEvent);
    }
}
