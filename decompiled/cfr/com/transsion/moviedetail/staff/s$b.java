/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.R$mipmap;
import com.transsion.moviedetail.R$string;
import hn.a;
import kotlin.jvm.internal.Intrinsics;

final class s$b
extends BaseItemProvider {
    public void b(BaseViewHolder baseViewHolder, Object object) {
        Intrinsics.h(baseViewHolder, "helper");
        String string2 = "item";
        Intrinsics.h(object, string2);
        int n8 = object instanceof a;
        if (n8 != 0) {
            int n9;
            n8 = ((a)(object = (a)object)).a();
            if (n8 >= (n9 = ((a)object).c())) {
                n9 = R$id.tv_load;
                n8 = R$string.movie_staff_show_less;
                baseViewHolder.setText(n9, n8);
                n9 = R$id.iv_arrow;
                n8 = R$mipmap.movie_arrow_up;
                baseViewHolder.setImageResource(n9, n8);
            } else {
                n9 = R$id.tv_load;
                n8 = R$string.movie_staff_show_more;
                baseViewHolder.setText(n9, n8);
                n9 = R$id.iv_arrow;
                n8 = R$mipmap.movie_arrow_down;
                baseViewHolder.setImageResource(n9, n8);
            }
        }
    }

    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.movie_staff_item_more;
    }
}

