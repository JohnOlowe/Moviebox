package com.transsion.memberapi;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.therouter.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import zm.b;
import zm.f;
import zm.j;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\tJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u001b\u001a\u00020\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010#\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u000f\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u0016H&¢\u0006\u0004\b#\u0010$J2\u0010*\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%2\u0018\b\u0002\u0010)\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020\u0010\u0018\u00010'H¦@¢\u0006\u0004\b*\u0010+J\u0001\u00106\u001a\u0004\u0018\u0001052\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00072\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u001c\b\u0002\u00104\u001a\u0016\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u0001022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0016H&¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00102\u0006\u0010&\u001a\u00020;H&¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0010H&¢\u0006\u0004\b>\u0010?Jm\u0010E\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\u00162\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/2\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/2\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/2\u0016\b\u0002\u0010D\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u0010\u0018\u00010'H&¢\u0006\u0004\bE\u0010FJG\u0010H\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,2\u0016\b\u0002\u0010A\u001a\u0010\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u0010\u0018\u00010'2\u0016\b\u0002\u0010D\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u0010\u0018\u00010'H&¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0010H&¢\u0006\u0004\bJ\u0010?JW\u0010K\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u0010\u0018\u00010'2\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/2\u0016\b\u0002\u0010D\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u0010\u0018\u00010'H&¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\bM\u0010NJe\u0010Q\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010O2\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010/2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0016H&¢\u0006\u0004\bS\u0010T¨\u0006U"}, d2 = {"Lcom/transsion/memberapi/IPremiumApi;", "", "", "c", "()Z", "u", "k", "", "t", "()I", "f", "w", "x", "i", "Lzm/j;", "callback", "", "g", "(Lzm/j;)V", "Lcom/transsion/memberapi/MemberDetail;", "b", "()Lcom/transsion/memberapi/MemberDetail;", "", "pageName", "traceId", "sceneId", "subjectId", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "Lcom/transsion/memberapi/MemberSource;", "source", "Lzm/b;", "scrollToTask", "a", "(Landroid/app/Activity;Lcom/transsion/memberapi/MemberSource;Lzm/b;ZLjava/lang/String;)V", "Lcom/transsion/memberapi/PremiumV2CheckAccessRequestBean;", "requestBean", "Lkotlin/Function1;", "Lcom/transsion/memberapi/PremiumV2CheckAccessDto;", "completion", "q", "(Lcom/transsion/memberapi/PremiumV2CheckAccessRequestBean;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "screenState", "Lkotlin/Function0;", "onClose", "onPurchaseSucceed", "Lkotlin/Function2;", "Landroidx/fragment/app/DialogFragment;", "showDialog", "Landroid/view/View;", "r", "(Landroid/content/Context;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/transsion/memberapi/MemberSource;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;", "oldUid", "p", "(Ljava/lang/String;)V", "Lcom/transsion/memberapi/PremiumConsumeRequestBean;", "s", "(Lcom/transsion/memberapi/PremiumConsumeRequestBean;)V", "v", "()V", "onRenew", "onShow", "onDismiss", "", "onLoadFailed", "d", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lcom/transsion/memberapi/SkuPromotionItem;", "e", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "n", "l", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "o", "()Ljava/lang/Integer;", "Lzm/f;", "onPurchaseListener", "h", "(Landroid/content/Context;Lzm/f;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "m", "()Ljava/lang/String;", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Singleton
/* compiled from: source */
public interface IPremiumApi {

    /* compiled from: source */
    public static final class a {
        public static /* synthetic */ View a(IPremiumApi iPremiumApi, Context context, int i11, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, String str, String str2, String str3, String str4, int i12, Object obj) {
            Function0 function03;
            Function0 function04;
            MemberSource memberSource2;
            Function2 function22;
            String str5;
            String str6;
            String str7;
            String str8;
            int i13 = i12;
            if (obj == null) {
                if ((i13 & 4) != 0) {
                    function03 = null;
                } else {
                    function03 = function0;
                }
                if ((i13 & 8) != 0) {
                    function04 = null;
                } else {
                    function04 = function02;
                }
                if ((i13 & 16) != 0) {
                    memberSource2 = null;
                } else {
                    memberSource2 = memberSource;
                }
                if ((i13 & 32) != 0) {
                    function22 = null;
                } else {
                    function22 = function2;
                }
                if ((i13 & 64) != 0) {
                    str5 = null;
                } else {
                    str5 = str;
                }
                if ((i13 & 128) != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if ((i13 & 256) != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if ((i13 & 512) != 0) {
                    str8 = null;
                } else {
                    str8 = str4;
                }
                return iPremiumApi.r(context, i11, function03, function04, memberSource2, function22, str5, str6, str7, str8);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMemberLayoutView");
        }

        public static /* synthetic */ void b(IPremiumApi iPremiumApi, Context context, f fVar, Function0 function0, String str, String str2, String str3, String str4, int i11, Object obj) {
            f fVar2;
            String str5;
            String str6;
            String str7;
            if (obj == null) {
                Function0 function02 = null;
                if ((i11 & 2) != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if ((i11 & 4) == 0) {
                    function02 = function0;
                }
                String str8 = "";
                if ((i11 & 8) != 0) {
                    str5 = str8;
                } else {
                    str5 = str;
                }
                if ((i11 & 16) != 0) {
                    str6 = str8;
                } else {
                    str6 = str2;
                }
                if ((i11 & 32) != 0) {
                    str7 = str8;
                } else {
                    str7 = str3;
                }
                if ((i11 & 64) == 0) {
                    str8 = str4;
                }
                iPremiumApi.h(context, fVar2, function02, str5, str6, str7, str8);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMemberProDialog");
        }

        public static /* synthetic */ void c(IPremiumApi iPremiumApi, Context context, String str, Function0 function0, Function0 function02, Function0 function03, Function1 function1, int i11, Object obj) {
            Function0 function04;
            Function0 function05;
            Function0 function06;
            Function1 function12;
            if (obj == null) {
                if ((i11 & 4) != 0) {
                    function04 = null;
                } else {
                    function04 = function0;
                }
                if ((i11 & 8) != 0) {
                    function05 = null;
                } else {
                    function05 = function02;
                }
                if ((i11 & 16) != 0) {
                    function06 = null;
                } else {
                    function06 = function03;
                }
                if ((i11 & 32) != 0) {
                    function12 = null;
                } else {
                    function12 = function1;
                }
                iPremiumApi.d(context, str, function04, function05, function06, function12);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMemberPromotionDialog");
        }

        public static /* synthetic */ void d(IPremiumApi iPremiumApi, Activity activity, MemberSource memberSource, b bVar, boolean z10, String str, int i11, Object obj) {
            if (obj == null) {
                if ((i11 & 8) != 0) {
                    z10 = false;
                }
                boolean z11 = z10;
                if ((i11 & 16) != 0) {
                    str = "";
                }
                iPremiumApi.a(activity, memberSource, bVar, z11, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startMemberPage");
        }
    }

    void a(Activity activity, MemberSource memberSource, b bVar, boolean z10, String str);

    MemberDetail b();

    boolean c();

    void d(Context context, String str, Function0 function0, Function0 function02, Function0 function03, Function1 function1);

    void e(Context context, Function1 function1, Function1 function12);

    int f();

    void g(j jVar);

    void h(Context context, f fVar, Function0 function0, String str, String str2, String str3, String str4);

    int i();

    void j(String str, String str2, String str3, String str4);

    boolean k();

    void l(Context context, Function1 function1, Function0 function0, Function1 function12);

    String m();

    void n();

    Integer o();

    void p(String str);

    Object q(PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean, Function1 function1, Continuation continuation);

    View r(Context context, int i11, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, String str, String str2, String str3, String str4);

    void s(PremiumConsumeRequestBean premiumConsumeRequestBean);

    int t();

    boolean u();

    void v();

    int w();

    int x();
}
