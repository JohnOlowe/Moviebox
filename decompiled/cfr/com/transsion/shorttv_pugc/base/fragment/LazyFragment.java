/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.fragment;

import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import nh.m;

public abstract class LazyFragment
extends PageStatusFragment {
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;

    private final void f0() {
        boolean bl = this.i;
        if (!bl && (bl = this.j) && (bl = this.k)) {
            this.i = true;
            Object object = m.a;
            bl = ((m)object).e();
            if (bl) {
                this.lazyLoadData();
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

    public void onDestroyView() {
        super.onDestroyView();
        this.i = false;
        this.j = false;
        this.l = false;
        this.k = false;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        this.j = bl ^= true;
        this.f0();
    }

    public void onResume() {
        boolean bl;
        super.onResume();
        this.k = bl = true;
        boolean bl2 = this.l;
        if (!bl2) {
            bl2 = this.isHidden();
            this.j = bl ^= bl2;
        }
        this.f0();
    }

    public void setUserVisibleHint(boolean bl) {
        super.setUserVisibleHint(bl);
        this.j = bl;
        this.l = true;
        this.f0();
    }
}

