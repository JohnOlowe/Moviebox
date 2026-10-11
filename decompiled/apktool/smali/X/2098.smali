.class public final LX/2098;
.super Ljava/lang/Object;


# static fields
.field private static volatile cachedAt:J

.field private static volatile cachedOk:Z


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x62

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>()V
    .locals 51

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static native check(Landroid/app/Activity;)Z
.end method

.method public static native invalidate()V
.end method

.method public static native ncns()J
.end method

.method public static native scon()Z
.end method
