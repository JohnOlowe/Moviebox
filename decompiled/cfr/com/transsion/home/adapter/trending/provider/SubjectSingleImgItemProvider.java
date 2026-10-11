/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import ak.t;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider$convert$2$1;
import com.transsion.home.adapter.trending.provider.b;
import com.transsion.home.adapter.trending.provider.n0;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsnet.downloader.widget.DownloadView;
import dk.a;
import ej.f;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import jg.c;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class SubjectSingleImgItemProvider
extends b {
    private final boolean e;
    private final int f;
    private final double g;
    private BaseViewHolder h;

    public SubjectSingleImgItemProvider(boolean bl) {
        double d9;
        int n8;
        this.e = bl;
        int n9 = y.e();
        int n10 = y.c();
        this.f = n8 = Math.min(n9, n10);
        this.g = d9 = (double)n8 * 0.5;
    }

    public static /* synthetic */ Unit D(Subject subject, boolean bl, boolean bl2, long l8) {
        return SubjectSingleImgItemProvider.F(subject, bl, bl2, l8);
    }

    private static final Unit F(Subject subject, boolean bl, boolean bl2, long l8) {
        subject.setLoadCoverSuccess(bl);
        subject.setCoverCache(bl2);
        subject.setLoadCoverDuration(l8);
        return Unit.a;
    }

    private final String G(int n8) {
        int n9 = n8 / 3600;
        int n10 = n8 % 3600 / 60;
        Integer n11 = n9;
        Integer n12 = n10;
        Object object = Integer.valueOf(n8 %= 60);
        int n13 = 3;
        Object[] objectArray = new Object[n13];
        objectArray[0] = n11;
        objectArray[1] = n12;
        objectArray[2] = object;
        object = Arrays.copyOf(objectArray, n13);
        object = String.format("%02d:%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    /*
     * Unable to fully structure code
     */
    public void E(BaseViewHolder var1_1, OperateItem var2_2) {
        block26: {
            block30: {
                block29: {
                    block28: {
                        block27: {
                            Intrinsics.h(var1_1, "helper");
                            var3_3 = "item";
                            Intrinsics.h(var2_2, (String)var3_3);
                            var2_2 = var2_2.getFeedsSubject();
                            if (var2_2 == null || (var3_3 = var2_2.getSubjectId()) == null || (var4_4 = var3_3.length()) == 0) break block26;
                            var4_4 = (int)this.e;
                            if (var4_4 != 0 && (var3_3 = (ConstraintLayout)var1_1.getViewOrNull(var4_4 = R$id.cl_cover)) != null) {
                                var5_5 = var3_3.getLayoutParams();
                                var5_5.height = var6_6 = dk.a.b(122);
                                var7_7 = this.g;
                                var6_6 = (int)var7_7;
                                var9_8 = dk.a.b(36);
                                var5_5.width = var6_6 -= var9_8;
                                var3_3.setLayoutParams((ViewGroup.LayoutParams)var5_5);
                            }
                            var4_4 = R$id.iv_cover;
                            var3_3 = (ShapeableImageView)var1_1.getViewOrNull(var4_4);
                            var10_9 = 0;
                            var5_5 = null;
                            if (var3_3 != null) {
                                var6_6 = (int)var2_2.getBuiltIn();
                                if (var6_6 != 0) {
                                    var11_10 = y0.c();
                                    var12_11 = o0.a((CoroutineContext)var11_10);
                                    var13_12 = new SubjectSingleImgItemProvider$convert$2$1((Subject)var2_2, (ShapeableImageView)var3_3, null);
                                    var14_13 = 3;
                                    var15_14 = null;
                                    var16_15 = 0;
                                    var17_16 = null;
                                    var18_17 = 0;
                                    var19_18 = null;
                                    i.d((kotlinx.coroutines.n0)var12_11, null, null, (Function2)var13_12, var14_13, null);
                                } else {
                                    var11_10 = ej.f.a;
                                    var12_11 = var3_3.getContext();
                                    Intrinsics.g(var12_11, "getContext(...)");
                                    var11_10 = var11_10.m((Context)var12_11);
                                    var12_11 = var2_2.getCover();
                                    var17_16 = "";
                                    if (var12_11 == null || (var12_11 = var12_11.getUrl()) == null) {
                                        var12_11 = var17_16;
                                    }
                                    var11_10 = var11_10.g((String)var12_11);
                                    var12_11 = var2_2.getCover();
                                    if (var12_11 != null && (var12_11 = var12_11.getThumbnail()) != null) {
                                        var17_16 = var12_11;
                                    }
                                    var11_10 = var11_10.l((String)var17_16);
                                    var9_8 = R$color.skeleton;
                                    var11_10 = var11_10.i(var9_8);
                                    var9_8 = this.f;
                                    var11_10 = var11_10.m(var9_8);
                                    var12_11 = new n0((Subject)var2_2);
                                    var11_10 = var11_10.b((Function3)var12_11);
                                    var11_10.d((ImageView)var3_3);
                                }
                            }
                            if ((var3_3 = (AppCompatImageView)var1_1.getViewOrNull(var4_4 = R$id.ic_player)) != null) {
                                var11_10 = var2_2.getTrailer();
                                if (var11_10 == null) {
                                    c.g((View)var3_3);
                                } else {
                                    c.k((View)var3_3);
                                }
                            }
                            var4_4 = R$id.tv_subject;
                            var11_10 = var2_2.getTitle();
                            var1_1.setText(var4_4, (CharSequence)var11_10);
                            var3_3 = var2_2.getSubjectType();
                            var11_10 = SubjectType.MUSIC;
                            var6_6 = var11_10.getValue();
                            var9_8 = 0;
                            var12_11 = null;
                            if (var3_3 != null && (var4_4 = var3_3.intValue()) == var6_6) break block27;
                            var3_3 = var2_2.getSubjectType();
                            var11_10 = SubjectType.AUDIO;
                            var6_6 = var11_10.getValue();
                            if (var3_3 != null && (var4_4 = var3_3.intValue()) == var6_6) break block27;
                            var3_3 = var2_2.getSubjectType();
                            var11_10 = SubjectType.EDUCATION;
                            var6_6 = var11_10.getValue();
                            if (var3_3 == null || (var4_4 = var3_3.intValue()) != var6_6) break block28;
                        }
                        var4_4 = R$id.tv_score;
                        c.h(var1_1.getView(var4_4));
                        var4_4 = R$id.tv_duration;
                        var3_3 = (TextView)var1_1.getView(var4_4);
                        c.k((View)var3_3);
                        var11_10 = var2_2.getDurationSeconds();
                        if (var11_10 != null) {
                            var6_6 = var11_10.intValue();
                        } else {
                            var6_6 = 0;
                            var11_10 = null;
                        }
                        var11_10 = this.G(var6_6);
                        var3_3.setText((CharSequence)var11_10);
                    }
                    var4_4 = R$id.tv_tips;
                    var3_3 = (CornerTextView)var1_1.getView(var4_4);
                    var11_10 = var2_2.getCorner();
                    var17_16 = var2_2.getSubjectType();
                    var3_3.setTextWithType((CharSequence)var11_10, (Integer)var17_16);
                    var3_3 = c0.l(var2_2.getReleaseDate(), "yyyy-MM-dd");
                    var11_10 = Calendar.getInstance();
                    var11_10.setTime((Date)var3_3);
                    var4_4 = R$id.tv_subject_year;
                    var3_3 = (AppCompatTextView)var1_1.getViewOrNull(var4_4);
                    var16_15 = 1;
                    if (var3_3 != null) {
                        var19_18 = new SpannableStringBuilder();
                        var6_6 = var11_10.get(var16_15);
                        var11_10 = String.valueOf(var6_6);
                        var19_18.append((CharSequence)var11_10);
                        var11_10 = var2_2.getCountryName();
                        var13_12 = " \u2022 ";
                        if (var11_10 != null && (var6_6 = var11_10.length()) != 0) {
                            var11_10 = var19_18.append((CharSequence)var13_12);
                            var20_19 = var2_2.getCountryName();
                            var11_10.append(var20_19);
                        }
                        if ((var11_10 = var2_2.getGenre()) != null && (var6_6 = var11_10.length()) != 0) {
                            var11_10 = var19_18.append((CharSequence)var13_12);
                            var13_12 = var2_2.getGenre();
                            if (var13_12 != null) {
                                var21_20 = 4;
                                var22_21 = 0;
                                var20_19 = "\uff0c";
                                var15_14 = " \u2022 ";
                                var13_12 = StringsKt.Q((String)var13_12, var20_19, (String)var15_14, false, var21_20, null);
                            } else {
                                var23_22 = 0;
                                var13_12 = null;
                            }
                            var11_10.append((CharSequence)var13_12);
                        }
                        var11_10 = var19_18.toString();
                        var3_3.setText((CharSequence)var11_10);
                        var6_6 = com.transsion.moviedetailapi.g.a(var2_2.getSubjectType());
                        var19_18 = var3_3.getContext();
                        var11_10 = androidx.core.content.b.getDrawable((Context)var19_18, var6_6);
                        if (var11_10 != null) {
                            var19_18 = var3_3.getContext();
                            var23_22 = R$color.gray_40;
                            var18_17 = androidx.core.content.b.getColor((Context)var19_18, var23_22);
                            var11_10.setTint(var18_17);
                        }
                        var3_3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable)var11_10, null, null, null);
                    }
                    if ((var4_4 = (int)Intrinsics.c(var3_3 = var2_2.getHasResource(), var5_5 = Boolean.TRUE)) == 0) break block29;
                    var4_4 = R$id.ll_download;
                    var19_18 = var3_3 = var1_1.getViewOrNull(var4_4);
                    var19_18 = (DownloadView)var3_3;
                    if (var19_18 == null) break block30;
                    c.k((View)var19_18);
                    var3_3 = t.a;
                    var4_4 = (int)var3_3.b();
                    if (var4_4 == 0) ** GOTO lbl-1000
                    var3_3 = var2_2.getSubjectType();
                    var5_5 = SubjectType.SHORT_TV;
                    var10_9 = var5_5.getValue();
                    if (var3_3 == null || (var4_4 = var3_3.intValue()) != var10_9) {
                        var19_18.setShowPlayType();
                    } else if ((var3_3 = var2_2.getResourceDetector()) != null) {
                        var13_12 = var2_2.getSubjectId();
                        var20_19 = var3_3.getResourceId();
                        if ((var3_3 = var3_3.getType()) != null && (var4_4 = var3_3.intValue()) == var16_15) {
                            var9_8 = var16_15;
                        }
                        var15_14 = (boolean)var9_8;
                        var22_21 = 24;
                        var21_20 = 0;
                        DownloadView.setShowType$default((DownloadView)var19_18, (String)var13_12, var20_19, (Boolean)var15_14, false, 0, var22_21, null);
                    }
                    break block30;
                }
                var4_4 = R$id.ll_download;
                var1_1.setGone(var4_4, (boolean)var16_15);
            }
            this.h = var1_1;
            this.A(var1_1, (Subject)var2_2);
        }
    }

    public final View H() {
        Object object = this.h;
        if (object != null) {
            int n8 = R$id.ll_download;
            object = (DownloadView)((BaseViewHolder)object).getViewOrNull(n8);
        } else {
            object = null;
        }
        return object;
    }

    public int l() {
        return PostItemType.SINGLE_SUBJECT.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_subject_single_img;
    }
}

