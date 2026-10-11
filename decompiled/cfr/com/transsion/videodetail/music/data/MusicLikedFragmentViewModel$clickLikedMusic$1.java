/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.bean.LikeListActionEnum;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import java.util.Collection;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MusicLikedFragmentViewModel$clickLikedMusic$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $subject;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    MusicLikedFragmentViewModel$clickLikedMusic$1(Subject subject, MusicLikedFragmentViewModel musicLikedFragmentViewModel, Continuation continuation) {
        this.$subject = subject;
        this.this$0 = musicLikedFragmentViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$subject;
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.this$0;
        MusicLikedFragmentViewModel$clickLikedMusic$1 musicLikedFragmentViewModel$clickLikedMusic$1 = new MusicLikedFragmentViewModel$clickLikedMusic$1(subject, musicLikedFragmentViewModel, continuation);
        musicLikedFragmentViewModel$clickLikedMusic$1.L$0 = object;
        return musicLikedFragmentViewModel$clickLikedMusic$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicLikedFragmentViewModel$clickLikedMusic$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicLikedFragmentViewModel$clickLikedMusic$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block13: {
            block12: {
                block14: {
                    block15: {
                        var2_2 = this;
                        var3_3 = IntrinsicsKt.f();
                        var4_5 = this.label;
                        var5_6 = 2;
                        var6_7 = 1;
                        if (var4_5 == 0) break block14;
                        if (var4_5 == var6_7) break block15;
                        if (var4_5 != var5_6) {
                            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var3_3;
                        }
                        var3_3 = (MusicLikedRemoteItemBean)this.L$2;
                        var7_8 = (MusicLikedFragmentViewModel)this.L$1;
                        var8_9 = (Subject)this.L$0;
                        try {
                            ResultKt.b(var1_1);
                            ** GOTO lbl-1000
                        }
                        catch (Throwable var3_4) {
                            break block12;
                        }
                    }
                    var3_3 = (MusicLikedRemoteItemBean)this.L$2;
                    var7_8 = (MusicLikedFragmentViewModel)this.L$1;
                    var8_9 = (Subject)this.L$0;
                    {
                        ResultKt.b(var1_1);
                        ** GOTO lbl-1000
                    }
                }
                ResultKt.b(var1_1);
                var7_8 = (n0)this.L$0;
                var7_8 = this.$subject;
                var9_10 = this.this$0;
                {
                    var10_11 = Result.Companion;
                    var11_12 = 2047;
                    var12_13 = 0;
                    var13_14 = null;
                    var14_15 = var10_11;
                    var10_11 = new MusicLikedRemoteItemBean(null, null, null, null, null, null, null, null, null, null, null, var11_12, null);
                    var14_15 = var7_8.getSubjectId();
                    var10_11.setSubjectId((String)var14_15);
                    var14_15 = var7_8.getTitle();
                    var10_11.setTitle((String)var14_15);
                    var14_15 = var7_8.getCover();
                    var10_11.setCover((Cover)var14_15);
                    var14_15 = var7_8.getCountryName();
                    var10_11.setCountryName((String)var14_15);
                    var14_15 = var7_8.getGenre();
                    var10_11.setGenre((String)var14_15);
                    var14_15 = var7_8.getReleaseDate();
                    var10_11.setReleaseDate((String)var14_15);
                    var14_15 = var7_8.getDurationSeconds();
                    var10_11.setDurationSeconds((Integer)var14_15);
                    var15_16 = System.currentTimeMillis();
                    var14_15 = Boxing.e(var15_16);
                    var10_11.setLikeTime((Long)var14_15);
                    var14_15 = var7_8.getStaffList();
                    if (var14_15 != null) {
                        var13_14 = var14_15;
                        var13_14 = (Collection)var14_15;
                        var12_13 = var13_14.isEmpty();
                        if (var12_13 == 0) {
                            var12_13 = 0;
                            var13_14 = null;
                            var14_15 = var14_15.get(0);
                            var14_15 = (Staff)var14_15;
                            var13_14 = var14_15.getName();
                            var10_11.setSingerName((String)var13_14);
                            var14_15 = var14_15.getAvatarUrl();
                            var10_11.setSingerAvatar((String)var14_15);
                        }
                    }
                    if ((var14_15 = var7_8.getLikeStatus()) == null || (var12_13 = var14_15.intValue()) != 0) ** GOTO lbl84
                    var2_2.L$0 = var7_8;
                    var2_2.L$1 = var9_10;
                    var2_2.L$2 = var10_11;
                    var2_2.label = var6_7;
                    var8_9 = MusicLikedFragmentViewModel.m((MusicLikedFragmentViewModel)var9_10, (MusicLikedRemoteItemBean)var10_11, var2_2);
                    if (var8_9 == var3_3) {
                        return var3_3;
                    }
                    var8_9 = var7_8;
                    var7_8 = var9_10;
                    var3_3 = var10_11;
                }
lbl-1000:
                // 2 sources

                {
                    var17_17 = LikeListActionEnum.ADD;
lbl79:
                    // 2 sources

                    while (true) {
                        var10_11 = var3_3;
                        var9_10 = var7_8;
                        var7_8 = var8_9;
                        ** GOTO lbl98
                        break;
                    }
lbl84:
                    // 1 sources

                    if (var14_15 == null || (var18_18 = var14_15.intValue()) != var6_7) ** GOTO lbl97
                    var2_2.L$0 = var7_8;
                    var2_2.L$1 = var9_10;
                    var2_2.L$2 = var10_11;
                    var2_2.label = var5_6;
                    var8_9 = MusicLikedFragmentViewModel.e((MusicLikedFragmentViewModel)var9_10, (MusicLikedRemoteItemBean)var10_11, var2_2);
                    if (var8_9 == var3_3) {
                        return var3_3;
                    }
                    var8_9 = var7_8;
                    var7_8 = var9_10;
                    var3_3 = var10_11;
                }
lbl-1000:
                // 2 sources

                {
                    var17_17 = LikeListActionEnum.REMOVE;
                    ** continue;
lbl97:
                    // 1 sources

                    var17_17 = LikeListActionEnum.ADD;
lbl98:
                    // 2 sources

                    var10_11.setActionEnum(var17_17);
                    var3_3 = MusicLikedFragmentViewModel.h((MusicLikedFragmentViewModel)var9_10);
                    var3_3.n(var10_11);
                    MusicLikedFragmentViewModel.i((MusicLikedFragmentViewModel)var9_10);
                    var3_3 = var7_8.getSubjectId();
                    var9_10.G((String)var3_3, var17_17);
                    var3_3 = Unit.a;
                    var3_3 = Result.constructor-impl(var3_3);
                    break block13;
                }
            }
            var7_8 = Result.Companion;
            var3_3 = Result.constructor-impl(ResultKt.a(var3_4));
        }
        Result.exceptionOrNull-impl(var3_3);
        return Unit.a;
    }
}

