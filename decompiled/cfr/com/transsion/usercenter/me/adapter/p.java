/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.moviedetailapi.g;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsnet.downloader.adapter.DownloadedHolderKt;
import com.transsnet.downloader.viewmodel.a0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class p
extends BaseQuickAdapter {
    public p() {
        int n8 = R$layout.adapter_mine_historical_record_layout;
        super(n8, null, 2, null);
    }

    private final void B1(VideoDetailPlayBean object, BaseViewHolder baseViewHolder) {
        Object object2 = ((VideoDetailPlayBean)object).getSubjectId();
        int n8 = object2.length();
        Object object3 = "";
        if (n8 == 0) {
            n8 = R$id.ivCore;
            object2 = (ShapeableImageView)baseViewHolder.getView(n8);
            a0 a02 = a0.a;
            String string2 = ((VideoDetailPlayBean)object).getCoverUrl();
            if (string2 != null) {
                object3 = string2;
            }
            object3 = a02.d((String)object3);
            ((AppCompatImageView)object2).setImageBitmap((Bitmap)object3);
        } else {
            object2 = this.getContext();
            int n9 = R$id.ivCore;
            ImageView imageView = (ImageView)baseViewHolder.getView(n9);
            String string3 = ((VideoDetailPlayBean)object).getCoverUrl();
            if (string3 != null) {
                object3 = string3;
            }
            string3 = ((VideoDetailPlayBean)object).getThumbnail();
            DownloadedHolderKt.a((Context)object2, imageView, (String)object3, string3);
        }
        n8 = R$id.tvTitle;
        ((AppCompatTextView)baseViewHolder.getView(n8)).setMaxLines(1);
        n8 = R$id.ivCornerMark;
        int n10 = g.a(((VideoDetailPlayBean)object).getSubjectType());
        baseViewHolder.setImageResource(n8, n10);
        n8 = R$id.tvTitle;
        object3 = ((VideoDetailPlayBean)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object3);
        n8 = R$id.progressBar;
        object2 = (ProgressBar)baseViewHolder.getView(n8);
        object3 = ((VideoDetailPlayBean)object).getProgress();
        object = ((VideoDetailPlayBean)object).getTotalDuration();
        int n11 = this.D1((Long)object3, (Long)object);
        ((ProgressBar)object2).setProgress(n11);
        n11 = R$id.viewStub;
        ((ViewStub)baseViewHolder.getView(n11)).setVisibility(8);
    }

    private final void C1(UGCVideoDetailPlayBean object, BaseViewHolder baseViewHolder) {
        Object object2 = this.getContext();
        int n8 = R$id.ivCore;
        Object object3 = (ImageView)baseViewHolder.getView(n8);
        Object object4 = ((UGCVideoDetailPlayBean)object).getCoverUrl();
        if (object4 == null) {
            object4 = "";
        }
        Object object5 = ((UGCVideoDetailPlayBean)object).getThumbnail();
        DownloadedHolderKt.a((Context)object2, (ImageView)object3, (String)object4, (String)object5);
        int n9 = R$id.tvTitle;
        ((AppCompatTextView)baseViewHolder.getView(n9)).setMaxLines(1);
        n9 = R$id.ivCornerMark;
        object3 = object2 = baseViewHolder.getView(n9);
        object3 = (ImageView)object2;
        object4 = ((UGCVideoDetailPlayBean)object).getCateLev1Id();
        object5 = ((UGCVideoDetailPlayBean)object).getCateLev2Id();
        Integer n10 = ((UGCVideoDetailPlayBean)object).getCateLev3Id();
        Integer n11 = ((UGCVideoDetailPlayBean)object).getCateLev4Id();
        String string2 = ((UGCVideoDetailPlayBean)object).getType();
        UGCVideoTypeKt.j((ImageView)object3, (Integer)object4, (Integer)object5, n10, n11, string2);
        n9 = R$id.tvTitle;
        object3 = ((UGCVideoDetailPlayBean)object).getTitle();
        baseViewHolder.setText(n9, (CharSequence)object3);
        n9 = R$id.progressBar;
        object2 = (ProgressBar)baseViewHolder.getView(n9);
        object3 = ((UGCVideoDetailPlayBean)object).getProgress();
        object = ((UGCVideoDetailPlayBean)object).getTotalDuration();
        int n12 = this.D1((Long)object3, (Long)object);
        ((ProgressBar)object2).setProgress(n12);
        n12 = R$id.viewStub;
        ((ViewStub)baseViewHolder.getView(n12)).setVisibility(8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final int D1(Long object, Long object2) {
        Throwable throwable2;
        block5: {
            block4: {
                try {
                    // empty try
                }
                catch (Throwable throwable2) {}
                if (object == null || object2 == null) break block4;
                long l8 = (Long)object;
                int n8 = 100;
                long l9 = n8;
                l8 *= l9;
                long l10 = (Long)object2;
                return (int)(l8 / l10);
                break block5;
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return 0;
        }
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return 0;
    }

    protected void F(BaseViewHolder baseViewHolder, Object object) {
        String string2 = "holder";
        Intrinsics.h(baseViewHolder, string2);
        boolean bl = object instanceof VideoDetailPlayBean;
        if (bl) {
            object = (VideoDetailPlayBean)object;
            this.B1((VideoDetailPlayBean)object, baseViewHolder);
        } else {
            bl = object instanceof UGCVideoDetailPlayBean;
            if (bl) {
                object = (UGCVideoDetailPlayBean)object;
                this.C1((UGCVideoDetailPlayBean)object, baseViewHolder);
            }
        }
    }
}

