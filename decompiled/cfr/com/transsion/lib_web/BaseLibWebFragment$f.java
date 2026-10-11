/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web;

import androidx.fragment.app.FragmentActivity;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.transsion.lib_web.BaseLibWebFragment;
import gm.g;

public final class BaseLibWebFragment$f
extends g {
    final /* synthetic */ BaseLibWebFragment b;

    BaseLibWebFragment$f(BridgeWebView bridgeWebView, BaseLibWebFragment baseLibWebFragment) {
        this.b = baseLibWebFragment;
        super(bridgeWebView);
    }

    public void close() {
        super.close();
        FragmentActivity fragmentActivity = this.b.getActivity();
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }
}

