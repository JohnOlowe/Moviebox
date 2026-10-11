/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.subtitle.R$drawable;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.R$layout;
import com.transsion.subtitle.R$mipmap;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oh.b;
import ph.c$a;
import r6.i;

public final class c
extends BaseQuickAdapter
implements i {
    private final boolean F;

    public c(boolean bl, List list2) {
        String string2 = "dataList";
        Intrinsics.h(list2, string2);
        int n8 = bl ? R$layout.dialog_subtitle_list_item : R$layout.dialog_subtitle_lan_list_item;
        super(n8, list2);
        this.F = bl;
    }

    private final void D1(BaseViewHolder object, a a9) {
        block5: {
            int n8;
            ImageView imageView;
            block2: {
                block3: {
                    int n9;
                    block4: {
                        int n10 = R$id.iv_check;
                        imageView = (ImageView)((BaseViewHolder)object).getView(n10);
                        n9 = R$id.progress;
                        object = (ProgressBar)((BaseViewHolder)object).getView(n9);
                        SubtitleDownloadTable subtitleDownloadTable = a9.b();
                        n9 = subtitleDownloadTable.getStatus();
                        if (n9 == 0) break block2;
                        int n11 = 2;
                        if (n9 == n11) break block3;
                        n11 = 5;
                        if (n9 == n11) break block4;
                        n8 = 6;
                        if (n9 == n8) break block2;
                        break block5;
                    }
                    n9 = R$mipmap.ic_subtitle_downloaded;
                    imageView.setImageResource(n9);
                    boolean bl = a9.f();
                    if (bl) {
                        jg.c.k(imageView);
                    } else {
                        jg.c.h(imageView);
                    }
                    jg.c.g((View)object);
                    break block5;
                }
                jg.c.g(imageView);
                jg.c.k((View)object);
                break block5;
            }
            n8 = R$drawable.subtitle_download_green;
            imageView.setImageResource(n8);
            jg.c.k(imageView);
            jg.c.g((View)object);
        }
    }

    protected void B1(BaseViewHolder object, a a9) {
        Intrinsics.h(object, "holder");
        Object object2 = "item";
        Intrinsics.h(a9, (String)object2);
        int n8 = this.F;
        if (n8 != 0) {
            CharSequence charSequence;
            Object object3;
            long l8;
            object2 = a9.b().getSize();
            long l9 = object2 != null ? (Long)object2 : 0L;
            long l10 = l9 - (l8 = (long)100);
            n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n8 > 0) {
                object2 = a9.b().getLanName();
                object3 = a9.b().getSize();
                long l11 = object3 != null ? (Long)object3 : 1L;
                int n9 = 1;
                object3 = b.a(l11, n9);
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(", ");
                ((StringBuilder)charSequence).append((String)object3);
                object2 = ((StringBuilder)charSequence).toString();
            } else {
                object2 = a9.b().getLanName();
            }
            object3 = ph.c.e();
            charSequence = a9.b().getSubtitleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)charSequence);
            stringBuilder.append(" ");
            charSequence = stringBuilder.toString();
            object2 = ((c$a)object3).e(charSequence).c(-1).e((CharSequence)object2).d(12);
            object3 = Utils.a();
            int n10 = R$color.white_40;
            int n11 = androidx.core.content.b.getColor((Context)object3, n10);
            object2 = ((c$a)object2).c(n11);
            Intrinsics.g(object2, "color(...)");
            n11 = R$id.tv_subtitle;
            object3 = (TextView)((BaseViewHolder)object).getView(n11);
            object2 = ((c$a)object2).b();
            ((TextView)object3).setText((CharSequence)object2);
            this.D1((BaseViewHolder)object, a9);
        } else {
            n8 = R$id.tv_subtitle;
            object2 = (TextView)((BaseViewHolder)object).getView(n8);
            String string2 = a9.b().getName();
            ((TextView)object2).setText(string2);
            n8 = R$id.iv_check;
            object = (ImageView)((BaseViewHolder)object).getView(n8);
            boolean bl = a9.f();
            ((ImageView)object).setSelected(bl);
        }
    }

    protected void C1(BaseViewHolder baseViewHolder, a a9, List object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(a9, "item");
        Intrinsics.h(object, "payloads");
        super.G(baseViewHolder, a9, (List)object);
        Object object2 = object;
        object2 = (Collection)object;
        boolean bl = object2.isEmpty();
        if (!bl) {
            object2 = null;
            bl = (object = object.get(0)) instanceof a;
            if (bl) {
                object2 = a9.b();
                object = ((a)object).b();
                int n8 = ((SubtitleDownloadTable)object).getStatus();
                ((SubtitleDownloadTable)object2).setStatus(n8);
                n8 = this.F ? 1 : 0;
                if (n8 != 0) {
                    this.D1(baseViewHolder, a9);
                }
            }
        }
    }
}

