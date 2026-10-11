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
public final class o extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final boolean f70612e;

    /* renamed from: f  reason: collision with root package name */
    private final String f70613f;

    public o(boolean z10) {
        this.f70612e = z10;
        String string = Utils.a().getString(R$string.available);
        Intrinsics.g(string, "getString(...)");
        this.f70613f = string;
    }

    private final void A(BaseViewHolder baseViewHolder, boolean z10) {
        ((ImageView) baseViewHolder.getView(R$id.iv_album_check)).setSelected(z10);
    }

    public int l() {
        return 2;
    }

    public int m() {
        if (this.f70612e) {
            return R$layout.item_download_res_path_phone_storage_album_save;
        }
        return R$layout.item_download_res_path_phone_storage_album;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, b bVar) {
        int i11;
        String str;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
        if (this.f70612e) {
            Resources resources = Utils.a().getResources();
            if (bVar.a() <= 0) {
                i11 = R$color.error_50;
            } else {
                i11 = R$color.text_02;
            }
            int color = resources.getColor(i11);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_phone_storage_available_size);
            StringBuilder sb2 = new StringBuilder();
            if (bVar.a() <= 0) {
                str = "0Mb";
            } else {
                str = oh.b.a(bVar.a(), 2);
            }
            sb2.append(str);
            sb2.append(" ");
            sb2.append(this.f70613f);
            textView.setText(sb2.toString());
            textView.setTextColor(color);
        }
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
