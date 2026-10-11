/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import com.avery.subtitle.widget.SimpleSubtitleView;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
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
import ts.b;
import us.a;

final class ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SubtitleDownloadTable $bean;
    int label;
    final /* synthetic */ ShortTVSubtitleControlImp this$0;

    ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1(ShortTVSubtitleControlImp shortTVSubtitleControlImp, SubtitleDownloadTable subtitleDownloadTable, Continuation continuation) {
        this.this$0 = shortTVSubtitleControlImp;
        this.$bean = subtitleDownloadTable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.this$0;
        SubtitleDownloadTable subtitleDownloadTable = this.$bean;
        object = new ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1(shortTVSubtitleControlImp, subtitleDownloadTable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVSubtitleControlImp$downloadListener$1$onSaveDownload$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            int n9;
            int n10;
            Object object2;
            String string2;
            Object object3;
            Object object4;
            Object object5;
            block4: {
                boolean bl;
                ResultKt.b(object);
                object = (List)ShortTVSubtitleControlImp.v(this.this$0).d().f();
                if (object == null) {
                    object = new ArrayList();
                }
                object5 = object;
                object5 = (Iterable)object;
                object4 = this.$bean;
                object5 = object5.iterator();
                while (bl = object5.hasNext()) {
                    object3 = object5.next();
                    Object object6 = object3;
                    object6 = (b)object3;
                    string2 = ((b)object6).a().getId();
                    n10 = Intrinsics.c(string2, object2 = ((SubtitleDownloadTable)object4).getId());
                    if (n10 == 0 || (n9 = ((SubtitleDownloadTable)(object6 = ((b)object6).a())).getResourceStreamType()) != (n10 = ((SubtitleDownloadTable)object4).getResourceStreamType())) continue;
                    break block4;
                }
                bl = false;
                object3 = null;
            }
            object5 = this.$bean;
            object4 = this.this$0;
            object3 = (b)object3;
            n9 = 2;
            n10 = 0;
            string2 = null;
            if (object3 == null) {
                object3 = new Object((SubtitleDownloadTable)object5);
                object.add(object3);
                ShortTVSubtitleControlImp.v((ShortTVSubtitleControlImp)object4).d().q(object);
                object2 = ShortTVSubtitleControlImp.u((ShortTVSubtitleControlImp)object4).K;
                CharSequence charSequence = ((SubtitleDownloadTable)object5).getPath();
                object3 = a.b(object3);
                ((SimpleSubtitleView)object2).setSubtitlePath((String)charSequence, (String)object3);
                object3 = lg.a.a;
                object4 = ShortTVSubtitleControlImp.r((ShortTVSubtitleControlImp)object4);
                int n11 = object.size();
                object2 = ((SubtitleDownloadTable)object5).getName();
                object5 = ((SubtitleDownloadTable)object5).getLanName();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object4);
                object4 = " --> onSaveDownload() --> ";
                ((StringBuilder)charSequence).append((String)object4);
                ((StringBuilder)charSequence).append(n11);
                ((StringBuilder)charSequence).append(",  \u8bbe\u7f6e\u5b57\u5e55\uff1a");
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(",");
                ((StringBuilder)charSequence).append((String)object5);
                object = ((StringBuilder)charSequence).toString();
                a$a.g(object3, (String)object, false, n9, null);
            }
            object = lg.a.a;
            object5 = ShortTVSubtitleControlImp.r(this.this$0);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append(" --> onSaveDownload() --> \u6dfb\u52a0\u5230\u6570\u636e\u5e93");
            object5 = ((StringBuilder)object4).toString();
            a$a.g((a$a)object, (String)object5, false, n9, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

