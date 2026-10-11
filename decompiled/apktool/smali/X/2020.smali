.class public final synthetic LX/2020;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:Landroid/app/Dialog;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x34

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2020;->f$0:Landroid/app/Dialog;

    return-void
.end method

.method public static native ocns(Ljava/lang/Object;)V
.end method


# virtual methods
.method public final native run()V
.end method
