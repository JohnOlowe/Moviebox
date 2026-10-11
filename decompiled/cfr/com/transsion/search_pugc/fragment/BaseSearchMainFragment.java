/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import android.os.Bundle;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment$a;

public abstract class BaseSearchMainFragment
extends BaseFragment {
    public static final BaseSearchMainFragment$a Companion;
    private boolean isFirstPause = true;
    private long startTime;

    static {
        BaseSearchMainFragment$a baseSearchMainFragment$a;
        Companion = baseSearchMainFragment$a = new BaseSearchMainFragment$a(null);
    }

    public void onCreate(Bundle bundle) {
        long l8;
        super.onCreate(bundle);
        this.startTime = l8 = System.currentTimeMillis();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
    }
}

