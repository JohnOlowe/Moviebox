/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.tv.adapter.g;
import com.transsion.home.tv.bean.ImageInfo;
import com.transsion.home.tv.bean.TvChannelItem;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class h
extends BaseQuickAdapter
implements i {
    public static final int H = 8;
    private Function1 F;
    private String G;

    public h() {
        int n8 = R$layout.item_tv_channel;
        super(n8, null, 2, null);
        g g9 = new g();
        this.F = g9;
    }

    public static /* synthetic */ Unit B1(int n8) {
        return h.F1(n8);
    }

    private static final Unit F1(int n8) {
        return Unit.a;
    }

    public void B0(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        super.B0((BaseViewHolder)object);
        Function1 function1 = this.F;
        object = ((RecyclerView$b0)object).getBindingAdapterPosition();
        function1.invoke(object);
    }

    protected void C1(BaseViewHolder object, TvChannelItem object2) {
        int n8;
        Object object3;
        int n9;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object4 = ((TvChannelItem)object2).getChannelId();
        if (object4 != null && (n9 = Intrinsics.c(object4 = ((TvChannelItem)object2).getChannelId(), object3 = this.G)) != 0) {
            n9 = 1;
        } else {
            n9 = 0;
            object4 = null;
        }
        ((RecyclerView$b0)object).itemView.setSelected(n9 != 0);
        int n10 = R$id.tvChannelName;
        object3 = (BLTextView)((BaseViewHolder)object).getView(n10);
        Object object5 = ((TvChannelItem)object2).getTitle();
        String string2 = "";
        if (object5 == null) {
            object5 = string2;
        }
        ((TextView)object3).setText((CharSequence)object5);
        ((View)object3).setSelected(n9 != 0);
        n10 = R$id.tvLanguage;
        object3 = (BLTextView)((BaseViewHolder)object).getView(n10);
        object5 = ((TvChannelItem)object2).getLanguageCodes();
        String string3 = null;
        if (object5 != null) {
            object5 = (String)CollectionsKt.k0((List)object5);
        } else {
            n8 = 0;
            object5 = null;
        }
        if (object5 == null) {
            object5 = string2;
        }
        Object object6 = Locale.ROOT;
        object5 = ((String)object5).toUpperCase((Locale)object6);
        object6 = "toUpperCase(...)";
        Intrinsics.g(object5, (String)object6);
        ((TextView)object3).setText((CharSequence)object5);
        ((View)object3).setSelected(n9 != 0);
        n10 = R$id.ivSignalIcon;
        object3 = (ImageView)((BaseViewHolder)object).getView(n10);
        if (n9 != 0) {
            object4 = Glide.with((View)object3).asGif();
            n8 = R$drawable.ic_tv_channel_signal;
            object5 = n8;
            object4 = ((RequestBuilder)object4).load((Integer)object5).into((ImageView)object3);
            Intrinsics.e(object4);
        } else {
            object4 = Glide.with((View)object3);
            ((RequestManager)object4).clear((View)object3);
            n9 = R$drawable.ic_tv_channel_signal_dim;
            ((ImageView)object3).setImageResource(n9);
        }
        n9 = R$id.ivChannelFlag;
        object = (ShapeableImageView)((BaseViewHolder)object).getView(n9);
        object2 = ((TvChannelItem)object2).getCountryFlagImage();
        if (object2 != null) {
            string3 = ((ImageInfo)object2).getUrl();
        }
        if (string3 != null) {
            string2 = string3;
        }
        int n11 = TextUtils.isEmpty(string2);
        if (n11 != 0) {
            n11 = R$drawable.ic_tv_country_flag_default;
            ((AppCompatImageView)object).setImageResource(n11);
        } else {
            object2 = f.a;
            object4 = this.getContext();
            object2 = ((f$a)object2).m((Context)object4).g(string2).l(string2);
            n9 = R$drawable.ic_tv_country_flag_default;
            object2 = ((f$b)object2).i(n9);
            ((f$b)object2).d((ImageView)object);
        }
    }

    public final Function1 D1() {
        return this.F;
    }

    public final String E1() {
        return this.G;
    }

    public final void G1(Function1 function1) {
        Intrinsics.h(function1, "<set-?>");
        this.F = function1;
    }

    public final void H1(String string2) {
        boolean bl;
        int n8;
        int n9;
        int n10;
        Object object;
        Object object2;
        block7: {
            object2 = this.G;
            boolean bl2 = Intrinsics.c(object2, string2);
            if (bl2) {
                return;
            }
            object2 = this.G;
            this.G = string2;
            object = this.getData().iterator();
            n10 = 0;
            n9 = 0;
            while (true) {
                boolean bl3 = object.hasNext();
                n8 = -1;
                if (!bl3) break;
                String string3 = ((TvChannelItem)object.next()).getChannelId();
                bl3 = Intrinsics.c(string3, object2);
                if (!bl3) {
                    ++n9;
                    continue;
                }
                break block7;
                break;
            }
            n9 = n8;
        }
        object2 = this.getData().iterator();
        while (bl = object2.hasNext()) {
            object = ((TvChannelItem)object2.next()).getChannelId();
            bl = Intrinsics.c(object, string2);
            if (bl) {
                n8 = n10;
                break;
            }
            ++n10;
        }
        if (n9 >= 0) {
            this.notifyItemChanged(n9);
        }
        if (n8 >= 0) {
            this.notifyItemChanged(n8);
        }
    }
}

