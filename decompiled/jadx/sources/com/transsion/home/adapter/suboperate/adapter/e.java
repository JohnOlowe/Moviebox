package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.u;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import il.b;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import jg.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BA\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010,J\u001f\u0010.\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b.\u0010/J7\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u00104JK\u00107\u001a\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*05j\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*`62\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010<\u001a\u00020\u00032\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u0004H\u0014¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b>\u0010?R,\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020F8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010GR\u0014\u0010J\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010C¨\u0006K"}, d2 = {"Lcom/transsion/home/adapter/suboperate/adapter/e;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/AppointSubject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "Lkotlin/Function1;", "", "", "onAppointmentCLick", "tabId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "<init>", "(ILkotlin/jvm/functions/Function1;ILcom/transsion/home/bean/OperateItem;)V", "Landroid/view/View;", "view", "Lcom/transsion/moviedetailapi/bean/Subject;", "item", "O1", "(Landroid/view/View;Lcom/transsion/moviedetailapi/bean/Subject;)V", "hasAdded", "holder", "position", "P1", "(ZLcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/AppointSubject;I)V", "isAdd", "R1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/AppointSubject;Z)V", "E1", "(Lcom/transsion/home/bean/AppointSubject;Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "J1", "Landroid/widget/TextView;", "textView", "I1", "(Landroid/widget/TextView;Lcom/transsion/home/bean/AppointSubject;)V", "id", "U1", "(I)V", "", "M1", "()Ljava/lang/Long;", "", "L1", "(Lcom/transsion/home/bean/AppointSubject;)Ljava/lang/String;", "K1", "F1", "(ZLcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "isBrowse", "eventType", "added", "T1", "(ZLcom/transsion/home/bean/AppointSubject;ILjava/lang/String;Z)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "N1", "(Lcom/transsion/home/bean/AppointSubject;ILjava/lang/String;Z)Ljava/util/HashMap;", "Landroid/view/ViewGroup;", "parent", "viewType", "y0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "G1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/AppointSubject;)V", "F", "Lkotlin/jvm/functions/Function1;", "G", "I", "H", "Lcom/transsion/home/bean/OperateItem;", "Lcom/tencent/mmkv/MMKV;", "Lcom/tencent/mmkv/MMKV;", "appointMMKV", "J", "itemWidth", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class e extends BaseQuickAdapter {
    public static final int K = 8;
    private final Function1<Function1<? super Boolean, Unit>, Unit> F;
    private final int G;
    private final OperateItem H;
    private final MMKV I;
    private final int J;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i11, Function1 function1, int i12, OperateItem operateItem, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? R$layout.item_sub_operation_appointment_item : i11, function1, i12, operateItem);
    }

    private final void E1(AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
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
            Long M1 = M1();
            ContentValues contentValues = new ContentValues();
            contentValues.put("dtstart", Long.valueOf(timeInMillis));
            contentValues.put("dtend", Long.valueOf(timeInMillis2));
            contentValues.put(CampaignEx.JSON_KEY_TITLE, L1(appointSubject));
            contentValues.put(TrackingKey.DESCRIPTION, K1(appointSubject));
            contentValues.put("calendar_id", M1);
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
            this.I.putLong(appointSubject.getSubjectId(), j11);
            F1(true, baseViewHolder);
            U1(R$string.appointment_add_success);
            T1(false, appointSubject, k.e(getData(), appointSubject), "click_appointment_alert_success", true);
        }
    }

    private final void F1(boolean z10, BaseViewHolder baseViewHolder) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.sub_operation_appointment_icon);
        if (z10) {
            imageView.setImageResource(R$drawable.ic_sub_operation_appointment);
        } else {
            imageView.setImageResource(R$drawable.ic_sub_operation_appointment_uncheck);
        }
    }

    /* access modifiers changed from: private */
    public static final void H1(e eVar, AppointSubject appointSubject, int i11, boolean z10, View view) {
        Intrinsics.e(view);
        eVar.O1(view, appointSubject);
        eVar.T1(false, appointSubject, i11, "click_appointment_poster", z10);
    }

    private final void I1(TextView textView, AppointSubject appointSubject) {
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
            c.h(textView);
        } catch (Exception e11) {
            e11.printStackTrace();
            c.h(textView);
        }
    }

    private final void J1(AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        Uri withAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, this.I.getLong(appointSubject.getSubjectId(), -1));
        Intrinsics.g(withAppendedId, "withAppendedId(...)");
        try {
            Result.Companion companion = Result.Companion;
            Result.m1constructorimpl(Integer.valueOf(getContext().getContentResolver().delete(withAppendedId, (String) null, (String[]) null)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        this.I.remove(appointSubject.getSubjectId());
        F1(false, baseViewHolder);
        U1(R$string.appointment_delete_success);
    }

    private final String K1(AppointSubject appointSubject) {
        Integer subjectType = appointSubject.getSubjectType();
        int value = SubjectType.MOVIE.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            String string = Utils.a().getString(R$string.appointment_movie_alert_description, new Object[]{appointSubject.getTitle()});
            Intrinsics.e(string);
            return string;
        }
        String string2 = Utils.a().getString(R$string.appointment_series_alert_description, new Object[]{appointSubject.getTitle()});
        Intrinsics.e(string2);
        return string2;
    }

    private final String L1(AppointSubject appointSubject) {
        Integer subjectType = appointSubject.getSubjectType();
        int value = SubjectType.MOVIE.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            String string = Utils.a().getString(R$string.appointment_movie_alert_title, new Object[]{appointSubject.getTitle()});
            Intrinsics.e(string);
            return string;
        }
        String string2 = Utils.a().getString(R$string.appointment_episode_alert_title, new Object[]{appointSubject.getTitle()});
        Intrinsics.e(string2);
        return string2;
    }

    private final Long M1() {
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

    private final HashMap<String, String> N1(AppointSubject appointSubject, int i11, String str, boolean z10) {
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
        hashMap.put("tabId", String.valueOf(this.G));
        hashMap.put("added", String.valueOf(z10));
        b.e(appointSubject, hashMap);
        b.a(this.H, hashMap);
        return hashMap;
    }

    private final void O1(View view, Subject subject) {
        int i11;
        Integer subjectType = subject.getSubjectType();
        int value = SubjectType.SHORT_TV.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            DownloadManagerApi.e0(a11, (FragmentActivity) context, SubTabFragment.f54435u.a(this.G), "", subject.getOps(), "opt_sub_appointment", false, subject, (String) null, (Boolean) null, 384, (Object) null);
            return;
        }
        Navigator c11 = TheRouter.c("/movie/detail");
        Integer subjectType2 = subject.getSubjectType();
        if (subjectType2 != null) {
            i11 = subjectType2.intValue();
        } else {
            i11 = SubjectType.MOVIE.getValue();
        }
        Navigator.x(c11.F("subject_type", i11).K("id", subject.getSubjectId()).K("module_name", "opt_sub_appointment").K("ops", subject.getOps()), view.getContext(), (bg.c) null, 2, (Object) null);
    }

    private final void P1(boolean z10, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int i11) {
        String subjectId = appointSubject.getSubjectId();
        if (subjectId != null && subjectId.length() != 0) {
            F1(z10, baseViewHolder);
            int i12 = R$id.sub_operation_appointment_icon_bg;
            baseViewHolder.getView(i12).setOnClickListener(new c(i12 + i11, this, appointSubject, baseViewHolder, i11));
        }
    }

    /* access modifiers changed from: private */
    public static final void Q1(int i11, e eVar, AppointSubject appointSubject, BaseViewHolder baseViewHolder, int i12, View view) {
        boolean z10;
        if (!com.transsion.baseui.util.c.f52699a.a(i11, 2000)) {
            if (eVar.I.getLong(appointSubject.getSubjectId(), -1) > -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                eVar.R1(baseViewHolder, appointSubject, false);
                eVar.T1(false, appointSubject, i12, "click_appointment_cancel", z10);
                return;
            }
            eVar.R1(baseViewHolder, appointSubject, true);
            eVar.T1(false, appointSubject, i12, "click_appointment_add", z10);
        }
    }

    private final void R1(BaseViewHolder baseViewHolder, AppointSubject appointSubject, boolean z10) {
        this.F.invoke(new b(z10, this, appointSubject, baseViewHolder));
    }

    /* access modifiers changed from: private */
    public static final Unit S1(boolean z10, e eVar, AppointSubject appointSubject, BaseViewHolder baseViewHolder, boolean z11) {
        if (!z11) {
            eVar.U1(R$string.no_calender_permission);
        } else if (z10) {
            eVar.E1(appointSubject, baseViewHolder);
        } else {
            eVar.J1(appointSubject, baseViewHolder);
        }
        return Unit.f74408a;
    }

    private final void T1(boolean z10, AppointSubject appointSubject, int i11, String str, boolean z11) {
        HashMap<String, String> N1 = N1(appointSubject, i11, str, z11);
        if (z10) {
            a.f52514a.e(SubTabFragment.f54435u.a(this.G), N1);
        } else {
            a.f52514a.f(SubTabFragment.f54435u.a(this.G), N1);
        }
    }

    private final void U1(int i11) {
        if (n0() != null) {
            Toast.makeText(getContext(), getContext().getString(i11), 0).show();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: G1 */
    public void F(BaseViewHolder baseViewHolder, AppointSubject appointSubject) {
        String str;
        long j11;
        boolean z10;
        long j12;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(appointSubject, WebConstants.FIELD_ITEM);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.sub_operation_appointment_image);
        TextView textView = (TextView) baseViewHolder.getView(R$id.sub_operation_appointment_item_title);
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.sub_operation_appointment_booked);
        View view = baseViewHolder.getView(R$id.sub_operation_appointment_booked_layout);
        View view2 = baseViewHolder.getView(R$id.sub_operation_appointment_booked_hot);
        I1((TextView) baseViewHolder.getView(R$id.sub_operation_appointment_corner), appointSubject);
        f.b m11 = f.f61182a.m(getContext());
        Cover cover = appointSubject.getCover();
        String str2 = "";
        if (cover == null || (str = cover.getUrl()) == null) {
            str = str2;
        }
        f.b g11 = m11.g(str);
        Cover cover2 = appointSubject.getCover();
        if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
            str2 = thumbnail;
        }
        g11.l(str2).d(imageView);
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
            c.k(view);
            textView2.setText(numberInstance.format(j12) + " booked");
            Long appointmentCnt3 = appointSubject.getAppointmentCnt();
            if (appointmentCnt3 != null) {
                j13 = appointmentCnt3.longValue();
            }
            if (j13 > 10000) {
                c.k(view2);
            } else {
                c.g(view2);
            }
        } else {
            c.h(view);
        }
        if (this.I.getLong(appointSubject.getSubjectId(), -1) > -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int e11 = k.e(getData(), appointSubject);
        P1(z10, baseViewHolder, appointSubject, e11);
        T1(true, appointSubject, e11, "browse_appointment", z10);
        imageView.setOnClickListener(new d(this, appointSubject, e11, z10));
    }

    /* access modifiers changed from: protected */
    public BaseViewHolder y0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        BaseViewHolder y02 = super.y0(viewGroup, i11);
        y02.itemView.getLayoutParams().width = this.J;
        return y02;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(int i11, Function1<? super Function1<? super Boolean, Unit>, Unit> function1, int i12, OperateItem operateItem) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(function1, "onAppointmentCLick");
        Intrinsics.h(operateItem, "operateItem");
        this.F = function1;
        this.G = i12;
        this.H = operateItem;
        MMKV I2 = MMKV.I("kv_app_home_appointment");
        Intrinsics.g(I2, "mmkvWithID(...)");
        this.I = I2;
        this.J = a0.a((((float) (a0.b((float) RangesKt.i(y.e(), y.c())) - 60)) * 1.0f) / ((float) 3));
    }
}
