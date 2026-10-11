package com.transsion.subtitle.adapter;

import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.subtitle.R$drawable;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.R$mipmap;
import com.transsion.web.api.WebConstants;
import eu.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oh.b;
import ph.c;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/transsion/subtitle/adapter/c;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Leu/a;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "isSearchDownload", "", "dataList", "<init>", "(ZLjava/util/List;)V", "holder", "item", "", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Leu/a;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Leu/a;Ljava/util/List;)V", "B1", "F", "Z", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseQuickAdapter implements i {
    private final boolean F;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(boolean r2, java.util.List<eu.a> r3) {
        /*
            r1 = this;
            java.lang.String r0 = "dataList"
            kotlin.jvm.internal.Intrinsics.h(r3, r0)
            if (r2 == 0) goto L_0x000a
            int r0 = com.transsion.subtitle.R$layout.dialog_subtitle_list_item
            goto L_0x000c
        L_0x000a:
            int r0 = com.transsion.subtitle.R$layout.dialog_subtitle_lan_list_item
        L_0x000c:
            r1.<init>(r0, r3)
            r1.F = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.adapter.c.<init>(boolean, java.util.List):void");
    }

    private final void D1(BaseViewHolder baseViewHolder, a aVar) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_check);
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R$id.progress);
        int status = aVar.b().getStatus();
        if (status != 0) {
            if (status == 2) {
                jg.c.g(imageView);
                jg.c.k(progressBar);
                return;
            } else if (status == 5) {
                imageView.setImageResource(R$mipmap.ic_subtitle_downloaded);
                if (aVar.f()) {
                    jg.c.k(imageView);
                } else {
                    jg.c.h(imageView);
                }
                jg.c.g(progressBar);
                return;
            } else if (status != 6) {
                return;
            }
        }
        imageView.setImageResource(R$drawable.subtitle_download_green);
        jg.c.k(imageView);
        jg.c.g(progressBar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, a aVar) {
        long j11;
        String str;
        long j12;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        if (this.F) {
            Long size = aVar.b().getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 0;
            }
            if (j11 > 100) {
                String lanName = aVar.b().getLanName();
                Long size2 = aVar.b().getSize();
                if (size2 != null) {
                    j12 = size2.longValue();
                } else {
                    j12 = 1;
                }
                str = lanName + ", " + b.a(j12, 1);
            } else {
                str = aVar.b().getLanName();
            }
            c.a c11 = ph.c.e().e(aVar.b().getSubtitleName() + " ").c(-1).e(str).d(12).c(androidx.core.content.b.getColor(Utils.a(), R$color.white_40));
            Intrinsics.g(c11, "color(...)");
            ((TextView) baseViewHolder.getView(R$id.tv_subtitle)).setText(c11.b());
            D1(baseViewHolder, aVar);
            return;
        }
        ((TextView) baseViewHolder.getView(R$id.tv_subtitle)).setText(aVar.b().getName());
        ((ImageView) baseViewHolder.getView(R$id.iv_check)).setSelected(aVar.f());
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, a aVar, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, aVar, list);
        if (!list.isEmpty()) {
            Object obj = list.get(0);
            if (obj instanceof a) {
                aVar.b().setStatus(((a) obj).b().getStatus());
                if (this.F) {
                    D1(baseViewHolder, aVar);
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
