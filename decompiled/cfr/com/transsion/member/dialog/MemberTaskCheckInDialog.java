/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.CompoundButton;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$style;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.helper.a;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.c;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.dialog.MemberTaskCheckInDialog$a;
import com.transsion.member.dialog.MemberTaskCheckInDialog$b;
import com.transsion.member.dialog.MemberTaskCheckInDialog$special$$inlined$viewModels$default$1;
import com.transsion.member.dialog.MemberTaskCheckInDialog$special$$inlined$viewModels$default$2;
import com.transsion.member.dialog.MemberTaskCheckInDialog$special$$inlined$viewModels$default$3;
import com.transsion.member.dialog.a0;
import com.transsion.member.dialog.i;
import com.transsion.member.dialog.w;
import com.transsion.member.dialog.x;
import com.transsion.member.dialog.y;
import com.transsion.member.dialog.z;
import com.transsion.member.f;
import com.transsion.member.view.CheckInView;
import com.transsion.member.view.CheckInView$d;
import com.transsion.memberapi.MemberTaskCheckInInfo;
import com.transsion.memberapi.MemberTaskItemCheckInInfo;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import wm.g;

public final class MemberTaskCheckInDialog
extends BaseDialog {
    public static final MemberTaskCheckInDialog$a l;
    public static final int m;
    private g c;
    private final String d;
    private boolean e;
    private boolean f;
    private int g;
    private MemberTaskCheckInInfo h;
    private Function1 i;
    private final Lazy j;
    private Function2 k;

    static {
        MemberTaskCheckInDialog$a memberTaskCheckInDialog$a;
        l = memberTaskCheckInDialog$a = new MemberTaskCheckInDialog$a(null);
        m = 8;
    }

    public MemberTaskCheckInDialog() {
        int n8 = R$layout.dialog_member_check_in_layout;
        super(n8);
        Object object = MemberTaskCheckInDialog$a.a(l);
        this.d = object;
        object = new MemberTaskCheckInDialog$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(f.class);
        MemberTaskCheckInDialog$special$$inlined$viewModels$default$2 memberTaskCheckInDialog$special$$inlined$viewModels$default$2 = new MemberTaskCheckInDialog$special$$inlined$viewModels$default$2((Function0)object);
        MemberTaskCheckInDialog$special$$inlined$viewModels$default$3 memberTaskCheckInDialog$special$$inlined$viewModels$default$3 = new MemberTaskCheckInDialog$special$$inlined$viewModels$default$3((Function0)object, this);
        this.j = object = FragmentViewModelLazyKt.a(this, kClass, memberTaskCheckInDialog$special$$inlined$viewModels$default$2, memberTaskCheckInDialog$special$$inlined$viewModels$default$3);
    }

    private static final void A0(MemberTaskCheckInDialog memberTaskCheckInDialog, View view) {
        memberTaskCheckInDialog.dismissAllowingStateLoss();
    }

    private final void B0(MemberTaskCheckInInfo serializable) {
        serializable = new HashMap();
        serializable.put("event_type", "task_browse");
        serializable.put("taskSubType", "8");
        serializable.put("showClaim", "true");
        a.a.a("member_check_in_dialog", (Map)((Object)serializable));
    }

    private final void C0(MemberTaskItemCheckInInfo object, Map map2) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("event_type", "task_click");
        Object object2 = "8";
        hashMap.put("taskSubType", object2);
        Integer n8 = null;
        if (object != null) {
            int n9 = ((MemberTaskItemCheckInInfo)object).getRewardType();
            object2 = n9;
        } else {
            boolean bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        String string2 = "rewardType";
        hashMap.put(string2, object2);
        if (object != null) {
            int n10 = ((MemberTaskItemCheckInInfo)object).getRewardAmount();
            n8 = n10;
        }
        object = String.valueOf(n8);
        hashMap.put("rewardAmount", object);
        hashMap.putAll(map2);
        a.a.b("member_check_in_dialog", hashMap);
    }

    private final void D0(String string2) {
        com.tn.lib.widget.toast.core.h.a.l(string2);
    }

    private final void initView() {
        int n8;
        Object object;
        Object object2 = this.h;
        this.B0((MemberTaskCheckInInfo)object2);
        object2 = this.c;
        if (object2 != null && (object2 = ((g)object2).f) != null) {
            object = new MemberTaskCheckInDialog$b(this, (CheckInView)object2);
            ((CheckInView)object2).setDataViewBinder((CheckInView$d)object);
            object = new w((CheckInView)object2, this);
            ((CheckInView)object2).setItemClicker((Function2)object);
        }
        if ((object2 = this.c) != null && (object2 = ((g)object2).b) != null) {
            object = new x(this);
            ((CompoundButton)object2).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener)object);
        }
        if ((object2 = this.c) != null && (object2 = ((g)object2).c) != null) {
            object = new y(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.c) != null && (object2 = ((g)object2).e) != null) {
            object = new z(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.getArguments()) != null) {
            object = "key_routetabid";
            n8 = ((BaseBundle)object2).getInt((String)object);
        } else {
            n8 = 0;
            object2 = null;
        }
        this.g = n8;
        object2 = this.getArguments();
        if (object2 != null) {
            object = "key_check_in_info";
            object2 = ((Bundle)object2).getSerializable((String)object);
        } else {
            n8 = 0;
            object2 = null;
        }
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.memberapi.MemberTaskCheckInInfo");
        this.h = object2 = (MemberTaskCheckInInfo)object2;
        object2 = this.v0().f();
        object = this.getViewLifecycleOwner();
        a0 a02 = new a0(this);
        i i8 = new i(a02);
        ((LiveData)object2).j((u)object, i8);
    }

    public static /* synthetic */ Unit n0(CheckInView checkInView, MemberTaskCheckInDialog memberTaskCheckInDialog, int n8, int n9) {
        return MemberTaskCheckInDialog.x0(checkInView, memberTaskCheckInDialog, n8, n9);
    }

    public static /* synthetic */ void o0(MemberTaskCheckInDialog memberTaskCheckInDialog, View view) {
        MemberTaskCheckInDialog.A0(memberTaskCheckInDialog, view);
    }

    public static /* synthetic */ Unit p0(MemberTaskCheckInDialog memberTaskCheckInDialog, MemberTaskSubmitCheckInRes memberTaskSubmitCheckInRes) {
        return MemberTaskCheckInDialog.w0(memberTaskCheckInDialog, memberTaskSubmitCheckInRes);
    }

    public static /* synthetic */ void q0(MemberTaskCheckInDialog memberTaskCheckInDialog, CompoundButton compoundButton, boolean bl) {
        MemberTaskCheckInDialog.y0(memberTaskCheckInDialog, compoundButton, bl);
    }

    public static /* synthetic */ void r0(MemberTaskCheckInDialog memberTaskCheckInDialog, View view) {
        MemberTaskCheckInDialog.z0(memberTaskCheckInDialog, view);
    }

    public static final /* synthetic */ MemberTaskCheckInInfo s0(MemberTaskCheckInDialog memberTaskCheckInDialog) {
        return memberTaskCheckInDialog.h;
    }

    public static final /* synthetic */ boolean t0(MemberTaskCheckInDialog memberTaskCheckInDialog) {
        return memberTaskCheckInDialog.f;
    }

    private final void u0(int n8) {
        boolean bl;
        this.f = bl = true;
        Object object = this.c;
        if (object != null && (object = ((g)object).f) != null) {
            ((CheckInView)object).notifyItemCheckInStateChange(n8);
        }
        this.v0().e();
    }

    private final f v0() {
        return (f)this.j.getValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit w0(MemberTaskCheckInDialog object, MemberTaskSubmitCheckInRes object2) {
        Throwable throwable3;
        block20: {
            boolean bl;
            MemberTaskItemCheckInInfo memberTaskItemCheckInInfo;
            Integer n8;
            Object[] objectArray;
            boolean bl2;
            block18: {
                Object object3;
                block19: {
                    boolean bl3;
                    boolean bl4;
                    bl2 = true;
                    ((MemberTaskCheckInDialog)object).f = false;
                    objectArray = ((MemberTaskCheckInDialog)object).h;
                    n8 = null;
                    if (objectArray != null && (objectArray = objectArray.getCheckInList()) != null) {
                        block15: {
                            objectArray = ((Iterable)objectArray).iterator();
                            while (bl4 = objectArray.hasNext()) {
                                memberTaskItemCheckInInfo = (MemberTaskItemCheckInInfo)objectArray.next();
                                object3 = memberTaskItemCheckInInfo;
                                object3 = memberTaskItemCheckInInfo;
                                bl3 = ((MemberTaskItemCheckInInfo)object3).isToday();
                                if (!bl3) continue;
                                break block15;
                            }
                            bl4 = false;
                            memberTaskItemCheckInInfo = null;
                        }
                        memberTaskItemCheckInInfo = memberTaskItemCheckInInfo;
                    } else {
                        bl4 = false;
                        memberTaskItemCheckInInfo = null;
                    }
                    objectArray = "getString(...)";
                    object3 = "";
                    Object object4 = "date";
                    String string2 = "event_detail";
                    if (object2 == null) {
                        Throwable throwable22;
                        block17: {
                            block16: {
                                object2 = new LinkedHashMap();
                                Object object5 = "task_check_in_item_fail";
                                object2.put(string2, object5);
                                if (memberTaskItemCheckInInfo != null && (object5 = memberTaskItemCheckInInfo.getDate()) != null) {
                                    object3 = object5;
                                }
                                object2.put(object4, object3);
                                object5 = Unit.a;
                                ((MemberTaskCheckInDialog)object).C0(memberTaskItemCheckInInfo, (Map)object2);
                                try {
                                    object2 = Result.Companion;
                                    object2 = ((MemberTaskCheckInDialog)object).c;
                                    if (object2 == null || (object2 = ((g)object2).f) == null) break block16;
                                    ((CheckInView)object2).notifyAllChange();
                                }
                                catch (Throwable throwable22) {
                                    break block17;
                                }
                            }
                            int n9 = R$string.member_reward_receive_fault_tips;
                            object2 = ((Fragment)object).getString(n9);
                            Intrinsics.g(object2, objectArray);
                            ((MemberTaskCheckInDialog)object).D0((String)object2);
                            object = Unit.a;
                            Result.constructor-impl(object);
                            return Unit.a;
                        }
                        object2 = Result.Companion;
                        Object object6 = ResultKt.a(throwable22);
                        Result.constructor-impl(object6);
                        return Unit.a;
                    }
                    object2 = new LinkedHashMap();
                    String string3 = "task_check_in_item_success";
                    object2.put(string2, string3);
                    if (memberTaskItemCheckInInfo != null && (string2 = memberTaskItemCheckInInfo.getDate()) != null) {
                        object3 = string2;
                    }
                    object2.put(object4, object3);
                    object3 = Unit.a;
                    ((MemberTaskCheckInDialog)object).C0(memberTaskItemCheckInInfo, (Map)object2);
                    try {
                        object2 = Result.Companion;
                        object2 = ((MemberTaskCheckInDialog)object).h;
                        if (object2 == null || (object2 = ((MemberTaskCheckInInfo)object2).getCheckInList()) == null) break block18;
                        object2 = (Iterable)object2;
                        object2 = object2.iterator();
                        while (bl3 = object2.hasNext()) {
                            object4 = object3 = object2.next();
                            object4 = (MemberTaskItemCheckInInfo)object3;
                            boolean bl5 = ((MemberTaskItemCheckInInfo)object4).isToday();
                            if (!bl5) continue;
                            break block19;
                        }
                    }
                    catch (Throwable throwable3) {
                        break block20;
                    }
                    bl3 = false;
                    object3 = null;
                }
                object3 = (MemberTaskItemCheckInInfo)object3;
                if (object3 != null) {
                    ((MemberTaskItemCheckInInfo)object3).setHasCheckIn(bl2);
                }
            }
            object2 = StringCompanionObject.a;
            bl = memberTaskItemCheckInInfo != null && (bl = memberTaskItemCheckInInfo.getRewardType()) == bl2 ? R$string.member_claimed_succeed_days : R$string.member_reward_points_receive_tips;
            object2 = ((Fragment)object).getString(bl ? 1 : 0);
            Intrinsics.g(object2, objectArray);
            if (memberTaskItemCheckInInfo != null) {
                int n10 = memberTaskItemCheckInInfo.getRewardAmount();
                n8 = n10;
            }
            objectArray = new Object[bl2];
            objectArray[0] = n8;
            Object object7 = Arrays.copyOf(objectArray, bl2 ? 1 : 0);
            object2 = String.format(object2, object7);
            object7 = "format(...)";
            Intrinsics.g(object2, (String)object7);
            super.D0((String)object2);
            object2 = ((MemberTaskCheckInDialog)object).i;
            if (object2 != null) {
                object7 = Boolean.TRUE;
                object2.invoke(object7);
            }
            ((MemberTaskCheckInDialog)object).f = false;
            object2 = ((MemberTaskCheckInDialog)object).c;
            if (object2 != null && (object2 = ((g)object2).f) != null) {
                ((CheckInView)object2).notifyAllChange();
            }
            ((DialogFragment)object).dismissAllowingStateLoss();
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object8 = ResultKt.a(throwable3);
        Result.constructor-impl(object8);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit x0(CheckInView object, MemberTaskCheckInDialog object2, int n8, int n9) {
        Throwable throwable2;
        block8: {
            Object object3;
            block6: {
                block7: {
                    int n10 = 2;
                    if (n9 != n10 && n9 != (n10 = 5)) {
                        return Unit.a;
                    }
                    object3 = com.transsion.baseui.util.c.a;
                    int n11 = ((View)object).getId();
                    long l8 = 2000L;
                    if ((n11 = (int)(((c)object3).a(n11, l8) ? 1 : 0)) != 0) {
                        return Unit.a;
                    }
                    object = ((MemberTaskCheckInDialog)object2).h;
                    n9 = 0;
                    object3 = null;
                    if (object != null && (object = ((MemberTaskCheckInInfo)object).getCheckInList()) != null) {
                        object = (MemberTaskItemCheckInInfo)object.get(n8);
                    } else {
                        n11 = 0;
                        object = null;
                    }
                    LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
                    linkedHashMap.put("event_detail", "task_check_in_item");
                    String string2 = String.valueOf(n8);
                    linkedHashMap.put("index", string2);
                    ((MemberTaskCheckInDialog)object2).C0((MemberTaskItemCheckInInfo)object, linkedHashMap);
                    try {
                        object = Result.Companion;
                        object = ((MemberTaskCheckInDialog)object2).h;
                        if (object == null || (object = ((MemberTaskCheckInInfo)object).getCheckInList()) == null) break block6;
                        object = object.get(n8);
                        if ((object = (MemberTaskItemCheckInInfo)object) == null) break block6;
                        n9 = ((MemberTaskItemCheckInInfo)object).getHasCheckIn() ? 1 : 0;
                        if (n9 != 0 || (n9 = (int)(((MemberTaskItemCheckInInfo)object).isToday() ? 1 : 0)) == 0) break block7;
                        super.u0(n8);
                    }
                    catch (Throwable throwable2) {
                        break block8;
                    }
                }
                object3 = object;
            }
            Result.constructor-impl(object3);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
        return Unit.a;
    }

    private static final void y0(MemberTaskCheckInDialog memberTaskCheckInDialog, CompoundButton compoundButton, boolean bl) {
        memberTaskCheckInDialog.e = bl;
    }

    private static final void z0(MemberTaskCheckInDialog memberTaskCheckInDialog, View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 2000L;
        if ((n8 = (int)(((c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = memberTaskCheckInDialog.getContext();
        if (object != null) {
            object2 = zj.b.a;
            int n9 = memberTaskCheckInDialog.g;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "oneroom://com.community.oneroom?type=/main/tab&tabIndex=";
            stringBuilder.append(string2);
            stringBuilder.append(n9);
            String string3 = stringBuilder.toString();
            stringBuilder = null;
            ((zj.b)object2).c((Context)object, string3, null);
            memberTaskCheckInDialog.dismissAllowingStateLoss();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
    }

    public void onDismiss(DialogInterface object) {
        Object object2 = "dialog";
        Intrinsics.h(object, (String)object2);
        super.onDismiss((DialogInterface)object);
        boolean bl = this.e;
        if (bl) {
            object = b.a.b();
            object2 = "key_member_task_check_in_show_time";
            String string2 = this.d;
            ((MMKV)object).putString((String)object2, string2);
        }
        if ((object = this.k) != null) {
            object2 = Boolean.FALSE;
            object.invoke(object2, object2);
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int bl = -1;
            int n8 = -2;
            ((Window)object2).setLayout(bl, n8);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int n9 = 17;
            ((Window)object2).setGravity(n9);
        }
        if ((object2 = this.getDialog()) != null) {
            boolean bl = true;
            ((Dialog)object2).setCancelable(bl);
        }
        if ((object2 = this.getDialog()) != null) {
            boolean bl = false;
            object3 = null;
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        this.c = object = wm.g.a((View)object);
        this.initView();
        object = this.k;
        if (object != null) {
            object2 = Boolean.FALSE;
            object3 = Boolean.TRUE;
            object.invoke(object2, object3);
        }
    }
}

