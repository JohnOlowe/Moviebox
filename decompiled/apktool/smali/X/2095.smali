.class public final LX/2095;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x5e

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>()V
    .locals 51

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static native socs(Ljava/lang/Object;)V
.end method


# virtual methods
.method public native onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
.end method

.method public native onActivityDestroyed(Landroid/app/Activity;)V
.end method

.method public native onActivityPaused(Landroid/app/Activity;)V
.end method

.method public native onActivityResumed(Landroid/app/Activity;)V
.end method

.method public native onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
.end method

.method public native onActivityStarted(Landroid/app/Activity;)V
.end method

.method public native onActivityStopped(Landroid/app/Activity;)V
.end method
