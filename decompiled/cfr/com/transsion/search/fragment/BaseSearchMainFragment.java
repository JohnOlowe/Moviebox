/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment;

import android.os.Bundle;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search.fragment.BaseSearchMainFragment$a;

public abstract class BaseSearchMainFragment
extends BaseFragment {
    public static final BaseSearchMainFragment$a Companion;
    private static String sSearchId;
    private boolean isFirstPause = true;
    private long startTime;

    static {
        BaseSearchMainFragment$a baseSearchMainFragment$a;
        Companion = baseSearchMainFragment$a = new BaseSearchMainFragment$a(null);
        sSearchId = "";
    }

    public static final /* synthetic */ String access$getSSearchId$cp() {
        return sSearchId;
    }

    public static final /* synthetic */ void access$setSSearchId$cp(String string2) {
        sSearchId = string2;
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

