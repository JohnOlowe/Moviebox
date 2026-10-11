package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.PlaybackRecordDao;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.baselib.db.video.PlaybackRecordDao$DefaultImpls", f = "PlaybackRecordDao.kt", l = {76, 77, 79}, m = "insertOrUpdate")
/* compiled from: source */
final class PlaybackRecordDao$insertOrUpdate$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    PlaybackRecordDao$insertOrUpdate$1(Continuation<? super PlaybackRecordDao$insertOrUpdate$1> continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return PlaybackRecordDao.DefaultImpls.a((PlaybackRecordDao) null, (PlaybackRecordTable) null, this);
    }
}
