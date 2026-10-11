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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.SubjectItemProvider$convert$2$1;
import com.transsion.home.adapter.trending.provider.SubjectItemProvider$convert$3$1;
import com.transsion.home.adapter.trending.provider.b;
import com.transsion.home.adapter.trending.provider.m0;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import java.util.Calendar;
import java.util.Date;
import jg.c;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class SubjectItemProvider
extends b {
    private final boolean e;
    private final int f;
    private final int g;
    private BaseViewHolder h;

    public SubjectItemProvider(boolean bl) {
        int n8;
        float f9;
        this.e = bl;
        int n9 = y.e();
        int n10 = y.c();
        this.f = n9 = Math.min(n9, n10);
        if (bl) {
            int n11 = 1125279335;
            f9 = 146.40001f;
        } else {
            int n12 = 1123287040;
            f9 = 122.0f;
        }
        this.g = n8 = a0.a(f9);
    }

    public static /* synthetic */ Unit D(Subject subject, boolean bl, boolean bl2, long l8) {
        return SubjectItemProvider.F(subject, bl, bl2, l8);
    }

    private static final Unit F(Subject subject, boolean bl, boolean bl2, long l8) {
        subject.setLoadCoverSuccess(bl);
        subject.setCoverCache(bl2);
        subject.setLoadCoverDuration(l8);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void E(BaseViewHolder var1_1, OperateItem var2_2) {
        block44: {
            block46: {
                block45: {
                    Intrinsics.h(var1_1, "helper");
                    var3_3 = "item";
                    Intrinsics.h(var2_2, (String)var3_3);
                    var2_2 = var2_2.getFeedsSubject();
                    if (var2_2 == null || (var3_3 = var2_2.getSubjectId()) == null || (var4_4 = var3_3.length()) == 0) break block44;
                    var4_4 = R$id.cl_cover;
                    var3_3 = (ConstraintLayout)var1_1.getViewOrNull(var4_4);
                    if (var3_3 != null) {
                        var5_5 = var3_3.getLayoutParams();
                        var5_5.height = var6_6 = this.g;
                        var5_5.width = var6_6 = var6_6 / 4 * 3;
                        var3_3.setLayoutParams((ViewGroup.LayoutParams)var5_5);
                    }
                    var4_4 = R$id.iv_cover;
                    var3_3 = (ShapeableImageView)var1_1.getViewOrNull(var4_4);
                    var5_5 = "getContext(...)";
                    var7_7 = "";
                    var8_8 = null;
                    if (var3_3 != null) {
                        var9_9 = var2_2.getBuiltIn();
                        if (var9_9 != 0) {
                            var10_10 = y0.c();
                            var11_11 = o0.a((CoroutineContext)var10_10);
                            var12_12 /* !! */  = new SubjectItemProvider$convert$2$1((Subject)var2_2, (ShapeableImageView)var3_3, null);
                            var13_13 = 3;
                            var14_14 = 0;
                            var15_15 = null;
                            var16_16 = null;
                            i.d((n0)var11_11, null, null, var12_12 /* !! */ , var13_13, null);
                        } else {
                            var10_10 = ej.f.a;
                            var11_11 = var3_3.getContext();
                            Intrinsics.g(var11_11, (String)var5_5);
                            var10_10 = var10_10.m((Context)var11_11);
                            var11_11 = var2_2.getCover();
                            if (var11_11 == null || (var11_11 = var11_11.getUrl()) == null) {
                                var11_11 = var7_7;
                            }
                            var10_10 = var10_10.g((String)var11_11);
                            var17_17 = this.f;
                            var10_10 = var10_10.m(var17_17);
                            var17_17 = R$color.skeleton;
                            var10_10 = var10_10.i(var17_17);
                            var11_11 = var2_2.getCover();
                            if (var11_11 == null || (var11_11 = var11_11.getThumbnail()) == null) {
                                var11_11 = var7_7;
                            }
                            var10_10 = var10_10.l((String)var11_11);
                            var11_11 = new m0((Subject)var2_2);
                            var10_10 = var10_10.b((Function3)var11_11);
                            var10_10.d((ImageView)var3_3);
                        }
                    }
                    if ((var3_3 = (ShapeableImageView)var1_1.getViewOrNull(var4_4 = R$id.iv_stills)) != null) {
                        block43: {
                            var10_10 = var3_3.getLayoutParams();
                            var10_10.height = var17_17 = this.g;
                            var3_3.setLayoutParams((ViewGroup.LayoutParams)var10_10);
                            var10_10 = new Ref$ObjectRef();
                            var11_11 = var2_2.getTrailer();
                            if (var11_11 != null && (var11_11 = var11_11.getCover()) != null) {
                                var11_11 = var11_11.getUrl();
                            } else {
                                var17_17 = 0;
                                var11_11 = null;
                            }
                            var10_10.element = var11_11;
                            var11_11 = (CharSequence)var11_11;
                            if (var11_11 == null || (var17_17 = var11_11.length()) == 0) {
                                block42: {
                                    var11_11 = var2_2.getStills();
                                    if (var11_11 != null) {
                                        var11_11 = var11_11.getUrl();
                                    } else {
                                        var17_17 = 0;
                                        var11_11 = null;
                                    }
                                    if (var11_11 != null && (var17_17 = var11_11.length()) != 0) {
                                        var11_11 = var2_2.getStills();
                                        if (var11_11 != null) lbl-1000:
                                        // 2 sources

                                        {
                                            while (true) {
                                                var11_11 = var11_11.getUrl();
                                                break block42;
                                                break;
                                            }
                                        }
                                        while (true) {
                                            var17_17 = 0;
                                            var11_11 = null;
                                            break block42;
                                            break;
                                        }
                                    }
                                    if ((var11_11 = var2_2.getCover()) == null) ** continue;
                                    ** continue;
                                }
                                var10_10.element = var11_11;
                            }
                            if ((var11_11 = var2_2.getTrailer()) != null && (var11_11 = var11_11.getCover()) != null) {
                                var11_11 = var11_11.getThumbnail();
                            } else {
                                var17_17 = 0;
                                var11_11 = null;
                            }
                            if (var11_11 == null || (var14_14 = var11_11.length()) == 0) {
                                var11_11 = var2_2.getStills();
                                if (var11_11 != null) {
                                    var11_11 = var11_11.getThumbnail();
                                } else {
                                    var17_17 = 0;
                                    var11_11 = null;
                                }
                                if (var11_11 != null && (var17_17 = var11_11.length()) != 0) {
                                    var11_11 = var2_2.getStills();
                                    if (var11_11 != null) lbl-1000:
                                    // 2 sources

                                    {
                                        while (true) {
                                            var11_11 = var11_11.getThumbnail();
                                            break block43;
                                            break;
                                        }
                                    }
                                    while (true) {
                                        var17_17 = 0;
                                        var11_11 = null;
                                        break block43;
                                        break;
                                    }
                                }
                                if ((var11_11 = var2_2.getCover()) == null) ** continue;
                                ** continue;
                            }
                        }
                        if ((var14_14 = (int)var2_2.getBuiltIn()) != 0) {
                            var5_5 = y0.c();
                            var11_11 = o0.a((CoroutineContext)var5_5);
                            var12_12 /* !! */  = new SubjectItemProvider$convert$3$1((Ref$ObjectRef)var10_10, (ShapeableImageView)var3_3, null);
                            var13_13 = 3;
                            var14_14 = 0;
                            var15_15 = null;
                            var16_16 = null;
                            i.d((n0)var11_11, null, null, var12_12 /* !! */ , var13_13, null);
                        } else {
                            var15_15 = ej.f.a;
                            var16_16 = var3_3.getContext();
                            Intrinsics.g(var16_16, (String)var5_5);
                            var5_5 = var15_15.m((Context)var16_16);
                            var10_10 = (String)var10_10.element;
                            if (var10_10 == null) {
                                var10_10 = var7_7;
                            }
                            var5_5 = var5_5.g((String)var10_10);
                            var9_9 = R$color.skeleton;
                            var5_5 = var5_5.i(var9_9);
                            if (var11_11 != null) {
                                var7_7 = var11_11;
                            }
                            var5_5 = var5_5.l((String)var7_7);
                            var5_5.d((ImageView)var3_3);
                        }
                    }
                    if ((var3_3 = (AppCompatImageView)var1_1.getViewOrNull(var4_4 = R$id.ic_player)) != null) {
                        var5_5 = var2_2.getTrailer();
                        if (var5_5 == null) {
                            c.g((View)var3_3);
                        } else {
                            c.k((View)var3_3);
                        }
                    }
                    var4_4 = R$id.tv_subject;
                    var5_5 = var2_2.getTitle();
                    var1_1.setText(var4_4, (CharSequence)var5_5);
                    var3_3 = c0.l(var2_2.getReleaseDate(), "yyyy-MM-dd");
                    var5_5 = Calendar.getInstance();
                    var5_5.setTime((Date)var3_3);
                    var4_4 = R$id.tv_subject_year;
                    var3_3 = (AppCompatTextView)var1_1.getViewOrNull(var4_4);
                    var6_6 = 1;
                    if (var3_3 != null) {
                        var10_10 = new SpannableStringBuilder();
                        var18_18 = var5_5.get(var6_6);
                        var5_5 = String.valueOf(var18_18);
                        var10_10.append((CharSequence)var5_5);
                        var5_5 = var2_2.getCountryName();
                        var11_11 = " \u2022 ";
                        if (var5_5 != null && (var18_18 = var5_5.length()) != 0) {
                            var5_5 = var10_10.append((CharSequence)var11_11);
                            var15_15 = var2_2.getCountryName();
                            var5_5.append((CharSequence)var15_15);
                        }
                        if ((var5_5 = var2_2.getGenre()) != null && (var18_18 = var5_5.length()) != 0) {
                            var5_5 = var10_10.append((CharSequence)var11_11);
                            var11_11 = var2_2.getGenre();
                            if (var11_11 != null) {
                                var13_13 = 4;
                                var15_15 = "\uff0c";
                                var16_16 = " \u2022 ";
                                var12_12 /* !! */  = null;
                                var11_11 = StringsKt.Q((String)var11_11, (String)var15_15, (String)var16_16, false, var13_13, null);
                            } else {
                                var17_17 = 0;
                                var11_11 = null;
                            }
                            var5_5.append((CharSequence)var11_11);
                        }
                        var5_5 = var10_10.toString();
                        var3_3.setText((CharSequence)var5_5);
                        var18_18 = com.transsion.moviedetailapi.g.a(var2_2.getSubjectType());
                        var10_10 = var3_3.getContext();
                        var5_5 = androidx.core.content.b.getDrawable((Context)var10_10, var18_18);
                        if (var5_5 != null) {
                            var10_10 = var3_3.getContext();
                            var17_17 = R$color.gray_40;
                            var9_9 = androidx.core.content.b.getColor((Context)var10_10, var17_17);
                            var5_5.setTint(var9_9);
                        }
                        var3_3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable)var5_5, null, null, null);
                    }
                    var4_4 = com.transsion.baseui.R$id.tv_subject;
                    var5_5 = var2_2.getTitle();
                    var1_1.setText(var4_4, (CharSequence)var5_5);
                    var3_3 = var2_2.getHasResource();
                    var5_5 = Boolean.TRUE;
                    var4_4 = (int)Intrinsics.c(var3_3, var5_5);
                    if (var4_4 == 0) break block45;
                    var4_4 = R$id.ll_download;
                    var8_8 = var3_3 = var1_1.getViewOrNull(var4_4);
                    var8_8 = (DownloadView)var3_3;
                    if (var8_8 == null) break block46;
                    c.k((View)var8_8);
                    var3_3 = t.a;
                    var4_4 = (int)var3_3.b();
                    if (var4_4 == 0) ** GOTO lbl-1000
                    var3_3 = var2_2.getSubjectType();
                    var5_5 = SubjectType.SHORT_TV;
                    var18_18 = var5_5.getValue();
                    if (var3_3 == null || (var4_4 = var3_3.intValue()) != var18_18) {
                        var8_8.setShowPlayType();
                    } else if ((var3_3 = var2_2.getResourceDetector()) != null) {
                        var10_10 = var2_2.getSubjectId();
                        var11_11 = var3_3.getResourceId();
                        if ((var3_3 = var3_3.getType()) == null || (var4_4 = var3_3.intValue()) != var6_6) {
                            var6_6 = 0;
                            var7_7 = null;
                        }
                        var15_15 = (boolean)var6_6;
                        var13_13 = 24;
                        var16_16 = null;
                        var12_12 /* !! */  = null;
                        DownloadView.setShowType$default((DownloadView)var8_8, (String)var10_10, (String)var11_11, (Boolean)var15_15, false, 0, var13_13, null);
                    }
                    break block46;
                }
                var4_4 = R$id.ll_download;
                var1_1.setGone(var4_4, (boolean)var6_6);
            }
            this.h = var1_1;
            this.A(var1_1, (Subject)var2_2);
        }
    }

    public final View G() {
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
        return PostItemType.SUBJECT.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_subject;
    }
}

