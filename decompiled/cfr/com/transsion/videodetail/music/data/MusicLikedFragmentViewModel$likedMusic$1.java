/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import bh.b;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.videodetail.music.bean.LikeListActionEnum;
import com.transsion.videodetail.music.bean.MusicLikedRemoteActionBean;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.videodetail.music.data.a;
import com.transsion.videodetail.music.data.a$a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.json.JSONObject;

final class MusicLikedFragmentViewModel$likedMusic$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ LikeListActionEnum $action;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    MusicLikedFragmentViewModel$likedMusic$1(String string2, LikeListActionEnum likeListActionEnum, MusicLikedFragmentViewModel musicLikedFragmentViewModel, Continuation continuation) {
        this.$subjectId = string2;
        this.$action = likeListActionEnum;
        this.this$0 = musicLikedFragmentViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        LikeListActionEnum likeListActionEnum = this.$action;
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.this$0;
        MusicLikedFragmentViewModel$likedMusic$1 musicLikedFragmentViewModel$likedMusic$1 = new MusicLikedFragmentViewModel$likedMusic$1(string2, likeListActionEnum, musicLikedFragmentViewModel, continuation);
        musicLikedFragmentViewModel$likedMusic$1.L$0 = object;
        return musicLikedFragmentViewModel$likedMusic$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicLikedFragmentViewModel$likedMusic$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicLikedFragmentViewModel$likedMusic$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block11: {
            block10: {
                block12: {
                    var2_3 = IntrinsicsKt.f();
                    var3_4 = this.label;
                    var4_5 = 1;
                    if (var3_4 != 0) {
                        if (var3_4 != var4_5) {
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        var2_3 = (MusicLikedFragmentViewModel)this.L$0;
                        try {
                            ResultKt.b(var1_1);
                            break block10;
                        }
                        finally {
                            break block11;
                        }
                    }
                    ResultKt.b(var1_1);
                    var1_1 = (n0)this.L$0;
                    var1_1 = this.$subjectId;
                    var5_6 = this.$action;
                    var6_7 = this.this$0;
                    try {
                        var7_8 = Result.Companion;
                        var7_8 = new JSONObject();
                        var8_9 = "subjectId";
                        var7_8.put((String)var8_9, var1_1);
                        var1_1 = "action";
                        var3_4 = var5_6.getValue();
                        var7_8.put((String)var1_1, var3_4);
                        var8_9 = MusicLikedFragmentViewModel.j((MusicLikedFragmentViewModel)var6_7);
                        var1_1 = b.a;
                        var5_6 = var7_8.toString();
                        var7_8 = "toString(...)";
                        Intrinsics.g(var5_6, (String)var7_8);
                        var9_10 = var1_1.a(var5_6);
                        this.L$0 = var6_7;
                        this.label = var4_5;
                        var10_11 = 2;
                        var1_1 = a$a.b((a)var8_9, var9_10, null, this, var10_11, null);
                        if (var1_1 != var2_3) break block12;
                        return var2_3;
                    }
                    catch (Throwable var1_2) {}
                }
                var2_3 = var6_7;
            }
            var1_1 = (BaseDto)var1_1;
            var5_6 = var1_1.getData();
            var5_6 = (MusicLikedRemoteActionBean)var5_6;
            if (var5_6 == null) ** GOTO lbl-1000
            var5_6 = var5_6.getAction();
            var11_12 = LikeListActionEnum.ADD;
            var4_5 = var11_12.getValue();
            if (var5_6 != null && (var3_4 = var5_6.intValue()) == var4_5) {
                var5_6 = "\u6536\u85cf";
            } else lbl-1000:
            // 2 sources

            {
                var5_6 = "\u53d6\u6d88";
            }
            var11_12 = kx.a.a;
            var2_3 = MusicLikedFragmentViewModel.f((MusicLikedFragmentViewModel)var2_3);
            var1_1 = var1_1.getData();
            var6_7 = new StringBuilder();
            var6_7.append((String)var2_3);
            var2_3 = " --> likedMusic() --> ";
            var6_7.append((String)var2_3);
            var6_7.append((String)var5_6);
            var2_3 = "\u6210\u529f,\u540c\u6b65\u672c\u5730\u6570\u636e\u5e93 --> likeMusic = ";
            var6_7.append((String)var2_3);
            var6_7.append(var1_1);
            var1_1 = var6_7.toString();
            var11_12.a((String)var1_1);
            var1_1 = Unit.a;
            return Result.constructor-impl(var1_1);
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var2_3 = this.this$0;
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) {
            return Unit.a;
        }
        var5_6 = kx.a.a;
        var2_3 = MusicLikedFragmentViewModel.f((MusicLikedFragmentViewModel)var2_3);
        var11_12 = new StringBuilder();
        var11_12.append((String)var2_3);
        var2_3 = " --> likedMusic() --> it = ";
        var11_12.append((String)var2_3);
        var11_12.append(var1_1);
        var1_1 = var11_12.toString();
        var5_6.b((String)var1_1);
        return Unit.a;
    }
}

