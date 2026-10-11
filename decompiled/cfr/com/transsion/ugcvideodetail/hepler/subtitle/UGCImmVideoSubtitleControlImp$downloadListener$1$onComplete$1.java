/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.tencent.mmkv.MMKV;
import com.transsion.subtitle.helper.e;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.d;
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

final class UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SubtitleDownloadTable $stDownloadTable;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, SubtitleDownloadTable subtitleDownloadTable, Continuation continuation) {
        this.this$0 = uGCImmVideoSubtitleControlImp;
        this.$stDownloadTable = subtitleDownloadTable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.this$0;
        SubtitleDownloadTable subtitleDownloadTable = this.$stDownloadTable;
        object = new UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1(uGCImmVideoSubtitleControlImp, subtitleDownloadTable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block15: {
            Object object2;
            boolean bl;
            int n8;
            Object object3;
            Object object4;
            String string2;
            int n9;
            Object object5;
            Object object6;
            boolean bl2;
            Object object7;
            int n10;
            block14: {
                boolean bl3;
                block16: {
                    block13: {
                        String string3;
                        IntrinsicsKt.f();
                        n10 = this.label;
                        if (n10 != 0) break block15;
                        ResultKt.b(object);
                        object = this.this$0.u();
                        object7 = this.$stDownloadTable.getResourceId();
                        bl2 = Intrinsics.c(object, object7);
                        if (!bl2) {
                            object7 = lg.a.a;
                            String string4 = UGCImmVideoSubtitleControlImp.q(this.this$0);
                            a$a.f(object7, string4, " onComplete() --> \u5b57\u5e55\u4e0b\u8f7d\u6210\u529f\uff0c\u4e0d\u662f\u5f53\u524d\u89c6\u9891\uff0c\u4e0d\u505a\u5904\u7406", false, 4, null);
                            return Unit.a;
                        }
                        object = UGCImmVideoSubtitleControlImp.s(this.this$0);
                        if (object == null || (object = ((a)object).d()) == null || (object = (List)((LiveData)object).f()) == null) {
                            object = new ArrayList();
                        }
                        object7 = object;
                        object7 = (Iterable)object;
                        object6 = this.$stDownloadTable;
                        object5 = object7.iterator();
                        do {
                            bl = object5.hasNext();
                            object2 = null;
                            if (!bl) break block13;
                            object3 = object5.next();
                            object4 = object3;
                        } while ((n9 = Intrinsics.c(string2 = ((eu.a)(object4 = (eu.a)object3)).b().getId(), string3 = ((SubtitleDownloadTable)object6).getId())) == 0 || (n8 = ((SubtitleDownloadTable)(object4 = ((eu.a)object4).b())).getResourceStreamType()) != (n9 = ((SubtitleDownloadTable)object6).getResourceStreamType()));
                        break block16;
                    }
                    bl = false;
                    object3 = null;
                }
                object6 = this.$stDownloadTable;
                object5 = this.this$0;
                object3 = (eu.a)object3;
                if (object3 != null) {
                    ((eu.a)object3).h((SubtitleDownloadTable)object6);
                } else {
                    object3 = new Object((SubtitleDownloadTable)object6);
                    object.add(object3);
                    object4 = UGCImmVideoSubtitleControlImp.s((UGCImmVideoSubtitleControlImp)object5);
                    if (object4 != null && (object4 = ((a)object4).d()) != null) {
                        ((b0)object4).q(object);
                    }
                    object = UGCImmVideoSubtitleControlImp.p((UGCImmVideoSubtitleControlImp)object5);
                    object6 = ((SubtitleDownloadTable)object6).getPath();
                    object5 = e.b(object3);
                    ((SimpleSubtitleView)object).setSubtitlePath((String)object6, (String)object5);
                }
                object = this.$stDownloadTable;
                object6 = object7.iterator();
                while (bl3 = object6.hasNext()) {
                    object5 = object6.next();
                    object3 = object5;
                    object3 = ((eu.a)object5).b().getId();
                    bl = Intrinsics.c(object3, object4 = ((SubtitleDownloadTable)object).getId());
                    if (!bl) continue;
                    break block14;
                }
                bl3 = false;
                object5 = null;
            }
            object5 = (eu.a)object5;
            if (object5 == null) {
                object = this.$stDownloadTable;
                object5 = new eu.a((SubtitleDownloadTable)object);
            }
            object = this.$stDownloadTable;
            bl2 = ((SubtitleDownloadTable)object).isAutoDownload();
            boolean bl4 = true;
            if (bl2) {
                object = d.a.b();
                object3 = "k_subtitle_select_lan";
                object = ((MMKV)object).getString((String)object3, null);
                object7 = object7.iterator();
                while (bl = object7.hasNext()) {
                    object3 = object7.next();
                    object4 = object3;
                    object4 = ((eu.a)object3).b().getLan();
                    n8 = Intrinsics.c(object4, object) ? 1 : 0;
                    if (n8 == 0) continue;
                    object2 = object3;
                    break;
                }
                if ((object2 = (eu.a)object2) == null || object == null || (n10 = object.length()) == 0 || (bl2 = Intrinsics.c(object, object7 = this.$stDownloadTable.getLan()))) {
                    ((eu.a)object5).l(bl4);
                }
            } else {
                ((eu.a)object5).l(bl4);
            }
            object3 = lg.a.a;
            object2 = UGCImmVideoSubtitleControlImp.q(this.this$0);
            object = this.$stDownloadTable.getName();
            object7 = this.$stDownloadTable.getLanName();
            bl4 = ((eu.a)object5).f();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append(" onComplete() --> \u5b57\u5e55\u4e0b\u8f7d\u6210\u529f\uff1a");
            ((StringBuilder)object4).append((String)object);
            ((StringBuilder)object4).append(",");
            ((StringBuilder)object4).append((String)object7);
            ((StringBuilder)object4).append(", isSelect:");
            ((StringBuilder)object4).append(bl4);
            object = ((StringBuilder)object4).toString();
            object4 = new String[]{object};
            int n11 = 4;
            n9 = 0;
            string2 = null;
            a$a.r(object3, (String)object2, (String[])object4, false, n11, null);
            object = UGCImmVideoSubtitleControlImp.p(this.this$0);
            object7 = this.$stDownloadTable.getPath();
            object6 = e.b((eu.a)object5);
            ((SimpleSubtitleView)object).setSubtitlePath((String)object7, (String)object6);
            bl2 = ((eu.a)object5).f();
            if (bl2) {
                object = this.this$0;
                ((UGCImmVideoSubtitleControlImp)object).f((eu.a)object5);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

