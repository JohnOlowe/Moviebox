package com.transsion.home.category.fragment;

import androidx.lifecycle.c0;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: source */
public abstract class a {

    /* renamed from: com.transsion.home.category.fragment.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    static final class C0679a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f53996a;

        C0679a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f53996a = function1;
        }

        public final Function a() {
            return this.f53996a;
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
            this.f53996a.invoke(obj);
        }
    }

    public static final String a(Subject subject, String str) {
        String str2;
        JSONObject jSONObject;
        String ops;
        String str3 = null;
        if (subject != null) {
            try {
                str2 = subject.getOps();
            } catch (Exception e11) {
                e11.printStackTrace();
                if (subject != null) {
                    str3 = subject.getOps();
                }
                return str3;
            }
        } else {
            str2 = null;
        }
        if (str2 != null) {
            if (str2.length() != 0) {
                if (subject == null || (ops = subject.getOps()) == null) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(ops);
                }
                jSONObject.put("rec_type", str);
                return jSONObject.toString();
            }
        }
        jSONObject = new JSONObject();
        jSONObject.put("rec_type", str);
        return jSONObject.toString();
    }
}
