__int64 *__fastcall sub_46EF35C59940(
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
      a6 = sub_46EF389EA2A0;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF389EADF0;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF389EBAC0;
      a13 = &unk_46EF43E3F3C2;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF389EB9C0;
      a16 = &unk_46EF43E3F3C5;
      a17 = &unk_46EF43E2E564;
      a18 = sub_46EF389EC680;
      a19 = &unk_46EF43E3F3C8;
      a20 = &unk_46EF43E33640;
      a21 = sub_46EF389EC780;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E238;
      a24 = sub_46EF389EC880;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E23E;
      a27 = sub_46EF389ED8A0;
      a28 = &unk_46EF43E2E242;
      a29 = &unk_46EF43E2E250;
      a30 = sub_46EF389EE390;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E270;
      a33 = sub_46EF389EEB70;
      a34 = &unk_46EF43E2E242;
      a35 = &unk_46EF43E2E270;
      a36 = sub_46EF389EEFF0;
      a37 = &unk_46EF43E2E2C0;
      a38 = &unk_46EF43E2E2D0;
      a39 = sub_46EF389EF3D0;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E2F0;
      a42 = sub_46EF389F13E0;
      a43 = &unk_46EF43E2E242;
      a44 = &unk_46EF43E2E2F0;
      a45 = sub_46EF389F1B60;
      a46 = &unk_46EF43E2E354;
      a47 = &unk_46EF43E2E360;
      a48 = sub_46EF389F1FC0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E380;
      a51 = sub_46EF389F54E0;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E420;
      a54 = sub_46EF389F7300;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E4C0;
      a57 = sub_46EF389F79B0;
      a58 = &unk_46EF43E3F3D0;
      a59 = &unk_46EF43E2E23E;
      a60 = sub_46EF389F8B60;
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
