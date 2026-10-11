package com.transsion.subtitle.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel", f = "SubtitleDownloadViewModel.kt", l = {251, 256}, m = "searchFromOpenSubtitleNewApi")
/* compiled from: source */
final class SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1(SubtitleDownloadViewModel subtitleDownloadViewModel, Continuation<? super SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1> continuation) {
        super(continuation);
        this.this$0 = subtitleDownloadViewModel;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s((DownloadBean) null, (i) null, (List) null, this);
    }
}
