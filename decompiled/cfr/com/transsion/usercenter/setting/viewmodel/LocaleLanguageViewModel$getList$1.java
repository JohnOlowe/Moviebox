/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.baselib.locale.d;
import com.transsion.baselib.locale.d$b;
import com.transsion.usercenter.setting.viewmodel.LocaleLanguageViewModel;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import vw.a;

final class LocaleLanguageViewModel$getList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LocaleLanguageViewModel this$0;

    LocaleLanguageViewModel$getList$1(LocaleLanguageViewModel localeLanguageViewModel, Continuation continuation) {
        this.this$0 = localeLanguageViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocaleLanguageViewModel localeLanguageViewModel = this.this$0;
        object = new LocaleLanguageViewModel$getList$1(localeLanguageViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocaleLanguageViewModel$getList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocaleLanguageViewModel$getList$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = d.f;
            Object object2 = ((d$b)object).e().j();
            if (object2 != null) {
                LocaleLanguageViewModel localeLanguageViewModel = this.this$0;
                d d9 = ((d$b)object).e();
                boolean bl = d9.q((Locale)object2);
                object2 = ((Locale)object2).getLanguage();
                String[] stringArray = ((d$b)object).g();
                object = ((d$b)object).f();
                ArrayList<a> arrayList = new ArrayList<a>();
                int n9 = stringArray.length;
                for (int i8 = 0; i8 < n9; ++i8) {
                    boolean bl2;
                    a a9 = new a();
                    Object object3 = stringArray[i8];
                    a9.c((String)object3);
                    object3 = object[i8];
                    a9.e((String)object3);
                    if (bl) {
                        if (i8 == 0) {
                            bl2 = true;
                        } else {
                            bl2 = false;
                            object3 = null;
                        }
                    } else {
                        object3 = object[i8];
                        bl2 = Intrinsics.c(object2, object3);
                    }
                    a9.d(bl2);
                    arrayList.add(a9);
                }
                object = localeLanguageViewModel.e();
                ((b0)object).n(arrayList);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

