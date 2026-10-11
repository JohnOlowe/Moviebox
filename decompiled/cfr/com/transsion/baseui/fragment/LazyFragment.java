/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.fragment;

import com.transsion.baseui.fragment.PageStatusFragment;
import nh.m;

public abstract class LazyFragment
extends PageStatusFragment {
    public static final int $stable = 8;
    private boolean isCallResume;
    private boolean isCallUserVisibleHint;
    private boolean isLoaded;
    private boolean isVisibleToUser;

    private final void j0() {
        boolean bl = this.isLoaded;
        if (!bl && (bl = this.isVisibleToUser) && (bl = this.isCallResume)) {
            this.isLoaded = true;
            Object object = m.a;
            bl = ((m)object).e();
            if (bl) {
                this.lazyLoadData();
            } else {
                this.lazyLoadWithoutNet();
            }
            object = this.getClass().getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "TraditionLazyFragment --> ";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            object = " lazyInit:!!!!!!!";
            stringBuilder.append((String)object);
        }
    }

    public abstract void lazyLoadData();

    public void lazyLoadWithoutNet() {
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.isLoaded = false;
        this.isVisibleToUser = false;
        this.isCallUserVisibleHint = false;
        this.isCallResume = false;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        this.isVisibleToUser = bl ^= true;
        this.j0();
    }

    public void onResume() {
        boolean bl;
        super.onResume();
        this.isCallResume = bl = true;
        boolean bl2 = this.isCallUserVisibleHint;
        if (!bl2) {
            bl2 = this.isHidden();
            this.isVisibleToUser = bl ^= bl2;
        }
        this.j0();
    }

    public void setUserVisibleHint(boolean bl) {
        super.setUserVisibleHint(bl);
        this.isVisibleToUser = bl;
        this.isCallUserVisibleHint = true;
        this.j0();
    }
}

