package com.transsion.usercenter.setting.viewmodel;

import com.transsion.baselib.locale.d;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import vw.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.setting.viewmodel.LocaleLanguageViewModel$getList$1", f = "LocaleLanguageViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class LocaleLanguageViewModel$getList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LocaleLanguageViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocaleLanguageViewModel$getList$1(LocaleLanguageViewModel localeLanguageViewModel, Continuation<? super LocaleLanguageViewModel$getList$1> continuation) {
        super(2, continuation);
        this.this$0 = localeLanguageViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocaleLanguageViewModel$getList$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        boolean z10;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            d.b bVar = d.f1643f;
            Locale j11 = bVar.e().j();
            if (j11 != null) {
                LocaleLanguageViewModel localeLanguageViewModel = this.this$0;
                boolean q11 = bVar.e().q(j11);
                String language = j11.getLanguage();
                String[] g11 = bVar.g();
                String[] f11 = bVar.f();
                ArrayList arrayList = new ArrayList();
                int length = g11.length;
                for (int i11 = 0; i11 < length; i11++) {
                    a aVar = new a();
                    aVar.c(g11[i11]);
                    aVar.e(f11[i11]);
                    if (!q11) {
                        z10 = Intrinsics.c(language, f11[i11]);
                    } else if (i11 == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    aVar.d(z10);
                    arrayList.add(aVar);
                }
                localeLanguageViewModel.e().n(arrayList);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocaleLanguageViewModel$getList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
