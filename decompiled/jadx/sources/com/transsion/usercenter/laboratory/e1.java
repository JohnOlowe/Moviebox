package com.transsion.usercenter.laboratory;

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: source */
public final /* synthetic */ class e1 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MccActivity f68963a;

    public /* synthetic */ e1(MccActivity mccActivity) {
        this.f68963a = mccActivity;
    }

    public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
        return MccActivity.c0(this.f68963a, textView, i11, keyEvent);
    }
}
