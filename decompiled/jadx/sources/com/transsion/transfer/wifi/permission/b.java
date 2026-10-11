package com.transsion.transfer.wifi.permission;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.transfer.R$id;
import com.transsion.transfer.R$layout;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends BaseItemProvider {
    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.item_permission_layout;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, PermissionsBean permissionsBean) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(permissionsBean, WebConstants.FIELD_ITEM);
        ((ImageView) baseViewHolder.itemView.findViewById(R$id.ivIcon)).setImageResource(permissionsBean.getIcon());
        ((TextView) baseViewHolder.itemView.findViewById(R$id.tvTitle)).setText(permissionsBean.getTitle());
        ((TextView) baseViewHolder.itemView.findViewById(R$id.tvContent)).setText(permissionsBean.getContent());
        boolean f11 = d.f68041a.f(permissionsBean.getPermission());
        TextView textView = (TextView) baseViewHolder.itemView.findViewById(R$id.tvAction);
        textView.setText(permissionsBean.getBtnName());
        if (f11) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }
}
