/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import ak.t;
import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1;
import com.transsion.home.adapter.suboperate.adapter.i;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;
import uh.b$a;

public final class SubBannerChildPagerAdapter$SubViewPagerViewHolder
extends RecyclerView$b0 {
    private final int a;
    private final OperateItem b;
    private final ImageView c;
    private final ImageView d;
    private final TextView e;
    private final TextView f;

    public SubBannerChildPagerAdapter$SubViewPagerViewHolder(View view, int n8, OperateItem object) {
        Intrinsics.h(view, "itemView");
        Intrinsics.h(object, "operateItem");
        super(view);
        this.a = n8;
        this.b = object;
        n8 = R$id.contentIV;
        Object object2 = view.findViewById(n8);
        object = "findViewById(...)";
        Intrinsics.g(object2, (String)object);
        object2 = (ImageView)object2;
        this.c = object2;
        n8 = R$id.playIV;
        object2 = view.findViewById(n8);
        Intrinsics.g(object2, (String)object);
        object2 = (ImageView)object2;
        this.d = object2;
        n8 = R$id.titleTV;
        object2 = view.findViewById(n8);
        Intrinsics.g(object2, (String)object);
        object2 = (TextView)object2;
        this.e = object2;
        n8 = R$id.desTV;
        view = view.findViewById(n8);
        Intrinsics.g(view, (String)object);
        view = (TextView)view;
        this.f = view;
    }

    public static /* synthetic */ Unit f(BannerData bannerData, SubBannerChildPagerAdapter$SubViewPagerViewHolder subBannerChildPagerAdapter$SubViewPagerViewHolder, int n8, View view) {
        return SubBannerChildPagerAdapter$SubViewPagerViewHolder.h(bannerData, subBannerChildPagerAdapter$SubViewPagerViewHolder, n8, view);
    }

    private static final Unit h(BannerData object, SubBannerChildPagerAdapter$SubViewPagerViewHolder subBannerChildPagerAdapter$SubViewPagerViewHolder, int n8, View object2) {
        Object object3 = "it";
        Intrinsics.h(object2, (String)object3);
        object2 = ((BannerData)object).getDeepLink();
        if (object2 != null) {
            object3 = m.a;
            boolean bl = ((m)object3).e();
            if (!bl) {
                object = uh.b.a;
                int n9 = R$string.no_network_toast;
                ((b$a)object).d(n9);
                return Unit.a;
            }
            object3 = com.transsion.baselib.helper.b.a;
            String string2 = ((BannerData)object).getOps();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append("&module_name=opt_banner_free&autoPlay=true&ops=");
            stringBuilder.append(string2);
            object2 = Uri.parse(stringBuilder.toString());
            object2 = ((com.transsion.baselib.helper.b)object3).g((Uri)object2);
            if (object2 != null) {
                k.o((Uri)object2);
            }
            object2 = DownloadManagerApi.j;
            object3 = ((DownloadManagerApi$a)object2).a();
            string2 = ((BannerData)object).getSubjectId();
            int n10 = 12;
            stringBuilder = null;
            boolean bl2 = DownloadManagerApi.x0((DownloadManagerApi)object3, string2, null, false, false, n10, null);
            object2 = bl2 ? "play_subject" : "download_subject";
            subBannerChildPagerAdapter$SubViewPagerViewHolder.j((BannerData)object, n8, (String)object2);
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final SpannableString i(Subject var1_1) {
        var2_2 = 3;
        var3_3 = 0;
        var4_4 = null;
        var5_5 = new StringBuilder();
        var6_6 = var1_1.getReleaseDate();
        var7_7 = var1_1.getGenre();
        if (var7_7 == null) ** GOTO lbl-1000
        var9_9 = ',';
        var8_8 = new char[]{var9_9};
        var10_10 = 6;
        var11_11 = 0;
        var12_12 = 0;
        var13_13 = null;
        var14_14 = 0;
        var15_15 = null;
        var1_1 = StringsKt.R0(var7_7, var8_8, false, 0, var10_10, null);
        if (var1_1 != null) {
            var1_1 = (String)CollectionsKt.k0((List)var1_1);
        } else lbl-1000:
        // 2 sources

        {
            var9_9 = '\u0000';
            var1_1 = null;
        }
        var7_7 = " | ";
        if (var6_6 != null && (var16_16 = var6_6.length()) != 0) {
            var5_5.append((String)var7_7);
            var5_5.append((String)var6_6);
        }
        if (var1_1 != null) {
            var5_5.append((String)var7_7);
            var5_5.append((String)var1_1);
        }
        var7_7 = new SpannableString(var5_5);
        var16_16 = 17;
        if (var6_6 != null && (var12_12 = var6_6.length()) != 0) {
            var15_15 = Utils.a().getResources();
            var10_10 = R$color.white_20;
            var14_14 = var15_15.getColor(var10_10);
            var13_13 = new ForegroundColorSpan(var14_14);
            var17_17 = Utils.a().getResources();
            var11_11 = R$color.white_60;
            var10_10 = var17_17.getColor(var11_11);
            var15_15 = new ForegroundColorSpan(var10_10);
            var7_7.setSpan(var13_13, 0, var2_2, var16_16);
            var3_3 = var6_6.length() + var2_2;
            var7_7.setSpan(var15_15, var2_2, var3_3, var16_16);
        }
        if (var1_1 != null && (var9_9 = var5_5.indexOf((String)var1_1)) >= var2_2) {
            var6_6 = Utils.a().getResources();
            var12_12 = R$color.white_20;
            var18_18 = var6_6.getColor(var12_12);
            var4_4 = new ForegroundColorSpan(var18_18);
            var13_13 = Utils.a().getResources();
            var14_14 = R$color.white_60;
            var12_12 = var13_13.getColor(var14_14);
            var6_6 = new ForegroundColorSpan(var12_12);
            var2_2 = var9_9 + -3;
            var7_7.setSpan(var4_4, var2_2, var9_9, var16_16);
            var2_2 = var5_5.length();
            var7_7.setSpan(var6_6, var9_9, var2_2, var16_16);
        }
        return var7_7;
    }

    private final void j(BannerData object, int n8, String string2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = "click_banner_poster";
        hashMap.put("event_type", string3);
        String string4 = "sequence";
        Object object2 = String.valueOf(n8);
        hashMap.put(string4, (String)object2);
        hashMap.put("module_name", string2);
        n8 = this.a;
        object2 = String.valueOf(n8);
        string2 = "tabId";
        hashMap.put(string2, (String)object2);
        if (object != null) {
            il.b.c((BannerData)object, hashMap);
        }
        il.b.a(this.b, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.a;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    /*
     * WARNING - void declaration
     */
    private final void k(BannerData bannerData, ImageView imageView) {
        void var5_7;
        Object object;
        if (bannerData != null) {
            object = bannerData.getHasResource();
            Boolean bl = Boolean.TRUE;
            boolean n8 = Intrinsics.c(object, bl);
        } else {
            boolean bl = false;
            object = null;
        }
        if (var5_7 != false) {
            int n8;
            int n9;
            object = t.a;
            boolean bl = ((t)object).b();
            if (bl && (n9 = bannerData.getSubjectType()) != (n8 = ((SubjectType)((Object)(object = SubjectType.SHORT_TV))).getValue())) {
                n9 = R$drawable.ic_trending_play;
                imageView.setImageResource(n9);
            } else {
                n9 = R$drawable.ic_trending_download;
                imageView.setImageResource(n9);
            }
        } else {
            int n10 = R$drawable.ic_trending_arrow;
            imageView.setImageResource(n10);
        }
    }

    public final void g(BannerData bannerData, int n8) {
        Object object;
        Object object2;
        Object object3;
        int n9;
        Object object4;
        int n10;
        Intrinsics.h(bannerData, "bannerData");
        Object object5 = bannerData.getSubject();
        int n11 = 0;
        CharSequence charSequence = null;
        if (object5 == null || (object5 = ((Subject)object5).getCover()) == null || (object5 = ((Cover)object5).getUrl()) == null) {
            object5 = bannerData.getImage();
            if (object5 != null) {
                object5 = ((Image)object5).getUrl();
            } else {
                n10 = 0;
                object5 = null;
            }
        }
        if ((object4 = bannerData.getSubject()) == null || (object4 = ((Subject)object4).getCover()) == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
            object4 = bannerData.getImage();
            if (object4 != null) {
                object4 = ((Image)object4).getThumbnail();
            } else {
                n9 = 0;
                object4 = null;
            }
        }
        boolean bl = bannerData.getBuiltIn();
        Object object6 = "";
        if (bl) {
            object4 = y0.b();
            object3 = o0.a((CoroutineContext)object4);
            SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1 subBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1 = new SubBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1((String)object5, this, null);
            int n12 = 3;
            object2 = null;
            kotlinx.coroutines.i.d((n0)object3, null, null, subBannerChildPagerAdapter$SubViewPagerViewHolder$bindData$1, n12, null);
        } else {
            object = ej.f.a;
            object3 = this.c.getContext();
            object2 = "getContext(...)";
            Intrinsics.g(object3, (String)object2);
            object = ((f$a)object).m((Context)object3);
            if (object5 == null) {
                object5 = object6;
            }
            object5 = ((f$b)object).g((String)object5);
            if (object4 == null) {
                object4 = object6;
            }
            object5 = ((f$b)object5).l((String)object4);
            n9 = R$mipmap.ic_img_placeholder;
            object5 = ((f$b)object5).i(n9);
            n9 = dk.a.b(40);
            object5 = ((f$b)object5).m(n9);
            n9 = dk.a.b(56);
            object5 = ((f$b)object5).c(n9);
            object4 = this.c;
            ((f$b)object5).d((ImageView)object4);
        }
        object5 = this.itemView;
        n9 = 0;
        object4 = null;
        ((View)object5).setClickable(false);
        object5 = bannerData.getSubject();
        if (object5 != null) {
            object = this.e;
            object3 = ((Subject)object5).getTitle();
            if (object3 != null) {
                object6 = object3;
            }
            ((TextView)object).setText((CharSequence)object6);
            object = this.i((Subject)object5);
            int n13 = object.length();
            if (n13 > 0) {
                object6 = this.f;
                ((TextView)object6).setText((CharSequence)object);
                object = this.f;
                object5 = ((Subject)object5).getSubjectType();
                n10 = g.a((Integer)object5);
                ((TextView)object).setCompoundDrawablesWithIntrinsicBounds(n10, 0, 0, 0);
            }
        }
        if ((object5 = bannerData.getSubject()) == null) {
            object5 = this.e;
            object = bannerData.getContent();
            ((TextView)object5).setText((CharSequence)object);
            object5 = this.f;
            ((TextView)object5).setText(null);
        }
        if ((object5 = this.f.getText()) == null || (n10 = object5.length()) == 0) {
            object5 = this.f;
            ((TextView)object5).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        if ((charSequence = ((TextView)(object5 = this.f)).getText()) != null && (n11 = charSequence.length()) != 0) {
            n11 = 0;
            charSequence = null;
        } else {
            n11 = 1;
        }
        if (n11 != 0) {
            n9 = 8;
        }
        ((View)object5).setVisibility(n9);
        object = this.itemView;
        Intrinsics.g(object, "itemView");
        object2 = new i(bannerData, this, n8);
        jg.c.c((View)object, 0L, (Function1)object2, 1, null);
        ImageView imageView = this.d;
        this.k(bannerData, imageView);
    }

    public final ImageView getImageView() {
        return this.c;
    }
}

