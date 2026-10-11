/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.transsion.subtitle.helper.e;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;

final class UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SubtitleDownloadTable $bean;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, SubtitleDownloadTable subtitleDownloadTable, Continuation continuation) {
        this.this$0 = uGCImmVideoSubtitleControlImp;
        this.$bean = subtitleDownloadTable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.this$0;
        SubtitleDownloadTable subtitleDownloadTable = this.$bean;
        object = new UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1(uGCImmVideoSubtitleControlImp, subtitleDownloadTable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            String string2;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            block5: {
                boolean bl;
                ResultKt.b(object);
                object7 = UGCImmVideoSubtitleControlImp.s(this.this$0);
                if (object7 == null || (object7 = ((a)object7).d()) == null || (object7 = (List)((LiveData)object7).f()) == null) {
                    object7 = new ArrayList();
                }
                object6 = object7;
                object6 = (Iterable)object7;
                object5 = this.$bean;
                object6 = object6.iterator();
                while (bl = object6.hasNext()) {
                    int n9;
                    object3 = object4 = object6.next();
                    object3 = (eu.a)object4;
                    string2 = ((eu.a)object3).b().getId();
                    int n10 = Intrinsics.c(string2, object2 = ((SubtitleDownloadTable)object5).getId());
                    if (n10 == 0 || (n9 = ((SubtitleDownloadTable)(object3 = ((eu.a)object3).b())).getResourceStreamType()) != (n10 = ((SubtitleDownloadTable)object5).getResourceStreamType())) continue;
                    break block5;
                }
                bl = false;
                object4 = null;
            }
            object6 = this.$bean;
            object5 = this.this$0;
            object4 = (eu.a)object4;
            if (object4 == null) {
                object4 = new eu.a((SubtitleDownloadTable)object6);
                object7.add(object4);
                object3 = UGCImmVideoSubtitleControlImp.s((UGCImmVideoSubtitleControlImp)object5);
                if (object3 != null && (object3 = ((a)object3).d()) != null) {
                    ((b0)object3).q(object7);
                }
                object3 = UGCImmVideoSubtitleControlImp.p((UGCImmVideoSubtitleControlImp)object5);
                string2 = ((SubtitleDownloadTable)object6).getPath();
                object4 = e.b(object4);
                ((SimpleSubtitleView)object3).setSubtitlePath(string2, (String)object4);
                object2 = lg.a.a;
                String string3 = UGCImmVideoSubtitleControlImp.q((UGCImmVideoSubtitleControlImp)object5);
                n8 = object7.size();
                object5 = ((SubtitleDownloadTable)object6).getName();
                object6 = ((SubtitleDownloadTable)object6).getLanName();
                object4 = new StringBuilder();
                object3 = " onSaveDownload() --> ";
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(n8);
                ((StringBuilder)object4).append(",  \u8bbe\u7f6e\u5b57\u5e55\uff1a");
                ((StringBuilder)object4).append((String)object5);
                object7 = ",";
                ((StringBuilder)object4).append((String)object7);
                ((StringBuilder)object4).append((String)object6);
                String string4 = ((StringBuilder)object4).toString();
                int n11 = 4;
                a$a.f((a$a)object2, string3, string4, false, n11, null);
            }
            object7 = lg.a.a;
            object6 = UGCImmVideoSubtitleControlImp.q(this.this$0);
            a$a.f((a$a)object7, (String)object6, " onSaveDownload() --> \u6dfb\u52a0\u5230\u6570\u636e\u5e93", false, 4, null);
            return Unit.a;
        }
        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw illegalStateException;
    }
}

