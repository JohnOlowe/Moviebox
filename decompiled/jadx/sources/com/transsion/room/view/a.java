package com.transsion.room.view;

import android.content.Context;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/transsion/room/view/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Image;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "imageList", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Image;)V", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseQuickAdapter {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(List<Image> list) {
        super(R$layout.adapter_image, list);
        Intrinsics.h(list, "imageList");
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Image image) {
        int i11;
        int i12;
        int i13;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(image, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.iv_image);
        Integer width = image.getWidth();
        int i14 = 0;
        if (width != null) {
            i11 = width.intValue();
        } else {
            i11 = 0;
        }
        Integer height = image.getHeight();
        if (height != null) {
            i14 = height.intValue();
        }
        if (i11 != 0 && i14 != 0) {
            if (getData().size() == 1) {
                if (i11 > i14) {
                    i12 = y.e() - a0.a(32.0f);
                    i13 = (i14 * i12) / i11;
                } else {
                    int a11 = a0.a(288.0f);
                    int i15 = (i11 * a11) / i14;
                    i13 = a11;
                    i12 = i15;
                }
                shapeableImageView.getLayoutParams().width = i12;
            } else {
                i13 = (y.e() - a0.a(48.0f)) / 3;
                i12 = i13;
            }
            shapeableImageView.getLayoutParams().height = i13;
            String url = image.getUrl();
            if (url != null) {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                aVar.m(context).g(url).m(i12).c(i13).d(shapeableImageView);
            }
        }
    }
}
