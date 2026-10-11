package com.transsion.home.fragment.hashtag;

import androidx.lifecycle.c0;
import hl.b;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class m {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static b f54224a;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54225a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54225a = function1;
        }

        public final Function a() {
            return this.f54225a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f54225a.invoke(obj);
        }
    }
}
