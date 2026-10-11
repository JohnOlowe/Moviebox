/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.aha.AhaGameAllFragment;
import com.transsion.commercialization.aha.AhaGameAllFragment$b$a;
import jk.a;

public final class AhaGameAllFragment$b
implements sj.a {
    final /* synthetic */ AhaGameAllFragment a;

    AhaGameAllFragment$b(AhaGameAllFragment ahaGameAllFragment) {
        this.a = ahaGameAllFragment;
    }

    public void a(int n8, long l8, View object) {
        Object object2;
        object = AhaGameAllFragment.p0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object2 = object.size();
        } else {
            object2 = 0;
            object = null;
        }
        if (n8 < object2) {
            object = AhaGameAllFragment.p0(this.a);
            int n9 = 0;
            GameLayoutType gameLayoutType = null;
            Object object3 = object != null ? (object = (AhaGameAllGames)((BaseQuickAdapter)object).getItem(n8)) : null;
            if (object3 != null) {
                gameLayoutType = ((AhaGameAllGames)object3).getGameLayoutType();
            }
            if (gameLayoutType == null) {
                object2 = -1;
            } else {
                object = AhaGameAllFragment$b$a.a;
                n9 = gameLayoutType.ordinal();
                object2 = object[n9];
            }
            n9 = 1;
            if (object2 != n9) {
                n8 = 2;
                if (object2 == n8) {
                    a a9 = AhaGameAllFragment.q0(this.a);
                    a9.c((AhaGameAllGames)object3, l8);
                }
            } else {
                object = this.a;
                a a10 = AhaGameAllFragment.q0((AhaGameAllFragment)object);
                GameLayoutType gameLayoutType2 = ((AhaGameAllGames)object3).getGameLayoutType();
                a10.a((AhaGameAllGames)object3, n8, l8, gameLayoutType2);
            }
        }
    }
}

