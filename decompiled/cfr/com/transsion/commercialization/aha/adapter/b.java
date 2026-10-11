/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha.adapter;

import android.content.Context;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends BaseItemProvider {
    public int l() {
        return GameLayoutType.ITEM_INFO.ordinal();
    }

    public int m() {
        return R$layout.item_aha_game_item_provider_layout;
    }

    public void y(BaseViewHolder baseViewHolder, AhaGameAllGames object) {
        Object object2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        int n8 = R$id.ivIcon;
        ShapeableImageView shapeableImageView = (ShapeableImageView)baseViewHolder.getViewOrNull(n8);
        if (shapeableImageView != null) {
            object2 = f.a;
            Object object3 = shapeableImageView.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object3, string2);
            object2 = ((f$a)object2).m((Context)object3);
            object3 = ((AhaGameAllGames)object).getIconPictureLink();
            if (object3 == null) {
                object3 = "";
            }
            object2 = ((f$b)object2).g((String)object3);
            ((f$b)object2).d(shapeableImageView);
        }
        n8 = R$id.tvName;
        object2 = ((AhaGameAllGames)object).getName();
        baseViewHolder.setText(n8, (CharSequence)object2);
        n8 = R$id.tvStarNum;
        object2 = ((AhaGameAllGames)object).getRate();
        baseViewHolder.setText(n8, (CharSequence)object2);
        n8 = R$id.tvDescription;
        object = ((AhaGameAllGames)object).getDescription();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

