/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.adapter;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.videodetail.R$drawable;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.music.bean.MusicLikedItemStateEnum;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import lx.a;
import nh.m;

public final class c
extends BaseItemProvider {
    private final MusicLikedUITypeEnum e;

    public c(MusicLikedUITypeEnum musicLikedUITypeEnum) {
        Intrinsics.h((Object)musicLikedUITypeEnum, "uiType");
        this.e = musicLikedUITypeEnum;
    }

    private final void A(BaseViewHolder object, MusicLikedMultiItemEntity object2) {
        float f9;
        int n8;
        int n9 = R$id.ivCover;
        object = (ShapeableImageView)((BaseViewHolder)object).getView(n9);
        Object object3 = f.a;
        Object object4 = this.k();
        object3 = ((f$a)object3).m((Context)object4);
        object4 = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
        if (object4 == null || (object4 = ((MusicLikedDbBean)object4).getCoverUrl()) == null) {
            object4 = "";
        }
        object3 = ((f$b)object3).g((String)object4);
        ((f$b)object3).d((ImageView)object);
        object2 = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
        if (object2 != null) {
            object2 = ((MusicLikedDbBean)object2).getPath();
        } else {
            n8 = 0;
            f9 = 0.0f;
            object2 = null;
        }
        n8 = TextUtils.isEmpty((CharSequence)object2);
        if (n8 != 0 && (n8 = (int)(((m)(object2 = m.a)).e() ? 1 : 0)) == 0) {
            n8 = 0x3F000000;
            f9 = 0.5f;
            ((View)object).setAlpha(f9);
        } else {
            n8 = 1065353216;
            f9 = 1.0f;
            ((View)object).setAlpha(f9);
        }
    }

    private final void B(BaseViewHolder object, MusicLikedMultiItemEntity object2) {
        float f9;
        int n8;
        Object object3;
        Object object4;
        int n9 = R$id.tvAuthor;
        object = (TextView)((BaseViewHolder)object).getView(n9);
        Object object5 = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
        String string2 = null;
        if (object5 != null) {
            object5 = ((MusicLikedDbBean)object5).getSingerName();
        } else {
            n9 = 0;
            object5 = null;
        }
        n9 = TextUtils.isEmpty((CharSequence)object5) ? 1 : 0;
        int n10 = 1000;
        long l8 = 0L;
        if (n9 != 0) {
            object5 = lx.b.a;
            MusicLikedDbBean musicLikedDbBean = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
            if (musicLikedDbBean != null) {
                int n11 = musicLikedDbBean.getDurationSeconds();
                l8 = n11;
            }
            long l9 = n10;
            object5 = ((lx.b)object5).a(l8 *= l9);
        } else {
            object5 = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
            if (object5 != null) {
                object5 = ((MusicLikedDbBean)object5).getSingerName();
            } else {
                n9 = 0;
                object5 = null;
            }
            lx.b b9 = lx.b.a;
            MusicLikedDbBean musicLikedDbBean = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
            if (musicLikedDbBean != null) {
                int n12 = musicLikedDbBean.getDurationSeconds();
                l8 = n12;
            }
            long l10 = n10;
            object4 = b9.a(l8 *= l10);
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object5);
            ((StringBuilder)object3).append(" / ");
            ((StringBuilder)object3).append((String)object4);
            object5 = ((StringBuilder)object3).toString();
        }
        n10 = ((MusicLikedMultiItemEntity)object2).isDownloaded() ? 1 : 0;
        if (n10 != 0) {
            object4 = lx.a.a;
            object3 = new StringBuilder();
            String string3 = "  ";
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append((String)object5);
            object5 = ((StringBuilder)object3).toString();
            object3 = Utils.a();
            int n13 = R$drawable.music_download_icon;
            object3 = b.getDrawable((Context)object3, n13);
            ((a)object4).a((TextView)object, (String)object5, (Drawable)object3);
        } else {
            ((TextView)object).setText((CharSequence)object5);
        }
        object2 = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
        if (object2 != null) {
            string2 = ((MusicLikedDbBean)object2).getPath();
        }
        if ((n8 = TextUtils.isEmpty(string2)) != 0 && (n8 = (int)(((m)(object2 = m.a)).e() ? 1 : 0)) == 0) {
            n8 = 0x3F000000;
            f9 = 0.5f;
        } else {
            n8 = 1065353216;
            f9 = 1.0f;
        }
        ((View)object).setAlpha(f9);
    }

    private final void C(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
    }

    private final void D(BaseViewHolder object, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
        float f9;
        int n8;
        int n9;
        int n10 = R$id.ivState;
        AppCompatImageView appCompatImageView = (AppCompatImageView)((BaseViewHolder)object).getView(n10);
        Object object2 = appCompatImageView.getContext();
        int n11 = R$color.brand;
        int n12 = b.getColor((Context)object2, n11);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        Object object3 = new PorterDuffColorFilter(n12, mode);
        appCompatImageView.setColorFilter((ColorFilter)object3);
        object3 = Result.Companion;
        object3 = appCompatImageView.getContext();
        object3 = Glide.with((Context)object3);
        n12 = R$drawable.video_detail_ic_playing;
        object2 = n12;
        object3 = ((RequestManager)object3).load((Integer)object2);
        n12 = R$id.ivState;
        object2 = ((BaseViewHolder)object).getView(n12);
        object2 = (ImageView)object2;
        object3 = ((RequestBuilder)object3).into((ImageView)object2);
        try {
            Result.constructor-impl(object3);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
        object3 = musicLikedMultiItemEntity.getState();
        object2 = MusicLikedItemStateEnum.PLAYING;
        if (object3 == object2) {
            n9 = 0;
            object3 = null;
        } else {
            n9 = 8;
        }
        ((View)appCompatImageView).setVisibility(n9);
        n9 = R$id.viewMask;
        object = ((BaseViewHolder)object).getView(n9);
        n9 = appCompatImageView.getVisibility();
        ((View)object).setVisibility(n9);
        object = musicLikedMultiItemEntity.getMusicLikedDbBean();
        if (object != null) {
            object = ((MusicLikedDbBean)object).getPath();
        } else {
            n8 = 0;
            f9 = 0.0f;
            object = null;
        }
        n8 = TextUtils.isEmpty((CharSequence)object);
        if (n8 != 0 && (n8 = (int)(((m)(object = m.a)).e() ? 1 : 0)) == 0) {
            n8 = 0x3F000000;
            f9 = 0.5f;
        } else {
            n8 = 1065353216;
            f9 = 1.0f;
        }
        appCompatImageView.setAlpha(f9);
    }

    private final void E(BaseViewHolder object, MusicLikedMultiItemEntity object2) {
        float f9;
        int n8;
        int n9 = R$id.tvTitle;
        object = (AppCompatTextView)((BaseViewHolder)object).getView(n9);
        Object object3 = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
        String string2 = null;
        if (object3 != null) {
            object3 = ((MusicLikedDbBean)object3).getTitle();
        } else {
            n9 = 0;
            object3 = null;
        }
        ((TextView)object).setText((CharSequence)object3);
        object3 = ((MusicLikedMultiItemEntity)object2).getState();
        MusicLikedItemStateEnum musicLikedItemStateEnum = MusicLikedItemStateEnum.PLAYING;
        if (object3 == musicLikedItemStateEnum) {
            object3 = ((View)object).getContext();
            int n10 = R$color.brand;
            n9 = b.getColor((Context)object3, n10);
            ((TextView)object).setTextColor(n9);
        } else {
            object3 = ((View)object).getContext();
            int n11 = R$color.text_01;
            n9 = b.getColor((Context)object3, n11);
            ((TextView)object).setTextColor(n9);
        }
        object2 = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean();
        if (object2 != null) {
            string2 = ((MusicLikedDbBean)object2).getPath();
        }
        if ((n8 = TextUtils.isEmpty(string2)) != 0 && (n8 = (int)(((m)(object2 = m.a)).e() ? 1 : 0)) == 0) {
            n8 = 0x3F000000;
            f9 = 0.5f;
        } else {
            n8 = 1065353216;
            f9 = 1.0f;
        }
        ((View)object).setAlpha(f9);
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_music_liked_provider_layout;
    }

    public void y(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(musicLikedMultiItemEntity, "item");
        this.A(baseViewHolder, musicLikedMultiItemEntity);
        this.D(baseViewHolder, musicLikedMultiItemEntity);
        this.E(baseViewHolder, musicLikedMultiItemEntity);
        this.B(baseViewHolder, musicLikedMultiItemEntity);
        this.C(baseViewHolder, musicLikedMultiItemEntity);
    }

    public void z(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity, List list2) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(musicLikedMultiItemEntity, "item");
        Intrinsics.h(list2, "payloads");
        super.f(baseViewHolder, musicLikedMultiItemEntity, list2);
        this.D(baseViewHolder, musicLikedMultiItemEntity);
        this.E(baseViewHolder, musicLikedMultiItemEntity);
    }
}

