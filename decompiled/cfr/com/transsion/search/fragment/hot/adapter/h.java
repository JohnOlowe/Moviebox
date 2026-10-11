/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.HotCover;
import com.transsion.search.bean.HotSubject;
import com.transsion.search.f;
import com.transsion.search.fragment.hot.adapter.g;
import com.transsion.search.widget.d;
import com.transsion.search.widget.d$a;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f$a;
import ej.f$b;
import java.util.Collection;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r6.i;

public final class h
extends BaseQuickAdapter
implements i {
    private final String F;
    private final int G;
    private final boolean H;
    private final String I;
    private final boolean J;

    public h(String string2, int n8, boolean bl, String string3) {
        boolean bl2;
        Intrinsics.h(string2, "parentCategory");
        Intrinsics.h(string3, "sugSource");
        int n9 = R$layout.item_search_hot_rank_inner;
        super(n9, null, 2, null);
        this.F = string2;
        this.G = n8;
        this.H = bl;
        this.I = string3;
        this.J = bl2 = ak.h.a.a();
    }

    public /* synthetic */ h(String string2, int n8, boolean bl, String string3, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 8) != 0) {
            string3 = "mb_sug";
        }
        this(string2, n8, bl, string3);
    }

    public static /* synthetic */ void B1(h h9, HotSubject hotSubject, int n8, View view) {
        h.D1(h9, hotSubject, n8, view);
    }

    private static final void D1(h h9, HotSubject hotSubject, int n8, View view) {
        Intrinsics.e(view);
        h9.F1(view, hotSubject, n8);
    }

    private final int E1() {
        int n8;
        Locale locale = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale(locale);
        n9 = n9 == (n8 = 1) ? 0x800005 : 0x800003;
        return n9;
    }

    private final void F1(View object, HotSubject object2, int n8) {
        Object object3 = d.a;
        String string2 = this.F;
        int n9 = this.G;
        boolean bl = this.J;
        String string3 = this.I;
        Object object4 = object2;
        ((d$a)object3).o((HotSubject)object2, n8, string2, n9, bl, string3);
        Object object5 = this.getContext();
        n8 = object5 instanceof Activity;
        if (n8 != 0) {
            object5 = this.getContext();
            object3 = "null cannot be cast to non-null type android.app.Activity";
            Intrinsics.f(object5, (String)object3);
            object5 = (Activity)object5;
            n8 = KeyboardUtils.g((Activity)object5) ? 1 : 0;
            if (n8 != 0) {
                object5 = this.getContext();
                Intrinsics.f(object5, (String)object3);
                object5 = (Activity)object5;
                KeyboardUtils.d((Activity)object5);
            }
        }
        object5 = ((HotSubject)object2).getSubjectType();
        object3 = SubjectType.SHORT_TV;
        int n10 = ((SubjectType)((Object)object3)).getValue();
        if (object5 != null && (n8 = ((Integer)object5).intValue()) == n10) {
            object3 = DownloadManagerApi.j.a();
            object = this.getContext();
            object5 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
            Intrinsics.f(object, (String)object5);
            object4 = object;
            object4 = (FragmentActivity)object;
            String string4 = ((HotSubject)object2).getOps();
            String string5 = ((HotSubject)object2).getSubjectId();
            int n11 = 320;
            String string6 = "search_hot_subject";
            string2 = "";
            String string7 = "download_subject";
            string3 = null;
            DownloadManagerApi.e0((DownloadManagerApi)object3, (FragmentActivity)object4, string6, string2, string4, string7, false, null, string5, null, n11, null);
        } else {
            object5 = TheRouter.c("/movie/detail");
            object3 = ((HotSubject)object2).getSubjectType();
            if (object3 != null) {
                n10 = (Integer)object3;
            } else {
                object3 = SubjectType.MOVIE;
                n10 = ((SubjectType)((Object)object3)).getValue();
            }
            object5 = ((Navigator)object5).F("subject_type", n10);
            object4 = ((HotSubject)object2).getSubjectId();
            object5 = ((Navigator)object5).K("id", (String)object4);
            object2 = ((HotSubject)object2).getOps();
            object2 = ((Navigator)object5).K("ops", (String)object2);
            object = ((View)object).getContext();
            n8 = 2;
            n10 = 0;
            object3 = null;
            Navigator.x((Navigator)object2, (Context)object, null, n8, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    protected void C1(BaseViewHolder baseViewHolder, HotSubject object) {
        CharSequence charSequence;
        block30: {
            Object object2;
            block32: {
                block31: {
                    boolean bl;
                    void var5_22;
                    int n8;
                    Object object3;
                    int n9;
                    Object object4;
                    float f9;
                    int n10;
                    Object object5;
                    float f10;
                    int n11;
                    Intrinsics.h(baseViewHolder, "holder");
                    charSequence = "item";
                    Intrinsics.h(object, (String)charSequence);
                    int n12 = this.g0(object);
                    boolean n82 = ((HotSubject)object).isMusicType();
                    int n13 = 2;
                    float f11 = 2.8E-45f;
                    int n14 = 1;
                    float f12 = Float.MIN_VALUE;
                    if (n82) {
                        int n15 = R$id.search_hot_rank_item_image_linear;
                        object2 = baseViewHolder.getView(n15);
                        n11 = this.H;
                        if (n11 != 0) {
                            n11 = n13;
                            f10 = f11;
                        } else {
                            n11 = n14;
                            f10 = f12;
                        }
                        object5 = ((View)object2).getLayoutParams();
                        f10 = n11;
                        ((ViewGroup.LayoutParams)object5).width = n10 = a0.a(80.0f * f10);
                        object5 = ((View)object2).getLayoutParams();
                        n10 = 1110704128;
                        f9 = 45.0f;
                        ((ViewGroup.LayoutParams)object5).height = n11 = a0.a(f10 *= f9);
                        object4 = ((View)object2).getLayoutParams();
                        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object4);
                        int n16 = R$id.search_hot_rank_item_title_text;
                        object2 = (TextView)baseViewHolder.getView(n16);
                        ((TextView)object2).setMaxLines(n14);
                    }
                    int n17 = R$id.iv_vip_type;
                    object2 = (ImageView)baseViewHolder.getView(n17);
                    n11 = R$id.search_hot_rank_item_index_text;
                    object4 = (TextView)baseViewHolder.getView(n11);
                    object5 = ((HotSubject)object).getVipInfo();
                    n10 = 8;
                    f9 = 1.1E-44f;
                    Object object6 = "";
                    if (object5 != null && (object5 = ((VipInfo)object5).getRequireMemberType()) != null && (n9 = ((Integer)object5).intValue()) == n14) {
                        ((View)object2).setVisibility(0);
                        ((View)object4).setVisibility(n10);
                        object3 = Glide.with(this.getContext());
                        object4 = ((HotSubject)object).getVipInfo();
                        if (object4 == null || (object4 = ((VipInfo)object4).getMemberIcon()) == null) {
                            object4 = object6;
                        }
                        object3 = ((RequestManager)object3).load((String)object4);
                        n11 = com.tn.lib.widget.R$drawable.icon_subject_premium;
                        object3 = (RequestBuilder)((BaseRequestOptions)object3).placeholder(n11);
                        object2 = ((RequestBuilder)object3).into((ImageView)object2);
                        Intrinsics.e(object2);
                    } else {
                        void var5_13;
                        ((View)object2).setVisibility(n10);
                        ((View)object4).setVisibility(0);
                        int n18 = R$drawable.bg_hot_subject_no4;
                        if (n12 != 0) {
                            if (n12 != n14) {
                                if (n12 == n13) {
                                    int n19 = R$drawable.bg_hot_subject_no3;
                                }
                            } else {
                                int n20 = R$drawable.bg_hot_subject_no2;
                            }
                        } else {
                            int n21 = R$drawable.bg_hot_subject_no1;
                        }
                        n13 = R$id.search_hot_rank_item_index_text;
                        n11 = n12 + 1;
                        object4 = String.valueOf(n11);
                        baseViewHolder.setText(n13, (CharSequence)object4);
                        n13 = R$id.search_hot_rank_item_index_text;
                        baseViewHolder.setBackgroundResource(n13, (int)var5_13);
                    }
                    boolean bl2 = this.J;
                    if (bl2) {
                        int n22 = R$id.search_hot_rank_item_image_linear;
                        baseViewHolder.setGone(n22, n14 != 0);
                    } else {
                        object2 = ej.f.a;
                        object3 = this.getContext();
                        object2 = ((f$a)object2).m((Context)object3);
                        object3 = ((HotSubject)object).getCover();
                        if (object3 == null || (object3 = ((HotCover)object3).getUrl()) == null) {
                            object3 = object6;
                        }
                        object2 = ((f$b)object2).g((String)object3);
                        object3 = ((HotSubject)object).getCover();
                        if (object3 == null || (object3 = ((HotCover)object3).getThumbnail()) == null) {
                            object3 = object6;
                        }
                        object2 = ((f$b)object2).l((String)object3);
                        f11 = 50.0f;
                        n13 = a0.a(f11);
                        object2 = ((f$b)object2).m(n13);
                        n13 = R$id.search_hot_rank_item_image;
                        object3 = (ImageView)baseViewHolder.getView(n13);
                        ((f$b)object2).d((ImageView)object3);
                    }
                    int n23 = R$id.search_hot_rank_item_title_text;
                    object3 = ((HotSubject)object).getTitle();
                    baseViewHolder.setText(n23, (CharSequence)object3);
                    int n24 = R$id.search_hot_rank_item_title_text;
                    object2 = (TextView)baseViewHolder.getView(n24);
                    n13 = this.E1();
                    ((TextView)object2).setGravity(n13);
                    int n25 = R$id.search_hot_rank_item_subtitle_text;
                    object2 = (TextView)baseViewHolder.getView(n25);
                    n13 = this.E1();
                    ((TextView)object2).setGravity(n13);
                    object2 = baseViewHolder.itemView;
                    object3 = new g(this, (HotSubject)object, n12);
                    ((View)object2).setOnClickListener((View.OnClickListener)object3);
                    n12 = R$id.search_hot_rank_item_corner;
                    object2 = ((HotSubject)object).getCorner();
                    if (object2 != null && (n8 = object2.length()) != 0) {
                        boolean bl3 = false;
                        object2 = null;
                    } else {
                        int n26 = n14;
                    }
                    baseViewHolder.setGone(n12, (boolean)var5_22);
                    n12 = R$id.search_hot_rank_item_corner;
                    object2 = ((HotSubject)object).getCorner();
                    if (object2 == null) {
                        object2 = object6;
                    }
                    baseViewHolder.setText(n12, (CharSequence)object2);
                    charSequence = new SpannableStringBuilder();
                    object2 = this.getContext();
                    n13 = com.transsion.moviedetailapi.g.a(((HotSubject)object).getSubjectType());
                    object2 = f.a((Context)object2, n13);
                    object3 = "\ufffc";
                    ((SpannableStringBuilder)charSequence).append((CharSequence)object3);
                    n11 = 33;
                    f10 = 4.6E-44f;
                    ((SpannableStringBuilder)charSequence).setSpan(object2, 0, n14, n11);
                    ((SpannableStringBuilder)charSequence).append((CharSequence)object3);
                    object2 = f.b(this.getContext());
                    n9 = ((SpannableStringBuilder)charSequence).length() - n14;
                    n10 = ((SpannableStringBuilder)charSequence).length();
                    ((SpannableStringBuilder)charSequence).setSpan(object2, n9, n10, n11);
                    object2 = ((HotSubject)object).getImdbRatingValue();
                    if (object2 != null && !(bl = ((HotSubject)object).isMusicType())) {
                        object2 = this.getContext();
                        n9 = R$drawable.ic_search_result_star;
                        object2 = f.a((Context)object2, n9);
                        ((SpannableStringBuilder)charSequence).append((CharSequence)object3);
                        n9 = ((SpannableStringBuilder)charSequence).length() - n14;
                        n10 = ((SpannableStringBuilder)charSequence).length();
                        ((SpannableStringBuilder)charSequence).setSpan(object2, n9, n10, n11);
                        ((SpannableStringBuilder)charSequence).append(" ");
                        object2 = ((HotSubject)object).getImdbRatingValue();
                        ((SpannableStringBuilder)charSequence).append((CharSequence)object2);
                        n9 = com.blankj.utilcode.util.h.a(R$color.yellow_60);
                        object2 = new ForegroundColorSpan(n9);
                        object5 = ((HotSubject)object).getImdbRatingValue();
                        if (object5 != null) {
                            n9 = ((String)object5).length();
                        } else {
                            n9 = 0;
                            object5 = null;
                        }
                        n10 = ((SpannableStringBuilder)charSequence).length() - n9;
                        n9 = ((SpannableStringBuilder)charSequence).length();
                        ((SpannableStringBuilder)charSequence).setSpan(object2, n10, n9, n11);
                        ((SpannableStringBuilder)charSequence).append((CharSequence)object3);
                        object2 = f.b(this.getContext());
                        n9 = ((SpannableStringBuilder)charSequence).length() - n14;
                        n10 = ((SpannableStringBuilder)charSequence).length();
                        ((SpannableStringBuilder)charSequence).setSpan(object2, n9, n10, n11);
                    }
                    if ((object2 = ((HotSubject)object).getReleaseDate()) != null) {
                        object2 = ((HotSubject)object).getReleaseDate();
                        if (object2 != null) {
                            object6 = object2;
                        }
                        int n27 = ((String)object6).length();
                        n9 = 4;
                        if (n27 >= n9) {
                            object6 = ((String)object6).substring(0, n9);
                            object2 = "substring(...)";
                            Intrinsics.g(object6, (String)object2);
                        }
                        ((SpannableStringBuilder)charSequence).append((CharSequence)object6);
                        ((SpannableStringBuilder)charSequence).append((CharSequence)object3);
                        object2 = f.b(this.getContext());
                        n9 = ((SpannableStringBuilder)charSequence).length() - n14;
                        n10 = ((SpannableStringBuilder)charSequence).length();
                        ((SpannableStringBuilder)charSequence).setSpan(object2, n9, n10, n11);
                    }
                    if ((object2 = ((HotSubject)object).getCountryName()) != null) {
                        object2 = ((HotSubject)object).getCountryName();
                        ((SpannableStringBuilder)charSequence).append((CharSequence)object2);
                        ((SpannableStringBuilder)charSequence).append((CharSequence)object3);
                        object2 = f.b(this.getContext());
                        n13 = ((SpannableStringBuilder)charSequence).length() - n14;
                        n14 = ((SpannableStringBuilder)charSequence).length();
                        ((SpannableStringBuilder)charSequence).setSpan(object2, n13, n14, n11);
                    }
                    if ((object2 = ((HotSubject)object).getGenre()) == null) break block30;
                    object3 = ((HotSubject)object).getGenre();
                    if (object3 == null) break block31;
                    String[] stringArray = new String[]{","};
                    n10 = 6;
                    f9 = 8.4E-45f;
                    object6 = null;
                    n11 = 0;
                    f10 = 0.0f;
                    object4 = null;
                    n9 = 0;
                    object5 = null;
                    object = StringsKt.S0((CharSequence)object3, stringArray, false, 0, n10, null);
                    if (object != null) break block32;
                }
                object = CollectionsKt.l();
            }
            object2 = object;
            object2 = (Collection)object;
            boolean bl = object2.isEmpty();
            if (!bl) {
                object = (CharSequence)object.get(0);
                ((SpannableStringBuilder)charSequence).append((CharSequence)object);
            }
        }
        int n28 = R$id.search_hot_rank_item_subtitle_text;
        ((TextView)baseViewHolder.getView(n28)).setText(charSequence);
    }
}

