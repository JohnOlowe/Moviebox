/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.CalendarContract;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.u;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.adapter.suboperate.adapter.b;
import com.transsion.home.adapter.suboperate.adapter.c;
import com.transsion.home.adapter.suboperate.adapter.d;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Closeable;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class e
extends BaseQuickAdapter {
    public static final int K = 8;
    private final Function1 F;
    private final int G;
    private final OperateItem H;
    private final MMKV I;
    private final int J;

    public e(int n8, Function1 function1, int n9, OperateItem operateItem) {
        Intrinsics.h(function1, "onAppointmentCLick");
        Intrinsics.h(operateItem, "operateItem");
        super(n8, null, 2, null);
        this.F = function1;
        this.G = n9;
        this.H = operateItem;
        MMKV mMKV = MMKV.I("kv_app_home_appointment");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        this.I = mMKV;
        n8 = y.e();
        int n10 = y.c();
        float f9 = (float)(a0.b(RangesKt.i(n8, n10)) + -60) * 1.0f;
        float f10 = 3;
        this.J = n8 = a0.a(f9 / f10);
    }

    public /* synthetic */ e(int n8, Function1 function1, int n9, OperateItem operateItem, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_sub_operation_appointment_item;
        }
        this(n8, function1, n9, operateItem);
    }

    public static /* synthetic */ void B1(e e9, AppointSubject appointSubject, int n8, boolean bl, View view) {
        e.H1(e9, appointSubject, n8, bl, view);
    }

    public static /* synthetic */ Unit C1(boolean bl, e e9, AppointSubject appointSubject, BaseViewHolder baseViewHolder, boolean bl2) {
        return e.S1(bl, e9, appointSubject, baseViewHolder, bl2);
    }

    public static /* synthetic */ void D1(int n8, e e9, AppointSubject appointSubject, BaseViewHolder baseViewHolder, int n9, View view) {
        e.Q1(n8, e9, appointSubject, baseViewHolder, n9, view);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void E1(AppointSubject appointSubject, BaseViewHolder baseViewHolder) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        block9: {
            object5 = null;
            try {
                object4 = "yyyy-MM-dd";
                object3 = Locale.ENGLISH;
                object2 = new SimpleDateFormat((String)object4, (Locale)object3);
                object4 = appointSubject.getAppointmentDate();
                if (object4 == null) {
                    object4 = "";
                }
                break block9;
            }
            catch (Exception exception) {}
            exception.printStackTrace();
            return;
        }
        object2 = ((DateFormat)object2).parse((String)object4);
        if (object2 == null) {
            return;
        }
        object4 = Calendar.getInstance();
        ((Calendar)object4).setTime((Date)object2);
        int n8 = 18;
        int n9 = 11;
        ((Calendar)object4).set(n9, n8);
        long l8 = ((Calendar)object4).getTimeInMillis();
        Object object6 = Calendar.getInstance();
        ((Calendar)object6).setTime((Date)object2);
        ((Calendar)object6).set(n9, 19);
        long l9 = ((Calendar)object6).getTimeInMillis();
        object2 = this.M1();
        ContentValues contentValues = new ContentValues();
        object4 = l8;
        contentValues.put("dtstart", (Long)object4);
        object4 = l9;
        contentValues.put("dtend", (Long)object4);
        object3 = this.L1(appointSubject);
        contentValues.put("title", (String)object3);
        object3 = this.K1(appointSubject);
        contentValues.put("description", (String)object3);
        contentValues.put("calendar_id", (Long)object2);
        object2 = TimeZone.getDefault().getID();
        contentValues.put("eventTimezone", (String)object2);
        int n10 = 1;
        object4 = n10;
        object3 = "hasAlarm";
        contentValues.put((String)object3, (Integer)object4);
        try {
            object4 = this.getContext();
            object4 = ((Context)object4).getContentResolver();
            object3 = CalendarContract.Events.CONTENT_URI;
            object5 = ((ContentResolver)object4).insert((Uri)object3, contentValues);
        }
        catch (Throwable throwable) {}
        if (object5 != null && (object4 = ((Uri)object5).getLastPathSegment()) != null) {
            object3 = new ContentValues();
            n9 = 0;
            object = 0;
            object6 = "minutes";
            ((ContentValues)object3).put((String)object6, (Integer)object);
            ((ContentValues)object3).put("event_id", (String)object4);
            object4 = n10;
            object = "method";
            ((ContentValues)object3).put((String)object, (Integer)object4);
            try {
                object4 = this.getContext();
                object4 = ((Context)object4).getContentResolver();
                object = CalendarContract.Reminders.CONTENT_URI;
                ((ContentResolver)object4).insert((Uri)object, (ContentValues)object3);
            }
            catch (Throwable throwable) {
                object4 = Unit.a;
            }
        }
        l8 = object5 != null && (object5 = ((Uri)object5).getLastPathSegment()) != null ? Long.parseLong((String)object5) : (long)-1;
        object5 = this.I;
        object = appointSubject.getSubjectId();
        ((MMKV)object5).putLong((String)object, l8);
        this.F1(n10 != 0, baseViewHolder);
        int n11 = R$string.appointment_add_success;
        this.U1(n11);
        n8 = k.e(this.getData(), appointSubject);
        object5 = this;
        object4 = appointSubject;
        this.T1(false, appointSubject, n8, "click_appointment_alert_success", true);
    }

    private final void F1(boolean bl, BaseViewHolder object) {
        ImageView imageView;
        int n8 = R$id.sub_operation_appointment_icon;
        imageView = (ImageView)((BaseViewHolder)((Object)imageView)).getView(n8);
        if (bl) {
            int n9 = R$drawable.ic_sub_operation_appointment;
            imageView.setImageResource(n9);
        } else {
            int n10 = R$drawable.ic_sub_operation_appointment_uncheck;
            imageView.setImageResource(n10);
        }
    }

    private static final void H1(e e9, AppointSubject appointSubject, int n8, boolean bl, View view) {
        Intrinsics.e(view);
        e9.O1(view, appointSubject);
        e9.T1(false, appointSubject, n8, "click_appointment_poster", bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void I1(TextView textView, AppointSubject object) {
        Exception exception2;
        block3: {
            try {
                int n8;
                Object object2 = "yyyy-MM-dd";
                Locale locale = Locale.ENGLISH;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat((String)object2, locale);
                String string2 = "MMM d";
                object2 = new SimpleDateFormat(string2, locale);
                object = ((AppointSubject)object).getAppointmentDate();
                if (object != null && (n8 = object.length()) != 0) {
                    object = simpleDateFormat.parse((String)object);
                    Intrinsics.e(object);
                    object = ((DateFormat)object2).format((Date)object);
                    textView.setText((CharSequence)object);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            jg.c.h(textView);
            return;
        }
        exception2.printStackTrace();
        jg.c.h(textView);
    }

    private final void J1(AppointSubject object, BaseViewHolder baseViewHolder) {
        Object object2 = this.I;
        Object object3 = ((Subject)object).getSubjectId();
        long l8 = -1;
        long l9 = ((MMKV)object2).getLong((String)object3, l8);
        Uri uri = CalendarContract.Events.CONTENT_URI;
        object2 = ContentUris.withAppendedId(uri, l9);
        object3 = "withAppendedId(...)";
        Intrinsics.g(object2, (String)object3);
        object3 = Result.Companion;
        object3 = this.getContext();
        object3 = ((Context)object3).getContentResolver();
        uri = null;
        int n8 = ((ContentResolver)object3).delete((Uri)object2, null, null);
        object2 = n8;
        try {
            Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object3 = Result.Companion;
            object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
        object2 = this.I;
        object = ((Subject)object).getSubjectId();
        ((MMKV)object2).remove((String)object);
        this.F1(false, baseViewHolder);
        int n9 = R$string.appointment_delete_success;
        this.U1(n9);
    }

    private final String K1(AppointSubject object) {
        int n8;
        int n9 = 1;
        Object object2 = ((Subject)object).getSubjectType();
        SubjectType subjectType = SubjectType.MOVIE;
        int n10 = subjectType.getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object2 = Utils.a();
            n10 = R$string.appointment_movie_alert_description;
            object = ((Subject)object).getTitle();
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n10, objectArray);
            Intrinsics.e(object);
        } else {
            object2 = Utils.a();
            n10 = R$string.appointment_series_alert_description;
            object = ((Subject)object).getTitle();
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n10, objectArray);
            Intrinsics.e(object);
        }
        return object;
    }

    private final String L1(AppointSubject object) {
        int n8;
        int n9 = 1;
        Object object2 = ((Subject)object).getSubjectType();
        SubjectType subjectType = SubjectType.MOVIE;
        int n10 = subjectType.getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object2 = Utils.a();
            n10 = R$string.appointment_movie_alert_title;
            object = ((Subject)object).getTitle();
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n10, objectArray);
            Intrinsics.e(object);
        } else {
            object2 = Utils.a();
            n10 = R$string.appointment_episode_alert_title;
            object = ((Subject)object).getTitle();
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n10, objectArray);
            Intrinsics.e(object);
        }
        return object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Long M1() {
        var1_1 = "calendar_displayName";
        var2_2 = new String[]{"_id", var1_1};
        var3_3 = "visible = 1 AND sync_events = 1";
        var1_1 = this.getContext();
        var4_4 = var1_1.getContentResolver();
        var5_6 = CalendarContract.Calendars.CONTENT_URI;
        var6_8 = 0;
        var7_9 = null;
        var1_1 = var4_4.query(var5_6, var2_2, var3_3, null, null);
        if (var1_1 == null) return null;
        {
            block13: {
                catch (Throwable v0) {
                    return null;
                }
                var8_10 = -1;
                while (true) {
                    var10_11 = var1_1.moveToNext();
                    var3_3 = null;
                    if (var10_11 != 0) {
                        var11_12 = var1_1.getLong(0);
                        var6_8 = 1;
                        var7_9 = var1_1.getString(var6_8);
                        if ((var6_8 = (int)u.b(var7_9)) == 0) continue;
                        var8_10 = var11_12;
                        continue;
                    }
                    break;
                }
                {
                    catch (Throwable var4_5) {
                        break block13;
                    }
                    var13_13 = 0L;
                    cfr_temp_0 = var8_10 - var13_13;
                    var10_11 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    if (var10_11 <= 0) ** GOTO lbl-1000
                    var4_4 = var8_10;
                    {
                        CloseableKt.a((Closeable)var1_1, null);
                        return var4_4;
                    }
lbl-1000:
                    // 1 sources

                    {
                        var15_14 = var1_1.moveToFirst();
                        if (!var15_14) ** GOTO lbl-1000
                        var8_10 = var1_1.getLong(0);
                        var4_4 = var8_10;
                    }
                    CloseableKt.a((Closeable)var1_1, null);
                    return var4_4;
lbl-1000:
                    // 1 sources

                    {
                        var4_4 = Unit.a;
                    }
                    CloseableKt.a((Closeable)var1_1, null);
                    return null;
                }
            }
            try {
                throw var4_5;
            }
            catch (Throwable var5_7) {}
            {
                CloseableKt.a((Closeable)var1_1, var4_5);
                throw var5_7;
            }
        }
    }

    private final HashMap N1(AppointSubject appointSubject, int n8, String object, boolean bl) {
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        hashMap.put("event_type", object);
        object = appointSubject.getSubjectId();
        String string2 = "";
        if (object == null) {
            object = string2;
        }
        String string3 = "subject_id";
        hashMap.put(string3, object);
        object = appointSubject.getSubjectType();
        if (object == null || (object = ((Integer)object).toString()) == null) {
            object = string2;
        }
        string3 = "subject_type";
        hashMap.put(string3, object);
        object = "sequence";
        String string4 = String.valueOf(n8);
        hashMap.put(object, string4);
        string4 = appointSubject.getAppointmentDate();
        if (string4 == null) {
            string4 = string2;
        }
        object = "appointment_date";
        hashMap.put(object, string4);
        string4 = appointSubject.getOps();
        if (string4 != null) {
            string2 = string4;
        }
        hashMap.put("ops", string2);
        string4 = String.valueOf(this.G);
        hashMap.put("tabId", string4);
        object = String.valueOf(bl);
        hashMap.put("added", object);
        il.b.e(appointSubject, hashMap);
        il.b.a(this.H, hashMap);
        return hashMap;
    }

    private final void O1(View object, Subject object2) {
        int n8;
        Object object3 = ((Subject)object2).getSubjectType();
        Object object4 = SubjectType.SHORT_TV;
        int n9 = ((SubjectType)((Object)object4)).getValue();
        if (object3 != null && (n8 = ((Integer)object3).intValue()) == n9) {
            object3 = DownloadManagerApi.j.a();
            object = this.getContext();
            Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            object4 = object;
            object4 = (FragmentActivity)object;
            object = SubTabFragment.u;
            int n10 = this.G;
            String string2 = ((SubTabFragment$a)object).a(n10);
            String string3 = ((Subject)object2).getOps();
            int n11 = 384;
            String string4 = "";
            String string5 = "opt_sub_appointment";
            DownloadManagerApi.e0((DownloadManagerApi)object3, (FragmentActivity)object4, string2, string4, string3, string5, false, (Subject)object2, null, null, n11, null);
        } else {
            object3 = TheRouter.c("/movie/detail");
            object4 = ((Subject)object2).getSubjectType();
            if (object4 != null) {
                n9 = (Integer)object4;
            } else {
                object4 = SubjectType.MOVIE;
                n9 = ((SubjectType)((Object)object4)).getValue();
            }
            object3 = ((Navigator)object3).F("subject_type", n9);
            String string6 = ((Subject)object2).getSubjectId();
            object3 = ((Navigator)object3).K("id", string6);
            string6 = "opt_sub_appointment";
            object3 = ((Navigator)object3).K("module_name", string6);
            object2 = ((Subject)object2).getOps();
            object2 = ((Navigator)object3).K("ops", (String)object2);
            object = ((View)object).getContext();
            n8 = 2;
            n9 = 0;
            object4 = null;
            Navigator.x((Navigator)object2, (Context)object, null, n8, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void P1(boolean bl, BaseViewHolder baseViewHolder, AppointSubject appointSubject, int n8) {
        int n9;
        void var3_4;
        Object object = var3_4.getSubjectId();
        if (object != null && (n9 = object.length()) != 0) {
            c c9;
            void var4_5;
            void var2_3;
            this.F1(bl, (BaseViewHolder)var2_3);
            int n10 = R$id.sub_operation_appointment_icon_bg;
            int n11 = n10 + var4_5;
            View view = var2_3.getView(n10);
            object = c9;
            c9 = new c(n11, this, (AppointSubject)var3_4, (BaseViewHolder)var2_3, (int)var4_5);
            view.setOnClickListener(c9);
        }
    }

    private static final void Q1(int n8, e e9, AppointSubject appointSubject, BaseViewHolder baseViewHolder, int n9, View object) {
        object = com.transsion.baseui.util.c.a;
        long l8 = 2000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        MMKV mMKV = e9.I;
        object = appointSubject.getSubjectId();
        l8 = -1;
        long l9 = mMKV.getLong((String)object, l8);
        n8 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        object = null;
        boolean bl = true;
        boolean bl2 = n8 > 0 ? bl : false;
        if (bl2) {
            e9.R1(baseViewHolder, appointSubject, false);
            String string2 = "click_appointment_cancel";
            e9.T1(false, appointSubject, n9, string2, bl2);
        } else {
            e9.R1(baseViewHolder, appointSubject, bl);
            String string3 = "click_appointment_add";
            e9.T1(false, appointSubject, n9, string3, bl2);
        }
    }

    private final void R1(BaseViewHolder baseViewHolder, AppointSubject appointSubject, boolean bl) {
        Function1 function1 = this.F;
        b b9 = new b(bl, this, appointSubject, baseViewHolder);
        function1.invoke(b9);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit S1(boolean bl, e e9, AppointSubject appointSubject, BaseViewHolder baseViewHolder, boolean bl2) {
        void var1_2;
        void var4_5;
        if (var4_5 != false) {
            void var3_4;
            void var2_3;
            if (bl) {
                super.E1((AppointSubject)var2_3, (BaseViewHolder)var3_4);
            } else {
                super.J1((AppointSubject)var2_3, (BaseViewHolder)var3_4);
            }
        } else {
            int n8 = R$string.no_calender_permission;
            super.U1(n8);
        }
        return Unit.a;
    }

    private final void T1(boolean bl, AppointSubject serializable, int n8, String string2, boolean bl2) {
        serializable = this.N1((AppointSubject)serializable, n8, string2, bl2);
        if (bl) {
            a a9 = a.a;
            Object object = SubTabFragment.u;
            int n9 = this.G;
            object = ((SubTabFragment$a)object).a(n9);
            a9.e((String)object, (Map)((Object)serializable));
        } else {
            a a10 = a.a;
            Object object = SubTabFragment.u;
            int n10 = this.G;
            object = ((SubTabFragment$a)object).a(n10);
            a10.f((String)object, (Map)((Object)serializable));
        }
    }

    private final void U1(int n8) {
        Object object = this.n0();
        if (object == null) {
            return;
        }
        object = this.getContext();
        String string2 = this.getContext().getString(n8);
        Toast.makeText((Context)object, string2, 0).show();
    }

    /*
     * WARNING - void declaration
     */
    protected void G1(BaseViewHolder object, AppointSubject appointSubject) {
        void var3_9;
        Intrinsics.h(object, "holder");
        Intrinsics.h(appointSubject, "item");
        int bl = R$id.sub_operation_appointment_corner;
        Object object2 = (TextView)((BaseViewHolder)object).getView(bl);
        int n8 = R$id.sub_operation_appointment_image;
        ImageView imageView = (ImageView)((BaseViewHolder)object).getView(n8);
        int n9 = R$id.sub_operation_appointment_item_title;
        Object object3 = (TextView)((BaseViewHolder)object).getView(n9);
        int n10 = R$id.sub_operation_appointment_booked;
        TextView textView = (TextView)((BaseViewHolder)object).getView(n10);
        int n11 = R$id.sub_operation_appointment_booked_layout;
        Object object4 = ((BaseViewHolder)object).getView(n11);
        int n12 = R$id.sub_operation_appointment_booked_hot;
        View view = ((BaseViewHolder)object).getView(n12);
        this.I1((TextView)object2, appointSubject);
        object2 = f.a;
        Object object5 = this.getContext();
        object2 = ((f$a)object2).m((Context)object5);
        object5 = appointSubject.getCover();
        Object object6 = "";
        if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
            object5 = object6;
        }
        object2 = ((f$b)object2).g((String)object5);
        object5 = appointSubject.getCover();
        if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
            object6 = object5;
        }
        ((f$b)object2).l((String)object6).d(imageView);
        object2 = appointSubject.getTitle();
        ((TextView)object3).setText((CharSequence)object2);
        object2 = appointSubject.getAppointmentCnt();
        long l8 = 0L;
        long l9 = object2 != null ? (Long)object2 : l8;
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 > 0) {
            long l11;
            long l12;
            long l13;
            object2 = NumberFormat.getNumberInstance(Locale.US);
            object3 = appointSubject.getAppointmentCnt();
            l9 = object3 != null ? (Long)object3 : l8;
            object2 = ((NumberFormat)object2).format(l9);
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" booked");
            object2 = ((StringBuilder)object3).toString();
            jg.c.k((View)object4);
            textView.setText((CharSequence)object2);
            object2 = appointSubject.getAppointmentCnt();
            if (object2 != null) {
                l8 = (Long)object2;
            }
            if ((l13 = (l12 = l8 - (l11 = 10000L)) == 0L ? 0 : (l12 < 0L ? -1 : 1)) > 0) {
                jg.c.k(view);
            } else {
                jg.c.g(view);
            }
        } else {
            jg.c.h((View)object4);
        }
        object2 = this.I;
        object3 = appointSubject.getSubjectId();
        long l14 = -1;
        long l15 = ((MMKV)object2).getLong((String)object3, l14);
        long l16 = l15 == l14 ? 0 : (l15 < l14 ? -1 : 1);
        if (l16 > 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            object2 = null;
        }
        int n13 = k.e(this.getData(), appointSubject);
        this.P1((boolean)var3_9, (BaseViewHolder)object, appointSubject, n13);
        object3 = this;
        object4 = appointSubject;
        n12 = n13;
        this.T1(true, appointSubject, n13, "browse_appointment", (boolean)var3_9);
        object = new d(this, appointSubject, n13, (boolean)var3_9);
        imageView.setOnClickListener((View.OnClickListener)object);
    }

    protected BaseViewHolder y0(ViewGroup object, int n8) {
        int n9;
        Intrinsics.h(object, "parent");
        object = super.y0((ViewGroup)object, n8);
        ViewGroup.LayoutParams layoutParams = ((RecyclerView$b0)object).itemView.getLayoutParams();
        layoutParams.width = n9 = this.J;
        return object;
    }
}

