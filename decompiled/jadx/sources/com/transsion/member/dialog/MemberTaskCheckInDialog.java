package com.transsion.member.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$mipmap;
import com.transsion.member.R$string;
import com.transsion.member.f;
import com.transsion.member.view.CheckInView;
import com.transsion.member.view.GradientTextView;
import com.transsion.memberapi.MemberTaskCheckInInfo;
import com.transsion.memberapi.MemberTaskItemCheckInInfo;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import wm.g;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 I2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0015\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R3\u0010<\u001a\u001f\u0012\u0013\u0012\u00110*¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001b\u0010B\u001a\u00020=8BX\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010ARH\u0010H\u001a4\u0012\u0013\u0012\u00110*¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(D\u0012\u0013\u0012\u00110*¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(E\u0012\u0004\u0012\u00020\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/transsion/member/dialog/MemberTaskCheckInDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "initView", "", "index", "u0", "(I)V", "", "msg", "D0", "(Ljava/lang/String;)V", "Lcom/transsion/memberapi/MemberTaskCheckInInfo;", "item", "B0", "(Lcom/transsion/memberapi/MemberTaskCheckInInfo;)V", "Lcom/transsion/memberapi/MemberTaskItemCheckInInfo;", "", "extMap", "C0", "(Lcom/transsion/memberapi/MemberTaskItemCheckInInfo;Ljava/util/Map;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lwm/g;", "c", "Lwm/g;", "bind", "d", "Ljava/lang/String;", "dialogIgnoreTime", "", "e", "Z", "dialogIgnoreSwitcher", "f", "checkInSubmitting", "g", "I", "routeTabId", "h", "Lcom/transsion/memberapi/MemberTaskCheckInInfo;", "checkInInfo", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "checkInDone", "i", "Lkotlin/jvm/functions/Function1;", "onCheckInDoneListener", "Lcom/transsion/member/f;", "j", "Lkotlin/Lazy;", "v0", "()Lcom/transsion/member/f;", "checkInViewModel", "Lkotlin/Function2;", "isBlock", "isShow", "k", "Lkotlin/jvm/functions/Function2;", "mCallback", "l", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberTaskCheckInDialog extends BaseDialog {

    /* renamed from: l  reason: collision with root package name */
    public static final a f55404l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    public static final int f55405m = 8;

    /* renamed from: c  reason: collision with root package name */
    private g f55406c;

    /* renamed from: d  reason: collision with root package name */
    private final String f55407d = f55404l.b();

    /* renamed from: e  reason: collision with root package name */
    private boolean f55408e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f55409f;

    /* renamed from: g  reason: collision with root package name */
    private int f55410g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public MemberTaskCheckInInfo f55411h;

    /* renamed from: i  reason: collision with root package name */
    private Function1 f55412i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f55413j;

    /* renamed from: k  reason: collision with root package name */
    private Function2 f55414k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final String b() {
            String format = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date(Calendar.getInstance().getTimeInMillis() - ((long) 14400000)));
            Intrinsics.g(format, "format(...)");
            return format;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements CheckInView.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberTaskCheckInDialog f55415a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CheckInView f55416b;

        b(MemberTaskCheckInDialog memberTaskCheckInDialog, CheckInView checkInView) {
            this.f55415a = memberTaskCheckInDialog;
            this.f55416b = checkInView;
        }

        public void a(CheckInView.b bVar, int i11) {
            List<MemberTaskItemCheckInInfo> checkInList;
            MemberTaskItemCheckInInfo memberTaskItemCheckInInfo;
            int i12;
            Intrinsics.h(bVar, "holder");
            ImageView imageView = (ImageView) bVar.itemView.findViewById(R$id.tag_iv);
            TextView textView = (TextView) bVar.itemView.findViewById(R$id.member_point);
            MemberTaskCheckInInfo s02 = this.f55415a.f55411h;
            if (s02 != null && (checkInList = s02.getCheckInList()) != null && (memberTaskItemCheckInInfo = checkInList.get(i11)) != null) {
                if (textView != null) {
                    int rewardAmount = memberTaskItemCheckInInfo.getRewardAmount();
                    textView.setText("+" + rewardAmount);
                }
                if (bVar.f() == 2 || bVar.f() == 5) {
                    if (!memberTaskItemCheckInInfo.isToday() || !this.f55415a.f55409f) {
                        View findViewById = bVar.itemView.findViewById(R$id.member_check_in_tv);
                        if (findViewById != null) {
                            c.k(findViewById);
                        }
                        View findViewById2 = bVar.itemView.findViewById(R$id.member_check_in_pb);
                        if (findViewById2 != null) {
                            c.g(findViewById2);
                        }
                    } else {
                        View findViewById3 = bVar.itemView.findViewById(R$id.member_check_in_tv);
                        if (findViewById3 != null) {
                            c.g(findViewById3);
                        }
                        View findViewById4 = bVar.itemView.findViewById(R$id.member_check_in_pb);
                        if (findViewById4 != null) {
                            c.k(findViewById4);
                        }
                    }
                }
                if (imageView != null) {
                    if (memberTaskItemCheckInInfo.getRewardType() == 1) {
                        i12 = R$mipmap.ic_member_small;
                    } else {
                        i12 = R$mipmap.ic_member_points;
                    }
                    imageView.setImageResource(i12);
                }
                TextView textView2 = (TextView) bVar.itemView.findViewById(R$id.member_check_in);
                if (textView2 != null) {
                    textView2.setText(this.f55416b.getContext().getString(R$string.member_task_day_tip, new Object[]{Integer.valueOf(i11 + 1)}));
                }
            }
        }

        public int b(int i11) {
            List<MemberTaskItemCheckInInfo> checkInList;
            MemberTaskItemCheckInInfo memberTaskItemCheckInInfo;
            int i12;
            List<MemberTaskItemCheckInInfo> checkInList2;
            MemberTaskCheckInInfo s02 = this.f55415a.f55411h;
            if (s02 == null || (checkInList = s02.getCheckInList()) == null || (memberTaskItemCheckInInfo = checkInList.get(i11)) == null) {
                return 5;
            }
            MemberTaskCheckInInfo s03 = this.f55415a.f55411h;
            boolean z10 = false;
            if (s03 == null || (checkInList2 = s03.getCheckInList()) == null) {
                i12 = 0;
            } else {
                i12 = checkInList2.size();
            }
            if (i11 == i12 - 1) {
                z10 = true;
            }
            if (!memberTaskItemCheckInInfo.getHasCheckIn()) {
                if (memberTaskItemCheckInInfo.isToday()) {
                    if (z10) {
                        return 5;
                    }
                    return 2;
                } else if (z10) {
                    return 6;
                } else {
                    return 3;
                }
            } else if (z10) {
                return 4;
            } else {
                return 1;
            }
        }
    }

    public MemberTaskCheckInDialog() {
        super(R$layout.dialog_member_check_in_layout);
        MemberTaskCheckInDialog$special$$inlined$viewModels$default$1 memberTaskCheckInDialog$special$$inlined$viewModels$default$1 = new MemberTaskCheckInDialog$special$$inlined$viewModels$default$1(this);
        this.f55413j = FragmentViewModelLazyKt.a(this, Reflection.b(f.class), new MemberTaskCheckInDialog$special$$inlined$viewModels$default$2(memberTaskCheckInDialog$special$$inlined$viewModels$default$1), new MemberTaskCheckInDialog$special$$inlined$viewModels$default$3(memberTaskCheckInDialog$special$$inlined$viewModels$default$1, this));
    }

    /* access modifiers changed from: private */
    public static final void A0(MemberTaskCheckInDialog memberTaskCheckInDialog, View view) {
        memberTaskCheckInDialog.dismissAllowingStateLoss();
    }

    private final void B0(MemberTaskCheckInInfo memberTaskCheckInInfo) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "task_browse");
        hashMap.put("taskSubType", PrepareException.ERROR_MANIFEST_INFO);
        hashMap.put("showClaim", "true");
        com.transsion.baselib.helper.a.f52514a.a("member_check_in_dialog", hashMap);
    }

    private final void C0(MemberTaskItemCheckInInfo memberTaskItemCheckInInfo, Map map) {
        Integer num;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "task_click");
        hashMap.put("taskSubType", PrepareException.ERROR_MANIFEST_INFO);
        Integer num2 = null;
        if (memberTaskItemCheckInInfo != null) {
            num = Integer.valueOf(memberTaskItemCheckInInfo.getRewardType());
        } else {
            num = null;
        }
        hashMap.put("rewardType", String.valueOf(num));
        if (memberTaskItemCheckInInfo != null) {
            num2 = Integer.valueOf(memberTaskItemCheckInInfo.getRewardAmount());
        }
        hashMap.put("rewardAmount", String.valueOf(num2));
        hashMap.putAll(map);
        com.transsion.baselib.helper.a.f52514a.b("member_check_in_dialog", hashMap);
    }

    private final void D0(String str) {
        h.f33286a.l(str);
    }

    private final void initView() {
        int i11;
        Serializable serializable;
        AppCompatImageView appCompatImageView;
        GradientTextView gradientTextView;
        CheckBox checkBox;
        CheckInView checkInView;
        B0(this.f55411h);
        g gVar = this.f55406c;
        if (!(gVar == null || (checkInView = gVar.f64061f) == null)) {
            checkInView.setDataViewBinder(new b(this, checkInView));
            checkInView.setItemClicker(new w(checkInView, this));
        }
        g gVar2 = this.f55406c;
        if (!(gVar2 == null || (checkBox = gVar2.f64057b) == null)) {
            checkBox.setOnCheckedChangeListener(new x(this));
        }
        g gVar3 = this.f55406c;
        if (!(gVar3 == null || (gradientTextView = gVar3.f64058c) == null)) {
            gradientTextView.setOnClickListener(new y(this));
        }
        g gVar4 = this.f55406c;
        if (!(gVar4 == null || (appCompatImageView = gVar4.f64060e) == null)) {
            appCompatImageView.setOnClickListener(new z(this));
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("key_routetabid");
        } else {
            i11 = 0;
        }
        this.f55410g = i11;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("key_check_in_info");
        } else {
            serializable = null;
        }
        Intrinsics.f(serializable, "null cannot be cast to non-null type com.transsion.memberapi.MemberTaskCheckInInfo");
        this.f55411h = (MemberTaskCheckInInfo) serializable;
        v0().f().j(getViewLifecycleOwner(), new i(new a0(this)));
    }

    private final void u0(int i11) {
        CheckInView checkInView;
        this.f55409f = true;
        g gVar = this.f55406c;
        if (!(gVar == null || (checkInView = gVar.f64061f) == null)) {
            checkInView.notifyItemCheckInStateChange(i11);
        }
        v0().e();
    }

    private final f v0() {
        return (f) this.f55413j.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit w0(MemberTaskCheckInDialog memberTaskCheckInDialog, MemberTaskSubmitCheckInRes memberTaskSubmitCheckInRes) {
        MemberTaskItemCheckInInfo memberTaskItemCheckInInfo;
        int i11;
        CheckInView checkInView;
        List<MemberTaskItemCheckInInfo> checkInList;
        Object obj;
        String date;
        CheckInView checkInView2;
        String date2;
        List<MemberTaskItemCheckInInfo> checkInList2;
        Object obj2;
        memberTaskCheckInDialog.f55409f = false;
        MemberTaskCheckInInfo memberTaskCheckInInfo = memberTaskCheckInDialog.f55411h;
        Integer num = null;
        if (memberTaskCheckInInfo == null || (checkInList2 = memberTaskCheckInInfo.getCheckInList()) == null) {
            memberTaskItemCheckInInfo = null;
        } else {
            Iterator it = checkInList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (((MemberTaskItemCheckInInfo) obj2).isToday()) {
                    break;
                }
            }
            memberTaskItemCheckInInfo = (MemberTaskItemCheckInInfo) obj2;
        }
        String str = "";
        if (memberTaskSubmitCheckInRes == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("event_detail", "task_check_in_item_fail");
            if (!(memberTaskItemCheckInInfo == null || (date2 = memberTaskItemCheckInInfo.getDate()) == null)) {
                str = date2;
            }
            linkedHashMap.put("date", str);
            Unit unit = Unit.f74408a;
            memberTaskCheckInDialog.C0(memberTaskItemCheckInInfo, linkedHashMap);
            try {
                Result.Companion companion = Result.Companion;
                g gVar = memberTaskCheckInDialog.f55406c;
                if (!(gVar == null || (checkInView2 = gVar.f64061f) == null)) {
                    checkInView2.notifyAllChange();
                }
                String string = memberTaskCheckInDialog.getString(R$string.member_reward_receive_fault_tips);
                Intrinsics.g(string, "getString(...)");
                memberTaskCheckInDialog.D0(string);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("event_detail", "task_check_in_item_success");
            if (!(memberTaskItemCheckInInfo == null || (date = memberTaskItemCheckInInfo.getDate()) == null)) {
                str = date;
            }
            linkedHashMap2.put("date", str);
            Unit unit2 = Unit.f74408a;
            memberTaskCheckInDialog.C0(memberTaskItemCheckInInfo, linkedHashMap2);
            try {
                Result.Companion companion3 = Result.Companion;
                MemberTaskCheckInInfo memberTaskCheckInInfo2 = memberTaskCheckInDialog.f55411h;
                if (!(memberTaskCheckInInfo2 == null || (checkInList = memberTaskCheckInInfo2.getCheckInList()) == null)) {
                    Iterator it2 = checkInList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (((MemberTaskItemCheckInInfo) obj).isToday()) {
                            break;
                        }
                    }
                    MemberTaskItemCheckInInfo memberTaskItemCheckInInfo2 = (MemberTaskItemCheckInInfo) obj;
                    if (memberTaskItemCheckInInfo2 != null) {
                        memberTaskItemCheckInInfo2.setHasCheckIn(true);
                    }
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
                if (memberTaskItemCheckInInfo == null || memberTaskItemCheckInInfo.getRewardType() != 1) {
                    i11 = R$string.member_reward_points_receive_tips;
                } else {
                    i11 = R$string.member_claimed_succeed_days;
                }
                String string2 = memberTaskCheckInDialog.getString(i11);
                Intrinsics.g(string2, "getString(...)");
                if (memberTaskItemCheckInInfo != null) {
                    num = Integer.valueOf(memberTaskItemCheckInInfo.getRewardAmount());
                }
                String format = String.format(string2, Arrays.copyOf(new Object[]{num}, 1));
                Intrinsics.g(format, "format(...)");
                memberTaskCheckInDialog.D0(format);
                Function1 function1 = memberTaskCheckInDialog.f55412i;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                memberTaskCheckInDialog.f55409f = false;
                g gVar2 = memberTaskCheckInDialog.f55406c;
                if (!(gVar2 == null || (checkInView = gVar2.f64061f) == null)) {
                    checkInView.notifyAllChange();
                }
                memberTaskCheckInDialog.dismissAllowingStateLoss();
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th3));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(CheckInView checkInView, MemberTaskCheckInDialog memberTaskCheckInDialog, int i11, int i12) {
        MemberTaskItemCheckInInfo memberTaskItemCheckInInfo;
        List<MemberTaskItemCheckInInfo> checkInList;
        MemberTaskItemCheckInInfo memberTaskItemCheckInInfo2;
        List<MemberTaskItemCheckInInfo> checkInList2;
        if (i12 == 2 || i12 == 5) {
            if (com.transsion.baseui.util.c.f52699a.a(checkInView.getId(), 2000)) {
                return Unit.f74408a;
            }
            MemberTaskCheckInInfo memberTaskCheckInInfo = memberTaskCheckInDialog.f55411h;
            MemberTaskItemCheckInInfo memberTaskItemCheckInInfo3 = null;
            if (memberTaskCheckInInfo == null || (checkInList2 = memberTaskCheckInInfo.getCheckInList()) == null) {
                memberTaskItemCheckInInfo = null;
            } else {
                memberTaskItemCheckInInfo = checkInList2.get(i11);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("event_detail", "task_check_in_item");
            linkedHashMap.put("index", String.valueOf(i11));
            Unit unit = Unit.f74408a;
            memberTaskCheckInDialog.C0(memberTaskItemCheckInInfo, linkedHashMap);
            try {
                Result.Companion companion = Result.Companion;
                MemberTaskCheckInInfo memberTaskCheckInInfo2 = memberTaskCheckInDialog.f55411h;
                if (!(memberTaskCheckInInfo2 == null || (checkInList = memberTaskCheckInInfo2.getCheckInList()) == null || (memberTaskItemCheckInInfo2 = checkInList.get(i11)) == null)) {
                    if (!memberTaskItemCheckInInfo2.getHasCheckIn() && memberTaskItemCheckInInfo2.isToday()) {
                        memberTaskCheckInDialog.u0(i11);
                    }
                    memberTaskItemCheckInInfo3 = memberTaskItemCheckInInfo2;
                }
                Result.m1constructorimpl(memberTaskItemCheckInInfo3);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void y0(MemberTaskCheckInDialog memberTaskCheckInDialog, CompoundButton compoundButton, boolean z10) {
        memberTaskCheckInDialog.f55408e = z10;
    }

    /* access modifiers changed from: private */
    public static final void z0(MemberTaskCheckInDialog memberTaskCheckInDialog, View view) {
        Context context;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000) && (context = memberTaskCheckInDialog.getContext()) != null) {
            zj.b bVar = zj.b.f64392a;
            int i11 = memberTaskCheckInDialog.f55410g;
            bVar.c(context, "oneroom://com.community.oneroom?type=/main/tab&tabIndex=" + i11, (zj.c) null);
            memberTaskCheckInDialog.dismissAllowingStateLoss();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (this.f55408e) {
            com.transsion.baselib.report.launch.b.f1681a.b().putString("key_member_task_check_in_show_time", this.f55407d);
        }
        Function2 function2 = this.f55414k;
        if (function2 != null) {
            Boolean bool = Boolean.FALSE;
            function2.invoke(bool, bool);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCancelable(true);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null) {
            dialog4.setCanceledOnTouchOutside(false);
        }
        this.f55406c = g.a(view);
        initView();
        Function2 function2 = this.f55414k;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, Boolean.TRUE);
        }
    }
}
