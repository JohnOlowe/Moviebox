/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.i;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$1;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$3;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$a;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class SubtitleDownloadViewModel$searchSubtitleList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadBean;
    final /* synthetic */ i $keyword;
    final /* synthetic */ List $languageList;
    final /* synthetic */ String $languages;
    final /* synthetic */ String $nextPage;
    final /* synthetic */ int $perPage;
    int label;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    SubtitleDownloadViewModel$searchSubtitleList$1(SubtitleDownloadViewModel subtitleDownloadViewModel, DownloadBean downloadBean, i i8, List list2, String string2, String string3, int n8, Continuation continuation) {
        this.this$0 = subtitleDownloadViewModel;
        this.$downloadBean = downloadBean;
        this.$keyword = i8;
        this.$languageList = list2;
        this.$languages = string2;
        this.$nextPage = string3;
        this.$perPage = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.this$0;
        DownloadBean downloadBean = this.$downloadBean;
        i i8 = this.$keyword;
        List list2 = this.$languageList;
        String string2 = this.$languages;
        String string3 = this.$nextPage;
        int n8 = this.$perPage;
        object = new SubtitleDownloadViewModel$searchSubtitleList$1(subtitleDownloadViewModel, downloadBean, i8, list2, string2, string3, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubtitleDownloadViewModel$searchSubtitleList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleDownloadViewModel$searchSubtitleList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            Object object3;
            ResultKt.b(object);
            Object object4 = this.this$0;
            DownloadBean downloadBean = this.$downloadBean;
            i i8 = this.$keyword;
            List list2 = this.$languageList;
            Object object5 = object3;
            object3 = new SubtitleDownloadViewModel$searchSubtitleList$1$1((SubtitleDownloadViewModel)object4, downloadBean, i8, list2, null);
            b b9 = d.s((Function2)object3);
            SubtitleDownloadViewModel subtitleDownloadViewModel = this.this$0;
            i i9 = this.$keyword;
            String string2 = this.$languages;
            DownloadBean downloadBean2 = this.$downloadBean;
            object3 = this.$nextPage;
            int n10 = this.$perPage;
            object4 = new SubtitleDownloadViewModel$searchSubtitleList$1$invokeSuspend$$inlined$map$1(b9, subtitleDownloadViewModel, i9, string2, downloadBean2, (String)object3, n10);
            n10 = 0;
            object3 = new SubtitleDownloadViewModel$searchSubtitleList$1$3(null);
            object3 = d.f((b)object4, (Function3)object3);
            object4 = this.this$0;
            object5 = new SubtitleDownloadViewModel$searchSubtitleList$1$a((SubtitleDownloadViewModel)object4);
            this.label = n9;
            object3 = object3.a((c)object5, this);
            if (object3 != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object2;
    }
}

