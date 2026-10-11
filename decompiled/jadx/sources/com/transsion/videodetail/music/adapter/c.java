package com.transsion.videodetail.music.adapter;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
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
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import lx.a;
import lx.b;
import nh.m;

/* compiled from: source */
public final class c extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final MusicLikedUITypeEnum f69831e;

    public c(MusicLikedUITypeEnum musicLikedUITypeEnum) {
        Intrinsics.h(musicLikedUITypeEnum, "uiType");
        this.f69831e = musicLikedUITypeEnum;
    }

    private final void A(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
        String str;
        String str2;
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.ivCover);
        f.b m11 = f.f61182a.m(k());
        MusicLikedDbBean musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean();
        if (musicLikedDbBean == null || (str = musicLikedDbBean.getCoverUrl()) == null) {
            str = "";
        }
        m11.g(str).d(shapeableImageView);
        MusicLikedDbBean musicLikedDbBean2 = musicLikedMultiItemEntity.getMusicLikedDbBean();
        if (musicLikedDbBean2 != null) {
            str2 = musicLikedDbBean2.getPath();
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2) || m.f34545a.e()) {
            shapeableImageView.setAlpha(1.0f);
        } else {
            shapeableImageView.setAlpha(0.5f);
        }
    }

    private final void B(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
        String str;
        String str2;
        float f11;
        String str3;
        TextView textView = (TextView) baseViewHolder.getView(R$id.tvAuthor);
        MusicLikedDbBean musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean();
        String str4 = null;
        if (musicLikedDbBean != null) {
            str = musicLikedDbBean.getSingerName();
        } else {
            str = null;
        }
        long j11 = 0;
        if (TextUtils.isEmpty(str)) {
            b bVar = b.f75664a;
            MusicLikedDbBean musicLikedDbBean2 = musicLikedMultiItemEntity.getMusicLikedDbBean();
            if (musicLikedDbBean2 != null) {
                j11 = (long) musicLikedDbBean2.getDurationSeconds();
            }
            str2 = bVar.a(j11 * ((long) 1000));
        } else {
            MusicLikedDbBean musicLikedDbBean3 = musicLikedMultiItemEntity.getMusicLikedDbBean();
            if (musicLikedDbBean3 != null) {
                str3 = musicLikedDbBean3.getSingerName();
            } else {
                str3 = null;
            }
            b bVar2 = b.f75664a;
            MusicLikedDbBean musicLikedDbBean4 = musicLikedMultiItemEntity.getMusicLikedDbBean();
            if (musicLikedDbBean4 != null) {
                j11 = (long) musicLikedDbBean4.getDurationSeconds();
            }
            str2 = str3 + " / " + bVar2.a(j11 * ((long) 1000));
        }
        if (musicLikedMultiItemEntity.isDownloaded()) {
            a.f75663a.a(textView, "  " + str2, androidx.core.content.b.getDrawable(Utils.a(), R$drawable.music_download_icon));
        } else {
            textView.setText(str2);
        }
        MusicLikedDbBean musicLikedDbBean5 = musicLikedMultiItemEntity.getMusicLikedDbBean();
        if (musicLikedDbBean5 != null) {
            str4 = musicLikedDbBean5.getPath();
        }
        if (!TextUtils.isEmpty(str4) || m.f34545a.e()) {
            f11 = 1.0f;
        } else {
            f11 = 0.5f;
        }
        textView.setAlpha(f11);
    }

    private final void D(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
        int i11;
        String str;
        float f11;
        AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getView(R$id.ivState);
        appCompatImageView.setColorFilter(new PorterDuffColorFilter(androidx.core.content.b.getColor(appCompatImageView.getContext(), R$color.brand), PorterDuff.Mode.SRC_ATOP));
        try {
            Result.Companion companion = Result.Companion;
            Result.m1constructorimpl(Glide.with(appCompatImageView.getContext()).load(Integer.valueOf(R$drawable.video_detail_ic_playing)).into((ImageView) baseViewHolder.getView(R$id.ivState)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (musicLikedMultiItemEntity.getState() == MusicLikedItemStateEnum.PLAYING) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        appCompatImageView.setVisibility(i11);
        baseViewHolder.getView(R$id.viewMask).setVisibility(appCompatImageView.getVisibility());
        MusicLikedDbBean musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean();
        if (musicLikedDbBean != null) {
            str = musicLikedDbBean.getPath();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) || m.f34545a.e()) {
            f11 = 1.0f;
        } else {
            f11 = 0.5f;
        }
        appCompatImageView.setAlpha(f11);
    }

    private final void E(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
        String str;
        float f11;
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getView(R$id.tvTitle);
        MusicLikedDbBean musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean();
        String str2 = null;
        if (musicLikedDbBean != null) {
            str = musicLikedDbBean.getTitle();
        } else {
            str = null;
        }
        appCompatTextView.setText(str);
        if (musicLikedMultiItemEntity.getState() == MusicLikedItemStateEnum.PLAYING) {
            appCompatTextView.setTextColor(androidx.core.content.b.getColor(appCompatTextView.getContext(), R$color.brand));
        } else {
            appCompatTextView.setTextColor(androidx.core.content.b.getColor(appCompatTextView.getContext(), R$color.text_01));
        }
        MusicLikedDbBean musicLikedDbBean2 = musicLikedMultiItemEntity.getMusicLikedDbBean();
        if (musicLikedDbBean2 != null) {
            str2 = musicLikedDbBean2.getPath();
        }
        if (!TextUtils.isEmpty(str2) || m.f34545a.e()) {
            f11 = 1.0f;
        } else {
            f11 = 0.5f;
        }
        appCompatTextView.setAlpha(f11);
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_music_liked_provider_layout;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(musicLikedMultiItemEntity, WebConstants.FIELD_ITEM);
        A(baseViewHolder, musicLikedMultiItemEntity);
        D(baseViewHolder, musicLikedMultiItemEntity);
        E(baseViewHolder, musicLikedMultiItemEntity);
        B(baseViewHolder, musicLikedMultiItemEntity);
        C(baseViewHolder, musicLikedMultiItemEntity);
    }

    /* renamed from: z */
    public void f(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity, List list) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(musicLikedMultiItemEntity, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.f(baseViewHolder, musicLikedMultiItemEntity, list);
        D(baseViewHolder, musicLikedMultiItemEntity);
        E(baseViewHolder, musicLikedMultiItemEntity);
    }

    private final void C(BaseViewHolder baseViewHolder, MusicLikedMultiItemEntity musicLikedMultiItemEntity) {
    }
}
