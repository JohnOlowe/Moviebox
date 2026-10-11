package com.transsion.home.tv.adapter;

import android.text.TextUtils;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.bean.ImageInfo;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nR$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/transsion/home/tv/adapter/l;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/tv/bean/CountryItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/tv/bean/CountryItem;)V", "", "F", "Ljava/lang/String;", "C1", "()Ljava/lang/String;", "D1", "(Ljava/lang/String;)V", "selectedCountryCode", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class l extends BaseQuickAdapter {
    public static final int G = 8;
    private String F;

    public l() {
        super(R$layout.item_tv_country, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, CountryItem countryItem) {
        boolean z10;
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(countryItem, WebConstants.FIELD_ITEM);
        String countryCode = countryItem.getCountryCode();
        int i11 = 0;
        if (countryCode == null || countryCode.length() == 0 || !Intrinsics.c(countryItem.getCountryCode(), this.F)) {
            z10 = false;
        } else {
            z10 = true;
        }
        BLTextView bLTextView = (BLTextView) baseViewHolder.getView(R$id.tvCountryName);
        String countryName = countryItem.getCountryName();
        String str2 = "";
        if (countryName == null) {
            countryName = str2;
        }
        bLTextView.setText(countryName);
        bLTextView.setSelected(z10);
        View view = baseViewHolder.getView(R$id.ivSelected);
        if (!z10) {
            i11 = 8;
        }
        view.setVisibility(i11);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.ivFlag);
        ImageInfo countryFlagImage = countryItem.getCountryFlagImage();
        if (countryFlagImage != null) {
            str = countryFlagImage.getUrl();
        } else {
            str = null;
        }
        if (str != null) {
            str2 = str;
        }
        if (TextUtils.isEmpty(str2)) {
            shapeableImageView.setImageResource(R$drawable.ic_tv_country_flag_default);
        } else {
            f.f61182a.m(getContext()).g(str2).l(str2).i(R$drawable.ic_tv_country_flag_default).d(shapeableImageView);
        }
    }

    public final String C1() {
        return this.F;
    }

    public final void D1(String str) {
        this.F = str;
    }
}
