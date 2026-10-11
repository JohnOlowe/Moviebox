/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.usercenter.profile.see.bean.ProfileSeeMultiItemData;
import com.transsion.usercenter.profile.see.h;
import sg.a;

public final class h$b
extends a {
    final /* synthetic */ h d;

    h$b(h h9) {
        this.d = h9;
    }

    public void a(String string2, String string3) {
        h.g(this.d).q(null);
    }

    public void e(ProfileSeeMultiItemData serializable) {
        super.c(serializable);
        Object object = h.g(this.d);
        ((b0)object).q(serializable);
        if (serializable != null && (serializable = ((ProfileSeeMultiItemData)serializable).getPager()) != null) {
            object = this.d;
            Object object2 = ((Pager)serializable).getNextPage();
            int n8 = object2 != null ? Integer.parseInt((String)object2) : 1;
            h.h((h)object, n8);
            object2 = ((Pager)serializable).getPerPage();
            n8 = object2 != null ? (Integer)object2 : 10;
            h.i((h)object, n8);
            object = h.e((h)object);
            serializable = ((Pager)serializable).getTotalCount();
            if (serializable == null) {
                serializable = Integer.valueOf(0);
            }
            ((b0)object).q(serializable);
        }
    }
}

