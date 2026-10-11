package com.transsion.push.utils;

import android.text.TextUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.f;
import com.google.firebase.messaging.FirebaseMessaging;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.PushConstants;
import com.transsion.push.config.PushRepository;

/* compiled from: source */
public final class FirebaseUtils {

    /* compiled from: source */
    class a implements OnCompleteListener {
        a() {
        }

        public void onComplete(Task task) {
            if (task.isSuccessful()) {
                String str = (String) task.getResult();
                if (!TextUtils.isEmpty(str)) {
                    PushUtils.B(str);
                }
            }
        }
    }

    /* compiled from: source */
    public interface b {
        void onFail();

        void onSuccess();
    }

    /* access modifiers changed from: private */
    public static boolean b() {
        try {
            int i11 = f.f39816m;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static void c() {
        if (!b()) {
            PushLogUtils.LOG.g("firebase not integrated");
            return;
        }
        try {
            FirebaseMessaging.p().s().addOnCompleteListener(new a());
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.i("updateToken fail" + e11);
        }
    }

    public static void d(final b bVar) {
        ThreadManager.executeInBackground(new Runnable() {

            /* renamed from: com.transsion.push.utils.FirebaseUtils$2$a */
            /* compiled from: source */
            class a implements OnCompleteListener {
                a() {
                }

                public void onComplete(Task task) {
                    if (task.isSuccessful()) {
                        String str = (String) task.getResult();
                        if (!TextUtils.isEmpty(str)) {
                            PushRepository.getInstance().putSpValue(PushConstants.SP_KEY_FCM_TOKEN, str);
                            b bVar = b.this;
                            if (bVar != null) {
                                bVar.onSuccess();
                                return;
                            }
                            return;
                        }
                        PushLogUtils.LOG.g("firebase  token is empty");
                        b bVar2 = b.this;
                        if (bVar2 != null) {
                            bVar2.onFail();
                        }
                    }
                }
            }

            public void run() {
                if (!FirebaseUtils.b()) {
                    PushLogUtils.LOG.g("firebase  is not integrated");
                    return;
                }
                try {
                    FirebaseMessaging.p().s().addOnCompleteListener(new a());
                } catch (Exception e11) {
                    PushLogUtils.LOG.i(e11);
                    b bVar = b.this;
                    if (bVar != null) {
                        bVar.onFail();
                    }
                }
            }
        });
    }
}
