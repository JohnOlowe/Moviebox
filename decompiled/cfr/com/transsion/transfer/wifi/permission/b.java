/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.permission;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.transfer.R$id;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.wifi.permission.PermissionsBean;
import com.transsion.transfer.wifi.permission.d;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends BaseItemProvider {
    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.item_permission_layout;
    }

    public void y(BaseViewHolder object, PermissionsBean object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = ((RecyclerView$b0)object).itemView;
        int n8 = R$id.ivIcon;
        object3 = (ImageView)((View)object3).findViewById(n8);
        n8 = ((PermissionsBean)object2).getIcon();
        ((ImageView)object3).setImageResource(n8);
        object3 = ((RecyclerView$b0)object).itemView;
        n8 = R$id.tvTitle;
        object3 = (TextView)((View)object3).findViewById(n8);
        String string2 = ((PermissionsBean)object2).getTitle();
        ((TextView)object3).setText(string2);
        object3 = ((RecyclerView$b0)object).itemView;
        n8 = R$id.tvContent;
        object3 = (TextView)((View)object3).findViewById(n8);
        string2 = ((PermissionsBean)object2).getContent();
        ((TextView)object3).setText(string2);
        object3 = d.a;
        string2 = ((PermissionsBean)object2).getPermission();
        boolean bl = ((d)object3).f(string2);
        object = ((RecyclerView$b0)object).itemView;
        n8 = R$id.tvAction;
        object = (TextView)((View)object).findViewById(n8);
        object2 = ((PermissionsBean)object2).getBtnName();
        ((TextView)object).setText((CharSequence)object2);
        if (bl) {
            int n9 = 8;
            ((View)object).setVisibility(n9);
        } else {
            boolean bl2 = false;
            object2 = null;
            ((View)object).setVisibility(0);
        }
    }
}

