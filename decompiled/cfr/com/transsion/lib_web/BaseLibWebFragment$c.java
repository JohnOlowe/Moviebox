/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web;

import android.app.Activity;
import android.view.KeyEvent;
import android.webkit.WebView;
import androidx.activity.u;
import com.transsion.lib_web.BaseLibWebFragment;

public final class BaseLibWebFragment$c
extends u {
    final /* synthetic */ BaseLibWebFragment a;

    BaseLibWebFragment$c(BaseLibWebFragment baseLibWebFragment) {
        this.a = baseLibWebFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        boolean bl;
        boolean bl2;
        KeyEvent.Callback callback = this.a.l0();
        if (callback != null && (bl2 = ((WebView)callback).canGoBack()) == (bl = true)) {
            callback = this.a.l0();
            if (callback != null) {
                ((WebView)callback).goBack();
            }
        } else {
            callback = this.a.requireActivity();
            ((Activity)callback).finish();
        }
    }
}

