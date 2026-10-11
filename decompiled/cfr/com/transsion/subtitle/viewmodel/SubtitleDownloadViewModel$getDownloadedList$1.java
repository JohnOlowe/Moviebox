/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.subtitle.h;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import eu.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubtitleDownloadViewModel$getDownloadedList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subtitleResId;
    int label;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    SubtitleDownloadViewModel$getDownloadedList$1(String string2, SubtitleDownloadViewModel subtitleDownloadViewModel, Continuation continuation) {
        this.$subtitleResId = string2;
        this.this$0 = subtitleDownloadViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subtitleResId;
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.this$0;
        object = new SubtitleDownloadViewModel$getDownloadedList$1(string2, subtitleDownloadViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubtitleDownloadViewModel$getDownloadedList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleDownloadViewModel$getDownloadedList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object iterator) {
        Object object;
        LinkedHashMap<String, Object> linkedHashMap = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
                throw iterator;
            }
            ResultKt.b(iterator);
        } else {
            ResultKt.b(iterator);
            iterator = h.a.b();
            object = this.$subtitleResId;
            this.label = n9;
            iterator = iterator.a((String)object, this);
            if (iterator == linkedHashMap) {
                return linkedHashMap;
            }
        }
        iterator = (List)((Object)iterator);
        linkedHashMap = new LinkedHashMap<String, Object>();
        if (iterator != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = (a)iterator.next();
                String string2 = ((a)object).b().getId();
                linkedHashMap.put(string2, object);
            }
        }
        this.this$0.m().n(linkedHashMap);
        return Unit.a;
    }
}

