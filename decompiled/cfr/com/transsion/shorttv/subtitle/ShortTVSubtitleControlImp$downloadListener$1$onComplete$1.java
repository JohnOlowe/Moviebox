/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import androidx.lifecycle.b0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.tencent.mmkv.MMKV;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import ts.b;
import us.a;

final class ShortTVSubtitleControlImp$downloadListener$1$onComplete$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SubtitleDownloadTable $stDownloadTable;
    int label;
    final /* synthetic */ ShortTVSubtitleControlImp this$0;

    ShortTVSubtitleControlImp$downloadListener$1$onComplete$1(ShortTVSubtitleControlImp shortTVSubtitleControlImp, SubtitleDownloadTable subtitleDownloadTable, Continuation continuation) {
        this.this$0 = shortTVSubtitleControlImp;
        this.$stDownloadTable = subtitleDownloadTable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.this$0;
        SubtitleDownloadTable subtitleDownloadTable = this.$stDownloadTable;
        object = new ShortTVSubtitleControlImp$downloadListener$1$onComplete$1(shortTVSubtitleControlImp, subtitleDownloadTable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVSubtitleControlImp$downloadListener$1$onComplete$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVSubtitleControlImp$downloadListener$1$onComplete$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            boolean bl;
            boolean bl2;
            CharSequence charSequence;
            Object object2;
            Object object3;
            boolean bl3;
            Object object4;
            Object object5;
            Object object6;
            String string2;
            boolean bl4;
            String string3;
            block16: {
                boolean bl5;
                block15: {
                    ResultKt.b(object);
                    object = ShortTVSubtitleControlImp.q(this.this$0).f();
                    string3 = this.$stDownloadTable.getResourceId();
                    bl4 = Intrinsics.c(object, string3);
                    n8 = 2;
                    string2 = null;
                    if (!bl4) {
                        object = lg.a.a;
                        String string4 = ShortTVSubtitleControlImp.r(this.this$0);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string4);
                        stringBuilder.append(" --> onComplete() --> \u5b57\u5e55\u4e0b\u8f7d\u6210\u529f\uff0c\u4e0d\u662f\u5f53\u524d\u89c6\u9891\uff0c\u4e0d\u505a\u5904\u7406");
                        string4 = stringBuilder.toString();
                        a$a.g(object, string4, false, n8, null);
                        return Unit.a;
                    }
                    object = (List)ShortTVSubtitleControlImp.v(this.this$0).d().f();
                    if (object == null) {
                        object = new ArrayList();
                    }
                    object6 = object;
                    object6 = (Iterable)object;
                    object5 = this.$stDownloadTable;
                    object4 = object6.iterator();
                    while (bl3 = object4.hasNext()) {
                        String string5;
                        object2 = object3 = object4.next();
                        object2 = (b)object3;
                        charSequence = ((b)object2).a().getId();
                        int n9 = Intrinsics.c(charSequence, string5 = ((SubtitleDownloadTable)object5).getId());
                        if (n9 == 0 || (bl2 = ((SubtitleDownloadTable)(object2 = ((b)object2).a())).getResourceStreamType()) != (n9 = ((SubtitleDownloadTable)object5).getResourceStreamType())) continue;
                        break block15;
                    }
                    bl3 = false;
                    object3 = null;
                }
                object5 = this.$stDownloadTable;
                object4 = this.this$0;
                object3 = (b)object3;
                if (object3 != null) {
                    ((b)object3).e((SubtitleDownloadTable)object5);
                } else {
                    object3 = new Object((SubtitleDownloadTable)object5);
                    object.add(object3);
                    object2 = ShortTVSubtitleControlImp.v((ShortTVSubtitleControlImp)object4).d();
                    ((b0)object2).q(object);
                    object = ShortTVSubtitleControlImp.u((ShortTVSubtitleControlImp)object4).K;
                    object5 = ((SubtitleDownloadTable)object5).getPath();
                    object4 = a.b(object3);
                    ((SimpleSubtitleView)object).setSubtitlePath((String)object5, (String)object4);
                }
                object = this.$stDownloadTable;
                object5 = object6.iterator();
                while (bl5 = object5.hasNext()) {
                    object4 = object5.next();
                    object3 = object4;
                    object3 = ((b)object4).a().getId();
                    bl3 = Intrinsics.c(object3, object2 = ((SubtitleDownloadTable)object).getId());
                    if (!bl3) continue;
                    break block16;
                }
                bl5 = false;
                object4 = null;
            }
            object4 = (b)object4;
            if (object4 == null) {
                object = this.$stDownloadTable;
                object4 = new b((SubtitleDownloadTable)object);
            }
            if (bl4 = Intrinsics.c(object = ShortTVSubtitleControlImp.v(this.this$0).f().f(), object3 = Boxing.a(bl = true))) {
                ((b)object4).f(false);
            } else {
                object = this.$stDownloadTable;
                bl4 = ((SubtitleDownloadTable)object).isAutoDownload();
                if (bl4) {
                    int n10;
                    block17: {
                        object = d.a.b();
                        object3 = "k_subtitle_select_lan";
                        object = ((MMKV)object).getString((String)object3, null);
                        object6 = object6.iterator();
                        while (bl3 = object6.hasNext()) {
                            object2 = object3 = object6.next();
                            object2 = ((b)object3).a().getLan();
                            bl2 = Intrinsics.c(object2, object);
                            if (!bl2) continue;
                            break block17;
                        }
                        bl3 = false;
                        object3 = null;
                    }
                    object3 = (b)object3;
                    if (object3 == null || object == null || (n10 = object.length()) == 0 || (bl4 = Intrinsics.c(object, object6 = this.$stDownloadTable.getLan()))) {
                        ((b)object4).f(bl);
                    }
                } else {
                    ((b)object4).f(bl);
                }
            }
            object = lg.a.a;
            object6 = ShortTVSubtitleControlImp.r(this.this$0);
            object5 = this.$stDownloadTable.getName();
            object3 = this.$stDownloadTable.getLanName();
            bl2 = ((b)object4).d();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object6);
            ((StringBuilder)charSequence).append(" --> onComplete() --> \u5b57\u5e55\u4e0b\u8f7d\u6210\u529f\uff1a");
            ((StringBuilder)charSequence).append((String)object5);
            ((StringBuilder)charSequence).append(",");
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append(", isSelect:");
            ((StringBuilder)charSequence).append(bl2);
            object6 = ((StringBuilder)charSequence).toString();
            a$a.q((a$a)object, (String)object6, false, n8, null);
            object = ShortTVSubtitleControlImp.u((ShortTVSubtitleControlImp)this.this$0).K;
            string3 = this.$stDownloadTable.getPath();
            string2 = a.b((b)object4);
            ((SimpleSubtitleView)object).setSubtitlePath(string3, string2);
            bl4 = ((b)object4).d();
            if (bl4) {
                object = this.this$0;
                ((ShortTVSubtitleControlImp)object).h((b)object4);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

