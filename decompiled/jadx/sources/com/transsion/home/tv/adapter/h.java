package com.transsion.home.tv.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.tv.bean.ImageInfo;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.i;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR.\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/transsion/home/tv/adapter/h;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/tv/bean/TvChannelItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "<init>", "()V", "holder", "item", "", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/tv/bean/TvChannelItem;)V", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "Lkotlin/Function1;", "", "F", "Lkotlin/jvm/functions/Function1;", "D1", "()Lkotlin/jvm/functions/Function1;", "G1", "(Lkotlin/jvm/functions/Function1;)V", "onPositionScroll", "", "value", "G", "Ljava/lang/String;", "E1", "()Ljava/lang/String;", "H1", "(Ljava/lang/String;)V", "selectedChannelId", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class h extends BaseQuickAdapter implements i {
    public static final int H = 8;
    private Function1<? super Integer, Unit> F = new g();
    private String G;

    public h() {
        super(R$layout.item_tv_channel, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit F1(int i11) {
        return Unit.f74408a;
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        this.F.invoke(Integer.valueOf(baseViewHolder.getBindingAdapterPosition()));
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, TvChannelItem tvChannelItem) {
        boolean z10;
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(tvChannelItem, WebConstants.FIELD_ITEM);
        if (tvChannelItem.getChannelId() == null || !Intrinsics.c(tvChannelItem.getChannelId(), this.G)) {
            z10 = false;
        } else {
            z10 = true;
        }
        baseViewHolder.itemView.setSelected(z10);
        BLTextView bLTextView = (BLTextView) baseViewHolder.getView(R$id.tvChannelName);
        String title = tvChannelItem.getTitle();
        String str2 = "";
        if (title == null) {
            title = str2;
        }
        bLTextView.setText(title);
        bLTextView.setSelected(z10);
        BLTextView bLTextView2 = (BLTextView) baseViewHolder.getView(R$id.tvLanguage);
        List<String> languageCodes = tvChannelItem.getLanguageCodes();
        String str3 = null;
        if (languageCodes != null) {
            str = (String) CollectionsKt.k0(languageCodes);
        } else {
            str = null;
        }
        if (str == null) {
            str = str2;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.g(upperCase, "toUpperCase(...)");
        bLTextView2.setText(upperCase);
        bLTextView2.setSelected(z10);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.ivSignalIcon);
        if (z10) {
            Intrinsics.e(Glide.with((View) imageView).asGif().load(Integer.valueOf(R$drawable.ic_tv_channel_signal)).into(imageView));
        } else {
            Glide.with((View) imageView).clear((View) imageView);
            imageView.setImageResource(R$drawable.ic_tv_channel_signal_dim);
        }
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.ivChannelFlag);
        ImageInfo countryFlagImage = tvChannelItem.getCountryFlagImage();
        if (countryFlagImage != null) {
            str3 = countryFlagImage.getUrl();
        }
        if (str3 != null) {
            str2 = str3;
        }
        if (TextUtils.isEmpty(str2)) {
            shapeableImageView.setImageResource(R$drawable.ic_tv_country_flag_default);
        } else {
            f.f61182a.m(getContext()).g(str2).l(str2).i(R$drawable.ic_tv_country_flag_default).d(shapeableImageView);
        }
    }

    public final Function1<Integer, Unit> D1() {
        return this.F;
    }

    public final String E1() {
        return this.G;
    }

    public final void G1(Function1<? super Integer, Unit> function1) {
        Intrinsics.h(function1, "<set-?>");
        this.F = function1;
    }

    public final void H1(String str) {
        int i11;
        if (!Intrinsics.c(this.G, str)) {
            String str2 = this.G;
            this.G = str;
            Iterator<Object> it = getData().iterator();
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i11 = -1;
                if (!it.hasNext()) {
                    i13 = -1;
                    break;
                } else if (Intrinsics.c(((TvChannelItem) it.next()).getChannelId(), str2)) {
                    break;
                } else {
                    i13++;
                }
            }
            Iterator<Object> it2 = getData().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (Intrinsics.c(((TvChannelItem) it2.next()).getChannelId(), str)) {
                    i11 = i12;
                    break;
                } else {
                    i12++;
                }
            }
            if (i13 >= 0) {
                notifyItemChanged(i13);
            }
            if (i11 >= 0) {
                notifyItemChanged(i11);
            }
        }
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }
}
