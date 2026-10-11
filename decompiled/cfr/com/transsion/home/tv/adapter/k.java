/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLFrameLayout;
import com.noober.background.view.BLTextView;
import com.transsion.home.R$dimen;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.adapter.j;
import com.transsion.home.tv.bean.ImageInfo;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class k
extends BaseItemProvider {
    private final Function2 e;
    private final Function0 f;

    public k(Function2 function2, Function0 function0) {
        Intrinsics.h(function2, "click");
        Intrinsics.h(function0, "firstChannelId");
        this.e = function2;
        this.f = function0;
    }

    private static final void A(k object, TvChannelItem tvChannelItem, BaseViewHolder object2, View view) {
        object = ((k)object).e;
        object2 = ((RecyclerView$b0)object2).getBindingAdapterPosition();
        object.invoke(tvChannelItem, object2);
    }

    public static /* synthetic */ void y(k k8, TvChannelItem tvChannelItem, BaseViewHolder baseViewHolder, View view) {
        k.A(k8, tvChannelItem, baseViewHolder, view);
    }

    public int l() {
        return PostItemType.TV_CHANNEL_ITEM.ordinal();
    }

    public int m() {
        return R$layout.item_tv_channel;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void z(BaseViewHolder baseViewHolder, OperateItem parcelable) {
        int n8;
        int n9;
        Intrinsics.h(baseViewHolder, "helper");
        Object object = "item";
        Intrinsics.h(parcelable, (String)object);
        parcelable = ((OperateItem)parcelable).getTvChannelItem();
        if (parcelable == null) {
            return;
        }
        int n10 = R$id.tvChannelName;
        object = (BLTextView)baseViewHolder.getView(n10);
        Object object2 = ((TvChannelItem)parcelable).getTitle();
        Object object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        ((TextView)object).setText((CharSequence)object2);
        n10 = R$id.tvLanguage;
        object = (BLTextView)baseViewHolder.getView(n10);
        object2 = ((TvChannelItem)parcelable).getLanguageCodes();
        Object object4 = null;
        if (object2 != null) {
            object2 = (String)CollectionsKt.k0((List)object2);
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 == null) {
            object2 = object3;
        }
        Object object5 = Locale.ROOT;
        object2 = ((String)object2).toUpperCase((Locale)object5);
        object5 = "toUpperCase(...)";
        Intrinsics.g(object2, (String)object5);
        ((TextView)object).setText((CharSequence)object2);
        n10 = R$id.ivChannelFlag;
        object = (ShapeableImageView)baseViewHolder.getView(n10);
        object2 = ((TvChannelItem)parcelable).getCountryFlagImage();
        if (object2 != null) {
            object2 = ((ImageInfo)object2).getUrl();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null) {
            object3 = object2;
        }
        n9 = TextUtils.isEmpty((CharSequence)object3);
        if (n9 != 0) {
            n9 = R$drawable.ic_tv_country_flag_default;
            ((AppCompatImageView)object).setImageResource(n9);
        } else {
            object2 = ej.f.a;
            object5 = this.k();
            object2 = ((f$a)object2).m((Context)object5).g((String)object3).l((String)object3);
            n8 = R$drawable.ic_tv_country_flag_default;
            object2 = ((f$b)object2).i(n8);
            ((f$b)object2).d((ImageView)object);
        }
        n10 = R$id.btnWatch;
        object = (BLFrameLayout)baseViewHolder.getView(n10);
        object2 = ((TvChannelItem)parcelable).getChannelId();
        if (object2 != null && (n9 = (int)(Intrinsics.c(object2 = ((TvChannelItem)parcelable).getChannelId(), object3 = this.f.invoke()) ? 1 : 0)) != 0) {
            n9 = 1;
        } else {
            n9 = 0;
            object2 = null;
        }
        object3 = this.k().getResources();
        int n11 = n9 != 0 ? R$dimen.dp_4 : R$dimen.dp_16;
        n8 = ((Resources)object3).getDimensionPixelSize(n11);
        if (n9 != 0) {
            object2 = this.k().getResources();
            n11 = R$dimen.dp_8;
        } else {
            object2 = this.k().getResources();
            n11 = R$dimen.dp_16;
        }
        n9 = ((Resources)object2).getDimensionPixelSize(n11);
        object5 = ((View)object).getLayoutParams();
        boolean bl = object5 instanceof ConstraintLayout$b;
        if (bl) {
            object4 = object5;
            object4 = (ConstraintLayout$b)object5;
        }
        if (object4 != null) {
            ((ViewGroup.MarginLayoutParams)object4).topMargin = n8;
            ((ViewGroup.MarginLayoutParams)object4).bottomMargin = n9;
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object4);
        }
        object = baseViewHolder.itemView;
        object2 = new j(this, (TvChannelItem)parcelable, baseViewHolder);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

