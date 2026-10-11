/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import ak.i;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.SubjectType;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class t0
extends BaseQuickAdapter {
    public t0() {
        int n8 = R$layout.adapter_historical_play_record_layout;
        super(n8, null, 2, null);
    }

    private final void C1(HistoricalPlayRecordBean object, BaseViewHolder baseViewHolder) {
        int n8;
        Object object2 = f.a;
        Object object3 = this.getContext();
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((HistoricalPlayRecordBean)object).getAudio();
        Object object4 = "";
        if (object3 == null || (object3 = ((AudioBean)object3).getCover()) == null) {
            object3 = object4;
        }
        object2 = ((f$b)object2).g((String)object3);
        int n9 = R$id.ivCore;
        object3 = (ImageView)baseViewHolder.getView(n9);
        ((f$b)object2).d((ImageView)object3);
        int n10 = R$id.ivCornerMark;
        n9 = R$mipmap.ic_audio_download_historical;
        baseViewHolder.setImageResource(n10, n9);
        object2 = ((HistoricalPlayRecordBean)object).getAudio();
        long l8 = 0L;
        long l9 = object2 != null && (object2 = ((AudioBean)object2).getDuration()) != null ? (Long)object2 : l8;
        n10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (n10 > 0) {
            n10 = R$id.tvTime;
            object3 = ((HistoricalPlayRecordBean)object).getAudio();
            if (object3 != null && (object3 = ((AudioBean)object3).getDuration()) != null) {
                l8 = (Long)object3;
            }
            object3 = TimeUtilKt.n(l8);
            baseViewHolder.setText(n10, (CharSequence)object3);
        }
        n10 = R$id.progressBar;
        object2 = (ProgressBar)baseViewHolder.getView(n10);
        object3 = ((HistoricalPlayRecordBean)object).getAudio();
        String string2 = null;
        if (object3 != null) {
            object3 = ((AudioBean)object3).getReadProcess();
        } else {
            n9 = 0;
            object3 = null;
        }
        Serializable serializable = ((HistoricalPlayRecordBean)object).getAudio();
        if (serializable != null) {
            serializable = ((AudioBean)serializable).getDuration();
        } else {
            n8 = 0;
            serializable = null;
        }
        n9 = this.F1((Long)object3, (Long)serializable);
        ((ProgressBar)object2).setProgress(n9);
        object2 = ((HistoricalPlayRecordBean)object).getAudio();
        n9 = 0;
        object3 = null;
        if (object2 != null) {
            n10 = ((AudioBean)object2).getSe();
        } else {
            n10 = 0;
            object2 = null;
        }
        serializable = ((HistoricalPlayRecordBean)object).getAudio();
        if (serializable != null) {
            n8 = ((AudioBean)serializable).getEp();
        } else {
            n8 = 0;
            serializable = null;
        }
        if (n10 == 0 && n8 == 0) {
            n10 = R$id.tvEpisode;
            n9 = 1;
            baseViewHolder.setGone(n10, n9 != 0);
        } else {
            int n11 = R$id.tvEpisode;
            baseViewHolder.setGone(n11, false);
            n9 = R$id.tvEpisode;
            n11 = SubjectType.AUDIO.getValue();
            Integer n12 = n11;
            object2 = i.b(n8, n10, n12);
            baseViewHolder.setText(n9, (CharSequence)object2);
        }
        object2 = ((HistoricalPlayRecordBean)object).getAudio();
        if (object2 != null) {
            string2 = ((AudioBean)object2).getSubjectTitle();
        }
        if ((n10 = (int)(TextUtils.isEmpty(string2) ? 1 : 0)) == 0) {
            n10 = R$id.tvTitle;
            if ((object = ((HistoricalPlayRecordBean)object).getAudio()) != null && (object = ((AudioBean)object).getSubjectTitle()) != null) {
                object4 = object;
            }
            baseViewHolder.setText(n10, (CharSequence)object4);
        } else {
            n10 = R$id.tvTitle;
            if ((object = ((HistoricalPlayRecordBean)object).getAudio()) != null && (object = ((AudioBean)object).getTitle()) != null) {
                object4 = object;
            }
            baseViewHolder.setText(n10, (CharSequence)object4);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void D1(HistoricalPlayRecordBean var1_1, BaseViewHolder var2_2) {
        var3_3 = var1_1.getStreamVideo();
        var4_4 = null;
        if (var3_3 != null) {
            var3_3 = var3_3.getSubjectId();
        } else {
            var5_5 = 0;
            var3_3 = null;
        }
        var6_6 = "";
        if (var3_3 != null && (var5_5 = var3_3.length()) != 0) {
            var3_3 = this.getContext();
            var7_7 = R$id.ivCore;
            var8_8 = (ImageView)var2_2.getView(var7_7);
            var9_9 = var1_1.getStreamVideo();
            if (var9_9 != null && (var9_9 = var9_9.getCoverUrl()) != null) {
                var6_6 = var9_9;
            }
            var9_9 = (var9_9 = var1_1.getStreamVideo()) != null ? var9_9.getThumbnail() : null;
            DownloadedHolderKt.a((Context)var3_3, (ImageView)var8_8, (String)var6_6, (String)var9_9);
        } else {
            var5_5 = R$id.ivCore;
            var3_3 = (ShapeableImageView)var2_2.getView(var5_5);
            var8_8 = a0.a;
            var9_9 = var1_1.getStreamVideo();
            if (var9_9 != null && (var9_9 = var9_9.getCoverUrl()) != null) {
                var6_6 = var9_9;
            }
            var6_6 = var8_8.d((String)var6_6);
            var3_3.setImageBitmap((Bitmap)var6_6);
        }
        var5_5 = R$id.tvTitle;
        var3_3 = (AppCompatTextView)var2_2.getView(var5_5);
        var10_10 = 1;
        var3_3.setMaxLines(var10_10);
        var3_3 = var1_1.getStreamVideo();
        if (var3_3 == null) ** GOTO lbl-1000
        var3_3 = var3_3.getSubjectType();
        var8_8 = SubjectType.TV;
        var7_7 = var8_8.getValue();
        if (var3_3 != null && (var5_5 = var3_3.intValue()) == var7_7) {
            var5_5 = R$id.ivCornerMark;
            var7_7 = com.transsion.baseui.R$mipmap.home_ic_tv_white;
            var2_2.setImageResource(var5_5, var7_7);
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = R$id.ivCornerMark;
            var7_7 = com.transsion.baseui.R$mipmap.home_ic_movie_white;
            var2_2.setImageResource(var5_5, var7_7);
        }
        var5_5 = R$id.tvTitle;
        var8_8 = var1_1.getStreamVideo();
        if (var8_8 != null) {
            var8_8 = var8_8.getTitle();
        } else {
            var7_7 = 0;
            var8_8 = null;
        }
        var2_2.setText(var5_5, (CharSequence)var8_8);
        var3_3 = var1_1.getStreamVideo();
        var7_7 = 0;
        var8_8 = null;
        if (var3_3 != null) {
            var5_5 = var3_3.getEp();
        } else {
            var5_5 = 0;
            var3_3 = null;
        }
        if (var5_5 > 0) {
            var5_5 = R$id.tvEpisode;
            var2_2.setGone(var5_5, false);
            var5_5 = R$id.tvEpisode;
            var6_6 = var1_1.getStreamVideo();
            if (var6_6 != null) {
                var10_10 = var6_6.getEp();
            } else {
                var10_10 = 0;
                var6_6 = null;
            }
            var9_9 = var1_1.getStreamVideo();
            if (var9_9 != null) {
                var7_7 = var9_9.getSe();
            }
            var9_9 = (var9_9 = var1_1.getStreamVideo()) != null ? var9_9.getSubjectType() : null;
            var6_6 = i.b(var10_10, var7_7, (Integer)var9_9);
            var2_2.setText(var5_5, (CharSequence)var6_6);
        } else {
            var5_5 = R$id.tvEpisode;
            var2_2.setGone(var5_5, (boolean)var10_10);
        }
        var3_3 = var1_1.getStreamVideo();
        var11_11 = 0L;
        var13_12 = var3_3 != null && (var3_3 = var3_3.getTotalDuration()) != null ? var3_3.longValue() : var11_11;
        var5_5 = var13_12 == var11_11 ? 0 : (var13_12 < var11_11 ? -1 : 1);
        if (var5_5 > 0) {
            var5_5 = R$id.tvTime;
            var9_9 = var1_1.getStreamVideo();
            if (var9_9 != null && (var9_9 = var9_9.getTotalDuration()) != null) {
                var11_11 = var9_9.longValue();
            }
            var6_6 = TimeUtilKt.n(var11_11);
            var2_2.setText(var5_5, (CharSequence)var6_6);
        }
        var5_5 = R$id.progressBar;
        var3_3 = (ProgressBar)var2_2.getView(var5_5);
        var6_6 = var1_1.getStreamVideo();
        if (var6_6 != null) {
            var11_11 = var6_6.getProgress();
            var6_6 = var11_11;
        } else {
            var10_10 = 0;
            var6_6 = null;
        }
        var1_1 = var1_1.getStreamVideo();
        if (var1_1 != null) {
            var4_4 = var1_1.getTotalDuration();
        }
        var15_13 = this.F1((Long)var6_6, var4_4);
        var3_3.setProgress(var15_13);
        var15_13 = R$id.viewStub;
        ((ViewStub)var2_2.getView(var15_13)).setVisibility(8);
    }

    /*
     * Unable to fully structure code
     */
    private final void E1(HistoricalPlayRecordBean var1_1, BaseViewHolder var2_2) {
        block50: {
            block48: {
                block49: {
                    block45: {
                        block46: {
                            block47: {
                                var3_3 = var1_1.getVideo();
                                var4_4 = "";
                                var5_5 = 2;
                                var6_6 = null;
                                if (var3_3 != null && (var7_7 = var3_3.getFileType()) == var5_5) {
                                    var7_7 = R$id.ivCore;
                                    var3_3 = (ShapeableImageView)var2_2.getView(var7_7);
                                    var8_8 = a0.a;
                                    var9_9 = var1_1.getVideo();
                                    if (var9_9 != null && (var9_9 = var9_9.getCover()) != null) {
                                        var4_4 = var9_9;
                                    }
                                    var4_4 = var8_8.d((String)var4_4);
                                    var3_3.setImageBitmap((Bitmap)var4_4);
                                } else {
                                    var3_3 = this.getContext();
                                    var10_10 = R$id.ivCore;
                                    var8_8 = (ImageView)var2_2.getView(var10_10);
                                    var9_9 = var1_1.getVideo();
                                    if (var9_9 != null && (var9_9 = var9_9.getCover()) != null) {
                                        var4_4 = var9_9;
                                    }
                                    if ((var9_9 = var1_1.getVideo()) != null) {
                                        var9_9 = var9_9.getThumbnail();
                                    } else {
                                        var11_11 = 0;
                                        var9_9 = null;
                                    }
                                    DownloadedHolderKt.a((Context)var3_3, (ImageView)var8_8, (String)var4_4, (String)var9_9);
                                }
                                var3_3 = var1_1.getVideo();
                                var12_12 = 1;
                                var10_10 = 0;
                                var8_8 = null;
                                if (var3_3 == null || (var7_7 = (int)var3_3.isSeries()) != var12_12 || (var3_3 = var1_1.getVideo()) == null || (var3_3 = var3_3.getSubjectName()) == null || (var7_7 = var3_3.length()) <= 0) break block46;
                                var3_3 = var1_1.getVideo();
                                if (var3_3 == null) break block47;
                                var3_3 = var3_3.getSubjectName();
                                break block45;
                            }
                            while (true) {
                                var7_7 = 0;
                                var3_3 = null;
                                break block45;
                                break;
                            }
                        }
                        var3_3 = var1_1.getVideo();
                        if (var3_3 != null) {
                            var7_7 = var3_3.getResolution();
                        } else {
                            var7_7 = 0;
                            var3_3 = null;
                        }
                        if (var7_7 <= 0) ** GOTO lbl-1000
                        var3_3 = var1_1.getVideo();
                        if (var3_3 == null || (var3_3 = var3_3.getSubjectName()) == null) ** GOTO lbl-1000
                        var7_7 = var3_3.length();
                        if (var7_7 > 0) {
                            var7_7 = var12_12;
                        } else {
                            var7_7 = 0;
                            var3_3 = null;
                        }
                        if (var7_7 == var12_12) {
                            var7_7 = var12_12;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var7_7 = 0;
                            var3_3 = null;
                        }
                        if (var7_7 != 0) {
                            var3_3 = var1_1.getVideo();
                            if (var3_3 != null) {
                                var7_7 = var3_3.getResolution();
                                var3_3 = var7_7;
                            } else {
                                var7_7 = 0;
                                var3_3 = null;
                            }
                            var9_9 = var1_1.getVideo();
                            if (var9_9 != null) {
                                var9_9 = var9_9.getSubjectName();
                            } else {
                                var11_11 = 0;
                                var9_9 = null;
                            }
                            var13_13 = new StringBuilder();
                            var13_13.append(var3_3);
                            var13_13.append("P ");
                            var13_13.append((String)var9_9);
                            var3_3 = var13_13.toString();
                        } else lbl-1000:
                        // 2 sources

                        {
                            if ((var3_3 = var1_1.getVideo()) == null) ** continue;
                            var3_3 = var3_3.getName();
                        }
                    }
                    var11_11 = R$id.tvTitle;
                    var2_2.setText(var11_11, (CharSequence)var3_3);
                    var3_3 = var1_1.getVideo();
                    if (var3_3 != null && (var7_7 = (int)var3_3.isSeries()) == var12_12) {
                        var7_7 = var12_12;
                    } else {
                        var7_7 = 0;
                        var3_3 = null;
                    }
                    if (var7_7 != 0) {
                        var7_7 = R$id.tvEpisode;
                        var2_2.setGone(var7_7, false);
                        var3_3 = var1_1.getVideo();
                        if (var3_3 != null) {
                            var7_7 = var3_3.getEp();
                        } else {
                            var7_7 = 0;
                            var3_3 = null;
                        }
                        if (var7_7 > 0) {
                            var7_7 = R$id.tvEpisode;
                            var9_9 = var1_1.getVideo();
                            if (var9_9 != null) {
                                var11_11 = var9_9.getEp();
                            } else {
                                var11_11 = 0;
                                var9_9 = null;
                            }
                            var13_13 = var1_1.getVideo();
                            if (var13_13 != null) {
                                var14_14 = var13_13.getSe();
                            } else {
                                var14_14 = 0;
                                var13_13 = null;
                            }
                            var15_15 = var1_1.getVideo();
                            if (var15_15 != null) {
                                var16_16 = var15_15.getType();
                                var15_15 = var16_16;
                            } else {
                                var16_17 = false;
                                var15_15 = null;
                            }
                            var9_9 = i.b(var11_11, var14_14, (Integer)var15_15);
                            var2_2.setText(var7_7, (CharSequence)var9_9);
                        } else {
                            var7_7 = R$id.tvEpisode;
                            var9_9 = var1_1.getVideo();
                            if (var9_9 != null) {
                                var11_11 = var9_9.getEpse();
                            } else {
                                var11_11 = 0;
                                var9_9 = null;
                            }
                            var9_9 = i.c(var11_11, (boolean)var12_12);
                            var2_2.setText(var7_7, (CharSequence)var9_9);
                        }
                    } else {
                        var7_7 = R$id.tvEpisode;
                        var2_2.setGone(var7_7, (boolean)var12_12);
                    }
                    var7_7 = var1_1.getType();
                    if (var7_7 == var5_5) break block48;
                    var5_5 = 3;
                    if (var7_7 == var5_5) break block49;
                    var5_5 = 5;
                    if (var7_7 == var5_5 || var7_7 == (var5_5 = 6)) break block48;
                    var7_7 = R$id.ivCornerMark;
                    var5_5 = com.transsion.baseui.R$mipmap.home_ic_audio_white;
                    var2_2.setImageResource(var7_7, var5_5);
                    break block50;
                }
                var7_7 = R$id.ivCornerMark;
                var17_18 = var1_1.getVideo();
                if (var17_18 != null && (var5_5 = (int)var17_18.isShotTV()) == var12_12) {
                    var5_5 = var12_12;
                } else {
                    var5_5 = 0;
                    var17_18 = null;
                }
                var5_5 = var5_5 != 0 ? com.transsion.baseui.R$mipmap.home_ic_short_tv_white : com.transsion.baseui.R$mipmap.home_ic_tv_white;
                var2_2.setImageResource(var7_7, var5_5);
                break block50;
            }
            var7_7 = R$id.ivCornerMark;
            var5_5 = com.transsion.baseui.R$mipmap.home_ic_movie_white;
            var2_2.setImageResource(var7_7, var5_5);
        }
        var3_3 = var1_1.getVideo();
        var18_19 = 0L;
        var20_20 = var3_3 != null && (var3_3 = var3_3.getDuration()) != null ? var3_3.longValue() : var18_19;
        var7_7 = var20_20 == var18_19 ? 0 : (var20_20 < var18_19 ? -1 : 1);
        if (var7_7 > 0) {
            var7_7 = R$id.tvTime;
            var17_18 = var1_1.getVideo();
            if (var17_18 != null && (var17_18 = var17_18.getDuration()) != null) {
                var18_19 = var17_18.longValue();
            }
            var17_18 = TimeUtilKt.n(var18_19);
            var2_2.setText(var7_7, (CharSequence)var17_18);
        }
        var7_7 = R$id.progressBar;
        var3_3 = (ProgressBar)var2_2.getView(var7_7);
        var17_18 = var1_1.getVideo();
        if (var17_18 != null) {
            var18_19 = var17_18.getReadProgress();
            var17_18 = var18_19;
        } else {
            var5_5 = 0;
            var17_18 = null;
        }
        var9_9 = var1_1.getVideo();
        if (var9_9 != null) {
            var6_6 = var9_9.getDuration();
        }
        var5_5 = this.F1((Long)var17_18, var6_6);
        var3_3.setProgress(var5_5);
        var3_3 = var1_1.isLocalFileDelete();
        var17_18 = Boolean.TRUE;
        var7_7 = (int)Intrinsics.c(var3_3, var17_18);
        if (var7_7 != 0) ** GOTO lbl-1000
        if ((var1_1 = var1_1.getVideo()) == null || (var22_21 = (int)var1_1.isFileExist()) != 0) {
            var12_12 = 0;
            var4_4 = null;
        }
        if (var12_12 == 0) {
            var22_21 = R$id.viewStub;
            var1_1 = (ViewStub)var2_2.getView(var22_21);
            var23_22 = 8;
            var1_1.setVisibility(var23_22);
        } else lbl-1000:
        // 2 sources

        {
            var22_21 = R$id.viewStub;
            var1_1 = (ViewStub)var2_2.getView(var22_21);
            var1_1.setVisibility(0);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final int F1(Long object, Long object2) {
        Throwable throwable2;
        block5: {
            block4: {
                try {
                    // empty try
                }
                catch (Throwable throwable2) {}
                if (object == null || object2 == null) break block4;
                long l8 = (Long)object;
                int n8 = 100;
                long l9 = n8;
                l8 *= l9;
                long l10 = (Long)object2;
                return (int)(l8 / l10);
                break block5;
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return 0;
        }
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return 0;
    }

    protected void B1(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity serializable) {
        Intrinsics.h(baseViewHolder, "holder");
        Object object = "item";
        Intrinsics.h(serializable, (String)object);
        serializable = ((HistoricalPlayRecordMultipleEntity)serializable).getHistorical();
        if (serializable != null) {
            int n8;
            int n9 = ((HistoricalPlayRecordBean)serializable).getType();
            if (n9 == (n8 = 1)) {
                this.C1((HistoricalPlayRecordBean)serializable, baseViewHolder);
            } else {
                object = ((HistoricalPlayRecordBean)serializable).getStreamVideo();
                if (object != null) {
                    this.D1((HistoricalPlayRecordBean)serializable, baseViewHolder);
                }
            }
        }
    }
}

