__int64 *__fastcall sub_46EF35CC0BC0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)())
{
  __int64 *result; // rax
  __int64 v61; // rdx
  __int64 v62; // rsi
  void *v63; // [rsp+218h] [rbp+20h] BYREF

  result = a2;
  v61 = *a3;
  if ( *a3 != 0 )
  {
    v62 = *result;
    if ( *result != 0 )
    {
      v63 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF37AC2A90;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF37AC3500;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF37AC4010;
      a13 = &unk_46EF43E49972;
      a14 = &unk_46EF43E2EFA9;
      a15 = sub_46EF37AC4B60;
      a16 = &unk_46EF43E49975;
      a17 = &unk_46EF43E2EFA9;
      a18 = sub_46EF37AC4C60;
      a19 = &unk_46EF43E49978;
      a20 = &unk_46EF43E4997B;
      a21 = sub_46EF37AC4D60;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E238;
      a24 = sub_46EF37AC4E60;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E23E;
      a27 = sub_46EF37AC5E80;
      a28 = &unk_46EF43E2E242;
      a29 = &unk_46EF43E2E250;
      a30 = sub_46EF37AC6550;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E270;
      a33 = sub_46EF37AC6D30;
      a34 = &unk_46EF43E2E242;
      a35 = &unk_46EF43E2E270;
      a36 = sub_46EF37AC71B0;
      a37 = &unk_46EF43E2E2C0;
      a38 = &unk_46EF43E2E2D0;
      a39 = sub_46EF37AC7590;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E2F0;
      a42 = sub_46EF37AC95A0;
      a43 = &unk_46EF43E2E242;
      a44 = &unk_46EF43E2E2F0;
      a45 = sub_46EF37AC9D20;
      a46 = &unk_46EF43E2E354;
      a47 = &unk_46EF43E2E360;
      a48 = sub_46EF37ACA180;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E380;
      a51 = sub_46EF37ACD6A0;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E420;
      a54 = sub_46EF37ACF4B0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E4C0;
      a57 = sub_46EF37ACFB60;
      a58 = &unk_46EF43E49990;
      a59 = &unk_46EF43E2E23E;
      a60 = sub_46EF37AD0D20;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v62 + 1720LL))(
                            v62,
                            v61,
                            &v63,
                            19);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v62 + 1824LL))(v62);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v62 + 128LL))(v62);
      }
    }
  }
  return result;
}
