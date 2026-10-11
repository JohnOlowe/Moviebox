/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.ViewTreeObserver;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;

public final class c$b
implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ BaseViewHolder a;

    c$b(BaseViewHolder baseViewHolder) {
        this.a = baseViewHolder;
    }

    public boolean onPreDraw() {
        Object object = this.a.itemView.getViewTreeObserver();
        if (object != null) {
            ((ViewTreeObserver)object).removeOnPreDrawListener(this);
        }
        object = AppStartReport.a;
        AppStartDotState appStartDotState = new AppStartDotState("trending_end", 0L, 2, null);
        ((AppStartReport)object).f(appStartDotState);
        return true;
    }
}

