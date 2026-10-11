/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import android.content.Context;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.VideoSubtitleControl$downloadListener$1;
import com.transsion.subtitle.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.n0;

final class VideoSubtitleControl$downloadListener$1$onComplete$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SubtitleDownloadTable $stDownloadTable;
    int label;
    final /* synthetic */ VideoSubtitleControl this$0;
    final /* synthetic */ VideoSubtitleControl$downloadListener$1 this$1;

    VideoSubtitleControl$downloadListener$1$onComplete$1(SubtitleDownloadTable subtitleDownloadTable, VideoSubtitleControl videoSubtitleControl, VideoSubtitleControl$downloadListener$1 var3_3, Continuation continuation) {
        this.$stDownloadTable = subtitleDownloadTable;
        this.this$0 = videoSubtitleControl;
        this.this$1 = var3_3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubtitleDownloadTable subtitleDownloadTable = this.$stDownloadTable;
        VideoSubtitleControl videoSubtitleControl = this.this$0;
        VideoSubtitleControl$downloadListener$1 var5_5 = this.this$1;
        object = new VideoSubtitleControl$downloadListener$1$onComplete$1(subtitleDownloadTable, videoSubtitleControl, var5_5, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoSubtitleControl$downloadListener$1$onComplete$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoSubtitleControl$downloadListener$1$onComplete$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            int n9;
            ResultKt.b(object);
            object = this.$stDownloadTable.getResourceId();
            Object object3 = VideoSubtitleControl.j(this.this$0);
            if (object3 != null) {
                object3 = ((DownloadBean)object3).getSubtitleResId();
            } else {
                n8 = 0;
                object3 = null;
            }
            boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)object3);
            if (!bl) {
                object = a.a;
                object3 = this.this$0.getClass().getSimpleName();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object3);
                stringBuilder.append(" --> onComplete() --> \u5b57\u5e55\u4e0b\u8f7d\u6210\u529f\uff0c\u4e0d\u662f\u5f53\u524d\u89c6\u9891\uff0c\u4e0d\u505a\u5904\u7406");
                object3 = stringBuilder.toString();
                ((a)object).a((String)object3);
                return Unit.a;
            }
            object = VideoSubtitleControl.n(this.this$0);
            if (object != null) {
                object3 = Utils.a();
                n9 = R$string.subtitle_downloaded_successfully;
                object3 = ((Context)object3).getString(n9);
                object.invoke(object3);
            }
            object3 = this.$stDownloadTable;
            object = new eu.a((SubtitleDownloadTable)object3);
            object3 = VideoSubtitleControl.r(this.this$0);
            Object object4 = this.$stDownloadTable.getLanName();
            String string2 = "";
            if (object4 == null) {
                object4 = string2;
            }
            if ((object2 = this.$stDownloadTable.getLan()) == null) {
                object2 = string2;
            }
            int n10 = this.$stDownloadTable.getType();
            Object object5 = Boxing.d(n10);
            object3.invoke(object4, object2, object5);
            object3 = this.this$0;
            n8 = VideoSubtitleControl.w((VideoSubtitleControl)object3) ? 1 : 0;
            if (n8 != 0) {
                object3 = this.this$1;
                VideoSubtitleControl$downloadListener$1.b((VideoSubtitleControl$downloadListener$1)object3, (eu.a)object);
            } else {
                object3 = this.this$1;
                VideoSubtitleControl$downloadListener$1.d((VideoSubtitleControl$downloadListener$1)object3, (eu.a)object);
            }
            object3 = ((eu.a)object).b();
            n8 = ((SubtitleDownloadTable)object3).isSetImmediately() ? 1 : 0;
            if (n8 != 0) {
                object3 = this.this$0;
                VideoSubtitleControl.z((VideoSubtitleControl)object3, (eu.a)object);
            }
            VideoSubtitleControl$downloadListener$1.c(this.this$1);
            object3 = new Ref$BooleanRef();
            n9 = 1;
            ((Ref$BooleanRef)object3).element = n9;
            object2 = ((Iterable)VideoSubtitleControl.p(this.this$0)).iterator();
            while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                String string3;
                object5 = (eu.a)object2.next();
                Object object6 = ((eu.a)object5).b().getId();
                boolean bl2 = Intrinsics.c(object6, string3 = ((eu.a)object).b().getId());
                if (!bl2) continue;
                bl2 = false;
                ((Ref$BooleanRef)object3).element = false;
                object6 = ((eu.a)object).b();
                ((eu.a)object5).h((SubtitleDownloadTable)object6);
            }
            n8 = ((Ref$BooleanRef)object3).element ? 1 : 0;
            if (n8 != 0) {
                ((eu.a)object).l(n9 != 0);
                object3 = ((eu.a)object).b();
                n9 = 5;
                ((SubtitleDownloadTable)object3).setStatus(n9);
                VideoSubtitleControl.p(this.this$0).add(object);
                object3 = VideoSubtitleControl.m(this.this$0);
                object4 = VideoSubtitleControl.p(this.this$0);
                object3.invoke(object4);
                object3 = a.a;
                object4 = this.this$0.getClass().getSimpleName();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object4);
                ((StringBuilder)object2).append(" --> handleSetImmediately() --> \u641c\u7d22\u5b57\u5e55\u4e0b\u8f7d\u5904\u7406");
                object4 = ((StringBuilder)object2).toString();
                ((a)object3).a((String)object4);
            }
            object3 = b.a.b().getString("k_subtitle_language", string2);
            object4 = ((eu.a)object).b();
            n9 = ((SubtitleDownloadTable)object4).isSetImmediately() ? 1 : 0;
            if (n9 != 0 || object3 == null || (n8 = object3.length()) == 0) {
                object3 = this.this$0;
                VideoSubtitleControl.C((VideoSubtitleControl)object3, (eu.a)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

