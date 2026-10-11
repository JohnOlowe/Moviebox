/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kx.a;

final class MusicLikedFragmentViewModel$getMusicLiked$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $from;
    int label;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    MusicLikedFragmentViewModel$getMusicLiked$1(MusicLikedFragmentViewModel musicLikedFragmentViewModel, String string2, Continuation continuation) {
        this.this$0 = musicLikedFragmentViewModel;
        this.$from = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.this$0;
        String string2 = this.$from;
        object = new MusicLikedFragmentViewModel$getMusicLiked$1(musicLikedFragmentViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicLikedFragmentViewModel$getMusicLiked$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicLikedFragmentViewModel$getMusicLiked$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            int n8;
            int n9;
            Object object2;
            block9: {
                int n10;
                block6: {
                    block7: {
                        object2 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n9 = 3;
                        n8 = 2;
                        n10 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n10) break block7;
                        if (n11 != n8 && n11 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object = MusicLikedFragmentViewModel.k(this.this$0);
                this.label = n10;
                object = object.a(this);
                if (object == object2) {
                    return object2;
                }
            }
            object = (Number)object;
            int n12 = ((Number)object).intValue();
            MusicLikedFragmentViewModel.l(this.this$0).clear();
            a a9 = a.a;
            String string2 = MusicLikedFragmentViewModel.f(this.this$0);
            String string3 = this.$from;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> getMusicLiked() --> \u52a0\u8f7d\u97f3\u4e50\u6536\u85cf\u6570\u636e --> count = ");
            stringBuilder.append(n12);
            stringBuilder.append(" --> from = ");
            stringBuilder.append(string3);
            string2 = stringBuilder.toString();
            a9.a(string2);
            if (n12 > 0) {
                object = this.this$0;
                this.label = n8;
                if ((object = MusicLikedFragmentViewModel.n((MusicLikedFragmentViewModel)object, this)) == object2) {
                    return object2;
                }
            } else {
                object = this.this$0;
                this.label = n9;
                if ((object = MusicLikedFragmentViewModel.o((MusicLikedFragmentViewModel)object, this)) == object2) {
                    return object2;
                }
            }
        }
        return Unit.a;
    }
}

