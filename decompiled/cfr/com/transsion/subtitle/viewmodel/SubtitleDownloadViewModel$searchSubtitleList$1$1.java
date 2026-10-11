/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.i;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class SubtitleDownloadViewModel$searchSubtitleList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadBean;
    final /* synthetic */ i $keyword;
    final /* synthetic */ List $languageList;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    SubtitleDownloadViewModel$searchSubtitleList$1$1(SubtitleDownloadViewModel subtitleDownloadViewModel, DownloadBean downloadBean, i i8, List list2, Continuation continuation) {
        this.this$0 = subtitleDownloadViewModel;
        this.$downloadBean = downloadBean;
        this.$keyword = i8;
        this.$languageList = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.this$0;
        DownloadBean downloadBean = this.$downloadBean;
        i i8 = this.$keyword;
        List list2 = this.$languageList;
        SubtitleDownloadViewModel$searchSubtitleList$1$1 subtitleDownloadViewModel$searchSubtitleList$1$1 = new SubtitleDownloadViewModel$searchSubtitleList$1$1(subtitleDownloadViewModel, downloadBean, i8, list2, continuation);
        subtitleDownloadViewModel$searchSubtitleList$1$1.L$0 = object;
        return subtitleDownloadViewModel$searchSubtitleList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (SubtitleDownloadViewModel$searchSubtitleList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleDownloadViewModel$searchSubtitleList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block6: {
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = this.this$0;
                DownloadBean downloadBean = this.$downloadBean;
                i i8 = this.$keyword;
                List list2 = this.$languageList;
                this.L$0 = object2;
                this.label = n8;
                object = SubtitleDownloadViewModel.f((SubtitleDownloadViewModel)object, downloadBean, i8, list2, this);
                if (object == object3) {
                    return object3;
                }
            }
            n8 = 0;
            this.L$0 = null;
            this.label = n9;
            object = object2.emit(object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

