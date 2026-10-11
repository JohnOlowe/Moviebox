package com.transsion.shorttv_pugc.ui.adapter;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import bg.c;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.bean.AppointSubject;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.bean.SubjectType;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.web.api.WebConstants;
import et.b;
import hj.i;
import ht.b;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001b\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010+J\u001f\u0010-\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010.J7\u00102\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b2\u00103JK\u00106\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000604j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`52\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\f2\u0006\u0010\u000b\u001a\u000208¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/adapter/n;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/shorttv_pugc/bean/AppointSubject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "", "pageName", "<init>", "(ILjava/lang/String;)V", "Lcom/transsion/shorttv_pugc/bean/Subject;", "item", "", "R1", "(Lcom/transsion/shorttv_pugc/bean/Subject;)V", "", "hasAdded", "holder", "position", "S1", "(ZLcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv_pugc/bean/AppointSubject;I)V", "isAdd", "V1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv_pugc/bean/AppointSubject;Z)V", "Lkotlin/Function0;", "success", "error", "I1", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "G1", "(Lcom/transsion/shorttv_pugc/bean/AppointSubject;Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "M1", "Landroid/widget/TextView;", "textView", "L1", "(Landroid/widget/TextView;Lcom/transsion/shorttv_pugc/bean/AppointSubject;)V", "id", "a2", "(I)V", "", "P1", "()Ljava/lang/Long;", "O1", "(Lcom/transsion/shorttv_pugc/bean/AppointSubject;)Ljava/lang/String;", "N1", "H1", "(ZLcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "isBrowse", "eventType", "added", "Y1", "(ZLcom/transsion/shorttv_pugc/bean/AppointSubject;ILjava/lang/String;Z)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Q1", "(Lcom/transsion/shorttv_pugc/bean/AppointSubject;ILjava/lang/String;Z)Ljava/util/HashMap;", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "Z1", "(Lcom/transsion/shorttv_pugc/bean/OperateItem;)V", "J1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv_pugc/bean/AppointSubject;)V", "F", "Ljava/lang/String;", "Lcom/tencent/mmkv/MMKV;", "G", "Lcom/tencent/mmkv/MMKV;", "appointMMKV", "H", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "operateItem", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class n extends BaseQuickAdapter {
    private final String F;
    private final MMKV G;
    private OperateItem H;

    /* compiled from: source */
    public static final class a implements PermissionUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f66255a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0 f66256b;

        a(Function0 function0, Function0 function02) {
            this.f66255a = function0;
            this.f66256b = function02;
        }

        public void onDenied() {
            this.f66256b.invoke();
        }

        public void onGranted() {
            this.f66255a.invoke();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.pugc_short_tv_op_appointment_item : i11, str);
    }

    private final void G1(AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        Date date;
        long j11;
        String lastPathSegment;
        String lastPathSegment2;
        Uri uri = null;
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
            String appointmentDate = appointSubject.getAppointmentDate();
            if (appointmentDate == null) {
                appointmentDate = "";
            }
            date = simpleDateFormat.parse(appointmentDate);
        } catch (Exception e11) {
            e11.printStackTrace();
            date = null;
        }
        if (date != null) {
            Calendar instance = Calendar.getInstance();
            instance.setTime(date);
            instance.set(11, 18);
            long timeInMillis = instance.getTimeInMillis();
            Calendar instance2 = Calendar.getInstance();
            instance2.setTime(date);
            instance2.set(11, 19);
            long timeInMillis2 = instance2.getTimeInMillis();
            Long P1 = P1();
            ContentValues contentValues = new ContentValues();
            contentValues.put("dtstart", Long.valueOf(timeInMillis));
            contentValues.put("dtend", Long.valueOf(timeInMillis2));
            contentValues.put(CampaignEx.JSON_KEY_TITLE, O1(appointSubject));
            contentValues.put(TrackingKey.DESCRIPTION, N1(appointSubject));
            contentValues.put("calendar_id", P1);
            contentValues.put("eventTimezone", TimeZone.getDefault().getID());
            contentValues.put("hasAlarm", 1);
            try {
                uri = getContext().getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues);
            } catch (Throwable unused) {
            }
            if (!(uri == null || (lastPathSegment2 = uri.getLastPathSegment()) == null)) {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("minutes", 0);
                contentValues2.put("event_id", lastPathSegment2);
                contentValues2.put("method", 1);
                try {
                    getContext().getContentResolver().insert(CalendarContract.Reminders.CONTENT_URI, contentValues2);
                } catch (Throwable unused2) {
                    Unit unit = Unit.f74408a;
                }
            }
            if (uri == null || (lastPathSegment = uri.getLastPathSegment()) == null) {
                j11 = -1;
            } else {
                j11 = Long.parseLong(lastPathSegment);
            }
            this.G.putLong(appointSubject.getSubjectId(), j11);
            H1(true, baseViewHolder);
            a2(R$string.short_tv_appointment_add_success);
            Y1(false, appointSubject, b.a(getData(), appointSubject), "click_appointment_alert_success", true);
        }
    }

    private final void H1(boolean z10, BaseViewHolder baseViewHolder) {
        View view = baseViewHolder.getView(R$id.sub_operation_appointment_unchecked);
        View view2 = baseViewHolder.getView(R$id.sub_operation_appointment_checked);
        if (z10) {
            ct.b.c(view);
            ct.b.d(view2);
            return;
        }
        ct.b.d(view);
        ct.b.c(view2);
    }

    private final void I1(Function0<Unit> function0, Function0<Unit> function02) {
        if (!PermissionUtils.s("android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR")) {
            PermissionUtils.x("android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR").m(new a(function0, function02)).y();
        } else {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void K1(n nVar, AppointSubject appointSubject, int i11, boolean z10, View view) {
        nVar.R1(appointSubject);
        nVar.Y1(false, appointSubject, i11, "click_appointment_poster", z10);
    }

    private final void L1(TextView textView, AppointSubject appointSubject) {
        try {
            Locale locale = Locale.ENGLISH;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", locale);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MMM d", locale);
            String appointmentDate = appointSubject.getAppointmentDate();
            if (appointmentDate != null) {
                if (appointmentDate.length() != 0) {
                    Date parse = simpleDateFormat.parse(appointmentDate);
                    Intrinsics.e(parse);
                    textView.setText(simpleDateFormat2.format(parse));
                    return;
                }
            }
            ct.b.c(textView);
        } catch (Exception e11) {
            e11.printStackTrace();
            ct.b.c(textView);
        }
    }

    private final void M1(AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        Uri withAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, this.G.getLong(appointSubject.getSubjectId(), -1));
        Intrinsics.g(withAppendedId, "withAppendedId(...)");
        try {
            Result.Companion companion = Result.Companion;
            Result.m1constructorimpl(Integer.valueOf(getContext().getContentResolver().delete(withAppendedId, (String) null, (String[]) null)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        this.G.remove(appointSubject.getSubjectId());
        H1(false, baseViewHolder);
        a2(R$string.short_tv_appointment_delete_success);
    }

    private final String N1(AppointSubject appointSubject) {
        Integer subjectType = appointSubject.getSubjectType();
        int value = SubjectType.MOVIE.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            String string = Utils.a().getString(R$string.short_tv_appointment_movie_alert_description, new Object[]{appointSubject.getTitle()});
            Intrinsics.e(string);
            return string;
        }
        String string2 = Utils.a().getString(R$string.short_tv_appointment_series_alert_description, new Object[]{appointSubject.getTitle()});
        Intrinsics.e(string2);
        return string2;
    }

    private final String O1(AppointSubject appointSubject) {
        Integer subjectType = appointSubject.getSubjectType();
        int value = SubjectType.MOVIE.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            String string = Utils.a().getString(R$string.short_tv_appointment_movie_alert_title, new Object[]{appointSubject.getTitle()});
            Intrinsics.e(string);
            return string;
        }
        String string2 = Utils.a().getString(R$string.short_tv_appointment_episode_alert_title, new Object[]{appointSubject.getTitle()});
        Intrinsics.e(string2);
        return string2;
    }

    private final Long P1() {
        try {
            Cursor query = getContext().getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, new String[]{"_id", "calendar_displayName"}, "visible = 1 AND sync_events = 1", (String[]) null, (String) null);
            if (query != null) {
                long j11 = -1;
                while (query.moveToNext()) {
                    try {
                        long j12 = query.getLong(0);
                        if (u.b(query.getString(1))) {
                            j11 = j12;
                        }
                    } catch (Throwable th2) {
                        CloseableKt.a(query, th);
                        throw th2;
                    }
                }
                if (j11 > 0) {
                    Long valueOf = Long.valueOf(j11);
                    CloseableKt.a(query, (Throwable) null);
                    return valueOf;
                } else if (query.moveToFirst()) {
                    Long valueOf2 = Long.valueOf(query.getLong(0));
                    CloseableKt.a(query, (Throwable) null);
                    return valueOf2;
                } else {
                    Unit unit = Unit.f74408a;
                    CloseableKt.a(query, (Throwable) null);
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private final HashMap<String, String> Q1(AppointSubject appointSubject, int i11, String str, boolean z10) {
        String str2;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("event_type", str);
        String subjectId = appointSubject.getSubjectId();
        String str3 = "";
        if (subjectId == null) {
            subjectId = str3;
        }
        hashMap.put("subject_id", subjectId);
        Integer subjectType = appointSubject.getSubjectType();
        if (subjectType == null || (str2 = subjectType.toString()) == null) {
            str2 = str3;
        }
        hashMap.put("subject_type", str2);
        hashMap.put("sequence", String.valueOf(i11));
        String appointmentDate = appointSubject.getAppointmentDate();
        if (appointmentDate == null) {
            appointmentDate = str3;
        }
        hashMap.put("appointment_date", appointmentDate);
        String ops = appointSubject.getOps();
        if (ops != null) {
            str3 = ops;
        }
        hashMap.put("ops", str3);
        hashMap.put("added", String.valueOf(z10));
        ShortTvExtKt.c(appointSubject, hashMap);
        OperateItem operateItem = this.H;
        if (operateItem != null) {
            ShortTvExtKt.a(operateItem, hashMap);
        }
        return hashMap;
    }

    private final void R1(Subject subject) {
        int i11;
        Navigator c11 = TheRouter.c("/movie/detail");
        Integer subjectType = subject.getSubjectType();
        if (subjectType != null) {
            i11 = subjectType.intValue();
        } else {
            i11 = SubjectType.MOVIE.getValue();
        }
        Navigator.x(c11.F("subject_type", i11).K("id", subject.getSubjectId()).z("without_intercept", true), getContext(), (c) null, 2, (Object) null);
    }

    private final void S1(boolean z10, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int i11) {
        String subjectId = appointSubject.getSubjectId();
        if (subjectId != null && subjectId.length() != 0) {
            H1(z10, baseViewHolder);
            int i12 = R$id.sub_operation_appointment_checked;
            int i13 = i12 + i11;
            BaseViewHolder baseViewHolder2 = baseViewHolder;
            AppointSubject appointSubject2 = appointSubject;
            int i14 = i11;
            boolean z11 = z10;
            baseViewHolder.getView(i12).setOnClickListener(new j(i13, this, baseViewHolder2, appointSubject2, i14, z11));
            baseViewHolder.getView(R$id.sub_operation_appointment_unchecked).setOnClickListener(new k(i13, this, baseViewHolder2, appointSubject2, i14, z11));
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(int i11, n nVar, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int i12, boolean z10, View view) {
        if (!ht.c.f73788a.a(i11, 2000)) {
            nVar.V1(baseViewHolder, appointSubject, false);
            nVar.Y1(false, appointSubject, i12, "click_appointment_cancel", z10);
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(int i11, n nVar, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int i12, boolean z10, View view) {
        if (!ht.c.f73788a.a(i11, 2000)) {
            nVar.V1(baseViewHolder, appointSubject, true);
            nVar.Y1(false, appointSubject, i12, "click_appointment_add", z10);
        }
    }

    private final void V1(BaseViewHolder baseViewHolder, AppointSubject appointSubject, boolean z10) {
        I1(new l(z10, this, appointSubject, baseViewHolder), new m(this));
    }

    /* access modifiers changed from: private */
    public static final Unit W1(boolean z10, n nVar, AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        if (z10) {
            nVar.G1(appointSubject, baseViewHolder);
        } else {
            nVar.M1(appointSubject, baseViewHolder);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X1(n nVar) {
        nVar.a2(R$string.short_tv_no_calender_permission);
        return Unit.f74408a;
    }

    private final void Y1(boolean z10, AppointSubject appointSubject, int i11, String str, boolean z11) {
        HashMap<String, String> Q1 = Q1(appointSubject, i11, str, z11);
        if (z10) {
            i.f61672a.D(this.F, Q1);
        } else {
            i.f61672a.p(this.F, Q1);
        }
    }

    private final void a2(int i11) {
        Toast.makeText(getContext(), getContext().getString(i11), 0).show();
    }

    /* access modifiers changed from: protected */
    /* renamed from: J1 */
    public void F(BaseViewHolder baseViewHolder, AppointSubject appointSubject) {
        String str;
        String str2;
        long j11;
        boolean z10;
        long j12;
        String thumbnail;
        String url;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        AppointSubject appointSubject2 = appointSubject;
        Intrinsics.h(baseViewHolder2, "holder");
        Intrinsics.h(appointSubject2, WebConstants.FIELD_ITEM);
        ImageView imageView = (ImageView) baseViewHolder2.getView(R$id.sub_operation_appointment_image);
        TextView textView = (TextView) baseViewHolder2.getView(R$id.sub_operation_appointment_item_title);
        TextView textView2 = (TextView) baseViewHolder2.getView(R$id.sub_operation_appointment_booked);
        View view = baseViewHolder2.getView(R$id.sub_operation_appointment_booked_layout);
        View view2 = baseViewHolder2.getView(R$id.sub_operation_appointment_booked_hot);
        L1((TextView) baseViewHolder2.getView(R$id.sub_operation_appointment_corner), appointSubject2);
        b.a aVar = et.b.f72960a;
        Context context = getContext();
        Cover cover = appointSubject.getCover();
        if (cover == null || (url = cover.getUrl()) == null) {
            str = "";
        } else {
            str = url;
        }
        Cover cover2 = appointSubject.getCover();
        if (cover2 == null || (thumbnail = cover2.getThumbnail()) == null) {
            str2 = "";
        } else {
            str2 = thumbnail;
        }
        b.a.m(aVar, context, imageView, str, 0, 0, false, str2, false, false, false, false, false, 0, 8120, (Object) null);
        textView.setText(appointSubject.getTitle());
        Long appointmentCnt = appointSubject.getAppointmentCnt();
        long j13 = 0;
        if (appointmentCnt != null) {
            j11 = appointmentCnt.longValue();
        } else {
            j11 = 0;
        }
        if (j11 > 0) {
            NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
            Long appointmentCnt2 = appointSubject.getAppointmentCnt();
            if (appointmentCnt2 != null) {
                j12 = appointmentCnt2.longValue();
            } else {
                j12 = 0;
            }
            ct.b.d(view);
            textView2.setText(numberInstance.format(j12) + " booked");
            Long appointmentCnt3 = appointSubject.getAppointmentCnt();
            if (appointmentCnt3 != null) {
                j13 = appointmentCnt3.longValue();
            }
            if (j13 > 10000) {
                ct.b.d(view2);
            } else {
                ct.b.b(view2);
            }
        } else {
            ct.b.c(view);
        }
        if (this.G.getLong(appointSubject.getSubjectId(), -1) > -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        int a11 = ht.b.a(getData(), appointSubject2);
        S1(z11, baseViewHolder2, appointSubject2, a11);
        Y1(true, appointSubject, a11, "browse_appointment", z11);
        imageView.setOnClickListener(new i(this, appointSubject2, a11, z11));
    }

    public final void Z1(OperateItem operateItem) {
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        this.H = operateItem;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(int i11, String str) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(str, "pageName");
        this.F = str;
        MMKV I = MMKV.I("kv_app_home_appointment");
        Intrinsics.g(I, "mmkvWithID(...)");
        this.G = I;
    }
}
