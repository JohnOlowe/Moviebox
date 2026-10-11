package com.transsnet.downloader.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import dk.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/transsnet/downloader/dialog/l;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "dataList", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/String;)V", "F", "Ljava/lang/String;", "deleteStr", "G", "saveToStr", "", "H", "I", "deleteRedColor", "memberTypedColor", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class l extends BaseQuickAdapter {
    private String F;
    private String G;
    private int H = b.getColor(Utils.a(), R$color.error_50);
    private int I = b.getColor(Utils.a(), R$color.color_FFDFB0);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(List<String> list) {
        super(R$layout.adapter_download_more_dialog_item, list);
        Intrinsics.h(list, "dataList");
        String string = Utils.a().getString(R$string.delete);
        Intrinsics.g(string, "getString(...)");
        this.F = string;
        String string2 = Utils.a().getString(R$string.download_save_to_my_phone);
        Intrinsics.g(string2, "getString(...)");
        this.G = string2;
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, String str) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(str, WebConstants.FIELD_ITEM);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_title);
        textView.setText(str);
        if (Intrinsics.c(str, this.F)) {
            textView.setTextColor(this.H);
        } else if (Intrinsics.c(str, this.G)) {
            textView.setTextColor(this.I);
            Drawable drawable = b.getDrawable(Utils.a(), R$drawable.icon_download_dialog_premium);
            if (drawable != null) {
                drawable.setBounds(0, 0, a.b(16), a.b(16));
            }
            textView.setCompoundDrawablesRelative(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(a.b(6));
            Context context = textView.getContext();
            Intrinsics.g(context, "getContext(...)");
            textView.setTypeface(jg.a.c(context));
        }
    }
}
