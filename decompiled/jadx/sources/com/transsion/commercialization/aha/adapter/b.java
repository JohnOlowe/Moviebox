package com.transsion.commercialization.aha.adapter;

import android.content.Context;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import com.transsion.web.api.WebConstants;
import ej.f;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends BaseItemProvider {
    public int l() {
        return GameLayoutType.ITEM_INFO.ordinal();
    }

    public int m() {
        return R$layout.item_aha_game_item_provider_layout;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, AhaGameAllGames ahaGameAllGames) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(ahaGameAllGames, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.ivIcon);
        if (shapeableImageView != null) {
            f.a aVar = f.f61182a;
            Context context = shapeableImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            String iconPictureLink = ahaGameAllGames.getIconPictureLink();
            if (iconPictureLink == null) {
                iconPictureLink = "";
            }
            m11.g(iconPictureLink).d(shapeableImageView);
        }
        baseViewHolder.setText(R$id.tvName, (CharSequence) ahaGameAllGames.getName());
        baseViewHolder.setText(R$id.tvStarNum, (CharSequence) ahaGameAllGames.getRate());
        baseViewHolder.setText(R$id.tvDescription, (CharSequence) ahaGameAllGames.getDescription());
    }
}
