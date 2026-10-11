package com.transsnet.downloader.adapter;

import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import my.b;

/* compiled from: source */
public final class q extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f70623e;

    public q() {
        String string = Utils.a().getString(R$string.available);
        Intrinsics.g(string, "getString(...)");
        this.f70623e = string;
    }

    private final void A(BaseViewHolder baseViewHolder, boolean z10) {
        ((ImageView) baseViewHolder.getView(R$id.iv_sdcard_check)).setSelected(z10);
    }

    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.item_download_res_path_sdcard;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, b bVar) {
        int i11;
        String str;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.tv_sd_title)).setText(bVar.d() + bVar.c());
        Resources resources = Utils.a().getResources();
        if (bVar.a() <= 0) {
            i11 = R$color.error_50;
        } else {
            i11 = R$color.text_02;
        }
        int color = resources.getColor(i11);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_sd_size);
        StringBuilder sb2 = new StringBuilder();
        if (bVar.a() <= 0) {
            str = "0Mb";
        } else {
            str = oh.b.a(bVar.a(), 2);
        }
        sb2.append(str);
        sb2.append(" ");
        sb2.append(this.f70623e);
        textView.setText(sb2.toString());
        textView.setTextColor(color);
        ((ImageView) baseViewHolder.getView(R$id.iv_sdcard_check)).setSelected(bVar.f());
        A(baseViewHolder, bVar.f());
    }

    /* renamed from: z */
    public void f(BaseViewHolder baseViewHolder, b bVar, List list) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.f(baseViewHolder, bVar, list);
        if (!list.isEmpty()) {
            Object obj = list.get(list.size() - 1);
            if (obj instanceof Boolean) {
                A(baseViewHolder, ((Boolean) obj).booleanValue());
            }
        }
    }
}
