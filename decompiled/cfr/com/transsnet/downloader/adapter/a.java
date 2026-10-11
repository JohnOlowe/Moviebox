/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.n;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.g;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.adapter.DownloadedHolderKt;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.viewmodel.a0;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oh.b;
import r6.i;

public final class a
extends BaseMultiItemQuickAdapter
implements i {
    private final boolean G;

    public a() {
        this(false, 1, null);
    }

    public a(boolean bl) {
        int n8 = 1;
        super(null, n8, null);
        this.G = bl;
        int n9 = R$layout.item_historical_section_header_layout;
        this.B1(n8, n9);
        int n10 = R$layout.item_historical_section_body_layout;
        this.B1(2, n10);
        n10 = R$layout.item_historical_section_ad_layout;
        this.B1(3, n10);
    }

    public /* synthetic */ a(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    private final void E1(BaseViewHolder object, HistoricalPlayRecordMultipleEntity object2) {
        Object object3 = cy.b.a;
        Object object4 = this.getContext();
        Object object5 = ((HistoricalPlayRecordMultipleEntity)object2).getNonAdDelegate();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        object5 = object5 != null ? ((AbsAdBidding)object5).getSceneId() : null;
        object3 = ((cy.b)object3).a((Context)object4, (String)object5);
        int n8 = R$id.adRoot;
        if ((object = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n8)) != null) {
            object4 = ((HistoricalPlayRecordMultipleEntity)object2).getNonAdDelegate();
            if ((object2 = ((HistoricalPlayRecordMultipleEntity)object2).getNonAdDelegate()) != null) {
                biddingIntermediateMaterialBean = ((AbsAdBidding)object2).n0();
            }
            ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object4, (r)object3, biddingIntermediateMaterialBean);
        }
    }

    private final void F1(HistoricalPlayRecordBean object, BaseViewHolder baseViewHolder) {
        int n8;
        int n9;
        String string2;
        Serializable serializable;
        int n10;
        long l8;
        Object object2 = f.a;
        Object object3 = this.getContext();
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((HistoricalPlayRecordBean)object).getAudio();
        Object object4 = "";
        if (object3 == null || (object3 = ((AudioBean)object3).getCover()) == null) {
            object3 = object4;
        }
        object2 = ((f$b)object2).g((String)object3);
        int n11 = R$id.ivCore;
        object3 = (ImageView)baseViewHolder.getView(n11);
        ((f$b)object2).d((ImageView)object3);
        int n12 = R$id.ivCornerMark;
        n11 = R$mipmap.ic_audio_download_historical;
        baseViewHolder.setImageResource(n12, n11);
        object2 = ((HistoricalPlayRecordBean)object).getAudio();
        long l9 = 0L;
        long l10 = object2 != null && (object2 = ((AudioBean)object2).getDuration()) != null ? (Long)object2 : l9;
        n12 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
        if (n12 > 0) {
            n12 = R$id.tvTime;
            object3 = ((HistoricalPlayRecordBean)object).getAudio();
            l8 = object3 != null && (object3 = ((AudioBean)object3).getDuration()) != null ? (Long)object3 : l9;
            object3 = TimeUtilKt.n(l8);
            baseViewHolder.setText(n12, (CharSequence)object3);
        }
        object2 = ((HistoricalPlayRecordBean)object).getAudio();
        n11 = 0;
        object3 = null;
        if (object2 != null) {
            object2 = ((AudioBean)object2).getReadProcess();
        } else {
            n12 = 0;
            object2 = null;
        }
        Object object5 = ((HistoricalPlayRecordBean)object).getAudio();
        if (object5 != null) {
            object3 = ((AudioBean)object5).getDuration();
        }
        n12 = this.L1((Long)object2, (Long)object3);
        n11 = R$id.progressBar;
        object3 = (ProgressBar)baseViewHolder.getView(n11);
        ((ProgressBar)object3).setProgress(n12);
        n11 = 1;
        if (n12 != 0) {
            n10 = 100;
            if (n12 != n10) {
                n10 = R$id.tvProgress;
                serializable = new StringBuilder();
                ((StringBuilder)serializable).append(n12);
                ((StringBuilder)serializable).append("% listened");
                object2 = ((StringBuilder)serializable).toString();
                baseViewHolder.setText(n10, (CharSequence)object2);
            } else {
                n12 = R$id.tvProgress;
                string2 = "Finished";
                baseViewHolder.setText(n12, string2);
            }
        } else {
            object2 = ((HistoricalPlayRecordBean)object).getAudio();
            l8 = object2 != null && (object2 = ((AudioBean)object2).getReadProcess()) != null ? (Long)object2 : l9;
            long l11 = l8 - l9;
            n12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            object2 = n12 > 0 ? ((n12 = ((HistoricalPlayRecordBean)object).getType()) == n11 ? "1% listened" : "1% watched") : "Not open";
            n10 = R$id.tvProgress;
            baseViewHolder.setText(n10, (CharSequence)object2);
        }
        object2 = ((HistoricalPlayRecordBean)object).getAudio();
        n10 = 0;
        string2 = null;
        if (object2 != null) {
            n12 = ((AudioBean)object2).getSe();
        } else {
            n12 = 0;
            object2 = null;
        }
        serializable = ((HistoricalPlayRecordBean)object).getAudio();
        if (serializable != null) {
            n9 = ((AudioBean)serializable).getEp();
        } else {
            n9 = 0;
            serializable = null;
        }
        object5 = ((HistoricalPlayRecordBean)object).getAudio();
        if (object5 == null || (object5 = ((AudioBean)object5).getSubjectTitle()) == null) {
            object5 = object4;
        }
        if ((n8 = TextUtils.isEmpty((CharSequence)object5)) != 0) {
            n12 = R$id.tvEpisode;
            baseViewHolder.setGone(n12, n11 != 0);
            n12 = R$id.tvTitle;
            object2 = (AppCompatTextView)baseViewHolder.getView(n12);
            n11 = 2;
            ((TextView)object2).setMaxLines(n11);
            n12 = R$id.tvTitle;
            object = ((HistoricalPlayRecordBean)object).getAudio();
            if (object != null && (object = ((AudioBean)object).getTitle()) != null) {
                object4 = object;
            }
            baseViewHolder.setText(n12, (CharSequence)object4);
        } else {
            n8 = R$id.tvEpisode;
            baseViewHolder.setGone(n8, false);
            n10 = R$id.tvEpisode;
            n8 = SubjectType.AUDIO.getValue();
            object5 = n8;
            object2 = ak.i.b(n9, n12, (Integer)object5);
            baseViewHolder.setText(n10, (CharSequence)object2);
            n12 = R$id.tvTitle;
            object2 = (AppCompatTextView)baseViewHolder.getView(n12);
            ((TextView)object2).setMaxLines(n11);
            n12 = R$id.tvTitle;
            object = ((HistoricalPlayRecordBean)object).getAudio();
            if (object != null && (object = ((AudioBean)object).getSubjectTitle()) != null) {
                object4 = object;
            }
            baseViewHolder.setText(n12, (CharSequence)object4);
        }
    }

    private final void G1(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity serializable) {
        if ((serializable = ((HistoricalPlayRecordMultipleEntity)serializable).getHistorical()) != null) {
            int n8;
            int n9 = ((HistoricalPlayRecordBean)serializable).getType();
            if (n9 == (n8 = 1)) {
                this.F1((HistoricalPlayRecordBean)serializable, baseViewHolder);
            } else {
                Object object = ((HistoricalPlayRecordBean)serializable).getVideo();
                if (object != null) {
                    this.K1((HistoricalPlayRecordBean)serializable, baseViewHolder);
                } else {
                    object = ((HistoricalPlayRecordBean)serializable).getStreamVideo();
                    if (object != null) {
                        this.I1((HistoricalPlayRecordBean)serializable, baseViewHolder);
                    } else {
                        object = ((HistoricalPlayRecordBean)serializable).getUgcVideo();
                        if (object != null) {
                            this.J1((HistoricalPlayRecordBean)serializable, baseViewHolder);
                        }
                    }
                }
            }
        }
    }

    private final void H1(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity object) {
        int n8 = R$id.tvHeaderTitle;
        object = ((HistoricalPlayRecordMultipleEntity)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object);
    }

    private final void I1(HistoricalPlayRecordBean object, BaseViewHolder baseViewHolder) {
        Object object2;
        long l8;
        Object object3;
        Object object4;
        int n8;
        int n9;
        Object object5 = ((HistoricalPlayRecordBean)object).getStreamVideo();
        Long l9 = null;
        if (object5 != null) {
            object5 = ((VideoDetailPlayBean)object5).getSubjectId();
        } else {
            n9 = 0;
            object5 = null;
        }
        Object object6 = "";
        if (object5 != null && (n9 = object5.length()) != 0) {
            object5 = this.getContext();
            n8 = R$id.ivCore;
            object4 = (ImageView)baseViewHolder.getView(n8);
            object3 = ((HistoricalPlayRecordBean)object).getStreamVideo();
            if (object3 != null && (object3 = ((VideoDetailPlayBean)object3).getCoverUrl()) != null) {
                object6 = object3;
            }
            object3 = (object3 = ((HistoricalPlayRecordBean)object).getStreamVideo()) != null ? ((VideoDetailPlayBean)object3).getThumbnail() : null;
            DownloadedHolderKt.a((Context)object5, (ImageView)object4, (String)object6, (String)object3);
        } else {
            n9 = R$id.ivCore;
            object5 = (ShapeableImageView)baseViewHolder.getView(n9);
            object4 = a0.a;
            object3 = ((HistoricalPlayRecordBean)object).getStreamVideo();
            if (object3 != null && (object3 = ((VideoDetailPlayBean)object3).getCoverUrl()) != null) {
                object6 = object3;
            }
            object6 = ((a0)object4).d((String)object6);
            ((AppCompatImageView)object5).setImageBitmap((Bitmap)object6);
        }
        object5 = ((HistoricalPlayRecordBean)object).getStreamVideo();
        Object object7 = object5 != null ? (object5 = ((VideoDetailPlayBean)object5).getTotalDuration()) : null;
        object5 = ((HistoricalPlayRecordBean)object).getStreamVideo();
        if (object5 != null) {
            l8 = ((VideoDetailPlayBean)object5).getProgress();
            object2 = object5 = Long.valueOf(l8);
        } else {
            object2 = null;
        }
        int n10 = ((HistoricalPlayRecordBean)object).getType();
        long l10 = 0L;
        object6 = this;
        object5 = this.M1(l10, (Long)object7, (Long)object2, n10);
        int n11 = R$id.tvProgress;
        baseViewHolder.setText(n11, (CharSequence)object5);
        n9 = R$id.tvTitle;
        object5 = (AppCompatTextView)baseViewHolder.getView(n9);
        n11 = 1;
        ((TextView)object5).setMaxLines(n11);
        n9 = R$id.ivCornerMark;
        object4 = ((HistoricalPlayRecordBean)object).getStreamVideo();
        if (object4 != null) {
            object4 = ((VideoDetailPlayBean)object4).getSubjectType();
        } else {
            n8 = 0;
            object4 = null;
        }
        n8 = g.a((Integer)object4);
        baseViewHolder.setImageResource(n9, n8);
        n9 = R$id.tvTitle;
        object4 = ((HistoricalPlayRecordBean)object).getStreamVideo();
        if (object4 != null) {
            object4 = ((VideoDetailPlayBean)object4).getTitle();
        } else {
            n8 = 0;
            object4 = null;
        }
        baseViewHolder.setText(n9, (CharSequence)object4);
        object5 = ((HistoricalPlayRecordBean)object).getStreamVideo();
        n8 = 0;
        object4 = null;
        if (object5 != null) {
            n9 = ((VideoDetailPlayBean)object5).getEp();
        } else {
            n9 = 0;
            object5 = null;
        }
        if (n9 > 0) {
            n9 = R$id.tvEpisode;
            baseViewHolder.setGone(n9, false);
            n9 = R$id.tvEpisode;
            object6 = ((HistoricalPlayRecordBean)object).getStreamVideo();
            if (object6 != null) {
                n11 = ((VideoDetailPlayBean)object6).getEp();
            } else {
                n11 = 0;
                object6 = null;
            }
            object3 = ((HistoricalPlayRecordBean)object).getStreamVideo();
            if (object3 != null) {
                n8 = ((VideoDetailPlayBean)object3).getSe();
            }
            object3 = (object3 = ((HistoricalPlayRecordBean)object).getStreamVideo()) != null ? ((VideoDetailPlayBean)object3).getSubjectType() : null;
            object6 = ak.i.b(n11, n8, (Integer)object3);
            baseViewHolder.setText(n9, (CharSequence)object6);
        } else {
            n9 = R$id.tvEpisode;
            baseViewHolder.setGone(n9, n11 != 0);
        }
        object5 = ((HistoricalPlayRecordBean)object).getStreamVideo();
        l8 = 0L;
        long l11 = object5 != null && (object5 = ((VideoDetailPlayBean)object5).getTotalDuration()) != null ? (Long)object5 : l8;
        n9 = l11 == l8 ? 0 : (l11 < l8 ? -1 : 1);
        if (n9 > 0) {
            n9 = R$id.tvTime;
            object3 = ((HistoricalPlayRecordBean)object).getStreamVideo();
            if (object3 != null && (object3 = ((VideoDetailPlayBean)object3).getTotalDuration()) != null) {
                l8 = (Long)object3;
            }
            object6 = TimeUtilKt.n(l8);
            baseViewHolder.setText(n9, (CharSequence)object6);
        }
        n9 = R$id.progressBar;
        object5 = (ProgressBar)baseViewHolder.getView(n9);
        object6 = ((HistoricalPlayRecordBean)object).getStreamVideo();
        if (object6 != null) {
            l8 = ((VideoDetailPlayBean)object6).getProgress();
            object6 = l8;
        } else {
            n11 = 0;
            object6 = null;
        }
        object = ((HistoricalPlayRecordBean)object).getStreamVideo();
        if (object != null) {
            l9 = ((VideoDetailPlayBean)object).getTotalDuration();
        }
        int n12 = this.L1((Long)object6, l9);
        ((ProgressBar)object5).setProgress(n12);
        n12 = R$id.viewStub;
        ((ViewStub)baseViewHolder.getView(n12)).setVisibility(8);
    }

    private final void J1(HistoricalPlayRecordBean object, BaseViewHolder object2) {
        Object object3 = ((HistoricalPlayRecordBean)object).getUgcVideo();
        Intrinsics.e(object3);
        Object object4 = f.a;
        Object object5 = this.getContext();
        object4 = ((f$a)object4).m((Context)object5);
        object5 = ((UGCVideoDetailPlayBean)object3).getCoverUrl();
        if (object5 == null) {
            object5 = "";
        }
        object4 = ((f$b)object4).g((String)object5);
        int n8 = R$id.ivCore;
        object5 = (ImageView)((BaseViewHolder)object2).getView(n8);
        ((f$b)object4).d((ImageView)object5);
        int n9 = R$id.ivCornerMark;
        object5 = object4 = ((BaseViewHolder)object2).getView(n9);
        object5 = (ImageView)object4;
        Object object6 = ((UGCVideoDetailPlayBean)object3).getCateLev1Id();
        Number number = ((UGCVideoDetailPlayBean)object3).getCateLev2Id();
        Integer n10 = ((UGCVideoDetailPlayBean)object3).getCateLev3Id();
        Number number2 = ((UGCVideoDetailPlayBean)object3).getCateLev4Id();
        Object object7 = ((UGCVideoDetailPlayBean)object3).getType();
        UGCVideoTypeKt.j((ImageView)object5, (Integer)object6, (Integer)number, n10, number2, (String)object7);
        n9 = R$id.tvTitle;
        ((AppCompatTextView)((BaseViewHolder)object2).getView(n9)).setMaxLines(2);
        n9 = R$id.tvTitle;
        object5 = ((UGCVideoDetailPlayBean)object3).getTitle();
        ((BaseViewHolder)object2).setText(n9, (CharSequence)object5);
        n9 = R$id.tvEpisode;
        n8 = 1;
        ((BaseViewHolder)object2).setGone(n9, n8 != 0);
        object4 = ((UGCVideoDetailPlayBean)object3).getTotalDuration();
        long l8 = 0L;
        long l9 = object4 != null ? (Long)object4 : l8;
        n9 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (n9 > 0) {
            n9 = R$id.tvTime;
            number = ((UGCVideoDetailPlayBean)object3).getTotalDuration();
            if (number != null) {
                l8 = (Long)number;
            }
            object5 = TimeUtilKt.n(l8);
            ((BaseViewHolder)object2).setText(n9, (CharSequence)object5);
        }
        number2 = ((UGCVideoDetailPlayBean)object3).getTotalDuration();
        long l10 = ((UGCVideoDetailPlayBean)object3).getProgress();
        object7 = l10;
        int n11 = ((HistoricalPlayRecordBean)object).getType();
        l9 = 0L;
        object6 = this;
        object = this.M1(l9, (Long)number2, (Long)object7, n11);
        object4 = ((UGCVideoDetailPlayBean)object3).getVideoStyle();
        n9 = Intrinsics.c(object4, object5 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue()) ? 1 : 0;
        if (n9 != 0) {
            object4 = Utils.a();
            n8 = R$string.ugc_video_shorts;
            object4 = ((Context)object4).getString(n8);
            object = CollectionsKt.q("special_#shorts_icon", object4, object);
            n9 = R$id.tvProgress;
            object5 = this.getContext();
            object = q.e((List)object, (Context)object5);
            ((BaseViewHolder)object2).setText(n9, (CharSequence)object);
        } else {
            n9 = R$id.tvProgress;
            ((BaseViewHolder)object2).setText(n9, (CharSequence)object);
        }
        int n12 = R$id.progressBar;
        object = (ProgressBar)((BaseViewHolder)object2).getView(n12);
        object2 = ((UGCVideoDetailPlayBean)object3).getProgress();
        object3 = ((UGCVideoDetailPlayBean)object3).getTotalDuration();
        int n13 = this.L1((Long)object2, (Long)object3);
        ((ProgressBar)object).setProgress(n13);
    }

    /*
     * Unable to fully structure code
     */
    private final void K1(HistoricalPlayRecordBean var1_1, BaseViewHolder var2_2) {
        block51: {
            block55: {
                block56: {
                    block54: {
                        block52: {
                            block53: {
                                var3_3 = this.G;
                                var4_4 = 1;
                                if (var3_3 != 0) {
                                    var3_3 = R$id.ivCornerMark;
                                    var2_2.setGone(var3_3, (boolean)var4_4);
                                }
                                var5_5 = var1_1.getVideo();
                                var6_6 = 2;
                                var7_7 = 0L;
                                var9_8 = "";
                                var10_9 = null;
                                if (var5_5 != null && (var3_3 = (int)var5_5.isInnerRes()) == var4_4) {
                                    var5_5 = this.getContext();
                                    var11_10 = R$id.ivCore;
                                    var12_11 = (ImageView)var2_2.getView(var11_10);
                                    var13_12 = var1_1.getVideo();
                                    if (var13_12 == null || (var13_12 = var13_12.getCover()) == null) {
                                        var13_12 = var9_8;
                                    }
                                    var14_13 = (var14_13 = var1_1.getVideo()) != null ? var14_13.getThumbnail() : null;
                                    DownloadedHolderKt.a((Context)var5_5, (ImageView)var12_11, (String)var13_12, (String)var14_13);
                                    var5_5 = var1_1.getVideo();
                                    if (var5_5 != null && (var5_5 = var5_5.getPath()) != null) {
                                        var9_8 = var5_5;
                                    }
                                    var15_14 = n.i((String)var9_8);
                                    var5_5 = var1_1.getVideo();
                                    var17_15 = var5_5 != null ? (var5_5 = var5_5.getDuration()) : null;
                                    var5_5 = var1_1.getVideo();
                                    if (var5_5 != null) {
                                        var18_16 = var5_5.getReadProgress();
                                        var20_17 = var5_5 = Long.valueOf(var18_16);
                                    } else {
                                        var20_17 = null;
                                    }
                                    var21_18 = var1_1.getType();
                                    var12_11 = this;
                                    var5_5 = this.M1(var15_14, (Long)var17_15, (Long)var20_17, var21_18);
                                    var22_19 = R$id.tvProgress;
                                    var2_2.setText(var22_19, (CharSequence)var5_5);
                                    var3_3 = R$id.tvTitle;
                                    var5_5 = (AppCompatTextView)var2_2.getView(var3_3);
                                    var5_5.setMaxLines(var4_4);
                                } else {
                                    var3_3 = R$id.ivCore;
                                    var5_5 = (ShapeableImageView)var2_2.getView(var3_3);
                                    var12_11 = a0.a;
                                    var13_12 = var1_1.getVideo();
                                    if (var13_12 == null || (var13_12 = var13_12.getCover()) == null) {
                                        var13_12 = var9_8;
                                    }
                                    var12_11 = var12_11.d((String)var13_12);
                                    var5_5.setImageBitmap((Bitmap)var12_11);
                                    var5_5 = var1_1.getVideo();
                                    if (var5_5 == null || (var5_5 = var5_5.getPath()) == null) {
                                        var5_5 = var9_8;
                                    }
                                    if ((var3_3 = (int)((cfr_temp_0 = (var23_20 = n.i((String)var5_5)) - var7_7) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) > 0) {
                                        var3_3 = R$id.tvProgress;
                                        var12_11 = var1_1.getVideo();
                                        if (var12_11 != null && (var12_11 = var12_11.getPath()) != null) {
                                            var9_8 = var12_11;
                                        }
                                        var23_20 = n.i((String)var9_8);
                                        var9_8 = b.a(var23_20, var4_4);
                                        var2_2.setText(var3_3, (CharSequence)var9_8);
                                    } else {
                                        var3_3 = R$id.tvProgress;
                                        var2_2.setText(var3_3, (CharSequence)var9_8);
                                    }
                                    var3_3 = R$id.tvTitle;
                                    var5_5 = (AppCompatTextView)var2_2.getView(var3_3);
                                    var5_5.setMaxLines(var6_6);
                                }
                                var3_3 = var1_1.getType();
                                if (var3_3 == var6_6) break block52;
                                var6_6 = 3;
                                if (var3_3 == var6_6) break block53;
                                var6_6 = 5;
                                if (var3_3 == var6_6 || var3_3 == (var6_6 = 6)) break block52;
                                var3_3 = R$id.ivCornerMark;
                                var6_6 = com.transsion.baseui.R$mipmap.home_ic_audio_white;
                                var2_2.setImageResource(var3_3, var6_6);
                                break block54;
                            }
                            var3_3 = R$id.ivCornerMark;
                            var25_21 = var1_1.getVideo();
                            var6_6 = var25_21 != null && (var6_6 = (int)var25_21.isShotTV()) == var4_4 ? com.transsion.baseui.R$mipmap.home_ic_short_tv_white : com.transsion.baseui.R$mipmap.home_ic_tv_white;
                            var2_2.setImageResource(var3_3, var6_6);
                            break block54;
                        }
                        var3_3 = R$id.ivCornerMark;
                        var6_6 = com.transsion.baseui.R$mipmap.home_ic_movie_white;
                        var2_2.setImageResource(var3_3, var6_6);
                    }
                    var5_5 = var1_1.getVideo();
                    var6_6 = 0;
                    var25_21 = null;
                    if (var5_5 == null || (var3_3 = (int)var5_5.isSeries()) != var4_4 || (var5_5 = var1_1.getVideo()) == null || (var5_5 = var5_5.getSubjectName()) == null || (var3_3 = var5_5.length()) <= 0) break block55;
                    var5_5 = var1_1.getVideo();
                    if (var5_5 == null) break block56;
                    var5_5 = var5_5.getSubjectName();
                    break block51;
                }
                while (true) {
                    var3_3 = 0;
                    var5_5 = null;
                    break block51;
                    break;
                }
            }
            var5_5 = var1_1.getVideo();
            if (var5_5 != null) {
                var3_3 = var5_5.getResolution();
            } else {
                var3_3 = 0;
                var5_5 = null;
            }
            if (var3_3 <= 0) ** GOTO lbl-1000
            var5_5 = var1_1.getVideo();
            if (var5_5 == null || (var5_5 = var5_5.getSubjectName()) == null) ** GOTO lbl-1000
            var3_3 = var5_5.length();
            if (var3_3 > 0) {
                var3_3 = var4_4;
            } else {
                var3_3 = 0;
                var5_5 = null;
            }
            if (var3_3 == var4_4) {
                var3_3 = var4_4;
            } else lbl-1000:
            // 2 sources

            {
                var3_3 = 0;
                var5_5 = null;
            }
            if (var3_3 != 0) {
                var5_5 = var1_1.getVideo();
                if (var5_5 != null) {
                    var3_3 = var5_5.getResolution();
                    var5_5 = var3_3;
                } else {
                    var3_3 = 0;
                    var5_5 = null;
                }
                var9_8 = var1_1.getVideo();
                if (var9_8 != null) {
                    var9_8 = var9_8.getSubjectName();
                } else {
                    var22_19 = 0;
                    var9_8 = null;
                }
                var12_11 = new StringBuilder();
                var12_11.append(var5_5);
                var12_11.append("P ");
                var12_11.append((String)var9_8);
                var5_5 = var12_11.toString();
            } else lbl-1000:
            // 2 sources

            {
                if ((var5_5 = var1_1.getVideo()) == null) ** continue;
                var5_5 = var5_5.getName();
            }
        }
        var22_19 = R$id.tvTitle;
        var2_2.setText(var22_19, (CharSequence)var5_5);
        var5_5 = var1_1.getVideo();
        if (var5_5 != null && (var3_3 = (int)var5_5.isSeries()) == var4_4) {
            var3_3 = var4_4;
        } else {
            var3_3 = 0;
            var5_5 = null;
        }
        if (var3_3 != 0) {
            var3_3 = R$id.tvEpisode;
            var2_2.setGone(var3_3, false);
            var5_5 = var1_1.getVideo();
            if (var5_5 != null) {
                var3_3 = var5_5.getEp();
            } else {
                var3_3 = 0;
                var5_5 = null;
            }
            if (var3_3 > 0) {
                var3_3 = R$id.tvEpisode;
                var9_8 = var1_1.getVideo();
                if (var9_8 != null) {
                    var22_19 = var9_8.getEp();
                } else {
                    var22_19 = 0;
                    var9_8 = null;
                }
                var12_11 = var1_1.getVideo();
                if (var12_11 != null) {
                    var11_10 = var12_11.getSe();
                } else {
                    var11_10 = 0;
                    var12_11 = null;
                }
                var13_12 = var1_1.getVideo();
                if (var13_12 != null) {
                    var26_22 = var13_12.getSubjectType();
                    var13_12 = var26_22;
                } else {
                    var26_23 = false;
                    var13_12 = null;
                }
                var9_8 = ak.i.b(var22_19, var11_10, (Integer)var13_12);
                var2_2.setText(var3_3, (CharSequence)var9_8);
            } else {
                var3_3 = R$id.tvEpisode;
                var9_8 = var1_1.getVideo();
                if (var9_8 != null) {
                    var22_19 = var9_8.getEpse();
                } else {
                    var22_19 = 0;
                    var9_8 = null;
                }
                var9_8 = ak.i.c(var22_19, (boolean)var4_4);
                var2_2.setText(var3_3, (CharSequence)var9_8);
            }
        } else {
            var3_3 = R$id.tvEpisode;
            var2_2.setGone(var3_3, (boolean)var4_4);
        }
        var5_5 = var1_1.getVideo();
        var23_20 = var5_5 != null && (var5_5 = var5_5.getDuration()) != null ? var5_5.longValue() : var7_7;
        var3_3 = var23_20 == var7_7 ? 0 : (var23_20 < var7_7 ? -1 : 1);
        if (var3_3 > 0) {
            var3_3 = R$id.tvTime;
            var9_8 = var1_1.getVideo();
            if (var9_8 != null && (var9_8 = var9_8.getDuration()) != null) {
                var7_7 = var9_8.longValue();
            }
            var27_24 = TimeUtilKt.n(var7_7);
            var2_2.setText(var3_3, (CharSequence)var27_24);
        }
        var3_3 = R$id.progressBar;
        var5_5 = (ProgressBar)var2_2.getView(var3_3);
        var27_24 = var1_1.getVideo();
        if (var27_24 != null) {
            var7_7 = var27_24.getReadProgress();
            var27_24 = var7_7;
        } else {
            var28_25 = 0;
            var27_24 = null;
        }
        var29_26 = var1_1.getVideo();
        if (var29_26 != null) {
            var10_9 = var29_26.getDuration();
        }
        var28_25 = this.L1((Long)var27_24, var10_9);
        var5_5.setProgress(var28_25);
        var5_5 = var1_1.isLocalFileDelete();
        var27_24 = Boolean.TRUE;
        var3_3 = (int)Intrinsics.c(var5_5, var27_24);
        if (var3_3 != 0) ** GOTO lbl-1000
        var5_5 = var1_1.getVideo();
        if (var5_5 != null && (var3_3 = (int)var5_5.isFileExist()) == 0) {
            var3_3 = var4_4;
        } else {
            var3_3 = 0;
            var5_5 = null;
        }
        if (var3_3 == 0) ** GOTO lbl-1000
        if ((var1_1 = var1_1.getVideo()) == null || (var30_27 = (int)var1_1.isCompleted()) != var4_4) {
            var4_4 = 0;
        }
        if (var4_4 == 0) lbl-1000:
        // 2 sources

        {
            var30_27 = R$id.viewStub;
            var1_1 = (ViewStub)var2_2.getView(var30_27);
            var31_28 = 8;
            var1_1.setVisibility(var31_28);
        } else lbl-1000:
        // 2 sources

        {
            var30_27 = R$id.viewStub;
            var1_1 = (ViewStub)var2_2.getView(var30_27);
            var1_1.setVisibility(0);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final int L1(Long l8, Long object) {
        Throwable throwable2;
        block4: {
            try {
                // empty try
            }
            catch (Throwable throwable2) {
                break block4;
            }
            long l9 = 0L;
            long l10 = l8 != null ? l8 : l9;
            long l11 = 1L;
            long l12 = object != null ? (Long)object : l11;
            long l13 = l12 == l9 ? 0 : (l12 < l9 ? -1 : 1);
            if (l13 > 0) {
                l11 = l12;
            }
            float f9 = (float)l10 * 1.0f;
            float f10 = l11;
            f9 /= f10;
            f10 = 100;
            return (int)(f9 * f10);
        }
        object = Result.Companion;
        Result.constructor-impl(ResultKt.a(throwable2));
        return 0;
    }

    private final String M1(long l8, Long object, Long comparable, int n8) {
        int n9;
        int n10 = this.L1((Long)comparable, (Long)object);
        int n11 = 1;
        long l9 = 0L;
        if (n10 != 0) {
            n9 = 100;
            if (n10 != n9) {
                comparable = new Comparable<Long>();
                ((StringBuilder)comparable).append(n10);
                ((StringBuilder)comparable).append("% watched");
                object = ((StringBuilder)comparable).toString();
            } else {
                object = "Finished";
            }
        } else {
            long l10 = comparable != null ? (Long)comparable : l9;
            long l11 = l10 - l9;
            n10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            object = n10 > 0 ? (n8 == n11 ? "1% listened" : "1% watched") : "Not open";
        }
        n9 = this.G ? 1 : 0;
        if (n9 != 0) {
            n10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            object = n10 > 0 ? b.a(l8, n11) : "";
        } else {
            n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (n9 > 0) {
                String string2 = b.a(l8, n11);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                string2 = " \u00b7 ";
                stringBuilder.append(string2);
                stringBuilder.append((String)object);
                object = stringBuilder.toString();
            }
        }
        return object;
    }

    protected void D1(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        Intrinsics.h(baseViewHolder, "holder");
        Object object = "item";
        Intrinsics.h(historicalPlayRecordMultipleEntity, (String)object);
        int n8 = baseViewHolder.getPosition();
        int n9 = this.getItemCount();
        int n10 = 1;
        if (n8 == (n9 -= n10)) {
            object = baseViewHolder.itemView.getLayoutParams();
            String string2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
            Intrinsics.f(object, string2);
            object = (ViewGroup.MarginLayoutParams)object;
            ((ViewGroup.MarginLayoutParams)object).bottomMargin = n9 = dk.a.b(64);
        }
        if ((n8 = baseViewHolder.getItemViewType()) != n10) {
            n9 = 2;
            if (n8 != n9) {
                n9 = 3;
                if (n8 == n9) {
                    this.E1(baseViewHolder, historicalPlayRecordMultipleEntity);
                }
            } else {
                this.G1(baseViewHolder, historicalPlayRecordMultipleEntity);
            }
        } else {
            this.H1(baseViewHolder, historicalPlayRecordMultipleEntity);
        }
    }
}

