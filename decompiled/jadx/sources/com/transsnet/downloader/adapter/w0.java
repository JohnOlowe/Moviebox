package com.transsnet.downloader.adapter;

import ak.t;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.util.b;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import ej.f;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/transsnet/downloader/adapter/w0;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Subject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "dataList", "<init>", "(Ljava/util/List;)V", "", "C1", "()[I", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Subject;)V", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class w0 extends BaseQuickAdapter {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w0(List<Subject> list) {
        super(R$layout.item_movie_rec_footview, list);
        Intrinsics.h(list, "dataList");
    }

    private final int[] C1() {
        int i11;
        int a11 = a0.a(6.0f);
        int a12 = a0.a(8.0f);
        if (b.a(getContext())) {
            i11 = 4;
        } else {
            i11 = 3;
        }
        int e11 = ((y.e() - ((a11 * 2) * i11)) - (a12 * 2)) / i11;
        return new int[]{e11, (int) (((float) e11) * 1.3925234f)};
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Subject subject) {
        String str;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        int[] C1 = C1();
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
        boolean z10 = true;
        int i11 = 0;
        if (shapeableImageView != null) {
            ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
            layoutParams.width = C1[0];
            layoutParams.height = C1[1];
            shapeableImageView.setLayoutParams(layoutParams);
            f.a aVar = f.f61182a;
            Context context = shapeableImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            Cover cover = subject.getCover();
            String str2 = "";
            if (cover == null || (str = cover.getUrl()) == null) {
                str = str2;
            }
            f.b g11 = m11.g(str);
            Cover cover2 = subject.getCover();
            if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                str2 = thumbnail;
            }
            g11.l(str2).d(shapeableImageView);
        }
        baseViewHolder.setText(R$id.tv_title, (CharSequence) subject.getTitle());
        AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getViewOrNull(R$id.icon_download);
        if (appCompatImageView != null) {
            if (t.f50110a.b()) {
                c.g(appCompatImageView);
            } else {
                c.k(appCompatImageView);
            }
        }
        TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.tv_download_foryou_corner);
        if (textView != null) {
            textView.setText(subject.getCorner());
        }
        if (textView != null) {
            String corner = subject.getCorner();
            if (!(corner == null || corner.length() == 0)) {
                z10 = false;
            }
            if (z10) {
                i11 = 8;
            }
            textView.setVisibility(i11);
        }
    }
}
