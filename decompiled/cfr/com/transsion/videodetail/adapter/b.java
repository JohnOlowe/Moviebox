/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.videodetail.R$drawable;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import dk.a;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends BaseQuickAdapter {
    private final int F;
    private final boolean G;
    private VideoDetailMediaSource H;
    private boolean I;
    private boolean J;
    private final int K;
    private final int L;

    public b(int n8, boolean n9, int n10) {
        int n11 = 2;
        super(n10, null, n11, null);
        this.F = n8;
        this.G = n9;
        SubjectType subjectType = SubjectType.MOVIE;
        n9 = subjectType.getValue();
        n10 = 0;
        int n12 = 1;
        if (n8 == n9) {
            n9 = n12;
        } else {
            n9 = 0;
            subjectType = null;
        }
        this.I = n9;
        subjectType = SubjectType.EDUCATION;
        n9 = subjectType.getValue();
        if (n8 == n9) {
            n10 = n12;
        }
        this.J = n10;
        this.L = n8 = a.b(8);
        n8 = y.e();
        n9 = y.c();
        this.K = n8 = Math.min(n8, n9);
    }

    public /* synthetic */ b(int n8, boolean bl, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        if (n11 != 0) {
            bl = false;
        }
        if ((n10 &= 4) != 0) {
            n9 = R$layout.item_video_detail_episode;
        }
        this(n8, bl, n9);
    }

    private final void G1(BaseViewHolder object, boolean bl) {
        ((RecyclerView$b0)object).itemView.setSelected(bl);
        int n8 = R$id.tvName;
        View view = ((BaseViewHolder)object).getView(n8);
        int n9 = 8;
        int n10 = !bl ? 0 : n9;
        view.setVisibility(n10);
        n8 = R$id.tvNameSelected;
        object = ((BaseViewHolder)object).getView(n8);
        if (bl) {
            n9 = 0;
        }
        ((View)object).setVisibility(n9);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    protected void B1(BaseViewHolder var1_1, VideoDetailMediaSource var2_2) {
        Intrinsics.h(var1_1, "holder");
        var3_3 = "item";
        Intrinsics.h(var2_2, (String)var3_3);
        var4_4 = this.G;
        var5_5 = 1;
        var6_6 = 1.4E-45f;
        if (var4_4 != 0 || (var4_4 = this.I) != 0 && (var4_4 = this.getItemCount()) > var5_5) {
            var3_3 = var1_1.itemView.getLayoutParams();
            var7_7 = this.K;
            var8_8 = this.L;
            var9_9 = var8_8 * 6;
            var3_3.width = var7_7 = (var7_7 - var9_9) / 6 - var8_8;
        }
        var3_3 = this.H;
        var7_7 = 0;
        var10_10 = null;
        if (var3_3 != null && (var4_4 = var3_3.getSe()) == (var8_8 = var2_2.getSe()) && (var3_3 = this.H) != null && (var4_4 = var3_3.getEp()) == (var8_8 = var2_2.getEp())) {
            var4_4 = var5_5;
        } else {
            var4_4 = 0;
            var3_3 = null;
        }
        this.G1((BaseViewHolder)var1_1, (boolean)var4_4);
        var4_4 = (int)this.J;
        var8_8 = 0;
        var11_11 = 0.0f;
        var12_12 = null;
        var9_9 = 20;
        var13_13 = 2.8E-44f;
        if (var4_4 != 0) {
            var3_3 = new DecimalFormat("00");
            var14_14 = var2_2.getEp();
            var3_3 = var3_3.format(var14_14);
            var15_15 = R$id.tvName;
            var14_14 = (TextView)var1_1.getView(var15_15);
            var16_16 = var3_3.length();
            if (var16_16 > var9_9) {
                var17_17 = TextUtils.TruncateAt.MIDDLE;
            } else {
                var16_16 = 0;
                var17_17 = null;
            }
            var14_14.setEllipsize(var17_17);
            var14_14.setText((CharSequence)var3_3);
            var15_15 = R$id.tvNameSelected;
            var14_14 = (GradientTextView)var1_1.getView(var15_15);
            var16_16 = var3_3.length();
            if (var16_16 > var9_9) {
                var12_12 = TextUtils.TruncateAt.MIDDLE;
            }
            var14_14.setEllipsize((TextUtils.TruncateAt)var12_12);
            var14_14.setText((CharSequence)var3_3);
        } else {
            var4_4 = R$id.tvName;
            var3_3 = (TextView)var1_1.getView(var4_4);
            var14_14 = var2_2.getName();
            if (var14_14 != null) {
                var15_15 = var14_14.length();
            } else {
                var15_15 = 0;
                var14_14 = null;
            }
            if (var15_15 > var9_9) {
                var14_14 = TextUtils.TruncateAt.MIDDLE;
            } else {
                var15_15 = 0;
                var14_14 = null;
            }
            var3_3.setEllipsize((TextUtils.TruncateAt)var14_14);
            var14_14 = var2_2.getName();
            var17_18 /* !! */  = "";
            if (var14_14 == null) {
                var14_14 = var17_18 /* !! */ ;
            }
            var3_3.setText((CharSequence)var14_14);
            var4_4 = R$id.tvNameSelected;
            var3_3 = (GradientTextView)var1_1.getView(var4_4);
            var14_14 = var2_2.getName();
            if (var14_14 != null) {
                var15_15 = var14_14.length();
            } else {
                var15_15 = 0;
                var14_14 = null;
            }
            if (var15_15 > var9_9) {
                var12_12 = TextUtils.TruncateAt.MIDDLE;
            }
            var3_3.setEllipsize((TextUtils.TruncateAt)var12_12);
            var12_12 = var2_2.getName();
            if (var12_12 != null) {
                var17_18 /* !! */  = var12_12;
            }
            var3_3.setText(var17_18 /* !! */ );
        }
        var4_4 = R$id.iv_download_status;
        var3_3 = var1_1.getView(var4_4);
        var12_12 = Locale.getDefault();
        var8_8 = TextUtils.getLayoutDirectionFromLocale((Locale)var12_12);
        if (var8_8 == 0) {
            var8_8 = 0;
            var11_11 = 0.0f;
            var12_12 = null;
            var3_3.setRotationY(0.0f);
        } else {
            var8_8 = 0x43340000;
            var11_11 = 180.0f;
            var3_3.setRotationY(var11_11);
        }
        var12_12 = var2_2.getDownloadBean();
        if (var12_12 != null) {
            var8_8 = var5_5;
            var11_11 = var6_6;
        } else {
            var8_8 = 0;
            var12_12 = null;
            var11_11 = 0.0f;
        }
        var9_9 = 8;
        var13_13 = 1.1E-44f;
        if (var8_8 != 0) {
            var8_8 = 0;
            var12_12 = null;
            var11_11 = 0.0f;
        } else {
            var8_8 = var9_9;
            var11_11 = var13_13;
        }
        var3_3.setVisibility(var8_8);
        var3_3 = var2_2.getVipInfo();
        if (var3_3 != null && (var3_3 = var3_3.getFreeEpisodeCount()) != null) {
            var4_4 = var3_3.intValue();
        } else {
            var4_4 = 0;
            var3_3 = null;
        }
        var8_8 = R$id.ivPremium;
        var12_12 = (ImageView)var1_1.getView(var8_8);
        var12_12.setVisibility(0);
        var14_14 = this.H;
        if (var14_14 != null && (var15_15 = var14_14.getEp()) == (var16_16 = var2_2.getEp())) {
            var15_15 = var5_5;
        } else {
            var15_15 = 0;
            var14_14 = null;
        }
        if (var15_15 == 0) ** GOTO lbl-1000
        var14_14 = this.H;
        if (var14_14 != null && (var15_15 = var14_14.getSe()) == (var16_16 = var2_2.getSe())) {
            var15_15 = var5_5;
        } else {
            var15_15 = 0;
            var14_14 = null;
        }
        if (var15_15 != 0) {
            var15_15 = R$mipmap.p_v2_permium_play;
            var12_12.setImageResource(var15_15);
            var14_14 = var2_2.getVipInfo();
            if (var14_14 != null && (var14_14 = var14_14.getRequireMemberType()) != null && (var15_15 = var14_14.intValue()) == var5_5) {
                var15_15 = var5_5;
            } else {
                var15_15 = 0;
                var14_14 = null;
            }
            if (var15_15 != 0 && (var15_15 = var2_2.getEp()) > var4_4) {
                var9_9 = 0;
                var18_19 = null;
                var13_13 = 0.0f;
            }
            var12_12.setVisibility(var9_9);
        } else lbl-1000:
        // 2 sources

        {
            if ((var14_14 = var2_2.getVipInfo()) != null && (var14_14 = var14_14.getRequireMemberType()) != null && (var15_15 = var14_14.intValue()) == var5_5) {
                var15_15 = var5_5;
            } else {
                var15_15 = 0;
                var14_14 = null;
            }
            if (var15_15 != 0) {
                var15_15 = var2_2.getEp();
                if (var15_15 > var4_4) {
                    var9_9 = R$mipmap.p_v2_premium_3;
                    var12_12.setImageResource(var9_9);
                    var12_12.setVisibility(0);
                } else {
                    var12_12.setVisibility(var9_9);
                }
            } else {
                var12_12.setVisibility(var9_9);
            }
        }
        var8_8 = R$id.flContainer;
        var12_12 = (FrameLayout)var1_1.getView(var8_8);
        var18_19 = var2_2.getVipInfo();
        if (var18_19 == null || (var18_19 = var18_19.getRequireMemberType()) == null || (var9_9 = var18_19.intValue()) != var5_5) {
            var5_5 = 0;
            var19_20 = null;
            var6_6 = 0.0f;
        }
        if (var5_5 != 0) {
            var5_5 = var2_2.getEp();
            var10_10 = "#FFDFB0";
            if (var5_5 > var4_4) {
                var4_4 = R$drawable.selector_video_detail_episode_bg_2;
                var12_12.setBackgroundResource(var4_4);
                var4_4 = R$id.tvNameSelected;
                var3_3 = (GradientTextView)var1_1.getView(var4_4);
                var5_5 = Color.parseColor(var10_10);
                var9_9 = Color.parseColor(var10_10);
                var15_15 = Color.parseColor(var10_10);
                var3_3.setGradientColors(var5_5, var9_9, var15_15);
            } else {
                var4_4 = R$drawable.selector_video_detail_episode_bg;
                var12_12.setBackgroundResource(var4_4);
                var3_3 = var12_12.getContext();
                var5_5 = R$color.brand_new_gradient_start;
                var4_4 = androidx.core.content.b.getColor((Context)var3_3, var5_5);
                var19_20 = var12_12.getContext();
                var9_9 = R$color.brand_new_gradient_center;
                var5_5 = androidx.core.content.b.getColor(var19_20, var9_9);
                var18_19 = var12_12.getContext();
                var15_15 = R$color.brand_new_gradient_end;
                var9_9 = androidx.core.content.b.getColor((Context)var18_19, var15_15);
                var15_15 = R$id.tvNameSelected;
                var14_14 = (GradientTextView)var1_1.getView(var15_15);
                var14_14.setGradientColors(var4_4, var5_5, var9_9);
            }
            var20_21 = var2_2.getEp();
            if (var20_21 == 0) {
                var20_21 = R$drawable.selector_video_detail_episode_bg_2;
                var12_12.setBackgroundResource(var20_21);
                var20_21 = R$id.tvNameSelected;
                var1_1 = (GradientTextView)var1_1.getView(var20_21);
                var20_21 = Color.parseColor(var10_10);
                var4_4 = Color.parseColor(var10_10);
                var5_5 = Color.parseColor(var10_10);
                var1_1.setGradientColors(var20_21, var4_4, var5_5);
            }
        } else {
            var20_22 = R$drawable.selector_video_detail_episode_bg;
            var12_12.setBackgroundResource(var20_22);
            var2_2 = var12_12.getContext();
            var4_4 = R$color.brand_new_gradient_start;
            var20_22 = androidx.core.content.b.getColor((Context)var2_2, var4_4);
            var3_3 = var12_12.getContext();
            var5_5 = R$color.brand_new_gradient_center;
            var4_4 = androidx.core.content.b.getColor((Context)var3_3, var5_5);
            var19_20 = var12_12.getContext();
            var7_7 = R$color.brand_new_gradient_end;
            var5_5 = androidx.core.content.b.getColor(var19_20, var7_7);
            var7_7 = R$id.tvNameSelected;
            var1_1 = (GradientTextView)var1_1.getView(var7_7);
            var1_1.setGradientColors(var20_22, var4_4, var5_5);
        }
    }

    protected void C1(BaseViewHolder baseViewHolder, VideoDetailMediaSource videoDetailMediaSource, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(videoDetailMediaSource, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.G(baseViewHolder, videoDetailMediaSource, list2);
        int n8 = videoDetailMediaSource.getSe();
        if (n8 == 0) {
            n8 = videoDetailMediaSource.getEp();
        }
        boolean bl = Intrinsics.c(this.H, videoDetailMediaSource);
        this.G1(baseViewHolder, bl);
    }

    public final int D1() {
        return this.F;
    }

    public final boolean E1() {
        return this.G;
    }

    public final void F1(VideoDetailMediaSource videoDetailMediaSource) {
        this.H = videoDetailMediaSource;
        this.notifyDataSetChanged();
    }

    public final void H1(VideoDetailMediaSource videoDetailMediaSource) {
        Object object = this.H;
        boolean bl = Intrinsics.c(object, videoDetailMediaSource);
        if (!bl && videoDetailMediaSource != null) {
            VideoDetailMediaSource videoDetailMediaSource2;
            int n8;
            object = this.H;
            int n9 = 0;
            int n10 = -1;
            if (object != null) {
                boolean bl2;
                object = this.getData().iterator();
                n8 = 0;
                videoDetailMediaSource2 = null;
                while (bl2 = object.hasNext()) {
                    VideoDetailMediaSource videoDetailMediaSource3;
                    VideoDetailMediaSource videoDetailMediaSource4 = (VideoDetailMediaSource)object.next();
                    bl2 = Intrinsics.c(videoDetailMediaSource4, videoDetailMediaSource3 = this.H);
                    if (!bl2) {
                        ++n8;
                        continue;
                    }
                    break;
                }
            } else {
                n8 = n10;
            }
            this.H = videoDetailMediaSource;
            if (n8 >= 0) {
                this.notifyItemChanged(n8, videoDetailMediaSource);
            }
            object = this.getData().iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                videoDetailMediaSource2 = (VideoDetailMediaSource)object.next();
                n8 = Intrinsics.c(videoDetailMediaSource2, videoDetailMediaSource) ? 1 : 0;
                if (n8 != 0) {
                    n10 = n9;
                    break;
                }
                ++n9;
            }
            if (n10 >= 0) {
                this.notifyItemChanged(n10, videoDetailMediaSource);
            }
        }
    }
}

