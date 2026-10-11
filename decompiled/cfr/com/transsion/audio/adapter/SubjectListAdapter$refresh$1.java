/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.audio.R$drawable;
import com.transsion.audio.R$id;
import com.transsion.audio.R$string;
import com.transsion.audio.adapter.SubjectListAdapter;
import com.transsion.audio.adapter.e;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.moviedetailapi.DownloadItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubjectListAdapter$refresh$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadItem $download;
    final /* synthetic */ BaseViewHolder $holder;
    int label;
    final /* synthetic */ SubjectListAdapter this$0;

    SubjectListAdapter$refresh$1(DownloadItem downloadItem, BaseViewHolder baseViewHolder, SubjectListAdapter subjectListAdapter, Continuation continuation) {
        this.$download = downloadItem;
        this.$holder = baseViewHolder;
        this.this$0 = subjectListAdapter;
        super(2, continuation);
    }

    public static /* synthetic */ void a(DownloadItem downloadItem, ImageView imageView, SubjectListAdapter subjectListAdapter, View view) {
        SubjectListAdapter$refresh$1.d(downloadItem, imageView, subjectListAdapter, view);
    }

    private static final void d(DownloadItem downloadItem, ImageView object, SubjectListAdapter subjectListAdapter, View object2) {
        int n8;
        int n9;
        object2 = downloadItem.getStatus();
        if (object2 != null && (n9 = ((Integer)object2).intValue()) == (n8 = 3)) {
            n9 = R$drawable.play_progress_bg;
            ((ImageView)object).setImageResource(n9);
        } else {
            n9 = R$drawable.playing_progress_bg;
            ((ImageView)object).setImageResource(n9);
        }
        object = subjectListAdapter.H1();
        if (object != null) {
            object.a(downloadItem);
        }
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadItem downloadItem = this.$download;
        BaseViewHolder baseViewHolder = this.$holder;
        SubjectListAdapter subjectListAdapter = this.this$0;
        object = new SubjectListAdapter$refresh$1(downloadItem, baseViewHolder, subjectListAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListAdapter$refresh$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListAdapter$refresh$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block20: {
            block19: {
                block18: {
                    block16: {
                        block17: {
                            var2_2 = IntrinsicsKt.f();
                            var3_3 = this.label;
                            var4_4 = null;
                            var5_5 = 1;
                            if (var3_3 == 0) break block16;
                            if (var3_3 != var5_5) break block17;
                            ResultKt.b(var1_1);
                            break block18;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var1_1);
                    var1_1 = this.$download.getUrl();
                    if (var1_1 != null && (var6_6 = SubjectListAdapter.C1(this.this$0)) != null) {
                        this.label = var5_5;
                        if ((var1_1 = var6_6.c((String)var1_1, this)) == var2_2) {
                            return var2_2;
                        } else {
                            ** GOTO lbl20
                        }
                    }
                    break block19;
                }
                var1_1 = (AudioBean)var1_1;
                break block20;
            }
            var7_7 = 0;
            var1_1 = null;
        }
        var2_2 = this.$holder;
        var3_3 = R$id.tv_process;
        var2_2 = (TextView)var2_2.getView(var3_3);
        var8_8 = 0L;
        var10_9 = var1_1 != null && (var6_6 = var1_1.getReadProcess()) != null ? var6_6.longValue() : var8_8;
        var12_10 = 1L;
        var14_11 = var1_1 != null && (var6_6 = var1_1.getDuration()) != null ? var6_6.longValue() : var12_10;
        var3_3 = var14_11 == var8_8 ? 0 : (var14_11 < var8_8 ? -1 : 1);
        if (var3_3 > 0) {
            var12_10 = var14_11;
        }
        var16_12 = (float)var10_9 * 1.0f;
        var17_13 = var12_10;
        var16_12 /= var17_13;
        var18_14 = 100;
        var17_13 = var18_14;
        var3_3 = (int)(var16_12 *= var17_13);
        if (var3_3 >= 0) {
            var18_14 = 101;
            var17_13 = 1.42E-43f;
            if (var3_3 < var18_14) {
                var19_15 = this.this$0.getContext();
                var20_16 = R$string.listened;
                var19_15 = var19_15.getString(var20_16);
                var21_17 = new StringBuilder();
                var21_17.append(var3_3);
                var21_17.append((String)var19_15);
                var19_15 = var21_17.toString();
                var2_2.setText((CharSequence)var19_15);
            }
        }
        var19_15 = this.$holder;
        var20_16 = R$id.pb_subject;
        var19_15 = (ProgressBar)var19_15.getView(var20_16);
        var21_17 = this.$holder;
        var22_18 = R$id.iv_subject;
        var21_17 = (ImageView)var21_17.getView(var22_18);
        var22_18 = 0;
        var21_17.setVisibility(0);
        var23_19 = 8;
        var19_15.setVisibility(var23_19);
        var24_20 = R$drawable.play_progress_bg;
        var21_17.setImageResource(var24_20);
        var25_21 = this.$download.getStatus();
        if (var25_21 == null) {
            if (var1_1 != null) {
                var7_7 = var1_1.getStatus();
                var4_4 = Boxing.d(var7_7);
            }
        } else {
            var4_4 = var25_21;
        }
        if (var4_4 != null && (var7_7 = var4_4.intValue()) == var5_5) {
            var1_1 = "Not open";
            var2_2.setText((CharSequence)var1_1);
            var19_15.setVisibility(var23_19);
            var21_17.setVisibility(0);
        } else if (var4_4 != null && (var7_7 = var4_4.intValue()) == (var5_5 = 6)) {
            var1_1 = "Finished";
            var2_2.setText((CharSequence)var1_1);
            var19_15.setVisibility(var23_19);
            var21_17.setVisibility(0);
        } else if (var4_4 != null && (var7_7 = var4_4.intValue()) == (var5_5 = 7)) {
            var1_1 = "ERROR";
            var2_2.setText((CharSequence)var1_1);
            var19_15.setVisibility(var23_19);
            var21_17.setVisibility(0);
        } else {
            var19_15.setVisibility(0);
            if (var4_4 != null && (var7_7 = var4_4.intValue()) == (var26_22 = 3)) {
                var7_7 = R$drawable.playing_progress_bg;
                var21_17.setImageResource(var7_7);
            } else {
                var7_7 = R$drawable.play_progress_bg;
                var21_17.setImageResource(var7_7);
            }
            var19_15.setProgress(var3_3);
        }
        var1_1 = this.$download;
        var2_2 = this.this$0;
        var6_6 = new e((DownloadItem)var1_1, (ImageView)var21_17, (SubjectListAdapter)var2_2);
        var21_17.setOnClickListener((View.OnClickListener)var6_6);
        return Unit.a;
    }
}

